package de.eachandevery.cuelens.infofeed

import de.eachandevery.cuelens.LanguageSwitch
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun NotificationConsentScreen(
    language: AppLanguage,
    notificationsEnabled: Boolean,
    onNotificationsEnabledChange: (Boolean) -> Unit,
    onLanguageChange: () -> Unit,
    onContinue: () -> Unit,
    enabled: Boolean,
    modifier: Modifier = Modifier
) {
    val strings = localizedStrings(language)
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(NotificationBackground)
            .navigationBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        LanguageSwitch(strings, onLanguageChange, Modifier.align(Alignment.End), enabled = enabled)
        Column(
            modifier = Modifier.fillMaxWidth().weight(1f)
                .padding(start = 20.dp, end = 20.dp, bottom = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = strings.notificationConsentTitle,
                    color = Color.Black,
                    style = MaterialTheme.typography.titleLarge,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = strings.notificationConsentText,
                    color = Color.Black,
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(24.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .toggleable(
                            value = notificationsEnabled,
                            enabled = enabled,
                            role = Role.Switch,
                            onValueChange = onNotificationsEnabledChange
                        ),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = strings.notificationConsentToggle,
                        color = Color.Black,
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.weight(1f)
                    )
                    Switch(
                        checked = notificationsEnabled,
                        enabled = enabled,
                        onCheckedChange = null,
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Color.White,
                            checkedTrackColor = NotificationPrimary
                        )
                    )
                }
            }
            Button(
                enabled = enabled,
                onClick = onContinue,
                shape = RoundedCornerShape(4.dp),
                colors = ButtonDefaults.buttonColors(containerColor = NotificationPrimary),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(strings.continueLabel)
            }
        }
    }
}

private val NotificationBackground = Color(0xFFD7ECE9)
private val NotificationPrimary = Color(0xFF006269)
