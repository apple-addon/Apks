package p338q8;

import android.content.res.Resources;
import android.util.TypedValue;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import p253m2.g;

/* JADX INFO: renamed from: q8.l9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5994l9 extends AbstractC5977k9 {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f72876g0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (178 == i10) {
            p0((Boolean) obj);
            return true;
        }
        if (177 == i10) {
            o0((Float) obj);
            return true;
        }
        if (313 == i10) {
            r0((Boolean) obj);
            return true;
        }
        if (304 != i10) {
            return false;
        }
        q0((Float) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00d2 A[PHI: r9
      0x00d2: PHI (r9v6 float) = (r9v5 float), (r9v8 float) binds: [B:43:0x00aa, B:48:0x00c6] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        boolean zF0;
        float f10;
        float f11;
        float fC0;
        float f12;
        synchronized (this) {
            j10 = this.f72876g0;
            this.f72876g0 = 0L;
        }
        Boolean bool = this.f72802c0;
        Float f13 = this.f72803d0;
        Boolean bool2 = this.f72801b0;
        Float f14 = this.f72804e0;
        boolean zF1 = false;
        if ((31 & j10) != 0) {
            zF0 = ViewDataBinding.f0(bool);
            if ((j10 & 21) != 0) {
                j10 = zF0 ? j10 | 64 : j10 | 32;
            }
            if ((j10 & 27) != 0) {
                j10 |= zF0 ? 1024L : 512L;
            }
        } else {
            zF0 = false;
        }
        float f15 = 0.0f;
        if ((j10 & 16) != 0) {
            Resources resources = this.f30564d.getContext().getResources();
            ThreadLocal<TypedValue> threadLocal = g.f65057a;
            f10 = resources.getFloat(R.dimen.player_vibrant_tertiary_alpha);
        } else {
            f10 = 0.0f;
        }
        long j11 = j10 & 32;
        if (j11 != 0) {
            zF1 = ViewDataBinding.f0(bool2);
            if (j11 != 0) {
                j10 = zF1 ? j10 | 256 : j10 | 128;
            }
        }
        if ((64 & j10) != 0) {
            Resources resources2 = this.f30564d.getContext().getResources();
            ThreadLocal<TypedValue> threadLocal2 = g.f65057a;
            f11 = resources2.getFloat(R.dimen.player_vibrant_primary_alpha);
        } else {
            f11 = 0.0f;
        }
        long j12 = 27 & j10;
        if (j12 != 0) {
            if (!zF0) {
                f13 = f14;
            }
            fC0 = ViewDataBinding.c0(f13);
        } else {
            fC0 = 0.0f;
        }
        if ((384 & j10) != 0) {
            Resources resources3 = this.f30564d.getContext().getResources();
            if ((j10 & 128) != 0) {
                ThreadLocal<TypedValue> threadLocal3 = g.f65057a;
                f10 = resources3.getFloat(R.dimen.player_vibrant_tertiary_alpha);
            }
            if ((j10 & 256) != 0) {
                ThreadLocal<TypedValue> threadLocal4 = g.f65057a;
                f12 = resources3.getFloat(R.dimen.player_vibrant_secondary_alpha);
            } else {
                f12 = 0.0f;
            }
        } else {
            f12 = 0.0f;
        }
        if ((j10 & 32) == 0) {
            f12 = 0.0f;
        } else if (!zF1) {
            f12 = f10;
        }
        long j13 = j10 & 21;
        if (j13 != 0) {
            f15 = zF0 ? f11 : f12;
        }
        if (j13 != 0 && ViewDataBinding.f30553L >= 11) {
            this.f72797X.setAlpha(f15);
            this.f72799Z.setAlpha(f15);
        }
        if (j12 != 0 && ViewDataBinding.f30553L >= 11) {
            this.f72797X.setScaleX(fC0);
            this.f72797X.setScaleY(fC0);
            this.f72798Y.setScaleX(fC0);
            this.f72798Y.setScaleY(fC0);
            this.f72799Z.setScaleX(fC0);
            this.f72799Z.setScaleY(fC0);
        }
        if ((j10 & 16) == 0 || ViewDataBinding.f30553L < 11) {
            return;
        }
        this.f72798Y.setAlpha(f10);
    }

    @Override // p338q8.AbstractC5977k9
    public final void o0(Float f10) {
        this.f72803d0 = f10;
        synchronized (this) {
            this.f72876g0 |= 2;
        }
        notifyPropertyChanged(BR.highlightScale);
        b0();
    }

    @Override // p338q8.AbstractC5977k9
    public final void p0(Boolean bool) {
        this.f72802c0 = bool;
        synchronized (this) {
            this.f72876g0 |= 1;
        }
        notifyPropertyChanged(BR.highlighted);
        b0();
    }

    @Override // p338q8.AbstractC5977k9
    public final void q0(Float f10) {
        this.f72804e0 = f10;
        synchronized (this) {
            this.f72876g0 |= 8;
        }
        notifyPropertyChanged(BR.normalScale);
        b0();
    }

    @Override // p338q8.AbstractC5977k9
    public final void r0(Boolean bool) {
        this.f72801b0 = bool;
        synchronized (this) {
            this.f72876g0 |= 4;
        }
        notifyPropertyChanged(BR.outOfSync);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72876g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72876g0 = 16L;
        }
        b0();
    }
}
