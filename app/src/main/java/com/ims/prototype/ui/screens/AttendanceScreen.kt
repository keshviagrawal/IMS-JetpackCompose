package com.ims.prototype.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import com.ims.prototype.data.AppRepository
import com.ims.prototype.model.*
import com.ims.prototype.ui.theme.*
import java.util.UUID

@Composable
fun AttendanceScreen(onBack: () -> Unit) {
    val currentUser by AppRepository.currentUser.collectAsState(initial = null)

    Column(modifier = Modifier.fillMaxSize().background(BackgroundGray)) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, contentDescription = "Back") }
            Text("Attendance", style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold))
        }

        when (currentUser?.role) {
            UserRole.STUDENT -> StudentAttendanceView(currentUser)
            UserRole.TEACHER -> TeacherAttendanceView(currentUser, onBack)
            else -> ViewOnlyAttendanceView() // Admin & HR can only view
        }
    }
}

// ------ STUDENT ATTENDANCE ------
@Composable
fun StudentAttendanceView(currentUser: User?) {
    val attendanceRecords by AppRepository.attendanceRecords.collectAsState(initial = emptyList())
    val subjects by AppRepository.subjects.collectAsState(initial = emptyList())
    val myRecords = attendanceRecords.filter { it.studentId == currentUser?.userId }

    var selectedSubjectId by remember { mutableStateOf("all") }
    var selectedPeriod by remember { mutableStateOf("All Time") }
    val sdf = remember { SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()) }
    val now = remember { System.currentTimeMillis() }

    val subjectFiltered = if (selectedSubjectId == "all") myRecords else myRecords.filter { it.subjectId == selectedSubjectId }
    val filteredRecords = subjectFiltered.filter { record ->
        when (selectedPeriod) {
            "Last 7 Days" -> {
                val parsed = try { sdf.parse(record.date)?.time ?: 0L } catch (_: Exception) { 0L }
                now - parsed <= 7L * 24 * 60 * 60 * 1000
            }
            "Last 30 Days" -> {
                val parsed = try { sdf.parse(record.date)?.time ?: 0L } catch (_: Exception) { 0L }
                now - parsed <= 30L * 24 * 60 * 60 * 1000
            }
            "This Month" -> {
                val currentMonth = SimpleDateFormat("MM/yyyy", Locale.getDefault()).format(Date())
                record.date.length >= 10 && record.date.substring(3) == currentMonth
            }
            else -> true // All Time
        }
    }

    val total = filteredRecords.size.takeIf { it > 0 } ?: 1
    val presentCount = filteredRecords.count { it.status == AttendanceStatus.PRESENT }
    val absentCount = filteredRecords.count { it.status == AttendanceStatus.ABSENT }
    val lateCount = filteredRecords.count { it.status == AttendanceStatus.LATE }
    val percentage = (presentCount * 100) / total

    LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        item {
            var subjectExpanded by remember { mutableStateOf(false) }
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Box(modifier = Modifier.weight(1f)) {
                    Surface(
                        shape = RoundedCornerShape(8.dp), color = SurfaceWhite,
                        modifier = Modifier.fillMaxWidth().height(40.dp).clickable { subjectExpanded = true },
                        border = androidx.compose.foundation.BorderStroke(1.dp, OutlineGray)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                if (selectedSubjectId == "all") "Subject: All" else subjects.find { it.subjectId == selectedSubjectId }?.name ?: "All",
                                style = MaterialTheme.typography.labelSmall
                            )
                        }
                    }
                    DropdownMenu(expanded = subjectExpanded, onDismissRequest = { subjectExpanded = false }) {
                        DropdownMenuItem(text = { Text("All Subjects") }, onClick = { selectedSubjectId = "all"; subjectExpanded = false })
                        subjects.forEach { subject ->
                            DropdownMenuItem(text = { Text(subject.name) }, onClick = { selectedSubjectId = subject.subjectId; subjectExpanded = false })
                        }
                    }
                }
                Box(modifier = Modifier.weight(1f)) {
                    var periodExpanded by remember { mutableStateOf(false) }
                    Surface(
                        shape = RoundedCornerShape(8.dp), color = SurfaceWhite,
                        modifier = Modifier.fillMaxWidth().height(40.dp).clickable { periodExpanded = true },
                        border = androidx.compose.foundation.BorderStroke(1.dp, OutlineGray)
                    ) { Box(contentAlignment = Alignment.Center) { Text("Period: $selectedPeriod", style = MaterialTheme.typography.labelSmall) } }
                    DropdownMenu(expanded = periodExpanded, onDismissRequest = { periodExpanded = false }) {
                        listOf("All Time", "This Month", "Last 7 Days", "Last 30 Days").forEach { period ->
                            DropdownMenuItem(text = { Text(period) }, onClick = { selectedPeriod = period; periodExpanded = false })
                        }
                    }
                }
            }
        }

        // Summary Card
        item {
            Surface(
                shape = RoundedCornerShape(24.dp), color = SurfaceWhite,
                modifier = Modifier.fillMaxWidth().height(200.dp).shadow(4.dp, RoundedCornerShape(24.dp), spotColor = Color.Black.copy(alpha = 0.05f))
            ) {
                Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.SpaceEvenly, horizontalAlignment = Alignment.CenterHorizontally) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("$percentage%", style = MaterialTheme.typography.headlineLarge.copy(fontSize = 40.sp))
                        Text("OVERALL", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, letterSpacing = 1.sp))
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(modifier = Modifier.size(8.dp).clip(CircleShape).background(SuccessGreen))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("$presentCount", style = MaterialTheme.typography.titleMedium)
                            }
                            Text("PRESENT", style = MaterialTheme.typography.labelSmall)
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(modifier = Modifier.size(8.dp).clip(CircleShape).background(ErrorRed))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("$absentCount", style = MaterialTheme.typography.titleMedium)
                            }
                            Text("ABSENT", style = MaterialTheme.typography.labelSmall)
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(modifier = Modifier.size(8.dp).clip(CircleShape).background(PendingYellow))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("$lateCount", style = MaterialTheme.typography.titleMedium)
                            }
                            Text("LATE", style = MaterialTheme.typography.labelSmall)
                        }
                    }
                }
            }
        }

        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text("Recent Records", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                Text("See All", color = VibrantBlue, style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold))
            }
        }

        items(filteredRecords) { record ->
            Surface(
                shape = RoundedCornerShape(16.dp), color = SurfaceWhite,
                modifier = Modifier.fillMaxWidth().shadow(2.dp, RoundedCornerShape(16.dp), spotColor = Color.Black.copy(alpha = 0.05f))
            ) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.background(BackgroundGray, RoundedCornerShape(8.dp)).padding(8.dp)) {
                        Text(record.date.take(6), style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold))
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(subjects.find { it.subjectId == record.subjectId }?.name ?: record.subjectId, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold))
                        Text(record.notes ?: "No notes", style = MaterialTheme.typography.labelSmall)
                    }
                    val bg = if (record.status == AttendanceStatus.PRESENT) LightSuccessGreen else if (record.status == AttendanceStatus.ABSENT) LightErrorRed else LightPendingYellow
                    val fg = if (record.status == AttendanceStatus.PRESENT) SuccessGreen else if (record.status == AttendanceStatus.ABSENT) ErrorRed else PendingYellow
                    Surface(shape = RoundedCornerShape(12.dp), color = bg) {
                        Text(record.status.name, color = fg, modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp), style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold))
                    }
                }
            }
        }
    }
}

// ------ TEACHER ATTENDANCE ------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TeacherAttendanceView(currentUser: User?, onBack: () -> Unit) {
    val users by AppRepository.users.collectAsState(initial = emptyList())
    val batches by AppRepository.batches.collectAsState(initial = emptyList())
    val subjects by AppRepository.subjects.collectAsState(initial = emptyList())

    var selectedBatch by remember { mutableStateOf<Batch?>(null) }
    var selectedSubject by remember { mutableStateOf<Subject?>(null) }
    var date by remember {
        mutableStateOf(
            SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date())
        )
    }
    var showRoster by remember { mutableStateOf(false) }
    var showDatePicker by remember { mutableStateOf(false) }
    val datePickerState = rememberDatePickerState()

    val rosterStatus = remember { mutableStateMapOf<String, AttendanceStatus>() }
    val rosterNotes = remember { mutableStateMapOf<String, String>() }
    val showNoteField = remember { mutableStateMapOf<String, Boolean>() }
    var isUpdating by remember { mutableStateOf(false) }

    val teacherBatches = if (currentUser is Employee && currentUser.role == UserRole.TEACHER) batches.filter { currentUser.assignedBatchIds.contains(it.batchId) } else batches
    val teacherSubjects = if (currentUser is Employee && currentUser.role == UserRole.TEACHER) subjects.filter { currentUser.assignedSubjectIds.contains(it.subjectId) } else subjects
    val allRecords by AppRepository.attendanceRecords.collectAsState(initial = emptyList())
    val selectedStudents = remember(users, selectedBatch) {
        if (selectedBatch == null) {
            emptyList()
        } else {
            users
                .filterIsInstance<Student>()
                .filter { it.batchId == selectedBatch!!.batchId }
        }
    }
    val existingRecordsForSelection = remember(allRecords, selectedBatch, selectedSubject, date) {
        if (selectedBatch == null || selectedSubject == null) {
            emptyList()
        } else {
            allRecords.filter {
                it.batchId == selectedBatch!!.batchId &&
                    it.subjectId == selectedSubject!!.subjectId &&
                    it.date == date
            }
        }
    }
    val hasExistingAttendance = existingRecordsForSelection.isNotEmpty()

    if (showDatePicker) {
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        datePickerState.selectedDateMillis?.let {
                            date = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date(it))
                        }
                        showDatePicker = false
                    }
                ) {
                    Text("OK")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text("Cancel")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    var showSubmitConfirm by remember { mutableStateOf(false) }
    var showSuccessSnack by remember { mutableStateOf(false) }

    if (showSuccessSnack) {
        AlertDialog(
            onDismissRequest = { showSuccessSnack = false },
            title = { Text("Success") },
            text = { Text("Attendance submitted successfully!") },
            confirmButton = { TextButton(onClick = { showSuccessSnack = false }) { Text("OK") } }
        )
    }

    if (showSubmitConfirm) {
        AlertDialog(
            onDismissRequest = { showSubmitConfirm = false },
            title = { Text(if (isUpdating) "Confirm Update" else "Confirm Attendance Marking") },
            text = { Text("${if (isUpdating) "Update" else "Mark"} attendance for ${selectedBatch?.name ?: ""} on $date? This action will be recorded.") },
            confirmButton = {
                Button(onClick = {
                    val records = selectedStudents.map { student ->
                        val existingRecordId = existingRecordsForSelection.find { it.studentId == student.userId }?.recordId
                        AttendanceRecord(
                            recordId = existingRecordId ?: UUID.randomUUID().toString(),
                            studentId = student.userId, subjectId = selectedSubject!!.subjectId,
                            batchId = selectedBatch!!.batchId, date = date,
                            status = rosterStatus[student.userId] ?: AttendanceStatus.PRESENT,
                            notes = rosterNotes[student.userId]?.takeIf { it.isNotBlank() }
                        )
                    }
                    AppRepository.submitAttendance(records)
                    showSubmitConfirm = false
                    showSuccessSnack = true
                }) { Text(if (isUpdating) "Update" else "Mark") }
            },
            dismissButton = { TextButton(onClick = { showSubmitConfirm = false }) { Text("Cancel") } }
        )
    }

    LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        if (!showRoster) {
            item {
                Surface(
                    shape = RoundedCornerShape(16.dp), color = SurfaceWhite,
                    modifier = Modifier.fillMaxWidth().shadow(4.dp, RoundedCornerShape(16.dp), spotColor = Color.Black.copy(alpha = 0.05f))
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        Text("BATCH", style = MaterialTheme.typography.labelSmall)
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(teacherBatches) { b -> FilterChip(selected = selectedBatch == b, onClick = { selectedBatch = b }, label = { Text(b.name) }) }
                        }
                        if (teacherBatches.isEmpty()) Text("No batches assigned.", color = ErrorRed, style = MaterialTheme.typography.labelSmall)
                        
                        Text("SUBJECT", style = MaterialTheme.typography.labelSmall)
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(teacherSubjects) { s -> FilterChip(selected = selectedSubject == s, onClick = { selectedSubject = s }, label = { Text(s.name) }) }
                        }
                        if (teacherSubjects.isEmpty()) Text("No subjects assigned.", color = ErrorRed, style = MaterialTheme.typography.labelSmall)
                        Text("DATE", style = MaterialTheme.typography.labelSmall)
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = BackgroundGray,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(56.dp)
                                .clickable { showDatePicker = true }
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    Icons.Default.DateRange,
                                    tint = VibrantBlue,
                                    contentDescription = null
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Text(
                                    text = date,
                                    style = MaterialTheme.typography.bodyMedium,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                        if (selectedBatch != null && selectedSubject != null) {
                            val helperText = when {
                                selectedStudents.isEmpty() -> "No students found in the selected batch."
                                hasExistingAttendance -> "Attendance already exists for this batch, subject, and date. You can review it and update if needed."
                                else -> "No attendance found for this selection yet. You can mark it now."
                            }
                            val helperColor = when {
                                selectedStudents.isEmpty() -> ErrorRed
                                hasExistingAttendance -> PendingYellow
                                else -> SuccessGreen
                            }
                            Text(
                                helperText,
                                color = helperColor,
                                style = MaterialTheme.typography.labelSmall
                            )
                        }
                        Button(
                            onClick = {
                                if (selectedBatch != null && selectedSubject != null) {
                                    rosterStatus.clear(); rosterNotes.clear(); showNoteField.clear()
                                    isUpdating = hasExistingAttendance

                                    selectedStudents.forEach { student ->
                                        val record = existingRecordsForSelection.find { it.studentId == student.userId }
                                        rosterStatus[student.userId] = record?.status ?: AttendanceStatus.PRESENT
                                        record?.notes?.let { note ->
                                            rosterNotes[student.userId] = note
                                            showNoteField[student.userId] = true
                                        }
                                    }
                                    showRoster = true
                                }
                            },
                            modifier = Modifier.fillMaxWidth().height(48.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = VibrantBlue),
                            enabled = selectedBatch != null && selectedSubject != null && selectedStudents.isNotEmpty()
                        ) {
                            Text(
                                if (hasExistingAttendance) "Review & Update Attendance >" else "Start Marking Attendance >",
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        } else {
            val students = selectedStudents
            
            item {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(
                        if (isUpdating) "PREVIOUSLY MARKED ATTENDANCE" else "MARK ATTENDANCE",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold)
                    )
                    Text("${students.size}/${students.size} Marked", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, color = TextSecondary))
                }
            }

            item {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Button(
                        onClick = { students.forEach { rosterStatus[it.userId] = AttendanceStatus.PRESENT } },
                        modifier = Modifier.weight(1f).height(40.dp), shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = LightSuccessGreen)
                    ) { Text("Mark All Present", color = SuccessGreen, fontWeight = FontWeight.Bold) }
                    Button(
                        onClick = { students.forEach { rosterStatus[it.userId] = AttendanceStatus.ABSENT } },
                        modifier = Modifier.weight(1f).height(40.dp), shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = LightErrorRed)
                    ) { Text("Mark All Absent", color = ErrorRed, fontWeight = FontWeight.Bold) }
                }
            }

            items(students) { student ->
                Surface(
                    shape = RoundedCornerShape(16.dp), color = SurfaceWhite,
                    modifier = Modifier.fillMaxWidth().shadow(2.dp, RoundedCornerShape(16.dp), spotColor = Color.Black.copy(alpha = 0.05f))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Surface(shape = CircleShape, color = BackgroundGray, modifier = Modifier.size(40.dp)) {
                                Box(contentAlignment = Alignment.Center) { Text(student.userId.take(2).uppercase(), color = VibrantBlue, fontWeight = FontWeight.Bold) }
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(student.name, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold))
                                Text(student.userId, style = MaterialTheme.typography.labelSmall)
                            }
                            // P A L badges
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                val status = rosterStatus[student.userId] ?: AttendanceStatus.PRESENT
                                CircledStatusBadge("P", status == AttendanceStatus.PRESENT, SuccessGreen, LightSuccessGreen) { rosterStatus[student.userId] = AttendanceStatus.PRESENT }
                                CircledStatusBadge("A", status == AttendanceStatus.ABSENT, ErrorRed, LightErrorRed) { rosterStatus[student.userId] = AttendanceStatus.ABSENT }
                                CircledStatusBadge("L", status == AttendanceStatus.LATE, PendingYellow, LightPendingYellow) { rosterStatus[student.userId] = AttendanceStatus.LATE }
                            }
                        }
                        // Note logic slightly simplified
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            if (showNoteField[student.userId] == true) "− Hide Note" else "+ Add Note",
                            color = VibrantBlue,
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            modifier = Modifier.clickable { showNoteField[student.userId] = !(showNoteField[student.userId] ?: false) }
                        )
                        if (showNoteField[student.userId] == true) {
                            Spacer(modifier = Modifier.height(8.dp))
                            OutlinedTextField(
                                value = rosterNotes[student.userId] ?: "",
                                onValueChange = { rosterNotes[student.userId] = it },
                                placeholder = { Text("Add a note/remark...") },
                                modifier = Modifier.fillMaxWidth().height(56.dp),
                                shape = RoundedCornerShape(8.dp),
                                colors = OutlinedTextFieldDefaults.colors(unfocusedContainerColor = BackgroundGray, unfocusedBorderColor = Color.Transparent)
                            )
                        }
                    }
                }
            }

            item {
                Button(
                    onClick = { showSubmitConfirm = true },
                    modifier = Modifier.fillMaxWidth().height(48.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = VibrantBlue)
                ) {
                    Text(if (isUpdating) "Update Attendance" else "Mark Attendance", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun CircledStatusBadge(text: String, isSelected: Boolean, activeColor: Color, inactiveColor: Color, onClick: () -> Unit) {
    Surface(
        shape = CircleShape, color = if (isSelected) activeColor else BackgroundGray,
        modifier = Modifier.size(32.dp).clickable { onClick() }
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(text, color = if (isSelected) Color.White else TextSecondary, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold))
        }
    }
}

// ============================== VIEW-ONLY ATTENDANCE (Admin / HR) ==============================
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ViewOnlyAttendanceView() {
    val attendanceRecords by AppRepository.attendanceRecords.collectAsState(initial = emptyList())
    val users by AppRepository.users.collectAsState(initial = emptyList())
    val subjects by AppRepository.subjects.collectAsState(initial = emptyList())
    val batches by AppRepository.batches.collectAsState(initial = emptyList())

    var selectedBatchId by remember { mutableStateOf("All") }
    var selectedSubjectId by remember { mutableStateOf("All") }
    var reportMode by remember { mutableStateOf("Daily") }
    
    val sdf = remember { SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()) }
    var startDate by remember { mutableStateOf("") }
    var endDate by remember { mutableStateOf("") }
    var showStartDatePicker by remember { mutableStateOf(false) }
    var showEndDatePicker by remember { mutableStateOf(false) }
    val startDateState = rememberDatePickerState()
    val endDateState = rememberDatePickerState()

    if (showStartDatePicker) {
        DatePickerDialog(
            onDismissRequest = { showStartDatePicker = false },
            confirmButton = { TextButton(onClick = { startDateState.selectedDateMillis?.let { startDate = sdf.format(Date(it)) }; showStartDatePicker = false }) { Text("OK") } },
            dismissButton = { TextButton(onClick = { showStartDatePicker = false }) { Text("Cancel") } }
        ) { DatePicker(state = startDateState) }
    }
    if (showEndDatePicker) {
        DatePickerDialog(
            onDismissRequest = { showEndDatePicker = false },
            confirmButton = { TextButton(onClick = { endDateState.selectedDateMillis?.let { endDate = sdf.format(Date(it)) }; showEndDatePicker = false }) { Text("OK") } },
            dismissButton = { TextButton(onClick = { showEndDatePicker = false }) { Text("Cancel") } }
        ) { DatePicker(state = endDateState) }
    }

    val filteredRecords = attendanceRecords.filter { record ->
        val matchBatch = if (selectedBatchId == "All") true else record.batchId == selectedBatchId
        val matchSubject = if (selectedSubjectId == "All") true else record.subjectId == selectedSubjectId
        val matchDate = if (startDate.isNotEmpty() || endDate.isNotEmpty()) {
            val startT = if (startDate.isNotEmpty()) try { sdf.parse(startDate)?.time ?: 0L } catch(e:Exception){0L} else 0L
            val endT = if (endDate.isNotEmpty()) try { (sdf.parse(endDate)?.time ?: Long.MAX_VALUE) + 86399999L } catch(e:Exception){Long.MAX_VALUE} else Long.MAX_VALUE
            val rT = try { sdf.parse(record.date)?.time ?: 0L } catch(e:Exception){0L}
            rT in startT..endT
        } else true
        matchBatch && matchSubject && matchDate
    }

    LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        // --- Batch Stats Summary ---
        item {
            Text("Batch Overviews", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                items(batches) { batch ->
                    val batchRecords = attendanceRecords.filter { it.batchId == batch.batchId }
                    val total = batchRecords.size.takeIf { it > 0 } ?: 1
                    val present = batchRecords.count { it.status == AttendanceStatus.PRESENT }
                    val percent = (present * 100) / total
                    Surface(
                        shape = RoundedCornerShape(12.dp), color = VibrantBlue,
                        modifier = Modifier.width(140.dp).height(80.dp).shadow(4.dp, RoundedCornerShape(12.dp))
                    ) {
                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.Center) {
                            Text(batch.name, style = MaterialTheme.typography.labelSmall, color = Color.White.copy(alpha = 0.8f), maxLines = 1)
                            Text("$percent%", style = MaterialTheme.typography.headlineMedium, color = Color.White, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        // --- Filters ---
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Filters & Reports", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    var batchExpanded by remember { mutableStateOf(false) }
                    Box(modifier = Modifier.weight(1f)) {
                        Surface(
                            shape = RoundedCornerShape(8.dp), color = SurfaceWhite,
                            modifier = Modifier.fillMaxWidth().height(48.dp).clickable { batchExpanded = true },
                            border = androidx.compose.foundation.BorderStroke(1.dp, OutlineGray)
                        ) { Box(modifier = Modifier.padding(horizontal=12.dp), contentAlignment = Alignment.CenterStart) { Text(if (selectedBatchId == "All") "Batch: All" else batches.find { it.batchId == selectedBatchId }?.name ?: "All", style = MaterialTheme.typography.labelSmall) } }
                        DropdownMenu(expanded = batchExpanded, onDismissRequest = { batchExpanded = false }) {
                            DropdownMenuItem(text = { Text("All Batches") }, onClick = { selectedBatchId = "All"; batchExpanded = false })
                            batches.forEach { b -> DropdownMenuItem(text = { Text(b.name) }, onClick = { selectedBatchId = b.batchId; batchExpanded = false }) }
                        }
                    }
                    var subjectExpanded by remember { mutableStateOf(false) }
                    Box(modifier = Modifier.weight(1f)) {
                        Surface(
                            shape = RoundedCornerShape(8.dp), color = SurfaceWhite,
                            modifier = Modifier.fillMaxWidth().height(48.dp).clickable { subjectExpanded = true },
                            border = androidx.compose.foundation.BorderStroke(1.dp, OutlineGray)
                        ) { Box(modifier = Modifier.padding(horizontal=12.dp), contentAlignment = Alignment.CenterStart) { Text(if (selectedSubjectId == "All") "Subject: All" else subjects.find { it.subjectId == selectedSubjectId }?.name ?: "All", style = MaterialTheme.typography.labelSmall) } }
                        DropdownMenu(expanded = subjectExpanded, onDismissRequest = { subjectExpanded = false }) {
                            DropdownMenuItem(text = { Text("All Subjects") }, onClick = { selectedSubjectId = "All"; subjectExpanded = false })
                            subjects.forEach { s -> DropdownMenuItem(text = { Text(s.name) }, onClick = { selectedSubjectId = s.subjectId; subjectExpanded = false }) }
                        }
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Surface(
                        shape = RoundedCornerShape(8.dp), color = SurfaceWhite,
                        modifier = Modifier.weight(1f).height(48.dp).clickable { showStartDatePicker = true },
                        border = androidx.compose.foundation.BorderStroke(1.dp, OutlineGray)
                    ) { Box(modifier = Modifier.padding(horizontal=12.dp), contentAlignment = Alignment.CenterStart) { Text(if (startDate.isEmpty()) "Start Date" else startDate, style = MaterialTheme.typography.labelSmall, color = if (startDate.isEmpty()) TextSecondary else Color.Black) } }
                    Surface(
                        shape = RoundedCornerShape(8.dp), color = SurfaceWhite,
                        modifier = Modifier.weight(1f).height(48.dp).clickable { showEndDatePicker = true },
                        border = androidx.compose.foundation.BorderStroke(1.dp, OutlineGray)
                    ) { Box(modifier = Modifier.padding(horizontal=12.dp), contentAlignment = Alignment.CenterStart) { Text(if (endDate.isEmpty()) "End Date" else endDate, style = MaterialTheme.typography.labelSmall, color = if (endDate.isEmpty()) TextSecondary else Color.Black) } }
                    if (startDate.isNotEmpty() || endDate.isNotEmpty()) {
                        IconButton(onClick = { startDate = ""; endDate = "" }) { Icon(Icons.Default.Close, contentDescription = "Clear Dates", tint = ErrorRed) }
                    }
                }
            }
        }

        // --- Report Modes ---
        item {
            Row(modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("Daily", "Monthly", "Subject-wise").forEach { mode ->
                    FilterChip(selected = reportMode == mode, onClick = { reportMode = mode }, label = { Text(mode) })
                }
            }
        }

        // --- Render Data based on Report Mode ---
        if (filteredRecords.isEmpty()) {
            item {
                Box(modifier = Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
                    Text("No records found for the selected filters.", color = TextSecondary)
                }
            }
        } else {
            when (reportMode) {
                "Daily" -> {
                    items(filteredRecords.sortedByDescending { try{ sdf.parse(it.date)?.time } catch(e:Exception){0L} }) { record ->
                        val studentName = users.find { it.userId == record.studentId }?.name ?: record.studentId
                        val subjectName = subjects.find { it.subjectId == record.subjectId }?.name ?: record.subjectId
                        Surface(
                            shape = RoundedCornerShape(16.dp), color = SurfaceWhite,
                            modifier = Modifier.fillMaxWidth().shadow(2.dp, RoundedCornerShape(16.dp), spotColor = Color.Black.copy(alpha = 0.05f))
                        ) {
                            Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(studentName, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold))
                                    Text("$subjectName • ${record.date}", style = MaterialTheme.typography.labelSmall.copy(color = TextSecondary))
                                }
                                val bg = if (record.status == AttendanceStatus.PRESENT) LightSuccessGreen else if (record.status == AttendanceStatus.ABSENT) LightErrorRed else LightPendingYellow
                                val fg = if (record.status == AttendanceStatus.PRESENT) SuccessGreen else if (record.status == AttendanceStatus.ABSENT) ErrorRed else PendingYellow
                                Surface(shape = RoundedCornerShape(12.dp), color = bg) {
                                    Text(record.status.name, color = fg, modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp), style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold))
                                }
                            }
                        }
                    }
                }
                "Monthly", "Subject-wise" -> {
                    val grouped = if (reportMode == "Monthly") {
                        filteredRecords.groupBy { it.studentId }
                    } else {
                        filteredRecords.groupBy { it.subjectId }
                    }

                    items(grouped.entries.toList()) { (key, records) ->
                        val title = if (reportMode == "Monthly") users.find { it.userId == key }?.name ?: key else subjects.find { it.subjectId == key }?.name ?: key
                        val total = records.size
                        val present = records.count { it.status == AttendanceStatus.PRESENT }
                        val percent = if (total > 0) (present * 100) / total else 0

                        Surface(
                            shape = RoundedCornerShape(16.dp), color = SurfaceWhite,
                            modifier = Modifier.fillMaxWidth().shadow(2.dp, RoundedCornerShape(16.dp), spotColor = Color.Black.copy(alpha = 0.05f))
                        ) {
                            Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(title, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold))
                                    Text("Total Classes: $total | Present: $present", style = MaterialTheme.typography.labelSmall.copy(color = TextSecondary))
                                }
                                Text("$percent%", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = if (percent >= 75) SuccessGreen else ErrorRed))
                            }
                        }
                    }
                }
            }
        }
    }
}
