package p338q8;

import I2.e;
import android.text.Html;
import android.text.Spanned;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.lifecycle.H;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;
import java.util.List;
import p020ai.u;
import p199j7.a;

/* JADX INFO: renamed from: q8.bc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5828bc extends Zb {

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final ViewDataBinding.f f71937w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static final SparseIntArray f71938x0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final Rd f71939u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public long f71940v0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(11);
        f71937w0 = fVar;
        fVar.a(0, new String[]{"social_badges"}, new int[]{7}, new int[]{R.layout.social_badges});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71938x0 = sparseIntArray;
        sparseIntArray.put(R.id.top_guideline, 8);
        sparseIntArray.put(R.id.bottom_guideline, 9);
        sparseIntArray.put(R.id.image_text_horizontal_space, 10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5828bc(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 11, f71937w0, f71938x0);
        CustomTextView customTextView = (CustomTextView) objArrC[2];
        CustomTextView customTextView2 = (CustomTextView) objArrC[4];
        View view2 = (View) objArrC[6];
        CustomImageView customImageView = (CustomImageView) objArrC[1];
        CustomTextView customTextView3 = (CustomTextView) objArrC[5];
        CustomTextView customTextView4 = (CustomTextView) objArrC[3];
        super(view, view2, fVar, customImageView, customTextView, customTextView2, customTextView3, customTextView4);
        this.f71940v0 = -1L;
        this.f71742X.setTag(null);
        this.f71743Y.setTag(null);
        this.f71744Z.setTag(null);
        this.f71745a0.setTag(null);
        ((ConstraintLayout) objArrC[0]).setTag(null);
        Rd rd2 = (Rd) objArrC[7];
        this.f71939u0 = rd2;
        if (rd2 != null) {
            rd2.l = this;
        }
        this.f71746b0.setTag(null);
        this.f71747c0.setTag(null);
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
            this.f71940v0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (223 == i10) {
            this.f71763s0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71940v0 |= 2;
            }
            notifyPropertyChanged(BR.isExplicit);
            b0();
            return true;
        }
        if (209 == i10) {
            this.f71751g0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71940v0 |= 4;
            }
            notifyPropertyChanged(BR.isCloudIdUniversal);
            b0();
            return true;
        }
        if (41 == i10) {
            this.f71764t0 = (List) obj;
            synchronized (this) {
                this.f71940v0 |= 8;
            }
            notifyPropertyChanged(41);
            b0();
            return true;
        }
        if (68 == i10) {
            this.f71755k0 = (String) obj;
            synchronized (this) {
                this.f71940v0 |= 16;
            }
            notifyPropertyChanged(68);
            b0();
            return true;
        }
        if (26 == i10) {
            this.f71752h0 = (String) obj;
            synchronized (this) {
                this.f71940v0 |= 32;
            }
            notifyPropertyChanged(26);
            b0();
            return true;
        }
        if (392 == i10) {
            this.f71761q0 = (Integer) obj;
            synchronized (this) {
                this.f71940v0 |= 64;
            }
            notifyPropertyChanged(BR.showProviderVisibility);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f71748d0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f71940v0 |= 128;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (80 == i10) {
            this.f71750f0 = (String) obj;
            synchronized (this) {
                this.f71940v0 |= 256;
            }
            notifyPropertyChanged(80);
            b0();
            return true;
        }
        if (424 == i10) {
            this.f71758n0 = (String) obj;
            synchronized (this) {
                this.f71940v0 |= 512;
            }
            notifyPropertyChanged(BR.subtitle);
            b0();
            return true;
        }
        if (323 == i10) {
            this.f71753i0 = (Integer) obj;
            synchronized (this) {
                this.f71940v0 |= 1024;
            }
            notifyPropertyChanged(323);
            b0();
            return true;
        }
        if (28 == i10) {
            this.f71754j0 = (EnumC3607i0) obj;
            synchronized (this) {
                this.f71940v0 |= 2048;
            }
            notifyPropertyChanged(28);
            b0();
            return true;
        }
        if (71 == i10) {
            this.f71756l0 = (Integer) obj;
            synchronized (this) {
                this.f71940v0 |= 4096;
            }
            notifyPropertyChanged(71);
            b0();
            return true;
        }
        if (131 == i10) {
            this.f71762r0 = (Integer) obj;
            synchronized (this) {
                this.f71940v0 |= 8192;
            }
            notifyPropertyChanged(131);
            b0();
            return true;
        }
        if (441 == i10) {
            this.f71757m0 = (String) obj;
            synchronized (this) {
                this.f71940v0 |= 16384;
            }
            notifyPropertyChanged(BR.title);
            b0();
            return true;
        }
        if (191 == i10) {
            H<String[]> h3 = (H) obj;
            m0(0, h3);
            this.f71749e0 = h3;
            synchronized (this) {
                this.f71940v0 |= 1;
            }
            notifyPropertyChanged(BR.imageUrls);
            b0();
            return true;
        }
        if (427 == i10) {
            this.f71759o0 = (Integer) obj;
            synchronized (this) {
                this.f71940v0 |= 32768;
            }
            notifyPropertyChanged(BR.subtitleVisibility);
            b0();
            return true;
        }
        if (391 != i10) {
            return false;
        }
        this.f71760p0 = (String) obj;
        synchronized (this) {
            this.f71940v0 |= 65536;
        }
        notifyPropertyChanged(391);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0106 A[PHI: r19
      0x0106: PHI (r19v4 long) = (r19v3 long), (r19v12 long) binds: [B:58:0x00eb, B:67:0x0101] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        boolean z10;
        String[] strArr;
        boolean z11;
        int i10;
        boolean z12;
        boolean z13;
        boolean z14;
        int i11;
        boolean z15;
        boolean z16;
        Spanned spannedFromHtml;
        Spanned spannedFromHtml2;
        int iIntValue;
        int iIntValue2;
        synchronized (this) {
            j10 = this.f71940v0;
            this.f71940v0 = 0L;
        }
        boolean z17 = this.f71763s0;
        boolean z18 = this.f71751g0;
        List<u<String, String, String>> list = this.f71764t0;
        String str = this.f71755k0;
        String str2 = this.f71752h0;
        Integer num = this.f71761q0;
        int i12 = this.f71748d0;
        String str3 = this.f71750f0;
        String str4 = this.f71758n0;
        Integer num2 = this.f71753i0;
        String str5 = str4;
        EnumC3607i0 enumC3607i0 = this.f71754j0;
        Integer num3 = this.f71756l0;
        Integer num4 = this.f71762r0;
        long j11 = j10;
        String str6 = this.f71757m0;
        H<String[]> h3 = this.f71749e0;
        Integer num5 = this.f71759o0;
        String str7 = this.f71760p0;
        long j12 = j11 & 142597;
        String str8 = null;
        int iIntValue3 = 0;
        if (j12 != 0) {
            int iE0 = ViewDataBinding.e0(num4);
            String[] value = h3 != null ? h3.getValue() : null;
            int length = value != null ? value.length : 0;
            strArr = value;
            z10 = true;
            z12 = length == 1;
            z11 = length > 1;
            if (j12 != 0) {
                j11 = z12 ? j11 | 2147483648L : j11 | 1073741824;
            }
            if ((j11 & 142597) != 0) {
                j11 |= z11 ? 524288L : 262144L;
            }
            i10 = iE0;
        } else {
            z10 = true;
            strArr = null;
            z11 = false;
            i10 = 0;
            z12 = false;
        }
        long j13 = j11 & 131088;
        if (j13 != 0) {
            z13 = str == null ? z10 : false;
            if (j13 != 0) {
                j11 |= z13 ? 8388608L : 4194304L;
            }
        } else {
            z13 = false;
        }
        long j14 = j11 & 131136;
        if (j14 != 0) {
            z14 = num == null ? z10 : false;
            if (j14 != 0) {
                j11 |= z14 ? 8589934592L : 4294967296L;
            }
        } else {
            z14 = false;
        }
        long j15 = j11 & 131200;
        if (j15 == 0) {
            i11 = 0;
        } else {
            boolean z19 = i12 == 0 ? z10 : false;
            if (j15 != 0) {
                j11 |= z19 ? 536870912L : 268435456L;
            }
            if (z19) {
                i11 = 8;
            } else {
                i11 = 0;
            }
        }
        long j16 = j11 & 131584;
        if (j16 != 0) {
            z15 = str5 == null ? z10 : false;
            if (j16 != 0) {
                j11 |= z15 ? 2097152L : 1048576L;
            }
        } else {
            z15 = false;
        }
        long j17 = j11 & 135168;
        if (j17 != 0) {
            z16 = num3 == null ? z10 : false;
            if (j17 != 0) {
                j11 |= z16 ? 134217728L : 67108864L;
            }
        } else {
            z16 = false;
        }
        long j18 = j11 & 163840;
        if (j18 != 0) {
            if (num5 != null) {
                z10 = false;
            }
            if (j18 != 0) {
                j11 |= z10 ? 33554432L : 16777216L;
            }
        } else {
            z10 = false;
        }
        long j19 = j11 & 196608;
        long j20 = j11 & 142597;
        String[] strArr2 = (j20 == 0 || !z11) ? null : strArr;
        String str9 = ((j11 & 2147483648L) == 0 || strArr == null) ? null : (String) ViewDataBinding.r(strArr);
        long j21 = j11 & 131584;
        if (j21 != 0) {
            if (z15) {
                str5 = "";
            }
            spannedFromHtml = Html.fromHtml(str5);
        } else {
            spannedFromHtml = null;
        }
        long j22 = j11 & 131088;
        if (j22 != 0) {
            if (z13) {
                str = "";
            }
            spannedFromHtml2 = Html.fromHtml(str);
        } else {
            spannedFromHtml2 = null;
        }
        long j23 = j11 & 163840;
        if (j23 != 0) {
            iIntValue = z10 ? 0 : num5.intValue();
        } else {
            iIntValue = 0;
        }
        long j24 = j11 & 135168;
        if (j24 != 0) {
            iIntValue2 = z16 ? 0 : num3.intValue();
        } else {
            iIntValue2 = 0;
        }
        long j25 = j11 & 131136;
        if (j25 != 0 && !z14) {
            iIntValue3 = num.intValue();
        }
        if (j20 != 0 && z12) {
            str8 = str9;
        }
        if (j22 != 0) {
            e.a(this.f71742X, spannedFromHtml2);
        }
        if (j24 != 0) {
            this.f71742X.setVisibility(iIntValue2);
        }
        if (j21 != 0) {
            e.a(this.f71743Y, spannedFromHtml);
        }
        if (j23 != 0) {
            this.f71743Y.setVisibility(iIntValue);
        }
        if ((j11 & 131200) != 0) {
            this.f71744Z.setVisibility(i11);
        }
        if ((j11 & 131104) != 0) {
            this.f71745a0.setBackgroundColor(str2);
        }
        if (j20 != 0) {
            G0.n((InterfaceC6171w0) this.f30570k, this.f71745a0, str8, strArr2, str3, z18, a.SPECIFIC_RECTANGLE, enumC3607i0, num2, i10, false);
        }
        if ((j11 & 131080) != 0) {
            this.f71939u0.q0(list);
        }
        if (j19 != 0) {
            e.a(this.f71746b0, str7);
        }
        if (j25 != 0) {
            this.f71746b0.setVisibility(iIntValue3);
        }
        if ((j11 & 147456) != 0) {
            e.a(this.f71747c0, str6);
        }
        if ((j11 & 147458) != 0) {
            T1.b(this.f71747c0, z17, str6);
        }
        this.f71939u0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f71940v0 != 0) {
                    return true;
                }
                return this.f71939u0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71940v0 = 131072L;
        }
        this.f71939u0.x();
        b0();
    }
}
