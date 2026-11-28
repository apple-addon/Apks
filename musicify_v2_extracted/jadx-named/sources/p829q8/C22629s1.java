package p829q8;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.playback.C13449BR;
import p041Bj.C0433a;

/* JADX INFO: renamed from: q8.s1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22629s1 extends AbstractC22612r1 {

    /* JADX INFO: renamed from: d0 */
    public static final ViewDataBinding.C8869f f75121d0;

    /* JADX INFO: renamed from: c0 */
    public long f75122c0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(3);
        f75121d0 = c8869f;
        c8869f.m11700a(0, new String[]{"button_b", "button_b"}, new int[]{1, 2}, new int[]{R.layout.button_b, R.layout.button_b});
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f75122c0 |= 1;
            }
            return true;
        }
        if (i10 != 1) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f75122c0 |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (95 == i10) {
            this.f75057a0 = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f75122c0 |= 8;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (211 != i10) {
            if (263 != i10) {
                return false;
            }
            ((Boolean) obj).getClass();
            return true;
        }
        this.f75058b0 = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.f75122c0 |= 16;
        }
        notifyPropertyChanged(C13449BR.isDarkArtwork);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        Drawable drawableM810f;
        Drawable drawableM810f2;
        Context context;
        int i10;
        Context context2;
        int i11;
        synchronized (this) {
            j10 = this.f75122c0;
            this.f75122c0 = 0L;
        }
        InterfaceC11571R0 interfaceC11571R0 = this.f75057a0;
        boolean z10 = this.f75058b0;
        long j11 = j10 & 80;
        if (j11 != 0) {
            if (j11 != 0) {
                j10 |= z10 ? 1280L : 640L;
            }
            if (z10) {
                context = this.f31017d.getContext();
                i10 = R.drawable.button_icon_shuffle_dark;
            } else {
                context = this.f31017d.getContext();
                i10 = R.drawable.button_icon_shuffle_light;
            }
            drawableM810f = C0433a.m810f(context, i10);
            if (z10) {
                context2 = this.f31017d.getContext();
                i11 = R.drawable.button_icon_play_dark;
            } else {
                context2 = this.f31017d.getContext();
                i11 = R.drawable.button_icon_play_light;
            }
            drawableM810f2 = C0433a.m810f(context2, i11);
        } else {
            drawableM810f = null;
            drawableM810f2 = null;
        }
        if ((80 & j10) != 0) {
            this.f75055Y.mo28892p0(drawableM810f2);
            this.f75055Y.mo28895s0(Boolean.valueOf(z10));
            this.f75056Z.mo28892p0(drawableM810f);
            this.f75056Z.mo28895s0(Boolean.valueOf(z10));
        }
        if ((64 & j10) != 0) {
            this.f75055Y.mo28893q0(String.valueOf(this.f31017d.getResources().getString(R.string.play_button)));
            this.f75055Y.getClass();
            this.f75055Y.mo28896t0(Boolean.FALSE);
            this.f75056Z.mo28891o0(this.f31017d.getResources().getString(R.string.play_shuffled));
            this.f75056Z.mo28893q0(this.f31017d.getResources().getString(R.string.shuffle));
            this.f75056Z.getClass();
            this.f75056Z.mo28896t0(Boolean.TRUE);
        }
        if ((j10 & 72) != 0) {
            this.f75055Y.mo28894r0(interfaceC11571R0);
            this.f75056Z.mo28894r0(interfaceC11571R0);
        }
        this.f75055Y.m11692m();
        this.f75056Z.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f75122c0 != 0) {
                    return true;
                }
                return this.f75055Y.mo11696v() || this.f75056Z.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75122c0 = 64L;
        }
        this.f75055Y.mo11697x();
        this.f75056Z.mo11697x();
        m11684b0();
    }
}
