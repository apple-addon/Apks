package p338q8;

import I2.e;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Yb extends Xb {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final SparseIntArray f71648m0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final ConstraintLayout f71649k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public long f71650l0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71648m0 = sparseIntArray;
        sparseIntArray.put(R.id.divider, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Yb(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 5, null, f71648m0);
        super(fVar, view, (CustomImageView) objArrC[2], (View) objArrC[4], (TintableImageView) objArrC[1], (CustomTextView) objArrC[3]);
        this.f71650l0 = -1L;
        this.f71562X.setTag(null);
        this.f71564Z.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrC[0];
        this.f71649k0 = constraintLayout;
        constraintLayout.setTag(null);
        this.f71565a0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (186 == i10) {
            this.f71568d0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f71650l0 |= 1;
            }
            notifyPropertyChanged(BR.imageAspectRatio);
            b0();
            return true;
        }
        if (224 == i10) {
            this.f71574j0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71650l0 |= 2;
            }
            notifyPropertyChanged(224);
            b0();
            return true;
        }
        if (190 == i10) {
            this.f71566b0 = (String) obj;
            synchronized (this) {
                this.f71650l0 |= 4;
            }
            notifyPropertyChanged(BR.imageUrl);
            b0();
            return true;
        }
        if (223 == i10) {
            this.f71573i0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71650l0 |= 8;
            }
            notifyPropertyChanged(BR.isExplicit);
            b0();
            return true;
        }
        if (323 == i10) {
            this.f71572h0 = (Integer) obj;
            synchronized (this) {
                this.f71650l0 |= 16;
            }
            notifyPropertyChanged(323);
            b0();
            return true;
        }
        if (26 == i10) {
            this.f71571g0 = (String) obj;
            synchronized (this) {
                this.f71650l0 |= 32;
            }
            notifyPropertyChanged(26);
            b0();
            return true;
        }
        if (28 == i10) {
            this.f71570f0 = (EnumC3607i0) obj;
            synchronized (this) {
                this.f71650l0 |= 64;
            }
            notifyPropertyChanged(28);
            b0();
            return true;
        }
        if (131 == i10) {
            this.f71569e0 = (Integer) obj;
            synchronized (this) {
                this.f71650l0 |= 128;
            }
            notifyPropertyChanged(131);
            b0();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        this.f71567c0 = (String) obj;
        synchronized (this) {
            this.f71650l0 |= 256;
        }
        notifyPropertyChanged(BR.title);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036 A[PHI: r2
      0x0036: PHI (r2v1 long) = (r2v0 long), (r2v6 long) binds: [B:7:0x0023, B:13:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        long j11;
        boolean z10;
        String str;
        synchronized (this) {
            j10 = this.f71650l0;
            this.f71650l0 = 0L;
        }
        float f10 = this.f71568d0;
        boolean z11 = this.f71574j0;
        String str2 = this.f71566b0;
        boolean z12 = this.f71573i0;
        Integer num = this.f71572h0;
        String str3 = this.f71571g0;
        EnumC3607i0 enumC3607i0 = this.f71570f0;
        Integer num2 = this.f71569e0;
        String str4 = this.f71567c0;
        long j12 = j10 & 514;
        if (j12 == 0) {
            i10 = 0;
        } else {
            if (j12 != 0) {
                j10 |= z11 ? 2048L : 1024L;
            }
            if (z11) {
                i10 = 0;
            } else {
                i10 = 4;
            }
        }
        long j13 = j10 & 724;
        int iE0 = j13 != 0 ? ViewDataBinding.e0(num2) : 0;
        long j14 = j10 & 776;
        long j15 = j10 & 544;
        if ((j10 & 513) != 0) {
            this.f71562X.setAspectRatio(f10);
        }
        if (j15 != 0) {
            this.f71562X.setBackgroundColor(str3);
        }
        if (j13 != 0) {
            z10 = z12;
            str = str4;
            j11 = 0;
            G0.n((InterfaceC6171w0) this.f30570k, this.f71562X, str2, null, null, false, null, enumC3607i0, num, iE0, false);
        } else {
            j11 = 0;
            z10 = z12;
            str = str4;
        }
        if ((j10 & 514) != j11) {
            this.f71564Z.setVisibility(i10);
        }
        if ((512 & j10) != j11) {
            I8.z(this.f71649k0, G0.c(this.f71649k0.getResources().getDimension(R.dimen.favorite_icon_width_16), this.f30564d.getContext()));
        }
        if ((j10 & 768) != j11) {
            e.a(this.f71565a0, str);
        }
        if (j14 != 0) {
            T1.b(this.f71565a0, z10, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71650l0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71650l0 = 512L;
        }
        b0();
    }
}
