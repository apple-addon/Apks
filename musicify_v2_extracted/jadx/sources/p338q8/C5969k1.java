package p338q8;

import U8.b;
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
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.P;
import com.apple.android.music.playback.BR;
import java.text.DateFormat;
import kotlin.jvm.internal.l;
import p020ai.n;
import p235l2.a;
import p451w5.d;

/* JADX INFO: renamed from: q8.k1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5969k1 extends AbstractC5952j1 implements b.a {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final b f72765g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f72766h0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C5969k1(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 2, null, null);
        super(fVar, view, (FrameLayout) objArrC[0], (ImageView) objArrC[1]);
        this.f72766h0 = -1L;
        this.f72680X.setTag(null);
        this.f72681Y.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72765g0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f72687e0;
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
        if (57 == i10) {
            p0((Boolean) obj);
            return true;
        }
        if (364 == i10) {
            u0((Boolean) obj);
            return true;
        }
        if (95 == i10) {
            s0((R0) obj);
            return true;
        }
        if (58 == i10) {
            q0((Drawable) obj);
            return true;
        }
        if (211 == i10) {
            t0((Boolean) obj);
            return true;
        }
        if (61 != i10) {
            return false;
        }
        r0((EnumC3347a) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005e A[PHI: r2
      0x005e: PHI (r2v2 long) = (r2v1 long), (r2v12 long) binds: [B:18:0x003c, B:25:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        boolean z10;
        int integer;
        boolean zBooleanValue;
        int i10;
        ColorStateList colorStateListB;
        synchronized (this) {
            j10 = this.f72766h0;
            this.f72766h0 = 0L;
        }
        String str = this.f72685c0;
        Boolean bool = this.f72688f0;
        Boolean bool2 = this.f72684b0;
        Drawable drawable = this.f72682Z;
        Boolean bool3 = this.f72686d0;
        EnumC3347a enumC3347a = this.f72683a0;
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
            boolean zF0 = ViewDataBinding.f0(bool2);
            if (j12 != 0) {
                j10 |= zF0 ? 512L : 256L;
            }
            if (zF0) {
                integer = this.f72681Y.getResources().getInteger(R.integer.rotation_icon);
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
            FrameLayout view = this.f72680X;
            PathInterpolator pathInterpolator = T1.f71163a;
            l.g(view, "view");
            m7.f.b bVarA = m7.f.b.a.a(bool3 != null ? bool3.booleanValue() : false);
            int i11 = (int) (1 * view.getResources().getDisplayMetrics().density);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            int i12 = bVarA.f65151a;
            gradientDrawable.setColor(i12);
            PorterDuff.Mode mode = bVarA.f65153c;
            gradientDrawable.setTintMode(mode);
            gradientDrawable.setStroke(i11, bVarA.f65152b);
            gradientDrawable.setColorFilter(new PorterDuffColorFilter(i12, mode));
            view.setBackground(gradientDrawable);
            view.setClipToOutline(true);
            view.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        }
        if (j15 != 0) {
            this.f72680X.setEnabled(zBooleanValue);
        }
        if ((j10 & 129) != r4 && ViewDataBinding.f30553L >= 4) {
            this.f72680X.setContentDescription(str);
        }
        if ((j10 & 128) != r4) {
            this.f72680X.setOnClickListener(this.f72765g0);
        }
        if (j13 != 0) {
            this.f72681Y.setImageDrawable(drawable);
        }
        if ((j10 & 132) != 0) {
            ImageView imageView = this.f72681Y;
            DateFormat dateFormat = G0.f69971a;
            if (imageView != null) {
                imageView.setRotationY(integer);
            }
        }
        if (j14 != 0) {
            ImageView view2 = this.f72681Y;
            PathInterpolator pathInterpolator2 = T1.f71163a;
            l.g(view2, "view");
            if (enumC3347a == null) {
                return;
            }
            int i13 = T1.a.f71164a[enumC3347a.ordinal()];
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
                    throw new n();
                }
                i10 = R.drawable.download_waiting_ring;
            }
            view2.setImageResource(i10);
            if (l.c(bool3, Boolean.TRUE)) {
                colorStateListB = a.b(view2.getContext(), R.color.button_b_text_color_light);
            } else {
                colorStateListB = l.c(bool3, Boolean.FALSE) ? a.b(view2.getContext(), R.color.button_b_text_color_dark) : a.b(view2.getContext(), R.color.button_b_text_color);
            }
            view2.setImageTintList(colorStateListB);
            if (enumC3347a == EnumC3347a.DOWNLOADING) {
                view2.post(new P(view2, 2));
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
            if (drawable2 instanceof d) {
                d dVar = (d) drawable2;
                if (dVar.isRunning()) {
                    dVar.stop();
                }
            }
        }
    }

    @Override // p338q8.AbstractC5952j1
    public final void o0(String str) {
        this.f72685c0 = str;
        synchronized (this) {
            this.f72766h0 |= 1;
        }
        notifyPropertyChanged(1);
        b0();
    }

    @Override // p338q8.AbstractC5952j1
    public final void p0(Boolean bool) {
        this.f72688f0 = bool;
        synchronized (this) {
            this.f72766h0 |= 2;
        }
        notifyPropertyChanged(57);
        b0();
    }

    @Override // p338q8.AbstractC5952j1
    public final void q0(Drawable drawable) {
        this.f72682Z = drawable;
        synchronized (this) {
            this.f72766h0 |= 16;
        }
        notifyPropertyChanged(58);
        b0();
    }

    @Override // p338q8.AbstractC5952j1
    public final void r0(EnumC3347a enumC3347a) {
        this.f72683a0 = enumC3347a;
        synchronized (this) {
            this.f72766h0 |= 64;
        }
        notifyPropertyChanged(61);
        b0();
    }

    @Override // p338q8.AbstractC5952j1
    public final void s0(R0 r10) {
        this.f72687e0 = r10;
        synchronized (this) {
            this.f72766h0 |= 8;
        }
        notifyPropertyChanged(95);
        b0();
    }

    @Override // p338q8.AbstractC5952j1
    public final void t0(Boolean bool) {
        this.f72686d0 = bool;
        synchronized (this) {
            this.f72766h0 |= 32;
        }
        notifyPropertyChanged(BR.isDarkArtwork);
        b0();
    }

    @Override // p338q8.AbstractC5952j1
    public final void u0(Boolean bool) {
        this.f72684b0 = bool;
        synchronized (this) {
            this.f72766h0 |= 4;
        }
        notifyPropertyChanged(BR.rtlMirror);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72766h0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72766h0 = 128L;
        }
        b0();
    }
}
