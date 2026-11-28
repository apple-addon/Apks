package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomSwitch;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PushNotificationSetting;
import com.apple.android.music.playback.C13449BR;
import java.text.DateFormat;
import p173I2.C2173a;
import p427U8.C6668a;
import p710j8.C19360w;

/* JADX INFO: renamed from: q8.W4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22247W4 extends AbstractC22230V4 implements C6668a.a {

    /* JADX INFO: renamed from: D0 */
    public static final SparseIntArray f73127D0;

    /* JADX INFO: renamed from: A0 */
    public final C6668a f73128A0;

    /* JADX INFO: renamed from: B0 */
    public final C6668a f73129B0;

    /* JADX INFO: renamed from: C0 */
    public long f73130C0;

    /* JADX INFO: renamed from: y0 */
    public final C6668a f73131y0;

    /* JADX INFO: renamed from: z0 */
    public final C6668a f73132z0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73127D0 = sparseIntArray;
        sparseIntArray.put(R.id.device_notifications_settings_view, 12);
        sparseIntArray.put(R.id.open_notifications, 13);
        sparseIntArray.put(R.id.artist_title, 14);
        sparseIntArray.put(R.id.artist_setting_description, 15);
        sparseIntArray.put(R.id.divider1, 16);
        sparseIntArray.put(R.id.divider3, 17);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22247W4(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 18, null, f73127D0);
        super(interfaceC8877f, view, (CustomTextView) objArrM11671C[4], (CustomTextView) objArrM11671C[3], (LinearLayout) objArrM11671C[12], (View) objArrM11671C[16], (View) objArrM11671C[5], (View) objArrM11671C[17], (CustomTextView) objArrM11671C[11], (CustomTextView) objArrM11671C[10], (CustomTextView) objArrM11671C[13], (CustomTextView) objArrM11671C[8], (CustomTextView) objArrM11671C[7], (CustomSwitch) objArrM11671C[9], (CustomSwitch) objArrM11671C[1], (CustomSwitch) objArrM11671C[2], (CustomSwitch) objArrM11671C[6]);
        this.f73130C0 = -1L;
        this.f73013X.setTag(null);
        this.f73014Y.setTag(null);
        this.f73017b0.setTag(null);
        this.f73019d0.setTag(null);
        this.f73020e0.setTag(null);
        ((LinearLayout) objArrM11671C[0]).setTag(null);
        this.f73022g0.setTag(null);
        this.f73023h0.setTag(null);
        this.f73024i0.setTag(null);
        this.f73025j0.setTag(null);
        this.f73026k0.setTag(null);
        this.f73027l0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73131y0 = new C6668a(this, 4);
        this.f73132z0 = new C6668a(this, 1);
        this.f73128A0 = new C6668a(this, 2);
        this.f73129B0 = new C6668a(this, 3);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f73130C0 |= 1;
        }
        return true;
    }

    @Override // p427U8.C6668a.a
    /* JADX INFO: renamed from: i */
    public final void mo9029i(int i10, CompoundButton compoundButton, boolean z10) {
        if (i10 == 1) {
            InterfaceC11571R0 interfaceC11571R0 = this.f73036u0;
            int i11 = this.f73038w0;
            CollectionItemView collectionItemView = this.f73037v0;
            if (interfaceC11571R0 == null || compoundButton == null) {
                return;
            }
            interfaceC11571R0.mo2727e(compoundButton, compoundButton.isChecked(), collectionItemView, i11);
            return;
        }
        if (i10 == 2) {
            InterfaceC11571R0 interfaceC11571R1 = this.f73036u0;
            int i12 = this.f73038w0;
            CollectionItemView collectionItemView2 = this.f73037v0;
            if (interfaceC11571R1 == null || compoundButton == null) {
                return;
            }
            interfaceC11571R1.mo2727e(compoundButton, compoundButton.isChecked(), collectionItemView2, i12);
            return;
        }
        if (i10 == 3) {
            InterfaceC11571R0 interfaceC11571R2 = this.f73036u0;
            int i13 = this.f73038w0;
            CollectionItemView collectionItemView3 = this.f73037v0;
            if (interfaceC11571R2 == null || compoundButton == null) {
                return;
            }
            interfaceC11571R2.mo2727e(compoundButton, compoundButton.isChecked(), collectionItemView3, i13);
            return;
        }
        if (i10 != 4) {
            return;
        }
        InterfaceC11571R0 interfaceC11571R3 = this.f73036u0;
        int i14 = this.f73038w0;
        CollectionItemView collectionItemView4 = this.f73037v0;
        if (interfaceC11571R3 == null || compoundButton == null) {
            return;
        }
        interfaceC11571R3.mo2727e(compoundButton, compoundButton.isChecked(), collectionItemView4, i14);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (106 == i10) {
            mo28803s0(((Boolean) obj).booleanValue());
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            m11695n0(0, collectionItemView);
            this.f73037v0 = collectionItemView;
            synchronized (this) {
                this.f73130C0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (256 == i10) {
            mo28807w0(((Boolean) obj).booleanValue());
            return true;
        }
        if (88 == i10) {
            mo28800p0((PushNotificationSetting) obj);
            return true;
        }
        if (150 == i10) {
            mo28805u0((PushNotificationSetting) obj);
            return true;
        }
        if (24 == i10) {
            mo28799o0((PushNotificationSetting) obj);
            return true;
        }
        if (336 == i10) {
            this.f73038w0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73130C0 |= 64;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (107 == i10) {
            mo28804t0(((Boolean) obj).booleanValue());
            return true;
        }
        if (95 == i10) {
            mo28801q0((InterfaceC11571R0) obj);
            return true;
        }
        if (105 == i10) {
            mo28802r0(((Boolean) obj).booleanValue());
            return true;
        }
        if (232 != i10) {
            return false;
        }
        mo28806v0(((Boolean) obj).booleanValue());
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        int iM11677p;
        int iM11677p2;
        boolean z10;
        boolean z11;
        boolean z12;
        synchronized (this) {
            j10 = this.f73130C0;
            this.f73130C0 = 0L;
        }
        boolean zBooleanValue = this.f73030o0;
        boolean z13 = this.f73032q0;
        PushNotificationSetting pushNotificationSetting = this.f73035t0;
        PushNotificationSetting pushNotificationSetting2 = this.f73033r0;
        PushNotificationSetting pushNotificationSetting3 = this.f73034s0;
        boolean zBooleanValue2 = this.f73028m0;
        boolean zBooleanValue3 = this.f73029n0;
        boolean z14 = this.f73031p0;
        long j12 = 2048;
        long j13 = j10 & 2048;
        if (j13 != 0) {
            if (j13 != 0) {
                j10 |= C21972G0.m28618i() ? 134217728L : 67108864L;
            }
            if ((j10 & 2048) != 0) {
                DateFormat dateFormat = C21972G0.f71679a;
                j10 |= C19360w.m25663c() ? 2097152L : 1048576L;
            }
        }
        long j14 = j10 & 2052;
        if (j14 != 0) {
            if (j14 != 0) {
                j10 = z13 ? j10 | 8396800 : j10 | 4198400;
            }
            j11 = 0;
            iM11677p2 = z13 ? ViewDataBinding.m11677p(this.f73022g0, R.color.secondary_label_color) : ViewDataBinding.m11677p(this.f73022g0, R.color.tertiary_label_color);
            iM11677p = z13 ? ViewDataBinding.m11677p(this.f73023h0, R.color.label_color) : ViewDataBinding.m11677p(this.f73023h0, R.color.tertiary_label_color);
        } else {
            j11 = 0;
            j12 = 2048;
            iM11677p = 0;
            iM11677p2 = 0;
        }
        long j15 = j10 & 2058;
        if (j15 != j11) {
            z10 = pushNotificationSetting != null;
            if (j15 != j11) {
                j10 = z10 ? j10 | 33554432 : j10 | 16777216;
            }
        } else {
            z10 = false;
        }
        long j16 = j10 & 2192;
        if (j16 != j11) {
            z11 = pushNotificationSetting2 != null;
            if (j16 != j11) {
                j10 = z11 ? j10 | 131072 : j10 | 65536;
            }
        } else {
            z11 = false;
        }
        long j17 = j10 & 2592;
        if (j17 != j11) {
            z12 = pushNotificationSetting3 != null;
            if (j17 != j11) {
                j10 = z12 ? j10 | 32768 : j10 | 16384;
            }
        } else {
            z12 = false;
        }
        long j18 = j10 & 3076;
        if (j18 != j11 && j18 != j11) {
            j10 = z14 ? j10 | 524288 : j10 | 262144;
        }
        if ((j10 & 524288) != j11 && (j10 & 2052) != j11) {
            j10 = z13 ? j10 | 8396800 : j10 | 4198400;
        }
        Boolean isEnabled = null;
        Boolean isEnabled2 = ((j10 & 32768) == j11 || pushNotificationSetting3 == null) ? null : pushNotificationSetting3.getIsEnabled();
        Boolean isEnabled3 = ((j10 & 131072) == j11 || pushNotificationSetting2 == null) ? null : pushNotificationSetting2.getIsEnabled();
        if ((j10 & 33554432) != j11 && pushNotificationSetting != null) {
            isEnabled = pushNotificationSetting.getIsEnabled();
        }
        long j19 = j10 & 2592;
        if (j19 == j11) {
            zBooleanValue3 = false;
        } else if (z12) {
            zBooleanValue3 = isEnabled2.booleanValue();
        }
        long j20 = j10 & 2192;
        if (j20 == j11) {
            zBooleanValue2 = false;
        } else if (z11) {
            zBooleanValue2 = isEnabled3.booleanValue();
        }
        long j21 = j10 & 3076;
        if (j21 == j11 || !z14) {
            z13 = false;
        }
        long j22 = 2058 & j10;
        if (j22 == j11) {
            zBooleanValue = false;
        } else if (z10) {
            zBooleanValue = isEnabled.booleanValue();
        }
        if ((j10 & j12) != j11) {
            CustomTextView customTextView = this.f73013X;
            DateFormat dateFormat2 = C21972G0.f71679a;
            customTextView.setVisibility(C19360w.m25663c() ? 0 : 8);
            this.f73014Y.setVisibility(C19360w.m25663c() ? 0 : 8);
            this.f73017b0.setVisibility(C19360w.m25663c() ? 0 : 8);
            this.f73019d0.setVisibility(C21972G0.m28618i() ? 0 : 8);
            this.f73020e0.setVisibility(C21972G0.m28618i() ? 0 : 8);
            this.f73024i0.setVisibility(C21972G0.m28618i() ? 0 : 8);
            this.f73024i0.setOnCheckedChangeListener(this.f73131y0);
            this.f73025j0.setOnCheckedChangeListener(this.f73132z0);
            this.f73026k0.setVisibility(C19360w.m25663c() ? 0 : 8);
            this.f73026k0.setOnCheckedChangeListener(this.f73128A0);
            this.f73027l0.setOnCheckedChangeListener(this.f73129B0);
        }
        if ((j10 & 2052) != j11) {
            this.f73022g0.setTextColor(iM11677p2);
            this.f73023h0.setTextColor(iM11677p);
        }
        if (j19 != j11) {
            C2173a.m3547a(this.f73025j0, zBooleanValue3);
        }
        if ((j10 & 3072) != j11) {
            this.f73025j0.setEnabled(z14);
        }
        if (j22 != j11) {
            C2173a.m3547a(this.f73026k0, zBooleanValue);
        }
        if (j20 != j11) {
            C2173a.m3547a(this.f73027l0, zBooleanValue2);
        }
        if (j21 != j11) {
            this.f73027l0.setEnabled(z13);
        }
    }

    @Override // p829q8.AbstractC22230V4
    /* JADX INFO: renamed from: o0 */
    public final void mo28799o0(PushNotificationSetting pushNotificationSetting) {
        this.f73034s0 = pushNotificationSetting;
        synchronized (this) {
            this.f73130C0 |= 32;
        }
        notifyPropertyChanged(24);
        m11684b0();
    }

    @Override // p829q8.AbstractC22230V4
    /* JADX INFO: renamed from: p0 */
    public final void mo28800p0(PushNotificationSetting pushNotificationSetting) {
        this.f73035t0 = pushNotificationSetting;
        synchronized (this) {
            this.f73130C0 |= 8;
        }
        notifyPropertyChanged(88);
        m11684b0();
    }

    @Override // p829q8.AbstractC22230V4
    /* JADX INFO: renamed from: q0 */
    public final void mo28801q0(InterfaceC11571R0 interfaceC11571R0) {
        this.f73036u0 = interfaceC11571R0;
        synchronized (this) {
            this.f73130C0 |= 256;
        }
        notifyPropertyChanged(95);
        m11684b0();
    }

    @Override // p829q8.AbstractC22230V4
    /* JADX INFO: renamed from: r0 */
    public final void mo28802r0(boolean z10) {
        this.f73029n0 = z10;
        synchronized (this) {
            this.f73130C0 |= 512;
        }
        notifyPropertyChanged(105);
        m11684b0();
    }

    @Override // p829q8.AbstractC22230V4
    /* JADX INFO: renamed from: s0 */
    public final void mo28803s0(boolean z10) {
        this.f73030o0 = z10;
        synchronized (this) {
            this.f73130C0 |= 2;
        }
        notifyPropertyChanged(106);
        m11684b0();
    }

    @Override // p829q8.AbstractC22230V4
    /* JADX INFO: renamed from: t0 */
    public final void mo28804t0(boolean z10) {
        this.f73028m0 = z10;
        synchronized (this) {
            this.f73130C0 |= 128;
        }
        notifyPropertyChanged(107);
        m11684b0();
    }

    @Override // p829q8.AbstractC22230V4
    /* JADX INFO: renamed from: u0 */
    public final void mo28805u0(PushNotificationSetting pushNotificationSetting) {
        this.f73033r0 = pushNotificationSetting;
        synchronized (this) {
            this.f73130C0 |= 16;
        }
        notifyPropertyChanged(C13449BR.friendsSetting);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73130C0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p829q8.AbstractC22230V4
    /* JADX INFO: renamed from: v0 */
    public final void mo28806v0(boolean z10) {
        this.f73031p0 = z10;
        synchronized (this) {
            this.f73130C0 |= 1024;
        }
        notifyPropertyChanged(C13449BR.isInitialized);
        m11684b0();
    }

    @Override // p829q8.AbstractC22230V4
    /* JADX INFO: renamed from: w0 */
    public final void mo28807w0(boolean z10) {
        this.f73032q0 = z10;
        synchronized (this) {
            this.f73130C0 |= 4;
        }
        notifyPropertyChanged(256);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73130C0 = 2048L;
        }
        m11684b0();
    }
}
