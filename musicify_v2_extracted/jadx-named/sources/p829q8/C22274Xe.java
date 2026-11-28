package p829q8;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.SwipingAddDownloadStateButton;
import com.apple.android.music.common.SwipingPageHeaderActionButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.Xe */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22274Xe extends AbstractC22257We {

    /* JADX INFO: renamed from: l0 */
    public final CustomImageView f73294l0;

    /* JADX INFO: renamed from: m0 */
    public long f73295m0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22274Xe(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 7, null, null);
        super(interfaceC8877f, view, (CustomTextView) objArrM11671C[3], (SwipingPageHeaderActionButton) objArrM11671C[6], (ImageView) objArrM11671C[1], (CustomTextView) objArrM11671C[5], (CustomTextView) objArrM11671C[4]);
        this.f73295m0 = -1L;
        this.f73166X.setTag(null);
        this.f73167Y.setTag(null);
        this.f73168Z.setTag(null);
        ((LinearLayout) objArrM11671C[0]).setTag(null);
        CustomImageView customImageView = (CustomImageView) objArrM11671C[2];
        this.f73294l0 = customImageView;
        customImageView.setTag(null);
        this.f73169a0.setTag(null);
        this.f73170b0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (186 == i10) {
            this.f73174f0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f73295m0 |= 1;
            }
            notifyPropertyChanged(C13449BR.imageAspectRatio);
            m11684b0();
            return true;
        }
        if (371 == i10) {
            this.f73171c0 = (String) obj;
            synchronized (this) {
                this.f73295m0 |= 2;
            }
            notifyPropertyChanged(C13449BR.secondarySubtitle);
            m11684b0();
            return true;
        }
        if (224 == i10) {
            this.f73178j0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73295m0 |= 4;
            }
            notifyPropertyChanged(224);
            m11684b0();
            return true;
        }
        if (190 == i10) {
            this.f73175g0 = (String) obj;
            synchronized (this) {
                this.f73295m0 |= 8;
            }
            notifyPropertyChanged(C13449BR.imageUrl);
            m11684b0();
            return true;
        }
        if (223 == i10) {
            this.f73179k0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73295m0 |= 16;
            }
            notifyPropertyChanged(C13449BR.isExplicit);
            m11684b0();
            return true;
        }
        if (424 == i10) {
            this.f73173e0 = (String) obj;
            synchronized (this) {
                this.f73295m0 |= 32;
            }
            notifyPropertyChanged(C13449BR.subtitle);
            m11684b0();
            return true;
        }
        if (26 == i10) {
            this.f73176h0 = (String) obj;
            synchronized (this) {
                this.f73295m0 |= 64;
            }
            notifyPropertyChanged(26);
            m11684b0();
            return true;
        }
        if (441 == i10) {
            this.f73172d0 = (String) obj;
            synchronized (this) {
                this.f73295m0 |= 128;
            }
            notifyPropertyChanged(C13449BR.title);
            m11684b0();
            return true;
        }
        if (56 != i10) {
            return false;
        }
        this.f73177i0 = ((Integer) obj).intValue();
        synchronized (this) {
            this.f73295m0 |= 256;
        }
        notifyPropertyChanged(56);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0037 A[PHI: r2
      0x0037: PHI (r2v1 long) = (r2v0 long), (r2v6 long) binds: [B:7:0x0025, B:13:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        long j11;
        boolean z10;
        synchronized (this) {
            j10 = this.f73295m0;
            this.f73295m0 = 0L;
        }
        float f10 = this.f73174f0;
        String str = this.f73171c0;
        boolean z11 = this.f73178j0;
        String str2 = this.f73175g0;
        boolean z12 = this.f73179k0;
        String str3 = this.f73173e0;
        String str4 = this.f73176h0;
        String str5 = this.f73172d0;
        int i11 = this.f73177i0;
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
            C2177e.m3548a(this.f73166X, str);
        }
        if (j17 != 0) {
            j11 = 0;
            SwipingAddDownloadStateButton.m15859d(this.f73167Y, i11, 0, 0L);
        } else {
            j11 = 0;
        }
        if ((j10 & 516) != j11) {
            this.f73168Z.setVisibility(i10);
        }
        if (j16 != 0) {
            this.f73294l0.setBackgroundColor(str4);
        }
        if ((513 & j10) != 0) {
            this.f73294l0.setAspectRatio(f10);
        }
        if (j13 != 0) {
            z10 = z12;
            C21972G0.m28623n((InterfaceC22696w0) this.f31023k, this.f73294l0, str2, null, null, false, null, EnumC12444i0.SQUARE, null, 0, false);
        } else {
            z10 = z12;
        }
        if (j15 != 0) {
            C2177e.m3548a(this.f73169a0, str3);
        }
        if ((j10 & 640) != 0) {
            C2177e.m3548a(this.f73170b0, str5);
        }
        if (j14 != 0) {
            C22193T1.m28764b(this.f73170b0, z10, str5);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73295m0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73295m0 = 512L;
        }
        m11684b0();
    }
}
