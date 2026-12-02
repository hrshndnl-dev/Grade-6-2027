package com.example.data

import com.example.model.BiText
import com.example.model.FillBlankQuestion
import com.example.model.QuizQuestion
import com.example.model.StoryEpisode

object Module2Data {

    val massFillQuestions: List<FillBlankQuestion> = listOf(
        FillBlankQuestion(
            id = "m2_fb1",
            sentenceBefore = BiText("All matter, including solids, liquids, and gases, have ", "ඝන, ද්‍රව මෙන්ම වායු යන සියලු පදාර්ථයන්ට "),
            sentenceAfter = BiText(".", " පවතී."),
            choices = listOf(
                BiText("mass", "ස්කන්ධයක්"),
                BiText("light", "ආලෝකයක්"),
                BiText("definite shape", "නිශ්චිත හැඩයක්")
            ),
            correctIndex = 0,
            hint = BiText("Think about what the balance measured in Activities 01 to 06!", "ක්‍රියාකාරකම් 01 සිට 06 දක්වා තරාදියෙන් මැන්නේ කුමක්ද?"),
            explanation = BiText("Every solid, liquid, and gas has mass — that is a key property of all matter!", "සියලුම ඝන, ද්‍රව හා වායු පදාර්ථවලට ස්කන්ධයක් පවතී!")
        ),
        FillBlankQuestion(
            id = "m2_fb2",
            sentenceBefore = BiText("The amount of matter contained in an object is called the ", "යම් වස්තුවක අඩංගු පදාර්ථ ප්‍රමාණය එම වස්තුවේ "),
            sentenceAfter = BiText(" of that object.", " ලෙස හැඳින්වේ."),
            choices = listOf(
                BiText("volume", "පරිමාව"),
                BiText("mass", "ස්කන්ධය"),
                BiText("lustre", "දිස්නය")
            ),
            correctIndex = 1,
            hint = BiText("This property is measured in kilograms (kg).", "මෙය මැනීමට කිලෝග්‍රෑම් (kg) භාවිත කරයි."),
            explanation = BiText("Mass is defined as the amount of matter contained in an object.", "යම් වස්තුවක අඩංගු පදාර්ථ ප්‍රමාණය එම වස්තුවේ ස්කන්ධය ලෙස හැඳින්වේ.")
        ),
        FillBlankQuestion(
            id = "m2_fb3",
            sentenceBefore = BiText("The International Standard unit (SI unit) of measuring mass is ", "ස්කන්ධය මැනීමේ අන්තර්ජාතික සම්මත ඒකකය (SI ඒකකය) වන්නේ "),
            sentenceAfter = BiText(" (kg).", " (kg) ය."),
            choices = listOf(
                BiText("litre", "ලීටර්"),
                BiText("kilogram", "කිලෝග්‍රෑම්"),
                BiText("centimetre", "සෙන්ටිමීටර්")
            ),
            correctIndex = 1,
            hint = BiText("Look at the symbol (kg)!", "(kg) යන සංකේතය දෙස බලන්න!"),
            explanation = BiText("Kilogram (kg) is the SI unit of mass. Smaller masses use gram (g) and milligram (mg).", "ස්කන්ධය මැනීමේ SI ඒකකය කිලෝග්‍රෑම් (kg) වේ. කුඩා ස්කන්ධ සඳහා ග්‍රෑම් (g) හා මිලිග්‍රෑම් (mg) භාවිත වේ.")
        ),
        FillBlankQuestion(
            id = "m2_fb4",
            sentenceBefore = BiText("The space occupied by an object is called its ", "යම් වස්තුවක් මඟින් අවකාශයේ අත්පත් කර ගන්නා ඉඩ ප්‍රමාණය එහි "),
            sentenceAfter = BiText(". (1 L = 1000 mL)", " නම් වේ. (1 L = 1000 mL)"),
            choices = listOf(
                BiText("volume", "පරිමාව"),
                BiText("texture", "වයනය"),
                BiText("mass", "ස්කන්ධය")
            ),
            correctIndex = 0,
            hint = BiText("Measured using litres (L) and millilitres (mL).", "ලීටර් (L) සහ මිලිලීටර් (mL) වලින් මනිනු ලැබේ."),
            explanation = BiText("Volume is the amount of space occupied by an object, commonly measured in litres (L) and millilitres (mL).", "වස්තුවක් අවකාශයේ අත්පත් කර ගන්නා ඉඩ ප්‍රමාණය පරිමාව නම් වේ.")
        ),
        FillBlankQuestion(
            id = "m2_fb5",
            sentenceBefore = BiText("In the laboratory, the apparatus used to find the volume of an irregularly shaped solid is the ", "අක්‍රමවත් ඝන වස්තුවක පරිමාව සෙවීමට විද්‍යාගාරයේ දී භාවිත කරන උපකරණය වන්නේ "),
            sentenceAfter = BiText(" vessel / can.", " බඳුනයි."),
            choices = listOf(
                BiText("Eureka / overflow", "උතුරන / යුරේකා (Eureka)"),
                BiText("syringe", "සිරිංජය"),
                BiText("thermometer", "උෂ්ණත්වමානය")
            ),
            correctIndex = 0,
            hint = BiText("Water overflows through its spout when a stone is immersed!", "ගලක් ගිල්වූ විට එහි නළයෙන් ජලය පිටාර ගලයි!"),
            explanation = BiText("A Eureka can (displacement/overflow vessel) lets displaced water pour into a measuring cylinder so we can read the irregular solid's volume!", "අක්‍රමවත් ඝන වස්තුවක් ගිල්වූ විට විස්ථාපනය වන ජල පරිමාව මැනීමට යුරේකා (පිටාර) බඳුන භාවිත කෙරේ!")
        )
    )

    val spaceAndVolumeQuestions: List<QuizQuestion> = listOf(
        QuizQuestion(
            id = "m2_sv1",
            moduleId = 2,
            emoji = "🥔",
            prompt = BiText(
                "A glass cup is filled to the brim with water. When you lower a potato completely into it, water overflows. Why?",
                "කට මට්ටමට ජලය පිරවූ වීදුරුවක අර්තාපල් අලයක් සම්පූර්ණයෙන් ගිල්වූ විට ජලය ඉවතට ගලා යන්නේ ඇයි?"
            ),
            options = listOf(
                BiText("The potato occupies space inside the cup", "අර්තාපල් අලය අවකාශයේ ඉඩක් අත්පත් කර ගන්නා නිසා"),
                BiText("The potato melts into water", "අර්තාපල් ජලයේ දියවන නිසා"),
                BiText("The water gets hotter", "ජලය රත්වන නිසා"),
                BiText("The glass shrinks", "වීදුරුව හැකිලෙන නිසා")
            ),
            correctIndex = 0,
            hint = BiText("Can two objects occupy the exact same space at the same time?", "වස්තු දෙකකට එකම වේලාවේ එකම ඉඩක සිටිය හැකිද?"),
            explanation = BiText("Solids occupy space! Because the potato takes up space, it pushes out an equal volume of water.", "ඝන පදාර්ථ අවකාශයේ ඉඩක් අත්පත් කර ගනී! එම නිසා අලය ගත් ඉඩට සමාන ජල ප්‍රමාණයක් පිටතට ගලා යයි.")
        ),
        QuizQuestion(
            id = "m2_sv2",
            moduleId = 2,
            emoji = "🥛",
            prompt = BiText(
                "You press a dry tissue into the bottom of a glass, invert it, and push it straight down into water. What happens to the tissue?",
                "වියළි ටිෂූ කඩදාසියක් වීදුරුවක පතුලේ රඳවා, වීදුරුව සිරස්ව යටිකුරු කර ජල බේසමට එබූ විට ටිෂූ කඩදාසියට කුමක් වේද?"
            ),
            options = listOf(
                BiText("It gets completely soaked immediately", "එය වහාම සම්පූර්ණයෙන් තෙමී යයි"),
                BiText("It stays dry because trapped air occupies space", "සිරවූ වාතය ඉඩක් ගෙන ඇති නිසා එය වියළිව පවතී"),
                BiText("It turns into a gas", "එය වායුවක් බවට පත් වේ"),
                BiText("It floats out of the glass", "එය වීදුරුවෙන් පිටතට පාවී යයි")
            ),
            correctIndex = 1,
            hint = BiText("Remember: the glass is not truly empty — air is trapped inside!", "මතක තබා ගන්න: වීදුරුව හිස් නැත — එහි වාතය සිරවී ඇත!"),
            explanation = BiText("The trapped air inside the glass occupies space, stopping water from entering! When you tilt the glass, air bubbles escape and water rushes in.", "වීදුරුව තුළ සිරවූ වාතය ඉඩක් අත්පත් කරගෙන ඇති නිසා ජලයට ඇතුළු විය නොහැක! වීදුරුව ඇල කළ විට වායු බුබුළු පිටවී ජලය ඇතුළු වේ.")
        ),
        QuizQuestion(
            id = "m2_sv3",
            moduleId = 2,
            emoji = "🧴",
            prompt = BiText(
                "You fill a 1 L bottle completely with water, then pour it into a 500 mL bottle. Why does the remaining 500 mL NOT fit?",
                "ලීටර් 1 (1 L) බෝතලයක ඇති ජලය 500 mL බෝතලයට වත් කළ විට ඉතිරි ජලය දැමීමට ඉඩ මදි වන්නේ ඇයි?"
            ),
            options = listOf(
                BiText("Liquids occupy space and have a definite volume", "ද්‍රව අවකාශයේ ඉඩක් ගන්නා අතර නිශ්චිත පරිමාවක් ඇත"),
                BiText("Water expands when poured through a funnel", "පුනීලයෙන් වත් කරන විට ජලය ප්‍රසාරණය වේ"),
                BiText("500 mL is bigger than 1 L", "500 mL යනු 1 L ට වඩා විශාලය"),
                BiText("Water has no mass", "ජලයට ස්කන්ධයක් නැත")
            ),
            correctIndex = 0,
            hint = BiText("1 L = 1000 mL! A 500 mL bottle only holds half of 1 L.", "1 L = 1000 mL! 500 mL බෝතලයකට දැමිය හැක්කේ එයින් අඩක් පමණි."),
            explanation = BiText("1 L equals 1000 mL. Liquids occupy space and have a definite volume, so 1000 mL of water cannot be squeezed into 500 mL.", "1 L = 1000 mL වේ. ද්‍රව අවකාශයේ ඉඩක් ගන්නා අතර නිශ්චිත පරිමාවක් ඇති බැවින් 1000 mL ජලය 500 mL බෝතලයකට දැමිය නොහැක.")
        ),
        QuizQuestion(
            id = "m2_sv4",
            moduleId = 2,
            emoji = "💉",
            prompt = BiText(
                "You pull a gas syringe to max air, block the tip with your finger, and push the piston. What do you observe?",
                "වායු සිරිංජයක් වාතයෙන් පුරවා, විවෘත කෙළවර ඇඟිල්ලෙන් වසා පිස්ටනය තද කළ විට කුමක් නිරීක්ෂණය වේද?"
            ),
            options = listOf(
                BiText("The piston cannot move at all", "පිස්ටනය කිසිසේත්ම සෙලවිය නොහැක"),
                BiText("The piston pushes inward — gas volume decreases!", "පිස්ටනය ඇතුළට තල්ලු කළ හැකිය — වායුවේ පරිමාව අඩු වේ!"),
                BiText("The air turns into a solid block", "වාතය ඝන කුට්ටියක් බවට පත් වේ"),
                BiText("The syringe doubles in mass", "සිරිංජයේ ස්කන්ධය දෙගුණ වේ")
            ),
            correctIndex = 1,
            hint = BiText("Can gases be compressed into a smaller space?", "වායු කුඩා ඉඩකට තෙරපිය (සම්පීඩනය කළ) හැකිද?"),
            explanation = BiText("Gases do NOT have a definite volume! Unlike solids and liquids, gases can be compressed when pushed, or spread out to fill an entire room (like perfume or incense smoke).", "වායුවලට නිශ්චිත පරිමාවක් නැත! පිස්ටනය තද කළ විට වායු පරිමාව අඩු වන අතර, සුවඳ විලවුන් මෙන් මුළු අවකාශය පුරාම පැතිර යා හැකිය.")
        ),
        QuizQuestion(
            id = "m2_sv5",
            moduleId = 2,
            emoji = "🛞",
            prompt = BiText(
                "Logical Question (Tute 02): Which property of gases explains why air is pumped into vehicle tyres?",
                "තාර්කික ගැටලුව: වාහන ටයර් සඳහා වාතය (වායු) පුරවනු ලබන්නේ වායුව සතු කුමන ගුණාංගය නිසාද?"
            ),
            options = listOf(
                BiText("Gases can be compressed into the tyre and take its shape", "වායු සම්පීඩනය කර ටයරය තුළ පුරවා ගත හැකි වීම හා හැඩය ගැනීම"),
                BiText("Gases have a fixed rigid shape", "වායුවලට ස්ථිර තද හැඩයක් තිබීම"),
                BiText("Gases cannot occupy space", "වායු අවකාශයේ ඉඩක් නොගැනීම"),
                BiText("Gases are heavier than iron", "වායු යකඩවලට වඩා බර වීම")
            ),
            correctIndex = 0,
            hint = BiText("Air spreads throughout the tyre and absorbs shocks because it has no definite shape or definite volume!", "වාතයට නිශ්චිත හැඩයක් හෝ පරිමාවක් නැති නිසා ටයරය පුරා පැතිරී සම්පීඩනය වේ!"),
            explanation = BiText("Because gases have no definite shape or volume and can be compressed under pressure, air fills the whole tyre evenly and cushions the vehicle!", "වායුවලට නිශ්චිත පරිමාවක් හෝ හැඩයක් නැති නිසාත් සම්පීඩනය කළ හැකි නිසාත් වාහන ටයර පුරා ඒකාකාරව පැතිරී කම්පන දරා ගනී!")
        ),
        QuizQuestion(
            id = "m2_sv6",
            moduleId = 2,
            emoji = "🧪",
            prompt = BiText(
                "100 mL of coloured water is poured from a measuring cup into a tall glass, then a flat plate, then a small bowl, and back into the cup. What is its volume now?",
                "වර්ණ කළ ජලය 100 mL උස වීදුරුවකට, පැතලි පිඟානකට සහ කුඩා බඳුනකට මාරු කර නැවත ක්‍රමාංකිත කෝප්පයට දැමූ විට පරිමාව කීයද?"
            ),
            options = listOf(
                BiText("Still 100 mL — shape changes, volume stays fixed!", "තවමත් 100 mL — හැඩය වෙනස් වුවත් පරිමාව නියතයි!"),
                BiText("50 mL on a flat plate", "පැතලි පිඟානේදී 50 mL"),
                BiText("200 mL in a tall glass", "උස වීදුරුවේදී 200 mL"),
                BiText("0 mL because liquids have no volume", "ද්‍රවවලට පරිමාවක් නැති නිසා 0 mL")
            ),
            correctIndex = 0,
            hint = BiText("Did any water get added or spilled? Look at Activity 02 in Tute 02!", "ජලය අඩු හෝ වැඩි වුණාද? දෙවන නිබන්ධනයේ ක්‍රියාකාරකම 02 මතකද?"),
            explanation = BiText("Liquids take the shape of their container (NO definite shape), but they keep a DEFINITE volume (still 100 mL)!", "ද්‍රව බඳුනේ හැඩය ගත්තද (නිශ්චිත හැඩයක් නැත) ඒවාට නිශ්චිත පරිමාවක් ඇත (තවමත් 100 mL)!")
        )
    )

    val storiesAndFactsEpisode = StoryEpisode(
        id = "m2_stories",
        title = BiText("Stories & Amazing Science Facts", "කතන්දර සහ විශේෂ විද්‍යා කරුණු"),
        emoji = "🦊",
        story = BiText(
            "1) Fox & Dog crossed a river to Uncle Bear's birthday: Dog floated the heavy wooden wall hanging, while Fox grabbed the light cotton mattress — which soaked up river water and became super heavy! Dog dried it on a flat rock under the hot sun.\n2) Little Sister's Toy Rice Pot: When little sister dipped her hand into the pot full of rice and water, half the water spilled out over the hearth!",
            "1) නරි හාමි හා බලු රාල වලස් මාමාගේ උපන්දිනයට තෑගි ගෙන ගඟ තරණය කළහ: බලු රාල ලී බිත්ති සැරසිල්ල ජලයේ පා කර ගෙන ගිය අතර, නරි හාමි ගත් පුළුන් මෙට්ටයට ජලය උරාගෙන ඉතා බර විය! පසුව බලු රාල එය ගල් පොත්තක් මත අව්වේ වේළා ගත්තේය.\n2) නංගිගේ සෙල්ලම් බත් මුට්ටිය: නංගි මුට්ටියට අත දැමූ විට එහි තිබූ ජලය භාගයක්ම පිටතට ඉහිරුණි!"
        ),
        questions = listOf(
            QuizQuestion(
                id = "m2_st1",
                moduleId = 2,
                emoji = "🛏️",
                prompt = BiText(
                    "In the Fox & Dog story, why did the light cotton mattress become super heavy in the river, and what does this prove about water?",
                    "නරි හාමිගේ සැහැල්ලු පුළුන් මෙට්ටය ගඟේදී ඉතා බර වූයේ ඇයි? එයින් ජලය (ද්‍රව) ගැන කුමක් ඔප්පු වේද?"
                ),
                options = listOf(
                    BiText("It absorbed water, proving that liquids (water) have mass!", "එයට ජලය උරාගත් නිසා — ද්‍රවවලට ස්කන්ධයක් ඇති බව ඔප්පු වේ!"),
                    BiText("The cotton grew bigger by itself", "පුළුන් ඉබේම විශාල වූ නිසා"),
                    BiText("Water has no mass, only the rock did", "ජලයට ස්කන්ධයක් නැති නිසා"),
                    BiText("Fox forgot how to swim", "නරි හාමිට පිහිනීමට අමතක වූ නිසා")
                ),
                correctIndex = 0,
                hint = BiText("What entered the cotton mattress while crossing the river?", "ගඟ තරණය කරද්දී මෙට්ටය ඇතුළට ගියේ කුමක්ද?"),
                explanation = BiText("Water soaked into the cotton mattress and added its mass — proving that liquids have mass! Placing it in the hot sun evaporated the water.", "මෙට්ටයට ජලය උරා ගැනීම නිසා බර වැඩි විය — එයින් ද්‍රවවලට ස්කන්ධයක් ඇති බව පැහැදිලි වේ. අව්වේ තැබීමෙන් ජලය වාෂ්ප වී වියළී ගියේය.")
            ),
            QuizQuestion(
                id = "m2_st2",
                moduleId = 2,
                emoji = "🍲",
                prompt = BiText(
                    "In 'My Sister's and My Toy Rice Pot', why did water spill out when little sister dipped her hand into the pot?",
                    "'නංගිගෙයි මගෙයි සෙල්ලම් බත් මුට්ටිය' කතාවේදී නංගි අත දැමූ විට ජලය පිටතට ඉහිරුණේ ඇයි?"
                ),
                options = listOf(
                    BiText("Her hand (a solid) occupied space inside the pot and displaced the water", "නංගිගේ අත (ඝනයක්) මුට්ටිය තුළ ඉඩක් අත්පත් කරගෙන ජලය ඉවත් කළ නිසා"),
                    BiText("The salt made the water jump out", "ලුණු නිසා ජලය පිටතට පැන්නේය"),
                    BiText("The pot had a hole at the bottom", "මුට්ටියේ පතුලේ සිදුරක් තිබූ නිසා"),
                    BiText("Rice has no volume", "සහල්වලට පරිමාවක් නැති නිසා")
                ),
                correctIndex = 0,
                hint = BiText("Just like the potato and stone in the water cup experiment!", "ජල වීදුරුවට අර්තාපල් අලය දැමූ පරීක්ෂණය වගේමයි!"),
                explanation = BiText("Her hand is solid matter that occupies space, pushing an equal volume of water out of the full pot.", "ඇගේ අත ඝන පදාර්ථයක් වන අතර එය මුට්ටිය තුළ ඉඩක් ගත් නිසා එම ඉඩට සමාන ජලය පිටතට ගලා ගියේය.")
            ),
            QuizQuestion(
                id = "m2_st3",
                moduleId = 2,
                emoji = "🌡️",
                prompt = BiText(
                    "Fact Check (Tute 02): Which is the ONLY metal that exists in the LIQUID state at room temperature (1 mL = 13.6 g)?",
                    "විශේෂ කරුණ: සාමාන්‍යයෙන් ලෝහ ඝන වුවත්, කාමර උෂ්ණත්වයේදී ද්‍රව අවස්ථාවේ පවතින එකම ලෝහය කුමක්ද (1 mL = 13.6 g)?"
                ),
                options = listOf(
                    BiText("Mercury (රසදිය)", "රසදිය (Mercury)"),
                    BiText("Iron (යකඩ)", "යකඩ (Iron)"),
                    BiText("Aluminium (ඇලුමිනියම්)", "ඇලුමිනියම් (Aluminium)"),
                    BiText("Silver (රිදී)", "රිදී (Silver)")
                ),
                correctIndex = 0,
                hint = BiText("It is silvery, shiny, very dense, and used in old thermometers!", "එය රිදී පැහැති දිලිසෙන, ඝනත්වයෙන් වැඩි, විෂ සහිත ද්‍රවයකි!"),
                explanation = BiText("Mercury is the only metal that is liquid at room temperature! Just 1 mL of mercury has a mass of about 13.6 g.", "කාමර උෂ්ණත්වයේදී ද්‍රව අවස්ථාවේ පවතින එකම ලෝහය රසදියයි!")
            ),
            QuizQuestion(
                id = "m2_st4",
                moduleId = 2,
                emoji = "🌋",
                prompt = BiText(
                    "During a volcanic eruption, all 3 states are emitted! Which match is completely correct?",
                    "ස්වාභාවික ගිනි කඳු විදාරණයකදී අවස්ථා 3 ම පිටවේ! නිවැරදි ගැළපීම කුමක්ද?"
                ),
                options = listOf(
                    BiText("Solid: Rock fragments | Liquid: Hot lava | Gas: Water vapour & sulfur dioxide", "ඝන: පාෂාණ කැබලි | ද්‍රව: උණුසුම් ලාවා | වායු: ජල වාෂ්ප හා සල්ෆර් ඩයොක්සයිඩ්"),
                    BiText("Solid: Sulfur dioxide | Liquid: Granite | Gas: Lava", "ඝන: සල්ෆර් ඩයොක්සයිඩ් | ද්‍රව: කළුගල් | වායු: ලාවා"),
                    BiText("Solid: Water vapour | Liquid: Rocks | Gas: Cooled granite", "ඝන: ජල වාෂ්ප | ද්‍රව: පාෂාණ | වායු: සිසිල් කළුගල්"),
                    BiText("Only gases are emitted", "වායු පමණක් පිටවේ")
                ),
                correctIndex = 0,
                hint = BiText("Molten hot lava flows down the volcano like a thick river!", "උණුසුම් ලාවා ගලා යන අතර පාෂාණ කැබලි හා කළුගල් ඝන වේ!"),
                explanation = BiText("Ejected rock fragments & cooled granite are Solid, hot flowing lava is Liquid, and water vapour & sulfur dioxide gas are Gas!", "පිටවන පාෂාණ කැබලි හා කළුගල් ඝන ද, ගලා යන උණුසුම් ලාවා ද්‍රව ද, ජල වාෂ්ප හා සල්ෆර් ඩයොක්සයිඩ් වායු ද වේ!")
            ),
            QuizQuestion(
                id = "m2_st5",
                moduleId = 2,
                emoji = "🐋",
                prompt = BiText(
                    "A healthy adult human's total lung capacity is about 6 litres. Which animal has the largest lungs in the world (> 5,000 litres)?",
                    "නිරෝගී වැඩිහිටි මිනිසෙකුගේ පෙණහලු ධාරිතාව ලීටර් 6 ක් පමණ වේ. ලොව විශාලතම පෙණහලු (ලීටර් 5,000 කට වැඩි) ඇත්තේ කාටද?"
                ),
                options = listOf(
                    BiText("Blue Whale", "නිල් තල්මසා (Blue Whale)"),
                    BiText("African Elephant", "අප්‍රිකානු ඇතා"),
                    BiText("Giraffe", "ජිරාෆ්"),
                    BiText("Hippopotamus", "හිපපොටේමස්")
                ),
                correctIndex = 0,
                hint = BiText("It is the largest mammal living in the ocean!", "සාගරයේ වෙසෙන ලොව විශාලතම සත්ත්වයා!"),
                explanation = BiText("The Blue Whale has the largest lungs in the world, holding more than 5,000 litres of air!", "ලොව විශාලතම පෙණහලු ඇත්තේ නිල් තල්මසාට වන අතර එහි ධාරිතාව වායු ලීටර් 5,000 කටත් වඩා වැඩිය!")
            )
        )
    )
}
