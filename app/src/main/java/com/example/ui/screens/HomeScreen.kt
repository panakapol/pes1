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
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.outlined.AccountBalance
import androidx.compose.material.icons.outlined.Air
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material.icons.outlined.MonitorHeart
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.material.icons.outlined.PhoneInTalk
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material.icons.outlined.Watch
import androidx.compose.material.icons.outlined.WorkspacePremium
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.HomeCarouselTip
import com.example.data.ScamTipsCatalog
import com.example.data.local.NotificationAlertEntity
import com.example.ui.CallSimulationMode
import com.example.ui.CheckTabMode
import com.example.ui.JaolorUiState
import com.example.ui.components.BrandShieldBadge
import com.example.ui.components.JaolorCard
import com.example.ui.components.JaolorIconBox
import com.example.ui.theme.LocalJaolorColors

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    uiState: JaolorUiState,
    onQuickSearch: (String) -> Unit,
    onOpenCheck: (CheckTabMode) -> Unit,
    onOpenEmergency: () -> Unit,
    onOpenSmartwatch: () -> Unit,
    onOpenPremium: () -> Unit,
    onOpenTips: () -> Unit,
    onLaunchCallSimulation: (CallSimulationMode) -> Unit,
    onMarkNotificationsRead: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = LocalJaolorColors.current
    var searchText by rememberSaveable { mutableStateOf("") }
    var showNotificationsSheet by rememberSaveable { mutableStateOf(false) }
    val unreadCount = uiState.notifications.count { !it.isRead }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(colors.creamBackground),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 600.dp),
            contentPadding = PaddingValues(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item(key = "header") {
                HomeOrangeHeader(
                    monthlyBlockedCount = uiState.preferences.monthlyBlockedCount,
                    unreadCount = unreadCount,
                    searchText = searchText,
                    onSearchChange = { searchText = it },
                    onSearchSubmit = {
                        onQuickSearch(searchText)
                        searchText = ""
                    },
                    onOpenNotifications = {
                        showNotificationsSheet = true
                        onMarkNotificationsRead()
                    }
                )
            }

            item(key = "tips_carousel") {
                HomeTipsCarousel(
                    tips = ScamTipsCatalog.homeCarouselTips,
                    onTipClick = onOpenTips
                )
            }

            item(key = "quick_actions") {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    JaolorCard(
                        modifier = Modifier
                            .weight(1f)
                            .testTag("home_check_phone_card"),
                        onClick = { onOpenCheck(CheckTabMode.PHONE) }
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            JaolorIconBox(
                                icon = Icons.Outlined.Phone,
                                contentDescription = stringResource(R.string.home_action_check_phone)
                            )
                            Text(
                                text = stringResource(R.string.home_action_check_phone),
                                style = MaterialTheme.typography.titleMedium,
                                color = colors.inkPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }

                    JaolorCard(
                        modifier = Modifier
                            .weight(1f)
                            .testTag("home_check_bank_card"),
                        onClick = { onOpenCheck(CheckTabMode.BANK) }
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            JaolorIconBox(
                                icon = Icons.Outlined.AccountBalance,
                                contentDescription = stringResource(R.string.home_action_check_bank)
                            )
                            Text(
                                text = stringResource(R.string.home_action_check_bank),
                                style = MaterialTheme.typography.titleMedium,
                                color = colors.inkPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }

            item(key = "emergency_card") {
                JaolorCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .testTag("home_emergency_card"),
                    onClick = onOpenEmergency
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 18.dp, vertical = 16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        JaolorIconBox(
                            icon = Icons.Outlined.FavoriteBorder,
                            contentDescription = stringResource(R.string.home_action_emergency)
                        )
                        Text(
                            text = stringResource(R.string.home_action_emergency),
                            style = MaterialTheme.typography.titleMedium,
                            color = colors.inkPrimary,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            item(key = "smartwatch_status_card") {
                val subtitle = if (uiState.preferences.isWatchConnected) {
                    stringResource(
                        R.string.home_smartwatch_connected_fmt,
                        uiState.preferences.currentHeartRate
                    )
                } else {
                    stringResource(R.string.home_smartwatch_disconnected)
                }
                JaolorCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .testTag("home_smartwatch_card"),
                    onClick = onOpenSmartwatch
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 18.dp, vertical = 16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        JaolorIconBox(
                            icon = Icons.Outlined.Watch,
                            contentDescription = stringResource(R.string.home_are_you_ok)
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = stringResource(R.string.home_are_you_ok),
                                style = MaterialTheme.typography.titleMedium,
                                color = colors.inkPrimary
                            )
                            Text(
                                text = subtitle,
                                style = MaterialTheme.typography.bodySmall,
                                color = colors.inkSecondary
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                            contentDescription = null,
                            tint = colors.inkMuted
                        )
                    }
                }
            }

            item(key = "premium_banner") {
                Surface(
                    onClick = onOpenPremium,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .testTag("home_premium_banner"),
                    shape = RoundedCornerShape(20.dp),
                    color = Color.Transparent,
                    shadowElevation = 3.dp
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.horizontalGradient(
                                    colors = listOf(colors.primaryOrange, colors.deepOrange)
                                )
                            )
                            .padding(horizontal = 20.dp, vertical = 18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.WorkspacePremium,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(30.dp)
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (uiState.preferences.isPremium) {
                                    "เจ้าหลอกข่อย Premium · ใช้งานอยู่"
                                } else {
                                    stringResource(R.string.home_premium_title)
                                },
                                style = MaterialTheme.typography.titleMedium,
                                color = Color.White
                            )
                            Text(
                                text = stringResource(R.string.home_premium_subtitle),
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.88f)
                            )
                        }
                    }
                }
            }

            item(key = "call_guard_demo_section") {
                JaolorCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    containerColor = colors.softPeach,
                    border = BorderStroke(1.dp, colors.warmOutline),
                    elevation = 0.dp
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Column {
                            Text(
                                text = stringResource(R.string.home_demo_call_banner),
                                style = MaterialTheme.typography.titleSmall,
                                color = colors.deepOrange
                            )
                            Text(
                                text = stringResource(R.string.home_demo_call_subtitle),
                                style = MaterialTheme.typography.bodySmall,
                                color = colors.inkSecondary
                            )
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            CallDemoChip(
                                label = "สายแปลก",
                                icon = Icons.Outlined.PhoneInTalk,
                                onClick = { onLaunchCallSimulation(CallSimulationMode.INCOMING_UNKNOWN) },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("demo_incoming_call_btn")
                            )
                            CallDemoChip(
                                label = "ชีพจรสูง",
                                icon = Icons.Outlined.MonitorHeart,
                                onClick = { onLaunchCallSimulation(CallSimulationMode.ACTIVE_HEART_RATE) },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("demo_hr_alert_btn")
                            )
                            CallDemoChip(
                                label = "ลมหายใจ",
                                icon = Icons.Outlined.Air,
                                onClick = { onLaunchCallSimulation(CallSimulationMode.ACTIVE_BREATHING) },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("demo_breath_alert_btn")
                            )
                        }
                    }
                }
            }
        }
    }

    if (showNotificationsSheet) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            onDismissRequest = { showNotificationsSheet = false },
            sheetState = sheetState,
            containerColor = colors.creamBackground
        ) {
            NotificationSheetContent(
                alerts = uiState.notifications,
                onDismiss = { showNotificationsSheet = false }
            )
        }
    }
}

@Composable
private fun HomeOrangeHeader(
    monthlyBlockedCount: Int,
    unreadCount: Int,
    searchText: String,
    onSearchChange: (String) -> Unit,
    onSearchSubmit: () -> Unit,
    onOpenNotifications: () -> Unit
) {
    val colors = LocalJaolorColors.current

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(bottomStart = 30.dp, bottomEnd = 30.dp))
            .background(
                Brush.verticalGradient(
                    colors = listOf(colors.primaryOrange, colors.deepOrange)
                )
            )
            .windowInsetsPadding(WindowInsets.statusBars)
            .padding(horizontal = 20.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                BrandShieldBadge(containerSize = 42.dp)
                Text(
                    text = stringResource(R.string.app_name),
                    style = MaterialTheme.typography.headlineMedium,
                    color = Color.White
                )
            }

            Box {
                IconButton(
                    onClick = onOpenNotifications,
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.18f))
                        .testTag("home_notifications_button")
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Notifications,
                        contentDescription = stringResource(R.string.cd_notifications),
                        tint = Color.White,
                        modifier = Modifier.size(22.dp)
                    )
                }
                if (unreadCount > 0) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(top = 8.dp, end = 8.dp)
                            .size(9.dp)
                            .clip(CircleShape)
                            .background(colors.dangerRed)
                    )
                }
            }
        }

        // Translucent "วันนี้ปลอดภัยดี" status card
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            color = Color.White.copy(alpha = 0.16f),
            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.25f))
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(54.dp)
                        .clip(CircleShape)
                        .background(Color.White),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Outlined.VerifiedUser,
                        contentDescription = stringResource(R.string.cd_safe_shield),
                        tint = colors.successGreen,
                        modifier = Modifier.size(28.dp)
                    )
                }

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    Text(
                        text = stringResource(R.string.home_status_safe),
                        style = MaterialTheme.typography.titleLarge,
                        color = Color.White
                    )
                    Text(
                        text = stringResource(R.string.home_status_blocked_fmt, monthlyBlockedCount),
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.9f)
                    )
                }

                Surface(
                    shape = CircleShape,
                    color = Color.White
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .clip(CircleShape)
                                .background(colors.successGreen)
                        )
                        Text(
                            text = stringResource(R.string.home_status_watching),
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                            color = colors.successGreen
                        )
                    }
                }
            }
        }

        // White rounded search bar
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
                .testTag("home_search_input"),
            shape = CircleShape,
            color = Color.White,
            shadowElevation = 2.dp
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 18.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.Search,
                    contentDescription = stringResource(R.string.cd_search),
                    tint = colors.primaryOrange,
                    modifier = Modifier.size(22.dp)
                )
                Box(
                    modifier = Modifier.weight(1f),
                    contentAlignment = Alignment.CenterStart
                ) {
                    if (searchText.isEmpty()) {
                        Text(
                            text = stringResource(R.string.home_search_placeholder),
                            style = MaterialTheme.typography.bodyMedium,
                            color = colors.inkMuted,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    BasicTextField(
                        value = searchText,
                        onValueChange = onSearchChange,
                        singleLine = true,
                        textStyle = MaterialTheme.typography.bodyMedium.copy(color = colors.inkPrimary),
                        cursorBrush = SolidColor(colors.primaryOrange),
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                        keyboardActions = KeyboardActions(onSearch = { onSearchSubmit() }),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                if (searchText.isNotBlank()) {
                    Text(
                        text = stringResource(R.string.check_button),
                        style = MaterialTheme.typography.labelLarge,
                        color = colors.primaryOrange,
                        modifier = Modifier
                            .clip(CircleShape)
                            .clickable { onSearchSubmit() }
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(2.dp))
    }
}

@Composable
private fun HomeTipsCarousel(
    tips: List<HomeCarouselTip>,
    onTipClick: () -> Unit
) {
    val colors = LocalJaolorColors.current
    val pagerState = rememberPagerState(pageCount = { tips.size })

    HorizontalPager(
        state = pagerState,
        contentPadding = PaddingValues(start = 20.dp, end = 44.dp),
        pageSpacing = 12.dp,
        modifier = Modifier.fillMaxWidth()
    ) { page ->
        val tip = tips[page]
        Surface(
            onClick = onTipClick,
            shape = RoundedCornerShape(22.dp),
            color = Color.Transparent,
            shadowElevation = 3.dp,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("home_tip_card_$page")
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(colors.primaryOrange, colors.deepOrange)
                        )
                    )
                    .padding(horizontal = 18.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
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
                        Icon(
                            imageVector = Icons.Outlined.Lightbulb,
                            contentDescription = null,
                            tint = Color.White.copy(alpha = 0.9f),
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = tip.badge,
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White.copy(alpha = 0.92f)
                        )
                    }

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(5.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        repeat(tips.size) { index ->
                            val isActive = index == pagerState.currentPage
                            Box(
                                modifier = Modifier
                                    .height(6.dp)
                                    .width(if (isActive) 18.dp else 6.dp)
                                    .clip(CircleShape)
                                    .background(
                                        if (isActive) Color.White else Color.White.copy(alpha = 0.4f)
                                    )
                            )
                        }
                    }
                }

                Text(
                    text = tip.title,
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.White,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Text(
                    text = tip.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White.copy(alpha = 0.9f),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
private fun CallDemoChip(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = LocalJaolorColors.current
    Surface(
        onClick = onClick,
        modifier = modifier.height(48.dp),
        shape = RoundedCornerShape(14.dp),
        color = Color.White,
        border = BorderStroke(1.dp, colors.warmOutline)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = colors.primaryOrange,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(5.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 12.sp
                ),
                color = colors.inkPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun NotificationSheetContent(
    alerts: List<NotificationAlertEntity>,
    onDismiss: () -> Unit
) {
    val colors = LocalJaolorColors.current
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .padding(bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "การแจ้งเตือนล่าสุด",
                style = MaterialTheme.typography.headlineSmall,
                color = colors.inkPrimary
            )
            TextButton(onClick = onDismiss) {
                Text(
                    text = stringResource(R.string.cd_close),
                    color = colors.primaryOrange
                )
            }
        }

        alerts.forEach { alert ->
            JaolorCard(modifier = Modifier.fillMaxWidth(), elevation = 1.dp) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    JaolorIconBox(
                        icon = if (alert.isWarning) Icons.Rounded.WarningAmber else Icons.Rounded.Notifications,
                        contentDescription = null,
                        boxSize = 40.dp,
                        containerColor = if (alert.isWarning) colors.dangerTint else colors.softPeach,
                        iconTint = if (alert.isWarning) colors.dangerRed else colors.primaryOrange
                    )
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = alert.title,
                                style = MaterialTheme.typography.titleSmall,
                                color = colors.inkPrimary
                            )
                            Text(
                                text = alert.timeLabel,
                                style = MaterialTheme.typography.labelSmall,
                                color = colors.inkMuted
                            )
                        }
                        Text(
                            text = alert.message,
                            style = MaterialTheme.typography.bodySmall,
                            color = colors.inkSecondary
                        )
                    }
                }
            }
        }
    }
}
