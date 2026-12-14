package com.grig.myanimelist.ui.common

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.grig.core.theme.AppTheme

/** The user's MAL list comments, as shown at the bottom of anime and manga cards. */
@Composable
fun ListCommentsText(
    comments: String,
    modifier: Modifier = Modifier
) {
    Text(
        text = comments,
        style = MaterialTheme.typography.bodySmall,
        fontStyle = FontStyle.Italic,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        maxLines = 3,
        overflow = TextOverflow.Ellipsis,
        modifier = modifier.padding(start = 4.dp)
    )
}

@Preview(name = "Comments Text")
@Composable
private fun ListCommentsTextPreview() {
    AppTheme(darkTheme = false) {
        Surface {
            ListCommentsText(comments = "Recommended by a friend, supposedly the best arc of the series.")
        }
    }
}

@Preview(name = "Comments Text - Dark")
@Composable
private fun ListCommentsTextDarkPreview() {
    AppTheme(darkTheme = true) {
        Surface {
            ListCommentsText(comments = "Recommended by a friend, supposedly the best arc of the series.")
        }
    }
}
