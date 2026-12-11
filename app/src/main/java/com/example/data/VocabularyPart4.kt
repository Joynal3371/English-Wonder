package com.example.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.DirectionsRun
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.EmojiEmotions
import androidx.compose.material.icons.filled.FormatListNumbered
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.RocketLaunch
import com.example.model.WordCategory
import com.example.model.WordItem

object VocabularyPart4 {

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
        // Category 22: Space (IDs 301..320)
        buildCategory(
            id = "space",
            index = 22,
            title = "Space",
            subtitle = "Planets, galaxies & space exploration",
            accentHex = 0xFF4338CA,
            containerHex = 0xFFE0E7FF,
            icon = Icons.Filled.RocketLaunch,
            badgeEmoji = "🪐",
            startId = 301,
            rawWords = listOf(
                RawWord("Planet", "/ˈplæn.ɪt/", "A large round world in space that travels in an orbit around a star.", "Eight planets travel around the sun in our solar system.", "planet,space", "🪐"),
                RawWord("Earth", "/ɜːrθ/", "Our home planet, covered with blue oceans, green continents, and white clouds.", "From space, planet Earth looks like a bright blue marble.", "planet,earth", "🌍"),
                RawWord("Mars", "/mɑːrz/", "The fourth planet from the sun, known as the Red Planet because of its rusty soil.", "Robotic rovers explore the rocky red surface of Mars.", "mars,planet", "🔴"),
                RawWord("Jupiter", "/ˈdʒuː.pɪ.tər/", "The largest planet in our solar system, famous for its swirling clouds.", "Giant Jupiter is so big that all other planets could fit inside it.", "jupiter,space", "🪐"),
                RawWord("Saturn", "/ˈsæt.ərn/", "A large golden gas planet surrounded by bright, icy rings.", "Through a telescope, you can see the beautiful rings of Saturn.", "saturn,rings", "🪐"),
                RawWord("Telescope", "/ˈtɛl.ɪ.skoʊp/", "An optical tube with lenses or mirrors used to look at distant stars and planets.", "We pointed our telescope at the moon to see its craters.", "telescope,astronomy", "🔭"),
                RawWord("Astronaut", "/ˈæs.trə.nɔːt/", "A trained explorer who travels in a spacecraft into outer space.", "The astronaut wore a white spacesuit while floating in space.", "astronaut,space", "🧑‍🚀"),
                RawWord("Spaceship", "/ˈspeɪs.ʃɪp/", "A vehicle built to carry astronauts and equipment through outer space.", "The spaceship docked safely with the orbiting station.", "spaceship,spacecraft", "🚀"),
                RawWord("Galaxy", "/ˈɡæl.ək.si/", "A huge system of billions of stars, dust, and gas held together by gravity.", "Our solar system is part of the spiral Milky Way galaxy.", "galaxy,cosmos", "🌌"),
                RawWord("Comet", "/ˈkɒm.ɪt/", "An icy space object that grows a bright glowing tail when it passes near the sun.", "A bright comet streaked across the night sky.", "comet,space", "☄️"),
                RawWord("Meteor", "/ˈmiː.ti.ər/", "A streak of light in the sky caused by a tiny space rock burning up in the air.", "We saw a fast meteor—also called a shooting star!", "meteor,nightsky", "🌠"),
                RawWord("Asteroid", "/ˈæs.tə.rɔɪd/", "A rocky object that orbits the sun, mostly between Mars and Jupiter.", "Millions of rocky asteroids orbit in the asteroid belt.", "asteroid,space", "🪨"),
                RawWord("Satellite", "/ˈsæt.əl.aɪt/", "A machine launched into orbit around Earth to help with weather and maps.", "Weather satellites take pictures of clouds from high above Earth.", "satellite,orbit", "🛰️"),
                RawWord("Crater", "/ˈkreɪ.tər/", "A bowl-shaped dent on the surface of a moon or planet.", "The moon's surface is covered with round craters.", "moon,crater", "🌑"),
                RawWord("Orbit", "/ˈɔːr.bɪt/", "The curved path that a planet or moon follows around another object in space.", "It takes Earth one whole year to complete its orbit around the sun.", "solar,system", "💫"),
                RawWord("Nebula", "/ˈnɛb.jʊ.lə/", "A giant colorful cloud of glowing gas and dust in space where new stars form.", "The space telescope captured a picture of a colorful nebula.", "nebula,space", "🌌"),
                RawWord("Eclipse", "/ɪˈklɪps/", "An event when the moon passes between the sun and Earth, casting a shadow.", "We wore special safety glasses to watch the solar eclipse.", "solar,eclipse", "🌒"),
                RawWord("Space Station", "/ˈspeɪs ˌsteɪ.ʃən/", "A large science laboratory in orbit where astronauts live and work.", "Astronauts grow plants and do experiments on the space station.", "spacestation,orbit", "🛰️"),
                RawWord("Moon Rover", "/ˈmuːn ˌroʊ.vər/", "A wheeled vehicle built to drive across the rocky surface of the moon.", "The moon rover rolled over dust and rocks to collect samples.", "rover,space", "🚜"),
                RawWord("Constellation", "/ˌkɒn.stəˈleɪ.ʃən/", "A group of stars in the night sky that forms an imaginary picture or pattern.", "The Big Dipper is a famous pattern of stars in a constellation.", "constellation,stars", "✨")
            )
        ),

        // Category 23: Colors (IDs 321..330)
        buildCategory(
            id = "colors",
            index = 23,
            title = "Colors",
            subtitle = "Bright shades all around us",
            accentHex = 0xFFD946EF,
            containerHex = 0xFFFAE8FF,
            icon = Icons.Filled.Palette,
            badgeEmoji = "🎨",
            startId = 321,
            rawWords = listOf(
                RawWord("Red", "/rɛd/", "The warm bright color of ripe strawberries, apples, and fire trucks.", "She painted a bright red ladybug on a green leaf.", "red,paint", "🔴"),
                RawWord("Blue", "/bluː/", "The cool calm color of a clear daytime sky and the deep ocean.", "The clear summer sky was a bright shade of blue.", "blue,color", "🔵"),
                RawWord("Yellow", "/ˈjɛl.oʊ/", "The bright sunny color of lemons, sunflowers, and ripe bananas.", "Bright yellow daffodils bloomed in the spring sunshine.", "yellow,sunflower", "🟡"),
                RawWord("Green", "/ɡriːn/", "The fresh color of grass, tree leaves, emeralds, and frogs.", "Mixing yellow paint and blue paint makes the color green.", "green,leaves", "🟢"),
                RawWord("Orange Color", "/ˈɒr.ɪndʒ/", "A warm lively color between red and yellow, like pumpkins and carrots.", "The sunset painted the clouds in shades of warm orange.", "orange,autumn", "🟠"),
                RawWord("Purple", "/ˈpɜːr.pəl/", "A rich color made by mixing red and blue, like grapes and lavender.", "Fields of fragrant lavender glowed with a soft purple color.", "purple,lavender", "🟣"),
                RawWord("Pink", "/pɪŋk/", "A soft light shade of red, like cherry blossoms and flamingos.", "Pink cherry blossoms covered the park trees in spring.", "pink,blossom", "🌸"),
                RawWord("Brown", "/braʊn/", "The earthy color of tree bark, soil, chocolate, and acorns.", "The squirrel hid a brown acorn under the oak tree.", "brown,wood", "🟤"),
                RawWord("Black", "/blæk/", "The darkest color, like the night sky or a chalkboard.", "White stars shine brightly against the black night sky.", "black,night", "⚫"),
                RawWord("White", "/waɪt/", "The lightest color, like fresh snow, milk, and fluffy clouds.", "Fresh white snow covered the rooftops in winter.", "white,snow", "⚪")
            )
        ),

        // Category 24: Shapes (IDs 331..340)
        buildCategory(
            id = "shapes",
            index = 24,
            title = "Shapes",
            subtitle = "Circles, stars & fun geometry",
            accentHex = 0xFF7C3AED,
            containerHex = 0xFFEDE9FE,
            icon = Icons.Filled.Category,
            badgeEmoji = "🔺",
            startId = 331,
            rawWords = listOf(
                RawWord("Circle", "/ˈsɜːr.kəl/", "A perfectly round flat shape with no corners, like a wheel or coin.", "The full moon and a bicycle wheel are shaped like a circle.", "circle,geometry", "⭕"),
                RawWord("Square", "/skwɛər/", "A flat shape with four equal straight sides and four right corners.", "A checkerboard is made of many small black and white squares.", "square,blocks", "🟦"),
                RawWord("Triangle", "/ˈtraɪ.æŋ.ɡəl/", "A flat shape with three straight sides and three pointed corners.", "A slice of pizza and a sailboat sail are shaped like a triangle.", "triangle,shape", "🔺"),
                RawWord("Rectangle", "/ˈrɛk.tæŋ.ɡəl/", "A four-sided shape with four right corners where opposite sides are equal.", "Doors, books, and notebooks are usually shaped like a rectangle.", "rectangle,frame", "▭"),
                RawWord("Star Shape", "/stɑːr/", "A shape with five or more points reaching outward from the center.", "She placed a shiny gold star shape at the top of her drawing.", "gold,star", "⭐"),
                RawWord("Heart Shape", "/hɑːrt/", "A symbol of love and kindness with two rounded curves at the top and a point below.", "He drew a red heart shape on the greeting card for his mom.", "heart,shape", "❤️"),
                RawWord("Diamond", "/ˈdaɪ.mənd/", "A four-sided shape standing on one point, like a flying kite.", "The colorful kite in the sky had the shape of a diamond.", "kite,diamond", "🔷"),
                RawWord("Oval", "/ˈoʊ.vəl/", "A smooth rounded shape stretched out like an egg.", "An egg and a running track both have an oval shape.", "oval,egg", "🥚"),
                RawWord("Hexagon", "/ˈhɛk.sə.ɡɒn/", "A flat shape with six equal straight sides and six corners.", "Bees build every cell of their honeycomb in a neat hexagon.", "honeycomb,hexagon", "⬢"),
                RawWord("Cube", "/kjuːb/", "A solid 3D block shape with six equal square faces.", "Wooden alphabet blocks and ice cubes are shaped like a cube.", "cube,blocks", "🧊")
            )
        ),

        // Category 25: Numbers (IDs 341..354)
        buildCategory(
            id = "numbers",
            index = 25,
            title = "Numbers",
            subtitle = "Counting from zero to one hundred",
            accentHex = 0xFF0284C7,
            containerHex = 0xFFE0F2FE,
            icon = Icons.Filled.FormatListNumbered,
            badgeEmoji = "🔢",
            startId = 341,
            rawWords = listOf(
                RawWord("One", "/wʌn/", "The very first counting number (1), representing a single item.", "There is one bright sun shining in our sky.", "number,one", "1️⃣"),
                RawWord("Two", "/tuː/", "The number after one (2), representing a pair of things.", "A bicycle has two round wheels.", "number,two", "2️⃣"),
                RawWord("Three", "/θriː/", "The number after two (3), like the three sides of a triangle.", "A traffic light has three colors: red, yellow, and green.", "number,three", "3️⃣"),
                RawWord("Four", "/fɔːr/", "The number after three (4), like the four legs of a chair or dog.", "A square has four equal sides and four corners.", "number,four", "4️⃣"),
                RawWord("Five", "/faɪv/", "The number after four (5); you have five fingers on each hand.", "Give your friend a high five with all five fingers!", "high,five", "5️⃣"),
                RawWord("Six", "/sɪks/", "The number after five (6); ants and bees have six legs.", "Every insect, like a ladybug or bee, has six legs.", "dice,six", "6️⃣"),
                RawWord("Seven", "/ˈsɛv.ən/", "The number after six (7); there are seven days in a week.", "A rainbow has seven beautiful colors in the sky.", "rainbow,seven", "7️⃣"),
                RawWord("Eight", "/eɪt/", "The number after seven (8); an octopus has eight arms.", "An octopus swims with eight flexible arms.", "eight,blocks", "8️⃣"),
                RawWord("Nine", "/naɪn/", "The number after eight (9), just one less than ten.", "Nine players take the field on a baseball team.", "number,nine", "9️⃣"),
                RawWord("Ten", "/tɛn/", "The number after nine (10); you have ten fingers on both hands together.", "Count all ten toes on your two feet!", "ten,counting", "🔟"),
                RawWord("Twenty", "/ˈtwɛn.ti/", "The number equal to two tens (20).", "There are twenty words to discover in every category.", "twenty,numbers", "20"),
                RawWord("Fifty", "/ˈfɪf.ti/", "The number equal to five tens (50), halfway to one hundred.", "Fifty is halfway between zero and one hundred.", "fifty,numbers", "50"),
                RawWord("Hundred", "/ˈhʌn.drəd/", "The number equal to ten tens (100).", "One hundred pennies equal one whole dollar.", "hundred,math", "💯"),
                RawWord("Zero", "/ˈzɪər.oʊ/", "The number (0) that means none or nothing at all.", "When all the cookies are eaten, zero cookies remain on the plate.", "zero,math", "0️⃣")
            )
        ),

        // Category 26: Math (IDs 355..360)
        buildCategory(
            id = "math",
            index = 26,
            title = "Math",
            subtitle = "Adding, subtracting & equal parts",
            accentHex = 0xFF0F766E,
            containerHex = 0xFFCCFBF1,
            icon = Icons.Filled.Calculate,
            badgeEmoji = "➕",
            startId = 355,
            rawWords = listOf(
                RawWord("Plus", "/plʌs/", "The math word and symbol (+) for adding numbers together.", "Two apples plus three apples equals five apples.", "addition,math", "➕"),
                RawWord("Minus", "/ˈmaɪ.nəs/", "The math word and symbol (-) for taking one number away from another.", "Five birds minus two birds leaves three birds on the branch.", "subtraction,math", "➖"),
                RawWord("Equal", "/ˈiː.kwəl/", "Having the exact same amount, size, or value (=).", "Four plus four is equal to eight.", "balance,math", "🟰"),
                RawWord("Half", "/hæf/", "One of two equal parts when something is divided down the middle.", "We cut the juicy apple in half so we could share it.", "half,orange", "½"),
                RawWord("Pair", "/pɛər/", "Two matching things that belong together, like shoes or gloves.", "Remember to put on a warm pair of socks before going outside.", "pair,shoes", "👟"),
                RawWord("Dozen", "/ˈdʌz.ən/", "A group or set of twelve items.", "We bought a carton with a dozen fresh eggs from the farm.", "dozen,eggs", "🥚")
            )
        ),

        // Category 27: Action Verbs (IDs 361..380)
        buildCategory(
            id = "action_verbs",
            index = 27,
            title = "Action Verbs",
            subtitle = "Everyday actions we do & play",
            accentHex = 0xFFEA580C,
            containerHex = 0xFFFFEDD5,
            icon = Icons.AutoMirrored.Filled.DirectionsRun,
            badgeEmoji = "🏃",
            startId = 361,
            rawWords = listOf(
                RawWord("Run", "/rʌn/", "To move quickly on your feet, faster than walking.", "The children love to run across the grassy soccer field.", "kids,running", "🏃"),
                RawWord("Walk", "/wɔːk/", "To move forward at a steady pace by placing one foot in front of the other.", "We go for a peaceful walk in the park every evening.", "walking,park", "🚶"),
                RawWord("Jump", "/dʒʌmp/", "To push yourself off the ground into the air using your legs and feet.", "How high can you jump over the skipping rope?", "jumping,joy", "🤸"),
                RawWord("Swim", "/swɪm/", "To move through water by using your arms and legs.", "Fish and dolphins swim effortlessly through the ocean.", "swimming,pool", "🏊"),
                RawWord("Read", "/riːd/", "To look at written words and understand the story or information.", "We read an exciting chapter of our adventure book every night.", "child,reading", "📖"),
                RawWord("Write", "/raɪt/", "To form letters, words, and sentences on paper with a pencil or pen.", "She learned to write her name neatly at the top of the page.", "writing,notebook", "✍️"),
                RawWord("Draw", "/drɔː/", "To make a picture using pencils, crayons, or markers.", "He likes to draw pictures of dinosaurs and spaceships.", "drawing,art", "🎨"),
                RawWord("Sing", "/sɪŋ/", "To make musical sounds and melodies with your voice.", "Everyone joined in to sing the happy birthday song.", "singing,music", "🎤"),
                RawWord("Dance", "/dæns/", "To move your body rhythmically in time with music.", "The kids started to dance as soon as the cheerful music played.", "dancing,kids", "💃"),
                RawWord("Sleep", "/sliːp/", "To rest your body and mind at night with your eyes closed.", "A good night's sleep gives you energy for tomorrow.", "sleeping,child", "😴"),
                RawWord("Eat", "/iːt/", "To chew and swallow food to give your body energy.", "Wash your hands with soap before you sit down to eat lunch.", "eating,lunch", "🍽️"),
                RawWord("Drink", "/drɪŋk/", "To take water, milk, or juice into your mouth and swallow it.", "Remember to drink cool water after playing sports outside.", "drinking,water", "🥤"),
                RawWord("Climb", "/klaɪm/", "To go upward using your hands and feet, such as up a ladder or climbing wall.", "She used both hands to climb safely up the playground ladder.", "climbing,playground", "🧗"),
                RawWord("Catch", "/kætʃ/", "To grab and hold a moving ball or object in your hands.", "Reach out both hands to catch the soft rubber ball!", "catching,ball", "🤾"),
                RawWord("Throw", "/θroʊ/", "To send a ball or object through the air with a motion of your arm.", "He learned to throw the baseball straight to his teammate.", "throwing,ball", "⚾"),
                RawWord("Laugh", "/læf/", "To make happy sounds with your voice when something is funny.", "The silly puppy made the whole family laugh out loud.", "laughing,kids", "😄"),
                RawWord("Smile", "/smaɪl/", "To turn up the corners of your mouth to show happiness and kindness.", "A warm smile is a friendly way to greet someone new.", "smiling,child", "😊"),
                RawWord("Listen", "/ˈlɪs.ən/", "To pay close attention to sounds, music, or someone speaking.", "Listen carefully to hear the raindrops tapping on the roof.", "listening,music", "🎧"),
                RawWord("Build", "/bɪld/", "To make or construct something by putting pieces together.", "They worked together to build a tall tower out of wooden blocks.", "building,blocks", "🧱"),
                RawWord("Fly", "/flaɪ/", "To move through the air using wings or inside an airplane.", "Birds flap their wings to fly high above the treetops.", "bird,flying", "🕊️")
            )
        ),

        // Category 28: Feelings (IDs 381..400)
        buildCategory(
            id = "feelings",
            index = 28,
            title = "Feelings",
            subtitle = "Expressing how we feel inside",
            accentHex = 0xFFE11D48,
            containerHex = 0xFFFFE4E6,
            icon = Icons.Filled.EmojiEmotions,
            badgeEmoji = "😊",
            startId = 381,
            rawWords = listOf(
                RawWord("Happy", "/ˈhæp.i/", "Feeling joyful, pleased, and glad inside.", "Playing in the sunny park with friends makes me feel happy.", "happy,child", "😊"),
                RawWord("Sad", "/sæd/", "Feeling unhappy or down when something disappointing happens.", "When a friend feels sad, a kind word can help cheer them up.", "comforting,friend", "😢"),
                RawWord("Excited", "/ɪkˈsaɪ.tɪd/", "Feeling full of eager enthusiasm for something fun that is happening.", "The students were excited for their field trip to the science museum.", "excited,kids", "🤩"),
                RawWord("Surprised", "/sərˈpraɪzd/", "Feeling wonder or amazement when something unexpected happens.", "He looked surprised when everyone shouted Happy Birthday!", "surprised,smile", "😮"),
                RawWord("Calm", "/kɑːm/", "Feeling peaceful, quiet, and relaxed without worry.", "Taking three slow deep breaths helps your body feel calm.", "calm,nature", "😌"),
                RawWord("Proud", "/praʊd/", "Feeling pleased and satisfied about something you worked hard to do.", "She felt proud when she finished reading her very first chapter book.", "proud,student", "🌟"),
                RawWord("Brave", "/breɪv/", "Showing courage and trying your best even when something feels new.", "He was brave on his first day at the new school.", "brave,kid", "🦁"),
                RawWord("Curious", "/ˈkjʊər.i.əs/", "Eager to ask questions, explore, and learn how things work.", "Curious scientists ask questions about stars, oceans, and plants.", "curious,magnifying", "🧐"),
                RawWord("Shy", "/ʃaɪ/", "Feeling quiet or bashful when meeting new people.", "It is normal to feel a little shy before making new friends.", "shy,child", "🙂"),
                RawWord("Tired", "/ˈtaɪərd/", "Needing rest or sleep after working hard or playing all day.", "After the long soccer game, the players felt tired and ready to rest.", "resting,child", "🥱"),
                RawWord("Sleepy", "/ˈsliː.pi/", "Feeling ready to close your eyes and drift off to sleep.", "Reading a quiet bedtime story made him feel cozy and sleepy.", "sleepy,bedtime", "😴"),
                RawWord("Silly", "/ˈsɪl.i/", "Playful, funny, and full of lighthearted giggles.", "We made silly faces in the mirror and laughed together.", "playful,kids", "🤪"),
                RawWord("Grateful", "/ˈɡreɪt.fəl/", "Feeling thankful and appreciative for kindness and good things.", "She felt grateful to her brother for helping her find her lost toy.", "thankful,hug", "🙏"),
                RawWord("Kind", "/kaɪnd/", "Being caring, helpful, and gentle toward other people and animals.", "Sharing your umbrella on a rainy day is a very kind thing to do.", "kindness,sharing", "💝"),
                RawWord("Friendly", "/ˈfrɛnd.li/", "Warm, welcoming, and pleasant toward others.", "The friendly librarian helped us find books about dinosaurs.", "friendly,wave", "👋"),
                RawWord("Confident", "/ˈkɒn.fɪ.dənt/", "Feeling sure of your abilities after practicing and learning.", "Practice helped her feel confident when playing the piano song.", "confident,child", "💪"),
                RawWord("Peaceful", "/ˈpiːs.fəl/", "Quiet, gentle, and free from noise or stress.", "Watching the sunset over the calm lake felt very peaceful.", "peaceful,sunset", "🕊️"),
                RawWord("Cheerful", "/ˈtʃɪər.fəl/", "Bright, sunny, and full of good spirits that lift others up.", "His cheerful greeting made everyone in the classroom smile.", "cheerful,smile", "😄"),
                RawWord("Thoughtful", "/ˈθɔːt.fəl/", "Thinking carefully about ideas or caring about what others need.", "Drawing a get-well card for a classmate is very thoughtful.", "thoughtful,drawing", "💭"),
                RawWord("Energetic", "/ˌɛn.ərˈdʒɛt.ɪk/", "Full of lively energy and ready to run, play, and explore.", "After a healthy breakfast, the kids felt energetic and ready for the day.", "energetic,jumping", "⚡")
            )
        )
    )
}
