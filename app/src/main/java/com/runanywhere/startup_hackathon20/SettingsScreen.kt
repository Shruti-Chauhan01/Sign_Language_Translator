package com.runanywhere.startup_hackathon20

import android.content.Context
import androidx.activity.ComponentActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.runanywhere.sdk.models.ModelInfo

enum class ThemeMode {
    LIGHT,
    DARK,
    SYSTEM
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    currentMode: TranslationMode,
    availableModels: List<ModelInfo>,
    currentModelId: String?,
    onModeChange: (TranslationMode) -> Unit,
    onDownloadModel: (String) -> Unit,
    onLoadModel: (String) -> Unit,
    onRefreshModels: () -> Unit,
    onClearHistory: () -> Unit,
    onNavigateToProfile: () -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val prefs = remember {
        context.getSharedPreferences("sign_language_prefs", Context.MODE_PRIVATE)
    }

    val userName = prefs.getString("user_name", "User") ?: "User"
    val userEmail = prefs.getString("user_email", "") ?: ""

    var selectedTheme by remember {
        mutableStateOf(
            ThemeMode.valueOf(prefs.getString("theme_mode", "SYSTEM") ?: "SYSTEM")
        )
    }

    var showModelSelector by remember { mutableStateOf(false) }
    var showThemeDialog by remember { mutableStateOf(false) }
    var notificationsEnabled by remember { mutableStateOf(prefs.getBoolean("notifications", true)) }
    var autoLoadModel by remember { mutableStateOf(prefs.getBoolean("auto_load_model", false)) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Account Section
            item {
                SettingsSection(title = "Account") {
                    Card(
                        onClick = onNavigateToProfile,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(56.dp)
                                    .clip(CircleShape)
                                    .background(MaterialTheme.colorScheme.primary),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = userName.firstOrNull()?.uppercase() ?: "U",
                                    style = MaterialTheme.typography.headlineSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onPrimary
                                )
                            }
                            Spacer(modifier = Modifier.width(16.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = userName,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                if (userEmail.isNotEmpty()) {
                                    Text(
                                        text = userEmail,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            Icon(
                                Icons.Default.ArrowForward,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            // Translation Settings
            item {
                SettingsSection(title = "Translation") {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = "Translation Mode",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 4.dp)
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            FilterChip(
                                selected = currentMode == TranslationMode.SIGN_TO_TEXT,
                                onClick = { onModeChange(TranslationMode.SIGN_TO_TEXT) },
                                label = { Text("Sign → Text") },
                                leadingIcon = {
                                    Icon(Icons.Default.Face, null, Modifier.size(18.dp))
                                },
                                modifier = Modifier.weight(1f)
                            )

                            FilterChip(
                                selected = currentMode == TranslationMode.TEXT_TO_SIGN,
                                onClick = { onModeChange(TranslationMode.TEXT_TO_SIGN) },
                                label = { Text("Text → Sign") },
                                leadingIcon = {
                                    Icon(Icons.Default.Edit, null, Modifier.size(18.dp))
                                },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }

            // AI Models Section
            item {
                SettingsSection(title = "AI Models") {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        SettingsItem(
                            icon = Icons.Default.Settings,
                            title = "Manage Models",
                            subtitle = "${availableModels.size} models available",
                            onClick = { showModelSelector = !showModelSelector }
                        )

                        if (showModelSelector) {
                            Card(
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                                )
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "Available Models",
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.Bold
                                        )
                                        TextButton(onClick = onRefreshModels) {
                                            Icon(Icons.Default.Refresh, null, Modifier.size(16.dp))
                                            Spacer(Modifier.width(4.dp))
                                            Text(
                                                "Refresh",
                                                style = MaterialTheme.typography.bodySmall
                                            )
                                        }
                                    }

                                    Spacer(Modifier.height(8.dp))

                                    if (availableModels.isEmpty()) {
                                        Text(
                                            text = "No models available",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    } else {
                                        availableModels.forEach { model ->
                                            ModelItemCompact(
                                                model = model,
                                                isLoaded = model.id == currentModelId,
                                                onDownload = { onDownloadModel(model.id) },
                                                onLoad = { onLoadModel(model.id) }
                                            )
                                            if (model != availableModels.last()) {
                                                Divider(modifier = Modifier.padding(vertical = 8.dp))
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        SwitchSettingsItem(
                            icon = Icons.Default.PlayArrow,
                            title = "Auto-load Model",
                            subtitle = "Load last used model on startup",
                            checked = autoLoadModel,
                            onCheckedChange = {
                                autoLoadModel = it
                                prefs.edit().putBoolean("auto_load_model", it).apply()
                            }
                        )
                    }
                }
            }

            // Appearance Section
            item {
                SettingsSection(title = "Appearance") {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        SettingsItem(
                            icon = Icons.Default.Star,
                            title = "Theme",
                            subtitle = when (selectedTheme) {
                                ThemeMode.LIGHT -> "Light"
                                ThemeMode.DARK -> "Dark"
                                ThemeMode.SYSTEM -> "System default"
                            },
                            onClick = { showThemeDialog = true }
                        )
                    }
                }
            }

            // App Settings Section
            item {
                SettingsSection(title = "App Settings") {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        SwitchSettingsItem(
                            icon = Icons.Default.Notifications,
                            title = "Notifications",
                            subtitle = "Enable app notifications",
                            checked = notificationsEnabled,
                            onCheckedChange = {
                                notificationsEnabled = it
                                prefs.edit().putBoolean("notifications", it).apply()
                            }
                        )

                        SettingsItem(
                            icon = Icons.Default.Info,
                            title = "View Instructions",
                            subtitle = "See app tutorial again",
                            onClick = {
                                prefs.edit().putBoolean("onboarding_completed", false).apply()
                                (context as? ComponentActivity)?.recreate()
                            }
                        )
                    }
                }
            }

            // Data & Privacy Section
            item {
                SettingsSection(title = "Data & Privacy") {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        SettingsItem(
                            icon = Icons.Default.Delete,
                            title = "Clear History",
                            subtitle = "Delete all translation history",
                            onClick = onClearHistory,
                            iconTint = MaterialTheme.colorScheme.error,
                            titleColor = MaterialTheme.colorScheme.error
                        )

                        SettingsItem(
                            icon = Icons.Default.Lock,
                            title = "Privacy Policy",
                            subtitle = "View privacy policy",
                            onClick = { /* TODO */ }
                        )
                    }
                }
            }

            // About Section
            item {
                SettingsSection(title = "About") {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        SettingsItem(
                            icon = Icons.Default.Info,
                            title = "Version",
                            subtitle = "1.0.0",
                            onClick = null
                        )

                        SettingsItem(
                            icon = Icons.Default.Share,
                            title = "Share App",
                            subtitle = "Share with others",
                            onClick = { /* TODO */ }
                        )
                    }
                }
            }
        }
    }

    // Theme Selection Dialog
    if (showThemeDialog) {
        AlertDialog(
            onDismissRequest = { showThemeDialog = false },
            title = { Text("Choose Theme") },
            text = {
                Column {
                    ThemeMode.values().forEach { theme ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    selectedTheme = theme
                                    prefs.edit().putString("theme_mode", theme.name).apply()
                                    showThemeDialog = false
                                }
                                .padding(vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = selectedTheme == theme,
                                onClick = {
                                    selectedTheme = theme
                                    prefs.edit().putString("theme_mode", theme.name).apply()
                                    showThemeDialog = false
                                }
                            )
                            Spacer(Modifier.width(16.dp))
                            Text(
                                text = when (theme) {
                                    ThemeMode.LIGHT -> "Light"
                                    ThemeMode.DARK -> "Dark"
                                    ThemeMode.SYSTEM -> "System default"
                                }
                            )
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showThemeDialog = false }) {
                    Text("Close")
                }
            }
        )
    }
}

@Composable
private fun SettingsSection(
    title: String,
    content: @Composable () -> Unit
) {
    Column {
        Text(
            text = title,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            )
        ) {
            Box(modifier = Modifier.padding(16.dp)) {
                content()
            }
        }
    }
}

@Composable
private fun SettingsItem(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: (() -> Unit)?,
    iconTint: androidx.compose.ui.graphics.Color = MaterialTheme.colorScheme.primary,
    titleColor: androidx.compose.ui.graphics.Color = MaterialTheme.colorScheme.onSurface
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .then(
                if (onClick != null) Modifier.clickable(onClick = onClick)
                else Modifier
            )
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = iconTint,
            modifier = Modifier.size(24.dp)
        )
        Spacer(Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium,
                color = titleColor
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        if (onClick != null) {
            Icon(
                Icons.Default.ArrowForward,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Composable
private fun SwitchSettingsItem(
    icon: ImageVector,
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(24.dp)
        )
        Spacer(Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange
        )
    }
}

@Composable
private fun ModelItemCompact(
    model: ModelInfo,
    isLoaded: Boolean,
    onDownload: () -> Unit,
    onLoad: () -> Unit
) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = model.name,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium
                )
                if (isLoaded) {
                    Text(
                        text = "✓ Loaded",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                if (!model.isDownloaded) {
                    FilledTonalButton(
                        onClick = onDownload,
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp)
                    ) {
                        Icon(Icons.Default.KeyboardArrowDown, null, Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Download", style = MaterialTheme.typography.bodySmall)
                    }
                } else if (!isLoaded) {
                    FilledTonalButton(
                        onClick = onLoad,
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp)
                    ) {
                        Icon(Icons.Default.PlayArrow, null, Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Load", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}
