package p829q8;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import com.google.android.material.card.MaterialCardView;
import java.text.DateFormat;
import kotlin.Unit;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22400f extends AbstractC22382e implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: r0 */
    public static final SparseIntArray f73982r0;

    /* JADX INFO: renamed from: o0 */
    public final ViewOnClickListenerC6669b f73983o0;

    /* JADX INFO: renamed from: p0 */
    public final ViewOnClickListenerC6669b f73984p0;

    /* JADX INFO: renamed from: q0 */
    public long f73985q0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73982r0 = sparseIntArray;
        sparseIntArray.put(R.id.banner_content, 6);
        sparseIntArray.put(R.id.top_guide, 7);
        sparseIntArray.put(R.id.bottom_guide, 8);
        sparseIntArray.put(R.id.start_guide, 9);
        sparseIntArray.put(R.id.end_guide, 10);
        sparseIntArray.put(R.id.bottom_barrier, 11);
        sparseIntArray.put(R.id.divider, 12);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22400f(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 13, null, f73982r0);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[4];
        MaterialCardView materialCardView = (MaterialCardView) objArrM11671C[0];
        ImageView imageView = (ImageView) objArrM11671C[5];
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[3];
        ImageView imageView2 = (ImageView) objArrM11671C[1];
        CustomTextView customTextView3 = (CustomTextView) objArrM11671C[2];
        View view2 = (View) objArrM11671C[12];
        super(interfaceC8877f, view, customTextView, materialCardView, imageView, customTextView2, imageView2, customTextView3, view2);
        this.f73985q0 = -1L;
        this.f73898X.setTag(null);
        this.f73899Y.setTag(null);
        this.f73900Z.setTag(null);
        this.f73901a0.setTag(null);
        this.f73902b0.setTag(null);
        this.f73903c0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73983o0 = new ViewOnClickListenerC6669b(this, 2);
        this.f73984p0 = new ViewOnClickListenerC6669b(this, 1);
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
        View.OnClickListener onClickListener;
        if (i10 != 1) {
            if (i10 == 2 && (onClickListener = this.f73914n0) != null) {
                onClickListener.onClick(view);
                return;
            }
            return;
        }
        View.OnClickListener onClickListener2 = this.f73913m0;
        if (onClickListener2 != null) {
            onClickListener2.onClick(view);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (187 == i10) {
            mo28883s0(((Float) obj).floatValue());
            return true;
        }
        if (108 == i10) {
            setDescription((String) obj);
            return true;
        }
        if (193 == i10) {
            mo28886v0(((Float) obj).floatValue());
            return true;
        }
        if (189 == i10) {
            mo28885u0((Integer) obj);
            return true;
        }
        if (180 == i10) {
            mo28882r0(((Float) obj).floatValue());
            return true;
        }
        if (112 == i10) {
            mo28881q0((View.OnClickListener) obj);
            return true;
        }
        if (12 == i10) {
            mo28880p0((String) obj);
            return true;
        }
        if (441 == i10) {
            setTitle((String) obj);
            return true;
        }
        if (8 == i10) {
            mo28879o0((View.OnClickListener) obj);
            return true;
        }
        if (188 != i10) {
            return false;
        }
        mo28884t0((Drawable) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0040 A[PHI: r2
      0x0040: PHI (r2v1 long) = (r2v0 long), (r2v13 long) binds: [B:7:0x0024, B:16:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        PorterDuff.Mode mode;
        long j11;
        boolean z10;
        synchronized (this) {
            j10 = this.f73985q0;
            this.f73985q0 = 0L;
        }
        float f10 = this.f73907g0;
        String str = this.f73911k0;
        float f11 = this.f73906f0;
        Integer num = this.f73909i0;
        float f12 = this.f73905e0;
        String str2 = this.f73912l0;
        String str3 = this.f73910j0;
        Drawable drawable = this.f73908h0;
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
            C2177e.m3548a(this.f73898X, str2);
        }
        if ((j10 & 1024) != j11) {
            this.f73898X.setOnClickListener(this.f73984p0);
            this.f73900Z.setOnClickListener(this.f73983o0);
        }
        if (j14 != j11) {
            C22014I8.m28656z(this.f73899Y, f12);
            C22014I8.m28655y(this.f73899Y, f12);
        }
        if ((j10 & 1026) != j11) {
            this.f73901a0.setVisibility(i10);
            C2177e.m3548a(this.f73901a0, str);
        }
        if ((1028 & j10) != j11) {
            ImageView imageView = this.f73902b0;
            DateFormat dateFormat = C21972G0.f71679a;
            if (f11 > 0.0f) {
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                layoutParams.width = (int) f11;
                Unit unit = Unit.f64582a;
                imageView.setLayoutParams(layoutParams);
            }
        }
        if ((j10 & 1025) != j11) {
            C21972G0.m28631v(this.f73902b0, f10);
        }
        if (j17 != j11) {
            this.f73902b0.setImageDrawable(drawable);
        }
        if (j18 != j11) {
            if (ViewDataBinding.f31006L >= 21) {
                this.f73902b0.setImageTintList(ColorStateList.valueOf(iIntValue));
            }
            this.f73902b0.setImageTintMode(mode2);
        }
        if (j16 != j11) {
            C2177e.m3548a(this.f73903c0, str3);
        }
    }

    @Override // p829q8.AbstractC22382e
    /* JADX INFO: renamed from: o0 */
    public final void mo28879o0(View.OnClickListener onClickListener) {
        this.f73913m0 = onClickListener;
        synchronized (this) {
            this.f73985q0 |= 256;
        }
        notifyPropertyChanged(8);
        m11684b0();
    }

    @Override // p829q8.AbstractC22382e
    /* JADX INFO: renamed from: p0 */
    public final void mo28880p0(String str) {
        this.f73912l0 = str;
        synchronized (this) {
            this.f73985q0 |= 64;
        }
        notifyPropertyChanged(12);
        m11684b0();
    }

    @Override // p829q8.AbstractC22382e
    /* JADX INFO: renamed from: q0 */
    public final void mo28881q0(View.OnClickListener onClickListener) {
        this.f73914n0 = onClickListener;
        synchronized (this) {
            this.f73985q0 |= 32;
        }
        notifyPropertyChanged(112);
        m11684b0();
    }

    @Override // p829q8.AbstractC22382e
    /* JADX INFO: renamed from: r0 */
    public final void mo28882r0(float f10) {
        this.f73905e0 = f10;
        synchronized (this) {
            this.f73985q0 |= 16;
        }
        notifyPropertyChanged(C13449BR.horizontalMargin);
        m11684b0();
    }

    @Override // p829q8.AbstractC22382e
    /* JADX INFO: renamed from: s0 */
    public final void mo28883s0(float f10) {
        this.f73907g0 = f10;
        synchronized (this) {
            this.f73985q0 |= 1;
        }
        notifyPropertyChanged(C13449BR.imageHeight);
        m11684b0();
    }

    @Override // p829q8.AbstractC22382e
    public final void setDescription(String str) {
        this.f73911k0 = str;
        synchronized (this) {
            this.f73985q0 |= 2;
        }
        notifyPropertyChanged(108);
        m11684b0();
    }

    @Override // p829q8.AbstractC22382e
    public final void setTitle(String str) {
        this.f73910j0 = str;
        synchronized (this) {
            this.f73985q0 |= 128;
        }
        notifyPropertyChanged(C13449BR.title);
        m11684b0();
    }

    @Override // p829q8.AbstractC22382e
    /* JADX INFO: renamed from: t0 */
    public final void mo28884t0(Drawable drawable) {
        this.f73908h0 = drawable;
        synchronized (this) {
            this.f73985q0 |= 512;
        }
        notifyPropertyChanged(188);
        m11684b0();
    }

    @Override // p829q8.AbstractC22382e
    /* JADX INFO: renamed from: u0 */
    public final void mo28885u0(Integer num) {
        this.f73909i0 = num;
        synchronized (this) {
            this.f73985q0 |= 8;
        }
        notifyPropertyChanged(189);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73985q0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p829q8.AbstractC22382e
    /* JADX INFO: renamed from: v0 */
    public final void mo28886v0(float f10) {
        this.f73906f0 = f10;
        synchronized (this) {
            this.f73985q0 |= 4;
        }
        notifyPropertyChanged(C13449BR.imageWidth);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73985q0 = 1024L;
        }
        m11684b0();
    }
}
