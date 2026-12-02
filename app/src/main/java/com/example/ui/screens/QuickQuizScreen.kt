package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.CurriculumExtras
import com.example.model.AppLanguage
import com.example.model.BiText
import com.example.ui.components.ModuleStarSummaryCard
import com.example.ui.components.QuizQuestionCard

@Composable
fun QuickQuizScreen(
    lang: AppLanguage,
    onAnswerResult: (isFirstTryCorrect: Boolean) -> Unit,
    onWrongAttempt: () -> Unit,
    onQuizCompleted: (accuracyPercent: Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var quizSeed by remember { mutableIntStateOf(0) }
    val questions = remember(quizSeed) { CurriculumExtras.buildQuickChallengeQuestions() }
    var currentIndex by remember(quizSeed) { mutableIntStateOf(0) }
    var firstTryCount by remember(quizSeed) { mutableIntStateOf(0) }
    var finished by remember(quizSeed) { mutableStateOf(false) }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = BiText("⚡ Quick Challenge Mix Quiz", "⚡ ඉක්මන් මිශ්‍ර අභියෝගය").get(lang),
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                        Text(
                            text = "${(currentIndex + if (finished) 0 else 1).coerceAtMost(questions.size)} / ${questions.size}",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    LinearProgressIndicator(
                        progress = { if (finished) 1f else currentIndex.toFloat() / questions.size.toFloat() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(50))
                    )
                }
            }
        }

        item {
            if (!finished) {
                val question = questions[currentIndex]
                QuizQuestionCard(
                    question = question,
                    lang = lang,
                    questionNumberLabel = BiText("Q${currentIndex + 1} • Tute 0${question.moduleId}", "ප්‍රශ්නය ${currentIndex + 1} • නිබන්ධනය 0${question.moduleId}").get(lang),
                    onResult = { firstTry ->
                        if (firstTry) firstTryCount += 1
                        onAnswerResult(firstTry)
                    },
                    onNext = {
                        if (currentIndex + 1 < questions.size) {
                            currentIndex += 1
                        } else {
                            finished = true
                            val pct = (firstTryCount * 100) / questions.size
                            onQuizCompleted(pct)
                        }
                    },
                    nextButtonLabel = if (currentIndex + 1 < questions.size) {
                        BiText("Next Question →", "ඊළඟ ප්‍රශ්නය →").get(lang)
                    } else {
                        BiText("Finish Challenge 🎉", "අභියෝගය අවසන් කරන්න 🎉").get(lang)
                    }
                )
            } else {
                val pct = (firstTryCount * 100) / questions.size
                ModuleStarSummaryCard(
                    title = BiText("Mix Quiz Complete!", "මිශ්‍ර අභියෝගය සම්පූර්ණයි!"),
                    accuracyPercent = pct,
                    lang = lang,
                    onContinue = {
                        quizSeed += 1
                    },
                    onReplay = {
                        quizSeed += 1
                    }
                )
            }
        }

        if (!finished) {
            item {
                Button(
                    onClick = { quizSeed += 1 },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("shuffle_quiz_button"),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text(BiText("🔀 Shuffle New 10 Questions", "🔀 නව ප්‍රශ්න 10 ක් ලබාගන්න").get(lang))
                }
            }
        }
    }
}
