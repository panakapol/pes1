package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.outlined.Air
import androidx.compose.material.icons.outlined.CallEnd
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material.icons.outlined.MonitorHeart
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material.icons.outlined.Watch
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.CallSimulationMode
import com.example.ui.theme.LocalJaolorColors
import kotlinx.coroutines.delay

@Composable
fun CallGuardScreen(
    mode: CallSimulationMode,
    onSwitchMode: (CallSimulationMode) -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onDismiss)
    val colors = LocalJaolorColors.current

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(colors.callDarkBg),
        contentAlignment = Alignment.TopCenter
    ) {
        when (mode) {
            CallSimulationMode.INCOMING_UNKNOWN -> {
                IncomingUnknownCallContent(
                    onAccept = { onSwitchMode(CallSimulationMode.ACTIVE_HEART_RATE) },
                    onDecline = onDismiss
                )
            }

            CallSimulationMode.ACTIVE_HEART_RATE,
            CallSimulationMode.ACTIVE_BREATHING -> {
                ActiveBiometricCallContent(
                    isHeartRateMode = mode == CallSimulationMode.ACTIVE_HEART_RATE,
                    onToggleBiometricMode = {
                        onSwitchMode(
                            if (mode == CallSimulationMode.ACTIVE_HEART_RATE) {
                                CallSimulationMode.ACTIVE_BREATHING
                            } else {
                                CallSimulationMode.ACTIVE_HEART_RATE
                            }
                        )
                    },
                    onEndCall = onDismiss
                )
            }
        }
    }
}

@Composable
private fun IncomingUnknownCallContent(
    onAccept: () -> Unit,
    onDecline: () -> Unit
) {
    val colors = LocalJaolorColors.current
    var showInCallTips by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .widthIn(max = 600.dp)
            .windowInsetsPadding(WindowInsets.statusBars)
            .windowInsetsPadding(WindowInsets.navigationBars)
            .padding(horizontal = 22.dp, vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(top = 24.dp)
        ) {
            Text(
                text = stringResource(R.string.call_incoming),
                style = MaterialTheme.typography.titleMedium,
                color = colors.callMutedText
            )
            Text(
                text = "081-234-5678",
                style = MaterialTheme.typography.displayMedium.copy(fontSize = 36.sp),
                color = Color.White
            )
            Text(
                text = stringResource(R.string.call_unknown),
                style = MaterialTheme.typography.bodyLarge,
                color = colors.callMutedText
            )
        }

        // White warning card matching Page 5
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("incoming_warning_card"),
            shape = RoundedCornerShape(28.dp),
            color = Color.White,
            shadowElevation = 8.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(50.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(colors.primaryOrange),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.VerifiedUser,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(26.dp)
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = stringResource(R.string.call_new_number_title),
                            style = MaterialTheme.typography.titleMedium,
                            color = colors.deepOrange
                        )
                        Text(
                            text = stringResource(R.string.call_new_number_subtitle),
                            style = MaterialTheme.typography.bodySmall,
                            color = colors.inkSecondary
                        )
                    }
                }

                Text(
                    text = stringResource(R.string.call_new_number_body),
                    style = MaterialTheme.typography.bodyMedium,
                    color = colors.inkPrimary
                )

                Surface(
                    onClick = { showInCallTips = !showInCallTips },
                    shape = RoundedCornerShape(16.dp),
                    color = colors.softPeach,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("incoming_toggle_tips_button")
                ) {
                    Row(
                        modifier = Modifier.fillMaxSize(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Lightbulb,
                            contentDescription = null,
                            tint = colors.primaryOrange,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = stringResource(R.string.call_view_tips),
                            style = MaterialTheme.typography.titleSmall,
                            color = colors.deepOrange
                        )
                    }
                }

                AnimatedVisibility(
                    visible = showInCallTips,
                    enter = expandVertically(),
                    exit = shrinkVertically()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(colors.creamBackground)
                            .padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "• ตำรวจและธนาคารไม่สั่งโอนเงินทางโทรศัพท์",
                            style = MaterialTheme.typography.bodySmall,
                            color = colors.inkPrimary
                        )
                        Text(
                            text = "• ห้ามบอกรหัส OTP หรือกดลิงก์จาก SMS",
                            style = MaterialTheme.typography.bodySmall,
                            color = colors.inkPrimary
                        )
                        Text(
                            text = "• ถ้ารู้สึกถูกเร่งให้รีบวางสายแล้วโทร 1441",
                            style = MaterialTheme.typography.bodySmall,
                            color = colors.inkPrimary
                        )
                    }
                }
            }
        }

        // Bottom Decline / Accept buttons matching Page 5
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    onClick = onDecline,
                    shape = CircleShape,
                    color = colors.primaryOrange,
                    shadowElevation = 6.dp,
                    modifier = Modifier
                        .size(78.dp)
                        .testTag("incoming_decline_button")
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = stringResource(R.string.call_decline),
                            tint = Color.White,
                            modifier = Modifier.size(32.dp)
                        )
                    }
                }
                Text(
                    text = stringResource(R.string.call_decline),
                    style = MaterialTheme.typography.titleSmall,
                    color = Color.White
                )
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    onClick = onAccept,
                    shape = CircleShape,
                    color = colors.successGreen,
                    shadowElevation = 6.dp,
                    modifier = Modifier
                        .size(78.dp)
                        .testTag("incoming_accept_button")
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Outlined.Phone,
                            contentDescription = stringResource(R.string.call_accept),
                            tint = colors.primaryOrange,
                            modifier = Modifier.size(32.dp)
                        )
                    }
                }
                Text(
                    text = stringResource(R.string.call_accept),
                    style = MaterialTheme.typography.titleSmall,
                    color = colors.callMutedText
                )
            }
        }
    }
}

@Composable
private fun ActiveBiometricCallContent(
    isHeartRateMode: Boolean,
    onToggleBiometricMode: () -> Unit,
    onEndCall: () -> Unit
) {
    val colors = LocalJaolorColors.current
    var elapsedSeconds by remember { mutableIntStateOf(134) } // Starts at 02:14 matching Pages 6 & 11
    var isBannerVisible by remember(isHeartRateMode) { mutableStateOf(true) }
    var isCalmed by remember(isHeartRateMode) { mutableStateOf(false) }
    var calmCountdown by remember(isHeartRateMode) { mutableIntStateOf(0) }
    var speakerOn by rememberSaveable { mutableStateOf(false) }
    var watchSynced by rememberSaveable { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        while (true) {
            delay(1000L)
            elapsedSeconds += 1
        }
    }

    LaunchedEffect(calmCountdown) {
        if (calmCountdown > 0) {
            delay(1000L)
            calmCountdown -= 1
            if (calmCountdown == 0) {
                isCalmed = true
                isBannerVisible = false
            }
        }
    }

    val pulseTransition = rememberInfiniteTransition(label = "call_pulse")
    val ringScale by pulseTransition.animateFloat(
        initialValue = 0.94f,
        targetValue = 1.07f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = if (isCalmed) 1800 else 950),
            repeatMode = RepeatMode.Reverse
        ),
        label = "ring_scale"
    )

    val formattedTimer = remember(elapsedSeconds) {
        val m = elapsedSeconds / 60
        val s = elapsedSeconds % 60
        String.format("%02d:%02d", m, s)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .widthIn(max = 600.dp)
            .windowInsetsPadding(WindowInsets.statusBars)
            .windowInsetsPadding(WindowInsets.navigationBars)
            .padding(horizontal = 20.dp, vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Top floating alert card matching Pages 6 & 11
        AnimatedVisibility(
            visible = isBannerVisible,
            enter = fadeIn() + expandVertically(),
            exit = fadeOut() + shrinkVertically()
        ) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("active_call_alert_banner"),
                shape = RoundedCornerShape(26.dp),
                color = Color(0xFFFFFDF9),
                shadowElevation = 10.dp
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(20.dp)
                                    .clip(CircleShape)
                                    .background(colors.primaryOrange),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Shield,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(12.dp)
                                )
                            }
                            Text(
                                text = "เจ้าหลอกข่อย · ตอนนี้",
                                style = MaterialTheme.typography.labelMedium,
                                color = colors.inkSecondary
                            )
                        }

                        Surface(
                            onClick = onToggleBiometricMode,
                            shape = CircleShape,
                            color = colors.softPeach
                        ) {
                            Text(
                                text = if (isHeartRateMode) "สลับดูลมหายใจ" else "สลับดูชีพจร",
                                style = MaterialTheme.typography.labelSmall,
                                color = colors.deepOrange,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(colors.primaryOrange),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (isHeartRateMode) {
                                    Icons.Outlined.MonitorHeart
                                } else {
                                    Icons.Outlined.Air
                                },
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(26.dp)
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (calmCountdown > 0) {
                                    "ตั้งสติ หายใจลึก ๆ ($calmCountdown วิ)"
                                } else if (isHeartRateMode) {
                                    "คุณโอเคไหม?"
                                } else {
                                    "หายใจเร็วกว่าปกติ"
                                },
                                style = MaterialTheme.typography.titleLarge,
                                color = colors.inkPrimary
                            )
                            Text(
                                text = if (calmCountdown > 0) {
                                    "หายใจเข้าช้า ๆ 4 วิ... ผ่อนออกช้า ๆ 4 วิ..."
                                } else if (isHeartRateMode) {
                                    "ชีพจรขึ้นไป 118 ใจเย็น ๆ อย่าเพิ่งรีบโอนเงิน"
                                } else {
                                    "หายใจลึก ๆ ช้า ๆ ก่อน อย่าเพิ่งรีบโอนเงิน"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = colors.inkSecondary
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(
                            onClick = { calmCountdown = 10 },
                            shape = CircleShape,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = colors.primaryOrange,
                                contentColor = Color.White
                            ),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 12.dp),
                            modifier = Modifier
                                .weight(1.45f)
                                .height(48.dp)
                                .testTag("call_pause_10s_button")
                        ) {
                            Text(
                                text = if (calmCountdown > 0) {
                                    "กำลังตั้งสติ ($calmCountdown วิ)"
                                } else {
                                    stringResource(
                                        if (isHeartRateMode) R.string.call_pause_10s
                                        else R.string.call_breathe_10s
                                    )
                                },
                                style = MaterialTheme.typography.labelLarge
                            )
                        }

                        Button(
                            onClick = {
                                isCalmed = true
                                isBannerVisible = false
                            },
                            shape = CircleShape,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = colors.softPeach,
                                contentColor = colors.deepOrange
                            ),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 12.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("call_im_ok_button")
                        ) {
                            Text(
                                text = stringResource(R.string.call_ok_button),
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                    }
                }
            }
        }

        if (!isBannerVisible) {
            Spacer(modifier = Modifier.height(24.dp))
        }

        // Center pulsing avatar rings + status pill + number
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Box(
                modifier = Modifier.size(210.dp),
                contentAlignment = Alignment.Center
            ) {
                val ringAccent = if (isCalmed) colors.successGreen else colors.primaryOrange
                Box(
                    modifier = Modifier
                        .size(204.dp)
                        .scale(ringScale)
                        .clip(CircleShape)
                        .background(Color.Transparent)
                        .clip(CircleShape)
                ) {
                    Surface(
                        modifier = Modifier.fillMaxSize(),
                        shape = CircleShape,
                        color = Color.Transparent,
                        border = BorderStroke(1.5.dp, ringAccent.copy(alpha = 0.25f))
                    ) {}
                }
                Surface(
                    modifier = Modifier
                        .size(168.dp)
                        .scale(ringScale),
                    shape = CircleShape,
                    color = Color.Transparent,
                    border = BorderStroke(2.dp, ringAccent.copy(alpha = 0.45f))
                ) {}
                Surface(
                    modifier = Modifier.size(134.dp),
                    shape = CircleShape,
                    color = Color.Transparent,
                    border = BorderStroke(3.dp, ringAccent)
                ) {}
                Box(
                    modifier = Modifier
                        .size(108.dp)
                        .clip(CircleShape)
                        .background(colors.callDarkSurface),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Person,
                        contentDescription = null,
                        tint = colors.callMutedText,
                        modifier = Modifier.size(48.dp)
                    )
                }
            }

            Surface(
                onClick = {
                    if (!isBannerVisible) {
                        isCalmed = false
                        isBannerVisible = true
                    }
                },
                shape = CircleShape,
                color = if (isCalmed) colors.successGreen else colors.primaryOrange
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 7.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = if (isHeartRateMode) Icons.Outlined.MonitorHeart else Icons.Outlined.Air,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = when {
                            isCalmed && isHeartRateMode -> "78 BPM · กลับมาปกติแล้ว"
                            isCalmed && !isHeartRateMode -> "ลมหายใจกลับมาปกติแล้ว"
                            isHeartRateMode -> "118 BPM · สูงกว่าปกติ"
                            else -> "หายใจเร็วผิดปกติ"
                        },
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                        color = Color.White
                    )
                }
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "081-234-5678",
                    style = MaterialTheme.typography.headlineLarge,
                    color = Color.White
                )
                Text(
                    text = stringResource(R.string.call_talking_fmt, formattedTimer),
                    style = MaterialTheme.typography.bodyMedium,
                    color = colors.callMutedText
                )
            }
        }

        // Bottom Controls + End Call button matching Pages 6 & 11
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                CallControlTile(
                    icon = Icons.AutoMirrored.Rounded.VolumeUp,
                    label = stringResource(R.string.call_speaker),
                    active = speakerOn,
                    onClick = { speakerOn = !speakerOn }
                )
                CallControlTile(
                    icon = if (isHeartRateMode) Icons.Outlined.MonitorHeart else Icons.Outlined.Air,
                    label = stringResource(
                        if (isHeartRateMode) R.string.call_watch_hr
                        else R.string.call_watch_breath
                    ),
                    active = true,
                    onClick = onToggleBiometricMode
                )
                CallControlTile(
                    icon = Icons.Outlined.Watch,
                    label = stringResource(R.string.call_smartwatch),
                    active = watchSynced,
                    onClick = { watchSynced = !watchSynced }
                )
            }

            Button(
                onClick = onEndCall,
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = colors.primaryOrange,
                    contentColor = Color.White
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
                    .testTag("active_call_end_button")
            ) {
                Icon(
                    imageVector = Icons.Outlined.CallEnd,
                    contentDescription = stringResource(R.string.cd_end_call),
                    modifier = Modifier.size(28.dp)
                )
            }
        }
    }
}

@Composable
private fun CallControlTile(
    icon: ImageVector,
    label: String,
    active: Boolean,
    onClick: () -> Unit
) {
    val colors = LocalJaolorColors.current
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp),
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Box(
            modifier = Modifier
                .size(58.dp)
                .clip(RoundedCornerShape(18.dp))
                .background(if (active) colors.primaryOrange else colors.callDarkSurface),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = Color.White,
                modifier = Modifier.size(26.dp)
            )
        }
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = if (active) Color.White else colors.callMutedText,
            textAlign = TextAlign.Center
        )
    }
}
