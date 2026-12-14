package com.grig.myanimelist.ui.common

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.grig.core.theme.AppTheme
import com.grig.myanimelist.R

/**
 * Editor for the free-text `comments` field of a MAL list entry (anime or manga).
 * Saving an empty value clears the comments on MAL.
 */
@Composable
fun ListCommentsEditor(
    comments: String,
    onCommentsChange: (String) -> Unit,
    onSave: () -> Unit,
    isSaving: Boolean,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        OutlinedTextField(
            value = comments,
            onValueChange = onCommentsChange,
            label = { Text("Comments") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 2,
            maxLines = 4
        )
        Spacer(modifier = Modifier.height(8.dp))
        Button(
            onClick = onSave,
            enabled = !isSaving,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save comments")
        }
    }
}

/** Header icon that toggles [ListCommentsEditor]; filled when the entry has comments. */
@Composable
fun ListCommentsToggle(
    hasComments: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    IconButton(onClick = onClick, modifier = modifier) {
        Icon(
            painter = painterResource(
                if (hasComments) R.drawable.ic_comment else R.drawable.ic_comment_outline
            ),
            contentDescription = "Comments",
            tint = if (hasComments) MaterialTheme.colorScheme.primary
            else MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Preview(name = "Comments Editor")
@Composable
private fun ListCommentsEditorPreview() {
    AppTheme(darkTheme = false) {
        Surface {
            Column(modifier = Modifier.padding(16.dp)) {
                ListCommentsToggle(hasComments = true, onClick = {})
                ListCommentsEditor(
                    comments = "Recommended by a friend, supposedly the best arc of the series.",
                    onCommentsChange = {},
                    onSave = {},
                    isSaving = false
                )
            }
        }
    }
}

@Preview(name = "Comments Editor - Dark")
@Composable
private fun ListCommentsEditorDarkPreview() {
    AppTheme(darkTheme = true) {
        Surface {
            Column(modifier = Modifier.padding(16.dp)) {
                ListCommentsToggle(hasComments = false, onClick = {})
                ListCommentsEditor(
                    comments = "",
                    onCommentsChange = {},
                    onSave = {},
                    isSaving = true
                )
            }
        }
    }
}
