package com.ims.prototype.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ims.prototype.data.AppRepository
import com.ims.prototype.model.*
import com.ims.prototype.ui.theme.*
import java.util.UUID
import androidx.compose.material.icons.filled.Search
import androidx.compose.foundation.lazy.LazyRow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ManagementScreen(onBack: () -> Unit) {
    var currentTab by remember { mutableStateOf("Users") }
    var showAddUserDialog by remember { mutableStateOf(false) }
    var showAddBatchDialog by remember { mutableStateOf(false) }
    var showAddSubjectDialog by remember { mutableStateOf(false) }
    var showFabChooser by remember { mutableStateOf(false) }

    // Edit states
    var editingUser by remember { mutableStateOf<User?>(null) }
    var editingBatch by remember { mutableStateOf<Batch?>(null) }
    var editingSubject by remember { mutableStateOf<Subject?>(null) }

    // Delete confirmation states
    var deletingUserId by remember { mutableStateOf<String?>(null) }
    var deletingUserName by remember { mutableStateOf("") }
    var deletingBatchId by remember { mutableStateOf<String?>(null) }
    var deletingBatchName by remember { mutableStateOf("") }
    var deletingSubjectId by remember { mutableStateOf<String?>(null) }
    var deletingSubjectName by remember { mutableStateOf("") }

    Scaffold(
        containerColor = BackgroundGray,
        topBar = {
            Row(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back") }
                Text("Manage Data", style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold))
            }
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    if (currentTab == "Users") showAddUserDialog = true
                    else showFabChooser = true
                },
                containerColor = VibrantBlue,
                contentColor = Color.White
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add")
            }
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(selected = currentTab == "Users", onClick = { currentTab = "Users" }, label = { Text("Users") })
                FilterChip(selected = currentTab == "Academic", onClick = { currentTab = "Academic" }, label = { Text("Academic") })
            }

            Box(modifier = Modifier.weight(1f).padding(16.dp)) {
                when (currentTab) {
                    "Users" -> UsersManagementView(
                        onEditUser = { editingUser = it },
                        onDeleteUser = { id, name -> deletingUserId = id; deletingUserName = name }
                    )
                    "Academic" -> AcademicManagementView(
                        onAddSubject = { showAddSubjectDialog = true },
                        onAddBatch = { showAddBatchDialog = true },
                        onEditBatch = { editingBatch = it },
                        onEditSubject = { editingSubject = it },
                        onDeleteBatch = { id, name -> deletingBatchId = id; deletingBatchName = name },
                        onDeleteSubject = { id, name -> deletingSubjectId = id; deletingSubjectName = name }
                    )
                }
            }
        }
    }

    // --- FAB chooser for Academic tab ---
    if (showFabChooser) {
        AlertDialog(
            onDismissRequest = { showFabChooser = false },
            title = { Text("What would you like to add?") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = { showFabChooser = false; showAddBatchDialog = true },
                        modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = VibrantBlue)
                    ) { Text("Add Batch") }
                    Button(
                        onClick = { showFabChooser = false; showAddSubjectDialog = true },
                        modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = VibrantBlue)
                    ) { Text("Add Subject") }
                }
            },
            confirmButton = {},
            dismissButton = { TextButton(onClick = { showFabChooser = false }) { Text("Cancel") } }
        )
    }

    // --- Add dialogs ---
    if (showAddUserDialog) {
        AddUserDialog(onDismiss = { showAddUserDialog = false })
    }
    if (showAddBatchDialog) {
        AddBatchDialog(onDismiss = { showAddBatchDialog = false })
    }
    if (showAddSubjectDialog) {
        AddSubjectDialog(onDismiss = { showAddSubjectDialog = false })
    }

    // --- Edit dialogs ---
    editingUser?.let { user ->
        EditUserDialog(user = user, onDismiss = { editingUser = null })
    }
    editingBatch?.let { batch ->
        EditBatchDialog(batch = batch, onDismiss = { editingBatch = null })
    }
    editingSubject?.let { subject ->
        EditSubjectDialog(subject = subject, onDismiss = { editingSubject = null })
    }

    // --- Delete confirmation dialogs ---
    deletingUserId?.let { id ->
        ConfirmDeleteDialog(
            itemName = deletingUserName,
            itemType = "user",
            onConfirm = { AppRepository.deleteUser(id); deletingUserId = null },
            onDismiss = { deletingUserId = null }
        )
    }
    deletingBatchId?.let { id ->
        ConfirmDeleteDialog(
            itemName = deletingBatchName,
            itemType = "batch",
            onConfirm = { AppRepository.deleteBatch(id); deletingBatchId = null },
            onDismiss = { deletingBatchId = null }
        )
    }
    deletingSubjectId?.let { id ->
        ConfirmDeleteDialog(
            itemName = deletingSubjectName,
            itemType = "subject",
            onConfirm = { AppRepository.deleteSubject(id); deletingSubjectId = null },
            onDismiss = { deletingSubjectId = null }
        )
    }
}

// ============================== REUSABLE CONFIRM DELETE DIALOG ==============================
@Composable
fun ConfirmDeleteDialog(itemName: String, itemType: String, onConfirm: () -> Unit, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Confirm Delete") },
        text = { Text("Are you sure you want to delete $itemType \"$itemName\"? This action cannot be undone.") },
        confirmButton = {
            Button(
                onClick = onConfirm,
                colors = ButtonDefaults.buttonColors(containerColor = ErrorRed)
            ) { Text("Delete") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}

// ============================== USERS TAB ==============================
@Composable
fun UsersManagementView(onEditUser: (User) -> Unit, onDeleteUser: (String, String) -> Unit) {
    val users by AppRepository.users.collectAsState(initial = emptyList())
    var searchQuery by remember { mutableStateOf("") }
    var selectedRole by remember { mutableStateOf("All") }

    val filteredUsers = users.filter { user ->
        val matchesSearch = user.name.split(" ").any { it.startsWith(searchQuery, ignoreCase = true) } ||
                            user.email.startsWith(searchQuery, ignoreCase = true) ||
                            user.userId.startsWith(searchQuery, ignoreCase = true)
        val matchesRole = if (selectedRole == "All") true else user.role.name == selectedRole
        matchesSearch && matchesRole
    }

    LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = { Text("Search by name, email, or ID...") },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedContainerColor = SurfaceWhite,
                    focusedContainerColor = SurfaceWhite
                ),
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search") }
            )
        }
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(listOf("All", "STUDENT", "TEACHER", "HR_MANAGER", "ADMIN")) { role ->
                    FilterChip(
                        selected = selectedRole == role,
                        onClick = { selectedRole = role },
                        label = { Text(role.replace("_", " ")) }
                    )
                }
            }
        }
        items(filteredUsers) { user ->
            Surface(
                shape = RoundedCornerShape(16.dp), color = SurfaceWhite,
                modifier = Modifier.fillMaxWidth().shadow(2.dp, RoundedCornerShape(16.dp), spotColor = Color.Black.copy(alpha = 0.05f))
            ) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Surface(shape = CircleShape, color = BackgroundGray, modifier = Modifier.size(40.dp)) {
                        Box(contentAlignment = Alignment.Center) { Text(user.name.take(2).uppercase(), color = VibrantBlue, fontWeight = FontWeight.Bold) }
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(user.name, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold))
                        Text(user.email, style = MaterialTheme.typography.labelSmall.copy(color = TextSecondary))
                        Text(user.role.name, style = MaterialTheme.typography.labelSmall.copy(color = VibrantBlue))
                    }
                    if (user.role != UserRole.ADMIN) {
                        IconButton(onClick = { onEditUser(user) }) {
                            Icon(Icons.Default.Edit, contentDescription = "Edit", tint = VibrantBlue)
                        }
                        IconButton(onClick = { onDeleteUser(user.userId, user.name) }) {
                            Icon(Icons.Default.Delete, contentDescription = "Delete", tint = ErrorRed)
                        }
                    }
                }
            }
        }
    }
}

// ============================== ACADEMIC TAB ==============================
@Composable
fun AcademicManagementView(
    onAddSubject: () -> Unit, onAddBatch: () -> Unit,
    onEditBatch: (Batch) -> Unit, onEditSubject: (Subject) -> Unit,
    onDeleteBatch: (String, String) -> Unit, onDeleteSubject: (String, String) -> Unit
) {
    val batches by AppRepository.batches.collectAsState(initial = emptyList())
    val subjects by AppRepository.subjects.collectAsState(initial = emptyList())

    LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text("Batches", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                TextButton(onClick = onAddBatch) { Text("+ Add Batch", color = VibrantBlue) }
            }
        }
        items(batches) { batch ->
            Surface(shape = RoundedCornerShape(12.dp), color = SurfaceWhite, modifier = Modifier.fillMaxWidth().shadow(2.dp, RoundedCornerShape(12.dp), spotColor = Color.Black.copy(alpha = 0.05f))) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(batch.name, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold), modifier = Modifier.weight(1f))
                    IconButton(onClick = { onEditBatch(batch) }) { Icon(Icons.Default.Edit, contentDescription = "Edit", tint = VibrantBlue) }
                    IconButton(onClick = { onDeleteBatch(batch.batchId, batch.name) }) { Icon(Icons.Default.Delete, contentDescription = "Delete", tint = ErrorRed) }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(8.dp)) }

        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text("Subjects", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                TextButton(onClick = onAddSubject) { Text("+ Add Subject", color = VibrantBlue) }
            }
        }
        items(subjects) { subject ->
            Surface(shape = RoundedCornerShape(12.dp), color = SurfaceWhite, modifier = Modifier.fillMaxWidth().shadow(2.dp, RoundedCornerShape(12.dp), spotColor = Color.Black.copy(alpha = 0.05f))) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(subject.name, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold))
                        Text(subject.code, style = MaterialTheme.typography.labelSmall)
                    }
                    IconButton(onClick = { onEditSubject(subject) }) { Icon(Icons.Default.Edit, contentDescription = "Edit", tint = VibrantBlue) }
                    IconButton(onClick = { onDeleteSubject(subject.subjectId, subject.name) }) { Icon(Icons.Default.Delete, contentDescription = "Delete", tint = ErrorRed) }
                }
            }
        }
    }
}

// ============================== ADD USER DIALOG ==============================
@Composable
fun AddUserDialog(onDismiss: () -> Unit) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var selectedRole by remember { mutableStateOf(UserRole.STUDENT) }
    var selectedBatchId by remember { mutableStateOf("") }
    var salary by remember { mutableStateOf("") }
    val assignedBatches = remember { mutableStateListOf<String>() }
    val assignedSubjects = remember { mutableStateListOf<String>() }
    var expanded by remember { mutableStateOf(false) }
    var showConfirm by remember { mutableStateOf(false) }
    var conflictMessage by remember { mutableStateOf<String?>(null) }
    val allUsers by AppRepository.users.collectAsState(initial = emptyList())
    
    // Auto-ID generation
    var generatedId by remember { mutableStateOf("") }
    LaunchedEffect(selectedRole) {
        val count = AppRepository.getUserCountByRole(selectedRole) + 1
        val prefix = if (selectedRole == UserRole.STUDENT) "STU" else "EMP"
        generatedId = "${prefix}_${count.toString().padStart(3, '0')}"
    }

    val batches by AppRepository.batches.collectAsState(initial = emptyList())
    val subjects by AppRepository.subjects.collectAsState(initial = emptyList())

    val isEmailValid = email.isBlank() || (email.contains("@") && email.contains("."))
    val isSalaryBlank = salary.isBlank()
    val isSalaryValid = !isSalaryBlank && (salary.toDoubleOrNull()?.let { it > 0 } == true)
    val isPasswordValid = password.isNotBlank()
    val doPasswordsMatch = password == confirmPassword
    val isValid = name.isNotBlank() && email.isNotBlank() && isEmailValid &&
                  (selectedRole == UserRole.STUDENT || isSalaryValid) &&
                  isPasswordValid && doPasswordsMatch

    if (showConfirm) {
        AlertDialog(
            onDismissRequest = { showConfirm = false },
            title = { Text("Confirm Save") },
            text = { Text("Add ${selectedRole.name} \"$name\" to the system with ID $generatedId?") },
            confirmButton = {
                Button(onClick = {
                    val user = if (selectedRole == UserRole.STUDENT) {
                        Student(generatedId, name, email, selectedBatchId, password = password)
                    } else {
                        Employee(
                            generatedId,
                            name,
                            email,
                            selectedRole,
                            "General",
                            "Staff",
                            salary.toDoubleOrNull() ?: 50000.0,
                            assignedBatches.toList(),
                            assignedSubjects.toList(),
                            password = password
                        )
                    }
                    AppRepository.addUser(user)
                    showConfirm = false
                    onDismiss()
                }) { Text("Confirm") }
            },
            dismissButton = { TextButton(onClick = { showConfirm = false }) { Text("Go Back") } }
        )
        return
    }

    if (conflictMessage != null) {
        AlertDialog(
            onDismissRequest = { conflictMessage = null },
            title = { Text("Assignment Conflict", color = ErrorRed) },
            text = { Text(conflictMessage!!) },
            confirmButton = { Button(onClick = { conflictMessage = null }) { Text("OK") } }
        )
        return
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add New User") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(value = generatedId, onValueChange = { generatedId = it }, label = { Text("User ID (Auto-generated)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Name") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(
                    value = email, onValueChange = { email = it }, label = { Text("Email") }, modifier = Modifier.fillMaxWidth(),
                    isError = !isEmailValid, supportingText = if (!isEmailValid) { { Text("Invalid email format") } } else null
                )
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text("Password") },
                    modifier = Modifier.fillMaxWidth(),
                    visualTransformation = androidx.compose.ui.text.input.PasswordVisualTransformation()
                )
                OutlinedTextField(
                    value = confirmPassword,
                    onValueChange = { confirmPassword = it },
                    label = { Text("Confirm Password") },
                    modifier = Modifier.fillMaxWidth(),
                    visualTransformation = androidx.compose.ui.text.input.PasswordVisualTransformation()
                )

                Box {
                    OutlinedTextField(
                        value = selectedRole.name, onValueChange = {}, label = { Text("Role") },
                        modifier = Modifier.fillMaxWidth(), readOnly = true,
                        trailingIcon = { IconButton(onClick = { expanded = true }) { Icon(Icons.Default.KeyboardArrowDown, null) } }
                    )
                    val hasHr = allUsers.any { it.role == UserRole.HR_MANAGER }
                    DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                        UserRole.entries.filter { it != UserRole.ADMIN }.forEach { role ->
                            val isHrConflict = role == UserRole.HR_MANAGER && hasHr
                            DropdownMenuItem(
                                text = { 
                                    Text(
                                        text = role.name + if (isHrConflict) " (Max 1 allowed)" else "",
                                        color = if (isHrConflict) TextSecondary else Color.Unspecified
                                    ) 
                                }, 
                                onClick = { selectedRole = role; expanded = false },
                                enabled = !isHrConflict
                            )
                        }
                    }
                }

                if (selectedRole == UserRole.STUDENT) {
                    var batchExpanded by remember { mutableStateOf(false) }
                    Box {
                        OutlinedTextField(
                            value = batches.find { it.batchId == selectedBatchId }?.name ?: "Select Batch",
                            onValueChange = {}, label = { Text("Batch") },
                            modifier = Modifier.fillMaxWidth(), readOnly = true,
                            trailingIcon = { IconButton(onClick = { batchExpanded = true }) { Icon(Icons.Default.KeyboardArrowDown, null) } }
                        )
                        DropdownMenu(expanded = batchExpanded, onDismissRequest = { batchExpanded = false }) {
                            batches.forEach { b ->
                                DropdownMenuItem(text = { Text(b.name) }, onClick = { selectedBatchId = b.batchId; batchExpanded = false })
                            }
                        }
                    }
                } else {
                    OutlinedTextField(
                        value = salary, onValueChange = { salary = it }, label = { Text("Basic Salary") }, modifier = Modifier.fillMaxWidth(),
                        isError = !isSalaryValid,
                        supportingText = if (!isSalaryValid) {
                            {
                                Text(
                                    if (isSalaryBlank) "Basic salary is required for employees."
                                    else "Must be a positive number"
                                )
                            }
                        } else null
                    )
                    if (selectedRole == UserRole.TEACHER) {
                        Text("Assigned Batches", style = MaterialTheme.typography.labelSmall)
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(batches) { b ->
                                val selected = assignedBatches.contains(b.batchId)
                                FilterChip(selected = selected, onClick = { if (selected) assignedBatches.remove(b.batchId) else assignedBatches.add(b.batchId) }, label = { Text(b.name) })
                            }
                        }
                        Text("Assigned Subjects", style = MaterialTheme.typography.labelSmall)
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(subjects) { s ->
                                val selected = assignedSubjects.contains(s.subjectId)
                                FilterChip(selected = selected, onClick = { if (selected) assignedSubjects.remove(s.subjectId) else assignedSubjects.add(s.subjectId) }, label = { Text(s.name) })
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { 
                    if (selectedRole == UserRole.TEACHER) {
                        val otherTeachers = allUsers.filterIsInstance<Employee>().filter { it.role == UserRole.TEACHER && it.userId != generatedId }
                        val overlaps = mutableListOf<String>()
                        for (t in otherTeachers) {
                            val commonBatches = assignedBatches.intersect(t.assignedBatchIds.toSet())
                            val commonSubjects = assignedSubjects.intersect(t.assignedSubjectIds.toSet())
                            for (b in commonBatches) {
                                for (s in commonSubjects) {
                                    val bName = batches.find { it.batchId == b }?.name ?: b
                                    val sName = subjects.find { it.subjectId == s }?.name ?: s
                                    overlaps.add("$bName - $sName (already assigned to ${t.name})")
                                }
                            }
                        }
                        if (overlaps.isNotEmpty()) {
                            conflictMessage = "The following assignments conflict with existing teachers:\n" + overlaps.joinToString("\n")
                        } else {
                            showConfirm = true
                        }
                    } else {
                        showConfirm = true 
                    }
                },
                enabled = isValid
            ) { Text("Save") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}

// ============================== EDIT USER DIALOG ==============================
@Composable
fun EditUserDialog(user: User, onDismiss: () -> Unit) {
    var name by remember { mutableStateOf(user.name) }
    var email by remember { mutableStateOf(user.email) }
    var salary by remember { mutableStateOf(if (user is Employee) user.basicSalary.toString() else "") }
    val assignedBatches = remember { mutableStateListOf<String>().apply { if (user is Employee) addAll(user.assignedBatchIds) } }
    val assignedSubjects = remember { mutableStateListOf<String>().apply { if (user is Employee) addAll(user.assignedSubjectIds) } }
    var showConfirm by remember { mutableStateOf(false) }
    var conflictMessage by remember { mutableStateOf<String?>(null) }
    val batches by AppRepository.batches.collectAsState(initial = emptyList())
    val subjects by AppRepository.subjects.collectAsState(initial = emptyList())
    val allUsers by AppRepository.users.collectAsState(initial = emptyList())

    val isEmailValid = email.isBlank() || (email.contains("@") && email.contains("."))
    val isSalaryValid = salary.isBlank() || (salary.toDoubleOrNull()?.let { it > 0 } == true)
    val isValid = name.isNotBlank() && email.isNotBlank() && isEmailValid &&
                  (user !is Employee || (salary.isNotBlank() && isSalaryValid))

    if (showConfirm) {
        AlertDialog(
            onDismissRequest = { showConfirm = false },
            title = { Text("Confirm Changes") },
            text = { Text("Save changes to \"$name\"?") },
            confirmButton = {
                Button(onClick = {
                    val updated = when (user) {
                        is Student -> Student(
                            user.userId,
                            name,
                            email,
                            user.batchId,
                            password = user.password
                        )
                        is Employee -> Employee(
                            user.userId,
                            name,
                            email,
                            user.role,
                            user.department,
                            user.designation,
                            salary.toDoubleOrNull() ?: user.basicSalary,
                            assignedBatches.toList(),
                            assignedSubjects.toList(),
                            password = user.password
                        )
                        else -> user
                    }
                    AppRepository.addUser(updated) // REPLACE strategy updates existing
                    showConfirm = false
                    onDismiss()
                }) { Text("Confirm") }
            },
            dismissButton = { TextButton(onClick = { showConfirm = false }) { Text("Go Back") } }
        )
        return
    }

    if (conflictMessage != null) {
        AlertDialog(
            onDismissRequest = { conflictMessage = null },
            title = { Text("Assignment Conflict", color = ErrorRed) },
            text = { Text(conflictMessage!!) },
            confirmButton = { Button(onClick = { conflictMessage = null }) { Text("OK") } }
        )
        return
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Edit ${user.role.name}") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Name") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(
                    value = email, onValueChange = { email = it }, label = { Text("Email") }, modifier = Modifier.fillMaxWidth(),
                    isError = !isEmailValid, supportingText = if (!isEmailValid) { { Text("Invalid email format") } } else null
                )
                if (user is Employee) {
                    OutlinedTextField(
                        value = salary, onValueChange = { salary = it }, label = { Text("Basic Salary") }, modifier = Modifier.fillMaxWidth(),
                        isError = !isSalaryValid, supportingText = if (!isSalaryValid) { { Text("Must be a positive number") } } else null
                    )
                    if (user.role == UserRole.TEACHER) {
                        Text("Assigned Batches", style = MaterialTheme.typography.labelSmall)
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(batches) { b ->
                                val selected = assignedBatches.contains(b.batchId)
                                FilterChip(selected = selected, onClick = { if (selected) assignedBatches.remove(b.batchId) else assignedBatches.add(b.batchId) }, label = { Text(b.name) })
                            }
                        }
                        Text("Assigned Subjects", style = MaterialTheme.typography.labelSmall)
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(subjects) { s ->
                                val selected = assignedSubjects.contains(s.subjectId)
                                FilterChip(selected = selected, onClick = { if (selected) assignedSubjects.remove(s.subjectId) else assignedSubjects.add(s.subjectId) }, label = { Text(s.name) })
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { 
                    if (user.role == UserRole.TEACHER) {
                        val otherTeachers = allUsers.filterIsInstance<Employee>().filter { it.role == UserRole.TEACHER && it.userId != user.userId }
                        val overlaps = mutableListOf<String>()
                        for (t in otherTeachers) {
                            val commonBatches = assignedBatches.intersect(t.assignedBatchIds.toSet())
                            val commonSubjects = assignedSubjects.intersect(t.assignedSubjectIds.toSet())
                            for (b in commonBatches) {
                                for (s in commonSubjects) {
                                    val bName = batches.find { it.batchId == b }?.name ?: b
                                    val sName = subjects.find { it.subjectId == s }?.name ?: s
                                    overlaps.add("$bName - $sName (already assigned to ${t.name})")
                                }
                            }
                        }
                        if (overlaps.isNotEmpty()) {
                            conflictMessage = "The following assignments conflict with existing teachers:\n" + overlaps.joinToString("\n")
                        } else {
                            showConfirm = true
                        }
                    } else {
                        showConfirm = true 
                    }
                },
                enabled = isValid
            ) { Text("Save") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}

// ============================== ADD / EDIT BATCH DIALOGS ==============================
@Composable
fun AddBatchDialog(onDismiss: () -> Unit) {
    var name by remember { mutableStateOf("") }
    var showConfirm by remember { mutableStateOf(false) }

    if (showConfirm) {
        AlertDialog(
            onDismissRequest = { showConfirm = false },
            title = { Text("Confirm Save") },
            text = { Text("Add batch \"$name\" to the system?") },
            confirmButton = {
                Button(onClick = {
                    AppRepository.addBatch(Batch("batch_${UUID.randomUUID().toString().take(6)}", name))
                    showConfirm = false; onDismiss()
                }) { Text("Confirm") }
            },
            dismissButton = { TextButton(onClick = { showConfirm = false }) { Text("Go Back") } }
        )
        return
    }

    AlertDialog(
        onDismissRequest = onDismiss, title = { Text("Add Batch") },
        text = {
            val isError = name.isBlank()
            OutlinedTextField(
                value = name, onValueChange = { name = it }, label = { Text("Batch Name (e.g., CSE 2025)") }, modifier = Modifier.fillMaxWidth(),
                isError = isError, supportingText = if (isError) { { Text("Required field") } } else null
            )
        },
        confirmButton = {
            Button(onClick = { showConfirm = true }, enabled = name.isNotBlank()) { Text("Save") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}

@Composable
fun EditBatchDialog(batch: Batch, onDismiss: () -> Unit) {
    var name by remember { mutableStateOf(batch.name) }
    var showConfirm by remember { mutableStateOf(false) }

    if (showConfirm) {
        AlertDialog(
            onDismissRequest = { showConfirm = false },
            title = { Text("Confirm Changes") },
            text = { Text("Save changes to batch \"$name\"?") },
            confirmButton = {
                Button(onClick = {
                    AppRepository.addBatch(Batch(batch.batchId, name))
                    showConfirm = false; onDismiss()
                }) { Text("Confirm") }
            },
            dismissButton = { TextButton(onClick = { showConfirm = false }) { Text("Go Back") } }
        )
        return
    }

    AlertDialog(
        onDismissRequest = onDismiss, title = { Text("Edit Batch") },
        text = {
            val isError = name.isBlank()
            OutlinedTextField(
                value = name, onValueChange = { name = it }, label = { Text("Batch Name") }, modifier = Modifier.fillMaxWidth(),
                isError = isError, supportingText = if (isError) { { Text("Required field") } } else null
            )
        },
        confirmButton = {
            Button(onClick = { showConfirm = true }, enabled = name.isNotBlank()) { Text("Save") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}

// ============================== ADD / EDIT SUBJECT DIALOGS ==============================
@Composable
fun AddSubjectDialog(onDismiss: () -> Unit) {
    var name by remember { mutableStateOf("") }
    var code by remember { mutableStateOf("") }
    var showConfirm by remember { mutableStateOf(false) }

    if (showConfirm) {
        AlertDialog(
            onDismissRequest = { showConfirm = false },
            title = { Text("Confirm Save") },
            text = { Text("Add subject \"$name\" ($code) to the system?") },
            confirmButton = {
                Button(onClick = {
                    AppRepository.addSubject(Subject("sub_${UUID.randomUUID().toString().take(6)}", name, code))
                    showConfirm = false; onDismiss()
                }) { Text("Confirm") }
            },
            dismissButton = { TextButton(onClick = { showConfirm = false }) { Text("Go Back") } }
        )
        return
    }

    AlertDialog(
        onDismissRequest = onDismiss, title = { Text("Add Subject") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                val isNameError = name.isBlank()
                val isCodeError = code.isBlank()
                OutlinedTextField(
                    value = name, onValueChange = { name = it }, label = { Text("Subject Name") }, modifier = Modifier.fillMaxWidth(),
                    isError = isNameError, supportingText = if (isNameError) { { Text("Required field") } } else null
                )
                OutlinedTextField(
                    value = code, onValueChange = { code = it }, label = { Text("Course Code (e.g., CS-201)") }, modifier = Modifier.fillMaxWidth(),
                    isError = isCodeError, supportingText = if (isCodeError) { { Text("Required field") } } else null
                )
            }
        },
        confirmButton = {
            Button(onClick = { showConfirm = true }, enabled = name.isNotBlank() && code.isNotBlank()) { Text("Save") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}

@Composable
fun EditSubjectDialog(subject: Subject, onDismiss: () -> Unit) {
    var name by remember { mutableStateOf(subject.name) }
    var code by remember { mutableStateOf(subject.code) }
    var showConfirm by remember { mutableStateOf(false) }

    if (showConfirm) {
        AlertDialog(
            onDismissRequest = { showConfirm = false },
            title = { Text("Confirm Changes") },
            text = { Text("Save changes to subject \"$name\"?") },
            confirmButton = {
                Button(onClick = {
                    AppRepository.addSubject(Subject(subject.subjectId, name, code))
                    showConfirm = false; onDismiss()
                }) { Text("Confirm") }
            },
            dismissButton = { TextButton(onClick = { showConfirm = false }) { Text("Go Back") } }
        )
        return
    }

    AlertDialog(
        onDismissRequest = onDismiss, title = { Text("Edit Subject") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                val isNameError = name.isBlank()
                val isCodeError = code.isBlank()
                OutlinedTextField(
                    value = name, onValueChange = { name = it }, label = { Text("Subject Name") }, modifier = Modifier.fillMaxWidth(),
                    isError = isNameError, supportingText = if (isNameError) { { Text("Required field") } } else null
                )
                OutlinedTextField(
                    value = code, onValueChange = { code = it }, label = { Text("Course Code") }, modifier = Modifier.fillMaxWidth(),
                    isError = isCodeError, supportingText = if (isCodeError) { { Text("Required field") } } else null
                )
            }
        },
        confirmButton = {
            Button(onClick = { showConfirm = true }, enabled = name.isNotBlank() && code.isNotBlank()) { Text("Save") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}
