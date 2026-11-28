package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.Yb */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22288Yb extends AbstractC22271Xb {

    /* JADX INFO: renamed from: m0 */
    public static final SparseIntArray f73356m0;

    /* JADX INFO: renamed from: k0 */
    public final ConstraintLayout f73357k0;

    /* JADX INFO: renamed from: l0 */
    public long f73358l0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73356m0 = sparseIntArray;
        sparseIntArray.put(R.id.divider, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22288Yb(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, f73356m0);
        super(interfaceC8877f, view, (CustomImageView) objArrM11671C[2], (View) objArrM11671C[4], (TintableImageView) objArrM11671C[1], (CustomTextView) objArrM11671C[3]);
        this.f73358l0 = -1L;
        this.f73270X.setTag(null);
        this.f73272Z.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM11671C[0];
        this.f73357k0 = constraintLayout;
        constraintLayout.setTag(null);
        this.f73273a0.setTag(null);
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
            this.f73276d0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f73358l0 |= 1;
            }
            notifyPropertyChanged(C13449BR.imageAspectRatio);
            m11684b0();
            return true;
        }
        if (224 == i10) {
            this.f73282j0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73358l0 |= 2;
            }
            notifyPropertyChanged(224);
            m11684b0();
            return true;
        }
        if (190 == i10) {
            this.f73274b0 = (String) obj;
            synchronized (this) {
                this.f73358l0 |= 4;
            }
            notifyPropertyChanged(C13449BR.imageUrl);
            m11684b0();
            return true;
        }
        if (223 == i10) {
            this.f73281i0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73358l0 |= 8;
            }
            notifyPropertyChanged(C13449BR.isExplicit);
            m11684b0();
            return true;
        }
        if (323 == i10) {
            this.f73280h0 = (Integer) obj;
            synchronized (this) {
                this.f73358l0 |= 16;
            }
            notifyPropertyChanged(323);
            m11684b0();
            return true;
        }
        if (26 == i10) {
            this.f73279g0 = (String) obj;
            synchronized (this) {
                this.f73358l0 |= 32;
            }
            notifyPropertyChanged(26);
            m11684b0();
            return true;
        }
        if (28 == i10) {
            this.f73278f0 = (EnumC12444i0) obj;
            synchronized (this) {
                this.f73358l0 |= 64;
            }
            notifyPropertyChanged(28);
            m11684b0();
            return true;
        }
        if (131 == i10) {
            this.f73277e0 = (Integer) obj;
            synchronized (this) {
                this.f73358l0 |= 128;
            }
            notifyPropertyChanged(131);
            m11684b0();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        this.f73275c0 = (String) obj;
        synchronized (this) {
            this.f73358l0 |= 256;
        }
        notifyPropertyChanged(C13449BR.title);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036 A[PHI: r2
      0x0036: PHI (r2v1 long) = (r2v0 long), (r2v6 long) binds: [B:7:0x0023, B:13:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        long j11;
        boolean z10;
        String str;
        synchronized (this) {
            j10 = this.f73358l0;
            this.f73358l0 = 0L;
        }
        float f10 = this.f73276d0;
        boolean z11 = this.f73282j0;
        String str2 = this.f73274b0;
        boolean z12 = this.f73281i0;
        Integer num = this.f73280h0;
        String str3 = this.f73279g0;
        EnumC12444i0 enumC12444i0 = this.f73278f0;
        Integer num2 = this.f73277e0;
        String str4 = this.f73275c0;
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
        int iM11674e0 = j13 != 0 ? ViewDataBinding.m11674e0(num2) : 0;
        long j14 = j10 & 776;
        long j15 = j10 & 544;
        if ((j10 & 513) != 0) {
            this.f73270X.setAspectRatio(f10);
        }
        if (j15 != 0) {
            this.f73270X.setBackgroundColor(str3);
        }
        if (j13 != 0) {
            z10 = z12;
            str = str4;
            j11 = 0;
            C21972G0.m28623n((InterfaceC22696w0) this.f31023k, this.f73270X, str2, null, null, false, null, enumC12444i0, num, iM11674e0, false);
        } else {
            j11 = 0;
            z10 = z12;
            str = str4;
        }
        if ((j10 & 514) != j11) {
            this.f73272Z.setVisibility(i10);
        }
        if ((512 & j10) != j11) {
            C22014I8.m28656z(this.f73357k0, C21972G0.m28612c(this.f73357k0.getResources().getDimension(R.dimen.favorite_icon_width_16), this.f31017d.getContext()));
        }
        if ((j10 & 768) != j11) {
            C2177e.m3548a(this.f73273a0, str);
        }
        if (j14 != 0) {
            C22193T1.m28764b(this.f73273a0, z10, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73358l0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73358l0 = 512L;
        }
        m11684b0();
    }
}
