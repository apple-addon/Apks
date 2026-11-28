package p338q8;

import Bj.a;
import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.C;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.u1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6138u1 extends AbstractC6121t1 {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final ViewDataBinding.f f73593g0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f73594f0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(5);
        f73593g0 = fVar;
        fVar.a(0, new String[]{"button_b_knockout", "button_b_knockout", "button_b", "button_b"}, new int[]{1, 2, 3, 4}, new int[]{R.layout.button_b_knockout, R.layout.button_b_knockout, R.layout.button_b, R.layout.button_b});
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f73594f0 |= 1;
            }
            return true;
        }
        if (i10 == 1) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f73594f0 |= 2;
            }
            return true;
        }
        if (i10 == 2) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f73594f0 |= 4;
            }
            return true;
        }
        if (i10 != 3) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f73594f0 |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void g0(C c10) {
        super.g0(c10);
        this.f73503Z.g0(c10);
        this.f73505b0.g0(c10);
        this.f73502Y.g0(c10);
        this.f73504a0.g0(c10);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (95 == i10) {
            o0((R0) obj);
            return true;
        }
        if (457 == i10) {
            r0((Boolean) obj);
            return true;
        }
        if (211 == i10) {
            p0((Boolean) obj);
            return true;
        }
        if (263 != i10) {
            return false;
        }
        q0(((Boolean) obj).booleanValue());
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        boolean z10;
        boolean z11;
        int i10;
        int i11;
        Drawable drawableF;
        Drawable drawableF2;
        Drawable drawable;
        Drawable drawableF3;
        Context context;
        int i12;
        Context context2;
        int i13;
        synchronized (this) {
            j10 = this.f73594f0;
            j11 = 0;
            this.f73594f0 = 0L;
        }
        R0 r10 = this.f73506c0;
        Boolean bool = this.f73508e0;
        Boolean bool2 = this.f73507d0;
        long j12 = j10 & 576;
        int i14 = 0;
        if (j12 != 0) {
            z10 = bool != null;
            if (j12 != 0) {
                j10 = z10 ? j10 | 33556480 : j10 | 16778240;
            }
        } else {
            z10 = false;
        }
        long j13 = j10 & 640;
        if (j13 != 0) {
            z11 = bool2 == null;
            if (j13 != 0) {
                j10 = z11 ? j10 | 2105344 : j10 | 1052672;
            }
        } else {
            z11 = false;
        }
        if ((j10 & 33556480) != 0) {
            boolean zF0 = ViewDataBinding.f0(bool);
            if ((j10 & 33554432) != 0) {
                j10 |= zF0 ? 131072L : 65536L;
            }
            if ((j10 & 2048) != 0) {
                j10 |= zF0 ? 8388608L : 4194304L;
            }
            i11 = ((j10 & 33554432) == 0 || zF0) ? 0 : 8;
            i10 = ((j10 & 2048) == 0 || !zF0) ? 0 : 8;
        } else {
            i10 = 0;
            i11 = 0;
        }
        if ((j10 & 1052672) != 0) {
            boolean zF1 = ViewDataBinding.f0(bool2);
            if ((j10 & 4096) != 0) {
                j10 |= zF1 ? 32768L : 16384L;
            }
            if ((j10 & 1048576) != 0) {
                j10 |= zF1 ? 524288L : 262144L;
            }
            if ((j10 & 4096) != 0) {
                if (zF1) {
                    context2 = this.f30564d.getContext();
                    i13 = R.drawable.button_icon_play_dark;
                } else {
                    context2 = this.f30564d.getContext();
                    i13 = R.drawable.button_icon_play_light;
                }
                drawableF = a.f(context2, i13);
            } else {
                j11 = 0;
                drawableF = null;
            }
            if ((j10 & 1048576) != j11) {
                if (zF1) {
                    context = this.f30564d.getContext();
                    i12 = R.drawable.button_icon_shuffle_dark;
                } else {
                    context = this.f30564d.getContext();
                    i12 = R.drawable.button_icon_shuffle_light;
                }
                drawableF2 = a.f(context, i12);
            } else {
                drawableF2 = null;
            }
        } else {
            j11 = 0;
            drawableF = null;
            drawableF2 = null;
        }
        long j14 = 576 & j10;
        if (j14 != j11) {
            i14 = z10 ? i10 : 0;
            if (!z10) {
                i11 = 8;
            }
        } else {
            i11 = 0;
        }
        long j15 = j10 & 640;
        if (j15 != j11) {
            if (z11) {
                drawableF = a.f(this.f30564d.getContext(), R.drawable.button_icon_play);
            }
            Drawable drawable2 = drawableF;
            drawableF3 = z11 ? a.f(this.f30564d.getContext(), R.drawable.button_icon_shuffle) : drawableF2;
            drawable = drawable2;
        } else {
            drawable = null;
            drawableF3 = null;
        }
        if (j14 != j11) {
            this.f73502Y.f30564d.setVisibility(i14);
            this.f73503Z.f30564d.setVisibility(i11);
            this.f73504a0.f30564d.setVisibility(i14);
            this.f73505b0.f30564d.setVisibility(i11);
        }
        if (j15 != j11) {
            this.f73502Y.p0(drawable);
            this.f73502Y.s0(bool2);
            this.f73503Z.s0(bool2);
            this.f73504a0.p0(drawableF3);
            this.f73504a0.s0(bool2);
            this.f73505b0.s0(bool2);
        }
        if ((512 & j10) != j11) {
            AbstractC5885f1 abstractC5885f1 = this.f73502Y;
            Boolean bool3 = Boolean.FALSE;
            abstractC5885f1.t0(bool3);
            this.f73502Y.q0(this.f30564d.getResources().getString(R.string.play_button));
            this.f73502Y.o0(this.f30564d.getResources().getString(R.string.play_button));
            this.f73503Z.p0(a.f(this.f30564d.getContext(), R.drawable.button_icon_play_knockout));
            this.f73503Z.t0(bool3);
            this.f73503Z.q0(this.f30564d.getResources().getString(R.string.play_button));
            this.f73503Z.o0(this.f30564d.getResources().getString(R.string.play_button));
            this.f73504a0.q0(this.f30564d.getResources().getString(R.string.shuffle));
            AbstractC5885f1 abstractC5885f2 = this.f73504a0;
            Boolean bool4 = Boolean.TRUE;
            abstractC5885f2.t0(bool4);
            this.f73504a0.o0(this.f30564d.getResources().getString(R.string.play_shuffled));
            this.f73505b0.p0(a.f(this.f30564d.getContext(), R.drawable.button_icon_shuffle_knockout));
            this.f73505b0.q0(this.f30564d.getResources().getString(R.string.shuffle));
            this.f73505b0.t0(bool4);
            this.f73505b0.o0(this.f30564d.getResources().getString(R.string.play_shuffled));
        }
        if ((544 & j10) != j11) {
            this.f73502Y.r0(r10);
            this.f73503Z.r0(r10);
            this.f73504a0.r0(r10);
            this.f73505b0.r0(r10);
        }
        if ((j10 & 768) != j11) {
            this.f73502Y.getClass();
            this.f73503Z.getClass();
            this.f73504a0.getClass();
            this.f73505b0.getClass();
        }
        this.f73503Z.m();
        this.f73505b0.m();
        this.f73502Y.m();
        this.f73504a0.m();
    }

    @Override // p338q8.AbstractC6121t1
    public final void o0(R0 r10) {
        this.f73506c0 = r10;
        synchronized (this) {
            this.f73594f0 |= 32;
        }
        notifyPropertyChanged(95);
        b0();
    }

    @Override // p338q8.AbstractC6121t1
    public final void p0(Boolean bool) {
        this.f73507d0 = bool;
        synchronized (this) {
            this.f73594f0 |= 128;
        }
        notifyPropertyChanged(BR.isDarkArtwork);
        b0();
    }

    @Override // p338q8.AbstractC6121t1
    public final void q0(boolean z10) {
        synchronized (this) {
            this.f73594f0 |= 256;
        }
        notifyPropertyChanged(BR.isUberHeader);
        b0();
    }

    @Override // p338q8.AbstractC6121t1
    public final void r0(Boolean bool) {
        this.f73508e0 = bool;
        synchronized (this) {
            this.f73594f0 |= 64;
        }
        notifyPropertyChanged(BR.useKnockout);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f73594f0 != 0) {
                    return true;
                }
                return this.f73503Z.v() || this.f73505b0.v() || this.f73502Y.v() || this.f73504a0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73594f0 = 512L;
        }
        this.f73503Z.x();
        this.f73505b0.x();
        this.f73502Y.x();
        this.f73504a0.x();
        b0();
    }
}
