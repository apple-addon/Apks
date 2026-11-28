package p829q8;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.playback.C13449BR;
import p041Bj.C0433a;

/* JADX INFO: renamed from: q8.u1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22663u1 extends AbstractC22646t1 {

    /* JADX INFO: renamed from: g0 */
    public static final ViewDataBinding.C8869f f75301g0;

    /* JADX INFO: renamed from: f0 */
    public long f75302f0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(5);
        f75301g0 = c8869f;
        c8869f.m11700a(0, new String[]{"button_b_knockout", "button_b_knockout", "button_b", "button_b"}, new int[]{1, 2, 3, 4}, new int[]{R.layout.button_b_knockout, R.layout.button_b_knockout, R.layout.button_b, R.layout.button_b});
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f75302f0 |= 1;
            }
            return true;
        }
        if (i10 == 1) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f75302f0 |= 2;
            }
            return true;
        }
        if (i10 == 2) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f75302f0 |= 4;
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
            this.f75302f0 |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: g0 */
    public final void mo11685g0(InterfaceC9131C interfaceC9131C) {
        super.mo11685g0(interfaceC9131C);
        this.f75211Z.mo11685g0(interfaceC9131C);
        this.f75213b0.mo11685g0(interfaceC9131C);
        this.f75210Y.mo11685g0(interfaceC9131C);
        this.f75212a0.mo11685g0(interfaceC9131C);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (95 == i10) {
            mo29046o0((InterfaceC11571R0) obj);
            return true;
        }
        if (457 == i10) {
            mo29049r0((Boolean) obj);
            return true;
        }
        if (211 == i10) {
            mo29047p0((Boolean) obj);
            return true;
        }
        if (263 != i10) {
            return false;
        }
        mo29048q0(((Boolean) obj).booleanValue());
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        boolean z10;
        boolean z11;
        int i10;
        int i11;
        Drawable drawableM810f;
        Drawable drawableM810f2;
        Drawable drawable;
        Drawable drawableM810f3;
        Context context;
        int i12;
        Context context2;
        int i13;
        synchronized (this) {
            j10 = this.f75302f0;
            j11 = 0;
            this.f75302f0 = 0L;
        }
        InterfaceC11571R0 interfaceC11571R0 = this.f75214c0;
        Boolean bool = this.f75216e0;
        Boolean bool2 = this.f75215d0;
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
            boolean zM11675f0 = ViewDataBinding.m11675f0(bool);
            if ((j10 & 33554432) != 0) {
                j10 |= zM11675f0 ? 131072L : 65536L;
            }
            if ((j10 & 2048) != 0) {
                j10 |= zM11675f0 ? 8388608L : 4194304L;
            }
            i11 = ((j10 & 33554432) == 0 || zM11675f0) ? 0 : 8;
            i10 = ((j10 & 2048) == 0 || !zM11675f0) ? 0 : 8;
        } else {
            i10 = 0;
            i11 = 0;
        }
        if ((j10 & 1052672) != 0) {
            boolean zM11675f1 = ViewDataBinding.m11675f0(bool2);
            if ((j10 & 4096) != 0) {
                j10 |= zM11675f1 ? 32768L : 16384L;
            }
            if ((j10 & 1048576) != 0) {
                j10 |= zM11675f1 ? 524288L : 262144L;
            }
            if ((j10 & 4096) != 0) {
                if (zM11675f1) {
                    context2 = this.f31017d.getContext();
                    i13 = R.drawable.button_icon_play_dark;
                } else {
                    context2 = this.f31017d.getContext();
                    i13 = R.drawable.button_icon_play_light;
                }
                drawableM810f = C0433a.m810f(context2, i13);
            } else {
                j11 = 0;
                drawableM810f = null;
            }
            if ((j10 & 1048576) != j11) {
                if (zM11675f1) {
                    context = this.f31017d.getContext();
                    i12 = R.drawable.button_icon_shuffle_dark;
                } else {
                    context = this.f31017d.getContext();
                    i12 = R.drawable.button_icon_shuffle_light;
                }
                drawableM810f2 = C0433a.m810f(context, i12);
            } else {
                drawableM810f2 = null;
            }
        } else {
            j11 = 0;
            drawableM810f = null;
            drawableM810f2 = null;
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
                drawableM810f = C0433a.m810f(this.f31017d.getContext(), R.drawable.button_icon_play);
            }
            Drawable drawable2 = drawableM810f;
            drawableM810f3 = z11 ? C0433a.m810f(this.f31017d.getContext(), R.drawable.button_icon_shuffle) : drawableM810f2;
            drawable = drawable2;
        } else {
            drawable = null;
            drawableM810f3 = null;
        }
        if (j14 != j11) {
            this.f75210Y.f31017d.setVisibility(i14);
            this.f75211Z.f31017d.setVisibility(i11);
            this.f75212a0.f31017d.setVisibility(i14);
            this.f75213b0.f31017d.setVisibility(i11);
        }
        if (j15 != j11) {
            this.f75210Y.mo28892p0(drawable);
            this.f75210Y.mo28895s0(bool2);
            this.f75211Z.mo28924s0(bool2);
            this.f75212a0.mo28892p0(drawableM810f3);
            this.f75212a0.mo28895s0(bool2);
            this.f75213b0.mo28924s0(bool2);
        }
        if ((512 & j10) != j11) {
            AbstractC22402f1 abstractC22402f1 = this.f75210Y;
            Boolean bool3 = Boolean.FALSE;
            abstractC22402f1.mo28896t0(bool3);
            this.f75210Y.mo28893q0(this.f31017d.getResources().getString(R.string.play_button));
            this.f75210Y.mo28891o0(this.f31017d.getResources().getString(R.string.play_button));
            this.f75211Z.mo28921p0(C0433a.m810f(this.f31017d.getContext(), R.drawable.button_icon_play_knockout));
            this.f75211Z.mo28925t0(bool3);
            this.f75211Z.mo28922q0(this.f31017d.getResources().getString(R.string.play_button));
            this.f75211Z.mo28920o0(this.f31017d.getResources().getString(R.string.play_button));
            this.f75212a0.mo28893q0(this.f31017d.getResources().getString(R.string.shuffle));
            AbstractC22402f1 abstractC22402f2 = this.f75212a0;
            Boolean bool4 = Boolean.TRUE;
            abstractC22402f2.mo28896t0(bool4);
            this.f75212a0.mo28891o0(this.f31017d.getResources().getString(R.string.play_shuffled));
            this.f75213b0.mo28921p0(C0433a.m810f(this.f31017d.getContext(), R.drawable.button_icon_shuffle_knockout));
            this.f75213b0.mo28922q0(this.f31017d.getResources().getString(R.string.shuffle));
            this.f75213b0.mo28925t0(bool4);
            this.f75213b0.mo28920o0(this.f31017d.getResources().getString(R.string.play_shuffled));
        }
        if ((544 & j10) != j11) {
            this.f75210Y.mo28894r0(interfaceC11571R0);
            this.f75211Z.mo28923r0(interfaceC11571R0);
            this.f75212a0.mo28894r0(interfaceC11571R0);
            this.f75213b0.mo28923r0(interfaceC11571R0);
        }
        if ((j10 & 768) != j11) {
            this.f75210Y.getClass();
            this.f75211Z.getClass();
            this.f75212a0.getClass();
            this.f75213b0.getClass();
        }
        this.f75211Z.m11692m();
        this.f75213b0.m11692m();
        this.f75210Y.m11692m();
        this.f75212a0.m11692m();
    }

    @Override // p829q8.AbstractC22646t1
    /* JADX INFO: renamed from: o0 */
    public final void mo29046o0(InterfaceC11571R0 interfaceC11571R0) {
        this.f75214c0 = interfaceC11571R0;
        synchronized (this) {
            this.f75302f0 |= 32;
        }
        notifyPropertyChanged(95);
        m11684b0();
    }

    @Override // p829q8.AbstractC22646t1
    /* JADX INFO: renamed from: p0 */
    public final void mo29047p0(Boolean bool) {
        this.f75215d0 = bool;
        synchronized (this) {
            this.f75302f0 |= 128;
        }
        notifyPropertyChanged(C13449BR.isDarkArtwork);
        m11684b0();
    }

    @Override // p829q8.AbstractC22646t1
    /* JADX INFO: renamed from: q0 */
    public final void mo29048q0(boolean z10) {
        synchronized (this) {
            this.f75302f0 |= 256;
        }
        notifyPropertyChanged(C13449BR.isUberHeader);
        m11684b0();
    }

    @Override // p829q8.AbstractC22646t1
    /* JADX INFO: renamed from: r0 */
    public final void mo29049r0(Boolean bool) {
        this.f75216e0 = bool;
        synchronized (this) {
            this.f75302f0 |= 64;
        }
        notifyPropertyChanged(C13449BR.useKnockout);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f75302f0 != 0) {
                    return true;
                }
                return this.f75211Z.mo11696v() || this.f75213b0.mo11696v() || this.f75210Y.mo11696v() || this.f75212a0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75302f0 = 512L;
        }
        this.f75211Z.mo11697x();
        this.f75213b0.mo11697x();
        this.f75210Y.mo11697x();
        this.f75212a0.mo11697x();
        m11684b0();
    }
}
