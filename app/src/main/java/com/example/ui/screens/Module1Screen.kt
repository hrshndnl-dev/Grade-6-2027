package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.Module1Data
import com.example.model.AppLanguage
import com.example.model.BiText
import com.example.model.BottleSpec
import com.example.model.MatterCategory
import com.example.model.MatterOrEnergy
import com.example.ui.components.ModuleStarSummaryCard
import com.example.ui.components.QuizQuestionCard
import com.example.ui.theme.EnergyOrange
import com.example.ui.theme.GasPurple
import com.example.ui.theme.GoldStar
import com.example.ui.theme.LiquidCyan
import com.example.ui.theme.RetryCoral
import com.example.ui.theme.RetryCoralLight
import com.example.ui.theme.SolidIndigo
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenLight

@Composable
fun Module1Screen(
    lang: AppLanguage,
    onBack: () -> Unit,
    onAnswerResult: (isFirstTry: Boolean) -> Unit,
    onWrongAttempt: () -> Unit,
    onLabCompleted: (activityId: String, accuracyPercent: Int) -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }
    var selectedTab by remember { mutableIntStateOf(0) }

    Column(modifier = modifier.fillMaxSize()) {
        // Module Top Header
        Surface(
            color = SolidIndigo.copy(alpha = 0.08f),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack, modifier = Modifier.testTag("m1_back_button")) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "Back to Hub",
                        tint = SolidIndigo
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = BiText("Module 1 (Tute 01)", "මොඩියුලය 01 (නිබන්ධනය 01)").get(lang),
                        style = MaterialTheme.typography.labelMedium,
                        color = SolidIndigo,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = BiText("Physical States of Matter", "පදාර්ථයේ භෞතික අවස්ථා").get(lang),
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }

        val tabs = listOf(
            BiText("1. Walks", "1. චාරිකා").get(lang),
            BiText("2. Matter/Energy", "2. පදාර්ථ/ශක්ති").get(lang),
            BiText("3. 6 Bottles", "3. බෝතල් 6").get(lang)
        )
        TabRow(selectedTabIndex = selectedTab) {
            tabs.forEachIndexed { idx, label ->
                Tab(
                    selected = selectedTab == idx,
                    onClick = { selectedTab = idx },
                    text = {
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                )
            }
        }

        when (selectedTab) {
            0 -> ObservationWalkLab(
                lang = lang,
                onAnswerResult = onAnswerResult,
                onWrongAttempt = onWrongAttempt,
                onComplete = { pct -> onLabCompleted("m1_walk", pct) }
            )
            1 -> MatterEnergyLab(
                lang = lang,
                onAnswerResult = onAnswerResult,
                onWrongAttempt = onWrongAttempt,
                onComplete = { pct -> onLabCompleted("m1_matter_energy", pct) }
            )
            2 -> SixBottlesLab(
                lang = lang,
                onAnswerResult = onAnswerResult,
                onWrongAttempt = onWrongAttempt,
                onComplete = { pct -> onLabCompleted("m1_bottles", pct) }
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ObservationWalkLab(
    lang: AppLanguage,
    onAnswerResult: (Boolean) -> Unit,
    onWrongAttempt: () -> Unit,
    onComplete: (Int) -> Unit
) {
    var sceneIdx by remember { mutableIntStateOf(0) }
    val scene = Module1Data.observationScenes[sceneIdx]
    var itemIdx by remember(sceneIdx) { mutableIntStateOf(0) }
    var solvedMap = remember(sceneIdx) { mutableStateMapOf<String, Boolean>() }
    var wrongAttempts by remember(sceneIdx, itemIdx) { mutableIntStateOf(0) }
    var showHint by remember(sceneIdx, itemIdx) { mutableStateOf(false) }
    var lastExplanation by remember(sceneIdx, itemIdx) { mutableStateOf<BiText?>(null) }
    var wrongPicked by remember(sceneIdx, itemIdx) { mutableStateOf<MatterCategory?>(null) }
    var firstTryWins by remember(sceneIdx) { mutableIntStateOf(0) }
    var sceneDone by remember(sceneIdx) { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = BiText("Choose an Observation Walk:", "නිරීක්ෂණ චාරිකාවක් තෝරන්න:").get(lang),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(6.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Module1Data.observationScenes.forEachIndexed { idx, s ->
                    FilterChip(
                        selected = sceneIdx == idx,
                        onClick = { sceneIdx = idx },
                        label = { Text("${s.emoji} ${s.title.get(lang)}") }
                    )
                }
            }
        }

        // Story Card
        item {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f))
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = "${scene.emoji} ${scene.title.get(lang)}",
                        style = MaterialTheme.typography.titleMedium,
                        color = SolidIndigo
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = scene.storySnippet.get(lang),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }

        item {
            if (!sceneDone) {
                val item = scene.items[itemIdx]
                val isSolved = solvedMap[item.id] == true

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
                                text = BiText("Item ${itemIdx + 1} of ${scene.items.size}", "අයිතමය ${itemIdx + 1} / ${scene.items.size}").get(lang),
                                style = MaterialTheme.typography.labelMedium,
                                color = SolidIndigo,
                                fontWeight = FontWeight.Bold
                            )
                            if (!isSolved) {
                                TextButton(onClick = { showHint = !showHint }) {
                                    Icon(Icons.Rounded.Lightbulb, contentDescription = null, tint = GoldStar, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(BiText("Hint", "ඉඟිය").get(lang))
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(text = item.emoji, fontSize = 38.sp)
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = item.name.get(lang),
                                    style = MaterialTheme.typography.titleLarge,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = BiText("Sort this observation!", "මෙය නිවැරදි කාණ්ඩයට දමන්න!").get(lang),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        AnimatedVisibility(visible = showHint && !isSolved) {
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 10.dp),
                                shape = RoundedCornerShape(12.dp),
                                color = Color(0xFFFFF8E1)
                            ) {
                                Text(
                                    text = "💡 ${item.hint.get(lang)}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color(0xFF5D4037),
                                    modifier = Modifier.padding(10.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        val categories = listOf(
                            MatterCategory.SOLID to SolidIndigo,
                            MatterCategory.LIQUID to LiquidCyan,
                            MatterCategory.GAS to GasPurple,
                            MatterCategory.OTHER to EnergyOrange
                        )

                        FlowRow(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            maxItemsInEachRow = 2
                        ) {
                            categories.forEach { (cat, color) ->
                                val isRight = isSolved && cat == item.category
                                val isWrong = wrongPicked == cat
                                Surface(
                                    modifier = Modifier
                                        .weight(1f)
                                        .minimumInteractiveComponentSize()
                                        .clip(RoundedCornerShape(16.dp))
                                        .clickable(enabled = !isSolved) {
                                            if (cat == item.category) {
                                                solvedMap[item.id] = true
                                                val firstTry = wrongAttempts == 0
                                                if (firstTry) firstTryWins += 1
                                                lastExplanation = item.explanation
                                                wrongPicked = null
                                                onAnswerResult(firstTry)
                                            } else {
                                                wrongAttempts += 1
                                                wrongPicked = cat
                                                onWrongAttempt()
                                            }
                                        }
                                        .testTag("walk_sort_${cat.name}"),
                                    shape = RoundedCornerShape(16.dp),
                                    color = when {
                                        isRight -> SuccessGreenLight
                                        isWrong -> RetryCoralLight
                                        else -> color.copy(alpha = 0.12f)
                                    },
                                    border = BorderStroke(
                                        1.5.dp,
                                        when {
                                            isRight -> SuccessGreen
                                            isWrong -> RetryCoral
                                            else -> color.copy(alpha = 0.5f)
                                        }
                                    )
                                ) {
                                    Box(
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 14.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = cat.label.get(lang),
                                            style = MaterialTheme.typography.labelLarge,
                                            color = when {
                                                isRight -> SuccessGreen
                                                isWrong -> RetryCoral
                                                else -> color
                                            }
                                        )
                                    }
                                }
                            }
                        }

                        if (!isSolved && wrongAttempts > 0) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = BiText("Try again! Check the hint if you're unsure.", "නැවත උත්සාහ කරන්න! අවශ්‍ය නම් ඉඟිය බලන්න.").get(lang),
                                style = MaterialTheme.typography.bodySmall,
                                color = RetryCoral
                            )
                        }

                        AnimatedVisibility(visible = isSolved && lastExplanation != null) {
                            Column(modifier = Modifier.padding(top = 12.dp)) {
                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = SuccessGreenLight
                                ) {
                                    Text(
                                        text = "✅ ${lastExplanation?.get(lang).orEmpty()}",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = Color(0xFF1B5E20),
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.height(10.dp))
                                Button(
                                    onClick = {
                                        if (itemIdx + 1 < scene.items.size) {
                                            itemIdx += 1
                                        } else {
                                            sceneDone = true
                                            val pct = (firstTryWins * 100) / scene.items.size
                                            onComplete(pct)
                                        }
                                    },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(48.dp)
                                ) {
                                    Text(
                                        if (itemIdx + 1 < scene.items.size) {
                                            BiText("Next Item →", "ඊළඟ අයිතමය →").get(lang)
                                        } else {
                                            BiText("Finish Scene 🌟", "චාරිකාව අවසන් කරන්න 🌟").get(lang)
                                        }
                                    )
                                }
                            }
                        }
                    }
                }
            } else {
                val pct = (firstTryWins * 100) / scene.items.size
                ModuleStarSummaryCard(
                    title = BiText("${scene.title.en} Complete!", "${scene.title.si} සම්පූර්ණයි!"),
                    accuracyPercent = pct,
                    lang = lang,
                    onContinue = {
                        sceneIdx = (sceneIdx + 1) % Module1Data.observationScenes.size
                    },
                    onReplay = {
                        itemIdx = 0
                        firstTryWins = 0
                        solvedMap.clear()
                        sceneDone = false
                    }
                )
            }
        }
    }
}

@Composable
private fun MatterEnergyLab(
    lang: AppLanguage,
    onAnswerResult: (Boolean) -> Unit,
    onWrongAttempt: () -> Unit,
    onComplete: (Int) -> Unit
) {
    var stepIdx by remember { mutableIntStateOf(0) }
    val items = Module1Data.matterEnergyItems
    val quiz = Module1Data.module1Quiz
    val totalSteps = items.size + quiz.size
    var firstTryWins by remember { mutableIntStateOf(0) }
    var done by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f))
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = BiText("⚡ Matter vs. Energy Lab + Tute 01 Quiz", "⚡ පදාර්ථ හා ශක්ති පරීක්ෂණාගාරය").get(lang),
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Text(
                        text = BiText(
                            "Matter has mass and occupies space. Energy has no mass and does not occupy space!",
                            "පදාර්ථයට ස්කන්ධයක් ඇති අතර ඉඩක් ගනී. ශක්තියට ස්කන්ධයක් හෝ ඉඩක් නොමැත!"
                        ).get(lang),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }
        }

        item {
            if (!done) {
                if (stepIdx < items.size) {
                    val current = items[stepIdx]
                    var wrongAttempts by remember(current.id) { mutableIntStateOf(0) }
                    var solved by remember(current.id) { mutableStateOf(false) }
                    var showHint by remember(current.id) { mutableStateOf(false) }
                    var wrongChoice by remember(current.id) { mutableStateOf<MatterOrEnergy?>(null) }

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
                                    text = BiText("Sort ${stepIdx + 1}/$totalSteps", "වර්ග කිරීම ${stepIdx + 1}/$totalSteps").get(lang),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = SolidIndigo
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
                                Text(current.emoji, fontSize = 40.sp)
                                Spacer(modifier = Modifier.width(12.dp))
                                Text(current.name.get(lang), style = MaterialTheme.typography.titleLarge)
                            }
                            AnimatedVisibility(visible = showHint && !solved) {
                                Surface(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(top = 8.dp),
                                    shape = RoundedCornerShape(12.dp),
                                    color = Color(0xFFFFF8E1)
                                ) {
                                    Text("💡 ${current.hint.get(lang)}", modifier = Modifier.padding(10.dp), style = MaterialTheme.typography.bodyMedium)
                                }
                            }
                            Spacer(modifier = Modifier.height(14.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                listOf(MatterOrEnergy.MATTER to SolidIndigo, MatterOrEnergy.ENERGY to EnergyOrange).forEach { (choice, accent) ->
                                    val isRight = solved && choice == current.answer
                                    val isWrong = wrongChoice == choice
                                    Surface(
                                        modifier = Modifier
                                            .weight(1f)
                                            .minimumInteractiveComponentSize()
                                            .clip(RoundedCornerShape(16.dp))
                                            .clickable(enabled = !solved) {
                                                if (choice == current.answer) {
                                                    solved = true
                                                    wrongChoice = null
                                                    val first = wrongAttempts == 0
                                                    if (first) firstTryWins += 1
                                                    onAnswerResult(first)
                                                } else {
                                                    wrongAttempts += 1
                                                    wrongChoice = choice
                                                    onWrongAttempt()
                                                }
                                            },
                                        shape = RoundedCornerShape(16.dp),
                                        color = when {
                                            isRight -> SuccessGreenLight
                                            isWrong -> RetryCoralLight
                                            else -> accent.copy(alpha = 0.12f)
                                        },
                                        border = BorderStroke(1.5.dp, if (isRight) SuccessGreen else if (isWrong) RetryCoral else accent)
                                    ) {
                                        Box(
                                            modifier = Modifier.padding(vertical = 16.dp),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = choice.label.get(lang),
                                                style = MaterialTheme.typography.titleMedium,
                                                color = if (isRight) SuccessGreen else if (isWrong) RetryCoral else accent
                                            )
                                        }
                                    }
                                }
                            }
                            AnimatedVisibility(visible = solved) {
                                Column(modifier = Modifier.padding(top = 12.dp)) {
                                    Surface(shape = RoundedCornerShape(14.dp), color = SuccessGreenLight) {
                                        Text("✅ ${current.explanation.get(lang)}", modifier = Modifier.padding(12.dp), style = MaterialTheme.typography.bodyMedium, color = Color(0xFF1B5E20))
                                    }
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Button(
                                        onClick = { stepIdx += 1 },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(48.dp)
                                    ) {
                                        Text(BiText("Continue →", "ඉදිරියට →").get(lang))
                                    }
                                }
                            }
                        }
                    }
                } else {
                    val q = quiz[stepIdx - items.size]
                    QuizQuestionCard(
                        question = q,
                        lang = lang,
                        questionNumberLabel = BiText("Quiz ${stepIdx + 1}/$totalSteps", "ප්‍රශ්නය ${stepIdx + 1}/$totalSteps").get(lang),
                        onResult = { first ->
                            if (first) firstTryWins += 1
                            onAnswerResult(first)
                        },
                        onNext = {
                            if (stepIdx + 1 < totalSteps) {
                                stepIdx += 1
                            } else {
                                done = true
                                onComplete((firstTryWins * 100) / totalSteps)
                            }
                        },
                        nextButtonLabel = if (stepIdx + 1 < totalSteps) BiText("Next →", "ඊළඟ →").get(lang) else BiText("Finish Lab 🎉", "අවසන් කරන්න 🎉").get(lang)
                    )
                }
            } else {
                ModuleStarSummaryCard(
                    title = BiText("Matter & Energy Lab Done!", "පදාර්ථ හා ශක්ති පරීක්ෂණය සම්පූර්ණයි!"),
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

@Composable
private fun SixBottlesLab(
    lang: AppLanguage,
    onAnswerResult: (Boolean) -> Unit,
    onWrongAttempt: () -> Unit,
    onComplete: (Int) -> Unit
) {
    val bottles = Module1Data.sixBottles
    var currentIdx by remember { mutableIntStateOf(0) }
    var firstTryWins by remember { mutableIntStateOf(0) }
    var finished by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f))
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = BiText("🧪 Practical 01: Six Bottles (A–F)", "🧪 ප්‍රායෝගික ක්‍රියාකාරකම 01: බෝතල් A–F").get(lang),
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                    Text(
                        text = BiText(
                            "Tap ALL states of matter (Solid, Liquid, Gas) present inside each closed bottle!",
                            "සෑම වසා ඇති බෝතලයක් තුළම ඇති සියලුම පදාර්ථ අවස්ථා (ඝන, ද්‍රව, වායු) තෝරන්න!"
                        ).get(lang),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
            }
        }

        item {
            if (!finished) {
                val bottle = bottles[currentIdx]
                var pickSolid by remember(bottle.id) { mutableStateOf(false) }
                var pickLiquid by remember(bottle.id) { mutableStateOf(false) }
                var pickGas by remember(bottle.id) { mutableStateOf(false) }
                var wrongAttempts by remember(bottle.id) { mutableIntStateOf(0) }
                var solved by remember(bottle.id) { mutableStateOf(false) }
                var showHint by remember(bottle.id) { mutableStateOf(false) }
                var feedbackError by remember(bottle.id) { mutableStateOf(false) }

                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "${bottle.label.get(lang)} (${currentIdx + 1}/${bottles.size})",
                                style = MaterialTheme.typography.titleLarge,
                                color = SolidIndigo
                            )
                            if (!solved) {
                                TextButton(onClick = { showHint = !showHint }) {
                                    Icon(Icons.Rounded.Lightbulb, contentDescription = null, tint = GoldStar, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(BiText("Hint", "ඉඟිය").get(lang))
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        // Custom Canvas Visual Bottle
                        BottleCanvas(bottle = bottle)

                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = bottle.contentsDesc.get(lang),
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        AnimatedVisibility(visible = showHint && !solved) {
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 8.dp),
                                shape = RoundedCornerShape(12.dp),
                                color = Color(0xFFFFF8E1)
                            ) {
                                Text("💡 ${bottle.hint.get(lang)}", modifier = Modifier.padding(10.dp), style = MaterialTheme.typography.bodyMedium)
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))
                        Text(
                            text = BiText("Color the circles inside this bottle:", "බෝතලය තුළ ඇති අවස්ථා වර්ණ ගන්වන්න:").get(lang),
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(10.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            BottleStateCircle(
                                label = BiText("Solid", "ඝන").get(lang),
                                selected = pickSolid,
                                color = SolidIndigo,
                                enabled = !solved,
                                onClick = {
                                    pickSolid = !pickSolid
                                    feedbackError = false
                                }
                            )
                            BottleStateCircle(
                                label = BiText("Liquid", "ද්‍රව").get(lang),
                                selected = pickLiquid,
                                color = LiquidCyan,
                                enabled = !solved,
                                onClick = {
                                    pickLiquid = !pickLiquid
                                    feedbackError = false
                                }
                            )
                            BottleStateCircle(
                                label = BiText("Gas", "වායු").get(lang),
                                selected = pickGas,
                                color = GasPurple,
                                enabled = !solved,
                                onClick = {
                                    pickGas = !pickGas
                                    feedbackError = false
                                }
                            )
                        }

                        if (feedbackError && !solved) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = BiText(
                                    "Almost! Remember to check if air (Gas) fills any empty space inside the bottle.",
                                    "ටිකක් සිතන්න! බෝතලයේ හිස් අවකාශයේ වාතය (වායු) තිබේදැයි පරීක්ෂා කරන්න."
                                ).get(lang),
                                style = MaterialTheme.typography.bodySmall,
                                color = RetryCoral
                            )
                        }

                        Spacer(modifier = Modifier.height(14.dp))
                        if (!solved) {
                            Button(
                                onClick = {
                                    val correct = (pickSolid == bottle.hasMarbles) &&
                                        (pickLiquid == bottle.hasWater) &&
                                        (pickGas == bottle.hasAir)
                                    if (correct) {
                                        solved = true
                                        feedbackError = false
                                        val first = wrongAttempts == 0
                                        if (first) firstTryWins += 1
                                        onAnswerResult(first)
                                    } else {
                                        wrongAttempts += 1
                                        feedbackError = true
                                        onWrongAttempt()
                                    }
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("check_bottle_${bottle.id}")
                            ) {
                                Text(BiText("Check ${bottle.id}", "${bottle.id} පරීක්ෂා කරන්න").get(lang))
                            }
                        } else {
                            Surface(shape = RoundedCornerShape(14.dp), color = SuccessGreenLight) {
                                Text(
                                    text = "✅ ${bottle.explanation.get(lang)}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color(0xFF1B5E20),
                                    modifier = Modifier.padding(12.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(10.dp))
                            Button(
                                onClick = {
                                    if (currentIdx + 1 < bottles.size) {
                                        currentIdx += 1
                                    } else {
                                        finished = true
                                        onComplete((firstTryWins * 100) / bottles.size)
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = SuccessGreen),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                            ) {
                                Text(
                                    if (currentIdx + 1 < bottles.size) {
                                        BiText("Next Bottle →", "ඊළඟ බෝතලය →").get(lang)
                                    } else {
                                        BiText("See Star Rating 🌟", "තරු ප්‍රතිඵල බලන්න 🌟").get(lang)
                                    }
                                )
                            }
                        }
                    }
                }
            } else {
                ModuleStarSummaryCard(
                    title = BiText("Six Bottles Practical Done!", "බෝතල් 6 ක්‍රියාකාරකම සම්පූර්ණයි!"),
                    accuracyPercent = (firstTryWins * 100) / bottles.size,
                    lang = lang,
                    onContinue = {
                        currentIdx = 0
                        firstTryWins = 0
                        finished = false
                    },
                    onReplay = {
                        currentIdx = 0
                        firstTryWins = 0
                        finished = false
                    }
                )
            }
        }
    }
}

@Composable
private fun BottleStateCircle(
    label: String,
    selected: Boolean,
    color: Color,
    enabled: Boolean,
    onClick: () -> Unit
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Surface(
            modifier = Modifier
                .size(64.dp)
                .clip(CircleShape)
                .clickable(enabled = enabled, onClick = onClick),
            shape = CircleShape,
            color = if (selected) color else color.copy(alpha = 0.08f),
            border = BorderStroke(2.5.dp, color)
        ) {
            Box(contentAlignment = Alignment.Center) {
                if (selected) {
                    Icon(Icons.Rounded.CheckCircle, contentDescription = label, tint = Color.White, modifier = Modifier.size(30.dp))
                }
            }
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(text = label, style = MaterialTheme.typography.labelLarge, color = color)
    }
}

@Composable
private fun BottleCanvas(bottle: BottleSpec) {
    Canvas(
        modifier = Modifier
            .width(120.dp)
            .height(165.dp)
    ) {
        val w = size.width
        val h = size.height
        val bodyLeft = w * 0.2f
        val bodyWidth = w * 0.6f
        val bodyTop = h * 0.22f
        val bodyHeight = h * 0.72f

        // Air tint if air present
        if (bottle.hasAir) {
            drawRoundRect(
                color = GasPurple.copy(alpha = 0.09f),
                topLeft = Offset(bodyLeft, bodyTop),
                size = Size(bodyWidth, bodyHeight),
                cornerRadius = CornerRadius(14.dp.toPx(), 14.dp.toPx())
            )
        }

        // Water fill
        if (bottle.hasWater && bottle.fillFraction > 0f) {
            val fillH = bodyHeight * bottle.fillFraction
            drawRoundRect(
                color = LiquidCyan.copy(alpha = 0.42f),
                topLeft = Offset(bodyLeft + 2.dp.toPx(), bodyTop + bodyHeight - fillH),
                size = Size(bodyWidth - 4.dp.toPx(), fillH - 2.dp.toPx()),
                cornerRadius = CornerRadius(10.dp.toPx(), 10.dp.toPx())
            )
        }

        // Marbles
        if (bottle.hasMarbles) {
            val rows = if (bottle.fillFraction >= 0.9f) 5 else 3
            val cols = 4
            val radius = (bodyWidth - 14.dp.toPx()) / (cols * 2.2f)
            for (r in 0 until rows) {
                for (c in 0 until cols) {
                    val cx = bodyLeft + 10.dp.toPx() + c * radius * 2.2f + (if (r % 2 == 1) radius * 0.5f else 0f)
                    val cy = bodyTop + bodyHeight - 10.dp.toPx() - r * radius * 2.1f
                    drawCircle(
                        color = SolidIndigo.copy(alpha = 0.85f),
                        radius = radius,
                        center = Offset(cx, cy)
                    )
                    drawCircle(
                        color = Color.White.copy(alpha = 0.45f),
                        radius = radius * 0.3f,
                        center = Offset(cx - radius * 0.25f, cy - radius * 0.25f)
                    )
                }
            }
        }

        // Bottle outline + neck + lid
        drawRoundRect(
            color = Color(0xFF455A64),
            topLeft = Offset(bodyLeft, bodyTop),
            size = Size(bodyWidth, bodyHeight),
            cornerRadius = CornerRadius(14.dp.toPx(), 14.dp.toPx()),
            style = Stroke(width = 3.dp.toPx())
        )
        drawRect(
            color = Color(0xFF455A64),
            topLeft = Offset(w * 0.36f, h * 0.1f),
            size = Size(w * 0.28f, h * 0.12f),
            style = Stroke(width = 3.dp.toPx())
        )
        drawRoundRect(
            color = Color(0xFFEF6C00),
            topLeft = Offset(w * 0.33f, h * 0.04f),
            size = Size(w * 0.34f, h * 0.07f),
            cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx())
        )
    }
}
