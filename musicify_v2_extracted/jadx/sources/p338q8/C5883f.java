package p338q8;

import I2.e;
import U8.b;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;
import com.google.android.material.card.MaterialCardView;
import java.text.DateFormat;
import kotlin.Unit;

/* JADX INFO: renamed from: q8.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5883f extends AbstractC5866e implements b.a {

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final SparseIntArray f72274r0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final b f72275o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final b f72276p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public long f72277q0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72274r0 = sparseIntArray;
        sparseIntArray.put(R.id.banner_content, 6);
        sparseIntArray.put(R.id.top_guide, 7);
        sparseIntArray.put(R.id.bottom_guide, 8);
        sparseIntArray.put(R.id.start_guide, 9);
        sparseIntArray.put(R.id.end_guide, 10);
        sparseIntArray.put(R.id.bottom_barrier, 11);
        sparseIntArray.put(R.id.divider, 12);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5883f(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 13, null, f72274r0);
        CustomTextView customTextView = (CustomTextView) objArrC[4];
        MaterialCardView materialCardView = (MaterialCardView) objArrC[0];
        ImageView imageView = (ImageView) objArrC[5];
        CustomTextView customTextView2 = (CustomTextView) objArrC[3];
        ImageView imageView2 = (ImageView) objArrC[1];
        CustomTextView customTextView3 = (CustomTextView) objArrC[2];
        View view2 = (View) objArrC[12];
        super(fVar, view, customTextView, materialCardView, imageView, customTextView2, imageView2, customTextView3, view2);
        this.f72277q0 = -1L;
        this.f72190X.setTag(null);
        this.f72191Y.setTag(null);
        this.f72192Z.setTag(null);
        this.f72193a0.setTag(null);
        this.f72194b0.setTag(null);
        this.f72195c0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72275o0 = new b(this, 2);
        this.f72276p0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        View.OnClickListener onClickListener;
        if (i10 != 1) {
            if (i10 == 2 && (onClickListener = this.f72206n0) != null) {
                onClickListener.onClick(view);
                return;
            }
            return;
        }
        View.OnClickListener onClickListener2 = this.f72205m0;
        if (onClickListener2 != null) {
            onClickListener2.onClick(view);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (187 == i10) {
            s0(((Float) obj).floatValue());
            return true;
        }
        if (108 == i10) {
            setDescription((String) obj);
            return true;
        }
        if (193 == i10) {
            v0(((Float) obj).floatValue());
            return true;
        }
        if (189 == i10) {
            u0((Integer) obj);
            return true;
        }
        if (180 == i10) {
            r0(((Float) obj).floatValue());
            return true;
        }
        if (112 == i10) {
            q0((View.OnClickListener) obj);
            return true;
        }
        if (12 == i10) {
            p0((String) obj);
            return true;
        }
        if (441 == i10) {
            setTitle((String) obj);
            return true;
        }
        if (8 == i10) {
            o0((View.OnClickListener) obj);
            return true;
        }
        if (188 != i10) {
            return false;
        }
        t0((Drawable) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0040 A[PHI: r2
      0x0040: PHI (r2v1 long) = (r2v0 long), (r2v13 long) binds: [B:7:0x0024, B:16:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        PorterDuff.Mode mode;
        long j11;
        boolean z10;
        synchronized (this) {
            j10 = this.f72277q0;
            this.f72277q0 = 0L;
        }
        float f10 = this.f72199g0;
        String str = this.f72203k0;
        float f11 = this.f72198f0;
        Integer num = this.f72201i0;
        float f12 = this.f72197e0;
        String str2 = this.f72204l0;
        String str3 = this.f72202j0;
        Drawable drawable = this.f72200h0;
        long j12 = j10 & 1026;
        int iIntValue = 0;
        if (j12 == 0) {
            i10 = 0;
        } else {
            boolean z11 = str == null;
            if (j12 != 0) {
                j10 |= z11 ? 65536L : 32768L;
            }
            if (z11) {
                i10 = 8;
            } else {
                i10 = 0;
            }
        }
        long j13 = j10 & 1032;
        if (j13 != 0) {
            boolean z12 = num == null;
            boolean z13 = num != null;
            if (j13 != 0) {
                j10 |= z12 ? 4096L : 2048L;
            }
            if ((j10 & 1032) != 0) {
                j10 |= z13 ? 16384L : 8192L;
            }
            mode = z13 ? PorterDuff.Mode.SRC_IN : PorterDuff.Mode.SRC_ATOP;
            z10 = z12;
            j11 = 0;
        } else {
            mode = null;
            j11 = 0;
            z10 = false;
        }
        PorterDuff.Mode mode2 = mode;
        long j14 = j10 & 1040;
        long j15 = j10 & 1088;
        long j16 = j10 & 1152;
        long j17 = j10 & 1536;
        long j18 = j10 & 1032;
        if (j18 != j11 && !z10) {
            iIntValue = num.intValue();
        }
        if (j15 != j11) {
            e.a(this.f72190X, str2);
        }
        if ((j10 & 1024) != j11) {
            this.f72190X.setOnClickListener(this.f72276p0);
            this.f72192Z.setOnClickListener(this.f72275o0);
        }
        if (j14 != j11) {
            I8.z(this.f72191Y, f12);
            I8.y(this.f72191Y, f12);
        }
        if ((j10 & 1026) != j11) {
            this.f72193a0.setVisibility(i10);
            e.a(this.f72193a0, str);
        }
        if ((1028 & j10) != j11) {
            ImageView imageView = this.f72194b0;
            DateFormat dateFormat = G0.f69971a;
            if (f11 > 0.0f) {
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                layoutParams.width = (int) f11;
                Unit unit = Unit.f62964a;
                imageView.setLayoutParams(layoutParams);
            }
        }
        if ((j10 & 1025) != j11) {
            G0.v(this.f72194b0, f10);
        }
        if (j17 != j11) {
            this.f72194b0.setImageDrawable(drawable);
        }
        if (j18 != j11) {
            if (ViewDataBinding.f30553L >= 21) {
                this.f72194b0.setImageTintList(ColorStateList.valueOf(iIntValue));
            }
            this.f72194b0.setImageTintMode(mode2);
        }
        if (j16 != j11) {
            e.a(this.f72195c0, str3);
        }
    }

    @Override // p338q8.AbstractC5866e
    public final void o0(View.OnClickListener onClickListener) {
        this.f72205m0 = onClickListener;
        synchronized (this) {
            this.f72277q0 |= 256;
        }
        notifyPropertyChanged(8);
        b0();
    }

    @Override // p338q8.AbstractC5866e
    public final void p0(String str) {
        this.f72204l0 = str;
        synchronized (this) {
            this.f72277q0 |= 64;
        }
        notifyPropertyChanged(12);
        b0();
    }

    @Override // p338q8.AbstractC5866e
    public final void q0(View.OnClickListener onClickListener) {
        this.f72206n0 = onClickListener;
        synchronized (this) {
            this.f72277q0 |= 32;
        }
        notifyPropertyChanged(112);
        b0();
    }

    @Override // p338q8.AbstractC5866e
    public final void r0(float f10) {
        this.f72197e0 = f10;
        synchronized (this) {
            this.f72277q0 |= 16;
        }
        notifyPropertyChanged(BR.horizontalMargin);
        b0();
    }

    @Override // p338q8.AbstractC5866e
    public final void s0(float f10) {
        this.f72199g0 = f10;
        synchronized (this) {
            this.f72277q0 |= 1;
        }
        notifyPropertyChanged(BR.imageHeight);
        b0();
    }

    @Override // p338q8.AbstractC5866e
    public final void setDescription(String str) {
        this.f72203k0 = str;
        synchronized (this) {
            this.f72277q0 |= 2;
        }
        notifyPropertyChanged(108);
        b0();
    }

    @Override // p338q8.AbstractC5866e
    public final void setTitle(String str) {
        this.f72202j0 = str;
        synchronized (this) {
            this.f72277q0 |= 128;
        }
        notifyPropertyChanged(BR.title);
        b0();
    }

    @Override // p338q8.AbstractC5866e
    public final void t0(Drawable drawable) {
        this.f72200h0 = drawable;
        synchronized (this) {
            this.f72277q0 |= 512;
        }
        notifyPropertyChanged(188);
        b0();
    }

    @Override // p338q8.AbstractC5866e
    public final void u0(Integer num) {
        this.f72201i0 = num;
        synchronized (this) {
            this.f72277q0 |= 8;
        }
        notifyPropertyChanged(189);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72277q0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p338q8.AbstractC5866e
    public final void v0(float f10) {
        this.f72198f0 = f10;
        synchronized (this) {
            this.f72277q0 |= 4;
        }
        notifyPropertyChanged(BR.imageWidth);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72277q0 = 1024L;
        }
        b0();
    }
}
