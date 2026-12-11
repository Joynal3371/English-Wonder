package com.example.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessibilityNew
import androidx.compose.material.icons.filled.Checkroom
import androidx.compose.material.icons.filled.FamilyRestroom
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Grass
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Restaurant
import com.example.model.WordCategory
import com.example.model.WordItem

object VocabularyPart2 {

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
        // Category 8: Vegetables (IDs 101..120)
        buildCategory(
            id = "vegetables",
            index = 8,
            title = "Vegetables",
            subtitle = "Healthy garden greens & roots",
            accentHex = 0xFF15803D,
            containerHex = 0xFFDCFCE7,
            icon = Icons.Filled.Grass,
            badgeEmoji = "🥕",
            startId = 101,
            rawWords = listOf(
                RawWord("Carrot", "/ˈkær.ət/", "A crunchy orange root vegetable that grows underground.", "Crunchy orange carrots are a healthy snack for kids.", "carrot,vegetable", "🥕"),
                RawWord("Broccoli", "/ˈbrɒk.ə.li/", "A green vegetable shaped like a tiny tree.", "Steamed green broccoli tastes great with a pinch of salt.", "broccoli,vegetable", "🥦"),
                RawWord("Tomato", "/təˈmeɪ.toʊ/", "A shiny red round food used in salads and pasta sauces.", "We sliced a ripe red tomato for our sandwich.", "tomato,fresh", "🍅"),
                RawWord("Potato", "/pəˈteɪ.toʊ/", "A starchy root vegetable that can be baked, boiled, or mashed.", "Warm mashed potatoes are soft and comforting.", "potato,vegetable", "🥔"),
                RawWord("Cucumber", "/ˈkjuː.kʌm.bər/", "A long green vegetable with cool, crisp, watery insides.", "Crisp cucumber slices make every salad extra refreshing.", "cucumber,salad", "🥒"),
                RawWord("Corn", "/kɔːrn/", "Tall garden stalks that grow cobs covered in sweet yellow kernels.", "Sweet yellow corn on the cob is a favorite summer food.", "corn,cob", "🌽"),
                RawWord("Spinach", "/ˈspɪn.ɪtʃ/", "Dark green leafy vegetables packed with iron and vitamins.", "Fresh spinach leaves are delicious in salads and smoothies.", "spinach,leaves", "🥬"),
                RawWord("Onion", "/ˈʌn.jən/", "A round layered bulb vegetable that adds strong flavor to soup.", "Chopped onion sizzled in the pan as we cooked dinner.", "onion,vegetable", "🧅"),
                RawWord("Garlic", "/ˈɡɑːr.lɪk/", "A small white bulb made of cloves used to season food.", "A clove of roasted garlic makes bread smell amazing.", "garlic,bulb", "🧄"),
                RawWord("Bell Pepper", "/ˈbɛl ˌpɛp.ər/", "A crisp hollow vegetable that comes in red, yellow, orange, and green.", "Colorful bell pepper strips are sweet and crunchy.", "bell,pepper", "🫑"),
                RawWord("Eggplant", "/ˈɛɡ.plænt/", "A smooth vegetable with glossy dark-purple skin.", "Purple eggplant slices taste wonderful when roasted.", "eggplant,vegetable", "🍆"),
                RawWord("Pumpkin", "/ˈpʌmp.kɪn/", "A large round orange squash that grows on vines in autumn.", "We picked a big orange pumpkin from the patch in October.", "pumpkin,autumn", "🎃"),
                RawWord("Cabbage", "/ˈkæb.ɪdʒ/", "A round vegetable made of tightly wrapped green or purple leaves.", "Shredded cabbage adds a nice crunch to coleslaw.", "cabbage,vegetable", "🥬"),
                RawWord("Lettuce", "/ˈlɛt.ɪs/", "Crisp green leaves that form the base of a fresh salad.", "Wash the crisp lettuce leaves before making the salad.", "lettuce,salad", "🥗"),
                RawWord("Peas", "/piːz/", "Tiny round green seeds that grow in a row inside a green pod.", "Five little green peas sat side by side inside the pod.", "green,peas", "🫛"),
                RawWord("Radish", "/ˈræd.ɪʃ/", "A small crunchy red root vegetable with a peppery taste.", "Thin slices of red radish brightened up the salad bowl.", "radish,vegetable", "🥗"),
                RawWord("Mushroom", "/ˈmʌʃ.ruːm/", "An umbrella-shaped fungus used in soups, pizzas, and stir-fries.", "Sliced mushrooms cooked quickly in the warm skillet.", "mushroom,food", "🍄"),
                RawWord("Celery", "/ˈsɛl.ər.i/", "Long crisp green stalks that make a loud crunch when you bite them.", "Celery sticks with peanut butter make a fun afternoon snack.", "celery,vegetable", "🥬"),
                RawWord("Cauliflower", "/ˈkɒl.ɪ.flaʊ.ər/", "A round white vegetable surrounded by green leaves.", "Cauliflower looks just like white clouds on a plate.", "cauliflower,vegetable", "🥦"),
                RawWord("Sweet Potato", "/ˌswiːt pəˈteɪ.toʊ/", "A root vegetable with orange insides and a naturally sweet flavor.", "Baked sweet potato wedges are warm, soft, and nutritious.", "sweet,potato", "🍠")
            )
        ),

        // Category 9: Food (IDs 121..140)
        buildCategory(
            id = "food",
            index = 9,
            title = "Food",
            subtitle = "Everyday meals, snacks & treats",
            accentHex = 0xFFEA580C,
            containerHex = 0xFFFFEDD5,
            icon = Icons.Filled.Restaurant,
            badgeEmoji = "🍕",
            startId = 121,
            rawWords = listOf(
                RawWord("Bread", "/brɛd/", "A baked food made from flour, water, and yeast, sliced for toast or sandwiches.", "The bakery smelled like warm, freshly baked bread.", "bread,loaf", "🍞"),
                RawWord("Cheese", "/tʃiːz/", "A dairy food made from milk, often yellow or white.", "Melted cheese stretched across the warm slice of pizza.", "cheese,dairy", "🧀"),
                RawWord("Milk", "/mɪlk/", "A white nutrient-rich drink produced by cows and goats.", "A tall glass of cold milk helps build strong bones and teeth.", "milk,glass", "🥛"),
                RawWord("Egg", "/ɛɡ/", "An oval food with a hard shell and a yellow yolk inside.", "Dad cooked a sunny-side-up egg for breakfast.", "egg,breakfast", "🥚"),
                RawWord("Rice", "/raɪs/", "Small white or brown grains cooked in water and eaten around the world.", "Fluffy steamed white rice goes well with vegetables.", "rice,bowl", "🍚"),
                RawWord("Pasta", "/ˈpɑː.stə/", "Noodles and shapes made from wheat dough, boiled and served with sauce.", "Twirling long spaghetti pasta on a fork is lots of fun.", "pasta,spaghetti", "🍝"),
                RawWord("Pizza", "/ˈpiːt.sə/", "A flat round baked dough topped with tomato sauce, cheese, and toppings.", "We shared a hot cheese pizza with our friends on Friday.", "pizza,slice", "🍕"),
                RawWord("Sandwich", "/ˈsæn.wɪtʃ/", "Two slices of bread with cheese, vegetables, or meat in between.", "She packed a turkey and cheese sandwich for the picnic.", "sandwich,lunch", "🥪"),
                RawWord("Soup", "/suːp/", "A warm liquid meal made by cooking vegetables, noodles, or meat in broth.", "A bowl of warm noodle soup feels cozy on a rainy day.", "soup,bowl", "🍲"),
                RawWord("Salad", "/ˈsæl.əd/", "A healthy dish of mixed raw vegetables, greens, and dressing.", "Our garden salad had lettuce, tomatoes, and cucumbers.", "salad,bowl", "🥗"),
                RawWord("Pancake", "/ˈpæn.keɪk/", "A flat round cake cooked on a griddle and served with syrup.", "We stacked three fluffy pancakes and topped them with berries.", "pancakes,breakfast", "🥞"),
                RawWord("Yogurt", "/ˈjoʊ.ɡərt/", "A smooth creamy food made from milk, often eaten with fruit.", "Strawberry yogurt with granola is a tasty breakfast.", "yogurt,berries", "🥣"),
                RawWord("Honey", "/ˈhʌn.i/", "A golden sweet liquid made by bees from flower nectar.", "A spoonful of golden honey sweetened the warm tea.", "honey,jar", "🍯"),
                RawWord("Butter", "/ˈbʌt.ər/", "A smooth yellow dairy spread churned from cream.", "Soft butter melted right into the warm toast.", "butter,toast", "🧈"),
                RawWord("Juice", "/dʒuːs/", "The natural liquid squeezed from fruits like apples or oranges.", "He poured a cup of cold apple juice for snack time.", "fruit,juice", "🧃"),
                RawWord("Water", "/ˈwɔː.tər/", "Clear, pure liquid that every person, plant, and animal needs to live.", "Drinking plenty of fresh water keeps you hydrated all day.", "drinking,water", "💧"),
                RawWord("Ice Cream", "/ˈaɪs ˌkriːm/", "A sweet frozen dessert made from cream and flavors like vanilla or chocolate.", "My scoop of vanilla ice cream had rainbow sprinkles on top.", "ice,cream", "🍦"),
                RawWord("Cookie", "/ˈkʊk.i/", "A small flat sweet baked treat, often with chocolate chips.", "We baked a tray of warm chocolate chip cookies.", "cookie,chocolate", "🍪"),
                RawWord("Muffin", "/ˈmʌf.ɪn/", "A small cup-shaped quick bread baked with fruit or nuts.", "A warm blueberry muffin came fresh out of the oven.", "muffin,bakery", "🧁"),
                RawWord("Oatmeal", "/ˈoʊt.miːl/", "A warm breakfast porridge made from oats and milk or water.", "Cinnamon and sliced apples taste delicious in warm oatmeal.", "oatmeal,breakfast", "🥣")
            )
        ),

        // Category 10: Body Parts (IDs 141..159)
        buildCategory(
            id = "body_parts",
            index = 10,
            title = "Body Parts",
            subtitle = "How we see, hear, move & smile",
            accentHex = 0xFFDB2777,
            containerHex = 0xFFFCE7F3,
            icon = Icons.Filled.AccessibilityNew,
            badgeEmoji = "🖐️",
            startId = 141,
            rawWords = listOf(
                RawWord("Head", "/hɛd/", "The top part of your body containing your brain, eyes, ears, nose, and mouth.", "Always wear a helmet to protect your head when riding a bike.", "child,portrait", "🙂"),
                RawWord("Eye", "/aɪ/", "The part of your face that lets you see colors, shapes, and light.", "We have two eyes to read books and look at the world.", "human,eye", "👁️"),
                RawWord("Ear", "/ɪər/", "The organ on each side of your head used for hearing sounds.", "She listened closely with her ears to hear the bird singing.", "ear,listening", "👂"),
                RawWord("Nose", "/noʊz/", "The part in the middle of your face used for breathing and smelling.", "I used my nose to smell the sweet roses in the garden.", "child,smelling,flower", "👃"),
                RawWord("Mouth", "/maʊθ/", "The opening in your face used for speaking, smiling, and eating.", "Open your mouth wide when the dentist checks your teeth.", "smile,mouth", "👄"),
                RawWord("Tooth", "/tuːθ/", "One of the hard white structures in your mouth used for chewing food.", "Brush every tooth twice a day to keep your smile shiny.", "tooth,smile", "🦷"),
                RawWord("Tongue", "/tʌŋ/", "The soft movable muscle inside your mouth that helps you taste and talk.", "Your tongue helps you taste sweet, sour, and salty foods.", "kid,eating,icecream", "👅"),
                RawWord("Hand", "/hænd/", "The part at the end of your arm with four fingers and a thumb.", "Raise your hand in class when you know the answer.", "human,hand", "✋"),
                RawWord("Finger", "/ˈfɪŋ.ɡər/", "One of the five digits on your hand used to hold and touch things.", "He counted from one to ten on his fingers.", "fingers,hand", "☝️"),
                RawWord("Arm", "/ɑːrm/", "The upper limb of your body from your shoulder to your hand.", "She stretched both arms high up toward the sky.", "stretching,arms", "💪"),
                RawWord("Shoulder", "/ˈʃoʊl.dər/", "The joint where your arm connects to the top of your body.", "He carried his school backpack straps over both shoulders.", "shoulder,backpack", "🧍"),
                RawWord("Elbow", "/ˈɛl.boʊ/", "The middle joint that lets your arm bend in the center.", "Bend your elbow to bring your hand up to your wave.", "elbow,arm", "💪"),
                RawWord("Leg", "/lɛɡ/", "One of the two lower limbs that support your body for standing and running.", "Strong legs help you run fast and jump over puddles.", "running,legs", "🦵"),
                RawWord("Knee", "/niː/", "The middle joint of your leg that bends when you sit or kneel.", "He wore knee pads while learning to ride his roller skates.", "knee,skating", "🦵"),
                RawWord("Foot", "/fʊt/", "The bottom part of your leg that touches the ground when you stand.", "She kicked the soccer ball into the goal with her right foot.", "foot,shoes", "🦶"),
                RawWord("Toe", "/toʊ/", "One of the five small digits at the front of your foot.", "We wiggled our toes in the warm beach sand.", "toes,beach", "🦶"),
                RawWord("Hair", "/hɛər/", "The strands that grow on top of your head.", "He combed his hair neatly before taking the school photo.", "child,hair", "💇"),
                RawWord("Neck", "/nɛk/", "The part of the body that connects your head to your shoulders.", "Wrap a warm wool scarf around your neck on snowy days.", "scarf,neck", "🧣"),
                RawWord("Back", "/bæk/", "The rear surface of your body from your shoulders to your waist.", "Sit up straight in your chair to keep your back comfortable.", "posture,back", "🧍")
            )
        ),

        // Category 11: Internal Organs (ID 160 + IDs 501..519)
        buildCategory(
            id = "internal_organs",
            index = 11,
            title = "Internal Organs",
            subtitle = "Heart, brain, lungs & body systems",
            accentHex = 0xFFE11D48,
            containerHex = 0xFFFFE4E6,
            icon = Icons.Filled.Favorite,
            badgeEmoji = "🫀",
            startId = 500,
            rawWords = listOf(
                RawWord("Heart", "/hɑːrt/", "The hard-working muscle in your chest that pumps blood through your body.", "You can feel your heart beating faster after running a race.", "heart,health", "🫀", explicitId = 160),
                RawWord("Brain", "/breɪn/", "The control center inside your head that helps you think, learn, and remember.", "Your brain helps you solve puzzles and remember words.", "brain,thinking", "🧠"),
                RawWord("Lungs", "/lʌŋz/", "The pair of spongy organs in your chest that fill with air when you breathe.", "Take a deep breath so your lungs fill with fresh air.", "lungs,breathing", "🫁"),
                RawWord("Stomach", "/ˈstʌm.ək/", "The pouch-shaped organ that helps break down the food you eat.", "Your stomach turns healthy meals into energy for play.", "stomach,digestion", "🍽️"),
                RawWord("Liver", "/ˈlɪv.ər/", "The large organ that cleans your blood and stores energy for your body.", "A healthy liver helps keep your body strong and clean.", "liver,anatomy", "🩺"),
                RawWord("Kidneys", "/ˈkɪd.niz/", "Two bean-shaped organs that filter waste and extra water from your blood.", "Drinking plenty of water helps your kidneys stay healthy.", "kidneys,water", "🫘"),
                RawWord("Small Intestine", "/smɔːl ɪnˈtɛs.tɪn/", "The long winding tube that absorbs nutrients from digested food.", "The small intestine sends vitamins and energy into your blood.", "intestine,nutrition", "🧬"),
                RawWord("Large Intestine", "/lɑːrdʒ ɪnˈtɛs.tɪn/", "The wide lower digestive tube that absorbs water and removes waste.", "Fiber from fruits and vegetables helps your large intestine work smoothly.", "colon,fiber", "🥬"),
                RawWord("Esophagus", "/ɪˈsɒf.ə.ɡəs/", "The muscular food pipe that carries swallowed food from your throat to your stomach.", "Every bite you swallow travels down your esophagus in seconds.", "esophagus,throat", "🥤"),
                RawWord("Trachea", "/ˈtreɪ.ki.ə/", "The ringed windpipe that carries air from your throat down to your lungs.", "Air travels smoothly through your trachea every time you breathe.", "trachea,windpipe", "💨"),
                RawWord("Bladder", "/ˈblæd.ər/", "The stretchy balloon-like organ that holds liquid waste before it leaves the body.", "Your bladder stores urine safely until you visit the restroom.", "bladder,anatomy", "💧"),
                RawWord("Pancreas", "/ˈpæŋ.kri.əs/", "The leaf-shaped organ behind your stomach that helps digest food and balance blood sugar.", "Your pancreas makes helpful juices for digesting meals.", "pancreas,health", "🩺"),
                RawWord("Spleen", "/spliːn/", "The small purple organ on your left side that helps your immune system fight germs.", "Your spleen filters old blood cells and keeps germs away.", "spleen,immunity", "🛡️"),
                RawWord("Gallbladder", "/ˈɡɔːl.blæd.ər/", "The tiny pear-shaped sac under the liver that stores bile to help digest fats.", "The gallbladder releases bile right after you eat a meal.", "gallbladder,organ", "🍐"),
                RawWord("Diaphragm", "/ˈdaɪ.ə.fræm/", "The dome-shaped muscle beneath your lungs that moves down when you inhale.", "Your diaphragm pulls air into your lungs when you take a deep breath.", "diaphragm,breathing", "🌬️"),
                RawWord("Thyroid", "/ˈθaɪ.rɔɪd/", "The butterfly-shaped gland in your neck that helps control growth and energy.", "Your thyroid gland helps set the pace for how your body uses energy.", "thyroid,neck", "🦋"),
                RawWord("Appendix", "/əˈpɛn.dɪks/", "The tiny finger-shaped pouch attached to the start of the large intestine.", "Doctors learn where the small appendix sits in the lower right belly.", "appendix,anatomy", "🩺"),
                RawWord("Larynx", "/ˈlær.ɪŋks/", "Your voice box at the top of the windpipe that vibrates to make sounds when you talk.", "Touch your throat gently to feel your larynx hum when you sing.", "larynx,voice", "🗣️"),
                RawWord("Pharynx", "/ˈfær.ɪŋks/", "The muscular throat passageway behind your mouth and nose for both air and food.", "Air and food both pass safely through your pharynx.", "pharynx,throat", "😮"),
                RawWord("Tonsils", "/ˈtɒn.sɪlz/", "Two small round pads at the back of your throat that help trap germs.", "Your tonsils act like tiny guards against germs entering your mouth.", "tonsils,health", "👅")
            )
        ),

        // Category 12: Clothing (IDs 161..180)
        buildCategory(
            id = "clothing",
            index = 12,
            title = "Clothing",
            subtitle = "Clothes, shoes & weather gear",
            accentHex = 0xFF4F46E5,
            containerHex = 0xFFE0E7FF,
            icon = Icons.Filled.Checkroom,
            badgeEmoji = "👕",
            startId = 161,
            rawWords = listOf(
                RawWord("Shirt", "/ʃɜːrt/", "A piece of clothing worn on the upper body with sleeves and a collar.", "He wore a clean blue shirt for the family celebration.", "shirt,clothing", "👕"),
                RawWord("Pants", "/pænts/", "An outer garment covering the body from the waist down to the ankles.", "Comfortable cotton pants are great for playing outside.", "pants,trousers", "👖"),
                RawWord("Dress", "/drɛs/", "A one-piece garment with a top and skirt worn by girls and women.", "She twirled around in her bright yellow summer dress.", "dress,clothing", "👗"),
                RawWord("Skirt", "/skɜːrt/", "A garment that hangs from the waist down.", "Her pleated skirt moved in the gentle breeze.", "skirt,fashion", "👗"),
                RawWord("Jacket", "/ˈdʒæk.ɪt/", "A short coat with sleeves worn over a shirt to stay warm.", "Zip up your jacket before heading out into the crisp wind.", "jacket,coat", "🧥"),
                RawWord("Sweater", "/ˈswɛt.ər/", "A warm knitted top with long sleeves worn in cool weather.", "Grandma knitted a cozy red sweater for the winter.", "knitted,sweater", "🧶"),
                RawWord("Coat", "/koʊt/", "A heavy outer garment worn outdoors to stay warm in cold weather.", "Hang your winter coat on the hook by the front door.", "winter,coat", "🧥"),
                RawWord("Socks", "/sɒks/", "Soft coverings worn on your feet inside your shoes.", "He put on warm striped socks before lacing his sneakers.", "socks,clothing", "🧦"),
                RawWord("Shoes", "/ʃuːz/", "Sturdy coverings worn on your feet to protect them when walking.", "Tie your running shoes tightly before gym class starts.", "sneakers,shoes", "👟"),
                RawWord("Boots", "/buːts/", "Tall sturdy footwear that covers your foot and ankle for rain or snow.", "Yellow rubber boots keep your feet dry when splashing in puddles.", "rain,boots", "🥾"),
                RawWord("Hat", "/hæt/", "A covering for the head, often with a brim to shade the sun.", "Wear a wide sun hat when spending the day at the beach.", "sun,hat", "👒"),
                RawWord("Cap", "/kæp/", "A soft casual hat with a curved visor in the front.", "He wore his favorite baseball cap to the sunny park.", "baseball,cap", "🧢"),
                RawWord("Gloves", "/ɡlʌvz/", "Hand coverings with separate sections for each finger.", "Warm fleece gloves kept her hands toasty while building a snowman.", "winter,gloves", "🧤"),
                RawWord("Scarf", "/skɑːrf/", "A long strip of cloth worn around the neck for warmth.", "A soft wool scarf kept the chilly wind away.", "wool,scarf", "🧣"),
                RawWord("Belt", "/bɛlt/", "A band of leather or cloth worn around the waist to hold up pants.", "He fastened the buckle on his brown leather belt.", "leather,belt", "👖"),
                RawWord("Glasses", "/ˈɡlæs.ɪz/", "Two clear lenses in a frame worn in front of the eyes to see clearly.", "Putting on his glasses helped him read the words on the board.", "eyeglasses,reading", "👓"),
                RawWord("Watch", "/wɒtʃ/", "A small clock worn on a strap around your wrist.", "She checked her wristwatch to see when the bus would arrive.", "wristwatch,time", "⌚"),
                RawWord("Umbrella", "/ʌmˈbrɛl.ə/", "A folding canopy on a handle that keeps rain off your head.", "We opened our colorful umbrella as soon as the rain started.", "umbrella,rain", "☂️"),
                RawWord("Backpack", "/ˈbæk.pæk/", "A bag with two shoulder straps used to carry books and supplies.", "His school backpack held notebooks, pencils, and a water bottle.", "backpack,school", "🎒"),
                RawWord("Pajamas", "/pəˈdʒɑː.məz/", "Soft, loose clothes worn for sleeping in bed at night.", "After brushing his teeth, he put on his cozy star pajamas.", "pajamas,sleep", "🛌")
            )
        ),

        // Category 13: Family
        buildCategory(
            id = "family",
            index = 13,
            title = "Family",
            subtitle = "Parents, siblings & close relatives",
            accentHex = 0xFF0D9488,
            containerHex = 0xFFCCFBF1,
            icon = Icons.Filled.FamilyRestroom,
            badgeEmoji = "👨‍👩‍👧‍👦",
            startId = 181,
            rawWords = listOf(
                RawWord("Mother", "/ˈmʌð.ər/", "A female parent who cares for and raises her children.", "My mother read me a wonderful bedtime story last night.", "mother,child", "👩", explicitId = 181),
                RawWord("Father", "/ˈfɑː.ðər/", "A male parent who cares for and guides his children.", "My father taught me how to ride my bicycle without training wheels.", "father,child", "👨", explicitId = 182),
                RawWord("Sister", "/ˈsɪs.tər/", "A girl or woman who has the same parents as you.", "My older sister helped me build a tall castle out of blocks.", "sisters,family", "👧", explicitId = 183),
                RawWord("Brother", "/ˈbrʌð.ər/", "A boy or man who has the same parents as you.", "My little brother laughed as we played hide-and-seek.", "brothers,family", "👦", explicitId = 184),
                RawWord("Grandmother", "/ˈɡræn.mʌð.ər/", "The mother of your mother or father.", "Grandmother grows the sweetest tomatoes in her backyard garden.", "grandmother,family", "👵", explicitId = 185),
                RawWord("Grandfather", "/ˈɡræn.fɑː.ðər/", "The father of your mother or father.", "Grandfather showed us old photographs from when he was young.", "grandfather,family", "👴", explicitId = 186),
                RawWord("Baby", "/ˈbeɪ.bi/", "A very young child who has not yet learned to walk or talk.", "The smiling baby giggled at the colorful rattle.", "baby,smiling", "👶", explicitId = 187),
                RawWord("Aunt", "/ænt/", "The sister of your mother or father, or your uncle's wife.", "My aunt brought homemade apple pie to our Sunday picnic.", "aunt,family", "👩", explicitId = 188),
                RawWord("Uncle", "/ˈʌŋ.kəl/", "The brother of your mother or father, or your aunt's husband.", "My uncle tells the funniest jokes at family dinners.", "uncle,family", "👨", explicitId = 189),
                RawWord("Cousin", "/ˈkʌz.ən/", "The child of your aunt and uncle.", "I love playing board games with my cousins during holidays.", "cousins,playing", "🧒", explicitId = 190),
                RawWord("Twins", "/twɪnz/", "Two brothers or sisters born at the very same time.", "The twin sisters wore matching green ribbons in their hair.", "twins,kids", "👯", explicitId = 197),
                RawWord("Family", "/ˈfæm.əl.i/", "A group of parents, children, and relatives who love and care for one another.", "Our whole family went for a walk in the autumn woods.", "happy,family", "👨‍👩‍👧‍👦", explicitId = 198)
            )
        ),

        // Category 14: People
        buildCategory(
            id = "people",
            index = 14,
            title = "People",
            subtitle = "Friends, neighbors & kids around us",
            accentHex = 0xFF0284C7,
            containerHex = 0xFFE0F2FE,
            icon = Icons.Filled.Groups,
            badgeEmoji = "🤝",
            startId = 191,
            rawWords = listOf(
                RawWord("Friend", "/frɛnd/", "A person you know well, like, and enjoy spending time with.", "A good friend shares toys and cheers you up when you feel down.", "kids,friends", "🤝", explicitId = 191),
                RawWord("Teacher", "/ˈtiː.tʃər/", "A person who helps students learn new subjects at school.", "Our kind teacher explained how plants grow from tiny seeds.", "teacher,classroom", "👩‍🏫", explicitId = 192),
                RawWord("Neighbor", "/ˈneɪ.bər/", "A person who lives in a house or apartment near yours.", "We waved hello to our friendly neighbor across the street.", "neighbors,house", "🏡", explicitId = 193),
                RawWord("Boy", "/bɔɪ/", "A male child or youth.", "The boy flew his red kite high in the windy park.", "boy,kite", "👦", explicitId = 194),
                RawWord("Girl", "/ɡɜːrl/", "A female child or youth.", "The girl painted a bright rainbow on her canvas.", "girl,painting", "👧", explicitId = 195),
                RawWord("Child", "/tʃaɪld/", "A young human being between infancy and youth.", "Every child enjoys discovering new words and stories.", "child,reading", "🧒", explicitId = 196),
                RawWord("Toddler", "/ˈtɒd.lər/", "A young child who is just learning to walk on their own.", "The curious toddler took steady steps across the living room rug.", "toddler,walking", "👶", explicitId = 199),
                RawWord("Teenager", "/ˈtiːn.eɪ.dʒər/", "A young person whose age is between thirteen and nineteen.", "The helpful teenager volunteered at the local animal shelter.", "teenager,student", "🧑", explicitId = 200)
            )
        )
    )
}
