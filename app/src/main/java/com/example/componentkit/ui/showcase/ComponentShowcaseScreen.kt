package com.example.componentkit.ui.showcase

import android.os.Build
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.componentkit.ui.components.KitButton
import com.example.componentkit.ui.components.KitButtonStyle
import com.example.componentkit.ui.components.KitCard
import com.example.componentkit.ui.components.KitSearchBar
import com.example.componentkit.ui.components.KitTextField
import com.example.componentkit.ui.components.Status
import com.example.componentkit.ui.components.StatusChip

@Composable
fun ComponentShowcaseScreen(
    useDynamic: Boolean,
    onDynamicChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    var name by rememberSaveable { mutableStateOf("") }
    var query by rememberSaveable { mutableStateOf("") }
    var expanded by rememberSaveable { mutableStateOf(false) }
    var status by rememberSaveable { mutableStateOf(Status.Pending) }
    val dynamicSupported = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S

    val gradient = if (isSystemInDarkTheme()) {
        Brush.verticalGradient(listOf(Color(0xFF3A3A3A), Color(0xFF242424), Color(0xFF121212)))
    } else {
        Brush.verticalGradient(listOf(Color(0xFFF7F7F7), Color(0xFFE2E2E2), Color(0xFFC4C4C4)))
    }

    Box(modifier = modifier.fillMaxSize().background(gradient)) {
        Scaffold(containerColor = Color.Transparent) { padding ->
            Column(
                modifier = Modifier
                    .padding(padding)
                    .padding(horizontal = 20.dp, vertical = 16.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                // Header
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        "Component Kit",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        "Reusable Material 3 components",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                // Theme section
                SectionCard(title = "Theme") {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text(
                                "Dynamic color",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                if (dynamicSupported) "Follows your wallpaper" else "Needs Android 12+",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Switch(
                            checked = useDynamic && dynamicSupported,
                            onCheckedChange = onDynamicChange,
                            enabled = dynamicSupported
                        )
                    }
                }

                // Inputs section
                SectionCard(title = "Inputs") {
                    KitTextField(
                        value = name,
                        onValueChange = { name = it },
                        label = "Your name",
                        leadingIcon = Icons.Filled.Person,
                        errorMessage = if (name.length > 20) "Maximum 20 characters" else null
                    )
                    KitSearchBar(
                        value = query,
                        onValueChange = { query = it }
                    )
                }

                // Actions section
                SectionCard(title = "Actions") {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        KitButton(
                            text = "Next status",
                            leadingIcon = Icons.Filled.SkipNext,
                            onClick = {
                                status = Status.entries[(status.ordinal + 1) % Status.entries.size]
                            }
                        )
                        KitButton(
                            text = "Reset",
                            leadingIcon = Icons.Filled.Refresh,
                            style = KitButtonStyle.Outlined,
                            onClick = { status = Status.Pending }
                        )
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            "Current status",
                            modifier = Modifier.weight(1f),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        StatusChip(status)
                    }
                }

                // Card
                KitCard(
                    title = "Lab 2-D",
                    subtitle = "Tap to see details",
                    expanded = expanded,
                    onExpandedChange = { expanded = it },
                    trailing = { StatusChip(status) }
                ) {
                    Text(
                        "Hello, ${name.ifBlank { "student" }}! This card reads only from MaterialTheme."
                    )
                }
            }
        }
    }
}

@Composable
private fun SectionCard(
    title: String,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                title,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
            )
            content()
        }
    }
}