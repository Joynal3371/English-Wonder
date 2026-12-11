package com.example.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Chair
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Kitchen
import androidx.compose.material.icons.filled.Park
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.WbSunny
import com.example.model.WordCategory
import com.example.model.WordItem

object VocabularyPart3 {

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
        // Category 15: Furniture
        buildCategory(
            id = "furniture",
            index = 15,
            title = "Furniture",
            subtitle = "Beds, chairs, tables & desks",
            accentHex = 0xFFB45309,
            containerHex = 0xFFFEF3C7,
            icon = Icons.Filled.Chair,
            badgeEmoji = "🛋️",
            startId = 201,
            rawWords = listOf(
                RawWord("Bed", "/bɛd/", "A piece of furniture with a soft mattress where you sleep at night.", "She tucked her teddy bear into the warm bed.", "bedroom,bed", "🛏️", explicitId = 201),
                RawWord("Sofa", "/ˈsoʊ.fə/", "A long, comfortable cushioned seat for several people in the living room.", "The family sat together on the cozy living room sofa.", "livingroom,sofa", "🛋️", explicitId = 202),
                RawWord("Chair", "/tʃɛər/", "A seat with four legs and a backrest for one person.", "Pull up a wooden chair to sit at the table.", "wooden,chair", "🪑", explicitId = 203),
                RawWord("Table", "/ˈteɪ.bəl/", "A piece of furniture with a flat top supported by legs for eating or working.", "We set plates and spoons on the dining room table.", "dining,table", "🪑", explicitId = 204),
                RawWord("Desk", "/dɛsk/", "A sturdy table with drawers used for reading, writing, and doing homework.", "He kept his pencils and lamp neatly on his study desk.", "study,desk", "🖥️", explicitId = 205),
                RawWord("Bookshelf", "/ˈbʊk.ʃɛlf/", "A piece of furniture with horizontal shelves for storing books.", "Our tall bookshelf is filled with adventure and science books.", "bookshelf,books", "📚", explicitId = 213),
                RawWord("Wardrobe", "/ˈwɔːr.droʊb/", "A tall cabinet or closet where you hang shirts, dresses, and coats.", "He hung his clean jacket inside the wooden wardrobe.", "wardrobe,closet", "🚪", explicitId = 214)
            )
        ),

        // Category 16: Home
        buildCategory(
            id = "home",
            index = 16,
            title = "Home",
            subtitle = "Rooms, fixtures & around the house",
            accentHex = 0xFFD97706,
            containerHex = 0xFFFEF3C7,
            icon = Icons.Filled.Home,
            badgeEmoji = "🏠",
            startId = 206,
            rawWords = listOf(
                RawWord("Lamp", "/læmp/", "A device that gives off warm light to brighten a room or desk.", "She turned on the bedside lamp to read her storybook.", "table,lamp", "💡", explicitId = 206),
                RawWord("Mirror", "/ˈmɪr.ər/", "A smooth glass surface that reflects your image when you look into it.", "He smiled at his reflection in the bathroom mirror.", "mirror,reflection", "🪞", explicitId = 207),
                RawWord("Clock", "/klɒk/", "An instrument on a wall or shelf that shows the hours and minutes.", "The wall clock chimed when it was twelve o'clock.", "wall,clock", "🕰️", explicitId = 208),
                RawWord("Pillow", "/ˈpɪl.oʊ/", "A soft cushion filled with feathers or foam to rest your head on.", "A fluffy white pillow makes sleeping extra comfortable.", "pillow,cushion", "🛌", explicitId = 209),
                RawWord("Blanket", "/ˈblæŋ.kɪt/", "A large soft cloth covering used to stay warm in bed.", "He pulled the soft fleece blanket up to his chin.", "cozy,blanket", "🧶", explicitId = 210),
                RawWord("Carpet", "/ˈkɑːr.pɪt/", "A thick woven covering spread across a floor for warmth and softness.", "We sat on the soft living room carpet to build a puzzle.", "carpet,rug", "🏠", explicitId = 211),
                RawWord("Curtain", "/ˈkɜːr.tən/", "Pieces of fabric hanging across a window to block light or add color.", "She opened the curtains to let the morning sunshine in.", "window,curtain", "🪟", explicitId = 212),
                RawWord("Window", "/ˈwɪn.doʊ/", "An opening in a wall fitted with glass that lets in light and fresh air.", "We looked out the window and saw snowflakes falling.", "house,window", "🪟", explicitId = 215),
                RawWord("Door", "/dɔːr/", "A hinged barrier at the entrance to a house or room that opens and closes.", "Knock gently on the door before entering the room.", "front,door", "🚪", explicitId = 216),
                RawWord("Stairs", "/stɛərz/", "A set of steps leading from one floor of a building to another.", "Walk carefully and hold the handrail when going up the stairs.", "staircase,house", "🪜", explicitId = 217),
                RawWord("Roof", "/ruːf/", "The top covering of a house that protects everyone inside from rain and sun.", "Red tiles covered the slanted roof of the cottage.", "house,roof", "🏠", explicitId = 218),
                RawWord("Garden", "/ˈɡɑːr.dən/", "A piece of land next to a home where flowers, trees, and vegetables grow.", "Colorful tulips and daisies bloomed in our front garden.", "flower,garden", "🌻", explicitId = 219),
                RawWord("Garage", "/ɡəˈrɑːʒ/", "A building or room attached to a house where cars and bikes are kept.", "Dad parked the car and bicycles inside the garage.", "house,garage", "🏡", explicitId = 220)
            )
        ),

        // Category 17: Kitchen (IDs 221..240)
        buildCategory(
            id = "kitchen",
            index = 17,
            title = "Kitchen",
            subtitle = "Dishes, utensils & cooking tools",
            accentHex = 0xFF0891B2,
            containerHex = 0xFFCFFAFE,
            icon = Icons.Filled.Kitchen,
            badgeEmoji = "🍽️",
            startId = 221,
            rawWords = listOf(
                RawWord("Plate", "/pleɪt/", "A flat round dish from which food is eaten.", "He arranged his sandwich and apple slices on a blue plate.", "ceramic,plate", "🍽️"),
                RawWord("Bowl", "/boʊl/", "A deep round dish used for holding soup, cereal, or fruit.", "She poured milk into her bowl of crunchy cereal.", "ceramic,bowl", "🥣"),
                RawWord("Cup", "/kʌp/", "A small round container with a handle used for drinking warm or cold liquids.", "He held a warm cup of cocoa with both hands.", "coffee,cup", "☕"),
                RawWord("Glass", "/ɡlæs/", "A clear container made of glass used for drinking water or juice.", "Please fill this tall glass with cool drinking water.", "water,glass", "🥛"),
                RawWord("Spoon", "/spuːn/", "An eating utensil with a small shallow bowl at the end of a handle.", "Use a spoon to eat your warm vegetable soup.", "silver,spoon", "🥄"),
                RawWord("Fork", "/fɔːrk/", "An eating utensil with three or four prongs for lifting food.", "He used a fork to pick up a piece of salad.", "fork,cutlery", "🍴"),
                RawWord("Knife", "/naɪf/", "A kitchen tool with a flat blade used for spreading butter or cutting food.", "An adult used a kitchen knife to slice the watermelon.", "butter,knife", "🍴"),
                RawWord("Pot", "/pɒt/", "A deep round metal container with handles used for boiling soup or pasta.", "Water bubbled inside the large cooking pot on the stove.", "cooking,pot", "🍲"),
                RawWord("Pan", "/pæn/", "A flat metal pan with a long handle used for frying eggs or pancakes.", "The pancake sizzled golden brown in the frying pan.", "frying,pan", "🍳"),
                RawWord("Kettle", "/ˈkɛt.əl/", "A metal or electric container with a spout used to boil water.", "The kettle whistled when the water was hot for tea.", "tea,kettle", "🫖"),
                RawWord("Fridge", "/frɪdʒ/", "A cold kitchen cabinet that keeps milk, fruit, and vegetables fresh.", "Put the milk carton back inside the cold fridge.", "refrigerator,kitchen", "🧊"),
                RawWord("Oven", "/ˈʌv.ən/", "An enclosed heated chamber in the kitchen for baking bread, cake, or pizza.", "A delicious smell of baking bread came from the warm oven.", "kitchen,oven", "♨️"),
                RawWord("Toaster", "/ˈtoʊ.stər/", "A small kitchen appliance that browns slices of bread into crisp toast.", "Two golden slices of toast popped up from the toaster.", "toaster,bread", "🍞"),
                RawWord("Blender", "/ˈblɛn.dər/", "A tall kitchen machine that mixes fruit and milk into smooth drinks.", "We mixed bananas and strawberries in the blender for a smoothie.", "blender,smoothie", "🥤"),
                RawWord("Napkin", "/ˈnæp.kɪn/", "A square piece of cloth or paper used at meals to wipe your fingers and mouth.", "Place a folded napkin beside each plate on the table.", "table,napkin", "🧻"),
                RawWord("Bottle", "/ˈbɒt.əl/", "A narrow-necked container with a cap used to carry water or juice.", "She brought her reusable water bottle to soccer practice.", "water,bottle", "🍼"),
                RawWord("Teapot", "/ˈtiː.pɒt/", "A pot with a handle, lid, and spout for brewing and pouring tea.", "Grandma poured warm herbal tea from the porcelain teapot.", "teapot,tea", "🫖"),
                RawWord("Tray", "/treɪ/", "A flat shallow board with raised edges used for carrying plates and cups.", "He carried the snacks to the picnic table on a wooden tray.", "serving,tray", "🍱"),
                RawWord("Sponge", "/spʌndʒ/", "A soft porous pad that soaks up soapy water to wash dishes.", "Squeeze warm soapy water onto the sponge to clean the plate.", "kitchen,sponge", "🧽"),
                RawWord("Broom", "/bruːm/", "A brush with a long handle used for sweeping floors clean.", "He used a broom to sweep up the crumbs on the kitchen floor.", "broom,sweeping", "🧹")
            )
        ),

        // Category 18: School (IDs 241..260)
        buildCategory(
            id = "school",
            index = 18,
            title = "School",
            subtitle = "Books, stationery & learning tools",
            accentHex = 0xFF2563EB,
            containerHex = 0xFFDBEAFE,
            icon = Icons.Filled.School,
            badgeEmoji = "✏️",
            startId = 241,
            rawWords = listOf(
                RawWord("Book", "/bʊk/", "Printed pages bound together inside a cover for reading stories and facts.", "She opened her favorite illustrated book to chapter one.", "open,book", "📖"),
                RawWord("Notebook", "/ˈnoʊt.bʊk/", "A book of lined or blank paper pages for writing school notes.", "He wrote the new vocabulary words neatly in his notebook.", "notebook,writing", "📓"),
                RawWord("Pencil", "/ˈpɛn.səl/", "A wooden writing tool with a graphite core that can be erased.", "Sharpen your pencil before starting the math worksheet.", "wooden,pencil", "✏️"),
                RawWord("Pen", "/pɛn/", "An instrument that uses ink to write smoothly on paper.", "The teacher signed the certificate with a blue ink pen.", "fountain,pen", "🖊️"),
                RawWord("Crayon", "/ˈkreɪ.ɒn/", "A stick of colored wax used by kids for drawing and coloring.", "She used a bright yellow crayon to color the sun.", "crayons,drawing", "🖍️"),
                RawWord("Marker", "/ˈmɑːr.kər/", "A pen with a felt tip that draws bold, brightly colored lines.", "We made a colorful welcome poster using felt-tip markers.", "colorful,markers", "🖍️"),
                RawWord("Eraser", "/ɪˈreɪ.sər/", "A small piece of soft rubber used to rub out pencil mistakes.", "If you misspell a word in pencil, gently use your eraser.", "rubber,eraser", "🧼"),
                RawWord("Ruler", "/ˈruː.lər/", "A straight strip of wood or plastic marked with centimeters and inches.", "Use a ruler to draw a straight line across the page.", "ruler,measure", "📏"),
                RawWord("Scissors", "/ˈsɪz.ərz/", "A cutting tool with two blades and finger loops used to cut paper.", "Cut along the dotted line carefully with safety scissors.", "scissors,paper", "✂️"),
                RawWord("Glue", "/ɡluː/", "A sticky substance used to join paper or craft pieces together.", "He used a glue stick to paste the paper stars onto his card.", "glue,craft", "🧴"),
                RawWord("Chalkboard", "/ˈtʃɔːk.bɔːrd/", "A large dark board at the front of a classroom for writing with chalk.", "The teacher wrote today's date at the top of the chalkboard.", "chalkboard,classroom", "🏫"),
                RawWord("Globe", "/ɡloʊb/", "A round ball model of planet Earth showing all continents and oceans.", "We spun the classroom globe to find Australia and Africa.", "world,globe", "🌍"),
                RawWord("Calculator", "/ˈkæl.kjʊ.leɪ.tər/", "A small electronic device with number buttons used for math calculations.", "We checked our addition answers using a pocket calculator.", "calculator,math", "🧮"),
                RawWord("Paintbrush", "/ˈpeɪnt.brʌʃ/", "A small brush on a handle used to spread watercolor or acrylic paint.", "Dip your paintbrush in clean water before switching colors.", "paintbrush,art", "🖌️"),
                RawWord("Paper", "/ˈpeɪ.pər/", "Thin flat sheets made from wood pulp used for writing, printing, and folding.", "He folded a sheet of white paper into a paper airplane.", "paper,sheets", "📄"),
                RawWord("Folder", "/ˈfoʊl.dər/", "A folded cardboard cover that keeps loose homework sheets organized.", "Put your finished drawing inside your blue take-home folder.", "folder,stationery", "📁"),
                RawWord("Stapler", "/ˈsteɪ.plər/", "A desk tool that fastens sheets of paper together with a tiny metal clip.", "Press the stapler down to clip the three pages together.", "stapler,office", "📎"),
                RawWord("Dictionary", "/ˈdɪk.ʃən.ɛr.i/", "A reference book that lists words in alphabetical order with their meanings.", "Look up the new word in the dictionary to learn what it means.", "dictionary,book", "📕"),
                RawWord("Desk Bell", "/ˈdɛsk ˌbɛl/", "A small metal bell on a teacher's desk that rings with a clear chime.", "A gentle ring of the desk bell signaled that story time had begun.", "bell,school", "🔔"),
                RawWord("Microscope", "/ˈmaɪ.krə.skoʊp/", "A science instrument with lenses that makes tiny things look much larger.", "Through the microscope, the tiny leaf cells looked amazing.", "microscope,science", "🔬")
            )
        ),

        // Category 19: Transportation (IDs 261..280)
        buildCategory(
            id = "transportation",
            index = 19,
            title = "Transportation",
            subtitle = "Cars, trains, planes & boats",
            accentHex = 0xFFDC2626,
            containerHex = 0xFFFEE2E2,
            icon = Icons.Filled.DirectionsCar,
            badgeEmoji = "🚂",
            startId = 261,
            rawWords = listOf(
                RawWord("Car", "/kɑːr/", "A four-wheeled road vehicle with an engine that carries families.", "Everyone fastened their seatbelts before the car trip began.", "car,automobile", "🚗"),
                RawWord("Bus", "/bʌs/", "A large road vehicle that carries many passengers along a route.", "The yellow school bus stopped at the corner to pick up students.", "school,bus", "🚌"),
                RawWord("Train", "/treɪn/", "Connected railway cars pulled by an engine along metal tracks.", "The fast passenger train glided across the steel bridge.", "train,railway", "🚂"),
                RawWord("Airplane", "/ˈɛər.pleɪn/", "A flying vehicle with wings and jet engines that travels through the sky.", "The silver airplane soared high above the fluffy white clouds.", "airplane,flight", "✈️"),
                RawWord("Helicopter", "/ˈhɛl.ɪ.kɒp.tər/", "An aircraft with spinning overhead blades that can hover in one spot.", "The rescue helicopter landed gently on the rooftop pad.", "helicopter,sky", "🚁"),
                RawWord("Bicycle", "/ˈbaɪ.sɪ.kəl/", "A two-wheeled vehicle that you ride by pushing pedals with your feet.", "Riding a bicycle in the park is great exercise.", "bicycle,bike", "🚲"),
                RawWord("Motorcycle", "/ˈmoʊ.tər.saɪ.kəl/", "A two-wheeled vehicle powered by an engine instead of pedals.", "The motorcycle rider wore a sturdy helmet and jacket.", "motorcycle,road", "🏍️"),
                RawWord("Truck", "/trʌk/", "A large heavy vehicle built for carrying cargo and supplies.", "The delivery truck carried boxes of fresh fruit to the market.", "truck,highway", "🚚"),
                RawWord("Boat", "/boʊt/", "A small watercraft that floats on rivers and lakes using oars, sails, or a motor.", "We rowed the little wooden boat across the calm lake.", "sailboat,lake", "⛵"),
                RawWord("Ship", "/ʃɪp/", "A very large vessel that sails across deep oceans carrying people or goods.", "The tall ocean ship sailed into the harbor at sunset.", "ship,ocean", "🚢"),
                RawWord("Submarine", "/ˈsʌb.mə.riːn/", "A special vessel designed to travel deep underwater in the ocean.", "Scientists looked out the submarine window at deep-sea fish.", "submarine,ocean", "🚢"),
                RawWord("Ambulance", "/ˈæm.bjʊ.ləns/", "An emergency vehicle with flashing lights that takes sick people to the hospital.", "Drivers pulled over to let the ambulance pass quickly.", "ambulance,emergency", "🚑"),
                RawWord("Fire Truck", "/ˈfaɪər ˌtrʌk/", "A bright red emergency vehicle that carries firefighters, ladders, and hoses.", "The shiny red fire truck had a long ladder on top.", "firetruck,fireengine", "🚒"),
                RawWord("Tractor", "/ˈtræk.tər/", "A powerful farm vehicle with huge back tires used to pull plows.", "The farmer drove the green tractor across the wheat field.", "tractor,farm", "🚜"),
                RawWord("Scooter", "/ˈskuː.tər/", "A light two-wheeled footboard with handlebars that you push with one foot.", "She rode her kick scooter along the smooth park path.", "scooter,park", "🛴"),
                RawWord("Hot Air Balloon", "/ˌhɒt ˈɛər bəˌluːn/", "A giant colorful fabric balloon that floats in the sky carrying a basket.", "Colorful hot air balloons floated peacefully over the valley.", "hotairballoon,sky", "🎈"),
                RawWord("Rocket", "/ˈrɒk.ɪt/", "A tall powerful spacecraft that blasts off from Earth into outer space.", "Three, two, one—the rocket launched into the sky!", "rocket,launch", "🚀"),
                RawWord("Tram", "/træm/", "An electric passenger car that runs on rails laid along city streets.", "We rode the city tram downtown to visit the museum.", "tram,streetcar", "🚊"),
                RawWord("Skateboard", "/ˈskeɪt.bɔːrd/", "A narrow board mounted on four small wheels that you ride standing up.", "He practiced balancing on his skateboard at the skate park.", "skateboard,park", "🛹"),
                RawWord("Canoe", "/kəˈnuː/", "A narrow light boat pointed at both ends and moved with a paddle.", "They paddled the canoe quietly down the forest river.", "canoe,river", "🛶")
            )
        ),

        // Category 20: Nature
        buildCategory(
            id = "nature",
            index = 20,
            title = "Nature",
            subtitle = "Trees, mountains, rivers & night skies",
            accentHex = 0xFF059669,
            containerHex = 0xFFD1FAE5,
            icon = Icons.Filled.Park,
            badgeEmoji = "🌳",
            startId = 282,
            rawWords = listOf(
                RawWord("Moon", "/muːn/", "The glowing natural satellite that orbits Earth and shines in the night sky.", "A bright full moon lit up the clouds at night.", "full,moon", "🌙", explicitId = 282),
                RawWord("Star", "/stɑːr/", "A distant glowing ball of gas that twinkles in the clear night sky.", "We counted dozens of bright stars on our camping trip.", "starry,sky", "⭐", explicitId = 283),
                RawWord("Tree", "/triː/", "A tall woody plant with roots, a trunk, branches, and green leaves.", "The old oak tree provided cool shade in the middle of the park.", "oak,tree", "🌳", explicitId = 291),
                RawWord("Flower", "/ˈflaʊ.ər/", "The colorful, fragrant blossom of a plant that produces seeds.", "A bright yellow sunflower turned its petals toward the sun.", "flower,blossom", "🌸", explicitId = 292),
                RawWord("Leaf", "/liːf/", "A flat green blade growing from a plant stem that catches sunlight.", "In autumn, the maple leaf turned from green to bright red.", "green,leaf", "🍃", explicitId = 293),
                RawWord("Grass", "/ɡræs/", "Short green plants that cover meadows, lawns, and fields.", "Morning dew sparkled on the blades of green grass.", "green,grass", "🌿", explicitId = 294),
                RawWord("Mountain", "/ˈmaʊn.tən/", "A very tall rocky peak that rises high above the surrounding land.", "Snow covered the top of the high mountain all year round.", "mountain,peaks", "🏔️", explicitId = 295),
                RawWord("River", "/ˈrɪv.ər/", "A wide natural stream of fresh water flowing across the land to the sea.", "Clear cool water flowed down the winding mountain river.", "river,landscape", "🏞️", explicitId = 296),
                RawWord("Lake", "/leɪk/", "A large body of fresh water surrounded by land on all sides.", "Tall pine trees reflected in the calm blue lake.", "mountain,lake", "🏞️", explicitId = 297),
                RawWord("Forest", "/ˈfɒr.ɪst/", "A large area of land thickly covered with trees, ferns, and wildlife.", "Sunlight filtered through the tall trees of the green forest.", "forest,woods", "🌲", explicitId = 298),
                RawWord("Volcano", "/vɒlˈkeɪ.noʊ/", "A mountain with a crater at the top from which steam and lava can erupt.", "We built a model volcano for our school science fair.", "volcano,mountain", "🌋", explicitId = 299),
                RawWord("Waterfall", "/ˈwɔː.tər.fɔːl/", "A place where a river cascades steeply down over high rocks.", "Cool mist rose from the bottom of the roaring waterfall.", "waterfall,nature", "🌊", explicitId = 300)
            )
        ),

        // Category 21: Weather
        buildCategory(
            id = "weather",
            index = 21,
            title = "Weather",
            subtitle = "Sunshine, clouds, rain & snow",
            accentHex = 0xFF0284C7,
            containerHex = 0xFFE0F2FE,
            icon = Icons.Filled.WbSunny,
            badgeEmoji = "🌈",
            startId = 281,
            rawWords = listOf(
                RawWord("Sun", "/sʌn/", "The bright star at the center of our solar system that gives us warmth and daylight.", "The golden sun rose in the east and warmed the morning air.", "sunshine,sky", "☀️", explicitId = 281),
                RawWord("Cloud", "/klaʊd/", "A white or gray mass of tiny water droplets floating high in the sky.", "Fluffy white clouds drifted across the blue summer sky.", "clouds,sky", "☁️", explicitId = 284),
                RawWord("Rain", "/reɪn/", "Drops of fresh water that fall from clouds to water plants and rivers.", "Gentle spring rain helped the garden flowers bloom.", "raindrops,nature", "🌧️", explicitId = 285),
                RawWord("Rainbow", "/ˈreɪn.boʊ/", "A colorful arch of red, orange, yellow, green, blue, indigo, and violet in the sky.", "After the rain shower, a bright rainbow appeared across the sky.", "rainbow,landscape", "🌈", explicitId = 286),
                RawWord("Snow", "/snoʊ/", "Soft white ice crystals that fall from the sky when the weather is freezing.", "Fresh white snow covered the pine trees like a blanket.", "snow,winter", "❄️", explicitId = 287),
                RawWord("Wind", "/wɪnd/", "Moving air that rustles tree leaves and helps kites fly high.", "A cool autumn wind blew colorful leaves across the lawn.", "windy,trees", "💨", explicitId = 288),
                RawWord("Storm", "/stɔːrm/", "Strong weather with dark clouds, heavy rain, thunder, and wind.", "We stayed cozy indoors while the summer storm passed by.", "storm,clouds", "⛈️", explicitId = 289),
                RawWord("Lightning", "/ˈlaɪt.nɪŋ/", "A bright flash of electricity in the sky during a thunderstorm.", "A flash of lightning lit up the distant clouds.", "lightning,sky", "⚡", explicitId = 290)
            )
        )
    )
}
