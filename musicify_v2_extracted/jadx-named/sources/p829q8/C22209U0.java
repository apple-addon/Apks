package p829q8;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import java.text.DateFormat;
import kotlin.Unit;
import p173I2.C2177e;
import p173I2.C2178f;

/* JADX INFO: renamed from: q8.U0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22209U0 extends AbstractC22192T0 {

    /* JADX INFO: renamed from: r0 */
    public static final SparseIntArray f72923r0;

    /* JADX INFO: renamed from: q0 */
    public long f72924q0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72923r0 = sparseIntArray;
        sparseIntArray.put(R.id.bubble_tip_content, 5);
        sparseIntArray.put(R.id.top_guide, 6);
        sparseIntArray.put(R.id.bottom_guide, 7);
        sparseIntArray.put(R.id.start_guide, 8);
        sparseIntArray.put(R.id.end_guide, 9);
        sparseIntArray.put(R.id.bubble_tip_close, 10);
    }

    @Override // p829q8.AbstractC22192T0
    /* JADX INFO: renamed from: A0 */
    public final void mo28751A0(boolean z10) {
        this.f72862h0 = z10;
        synchronized (this) {
            this.f72924q0 |= 1024;
        }
        notifyPropertyChanged(C13449BR.useWidePointer);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (187 == i10) {
            mo28753p0(((Float) obj).floatValue());
            return true;
        }
        if (426 == i10) {
            mo28761x0(((Integer) obj).intValue());
            return true;
        }
        if (246 == i10) {
            mo28757t0(((Boolean) obj).booleanValue());
            return true;
        }
        if (189 == i10) {
            mo28755r0((Integer) obj);
            return true;
        }
        if (182 == i10) {
            mo28752o0(((Float) obj).floatValue());
            return true;
        }
        if (333 == i10) {
            mo28758u0(((Float) obj).floatValue());
            return true;
        }
        if (443 == i10) {
            mo28762y0(((Integer) obj).intValue());
            return true;
        }
        if (193 == i10) {
            mo28756s0(((Float) obj).floatValue());
            return true;
        }
        if (424 == i10) {
            mo28760w0((String) obj);
            return true;
        }
        if (334 == i10) {
            mo28759v0(((Float) obj).floatValue());
            return true;
        }
        if (458 == i10) {
            mo28751A0(((Boolean) obj).booleanValue());
            return true;
        }
        if (441 == i10) {
            setTitle((String) obj);
            return true;
        }
        if (188 != i10) {
            return false;
        }
        mo28754q0((Drawable) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00ca A[PHI: r2
      0x00ca: PHI (r2v2 long) = (r2v1 long), (r2v14 long) binds: [B:17:0x0055, B:25:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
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
            j10 = this.f72924q0;
            this.f72924q0 = 0L;
        }
        float f12 = this.f72864j0;
        int i11 = this.f72868n0;
        boolean z13 = this.f72861g0;
        Integer num = this.f72866l0;
        float f13 = this.f72858d0;
        float f14 = this.f72860f0;
        int i12 = this.f72867m0;
        float f15 = this.f72863i0;
        String str2 = this.f72870p0;
        float f16 = this.f72859e0;
        boolean z14 = this.f72862h0;
        String str3 = this.f72869o0;
        Drawable drawable = this.f72865k0;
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
                    float dimension3 = this.f72854Z.getResources().getDimension(R.dimen.tooltip_arrow_height);
                    Resources resources = this.f72854Z.getResources();
                    i10 = R.dimen.tooltip_shadow_elevation;
                    dimension = resources.getDimension(R.dimen.tooltip_shadow_elevation) + dimension3;
                } else {
                    i10 = R.dimen.tooltip_shadow_elevation;
                    dimension = this.f72854Z.getResources().getDimension(R.dimen.tooltip_shadow_elevation);
                }
                float f17 = dimension;
                Resources resources2 = this.f72854Z.getResources();
                if (z13) {
                    dimension2 = resources2.getDimension(i10);
                } else {
                    dimension2 = this.f72854Z.getResources().getDimension(R.dimen.tooltip_shadow_elevation) + resources2.getDimension(R.dimen.tooltip_arrow_height);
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
        String string = (j11 & 524288) != 0 ? this.f31017d.getContext().getString(i11) : null;
        long j17 = j11 & 8200;
        if (j17 != 0 && !z11) {
            iIntValue = num.intValue();
        }
        String string2 = (j11 & 8388608) != 0 ? this.f31017d.getContext().getString(i12) : null;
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
            C22142Q0.m28709b(this.f72852X, f16, f14, z13, z14);
        }
        if ((j11 & 8208) != 0) {
            C2178f.m3553e(this.f72854Z, f13);
            C2178f.m3552d(this.f72854Z, f13);
        }
        if ((j11 & 8196) != 0) {
            C2178f.m3554f(this.f72854Z, f10);
            C2178f.m3551c(this.f72854Z, f11);
        }
        if (j18 != 0) {
            C2177e.m3548a(this.f72855a0, str2);
        }
        if (j15 != 0) {
            ImageView imageView = this.f72856b0;
            DateFormat dateFormat = C21972G0.f71679a;
            if (f15 > 0.0f) {
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                layoutParams.width = (int) f15;
                Unit unit = Unit.f64582a;
                imageView.setLayoutParams(layoutParams);
            }
        }
        if ((j11 & 8193) != 0) {
            C21972G0.m28631v(this.f72856b0, f12);
        }
        if (j16 != 0) {
            this.f72856b0.setImageDrawable(drawable);
        }
        if (j17 != 0) {
            if (ViewDataBinding.f31006L >= 21) {
                this.f72856b0.setImageTintList(ColorStateList.valueOf(iIntValue));
            }
            this.f72856b0.setImageTintMode(mode);
        }
        if (j19 != 0) {
            C2177e.m3548a(this.f72857c0, str);
        }
    }

    @Override // p829q8.AbstractC22192T0
    /* JADX INFO: renamed from: o0 */
    public final void mo28752o0(float f10) {
        this.f72858d0 = f10;
        synchronized (this) {
            this.f72924q0 |= 16;
        }
        notifyPropertyChanged(C13449BR.horizontalPadding);
        m11684b0();
    }

    @Override // p829q8.AbstractC22192T0
    /* JADX INFO: renamed from: p0 */
    public final void mo28753p0(float f10) {
        this.f72864j0 = f10;
        synchronized (this) {
            this.f72924q0 |= 1;
        }
        notifyPropertyChanged(C13449BR.imageHeight);
        m11684b0();
    }

    @Override // p829q8.AbstractC22192T0
    /* JADX INFO: renamed from: q0 */
    public final void mo28754q0(Drawable drawable) {
        this.f72865k0 = drawable;
        synchronized (this) {
            this.f72924q0 |= 4096;
        }
        notifyPropertyChanged(188);
        m11684b0();
    }

    @Override // p829q8.AbstractC22192T0
    /* JADX INFO: renamed from: r0 */
    public final void mo28755r0(Integer num) {
        this.f72866l0 = num;
        synchronized (this) {
            this.f72924q0 |= 8;
        }
        notifyPropertyChanged(189);
        m11684b0();
    }

    @Override // p829q8.AbstractC22192T0
    /* JADX INFO: renamed from: s0 */
    public final void mo28756s0(float f10) {
        this.f72863i0 = f10;
        synchronized (this) {
            this.f72924q0 |= 128;
        }
        notifyPropertyChanged(C13449BR.imageWidth);
        m11684b0();
    }

    @Override // p829q8.AbstractC22192T0
    public final void setTitle(String str) {
        this.f72869o0 = str;
        synchronized (this) {
            this.f72924q0 |= 2048;
        }
        notifyPropertyChanged(C13449BR.title);
        m11684b0();
    }

    @Override // p829q8.AbstractC22192T0
    /* JADX INFO: renamed from: t0 */
    public final void mo28757t0(boolean z10) {
        this.f72861g0 = z10;
        synchronized (this) {
            this.f72924q0 |= 4;
        }
        notifyPropertyChanged(C13449BR.isPointerOnTop);
        m11684b0();
    }

    @Override // p829q8.AbstractC22192T0
    /* JADX INFO: renamed from: u0 */
    public final void mo28758u0(float f10) {
        this.f72860f0 = f10;
        synchronized (this) {
            this.f72924q0 |= 32;
        }
        notifyPropertyChanged(C13449BR.pointerCenterX);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72924q0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p829q8.AbstractC22192T0
    /* JADX INFO: renamed from: v0 */
    public final void mo28759v0(float f10) {
        this.f72859e0 = f10;
        synchronized (this) {
            this.f72924q0 |= 512;
        }
        notifyPropertyChanged(C13449BR.pointerHeight);
        m11684b0();
    }

    @Override // p829q8.AbstractC22192T0
    /* JADX INFO: renamed from: w0 */
    public final void mo28760w0(String str) {
        this.f72870p0 = str;
        synchronized (this) {
            this.f72924q0 |= 256;
        }
        notifyPropertyChanged(C13449BR.subtitle);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72924q0 = 8192L;
        }
        m11684b0();
    }

    @Override // p829q8.AbstractC22192T0
    /* JADX INFO: renamed from: x0 */
    public final void mo28761x0(int i10) {
        this.f72868n0 = i10;
        synchronized (this) {
            this.f72924q0 |= 2;
        }
        notifyPropertyChanged(C13449BR.subtitleResId);
        m11684b0();
    }

    @Override // p829q8.AbstractC22192T0
    /* JADX INFO: renamed from: y0 */
    public final void mo28762y0(int i10) {
        this.f72867m0 = i10;
        synchronized (this) {
            this.f72924q0 |= 64;
        }
        notifyPropertyChanged(C13449BR.titleResId);
        m11684b0();
    }
}
