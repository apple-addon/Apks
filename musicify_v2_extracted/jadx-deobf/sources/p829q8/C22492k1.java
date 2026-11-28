package p829q8;

import ai.C8537n;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.EnumC11147a;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.RunnableC12099P;
import com.apple.android.music.playback.C13449BR;
import java.text.DateFormat;
import kotlin.jvm.internal.C19981l;
import p427U8.ViewOnClickListenerC6669b;
import p742l2.C20117a;
import p763m7.C20587f;
import p925w5.C24315d;

/* JADX INFO: renamed from: q8.k1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22492k1 extends AbstractC22474j1 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: g0 */
    public final ViewOnClickListenerC6669b f74473g0;

    /* JADX INFO: renamed from: h0 */
    public long f74474h0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22492k1(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 2, null, null);
        super(interfaceC8877f, view, (FrameLayout) objArrM11671C[0], (ImageView) objArrM11671C[1]);
        this.f74474h0 = -1L;
        this.f74388X.setTag(null);
        this.f74389Y.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f74473g0 = new ViewOnClickListenerC6669b(this, 1);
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
        InterfaceC11571R0 interfaceC11571R0 = this.f74395e0;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo15842h(view);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (1 == i10) {
            mo28936o0((String) obj);
            return true;
        }
        if (57 == i10) {
            mo28937p0((Boolean) obj);
            return true;
        }
        if (364 == i10) {
            mo28942u0((Boolean) obj);
            return true;
        }
        if (95 == i10) {
            mo28940s0((InterfaceC11571R0) obj);
            return true;
        }
        if (58 == i10) {
            mo28938q0((Drawable) obj);
            return true;
        }
        if (211 == i10) {
            mo28941t0((Boolean) obj);
            return true;
        }
        if (61 != i10) {
            return false;
        }
        mo28939r0((EnumC11147a) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005e A[PHI: r2
      0x005e: PHI (r2v2 long) = (r2v1 long), (r2v12 long) binds: [B:18:0x003c, B:25:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        boolean z10;
        int integer;
        boolean zBooleanValue;
        int i10;
        ColorStateList colorStateListM26662b;
        synchronized (this) {
            j10 = this.f74474h0;
            this.f74474h0 = 0L;
        }
        String str = this.f74393c0;
        Boolean bool = this.f74396f0;
        Boolean bool2 = this.f74392b0;
        Drawable drawable = this.f74390Z;
        Boolean bool3 = this.f74394d0;
        EnumC11147a enumC11147a = this.f74391a0;
        long j11 = j10 & 130;
        if (j11 != 0) {
            z10 = bool == null;
            if (j11 != 0) {
                j10 |= z10 ? 2048L : 1024L;
            }
        } else {
            z10 = false;
        }
        long j12 = j10 & 132;
        if (j12 != 0) {
            boolean zM11675f0 = ViewDataBinding.m11675f0(bool2);
            if (j12 != 0) {
                j10 |= zM11675f0 ? 512L : 256L;
            }
            if (zM11675f0) {
                integer = this.f74389Y.getResources().getInteger(R.integer.rotation_icon);
            } else {
                integer = 0;
            }
        } else {
            integer = 0;
        }
        long j13 = j10 & 144;
        long j14 = j10 & 224;
        long j15 = 130 & j10;
        if (j15 != 0) {
            zBooleanValue = z10 ? true : bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if ((j10 & 160) != 0) {
            FrameLayout view = this.f74388X;
            PathInterpolator pathInterpolator = C22193T1.f72871a;
            C19981l.m26525g(view, "view");
            C20587f.b bVarM27136a = C20587f.b.a.m27136a(bool3 != null ? bool3.booleanValue() : false);
            int i11 = (int) (1 * view.getResources().getDisplayMetrics().density);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            int i12 = bVarM27136a.f66803a;
            gradientDrawable.setColor(i12);
            PorterDuff.Mode mode = bVarM27136a.f66805c;
            gradientDrawable.setTintMode(mode);
            gradientDrawable.setStroke(i11, bVarM27136a.f66804b);
            gradientDrawable.setColorFilter(new PorterDuffColorFilter(i12, mode));
            view.setBackground(gradientDrawable);
            view.setClipToOutline(true);
            view.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        }
        if (j15 != 0) {
            this.f74388X.setEnabled(zBooleanValue);
        }
        if ((j10 & 129) != r4 && ViewDataBinding.f31006L >= 4) {
            this.f74388X.setContentDescription(str);
        }
        if ((j10 & 128) != r4) {
            this.f74388X.setOnClickListener(this.f74473g0);
        }
        if (j13 != 0) {
            this.f74389Y.setImageDrawable(drawable);
        }
        if ((j10 & 132) != 0) {
            ImageView imageView = this.f74389Y;
            DateFormat dateFormat = C21972G0.f71679a;
            if (imageView != null) {
                imageView.setRotationY(integer);
            }
        }
        if (j14 != 0) {
            ImageView view2 = this.f74389Y;
            PathInterpolator pathInterpolator2 = C22193T1.f72871a;
            C19981l.m26525g(view2, "view");
            if (enumC11147a == null) {
                return;
            }
            int i13 = C22193T1.a.f72872a[enumC11147a.ordinal()];
            if (i13 == 1) {
                i10 = R.drawable.ic_navbar_platter_add;
            } else if (i13 == 2) {
                i10 = R.drawable.ic_navbar_platter_download;
            } else if (i13 == 3) {
                i10 = R.drawable.ic_navbar_platter_downloaded;
            } else if (i13 == 4) {
                i10 = R.drawable.ic_active_download;
            } else {
                if (i13 != 5) {
                    throw new C8537n();
                }
                i10 = R.drawable.download_waiting_ring;
            }
            view2.setImageResource(i10);
            if (C19981l.m26521c(bool3, Boolean.TRUE)) {
                colorStateListM26662b = C20117a.m26662b(view2.getContext(), R.color.button_b_text_color_light);
            } else {
                colorStateListM26662b = C19981l.m26521c(bool3, Boolean.FALSE) ? C20117a.m26662b(view2.getContext(), R.color.button_b_text_color_dark) : C20117a.m26662b(view2.getContext(), R.color.button_b_text_color);
            }
            view2.setImageTintList(colorStateListM26662b);
            if (enumC11147a == EnumC11147a.DOWNLOADING) {
                view2.post(new RunnableC12099P(view2, 2));
                return;
            }
            Drawable drawable2 = view2.getDrawable();
            if (drawable2 instanceof AnimatedVectorDrawable) {
                AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable2;
                if (animatedVectorDrawable.isRunning()) {
                    animatedVectorDrawable.stop();
                    return;
                }
                return;
            }
            if (drawable2 instanceof C24315d) {
                C24315d c24315d = (C24315d) drawable2;
                if (c24315d.isRunning()) {
                    c24315d.stop();
                }
            }
        }
    }

    @Override // p829q8.AbstractC22474j1
    /* JADX INFO: renamed from: o0 */
    public final void mo28936o0(String str) {
        this.f74393c0 = str;
        synchronized (this) {
            this.f74474h0 |= 1;
        }
        notifyPropertyChanged(1);
        m11684b0();
    }

    @Override // p829q8.AbstractC22474j1
    /* JADX INFO: renamed from: p0 */
    public final void mo28937p0(Boolean bool) {
        this.f74396f0 = bool;
        synchronized (this) {
            this.f74474h0 |= 2;
        }
        notifyPropertyChanged(57);
        m11684b0();
    }

    @Override // p829q8.AbstractC22474j1
    /* JADX INFO: renamed from: q0 */
    public final void mo28938q0(Drawable drawable) {
        this.f74390Z = drawable;
        synchronized (this) {
            this.f74474h0 |= 16;
        }
        notifyPropertyChanged(58);
        m11684b0();
    }

    @Override // p829q8.AbstractC22474j1
    /* JADX INFO: renamed from: r0 */
    public final void mo28939r0(EnumC11147a enumC11147a) {
        this.f74391a0 = enumC11147a;
        synchronized (this) {
            this.f74474h0 |= 64;
        }
        notifyPropertyChanged(61);
        m11684b0();
    }

    @Override // p829q8.AbstractC22474j1
    /* JADX INFO: renamed from: s0 */
    public final void mo28940s0(InterfaceC11571R0 interfaceC11571R0) {
        this.f74395e0 = interfaceC11571R0;
        synchronized (this) {
            this.f74474h0 |= 8;
        }
        notifyPropertyChanged(95);
        m11684b0();
    }

    @Override // p829q8.AbstractC22474j1
    /* JADX INFO: renamed from: t0 */
    public final void mo28941t0(Boolean bool) {
        this.f74394d0 = bool;
        synchronized (this) {
            this.f74474h0 |= 32;
        }
        notifyPropertyChanged(C13449BR.isDarkArtwork);
        m11684b0();
    }

    @Override // p829q8.AbstractC22474j1
    /* JADX INFO: renamed from: u0 */
    public final void mo28942u0(Boolean bool) {
        this.f74392b0 = bool;
        synchronized (this) {
            this.f74474h0 |= 4;
        }
        notifyPropertyChanged(C13449BR.rtlMirror);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74474h0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74474h0 = 128L;
        }
        m11684b0();
    }
}
