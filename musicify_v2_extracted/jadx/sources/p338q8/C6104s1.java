package p338q8;

import Bj.a;
import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.s1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6104s1 extends AbstractC6087r1 {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final ViewDataBinding.f f73413d0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f73414c0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(3);
        f73413d0 = fVar;
        fVar.a(0, new String[]{"button_b", "button_b"}, new int[]{1, 2}, new int[]{R.layout.button_b, R.layout.button_b});
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f73414c0 |= 1;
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
            this.f73414c0 |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (95 == i10) {
            this.f73349a0 = (R0) obj;
            synchronized (this) {
                this.f73414c0 |= 8;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (211 != i10) {
            if (263 != i10) {
                return false;
            }
            ((Boolean) obj).getClass();
            return true;
        }
        this.f73350b0 = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.f73414c0 |= 16;
        }
        notifyPropertyChanged(BR.isDarkArtwork);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        Drawable drawableF;
        Drawable drawableF2;
        Context context;
        int i10;
        Context context2;
        int i11;
        synchronized (this) {
            j10 = this.f73414c0;
            this.f73414c0 = 0L;
        }
        R0 r10 = this.f73349a0;
        boolean z10 = this.f73350b0;
        long j11 = j10 & 80;
        if (j11 != 0) {
            if (j11 != 0) {
                j10 |= z10 ? 1280L : 640L;
            }
            if (z10) {
                context = this.f30564d.getContext();
                i10 = R.drawable.button_icon_shuffle_dark;
            } else {
                context = this.f30564d.getContext();
                i10 = R.drawable.button_icon_shuffle_light;
            }
            drawableF = a.f(context, i10);
            if (z10) {
                context2 = this.f30564d.getContext();
                i11 = R.drawable.button_icon_play_dark;
            } else {
                context2 = this.f30564d.getContext();
                i11 = R.drawable.button_icon_play_light;
            }
            drawableF2 = a.f(context2, i11);
        } else {
            drawableF = null;
            drawableF2 = null;
        }
        if ((80 & j10) != 0) {
            this.f73347Y.p0(drawableF2);
            this.f73347Y.s0(Boolean.valueOf(z10));
            this.f73348Z.p0(drawableF);
            this.f73348Z.s0(Boolean.valueOf(z10));
        }
        if ((64 & j10) != 0) {
            this.f73347Y.q0(String.valueOf(this.f30564d.getResources().getString(R.string.play_button)));
            this.f73347Y.getClass();
            this.f73347Y.t0(Boolean.FALSE);
            this.f73348Z.o0(this.f30564d.getResources().getString(R.string.play_shuffled));
            this.f73348Z.q0(this.f30564d.getResources().getString(R.string.shuffle));
            this.f73348Z.getClass();
            this.f73348Z.t0(Boolean.TRUE);
        }
        if ((j10 & 72) != 0) {
            this.f73347Y.r0(r10);
            this.f73348Z.r0(r10);
        }
        this.f73347Y.m();
        this.f73348Z.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f73414c0 != 0) {
                    return true;
                }
                return this.f73347Y.v() || this.f73348Z.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73414c0 = 64L;
        }
        this.f73347Y.x();
        this.f73348Z.x();
        b0();
    }
}
