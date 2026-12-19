package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Air
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.local.UserPreferences
import com.example.ui.CallSimulationMode
import com.example.ui.WatchPreviewState
import com.example.ui.components.JaolorCard
import com.example.ui.components.JaolorSwitch
import com.example.ui.components.SubScreenHeader
import com.example.ui.theme.LocalJaolorColors
import kotlinx.coroutines.delay

@Composable
fun SmartwatchScreen(
    preferences: UserPreferences,
    watchPreviewState: WatchPreviewState,
    onSelectWatchPreview: (WatchPreviewState) -> Unit,
    onToggleConnected: () -> Unit,
    onToggleVibrate: (Boolean) -> Unit,
    onToggleUnknownOnly: (Boolean) -> Unit,
    onTogglePhoneSound: (Boolean) -> Unit,
    onLaunchCallSimulation: (CallSimulationMode) -> Unit,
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
                    title = stringResource(R.string.smartwatch_title),
                    onBack = onBack
                )
            }

            item(key = "watch_hero_card") {
                Surface(
                    shape = RoundedCornerShape(26.dp),
                    color = Color.Transparent,
                    shadowElevation = 4.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.horizontalGradient(
                                    colors = listOf(colors.primaryOrange, colors.deepOrange)
                                )
                            )
                            .padding(horizontal = 22.dp, vertical = 20.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(20.dp)
                    ) {
                        MiniWatchIllustration(
                            heartRate = if (preferences.isWatchConnected) preferences.currentHeartRate else 0,
                            connected = preferences.isWatchConnected
                        )

                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Surface(
                                onClick = onToggleConnected,
                                shape = CircleShape,
                                color = Color.White,
                                modifier = Modifier.testTag("smartwatch_connection_badge")
                            ) {
                                Text(
                                    text = stringResource(
                                        if (preferences.isWatchConnected) {
                                            R.string.smartwatch_connected_badge
                                        } else {
                                            R.string.smartwatch_disconnected_badge
                                        }
                                    ),
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                    color = if (preferences.isWatchConnected) colors.primaryOrange else colors.inkMuted,
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 5.dp)
                                )
                            }

                            Text(
                                text = preferences.watchName,
                                style = MaterialTheme.typography.headlineSmall,
                                color = Color.White
                            )
                            Text(
                                text = if (preferences.isWatchConnected) {
                                    "แบตเตอรี่ ${preferences.watchBatteryPercent}% · อ่านชีพจรทุก 5 วิ"
                                } else {
                                    "แตะปุ่มด้านบนเพื่อเชื่อมต่อนาฬิกา"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.9f)
                            )
                        }
                    }
                }
            }

            item(key = "watch_toggles") {
                JaolorCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 18.dp, vertical = 8.dp)
                    ) {
                        WatchToggleRow(
                            title = stringResource(R.string.smartwatch_vibrate_title),
                            description = stringResource(R.string.smartwatch_vibrate_desc),
                            checked = preferences.watchVibrateEnabled,
                            onCheckedChange = onToggleVibrate,
                            testTag = "switch_watch_vibrate"
                        )
                        HorizontalDivider(color = colors.warmOutline.copy(alpha = 0.5f))
                        WatchToggleRow(
                            title = stringResource(R.string.smartwatch_unknown_only_title),
                            description = stringResource(R.string.smartwatch_unknown_only_desc),
                            checked = preferences.watchUnknownOnlyEnabled,
                            onCheckedChange = onToggleUnknownOnly,
                            testTag = "switch_watch_unknown_only"
                        )
                        HorizontalDivider(color = colors.warmOutline.copy(alpha = 0.5f))
                        WatchToggleRow(
                            title = stringResource(R.string.smartwatch_phone_sound_title),
                            description = stringResource(R.string.smartwatch_phone_sound_desc),
                            checked = preferences.phoneAlertSoundEnabled,
                            onCheckedChange = onTogglePhoneSound,
                            testTag = "switch_phone_sound"
                        )
                    }
                }
            }

            item(key = "watch_face_simulator") {
                JaolorCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            Text(
                                text = "หน้าจอบน Smartwatch",
                                style = MaterialTheme.typography.titleMedium,
                                color = colors.inkPrimary
                            )
                            Text(
                                text = "ลองแตะสลับดูสถานะเตือนภัยทั้ง 4 แบบบนนาฬิกา",
                                style = MaterialTheme.typography.bodySmall,
                                color = colors.inkSecondary
                            )
                        }

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            WatchStateChip("1 เฝ้าอยู่", watchPreviewState == WatchPreviewState.WATCHING) {
                                onSelectWatchPreview(WatchPreviewState.WATCHING)
                            }
                            WatchStateChip("2 ชีพจรสูง", watchPreviewState == WatchPreviewState.HIGH_HEART_RATE) {
                                onSelectWatchPreview(WatchPreviewState.HIGH_HEART_RATE)
                            }
                            WatchStateChip("3 ลมหายใจ", watchPreviewState == WatchPreviewState.FAST_BREATHING) {
                                onSelectWatchPreview(WatchPreviewState.FAST_BREATHING)
                            }
                            WatchStateChip("4 SOS", watchPreviewState == WatchPreviewState.SOS_COUNTDOWN) {
                                onSelectWatchPreview(WatchPreviewState.SOS_COUNTDOWN)
                            }
                        }

                        InteractiveWatchFacePreview(
                            state = watchPreviewState,
                            onSelectState = onSelectWatchPreview
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Button(
                                onClick = { onLaunchCallSimulation(CallSimulationMode.ACTIVE_HEART_RATE) },
                                shape = CircleShape,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = colors.softPeach,
                                    contentColor = colors.deepOrange
                                ),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                            ) {
                                Text("ดูจอโทร (ชีพจร)", style = MaterialTheme.typography.labelMedium)
                            }
                            Button(
                                onClick = { onLaunchCallSimulation(CallSimulationMode.ACTIVE_BREATHING) },
                                shape = CircleShape,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = colors.softPeach,
                                    contentColor = colors.deepOrange
                                ),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                            ) {
                                Text("ดูจอโทร (ลมหายใจ)", style = MaterialTheme.typography.labelMedium)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MiniWatchIllustration(
    heartRate: Int,
    connected: Boolean
) {
    val colors = LocalJaolorColors.current
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .width(50.dp)
                .height(16.dp)
                .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
                .background(colors.creamBackground)
        )
        Box(
            modifier = Modifier
                .size(width = 88.dp, height = 98.dp)
                .clip(RoundedCornerShape(24.dp))
                .background(colors.watchFaceBg),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Favorite,
                    contentDescription = null,
                    tint = if (connected) colors.primaryOrange else colors.callMutedText,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = if (connected) heartRate.toString() else "--",
                    style = MaterialTheme.typography.headlineMedium,
                    color = Color.White
                )
            }
        }
        Box(
            modifier = Modifier
                .width(50.dp)
                .height(16.dp)
                .clip(RoundedCornerShape(bottomStart = 12.dp, bottomEnd = 12.dp))
                .background(colors.creamBackground)
        )
    }
}

@Composable
private fun WatchToggleRow(
    title: String,
    description: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    testTag: String
) {
    val colors = LocalJaolorColors.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onCheckedChange(!checked) }
            .padding(vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = colors.inkPrimary
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = colors.inkSecondary
            )
        }
        JaolorSwitch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            modifier = Modifier.testTag(testTag)
        )
    }
}

@Composable
private fun WatchStateChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    val colors = LocalJaolorColors.current
    Surface(
        onClick = onClick,
        shape = CircleShape,
        color = if (selected) colors.primaryOrange else colors.softPeach,
        modifier = Modifier.height(40.dp)
    ) {
        Box(
            modifier = Modifier.padding(horizontal = 14.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                color = if (selected) Color.White else colors.deepOrange
            )
        }
    }
}

@Composable
private fun InteractiveWatchFacePreview(
    state: WatchPreviewState,
    onSelectState: (WatchPreviewState) -> Unit
) {
    val colors = LocalJaolorColors.current
    var breathSecondsLeft by remember(state) { mutableIntStateOf(0) }
    var sosSecondsLeft by remember(state) { mutableIntStateOf(5) }
    var sosSent by remember(state) { mutableStateOf(false) }

    LaunchedEffect(state, breathSecondsLeft) {
        if (state == WatchPreviewState.FAST_BREATHING && breathSecondsLeft > 0) {
            delay(1000L)
            breathSecondsLeft -= 1
            if (breathSecondsLeft == 0) {
                onSelectState(WatchPreviewState.WATCHING)
            }
        }
    }

    LaunchedEffect(state) {
        if (state == WatchPreviewState.SOS_COUNTDOWN) {
            sosSecondsLeft = 5
            sosSent = false
            while (sosSecondsLeft > 0) {
                delay(1000L)
                sosSecondsLeft -= 1
            }
            sosSent = true
        }
    }

    Surface(
        modifier = Modifier
            .size(width = 230.dp, height = 266.dp)
            .testTag("watch_face_preview"),
        shape = RoundedCornerShape(48.dp),
        color = colors.watchFaceBg,
        border = BorderStroke(5.dp, Color(0xFF3E2D22)),
        shadowElevation = 6.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 18.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            when (state) {
                WatchPreviewState.WATCHING -> {
                    Icon(
                        imageVector = Icons.Outlined.VerifiedUser,
                        contentDescription = null,
                        tint = colors.successGreen,
                        modifier = Modifier.size(34.dp)
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "เฝ้าอยู่",
                        style = MaterialTheme.typography.titleMedium,
                        color = colors.successGreen
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "78",
                        style = MaterialTheme.typography.displayLarge.copy(fontSize = 52.sp),
                        color = Color.White
                    )
                    Text(
                        text = "BPM · ปลอดภัยดี",
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.callMutedText
                    )
                }

                WatchPreviewState.HIGH_HEART_RATE -> {
                    Icon(
                        imageVector = Icons.Outlined.FavoriteBorder,
                        contentDescription = null,
                        tint = colors.primaryOrange,
                        modifier = Modifier.size(26.dp)
                    )
                    Text(
                        text = "118",
                        style = MaterialTheme.typography.displayLarge.copy(fontSize = 44.sp),
                        color = colors.primaryOrange
                    )
                    Text(
                        text = "BPM สูงกว่าปกติ",
                        style = MaterialTheme.typography.labelSmall,
                        color = colors.callMutedText
                    )
                    Text(
                        text = "คุณโอเคไหม?",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White,
                        modifier = Modifier.padding(vertical = 4.dp)
                    )
                    Button(
                        onClick = { onSelectState(WatchPreviewState.WATCHING) },
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(containerColor = colors.successGreen),
                        contentPadding = PaddingValues(vertical = 6.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(40.dp)
                    ) {
                        Text("ฉันโอเค", style = MaterialTheme.typography.labelMedium, color = Color.White)
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Button(
                        onClick = { onSelectState(WatchPreviewState.SOS_COUNTDOWN) },
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(containerColor = colors.dangerRed),
                        contentPadding = PaddingValues(vertical = 6.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(40.dp)
                    ) {
                        Text("ช่วยด้วย", style = MaterialTheme.typography.labelMedium, color = Color.White)
                    }
                }

                WatchPreviewState.FAST_BREATHING -> {
                    Icon(
                        imageVector = Icons.Outlined.Air,
                        contentDescription = null,
                        tint = colors.primaryOrange,
                        modifier = Modifier.size(36.dp)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = if (breathSecondsLeft > 0) "หายใจเข้าช้า ๆ" else "หายใจเร็วกว่าปกติ",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = if (breathSecondsLeft > 0) "เหลืออีก $breathSecondsLeft วินาที" else "หายใจลึก ๆ ช้า ๆ",
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.callMutedText,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Button(
                        onClick = { breathSecondsLeft = 10 },
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(containerColor = colors.primaryOrange),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(42.dp)
                    ) {
                        Text(
                            text = if (breathSecondsLeft > 0) "กำลังนับ ($breathSecondsLeft วิ)" else "หายใจ 10 วิ",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White
                        )
                    }
                }

                WatchPreviewState.SOS_COUNTDOWN -> {
                    Text(
                        text = "SOS",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color(0xFFFF5A76)
                    )
                    Text(
                        text = if (sosSent) "ส่งแล้ว" else sosSecondsLeft.toString(),
                        style = MaterialTheme.typography.displayLarge.copy(
                            fontSize = if (sosSent) 34.sp else 56.sp
                        ),
                        color = Color(0xFFFF5A76),
                        modifier = Modifier.padding(vertical = 4.dp)
                    )
                    Text(
                        text = if (sosSent) "แจ้งผู้ติดต่อฉุกเฉินเรียบร้อย" else "กำลังแจ้งผู้ติดต่อฉุกเฉิน",
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.callMutedText,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Button(
                        onClick = { onSelectState(WatchPreviewState.WATCHING) },
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(containerColor = colors.callDarkSurface),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(42.dp)
                    ) {
                        Text(
                            text = if (sosSent) "ปิด" else "ยกเลิก",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White
                        )
                    }
                }
            }
        }
    }
}
