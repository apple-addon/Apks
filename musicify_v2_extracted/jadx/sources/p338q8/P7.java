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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class P7 extends O7 {

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static final ViewDataBinding.f f70816x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public static final SparseIntArray f70817y0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final Rd f70818v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public long f70819w0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(12);
        f70816x0 = fVar;
        fVar.a(0, new String[]{"social_badges"}, new int[]{7}, new int[]{R.layout.social_badges});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70817y0 = sparseIntArray;
        sparseIntArray.put(R.id.top_guideline, 8);
        sparseIntArray.put(R.id.bottom_guideline, 9);
        sparseIntArray.put(R.id.height_calculation, 10);
        sparseIntArray.put(R.id.image_text_horizontal_space, 11);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public P7(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 12, f70816x0, f70817y0);
        CustomTextView customTextView = (CustomTextView) objArrC[2];
        CustomTextView customTextView2 = (CustomTextView) objArrC[4];
        View view2 = (View) objArrC[6];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrC[0];
        CustomImageView customImageView = (CustomImageView) objArrC[1];
        CustomTextView customTextView3 = (CustomTextView) objArrC[5];
        CustomTextView customTextView4 = (CustomTextView) objArrC[3];
        super(fVar, view, customTextView, customTextView2, view2, constraintLayout, customImageView, customTextView3, customTextView4);
        this.f70819w0 = -1L;
        this.f70729X.setTag(null);
        this.f70730Y.setTag(null);
        this.f70731Z.setTag(null);
        this.f70732a0.setTag(null);
        this.f70733b0.setTag(null);
        Rd rd2 = (Rd) objArrC[7];
        this.f70818v0 = rd2;
        if (rd2 != null) {
            rd2.l = this;
        }
        this.f70734c0.setTag(null);
        this.f70735d0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // p338q8.O7
    public final void A0(String str) {
        this.f70746o0 = str;
        synchronized (this) {
            this.f70819w0 |= 512;
        }
        notifyPropertyChanged(BR.subtitle);
        b0();
    }

    @Override // p338q8.O7
    public final void B0(Integer num) {
        this.f70747p0 = num;
        synchronized (this) {
            this.f70819w0 |= 32768;
        }
        notifyPropertyChanged(BR.subtitleVisibility);
        b0();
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
            this.f70819w0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (223 == i10) {
            v0(((Boolean) obj).booleanValue());
            return true;
        }
        if (209 == i10) {
            u0(((Boolean) obj).booleanValue());
            return true;
        }
        if (41 == i10) {
            p0((List) obj);
            return true;
        }
        if (68 == i10) {
            setCaption((String) obj);
            return true;
        }
        if (26 == i10) {
            setArtworkBGColor((String) obj);
            return true;
        }
        if (392 == i10) {
            y0((Integer) obj);
            return true;
        }
        if (336 == i10) {
            setPosition(((Integer) obj).intValue());
            return true;
        }
        if (80 == i10) {
            r0((String) obj);
            return true;
        }
        if (424 == i10) {
            A0((String) obj);
            return true;
        }
        if (323 == i10) {
            w0((Integer) obj);
            return true;
        }
        if (28 == i10) {
            o0((EnumC3607i0) obj);
            return true;
        }
        if (71 == i10) {
            q0((Integer) obj);
            return true;
        }
        if (131 == i10) {
            s0((Integer) obj);
            return true;
        }
        if (441 == i10) {
            setTitle((String) obj);
            return true;
        }
        if (191 == i10) {
            t0((H) obj);
            return true;
        }
        if (427 == i10) {
            B0((Integer) obj);
            return true;
        }
        if (391 != i10) {
            return false;
        }
        x0((String) obj);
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
            j10 = this.f70819w0;
            this.f70819w0 = 0L;
        }
        boolean z17 = this.f70751t0;
        boolean z18 = this.f70739h0;
        List<u<String, String, String>> list = this.f70752u0;
        String str = this.f70743l0;
        String str2 = this.f70740i0;
        Integer num = this.f70749r0;
        int i12 = this.f70736e0;
        String str3 = this.f70738g0;
        String str4 = this.f70746o0;
        Integer num2 = this.f70741j0;
        String str5 = str4;
        EnumC3607i0 enumC3607i0 = this.f70742k0;
        Integer num3 = this.f70744m0;
        Integer num4 = this.f70750s0;
        long j11 = j10;
        String str6 = this.f70745n0;
        H<String[]> h3 = this.f70737f0;
        Integer num5 = this.f70747p0;
        String str7 = this.f70748q0;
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
            e.a(this.f70729X, spannedFromHtml2);
        }
        if (j24 != 0) {
            this.f70729X.setVisibility(iIntValue2);
        }
        if (j21 != 0) {
            e.a(this.f70730Y, spannedFromHtml);
        }
        if (j23 != 0) {
            this.f70730Y.setVisibility(iIntValue);
        }
        if ((j11 & 131200) != 0) {
            this.f70731Z.setVisibility(i11);
        }
        if ((j11 & 131072) != 0) {
            ConstraintLayout constraintLayout = this.f70732a0;
            I2.f.d(constraintLayout, constraintLayout.getResources().getDimension(R.dimen.endMargin) / 2.0f);
        }
        if ((j11 & 131104) != 0) {
            this.f70733b0.setBackgroundColor(str2);
        }
        if (j20 != 0) {
            G0.n((InterfaceC6171w0) this.f30570k, this.f70733b0, str8, strArr2, str3, z18, a.SPECIFIC_RECTANGLE, enumC3607i0, num2, i10, false);
        }
        if ((j11 & 131080) != 0) {
            this.f70818v0.q0(list);
        }
        if (j19 != 0) {
            e.a(this.f70734c0, str7);
        }
        if (j25 != 0) {
            this.f70734c0.setVisibility(iIntValue3);
        }
        if ((j11 & 147456) != 0) {
            e.a(this.f70735d0, str6);
        }
        if ((j11 & 147458) != 0) {
            T1.b(this.f70735d0, z17, str6);
        }
        this.f70818v0.m();
    }

    @Override // p338q8.O7
    public final void o0(EnumC3607i0 enumC3607i0) {
        this.f70742k0 = enumC3607i0;
        synchronized (this) {
            this.f70819w0 |= 2048;
        }
        notifyPropertyChanged(28);
        b0();
    }

    @Override // p338q8.O7
    public final void p0(List<u<String, String, String>> list) {
        this.f70752u0 = list;
        synchronized (this) {
            this.f70819w0 |= 8;
        }
        notifyPropertyChanged(41);
        b0();
    }

    @Override // p338q8.O7
    public final void q0(Integer num) {
        this.f70744m0 = num;
        synchronized (this) {
            this.f70819w0 |= 4096;
        }
        notifyPropertyChanged(71);
        b0();
    }

    @Override // p338q8.O7
    public final void r0(String str) {
        this.f70738g0 = str;
        synchronized (this) {
            this.f70819w0 |= 256;
        }
        notifyPropertyChanged(80);
        b0();
    }

    @Override // p338q8.O7
    public final void s0(Integer num) {
        this.f70750s0 = num;
        synchronized (this) {
            this.f70819w0 |= 8192;
        }
        notifyPropertyChanged(131);
        b0();
    }

    @Override // p338q8.O7
    public final void setArtworkBGColor(String str) {
        this.f70740i0 = str;
        synchronized (this) {
            this.f70819w0 |= 32;
        }
        notifyPropertyChanged(26);
        b0();
    }

    @Override // p338q8.O7
    public final void setCaption(String str) {
        this.f70743l0 = str;
        synchronized (this) {
            this.f70819w0 |= 16;
        }
        notifyPropertyChanged(68);
        b0();
    }

    @Override // p338q8.O7
    public final void setPosition(int i10) {
        this.f70736e0 = i10;
        synchronized (this) {
            this.f70819w0 |= 128;
        }
        notifyPropertyChanged(336);
        b0();
    }

    @Override // p338q8.O7
    public final void setTitle(String str) {
        this.f70745n0 = str;
        synchronized (this) {
            this.f70819w0 |= 16384;
        }
        notifyPropertyChanged(BR.title);
        b0();
    }

    @Override // p338q8.O7
    public final void t0(H<String[]> h3) {
        m0(0, h3);
        this.f70737f0 = h3;
        synchronized (this) {
            this.f70819w0 |= 1;
        }
        notifyPropertyChanged(BR.imageUrls);
        b0();
    }

    @Override // p338q8.O7
    public final void u0(boolean z10) {
        this.f70739h0 = z10;
        synchronized (this) {
            this.f70819w0 |= 4;
        }
        notifyPropertyChanged(BR.isCloudIdUniversal);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f70819w0 != 0) {
                    return true;
                }
                return this.f70818v0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p338q8.O7
    public final void v0(boolean z10) {
        this.f70751t0 = z10;
        synchronized (this) {
            this.f70819w0 |= 2;
        }
        notifyPropertyChanged(BR.isExplicit);
        b0();
    }

    @Override // p338q8.O7
    public final void w0(Integer num) {
        this.f70741j0 = num;
        synchronized (this) {
            this.f70819w0 |= 1024;
        }
        notifyPropertyChanged(323);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70819w0 = 131072L;
        }
        this.f70818v0.x();
        b0();
    }

    @Override // p338q8.O7
    public final void x0(String str) {
        this.f70748q0 = str;
        synchronized (this) {
            this.f70819w0 |= 65536;
        }
        notifyPropertyChanged(391);
        b0();
    }

    @Override // p338q8.O7
    public final void y0(Integer num) {
        this.f70749r0 = num;
        synchronized (this) {
            this.f70819w0 |= 64;
        }
        notifyPropertyChanged(BR.showProviderVisibility);
        b0();
    }
}
