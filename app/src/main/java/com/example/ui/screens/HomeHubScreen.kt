package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.StarBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.AppLanguage
import com.example.model.BiText
import com.example.model.StudentProgress
import com.example.ui.theme.GoldStar
import com.example.ui.theme.LiquidCyan
import com.example.ui.theme.SolidIndigo
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SunnyAmberSecondary

@Composable
fun HomeHubScreen(
    progress: StudentProgress,
    onOpenModule: (Int) -> Unit,
    onOpenQuickChallenge: () -> Unit,
    modifier: Modifier = Modifier
) {
    val lang = progress.language
    val m1Done = progress.completedActivities.count { it.startsWith("m1_") }.coerceAtMost(3)
    val m2Done = progress.completedActivities.count { it.startsWith("m2_") }.coerceAtMost(3)
    val m3Done = progress.completedActivities.count { it.startsWith("m3_") }.coerceAtMost(2)

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Welcome Hero Banner
        item {
            Card(
                shape = RoundedCornerShape(26.dp),
                colors = CardDefaults.cardColors(containerColor = Color.Transparent),
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.linearGradient(
                                colors = listOf(Color(0xFF00796B), Color(0xFF0097A7), Color(0xFF1E88E5))
                            )
                        )
                        .padding(20.dp)
                ) {
                    Column {
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = Color.White.copy(alpha = 0.2f)
                        ) {
                            Text(
                                text = BiText("GRADE 6 SCIENCE • THINGS AROUND US", "6 ශ්‍රේණිය විද්‍යාව • අප අවට ඇති දෑ").get(lang),
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = BiText(
                                "Hello, ${progress.studentName}! Ready to explore?",
                                "ආයුබෝවන් ${progress.studentName}! විද්‍යාව ගවේෂණය කරමුද?"
                            ).get(lang),
                            style = MaterialTheme.typography.headlineSmall,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = BiText(
                                "Play interactive labs from Tutes 1, 2 & 3, collect stars, and unlock all 8 Science Badges!",
                                "නිබන්ධන 1, 2 සහ 3 හි ක්‍රියාකාරකම් සෙල්ලම් කරමින් තරු හා විද්‍යා පදක්කම් 8 ම දිනාගන්න!"
                            ).get(lang),
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White.copy(alpha = 0.92f)
                        )
                    }
                }
            }
        }

        // Quick Challenge Banner Card
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(22.dp))
                    .clickable { onOpenQuickChallenge() }
                    .testTag("quick_challenge_banner"),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0)),
                border = BorderStroke(1.5.dp, SunnyAmberSecondary.copy(alpha = 0.4f))
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = CircleShape,
                        color = SunnyAmberSecondary,
                        modifier = Modifier.size(48.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Rounded.Bolt,
                                contentDescription = "Quick Challenge",
                                tint = Color.White,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(14.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = BiText("Quick Challenge • Mix Quiz", "ඉක්මන් අභියෝගය • මිශ්‍ර ප්‍රශ්න").get(lang),
                            style = MaterialTheme.typography.titleMedium,
                            color = Color(0xFFE65100)
                        )
                        Text(
                            text = BiText("10 mixed questions across all 3 Tutes!", "නිබන්ධන 3 න්ම මිශ්‍ර ප්‍රශ්න 10 ක්!").get(lang),
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFF6D4C41)
                        )
                    }
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = "Start Quick Challenge",
                        tint = Color(0xFFE65100)
                    )
                }
            }
        }

        // 3 Tute Modules
        item {
            ModuleHubCard(
                moduleNumber = 1,
                emoji = "🧪",
                accentColor = SolidIndigo,
                title = BiText("Module 1 (Tute 01): Physical States of Matter", "මොඩියුලය 01 (නිබන්ධනය 01): පදාර්ථයේ භෞතික අවස්ථා").get(lang),
                subtitle = BiText(
                    "Observation Walks (Forest, Bakery, Zoo, Candle, Kitchen), Matter vs Energy & Six Bottles A–F",
                    "පරිසර චාරිකා, පදාර්ථ හා ශක්ති වර්ග කිරීම සහ බෝතල් 6 (A–F) ප්‍රායෝගික ක්‍රියාකාරකම"
                ).get(lang),
                completedLabs = m1Done,
                totalLabs = 3,
                stars = progress.module1Stars,
                lang = lang,
                onClick = { onOpenModule(1) }
            )
        }

        item {
            ModuleHubCard(
                moduleNumber = 2,
                emoji = "⚖️",
                accentColor = LiquidCyan,
                title = BiText("Module 2 (Tute 02): Solids, Liquids & Gases", "මොඩියුලය 02 (නිබන්ධනය 02): ඝන, ද්‍රව හා වායු ලක්ෂණ").get(lang),
                subtitle = BiText(
                    "Mass & Balance Simulator, Space & Volume Lab, Properties Table, Fox & Dog Story + Fun Facts",
                    "ස්කන්ධ හා තරාදි පරීක්ෂණ, පරිමා ගවේෂණය, ලක්ෂණ වගුව, නරි හාමි කතාව හා විශේෂ කරුණු"
                ).get(lang),
                completedLabs = m2Done,
                totalLabs = 3,
                stars = progress.module2Stars,
                lang = lang,
                onClick = { onOpenModule(2) }
            )
        }

        item {
            ModuleHubCard(
                moduleNumber = 3,
                emoji = "💎",
                accentColor = Color(0xFF8E24AA),
                title = BiText("Module 3 (Tute 03): Properties of Solids", "මොඩියුලය 03 (නිබන්ධනය 03): ඝන පදාර්ථවල සුවිශේෂ ගුණ").get(lang),
                subtitle = BiText(
                    "Puppies, Dark Cave & Carrom Stories + Elasticity, Brittleness, Lustre & Texture Sorter",
                    "බලු පැටවුන්, ගුහාව හා කැරම් කතන්දර + ප්‍රත්‍යාස්ථතාව, භංගුරතාව, දිස්නය හා වයනය"
                ).get(lang),
                completedLabs = m3Done,
                totalLabs = 2,
                stars = progress.module3Stars,
                lang = lang,
                onClick = { onOpenModule(3) }
            )
        }

        item { Spacer(modifier = Modifier.height(12.dp)) }
    }
}

@Composable
private fun ModuleHubCard(
    moduleNumber: Int,
    emoji: String,
    accentColor: Color,
    title: String,
    subtitle: String,
    completedLabs: Int,
    totalLabs: Int,
    stars: Int,
    lang: AppLanguage,
    onClick: () -> Unit
) {
    val progressFraction = completedLabs.toFloat() / totalLabs.toFloat()

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .clickable { onClick() }
            .testTag("module_card_$moduleNumber"),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        border = BorderStroke(1.dp, accentColor.copy(alpha = 0.2f))
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = accentColor.copy(alpha = 0.14f),
                    modifier = Modifier.size(54.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(text = emoji, fontSize = 28.sp)
                    }
                }
                Spacer(modifier = Modifier.width(14.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        color = accentColor
                    )
                    Spacer(modifier = Modifier.height(3.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        for (i in 1..3) {
                            Icon(
                                imageVector = if (i <= stars) Icons.Rounded.Star else Icons.Rounded.StarBorder,
                                contentDescription = null,
                                tint = GoldStar,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = BiText("$completedLabs/$totalLabs labs", "ක්‍රියාකාරකම් $completedLabs/$totalLabs").get(lang),
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        if (completedLabs == totalLabs) {
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = "Completed",
                                tint = SuccessGreen,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(12.dp))
            LinearProgressIndicator(
                progress = { progressFraction },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(50)),
                color = accentColor,
                trackColor = accentColor.copy(alpha = 0.15f)
            )

            Spacer(modifier = Modifier.height(12.dp))
            Button(
                onClick = onClick,
                colors = ButtonDefaults.buttonColors(containerColor = accentColor),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("open_module_${moduleNumber}_button")
            ) {
                Text(
                    text = if (completedLabs == 0) {
                        BiText("Start Module $moduleNumber", "$moduleNumber වන මොඩියුලය අරඹන්න").get(lang)
                    } else {
                        BiText("Continue Module $moduleNumber", "$moduleNumber වන මොඩියුලයට යන්න").get(lang)
                    },
                    style = MaterialTheme.typography.labelLarge
                )
                Spacer(modifier = Modifier.width(6.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}
