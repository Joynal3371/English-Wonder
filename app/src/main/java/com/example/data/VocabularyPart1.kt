package com.example.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Agriculture
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.CrueltyFree
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.FlutterDash
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material.icons.filled.Water
import com.example.model.WordCategory
import com.example.model.WordItem

object VocabularyPart1 {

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
        // Category 1: Wild Animals (IDs 1..20)
        buildCategory(
            id = "wild_animals",
            index = 1,
            title = "Wild Animals",
            subtitle = "Jungle, savanna & forest creatures",
            accentHex = 0xFFD97706,
            containerHex = 0xFFFEF3C7,
            icon = Icons.Filled.Pets,
            badgeEmoji = "🦁",
            startId = 1,
            rawWords = listOf(
                RawWord("Lion", "/ˈlaɪ.ən/", "A large wild cat with a golden mane that lives in Africa.", "The lion rested in the warm savanna shade.", "lion,wildlife", "🦁"),
                RawWord("Elephant", "/ˈɛl.ɪ.fənt/", "The largest land animal, with big ears and a long trunk.", "The elephant sprayed cool water with its trunk.", "elephant,safari", "🐘"),
                RawWord("Giraffe", "/dʒɪˈrɑːf/", "A very tall African animal with a long neck and spots.", "The tall giraffe ate green leaves from the treetop.", "giraffe,wildlife", "🦒"),
                RawWord("Tiger", "/ˈtaɪ.ɡər/", "A large fierce wild cat with orange fur and black stripes.", "The striped tiger walked quietly through the jungle.", "tiger,animal", "🐯"),
                RawWord("Zebra", "/ˈziː.brə/", "An African wild horse with black and white stripes.", "Every zebra has its own unique pattern of stripes.", "zebra,safari", "🦓"),
                RawWord("Monkey", "/ˈmʌŋ.ki/", "A playful animal with a long tail that climbs trees.", "The clever monkey swung from branch to branch.", "monkey,jungle", "🐒"),
                RawWord("Kangaroo", "/ˌkæŋ.ɡəˈruː/", "An Australian animal that hops on strong back legs.", "The baby kangaroo stayed cozy inside its mother's pouch.", "kangaroo,australia", "🦘"),
                RawWord("Panda", "/ˈpæn.də/", "A gentle black-and-white bear that loves eating bamboo.", "The giant panda munched on fresh green bamboo stalks.", "panda,bamboo", "🐼"),
                RawWord("Bear", "/bɛər/", "A large heavy mammal with thick fur that loves berries and fish.", "The brown bear caught a fish in the mountain stream.", "brown,bear", "🐻"),
                RawWord("Wolf", "/wʊlf/", "A wild dog-like animal that lives and hunts in a pack.", "The gray wolf howled at the bright full moon.", "wolf,wildlife", "🐺"),
                RawWord("Fox", "/fɒks/", "A small wild animal with reddish fur and a bushy tail.", "The quick red fox trotted across the snowy field.", "red,fox", "🦊"),
                RawWord("Hippo", "/ˈhɪp.oʊ/", "A huge river animal that spends most of the day in water.", "The hippo cooled off in the muddy river all afternoon.", "hippopotamus,river", "🦛"),
                RawWord("Rhino", "/ˈraɪ.noʊ/", "A large thick-skinned animal with one or two horns on its nose.", "The strong rhino grazed peacefully on the grassy plain.", "rhinoceros,wildlife", "🦏"),
                RawWord("Crocodile", "/ˈkrɒk.ə.daɪl/", "A large reptile with long jaws and tough scaly skin.", "The crocodile floated near the riverbank like a log.", "crocodile,reptile", "🐊"),
                RawWord("Deer", "/dɪər/", "A graceful forest animal; males often grow branching antlers.", "A gentle deer stepped quietly through the misty woods.", "deer,forest", "🦌"),
                RawWord("Koala", "/koʊˈɑː.lə/", "Asmall gray Australian animal that sleeps in eucalyptus trees.", "The sleepy koala hugged the tree branch tightly.", "koala,australia", "🐨"),
                RawWord("Cheetah", "/ˈtʃiː.tə/", "The fastest land animal, covered in small black spots.", "A cheetah can sprint faster than any other land animal.", "cheetah,safari", "🐆"),
                RawWord("Gorilla", "/ɡəˈrɪl.ə/", "A very large, intelligent ape that lives in African forests.", "The gentle gorilla family gathered leaves for dinner.", "gorilla,ape", "🦍"),
                RawWord("Camel", "/ˈkæm.əl/", "A desert animal with one or two humps on its back.", "The camel walked steadily across the golden desert sand.", "camel,desert", "🐪"),
                RawWord("Sloth", "/slɔːθ/", "A slow-moving rainforest animal that hangs upside down in trees.", "The smiling sloth moved slowly along the mossy branch.", "sloth,rainforest", "🦥")
            )
        ),

        // Category 2: Farm Animals
        buildCategory(
            id = "farm_animals",
            index = 2,
            title = "Farm Animals",
            subtitle = "Helpful animals raised on the farm",
            accentHex = 0xFF16A34A,
            containerHex = 0xFFDCFCE7,
            icon = Icons.Filled.Agriculture,
            badgeEmoji = "🐮",
            startId = 21,
            rawWords = listOf(
                RawWord("Cow", "/kaʊ/", "A large farm animal that eats grass and gives us fresh milk.", "The black-and-white cow chewed grass in the meadow.", "dairy,cow", "🐮", explicitId = 23),
                RawWord("Horse", "/hɔːrs/", "A strong, fast animal that people can ride.", "The brown horse galloped across the green pasture.", "horse,meadow", "🐴", explicitId = 24),
                RawWord("Pig", "/pɪɡ/", "A pink farm animal with a curly tail and a flat snout.", "The happy pig rolled in the cool mud to stay comfortable.", "pig,farm", "🐷", explicitId = 25),
                RawWord("Sheep", "/ʃiːp/", "A farm animal with thick curly wool on its body.", "Warm winter sweaters are made from soft sheep wool.", "sheep,pasture", "🐑", explicitId = 26),
                RawWord("Goat", "/ɡoʊt/", "A lively farm animal with horns and a small beard.", "The curious mountain goat climbed up the rocky hill.", "goat,farm", "🐐", explicitId = 27),
                RawWord("Chicken", "/ˈtʃɪk.ɪn/", "A common farm bird that clucks and lays eggs.", "The farmer collected fresh eggs from the chicken coop.", "chicken,hen", "🐔", explicitId = 28),
                RawWord("Duck", "/dʌk/", "A water bird with webbed feet and a flat bill that quacks.", "The yellow duck paddled smoothly across the pond.", "duck,pond", "🦆", explicitId = 29),
                RawWord("Donkey", "/ˈdɒŋ.ki/", "A sturdy farm animal with long ears related to the horse.", "The patient donkey carried baskets along the village path.", "donkey,farm", "🫏", explicitId = 34),
                RawWord("Turkey", "/ˈtɜːr.ki/", "A large farm bird with fan-shaped tail feathers that gobbles.", "The turkey spread its big tail feathers in the barnyard.", "turkey,bird", "🦃", explicitId = 35),
                RawWord("Rooster", "/ˈruː.stər/", "A male chicken with a red comb that crows at sunrise.", "The rooster crowed loudly to wake up the whole farm.", "rooster,farm", "🐓", explicitId = 36),
                RawWord("Pony", "/ˈpoʊ.ni/", "A small horse that is gentle and great for children to ride.", "She brushed the pony's soft mane before the ride.", "pony,horse", "🐎", explicitId = 39),
                RawWord("Llama", "/ˈlɑː.mə/", "A furry South American animal with a long neck and soft wool.", "The gentle llama looked over the wooden farm fence.", "llama,animal", "🦙", explicitId = 40)
            )
        ),

        // Category 3: Pets
        buildCategory(
            id = "pets",
            index = 3,
            title = "Pets",
            subtitle = "Friendly animal companions at home",
            accentHex = 0xFF0D9488,
            containerHex = 0xFFCCFBF1,
            icon = Icons.Filled.CrueltyFree,
            badgeEmoji = "🐶",
            startId = 21,
            rawWords = listOf(
                RawWord("Dog", "/dɒɡ/", "A loyal four-legged pet that barks and wags its tail.", "Our friendly dog loves playing fetch in the park.", "dog,pet", "🐶", explicitId = 21),
                RawWord("Cat", "/kæt/", "A soft furry pet that purrs and catches mice.", "The sleepy cat curled up on the sunny windowsill.", "cat,kitten", "🐱", explicitId = 22),
                RawWord("Rabbit", "/ˈræb.ɪt/", "A small furry animal with long ears that hops and loves carrots.", "The fluffy white rabbit twitched its nose in the garden.", "rabbit,bunny", "🐰", explicitId = 30),
                RawWord("Hamster", "/ˈhæm.stər/", "A tiny furry pet with round cheeks that loves running on a wheel.", "The little hamster stuffed sunflower seeds into its cheeks.", "hamster,pet", "🐹", explicitId = 31),
                RawWord("Parrot", "/ˈpær.ət/", "A brightly colored tropical bird that can learn to copy words.", "The colorful parrot perched on a branch and said hello.", "parrot,macaw", "🦜", explicitId = 32),
                RawWord("Goldfish", "/ˈɡoʊld.fɪʃ/", "A small bright orange fish often kept in a glass bowl or tank.", "The shiny goldfish swam through the castle in its tank.", "goldfish,aquarium", "🐠", explicitId = 33),
                RawWord("Puppy", "/ˈpʌp.i/", "A young dog that is playful and full of energy.", "The little puppy chased a red ball across the lawn.", "puppy,dog", "🐕", explicitId = 37),
                RawWord("Kitten", "/ˈkɪt.ən/", "A young cat that loves chasing yarn and pouncing.", "The tiny kitten played with a ball of blue yarn.", "kitten,cat", "🐈", explicitId = 38)
            )
        ),

        // Category 4: Ocean Life (IDs 41..60)
        buildCategory(
            id = "ocean_life",
            index = 4,
            title = "Ocean Life",
            subtitle = "Amazing animals beneath the waves",
            accentHex = 0xFF0284C7,
            containerHex = 0xFFE0F2FE,
            icon = Icons.Filled.Water,
            badgeEmoji = "🐬",
            startId = 41,
            rawWords = listOf(
                RawWord("Dolphin", "/ˈdɒl.fɪn/", "A smart, friendly sea mammal that leaps out of the waves.", "A pod of dolphins jumped playfully beside our boat.", "dolphin,ocean", "🐬"),
                RawWord("Whale", "/weɪl/", "A giant ocean mammal that breathes air through a blowhole.", "The blue whale is the biggest animal on Earth.", "whale,ocean", "🐋"),
                RawWord("Shark", "/ʃɑːrk/", "A large fast ocean fish with sharp teeth and a dorsal fin.", "The shark glided swiftly through the deep blue sea.", "shark,underwater", "🦈"),
                RawWord("Octopus", "/ˈɒk.tə.pəs/", "A clever sea creature with a soft round body and eight arms.", "The octopus can change color to blend in with rocks.", "octopus,sea", "🐙"),
                RawWord("Starfish", "/ˈstɑːr.fɪʃ/", "A star-shaped sea animal with five arms that lives on the ocean floor.", "We spotted a bright orange starfish in the tide pool.", "starfish,beach", "⭐"),
                RawWord("Seahorse", "/ˈsiː.hɔːrs/", "A tiny upright fish with a head shaped like a little horse.", "The seahorse wrapped its curly tail around a piece of seagrass.", "seahorse,coral", "🌊"),
                RawWord("Crab", "/kræb/", "A sea animal with a hard shell and two strong pincers that walks sideways.", "A little red crab scurried sideways across the wet sand.", "crab,beach", "🦀"),
                RawWord("Lobster", "/ˈlɒb.stər/", "A long sea creature with a hard shell and large claws.", "The lobster hid beneath a rocky ledge on the seafloor.", "lobster,ocean", "🦞"),
                RawWord("Jellyfish", "/ˈdʒɛl.i.fɪʃ/", "A soft, umbrella-shaped sea animal with trailing tentacles.", "The glowing jellyfish drifted gently with the ocean current.", "jellyfish,underwater", "🪼"),
                RawWord("Seal", "/siːl/", "A sleek sea mammal with flippers that loves swimming and sunbathing.", "The playful seal clapped its flippers on the sunny rock.", "seal,marine", "🦭"),
                RawWord("Penguin", "/ˈpɛŋ.ɡwɪn/", "A black-and-white bird that cannot fly but swims wonderfully in cold seas.", "The penguin waddled across the ice and dove into the water.", "penguin,antarctica", "🐧"),
                RawWord("Turtle", "/ˈtɜːr.təl/", "A reptile with a hard protective shell that swims in the ocean.", "The green sea turtle glided gracefully over the coral reef.", "sea,turtle", "🐢"),
                RawWord("Clownfish", "/ˈklaʊn.fɪʃ/", "A small bright orange fish with white stripes that lives in sea anemones.", "The striped clownfish peeked out from its coral home.", "clownfish,reef", "🐠"),
                RawWord("Walrus", "/ˈwɔːl.rəs/", "A large Arctic sea mammal with two long white tusks and whiskers.", "The walrus rested on an ice floe with its herd.", "walrus,arctic", "🦭"),
                RawWord("Stingray", "/ˈstɪŋ.reɪ/", "A flat, diamond-shaped fish that glides like a bird through water.", "The stingray skimmed smoothly over the sandy ocean bottom.", "stingray,ocean", "🐟"),
                RawWord("Clam", "/klæm/", "A shellfish with two hinged shells that burrows in sand.", "The clam closed its shell tightly when a wave rolled by.", "clam,seashell", "🐚"),
                RawWord("Squid", "/skwɪd/", "A fast-swimming sea creature with a long body and ten arms.", "The squid darted backward through the deep water.", "squid,ocean", "🦑"),
                RawWord("Coral", "/ˈkɒr.əl/", "Colorful underwater structures built by tiny sea creatures.", "Hundreds of bright fish live around the coral reef.", "coral,reef", "🪸"),
                RawWord("Shrimp", "/ʃrɪmp/", "A small swimming crustacean with a curved shell and long feelers.", "Tiny cleaner shrimp live among the reef rocks.", "shrimp,underwater", "🦐"),
                RawWord("Otter", "/ˈɒt.ər/", "A playful furry water mammal that floats on its back.", "The sea otter floated on its back while holding a seashell.", "sea,otter", "🦦")
            )
        ),

        // Category 5: Birds (IDs 61..70)
        buildCategory(
            id = "birds",
            index = 5,
            title = "Birds",
            subtitle = "Feathered flyers from sky & trees",
            accentHex = 0xFF7C3AED,
            containerHex = 0xFFEDE9FE,
            icon = Icons.Filled.FlutterDash,
            badgeEmoji = "🦅",
            startId = 61,
            rawWords = listOf(
                RawWord("Eagle", "/ˈiː.ɡəl/", "A large powerful bird of prey with keen eyesight and broad wings.", "The golden eagle soared high above the mountain peaks.", "eagle,bird", "🦅"),
                RawWord("Owl", "/aʊl/", "A night bird with big round eyes that hoots in the dark.", "A wise owl perched quietly in the old oak tree.", "owl,bird", "🦉"),
                RawWord("Peacock", "/ˈpiː.kɒk/", "A large bird famous for its dazzling blue and green tail feathers.", "The peacock opened its colorful tail like a giant fan.", "peacock,feathers", "🦚"),
                RawWord("Flamingo", "/fləˈmɪŋ.ɡoʊ/", "A tall pink wading bird with long thin legs and a curved neck.", "The pink flamingo stood on one leg in the shallow lagoon.", "flamingo,bird", "🦩"),
                RawWord("Swan", "/swɒn/", "A large graceful water bird with white feathers and a long curved neck.", "Two white swans glided smoothly across the mirror-like lake.", "swan,lake", "🦢"),
                RawWord("Toucan", "/ˈtuː.kæn/", "A rainforest bird with a huge, brightly colored beak.", "The toucan used its big orange beak to reach ripe fruit.", "toucan,bird", "🐦"),
                RawWord("Woodpecker", "/ˈwʊd.pɛk.ər/", "A forest bird that taps on tree trunks with its strong beak.", "We heard a woodpecker tapping rhythmically high in the pine tree.", "woodpecker,bird", "🐦"),
                RawWord("Hummingbird", "/ˈhʌm.ɪŋ.bɜːrd/", "A tiny bird whose wings beat so fast they make a humming sound.", "The hummingbird hovered in midair to sip sweet flower nectar.", "hummingbird,flower", "🐦"),
                RawWord("Pigeon", "/ˈpɪdʒ.ən/", "A plump gray bird commonly seen in city parks and squares.", "A flock of pigeons gathered near the park fountain.", "pigeon,bird", "🕊️"),
                RawWord("Sparrow", "/ˈspær.oʊ/", "A small brown songbird that chirps cheerfully in gardens.", "A little sparrow hopped along the garden fence.", "sparrow,bird", "🐦")
            )
        ),

        // Category 6: Insects (IDs 71..80)
        buildCategory(
            id = "insects",
            index = 6,
            title = "Insects",
            subtitle = "Tiny bugs & garden crawlers",
            accentHex = 0xFF9333EA,
            containerHex = 0xFFF3E8FF,
            icon = Icons.Filled.BugReport,
            badgeEmoji = "🦋",
            startId = 71,
            rawWords = listOf(
                RawWord("Butterfly", "/ˈbʌt.ər.flaɪ/", "An insect with large, brightly patterned wings that flutters among flowers.", "A monarch butterfly landed gently on the purple flower.", "butterfly,flower", "🦋"),
                RawWord("Bee", "/biː/", "A striped flying insect that collects nectar and makes sweet honey.", "The busy bee buzzed from blossom to blossom in the orchard.", "honeybee,flower", "🐝"),
                RawWord("Ladybug", "/ˈleɪ.di.bʌɡ/", "A small round red beetle with black spots on its back.", "A tiny red ladybug crawled to the tip of a green leaf.", "ladybug,leaf", "🐞"),
                RawWord("Ant", "/ænt/", "A small hardworking insect that lives in a large underground colony.", "The strong little ant carried a crumb back to its anthill.", "ant,insect", "🐜"),
                RawWord("Dragonfly", "/ˈdræɡ.ən.flaɪ/", "A fast insect with a long body and two pairs of shining wings.", "A blue dragonfly hovered right above the lily pad.", "dragonfly,pond", "蜻"),
                RawWord("Grasshopper", "/ˈɡræs.hɒp.ər/", "A green insect with long back legs built for leaping high.", "The grasshopper jumped high over the tall summer grass.", "grasshopper,leaf", "🦗"),
                RawWord("Caterpillar", "/ˈkæt.ər.pɪl.ər/", "A soft multi-legged larva that grows up to become a butterfly.", "The hungry caterpillar munched on a fresh green leaf.", "caterpillar,leaf", "🐛"),
                RawWord("Beetle", "/ˈbiː.təl/", "An insect with a hard shiny outer shell that covers its wings.", "A shiny green beetle crawled across the mossy tree bark.", "beetle,insect", "🪲"),
                RawWord("Firefly", "/ˈfaɪər.flaɪ/", "A winged beetle that glows with a warm yellow light on summer nights.", "Dozens of fireflies twinkled like tiny stars in the backyard.", "firefly,night", "✨"),
                RawWord("Spider", "/ˈspaɪ.dər/", "An eight-legged creature that spins intricate silk webs.", "Morning raindrops sparkled on the spider's silk web.", "spider,web", "🕷️")
            )
        ),

        // Category 7: Fruits (IDs 81..100)
        buildCategory(
            id = "fruits",
            index = 7,
            title = "Fruits",
            subtitle = "Sweet, juicy & colorful fruits",
            accentHex = 0xFFE11D48,
            containerHex = 0xFFFFE4E6,
            icon = Icons.Filled.Eco,
            badgeEmoji = "🍎",
            startId = 81,
            rawWords = listOf(
                RawWord("Apple", "/ˈæp.əl/", "A round crisp fruit with red, green, or yellow skin.", "She packed a crunchy red apple in her school lunchbox.", "apple,fruit", "🍎"),
                RawWord("Banana", "/bəˈnæn.ə/", "A long curved fruit with yellow skin and soft sweet flesh.", "Peel the ripe yellow banana before slicing it onto cereal.", "banana,fruit", "🍌"),
                RawWord("Orange", "/ˈɒr.ɪndʒ/", "A round citrus fruit with bright orange skin and juicy segments.", "Freshly squeezed orange juice is full of vitamin C.", "orange,citrus", "🍊"),
                RawWord("Strawberry", "/ˈstrɔː.bɛr.i/", "A sweet red heart-shaped berry with tiny seeds on the outside.", "We picked ripe red strawberries from the garden patch.", "strawberry,berry", "🍓"),
                RawWord("Grapes", "/ɡreɪps/", "Small round green or purple fruits that grow in bunches on vines.", "A bowl of chilled purple grapes makes a refreshing snack.", "grapes,vineyard", "🍇"),
                RawWord("Watermelon", "/ˈwɔː.tər.mɛl.ən/", "A large green melon with sweet, watery pink flesh inside.", "Cold slices of watermelon taste wonderful on a hot summer day.", "watermelon,slice", "🍉"),
                RawWord("Pineapple", "/ˈpaɪn.æp.əl/", "A tropical fruit with spiky skin, a leafy crown, and sweet yellow insides.", "The golden pineapple added a sweet tropical flavor to the fruit salad.", "pineapple,tropical", "🍍"),
                RawWord("Mango", "/ˈmæŋ.ɡoʊ/", "A fragrant tropical fruit with smooth skin and sweet orange flesh.", "Ripe mango is juicy, sweet, and delicious.", "mango,fruit", "🥭"),
                RawWord("Peach", "/piːtʃ/", "A round fruit with soft fuzzy skin and sweet yellow flesh.", "Juice dripped from the sweet summer peach.", "peach,fruit", "🍑"),
                RawWord("Pear", "/pɛər/", "A sweet fruit that is narrow at the top and wider at the bottom.", "The green pear was soft, juicy, and ready to eat.", "pear,fruit", "🍐"),
                RawWord("Cherry", "/ˈtʃɛr.i/", "A small round deep-red fruit with a pit inside and a long stem.", "She placed a bright red cherry on top of the sundae.", "cherries,fruit", "🍒"),
                RawWord("Blueberry", "/ˈbluː.bɛr.i/", "A tiny round dark-blue berry that is sweet and full of goodness.", "Warm blueberry pancakes are our favorite weekend breakfast.", "blueberries,berry", "🫐"),
                RawWord("Lemon", "/ˈlɛm.ən/", "A bright yellow oval citrus fruit with sour juice.", "We used fresh lemon juice and water to make lemonade.", "lemon,citrus", "🍋"),
                RawWord("Kiwi", "/ˈkiː.wiː/", "A small oval fruit with fuzzy brown skin and bright green insides.", "When you slice a kiwi, you can see a ring of tiny black seeds.", "kiwi,fruit", "🥝"),
                RawWord("Coconut", "/ˈkoʊ.kə.nʌt/", "A large hard brown shell from a palm tree with white flesh and water inside.", "Coconut trees grow along sunny tropical beaches.", "coconut,tropical", "🥥"),
                RawWord("Papaya", "/pəˈpaɪ.ə/", "A tropical fruit with orange flesh and round black seeds in the center.", "We enjoyed slices of fresh papaya for breakfast.", "papaya,fruit", "🍈"),
                RawWord("Pomegranate", "/ˈpɒm.ɪ.ɡræn.ɪt/", "A red fruit filled with hundreds ofruby-red juicy seeds.", "Each pomegranate seed sparkles like a tiny red jewel.", "pomegranate,fruit", "🍎"),
                RawWord("Plum", "/plʌm/", "A smooth round fruit with purple or red skin and sweet flesh.", "The ripe purple plum was sweet and juicy.", "plum,fruit", "🍑"),
                RawWord("Avocado", "/ˌæv.əˈkɑː.doʊ/", "A pear-shaped fruit with dark green skin and creamy green flesh.", "Creamy avocado slices taste great on warm toast.", "avocado,food", "🥑"),
                RawWord("Raspberry", "/ˈræz.bɛr.i/", "A soft red berry with a hollow center that grows on bushes.", "Fresh raspberries add a bright tart flavor to yogurt.", "raspberry,berry", "🍓")
            )
        )
    )
}
