package com.mahsan.navarang.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mahsan.navarang.data.model.ColorProfile
import com.mahsan.navarang.data.repository.UserPreferences
import com.mahsan.navarang.ui.theme.SlateMuted

@Composable
fun SettingsDialog(
    prefs: UserPreferences,
    onSelectProfile: (ColorProfile) -> Unit,
    onToggleLetters: () -> Unit,
    onToggleMute: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("تنظیمات نوارنگ", fontWeight = FontWeight.Black) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("پروفایل رنگی بلز:", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                ColorProfile.entries.forEach { profile ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onSelectProfile(profile) }
                            .padding(vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = prefs.colorProfile == profile,
                            onClick = { onSelectProfile(profile) }
                        )
                        Column {
                            Text(profile.titleFa, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                            Text(profile.subtitleFa, fontSize = 11.sp, color = SlateMuted)
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("نمایش حروف نت (C, D, E)", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    Switch(checked = prefs.showNoteLetters, onCheckedChange = { onToggleLetters() })
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("بی‌صدا کردن بلز", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    Switch(checked = prefs.muted, onCheckedChange = { onToggleMute() })
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("بستن", fontWeight = FontWeight.Bold)
            }
        }
    )
}
