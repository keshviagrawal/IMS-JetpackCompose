package com.ims.prototype.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ims.prototype.BuildConfig
import com.ims.prototype.data.AppRepository
import com.ims.prototype.ui.theme.*
import kotlinx.coroutines.launch

@Composable
fun SettingsScreen(onBack: () -> Unit, onLogout: () -> Unit) {
    val currentUser by AppRepository.currentUser.collectAsState()

    var selectedLanguage by remember { mutableStateOf("English") }
    var selectedTimezone by remember { mutableStateOf("IST (UTC+5:30)") }
    var selectedCurrency by remember { mutableStateOf("INR (₹)") }
    var showLanguageDialog by remember { mutableStateOf(false) }
    var showTimezoneDialog by remember { mutableStateOf(false) }
    var showCurrencyDialog by remember { mutableStateOf(false) }
    var showAboutDialog by remember { mutableStateOf(false) }
    var showStubMessage by remember { mutableStateOf<String?>(null) }
    var showChangePasswordDialog by remember { mutableStateOf(false) }

    // --- Dialogs ---
    if (showLanguageDialog) {
        SelectionDialog(
            title = "Select Language",
            options = listOf("English", "Hindi", "French", "Spanish", "German", "Japanese"),
            selected = selectedLanguage,
            onSelect = { selectedLanguage = it; showLanguageDialog = false },
            onDismiss = { showLanguageDialog = false }
        )
    }
    if (showTimezoneDialog) {
        SelectionDialog(
            title = "Select Timezone",
            options = listOf("IST (UTC+5:30)", "UTC (UTC+0:00)", "EST (UTC-5:00)", "PST (UTC-8:00)", "JST (UTC+9:00)"),
            selected = selectedTimezone,
            onSelect = { selectedTimezone = it; showTimezoneDialog = false },
            onDismiss = { showTimezoneDialog = false }
        )
    }
    if (showCurrencyDialog) {
        SelectionDialog(
            title = "Select Currency",
            options = listOf("INR (₹)", "USD ($)", "EUR (€)", "GBP (£)", "JPY (¥)"),
            selected = selectedCurrency,
            onSelect = { selectedCurrency = it; showCurrencyDialog = false },
            onDismiss = { showCurrencyDialog = false }
        )
    }
    if (showAboutDialog) {
        AlertDialog(
            onDismissRequest = { showAboutDialog = false },
            title = { Text("About IMS") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Institute Management System", style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold))
                    Text("Version: 1.0.0")
                    Text("Build: ${BuildConfig.APP_IDENTIFIER}")
                    Text("Built with Jetpack Compose + Room", style = MaterialTheme.typography.labelSmall.copy(color = TextSecondary))
                }
            },
            confirmButton = { TextButton(onClick = { showAboutDialog = false }) { Text("Close") } }
        )
    }
    showStubMessage?.let { msg ->
        AlertDialog(
            onDismissRequest = { showStubMessage = null },
            title = { Text("Coming Soon") },
            text = { Text("$msg is not yet implemented in this prototype.") },
            confirmButton = { TextButton(onClick = { showStubMessage = null }) { Text("OK") } }
        )
    }

    if (showChangePasswordDialog) {
        var oldPassword by remember { mutableStateOf("") }
        var newPassword by remember { mutableStateOf("") }
        var confirmPassword by remember { mutableStateOf("") }
        var errorMessage by remember { mutableStateOf<String?>(null) }
        val scope = rememberCoroutineScope()

        AlertDialog(
            onDismissRequest = { showChangePasswordDialog = false },
            title = { Text("Change Password") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    if (errorMessage != null) {
                        Text(errorMessage!!, color = ErrorRed, style = MaterialTheme.typography.bodySmall)
                    }
                    OutlinedTextField(
                        value = oldPassword, onValueChange = { oldPassword = it; errorMessage = null },
                        label = { Text("Current Password") },
                        visualTransformation = androidx.compose.ui.text.input.PasswordVisualTransformation()
                    )
                    OutlinedTextField(
                        value = newPassword, onValueChange = { newPassword = it; errorMessage = null },
                        label = { Text("New Password") },
                        visualTransformation = androidx.compose.ui.text.input.PasswordVisualTransformation()
                    )
                    OutlinedTextField(
                        value = confirmPassword, onValueChange = { confirmPassword = it; errorMessage = null },
                        label = { Text("Confirm New Password") },
                        visualTransformation = androidx.compose.ui.text.input.PasswordVisualTransformation()
                    )
                }
            },
            confirmButton = {
                Button(onClick = {
                    if (oldPassword != currentUser?.password) {
                        errorMessage = "Current password is incorrect"
                    } else if (newPassword.isBlank()) {
                        errorMessage = "New password cannot be empty"
                    } else if (newPassword != confirmPassword) {
                        errorMessage = "Passwords do not match"
                    } else {
                        scope.launch {
                            AppRepository.changePassword(newPassword)
                        }
                        showChangePasswordDialog = false
                    }
                }) { Text("Confirm") }
            },
            dismissButton = { TextButton(onClick = { showChangePasswordDialog = false }) { Text("Cancel") } }
        )
    }

    var showLogoutConfirm by remember { mutableStateOf(false) }
    if (showLogoutConfirm) {
        AlertDialog(
            onDismissRequest = { showLogoutConfirm = false },
            title = { Text("Confirm Logout") },
            text = { Text("Are you sure you want to logout?") },
            confirmButton = {
                Button(
                    onClick = { showLogoutConfirm = false; onLogout() },
                    colors = ButtonDefaults.buttonColors(containerColor = ErrorRed)
                ) { Text("Logout") }
            },
            dismissButton = { TextButton(onClick = { showLogoutConfirm = false }) { Text("Cancel") } }
        )
    }

    Box(modifier = Modifier.fillMaxSize().background(BackgroundGray)) {
        // Top Blue Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.35f)
                .background(VibrantBlue)
        ) {
            Column(
                modifier = Modifier.fillMaxSize().padding(top = 40.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onBack) { Icon(Icons.Default.Menu, contentDescription = "Menu", tint = Color.White) }
                    Text("IMS", style = MaterialTheme.typography.headlineSmall.copy(color = Color.White, fontWeight = FontWeight.Bold))
                    Surface(shape = CircleShape, color = Color.White.copy(alpha = 0.2f), modifier = Modifier.size(32.dp)) {
                        Icon(Icons.Default.Person, contentDescription = null, tint = Color.White, modifier = Modifier.padding(4.dp))
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))
                
                Surface(
                    shape = CircleShape,
                    color = Color.White,
                    modifier = Modifier.size(80.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(currentUser?.name?.take(2)?.uppercase() ?: "US", color = VibrantBlue, fontWeight = FontWeight.Bold, fontSize = 28.sp)
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
                Text(currentUser?.name ?: "User", style = MaterialTheme.typography.headlineMedium.copy(color = Color.White))
                Text(currentUser?.role?.name?.replace("_", " ") ?: "Role", style = MaterialTheme.typography.bodyMedium.copy(color = Color.White.copy(alpha = 0.8f)))
            }
        }

        // Foreground Card
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 60.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Spacer(modifier = Modifier.height(180.dp)) // push down

            Surface(
                shape = RoundedCornerShape(24.dp),
                color = SurfaceWhite,
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(16.dp, RoundedCornerShape(24.dp), spotColor = Color.Black.copy(alpha = 0.05f))
            ) {
                Column(
                    modifier = Modifier.padding(16.dp).verticalScroll(rememberScrollState()),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    SettingsItem(Icons.Default.Person, "Edit Profile", "") { showStubMessage = "Edit Profile" }
                    HorizontalDivider(color = OutlineGray.copy(alpha = 0.5f))
                    SettingsItem(Icons.Default.Place, "Language", selectedLanguage) { showLanguageDialog = true }
                    HorizontalDivider(color = OutlineGray.copy(alpha = 0.5f))
                    SettingsItem(Icons.Default.DateRange, "Timezone", selectedTimezone) { showTimezoneDialog = true }
                    HorizontalDivider(color = OutlineGray.copy(alpha = 0.5f))
                    SettingsItem(Icons.Default.AccountBox, "Currency", selectedCurrency) { showCurrencyDialog = true }
                    HorizontalDivider(color = OutlineGray.copy(alpha = 0.5f))
                    SettingsItem(Icons.Default.Lock, "Change Password", "") { showChangePasswordDialog = true }
                    HorizontalDivider(color = OutlineGray.copy(alpha = 0.5f))
                    SettingsItem(Icons.Default.Info, "About", "") { showAboutDialog = true }
                    
                    Spacer(modifier = Modifier.height(24.dp))

                    OutlinedButton(
                        onClick = { showLogoutConfirm = true },
                        modifier = Modifier.fillMaxWidth().height(48.dp),
                        shape = RoundedCornerShape(12.dp),
                        border = androidx.compose.foundation.BorderStroke(2.dp, ErrorRed)
                    ) {
                        Icon(Icons.Default.ExitToApp, contentDescription = null, tint = ErrorRed)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Logout", color = ErrorRed, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
fun SettingsItem(icon: ImageVector, title: String, subtitle: String, onClick: () -> Unit = {}) {
    Row(
        modifier = Modifier.fillMaxWidth().clickable { onClick() }.padding(vertical = 12.dp, horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(shape = CircleShape, color = VibrantBlue.copy(alpha = 0.1f), modifier = Modifier.size(40.dp)) {
            Icon(icon, contentDescription = null, tint = VibrantBlue, modifier = Modifier.padding(10.dp))
        }
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold))
            if (subtitle.isNotEmpty()) {
                Text(subtitle, style = MaterialTheme.typography.labelSmall)
            }
        }
        Icon(Icons.Default.KeyboardArrowRight, contentDescription = null, tint = TextSecondary)
    }
}

@Composable
fun SelectionDialog(title: String, options: List<String>, selected: String, onSelect: (String) -> Unit, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                options.forEach { option ->
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (option == selected) VibrantBlue.copy(alpha = 0.1f) else Color.Transparent,
                        modifier = Modifier.fillMaxWidth().clickable { onSelect(option) }
                    ) {
                        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            RadioButton(selected = option == selected, onClick = { onSelect(option) }, colors = RadioButtonDefaults.colors(selectedColor = VibrantBlue))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(option, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text("Close") } }
    )
}
