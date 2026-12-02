package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.CurriculumExtras
import com.example.model.BiText
import com.example.model.RevisionCard
import com.example.model.StudentProgress
import com.example.ui.theme.GoldStar
import com.example.ui.theme.LiquidCyan
import com.example.ui.theme.SolidIndigo
import com.example.ui.theme.SuccessGreen

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun RevisionScreen(
    progress: StudentProgress,
    modifier: Modifier = Modifier
) {
    val lang = progress.language

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text(
                text = BiText("📚 Summary & Revision Cards", "📚 සාරාංශය සහ පුනරීක්ෂණ කාඩ්පත්").get(lang),
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = BiText(
                    "Tap any card to flip open key definitions, units, and exam notes from all 3 Tutes.",
                    "නිබන්ධන 3 හිම වැදගත් සාරාංශ, ඒකක සහ විභාග කරුණු බැලීමට කාඩ්පතක් තට්ටු කරන්න."
                ).get(lang),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        items(CurriculumExtras.revisionCards, key = { it.id }) { card ->
            ExpandableRevisionCard(card = card, lang = lang)
        }

        item {
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = BiText(
                    "🏅 Science Badges (${progress.earnedBadges.size}/${CurriculumExtras.allBadges.size})",
                    "🏅 විද්‍යා පදක්කම් (${progress.earnedBadges.size}/${CurriculumExtras.allBadges.size})"
                ).get(lang),
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.primary
            )
        }

        item {
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                maxItemsInEachRow = 2
            ) {
                CurriculumExtras.allBadges.forEach { badge ->
                    val unlocked = progress.earnedBadges.contains(badge.id)
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .alpha(if (unlocked) 1f else 0.52f),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (unlocked) Color(0xFFFFF8E1) else MaterialTheme.colorScheme.surfaceVariant
                        ),
                        border = BorderStroke(
                            1.5.dp,
                            if (unlocked) GoldStar else MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(text = if (unlocked) badge.emoji else "🔒", fontSize = 28.sp)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = badge.title.get(lang),
                                style = MaterialTheme.typography.titleSmall,
                                color = if (unlocked) Color(0xFFE65100) else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = badge.description.get(lang),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(12.dp)) }
    }
}

@Composable
private fun ExpandableRevisionCard(
    card: RevisionCard,
    lang: com.example.model.AppLanguage
) {
    var expanded by remember { mutableStateOf(card.id == "rev_matter_energy") }
    val accent = when (card.moduleId) {
        1 -> SolidIndigo
        2 -> LiquidCyan
        else -> Color(0xFF8E24AA)
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .clickable { expanded = !expanded }
            .testTag("revision_card_${card.id}"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.25f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = accent.copy(alpha = 0.14f),
                    modifier = Modifier.size(46.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(text = card.emoji, fontSize = 24.sp)
                    }
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = BiText("Tute 0${card.moduleId}", "නිබන්ධනය 0${card.moduleId}").get(lang),
                        style = MaterialTheme.typography.labelSmall,
                        color = accent,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = card.title.get(lang),
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                Icon(
                    imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                    contentDescription = "Toggle details",
                    tint = accent
                )
            }

            AnimatedVisibility(visible = expanded) {
                Column(modifier = Modifier.padding(top = 12.dp)) {
                    Text(
                        text = card.summary.get(lang),
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    card.keyPoints.forEach { pt ->
                        Row(modifier = Modifier.padding(vertical = 3.dp)) {
                            Text("• ", color = accent, fontWeight = FontWeight.Bold)
                            Text(
                                text = pt.get(lang),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = SuccessGreen.copy(alpha = 0.1f)
                    ) {
                        Text(
                            text = card.exampleLine.get(lang),
                            style = MaterialTheme.typography.labelMedium,
                            color = SuccessGreen,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }
            }
        }
    }
}
