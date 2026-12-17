package com.example.componentkit.ui.components

import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector

enum class KitButtonStyle { Filled, Tonal, Outlined }

@Composable
fun KitButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    style: KitButtonStyle = KitButtonStyle.Filled,
    leadingIcon: ImageVector? = null,
    enabled: Boolean = true
) {
    val content: @Composable RowScope.() -> Unit = {
        if (leadingIcon != null) {
            Icon(
                leadingIcon,
                contentDescription = null,
                modifier = Modifier.size(ButtonDefaults.IconSize)
            )
            Spacer(Modifier.size(ButtonDefaults.IconSpacing))
        }
        Text(text)
    }
    when (style) {
        KitButtonStyle.Filled -> Button(onClick = onClick, modifier = modifier, enabled = enabled, content = content)
        KitButtonStyle.Tonal -> FilledTonalButton(onClick = onClick, modifier = modifier, enabled = enabled, content = content)
        KitButtonStyle.Outlined -> OutlinedButton(onClick = onClick, modifier = modifier, enabled = enabled, content = content)
    }
}