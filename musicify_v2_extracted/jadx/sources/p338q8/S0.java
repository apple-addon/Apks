package p338q8;

import I2.f;
import android.content.res.Resources;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class S0 extends R0 {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f71065f0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (182 == i10) {
            this.f70971Z = ((Float) obj).floatValue();
            synchronized (this) {
                this.f71065f0 |= 1;
            }
            notifyPropertyChanged(BR.horizontalPadding);
            b0();
            return true;
        }
        if (334 == i10) {
            q0(((Float) obj).floatValue());
            return true;
        }
        if (333 == i10) {
            p0(((Float) obj).floatValue());
            return true;
        }
        if (246 == i10) {
            this.f70975d0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71065f0 |= 8;
            }
            notifyPropertyChanged(BR.isPointerOnTop);
            b0();
            return true;
        }
        if (458 == i10) {
            r0(((Boolean) obj).booleanValue());
            return true;
        }
        if (97 != i10) {
            return false;
        }
        o0(((Float) obj).floatValue());
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007b A[PHI: r2
      0x007b: PHI (r2v1 long) = (r2v0 long), (r2v4 long) binds: [B:7:0x001f, B:15:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        float dimension;
        synchronized (this) {
            j10 = this.f71065f0;
            this.f71065f0 = 0L;
        }
        float f10 = this.f70971Z;
        float f11 = this.f70973b0;
        float f12 = this.f70974c0;
        boolean z10 = this.f70975d0;
        boolean z11 = this.f70976e0;
        float f13 = this.f70972a0;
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
                Resources resources = this.f70970Y.getResources();
                if (z10) {
                    dimension = resources.getDimension(R.dimen.tooltip_shadow_elevation);
                } else {
                    dimension = this.f70970Y.getResources().getDimension(R.dimen.tooltip_shadow_elevation) + resources.getDimension(R.dimen.tooltip_arrow_height);
                }
                Resources resources2 = this.f70970Y.getResources();
                if (z10) {
                    dimension2 = this.f70970Y.getResources().getDimension(R.dimen.tooltip_shadow_elevation) + resources2.getDimension(R.dimen.tooltip_arrow_height);
                } else {
                    dimension2 = resources2.getDimension(R.dimen.tooltip_shadow_elevation);
                }
            } else {
                j11 = 0;
                dimension = 0.0f;
            }
        }
        if ((j10 & 96) != j11) {
            this.f70969X.setRadius(f13);
        }
        if ((j10 & 94) != j11) {
            Q0.b(this.f70969X, f11, f12, z10, z11);
        }
        if ((65 & j10) != j11) {
            f.e(this.f70970Y, f10);
            f.d(this.f70970Y, f10);
        }
        if ((j10 & 72) != j11) {
            f.f(this.f70970Y, dimension2);
            f.c(this.f70970Y, dimension);
        }
    }

    @Override // p338q8.R0
    public final void o0(float f10) {
        this.f70972a0 = f10;
        synchronized (this) {
            this.f71065f0 |= 32;
        }
        notifyPropertyChanged(97);
        b0();
    }

    @Override // p338q8.R0
    public final void p0(float f10) {
        this.f70974c0 = f10;
        synchronized (this) {
            this.f71065f0 |= 4;
        }
        notifyPropertyChanged(BR.pointerCenterX);
        b0();
    }

    @Override // p338q8.R0
    public final void q0(float f10) {
        this.f70973b0 = f10;
        synchronized (this) {
            this.f71065f0 |= 2;
        }
        notifyPropertyChanged(BR.pointerHeight);
        b0();
    }

    @Override // p338q8.R0
    public final void r0(boolean z10) {
        this.f70976e0 = z10;
        synchronized (this) {
            this.f71065f0 |= 16;
        }
        notifyPropertyChanged(BR.useWidePointer);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71065f0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71065f0 = 64L;
        }
        b0();
    }
}
