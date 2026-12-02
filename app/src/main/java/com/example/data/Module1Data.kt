package com.example.data

import com.example.model.BiText
import com.example.model.BottleSpec
import com.example.model.MatterCategory
import com.example.model.MatterEnergyItem
import com.example.model.MatterOrEnergy
import com.example.model.ObservationScene
import com.example.model.QuizQuestion
import com.example.model.SceneItem

object Module1Data {

    val observationScenes: List<ObservationScene> = listOf(
        ObservationScene(
            id = "forest",
            title = BiText("Forest Walk", "වනාන්තර චාරිකාව"),
            subtitle = BiText("Trees, stream, breeze & morning sun", "ගස් වැල්, ජල දහර, මඳ සුළඟ සහ හිරු එළිය"),
            emoji = "🌳",
            storySnippet = BiText(
                "Early in the morning we walked into a forest: trees, creepers, flowers, bird songs, warmth of the sun, cool stream, gentle breeze, dragonfly wings glittering in sunlight, and clouds!",
                "හිමිදිරි උදෑසන වනාන්තරයක ඇවිද යද්දී ගස්, වැල්, මල්, කුරුල්ලන්ගේ නාද, හිරුගේ උණුසුම, සිසිල් ජල දහර, මඳ සුළඟ, බත්කූරන්ගේ පියාපත් හිරු රැස් වැටී දිලිසීම හා වලාකුළු දුටුවෙමු."
            ),
            items = listOf(
                SceneItem(
                    id = "f_tree",
                    name = BiText("Trees & Creepers", "ගස් සහ වැල්"),
                    emoji = "🌴",
                    category = MatterCategory.SOLID,
                    hint = BiText("Can you hold a tree trunk? Does it keep its shape?", "ගසක කඳ අල්ලා බැලිය හැකිද? එයට ස්ථිර හැඩයක් තිබේද?"),
                    explanation = BiText("Trees, creepers, and flowers are solids — they have mass, occupy space, and keep a definite shape.", "ගස්, වැල් හා මල් යනු ඝන පදාර්ථ වේ — ඒවාට ස්කන්ධයක් හා නිශ්චිත හැඩයක් ඇත.")
                ),
                SceneItem(
                    id = "f_stream",
                    name = BiText("Water in the Stream", "ජල දහරේ ජලය"),
                    emoji = "💧",
                    category = MatterCategory.LIQUID,
                    hint = BiText("It flows between rocks in the stream!", "එය ගල් අතරින් ගලා යයි!"),
                    explanation = BiText("Stream water flows easily and takes the shape of its riverbed — it is a liquid!", "ජල දහරේ ජලය ගලා යන අතර බඳුනේ හැඩය ගනී — එය ද්‍රවයකි!")
                ),
                SceneItem(
                    id = "f_breeze",
                    name = BiText("Gentle Breeze (Air)", "මඳ සුළඟ (වාතය)"),
                    emoji = "🌬️",
                    category = MatterCategory.GAS,
                    hint = BiText("You can feel it touching your skin, though you cannot see it.", "ඔබට එය ඇසට නොපෙනුනත් සමට සිසිලසක් ලෙස දැනේ."),
                    explanation = BiText("The gentle breeze is moving air — a gas that spreads around us.", "මඳ සුළඟ යනු අවට පැතිර ඇති වාතයයි — එය වායු අවස්ථාවේ පදාර්ථයකි.")
                ),
                SceneItem(
                    id = "f_warmth",
                    name = BiText("Warmth & Sunlight", "හිරුගේ උණුසුම හා හිරු රැස්"),
                    emoji = "☀️",
                    category = MatterCategory.OTHER,
                    hint = BiText("Can you put sunlight or heat inside a jar and weigh it?", "හිරු එළිය හෝ උණුසුම බෝතලයකට දමා කිරා බැලිය හැකිද?"),
                    explanation = BiText("Warmth (heat) and sunlight are forms of Energy, not solid, liquid, or gas matter!", "උණුසුම හා හිරු රැස් යනු ශක්ති වේ — ඒවා ඝන, ද්‍රව හෝ වායු පදාර්ථ නොවේ!")
                ),
                SceneItem(
                    id = "f_birdsong",
                    name = BiText("Songs of Birds", "කුරුල්ලන්ගේ නාදය"),
                    emoji = "🐦",
                    category = MatterCategory.OTHER,
                    hint = BiText("Does sound occupy space inside a box?", "ශබ්දය පෙට්ටියක් තුළ ඉඩක් අත්පත් කර ගනීද?"),
                    explanation = BiText("Bird songs are Sound Energy! Sound has no mass and does not occupy space.", "කුරුලු නාදය යනු ශබ්ද ශක්තියයි! එයට ස්කන්ධයක් හෝ ඉඩක් නොමැත.")
                ),
                SceneItem(
                    id = "f_dragonfly",
                    name = BiText("Dragonfly Wings", "බත්කූරාගේ පියාපත්"),
                    emoji = "🦋",
                    category = MatterCategory.SOLID,
                    hint = BiText("The physical wing itself is a solid part of the insect.", "පියාපත යනු කෘමියාගේ ශරීරයේ ඝන කොටසකි."),
                    explanation = BiText("Dragonfly wings are solid matter (while the glitter is light reflecting off them!).", "බත්කූරාගේ පියාපත් ඝන පදාර්ථ වේ (දිලිසීම යනු ආලෝකයයි).")
                )
            )
        ),
        ObservationScene(
            id = "bakery",
            title = BiText("Traditional Bakery", "සාම්ප්‍රදායික බේකරිය"),
            subtitle = BiText("Kimbula bun, milk tea, smoke & oven heat", "කිඹුලා බනිස්, කිරි තේ, දුම සහ පෝරණු උණුසුම"),
            emoji = "🥐",
            storySnippet = BiText(
                "At the bakery: wonderful aroma, intense heat near the bread oven, warm blast of air, smoke rising to the sky, cool shade under the mango tree, hot milk tea and kimbula banis!",
                "බේකරියට ඇතුළු වූ විට සුවඳ, පාන් පෝරණුව ළඟ දැඩි උණුසුම, උණුසුම් සුළඟ, අහසට නැගෙන දුම, අඹ ගස යට සෙවන, උණු කිරි තේ සහ කිඹුලා බනිස් දුටුවෙමු!"
            ),
            items = listOf(
                SceneItem(
                    id = "b_bun",
                    name = BiText("Kimbula Banis (Bun)", "කිඹුලා බනිස්"),
                    emoji = "🥐",
                    category = MatterCategory.SOLID,
                    hint = BiText("You hold it in your hand to eat.", "ඔබ එය අතින් අල්ලාගෙන ආහාරයට ගනී."),
                    explanation = BiText("Buns and bread have a definite shape and mass — they are solids.", "කිඹුලා බනිස් සහ පාන් යනු ඝන පදාර්ථ වේ.")
                ),
                SceneItem(
                    id = "b_tea",
                    name = BiText("Hot Milk Tea", "උණු කිරි තේ"),
                    emoji = "☕",
                    category = MatterCategory.LIQUID,
                    hint = BiText("Poured into a cup, it takes the cup's shape!", "කෝප්පයට වත් කළ විට කෝප්පයේ හැඩය ගනී!"),
                    explanation = BiText("Milk tea is a liquid! (The heat inside it is heat energy, while the drink itself is a liquid.)", "කිරි තේ යනු ද්‍රවයකි! (එහි ඇති උණුසුම තාප ශක්තියයි.)")
                ),
                SceneItem(
                    id = "b_smoke",
                    name = BiText("Smoke & Aroma", "පෝරණුවේ දුම සහ සුවඳ"),
                    emoji = "💨",
                    category = MatterCategory.GAS,
                    hint = BiText("It rises from the oven and spreads through the air.", "එය පෝරණුවෙන් නැඟී වාතය පුරා පැතිර යයි."),
                    explanation = BiText("Oven gases, steam, and scent vapours spread in the air as gases.", "පෝරණුවෙන් නැගෙන වාෂ්ප හා වාතය වායු අවස්ථාවේ පවතී.")
                ),
                SceneItem(
                    id = "b_heat",
                    name = BiText("Intense Oven Heat", "පෝරණුවේ දැඩි උණුසුම"),
                    emoji = "🔥",
                    category = MatterCategory.OTHER,
                    hint = BiText("Can you hold heat in a cup?", "උණුසුම කෝප්පයකට පුරවා ගත හැකිද?"),
                    explanation = BiText("Heat is Thermal Energy — it does not belong to solid, liquid, or gas matter.", "උණුසුම යනු තාප ශක්තියයි — එය පදාර්ථයක් නොවේ.")
                ),
                SceneItem(
                    id = "b_mango",
                    name = BiText("Mango Tree & Cups", "අඹ ගස සහ වීදුරු"),
                    emoji = "🥭",
                    category = MatterCategory.SOLID,
                    hint = BiText("Rigid objects with definite shape.", "ස්ථිර හැඩයක් ඇති ද්‍රව්‍ය."),
                    explanation = BiText("The mango tree, tables, and cups are all solids.", "අඹ ගස, මේස සහ වීදුරු යනු ඝන පදාර්ථ වේ.")
                )
            )
        ),
        ObservationScene(
            id = "zoo",
            title = BiText("Visit to the Zoo", "සත්තු වත්ත බලන්න යමු"),
            subtitle = BiText("Iron gates, pond water, fish bubbles & sounds", "යකඩ ගේට්ටු, පොකුණේ ජලය, වායු බුබුළු සහ ශබ්ද"),
            emoji = "🐘",
            storySnippet = BiText(
                "At the zoo: vehicle smoke on the road, large iron gates, metal name plates, animal sounds, bright sunlight, hippopotamus in pond water, fish blowing air bubbles, and elephant splashing water!",
                "සත්තු වත්තේදී: වාහන දුම, විශාල යකඩ ගේට්ටු, ලෝහ තහඩු, සතුන්ගේ නාද, හිරු රශ්මිය, පොකුණේ ජලය, මාළුන් පිට කරන වායු බුබුළු සහ ඇතා දැමූ දිය පහර දුටුවෙමු!"
            ),
            items = listOf(
                SceneItem(
                    id = "z_gate",
                    name = BiText("Iron Gate & Metal Plates", "යකඩ ගේට්ටුව හා ලෝහ තහඩු"),
                    emoji = "🪧",
                    category = MatterCategory.SOLID,
                    hint = BiText("Hard, firm, and keeps its shape.", "දැඩි, ස්ථිර හැඩයක් ඇති ද්‍රව්‍ය."),
                    explanation = BiText("Iron gates, cages, and metal plates are solid matter.", "යකඩ ගේට්ටු, කූඩු හා ලෝහ තහඩු ඝන පදාර්ථ වේ.")
                ),
                SceneItem(
                    id = "z_pond",
                    name = BiText("Pond Water & Stream", "පොකුණේ ජලය සහ දිය පහර"),
                    emoji = "🌊",
                    category = MatterCategory.LIQUID,
                    hint = BiText("The hippo splashes in it and water flows along the road!", "හිපපොටේමස් එහි ගිලෙන අතර පාර දිගේ ගලා යයි!"),
                    explanation = BiText("Pond water and the stream flowing down the road are liquids.", "පොකුණේ ජලය සහ පාර දිගේ ගලා යන දිය පහර ද්‍රව පදාර්ථ වේ.")
                ),
                SceneItem(
                    id = "z_bubbles",
                    name = BiText("Air Bubbles from Fish", "මාළුන් පිට කරන වායු බුබුළු"),
                    emoji = "🫧",
                    category = MatterCategory.GAS,
                    hint = BiText("Bubbles rise up through the aquarium water.", "මින්මැදුරේ ජලය තුළින් ඉහළට නගින බුබුළු."),
                    explanation = BiText("Air bubbles and vehicle exhaust gases are in the gaseous state.", "වායු බුබුළු තුළ ඇති වාතය සහ වාහන දුමේ ඇති වායු වායු අවස්ථාවේ පවතී.")
                ),
                SceneItem(
                    id = "z_sounds",
                    name = BiText("Animal Sounds & Laughter", "සතුන්ගේ නාද හා සිනහ හඬ"),
                    emoji = "🔊",
                    category = MatterCategory.OTHER,
                    hint = BiText("You hear it with your ears, not touch it.", "ඔබට කනට ඇසෙන නමුත් අතින් ඇල්ලිය නොහැක."),
                    explanation = BiText("Sounds and bright midday sunlight are Energy — not solid, liquid, or gas.", "සතුන්ගේ නාද හා හිරු රශ්මිය යනු ශක්ති වේ.")
                )
            )
        ),
        ObservationScene(
            id = "candle",
            title = BiText("A Burning Candle", "දහනය වන ඉටි පන්දම"),
            subtitle = BiText("Spot Solid, Liquid, Gas & Energy in one candle!", "එකම ඉටි පන්දමක ඝන, ද්‍රව, වායු හා ශක්ති හඳුනාගන්න!"),
            emoji = "🕯️",
            storySnippet = BiText(
                "Look closely at a burning candle (Tute 01 Section 6): Solid wax & wick, melted liquid wax, invisible gases/vapour rising, plus light and heat!",
                "දැල්වෙන ඉටි පන්දමක් දෙස හොඳින් බලන්න: ඝන ඉටි හා තිරය, දියවූ ද්‍රව ඉටි, ඉහළට නගින වායු/වාෂ්ප සහ ආලෝකය හා තාපය!"
            ),
            items = listOf(
                SceneItem(
                    id = "c_solidwax",
                    name = BiText("Unmelted Candle Wax & Wick", "නොදියවුණු ඉටි කඳ සහ තිරය"),
                    emoji = "🕯️",
                    category = MatterCategory.SOLID,
                    hint = BiText("The hard body of the candle standing upright.", "කෙලින් සිටින ඉටි පන්දමේ තද කොටස."),
                    explanation = BiText("The solid candle body and cotton wick are in the solid state.", "නොදියවුණු ඉටි සහ තිරය ඝන අවස්ථාවේ පවතී.")
                ),
                SceneItem(
                    id = "c_liquidwax",
                    name = BiText("Melted Wax Pool", "දියවූ උණු ඉටි"),
                    emoji = "🫠",
                    category = MatterCategory.LIQUID,
                    hint = BiText("It pools near the top and drips down the side!", "එය මුදුනේ රැඳී පැත්තෙන් බේරී වැටේ!"),
                    explanation = BiText("Melted candle wax flows and drips — it is in the liquid state!", "දියවූ ඉටි ගලා යන බැවින් එය ද්‍රව අවස්ථාවේ පවතී!")
                ),
                SceneItem(
                    id = "c_gas",
                    name = BiText("Wax Vapour & Carbon Dioxide", "ඉටි වාෂ්ප සහ කාබන් ඩයොක්සයිඩ්"),
                    emoji = "🌫️",
                    category = MatterCategory.GAS,
                    hint = BiText("Produced by burning and rises into the air.", "දහනය වීමේදී පිටවී වාතයට එක්වේ."),
                    explanation = BiText("Water vapour, carbon dioxide, and hot wax vapour around the flame are gases.", "දහනයෙන් පිටවන ජල වාෂ්ප, කාබන් ඩයොක්සයිඩ් හා ඉටි වාෂ්ප වායු වේ.")
                ),
                SceneItem(
                    id = "c_flame_light",
                    name = BiText("Light & Heat from Flame", "දැල්ලෙන් ලැබෙන ආලෝකය හා තාපය"),
                    emoji = "✨",
                    category = MatterCategory.OTHER,
                    hint = BiText("Helps you see in the dark and warms your hand.", "අඳුරේ බැලීමට උදව් වන අතර අතට උණුසුම දැනේ."),
                    explanation = BiText("Light and heat emitted by the flame are Energy, not matter!", "දැල්ලෙන් පිටවන ආලෝකය හා තාපය ශක්ති වේ!")
                )
            )
        ),
        ObservationScene(
            id = "kitchen_bag",
            title = BiText("Kitchen, School Bag & Tricky Items", "මුළුතැන්ගෙය, පොත් බෑගය සහ අපහසු ද්‍රව්‍ය"),
            subtitle = BiText("Includes Activity Box 02 borderline items!", "Activity Box 02 හි වර්ග කිරීමට අපහසු ද්‍රව්‍ය ද ඇතුළත්ය!"),
            emoji = "🎒",
            storySnippet = BiText(
                "From Tute 01 Activity Box 02 & Exercises 01-02: Kitchen items, school bag items, AND tricky substances like Jam, Ice Cream, Marmite, Jelly, and Glue!",
                "මුළුතැන්ගෙය හා පොත් බෑගයේ ද්‍රව්‍ය සමඟ ජෑම්, අයිස්ක්‍රීම්, මාමයිට්, ජෙලි සහ ගම් වැනි නිශ්චිතව වර්ග කළ නොහැකි ද්‍රව්‍ය!"
            ),
            items = listOf(
                SceneItem(
                    id = "kb_sugar_books",
                    name = BiText("Sugar Jar, Spoon & Exercise Books", "සීනි බෝතලය, හැන්ද සහ පොත්"),
                    emoji = "📘",
                    category = MatterCategory.SOLID,
                    hint = BiText("Found on the kitchen table or inside your school bag.", "මුළුතැන්ගෙයි මේසයේ හෝ පොත් බෑගයේ ඇති ස්ථිර හැඩැති දෑ."),
                    explanation = BiText("Books, pencils, rulers, sugar crystals, and spoons are solids.", "පොත්, පැන්සල්, අඩි රූල්, සීනි හා හැඳි ඝන පදාර්ථ වේ.")
                ),
                SceneItem(
                    id = "kb_milk_water",
                    name = BiText("Milk & Drinking Water Bottle", "කිරි සහ පානීය ජල බෝතලය"),
                    emoji = "🥛",
                    category = MatterCategory.LIQUID,
                    hint = BiText("You drink these from a bottle or glass.", "බෝතලයකින් හෝ වීදුරුවකින් පානය කරයි."),
                    explanation = BiText("Milk, coconut oil, and drinking water are liquids.", "කිරි, පොල්තෙල් හා ජලය ද්‍රව පදාර්ථ වේ.")
                ),
                SceneItem(
                    id = "kb_lpg_steam",
                    name = BiText("Cooking Gas (LP Gas) & Steam", "ගෑස් සිලින්ඩරයේ වායුව සහ හුමාලය"),
                    emoji = "♨️",
                    category = MatterCategory.GAS,
                    hint = BiText("Steam rises from the boiling pot on the stove.", "ලිපේ උයන භාජනයෙන් ඉහළට නගින හුමාලය."),
                    explanation = BiText("LP gas (when released to burn), air in your lunchbox, and steam are gases.", "ගෑස්, හුමාලය සහ හිස් අවකාශයේ ඇති වාතය වායු වේ.")
                ),
                SceneItem(
                    id = "kb_jam",
                    name = BiText("Jam & Marmite", "ජෑම් සහ මාමයිට්"),
                    emoji = "🍓",
                    category = MatterCategory.OTHER,
                    hint = BiText("Are they firm like a rock, or runny like water? Neither clearly!", "ඒවා ගලක් මෙන් තද ද? ජලය මෙන් ගලා යයිද? නිශ්චිතව කීම අපහසුයි!"),
                    explanation = BiText("Tute 01 Activity Box 02 teaches that Jam, Marmite, Ice Cream, Jelly, and Glue cannot be clearly placed into just Solid or Liquid!", "ජෑම්, මාමයිට්, අයිස්ක්‍රීම්, ජෙලි සහ ගම් යනු ඝන, ද්‍රව හෝ වායු ලෙස එකවර නිශ්චිතව වර්ග කළ නොහැකි පදාර්ථ වේ!")
                ),
                SceneItem(
                    id = "kb_jelly_glue",
                    name = BiText("Jelly, Ice Cream & Glue", "ජෙලි, අයිස්ක්‍රීම් සහ ගම්"),
                    emoji = "🍮",
                    category = MatterCategory.OTHER,
                    hint = BiText("Semi-solid / soft mixtures from Tute 01 page 13.", "පළමු නිබන්ධනයේ 13 වන පිටුවේ ඇති විශේෂ උදාහරණ."),
                    explanation = BiText("Jelly, ice cream, and glue are matter, yet they do not fit neatly into strict Solid or Liquid boxes.", "ජෙලි, අයිස්ක්‍රීම් සහ ගම් පදාර්ථ වුවද ඒවා ඝන හෝ ද්‍රව ලෙස නිශ්චිතව වර්ග කිරීම අපහසුය.")
                )
            )
        )
    )

    val matterEnergyItems: List<MatterEnergyItem> = listOf(
        MatterEnergyItem(
            id = "me_wood",
            name = BiText("Wooden Block", "ලී කුට්ටිය"),
            emoji = "🪵",
            answer = MatterOrEnergy.MATTER,
            hint = BiText("Does it have mass and take up space on a table?", "එයට ස්කන්ධයක් ඇති අතර මේසය මත ඉඩක් ගනීද?"),
            explanation = BiText("Yes! A wooden block has mass and occupies space, so it is Matter (Solid).", "ඔව්! ලී කුට්ටියට ස්කන්ධයක් ඇති අතර ඉඩක් අත්පත් කර ගන්නා බැවින් එය පදාර්ථයකි (ඝන).")
        ),
        MatterEnergyItem(
            id = "me_sunlight",
            name = BiText("Sunlight", "සූර්ය රශ්මිය"),
            emoji = "☀️",
            answer = MatterOrEnergy.ENERGY,
            hint = BiText("Can you weigh sunlight on a balance?", "සූර්ය රශ්මිය තරාදියකින් කිරිය හැකිද?"),
            explanation = BiText("Sunlight has no mass and occupies no space — it is Energy!", "සූර්ය රශ්මියට ස්කන්ධයක් නැත, අවකාශයේ ඉඩක් නොගනී — එය ශක්තියකි!")
        ),
        MatterEnergyItem(
            id = "me_milk",
            name = BiText("Milk", "කිරි"),
            emoji = "🥛",
            answer = MatterOrEnergy.MATTER,
            hint = BiText("It fills a cup and makes the cup heavier.", "එය කෝප්පය පුරවන අතර කෝප්පයේ බර වැඩි කරයි."),
            explanation = BiText("Milk has mass and occupies space inside the cup — it is Matter (Liquid).", "කිරිවලට ස්කන්ධයක් හා පරිමාවක් ඇති බැවින් එය පදාර්ථයකි (ද්‍රව).")
        ),
        MatterEnergyItem(
            id = "me_horn",
            name = BiText("Sound of a Horn", "නළා හඬ"),
            emoji = "📯",
            answer = MatterOrEnergy.ENERGY,
            hint = BiText("Can you trap the sound of a horn inside a bottle and weigh it?", "නළා හඬක් බෝතලයක දමා කිරා බැලිය හැකිද?"),
            explanation = BiText("Sound has no mass and does not occupy space — it is Sound Energy!", "ශබ්දයට ස්කන්ධයක් හෝ ඉඩක් නැත — එය ශබ්ද ශක්තියයි!")
        ),
        MatterEnergyItem(
            id = "me_oxygen",
            name = BiText("Oxygen Gas", "ඔක්සිජන් වායුව"),
            emoji = "🫧",
            answer = MatterOrEnergy.MATTER,
            hint = BiText("Think carefully! Gases in a balloon or tank — do they have mass?", "හොඳින් සිතන්න! වායුවකට ස්කන්ධයක් සහ ඉඩක් තිබේද?"),
            explanation = BiText("Oxygen is a gas, and ALL gases have mass and occupy space — so Oxygen is Matter!", "ඔක්සිජන් යනු වායුවකි. සියලුම වායුවලට ස්කන්ධයක් ඇති අතර ඉඩක් ගන්නා නිසා එය පදාර්ථයකි!")
        ),
        MatterEnergyItem(
            id = "me_bulb",
            name = BiText("Light of a Light Bulb", "විදුලි බුබුළක එළිය"),
            emoji = "💡",
            answer = MatterOrEnergy.ENERGY,
            hint = BiText("The glass bulb is matter, but what about the LIGHT coming from it?", "වීදුරු බුබුළ පදාර්ථයක් වුවත් එයින් පිටවන එළිය කුමක්ද?"),
            explanation = BiText("The light emitted by the bulb has no mass and takes up no space — it is Light Energy!", "විදුලි බුබුළෙන් නිකුත් වන එළියට ස්කන්ධයක් නැත — එය ආලෝක ශක්තියයි!")
        ),
        MatterEnergyItem(
            id = "me_heat",
            name = BiText("Heat from a Stove", "ලිපේ උණුසුම"),
            emoji = "🔥",
            answer = MatterOrEnergy.ENERGY,
            hint = BiText("You feel it warming your hands, not taking up room like water or wood.", "එය අතට උණුසුමක් ලෙස දැනුනත් ජලය හෝ ලී මෙන් ඉඩක් නොගනී."),
            explanation = BiText("Heat is Energy — it has no mass and does not occupy space.", "තාපය යනු ශක්තියකි — එයට ස්කන්ධයක් හෝ ඉඩක් නැත.")
        ),
        MatterEnergyItem(
            id = "me_air",
            name = BiText("Air inside a Balloon", "බැලූනය තුළ ඇති වාතය"),
            emoji = "🎈",
            answer = MatterOrEnergy.MATTER,
            hint = BiText("Remember Tute 02: inflating a balloon makes it heavier and bigger!", "නිබන්ධනය 02 මතකද? වාතය පිරවූ විට බැලූනය විශාල හා බර වේ!"),
            explanation = BiText("Air has mass and occupies space inside the balloon — so air is Matter!", "වාතයට ස්කන්ධයක් ඇති අතර බැලූනය තුළ ඉඩක් ගන්නා නිසා එය පදාර්ථයකි!")
        )
    )

    val sixBottles: List<BottleSpec> = listOf(
        BottleSpec(
            id = "A",
            label = BiText("Bottle A", "A බෝතලය"),
            contentsDesc = BiText("Water until half full (lid closed)", "අඩක් පිරෙන තෙක් ජලය (මූඩිය වසා ඇත)"),
            fillFraction = 0.5f,
            hasMarbles = false,
            hasWater = true,
            hasAir = true,
            hint = BiText("Look at the top half above the water — is it truly empty, or filled with air?", "ජලයට ඉහළින් ඇති අඩ හිස් ද, නැතිනම් වාතය පිරී තිබේද?"),
            explanation = BiText("Bottle A contains Liquid (water) in the bottom half AND Gas (air) in the top half!", "A බෝතලයේ පහළ අඩේ ද්‍රව (ජලය) සහ ඉහළ අඩේ වායු (වාතය) ඇත!")
        ),
        BottleSpec(
            id = "B",
            label = BiText("Bottle B", "B බෝතලය"),
            contentsDesc = BiText("Marbles until half full (lid closed)", "අඩක් පිරෙන තෙක් වීදුරු බෝල"),
            fillFraction = 0.5f,
            hasMarbles = true,
            hasWater = false,
            hasAir = true,
            hint = BiText("Marbles are solids. What fills the spaces between and above the marbles?", "වීදුරු බෝල ඝන වේ. බෝල අතර හා ඉහළින් ඇති ඉඩෙහි කුමක් තිබේද?"),
            explanation = BiText("Bottle B contains Solid (marbles) AND Gas (air between the marbles and at the top)!", "B බෝතලයේ ඝන (වීදුරු බෝල) සහ වායු (වාතය) අඩංගු වේ!")
        ),
        BottleSpec(
            id = "C",
            label = BiText("Bottle C", "C බෝතලය"),
            contentsDesc = BiText("Left empty without adding anything (lid closed)", "කිසිවක් එකතු නොකර හිස් බෝතලය"),
            fillFraction = 0f,
            hasMarbles = false,
            hasWater = false,
            hasAir = true,
            hint = BiText("Even an 'empty' closed bottle is full of something invisible!", "'හිස්' බෝතලයක් තුළ පවා අපට නොපෙනෙන දෙයක් පිරී ඇත!"),
            explanation = BiText("Bottle C is filled with Air — so it contains Gas!", "C බෝතලය තුළ වාතය පිරී ඇත — එනම් වායු අවස්ථාවේ පදාර්ථ ඇත!")
        ),
        BottleSpec(
            id = "D",
            label = BiText("Bottle D", "D බෝතලය"),
            contentsDesc = BiText("Water and marbles until half full", "අඩක් පිරෙන තෙක් ජලය සහ වීදුරු බෝල"),
            fillFraction = 0.5f,
            hasMarbles = true,
            hasWater = true,
            hasAir = true,
            hint = BiText("Check all three: marbles, water, and the space above!", "මේ තුනම බලන්න: වීදුරු බෝල, ජලය සහ ඉහළ හිස් අවකාශය!"),
            explanation = BiText("Bottle D has ALL THREE states: Solid (marbles), Liquid (water), and Gas (air above)!", "D බෝතලයේ අවස්ථා තුනම ඇත: ඝන (බෝල), ද්‍රව (ජලය) සහ වායු (වාතය)!")
        ),
        BottleSpec(
            id = "E",
            label = BiText("Bottle E", "E බෝතලය"),
            contentsDesc = BiText("Water until completely full to the brim", "සම්පූර්ණයෙන්ම පිරෙන තෙක් ජලය"),
            fillFraction = 1.0f,
            hasMarbles = false,
            hasWater = true,
            hasAir = false,
            hint = BiText("If water fills 100% of the space up to the lid, is there room for air?", "ජලය මූඩිය දක්වා 100% ක් පිරී ඇත්නම් වාතයට ඉඩක් තිබේද?"),
            explanation = BiText("Bottle E is completely full of water, so it contains ONLY Liquid!", "E බෝතලය ජලයෙන් සම්පූර්ණයෙන්ම පිරී ඇති බැවින් එහි ඇත්තේ ද්‍රව පමණි!")
        ),
        BottleSpec(
            id = "F",
            label = BiText("Bottle F", "F බෝතලය"),
            contentsDesc = BiText("Marbles and water until completely full", "සම්පූර්ණයෙන්ම පිරෙන තෙක් වීදුරු බෝල සහ ජලය"),
            fillFraction = 1.0f,
            hasMarbles = true,
            hasWater = true,
            hasAir = false,
            hint = BiText("Water fills every tiny gap between the marbles right up to the top!", "බෝල අතර ඇති සියලුම හිඩැස් මුදුන දක්වාම ජලයෙන් පිරී ඇත!"),
            explanation = BiText("Bottle F contains Solid (marbles) and Liquid (water) — no air space left!", "F බෝතලයේ ඝන (වීදුරු බෝල) සහ ද්‍රව (ජලය) පමණක් ඇත — වාතයට ඉඩක් නැත!")
        )
    )

    val module1Quiz: List<QuizQuestion> = listOf(
        QuizQuestion(
            id = "m1_q1",
            moduleId = 1,
            emoji = "🌍",
            prompt = BiText(
                "Everything in our environment can be divided into two main categories. What are they?",
                "අප අවට පරිසරයේ හමුවන ඕනෑම දෙයක් ප්‍රධාන කොටස් දෙකකට බෙදිය හැකිය. ඒවා මොනවාද?"
            ),
            options = listOf(
                BiText("Matter and Energy", "පදාර්ථ සහ ශක්ති"),
                BiText("Water and Air", "ජලය සහ වාතය"),
                BiText("Rocks and Light", "ගල් සහ ආලෝකය"),
                BiText("Heat and Sound", "තාපය සහ ශබ්දය")
            ),
            correctIndex = 0,
            hint = BiText("Look at the chart in Tute 01 Section 5!", "පළමු නිබන්ධනයේ 5 වන කොටසේ සටහන මතක් කරන්න!"),
            explanation = BiText("Things around us are divided into Matter (which has mass & occupies space) and Energy (which does not).", "අප අවට ඇති දෑ පදාර්ථ (Matter) සහ ශක්ති (Energy) ලෙස ප්‍රධාන කොටස් දෙකකට බෙදේ.")
        ),
        QuizQuestion(
            id = "m1_q2",
            moduleId = 1,
            emoji = "🍓",
            prompt = BiText(
                "Which set of items from Activity Box 02 cannot be clearly classified into just Solid, Liquid, or Gas?",
                "Activity Box 02 හි ඝන, ද්‍රව හෝ වායු ලෙස නිශ්චිතව වර්ග කළ නොහැකි ද්‍රව්‍ය කාණ්ඩය කුමක්ද?"
            ),
            options = listOf(
                BiText("Iron nail, milk, oxygen", "යකඩ ඇණය, කිරි, ඔක්සිජන්"),
                BiText("Jam, ice cream, marmite, jelly, glue", "ජෑම්, අයිස්ක්‍රීම්, මාමයිට්, ජෙලි, ගම්"),
                BiText("Stone, coconut oil, steam", "ගල්, පොල්තෙල්, හුමාලය"),
                BiText("Book, pencil, ruler", "පොත, පැන්සල, අඩි රූල")
            ),
            correctIndex = 1,
            hint = BiText("Think of the 5 illustrated jars/foods on page 13 of Tute 01!", "නිබන්ධනයේ 13 වන පිටුවේ ඇති පින්තූර 5 මතක් කරන්න!"),
            explanation = BiText("Jam, ice cream, marmite, jelly, and glue are matter that behave partly like solids and partly like liquids, so they don't fit cleanly into one group.", "ජෑම්, අයිස්ක්‍රීම්, මාමයිට්, ජෙලි සහ ගම් ඝන හා ද්‍රව දෙකේම ගති පෙන්වන බැවින් එක කාණ්ඩයකට වෙන් කිරීම අපහසුය.")
        ),
        QuizQuestion(
            id = "m1_q3",
            moduleId = 1,
            emoji = "🍾",
            prompt = BiText(
                "In Practical 01, which bottle contains ALL THREE states of matter (Solid, Liquid, and Gas)?",
                "ප්‍රායෝගික ක්‍රියාකාරකම් 01 හි ඝන, ද්‍රව සහ වායු යන අවස්ථා 3 ම අඩංගු බෝතලය කුමක්ද?"
            ),
            options = listOf(
                BiText("Bottle A (half water)", "A බෝතලය (අඩක් ජලය)"),
                BiText("Bottle C (empty)", "C බෝතලය (හිස්)"),
                BiText("Bottle D (half marbles + water)", "D බෝතලය (අඩක් බෝල හා ජලය)"),
                BiText("Bottle F (full marbles + water)", "F බෝතලය (සම්පූර්ණයෙන් බෝල හා ජලය)")
            ),
            correctIndex = 2,
            hint = BiText("It needs marbles (solid), water (liquid), AND space left at the top for air (gas)!", "එහි බෝල (ඝන), ජලය (ද්‍රව) සහ ඉහළින් වාතය (වායු) සඳහා ඉඩක් තිබිය යුතුය!"),
            explanation = BiText("Bottle D is half filled with marbles and water, leaving the top half filled with air — so Solid, Liquid, and Gas are all inside!", "D බෝතලය අඩක් බෝල හා ජලයෙන් පිරී ඇති බැවින් ඉහළ අඩේ වාතය ද ඇත. එනිසා අවස්ථා 3 ම එහි ඇත!")
        )
    )
}
