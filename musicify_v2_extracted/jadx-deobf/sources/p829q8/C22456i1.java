package p829q8;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.KnockoutButton;
import com.apple.android.music.playback.C13449BR;
import java.text.DateFormat;
import p041Bj.C0433a;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.i1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22456i1 extends AbstractC22438h1 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: f0 */
    public final ImageView f74285f0;

    /* JADX INFO: renamed from: g0 */
    public final ViewOnClickListenerC6669b f74286g0;

    /* JADX INFO: renamed from: h0 */
    public long f74287h0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22456i1(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, null);
        super(interfaceC8877f, view, (KnockoutButton) objArrM11671C[0], (CustomTextView) objArrM11671C[2]);
        this.f74287h0 = -1L;
        this.f74206X.setTag(null);
        this.f74207Y.setTag(null);
        ImageView imageView = (ImageView) objArrM11671C[1];
        this.f74285f0 = imageView;
        imageView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f74286g0 = new ViewOnClickListenerC6669b(this, 1);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f74213e0;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo15842h(view);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (1 == i10) {
            mo28920o0((String) obj);
            return true;
        }
        if (58 == i10) {
            mo28921p0((Drawable) obj);
            return true;
        }
        if (231 == i10) {
            ((Boolean) obj).getClass();
            return true;
        }
        if (65 == i10) {
            mo28922q0((String) obj);
            return true;
        }
        if (364 == i10) {
            mo28925t0((Boolean) obj);
            return true;
        }
        if (95 == i10) {
            mo28923r0((InterfaceC11571R0) obj);
            return true;
        }
        if (211 != i10) {
            return false;
        }
        mo28924s0((Boolean) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0050 A[PHI: r2
      0x0050: PHI (r2v2 long) = (r2v1 long), (r2v11 long) binds: [B:12:0x002d, B:19:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int integer;
        boolean z10;
        Drawable drawableM810f;
        Context context;
        int i10;
        synchronized (this) {
            j10 = this.f74287h0;
            this.f74287h0 = 0L;
        }
        String str = this.f74211c0;
        Drawable drawable = this.f74208Z;
        String str2 = this.f74209a0;
        Boolean bool = this.f74210b0;
        Boolean bool2 = this.f74212d0;
        long j11 = j10 & 136;
        if (j11 != 0) {
            C21972G0.m28620k(this.f74206X, str2);
            if (j11 != 0) {
                j10 |= 4096;
            }
        }
        long j12 = j10 & 144;
        if (j12 != 0) {
            boolean zM11675f0 = ViewDataBinding.m11675f0(bool);
            if (j12 != 0) {
                j10 |= zM11675f0 ? 32768L : 16384L;
            }
            if (zM11675f0) {
                integer = this.f74285f0.getResources().getInteger(R.integer.rotation_icon);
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
        Drawable drawableM810f2 = null;
        if (j14 != 0) {
            boolean zM11675f1 = ViewDataBinding.m11675f0(bool2);
            if (j14 != 0) {
                j10 |= zM11675f1 ? 512L : 256L;
            }
            if (zM11675f1) {
                context = this.f74206X.getContext();
                i10 = R.drawable.button_b_background_uber_header_light;
            } else {
                context = this.f74206X.getContext();
                i10 = R.drawable.button_b_background_uber_header_dark;
            }
            drawableM810f = C0433a.m810f(context, i10);
        } else {
            drawableM810f = null;
        }
        long j15 = j10 & 192;
        if (j15 != 0) {
            drawableM810f2 = z10 ? drawableM810f : C0433a.m810f(this.f74206X.getContext(), R.drawable.button_b_background);
        }
        Drawable drawable2 = drawableM810f2;
        if (j15 != 0) {
            this.f74206X.setBackground(drawable2);
        }
        if ((129 & j10) != r4 && ViewDataBinding.f31006L >= 4) {
            this.f74206X.setContentDescription(str);
        }
        if ((128 & j10) != r4) {
            this.f74206X.setOnClickListener(this.f74286g0);
        }
        if ((j10 & 136) != r4) {
            C2177e.m3548a(this.f74207Y, str2);
            this.f74207Y.setVisibility(0);
        }
        if ((130 & j10) != r4) {
            this.f74285f0.setImageDrawable(drawable);
        }
        if ((j10 & 144) != 0) {
            ImageView imageView = this.f74285f0;
            DateFormat dateFormat = C21972G0.f71679a;
            if (imageView != null) {
                imageView.setRotationY(integer);
            }
        }
    }

    @Override // p829q8.AbstractC22438h1
    /* JADX INFO: renamed from: o0 */
    public final void mo28920o0(String str) {
        this.f74211c0 = str;
        synchronized (this) {
            this.f74287h0 |= 1;
        }
        notifyPropertyChanged(1);
        m11684b0();
    }

    @Override // p829q8.AbstractC22438h1
    /* JADX INFO: renamed from: p0 */
    public final void mo28921p0(Drawable drawable) {
        this.f74208Z = drawable;
        synchronized (this) {
            this.f74287h0 |= 2;
        }
        notifyPropertyChanged(58);
        m11684b0();
    }

    @Override // p829q8.AbstractC22438h1
    /* JADX INFO: renamed from: q0 */
    public final void mo28922q0(String str) {
        this.f74209a0 = str;
        synchronized (this) {
            this.f74287h0 |= 8;
        }
        notifyPropertyChanged(65);
        m11684b0();
    }

    @Override // p829q8.AbstractC22438h1
    /* JADX INFO: renamed from: r0 */
    public final void mo28923r0(InterfaceC11571R0 interfaceC11571R0) {
        this.f74213e0 = interfaceC11571R0;
        synchronized (this) {
            this.f74287h0 |= 32;
        }
        notifyPropertyChanged(95);
        m11684b0();
    }

    @Override // p829q8.AbstractC22438h1
    /* JADX INFO: renamed from: s0 */
    public final void mo28924s0(Boolean bool) {
        this.f74212d0 = bool;
        synchronized (this) {
            this.f74287h0 |= 64;
        }
        notifyPropertyChanged(C13449BR.isDarkArtwork);
        m11684b0();
    }

    @Override // p829q8.AbstractC22438h1
    /* JADX INFO: renamed from: t0 */
    public final void mo28925t0(Boolean bool) {
        this.f74210b0 = bool;
        synchronized (this) {
            this.f74287h0 |= 16;
        }
        notifyPropertyChanged(C13449BR.rtlMirror);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74287h0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74287h0 = 128L;
        }
        m11684b0();
    }
}
