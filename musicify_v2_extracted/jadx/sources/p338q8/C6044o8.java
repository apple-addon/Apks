package p338q8;

import Bj.a;
import I2.e;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;
import java.text.DateFormat;

/* JADX INFO: renamed from: q8.o8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6044o8 extends AbstractC6027n8 {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final ImageView f73126g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f73127h0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C6044o8(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 3, null, null);
        super(fVar, view, (LinearLayout) objArrC[0], (CustomTextView) objArrC[2]);
        this.f73127h0 = -1L;
        this.f73047X.setTag(null);
        this.f73048Y.setTag(null);
        ImageView imageView = (ImageView) objArrC[1];
        this.f73126g0 = imageView;
        imageView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (1 == i10) {
            this.f73052c0 = (String) obj;
            synchronized (this) {
                this.f73127h0 |= 1;
            }
            notifyPropertyChanged(1);
            b0();
            return true;
        }
        if (212 == i10) {
            q0(((Boolean) obj).booleanValue());
            return true;
        }
        if (58 == i10) {
            o0((Drawable) obj);
            return true;
        }
        if (231 == i10) {
            r0(((Boolean) obj).booleanValue());
            return true;
        }
        if (65 == i10) {
            p0((String) obj);
            return true;
        }
        if (364 == i10) {
            s0((Boolean) obj);
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f73054e0 = (R0) obj;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006d A[PHI: r2
      0x006d: PHI (r2v3 long) = (r2v2 long), (r2v11 long) binds: [B:18:0x0049, B:25:0x005d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int integer;
        int iP;
        Drawable drawableF;
        CustomTextView customTextView;
        int i10;
        synchronized (this) {
            j10 = this.f73127h0;
            this.f73127h0 = 0L;
        }
        String str = this.f73052c0;
        boolean z10 = this.f73053d0;
        Drawable drawable = this.f73049Z;
        boolean z11 = this.f73055f0;
        String str2 = this.f73050a0;
        Boolean bool = this.f73051b0;
        long j11 = j10 & 138;
        if (j11 != 0 && j11 != 0) {
            j10 = z11 ? j10 | 532480 : j10 | 266240;
        }
        long j12 = j10 & 144;
        if (j12 != 0) {
            G0.k(this.f73047X, str2);
            if (j12 != 0) {
                j10 |= 16384;
            }
        }
        long j13 = j10 & 160;
        if (j13 != 0) {
            boolean zF0 = ViewDataBinding.f0(bool);
            if (j13 != 0) {
                j10 |= zF0 ? 131072L : 65536L;
            }
            if (zF0) {
                integer = this.f73126g0.getResources().getInteger(R.integer.rotation_icon);
            } else {
                integer = 0;
            }
        } else {
            integer = 0;
        }
        Drawable drawable2 = null;
        if ((j10 & 532480) != 0) {
            if ((j10 & 8192) != 0) {
                j10 |= z10 ? 512L : 256L;
            }
            if ((j10 & 524288) != 0) {
                j10 |= z10 ? 2048L : 1024L;
            }
            if ((8192 & j10) != 0) {
                drawableF = a.f(this.f73047X.getContext(), z10 ? R.drawable.button_b_background_uber_header_light : R.drawable.button_b_background_uber_header_dark);
            } else {
                drawableF = null;
            }
            if ((j10 & 524288) != 0) {
                if (z10) {
                    customTextView = this.f73048Y;
                    i10 = R.color.button_b_text_color_dark;
                } else {
                    customTextView = this.f73048Y;
                    i10 = R.color.button_b_text_color_light;
                }
                iP = ViewDataBinding.p(customTextView, i10);
            } else {
                iP = 0;
            }
        } else {
            iP = 0;
            drawableF = null;
        }
        long j14 = 138 & j10;
        if (j14 != 0) {
            if (!z11) {
                drawableF = a.f(this.f73047X.getContext(), R.drawable.button_b_background);
            }
            drawable2 = drawableF;
            if (!z11) {
                iP = ViewDataBinding.p(this.f73048Y, R.color.button_b_text_color);
            }
        } else {
            iP = 0;
        }
        if (j14 != 0) {
            this.f73047X.setBackground(drawable2);
            this.f73048Y.setTextColor(iP);
        }
        if ((j10 & 144) != 0) {
            e.a(this.f73048Y, str2);
            this.f73048Y.setVisibility(0);
        }
        if ((129 & j10) != 0 && ViewDataBinding.f30553L >= 4) {
            this.f73048Y.setContentDescription(str);
        }
        if ((132 & j10) != 0) {
            this.f73126g0.setImageDrawable(drawable);
        }
        if ((j10 & 160) != 0) {
            ImageView imageView = this.f73126g0;
            DateFormat dateFormat = G0.f69971a;
            if (imageView != null) {
                imageView.setRotationY(integer);
            }
        }
    }

    @Override // p338q8.AbstractC6027n8
    public final void o0(Drawable drawable) {
        this.f73049Z = drawable;
        synchronized (this) {
            this.f73127h0 |= 4;
        }
        notifyPropertyChanged(58);
        b0();
    }

    @Override // p338q8.AbstractC6027n8
    public final void p0(String str) {
        this.f73050a0 = str;
        synchronized (this) {
            this.f73127h0 |= 16;
        }
        notifyPropertyChanged(65);
        b0();
    }

    @Override // p338q8.AbstractC6027n8
    public final void q0(boolean z10) {
        this.f73053d0 = z10;
        synchronized (this) {
            this.f73127h0 |= 2;
        }
        notifyPropertyChanged(BR.isDarkBG);
        b0();
    }

    @Override // p338q8.AbstractC6027n8
    public final void r0(boolean z10) {
        this.f73055f0 = z10;
        synchronized (this) {
            this.f73127h0 |= 8;
        }
        notifyPropertyChanged(BR.isInUberHeader);
        b0();
    }

    @Override // p338q8.AbstractC6027n8
    public final void s0(Boolean bool) {
        this.f73051b0 = bool;
        synchronized (this) {
            this.f73127h0 |= 32;
        }
        notifyPropertyChanged(BR.rtlMirror);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73127h0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73127h0 = 128L;
        }
        b0();
    }
}
