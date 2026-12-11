package com.example.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.CompareArrows
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.LocationCity
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.SportsSoccer
import androidx.compose.material.icons.filled.Traffic
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.filled.Work
import com.example.model.WordCategory
import com.example.model.WordItem

object VocabularyPart5 {

    private data class RawWord(
        val word: String,
        val phonetic: String,
        val definition: String,
        val sentence: String,
        val keyword: String,
        val symbol: String,
        val explicitId: Int? = null
    )

    private fun buildCategory(
        id: String,
        index: Int,
        title: String,
        subtitle: String,
        accentHex: Long,
        containerHex: Long,
        icon: androidx.compose.ui.graphics.vector.ImageVector,
        badgeEmoji: String,
        startId: Int,
        rawWords: List<RawWord>
    ): WordCategory {
        val items = rawWords.mapIndexed { idx, raw ->
            WordItem(
                id = raw.explicitId ?: (startId + idx),
                word = raw.word,
                phonetic = raw.phonetic,
                categoryId = id,
                categoryName = title,
                definition = raw.definition,
                exampleSentence = raw.sentence,
                photoKeyword = raw.keyword,
                primaryColorHex = accentHex,
                secondaryColorHex = containerHex,
                visualSymbol = raw.symbol
            )
        }
        return WordCategory(
            id = id,
            index = index,
            title = title,
            subtitle = subtitle,
            accentColorHex = accentHex,
            containerColorHex = containerHex,
            icon = icon,
            badgeEmoji = badgeEmoji,
            words = items
        )
    }

    val categories: List<WordCategory> = listOf(
        // Category 29: Jobs (IDs 401..420)
        buildCategory(
            id = "jobs",
            index = 29,
            title = "Jobs",
            subtitle = "Community helpers & professions",
            accentHex = 0xFF0284C7,
            containerHex = 0xFFE0F2FE,
            icon = Icons.Filled.Work,
            badgeEmoji = "👩‍⚕️",
            startId = 401,
            rawWords = listOf(
                RawWord("Doctor", "/ˈdɒk.tər/", "A medical professional who helps sick people get healthy again.", "The kind doctor listened to my heartbeat with a stethoscope.", "doctor,stethoscope", "🩺"),
                RawWord("Nurse", "/nɜːrs/", "A trained healthcare helper who cares for patients in hospitals and clinics.", "The friendly nurse put a colorful bandage on my scraped knee.", "nurse,hospital", "👩‍⚕️"),
                RawWord("Firefighter", "/ˈfaɪər.faɪ.tər/", "A brave community helper who puts out fires and rescues people.", "The firefighter wore a yellow helmet and rode on the red fire truck.", "firefighter,rescue", "🧑‍🚒"),
                RawWord("Police Officer", "/pəˈliːs ˌɒf.ɪ.sər/", "A community protector who helps keep streets and neighborhoods safe.", "The police officer helped the school children cross the busy street.", "police,safety", "👮"),
                RawWord("Chef", "/ʃɛf/", "A skilled cook who prepares delicious meals in a restaurant kitchen.", "The chef wore a tall white hat while cooking fresh pasta.", "chef,cooking", "🧑‍🍳"),
                RawWord("Baker", "/ˈbeɪ.kər/", "A person who wakes up early to bake fresh bread, rolls, and cakes.", "The baker pulled warm loaves of bread out of the bakery oven.", "baker,bread", "🥖"),
                RawWord("Farmer", "/ˈfɑːr.mər/", "A person who grows crops like wheat and vegetables or raises farm animals.", "The hardworking farmer harvested ripe corn and pumpkins in autumn.", "farmer,field", "🧑‍🌾"),
                RawWord("Pilot", "/ˈpaɪ.lət/", "A trained person who flies airplanes or helicopters safely through the sky.", "The airline pilot greeted passengers from the cockpit.", "pilot,airplane", "✈️"),
                RawWord("Scientist", "/ˈsaɪ.ən.tɪst/", "A person who studies nature, space, or chemistry by doing experiments.", "The scientist looked through a microscope in the laboratory.", "scientist,laboratory", "🔬"),
                RawWord("Artist", "/ˈɑːr.tɪst/", "A creative person who paints pictures, draws, or sculpts artwork.", "The artist mixed bright oil paints on a wooden palette.", "artist,painting", "🎨"),
                RawWord("Musician", "/mjuːˈzɪʃ.ən/", "A person who plays a musical instrument or composes songs.", "The talented musician played a cheerful melody on the violin.", "musician,instrument", "🎻"),
                RawWord("Builder", "/ˈbɪl.dər/", "A skilled worker who constructs houses, schools, and bridges.", "The builder wore a hard hat while laying bricks for the new library.", "construction,builder", "👷"),
                RawWord("Mechanic", "/məˈkæn.ɪk/", "A technician who repairs and maintains cars, buses, and engines.", "The mechanic fixed the bicycle chain and pumped up the tires.", "mechanic,tools", "🔧"),
                RawWord("Dentist", "/ˈdɛn.tɪst/", "A special doctor who checks and cleans your teeth and gums.", "The dentist gave me a new toothbrush after cleaning my teeth.", "dentist,teeth", "🦷"),
                RawWord("Vet", "/vɛt/", "An animal doctor who takes care of pets, farm animals, and wildlife.", "We took our puppy to the vet for its annual checkup.", "veterinarian,dog", "🐾"),
                RawWord("Librarian", "/laɪˈbrɛər.i.ən/", "A helpful person who organizes books and helps people find stories at the library.", "The librarian recommended a great book about ocean animals.", "librarian,books", "📚"),
                RawWord("Postman", "/ˈpoʊst.mən/", "A mail carrier who delivers letters, postcards, and packages to homes.", "The postman placed our birthday cards inside the mailbox.", "mail,delivery", "📬"),
                RawWord("Gardener", "/ˈɡɑːr.dən.ər/", "A person who plants, waters, and cares for flowers, trees, and lawns.", "The gardener watered the rose bushes with a green hose.", "gardener,plants", "🌻"),
                RawWord("Photographer", "/fəˈtɒɡ.rə.fər/", "A person who takes pictures of people, nature, and events with a camera.", "The nature photographer took a close-up photo of a butterfly.", "photographer,camera", "📷"),
                RawWord("Judge", "/dʒʌdʒ/", "A fair official who listens carefully and makes decisions based on the rules.", "The judge awarded first prize at the school science fair.", "gavel,justice", "⚖️")
            )
        ),

        // Category 30: Sports (IDs 421..430, 438..440)
        buildCategory(
            id = "sports",
            index = 30,
            title = "Sports",
            subtitle = "Team games, tracks & active play",
            accentHex = 0xFF16A34A,
            containerHex = 0xFFDCFCE7,
            icon = Icons.Filled.SportsSoccer,
            badgeEmoji = "⚽",
            startId = 421,
            rawWords = listOf(
                RawWord("Soccer", "/ˈsɒk.ər/", "A team sport played on a grass field where players kick a ball into a goal.", "She passed the soccer ball to her teammate and scored a goal!", "soccer,ball", "⚽", explicitId = 421),
                RawWord("Basketball", "/ˈbæs.kɪt.bɔːl/", "A court game where players dribble and shoot a ball through a high hoop.", "The orange basketball swished right through the net.", "basketball,hoop", "🏀", explicitId = 422),
                RawWord("Tennis", "/ˈtɛn.ɪs/", "A sport where players use rackets to hit a yellow ball over a net.", "They rallied the tennis ball back and forth across the court.", "tennis,racket", "🎾", explicitId = 423),
                RawWord("Baseball", "/ˈbeɪs.bɔːl/", "A bat-and-ball game played on a field with four bases in a diamond shape.", "He hit the baseball high into the outfield and ran to first base.", "baseball,glove", "⚾", explicitId = 424),
                RawWord("Swimming", "/ˈswɪm.ɪŋ/", "Moving through water in a pool or lake for fun and exercise.", "Swimming laps in the pool is a great way to cool off in summer.", "swimming,pool", "🏊", explicitId = 425),
                RawWord("Cycling", "/ˈsaɪ.klɪŋ/", "Riding a bicycle along trails, roads, or park paths.", "Our family went cycling along the scenic riverside trail.", "cycling,bicycle", "🚴", explicitId = 426),
                RawWord("Gymnastics", "/dʒɪmˈnæs.tɪks/", "A sport involving balance, flips, tumbling, and flexibility.", "She practiced her balance beam routine in gymnastics class.", "gymnastics,sport", "🤸", explicitId = 427),
                RawWord("Skating", "/ˈskeɪ.tɪŋ/", "Gliding across ice on ice skates or across pavement on roller skates.", "We went ice skating together on the frozen winter rink.", "iceskating,rink", "⛸️", explicitId = 428),
                RawWord("Skiing", "/ˈskiː.ɪŋ/", "Gliding down snowy hills on two long slender skis attached to boots.", "Skiing down the gentle snowy slope was exhilarating.", "skiing,snow", "⛷️", explicitId = 429),
                RawWord("Badminton", "/ˈbæd.mɪn.tən/", "A game where players use light rackets to hit a feathered shuttlecock over a net.", "We played a friendly game of badminton in the backyard.", "badminton,shuttlecock", "🏸", explicitId = 430),
                RawWord("Running", "/ˈrʌn.ɪŋ/", "Moving fast on foot around a track or park trail for fitness.", "Morning running around the track builds strong lungs and legs.", "running,track", "🏃", explicitId = 438),
                RawWord("Volleyball", "/ˈvɒl.i.bɔːl/", "A team game where players use their hands to hit a ball over a high net.", "We played beach volleyball on the soft warm sand.", "volleyball,beach", "🏐", explicitId = 439),
                RawWord("Archery", "/ˈɑːr.tʃər.i/", "A sport of aiming and shooting arrows at the center of a round target.", "In archery class, she aimed carefully at the yellow bullseye.", "archery,target", "🏹", explicitId = 440)
            )
        ),

        // Category 31: Hobbies (IDs 431..437)
        buildCategory(
            id = "hobbies",
            index = 31,
            title = "Hobbies",
            subtitle = "Crafts, games & outdoor pastimes",
            accentHex = 0xFF0D9488,
            containerHex = 0xFFCCFBF1,
            icon = Icons.Filled.Brush,
            badgeEmoji = "🎨",
            startId = 431,
            rawWords = listOf(
                RawWord("Chess", "/tʃɛs/", "A classic two-player board game of strategy with kings, queens, and knights.", "Playing chess teaches you to think ahead and plan carefully.", "chess,board", "♟️", explicitId = 431),
                RawWord("Painting", "/ˈpeɪn.tɪŋ/", "Creating colorful pictures on paper or canvas using brushes and paint.", "Her favorite rainy-day hobby is watercolor painting.", "watercolor,painting", "🎨", explicitId = 432),
                RawWord("Gardening", "/ˈɡɑːr.dən.ɪŋ/", "The hobby of planting seeds, pulling weeds, and growing flowers or vegetables.", "Gardening taught us how sunshine and water help seeds sprout.", "gardening,plants", "🌱", explicitId = 433),
                RawWord("Camping", "/ˈkæm.pɪŋ/", "Spending a night outdoors in a tent and enjoying nature.", "We pitched a green tent for our family camping trip in the woods.", "camping,tent", "⛺", explicitId = 434),
                RawWord("Fishing", "/ˈfɪʃ.ɪŋ/", "Sitting patiently by a lake or river with a rod and line to catch fish.", "Grandpa and I went fishing from the wooden dock at sunrise.", "fishing,lake", "🎣", explicitId = 435),
                RawWord("Hiking", "/ˈhaɪ.kɪŋ/", "Taking a long adventurous walk along nature trails in hills or forests.", "We wore sturdy boots for our hiking trip up the hill.", "hiking,trail", "🥾", explicitId = 436),
                RawWord("Yoga", "/ˈjoʊ.ɡə/", "Gentle stretching poses and calm breathing that keep your body flexible.", "We practiced the tree pose during morning kids yoga.", "yoga,stretching", "🧘", explicitId = 437)
            )
        ),

        // Category 32: Musical Instruments (IDs 441..460)
        buildCategory(
            id = "musical_instruments",
            index = 32,
            title = "Musical Instruments",
            subtitle = "Strings, keys, horns & percussion",
            accentHex = 0xFF9333EA,
            containerHex = 0xFFF3E8FF,
            icon = Icons.Filled.MusicNote,
            badgeEmoji = "🎹",
            startId = 441,
            rawWords = listOf(
                RawWord("Piano", "/piˈæn.oʊ/", "A large keyboard instrument with black and white keys that play rich notes.", "She practiced playing a cheerful melody on the piano keys.", "piano,keys", "🎹"),
                RawWord("Guitar", "/ɡɪˈtɑːr/", "A stringed instrument with a wooden body that you strum with your fingers.", "He strummed gentle chords on his acoustic guitar.", "acoustic,guitar", "🎸"),
                RawWord("Violin", "/ˌvaɪ.əˈlɪn/", "A small four-stringed wooden instrument held under the chin and played with a bow.", "The violin played a sweet, soaring tune in the orchestra.", "violin,music", "🎻"),
                RawWord("Drums", "/drʌmz/", "Hollow round instruments covered with a tight skin that you tap with drumsticks.", "Drums keep the steady beat and rhythm for the whole band.", "drums,percussion", "🥁"),
                RawWord("Flute", "/fluːt/", "A slender silver wind instrument held sideways that makes high bird-like notes.", "Clear gentle notes floated from the silver flute.", "flute,instrument", "🪈"),
                RawWord("Trumpet", "/ˈtrʌm.pɪt/", "A shiny brass wind instrument with three buttons that makes a bright bold sound.", "The brass trumpet sounded a bright fanfare at the concert.", "trumpet,brass", "🎺"),
                RawWord("Saxophone", "/ˈsæk.sə.foʊn/", "A curved brass wind instrument with keys, popular in jazz bands.", "The golden saxophone played a smooth,jazzy melody.", "saxophone,jazz", "🎷"),
                RawWord("Harp", "/hɑːrp/", "A tall triangular instrument with many strings plucked with the fingers.", "Plucking the strings of the harp sounds like a peaceful waterfall.", "harp,strings", "🎵"),
                RawWord("Cello", "/ˈtʃɛl.oʊ/", "A large wooden string instrument played with a bow while sitting in a chair.", "The deep warm sound of the cello filled the concert hall.", "cello,orchestra", "🎻"),
                RawWord("Xylophone", "/ˈzaɪ.lə.foʊn/", "A percussion instrument with wooden or metal bars of different lengths struck with mallets.", "Tapping the rainbow bars of the xylophone makes bright bell-like notes.", "xylophone,music", "🎶"),
                RawWord("Accordion", "/əˈkɔːr.di.ən/", "A box-shaped instrument with keys and folding bellows that you squeeze in and out.", "Lively folk music came from the squeezing accordion.", "accordion,music", "🪗"),
                RawWord("Harmonica", "/hɑːrˈmɒn.ɪ.kə/", "A small rectangular wind instrument held in the hands and played with the mouth.", "He carried a pocket harmonica to play tunes around the campfire.", "harmonica,music", "🎶"),
                RawWord("Tambourine", "/ˌtæm.bəˈriːn/", "A small handheld ring with jingling metal disks around the edge.", "Shake or tap the tambourine in time with the music!", "tambourine,percussion", "🥁"),
                RawWord("Ukulele", "/ˌjuː.kəˈleɪ.li/", "A small four-stringed guitar originally from Hawaii with a cheerful sound.", "A ukulele is small and light, making it easy for kids to hold.", "ukulele,hawaii", "🎸"),
                RawWord("Clarinet", "/ˌklær.ɪˈnɛt/", "A black woodwind instrument with silver keys and a single reed.", "She learned to play a scale on her band clarinet.", "clarinet,woodwind", "🎵"),
                RawWord("Trombone", "/trɒmˈboʊn/", "A large brass instrument that changes notes by moving a long U-shaped slide.", "The trombone player moved the slide out and in to change the pitch.", "trombone,brass", "🎺"),
                RawWord("Maracas", "/məˈræk.əz/", "A pair of hollow gourd or wooden shakers filled with beads or seeds.", "Shaking the colorful maracas added a fun rhythm to the song.", "maracas,rhythm", "🪇"),
                RawWord("Banjo", "/ˈbæn.dʒoʊ/", "A stringed instrument with a round drum-like body that makes a bright twangy sound.", "The lively banjo music made everyone clap their hands.", "banjo,music", "🪕"),
                RawWord("Triangle Instrument", "/ˈtraɪ.æŋ.ɡəl/", "A three-sided metal bar struck with a metal rod to make a clear ringing chime.", "At the end of the song, he tapped the metal triangle for a bright ring.", "orchestra,percussion", "🔔"),
                RawWord("Bagpipes", "/ˈbæɡ.paɪps/", "A traditional Scottish wind instrument with an air bag and wooden pipes.", "Thepipers marched in the parade playing traditional bagpipes.", "bagpipes,scotland", "🎶")
            )
        ),

        // Category 33: Places in Town (IDs 461..480)
        buildCategory(
            id = "places_in_town",
            index = 33,
            title = "Places in Town",
            subtitle = "Buildings, parks & landmarks we visit",
            accentHex = 0xFF0D9488,
            containerHex = 0xFFCCFBF1,
            icon = Icons.Filled.LocationCity,
            badgeEmoji = "🏫",
            startId = 461,
            rawWords = listOf(
                RawWord("School", "/skuːl/", "A place where children go every day to learn with teachers and classmates.", "We learn reading, math, art, and science at our school.", "school,building", "🏫"),
                RawWord("Hospital", "/ˈhɒs.pɪ.təl/", "A large building where doctors and nurses care for sick or injured people.", "Doctors and nurses work around the clock at the city hospital.", "hospital,building", "🏥"),
                RawWord("Library", "/ˈlaɪ.brɛr.i/", "A quiet building filled with thousands of books that anyone can borrow and read.", "We borrowed three picture books from our neighborhood library.", "library,books", "📚"),
                RawWord("Park", "/pɑːrk/", "A public green area in a town with trees, grass, benches, and walking paths.", "Families gathered in the sunny park for a weekend picnic.", "city,park", "🌳"),
                RawWord("Museum", "/mjuːˈziː.əm/", "A building where fascinating objects of science, art, or history are displayed.", "We saw a giant dinosaur skeleton at the natural history museum.", "museum,exhibit", "🏛️"),
                RawWord("Bakery", "/ˈbeɪ.kər.i/", "A shop where fresh bread, muffins, pastries, and cakes are baked and sold.", "Warm cinnamon rolls were displayed in the bakery window.", "bakery,pastry", "🥐"),
                RawWord("Supermarket", "/ˈsuː.pərˌmɑːr.kɪt/", "A large grocery store with aisles of fruits, vegetables, milk, and household items.", "We pushed the shopping cart down the fruit aisle at the supermarket.", "supermarket,grocery", "🛒"),
                RawWord("Restaurant", "/ˈrɛs.tə.rɒnt/", "A place where chefs cook meals and servers bring food to your table.", "Our family celebrated Grandma's birthday at a cozy Italian restaurant.", "restaurant,dining", "🍽️"),
                RawWord("Fire Station", "/ˈfaɪər ˌsteɪ.ʃən/", "The building where firefighters and fire trucks stay ready for emergencies.", "The big red doors of the fire station opened for the fire truck.", "firestation,firetruck", "🚒"),
                RawWord("Post Office", "/ˈpoʊst ˌɒf.ɪs/", "A town building where you buy stamps and mail letters or packages.", "We went to the post office to mail a package to our cousins.", "postoffice,mail", "🏤"),
                RawWord("Train Station", "/ˈtreɪn ˌsteɪ.ʃən/", "A place with platforms where trains stop for passengers to get on and off.", "Passengers waited on the platform at the busy train station.", "trainstation,platform", "🚉"),
                RawWord("Airport", "/ˈɛər.pɔːrt/", "A large place with runways where airplanes take off and land.", "We watched airplanes take off from the big windows at the airport.", "airport,airplane", "🛫"),
                RawWord("Zoo", "/zuː/", "A park where animals from around the world live and are cared for.", "At the zoo, we watched the giraffes and elephants eating lunch.", "zoo,animals", "🦁"),
                RawWord("Aquarium", "/əˈkwɛər.i.əm/", "A place with giant glass tanks where visitors can see fish, sharks, and sea turtles.", "Blue light glowed through the big underwater tunnel at the aquarium.", "aquarium,fish", "🐠"),
                RawWord("Playground", "/ˈpleɪ.ɡraʊnd/", "An outdoor play area for children with swings, slides, and climbing frames.", "The kids took turns going down the tall slide at the playground.", "playground,slide", "🛝"),
                RawWord("Theater", "/ˈθɪə.tər/", "A building with rows of seats and a stage where plays, concerts, or movies are shown.", "The red velvet curtains opened on the stage at the theater.", "theater,stage", "🎭"),
                RawWord("Pharmacy", "/ˈfɑːr.mə.si/", "A health shop where a pharmacist prepares medicine and bandages.", "Mom picked up vitamins and bandages at the neighborhood pharmacy.", "pharmacy,health", "💊"),
                RawWord("Bank", "/bæŋk/", "A safe building where people keep and save their money.", "Saving coins in a piggy bank teaches you how a real bank works.", "bank,building", "🏦"),
                RawWord("Bridge", "/brɪdʒ/", "A strong structure built over a river, valley, or road so people and cars can cross.", "The suspension bridge stretched all the way across the wide river.", "bridge,river", "🌉"),
                RawWord("Castle", "/ˈkæs.əl/", "A large historic stone building with high towers and walls built long ago.", "A stone castle stood on the green hill overlooking the village.", "castle,towers", "🏰")
            )
        ),

        // Category 34: Opposites (IDs 481..500)
        buildCategory(
            id = "opposites",
            index = 34,
            title = "Opposites",
            subtitle = "Comparing size, speed, temperature & feel",
            accentHex = 0xFF4F46E5,
            containerHex = 0xFFE0E7FF,
            icon = Icons.AutoMirrored.Filled.CompareArrows,
            badgeEmoji = "⚖️",
            startId = 481,
            rawWords = listOf(
                RawWord("Big", "/bɪɡ/", "Large in size, height, or amount—the opposite of small.", "An elephant is a very big animal compared to a mouse.", "big,elephant", "🐘"),
                RawWord("Small", "/smɔːl/", "Little in size—the opposite of big.", "A tiny ladybug is so small it can sit on your fingertip.", "small,ladybug", "🐞"),
                RawWord("Tall", "/tɔːl/", "Having great height from bottom to top—the opposite of short.", "Redwood trees and giraffes are very tall.", "tall,giraffe", "🦒"),
                RawWord("Short", "/ʃɔːrt/", "Measuring a small distance from end to end or bottom to top—the opposite of tall.", "The little puppy has short legs and floppy ears.", "short,puppy", "🐕"),
                RawWord("Fast", "/fæst/", "Moving at high speed—the opposite of slow.", "A cheetah and a race car are both very fast.", "fast,cheetah", "🐆"),
                RawWord("Slow", "/sloʊ/", "Moving at a low speed without hurrying—the opposite of fast.", "A garden snail and a tortoise move at a slow pace.", "slow,snail", "🐢"),
                RawWord("Hot", "/hɒt/", "Having a high, warm temperature—the opposite of cold.", "A cup of cocoa is hot, so blow on it gently before sipping.", "hot,sun", "☀️"),
                RawWord("Cold", "/koʊld/", "Having a low, chilly temperature—the opposite of hot.", "Snowflakes and ice cubes feel very cold to touch.", "cold,ice", "❄️"),
                RawWord("Heavy", "/ˈhɛv.i/", "Having great weight and hard to lift—the opposite of light.", "A large rock is heavy, while a feather is light.", "heavy,boulder", "🪨"),
                RawWord("Light", "/laɪt/", "Weighing very little and easy to lift—the opposite of heavy.", "A white bird feather is so light it floats on the breeze.", "feather,light", "🪶"),
                RawWord("Loud", "/laʊd/", "Making a strong, powerful sound that is easy to hear—the opposite of quiet.", "Thunder and marching band drums make a loud sound.", "drums,loud", "🔊"),
                RawWord("Quiet", "/ˈkwaɪ.ət/", "Making very little or no noise—the opposite of loud.", "Everyone spoke in a quiet whisper inside the library.", "quiet,library", "🤫"),
                RawWord("Clean", "/kliːn/", "Free from dirt, dust, or marks—the opposite of messy.", "After washing with soap and water, his hands were squeaky clean.", "clean,towels", "✨"),
                RawWord("Messy", "/ˈmɛs.i/", "Untidy or scattered around—the opposite of neat and clean.", "After finger painting, the art table looked colorful and messy.", "paint,splatter", "🎨"),
                RawWord("Soft", "/sɒft/", "Gentle and smooth to touch, not firm or stiff—the opposite of hard.", "Kittens, pillows, and cotton clouds feel wonderfully soft.", "soft,cotton", "☁️"),
                RawWord("Hard", "/hɑːrd/", "Solid, firm, and not easy to bend or press—the opposite of soft.", "Rocks, seashells, and wooden blocks have a hard surface.", "hard,stone", "💎"),
                RawWord("Wet", "/wɛt/", "Covered or soaked with water—the opposite of dry.", "Jumping in rain puddles made our boots completely wet.", "wet,raindrops", "💧"),
                RawWord("Dry", "/draɪ/", "Free from water or moisture—the opposite of wet.", "A warm towel and sunny desert sand are both dry.", "dry,desert", "🏜️"),
                RawWord("Bright", "/braɪt/", "Shining with lots of light or vivid color—the opposite of dark.", "The noon sun is so bright that we wear sunglasses outside.", "bright,sunlight", "🌟"),
                RawWord("Dark", "/dɑːrk/", "Having little or no light, like the sky at night—the opposite of bright.", "When the sun sets, the sky turns dark and the stars appear.", "dark,nightsky", "🌌")
            )
        ),

        // Category 35: Road Signs (IDs 521..540)
        buildCategory(
            id = "road_signs",
            index = 35,
            title = "Road Signs",
            subtitle = "Traffic signals, street signs & safety rules",
            accentHex = 0xFFDC2626,
            containerHex = 0xFFFEE2E2,
            icon = Icons.Filled.Traffic,
            badgeEmoji = "🛑",
            startId = 521,
            rawWords = listOf(
                RawWord("Stop Sign", "/stɒp saɪn/", "A red eight-sided street sign telling drivers and cyclists to come to a full stop.", "The school bus came to a complete halt at the red stop sign.", "stop,sign", "🛑"),
                RawWord("Yield Sign", "/jiːld saɪn/", "An upside-down triangle sign meaning slow down and let other traffic go first.", "Drivers wait safely at the yield sign until the road is clear.", "yield,sign", "🔻"),
                RawWord("Traffic Light", "/ˈtræf.ɪk laɪt/", "A tall street signal with red, yellow, and green lights that guide cars and walkers.", "When the traffic light turns green, cars may safely move forward.", "traffic,light", "🚦"),
                RawWord("Crosswalk", "/ˈkrɒs.wɔːk/", "White painted stripes and a street sign showing a safe place for people to walk across.", "Look left and right before stepping onto the striped crosswalk.", "crosswalk,pedestrian", "🚸"),
                RawWord("School Zone", "/skuːl zoʊn/", "A bright sign near a school reminding drivers to drive slowly and watch for kids.", "Cars slow down in the school zone while students walk to class.", "school,zone", "🏫"),
                RawWord("One Way", "/wʌn weɪ/", "A rectangular sign with an arrow showing traffic travels in only one direction.", "All cars on this street drive left because it is a one way street.", "one,way", "➡️"),
                RawWord("No Entry", "/noʊ ˈɛn.tri/", "A red circle sign with a white bar warning drivers not to enter a road.", "We turned onto another street when we saw the no entry sign.", "no,entry", "⛔"),
                RawWord("Speed Limit", "/spiːd ˈlɪm.ɪt/", "A sign showing the fastest safe speed cars are allowed to travel on that road.", "Check the speed limit sign so you never drive too fast.", "speed,limit", "⭕"),
                RawWord("Turn Left", "/tɜːrn lɛft/", "A blue directional sign with an arrow guiding traffic to curve to the left.", "Follow the turn left sign at the corner to reach the park.", "turn,left", "⬅️"),
                RawWord("Turn Right", "/tɜːrn raɪt/", "A blue directional sign with an arrow guiding traffic to curve to the right.", "Dad used his blinker after seeing the turn right sign.", "turn,right", "➡️"),
                RawWord("Roundabout", "/ˈraʊnd.ə.baʊt/", "A sign with circling arrows warning of a circular road junction where cars go around.", "Cars drive slowly in a circle through the roundabout.", "roundabout,traffic", "🔄"),
                RawWord("Bike Lane", "/baɪk leɪn/", "A blue sign with a bicycle symbol marking a special path just for riders.", "Always wear a helmet and ride inside the marked bike lane.", "bike,lane", "🚲"),
                RawWord("Parking", "/ˈpɑːr.kɪŋ/", "A blue square sign with a white letter P showing where cars may park.", "We found a shady spot right next to the blue parking sign.", "parking,sign", "🅿️"),
                RawWord("Railroad Crossing", "/ˈreɪl.roʊd ˈkrɒs.ɪŋ/", "A round yellow warning sign showing train tracks cross the road ahead.", "Stop and listen for train bells at the railroad crossing.", "railroad,crossing", "🚆"),
                RawWord("Hospital", "/ˈhɒs.pɪ.təl/", "A blue square sign with a large white H pointing the way to nearby medical care.", "The white H on the blue sign points straight toward the hospital.", "hospital,sign", "🏥"),
                RawWord("No U-Turn", "/noʊ ˈjuː tɜːrn/", "A round sign with a red slash showing drivers must not turn all the way around.", "Because of the no U-turn sign, drivers continue straight ahead.", "no,uturn", "🚫"),
                RawWord("No Parking", "/noʊ ˈpɑːr.kɪŋ/", "A red circle with a crossed-out letter P meaning cars cannot stop and park there.", "Keep the fire lane clear wherever you see a no parking sign.", "no,parking", "🚭"),
                RawWord("Speed Bump", "/spiːd bʌmp/", "A yellow diamond sign warning of a raised bump in the road that slows cars down.", "Cars gently roll over the speed bump near the playground.", "speed,bump", "⚠️"),
                RawWord("Road Work", "/roʊd wɜːrk/", "An orange diamond sign with a safety cone warning that workers are fixing the street.", "Orange cones and a road work sign protect workers repairing the street.", "road,work", "🚧"),
                RawWord("Slippery Road", "/ˈslɪp.ər.i roʊd/", "A yellow diamond sign showing wavy tire marks to warn that rain or ice makes roads slick.", "Drive extra carefully past a slippery road sign after heavy rain.", "slippery,road", "⚠️")
            )
        ),

        // Category 36: Hazard Signs (IDs 541..560)
        buildCategory(
            id = "hazard_signs",
            index = 36,
            title = "Hazard Signs",
            subtitle = "Danger, toxic, flammable & safety warnings",
            accentHex = 0xFFD97706,
            containerHex = 0xFFFEF3C7,
            icon = Icons.Filled.Warning,
            badgeEmoji = "⚠️",
            startId = 541,
            rawWords = listOf(
                RawWord("Danger", "/ˈdeɪn.dʒər/", "A bold yellow triangle with an exclamation mark warning you to stay away from harm.", "A bright yellow danger sign warns people to stay safely behind the fence.", "danger,warning", "⚠️"),
                RawWord("Toxic", "/ˈtɒk.sɪk/", "A skull-and-crossbones symbol warning that a substance is poisonous if touched or swallowed.", "Never open bottles marked with a toxic warning symbol.", "toxic,hazard", "☠️"),
                RawWord("Flammable", "/ˈflæm.ə.bəl/", "A bright flame symbol warning that a material can catch fire very easily.", "Keep sparks and matches far away from anything marked flammable.", "flammable,fire", "🔥"),
                RawWord("High Voltage", "/haɪ ˈvoʊl.tɪdʒ/", "A lightning bolt triangle warning of strong, dangerous electricity nearby.", "Stay outside power boxes marked with a high voltage lightning bolt.", "high,voltage", "⚡"),
                RawWord("Biohazard", "/ˌbaɪ.oʊˈhæz.ərd/", "A three-ring symbol marking medical waste or germs that must be handled safely.", "Science labs place used swabs inside bins marked with a biohazard sign.", "biohazard,symbol", "☣️"),
                RawWord("Radiation", "/ˌreɪ.diˈeɪ.ʃən/", "A yellow three-blade trefoil sign warning of invisible energy rays like X-rays.", "Hospital X-ray rooms display a radiation warning sign on the door.", "radiation,warning", "☢️"),
                RawWord("Explosive", "/ɪkˈsploʊ.sɪv/", "An orange bursting-star diamond warning that materials could burst with loud force.", "Fireworks storage boxes carry a bright orange explosive warning label.", "explosive,hazard", "💥"),
                RawWord("Corrosive", "/kəˈroʊ.sɪv/", "A warning symbol with droplets showing strong liquids that can burn skin or metal.", "Scientists wear gloves when working near bottles with a corrosive label.", "corrosive,acid", "🧪"),
                RawWord("Hot Surface", "/hɒt ˈsɜːr.fɪs/", "A triangle with wavy heat lines warning not to touch something burning hot.", "Wait for the oven door to cool whenever you see a hot surface sign.", "hot,surface", "♨️"),
                RawWord("Slippery Floor", "/ˈslɪp.ər.i flɔːr/", "A yellow cone or triangle showing a falling figure to warn of wet floors.", "Walk slowly around the slippery floor sign after mopping.", "wet,floor", "⚠️"),
                RawWord("Poison", "/ˈpɔɪ.zən/", "A warning mark showing a chemical is harmful or deadly if eaten or drunk.", "Cleaning sprays stay locked on high shelves because they carry a poison mark.", "poison,bottle", "☠️"),
                RawWord("Do Not Touch", "/duː nɒt tʌtʃ/", "A red circle with a slash over a hand telling everyone to keep hands off.", "Museum displays have a do not touch sign to protect fragile art.", "do,not,touch", "🚫"),
                RawWord("No Smoking", "/noʊ ˈsmoʊ.kɪŋ/", "A red slashed circle sign showing that smoking is not allowed in this place.", "Parks, schools, and airplanes post no smoking signs for clean air.", "no,smoking", "🚭"),
                RawWord("Fragile", "/ˈfrædʒ.aɪl/", "A cracked glass symbol on a box warning movers to handle delicate items gently.", "Put a fragile sticker on packages carrying glass bowls.", "fragile,glass", "📦"),
                RawWord("Keep Dry", "/kiːp draɪ/", "A blue umbrella icon on packages showing items must stay protected from rain.", "Mail carriers keep boxes marked keep dry out of rain puddles.", "keep,dry", "☂️"),
                RawWord("Laser Hazard", "/ˈleɪ.zər ˈhæz.ərd/", "A starburst triangle warning that strong laser light beams are in use.", "Wear special safety goggles inside rooms showing a laser hazard sign.", "laser,hazard", "🚨"),
                RawWord("Magnetic Field", "/mæɡˈnɛt.ɪk fiːld/", "A triangle with a magnet warning that powerful magnets can pull metal objects.", "Remove watches and coins before entering a magnetic field room.", "magnetic,field", "🧲"),
                RawWord("Hard Hat Area", "/hɑːrd hæt ˈɛər.i.ə/", "A blue circle with a helmet reminding workers and visitors to protect their heads.", "Everyone puts on a helmet inside the hard hat area at the building site.", "hard,hat", "⛑️"),
                RawWord("Emergency Exit", "/ɪˈmɜːr.dʒən.si ˈɛɡ.zɪt/", "A bright green sign with a running figure showing the quickest way safely outside.", "Always notice the glowing green emergency exit sign in theaters and schools.", "emergency,exit", "🚪"),
                RawWord("First Aid", "/fɜːrst eɪd/", "A green sign with a white cross marking where bandages and medical help are kept.", "The school nurse keeps bandages inside the box marked first aid.", "first,aid", "🩹")
            )
        )
    )
}
