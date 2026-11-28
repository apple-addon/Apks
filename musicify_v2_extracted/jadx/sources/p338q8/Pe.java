package p338q8;

import I2.e;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.lifecycle.C;
import androidx.lifecycle.H;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;
import java.util.List;
import p020ai.u;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Pe extends Oe {

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final ViewDataBinding.f f70852r0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final Rd f70853p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public long f70854q0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(6);
        f70852r0 = fVar;
        fVar.a(0, new String[]{"social_badges"}, new int[]{5}, new int[]{R.layout.social_badges});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Pe(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 6, f70852r0, null);
        CustomImageView customImageView = (CustomImageView) objArrC[2];
        super(view, (FrameLayout) objArrC[1], (ConstraintLayout) objArrC[0], fVar, customImageView, (CustomTextView) objArrC[4], (CustomTextView) objArrC[3]);
        this.f70854q0 = -1L;
        this.f70766X.setTag(null);
        this.f70767Y.setTag(null);
        Rd rd2 = (Rd) objArrC[5];
        this.f70853p0 = rd2;
        if (rd2 != null) {
            rd2.l = this;
        }
        this.f70768Z.setTag(null);
        this.f70769a0.setTag(null);
        this.f70770b0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f70854q0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void g0(C c10) {
        super.g0(c10);
        this.f70853p0.g0(c10);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (186 == i10) {
            this.f70780l0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f70854q0 |= 2;
            }
            notifyPropertyChanged(BR.imageAspectRatio);
            b0();
            return true;
        }
        if (224 == i10) {
            this.f70781m0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f70854q0 |= 4;
            }
            notifyPropertyChanged(224);
            b0();
            return true;
        }
        if (223 == i10) {
            this.f70782n0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f70854q0 |= 8;
            }
            notifyPropertyChanged(BR.isExplicit);
            b0();
            return true;
        }
        if (209 == i10) {
            this.f70773e0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f70854q0 |= 16;
            }
            notifyPropertyChanged(BR.isCloudIdUniversal);
            b0();
            return true;
        }
        if (41 == i10) {
            this.f70783o0 = (List) obj;
            synchronized (this) {
                this.f70854q0 |= 32;
            }
            notifyPropertyChanged(41);
            b0();
            return true;
        }
        if (26 == i10) {
            this.f70774f0 = (String) obj;
            synchronized (this) {
                this.f70854q0 |= 64;
            }
            notifyPropertyChanged(26);
            b0();
            return true;
        }
        if (80 == i10) {
            this.f70772d0 = (String) obj;
            synchronized (this) {
                this.f70854q0 |= 128;
            }
            notifyPropertyChanged(80);
            b0();
            return true;
        }
        if (424 == i10) {
            this.f70778j0 = (String) obj;
            synchronized (this) {
                this.f70854q0 |= 256;
            }
            notifyPropertyChanged(BR.subtitle);
            b0();
            return true;
        }
        if (323 == i10) {
            this.f70775g0 = (Integer) obj;
            synchronized (this) {
                this.f70854q0 |= 512;
            }
            notifyPropertyChanged(323);
            b0();
            return true;
        }
        if (28 == i10) {
            this.f70776h0 = (EnumC3607i0) obj;
            synchronized (this) {
                this.f70854q0 |= 1024;
            }
            notifyPropertyChanged(28);
            b0();
            return true;
        }
        if (131 == i10) {
            this.f70779k0 = (Integer) obj;
            synchronized (this) {
                this.f70854q0 |= 2048;
            }
            notifyPropertyChanged(131);
            b0();
            return true;
        }
        if (441 == i10) {
            this.f70777i0 = (String) obj;
            synchronized (this) {
                this.f70854q0 |= 4096;
            }
            notifyPropertyChanged(BR.title);
            b0();
            return true;
        }
        if (191 != i10) {
            return false;
        }
        H<String[]> h3 = (H) obj;
        m0(0, h3);
        this.f70771c0 = h3;
        synchronized (this) {
            this.f70854q0 |= 1;
        }
        notifyPropertyChanged(BR.imageUrls);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        String string;
        boolean z10;
        int i10;
        int i11;
        boolean z11;
        int i12;
        boolean z12;
        String[] strArr;
        int i13;
        Spanned spannedFromHtml;
        boolean z13;
        int i14;
        int i15;
        synchronized (this) {
            j10 = this.f70854q0;
            this.f70854q0 = 0L;
        }
        float f10 = this.f70780l0;
        boolean z14 = this.f70781m0;
        boolean z15 = this.f70782n0;
        boolean z16 = this.f70773e0;
        List<u<String, String, String>> list = this.f70783o0;
        String str = this.f70774f0;
        String str2 = this.f70772d0;
        String str3 = this.f70778j0;
        Integer num = this.f70775g0;
        EnumC3607i0 enumC3607i0 = this.f70776h0;
        Integer num2 = this.f70779k0;
        String str4 = this.f70777i0;
        H<String[]> h3 = this.f70771c0;
        long j11 = j10 & 8194;
        long j12 = j10;
        boolean z17 = false;
        if (j11 != 0) {
            boolean z18 = f10 > 1.0f;
            if (j11 != 0) {
                j12 |= z18 ? 131072L : 65536L;
            }
            string = z18 ? this.f70767Y.getResources().getString(R.string.widescreen_dimension_ratio) : this.f70767Y.getResources().getString(R.string.square_dimension_ratio);
        } else {
            string = null;
        }
        if ((j12 & 11921) != 0) {
            long j13 = j12 & 9216;
            if (j13 != 0) {
                z13 = enumC3607i0 == EnumC3607i0.CIRCLE;
                if (j13 != 0) {
                    j12 |= z13 ? 578813952L : 289406976L;
                }
                i14 = z13 ? 17 : 8388611;
                i15 = z13 ? 4 : 5;
            } else {
                z13 = false;
                i14 = 0;
                i15 = 0;
            }
            int iE0 = ViewDataBinding.e0(num2);
            String[] value = h3 != null ? h3.getValue() : null;
            boolean z19 = z13;
            int length = value != null ? value.length : 0;
            strArr = value;
            z12 = length == 1;
            boolean z20 = length > 1;
            if ((j12 & 11921) != 0) {
                j12 = z12 ? j12 | 134217728 : j12 | 67108864;
            }
            if ((j12 & 11921) != 0) {
                j12 |= z20 ? 32768L : 16384L;
            }
            i10 = i14;
            i11 = i15;
            z11 = z20;
            z10 = z19;
            i12 = iE0;
        } else {
            z10 = false;
            i10 = 0;
            i11 = 0;
            z11 = false;
            i12 = 0;
            z12 = false;
            strArr = null;
        }
        long j14 = j12 & 8448;
        if (j14 != 0) {
            z17 = str3 == null;
            boolean zIsEmpty = TextUtils.isEmpty(str3);
            if (j14 != 0) {
                j12 |= z17 ? 2097152L : 1048576L;
            }
            if ((j12 & 8448) != 0) {
                j12 |= zIsEmpty ? 524288L : 262144L;
            }
            i13 = zIsEmpty ? 2 : 1;
        } else {
            i13 = 0;
        }
        long j15 = j12 & 11921;
        String[] strArr2 = (j15 == 0 || !z11) ? null : strArr;
        String str5 = ((j12 & 134217728) == 0 || strArr == null) ? null : (String) ViewDataBinding.r(strArr);
        long j16 = j12 & 8448;
        if (j16 != 0) {
            if (z17) {
                str3 = "";
            }
            spannedFromHtml = Html.fromHtml(str3);
        } else {
            spannedFromHtml = null;
        }
        String str6 = (j15 == 0 || !z12) ? null : str5;
        if ((j12 & 8194) != 0) {
            this.f70766X.setAspectRatio(f10);
            G0.a(this.f70767Y, string);
        }
        if ((j12 & 9216) != 0) {
            this.f70766X.setCircularImage(z10);
            this.f70768Z.setGravity(i10);
            this.f70770b0.setGravity(i10);
            if (ViewDataBinding.f30553L >= 17) {
                this.f70768Z.setTextAlignment(i11);
                this.f70770b0.setTextAlignment(i11);
            }
        }
        if ((j12 & 8256) != 0) {
            this.f70766X.setBackgroundColor(str);
        }
        if (j15 != 0) {
            G0.n((InterfaceC6171w0) this.f30570k, this.f70766X, str6, strArr2, str2, z16, null, enumC3607i0, num, i12, false);
        }
        if ((j12 & 8224) != 0) {
            this.f70853p0.q0(list);
        }
        if (j16 != 0) {
            e.a(this.f70768Z, spannedFromHtml);
            this.f70770b0.setMaxLines(i13);
        }
        if ((j12 & 12288) != 0) {
            e.a(this.f70770b0, str4);
        }
        if ((j12 & 12300) != 0) {
            T1.a(this.f70770b0, z15, z14, str4);
        }
        this.f70853p0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f70854q0 != 0) {
                    return true;
                }
                return this.f70853p0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70854q0 = 8192L;
        }
        this.f70853p0.x();
        b0();
    }
}
