package p829q8;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import java.text.DateFormat;
import p041Bj.C0433a;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.o8 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22568o8 extends AbstractC22551n8 {

    /* JADX INFO: renamed from: g0 */
    public final ImageView f74834g0;

    /* JADX INFO: renamed from: h0 */
    public long f74835h0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22568o8(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, null);
        super(interfaceC8877f, view, (LinearLayout) objArrM11671C[0], (CustomTextView) objArrM11671C[2]);
        this.f74835h0 = -1L;
        this.f74755X.setTag(null);
        this.f74756Y.setTag(null);
        ImageView imageView = (ImageView) objArrM11671C[1];
        this.f74834g0 = imageView;
        imageView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (1 == i10) {
            this.f74760c0 = (String) obj;
            synchronized (this) {
                this.f74835h0 |= 1;
            }
            notifyPropertyChanged(1);
            m11684b0();
            return true;
        }
        if (212 == i10) {
            mo28994q0(((Boolean) obj).booleanValue());
            return true;
        }
        if (58 == i10) {
            mo28992o0((Drawable) obj);
            return true;
        }
        if (231 == i10) {
            mo28995r0(((Boolean) obj).booleanValue());
            return true;
        }
        if (65 == i10) {
            mo28993p0((String) obj);
            return true;
        }
        if (364 == i10) {
            mo28996s0((Boolean) obj);
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f74762e0 = (InterfaceC11571R0) obj;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006d A[PHI: r2
      0x006d: PHI (r2v3 long) = (r2v2 long), (r2v11 long) binds: [B:18:0x0049, B:25:0x005d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int integer;
        int iM11677p;
        Drawable drawableM810f;
        CustomTextView customTextView;
        int i10;
        synchronized (this) {
            j10 = this.f74835h0;
            this.f74835h0 = 0L;
        }
        String str = this.f74760c0;
        boolean z10 = this.f74761d0;
        Drawable drawable = this.f74757Z;
        boolean z11 = this.f74763f0;
        String str2 = this.f74758a0;
        Boolean bool = this.f74759b0;
        long j11 = j10 & 138;
        if (j11 != 0 && j11 != 0) {
            j10 = z11 ? j10 | 532480 : j10 | 266240;
        }
        long j12 = j10 & 144;
        if (j12 != 0) {
            C21972G0.m28620k(this.f74755X, str2);
            if (j12 != 0) {
                j10 |= 16384;
            }
        }
        long j13 = j10 & 160;
        if (j13 != 0) {
            boolean zM11675f0 = ViewDataBinding.m11675f0(bool);
            if (j13 != 0) {
                j10 |= zM11675f0 ? 131072L : 65536L;
            }
            if (zM11675f0) {
                integer = this.f74834g0.getResources().getInteger(R.integer.rotation_icon);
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
                drawableM810f = C0433a.m810f(this.f74755X.getContext(), z10 ? R.drawable.button_b_background_uber_header_light : R.drawable.button_b_background_uber_header_dark);
            } else {
                drawableM810f = null;
            }
            if ((j10 & 524288) != 0) {
                if (z10) {
                    customTextView = this.f74756Y;
                    i10 = R.color.button_b_text_color_dark;
                } else {
                    customTextView = this.f74756Y;
                    i10 = R.color.button_b_text_color_light;
                }
                iM11677p = ViewDataBinding.m11677p(customTextView, i10);
            } else {
                iM11677p = 0;
            }
        } else {
            iM11677p = 0;
            drawableM810f = null;
        }
        long j14 = 138 & j10;
        if (j14 != 0) {
            if (!z11) {
                drawableM810f = C0433a.m810f(this.f74755X.getContext(), R.drawable.button_b_background);
            }
            drawable2 = drawableM810f;
            if (!z11) {
                iM11677p = ViewDataBinding.m11677p(this.f74756Y, R.color.button_b_text_color);
            }
        } else {
            iM11677p = 0;
        }
        if (j14 != 0) {
            this.f74755X.setBackground(drawable2);
            this.f74756Y.setTextColor(iM11677p);
        }
        if ((j10 & 144) != 0) {
            C2177e.m3548a(this.f74756Y, str2);
            this.f74756Y.setVisibility(0);
        }
        if ((129 & j10) != 0 && ViewDataBinding.f31006L >= 4) {
            this.f74756Y.setContentDescription(str);
        }
        if ((132 & j10) != 0) {
            this.f74834g0.setImageDrawable(drawable);
        }
        if ((j10 & 160) != 0) {
            ImageView imageView = this.f74834g0;
            DateFormat dateFormat = C21972G0.f71679a;
            if (imageView != null) {
                imageView.setRotationY(integer);
            }
        }
    }

    @Override // p829q8.AbstractC22551n8
    /* JADX INFO: renamed from: o0 */
    public final void mo28992o0(Drawable drawable) {
        this.f74757Z = drawable;
        synchronized (this) {
            this.f74835h0 |= 4;
        }
        notifyPropertyChanged(58);
        m11684b0();
    }

    @Override // p829q8.AbstractC22551n8
    /* JADX INFO: renamed from: p0 */
    public final void mo28993p0(String str) {
        this.f74758a0 = str;
        synchronized (this) {
            this.f74835h0 |= 16;
        }
        notifyPropertyChanged(65);
        m11684b0();
    }

    @Override // p829q8.AbstractC22551n8
    /* JADX INFO: renamed from: q0 */
    public final void mo28994q0(boolean z10) {
        this.f74761d0 = z10;
        synchronized (this) {
            this.f74835h0 |= 2;
        }
        notifyPropertyChanged(C13449BR.isDarkBG);
        m11684b0();
    }

    @Override // p829q8.AbstractC22551n8
    /* JADX INFO: renamed from: r0 */
    public final void mo28995r0(boolean z10) {
        this.f74763f0 = z10;
        synchronized (this) {
            this.f74835h0 |= 8;
        }
        notifyPropertyChanged(C13449BR.isInUberHeader);
        m11684b0();
    }

    @Override // p829q8.AbstractC22551n8
    /* JADX INFO: renamed from: s0 */
    public final void mo28996s0(Boolean bool) {
        this.f74759b0 = bool;
        synchronized (this) {
            this.f74835h0 |= 32;
        }
        notifyPropertyChanged(C13449BR.rtlMirror);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74835h0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74835h0 = 128L;
        }
        m11684b0();
    }
}
