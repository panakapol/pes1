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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.EmergencyContactEntity
import com.example.ui.components.JaolorCard
import com.example.ui.components.launchDialer
import com.example.ui.theme.LocalJaolorColors

private const val FREE_MAX_EMERGENCY_CONTACTS = 2

@Composable
fun EmergencyScreen(
    contacts: List<EmergencyContactEntity>,
    checkedSteps: Set<Int>,
    isPremium: Boolean,
    autoOpenAddContact: Boolean,
    onConsumeAutoOpen: () -> Unit,
    onOpenPremium: () -> Unit,
    onToggleStep: (Int) -> Unit,
    onAddContact: (String, String) -> Unit,
    onRemoveContact: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = LocalJaolorColors.current
    val context = LocalContext.current
    var showAddDialog by rememberSaveable { mutableStateOf(false) }
    var showUpgradeLimitDialog by rememberSaveable { mutableStateOf(false) }

    LaunchedEffect(autoOpenAddContact) {
        if (autoOpenAddContact) {
            showAddDialog = true
            onConsumeAutoOpen()
        }
    }

    val emergencySteps = listOf(
        1 to stringResource(R.string.emergency_step_1),
        2 to stringResource(R.string.emergency_step_2),
        3 to stringResource(R.string.emergency_step_3)
    )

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
            item(key = "header") {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = stringResource(R.string.emergency_title),
                        style = MaterialTheme.typography.headlineLarge,
                        color = colors.inkPrimary
                    )
                    Text(
                        text = stringResource(R.string.emergency_subtitle),
                        style = MaterialTheme.typography.bodyMedium,
                        color = colors.inkSecondary
                    )
                }
            }

            item(key = "hotline_cta") {
                Surface(
                    onClick = { launchDialer(context, "1441") },
                    shape = RoundedCornerShape(26.dp),
                    color = Color.Transparent,
                    shadowElevation = 4.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("emergency_hotline_1441_button")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.horizontalGradient(
                                    colors = listOf(colors.primaryOrange, colors.deepOrange)
                                )
                            )
                            .padding(horizontal = 20.dp, vertical = 22.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(58.dp)
                                .clip(CircleShape)
                                .background(Color.White),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Phone,
                                contentDescription = stringResource(R.string.emergency_hotline_title),
                                tint = colors.primaryOrange,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = stringResource(R.string.emergency_hotline_title),
                                style = MaterialTheme.typography.headlineMedium,
                                color = Color.White
                            )
                            Text(
                                text = stringResource(R.string.emergency_hotline_subtitle),
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.9f)
                            )
                        }
                    }
                }
            }

            item(key = "steps_card") {
                JaolorCard(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.emergency_steps_title),
                            style = MaterialTheme.typography.titleLarge,
                            color = colors.inkPrimary
                        )

                        emergencySteps.forEach { (stepNumber, description) ->
                            val isChecked = stepNumber in checkedSteps
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(12.dp))
                                    .clickable { onToggleStep(stepNumber) }
                                    .padding(vertical = 4.dp)
                                    .testTag("emergency_step_$stepNumber"),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(14.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(34.dp)
                                        .clip(CircleShape)
                                        .background(
                                            if (isChecked) colors.successGreen else colors.primaryOrange
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (isChecked) {
                                        Icon(
                                            imageVector = Icons.Rounded.Check,
                                            contentDescription = null,
                                            tint = Color.White,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    } else {
                                        Text(
                                            text = stepNumber.toString(),
                                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                            color = Color.White
                                        )
                                    }
                                }
                                Text(
                                    text = description,
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        textDecoration = if (isChecked) TextDecoration.LineThrough else TextDecoration.None
                                    ),
                                    color = if (isChecked) colors.inkMuted else colors.inkPrimary,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }
            }

            items(
                items = contacts,
                key = { it.id }
            ) { contact ->
                EmergencyContactCard(
                    contact = contact,
                    canDelete = contacts.size > 1,
                    onCall = { launchDialer(context, contact.phoneNumber) },
                    onDelete = { onRemoveContact(contact.id) }
                )
            }

            item(key = "add_contact_button") {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = if (isPremium) colors.successTint else colors.softPeach,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = if (isPremium) {
                                "Premium · เพิ่มผู้ติดต่อฉุกเฉินได้ไม่จำกัด (ปัจจุบัน ${contacts.size} คน)"
                            } else {
                                "แพ็กเกจ Free เพิ่มได้สูงสุด $FREE_MAX_EMERGENCY_CONTACTS คน (${contacts.size}/$FREE_MAX_EMERGENCY_CONTACTS) · สมัคร Premium เพื่อเพิ่มไม่จำกัด"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = if (isPremium) colors.successGreen else colors.deepOrange,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp)
                        )
                    }

                    OutlinedButton(
                        onClick = {
                            if (isPremium || contacts.size < FREE_MAX_EMERGENCY_CONTACTS) {
                                showAddDialog = true
                            } else {
                                showUpgradeLimitDialog = true
                            }
                        },
                        shape = CircleShape,
                        border = BorderStroke(1.5.dp, colors.primaryOrange),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = colors.primaryOrange
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("emergency_add_contact_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Add,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = stringResource(R.string.emergency_add_contact),
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
            }
        }
    }

    if (showAddDialog) {
        AddEmergencyContactDialog(
            onConfirm = { name, phone ->
                onAddContact(name, phone)
                showAddDialog = false
            },
            onDismiss = { showAddDialog = false }
        )
    }

    if (showUpgradeLimitDialog) {
        AlertDialog(
            onDismissRequest = { showUpgradeLimitDialog = false },
            containerColor = colors.cardWhite,
            title = {
                Text(
                    text = "เพิ่มผู้ติดต่อฉุกเฉินไม่จำกัดด้วย Premium",
                    style = MaterialTheme.typography.titleLarge,
                    color = colors.inkPrimary
                )
            },
            text = {
                Text(
                    text = "แพ็กเกจ Free เพิ่มผู้ติดต่อฉุกเฉินได้สูงสุด $FREE_MAX_EMERGENCY_CONTACTS คน สมัครเจ้าหลอกข่อย Premium (฿59/เดือน) เพื่อเพิ่มคนในครอบครัวได้ไม่จำกัด พร้อมเชื่อม Smartwatch เฝ้าชีพจร",
                    style = MaterialTheme.typography.bodyMedium,
                    color = colors.inkSecondary
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showUpgradeLimitDialog = false
                        onOpenPremium()
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = colors.primaryOrange,
                        contentColor = Color.White
                    )
                ) {
                    Text("ดูแพ็กเกจ Premium")
                }
            },
            dismissButton = {
                TextButton(onClick = { showUpgradeLimitDialog = false }) {
                    Text("ไว้ทีหลัง", color = colors.inkSecondary)
                }
            }
        )
    }
}

@Composable
private fun EmergencyContactCard(
    contact: EmergencyContactEntity,
    canDelete: Boolean,
    onCall: () -> Unit,
    onDelete: () -> Unit
) {
    val colors = LocalJaolorColors.current
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("emergency_contact_card_${contact.id}"),
        shape = RoundedCornerShape(20.dp),
        color = colors.softPeach
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .clip(CircleShape)
                    .background(Color.White),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Outlined.Person,
                    contentDescription = null,
                    tint = colors.primaryOrange,
                    modifier = Modifier.size(24.dp)
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = stringResource(R.string.emergency_contact_label),
                    style = MaterialTheme.typography.labelMedium,
                    color = colors.inkSecondary
                )
                Text(
                    text = "${contact.name} · ${contact.phoneNumber}",
                    style = MaterialTheme.typography.titleMedium,
                    color = colors.inkPrimary
                )
            }

            if (canDelete) {
                IconButton(onClick = onDelete) {
                    Icon(
                        imageVector = Icons.Rounded.DeleteOutline,
                        contentDescription = "ลบผู้ติดต่อ",
                        tint = colors.inkMuted,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            Button(
                onClick = onCall,
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = colors.primaryOrange,
                    contentColor = Color.White
                ),
                contentPadding = PaddingValues(horizontal = 18.dp, vertical = 10.dp),
                modifier = Modifier
                    .height(48.dp)
                    .testTag("emergency_call_contact_${contact.id}")
            ) {
                Text(
                    text = stringResource(R.string.emergency_call_action),
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }
}

@Composable
fun AddEmergencyContactDialog(
    onConfirm: (String, String) -> Unit,
    onDismiss: () -> Unit
) {
    val colors = LocalJaolorColors.current
    var name by rememberSaveable { mutableStateOf("") }
    var phone by rememberSaveable { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = colors.cardWhite,
        title = {
            Text(
                text = stringResource(R.string.emergency_add_contact),
                style = MaterialTheme.typography.titleLarge,
                color = colors.inkPrimary
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("ชื่อ / ความสัมพันธ์ (เช่น พ่อ, น้อง)") },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = colors.primaryOrange,
                        cursorColor = colors.primaryOrange
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = phone,
                    onValueChange = { phone = it },
                    label = { Text("เบอร์โทรศัพท์") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    shape = RoundedCornerShape(14.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = colors.primaryOrange,
                        cursorColor = colors.primaryOrange
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onConfirm(name, phone) },
                enabled = name.isNotBlank() && phone.filter { it.isDigit() }.length >= 4,
                colors = ButtonDefaults.buttonColors(
                    containerColor = colors.primaryOrange,
                    contentColor = Color.White
                )
            ) {
                Text("บันทึก")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("ยกเลิก", color = colors.inkSecondary)
            }
        }
    )
}
