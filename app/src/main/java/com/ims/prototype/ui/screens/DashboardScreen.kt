package com.ims.prototype.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ims.prototype.data.AppRepository
import com.ims.prototype.model.*
import com.ims.prototype.ui.theme.*

import java.util.Calendar
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester

data class QuickAction(val title: String, val icon: ImageVector, val color: Color, val onClick: () -> Unit)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    role: String,
    onOpenHr: (String) -> Unit,
    onOpenAttendance: () -> Unit,
    onOpenSettings: () -> Unit,
    onOpenManagement: () -> Unit,
    onOpenStub: (String) -> Unit,
    onLogout: () -> Unit
) {
    val currentUser by AppRepository.currentUser.collectAsState()
    var selectedBottomNav by remember { mutableStateOf(0) }
    val searchFocusRequester = remember { FocusRequester() }
    var showLogoutConfirm by remember { mutableStateOf(false) }
    var selectedProfileUser by remember { mutableStateOf<User?>(null) }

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

    selectedProfileUser?.let { profileUser ->
        AlertDialog(
            onDismissRequest = { selectedProfileUser = null },
            title = { Text(profileUser.name) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Role: ${profileUser.role.name.replace("_", " ")}", style = MaterialTheme.typography.bodyMedium)
                    if (role == "ADMIN" || role == "HR_MANAGER") {
                        Text("Email: ${profileUser.email}", style = MaterialTheme.typography.bodyMedium)
                        Text("User ID: ${profileUser.userId}", style = MaterialTheme.typography.bodyMedium)
                        if (profileUser is Employee) {
                            Text("Department: ${profileUser.department}", style = MaterialTheme.typography.bodyMedium)
                            Text("Designation: ${profileUser.designation}", style = MaterialTheme.typography.bodyMedium)
                        }
                        if (profileUser is Student) {
                            Text("Batch: ${profileUser.batchId}", style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            },
            confirmButton = { TextButton(onClick = { selectedProfileUser = null }) { Text("Close") } }
        )
    }

    Scaffold(
        containerColor = BackgroundGray,
        bottomBar = {
            NavigationBar(
                containerColor = SurfaceWhite,
                tonalElevation = 8.dp
            ) {
                NavigationBarItem(
                    selected = selectedBottomNav == 0,
                    onClick = { selectedBottomNav = 0 },
                    icon = { Icon(Icons.Default.Home, contentDescription = null) },
                    label = { Text("Home") },
                    colors = NavigationBarItemDefaults.colors(selectedIconColor = VibrantBlue, selectedTextColor = VibrantBlue, indicatorColor = LightSuccessGreen.copy(alpha = 0f))
                )
                NavigationBarItem(
                    selected = selectedBottomNav == 1,
                    onClick = { onOpenStub("Notifications") },
                    icon = { Icon(Icons.Default.Notifications, contentDescription = null) },
                    label = { Text("Alerts") },
                    colors = NavigationBarItemDefaults.colors(selectedIconColor = VibrantBlue, selectedTextColor = VibrantBlue, indicatorColor = Color.Transparent)
                )
                NavigationBarItem(
                    selected = selectedBottomNav == 2,
                    onClick = { searchFocusRequester.requestFocus() },
                    icon = { Icon(Icons.Default.Search, contentDescription = null) },
                    label = { Text("Search") },
                    colors = NavigationBarItemDefaults.colors(selectedIconColor = VibrantBlue, selectedTextColor = VibrantBlue, indicatorColor = Color.Transparent)
                )
                NavigationBarItem(
                    selected = selectedBottomNav == 3,
                    onClick = onOpenSettings,
                    icon = { Icon(Icons.Default.Person, contentDescription = null) },
                    label = { Text("Profile") },
                    colors = NavigationBarItemDefaults.colors(selectedIconColor = VibrantBlue, selectedTextColor = VibrantBlue, indicatorColor = Color.Transparent)
                )
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Spacer(modifier = Modifier.height(16.dp))
            
            // Header
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Column {
                    val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
                    val greeting = when {
                        hour < 12 -> "Good Morning,"
                        hour < 17 -> "Good Afternoon,"
                        else -> "Good Evening,"
                    }
                    Text(greeting, style = MaterialTheme.typography.bodyLarge.copy(color = TextSecondary))
                    Text(currentUser?.name ?: "User", style = MaterialTheme.typography.headlineMedium)
                    Text(role.replace("_", " "), color = VibrantBlue, style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold))
                }
                Surface(
                    shape = CircleShape,
                    color = LightSuccessGreen,
                    modifier = Modifier.size(48.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(currentUser?.name?.take(2)?.uppercase() ?: "US", color = SuccessGreen, fontWeight = FontWeight.Bold)
                    }
                }
            }

            // Search Bar
            var searchQuery by remember { mutableStateOf("") }
            val allUsers by AppRepository.users.collectAsState(initial = emptyList())
            val matchedUsers = if (searchQuery.isNotBlank()) {
                allUsers.filter {
                    it.name.split(" ").any { word -> word.startsWith(searchQuery, ignoreCase = true) } ||
                    it.email.startsWith(searchQuery, ignoreCase = true) ||
                    it.userId.startsWith(searchQuery, ignoreCase = true)
                }
            } else emptyList()

            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = TextSecondary) },
                placeholder = { Text("Search students, employees...", color = TextSecondary) },
                modifier = Modifier.fillMaxWidth().height(56.dp).focusRequester(searchFocusRequester),
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedBorderColor = Color.Transparent,
                    focusedBorderColor = VibrantBlue,
                    unfocusedContainerColor = SurfaceWhite,
                    focusedContainerColor = SurfaceWhite
                ),
                singleLine = true
            )

            val actions = mutableListOf<QuickAction>()
            
            if (role == "STUDENT") {
                actions.add(QuickAction("My Attendance", Icons.Default.DateRange, VibrantBlue, onOpenAttendance))
                actions.add(QuickAction("Examinations", Icons.Default.Edit, PendingYellow) { onOpenStub("Examinations") })
                actions.add(QuickAction("Timetable", Icons.Default.Info, SuccessGreen) { onOpenStub("Timetable") })
                actions.add(QuickAction("Messages", Icons.Default.Email, VibrantBlue) { onOpenStub("Messages") })
            } else {
                val attendanceLabel = if (role == "TEACHER") "Mark Attendance" else "View Attendance"
                actions.add(QuickAction(attendanceLabel, Icons.Default.DateRange, VibrantBlue, onOpenAttendance))
                if (role != "ADMIN") {
                    actions.add(QuickAction("My Leaves", Icons.Default.CheckCircle, SuccessGreen) { onOpenHr("Leaves") })
                }
                actions.add(QuickAction("Payslips", Icons.Default.List, PendingYellow) { onOpenHr("Payslips") })
                
                if (role == "HR_MANAGER" || role == "ADMIN") {
                    val approvalLabel = if (role == "ADMIN") "Approvals" else "Leave Approvals"
                    actions.add(QuickAction(approvalLabel, Icons.Default.Check, ErrorRed) { onOpenHr("Approvals") })
                }
                if (role == "HR_MANAGER") {
                    actions.add(QuickAction("Generate Payslip", Icons.Default.Create, PendingYellow) { onOpenHr("Generate") })
                }
                if (role == "ADMIN") {
                    actions.add(QuickAction("Manage Data", Icons.Default.Build, TextSecondary, onOpenManagement))
                }
                actions.add(QuickAction("Timetable", Icons.Default.Info, SuccessGreen) { onOpenStub("Timetable") })
                actions.add(QuickAction("Examinations", Icons.Default.Edit, PendingYellow) { onOpenStub("Examinations") })
            }
            actions.add(QuickAction("Settings", Icons.Default.Settings, TextSecondary, onOpenSettings))
            actions.add(QuickAction("Logout", Icons.Default.ExitToApp, ErrorRed) { showLogoutConfirm = true })

            // ---- Search Results (shown when typing) ----
            if (searchQuery.isNotBlank()) {
                val matchedActions = actions.filter { it.title.contains(searchQuery, ignoreCase = true) }
                
                LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp), modifier = Modifier.weight(1f)) {
                    if (matchedActions.isNotEmpty()) {
                        item {
                            Text("Actions", style = MaterialTheme.typography.titleMedium)
                            Spacer(modifier = Modifier.height(8.dp))
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                                items(matchedActions.size) { index ->
                                    val action = matchedActions[index]
                                    Surface(
                                        shape = RoundedCornerShape(16.dp), color = SurfaceWhite,
                                        modifier = Modifier.width(160.dp).clickable { action.onClick() }.shadow(4.dp, RoundedCornerShape(16.dp), spotColor = Color.Black.copy(alpha = 0.05f))
                                    ) {
                                        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                                            Icon(action.icon, contentDescription = null, tint = action.color, modifier = Modifier.size(24.dp))
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Text(action.title, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold))
                                        }
                                    }
                                }
                            }
                        }
                    }

                    item {
                        Text("People (${matchedUsers.size})", style = MaterialTheme.typography.titleMedium)
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                    
                    if (matchedUsers.isEmpty()) {
                        item {
                            Surface(shape = RoundedCornerShape(16.dp), color = SurfaceWhite, modifier = Modifier.fillMaxWidth()) {
                                Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                                    Icon(Icons.Default.Search, contentDescription = null, tint = TextSecondary, modifier = Modifier.size(48.dp))
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text("No users found for \"$searchQuery\"", color = TextSecondary)
                                }
                            }
                        }
                    } else {
                        items(matchedUsers.size) { index ->
                            val user = matchedUsers[index]
                            Surface(
                                shape = RoundedCornerShape(16.dp), color = SurfaceWhite,
                                modifier = Modifier.fillMaxWidth().clickable { selectedProfileUser = user }.shadow(2.dp, RoundedCornerShape(16.dp), spotColor = Color.Black.copy(alpha = 0.05f))
                            ) {
                                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Surface(shape = CircleShape, color = VibrantBlue.copy(alpha = 0.1f), modifier = Modifier.size(40.dp)) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text(user.name.take(2).uppercase(), color = VibrantBlue, fontWeight = FontWeight.Bold)
                                        }
                                    }
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(user.name, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold))
                                        Text(user.email, style = MaterialTheme.typography.labelSmall.copy(color = TextSecondary))
                                    }
                                    Surface(shape = RoundedCornerShape(8.dp), color = VibrantBlue.copy(alpha = 0.1f)) {
                                        Text(
                                            user.role.name.replace("_", " "),
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                            color = VibrantBlue,
                                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                // ---- Normal Dashboard Content (when not searching) ----

                // Latest Updates
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("Latest Updates", style = MaterialTheme.typography.titleMedium)
                        Text("See All", color = VibrantBlue, style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), modifier = Modifier.clickable { onOpenStub("Notifications") })
                    }
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        item { UpdateCard("New Policy Uploaded", "OCT 12, 2026", VibrantBlue) { onOpenStub("News") } }
                        item { UpdateCard("Performance Reviews", "OCT 10, 2026", SuccessGreen) { onOpenStub("News") } }
                    }
                }

                // Quick Actions
                Column(verticalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.weight(1f)) {
                    Text("Quick Actions", style = MaterialTheme.typography.titleMedium)

                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        items(actions) { action ->
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = SurfaceWhite,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { action.onClick() }
                                    .shadow(8.dp, RoundedCornerShape(16.dp), spotColor = Color.Black.copy(alpha = 0.03f))
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp),
                                    horizontalAlignment = Alignment.Start,
                                    verticalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = action.color.copy(alpha = 0.1f),
                                        modifier = Modifier.size(40.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Icon(action.icon, contentDescription = null, tint = action.color, modifier = Modifier.size(24.dp))
                                        }
                                    }
                                    Text(action.title, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold))
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun UpdateCard(title: String, date: String, color: Color, onClick: () -> Unit = {}) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = SurfaceWhite,
        modifier = Modifier
            .width(160.dp)
            .clickable { onClick() }
            .shadow(8.dp, RoundedCornerShape(16.dp), spotColor = Color.Black.copy(alpha = 0.03f))
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Box(modifier = Modifier.fillMaxWidth().height(4.dp).background(color, RoundedCornerShape(2.dp)))
            Text(title, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold))
            Text(date, style = MaterialTheme.typography.labelSmall)
            Text("READ MORE", color = VibrantBlue, fontSize = 10.sp, fontWeight = FontWeight.Bold)
        }
    }
}
