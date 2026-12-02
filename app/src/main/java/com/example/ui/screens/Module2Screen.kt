package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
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
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.Module2Data
import com.example.model.AppLanguage
import com.example.model.BiText
import com.example.ui.components.ModuleStarSummaryCard
import com.example.ui.components.QuizQuestionCard
import com.example.ui.theme.GasPurple
import com.example.ui.theme.GoldStar
import com.example.ui.theme.LiquidCyan
import com.example.ui.theme.RetryCoral
import com.example.ui.theme.RetryCoralLight
import com.example.ui.theme.SolidIndigo
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenLight

@Composable
fun Module2Screen(
    lang: AppLanguage,
    onBack: () -> Unit,
    onAnswerResult: (Boolean) -> Unit,
    onWrongAttempt: () -> Unit,
    onLabCompleted: (activityId: String, accuracyPercent: Int) -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }
    var selectedTab by remember { mutableIntStateOf(0) }

    Column(modifier = modifier.fillMaxSize()) {
        Surface(
            color = LiquidCyan.copy(alpha = 0.1f),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack, modifier = Modifier.testTag("m2_back_button")) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "Back to Hub",
                        tint = LiquidCyan
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = BiText("Module 2 (Tute 02)", "මොඩියුලය 02 (නිබන්ධනය 02)").get(lang),
                        style = MaterialTheme.typography.labelMedium,
                        color = LiquidCyan,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = BiText("Solids, Liquids & Gases", "ඝන, ද්‍රව හා වායු ලක්ෂණ").get(lang),
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
        }

        val tabs = listOf(
            BiText("1. Mass Lab", "1. ස්කන්ධ").get(lang),
            BiText("2. Space/Volume", "2. පරිමාව").get(lang),
            BiText("3. Table & Facts", "3. වගු හා කරුණු").get(lang)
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
            0 -> MassBalanceLab(lang, onAnswerResult, onWrongAttempt) { pct -> onLabCompleted("m2_mass", pct) }
            1 -> SpaceVolumeLab(lang, onAnswerResult) { pct -> onLabCompleted("m2_space", pct) }
            2 -> TableAndStoriesLab(lang, onAnswerResult, onWrongAttempt) { pct -> onLabCompleted("m2_table", pct) }
        }
    }
}

@Composable
private fun MassBalanceLab(
    lang: AppLanguage,
    onAnswerResult: (Boolean) -> Unit,
    onWrongAttempt: () -> Unit,
    onComplete: (Int) -> Unit
) {
    // Interactive balance simulator states
    var simMode by remember { mutableIntStateOf(0) } // 0=Solid, 1=4 Liquids, 2=Air Ball/Balloon
    var liquidIndex by remember { mutableIntStateOf(0) }
    var filledState by remember { mutableStateOf(false) }

    val liquidOptions = listOf(
        BiText("Coloured Water (100 mL)", "වර්ණ කළ ජලය (100 mL)") to 100,
        BiText("Coconut Oil (100 mL)", "පොල් තෙල් (100 mL)") to 92,
        BiText("Salt Solution (100 mL)", "ලුණු ද්‍රාවණය (100 mL)") to 112,
        BiText("Sugar Solution (100 mL)", "සීනි ද්‍රාවණය (100 mL)") to 116
    )

    val displayedGrams = when (simMode) {
        0 -> if (filledState) 145 else 0
        1 -> if (filledState) 50 + liquidOptions[liquidIndex].second else 50
        else -> if (filledState) 280 else 265
    }
    val tiltDegrees by animateFloatAsState(
        targetValue = if (filledState) 14f else 0f,
        animationSpec = spring(),
        label = "rulerTilt"
    )

    // Fill-in-the-blank questions
    var fbIdx by remember { mutableIntStateOf(0) }
    var firstTryWins by remember { mutableIntStateOf(0) }
    var done by remember { mutableStateOf(false) }
    val questions = Module2Data.massFillQuestions

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = BiText("⚖️ Interactive Mass & Ruler-Balance Simulator", "⚖️ අන්තර්ක්‍රියාකාරී ස්කන්ධ හා තරාදි පරීක්ෂකය").get(lang),
                        style = MaterialTheme.typography.titleMedium,
                        color = LiquidCyan
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        listOf(
                            BiText("🪨 Solid", "🪨 ඝන"),
                            BiText("💧 4 Liquids", "💧 ද්‍රව 4"),
                            BiText("🏐 Gas / Ball", "🏐 වායු / බෝලය")
                        ).forEachIndexed { idx, label ->
                            FilterChip(
                                selected = simMode == idx,
                                onClick = {
                                    simMode = idx
                                    filledState = false
                                },
                                label = { Text(label.get(lang), style = MaterialTheme.typography.labelSmall) }
                            )
                        }
                    }

                    if (simMode == 1) {
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            liquidOptions.forEachIndexed { idx, (label, _) ->
                                FilterChip(
                                    selected = liquidIndex == idx,
                                    onClick = { liquidIndex = idx },
                                    label = {
                                        Text(
                                            label.get(lang).substringBefore(" ("),
                                            style = MaterialTheme.typography.labelSmall
                                        )
                                    },
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Ruler Balance + Digital Balance Canvas
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Canvas(
                            modifier = Modifier
                                .weight(1f)
                                .height(110.dp)
                        ) {
                            val cx = size.width / 2f
                            val cy = size.height * 0.35f
                            // Support string
                            drawLine(Color.Gray, Offset(cx, 8.dp.toPx()), Offset(cx, cy), strokeWidth = 3.dp.toPx())
                            rotate(tiltDegrees, pivot = Offset(cx, cy)) {
                                // 30 cm ruler
                                drawRoundRect(
                                    color = Color(0xFFFFB300),
                                    topLeft = Offset(cx - 75.dp.toPx(), cy - 5.dp.toPx()),
                                    size = Size(150.dp.toPx(), 10.dp.toPx()),
                                    cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx())
                                )
                                // Left empty cup/balloon
                                drawLine(Color.DarkGray, Offset(cx - 60.dp.toPx(), cy), Offset(cx - 60.dp.toPx(), cy + 28.dp.toPx()), 2.dp.toPx())
                                drawCircle(
                                    color = Color(0xFFB0BEC5),
                                    radius = 12.dp.toPx(),
                                    center = Offset(cx - 60.dp.toPx(), cy + 38.dp.toPx())
                                )
                                // Right cup/balloon (heavier when filledState)
                                drawLine(Color.DarkGray, Offset(cx + 60.dp.toPx(), cy), Offset(cx + 60.dp.toPx(), cy + 28.dp.toPx()), 2.dp.toPx())
                                val rightColor = when (simMode) {
                                    0 -> if (filledState) Color(0xFF8D6E63) else Color(0xFFB0BEC5)
                                    1 -> if (filledState) LiquidCyan else Color(0xFFB0BEC5)
                                    else -> if (filledState) GasPurple else Color(0xFFB0BEC5)
                                }
                                drawCircle(
                                    color = rightColor,
                                    radius = if (simMode == 2 && filledState) 18.dp.toPx() else 12.dp.toPx(),
                                    center = Offset(cx + 60.dp.toPx(), cy + 38.dp.toPx())
                                )
                            }
                        }

                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = Color(0xFF263238)
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = BiText("Digital Balance", "තරාදිය").get(lang),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color(0xFF80CBC4)
                                )
                                Text(
                                    text = "$displayedGrams g",
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = Color(0xFF64FFDA),
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Button(
                        onClick = { filledState = !filledState },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("simulate_balance_button"),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        val actionLabel = when (simMode) {
                            0 -> if (filledState) BiText("Remove Potato", "අර්තාපල් ඉවත් කරන්න") else BiText("Place Potato in Cup", "කෝප්පයට අර්තාපල් දමන්න")
                            1 -> if (filledState) BiText("Empty Measuring Cup", "කෝප්පය හිස් කරන්න") else BiText("Pour ${liquidOptions[liquidIndex].first.get(lang)}", "${liquidOptions[liquidIndex].first.get(lang)} වත් කරන්න")
                            else -> if (filledState) BiText("Deflate Ball / Balloon", "වාතය ඉවත් කරන්න") else BiText("Inflate with Air!", "වාතය පුරවන්න!")
                        }
                        Text(actionLabel.get(lang))
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = if (filledState) {
                            BiText("Observation: The balance tilts & reading increases — proving it has MASS!", "නිරීක්ෂණය: තරාදිය ඇල වී පාඨාංකය වැඩි විය — එයට ස්කන්ධයක් ඇති බව ඔප්පු වේ!").get(lang)
                        } else {
                            BiText("Zeroed balance ready. Tap the button above to add matter!", "ශුන්‍ය කළ තරාදිය සූදානම්. පදාර්ථය එකතු කිරීමට බොත්තම ඔබන්න!").get(lang)
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // Fill in the blanks quiz
        item {
            if (!done) {
                val q = questions[fbIdx]
                var wrongAttempts by remember(q.id) { mutableIntStateOf(0) }
                var solved by remember(q.id) { mutableStateOf(false) }
                var showHint by remember(q.id) { mutableStateOf(false) }
                var pickedIdx by remember(q.id) { mutableIntStateOf(-1) }

                Card(
                    shape = RoundedCornerShape(22.dp),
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
                                text = BiText("Fill in the Blank (${fbIdx + 1}/${questions.size})", "හිස්තැන් පුරවන්න (${fbIdx + 1}/${questions.size})").get(lang),
                                style = MaterialTheme.typography.labelLarge,
                                color = LiquidCyan
                            )
                            if (!solved) {
                                TextButton(onClick = { showHint = !showHint }) {
                                    Icon(Icons.Rounded.Lightbulb, contentDescription = null, tint = GoldStar, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(BiText("Hint", "ඉඟිය").get(lang))
                                }
                            }
                        }

                        val blankText = if (solved) q.choices[q.correctIndex].get(lang) else "________"
                        Text(
                            text = "${q.sentenceBefore.get(lang)}$blankText${q.sentenceAfter.get(lang)}",
                            style = MaterialTheme.typography.titleMedium
                        )

                        AnimatedVisibility(visible = showHint && !solved) {
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 8.dp),
                                shape = RoundedCornerShape(12.dp),
                                color = Color(0xFFFFF8E1)
                            ) {
                                Text("💡 ${q.hint.get(lang)}", modifier = Modifier.padding(10.dp), style = MaterialTheme.typography.bodyMedium)
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))
                        q.choices.forEachIndexed { idx, choice ->
                            val isRight = solved && idx == q.correctIndex
                            val isWrong = pickedIdx == idx && idx != q.correctIndex
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp)
                                    .clip(RoundedCornerShape(14.dp))
                                    .clickable(enabled = !solved) {
                                        pickedIdx = idx
                                        if (idx == q.correctIndex) {
                                            solved = true
                                            val first = wrongAttempts == 0
                                            if (first) firstTryWins += 1
                                            onAnswerResult(first)
                                        } else {
                                            wrongAttempts += 1
                                            onWrongAttempt()
                                        }
                                    },
                                shape = RoundedCornerShape(14.dp),
                                color = if (isRight) SuccessGreenLight else if (isWrong) RetryCoralLight else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                                border = BorderStroke(1.5.dp, if (isRight) SuccessGreen else if (isWrong) RetryCoral else MaterialTheme.colorScheme.outline.copy(alpha = 0.5f))
                            ) {
                                Text(
                                    text = choice.get(lang),
                                    style = MaterialTheme.typography.bodyLarge,
                                    fontWeight = FontWeight.SemiBold,
                                    color = if (isRight) SuccessGreen else if (isWrong) RetryCoral else MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.padding(14.dp)
                                )
                            }
                        }

                        AnimatedVisibility(visible = solved) {
                            Column(modifier = Modifier.padding(top = 10.dp)) {
                                Surface(shape = RoundedCornerShape(14.dp), color = SuccessGreenLight) {
                                    Text("✅ ${q.explanation.get(lang)}", modifier = Modifier.padding(12.dp), style = MaterialTheme.typography.bodyMedium, color = Color(0xFF1B5E20))
                                }
                                Spacer(modifier = Modifier.height(10.dp))
                                Button(
                                    onClick = {
                                        if (fbIdx + 1 < questions.size) {
                                            fbIdx += 1
                                        } else {
                                            done = true
                                            onComplete((firstTryWins * 100) / questions.size)
                                        }
                                    },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(48.dp)
                                ) {
                                    Text(if (fbIdx + 1 < questions.size) BiText("Next Blank →", "ඊළඟ →").get(lang) else BiText("Finish Mass Lab 🌟", "අවසන් කරන්න 🌟").get(lang))
                                }
                            }
                        }
                    }
                }
            } else {
                ModuleStarSummaryCard(
                    title = BiText("Mass & Units Lab Done!", "ස්කන්ධ හා ඒකක පරීක්ෂණය සම්පූර්ණයි!"),
                    accuracyPercent = (firstTryWins * 100) / questions.size,
                    lang = lang,
                    onContinue = {
                        fbIdx = 0
                        firstTryWins = 0
                        done = false
                    },
                    onReplay = {
                        fbIdx = 0
                        firstTryWins = 0
                        done = false
                    }
                )
            }
        }
    }
}

@Composable
private fun SpaceVolumeLab(
    lang: AppLanguage,
    onAnswerResult: (Boolean) -> Unit,
    onComplete: (Int) -> Unit
) {
    var glassTilted by remember { mutableStateOf(false) }
    var syringeCompression by remember { mutableFloatStateOf(0f) }

    val questions = Module2Data.spaceAndVolumeQuestions
    var qIdx by remember { mutableIntStateOf(0) }
    var firstTryWins by remember { mutableIntStateOf(0) }
    var done by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Mini Interactive Simulators: Inverted Glass + Syringe
        item {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = BiText("🔬 Virtual Air & Volume Experiments", "🔬 අතථ්‍ය වායු සහ පරිමා පරීක්ෂණ").get(lang),
                        style = MaterialTheme.typography.titleMedium,
                        color = LiquidCyan
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    // Inverted glass with dry tissue
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = LiquidCyan.copy(alpha = 0.08f)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = BiText("1) Inverted Glass & Dry Tissue", "1) යටිකුරු වීදුරුව හා වියළි ටිෂූ කඩදාසිය").get(lang),
                                style = MaterialTheme.typography.labelLarge
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = if (!glassTilted) {
                                    BiText("Status: Straight down! Trapped air keeps water out — tissue stays DRY!", "තත්ත්වය: සිරස්ව එබූ විට සිරවූ වාතය ජලය ඇතුළු වීම වළක්වයි — ටිෂූ වියළියි!").get(lang)
                                } else {
                                    BiText("Status: Tilted! Air bubbles escape 🫧 and water enters — tissue gets WET!", "තත්ත්වය: ඇල කළ විට වායු බුබුළු පිටවී 🫧 ජලය ඇතුළු වේ — ටිෂූ තෙමේ!").get(lang)
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            OutlinedButton(
                                onClick = { glassTilted = !glassTilted },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    if (!glassTilted) {
                                        BiText("Tilt Glass Underwater 🫧", "ජලය තුළ වීදුරුව ඇල කරන්න 🫧").get(lang)
                                    } else {
                                        BiText("Reset Straight Down 🥛", "නැවත සිරස්ව තබන්න 🥛").get(lang)
                                    }
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Gas Syringe Slider
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = GasPurple.copy(alpha = 0.08f)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            val currentMl = (60 - (syringeCompression * 40)).toInt()
                            Text(
                                text = BiText("2) Gas Syringe Compression ($currentMl mL)", "2) වායු සිරිංජය සම්පීඩනය ($currentMl mL)").get(lang),
                                style = MaterialTheme.typography.labelLarge,
                                color = GasPurple
                            )
                            Slider(
                                value = syringeCompression,
                                onValueChange = { syringeCompression = it }
                            )
                            Text(
                                text = BiText(
                                    "Tip blocked! Pushing the piston compresses the air to $currentMl mL — gases have NO definite volume.",
                                    "කෙළවර වැසූ විට පිස්ටනය තද කර වාතයේ පරිමාව $currentMl mL දක්වා අඩු කළ හැක — වායුවලට නිශ්චිත පරිමාවක් නැත."
                                ).get(lang),
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
            }
        }

        item {
            if (!done) {
                QuizQuestionCard(
                    question = questions[qIdx],
                    lang = lang,
                    questionNumberLabel = BiText("Experiment ${qIdx + 1}/${questions.size}", "පරීක්ෂණය ${qIdx + 1}/${questions.size}").get(lang),
                    onResult = { first ->
                        if (first) firstTryWins += 1
                        onAnswerResult(first)
                    },
                    onNext = {
                        if (qIdx + 1 < questions.size) {
                            qIdx += 1
                        } else {
                            done = true
                            onComplete((firstTryWins * 100) / questions.size)
                        }
                    },
                    nextButtonLabel = if (qIdx + 1 < questions.size) BiText("Next →", "ඊළඟ →").get(lang) else BiText("Finish Space Lab 🌟", "අවසන් කරන්න 🌟").get(lang)
                )
            } else {
                ModuleStarSummaryCard(
                    title = BiText("Space & Volume Lab Done!", "පරිමා ගවේෂණය සම්පූර්ණයි!"),
                    accuracyPercent = (firstTryWins * 100) / questions.size,
                    lang = lang,
                    onContinue = {
                        qIdx = 0
                        firstTryWins = 0
                        done = false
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

@Composable
private fun TableAndStoriesLab(
    lang: AppLanguage,
    onAnswerResult: (Boolean) -> Unit,
    onWrongAttempt: () -> Unit,
    onComplete: (Int) -> Unit
) {
    // Properties table: 3 rows x 3 cols -> true = Yes, false = No
    val expected = listOf(
        listOf(true, true, true),   // Solid: Mass Yes, Def Vol Yes, Def Shape Yes
        listOf(true, true, false),  // Liquid: Mass Yes, Def Vol Yes, Def Shape No
        listOf(true, false, false)  // Gas: Mass Yes, Def Vol No, Def Shape No
    )
    val cellValues = remember {
        mutableStateMapOf<Pair<Int, Int>, Boolean>().apply {
            for (r in 0..2) for (c in 0..2) put(r to c, true)
        }
    }
    var tableChecked by remember { mutableStateOf(false) }
    var tableCorrect by remember { mutableStateOf(false) }
    var tableWrongTries by remember { mutableIntStateOf(0) }

    val storyEpisode = Module2Data.storiesAndFactsEpisode
    var qIdx by remember { mutableIntStateOf(0) }
    var firstTryWins by remember { mutableIntStateOf(0) }
    var done by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Interactive Properties Table Builder
        item {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = BiText("📊 Properties Table Builder (Tap Yes / No)", "📊 ප්‍රධාන ලක්ෂණ සංසන්දන වගුව (ඇත / නැත තට්ටු කරන්න)").get(lang),
                        style = MaterialTheme.typography.titleMedium,
                        color = LiquidCyan
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    Row(modifier = Modifier.fillMaxWidth()) {
                        Text(BiText("State", "අවස්ථාව").get(lang), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1.1f))
                        Text(BiText("Mass?", "ස්කන්ධය?").get(lang), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                        Text(BiText("Def. Vol?", "නි. පරිමාව?").get(lang), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                        Text(BiText("Def. Shape?", "නි. හැඩය?").get(lang), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                    }
                    Spacer(modifier = Modifier.height(6.dp))

                    val rowLabels = listOf(
                        BiText("Solid", "ඝන"),
                        BiText("Liquid", "ද්‍රව"),
                        BiText("Gas", "වායු")
                    )

                    rowLabels.forEachIndexed { r, label ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = label.get(lang),
                                style = MaterialTheme.typography.labelLarge,
                                modifier = Modifier.weight(1.1f)
                            )
                            for (c in 0..2) {
                                val valYes = cellValues[r to c] ?: true
                                val isCellRight = tableChecked && valYes == expected[r][c]
                                val isCellWrong = tableChecked && valYes != expected[r][c]
                                Surface(
                                    modifier = Modifier
                                        .weight(1f)
                                        .clip(RoundedCornerShape(10.dp))
                                        .clickable(enabled = !tableCorrect) {
                                            cellValues[r to c] = !valYes
                                            tableChecked = false
                                        }
                                        .testTag("table_cell_${r}_$c"),
                                    shape = RoundedCornerShape(10.dp),
                                    color = when {
                                        isCellRight -> SuccessGreenLight
                                        isCellWrong -> RetryCoralLight
                                        valYes -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f)
                                        else -> MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f)
                                    },
                                    border = BorderStroke(
                                        1.dp,
                                        when {
                                            isCellRight -> SuccessGreen
                                            isCellWrong -> RetryCoral
                                            else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)
                                        }
                                    )
                                ) {
                                    Box(
                                        modifier = Modifier.padding(vertical = 10.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = if (valYes) BiText("Yes", "ඇත").get(lang) else BiText("No", "නැත").get(lang),
                                            style = MaterialTheme.typography.labelMedium,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    if (!tableCorrect) {
                        Button(
                            onClick = {
                                tableChecked = true
                                val allOk = (0..2).all { r -> (0..2).all { c -> cellValues[r to c] == expected[r][c] } }
                                if (allOk) {
                                    tableCorrect = true
                                    onAnswerResult(tableWrongTries == 0)
                                } else {
                                    tableWrongTries += 1
                                    onWrongAttempt()
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("check_table_button")
                        ) {
                            Text(BiText("Check Properties Table", "වගුව පරීක්ෂා කරන්න").get(lang))
                        }
                    } else {
                        Surface(shape = RoundedCornerShape(12.dp), color = SuccessGreenLight) {
                            Row(modifier = Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = SuccessGreen)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    BiText("Perfect table! All 3 states have mass, Liquids keep volume only, Gases keep neither volume nor shape!", "නියමයි! අවස්ථා 3 ටම ස්කන්ධය ඇත; ද්‍රවවලට පරිමාව පමණක් ඇත; වායුවලට පරිමාව හා හැඩය නැත!").get(lang),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFF1B5E20)
                                )
                            }
                        }
                    }
                }
            }
        }

        // Story Card
        item {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF8E1))
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = "${storyEpisode.emoji} ${storyEpisode.title.get(lang)}",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color(0xFFE65100)
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = storyEpisode.story.get(lang),
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF4E342E)
                    )
                }
            }
        }

        // Story + Fun Facts Quiz
        item {
            if (!done) {
                QuizQuestionCard(
                    question = storyEpisode.questions[qIdx],
                    lang = lang,
                    questionNumberLabel = BiText("Story & Fact ${qIdx + 1}/${storyEpisode.questions.size}", "කතාව හා කරුණු ${qIdx + 1}/${storyEpisode.questions.size}").get(lang),
                    onResult = { first ->
                        if (first) firstTryWins += 1
                        onAnswerResult(first)
                    },
                    onNext = {
                        if (qIdx + 1 < storyEpisode.questions.size) {
                            qIdx += 1
                        } else {
                            done = true
                            val total = storyEpisode.questions.size + 1
                            val totalWins = firstTryWins + (if (tableWrongTries == 0 && tableCorrect) 1 else 0)
                            onComplete((totalWins * 100) / total)
                        }
                    },
                    nextButtonLabel = if (qIdx + 1 < storyEpisode.questions.size) BiText("Next →", "ඊළඟ →").get(lang) else BiText("Finish Module 2 🌟", "2 වන මොඩියුලය අවසන් 🌟").get(lang)
                )
            } else {
                val total = storyEpisode.questions.size + 1
                val totalWins = firstTryWins + (if (tableWrongTries == 0 && tableCorrect) 1 else 0)
                ModuleStarSummaryCard(
                    title = BiText("Stories & Facts Mastered!", "කතන්දර හා විද්‍යා කරුණු සම්පූර්ණයි!"),
                    accuracyPercent = (totalWins * 100) / total,
                    lang = lang,
                    onContinue = {
                        qIdx = 0
                        firstTryWins = 0
                        done = false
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
