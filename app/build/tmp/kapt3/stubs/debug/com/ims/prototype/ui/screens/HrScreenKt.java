package com.ims.prototype.ui.screens;

import androidx.compose.foundation.layout.*;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.*;
import androidx.compose.material3.*;
import androidx.compose.runtime.*;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.material3.ExperimentalMaterial3Api;
import androidx.activity.result.contract.ActivityResultContracts;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import com.ims.prototype.data.AppRepository;
import com.ims.prototype.model.*;
import com.ims.prototype.ui.theme.*;
import java.util.UUID;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000D\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\u001a \u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007\u001a\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007\u001a\u0012\u0010\t\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007\u001a\b\u0010\n\u001a\u00020\u0003H\u0007\u001a \u0010\u000b\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\f\u001a\u00020\rH\u0007\u001a \u0010\u000e\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0007\u001a&\u0010\u0010\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00030\u0012H\u0007\u001a\u0016\u0010\u0014\u001a\u00020\u00032\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0007\u001a\u001e\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00132\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0007\u001a\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\rH\u0007\u001a\u0010\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u001cH\u0002\u001a\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020\rH\u0002\u001a\u0016\u0010 \u001a\u00020\u00012\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001c0\"H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006#"}, d2 = {"TOTAL_LEAVE_ALLOWANCE_DAYS", "", "ApplyLeaveView", "", "onBack", "Lkotlin/Function0;", "currentUser", "Lcom/ims/prototype/model/User;", "ApprovalsView", "EmployeeDirectoryView", "GeneratePayslipView", "HrScreen", "defaultTab", "", "MyLeavesView", "onApply", "MyPayslipsView", "onSelectPayslip", "Lkotlin/Function1;", "Lcom/ims/prototype/model/Payslip;", "OnboardEmployeeDialog", "onDismiss", "PayslipDetailView", "payslip", "StatusBadge", "status", "leaveDurationDays", "leave", "Lcom/ims/prototype/model/LeaveRequest;", "parseLeaveDate", "Ljava/util/Date;", "date", "usedLeaveDays", "leaves", "", "app_debug"})
public final class HrScreenKt {
    private static final long TOTAL_LEAVE_ALLOWANCE_DAYS = 20L;
    
    private static final java.util.Date parseLeaveDate(java.lang.String date) {
        return null;
    }
    
    private static final long leaveDurationDays(com.ims.prototype.model.LeaveRequest leave) {
        return 0L;
    }
    
    private static final long usedLeaveDays(java.util.List<com.ims.prototype.model.LeaveRequest> leaves) {
        return 0L;
    }
    
    @androidx.compose.runtime.Composable()
    public static final void HrScreen(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onBack, @org.jetbrains.annotations.NotNull()
    java.lang.String defaultTab) {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void ApplyLeaveView(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onBack, @org.jetbrains.annotations.Nullable()
    com.ims.prototype.model.User currentUser) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void PayslipDetailView(@org.jetbrains.annotations.NotNull()
    com.ims.prototype.model.Payslip payslip, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onBack) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void MyLeavesView(@org.jetbrains.annotations.Nullable()
    com.ims.prototype.model.User currentUser, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onApply) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void MyPayslipsView(@org.jetbrains.annotations.Nullable()
    com.ims.prototype.model.User currentUser, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super com.ims.prototype.model.Payslip, kotlin.Unit> onSelectPayslip) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void GeneratePayslipView() {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void ApprovalsView(@org.jetbrains.annotations.Nullable()
    com.ims.prototype.model.User currentUser) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void StatusBadge(@org.jetbrains.annotations.NotNull()
    java.lang.String status) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void EmployeeDirectoryView(@org.jetbrains.annotations.Nullable()
    com.ims.prototype.model.User currentUser) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void OnboardEmployeeDialog(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onDismiss) {
    }
}