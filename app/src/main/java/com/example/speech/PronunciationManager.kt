package com.example.speech

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.speech.tts.Voice
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull
import java.util.Locale
import java.util.UUID
import java.util.concurrent.ConcurrentHashMap

enum class KidSpeaker(val id: Int) {
    NONE(0),
    LILY(1),
    LEO(2)
}

private data class ExpressiveBeat(
    val speaker: KidSpeaker,
    val text: String,
    val pitch: Float,
    val rate: Float,
    val pauseAfterMs: Long = 120L
)

class PronunciationManager(context: Context) {

    private var tts: TextToSpeech? = null
    private var isInitialized = false
    private var defaultVoice: Voice? = null
    private var girlVoice: Voice? = null
    private var boyVoice: Voice? = null

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)
    private var beatJob: Job? = null
    private val utteranceCompletions = ConcurrentHashMap<String, CompletableDeferred<Unit>>()

    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking: StateFlow<Boolean> = _isSpeaking.asStateFlow()

    private val _activeSpeakerId = MutableStateFlow(0)
    val activeSpeakerId: StateFlow<Int> = _activeSpeakerId.asStateFlow()

    private val _ttsReady = MutableStateFlow(false)
    val ttsReady: StateFlow<Boolean> = _ttsReady.asStateFlow()

    private val _lastSpokenText = MutableStateFlow("")
    val lastSpokenText: StateFlow<String> = _lastSpokenText.asStateFlow()

    init {
        runCatching {
            tts = TextToSpeech(context.applicationContext) { status ->
                if (status == TextToSpeech.SUCCESS) {
                    val engine = tts
                    runCatching {
                        val result = engine?.setLanguage(Locale.US)
                        if (result == TextToSpeech.LANG_MISSING_DATA ||
                            result == TextToSpeech.LANG_NOT_SUPPORTED
                        ) {
                            engine?.setLanguage(Locale.ENGLISH)
                        }
                        selectBestLocalVoices(engine)
                        engine?.setPitch(1.04f)
                        engine?.setSpeechRate(0.92f)
                        engine?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                            override fun onStart(utteranceId: String?) {
                                _isSpeaking.value = true
                            }

                            override fun onDone(utteranceId: String?) {
                                utteranceId?.let { utteranceCompletions.remove(it)?.complete(Unit) }
                                if (utteranceCompletions.isEmpty()) {
                                    _isSpeaking.value = false
                                    _activeSpeakerId.value = KidSpeaker.NONE.id
                                }
                            }

                            @Deprecated("Deprecated in Java")
                            override fun onError(utteranceId: String?) {
                                utteranceId?.let { utteranceCompletions.remove(it)?.complete(Unit) }
                                _isSpeaking.value = false
                                _activeSpeakerId.value = KidSpeaker.NONE.id
                            }

                            override fun onError(utteranceId: String?, errorCode: Int) {
                                utteranceId?.let { utteranceCompletions.remove(it)?.complete(Unit) }
                                _isSpeaking.value = false
                                _activeSpeakerId.value = KidSpeaker.NONE.id
                            }
                        })
                        isInitialized = true
                        _ttsReady.value = true
                    }
                }
            }
        }
    }

    private fun selectBestLocalVoices(engine: TextToSpeech?) {
        runCatching {
            val allVoices = engine?.voices ?: return
            val localUsVoices = allVoices
                .filter { v ->
                    v.locale?.language == "en" &&
                        !v.isNetworkConnectionRequired &&
                        v.quality >= Voice.QUALITY_NORMAL
                }
                .sortedWith(
                    compareByDescending<Voice> { it.locale?.country == "US" }
                        .thenByDescending { it.quality }
                        .thenBy { it.latency }
                )

            if (localUsVoices.isEmpty()) return

            defaultVoice = localUsVoices.firstOrNull()
            girlVoice = localUsVoices.firstOrNull { v ->
                val n = v.name.orEmpty().lowercase(Locale.US)
                n.contains("sfg") || n.contains("tpf") || n.contains("iob") || n.contains("female")
            } ?: localUsVoices.firstOrNull()

            boyVoice = localUsVoices.firstOrNull { v ->
                val n = v.name.orEmpty().lowercase(Locale.US)
                v != girlVoice && (n.contains("iom") || n.contains("tpd") || n.contains("iol") || n.contains("male"))
            } ?: localUsVoices.firstOrNull { it != girlVoice } ?: girlVoice

            defaultVoice?.let { engine.voice = it }
        }
    }

    fun speakWord(word: String, slowMode: Boolean = false) {
        _lastSpokenText.value = word
        if (!isInitialized) return
        cancelBeatsOnly()
        runCatching {
            _activeSpeakerId.value = KidSpeaker.NONE.id
            defaultVoice?.let { tts?.voice = it }
            val rate = if (slowMode) 0.58f else 0.90f
            tts?.setSpeechRate(rate)
            tts?.setPitch(1.04f)
            val utteranceId = UUID.randomUUID().toString()
            tts?.speak(word, TextToSpeech.QUEUE_FLUSH, null, utteranceId)
        }
    }

    fun speakWordWithSentence(word: String, sentence: String) {
        _lastSpokenText.value = "$word. $sentence"
        if (!isInitialized) return
        cancelBeatsOnly()
        runCatching {
            _activeSpeakerId.value = KidSpeaker.NONE.id
            defaultVoice?.let { tts?.voice = it }
            tts?.setSpeechRate(0.88f)
            tts?.setPitch(1.04f)
            val utteranceId = UUID.randomUUID().toString()
            tts?.speak("$word. $sentence", TextToSpeech.QUEUE_FLUSH, null, utteranceId)
        }
    }

    /**
     * Plays a realistic, expressive two-kid welcome conversation (Lily then Leo)
     * with natural intonation curves and conversational breathing pauses.
     */
    fun speakWelcomeDuet() {
        val beats = listOf(
            ExpressiveBeat(KidSpeaker.LILY, "Hi friend!", pitch = 1.48f, rate = 1.04f, pauseAfterMs = 110L),
            ExpressiveBeat(KidSpeaker.LILY, "Welcome to English Wonder!", pitch = 1.38f, rate = 0.96f, pauseAfterMs = 150L),
            ExpressiveBeat(KidSpeaker.LILY, "Tap my placard to learn picture words!", pitch = 1.42f, rate = 1.00f, pauseAfterMs = 210L),
            ExpressiveBeat(KidSpeaker.LEO, "Hey there!", pitch = 1.28f, rate = 1.04f, pauseAfterMs = 95L),
            ExpressiveBeat(KidSpeaker.LEO, "Or tap my placard to play fun quizzes with us!", pitch = 1.22f, rate = 0.98f, pauseAfterMs = 0L)
        )
        playExpressiveBeats("Hi friend! Welcome to English Wonder!", beats)
    }

    /**
     * Plays an individual kid's expressive invitation when tapped directly.
     */
    fun speakKidLine(speaker: KidSpeaker, fallbackText: String) {
        val beats = when (speaker) {
            KidSpeaker.LILY -> listOf(
                ExpressiveBeat(KidSpeaker.LILY, "Hi!", pitch = 1.48f, rate = 1.05f, pauseAfterMs = 95L),
                ExpressiveBeat(KidSpeaker.LILY, "Come learn English words with me! Just tap Learn English!", pitch = 1.40f, rate = 0.98f, pauseAfterMs = 0L)
            )
            KidSpeaker.LEO -> listOf(
                ExpressiveBeat(KidSpeaker.LEO, "Yay!", pitch = 1.30f, rate = 1.06f, pauseAfterMs = 90L),
                ExpressiveBeat(KidSpeaker.LEO, "Let's play fun English quizzes together! Tap Play Quizzes!", pitch = 1.22f, rate = 0.98f, pauseAfterMs = 0L)
            )
            KidSpeaker.NONE -> listOf(
                ExpressiveBeat(KidSpeaker.LILY, fallbackText, pitch = 1.38f, rate = 0.98f, pauseAfterMs = 0L)
            )
        }
        playExpressiveBeats(fallbackText, beats)
    }

    private fun playExpressiveBeats(summaryText: String, beats: List<ExpressiveBeat>) {
        _lastSpokenText.value = summaryText
        if (!isInitialized || beats.isEmpty()) return

        cancelBeatsOnly()
        val engine = tts ?: return
        runCatching { engine.stop() }

        beatJob = scope.launch {
            for (beat in beats) {
                val voice = when (beat.speaker) {
                    KidSpeaker.LILY -> girlVoice ?: defaultVoice
                    KidSpeaker.LEO -> boyVoice ?: defaultVoice
                    KidSpeaker.NONE -> defaultVoice
                }
                val uid = "${beat.speaker.id}-${UUID.randomUUID()}"
                val done = CompletableDeferred<Unit>()
                utteranceCompletions[uid] = done

                _activeSpeakerId.value = beat.speaker.id
                _isSpeaking.value = true

                val queued = runCatching {
                    voice?.let { engine.voice = it }
                    engine.setPitch(beat.pitch)
                    engine.setSpeechRate(beat.rate)
                    engine.speak(beat.text, TextToSpeech.QUEUE_FLUSH, null, uid)
                }.getOrDefault(TextToSpeech.ERROR)

                if (queued != TextToSpeech.SUCCESS) {
                    utteranceCompletions.remove(uid)
                    break
                }

                withTimeoutOrNull(4500L) {
                    done.await()
                }
                utteranceCompletions.remove(uid)

                if (beat.pauseAfterMs > 0L) {
                    delay(beat.pauseAfterMs)
                }
            }
            _isSpeaking.value = false
            _activeSpeakerId.value = KidSpeaker.NONE.id
        }
    }

    private fun cancelBeatsOnly() {
        beatJob?.cancel()
        beatJob = null
        utteranceCompletions.values.forEach { it.complete(Unit) }
        utteranceCompletions.clear()
    }

    fun stop() {
        cancelBeatsOnly()
        runCatching { tts?.stop() }
        _isSpeaking.value = false
        _activeSpeakerId.value = KidSpeaker.NONE.id
    }

    fun shutdown() {
        cancelBeatsOnly()
        scope.cancel()
        runCatching {
            tts?.stop()
            tts?.shutdown()
        }
        tts = null
        isInitialized = false
    }
}
