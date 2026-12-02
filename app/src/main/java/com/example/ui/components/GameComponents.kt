package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeOff
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.RestartAlt
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.StarBorder
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.AppLanguage
import com.example.model.BiText
import com.example.model.QuizQuestion
import com.example.model.StudentProgress
import com.example.ui.theme.GoldStar
import com.example.ui.theme.RetryCoral
import com.example.ui.theme.RetryCoralLight
import com.example.ui.theme.StreakFlame
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenLight
import com.example.viewmodel.XpPopup

@Composable
fun TopStatsBar(
    progress: StudentProgress,
    onEditName: (String) -> Unit,
    onToggleLanguage: () -> Unit,
    onToggleSound: () -> Unit,
    onResetProgress: () -> Unit,
    modifier: Modifier = Modifier
) {
    val lang = progress.language
    var showNameDialog by remember { mutableStateOf(false) }
    var showResetDialog by remember { mutableStateOf(false) }
    val animatedXp by animateIntAsState(targetValue = progress.totalXp, label = "xpAnim")

    Surface(
        modifier = modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 3.dp,
        shadowElevation = 2.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Editable Student Name Chip
                Surface(
                    shape = RoundedCornerShape(50),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f),
                    modifier = Modifier
                        .weight(1f, fill = false)
                        .clip(RoundedCornerShape(50))
                        .clickable { showNameDialog = true }
                        .testTag("edit_name_button")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = "🧑‍🔬", fontSize = 16.sp)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = progress.studentName,
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(
                            imageVector = Icons.Rounded.Edit,
                            contentDescription = "Edit student name",
                            modifier = Modifier.size(14.dp),
                            tint = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }

                Spacer(modifier = Modifier.width(6.dp))

                // Language switcher EN / සිං
                Surface(
                    shape = RoundedCornerShape(50),
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.4f)),
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .clickable { onToggleLanguage() }
                        .minimumInteractiveComponentSize()
                        .testTag("language_toggle_button")
                ) {
                    Text(
                        text = if (lang == AppLanguage.EN) "EN ⇄ සිං" else "සිං ⇄ EN",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                }

                // Sound toggle & Reset buttons
                IconButton(
                    onClick = onToggleSound,
                    modifier = Modifier.testTag("sound_toggle_button")
                ) {
                    Icon(
                        imageVector = if (progress.soundEnabled) Icons.AutoMirrored.Rounded.VolumeUp else Icons.AutoMirrored.Rounded.VolumeOff,
                        contentDescription = if (progress.soundEnabled) "Mute sound" else "Enable sound",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }

                IconButton(
                    onClick = { showResetDialog = true },
                    modifier = Modifier.testTag("reset_progress_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.RestartAlt,
                        contentDescription = "Reset progress",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Stats Strip: XP + Streak + Stars
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                StatPill(
                    icon = "⭐",
                    label = BiText("$animatedXp XP", "XP $animatedXp").get(lang),
                    bgColor = Color(0xFFFFF8E1),
                    textColor = Color(0xFFBF360C),
                    modifier = Modifier.weight(1f)
                )
                StatPill(
                    icon = "🔥",
                    label = BiText("Streak: ${progress.streak}", "අඛණ්ඩ: ${progress.streak}").get(lang),
                    bgColor = Color(0xFFFBE9E7),
                    textColor = StreakFlame,
                    modifier = Modifier.weight(1f)
                )
                val totalStars = progress.module1Stars + progress.module2Stars + progress.module3Stars
                StatPill(
                    icon = "🏅",
                    label = BiText("$totalStars/9 Stars", "තරු $totalStars/9").get(lang),
                    bgColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                    textColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }

    if (showNameDialog) {
        var nameInput by remember { mutableStateOf(progress.studentName) }
        AlertDialog(
            onDismissRequest = { showNameDialog = false },
            title = {
                Text(
                    BiText("Your Scientist Name", "ඔබේ විද්‍යාඥ නාමය").get(lang),
                    style = MaterialTheme.typography.titleLarge
                )
            },
            text = {
                OutlinedTextField(
                    value = nameInput,
                    onValueChange = { if (it.length <= 24) nameInput = it },
                    singleLine = true,
                    label = { Text(BiText("Enter your name", "ඔබේ නම ඇතුළත් කරන්න").get(lang)) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("student_name_input")
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        onEditName(nameInput)
                        showNameDialog = false
                    },
                    modifier = Modifier.testTag("save_name_button")
                ) {
                    Text(BiText("Save", "සුරකින්න").get(lang))
                }
            },
            dismissButton = {
                TextButton(onClick = { showNameDialog = false }) {
                    Text(BiText("Cancel", "අවලංගු කරන්න").get(lang))
                }
            }
        )
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text(BiText("Reset Progress?", "ප්‍රගතිය යළි සකසන්නද?").get(lang)) },
            text = {
                Text(
                    BiText(
                        "This will clear your XP, streak, stars, and badges so you can play fresh.",
                        "මෙය ඔබගේ XP, තරු සහ පදක්කම් මකා දමා නැවත මුල සිට ආරම්භ කරයි."
                    ).get(lang)
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        onResetProgress()
                        showResetDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = RetryCoral),
                    modifier = Modifier.testTag("confirm_reset_button")
                ) {
                    Text(BiText("Reset", "යළි සකසන්න").get(lang))
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text(BiText("Keep Playing", "දිගටම යන්න").get(lang))
                }
            }
        )
    }
}

@Composable
private fun StatPill(
    icon: String,
    label: String,
    bgColor: Color,
    textColor: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = bgColor
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = icon, fontSize = 13.sp)
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = textColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun FloatingXpOverlay(
    popup: XpPopup?,
    lang: AppLanguage,
    modifier: Modifier = Modifier
) {
    AnimatedVisibility(
        visible = popup != null,
        enter = fadeIn() + slideInVertically(
            initialOffsetY = { 40 },
            animationSpec = spring(stiffness = Spring.StiffnessMediumLow)
        ),
        exit = fadeOut() + slideOutVertically(targetOffsetY = { -50 }),
        modifier = modifier
    ) {
        popup?.let {
            Surface(
                shape = RoundedCornerShape(50),
                shadowElevation = 8.dp,
                color = Color.Transparent
            ) {
                Box(
                    modifier = Modifier
                        .background(
                            Brush.horizontalGradient(
                                listOf(Color(0xFF00897B), Color(0xFFFF8F00))
                            )
                        )
                        .padding(horizontal = 18.dp, vertical = 10.dp)
                ) {
                    val text = if (it.isFirstTry) {
                        if (it.streakCount >= 3) {
                            BiText("+${it.amount} XP! 🔥 Streak x${it.streakCount}", "+${it.amount} XP! 🔥 අඛණ්ඩ x${it.streakCount}").get(lang)
                        } else {
                            BiText("+${it.amount} XP! Great!", "+${it.amount} XP! නියමයි!").get(lang)
                        }
                    } else {
                        BiText("+${it.amount} XP (Retry)", "+${it.amount} XP (නැවත උත්සාහය)").get(lang)
                    }
                    Text(
                        text = text,
                        color = Color.White,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }
        }
    }
}

@Composable
fun QuizQuestionCard(
    question: QuizQuestion,
    lang: AppLanguage,
    questionNumberLabel: String,
    onResult: (isFirstTryCorrect: Boolean) -> Unit,
    onNext: () -> Unit,
    nextButtonLabel: String,
    modifier: Modifier = Modifier
) {
    var selectedIdx by remember(question.id) { mutableIntStateOf(-1) }
    var wrongAttempts by remember(question.id) { mutableIntStateOf(0) }
    var solved by remember(question.id) { mutableStateOf(false) }
    var showHint by remember(question.id) { mutableStateOf(false) }

    Card(
        modifier = modifier.fillMaxWidth(),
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
                Surface(
                    shape = RoundedCornerShape(50),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Text(
                        text = "${question.emoji} $questionNumberLabel",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                    )
                }

                if (!solved) {
                    TextButton(
                        onClick = { showHint = !showHint },
                        modifier = Modifier.testTag("hint_button_${question.id}")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Lightbulb,
                            contentDescription = "Show hint",
                            tint = GoldStar,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(BiText("Hint", "ඉඟිය").get(lang))
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = question.prompt.get(lang),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            AnimatedVisibility(visible = showHint && !solved) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 10.dp),
                    shape = RoundedCornerShape(14.dp),
                    color = Color(0xFFFFF8E1),
                    border = BorderStroke(1.dp, GoldStar.copy(alpha = 0.5f))
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("💡", fontSize = 18.sp)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = question.hint.get(lang),
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color(0xFF5D4037)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            question.options.forEachIndexed { index, option ->
                val isSelected = selectedIdx == index
                val isCorrectChoice = index == question.correctIndex
                val bgColor = when {
                    solved && isCorrectChoice -> SuccessGreenLight
                    isSelected && !isCorrectChoice -> RetryCoralLight
                    else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                }
                val borderColor = when {
                    solved && isCorrectChoice -> SuccessGreen
                    isSelected && !isCorrectChoice -> RetryCoral
                    else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                }
                val textColor = when {
                    solved && isCorrectChoice -> SuccessGreen
                    isSelected && !isCorrectChoice -> RetryCoral
                    else -> MaterialTheme.colorScheme.onSurface
                }

                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 5.dp)
                        .minimumInteractiveComponentSize()
                        .clip(RoundedCornerShape(16.dp))
                        .clickable(enabled = !solved) {
                            selectedIdx = index
                            if (index == question.correctIndex) {
                                solved = true
                                onResult(wrongAttempts == 0)
                            } else {
                                wrongAttempts += 1
                            }
                        }
                        .testTag("option_${question.id}_$index"),
                    shape = RoundedCornerShape(16.dp),
                    color = bgColor,
                    border = BorderStroke(1.5.dp, borderColor)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${('A' + index)}.",
                            style = MaterialTheme.typography.labelLarge,
                            color = textColor
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = option.get(lang),
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = if (solved && isCorrectChoice) FontWeight.Bold else FontWeight.Medium,
                            color = textColor,
                            modifier = Modifier.weight(1f)
                        )
                        if (solved && isCorrectChoice) {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = "Correct",
                                tint = SuccessGreen
                            )
                        }
                    }
                }
            }

            if (!solved && wrongAttempts > 0) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = BiText(
                        "Not quite! Try another option — you can use the Hint button too!",
                        "ටිකක් සිතා බලන්න! වෙනත් පිළිතුරක් තෝරන්න — අවශ්‍ය නම් ඉඟිය බලන්න!"
                    ).get(lang),
                    style = MaterialTheme.typography.bodySmall,
                    color = RetryCoral,
                    fontWeight = FontWeight.SemiBold
                )
            }

            AnimatedVisibility(visible = solved) {
                Column(modifier = Modifier.padding(top = 12.dp)) {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        color = SuccessGreenLight,
                        border = BorderStroke(1.dp, SuccessGreen.copy(alpha = 0.4f))
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(
                                text = BiText("Why is this right?", "මෙය නිවැරදි වන්නේ ඇයි?").get(lang),
                                style = MaterialTheme.typography.labelLarge,
                                color = SuccessGreen
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = question.explanation.get(lang),
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF1B5E20)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(
                        onClick = onNext,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("next_question_button"),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text(
                            text = nextButtonLabel,
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ModuleStarSummaryCard(
    title: BiText,
    accuracyPercent: Int,
    lang: AppLanguage,
    onContinue: () -> Unit,
    onReplay: () -> Unit,
    modifier: Modifier = Modifier
) {
    val stars = when {
        accuracyPercent >= 85 -> 3
        accuracyPercent >= 50 -> 2
        else -> 1
    }

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(22.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "🎉", fontSize = 42.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = title.get(lang),
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(10.dp))

            // Self-Assessment Stars inspired by Tute 01
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                for (i in 1..3) {
                    Icon(
                        imageVector = if (i <= stars) Icons.Rounded.Star else Icons.Rounded.StarBorder,
                        contentDescription = "$i star",
                        tint = GoldStar,
                        modifier = Modifier.size(44.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = when (stars) {
                    3 -> BiText("★★★ Excellent! All / nearly all correct!", "★★★ විශිෂ්ටයි! සියල්ලම නිවැරදියි!").get(lang)
                    2 -> BiText("★★☆ Good Job! Half or more correct!", "★★☆ හොඳයි! අඩක් හෝ ඊට වැඩි සංඛ්‍යාවක් නිවැරදියි!").get(lang)
                    else -> BiText("★☆☆ Nice Try! Keep exploring!", "★☆☆ හොඳ උත්සාහයක්! තව පුහුණු වෙමු!").get(lang)
                },
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = BiText("First-try accuracy: $accuracyPercent%", "පළමු උත්සාහයේ නිරවද්‍යතාව: $accuracyPercent%").get(lang),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(18.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = onReplay,
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                ) {
                    Text(BiText("Play Again", "නැවත කරන්න").get(lang))
                }
                Button(
                    onClick = onContinue,
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("summary_done_button")
                ) {
                    Text(BiText("Done", "අවසන්").get(lang))
                }
            }
        }
    }
}
