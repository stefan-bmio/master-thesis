package de.eachandevery.cuelens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import de.eachandevery.cuelens.infofeed.InfoFeedStrings

@Composable
internal fun LanguageSwitch(
    strings: InfoFeedStrings,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    val primary = Color(0xFF006269)
    OutlinedButton(
        onClick = onClick,
        enabled = enabled,
        shape = RoundedCornerShape(4.dp),
        border = BorderStroke(1.dp, primary),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = Color(0xFFD7ECE9),
            contentColor = primary
        ),
        modifier = modifier.padding(top = 16.dp, end = 16.dp).semantics {
            contentDescription = strings.languageSwitchDescription
        }
    ) {
        Text(strings.languageSwitchLabel)
    }
}
