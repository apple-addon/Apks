package p338q8;

import I2.e;
import I2.f;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import java.text.DateFormat;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class U0 extends T0 {

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final SparseIntArray f71215r0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public long f71216q0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71215r0 = sparseIntArray;
        sparseIntArray.put(R.id.bubble_tip_content, 5);
        sparseIntArray.put(R.id.top_guide, 6);
        sparseIntArray.put(R.id.bottom_guide, 7);
        sparseIntArray.put(R.id.start_guide, 8);
        sparseIntArray.put(R.id.end_guide, 9);
        sparseIntArray.put(R.id.bubble_tip_close, 10);
    }

    @Override // p338q8.T0
    public final void A0(boolean z10) {
        this.f71154h0 = z10;
        synchronized (this) {
            this.f71216q0 |= 1024;
        }
        notifyPropertyChanged(BR.useWidePointer);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (187 == i10) {
            p0(((Float) obj).floatValue());
            return true;
        }
        if (426 == i10) {
            x0(((Integer) obj).intValue());
            return true;
        }
        if (246 == i10) {
            t0(((Boolean) obj).booleanValue());
            return true;
        }
        if (189 == i10) {
            r0((Integer) obj);
            return true;
        }
        if (182 == i10) {
            o0(((Float) obj).floatValue());
            return true;
        }
        if (333 == i10) {
            u0(((Float) obj).floatValue());
            return true;
        }
        if (443 == i10) {
            y0(((Integer) obj).intValue());
            return true;
        }
        if (193 == i10) {
            s0(((Float) obj).floatValue());
            return true;
        }
        if (424 == i10) {
            w0((String) obj);
            return true;
        }
        if (334 == i10) {
            v0(((Float) obj).floatValue());
            return true;
        }
        if (458 == i10) {
            A0(((Boolean) obj).booleanValue());
            return true;
        }
        if (441 == i10) {
            setTitle((String) obj);
            return true;
        }
        if (188 != i10) {
            return false;
        }
        q0((Drawable) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00ca A[PHI: r2
      0x00ca: PHI (r2v2 long) = (r2v1 long), (r2v14 long) binds: [B:17:0x0055, B:25:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        boolean z10;
        long j11;
        float f10;
        float f11;
        boolean z11;
        PorterDuff.Mode mode;
        boolean z12;
        String str;
        int i10;
        float dimension;
        float dimension2;
        synchronized (this) {
            j10 = this.f71216q0;
            this.f71216q0 = 0L;
        }
        float f12 = this.f71156j0;
        int i11 = this.f71160n0;
        boolean z13 = this.f71153g0;
        Integer num = this.f71158l0;
        float f13 = this.f71150d0;
        float f14 = this.f71152f0;
        int i12 = this.f71159m0;
        float f15 = this.f71155i0;
        String str2 = this.f71162p0;
        float f16 = this.f71151e0;
        boolean z14 = this.f71154h0;
        String str3 = this.f71161o0;
        Drawable drawable = this.f71157k0;
        long j12 = j10 & 8450;
        int iIntValue = 0;
        if (j12 != 0) {
            z10 = i11 != 0;
            if (j12 != 0) {
                j10 = z10 ? j10 | 524288 : j10 | 262144;
            }
        } else {
            z10 = false;
        }
        if ((j10 & 9764) == 0) {
            j11 = j10;
            f10 = 0.0f;
            f11 = 0.0f;
        } else {
            if ((j10 & 8196) != 0) {
                j10 |= z13 ? 33587200L : 16793600L;
            }
            if ((j10 & 8196) != 0) {
                j11 = j10;
                if (z13) {
                    float dimension3 = this.f71146Z.getResources().getDimension(R.dimen.tooltip_arrow_height);
                    Resources resources = this.f71146Z.getResources();
                    i10 = R.dimen.tooltip_shadow_elevation;
                    dimension = resources.getDimension(R.dimen.tooltip_shadow_elevation) + dimension3;
                } else {
                    i10 = R.dimen.tooltip_shadow_elevation;
                    dimension = this.f71146Z.getResources().getDimension(R.dimen.tooltip_shadow_elevation);
                }
                float f17 = dimension;
                Resources resources2 = this.f71146Z.getResources();
                if (z13) {
                    dimension2 = resources2.getDimension(i10);
                } else {
                    dimension2 = this.f71146Z.getResources().getDimension(R.dimen.tooltip_shadow_elevation) + resources2.getDimension(R.dimen.tooltip_arrow_height);
                }
                f11 = dimension2;
                f10 = f17;
            } else {
                j11 = j10;
                f10 = 0.0f;
                f11 = 0.0f;
            }
        }
        long j13 = j11 & 8200;
        if (j13 != 0) {
            z11 = num == null;
            boolean z15 = num != null;
            if (j13 != 0) {
                j11 |= z11 ? 2097152L : 1048576L;
            }
            if ((j11 & 8200) != 0) {
                j11 |= z15 ? 131072L : 65536L;
            }
            mode = z15 ? PorterDuff.Mode.SRC_IN : PorterDuff.Mode.SRC_ATOP;
        } else {
            z11 = false;
            mode = null;
        }
        long j14 = j11 & 10304;
        if (j14 != 0) {
            z12 = i12 != 0;
            if (j14 != 0) {
                j11 = z12 ? j11 | 8388608 : j11 | 4194304;
            }
        } else {
            z12 = false;
        }
        long j15 = j11 & 8320;
        long j16 = j11 & 12288;
        String string = (j11 & 524288) != 0 ? this.f30564d.getContext().getString(i11) : null;
        long j17 = j11 & 8200;
        if (j17 != 0 && !z11) {
            iIntValue = num.intValue();
        }
        String string2 = (j11 & 8388608) != 0 ? this.f30564d.getContext().getString(i12) : null;
        long j18 = j11 & 8450;
        if (j18 == 0) {
            str2 = null;
        } else if (z10) {
            str2 = string;
        }
        long j19 = j11 & 10304;
        if (j19 != 0) {
            if (z12) {
                str3 = string2;
            }
            str = str3;
        } else {
            str = null;
        }
        if ((j11 & 9764) != 0) {
            Q0.b(this.f71144X, f16, f14, z13, z14);
        }
        if ((j11 & 8208) != 0) {
            f.e(this.f71146Z, f13);
            f.d(this.f71146Z, f13);
        }
        if ((j11 & 8196) != 0) {
            f.f(this.f71146Z, f10);
            f.c(this.f71146Z, f11);
        }
        if (j18 != 0) {
            e.a(this.f71147a0, str2);
        }
        if (j15 != 0) {
            ImageView imageView = this.f71148b0;
            DateFormat dateFormat = G0.f69971a;
            if (f15 > 0.0f) {
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                layoutParams.width = (int) f15;
                Unit unit = Unit.f62964a;
                imageView.setLayoutParams(layoutParams);
            }
        }
        if ((j11 & 8193) != 0) {
            G0.v(this.f71148b0, f12);
        }
        if (j16 != 0) {
            this.f71148b0.setImageDrawable(drawable);
        }
        if (j17 != 0) {
            if (ViewDataBinding.f30553L >= 21) {
                this.f71148b0.setImageTintList(ColorStateList.valueOf(iIntValue));
            }
            this.f71148b0.setImageTintMode(mode);
        }
        if (j19 != 0) {
            e.a(this.f71149c0, str);
        }
    }

    @Override // p338q8.T0
    public final void o0(float f10) {
        this.f71150d0 = f10;
        synchronized (this) {
            this.f71216q0 |= 16;
        }
        notifyPropertyChanged(BR.horizontalPadding);
        b0();
    }

    @Override // p338q8.T0
    public final void p0(float f10) {
        this.f71156j0 = f10;
        synchronized (this) {
            this.f71216q0 |= 1;
        }
        notifyPropertyChanged(BR.imageHeight);
        b0();
    }

    @Override // p338q8.T0
    public final void q0(Drawable drawable) {
        this.f71157k0 = drawable;
        synchronized (this) {
            this.f71216q0 |= 4096;
        }
        notifyPropertyChanged(188);
        b0();
    }

    @Override // p338q8.T0
    public final void r0(Integer num) {
        this.f71158l0 = num;
        synchronized (this) {
            this.f71216q0 |= 8;
        }
        notifyPropertyChanged(189);
        b0();
    }

    @Override // p338q8.T0
    public final void s0(float f10) {
        this.f71155i0 = f10;
        synchronized (this) {
            this.f71216q0 |= 128;
        }
        notifyPropertyChanged(BR.imageWidth);
        b0();
    }

    @Override // p338q8.T0
    public final void setTitle(String str) {
        this.f71161o0 = str;
        synchronized (this) {
            this.f71216q0 |= 2048;
        }
        notifyPropertyChanged(BR.title);
        b0();
    }

    @Override // p338q8.T0
    public final void t0(boolean z10) {
        this.f71153g0 = z10;
        synchronized (this) {
            this.f71216q0 |= 4;
        }
        notifyPropertyChanged(BR.isPointerOnTop);
        b0();
    }

    @Override // p338q8.T0
    public final void u0(float f10) {
        this.f71152f0 = f10;
        synchronized (this) {
            this.f71216q0 |= 32;
        }
        notifyPropertyChanged(BR.pointerCenterX);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71216q0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p338q8.T0
    public final void v0(float f10) {
        this.f71151e0 = f10;
        synchronized (this) {
            this.f71216q0 |= 512;
        }
        notifyPropertyChanged(BR.pointerHeight);
        b0();
    }

    @Override // p338q8.T0
    public final void w0(String str) {
        this.f71162p0 = str;
        synchronized (this) {
            this.f71216q0 |= 256;
        }
        notifyPropertyChanged(BR.subtitle);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71216q0 = 8192L;
        }
        b0();
    }

    @Override // p338q8.T0
    public final void x0(int i10) {
        this.f71160n0 = i10;
        synchronized (this) {
            this.f71216q0 |= 2;
        }
        notifyPropertyChanged(BR.subtitleResId);
        b0();
    }

    @Override // p338q8.T0
    public final void y0(int i10) {
        this.f71159m0 = i10;
        synchronized (this) {
            this.f71216q0 |= 64;
        }
        notifyPropertyChanged(BR.titleResId);
        b0();
    }
}
