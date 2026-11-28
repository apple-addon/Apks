package p829q8;

import android.content.res.Resources;
import android.util.TypedValue;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import p758m2.C20565g;

/* JADX INFO: renamed from: q8.l9 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22518l9 extends AbstractC22500k9 {

    /* JADX INFO: renamed from: g0 */
    public long f74584g0;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (178 == i10) {
            mo28964p0((Boolean) obj);
            return true;
        }
        if (177 == i10) {
            mo28963o0((Float) obj);
            return true;
        }
        if (313 == i10) {
            mo28966r0((Boolean) obj);
            return true;
        }
        if (304 != i10) {
            return false;
        }
        mo28965q0((Float) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00d2 A[PHI: r9
      0x00d2: PHI (r9v6 float) = (r9v5 float), (r9v8 float) binds: [B:43:0x00aa, B:48:0x00c6] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        boolean zM11675f0;
        float f10;
        float f11;
        float fM11673c0;
        float f12;
        synchronized (this) {
            j10 = this.f74584g0;
            this.f74584g0 = 0L;
        }
        Boolean bool = this.f74510c0;
        Float f13 = this.f74511d0;
        Boolean bool2 = this.f74509b0;
        Float f14 = this.f74512e0;
        boolean zM11675f1 = false;
        if ((31 & j10) != 0) {
            zM11675f0 = ViewDataBinding.m11675f0(bool);
            if ((j10 & 21) != 0) {
                j10 = zM11675f0 ? j10 | 64 : j10 | 32;
            }
            if ((j10 & 27) != 0) {
                j10 |= zM11675f0 ? 1024L : 512L;
            }
        } else {
            zM11675f0 = false;
        }
        float f15 = 0.0f;
        if ((j10 & 16) != 0) {
            Resources resources = this.f31017d.getContext().getResources();
            ThreadLocal<TypedValue> threadLocal = C20565g.f66708a;
            f10 = resources.getFloat(R.dimen.player_vibrant_tertiary_alpha);
        } else {
            f10 = 0.0f;
        }
        long j11 = j10 & 32;
        if (j11 != 0) {
            zM11675f1 = ViewDataBinding.m11675f0(bool2);
            if (j11 != 0) {
                j10 = zM11675f1 ? j10 | 256 : j10 | 128;
            }
        }
        if ((64 & j10) != 0) {
            Resources resources2 = this.f31017d.getContext().getResources();
            ThreadLocal<TypedValue> threadLocal2 = C20565g.f66708a;
            f11 = resources2.getFloat(R.dimen.player_vibrant_primary_alpha);
        } else {
            f11 = 0.0f;
        }
        long j12 = 27 & j10;
        if (j12 != 0) {
            if (!zM11675f0) {
                f13 = f14;
            }
            fM11673c0 = ViewDataBinding.m11673c0(f13);
        } else {
            fM11673c0 = 0.0f;
        }
        if ((384 & j10) != 0) {
            Resources resources3 = this.f31017d.getContext().getResources();
            if ((j10 & 128) != 0) {
                ThreadLocal<TypedValue> threadLocal3 = C20565g.f66708a;
                f10 = resources3.getFloat(R.dimen.player_vibrant_tertiary_alpha);
            }
            if ((j10 & 256) != 0) {
                ThreadLocal<TypedValue> threadLocal4 = C20565g.f66708a;
                f12 = resources3.getFloat(R.dimen.player_vibrant_secondary_alpha);
            } else {
                f12 = 0.0f;
            }
        } else {
            f12 = 0.0f;
        }
        if ((j10 & 32) == 0) {
            f12 = 0.0f;
        } else if (!zM11675f1) {
            f12 = f10;
        }
        long j13 = j10 & 21;
        if (j13 != 0) {
            f15 = zM11675f0 ? f11 : f12;
        }
        if (j13 != 0 && ViewDataBinding.f31006L >= 11) {
            this.f74505X.setAlpha(f15);
            this.f74507Z.setAlpha(f15);
        }
        if (j12 != 0 && ViewDataBinding.f31006L >= 11) {
            this.f74505X.setScaleX(fM11673c0);
            this.f74505X.setScaleY(fM11673c0);
            this.f74506Y.setScaleX(fM11673c0);
            this.f74506Y.setScaleY(fM11673c0);
            this.f74507Z.setScaleX(fM11673c0);
            this.f74507Z.setScaleY(fM11673c0);
        }
        if ((j10 & 16) == 0 || ViewDataBinding.f31006L < 11) {
            return;
        }
        this.f74506Y.setAlpha(f10);
    }

    @Override // p829q8.AbstractC22500k9
    /* JADX INFO: renamed from: o0 */
    public final void mo28963o0(Float f10) {
        this.f74511d0 = f10;
        synchronized (this) {
            this.f74584g0 |= 2;
        }
        notifyPropertyChanged(C13449BR.highlightScale);
        m11684b0();
    }

    @Override // p829q8.AbstractC22500k9
    /* JADX INFO: renamed from: p0 */
    public final void mo28964p0(Boolean bool) {
        this.f74510c0 = bool;
        synchronized (this) {
            this.f74584g0 |= 1;
        }
        notifyPropertyChanged(C13449BR.highlighted);
        m11684b0();
    }

    @Override // p829q8.AbstractC22500k9
    /* JADX INFO: renamed from: q0 */
    public final void mo28965q0(Float f10) {
        this.f74512e0 = f10;
        synchronized (this) {
            this.f74584g0 |= 8;
        }
        notifyPropertyChanged(C13449BR.normalScale);
        m11684b0();
    }

    @Override // p829q8.AbstractC22500k9
    /* JADX INFO: renamed from: r0 */
    public final void mo28966r0(Boolean bool) {
        this.f74509b0 = bool;
        synchronized (this) {
            this.f74584g0 |= 4;
        }
        notifyPropertyChanged(C13449BR.outOfSync);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74584g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74584g0 = 16L;
        }
        m11684b0();
    }
}
