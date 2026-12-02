package com.example.data

import com.example.model.BiText
import com.example.model.QuizQuestion
import com.example.model.SolidPropertyCardItem
import com.example.model.SolidPropertyType
import com.example.model.StoryEpisode

object Module3Data {

    val storyEpisodes: List<StoryEpisode> = listOf(
        StoryEpisode(
            id = "puppies",
            title = BiText("The Little Puppies' Play in the Garden", "පුංචි බලු පැටවුන්ගේ මිදුලේ සෙල්ලම"),
            emoji = "🐶",
            story = BiText(
                "Tommy, Charlie, and Rosie chased each other in the garden. Tommy tripped and a clay flowerpot fell onto a stone ledge — shattering into pieces without bending! Frightened, Charlie bit and flattened a rubber ball, while Rosie & Tommy stretched a rubber band; when released, both returned to their original shape! Next, Tommy tried rolling a bone across rough sandy ground, where it got stuck; Charlie placed it on smooth tiles and it slid fast! At dusk, lamplight shone on brand-new metal food bowls, dazzling their eyes.",
                "ටොමී, චාලි සහ රෝසි මිදුලේ සෙල්ලම් කරද්දී ටොමීගේ කකුල පැටලී මැටි මල් පෝච්චිය ගල් බැම්ම මත වැටී කුඩා කැබලිවලට කැඩී විසිරී ගියේය! පසුව චාලි රබර් බෝලය දත්වලින් තද කළ අතර රෝසි හා ටොමී රබර් පටිය ඇද දිගු කළහ; අතහැරිය සැණින් ඒවා පෙර හැඩයටම පත් විය! අනතුරුව වැලි පාරේ රළු බව නිසා නතර වූ ඇටකටුව ටයිල් පොළොවේදී වේගයෙන් ලිස්සා ගියේය. සවස විදුලි එළියෙන් අලුත් ලෝහ පිඟන් දිලිසෙන්නට විය."
            ),
            questions = listOf(
                QuizQuestion(
                    id = "m3_p1",
                    moduleId = 3,
                    emoji = "🪴",
                    prompt = BiText(
                        "The clay flowerpot did not bend or stretch — it shattered into pieces when it hit the stone. Which property of solids is this?",
                        "මැටි මල් පෝච්චිය නැමීමක් හෝ ඇදීමක් නොවී ගල මත වැටුණු සැණින් කැඩී විසිරී ගියේ කුමන ගුණය නිසාද?"
                    ),
                    options = listOf(
                        BiText("Brittleness", "භංගුරතාව (Brittleness)"),
                        BiText("Elasticity", "ප්‍රත්‍යාස්ථතාව (Elasticity)"),
                        BiText("Lustre", "ප්‍රභාමත් බව (Lustre)"),
                        BiText("Smooth texture", "සුමට වයනය")
                    ),
                    correctIndex = 0,
                    hint = BiText("Breaking easily into pieces without bending when struck or dropped.", "පහරක් වැදුණු විට නොනැමී කැබලිවලට කැඩී යාමේ ගුණය."),
                    explanation = BiText("Brittleness is the property of breaking/shattering easily into pieces when a force is applied (like clay pots, biscuits, glass, chalk).", "බලයක් යෙදූ විට නොනැමී කැබලිවලට කැඩී යාමේ ගුණය භංගුරතාව (Brittleness) ලෙස හැඳින්වේ.")
                ),
                QuizQuestion(
                    id = "m3_p2",
                    moduleId = 3,
                    emoji = "🎾",
                    prompt = BiText(
                        "Both the flattened rubber ball and stretched rubber band returned to their exact original shape when released. Which property is this?",
                        "චාලි තද කළ රබර් බෝලයත්, රෝසි හා ටොමී ඇදපු රබර් පටියත් අතහැරිය විට පෙර හැඩයටම පැමිණීම කුමන ගුණයද?"
                    ),
                    options = listOf(
                        BiText("Elasticity", "ප්‍රත්‍යාස්ථතාව (Elasticity)"),
                        BiText("Brittleness", "භංගුරතාව (Brittleness)"),
                        BiText("Lustre", "ප්‍රභාමත් බව (Lustre)"),
                        BiText("Rough texture", "රළු වයනය")
                    ),
                    correctIndex = 0,
                    hint = BiText("Returning to original shape & size after stretching or squeezing!", "ඇදීමෙන් හෝ තද කිරීමෙන් පසු නැවත මුල් පිහිටීමට පැමිණීම!"),
                    explanation = BiText("Elasticity is the property of returning to original shape and size once the stretching or pressing force is removed!", "බලය ඉවත් කළ පසු නැවත මුල් හැඩයට හා ප්‍රමාණයට පැමිණීමේ ගුණය ප්‍රත්‍යාස්ථතාව (Elasticity) නම් වේ!")
                ),
                QuizQuestion(
                    id = "m3_p3",
                    moduleId = 3,
                    emoji = "🦴",
                    prompt = BiText(
                        "Why did the bone stop halfway on the sandy path, yet slide rapidly on the tiled floor?",
                        "වැලි පාරේදී ඇටකටුව අතරමග නතර වී ටයිල් පොළොවේදී වේගයෙන් ලිස්සා ගියේ කුමන ගුණයේ වෙනස නිසාද?"
                    ),
                    options = listOf(
                        BiText("Texture — sandy path is rough, tiled floor is smooth", "වයනය — වැලි පාර රළු වන අතර ටයිල් පොළොව සුමටය"),
                        BiText("Lustre — tiles shine in the dark", "දිස්නය — ටයිල් දිලිසෙන නිසා"),
                        BiText("Brittleness — sand breaks easily", "භංගුරතාව — වැලි කැඩෙන නිසා"),
                        BiText("Elasticity — the bone stretches", "ප්‍රත්‍යාස්ථතාව — ඇටකටුව ඇදෙන නිසා")
                    ),
                    correctIndex = 0,
                    hint = BiText("Feel the difference between coarse sand and slick tiles!", "රළු වැලි හා සිනිඳු ටයිල් අතර ස්පර්ශ වෙනස සිතන්න!"),
                    explanation = BiText("Texture describes how smooth or rough a solid's surface is. Rough surfaces slow sliding down; smooth surfaces let objects glide!", "මතුපිට සුමට ද රළු ද යන්න වයනය (Texture) වේ. රළු මතුපිටකදී ලිස්සා යාම අඩු වන අතර සුමට මතුපිටකදී වේගයෙන් ලිස්සා යයි.")
                ),
                QuizQuestion(
                    id = "m3_p4",
                    moduleId = 3,
                    emoji = "🥣",
                    prompt = BiText(
                        "Why did the brand-new metal feeding bowls radiate a dazzling shine when the lamplight hit them?",
                        "විදුලි ලාම්පු එළිය වැටුණු විට අලුත් ලෝහ පිඟන්වලින් දෑස් නිලංකාර කරවන එළියක් විහිදුණේ කුමන ගුණය නිසාද?"
                    ),
                    options = listOf(
                        BiText("Lustre / Shininess", "ප්‍රභාමත් බව / දිස්නය (Lustre)"),
                        BiText("Brittleness", "භංගුරතාව"),
                        BiText("Elasticity", "ප්‍රත්‍යාස්ථතාව"),
                        BiText("Roughness", "රළු බව")
                    ),
                    correctIndex = 0,
                    hint = BiText("Metals reflect light from their surfaces!", "ලෝහ මතුපිටින් ආලෝකය පරාවර්තනය කර දිලිසේ!"),
                    explanation = BiText("Lustre (Shininess) is the shiny nature of a solid's surface when light falls on it — common in metals like stainless steel, silver, and gold.", "ආලෝකය වැටුණු විට මතුපිට දිලිසෙන සුළු බව ප්‍රභාමත් බව / දිස්නය (Lustre) නම් වේ.")
                )
            )
        ),
        StoryEpisode(
            id = "cave",
            title = BiText("The Shining Treasure in the Dark Cave", "අන්ධකාර ගුහාවේ දිලිසෙන නිධානය"),
            emoji = "🪙",
            story = BiText(
                "Amara and Nayani explored a pitch-dark stone cave with a small flashlight. A round object hit Amara's foot. When Nayani pointed the flashlight at it, it shone brilliantly with a silvery glow — a smooth silver coin! Beside it lay a block of granite that showed no shine at all and felt coarse and rough to touch.",
                "අමරා සහ නයනි අඳුරු ගල් ගුහාවක් තුළට කුඩා විදුලි පන්දමක් රැගෙන ගියහ. අමරාගේ කකුලේ ගැටුණු රවුම් වස්තුවට විදුලි එළිය යොමු කළ විට එය රිදී පැහැයෙන් දීප්තිමත්ව බැබළුණි — එය මතුපිට හරිම සිනිඳු රිදී කාසියකි! ඒ අසල තිබූ කළුගල් කුට්ටියේ කිසිදු දිලිසීමක් නොතිබූ අතර අත සීරෙන තරම් රළු විය."
            ),
            questions = listOf(
                QuizQuestion(
                    id = "m3_c1",
                    moduleId = 3,
                    emoji = "🔦",
                    prompt = BiText(
                        "What caused the silver coin to shine brightly in the flashlight beam while the granite block did not?",
                        "විදුලි පන්දම් එළිය හමුවේ රිදී කාසිය බැබළීමට හේතු වූ භෞතික ගුණය කුමක්ද?"
                    ),
                    options = listOf(
                        BiText("The silver coin has Lustre; granite is non-lustrous", "රිදී කාසියට ප්‍රභාමත් බව (දිස්නය) ඇත; කළුගල් ප්‍රභාමත් නැත"),
                        BiText("The silver coin is brittle", "රිදී කාසිය භංගුර වේ"),
                        BiText("Granite is elastic", "කළුගල් ප්‍රත්‍යාස්ථ වේ"),
                        BiText("The coin produces its own electricity", "කාසිය විදුලිය නිපදවයි")
                    ),
                    correctIndex = 0,
                    hint = BiText("Think of the property that makes metals popular for jewellery!", "ආභරණ සෑදීමට රන්, රිදී තෝරා ගන්නේ කුමන ගුණය නිසාද?"),
                    explanation = BiText("Lustre! Metals like silver and gold reflect light and shine brightly — which is also why metals are used to make jewellery.", "ප්‍රභාමත් බව (Lustre)! රිදී හා රන් වැනි ලෝහ ආලෝකය පරාවර්තනය කර දිලිසෙන නිසා ආභරණ සෑදීමට යොදා ගනී.")
                ),
                QuizQuestion(
                    id = "m3_c2",
                    moduleId = 3,
                    emoji = "🪨",
                    prompt = BiText(
                        "Nayani felt that the coin was very smooth while the granite was coarse and rough. Which physical property was demonstrated?",
                        "කාසිය සිනිඳු බවත් කළුගල් කුට්ටිය රළු බවත් ස්පර්ශයෙන් දැනීමෙන් පැහැදිලි වන ගුණය කුමක්ද?"
                    ),
                    options = listOf(
                        BiText("Texture", "වයනය (Texture)"),
                        BiText("Brittleness", "භංගුරතාව"),
                        BiText("Elasticity", "ප්‍රත්‍යාස්ථතාව"),
                        BiText("Mass", "ස්කන්ධය")
                    ),
                    correctIndex = 0,
                    hint = BiText("You feel this property with your fingertips even with your eyes closed!", "ඇස් පියාගෙන ඇඟිලි තුඩුවලින් ස්පර්ශ කර හඳුනාගන්නා ගුණය!"),
                    explanation = BiText("Texture is the smoothness or roughness of a solid's surface felt by touch.", "මතුපිට පෘෂ්ඨය සුමට ද රළු ද යන්න ස්පර්ශයෙන් හඳුනාගන්නා ගුණය වයනය (Texture) නම් වේ.")
                )
            )
        ),
        StoryEpisode(
            id = "carrom",
            title = BiText("The Secret of the Carrom Board", "කැරම් පුවරුවේ රහස"),
            emoji = "🎯",
            story = BiText(
                "Mihiran and Sachin were playing carrom, but the carrom men stopped halfway because the board felt very rough. Sachin brought a bottle of white carrom powder, sprinkled and rubbed it across the board. Immediately, the striker and carrom men slid smoothly at great speed straight into the pocket!",
                "මිහිරාන් හා සචින් කැරම් ක්‍රීඩා කරද්දී කැරම් ලෑල්ල රළු නිසා ඉත්තන් ලිස්සා ගියේ නැත. සචින් සුදු පැහැති කැරම් පවුඩර් ස්වල්පයක් ඉස පුවරුව පුරා ඇතිල්ලූ විට පුවරුව හොඳටම සුමට වී ඉත්තන් වේගයෙන් ලිස්සා පොකට්ටුව තුළට වැටුණි!"
            ),
            questions = listOf(
                QuizQuestion(
                    id = "m3_cb1",
                    moduleId = 3,
                    emoji = "✨",
                    prompt = BiText(
                        "What change happened to the carrom board's surface after applying carrom powder?",
                        "කැරම් පවුඩර් යෙදීමෙන් පසු පුවරුවේ මතුපිට වයනයට සිදුවූ වෙනස කුමක්ද?"
                    ),
                    options = listOf(
                        BiText("The rough texture changed into a smooth texture", "රළු වයනය නැතිවී මතුපිට සුමට වයනයක් බවට පත් විය"),
                        BiText("The board became elastic", "පුවරුව ප්‍රත්‍යාස්ථ විය"),
                        BiText("The board became brittle", "පුවරුව භංගුර විය"),
                        BiText("The board turned into a liquid", "පුවරුව ද්‍රවයක් විය")
                    ),
                    correctIndex = 0,
                    hint = BiText("Why did the striker slide fast afterwards?", "ඉන්පසු ඉත්තන් වේගයෙන් ලිස්සා ගියේ ඇයි?"),
                    explanation = BiText("Carrom powder fills tiny surface bumps, changing a rough texture into a very smooth texture so pieces slide easily.", "කැරම් පවුඩර් මඟින් රළු වයනය නැති කර මතුපිට සුමට කරන බැවින් ඉත්තන් පහසුවෙන් ලිස්සා යයි.")
                ),
                QuizQuestion(
                    id = "m3_cb2",
                    moduleId = 3,
                    emoji = "👟",
                    prompt = BiText(
                        "In contrast, why are shoe soles and vehicle tyres made with a ROUGH texture?",
                        "සපත්තු අඩිය සහ වාහන ටයර් රළු වයනයකින් යුතුව සාදන්නේ මන්ද?"
                    ),
                    options = listOf(
                        BiText("To increase grip and prevent slipping!", "ලිස්සා යාම වැළැක්වීමට සහ පොළොවට හොඳින් අල්ලා සිටීමට!"),
                        BiText("To make them shine like silver", "රිදී මෙන් දිලිසීමට"),
                        BiText("So they shatter easily when dropped", "බිම වැටුණු විට පහසුවෙන් කැඩී යාමට"),
                        BiText("To make them heavier", "ඒවායේ බර වැඩි කිරීමට")
                    ),
                    correctIndex = 0,
                    hint = BiText("Imagine walking on wet tiles with completely smooth shoes!", "තෙත ටයිල් මත සුමට අඩි ඇති සපත්තු දමා ඇවිදින විට කුමක් වේද?"),
                    explanation = BiText("Just like rough bathroom tiles, rough shoe soles and vehicle tyres prevent dangerous slipping and give strong grip on roads!", "නානකාමර රළු ටයිල් මෙන්ම, සපත්තු අඩි හා ටයර් රළු කිරීමෙන් ලිස්සා යාම වළක්වා ආරක්ෂිතව ගමන් කළ හැක.")
                )
            )
        )
    )

    val solidPropertyItems: List<SolidPropertyCardItem> = listOf(
        SolidPropertyCardItem(
            id = "sp_teat",
            name = BiText("Baby Milk Bottle Teat & Elastic Band", "ළදරු කිරි බෝතල් සූප්පු හා ඉලාස්ටික් පටි"),
            emoji = "🍼",
            property = SolidPropertyType.ELASTICITY,
            detail = BiText("Squeezed or stretched, then springs back!", "මිරිකා හෝ ඇද අතහැරිය විට මුල් හැඩයටම එයි!"),
            hint = BiText("Does it break, shine, feel rough, or bounce back to shape?", "එය කැඩේද, දිලිසේද, රළු ද, නැතිනම් මුල් හැඩයට පැමිණේද?"),
            explanation = BiText("Baby bottle teats, elastic bands in clothes, springs, catapult straps, and vehicle tyres rely on Elasticity!", "ළදරු සූප්පු, ඇඳුම්වල ඉලාස්ටික් පටි, දුනු, කැටපෝල පටි සහ වාහන ටයර් ප්‍රත්‍යාස්ථතාව මත ක්‍රියා කරයි!")
        ),
        SolidPropertyCardItem(
            id = "sp_biscuit",
            name = BiText("Crisp Biscuits & Chalk Sticks", "බිස්කට් සහ හුණු කූරු"),
            emoji = "🍪",
            property = SolidPropertyType.BRITTLENESS,
            detail = BiText("Snaps cleanly when bent or tapped!", "නැමූ හෝ පහර දුන් විට කැබලිවලට කැඩී යයි!"),
            hint = BiText("Remember Activity 2 with the hammer: tile, dry biscuit, glass, charcoal!", "මිටියෙන් තට්ටු කළ පරීක්ෂණය මතකද: ටයිල්, වියළි බිස්කට්, වීදුරු, අඟුරු!"),
            explanation = BiText("Making crisp biscuits, chalk sticks, porcelain/glassware, and clay pots uses Brittleness!", "බිස්කට් සැකසීම, හුණු කූරු, පෝසිලේන්/වීදුරු උපකරණ සහ මැටි මුට්ටි භංගුරතාව පෙන්වයි!")
        ),
        SolidPropertyCardItem(
            id = "sp_luckypot",
            name = BiText("Clay Pots in 'Breaking the Lucky Pot'", "වාසනා මුට්ටිය බිඳීමේ තරගයට මැටි මුට්ටි"),
            emoji = "🏺",
            property = SolidPropertyType.BRITTLENESS,
            detail = BiText("Shatters on one strike during the Avurudu game!", "අවුරුදු උළෙලේදී පහර වැදුණු සැණින් කැබලිවලට කැඩී යයි!"),
            hint = BiText("A rubber pot wouldn't break when hit — why do we use clay?", "රබර් මුට්ටියක් පහර දුන් විට කැඩෙන්නේ නැත — මැටි මුට්ටි ගන්නේ ඇයි?"),
            explanation = BiText("Clay pots are chosen for the Avurudu lucky pot game specifically because of their Brittleness!", "වාසනා මුට්ටිය බිඳීමේ තරගයට මැටි මුට්ටි යොදා ගන්නේ ඒවායේ ඇති භංගුරතාව නිසාය!")
        ),
        SolidPropertyCardItem(
            id = "sp_headlight",
            name = BiText("Vehicle Headlight Reflectors & Gold Jewellery", "වාහන හෙඩ්ලයිට් පරාවර්තක සහ රන් ආභරණ"),
            emoji = "💍",
            property = SolidPropertyType.LUSTRE,
            detail = BiText("Polished shiny metal reflects bright light!", "ඔප දැමූ ලෝහ මතුපිට ආලෝකය දීප්තිමත්ව පරාවර්තනය කරයි!"),
            hint = BiText("Remember Activity 3: sanding aluminium foil, a coin, and a rusted nail!", "වැලි කඩදාසියෙන් මැදපු ඇලුමිනියම්, කාසිය හා යකඩ ඇණය මතකද?"),
            explanation = BiText("Gold & silver jewellery, stainless steel utensils, and vehicle headlight inner reflectors use Lustre (shininess)!", "රන් රිදී ආභරණ, මල නොබැඳෙන වානේ භාණ්ඩ සහ හෙඩ්ලයිට් ඇතුළත ආලේපය සඳහා ප්‍රභාමත් බව (Lustre) යොදා ගනී!")
        ),
        SolidPropertyCardItem(
            id = "sp_tiles",
            name = BiText("Rough Bathroom Floor Tiles", "නානකාමර බිමට රළු ටයිල් ඇල්ලීම"),
            emoji = "🚿",
            property = SolidPropertyType.TEXTURE,
            detail = BiText("Prevents slipping when the floor is wet!", "බිම තෙත් වූ විට ලිස්සා යාම වළක්වයි!"),
            hint = BiText("Is it smooth or rough on your bare feet?", "පයට දැනෙන්නේ සුමට ලෙසද රළු ලෙසද?"),
            explanation = BiText("Rough tiles on bathroom floors use Texture (roughness) to keep people safe from slipping!", "ලිස්සා යාම වැළැක්වීමට නානකාමර ගෙබිමට රළු ටයිල් ඇල්ලීම වයනයේ (Texture) ප්‍රයෝජනයකි!")
        ),
        SolidPropertyCardItem(
            id = "sp_catapult",
            name = BiText("Catapult (Slingshot) Strap & Springs", "කැටපෝලයේ පටිය සහ දුනු"),
            emoji = "🏹",
            property = SolidPropertyType.ELASTICITY,
            detail = BiText("Stretches back and snaps back to launch!", "පසුපසට ඇද අතහැරිය විට මුල් පිහිටීමට පැමිණේ!"),
            hint = BiText("Same property as a rubber band!", "රබර් පටියේ ගුණයමයි!"),
            explanation = BiText("A catapult strap stretches and snaps back to its original length because of Elasticity.", "කැටපෝලයේ පටිය ඇදී නැවත මුල් දිගට පැමිණෙන්නේ ප්‍රත්‍යාස්ථතාව නිසාය.")
        ),
        SolidPropertyCardItem(
            id = "sp_leaves",
            name = BiText("Banana Leaf Front vs Jackfruit Leaf Back", "කෙසෙල් කොළය ඉදිරිපස හා කොස් කොළය පිටුපස"),
            emoji = "🍃",
            property = SolidPropertyType.TEXTURE,
            detail = BiText("Feel with eyes closed: banana front & silk = smooth; jackfruit back & sandpaper = rough!", "ඇස් පියාගෙන ස්පර්ශ කරන්න: කෙසෙල් කොළය හා සේද රෙදි සුමටයි; කොස් කොළ පිටුපස හා වැලි කඩදාසිය රළුයි!"),
            hint = BiText("Activity 4: Identifying surface feel with eyes closed!", "ක්‍රියාකාරකම 4: ඇස් පියාගෙන ඇඟිලිවලින් පිරිමැද හඳුනාගත් ගුණය!"),
            explanation = BiText("Silk cloth and front of a banana leaf have a smooth texture; sandpaper and back of a jackfruit leaf have a rough texture.", "සේද රෙදි හා කෙසෙල් කොළයේ ඉදිරිපස සුමට වයනයක් ද, වැලි කඩදාසි හා කොස් කොළයේ පිටුපස රළු වයනයක් ද දක්වයි.")
        ),
        SolidPropertyCardItem(
            id = "sp_clay_straw",
            name = BiText("Squeezing Clay vs Rubber Band (Tricky!)", "ක්ලේ ගුලිය හා රබර් පටිය (සිතා බලන්න!)"),
            emoji = "🧱",
            property = SolidPropertyType.ELASTICITY,
            detail = BiText("Clay & bent straw do NOT return to original shape (Non-elastic)!", "ක්ලේ හා නැමූ බීම බටය නැවත මුල් පිහිටීමට නොපැමිණේ (ප්‍රත්‍යාස්ථ නොවේ)!"),
            hint = BiText("Activity 1 compares elastic objects (rubber band, baby teat, iron spring) vs non-elastic ones (clay ball, drinking straw)!", "ක්‍රියාකාරකම 1 හි ප්‍රත්‍යාස්ථ දෑ හා ප්‍රත්‍යාස්ථ නොවන දෑ සංසන්දනය කෙරේ!"),
            explanation = BiText("Elastic band, baby teat, and iron spring return to shape (Elastic). Clay ball and bent drinking straw stay deformed (Non-elastic)!", "ඉලාස්ටික් පටිය, ළදරු සූප්පුව හා දුන්න ප්‍රත්‍යාස්ථ වේ. ක්ලේ ගුලිය හා බීම බටය ප්‍රත්‍යාස්ථ නොවේ!")
        )
    )

    val flashlightThoughtQuestion = QuizQuestion(
        id = "m3_torch_think",
        moduleId = 3,
        emoji = "🔦",
        prompt = BiText(
            "Think Scientifically (Tute 03 Exercise): What would happen if a BLACK PAPER is fitted in place of the front glass of a flashlight (torch)?",
            "විද්‍යාත්මකව සිතන්න (නිබන්ධනය 03 අභ්‍යාසය): විදුලි පන්දමක ඉදිරිපස වීදුරුව වෙනුවට කළු කඩදාසියක් සවි කළහොත් කුමක් සිදුවේද?"
        ),
        options = listOf(
            BiText("No light comes out — black paper is opaque and blocks/absorbs light", "එළිය පිටතට නොපැමිණේ — කළු කඩදාසිය පාරාන්ධ බැවින් ආලෝකය අවහිර කරයි"),
            BiText("The light becomes twice as bright", "ආලෝකය දෙගුණයකින් දීප්තිමත් වේ"),
            BiText("The paper becomes transparent like glass", "කඩදාසිය වීදුරු මෙන් පාරදෘශ්‍ය වේ"),
            BiText("Only sound comes out", "ශබ්දය පමණක් පිටවේ")
        ),
        correctIndex = 0,
        hint = BiText("Can light pass through black paper the way it passes through clear glass?", "පැහැදිලි වීදුරුව තුළින් මෙන් කළු කඩදාසිය තුළින් ආලෝකය ගමන් කරයිද?"),
        explanation = BiText("Clear glass is transparent so light passes through it. Black paper is opaque and absorbs/blocks light, so the flashlight will not shine forward!", "වීදුරුව පාරදෘශ්‍ය නිසා ආලෝකය එයින් ගමන් කරයි. නමුත් කළු කඩදාසිය පාරාන්ධ වන අතර ආලෝකය උරාගෙන අවහිර කරන බැවින් ඉදිරියට ආලෝකය නොපැමිණේ!")
    )
}
