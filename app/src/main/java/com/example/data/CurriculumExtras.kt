package com.example.data

import com.example.model.BiText
import com.example.model.QuizQuestion
import com.example.model.RevisionCard
import com.example.model.ScienceBadge

object CurriculumExtras {

    val revisionCards: List<RevisionCard> = listOf(
        RevisionCard(
            id = "rev_matter_energy",
            moduleId = 1,
            title = BiText("Matter vs. Energy", "පදාර්ථ සහ ශක්ති"),
            emoji = "⚡",
            summary = BiText(
                "Everything around us belongs to either Matter or Energy.",
                "අප අවට පරිසරයේ ඇති සියලුම දෑ පදාර්ථ හෝ ශක්ති ලෙස වර්ග කෙරේ."
            ),
            keyPoints = listOf(
                BiText("Matter has MASS and OCCUPIES SPACE.", "පදාර්ථවලට ස්කන්ධයක් ඇති අතර අවකාශයේ ඉඩක් අත්පත් කර ගනී."),
                BiText("Matter exists mainly as Solids, Liquids, and Gases.", "පදාර්ථය ප්‍රධාන වශයෙන් ඝන, ද්‍රව හා වායු අවස්ථා 3 න් පවතී."),
                BiText("Energy has NO mass and does NOT occupy space.", "ශක්තියට ස්කන්ධයක් නොමැති අතර අවකාශයේ ඉඩක් නොගනී."),
                BiText("Some matter (Jam, Ice cream, Jelly, Glue, Marmite) is tricky to classify into just one state.", "ජෑම්, අයිස්ක්‍රීම්, ජෙලි, ගම්, මාමයිට් වැනි ද්‍රව්‍ය ඝන/ද්‍රව ලෙස නිශ්චිතව වෙන් කිරීම අපහසුය.")
            ),
            exampleLine = BiText("Matter: Rock, Milk, Oxygen | Energy: Sunlight, Heat, Sound, Light", "පදාර්ථ: ගල්, කිරි, ඔක්සිජන් | ශක්ති: හිරු එළිය, තාපය, ශබ්දය, ආලෝකය")
        ),
        RevisionCard(
            id = "rev_states_table",
            moduleId = 2,
            title = BiText("Solids, Liquids & Gases Comparison", "ඝන, ද්‍රව සහ වායු සංසන්දනය"),
            emoji = "📊",
            summary = BiText(
                "Compare Mass, Definite Volume, and Definite Shape across all 3 states.",
                "අවස්ථා 3 හි ස්කන්ධය, නිශ්චිත පරිමාව සහ නිශ්චිත හැඩය සංසන්දනය කරමු."
            ),
            keyPoints = listOf(
                BiText("SOLID: Has Mass (Yes) • Definite Volume (Yes) • Definite Shape (Yes)", "ඝන: ස්කන්ධය (ඇත) • නිශ්චිත පරිමාව (ඇත) • නිශ්චිත හැඩය (ඇත)"),
                BiText("LIQUID: Has Mass (Yes) • Definite Volume (Yes) • Definite Shape (No — takes container's shape)", "ද්‍රව: ස්කන්ධය (ඇත) • නිශ්චිත පරිමාව (ඇත) • නිශ්චිත හැඩය (නැත — බඳුනේ හැඩය ගනී)"),
                BiText("GAS: Has Mass (Yes) • Definite Volume (No — spreads everywhere) • Definite Shape (No)", "වායු: ස්කන්ධය (ඇත) • නිශ්චිත පරිමාව (නැත — මුළු ඉඩ පුරා පැතිරේ) • නිශ්චිත හැඩය (නැත)")
            ),
            exampleLine = BiText("All 3 states have mass and occupy space!", "අවස්ථා 3 ටම ස්කන්ධයක් ඇති අතර අවකාශයේ ඉඩක් ගනී!")
        ),
        RevisionCard(
            id = "rev_units",
            moduleId = 2,
            title = BiText("Mass & Volume Units + Lab Tools", "ස්කන්ධ හා පරිමා ඒකක සහ උපකරණ"),
            emoji = "⚖️",
            summary = BiText(
                "Standard units and laboratory tools from Tute 02.",
                "දෙවන නිබන්ධනයේ සම්මත ඒකක සහ විද්‍යාගාර උපකරණ."
            ),
            keyPoints = listOf(
                BiText("Mass = amount of matter in an object. SI unit: kilogram (kg). Smaller units: g and mg.", "ස්කන්ධය = වස්තුවක අඩංගු පදාර්ථ ප්‍රමාණය. SI ඒකකය: කිලෝග්‍රෑම් (kg). කුඩා ඒකක: g, mg."),
                BiText("Volume = space occupied by an object. Common units: litre (L) and millilitre (mL).", "පරිමාව = වස්තුවක් අවකාශයේ ගන්නා ඉඩ. ඒකක: ලීටර් (L) සහ මිලිලීටර් (mL)."),
                BiText("1 Litre (L) = 1000 Millilitres (mL).", "ලීටර් 1 (1 L) = මිලිලීටර් 1000 (1000 mL)."),
                BiText("Eureka / overflow can measures the volume of irregular solids!", "අක්‍රමවත් ඝන වස්තුවක පරිමාව මැනීමට යුරේකා (උතුරන) බඳුන භාවිත කරයි!")
            ),
            exampleLine = BiText("Fun Fact: Mercury is the only liquid metal at room temperature (1 mL = 13.6 g)!", "අමතර කරුණ: කාමර උෂ්ණත්වයේදී ද්‍රවයක් වන එකම ලෝහය රසදියයි (1 mL = 13.6 g)!")
        ),
        RevisionCard(
            id = "rev_fun_facts",
            moduleId = 2,
            title = BiText("Volcanoes & Breath Volume", "ගිනි කඳු සහ හුස්මක පරිමාව"),
            emoji = "🌋",
            summary = BiText(
                "Real-world examples from Tute 02.",
                "දෙවන නිබන්ධනයේ සැබෑ ලෝකයේ විද්‍යා කරුණු."
            ),
            keyPoints = listOf(
                BiText("Volcanic Eruption emits all 3 states: Rock/granite (Solid), Lava (Liquid), Water vapour & SO2 (Gas).", "ගිනි කන්දක් පිපිරීමේදී: පාෂාණ/කළුගල් (ඝන), ලාවා (ද්‍රව), ජල වාෂ්ප/SO2 (වායු) පිටවේ."),
                BiText("Normal healthy adult human lung capacity ≈ 6 litres.", "නිරෝගී වැඩිහිටි මිනිසෙකුගේ පෙණහලු ධාරිතාව ලීටර් 6 ක් පමණ වේ."),
                BiText("World's largest lungs belong to the Blue Whale (> 5,000 litres of air!).", "ලොව විශාලතම පෙණහලු නිල් තල්මසාට ඇත (වායු ලීටර් 5,000 කට වැඩි!).")
            ),
            exampleLine = BiText("Exhaled air pushes coloured water out of an inverted calibrated bottle!", "පිට කරන හුස්ම මඟින් බෝතලයේ ජලය විස්ථාපනය කර හුස්මක පරිමාව මනියි!")
        ),
        RevisionCard(
            id = "rev_solid_props",
            moduleId = 3,
            title = BiText("4 Specific Properties of Solids", "ඝන පදාර්ථවල සුවිශේෂ ගුණ 4"),
            emoji = "💎",
            summary = BiText(
                "How we tell solids apart and choose them for daily uses (Tute 03).",
                "ඝන ද්‍රව්‍ය එකිනෙකින් වෙන් කර හඳුනා ගන්නා හා ප්‍රයෝජනයට ගන්නා ගුණ."
            ),
            keyPoints = listOf(
                BiText("ELASTICITY: Stretches/squeezes and returns to original shape (baby teats, tyres, springs, elastic bands).", "ප්‍රත්‍යාස්ථතාව: ඇදී හෝ තද වී මුල් හැඩයටම පැමිණේ (ළදරු සූප්පු, ටයර්, දුනු, ඉලාස්ටික් පටි)."),
                BiText("BRITTLENESS: Breaks easily into pieces without bending (biscuits, chalk, glass, porcelain, clay pots).", "භංගුරතාව: නොනැමී කැබලිවලට කැඩී යයි (බිස්කට්, හුණු කූරු, වීදුරු, පෝසිලේන්, මැටි මුට්ටි)."),
                BiText("LUSTRE / SHININESS: Shiny surface reflecting light (gold/silver jewellery, stainless steel, headlight reflectors).", "ප්‍රභාමත් බව / දිස්නය: ආලෝකය හමුවේ දිලිසේ (රන් රිදී ආභරණ, වානේ භාණ්ඩ, හෙඩ්ලයිට් පරාවර්තක)."),
                BiText("TEXTURE: Smoothness or roughness (rough bathroom tiles & tyres stop slipping; carrom powder makes boards smooth).", "වයනය: මතුපිට සුමට හෝ රළු බව (රළු ටයිල් හා ටයර් ලිස්සීම වළක්වයි; කැරම් පවුඩර් සුමට කරයි).")
            ),
            exampleLine = BiText("Black paper on a torch blocks light because it is opaque (unlike transparent glass)!", "විදුලි පන්දමට කළු කඩදාසියක් දැමූ විට පාරාන්ධ බැවින් ආලෝකය නොපැමිණේ!")
        )
    )

    val allBadges: List<ScienceBadge> = listOf(
        ScienceBadge(
            id = "badge_first_spark",
            title = BiText("First Spark", "පළමු පුපුර"),
            description = BiText("Earn 50+ XP in Science Quest", "XP 50 කට වඩා රැස් කරන්න"),
            emoji = "⚡"
        ),
        ScienceBadge(
            id = "badge_streak_star",
            title = BiText("Streak Star", "අඛණ්ඩ තරුව"),
            description = BiText("Answer 5 questions right in a row!", "ප්‍රශ්න 5 ක් එක දිගට නිවැරදිව පිළිතුරු දෙන්න!"),
            emoji = "🔥"
        ),
        ScienceBadge(
            id = "badge_matter_explorer",
            title = BiText("Matter Explorer", "පදාර්ථ ගවේෂක"),
            description = BiText("Complete all 3 labs in Module 1", "1 වන මොඩියුලයේ සියලුම ක්‍රියාකාරකම් අවසන් කරන්න"),
            emoji = "🌿"
        ),
        ScienceBadge(
            id = "badge_volume_master",
            title = BiText("Volume Master", "පරිමා විශේෂඥ"),
            description = BiText("Complete all 3 labs in Module 2", "2 වන මොඩියුලයේ සියලුම ක්‍රියාකාරකම් අවසන් කරන්න"),
            emoji = "⚖️"
        ),
        ScienceBadge(
            id = "badge_property_detective",
            title = BiText("Property Detective", "ගුණාංග රහස් පරීක්ෂක"),
            description = BiText("Complete all labs in Module 3", "3 වන මොඩියුලයේ සියලුම ක්‍රියාකාරකම් අවසන් කරන්න"),
            emoji = "🔍"
        ),
        ScienceBadge(
            id = "badge_quiz_champ",
            title = BiText("Mix Quiz Champion", "මිශ්‍ර ප්‍රශ්න ශූරයා"),
            description = BiText("Finish a Quick Challenge Mix Quiz", "ඉක්මන් මිශ්‍ර අභියෝගයක් සම්පූර්ණ කරන්න"),
            emoji = "🏆"
        ),
        ScienceBadge(
            id = "badge_bilingual",
            title = BiText("Bilingual Scholar", "ද්විභාෂා විද්‍යාඥ"),
            description = BiText("Explore Science Quest in both English & Sinhala", "ඉංග්‍රීසි සහ සිංහල මාධ්‍ය දෙකෙන්ම ගවේෂණය කරන්න"),
            emoji = "🌏"
        ),
        ScienceBadge(
            id = "badge_science_pro",
            title = BiText("Grade 6 Scientist", "6 ශ්‍රේණියේ විද්‍යාඥයා"),
            description = BiText("Reach 300+ total XP!", "මුළු XP 300 ඉක්මවන්න!"),
            emoji = "👩‍🔬"
        )
    )

    fun buildQuickChallengeQuestions(): List<QuizQuestion> {
        val pool = mutableListOf<QuizQuestion>()
        pool.addAll(Module1Data.module1Quiz)
        pool.addAll(Module2Data.spaceAndVolumeQuestions)
        pool.addAll(Module2Data.storiesAndFactsEpisode.questions)
        pool.addAll(Module3Data.storyEpisodes.flatMap { it.questions })
        pool.add(Module3Data.flashlightThoughtQuestion)
        return pool.shuffled().take(10)
    }
}
