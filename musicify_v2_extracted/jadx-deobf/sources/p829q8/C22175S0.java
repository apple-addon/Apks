package p829q8;

import android.content.res.Resources;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2178f;

/* JADX INFO: renamed from: q8.S0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22175S0 extends AbstractC22158R0 {

    /* JADX INFO: renamed from: f0 */
    public long f72773f0;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (182 == i10) {
            this.f72679Z = ((Float) obj).floatValue();
            synchronized (this) {
                this.f72773f0 |= 1;
            }
            notifyPropertyChanged(C13449BR.horizontalPadding);
            m11684b0();
            return true;
        }
        if (334 == i10) {
            mo28719q0(((Float) obj).floatValue());
            return true;
        }
        if (333 == i10) {
            mo28718p0(((Float) obj).floatValue());
            return true;
        }
        if (246 == i10) {
            this.f72683d0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72773f0 |= 8;
            }
            notifyPropertyChanged(C13449BR.isPointerOnTop);
            m11684b0();
            return true;
        }
        if (458 == i10) {
            mo28720r0(((Boolean) obj).booleanValue());
            return true;
        }
        if (97 != i10) {
            return false;
        }
        mo28717o0(((Float) obj).floatValue());
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007b A[PHI: r2
      0x007b: PHI (r2v1 long) = (r2v0 long), (r2v4 long) binds: [B:7:0x001f, B:15:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        float dimension;
        synchronized (this) {
            j10 = this.f72773f0;
            this.f72773f0 = 0L;
        }
        float f10 = this.f72679Z;
        float f11 = this.f72681b0;
        float f12 = this.f72682c0;
        boolean z10 = this.f72683d0;
        boolean z11 = this.f72684e0;
        float f13 = this.f72680a0;
        float dimension2 = 0.0f;
        if ((j10 & 94) == 0) {
            j11 = 0;
            dimension = 0.0f;
        } else {
            if ((j10 & 72) != 0) {
                j10 |= z10 ? 1280L : 640L;
            }
            if ((j10 & 72) != 0) {
                j11 = 0;
                Resources resources = this.f72678Y.getResources();
                if (z10) {
                    dimension = resources.getDimension(R.dimen.tooltip_shadow_elevation);
                } else {
                    dimension = this.f72678Y.getResources().getDimension(R.dimen.tooltip_shadow_elevation) + resources.getDimension(R.dimen.tooltip_arrow_height);
                }
                Resources resources2 = this.f72678Y.getResources();
                if (z10) {
                    dimension2 = this.f72678Y.getResources().getDimension(R.dimen.tooltip_shadow_elevation) + resources2.getDimension(R.dimen.tooltip_arrow_height);
                } else {
                    dimension2 = resources2.getDimension(R.dimen.tooltip_shadow_elevation);
                }
            } else {
                j11 = 0;
                dimension = 0.0f;
            }
        }
        if ((j10 & 96) != j11) {
            this.f72677X.setRadius(f13);
        }
        if ((j10 & 94) != j11) {
            C22142Q0.m28709b(this.f72677X, f11, f12, z10, z11);
        }
        if ((65 & j10) != j11) {
            C2178f.m3553e(this.f72678Y, f10);
            C2178f.m3552d(this.f72678Y, f10);
        }
        if ((j10 & 72) != j11) {
            C2178f.m3554f(this.f72678Y, dimension2);
            C2178f.m3551c(this.f72678Y, dimension);
        }
    }

    @Override // p829q8.AbstractC22158R0
    /* JADX INFO: renamed from: o0 */
    public final void mo28717o0(float f10) {
        this.f72680a0 = f10;
        synchronized (this) {
            this.f72773f0 |= 32;
        }
        notifyPropertyChanged(97);
        m11684b0();
    }

    @Override // p829q8.AbstractC22158R0
    /* JADX INFO: renamed from: p0 */
    public final void mo28718p0(float f10) {
        this.f72682c0 = f10;
        synchronized (this) {
            this.f72773f0 |= 4;
        }
        notifyPropertyChanged(C13449BR.pointerCenterX);
        m11684b0();
    }

    @Override // p829q8.AbstractC22158R0
    /* JADX INFO: renamed from: q0 */
    public final void mo28719q0(float f10) {
        this.f72681b0 = f10;
        synchronized (this) {
            this.f72773f0 |= 2;
        }
        notifyPropertyChanged(C13449BR.pointerHeight);
        m11684b0();
    }

    @Override // p829q8.AbstractC22158R0
    /* JADX INFO: renamed from: r0 */
    public final void mo28720r0(boolean z10) {
        this.f72684e0 = z10;
        synchronized (this) {
            this.f72773f0 |= 16;
        }
        notifyPropertyChanged(C13449BR.useWidePointer);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72773f0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72773f0 = 64L;
        }
        m11684b0();
    }
}
