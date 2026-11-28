package p829q8;

import android.graphics.drawable.Drawable;
import com.apple.android.music.R;
import p041Bj.C0433a;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.je */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22487je extends AbstractC22469ie {

    /* JADX INFO: renamed from: g0 */
    public long f74448g0;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (353 == i10) {
            mo28932o0((Drawable) obj);
            return true;
        }
        if (354 == i10) {
            mo28933p0((Drawable) obj);
            return true;
        }
        if (356 == i10) {
            mo28935r0(((Integer) obj).intValue());
            return true;
        }
        if (355 != i10) {
            return false;
        }
        mo28934q0((String) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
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
            j10 = this.f74448g0;
            this.f74448g0 = 0L;
        }
        Drawable drawableM810f = this.f74367e0;
        Drawable drawableM810f2 = this.f74368f0;
        int i13 = this.f74366d0;
        String str = this.f74365c0;
        long j12 = j10 & 17;
        float dimension2 = 0.0f;
        if (j12 != 0) {
            z10 = drawableM810f == null;
            if (j12 != 0) {
                j10 |= z10 ? 320L : 160L;
            }
            dimension = z10 ? this.f74363a0.getResources().getDimension(R.dimen.minimum_font_size) : this.f74363a0.getResources().getDimension(R.dimen.emoji_size_nowplaying);
        } else {
            dimension = 0.0f;
            z10 = false;
        }
        long j13 = j10 & 18;
        if (j13 != r4) {
            z11 = drawableM810f2 == null;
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
            dimension2 = z12 ? this.f74360X.getResources().getDimension(R.dimen.reactions_margin) : 0.0f;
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
            drawableM810f = null;
        } else if (z10) {
            drawableM810f = C0433a.m810f(this.f74360X.getContext(), R.drawable.reactions_background_circle);
        }
        long j17 = j10 & 18;
        if (j17 != r4) {
            Drawable drawableM810f3 = z11 ? C0433a.m810f(this.f74361Y.getContext(), R.drawable.nowplaying_avatarstack_slice) : drawableM810f2;
            if (z11) {
                drawableM810f2 = C0433a.m810f(this.f74362Z.getContext(), R.drawable.nowplaying_avatarstack_slice);
            }
            drawable2 = drawableM810f2;
            drawable = drawableM810f3;
        } else {
            drawable = null;
            drawable2 = null;
        }
        if ((j10 & 20) != r4) {
            C22014I8.m28656z(this.f74360X, dimension2);
            this.f74361Y.setVisibility(i11);
            this.f74362Z.setVisibility(i10);
        }
        if (j16 != r4) {
            this.f74360X.setImageDrawable(drawableM810f);
            this.f74363a0.setTextSize(0, dimension);
        }
        if ((j10 & 24) != r4) {
            this.f74360X.setVisibility(i12);
            C2177e.m3548a(this.f74363a0, str);
            this.f74363a0.setVisibility(i12);
        }
        if (j17 != r4) {
            this.f74361Y.setImageDrawable(drawable);
            this.f74362Z.setImageDrawable(drawable2);
        }
    }

    @Override // p829q8.AbstractC22469ie
    /* JADX INFO: renamed from: o0 */
    public final void mo28932o0(Drawable drawable) {
        this.f74367e0 = drawable;
        synchronized (this) {
            this.f74448g0 |= 1;
        }
        notifyPropertyChanged(353);
        m11684b0();
    }

    @Override // p829q8.AbstractC22469ie
    /* JADX INFO: renamed from: p0 */
    public final void mo28933p0(Drawable drawable) {
        this.f74368f0 = drawable;
        synchronized (this) {
            this.f74448g0 |= 2;
        }
        notifyPropertyChanged(354);
        m11684b0();
    }

    @Override // p829q8.AbstractC22469ie
    /* JADX INFO: renamed from: q0 */
    public final void mo28934q0(String str) {
        this.f74365c0 = str;
        synchronized (this) {
            this.f74448g0 |= 8;
        }
        notifyPropertyChanged(355);
        m11684b0();
    }

    @Override // p829q8.AbstractC22469ie
    /* JADX INFO: renamed from: r0 */
    public final void mo28935r0(int i10) {
        this.f74366d0 = i10;
        synchronized (this) {
            this.f74448g0 |= 4;
        }
        notifyPropertyChanged(356);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74448g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74448g0 = 16L;
        }
        m11684b0();
    }
}
