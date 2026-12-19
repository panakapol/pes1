package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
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
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountBalance
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.ScamTipsCatalog
import com.example.data.local.ScamRecordEntity
import com.example.ui.CheckFormState
import com.example.ui.CheckTabMode
import com.example.ui.components.JaolorCard
import com.example.ui.components.launchDialer
import com.example.ui.theme.LocalJaolorColors

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckScreen(
    formState: CheckFormState,
    onSelectMode: (CheckTabMode) -> Unit,
    onPhoneQueryChange: (String) -> Unit,
    onBankQueryChange: (String) -> Unit,
    onSelectBank: (String) -> Unit,
    onPerformCheck: () -> Unit,
    onReportCurrentItem: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = LocalJaolorColors.current
    val context = LocalContext.current
    var bankMenuExpanded by rememberSaveable { mutableStateOf(false) }
    var showReportSheet by rememberSaveable { mutableStateOf(false) }

    val activeResult = if (formState.mode == CheckTabMode.PHONE) {
        formState.phoneResult
    } else {
        formState.bankResult
    }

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
                    text = stringResource(R.string.check_title),
                    style = MaterialTheme.typography.headlineLarge,
                    color = colors.inkPrimary
                )
            }

            item(key = "segmented_toggle") {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = CircleShape,
                    color = colors.softPeach
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(4.dp)
                    ) {
                        SegmentedToggleTab(
                            label = stringResource(R.string.check_tab_phone),
                            selected = formState.mode == CheckTabMode.PHONE,
                            onClick = { onSelectMode(CheckTabMode.PHONE) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("check_tab_phone")
                        )
                        SegmentedToggleTab(
                            label = stringResource(R.string.check_tab_bank),
                            selected = formState.mode == CheckTabMode.BANK,
                            onClick = { onSelectMode(CheckTabMode.BANK) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("check_tab_bank")
                        )
                    }
                }
            }

            if (formState.mode == CheckTabMode.BANK) {
                item(key = "bank_selector") {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        JaolorCard(
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("check_bank_dropdown"),
                            cornerRadius = 16.dp,
                            elevation = 0.dp,
                            border = BorderStroke(1.dp, colors.warmOutline),
                            onClick = { bankMenuExpanded = true }
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 15.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.AccountBalance,
                                    contentDescription = null,
                                    tint = colors.primaryOrange,
                                    modifier = Modifier.size(22.dp)
                                )
                                Text(
                                    text = formState.selectedBank,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = colors.inkPrimary,
                                    modifier = Modifier.weight(1f)
                                )
                                Icon(
                                    imageVector = Icons.Rounded.KeyboardArrowDown,
                                    contentDescription = null,
                                    tint = colors.inkSecondary
                                )
                            }
                        }

                        DropdownMenu(
                            expanded = bankMenuExpanded,
                            onDismissRequest = { bankMenuExpanded = false },
                            containerColor = colors.cardWhite
                        ) {
                            ScamTipsCatalog.thaiBanks.forEach { bank ->
                                DropdownMenuItem(
                                    text = {
                                        Text(
                                            text = bank,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = if (bank == formState.selectedBank) {
                                                colors.primaryOrange
                                            } else {
                                                colors.inkPrimary
                                            }
                                        )
                                    },
                                    trailingIcon = if (bank == formState.selectedBank) {
                                        {
                                            Icon(
                                                imageVector = Icons.Rounded.Check,
                                                contentDescription = null,
                                                tint = colors.primaryOrange
                                            )
                                        }
                                    } else null,
                                    onClick = {
                                        onSelectBank(bank)
                                        bankMenuExpanded = false
                                    }
                                )
                            }
                        }
                    }
                }
            }

            item(key = "input_row") {
                val queryValue = if (formState.mode == CheckTabMode.PHONE) {
                    formState.phoneQuery
                } else {
                    formState.bankQuery
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = queryValue,
                        onValueChange = { value ->
                            if (formState.mode == CheckTabMode.PHONE) {
                                onPhoneQueryChange(value)
                            } else {
                                onBankQueryChange(value)
                            }
                        },
                        placeholder = {
                            Text(
                                text = stringResource(
                                    if (formState.mode == CheckTabMode.PHONE) {
                                        R.string.check_phone_hint
                                    } else {
                                        R.string.check_bank_hint
                                    }
                                ),
                                color = colors.inkMuted
                            )
                        },
                        singleLine = true,
                        textStyle = MaterialTheme.typography.titleMedium.copy(
                            color = colors.inkPrimary,
                            fontWeight = FontWeight.Bold
                        ),
                        shape = RoundedCornerShape(16.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = colors.primaryOrange,
                            unfocusedBorderColor = colors.primaryOrange.copy(alpha = 0.75f),
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            cursorColor = colors.primaryOrange
                        ),
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Phone,
                            imeAction = ImeAction.Search
                        ),
                        keyboardActions = KeyboardActions(onSearch = { onPerformCheck() }),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("check_query_input")
                    )

                    Button(
                        onClick = onPerformCheck,
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = colors.primaryOrange,
                            contentColor = Color.White
                        ),
                        contentPadding = PaddingValues(horizontal = 22.dp, vertical = 16.dp),
                        modifier = Modifier
                            .height(56.dp)
                            .testTag("check_submit_button")
                    ) {
                        Text(
                            text = stringResource(R.string.check_button),
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
            }

            item(key = "sample_chips") {
                val samples = if (formState.mode == CheckTabMode.PHONE) {
                    listOf("081-234-5678", "092-888-9911", "089-111-2222")
                } else {
                    listOf("123-4-56789-0", "987-6-54321-0", "555-1-23456-7")
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "ลองตรวจ:",
                        style = MaterialTheme.typography.labelMedium,
                        color = colors.inkMuted
                    )
                    samples.forEach { sample ->
                        Surface(
                            onClick = {
                                if (formState.mode == CheckTabMode.PHONE) {
                                    onPhoneQueryChange(sample)
                                } else {
                                    onBankQueryChange(sample)
                                }
                                onPerformCheck()
                            },
                            shape = CircleShape,
                            color = colors.cardWhite,
                            border = BorderStroke(1.dp, colors.warmOutline),
                            modifier = Modifier.height(34.dp)
                        ) {
                            Box(
                                modifier = Modifier.padding(horizontal = 12.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = sample,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = colors.inkSecondary
                                )
                            }
                        }
                    }
                }
            }

            if (formState.statusMessage != null) {
                item(key = "status_banner") {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = colors.successTint,
                        border = BorderStroke(1.dp, colors.successGreen.copy(alpha = 0.35f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = formState.statusMessage,
                            style = MaterialTheme.typography.bodySmall,
                            color = colors.successGreen,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                        )
                    }
                }
            }

            if (activeResult != null) {
                item(key = "result_card") {
                    AnimatedContent(
                        targetState = activeResult,
                        label = "check_result_transition"
                    ) { record ->
                        if (record.isHighRisk) {
                            HighRiskResultSection(
                                record = record,
                                isPhoneMode = formState.mode == CheckTabMode.PHONE,
                                onCall1441 = { launchDialer(context, "1441") },
                                onOpenReport = { showReportSheet = true }
                            )
                        } else {
                            SafeResultSection(
                                isPhoneMode = formState.mode == CheckTabMode.PHONE,
                                onOpenReport = { showReportSheet = true }
                            )
                        }
                    }
                }
            }
        }
    }

    if (showReportSheet) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            onDismissRequest = { showReportSheet = false },
            sheetState = sheetState,
            containerColor = colors.creamBackground
        ) {
            ReportScamSheetContent(
                targetLabel = if (formState.mode == CheckTabMode.PHONE) {
                    "รายงานเบอร์ ${formState.phoneQuery}"
                } else {
                    "รายงานบัญชี ${formState.bankQuery}"
                },
                onSubmitPattern = { pattern ->
                    onReportCurrentItem(pattern)
                    showReportSheet = false
                },
                onDismiss = { showReportSheet = false }
            )
        }
    }
}

@Composable
private fun SegmentedToggleTab(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = LocalJaolorColors.current
    Surface(
        onClick = onClick,
        modifier = modifier.height(48.dp),
        shape = CircleShape,
        color = if (selected) colors.primaryOrange else Color.Transparent,
        shadowElevation = if (selected) 2.dp else 0.dp
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = label,
                style = MaterialTheme.typography.titleMedium,
                color = if (selected) Color.White else colors.inkSecondary
            )
        }
    }
}

@Composable
private fun HighRiskResultSection(
    record: ScamRecordEntity,
    isPhoneMode: Boolean,
    onCall1441: () -> Unit,
    onOpenReport: () -> Unit
) {
    val colors = LocalJaolorColors.current
    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("check_high_risk_card"),
            shape = RoundedCornerShape(22.dp),
            color = colors.dangerTint,
            border = BorderStroke(1.5.dp, colors.dangerRed.copy(alpha = 0.75f))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(50.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(colors.dangerRed),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.WarningAmber,
                            contentDescription = stringResource(R.string.cd_warning),
                            tint = Color.White,
                            modifier = Modifier.size(28.dp)
                        )
                    }

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = stringResource(
                                if (isPhoneMode) R.string.check_high_risk_phone
                                else R.string.check_high_risk_bank
                            ),
                            style = MaterialTheme.typography.titleLarge,
                            color = colors.dangerRed
                        )
                        Text(
                            text = stringResource(R.string.check_high_risk_subtitle),
                            style = MaterialTheme.typography.bodySmall,
                            color = colors.inkSecondary
                        )
                    }
                }

                HorizontalDivider(color = colors.dangerRed.copy(alpha = 0.14f))

                RiskMetaRow(
                    label = stringResource(R.string.check_report_count_label),
                    value = stringResource(R.string.check_report_count_fmt, record.reportCount)
                )
                RiskMetaRow(
                    label = stringResource(R.string.check_first_seen_label),
                    value = record.firstSeenText
                )
                RiskMetaRow(
                    label = stringResource(R.string.check_pattern_label),
                    value = record.scamPattern.ifBlank { "มิจฉาชีพ" }
                )
            }
        }

        // Calming reminder box matching Page 3
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            color = colors.softPeach
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.FavoriteBorder,
                    contentDescription = null,
                    tint = colors.primaryOrange,
                    modifier = Modifier.size(22.dp)
                )
                Text(
                    text = stringResource(R.string.check_calm_reminder),
                    style = MaterialTheme.typography.titleSmall,
                    color = colors.deepOrange
                )
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        Button(
            onClick = onCall1441,
            shape = CircleShape,
            colors = ButtonDefaults.buttonColors(
                containerColor = colors.primaryOrange,
                contentColor = Color.White
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
                .testTag("check_call_1441_button")
        ) {
            Icon(
                imageVector = Icons.Outlined.Phone,
                contentDescription = null,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = stringResource(R.string.check_call_1441),
                style = MaterialTheme.typography.titleMedium
            )
        }

        TextButton(
            onClick = onOpenReport,
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .testTag("check_report_button")
        ) {
            Text(
                text = stringResource(
                    if (isPhoneMode) R.string.check_report_button
                    else R.string.check_report_bank_button
                ),
                style = MaterialTheme.typography.labelLarge,
                color = colors.inkSecondary
            )
        }
    }
}

@Composable
private fun RiskMetaRow(label: String, value: String) {
    val colors = LocalJaolorColors.current
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = colors.inkSecondary
        )
        Text(
            text = value,
            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
            color = colors.inkPrimary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun SafeResultSection(
    isPhoneMode: Boolean,
    onOpenReport: () -> Unit
) {
    val colors = LocalJaolorColors.current
    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("check_safe_card"),
            shape = RoundedCornerShape(22.dp),
            color = Color.Transparent,
            shadowElevation = 3.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(Color(0xFF2FA46D), Color(0xFF248556))
                        )
                    )
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Row(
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
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.check_safe_title),
                            style = MaterialTheme.typography.headlineSmall,
                            color = Color.White
                        )
                        Text(
                            text = stringResource(
                                if (isPhoneMode) R.string.check_safe_phone_subtitle
                                else R.string.check_safe_subtitle
                            ),
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.92f)
                        )
                    }
                }

                Surface(
                    shape = CircleShape,
                    color = Color.White.copy(alpha = 0.2f)
                ) {
                    Text(
                        text = stringResource(R.string.check_verified_badge),
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                    )
                }
            }
        }

        // Disclaimer box matching Page 4
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            color = colors.softPeach
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.Lightbulb,
                    contentDescription = null,
                    tint = colors.primaryOrange,
                    modifier = Modifier.size(22.dp)
                )
                Text(
                    text = stringResource(R.string.check_disclaimer),
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.inkSecondary
                )
            }
        }

        TextButton(
            onClick = onOpenReport,
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .testTag("check_report_safe_item_button")
        ) {
            Text(
                text = "พบพฤติกรรมน่าสงสัย? แจ้งรายงานเข้าระบบ",
                style = MaterialTheme.typography.labelLarge,
                color = colors.primaryOrange
            )
        }
    }
}

@Composable
private fun ReportScamSheetContent(
    targetLabel: String,
    onSubmitPattern: (String) -> Unit,
    onDismiss: () -> Unit
) {
    val colors = LocalJaolorColors.current
    var selectedPattern by rememberSaveable { mutableStateOf(ScamTipsCatalog.scamPatterns.first()) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .padding(bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = targetLabel,
            style = MaterialTheme.typography.headlineSmall,
            color = colors.inkPrimary
        )
        Text(
            text = "เลือกรูปแบบพฤติกรรมที่พบ เพื่อเตือนภัยผู้ใช้งานคนอื่น",
            style = MaterialTheme.typography.bodySmall,
            color = colors.inkSecondary
        )

        ScamTipsCatalog.scamPatterns.forEach { pattern ->
            val selected = pattern == selectedPattern
            Surface(
                onClick = { selectedPattern = pattern },
                shape = RoundedCornerShape(14.dp),
                color = if (selected) colors.softPeach else colors.cardWhite,
                border = BorderStroke(
                    width = if (selected) 1.5.dp else 1.dp,
                    color = if (selected) colors.primaryOrange else colors.warmOutline
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 13.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = pattern,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal
                        ),
                        color = if (selected) colors.deepOrange else colors.inkPrimary
                    )
                    if (selected) {
                        Icon(
                            imageVector = Icons.Rounded.Check,
                            contentDescription = null,
                            tint = colors.primaryOrange,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            TextButton(
                onClick = onDismiss,
                modifier = Modifier
                    .weight(1f)
                    .height(50.dp)
            ) {
                Text("ยกเลิก", color = colors.inkSecondary)
            }
            Button(
                onClick = { onSubmitPattern(selectedPattern) },
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = colors.dangerRed,
                    contentColor = Color.White
                ),
                modifier = Modifier
                    .weight(1.5f)
                    .height(50.dp)
                    .testTag("confirm_report_scam_button")
            ) {
                Text("ยืนยันการรายงาน", style = MaterialTheme.typography.labelLarge)
            }
        }
    }
}
