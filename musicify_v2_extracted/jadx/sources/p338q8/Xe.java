package p338q8;

import I2.e;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.SwipingAddDownloadStateButton;
import com.apple.android.music.common.SwipingPageHeaderActionButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Xe extends We {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final CustomImageView f71586l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public long f71587m0;

    /* JADX WARN: Illegal instructions before constructor call */
    public Xe(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 7, null, null);
        super(fVar, view, (CustomTextView) objArrC[3], (SwipingPageHeaderActionButton) objArrC[6], (ImageView) objArrC[1], (CustomTextView) objArrC[5], (CustomTextView) objArrC[4]);
        this.f71587m0 = -1L;
        this.f71458X.setTag(null);
        this.f71459Y.setTag(null);
        this.f71460Z.setTag(null);
        ((LinearLayout) objArrC[0]).setTag(null);
        CustomImageView customImageView = (CustomImageView) objArrC[2];
        this.f71586l0 = customImageView;
        customImageView.setTag(null);
        this.f71461a0.setTag(null);
        this.f71462b0.setTag(null);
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
            this.f71466f0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f71587m0 |= 1;
            }
            notifyPropertyChanged(BR.imageAspectRatio);
            b0();
            return true;
        }
        if (371 == i10) {
            this.f71463c0 = (String) obj;
            synchronized (this) {
                this.f71587m0 |= 2;
            }
            notifyPropertyChanged(BR.secondarySubtitle);
            b0();
            return true;
        }
        if (224 == i10) {
            this.f71470j0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71587m0 |= 4;
            }
            notifyPropertyChanged(224);
            b0();
            return true;
        }
        if (190 == i10) {
            this.f71467g0 = (String) obj;
            synchronized (this) {
                this.f71587m0 |= 8;
            }
            notifyPropertyChanged(BR.imageUrl);
            b0();
            return true;
        }
        if (223 == i10) {
            this.f71471k0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71587m0 |= 16;
            }
            notifyPropertyChanged(BR.isExplicit);
            b0();
            return true;
        }
        if (424 == i10) {
            this.f71465e0 = (String) obj;
            synchronized (this) {
                this.f71587m0 |= 32;
            }
            notifyPropertyChanged(BR.subtitle);
            b0();
            return true;
        }
        if (26 == i10) {
            this.f71468h0 = (String) obj;
            synchronized (this) {
                this.f71587m0 |= 64;
            }
            notifyPropertyChanged(26);
            b0();
            return true;
        }
        if (441 == i10) {
            this.f71464d0 = (String) obj;
            synchronized (this) {
                this.f71587m0 |= 128;
            }
            notifyPropertyChanged(BR.title);
            b0();
            return true;
        }
        if (56 != i10) {
            return false;
        }
        this.f71469i0 = ((Integer) obj).intValue();
        synchronized (this) {
            this.f71587m0 |= 256;
        }
        notifyPropertyChanged(56);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0037 A[PHI: r2
      0x0037: PHI (r2v1 long) = (r2v0 long), (r2v6 long) binds: [B:7:0x0025, B:13:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        long j11;
        boolean z10;
        synchronized (this) {
            j10 = this.f71587m0;
            this.f71587m0 = 0L;
        }
        float f10 = this.f71466f0;
        String str = this.f71463c0;
        boolean z11 = this.f71470j0;
        String str2 = this.f71467g0;
        boolean z12 = this.f71471k0;
        String str3 = this.f71465e0;
        String str4 = this.f71468h0;
        String str5 = this.f71464d0;
        int i11 = this.f71469i0;
        long j12 = j10 & 516;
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
        long j13 = 520 & j10;
        long j14 = j10 & 656;
        long j15 = j10 & 544;
        long j16 = j10 & 576;
        long j17 = j10 & 768;
        if ((j10 & 514) != 0) {
            e.a(this.f71458X, str);
        }
        if (j17 != 0) {
            j11 = 0;
            SwipingAddDownloadStateButton.d(this.f71459Y, i11, 0, 0L);
        } else {
            j11 = 0;
        }
        if ((j10 & 516) != j11) {
            this.f71460Z.setVisibility(i10);
        }
        if (j16 != 0) {
            this.f71586l0.setBackgroundColor(str4);
        }
        if ((513 & j10) != 0) {
            this.f71586l0.setAspectRatio(f10);
        }
        if (j13 != 0) {
            z10 = z12;
            G0.n((InterfaceC6171w0) this.f30570k, this.f71586l0, str2, null, null, false, null, EnumC3607i0.SQUARE, null, 0, false);
        } else {
            z10 = z12;
        }
        if (j15 != 0) {
            e.a(this.f71461a0, str3);
        }
        if ((j10 & 640) != 0) {
            e.a(this.f71462b0, str5);
        }
        if (j14 != 0) {
            T1.b(this.f71462b0, z10, str5);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71587m0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71587m0 = 512L;
        }
        b0();
    }
}
