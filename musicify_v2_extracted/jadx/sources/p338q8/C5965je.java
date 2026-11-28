package p338q8;

import Bj.a;
import I2.e;
import android.graphics.drawable.Drawable;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.je, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5965je extends AbstractC5949ie {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f72740g0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (353 == i10) {
            o0((Drawable) obj);
            return true;
        }
        if (354 == i10) {
            p0((Drawable) obj);
            return true;
        }
        if (356 == i10) {
            r0(((Integer) obj).intValue());
            return true;
        }
        if (355 != i10) {
            return false;
        }
        q0((String) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        float dimension;
        boolean z10;
        boolean z11;
        long j11;
        int i10;
        int i11;
        int i12;
        Drawable drawable;
        Drawable drawable2;
        synchronized (this) {
            j10 = this.f72740g0;
            this.f72740g0 = 0L;
        }
        Drawable drawableF = this.f72659e0;
        Drawable drawableF2 = this.f72660f0;
        int i13 = this.f72658d0;
        String str = this.f72657c0;
        long j12 = j10 & 17;
        float dimension2 = 0.0f;
        if (j12 != 0) {
            z10 = drawableF == null;
            if (j12 != 0) {
                j10 |= z10 ? 320L : 160L;
            }
            dimension = z10 ? this.f72655a0.getResources().getDimension(R.dimen.minimum_font_size) : this.f72655a0.getResources().getDimension(R.dimen.emoji_size_nowplaying);
        } else {
            dimension = 0.0f;
            z10 = false;
        }
        long j13 = j10 & 18;
        if (j13 != r4) {
            z11 = drawableF2 == null;
            if (j13 != r4) {
                j10 |= z11 ? 327680L : 163840L;
            }
        } else {
            z11 = false;
        }
        long j14 = j10 & 20;
        if (j14 != r4) {
            boolean z12 = i13 > 1;
            j11 = 17;
            boolean z13 = i13 > 2;
            if (j14 != r4) {
                j10 |= z12 ? 1049600L : 524800L;
            }
            if ((j10 & 20) != 0) {
                j10 |= z13 ? 16384L : 8192L;
            }
            i10 = z12 ? 0 : 8;
            dimension2 = z12 ? this.f72652X.getResources().getDimension(R.dimen.reactions_margin) : 0.0f;
            i11 = z13 ? 0 : 8;
        } else {
            j11 = 17;
            i10 = 0;
            i11 = 0;
        }
        long j15 = j10 & 24;
        if (j15 != r4) {
            boolean z14 = str == null;
            if (j15 != r4) {
                j10 |= z14 ? 4096L : 2048L;
            }
            i12 = z14 ? 8 : 0;
        } else {
            i12 = 0;
        }
        long j16 = j10 & j11;
        if (j16 == r4) {
            drawableF = null;
        } else if (z10) {
            drawableF = a.f(this.f72652X.getContext(), R.drawable.reactions_background_circle);
        }
        long j17 = j10 & 18;
        if (j17 != r4) {
            Drawable drawableF3 = z11 ? a.f(this.f72653Y.getContext(), R.drawable.nowplaying_avatarstack_slice) : drawableF2;
            if (z11) {
                drawableF2 = a.f(this.f72654Z.getContext(), R.drawable.nowplaying_avatarstack_slice);
            }
            drawable2 = drawableF2;
            drawable = drawableF3;
        } else {
            drawable = null;
            drawable2 = null;
        }
        if ((j10 & 20) != r4) {
            I8.z(this.f72652X, dimension2);
            this.f72653Y.setVisibility(i11);
            this.f72654Z.setVisibility(i10);
        }
        if (j16 != r4) {
            this.f72652X.setImageDrawable(drawableF);
            this.f72655a0.setTextSize(0, dimension);
        }
        if ((j10 & 24) != r4) {
            this.f72652X.setVisibility(i12);
            e.a(this.f72655a0, str);
            this.f72655a0.setVisibility(i12);
        }
        if (j17 != r4) {
            this.f72653Y.setImageDrawable(drawable);
            this.f72654Z.setImageDrawable(drawable2);
        }
    }

    @Override // p338q8.AbstractC5949ie
    public final void o0(Drawable drawable) {
        this.f72659e0 = drawable;
        synchronized (this) {
            this.f72740g0 |= 1;
        }
        notifyPropertyChanged(353);
        b0();
    }

    @Override // p338q8.AbstractC5949ie
    public final void p0(Drawable drawable) {
        this.f72660f0 = drawable;
        synchronized (this) {
            this.f72740g0 |= 2;
        }
        notifyPropertyChanged(354);
        b0();
    }

    @Override // p338q8.AbstractC5949ie
    public final void q0(String str) {
        this.f72657c0 = str;
        synchronized (this) {
            this.f72740g0 |= 8;
        }
        notifyPropertyChanged(355);
        b0();
    }

    @Override // p338q8.AbstractC5949ie
    public final void r0(int i10) {
        this.f72658d0 = i10;
        synchronized (this) {
            this.f72740g0 |= 4;
        }
        notifyPropertyChanged(356);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72740g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72740g0 = 16L;
        }
        b0();
    }
}
