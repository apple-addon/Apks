package p338q8;

import Bj.a;
import I2.e;
import U8.b;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.KnockoutButton;
import com.apple.android.music.playback.BR;
import java.text.DateFormat;

/* JADX INFO: renamed from: q8.i1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5936i1 extends AbstractC5919h1 implements b.a {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final ImageView f72577f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final b f72578g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f72579h0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C5936i1(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 3, null, null);
        super(fVar, view, (KnockoutButton) objArrC[0], (CustomTextView) objArrC[2]);
        this.f72579h0 = -1L;
        this.f72498X.setTag(null);
        this.f72499Y.setTag(null);
        ImageView imageView = (ImageView) objArrC[1];
        this.f72577f0 = imageView;
        imageView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72578g0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f72505e0;
        if (r10 != null) {
            r10.h(view);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (1 == i10) {
            o0((String) obj);
            return true;
        }
        if (58 == i10) {
            p0((Drawable) obj);
            return true;
        }
        if (231 == i10) {
            ((Boolean) obj).getClass();
            return true;
        }
        if (65 == i10) {
            q0((String) obj);
            return true;
        }
        if (364 == i10) {
            t0((Boolean) obj);
            return true;
        }
        if (95 == i10) {
            r0((R0) obj);
            return true;
        }
        if (211 != i10) {
            return false;
        }
        s0((Boolean) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0050 A[PHI: r2
      0x0050: PHI (r2v2 long) = (r2v1 long), (r2v11 long) binds: [B:12:0x002d, B:19:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int integer;
        boolean z10;
        Drawable drawableF;
        Context context;
        int i10;
        synchronized (this) {
            j10 = this.f72579h0;
            this.f72579h0 = 0L;
        }
        String str = this.f72503c0;
        Drawable drawable = this.f72500Z;
        String str2 = this.f72501a0;
        Boolean bool = this.f72502b0;
        Boolean bool2 = this.f72504d0;
        long j11 = j10 & 136;
        if (j11 != 0) {
            G0.k(this.f72498X, str2);
            if (j11 != 0) {
                j10 |= 4096;
            }
        }
        long j12 = j10 & 144;
        if (j12 != 0) {
            boolean zF0 = ViewDataBinding.f0(bool);
            if (j12 != 0) {
                j10 |= zF0 ? 32768L : 16384L;
            }
            if (zF0) {
                integer = this.f72577f0.getResources().getInteger(R.integer.rotation_icon);
            } else {
                integer = 0;
            }
        } else {
            integer = 0;
        }
        long j13 = j10 & 192;
        if (j13 != 0) {
            z10 = bool2 != null;
            if (j13 != 0) {
                j10 = z10 ? j10 | 2048 : j10 | 1024;
            }
        } else {
            z10 = false;
        }
        long j14 = j10 & 2048;
        Drawable drawableF2 = null;
        if (j14 != 0) {
            boolean zF1 = ViewDataBinding.f0(bool2);
            if (j14 != 0) {
                j10 |= zF1 ? 512L : 256L;
            }
            if (zF1) {
                context = this.f72498X.getContext();
                i10 = R.drawable.button_b_background_uber_header_light;
            } else {
                context = this.f72498X.getContext();
                i10 = R.drawable.button_b_background_uber_header_dark;
            }
            drawableF = a.f(context, i10);
        } else {
            drawableF = null;
        }
        long j15 = j10 & 192;
        if (j15 != 0) {
            drawableF2 = z10 ? drawableF : a.f(this.f72498X.getContext(), R.drawable.button_b_background);
        }
        Drawable drawable2 = drawableF2;
        if (j15 != 0) {
            this.f72498X.setBackground(drawable2);
        }
        if ((129 & j10) != r4 && ViewDataBinding.f30553L >= 4) {
            this.f72498X.setContentDescription(str);
        }
        if ((128 & j10) != r4) {
            this.f72498X.setOnClickListener(this.f72578g0);
        }
        if ((j10 & 136) != r4) {
            e.a(this.f72499Y, str2);
            this.f72499Y.setVisibility(0);
        }
        if ((130 & j10) != r4) {
            this.f72577f0.setImageDrawable(drawable);
        }
        if ((j10 & 144) != 0) {
            ImageView imageView = this.f72577f0;
            DateFormat dateFormat = G0.f69971a;
            if (imageView != null) {
                imageView.setRotationY(integer);
            }
        }
    }

    @Override // p338q8.AbstractC5919h1
    public final void o0(String str) {
        this.f72503c0 = str;
        synchronized (this) {
            this.f72579h0 |= 1;
        }
        notifyPropertyChanged(1);
        b0();
    }

    @Override // p338q8.AbstractC5919h1
    public final void p0(Drawable drawable) {
        this.f72500Z = drawable;
        synchronized (this) {
            this.f72579h0 |= 2;
        }
        notifyPropertyChanged(58);
        b0();
    }

    @Override // p338q8.AbstractC5919h1
    public final void q0(String str) {
        this.f72501a0 = str;
        synchronized (this) {
            this.f72579h0 |= 8;
        }
        notifyPropertyChanged(65);
        b0();
    }

    @Override // p338q8.AbstractC5919h1
    public final void r0(R0 r10) {
        this.f72505e0 = r10;
        synchronized (this) {
            this.f72579h0 |= 32;
        }
        notifyPropertyChanged(95);
        b0();
    }

    @Override // p338q8.AbstractC5919h1
    public final void s0(Boolean bool) {
        this.f72504d0 = bool;
        synchronized (this) {
            this.f72579h0 |= 64;
        }
        notifyPropertyChanged(BR.isDarkArtwork);
        b0();
    }

    @Override // p338q8.AbstractC5919h1
    public final void t0(Boolean bool) {
        this.f72502b0 = bool;
        synchronized (this) {
            this.f72579h0 |= 16;
        }
        notifyPropertyChanged(BR.rtlMirror);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72579h0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72579h0 = 128L;
        }
        b0();
    }
}
