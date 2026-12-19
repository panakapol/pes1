package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.outlined.GroupAdd
import androidx.compose.material.icons.outlined.MonitorHeart
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material.icons.outlined.Watch
import androidx.compose.material.icons.outlined.WorkspacePremium
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.ui.components.JaolorCard
import com.example.ui.components.JaolorIconBox
import com.example.ui.components.SubScreenHeader
import com.example.ui.theme.LocalJaolorColors

@Composable
fun PremiumSuccessScreen(
    emergencyContactCount: Int,
    onConnectSmartwatch: () -> Unit,
    onTryHeartRateAlert: () -> Unit,
    onAddEmergencyContactNow: () -> Unit,
    onGoHome: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)
    val colors = LocalJaolorColors.current

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(colors.creamBackground),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 600.dp)
                .windowInsetsPadding(WindowInsets.statusBars),
            contentPadding = PaddingValues(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item(key = "header") {
                SubScreenHeader(
                    title = "สมัคร Premium สำเร็จ",
                    onBack = onBack
                )
            }

            item(key = "hero_success") {
                Surface(
                    shape = RoundedCornerShape(28.dp),
                    color = Color.Transparent,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .testTag("premium_success_hero")
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(colors.primaryOrange, colors.deepOrange)
                                )
                            )
                            .padding(horizontal = 22.dp, vertical = 26.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(76.dp)
                                .clip(CircleShape)
                                .background(Color.White),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = "สมัครสำเร็จ",
                                tint = colors.successGreen,
                                modifier = Modifier.size(48.dp)
                            )
                        }

                        Surface(
                            shape = CircleShape,
                            color = Color.White.copy(alpha = 0.2f)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.WorkspacePremium,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = "เจ้าหลอกข่อย Premium · ฿59/เดือน",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = Color.White
                                )
                            }
                        }

                        Text(
                            text = "ยินดีต้อนรับสู่ Premium!",
                            style = MaterialTheme.typography.headlineMedium,
                            color = Color.White,
                            textAlign = TextAlign.Center
                        )

                        Text(
                            text = "ปลดล็อกฟีเจอร์ทั้งหมดเรียบร้อยแล้ว เริ่มตั้งค่าเพื่อเฝ้าชีพจรและดูแลคุณตลอดสายได้เลยเด้อ",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White.copy(alpha = 0.92f),
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }

            item(key = "unlocked_section_title") {
                Text(
                    text = "ฟีเจอร์ที่ปลดล็อกแล้ว — เริ่มใช้งานได้ทันที",
                    style = MaterialTheme.typography.titleMedium,
                    color = colors.inkPrimary,
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
            }

            item(key = "unlocked_smartwatch") {
                UnlockedFeatureActionCard(
                    icon = Icons.Outlined.Watch,
                    title = "เชื่อม Smartwatch เฝ้าชีพจร",
                    subtitle = "อ่านชีพจรแบบเรียลไทม์และสั่นเตือนที่นาฬิกาเมื่อมีสายเสี่ยง",
                    actionLabel = "ตั้งค่าเลย",
                    onClick = onConnectSmartwatch,
                    testTag = "premium_success_smartwatch_btn"
                )
            }

            item(key = "unlocked_are_you_ok") {
                UnlockedFeatureActionCard(
                    icon = Icons.Outlined.MonitorHeart,
                    title = "เตือนถาม \"คุณโอเคไหม?\" ระหว่างสาย",
                    subtitle = "เมื่อชีพจรสูงผิดปกติ แอปจะช่วยเตือนพักสายตั้งสติ 10 วิทันที",
                    actionLabel = "ทดลองเลย",
                    onClick = onTryHeartRateAlert,
                    testTag = "premium_success_try_alert_btn"
                )
            }

            item(key = "unlocked_unlimited_contacts") {
                UnlockedFeatureActionCard(
                    icon = Icons.Outlined.GroupAdd,
                    title = "เพิ่มผู้ติดต่อฉุกเฉินได้ไม่จำกัด",
                    subtitle = "ตอนนี้มี $emergencyContactCount คน · เพิ่มคนในครอบครัวหรือเพื่อนสนิทเพิ่มได้เลย",
                    actionLabel = "เพิ่มเลย",
                    onClick = onAddEmergencyContactNow,
                    testTag = "premium_success_add_contact_btn"
                )
            }

            item(key = "assurance_note") {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = colors.successTint,
                    border = BorderStroke(1.dp, colors.successGreen.copy(alpha = 0.35f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.VerifiedUser,
                            contentDescription = null,
                            tint = colors.successGreen,
                            modifier = Modifier.size(22.dp)
                        )
                        Text(
                            text = "สถานะ Premium เปิดใช้งานแล้วทั่วทั้งแอป คุณสามารถจัดการแพ็กเกจได้ทุกเมื่อในหน้าบัญชี",
                            style = MaterialTheme.typography.bodySmall,
                            color = colors.inkPrimary
                        )
                    }
                }
            }

            item(key = "done_button") {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                ) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Button(
                        onClick = onGoHome,
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = colors.primaryOrange,
                            contentColor = Color.White
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp)
                            .testTag("premium_success_go_home_btn")
                    ) {
                        Text(
                            text = "กลับหน้าแรก",
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun UnlockedFeatureActionCard(
    icon: ImageVector,
    title: String,
    subtitle: String,
    actionLabel: String,
    onClick: () -> Unit,
    testTag: String
) {
    val colors = LocalJaolorColors.current
    JaolorCard(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .testTag(testTag),
        onClick = onClick
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            JaolorIconBox(
                icon = icon,
                contentDescription = title,
                boxSize = 48.dp,
                iconSize = 24.dp
            )
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = colors.inkPrimary
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.inkSecondary
                )
            }
            Surface(
                shape = CircleShape,
                color = colors.softPeach
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = actionLabel,
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        color = colors.deepOrange
                    )
                    Spacer(modifier = Modifier.width(2.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                        contentDescription = null,
                        tint = colors.deepOrange,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }
    }
}
