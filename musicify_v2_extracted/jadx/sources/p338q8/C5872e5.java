package p338q8;

import I2.e;
import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.e5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5872e5 extends AbstractC5855d5 {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final SparseIntArray f72228p0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public long f72229o0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72228p0 = sparseIntArray;
        sparseIntArray.put(R.id.action_sheet_list, 7);
        sparseIntArray.put(R.id.close_button, 8);
        sparseIntArray.put(R.id.insert_dynamic_interactive_view, 9);
        sparseIntArray.put(R.id.optional_viewstub, 10);
        sparseIntArray.put(R.id.connecting_loader, 11);
        sparseIntArray.put(R.id.loader_progress, 12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (318 == i10) {
            r0((String) obj);
            return true;
        }
        if (276 == i10) {
            p0((String) obj);
            return true;
        }
        if (159 == i10) {
            return true;
        }
        if (317 == i10) {
            q0((String) obj);
            return true;
        }
        if (62 == i10) {
            o0((String) obj);
            return true;
        }
        if (461 == i10) {
            t0((String) obj);
            return true;
        }
        if (445 != i10) {
            return false;
        }
        s0((Integer) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003a A[PHI: r2
      0x003a: PHI (r2v1 long) = (r2v0 long), (r2v10 long) binds: [B:7:0x0021, B:16:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        long j11;
        int i11;
        int iE0;
        synchronized (this) {
            j10 = this.f72229o0;
            this.f72229o0 = 0L;
        }
        String str = this.f72131j0;
        String str2 = this.f72135n0;
        String str3 = this.f72132k0;
        String str4 = this.f72133l0;
        String str5 = this.f72134m0;
        Integer num = this.f72130i0;
        long j12 = j10 & 144;
        int i12 = 8;
        if (j12 == 0) {
            i10 = 0;
        } else {
            boolean z10 = str4 == null;
            if (j12 != 0) {
                j10 |= z10 ? 512L : 256L;
            }
            if (z10) {
                i10 = 8;
            } else {
                i10 = 0;
            }
        }
        long j13 = j10 & 160;
        if (j13 != 0) {
            boolean z11 = str5 == null;
            if (j13 != 0) {
                j10 |= z11 ? 2048L : 1024L;
            }
            i11 = z11 ? 8 : 0;
            j11 = 0;
        } else {
            j11 = 0;
            i11 = 0;
        }
        long j14 = j10 & 192;
        if (j14 != j11) {
            iE0 = ViewDataBinding.e0(num);
            boolean z12 = iE0 == 0;
            if (j14 != j11) {
                j10 |= z12 ? 8192L : 4096L;
            }
            if (!z12) {
                i12 = 0;
            }
        } else {
            iE0 = 0;
            i12 = 0;
        }
        if ((128 & j10) != j11) {
            CustomTextButton customTextButton = this.f72122a0;
            I8.z(customTextButton, customTextButton.getResources().getDimension(R.dimen.light_identity_cta_button_margin));
            CustomTextButton customTextButton2 = this.f72122a0;
            I8.y(customTextButton2, customTextButton2.getResources().getDimension(R.dimen.light_identity_cta_button_margin));
        }
        if ((j10 & 144) != j11) {
            this.f72122a0.setVisibility(i10);
            e.a(this.f72122a0, str4);
        }
        if ((130 & j10) != j11) {
            e.a(this.f72124c0, str2);
        }
        if ((136 & j10) != j11) {
            e.a(this.f72126e0, str3);
        }
        if ((129 & j10) != j11) {
            e.a(this.f72127f0, str);
        }
        if ((j10 & 192) != j11) {
            this.f72128g0.setVisibility(i12);
            this.f72128g0.setImageResource(iE0);
        }
        if ((j10 & 160) != j11) {
            e.a(this.f72129h0, str5);
            this.f72129h0.setVisibility(i11);
        }
        ViewDataBinding viewDataBinding = this.f72123b0.f30595b;
        if (viewDataBinding != null) {
            viewDataBinding.m();
        }
        ViewDataBinding viewDataBinding2 = this.f72125d0.f30595b;
        if (viewDataBinding2 != null) {
            viewDataBinding2.m();
        }
    }

    @Override // p338q8.AbstractC5855d5
    public final void o0(String str) {
        this.f72133l0 = str;
        synchronized (this) {
            this.f72229o0 |= 16;
        }
        notifyPropertyChanged(62);
        b0();
    }

    @Override // p338q8.AbstractC5855d5
    public final void p0(String str) {
        this.f72135n0 = str;
        synchronized (this) {
            this.f72229o0 |= 2;
        }
        notifyPropertyChanged(BR.loaderMessage);
        b0();
    }

    @Override // p338q8.AbstractC5855d5
    public final void q0(String str) {
        this.f72132k0 = str;
        synchronized (this) {
            this.f72229o0 |= 8;
        }
        notifyPropertyChanged(317);
        b0();
    }

    @Override // p338q8.AbstractC5855d5
    public final void r0(String str) {
        this.f72131j0 = str;
        synchronized (this) {
            this.f72229o0 |= 1;
        }
        notifyPropertyChanged(318);
        b0();
    }

    @Override // p338q8.AbstractC5855d5
    public final void s0(Integer num) {
        this.f72130i0 = num;
        synchronized (this) {
            this.f72229o0 |= 64;
        }
        notifyPropertyChanged(BR.topImage);
        b0();
    }

    @Override // p338q8.AbstractC5855d5
    public final void t0(String str) {
        this.f72134m0 = str;
        synchronized (this) {
            this.f72229o0 |= 32;
        }
        notifyPropertyChanged(BR.warningMessage);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72229o0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72229o0 = 128L;
        }
        b0();
    }
}
