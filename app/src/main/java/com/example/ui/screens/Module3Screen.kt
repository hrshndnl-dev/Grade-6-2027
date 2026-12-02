package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.Module3Data
import com.example.model.AppLanguage
import com.example.model.BiText
import com.example.model.SolidPropertyType
import com.example.ui.components.ModuleStarSummaryCard
import com.example.ui.components.QuizQuestionCard
import com.example.ui.theme.EnergyOrange
import com.example.ui.theme.GoldStar
import com.example.ui.theme.LiquidCyan
import com.example.ui.theme.RetryCoral
import com.example.ui.theme.RetryCoralLight
import com.example.ui.theme.SolidIndigo
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenLight

@Composable
fun Module3Screen(
    lang: AppLanguage,
    onBack: () -> Unit,
    onAnswerResult: (Boolean) -> Unit,
    onWrongAttempt: () -> Unit,
    onLabCompleted: (activityId: String, accuracyPercent: Int) -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }
    var selectedTab by remember { mutableIntStateOf(0) }
    val moduleAccent = Color(0xFF8E24AA)

    Column(modifier = modifier.fillMaxSize()) {
        Surface(
            color = moduleAccent.copy(alpha = 0.1f),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack, modifier = Modifier.testTag("m3_back_button")) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "Back to Hub",
                        tint = moduleAccent
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = BiText("Module 3 (Tute 03)", "මොඩියුලය 03 (නිබන්ධනය 03)").get(lang),
                        style = MaterialTheme.typography.labelMedium,
                        color = moduleAccent,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = BiText("Specific Properties of Solids", "ඝන පදාර්ථවල සුවිශේෂ ගුණ").get(lang),
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
        }

        val tabs = listOf(
            BiText("1. Story Detective", "1. කතන්දර රහස්").get(lang),
            BiText("2. Property Sorter", "2. ගුණාංග වර්ග කිරීම").get(lang)
        )
        TabRow(selectedTabIndex = selectedTab) {
            tabs.forEachIndexed { idx, label ->
                Tab(
                    selected = selectedTab == idx,
                    onClick = { selectedTab = idx },
                    text = {
                        Text(label, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                    }
                )
            }
        }

        when (selectedTab) {
            0 -> StoryDetectiveLab(lang, onAnswerResult) { pct -> onLabCompleted("m3_stories", pct) }
            1 -> SolidPropertySorterLab(lang, onAnswerResult, onWrongAttempt) { pct -> onLabCompleted("m3_properties", pct) }
        }
    }
}

@Composable
private fun StoryDetectiveLab(
    lang: AppLanguage,
    onAnswerResult: (Boolean) -> Unit,
    onComplete: (Int) -> Unit
) {
    var storyIdx by remember { mutableIntStateOf(0) }
    val episode = Module3Data.storyEpisodes[storyIdx]
    var qIdx by remember(storyIdx) { mutableIntStateOf(0) }
    var firstTryWins by remember(storyIdx) { mutableIntStateOf(0) }
    var done by remember(storyIdx) { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = BiText("Pick a Story from Tute 03:", "නිබන්ධනය 03 හි කතාවක් තෝරන්න:").get(lang),
                style = MaterialTheme.typography.labelLarge,
                color = Color(0xFF8E24AA)
            )
            Spacer(modifier = Modifier.height(6.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Module3Data.storyEpisodes.forEachIndexed { idx, ep ->
                    FilterChip(
                        selected = storyIdx == idx,
                        onClick = { storyIdx = idx },
                        label = { Text("${ep.emoji} ${ep.title.get(lang)}") }
                    )
                }
            }
        }

        item {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFF3E5F5))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "${episode.emoji} ${episode.title.get(lang)}",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color(0xFF6A1B9A)
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = episode.story.get(lang),
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF311B92)
                    )
                }
            }
        }

        item {
            if (!done) {
                QuizQuestionCard(
                    question = episode.questions[qIdx],
                    lang = lang,
                    questionNumberLabel = BiText("Clue ${qIdx + 1}/${episode.questions.size}", "හෝඩුවාව ${qIdx + 1}/${episode.questions.size}").get(lang),
                    onResult = { first ->
                        if (first) firstTryWins += 1
                        onAnswerResult(first)
                    },
                    onNext = {
                        if (qIdx + 1 < episode.questions.size) {
                            qIdx += 1
                        } else {
                            done = true
                            onComplete((firstTryWins * 100) / episode.questions.size)
                        }
                    },
                    nextButtonLabel = if (qIdx + 1 < episode.questions.size) BiText("Next Clue →", "ඊළඟ හෝඩුවාව →").get(lang) else BiText("Finish Story 🌟", "කතාව අවසන් 🌟").get(lang)
                )
            } else {
                ModuleStarSummaryCard(
                    title = BiText("Story Solved!", "කතාව විසඳා අවසන්!"),
                    accuracyPercent = (firstTryWins * 100) / episode.questions.size,
                    lang = lang,
                    onContinue = {
                        storyIdx = (storyIdx + 1) % Module3Data.storyEpisodes.size
                    },
                    onReplay = {
                        qIdx = 0
                        firstTryWins = 0
                        done = false
                    }
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SolidPropertySorterLab(
    lang: AppLanguage,
    onAnswerResult: (Boolean) -> Unit,
    onWrongAttempt: () -> Unit,
    onComplete: (Int) -> Unit
) {
    val items = Module3Data.solidPropertyItems
    val totalSteps = items.size + 1 // +1 for Flashlight Black Paper scientific thinking question
    var stepIdx by remember { mutableIntStateOf(0) }
    var firstTryWins by remember { mutableIntStateOf(0) }
    var done by remember { mutableStateOf(false) }
    var benchTestResult by remember { mutableStateOf<BiText?>(null) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Quick Virtual Bench Tester
        item {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = BiText("🔬 Virtual Test Bench (Tute 03 Activities 1–4)", "🔬 අතථ්‍ය පරීක්ෂණ මේසය (ක්‍රියාකාරකම් 1–4)").get(lang),
                        style = MaterialTheme.typography.titleSmall,
                        color = Color(0xFF8E24AA)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                        maxItemsInEachRow = 2
                    ) {
                        val tests = listOf(
                            BiText("🩹 Stretch Elastic", "🩹 ඉලාස්ටික් අදින්න") to BiText("Elastic band & baby teat return to original shape! Clay & straw do NOT.", "ඉලාස්ටික් පටිය හා ළදරු සූප්පුව මුල් පිහිටීමට පැමිණේ! ක්ලේ හා බටය නොපැමිණේ."),
                            BiText("🔨 Tap Biscuit", "🔨 බිස්කට් තට්ටු") to BiText("Biscuit, glass, charcoal & tile break into pieces! Lead wire & wood do not shatter.", "බිස්කට්, වීදුරු, අඟුරු හා ටයිල් කැබලිවලට කැඩේ! ඊයම් කම්බි නොකැඩේ."),
                            BiText("✨ Sand Coin", "✨ කාසිය මදින්න") to BiText("Aluminium foil, rusted iron nail & coin shine (Lustre)! Wood & eraser stay dull.", "ඇලුමිනියම්, යකඩ ඇණය හා කාසිය දිලිසේ (ප්‍රභාමත් බව)! ලී හා මකනය නොදිලිසේ."),
                            BiText("✋ Feel Leaves", "✋ කොළ ස්පර්ශ") to BiText("Banana leaf front & silk feel smooth; jackfruit leaf back & sandpaper feel rough!", "කෙසෙල් කොළය ඉදිරිපස හා සේද සුමටයි; කොස් කොළ පිටුපස හා වැලි කඩදාසිය රළුයි!")
                        )
                        tests.forEach { (btnLabel, resultText) ->
                            FilterChip(
                                selected = benchTestResult == resultText,
                                onClick = { benchTestResult = resultText },
                                label = { Text(btnLabel.get(lang), style = MaterialTheme.typography.labelSmall) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                    AnimatedVisibility(visible = benchTestResult != null) {
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 8.dp),
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)
                        ) {
                            Text(
                                text = "🔎 ${benchTestResult?.get(lang).orEmpty()}",
                                style = MaterialTheme.typography.bodySmall,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                    }
                }
            }
        }

        item {
            if (!done) {
                if (stepIdx < items.size) {
                    val item = items[stepIdx]
                    var wrongAttempts by remember(item.id) { mutableIntStateOf(0) }
                    var solved by remember(item.id) { mutableStateOf(false) }
                    var showHint by remember(item.id) { mutableStateOf(false) }
                    var wrongProp by remember(item.id) { mutableStateOf<SolidPropertyType?>(null) }

                    Card(
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                    ) {
                        Column(modifier = Modifier.padding(18.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = BiText("Application ${stepIdx + 1}/$totalSteps", "භාවිතය ${stepIdx + 1}/$totalSteps").get(lang),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = Color(0xFF8E24AA),
                                    fontWeight = FontWeight.Bold
                                )
                                if (!solved) {
                                    TextButton(onClick = { showHint = !showHint }) {
                                        Icon(Icons.Rounded.Lightbulb, contentDescription = null, tint = GoldStar, modifier = Modifier.size(18.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(BiText("Hint", "ඉඟිය").get(lang))
                                    }
                                }
                            }
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(item.emoji, fontSize = 38.sp)
                                Spacer(modifier = Modifier.width(12.dp))
                                Column {
                                    Text(item.name.get(lang), style = MaterialTheme.typography.titleMedium)
                                    Text(item.detail.get(lang), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }

                            AnimatedVisibility(visible = showHint && !solved) {
                                Surface(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(top = 8.dp),
                                    shape = RoundedCornerShape(12.dp),
                                    color = Color(0xFFFFF8E1)
                                ) {
                                    Text("💡 ${item.hint.get(lang)}", modifier = Modifier.padding(10.dp), style = MaterialTheme.typography.bodyMedium)
                                }
                            }

                            Spacer(modifier = Modifier.height(14.dp))
                            val props = listOf(
                                SolidPropertyType.ELASTICITY to SolidIndigo,
                                SolidPropertyType.BRITTLENESS to EnergyOrange,
                                SolidPropertyType.LUSTRE to GoldStar,
                                SolidPropertyType.TEXTURE to LiquidCyan
                            )
                            FlowRow(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp),
                                maxItemsInEachRow = 2
                            ) {
                                props.forEach { (prop, color) ->
                                    val isRight = solved && prop == item.property
                                    val isWrong = wrongProp == prop
                                    Surface(
                                        modifier = Modifier
                                            .weight(1f)
                                            .minimumInteractiveComponentSize()
                                            .clip(RoundedCornerShape(16.dp))
                                            .clickable(enabled = !solved) {
                                                if (prop == item.property) {
                                                    solved = true
                                                    wrongProp = null
                                                    val first = wrongAttempts == 0
                                                    if (first) firstTryWins += 1
                                                    onAnswerResult(first)
                                                } else {
                                                    wrongAttempts += 1
                                                    wrongProp = prop
                                                    onWrongAttempt()
                                                }
                                            },
                                        shape = RoundedCornerShape(16.dp),
                                        color = if (isRight) SuccessGreenLight else if (isWrong) RetryCoralLight else color.copy(alpha = 0.12f),
                                        border = BorderStroke(1.5.dp, if (isRight) SuccessGreen else if (isWrong) RetryCoral else color)
                                    ) {
                                        Box(
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 14.dp),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = prop.label.get(lang),
                                                style = MaterialTheme.typography.labelLarge,
                                                color = if (isRight) SuccessGreen else if (isWrong) RetryCoral else Color(0xFF263238)
                                            )
                                        }
                                    }
                                }
                            }

                            AnimatedVisibility(visible = solved) {
                                Column(modifier = Modifier.padding(top = 12.dp)) {
                                    Surface(shape = RoundedCornerShape(14.dp), color = SuccessGreenLight) {
                                        Text("✅ ${item.explanation.get(lang)}", modifier = Modifier.padding(12.dp), style = MaterialTheme.typography.bodyMedium, color = Color(0xFF1B5E20))
                                    }
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Button(
                                        onClick = { stepIdx += 1 },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(48.dp)
                                    ) {
                                        Text(BiText("Next →", "ඊළඟ →").get(lang))
                                    }
                                }
                            }
                        }
                    }
                } else {
                    // Final Flashlight + Black Paper question from Tute 03 Exercise 01
                    QuizQuestionCard(
                        question = Module3Data.flashlightThoughtQuestion,
                        lang = lang,
                        questionNumberLabel = BiText("Think Scientifically ($totalSteps/$totalSteps)", "විද්‍යාත්මකව සිතන්න ($totalSteps/$totalSteps)").get(lang),
                        onResult = { first ->
                            if (first) firstTryWins += 1
                            onAnswerResult(first)
                        },
                        onNext = {
                            done = true
                            onComplete((firstTryWins * 100) / totalSteps)
                        },
                        nextButtonLabel = BiText("Finish Module 3 🌟", "3 වන මොඩියුලය අවසන් 🌟").get(lang)
                    )
                }
            } else {
                ModuleStarSummaryCard(
                    title = BiText("Solid Properties Mastered!", "ඝන පදාර්ථවල ගුණ සම්පූර්ණයි!"),
                    accuracyPercent = (firstTryWins * 100) / totalSteps,
                    lang = lang,
                    onContinue = {
                        stepIdx = 0
                        firstTryWins = 0
                        done = false
                    },
                    onReplay = {
                        stepIdx = 0
                        firstTryWins = 0
                        done = false
                    }
                )
            }
        }
    }
}
