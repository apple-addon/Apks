package p338q8;

import U8.a;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomSwitch;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PushNotificationSetting;
import com.apple.android.music.playback.BR;
import java.text.DateFormat;
import p200j8.w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class W4 extends V4 implements a.InterfaceC0232a {

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public static final SparseIntArray f71419D0;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public final a f71420A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public final a f71421B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public long f71422C0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final a f71423y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final a f71424z0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71419D0 = sparseIntArray;
        sparseIntArray.put(R.id.device_notifications_settings_view, 12);
        sparseIntArray.put(R.id.open_notifications, 13);
        sparseIntArray.put(R.id.artist_title, 14);
        sparseIntArray.put(R.id.artist_setting_description, 15);
        sparseIntArray.put(R.id.divider1, 16);
        sparseIntArray.put(R.id.divider3, 17);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public W4(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 18, null, f71419D0);
        super(fVar, view, (CustomTextView) objArrC[4], (CustomTextView) objArrC[3], (LinearLayout) objArrC[12], (View) objArrC[16], (View) objArrC[5], (View) objArrC[17], (CustomTextView) objArrC[11], (CustomTextView) objArrC[10], (CustomTextView) objArrC[13], (CustomTextView) objArrC[8], (CustomTextView) objArrC[7], (CustomSwitch) objArrC[9], (CustomSwitch) objArrC[1], (CustomSwitch) objArrC[2], (CustomSwitch) objArrC[6]);
        this.f71422C0 = -1L;
        this.f71305X.setTag(null);
        this.f71306Y.setTag(null);
        this.f71309b0.setTag(null);
        this.f71311d0.setTag(null);
        this.f71312e0.setTag(null);
        ((LinearLayout) objArrC[0]).setTag(null);
        this.f71314g0.setTag(null);
        this.f71315h0.setTag(null);
        this.f71316i0.setTag(null);
        this.f71317j0.setTag(null);
        this.f71318k0.setTag(null);
        this.f71319l0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71423y0 = new a(this, 4);
        this.f71424z0 = new a(this, 1);
        this.f71420A0 = new a(this, 2);
        this.f71421B0 = new a(this, 3);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f71422C0 |= 1;
        }
        return true;
    }

    @Override // U8.a.InterfaceC0232a
    public final void i(int i10, CompoundButton compoundButton, boolean z10) {
        if (i10 == 1) {
            R0 r10 = this.f71328u0;
            int i11 = this.f71330w0;
            CollectionItemView collectionItemView = this.f71329v0;
            if (r10 == null || compoundButton == null) {
                return;
            }
            r10.e(compoundButton, compoundButton.isChecked(), collectionItemView, i11);
            return;
        }
        if (i10 == 2) {
            R0 r11 = this.f71328u0;
            int i12 = this.f71330w0;
            CollectionItemView collectionItemView2 = this.f71329v0;
            if (r11 == null || compoundButton == null) {
                return;
            }
            r11.e(compoundButton, compoundButton.isChecked(), collectionItemView2, i12);
            return;
        }
        if (i10 == 3) {
            R0 r12 = this.f71328u0;
            int i13 = this.f71330w0;
            CollectionItemView collectionItemView3 = this.f71329v0;
            if (r12 == null || compoundButton == null) {
                return;
            }
            r12.e(compoundButton, compoundButton.isChecked(), collectionItemView3, i13);
            return;
        }
        if (i10 != 4) {
            return;
        }
        R0 r13 = this.f71328u0;
        int i14 = this.f71330w0;
        CollectionItemView collectionItemView4 = this.f71329v0;
        if (r13 == null || compoundButton == null) {
            return;
        }
        r13.e(compoundButton, compoundButton.isChecked(), collectionItemView4, i14);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (106 == i10) {
            s0(((Boolean) obj).booleanValue());
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            n0(0, collectionItemView);
            this.f71329v0 = collectionItemView;
            synchronized (this) {
                this.f71422C0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (256 == i10) {
            w0(((Boolean) obj).booleanValue());
            return true;
        }
        if (88 == i10) {
            p0((PushNotificationSetting) obj);
            return true;
        }
        if (150 == i10) {
            u0((PushNotificationSetting) obj);
            return true;
        }
        if (24 == i10) {
            o0((PushNotificationSetting) obj);
            return true;
        }
        if (336 == i10) {
            this.f71330w0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f71422C0 |= 64;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (107 == i10) {
            t0(((Boolean) obj).booleanValue());
            return true;
        }
        if (95 == i10) {
            q0((R0) obj);
            return true;
        }
        if (105 == i10) {
            r0(((Boolean) obj).booleanValue());
            return true;
        }
        if (232 != i10) {
            return false;
        }
        v0(((Boolean) obj).booleanValue());
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        int iP;
        int iP2;
        boolean z10;
        boolean z11;
        boolean z12;
        synchronized (this) {
            j10 = this.f71422C0;
            this.f71422C0 = 0L;
        }
        boolean zBooleanValue = this.f71322o0;
        boolean z13 = this.f71324q0;
        PushNotificationSetting pushNotificationSetting = this.f71327t0;
        PushNotificationSetting pushNotificationSetting2 = this.f71325r0;
        PushNotificationSetting pushNotificationSetting3 = this.f71326s0;
        boolean zBooleanValue2 = this.f71320m0;
        boolean zBooleanValue3 = this.f71321n0;
        boolean z14 = this.f71323p0;
        long j12 = 2048;
        long j13 = j10 & 2048;
        if (j13 != 0) {
            if (j13 != 0) {
                j10 |= G0.i() ? 134217728L : 67108864L;
            }
            if ((j10 & 2048) != 0) {
                DateFormat dateFormat = G0.f69971a;
                j10 |= w.c() ? 2097152L : 1048576L;
            }
        }
        long j14 = j10 & 2052;
        if (j14 != 0) {
            if (j14 != 0) {
                j10 = z13 ? j10 | 8396800 : j10 | 4198400;
            }
            j11 = 0;
            iP2 = z13 ? ViewDataBinding.p(this.f71314g0, R.color.secondary_label_color) : ViewDataBinding.p(this.f71314g0, R.color.tertiary_label_color);
            iP = z13 ? ViewDataBinding.p(this.f71315h0, R.color.label_color) : ViewDataBinding.p(this.f71315h0, R.color.tertiary_label_color);
        } else {
            j11 = 0;
            j12 = 2048;
            iP = 0;
            iP2 = 0;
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
            CustomTextView customTextView = this.f71305X;
            DateFormat dateFormat2 = G0.f69971a;
            customTextView.setVisibility(w.c() ? 0 : 8);
            this.f71306Y.setVisibility(w.c() ? 0 : 8);
            this.f71309b0.setVisibility(w.c() ? 0 : 8);
            this.f71311d0.setVisibility(G0.i() ? 0 : 8);
            this.f71312e0.setVisibility(G0.i() ? 0 : 8);
            this.f71316i0.setVisibility(G0.i() ? 0 : 8);
            this.f71316i0.setOnCheckedChangeListener(this.f71423y0);
            this.f71317j0.setOnCheckedChangeListener(this.f71424z0);
            this.f71318k0.setVisibility(w.c() ? 0 : 8);
            this.f71318k0.setOnCheckedChangeListener(this.f71420A0);
            this.f71319l0.setOnCheckedChangeListener(this.f71421B0);
        }
        if ((j10 & 2052) != j11) {
            this.f71314g0.setTextColor(iP2);
            this.f71315h0.setTextColor(iP);
        }
        if (j19 != j11) {
            I2.a.a(this.f71317j0, zBooleanValue3);
        }
        if ((j10 & 3072) != j11) {
            this.f71317j0.setEnabled(z14);
        }
        if (j22 != j11) {
            I2.a.a(this.f71318k0, zBooleanValue);
        }
        if (j20 != j11) {
            I2.a.a(this.f71319l0, zBooleanValue2);
        }
        if (j21 != j11) {
            this.f71319l0.setEnabled(z13);
        }
    }

    @Override // p338q8.V4
    public final void o0(PushNotificationSetting pushNotificationSetting) {
        this.f71326s0 = pushNotificationSetting;
        synchronized (this) {
            this.f71422C0 |= 32;
        }
        notifyPropertyChanged(24);
        b0();
    }

    @Override // p338q8.V4
    public final void p0(PushNotificationSetting pushNotificationSetting) {
        this.f71327t0 = pushNotificationSetting;
        synchronized (this) {
            this.f71422C0 |= 8;
        }
        notifyPropertyChanged(88);
        b0();
    }

    @Override // p338q8.V4
    public final void q0(R0 r10) {
        this.f71328u0 = r10;
        synchronized (this) {
            this.f71422C0 |= 256;
        }
        notifyPropertyChanged(95);
        b0();
    }

    @Override // p338q8.V4
    public final void r0(boolean z10) {
        this.f71321n0 = z10;
        synchronized (this) {
            this.f71422C0 |= 512;
        }
        notifyPropertyChanged(105);
        b0();
    }

    @Override // p338q8.V4
    public final void s0(boolean z10) {
        this.f71322o0 = z10;
        synchronized (this) {
            this.f71422C0 |= 2;
        }
        notifyPropertyChanged(106);
        b0();
    }

    @Override // p338q8.V4
    public final void t0(boolean z10) {
        this.f71320m0 = z10;
        synchronized (this) {
            this.f71422C0 |= 128;
        }
        notifyPropertyChanged(107);
        b0();
    }

    @Override // p338q8.V4
    public final void u0(PushNotificationSetting pushNotificationSetting) {
        this.f71325r0 = pushNotificationSetting;
        synchronized (this) {
            this.f71422C0 |= 16;
        }
        notifyPropertyChanged(BR.friendsSetting);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71422C0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p338q8.V4
    public final void v0(boolean z10) {
        this.f71323p0 = z10;
        synchronized (this) {
            this.f71422C0 |= 1024;
        }
        notifyPropertyChanged(BR.isInitialized);
        b0();
    }

    @Override // p338q8.V4
    public final void w0(boolean z10) {
        this.f71324q0 = z10;
        synchronized (this) {
            this.f71422C0 |= 4;
        }
        notifyPropertyChanged(256);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71422C0 = 2048L;
        }
        b0();
    }
}
