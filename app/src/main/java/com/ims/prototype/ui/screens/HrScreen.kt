package com.ims.prototype.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import com.ims.prototype.data.AppRepository
import com.ims.prototype.model.*
import com.ims.prototype.ui.theme.*
import java.util.UUID

sealed class HrSubScreen {
    object None : HrSubScreen()
    object ApplyLeave : HrSubScreen()
    data class PayslipDetail(val payslip: Payslip) : HrSubScreen()
}

private const val TOTAL_LEAVE_ALLOWANCE_DAYS = 20L

private fun parseLeaveDate(date: String): Date? = try {
    SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).parse(date)
} catch (_: Exception) {
    null
}

private fun leaveDurationDays(leave: LeaveRequest): Long {
    val start = parseLeaveDate(leave.startDate)?.time ?: return 0L
    val end = parseLeaveDate(leave.endDate)?.time ?: return 0L
    if (end < start) return 0L
    return ((end - start) / (1000 * 60 * 60 * 24)) + 1
}

private fun usedLeaveDays(leaves: List<LeaveRequest>): Long =
    leaves
        .filter { it.status == LeaveStatus.APPROVED }
        .sumOf(::leaveDurationDays)

@Composable
fun HrScreen(onBack: () -> Unit, defaultTab: String = "Leaves") {
    val currentUser by AppRepository.currentUser.collectAsState(initial = null)
    var currentTab by remember(defaultTab) { mutableStateOf(defaultTab) }
    var subScreen by remember { mutableStateOf<HrSubScreen>(HrSubScreen.None) }

    LaunchedEffect(currentUser?.role, currentTab) {
        if (currentUser?.role == UserRole.ADMIN && currentTab == "Leaves") {
            currentTab = "Approvals"
        }
    }

    if (subScreen is HrSubScreen.ApplyLeave) {
        ApplyLeaveView(onBack = { subScreen = HrSubScreen.None }, currentUser = currentUser)
        return
    } else if (subScreen is HrSubScreen.PayslipDetail) {
        PayslipDetailView(payslip = (subScreen as HrSubScreen.PayslipDetail).payslip, onBack = { subScreen = HrSubScreen.None })
        return
    }

    if (currentUser == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            androidx.compose.material3.CircularProgressIndicator(color = VibrantBlue)
        }
        return
    }

    Column(modifier = Modifier.fillMaxSize().background(BackgroundGray)) {
        // App Bar
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back") }
            Text(
                text = when (currentTab) {
                    "Leaves" -> "My Leaves"
                    "Payslips" -> "My Payslips"
                    "Approvals" -> "Approvals"
                    else -> "Generate Payslip"
                },
                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                modifier = Modifier.weight(1f)
            )
        }

        // Tab Row for easy switching
        Row(modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            if (currentUser?.role != UserRole.ADMIN) {
                FilterChip(selected = currentTab == "Leaves", onClick = { currentTab = "Leaves" }, label = { Text("Leaves") })
            }
            FilterChip(selected = currentTab == "Payslips", onClick = { currentTab = "Payslips" }, label = { Text("Payslips") })
            
            if (currentUser?.role == UserRole.HR_MANAGER) {
                FilterChip(selected = currentTab == "Generate", onClick = { currentTab = "Generate" }, label = { Text("Generate") })
            }
            if (currentUser?.role == UserRole.HR_MANAGER || currentUser?.role == UserRole.ADMIN) {
                FilterChip(selected = currentTab == "Directory", onClick = { currentTab = "Directory" }, label = { Text("Directory") })
                FilterChip(selected = currentTab == "Approvals", onClick = { currentTab = "Approvals" }, label = { Text("Approvals") })
            }
        }
        Spacer(modifier = Modifier.height(16.dp))

        Box(modifier = Modifier.weight(1f).padding(horizontal = 16.dp)) {
            when (currentTab) {
                "Leaves" -> MyLeavesView(currentUser, onApply = { subScreen = HrSubScreen.ApplyLeave })
                "Payslips" -> MyPayslipsView(currentUser, onSelectPayslip = { subScreen = HrSubScreen.PayslipDetail(it) })
                "Generate" -> {
                    if (currentUser?.role == UserRole.HR_MANAGER) {
                        GeneratePayslipView()
                    } else {
                        androidx.compose.runtime.LaunchedEffect(Unit) { currentTab = "Payslips" }
                    }
                }
                "Directory" -> {
                    if (currentUser?.role == UserRole.HR_MANAGER || currentUser?.role == UserRole.ADMIN) {
                        EmployeeDirectoryView(currentUser)
                    } else {
                        androidx.compose.runtime.LaunchedEffect(Unit) { currentTab = "Payslips" }
                    }
                }
                "Approvals" -> ApprovalsView(currentUser)
            }
        }
    }
}

// ------ VIEW: APPLY FOR LEAVE ------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ApplyLeaveView(onBack: () -> Unit, currentUser: User?) {
    var reason by remember { mutableStateOf("") }
    var leaveType by remember { mutableStateOf("Medical Leave") }
    var expanded by remember { mutableStateOf(false) }
    var startDate by remember { mutableStateOf("") }
    var endDate by remember { mutableStateOf("") }
    var attachedFileName by remember { mutableStateOf<String?>(null) }
    var showSubmitConfirm by remember { mutableStateOf(false) }
    
    var showStartDatePicker by remember { mutableStateOf(false) }
    var showEndDatePicker by remember { mutableStateOf(false) }
    val startDateState = rememberDatePickerState()
    val endDateState = rememberDatePickerState()
    
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri != null) {
            val path = uri.path ?: ""
            val name = path.substringAfterLast("/")
            attachedFileName = if (name.length > 20) name.take(20) + "..." else name
        }
    }

    if (showStartDatePicker) {
        DatePickerDialog(
            onDismissRequest = { showStartDatePicker = false },
            confirmButton = { TextButton(onClick = { 
                startDateState.selectedDateMillis?.let {
                    startDate = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date(it))
                }
                showStartDatePicker = false 
            }) { Text("OK") } },
            dismissButton = { TextButton(onClick = { showStartDatePicker = false }) { Text("Cancel") } }
        ) { DatePicker(state = startDateState) }
    }

    if (showEndDatePicker) {
        DatePickerDialog(
            onDismissRequest = { showEndDatePicker = false },
            confirmButton = { TextButton(onClick = { 
                endDateState.selectedDateMillis?.let {
                    endDate = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date(it))
                }
                showEndDatePicker = false 
            }) { Text("OK") } },
            dismissButton = { TextButton(onClick = { showEndDatePicker = false }) { Text("Cancel") } }
        ) { DatePicker(state = endDateState) }
    }

    Column(modifier = Modifier.fillMaxSize().background(BackgroundGray)) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back") }
            Text("Apply for Leave", style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold))
        }

        LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            item {
                val leaveRequests by AppRepository.leaveRequests.collectAsState(initial = emptyList())
                val myLeaves = leaveRequests.filter { it.employeeId == currentUser?.userId }
                val approvedDays = usedLeaveDays(myLeaves)
                val available = (TOTAL_LEAVE_ALLOWANCE_DAYS - approvedDays).coerceAtLeast(0L)

                Surface(
                    shape = RoundedCornerShape(24.dp), color = VibrantBlue,
                    modifier = Modifier.fillMaxWidth().height(120.dp).shadow(8.dp, RoundedCornerShape(24.dp))
                ) {
                    Column(modifier = Modifier.padding(24.dp), verticalArrangement = Arrangement.Center) {
                        Text("AVAILABLE BALANCE", color = Color.White.copy(alpha = 0.8f), style = MaterialTheme.typography.labelSmall)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("$available Days", color = Color.White, style = MaterialTheme.typography.headlineLarge)
                    }
                }
            }

            item {
                val leaveRequests by AppRepository.leaveRequests.collectAsState(initial = emptyList())
                val myLeaves = leaveRequests.filter { it.employeeId == currentUser?.userId }
                val medicalDays = myLeaves
                    .filter { it.reason.startsWith("Medical Leave", ignoreCase = true) && it.status != LeaveStatus.REJECTED }
                    .sumOf(::leaveDurationDays)
                val pendingDays = myLeaves
                    .filter { it.status == LeaveStatus.PENDING || it.status == LeaveStatus.HR_APPROVED }
                    .sumOf(::leaveDurationDays)

                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Surface(modifier = Modifier.weight(1f), shape = RoundedCornerShape(12.dp), color = SurfaceWhite) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("MEDICAL", style = MaterialTheme.typography.labelSmall)
                            Text("$medicalDays", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        }
                    }
                    Surface(modifier = Modifier.weight(1f), shape = RoundedCornerShape(12.dp), color = SurfaceWhite) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("PENDING", style = MaterialTheme.typography.labelSmall)
                            Text("$pendingDays", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            item {
                Surface(
                    shape = RoundedCornerShape(24.dp), color = SurfaceWhite,
                    modifier = Modifier.fillMaxWidth().shadow(4.dp, RoundedCornerShape(24.dp), spotColor = Color.Black.copy(alpha = 0.05f))
                ) {
                    Column(modifier = Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        Text("LEAVE TYPE", style = MaterialTheme.typography.labelSmall)
                        Box {
                            Surface(shape = RoundedCornerShape(12.dp), color = BackgroundGray, modifier = Modifier.fillMaxWidth().height(48.dp).clickable { expanded = true }) {
                                Row(modifier = Modifier.padding(horizontal = 16.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                                    Text(leaveType, style = MaterialTheme.typography.bodyMedium)
                                    Icon(Icons.Default.KeyboardArrowDown, contentDescription = null)
                                }
                            }
                            DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                                listOf("Medical Leave", "Casual Leave", "Annual Leave", "Maternity Leave", "Others").forEach { type ->
                                    DropdownMenuItem(text = { Text(type) }, onClick = { leaveType = type; expanded = false })
                                }
                            }
                        }

                        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text("START DATE", style = MaterialTheme.typography.labelSmall)
                                Spacer(modifier = Modifier.height(8.dp))
                                Surface(shape = RoundedCornerShape(12.dp), color = BackgroundGray, modifier = Modifier.fillMaxWidth().height(52.dp).clickable { showStartDatePicker = true }) {
                                    Row(modifier = Modifier.padding(horizontal = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                                        Icon(Icons.Default.DateRange, contentDescription = null, tint = VibrantBlue, modifier = Modifier.size(20.dp))
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(if (startDate.isEmpty()) "DD/MM/YYYY" else startDate, color = if (startDate.isEmpty()) TextSecondary else MaterialTheme.colorScheme.onSurface, style = MaterialTheme.typography.bodyMedium)
                                    }
                                }
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text("END DATE", style = MaterialTheme.typography.labelSmall)
                                Spacer(modifier = Modifier.height(8.dp))
                                Surface(shape = RoundedCornerShape(12.dp), color = BackgroundGray, modifier = Modifier.fillMaxWidth().height(52.dp).clickable { showEndDatePicker = true }) {
                                    Row(modifier = Modifier.padding(horizontal = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                                        Icon(Icons.Default.DateRange, contentDescription = null, tint = VibrantBlue, modifier = Modifier.size(20.dp))
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(if (endDate.isEmpty()) "DD/MM/YYYY" else endDate, color = if (endDate.isEmpty()) TextSecondary else MaterialTheme.colorScheme.onSurface, style = MaterialTheme.typography.bodyMedium)
                                    }
                                }
                            }
                        }

                        Text("REASON FOR LEAVE", style = MaterialTheme.typography.labelSmall)
                        OutlinedTextField(
                            value = reason, onValueChange = { reason = it },
                            placeholder = { Text("Please describe your reason briefly...") },
                            modifier = Modifier.fillMaxWidth().height(100.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = OutlinedTextFieldDefaults.colors(unfocusedContainerColor = BackgroundGray, unfocusedBorderColor = Color.Transparent)
                        )

                        val isAttached = attachedFileName != null
                        Surface(shape = RoundedCornerShape(12.dp), color = if (isAttached) LightSuccessGreen else BackgroundGray, modifier = Modifier.fillMaxWidth().height(48.dp).clickable { launcher.launch("*/*") }) {
                            Row(modifier = Modifier.padding(horizontal = 16.dp), verticalAlignment = Alignment.CenterVertically) {
                                Icon(if (isAttached) Icons.Default.CheckCircle else Icons.Default.Build, contentDescription = null, tint = if (isAttached) SuccessGreen else TextSecondary, modifier = Modifier.size(20.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                val attachLabel = if (leaveType == "Medical Leave") "Attach medical certificate" else "Attach supporting document"
                                Text(if (isAttached) "Attached: $attachedFileName" else attachLabel, style = MaterialTheme.typography.bodyMedium, color = if (isAttached) SuccessGreen else Color.Unspecified, modifier = Modifier.weight(1f))
                                if (!isAttached) Icon(Icons.Default.Add, contentDescription = null, tint = TextSecondary)
                            }
                        }

                        val isDateValid = if (startDate.isNotEmpty() && endDate.isNotEmpty()) {
                            try {
                                val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                                val start = sdf.parse(startDate)?.time ?: 0L
                                val end = sdf.parse(endDate)?.time ?: 0L
                                start <= end
                            } catch (e: Exception) { false }
                        } else true

                        if (!isDateValid && startDate.isNotEmpty() && endDate.isNotEmpty()) {
                            Text("End date cannot be before start date.", color = ErrorRed, style = MaterialTheme.typography.labelSmall)
                        }

                        Button(
                            modifier = Modifier.fillMaxWidth().height(56.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = VibrantBlue),
                            enabled = startDate.isNotEmpty() && endDate.isNotEmpty() && reason.isNotEmpty() && isDateValid,
                            onClick = { showSubmitConfirm = true }
                        ) {
                            Text("Submit Request", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            if (showSubmitConfirm) {
                item {
                    AlertDialog(
                        onDismissRequest = { showSubmitConfirm = false },
                        title = { Text("Confirm Leave Application") },
                        text = { Text("Submit $leaveType from $startDate to $endDate?") },
                        confirmButton = {
                            Button(onClick = {
                                AppRepository.applyLeave(LeaveRequest(UUID.randomUUID().toString(), currentUser?.userId ?: "unknown", startDate, endDate, "$leaveType: $reason", LeaveStatus.PENDING))
                                showSubmitConfirm = false
                                onBack()
                            }) { Text("Submit") }
                        },
                        dismissButton = { TextButton(onClick = { showSubmitConfirm = false }) { Text("Cancel") } }
                    )
                }
            }

            item {
                Surface(shape = RoundedCornerShape(16.dp), color = LightPendingYellow, modifier = Modifier.fillMaxWidth()) {
                    Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.Top) {
                        Icon(Icons.Default.Info, contentDescription = null, tint = PendingYellow)
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text("Approval Workflow", style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold))
                            Text("Your request will be sent to Department Head and HR for final verification.", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                        }
                    }
                }
            }
        }
    }
}

// ------ VIEW: PAYSLIP DETAIL ------
@Composable
fun PayslipDetailView(payslip: Payslip, onBack: () -> Unit) {
    val users by AppRepository.users.collectAsState(initial = emptyList())
    val employee = users.filterIsInstance<Employee>().find { it.userId == payslip.employeeId }
    val employeeName = employee?.name ?: payslip.employeeId
    val employeeInfo = if (employee != null) "${employee.designation} - ${employee.department}" else "Employee"
    var showDownloadSnack by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize().background(BackgroundGray)) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back") }
            Text("Payslip Details", style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold))
        }

        LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            item {
                Surface(
                    shape = RoundedCornerShape(24.dp), color = VibrantBlue,
                    modifier = Modifier.fillMaxWidth().shadow(8.dp, RoundedCornerShape(24.dp))
                ) {
                    Column(modifier = Modifier.padding(24.dp)) {
                        Text("EMPLOYEE PROFILE", color = Color.White.copy(alpha = 0.8f), style = MaterialTheme.typography.labelSmall)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(employeeName, color = Color.White, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text(employeeInfo, color = Color.White.copy(alpha = 0.8f), style = MaterialTheme.typography.bodyMedium)
                        
                        Spacer(modifier = Modifier.height(24.dp))
                        Text("NET PAY", color = Color.White.copy(alpha = 0.8f), style = MaterialTheme.typography.labelSmall)
                        Text("₹${payslip.netPay}", color = Color.White, style = MaterialTheme.typography.headlineLarge)
                    }
                }
            }

            item {
                Surface(
                    shape = RoundedCornerShape(24.dp), color = SurfaceWhite,
                    modifier = Modifier.fillMaxWidth().shadow(4.dp, RoundedCornerShape(24.dp), spotColor = Color.Black.copy(alpha = 0.05f))
                ) {
                    Column(modifier = Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        Text("EARNINGS BREAKDOWN", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) { Text("Basic Pay"); Text("₹${payslip.basicPay}", fontWeight = FontWeight.Bold) }
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) { Text("House Rent Allowance"); Text("₹${payslip.basicPay * 0.2}", fontWeight = FontWeight.Bold) }
                        HorizontalDivider(color = OutlineGray)
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) { Text("Gross Earnings", fontWeight = FontWeight.Bold); Text("₹${payslip.basicPay * 1.2}", fontWeight = FontWeight.Bold) }
                        
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("DEDUCTIONS", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) { Text("Tax (TDS)", color = TextSecondary); Text("-₹${payslip.deductions}", color = ErrorRed, fontWeight = FontWeight.Bold) }
                        HorizontalDivider(color = OutlineGray)
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) { Text("Total Deductions", color = ErrorRed, fontWeight = FontWeight.Bold); Text("-₹${payslip.deductions}", color = ErrorRed, fontWeight = FontWeight.Bold) }
                        
                        Spacer(modifier = Modifier.height(8.dp))
                        Surface(shape = RoundedCornerShape(12.dp), color = BackgroundGray, modifier = Modifier.fillMaxWidth()) {
                            Row(modifier = Modifier.padding(16.dp).fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("Net Payable", fontWeight = FontWeight.Bold)
                                Text("₹${payslip.netPay}", fontWeight = FontWeight.Bold, color = SuccessGreen)
                            }
                        }
                    }
                }
            }

            item {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
                    if (payslip.status == PayslipStatus.APPROVED) {
                        Icon(Icons.Default.CheckCircle, contentDescription = null, tint = SuccessGreen)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Approved on ${payslip.approvedDate ?: "Unknown Date"}", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                    } else if (payslip.status == PayslipStatus.PENDING) {
                        Icon(Icons.Default.Info, contentDescription = null, tint = PendingYellow)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Pending Approval", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                    } else {
                        Icon(Icons.Default.Close, contentDescription = null, tint = ErrorRed)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Rejected", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                    }
                }
            }

            item {
                Button(
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = VibrantBlue),
                    onClick = { showDownloadSnack = true }
                ) {
                    Icon(Icons.Default.KeyboardArrowDown, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Download PDF", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }
            }

            if (showDownloadSnack) {
                item {
                    Surface(shape = RoundedCornerShape(12.dp), color = LightSuccessGreen, modifier = Modifier.fillMaxWidth()) {
                        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = SuccessGreen)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Payslip PDF downloaded successfully (simulated)", color = SuccessGreen, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }
    }
}

// ------ VIEW 1: MY LEAVES ------
@Composable
fun MyLeavesView(currentUser: User?, onApply: () -> Unit) {
    val leaveRequests by AppRepository.leaveRequests.collectAsState(initial = emptyList())
    val myLeaves = leaveRequests.filter { it.employeeId == currentUser?.userId }
    var filterState by remember { mutableStateOf("All") }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            // Segmentation
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                listOf("All", "Pending", "Approved", "Rejected").forEach { state ->
                    val isSelected = filterState == state
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = if (isSelected) VibrantBlue else SurfaceWhite,
                        modifier = Modifier.clickable { filterState = state },
                        border = if (isSelected) null else androidx.compose.foundation.BorderStroke(1.dp, OutlineGray)
                    ) {
                        Text(
                            state, modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp),
                            color = if (isSelected) SurfaceWhite else VibrantBlue,
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold)
                        )
                    }
                }
            }

            val displayedLeaves = when (filterState) {
                "Pending" -> myLeaves.filter { it.status == LeaveStatus.PENDING || it.status == LeaveStatus.HR_APPROVED }
                "Approved" -> myLeaves.filter { it.status == LeaveStatus.APPROVED }
                "Rejected" -> myLeaves.filter { it.status == LeaveStatus.REJECTED }
                else -> myLeaves
            }

            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(displayedLeaves) { leave ->
                    Surface(
                        shape = RoundedCornerShape(16.dp), color = SurfaceWhite,
                        modifier = Modifier.fillMaxWidth().shadow(4.dp, RoundedCornerShape(16.dp), spotColor = Color.Black.copy(alpha = 0.05f))
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text("${leave.startDate} — ${leave.endDate}", style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold))
                                    Text(leave.reason, style = MaterialTheme.typography.bodyMedium.copy(color = TextSecondary))
                                }
                                StatusBadge(leave.status.name)
                            }
                            if (!leave.hrRemarks.isNullOrBlank()) {
                                Text("HR Remark: ${leave.hrRemarks}", style = MaterialTheme.typography.labelSmall.copy(color = VibrantBlue))
                            }
                            if (!leave.adminRemarks.isNullOrBlank()) {
                                Text("Admin Remark: ${leave.adminRemarks}", style = MaterialTheme.typography.labelSmall.copy(color = SuccessGreen))
                            }
                        }
                    }
                }
            }
        }

        // Apply FAB
        FloatingActionButton(
            onClick = onApply,
            containerColor = VibrantBlue,
            contentColor = Color.White,
            modifier = Modifier.align(Alignment.BottomEnd).padding(16.dp)
        ) {
            Icon(Icons.Default.Add, contentDescription = "Apply Leave")
        }
    }
}

// ------ VIEW 2: MY PAYSLIPS ------
@Composable
fun MyPayslipsView(currentUser: User?, onSelectPayslip: (Payslip) -> Unit) {
    val payslips by AppRepository.payslips.collectAsState(initial = emptyList())
    val myPayslips = payslips.filter { it.employeeId == currentUser?.userId }
    val visiblePayslips = if (currentUser?.role == UserRole.TEACHER) {
        myPayslips.filter { it.status == PayslipStatus.APPROVED }
    } else {
        myPayslips
    }
    val totalNet = visiblePayslips.sumOf { it.netPay }

    Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        // Big Blue Card
        Surface(
            shape = RoundedCornerShape(24.dp), color = VibrantBlue,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                Text("FINANCIAL YEAR NET", color = Color.White.copy(alpha = 0.8f), style = MaterialTheme.typography.labelSmall)
                Spacer(modifier = Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.Bottom) {
                    Text("₹$totalNet", color = Color.White, style = MaterialTheme.typography.headlineLarge)
                    Text(" INR", color = Color.White.copy(alpha = 0.8f), modifier = Modifier.padding(bottom = 6.dp))
                }
            }
        }

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("STATEMENT HISTORY", style = MaterialTheme.typography.labelSmall)
            Text("RECENT 6 MONTHS", style = MaterialTheme.typography.labelSmall, color = VibrantBlue)
        }

        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(visiblePayslips) { payslip ->
                Surface(
                    shape = RoundedCornerShape(16.dp), color = SurfaceWhite,
                    modifier = Modifier.fillMaxWidth().clickable { onSelectPayslip(payslip) }.shadow(4.dp, RoundedCornerShape(16.dp), spotColor = Color.Black.copy(alpha = 0.05f))
                ) {
                    Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Surface(shape = RoundedCornerShape(8.dp), color = BackgroundGray, modifier = Modifier.size(48.dp)) {
                            Icon(Icons.AutoMirrored.Filled.List, contentDescription = null, tint = VibrantBlue, modifier = Modifier.padding(12.dp))
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text("${payslip.month} ${payslip.year}", style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold))
                            Text("Emp ID: ${payslip.employeeId}", style = MaterialTheme.typography.bodyMedium.copy(color = TextSecondary))
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text("₹${payslip.netPay}", style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold))
                            Text(payslip.status.name, style = MaterialTheme.typography.labelSmall, color = if (payslip.status == PayslipStatus.APPROVED) SuccessGreen else PendingYellow)
                        }
                    }
                }
            }
        }

        if (currentUser?.role == UserRole.TEACHER && visiblePayslips.isEmpty()) {
            Surface(shape = RoundedCornerShape(16.dp), color = SurfaceWhite, modifier = Modifier.fillMaxWidth()) {
                Text(
                    "Payslips will appear here after HR generates them and Admin approves them.",
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.bodyMedium.copy(color = TextSecondary)
                )
            }
        }
    }
}

// ------ VIEW 3: GENERATE PAYSLIP ------
@Composable
fun GeneratePayslipView() {
    val users by AppRepository.users.collectAsState(initial = emptyList())
    val employees = users.filterIsInstance<Employee>().filter { it.role == UserRole.TEACHER }
    var selectedEmpId by remember { mutableStateOf("") }
    var month by remember { mutableStateOf("March") }
    var year by remember { mutableStateOf("2026") }

    var computedPayslip by remember { mutableStateOf<Payslip?>(null) }
    var showGenerateConfirm by remember { mutableStateOf(false) }

    if (showGenerateConfirm && computedPayslip != null) {
        AlertDialog(
            onDismissRequest = { showGenerateConfirm = false },
            title = { Text("Confirm Payslip Generation") },
            text = { Text("Generate this payslip for admin approval? It will stay pending until approved.") },
            confirmButton = {
                Button(onClick = {
                    AppRepository.generatePayslip(computedPayslip!!)
                    computedPayslip = null
                    showGenerateConfirm = false
                }, colors = ButtonDefaults.buttonColors(containerColor = SuccessGreen)) { Text("Confirm") }
            },
            dismissButton = { TextButton(onClick = { showGenerateConfirm = false }) { Text("Cancel") } }
        )
    }

    LazyColumn(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        item {
            Surface(
                shape = RoundedCornerShape(16.dp), color = SurfaceWhite,
                modifier = Modifier.fillMaxWidth().shadow(4.dp, RoundedCornerShape(16.dp), spotColor = Color.Black.copy(alpha = 0.05f))
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    Text("EMPLOYEE", style = MaterialTheme.typography.labelSmall)
                    var empSearchQuery by remember { mutableStateOf("") }
                    OutlinedTextField(
                        value = empSearchQuery, onValueChange = { empSearchQuery = it },
                        placeholder = { Text("Search by name...") },
                        modifier = Modifier.fillMaxWidth().height(48.dp),
                        shape = RoundedCornerShape(8.dp),
                        colors = OutlinedTextFieldDefaults.colors(unfocusedContainerColor = BackgroundGray, unfocusedBorderColor = Color.Transparent),
                        singleLine = true,
                        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = TextSecondary, modifier = Modifier.size(18.dp)) }
                    )
                    val filteredEmployees = if (empSearchQuery.isBlank()) employees else employees.filter { it.name.contains(empSearchQuery, ignoreCase = true) }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.horizontalScroll(rememberScrollState())) {
                        filteredEmployees.forEach { emp ->
                            FilterChip(selected = emp.userId == selectedEmpId, onClick = { selectedEmpId = emp.userId }, label = { Text(emp.name) })
                        }
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        var monthExpanded by remember { mutableStateOf(false) }
                        Box(modifier = Modifier.weight(1f)) {
                            OutlinedTextField(
                                value = month, onValueChange = {}, label = { Text("MONTH") }, modifier = Modifier.fillMaxWidth(), readOnly = true,
                                trailingIcon = { IconButton(onClick = { monthExpanded = true }) { Icon(Icons.Default.KeyboardArrowDown, null) } }
                            )
                            DropdownMenu(expanded = monthExpanded, onDismissRequest = { monthExpanded = false }) {
                                listOf("January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December").forEach { m ->
                                    DropdownMenuItem(text = { Text(m) }, onClick = { month = m; monthExpanded = false })
                                }
                            }
                        }
                        
                        var yearExpanded by remember { mutableStateOf(false) }
                        Box(modifier = Modifier.weight(1f)) {
                            OutlinedTextField(
                                value = year, onValueChange = {}, label = { Text("YEAR") }, modifier = Modifier.fillMaxWidth(), readOnly = true,
                                trailingIcon = { IconButton(onClick = { yearExpanded = true }) { Icon(Icons.Default.KeyboardArrowDown, null) } }
                            )
                            DropdownMenu(expanded = yearExpanded, onDismissRequest = { yearExpanded = false }) {
                                listOf("2024", "2025", "2026", "2027").forEach { y ->
                                    DropdownMenuItem(text = { Text(y) }, onClick = { year = y; yearExpanded = false })
                                }
                            }
                        }
                    }

                    Button(
                        modifier = Modifier.fillMaxWidth().height(48.dp),
                        onClick = {
                            val emp = employees.find { it.userId == selectedEmpId }
                            if (emp != null) {
                                val hra = emp.basicSalary * 0.2
                                val deductions = emp.basicSalary * 0.1
                                computedPayslip = Payslip(
                                    payslipId = UUID.randomUUID().toString(), employeeId = emp.userId,
                                    month = month, year = year, basicPay = emp.basicSalary,
                                    deductions = deductions, netPay = (emp.basicSalary + hra - deductions),
                                    status = PayslipStatus.PENDING
                                )
                            }
                        },
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = VibrantBlue)
                    ) {
                        Icon(Icons.Default.Build, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Compute", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        if (computedPayslip != null) {
            item {
                Surface(
                    shape = RoundedCornerShape(16.dp), color = Color.Transparent,
                    modifier = Modifier.fillMaxWidth().border(2.dp, VibrantBlue.copy(alpha = 0.5f), RoundedCornerShape(16.dp))
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Info, contentDescription = null, tint = VibrantBlue)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Payslip Preview", color = VibrantBlue, style = MaterialTheme.typography.titleMedium)
                        }
                        HorizontalDivider()
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Basic Pay"); Text("₹${computedPayslip!!.basicPay}")
                        }
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Deductions", color = ErrorRed); Text("-₹${computedPayslip!!.deductions}", color = ErrorRed)
                        }
                        HorizontalDivider()
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Column {
                                Text("FINAL AMOUNT", style = MaterialTheme.typography.labelSmall)
                                Text("For the month of ${computedPayslip!!.month} ${computedPayslip!!.year}", style = MaterialTheme.typography.labelSmall.copy(color = TextSecondary))
                            }
                            Text("₹${computedPayslip!!.netPay}", style = MaterialTheme.typography.headlineMedium.copy(color = SuccessGreen))
                        }
                    }
                }
            }

            item {
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Button(
                        modifier = Modifier.weight(1f).height(48.dp), shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = SuccessGreen),
                        onClick = { showGenerateConfirm = true }
                    ) {
                        Text("Generate for Approval", fontWeight = FontWeight.Bold)
                    }
                    Button(
                        modifier = Modifier.weight(1f).height(48.dp), shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = ErrorRed),
                        onClick = { computedPayslip = null }
                    ) {
                        Text("Reject", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

// ------ VIEW 4: LEAVE APPROVALS ------
@Composable
fun ApprovalsView(currentUser: User?) {
    val leaveRequests by AppRepository.leaveRequests.collectAsState(initial = emptyList())
    val payslips by AppRepository.payslips.collectAsState(initial = emptyList())
    val users by AppRepository.users.collectAsState(initial = emptyList())
    var searchQuery by remember { mutableStateOf("") }
    var viewHistory by remember { mutableStateOf(false) }
    var approvalType by remember(currentUser?.role) {
        mutableStateOf(if (currentUser?.role == UserRole.ADMIN) "Payslips" else "Leaves")
    }
    
    val displayLeaves = leaveRequests.filter { leave ->
        val requester = users.find { it.userId == leave.employeeId }
        val isRequesterHr = requester?.role == UserRole.HR_MANAGER
        
        val matchesRole = if (currentUser?.role == UserRole.HR_MANAGER) {
            if (viewHistory) (leave.status == LeaveStatus.HR_APPROVED || leave.status == LeaveStatus.APPROVED || leave.status == LeaveStatus.REJECTED) && !isRequesterHr
            else leave.status == LeaveStatus.PENDING && !isRequesterHr
        } else if (currentUser?.role == UserRole.ADMIN) {
            if (viewHistory) (leave.status == LeaveStatus.APPROVED || leave.status == LeaveStatus.REJECTED)
            else (leave.status == LeaveStatus.HR_APPROVED && !isRequesterHr) || (leave.status == LeaveStatus.PENDING && isRequesterHr)
        } else {
            false
        }

        val matchesSearch = if (searchQuery.isBlank()) true else {
            val name = requester?.name ?: leave.employeeId
            name.contains(searchQuery, ignoreCase = true) || leave.employeeId.contains(searchQuery, ignoreCase = true)
        }

        matchesRole && matchesSearch
    }

    val displayPayslips = payslips.filter { payslip ->
        if (currentUser?.role != UserRole.ADMIN) return@filter false
        val employee = users.find { it.userId == payslip.employeeId }
        val matchesStatus = if (viewHistory) {
            payslip.status == PayslipStatus.APPROVED || payslip.status == PayslipStatus.REJECTED
        } else {
            payslip.status == PayslipStatus.PENDING
        }
        val matchesSearch = if (searchQuery.isBlank()) true else {
            val name = employee?.name ?: payslip.employeeId
            name.contains(searchQuery, ignoreCase = true) || payslip.employeeId.contains(searchQuery, ignoreCase = true)
        }
        matchesStatus && matchesSearch
    }

    LazyColumn(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                if (currentUser?.role == UserRole.ADMIN) {
                    FilterChip(selected = approvalType == "Payslips", onClick = { approvalType = "Payslips" }, label = { Text("Payslips") })
                    FilterChip(selected = approvalType == "Leaves", onClick = { approvalType = "Leaves" }, label = { Text("Leaves") })
                }
                FilterChip(selected = !viewHistory, onClick = { viewHistory = false }, label = { Text("Pending") })
                FilterChip(selected = viewHistory, onClick = { viewHistory = true }, label = { Text("History") })
            }
        }
        item {
            OutlinedTextField(
                value = searchQuery, onValueChange = { searchQuery = it },
                placeholder = { Text("Search employees...") },
                modifier = Modifier.fillMaxWidth().height(48.dp),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(unfocusedContainerColor = SurfaceWhite, unfocusedBorderColor = Color.Transparent, focusedBorderColor = VibrantBlue),
                singleLine = true,
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = TextSecondary) }
            )
        }
        if (approvalType == "Payslips") {
            items(displayPayslips, key = { it.payslipId }) { payslip ->
                var showApproveConfirm by remember { mutableStateOf(false) }
                var showRejectConfirm by remember { mutableStateOf(false) }
                val employeeName = users.find { it.userId == payslip.employeeId }?.name ?: payslip.employeeId

                if (showApproveConfirm) {
                    AlertDialog(
                        onDismissRequest = { showApproveConfirm = false },
                        title = { Text("Approve Payslip") },
                        text = { Text("Approve ${employeeName}'s payslip for ${payslip.month} ${payslip.year}?") },
                        confirmButton = {
                            Button(
                                onClick = {
                                    AppRepository.updatePayslipStatus(payslip.payslipId, PayslipStatus.APPROVED)
                                    showApproveConfirm = false
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = SuccessGreen)
                            ) { Text("Approve") }
                        },
                        dismissButton = { TextButton(onClick = { showApproveConfirm = false }) { Text("Cancel") } }
                    )
                }

                if (showRejectConfirm) {
                    AlertDialog(
                        onDismissRequest = { showRejectConfirm = false },
                        title = { Text("Reject Payslip") },
                        text = { Text("Reject ${employeeName}'s payslip for ${payslip.month} ${payslip.year}?") },
                        confirmButton = {
                            Button(
                                onClick = {
                                    AppRepository.updatePayslipStatus(payslip.payslipId, PayslipStatus.REJECTED)
                                    showRejectConfirm = false
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = ErrorRed)
                            ) { Text("Reject") }
                        },
                        dismissButton = { TextButton(onClick = { showRejectConfirm = false }) { Text("Cancel") } }
                    )
                }

                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = SurfaceWhite,
                    modifier = Modifier.fillMaxWidth().shadow(4.dp, RoundedCornerShape(16.dp), spotColor = Color.Black.copy(alpha = 0.05f))
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Top) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(employeeName, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold))
                                Text("${payslip.month} ${payslip.year}", style = MaterialTheme.typography.bodyMedium.copy(color = TextSecondary))
                                Text("Net Pay: ₹${payslip.netPay}", style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold))
                                Text("Generated by HR, awaiting admin decision", style = MaterialTheme.typography.labelSmall.copy(color = TextSecondary))
                            }
                            StatusBadge(payslip.status.name)
                        }

                        if (viewHistory && payslip.approvedDate != null) {
                            Text("Approved on ${payslip.approvedDate}", style = MaterialTheme.typography.labelSmall.copy(color = SuccessGreen))
                        }

                        if (!viewHistory) {
                            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                                Button(
                                    modifier = Modifier.weight(1f).height(40.dp),
                                    shape = RoundedCornerShape(8.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = SuccessGreen),
                                    onClick = { showApproveConfirm = true }
                                ) { Text("Approve") }
                                Button(
                                    modifier = Modifier.weight(1f).height(40.dp),
                                    shape = RoundedCornerShape(8.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = ErrorRed),
                                    onClick = { showRejectConfirm = true }
                                ) { Text("Reject") }
                            }
                        }
                    }
                }
            }
        } else {
            items(displayLeaves, key = { it.leaveId }) { leave ->
            var remark by remember { mutableStateOf("") }
            var showApproveConfirm by remember { mutableStateOf(false) }
            var showRejectConfirm by remember { mutableStateOf(false) }
            val employeeName = users.find { it.userId == leave.employeeId }?.name ?: leave.employeeId

            if (showApproveConfirm) {
                AlertDialog(
                    onDismissRequest = { showApproveConfirm = false },
                    title = { Text("Confirm Approval") },
                    text = { Text("Approve leave for \"$employeeName\" (${leave.startDate} — ${leave.endDate})?") },
                    confirmButton = {
                        Button(onClick = {
                            AppRepository.updateLeaveStatus(leave.leaveId, if (currentUser?.role == UserRole.ADMIN) LeaveStatus.APPROVED else LeaveStatus.HR_APPROVED, remark, currentUser?.role == UserRole.HR_MANAGER)
                            showApproveConfirm = false
                        }, colors = ButtonDefaults.buttonColors(containerColor = SuccessGreen)) { Text("Approve") }
                    },
                    dismissButton = { TextButton(onClick = { showApproveConfirm = false }) { Text("Cancel") } }
                )
            }
            if (showRejectConfirm) {
                AlertDialog(
                    onDismissRequest = { showRejectConfirm = false },
                    title = { Text("Confirm Rejection") },
                    text = { Text("Reject leave for \"$employeeName\"? This cannot be undone.") },
                    confirmButton = {
                        Button(onClick = {
                            AppRepository.updateLeaveStatus(leave.leaveId, LeaveStatus.REJECTED, remark, currentUser?.role == UserRole.HR_MANAGER)
                            showRejectConfirm = false
                        }, colors = ButtonDefaults.buttonColors(containerColor = ErrorRed)) { Text("Reject") }
                    },
                    dismissButton = { TextButton(onClick = { showRejectConfirm = false }) { Text("Cancel") } }
                )
            }

            Surface(
                shape = RoundedCornerShape(16.dp), color = SurfaceWhite,
                modifier = Modifier.fillMaxWidth().shadow(4.dp, RoundedCornerShape(16.dp), spotColor = Color.Black.copy(alpha = 0.05f))
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    val parts = leave.reason.split(": ", limit = 2)
                    val type = if (parts.size == 2) parts[0].uppercase() else "LEAVE"
                    val actualReason = if (parts.size == 2) parts[1] else leave.reason

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Surface(shape = CircleShape, color = BackgroundGray, modifier = Modifier.size(40.dp)) {
                                Box(contentAlignment = Alignment.Center) { Text(employeeName.take(2).uppercase(), color = VibrantBlue, fontWeight = FontWeight.Bold) }
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(employeeName, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold))
                                Text("${leave.startDate} — ${leave.endDate}", style = MaterialTheme.typography.bodyMedium.copy(color = TextSecondary))
                                val employeeLeaves = leaveRequests.filter { it.employeeId == leave.employeeId }
                                val approvedDays = usedLeaveDays(employeeLeaves)
                                val requestDays = leaveDurationDays(leave)
                                val remainingDays = (TOTAL_LEAVE_ALLOWANCE_DAYS - approvedDays).coerceAtLeast(0L)
                                Text(
                                    "Remaining before approval: $remainingDays days",
                                    style = MaterialTheme.typography.labelSmall.copy(color = if (remainingDays == 0L) ErrorRed else TextSecondary)
                                )
                                Text(
                                    "Current request: $requestDays day${if (requestDays == 1L) "" else "s"}",
                                    style = MaterialTheme.typography.labelSmall.copy(color = TextSecondary)
                                )
                            }
                        }
                        Column(horizontalAlignment = Alignment.End, verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            StatusBadge(type)
                            if (viewHistory) {
                                StatusBadge(leave.status.name.replace("_", " "))
                            }
                        }
                    }

                    Text("\"$actualReason\"", style = MaterialTheme.typography.bodyMedium, fontStyle = androidx.compose.ui.text.font.FontStyle.Italic)

                    if (!viewHistory) {
                        OutlinedTextField(
                            value = remark, onValueChange = { remark = it },
                            placeholder = { Text("Add remarks...") }, modifier = Modifier.fillMaxWidth().height(56.dp),
                            shape = RoundedCornerShape(8.dp), colors = OutlinedTextFieldDefaults.colors(unfocusedContainerColor = InputBackground)
                        )

                        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                            Button(
                                modifier = Modifier.weight(1f).height(40.dp), shape = RoundedCornerShape(8.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = SuccessGreen),
                                onClick = { showApproveConfirm = true }
                            ) { Text("Approve") }
                            Button(
                                modifier = Modifier.weight(1f).height(40.dp), shape = RoundedCornerShape(8.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = ErrorRed),
                                onClick = { showRejectConfirm = true }
                            ) { Text("Reject") }
                        }
                    }
                }
            }
        }
        }
    }
}

@Composable
fun StatusBadge(status: String) {
    val color = when {
        status.contains("APPROVED") || status.contains("CASUAL") -> SuccessGreen
        status.contains("REJECTED") -> ErrorRed
        else -> PendingYellow
    }
    Surface(
        shape = RoundedCornerShape(12.dp), color = color,
        modifier = Modifier.height(24.dp)
    ) {
        Box(modifier = Modifier.padding(horizontal = 12.dp), contentAlignment = Alignment.Center) {
            Text(status, color = Color.White, style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, fontSize = 10.sp))
        }
    }
}

// ------ VIEW 5: EMPLOYEE DIRECTORY ------
@Composable
fun EmployeeDirectoryView(currentUser: User?) {
    val users by AppRepository.users.collectAsState(initial = emptyList())
    val employees = users.filterIsInstance<Employee>()
    
    var searchQuery by remember { mutableStateOf("") }
    var showOnboardDialog by remember { mutableStateOf(false) }
    var selectedEmployee by remember { mutableStateOf<Employee?>(null) }
    
    val filteredEmployees = employees.filter { 
        it.name.contains(searchQuery, ignoreCase = true) || 
        it.email.contains(searchQuery, ignoreCase = true) ||
        it.department.contains(searchQuery, ignoreCase = true)
    }

    if (showOnboardDialog) {
        OnboardEmployeeDialog(onDismiss = { showOnboardDialog = false })
    }
    
    selectedEmployee?.let { emp ->
        AlertDialog(
            onDismissRequest = { selectedEmployee = null },
            title = { Text(emp.name) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Role: ${emp.role.name.replace("_", " ")}", style = MaterialTheme.typography.bodyMedium)
                    Text("Email: ${emp.email}", style = MaterialTheme.typography.bodyMedium)
                    Text("User ID: ${emp.userId}", style = MaterialTheme.typography.bodyMedium)
                    Text("Department: ${emp.department}", style = MaterialTheme.typography.bodyMedium)
                    Text("Designation: ${emp.designation}", style = MaterialTheme.typography.bodyMedium)
                    Text("Salary: ₹${emp.basicSalary}", style = MaterialTheme.typography.bodyMedium)
                }
            },
            confirmButton = { TextButton(onClick = { selectedEmployee = null }) { Text("Close") } }
        )
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            OutlinedTextField(
                value = searchQuery, onValueChange = { searchQuery = it },
                placeholder = { Text("Search by name, email, or department...") },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(unfocusedContainerColor = SurfaceWhite, focusedContainerColor = SurfaceWhite),
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search") }
            )
            
            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.weight(1f)) {
                items(filteredEmployees) { emp ->
                    Surface(
                        shape = RoundedCornerShape(16.dp), color = SurfaceWhite,
                        modifier = Modifier.fillMaxWidth().clickable { selectedEmployee = emp }.shadow(2.dp, RoundedCornerShape(16.dp), spotColor = Color.Black.copy(alpha = 0.05f))
                    ) {
                        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                            Surface(shape = CircleShape, color = VibrantBlue.copy(alpha = 0.1f), modifier = Modifier.size(40.dp)) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(emp.name.take(2).uppercase(), color = VibrantBlue, fontWeight = FontWeight.Bold)
                                }
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(emp.name, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold))
                                Text(emp.designation, style = MaterialTheme.typography.labelSmall.copy(color = TextSecondary))
                                Text(emp.department, style = MaterialTheme.typography.labelSmall.copy(color = VibrantBlue))
                            }
                        }
                    }
                }
            }
        }
        
        if (currentUser?.role == UserRole.HR_MANAGER) {
            androidx.compose.material3.FloatingActionButton(
                onClick = { showOnboardDialog = true },
                containerColor = VibrantBlue,
                contentColor = Color.White,
                modifier = Modifier.align(Alignment.BottomEnd).padding(16.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Onboard Employee")
            }
        }
    }
}

@Composable
fun OnboardEmployeeDialog(onDismiss: () -> Unit) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var selectedRole by remember { mutableStateOf(UserRole.TEACHER) }
    var department by remember { mutableStateOf("") }
    var designation by remember { mutableStateOf("") }
    var salary by remember { mutableStateOf("") }
    
    var roleExpanded by remember { mutableStateOf(false) }
    var showConfirm by remember { mutableStateOf(false) }
    
    // Auto-ID generation
    var generatedId by remember { mutableStateOf("") }
    LaunchedEffect(selectedRole) {
        val count = AppRepository.getUserCountByRole(selectedRole) + 1
        generatedId = "EMP_${count.toString().padStart(3, '0')}"
    }

    val isEmailValid = email.isBlank() || (email.contains("@") && email.contains("."))
    val isSalaryValid = salary.isBlank() || (salary.toDoubleOrNull()?.let { it > 0 } == true)
    val isValid = name.isNotBlank() && email.isNotBlank() && isEmailValid &&
                  department.isNotBlank() && designation.isNotBlank() &&
                  salary.isNotBlank() && isSalaryValid

    if (showConfirm) {
        AlertDialog(
            onDismissRequest = { showConfirm = false },
            title = { Text("Confirm Onboarding") },
            text = { Text("Onboard ${selectedRole.name} \"$name\" with ID $generatedId?") },
            confirmButton = {
                Button(onClick = {
                    val employee = Employee(generatedId, name, email, selectedRole, department, designation, salary.toDoubleOrNull() ?: 50000.0)
                    AppRepository.addUser(employee)
                    showConfirm = false
                    onDismiss()
                }, colors = ButtonDefaults.buttonColors(containerColor = SuccessGreen)) { Text("Confirm") }
            },
            dismissButton = { TextButton(onClick = { showConfirm = false }) { Text("Cancel") } }
        )
        return
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Onboard New Employee") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.verticalScroll(rememberScrollState())) {
                OutlinedTextField(value = generatedId, onValueChange = { generatedId = it }, label = { Text("Employee ID (Auto-generated)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Name") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(
                    value = email, onValueChange = { email = it }, label = { Text("Email") }, modifier = Modifier.fillMaxWidth(),
                    isError = !isEmailValid, supportingText = if (!isEmailValid) { { Text("Invalid email format") } } else null
                )
                
                Box {
                    OutlinedTextField(
                        value = selectedRole.name, onValueChange = {}, label = { Text("Role") },
                        modifier = Modifier.fillMaxWidth(), readOnly = true,
                        trailingIcon = { IconButton(onClick = { roleExpanded = true }) { Icon(Icons.Default.KeyboardArrowDown, null) } }
                    )
                    DropdownMenu(expanded = roleExpanded, onDismissRequest = { roleExpanded = false }) {
                        listOf(UserRole.TEACHER, UserRole.HR_MANAGER).forEach { role ->
                            DropdownMenuItem(text = { Text(role.name) }, onClick = { selectedRole = role; roleExpanded = false })
                        }
                    }
                }

                OutlinedTextField(value = department, onValueChange = { department = it }, label = { Text("Department") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = designation, onValueChange = { designation = it }, label = { Text("Designation") }, modifier = Modifier.fillMaxWidth())
                
                OutlinedTextField(
                    value = salary, onValueChange = { salary = it }, label = { Text("Basic Salary") }, modifier = Modifier.fillMaxWidth(),
                    isError = !isSalaryValid, supportingText = if (!isSalaryValid) { { Text("Must be a positive number") } } else null
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { showConfirm = true },
                enabled = isValid
            ) { Text("Onboard") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}
