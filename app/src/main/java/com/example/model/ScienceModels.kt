package com.example.model

enum class AppLanguage {
    EN,
    SI
}

data class BiText(
    val en: String,
    val si: String
) {
    fun get(lang: AppLanguage): String = if (lang == AppLanguage.SI) si else en
}

enum class MatterCategory(val label: BiText) {
    SOLID(BiText("Solid", "ඝන")),
    LIQUID(BiText("Liquid", "ද්‍රව")),
    GAS(BiText("Gas", "වායු")),
    OTHER(BiText("Energy / Borderline", "ශක්ති / වර්ග කළ නොහැකි"))
}

enum class MatterOrEnergy(val label: BiText) {
    MATTER(BiText("Matter", "පදාර්ථ")),
    ENERGY(BiText("Energy", "ශක්ති"))
}

enum class SolidPropertyType(val label: BiText) {
    ELASTICITY(BiText("Elasticity", "ප්‍රත්‍යාස්ථතාව")),
    BRITTLENESS(BiText("Brittleness", "භංගුරතාව")),
    LUSTRE(BiText("Lustre / Shininess", "ප්‍රභාමත් බව / දිස්නය")),
    TEXTURE(BiText("Texture", "වයනය"))
}

data class SceneItem(
    val id: String,
    val name: BiText,
    val emoji: String,
    val category: MatterCategory,
    val hint: BiText,
    val explanation: BiText
)

data class ObservationScene(
    val id: String,
    val title: BiText,
    val subtitle: BiText,
    val emoji: String,
    val storySnippet: BiText,
    val items: List<SceneItem>
)

data class MatterEnergyItem(
    val id: String,
    val name: BiText,
    val emoji: String,
    val answer: MatterOrEnergy,
    val hint: BiText,
    val explanation: BiText
)

data class BottleSpec(
    val id: String,
    val label: BiText,
    val contentsDesc: BiText,
    val fillFraction: Float,
    val hasMarbles: Boolean,
    val hasWater: Boolean,
    val hasAir: Boolean,
    val hint: BiText,
    val explanation: BiText
)

data class QuizQuestion(
    val id: String,
    val moduleId: Int,
    val prompt: BiText,
    val options: List<BiText>,
    val correctIndex: Int,
    val hint: BiText,
    val explanation: BiText,
    val emoji: String = "🔬"
)

data class FillBlankQuestion(
    val id: String,
    val sentenceBefore: BiText,
    val sentenceAfter: BiText,
    val choices: List<BiText>,
    val correctIndex: Int,
    val hint: BiText,
    val explanation: BiText
)

data class SolidPropertyCardItem(
    val id: String,
    val name: BiText,
    val emoji: String,
    val property: SolidPropertyType,
    val detail: BiText,
    val hint: BiText,
    val explanation: BiText
)

data class StoryEpisode(
    val id: String,
    val title: BiText,
    val emoji: String,
    val story: BiText,
    val questions: List<QuizQuestion>
)

data class RevisionCard(
    val id: String,
    val moduleId: Int,
    val title: BiText,
    val emoji: String,
    val summary: BiText,
    val keyPoints: List<BiText>,
    val exampleLine: BiText
)

data class ScienceBadge(
    val id: String,
    val title: BiText,
    val description: BiText,
    val emoji: String
)

data class StudentProgress(
    val studentName: String = "Explorer",
    val totalXp: Int = 0,
    val streak: Int = 0,
    val bestStreak: Int = 0,
    val language: AppLanguage = AppLanguage.EN,
    val soundEnabled: Boolean = true,
    val completedActivities: Set<String> = emptySet(),
    val module1Stars: Int = 0,
    val module2Stars: Int = 0,
    val module3Stars: Int = 0,
    val earnedBadges: Set<String> = emptySet(),
    val firstTryCorrect: Int = 0,
    val totalAnswered: Int = 0
)
