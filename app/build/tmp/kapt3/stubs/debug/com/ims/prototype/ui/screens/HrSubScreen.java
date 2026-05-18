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

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b\u00a8\u0006\t"}, d2 = {"Lcom/ims/prototype/ui/screens/HrSubScreen;", "", "()V", "ApplyLeave", "None", "PayslipDetail", "Lcom/ims/prototype/ui/screens/HrSubScreen$ApplyLeave;", "Lcom/ims/prototype/ui/screens/HrSubScreen$None;", "Lcom/ims/prototype/ui/screens/HrSubScreen$PayslipDetail;", "app_debug"})
public abstract class HrSubScreen {
    
    private HrSubScreen() {
        super();
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/ims/prototype/ui/screens/HrSubScreen$ApplyLeave;", "Lcom/ims/prototype/ui/screens/HrSubScreen;", "()V", "app_debug"})
    public static final class ApplyLeave extends com.ims.prototype.ui.screens.HrSubScreen {
        @org.jetbrains.annotations.NotNull()
        public static final com.ims.prototype.ui.screens.HrSubScreen.ApplyLeave INSTANCE = null;
        
        private ApplyLeave() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/ims/prototype/ui/screens/HrSubScreen$None;", "Lcom/ims/prototype/ui/screens/HrSubScreen;", "()V", "app_debug"})
    public static final class None extends com.ims.prototype.ui.screens.HrSubScreen {
        @org.jetbrains.annotations.NotNull()
        public static final com.ims.prototype.ui.screens.HrSubScreen.None INSTANCE = null;
        
        private None() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011"}, d2 = {"Lcom/ims/prototype/ui/screens/HrSubScreen$PayslipDetail;", "Lcom/ims/prototype/ui/screens/HrSubScreen;", "payslip", "Lcom/ims/prototype/model/Payslip;", "(Lcom/ims/prototype/model/Payslip;)V", "getPayslip", "()Lcom/ims/prototype/model/Payslip;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"})
    public static final class PayslipDetail extends com.ims.prototype.ui.screens.HrSubScreen {
        @org.jetbrains.annotations.NotNull()
        private final com.ims.prototype.model.Payslip payslip = null;
        
        public PayslipDetail(@org.jetbrains.annotations.NotNull()
        com.ims.prototype.model.Payslip payslip) {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.ims.prototype.model.Payslip getPayslip() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.ims.prototype.model.Payslip component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.ims.prototype.ui.screens.HrSubScreen.PayslipDetail copy(@org.jetbrains.annotations.NotNull()
        com.ims.prototype.model.Payslip payslip) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
}