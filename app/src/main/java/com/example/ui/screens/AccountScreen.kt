package com.example.ui.screens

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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.outlined.Group
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material.icons.outlined.Watch
import androidx.compose.material.icons.outlined.WorkspacePremium
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.JaolorUiState
import com.example.ui.components.JaolorCard
import com.example.ui.components.JaolorIconBox
import com.example.ui.components.launchDialer
import com.example.ui.theme.LocalJaolorColors

private enum class AccountInfoSheetType {
    PRIVACY,
    HELP
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AccountScreen(
    uiState: JaolorUiState,
    onOpenPremium: () -> Unit,
    onOpenSmartwatch: () -> Unit,
    onOpenEmergencyContacts: () -> Unit,
    onToggleNotifications: (Boolean) -> Unit,
    onSignOutRequested: () -> Unit,
    onClearSignOutNotice: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = LocalJaolorColors.current
    val context = LocalContext.current
    var activeSheet by rememberSaveable { mutableStateOf<AccountInfoSheetType?>(null) }
    var showSignOutConfirm by rememberSaveable { mutableStateOf(false) }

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
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item(key = "title") {
                Text(
                    text = stringResource(R.string.account_title),
                    style = MaterialTheme.typography.headlineLarge,
                    color = colors.inkPrimary
                )
            }

            item(key = "profile_card") {
                JaolorCard(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(62.dp)
                                .clip(CircleShape)
                                .background(colors.navActivePill),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Person,
                                contentDescription = null,
                                tint = colors.primaryOrange,
                                modifier = Modifier.size(32.dp)
                            )
                        }

                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = uiState.preferences.userName,
                                style = MaterialTheme.typography.titleLarge,
                                color = colors.inkPrimary
                            )
                            Text(
                                text = uiState.preferences.userEmail,
                                style = MaterialTheme.typography.bodySmall,
                                color = colors.inkSecondary
                            )
                            Surface(
                                shape = CircleShape,
                                color = if (uiState.preferences.isPremium) {
                                    colors.primaryOrange
                                } else {
                                    colors.softPeach
                                }
                            ) {
                                Text(
                                    text = stringResource(
                                        if (uiState.preferences.isPremium) {
                                            R.string.account_premium_badge
                                        } else {
                                            R.string.account_free_badge
                                        }
                                    ),
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                                    color = if (uiState.preferences.isPremium) {
                                        Color.White
                                    } else {
                                        colors.primaryOrange
                                    },
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }
                }
            }

            item(key = "upgrade_banner") {
                Surface(
                    onClick = onOpenPremium,
                    shape = RoundedCornerShape(22.dp),
                    color = Color.Transparent,
                    shadowElevation = 3.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("account_upgrade_banner")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.horizontalGradient(
                                    colors = listOf(colors.primaryOrange, colors.deepOrange)
                                )
                            )
                            .padding(horizontal = 18.dp, vertical = 18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.22f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.WorkspacePremium,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(26.dp)
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (uiState.preferences.isPremium) {
                                    "จัดการแพ็กเกจ Premium"
                                } else {
                                    stringResource(R.string.account_upgrade_title)
                                },
                                style = MaterialTheme.typography.titleMedium,
                                color = Color.White
                            )
                            Text(
                                text = stringResource(R.string.account_upgrade_subtitle),
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.9f)
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                            contentDescription = null,
                            tint = Color.White
                        )
                    }
                }
            }

            item(key = "settings_list") {
                JaolorCard(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        AccountMenuRow(
                            icon = Icons.Outlined.Watch,
                            title = stringResource(R.string.account_smartwatch_menu),
                            trailingValue = if (uiState.preferences.isWatchConnected) {
                                "เชื่อมแล้ว"
                            } else {
                                "ยังไม่เชื่อม"
                            },
                            trailingColor = if (uiState.preferences.isWatchConnected) {
                                colors.successGreen
                            } else {
                                colors.inkMuted
                            },
                            onClick = onOpenSmartwatch,
                            testTag = "account_menu_smartwatch"
                        )
                        HorizontalDivider(
                            color = colors.warmOutline.copy(alpha = 0.55f),
                            modifier = Modifier.padding(horizontal = 18.dp)
                        )
                        AccountMenuRow(
                            icon = Icons.Outlined.Group,
                            title = stringResource(R.string.account_contacts_menu),
                            trailingValue = "${uiState.emergencyContacts.size} คน",
                            onClick = onOpenEmergencyContacts,
                            testTag = "account_menu_contacts"
                        )
                        HorizontalDivider(
                            color = colors.warmOutline.copy(alpha = 0.55f),
                            modifier = Modifier.padding(horizontal = 18.dp)
                        )
                        AccountMenuRow(
                            icon = Icons.Outlined.Notifications,
                            title = stringResource(R.string.account_notifications_menu),
                            trailingValue = if (uiState.preferences.notificationsEnabled) "เปิด" else "ปิด",
                            trailingColor = if (uiState.preferences.notificationsEnabled) {
                                colors.primaryOrange
                            } else {
                                colors.inkMuted
                            },
                            onClick = { onToggleNotifications(!uiState.preferences.notificationsEnabled) },
                            testTag = "account_menu_notifications"
                        )
                        HorizontalDivider(
                            color = colors.warmOutline.copy(alpha = 0.55f),
                            modifier = Modifier.padding(horizontal = 18.dp)
                        )
                        AccountMenuRow(
                            icon = Icons.Outlined.VerifiedUser,
                            title = stringResource(R.string.account_privacy_menu),
                            onClick = { activeSheet = AccountInfoSheetType.PRIVACY },
                            testTag = "account_menu_privacy"
                        )
                        HorizontalDivider(
                            color = colors.warmOutline.copy(alpha = 0.55f),
                            modifier = Modifier.padding(horizontal = 18.dp)
                        )
                        AccountMenuRow(
                            icon = Icons.Outlined.Phone,
                            title = stringResource(R.string.account_help_menu),
                            onClick = { activeSheet = AccountInfoSheetType.HELP },
                            testTag = "account_menu_help"
                        )
                    }
                }
            }

            item(key = "logout_card") {
                JaolorCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("account_logout_button"),
                    onClick = { showSignOutConfirm = true }
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = stringResource(R.string.account_logout),
                            style = MaterialTheme.typography.titleMedium,
                            color = colors.dangerRed
                        )
                    }
                }
            }
        }
    }

    if (activeSheet != null) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            onDismissRequest = { activeSheet = null },
            sheetState = sheetState,
            containerColor = colors.creamBackground
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                when (activeSheet) {
                    AccountInfoSheetType.PRIVACY -> {
                        Text(
                            text = "ความเป็นส่วนตัวของคุณสำคัญที่สุด",
                            style = MaterialTheme.typography.headlineSmall,
                            color = colors.inkPrimary
                        )
                        Text(
                            text = "• ข้อมูลเบอร์โทรที่ตรวจสอบและผู้ติดต่อฉุกเฉินจะถูกเก็บไว้ในเครื่องของคุณอย่างปลอดภัย\n• แอปไม่ดักฟังบทสนทนาและไม่บันทึกเสียงการโทรของคุณ\n• การอ่านชีพจรจาก Smartwatch ใช้เพื่อเตือนตั้งสติระหว่างสายเท่านั้น",
                            style = MaterialTheme.typography.bodyMedium,
                            color = colors.inkSecondary
                        )
                    }
                    AccountInfoSheetType.HELP -> {
                        Text(
                            text = "ศูนย์ช่วยเหลือเจ้าหลอกข่อย",
                            style = MaterialTheme.typography.headlineSmall,
                            color = colors.inkPrimary
                        )
                        Text(
                            text = "หากสงสัยว่ากำลังถูกมิจฉาชีพหลอกลวง หรือเผลอโอนเงินไปแล้ว สามารถติดต่อศูนย์ปฏิบัติการแก้ไขปัญหาอาชญากรรมออนไลน์ (AOC 1441) ได้ตลอด 24 ชั่วโมง",
                            style = MaterialTheme.typography.bodyMedium,
                            color = colors.inkSecondary
                        )
                        Button(
                            onClick = {
                                activeSheet = null
                                launchDialer(context, "1441")
                            },
                            shape = CircleShape,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = colors.primaryOrange,
                                contentColor = Color.White
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                        ) {
                            Text("โทรสายด่วน 1441 ทันที")
                        }
                    }
                    null -> Unit
                }
                Spacer(modifier = Modifier.height(4.dp))
            }
        }
    }

    if (showSignOutConfirm) {
        AlertDialog(
            onDismissRequest = { showSignOutConfirm = false },
            containerColor = colors.cardWhite,
            title = {
                Text("ออกจากระบบ?", style = MaterialTheme.typography.titleLarge, color = colors.inkPrimary)
            },
            text = {
                Text(
                    "คุณต้องการออกจากระบบบัญชี ${uiState.preferences.userName} ใช่หรือไม่? การเฝ้าระวังสายแปลกในเครื่องจะยังพร้อมใช้งานเมื่อกลับมา",
                    style = MaterialTheme.typography.bodyMedium,
                    color = colors.inkSecondary
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showSignOutConfirm = false
                        onSignOutRequested()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = colors.dangerRed)
                ) {
                    Text("ยืนยัน")
                }
            },
            dismissButton = {
                TextButton(onClick = { showSignOutConfirm = false }) {
                    Text("ยกเลิก", color = colors.inkSecondary)
                }
            }
        )
    }

    if (uiState.isSignedOutNotice) {
        AlertDialog(
            onDismissRequest = onClearSignOutNotice,
            containerColor = colors.cardWhite,
            title = {
                Text("เจ้าหลอกข่อยอยู่ข้างคุณเสมอ", style = MaterialTheme.typography.titleLarge, color = colors.inkPrimary)
            },
            text = {
                Text(
                    "โหมดทดลองใช้งานยังคงเปิดข้อมูลตัวอย่างไว้ให้คุณสำรวจทุกหน้าจอได้ต่อทันที",
                    style = MaterialTheme.typography.bodyMedium,
                    color = colors.inkSecondary
                )
            },
            confirmButton = {
                Button(
                    onClick = onClearSignOutNotice,
                    colors = ButtonDefaults.buttonColors(containerColor = colors.primaryOrange)
                ) {
                    Text("ตกลง")
                }
            }
        )
    }
}

@Composable
private fun AccountMenuRow(
    icon: ImageVector,
    title: String,
    trailingValue: String? = null,
    trailingColor: Color = LocalJaolorColors.current.inkMuted,
    onClick: () -> Unit,
    testTag: String
) {
    val colors = LocalJaolorColors.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .testTag(testTag)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        JaolorIconBox(
            icon = icon,
            contentDescription = title,
            boxSize = 40.dp,
            cornerRadius = 12.dp,
            iconSize = 20.dp
        )
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = colors.inkPrimary,
            modifier = Modifier.weight(1f)
        )
        if (trailingValue != null) {
            Text(
                text = trailingValue,
                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                color = trailingColor
            )
        }
        Icon(
            imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
            contentDescription = null,
            tint = colors.inkMuted
        )
    }
}
