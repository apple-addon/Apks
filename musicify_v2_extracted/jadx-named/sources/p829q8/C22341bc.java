package p829q8;

import ai.C8544u;
import android.text.Html;
import android.text.Spanned;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC9138H;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import java.util.List;
import p173I2.C2177e;
import p709j7.EnumC19326a;

/* JADX INFO: renamed from: q8.bc */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22341bc extends AbstractC22305Zb {

    /* JADX INFO: renamed from: w0 */
    public static final ViewDataBinding.C8869f f73645w0;

    /* JADX INFO: renamed from: x0 */
    public static final SparseIntArray f73646x0;

    /* JADX INFO: renamed from: u0 */
    public final AbstractC22171Rd f73647u0;

    /* JADX INFO: renamed from: v0 */
    public long f73648v0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(11);
        f73645w0 = c8869f;
        c8869f.m11700a(0, new String[]{"social_badges"}, new int[]{7}, new int[]{R.layout.social_badges});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73646x0 = sparseIntArray;
        sparseIntArray.put(R.id.top_guideline, 8);
        sparseIntArray.put(R.id.bottom_guideline, 9);
        sparseIntArray.put(R.id.image_text_horizontal_space, 10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22341bc(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 11, f73645w0, f73646x0);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[2];
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[4];
        View view2 = (View) objArrM11671C[6];
        CustomImageView customImageView = (CustomImageView) objArrM11671C[1];
        CustomTextView customTextView3 = (CustomTextView) objArrM11671C[5];
        CustomTextView customTextView4 = (CustomTextView) objArrM11671C[3];
        super(view, view2, interfaceC8877f, customImageView, customTextView, customTextView2, customTextView3, customTextView4);
        this.f73648v0 = -1L;
        this.f73450X.setTag(null);
        this.f73451Y.setTag(null);
        this.f73452Z.setTag(null);
        this.f73453a0.setTag(null);
        ((ConstraintLayout) objArrM11671C[0]).setTag(null);
        AbstractC22171Rd abstractC22171Rd = (AbstractC22171Rd) objArrM11671C[7];
        this.f73647u0 = abstractC22171Rd;
        if (abstractC22171Rd != null) {
            abstractC22171Rd.f31024l = this;
        }
        this.f73454b0.setTag(null);
        this.f73455c0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f73648v0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (223 == i10) {
            this.f73471s0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73648v0 |= 2;
            }
            notifyPropertyChanged(C13449BR.isExplicit);
            m11684b0();
            return true;
        }
        if (209 == i10) {
            this.f73459g0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73648v0 |= 4;
            }
            notifyPropertyChanged(C13449BR.isCloudIdUniversal);
            m11684b0();
            return true;
        }
        if (41 == i10) {
            this.f73472t0 = (List) obj;
            synchronized (this) {
                this.f73648v0 |= 8;
            }
            notifyPropertyChanged(41);
            m11684b0();
            return true;
        }
        if (68 == i10) {
            this.f73463k0 = (String) obj;
            synchronized (this) {
                this.f73648v0 |= 16;
            }
            notifyPropertyChanged(68);
            m11684b0();
            return true;
        }
        if (26 == i10) {
            this.f73460h0 = (String) obj;
            synchronized (this) {
                this.f73648v0 |= 32;
            }
            notifyPropertyChanged(26);
            m11684b0();
            return true;
        }
        if (392 == i10) {
            this.f73469q0 = (Integer) obj;
            synchronized (this) {
                this.f73648v0 |= 64;
            }
            notifyPropertyChanged(C13449BR.showProviderVisibility);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f73456d0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73648v0 |= 128;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (80 == i10) {
            this.f73458f0 = (String) obj;
            synchronized (this) {
                this.f73648v0 |= 256;
            }
            notifyPropertyChanged(80);
            m11684b0();
            return true;
        }
        if (424 == i10) {
            this.f73466n0 = (String) obj;
            synchronized (this) {
                this.f73648v0 |= 512;
            }
            notifyPropertyChanged(C13449BR.subtitle);
            m11684b0();
            return true;
        }
        if (323 == i10) {
            this.f73461i0 = (Integer) obj;
            synchronized (this) {
                this.f73648v0 |= 1024;
            }
            notifyPropertyChanged(323);
            m11684b0();
            return true;
        }
        if (28 == i10) {
            this.f73462j0 = (EnumC12444i0) obj;
            synchronized (this) {
                this.f73648v0 |= 2048;
            }
            notifyPropertyChanged(28);
            m11684b0();
            return true;
        }
        if (71 == i10) {
            this.f73464l0 = (Integer) obj;
            synchronized (this) {
                this.f73648v0 |= 4096;
            }
            notifyPropertyChanged(71);
            m11684b0();
            return true;
        }
        if (131 == i10) {
            this.f73470r0 = (Integer) obj;
            synchronized (this) {
                this.f73648v0 |= 8192;
            }
            notifyPropertyChanged(131);
            m11684b0();
            return true;
        }
        if (441 == i10) {
            this.f73465m0 = (String) obj;
            synchronized (this) {
                this.f73648v0 |= 16384;
            }
            notifyPropertyChanged(C13449BR.title);
            m11684b0();
            return true;
        }
        if (191 == i10) {
            AbstractC9138H<String[]> abstractC9138H = (AbstractC9138H) obj;
            m11693m0(0, abstractC9138H);
            this.f73457e0 = abstractC9138H;
            synchronized (this) {
                this.f73648v0 |= 1;
            }
            notifyPropertyChanged(C13449BR.imageUrls);
            m11684b0();
            return true;
        }
        if (427 == i10) {
            this.f73467o0 = (Integer) obj;
            synchronized (this) {
                this.f73648v0 |= 32768;
            }
            notifyPropertyChanged(C13449BR.subtitleVisibility);
            m11684b0();
            return true;
        }
        if (391 != i10) {
            return false;
        }
        this.f73468p0 = (String) obj;
        synchronized (this) {
            this.f73648v0 |= 65536;
        }
        notifyPropertyChanged(391);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0106 A[PHI: r19
      0x0106: PHI (r19v4 long) = (r19v3 long), (r19v12 long) binds: [B:58:0x00eb, B:67:0x0101] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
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
            j10 = this.f73648v0;
            this.f73648v0 = 0L;
        }
        boolean z17 = this.f73471s0;
        boolean z18 = this.f73459g0;
        List<C8544u<String, String, String>> list = this.f73472t0;
        String str = this.f73463k0;
        String str2 = this.f73460h0;
        Integer num = this.f73469q0;
        int i12 = this.f73456d0;
        String str3 = this.f73458f0;
        String str4 = this.f73466n0;
        Integer num2 = this.f73461i0;
        String str5 = str4;
        EnumC12444i0 enumC12444i0 = this.f73462j0;
        Integer num3 = this.f73464l0;
        Integer num4 = this.f73470r0;
        long j11 = j10;
        String str6 = this.f73465m0;
        AbstractC9138H<String[]> abstractC9138H = this.f73457e0;
        Integer num5 = this.f73467o0;
        String str7 = this.f73468p0;
        long j12 = j11 & 142597;
        String str8 = null;
        int iIntValue3 = 0;
        if (j12 != 0) {
            int iM11674e0 = ViewDataBinding.m11674e0(num4);
            String[] value = abstractC9138H != null ? abstractC9138H.getValue() : null;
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
            i10 = iM11674e0;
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
        String str9 = ((j11 & 2147483648L) == 0 || strArr == null) ? null : (String) ViewDataBinding.m11678r(strArr);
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
            C2177e.m3548a(this.f73450X, spannedFromHtml2);
        }
        if (j24 != 0) {
            this.f73450X.setVisibility(iIntValue2);
        }
        if (j21 != 0) {
            C2177e.m3548a(this.f73451Y, spannedFromHtml);
        }
        if (j23 != 0) {
            this.f73451Y.setVisibility(iIntValue);
        }
        if ((j11 & 131200) != 0) {
            this.f73452Z.setVisibility(i11);
        }
        if ((j11 & 131104) != 0) {
            this.f73453a0.setBackgroundColor(str2);
        }
        if (j20 != 0) {
            C21972G0.m28623n((InterfaceC22696w0) this.f31023k, this.f73453a0, str8, strArr2, str3, z18, EnumC19326a.SPECIFIC_RECTANGLE, enumC12444i0, num2, i10, false);
        }
        if ((j11 & 131080) != 0) {
            this.f73647u0.mo28736q0(list);
        }
        if (j19 != 0) {
            C2177e.m3548a(this.f73454b0, str7);
        }
        if (j25 != 0) {
            this.f73454b0.setVisibility(iIntValue3);
        }
        if ((j11 & 147456) != 0) {
            C2177e.m3548a(this.f73455c0, str6);
        }
        if ((j11 & 147458) != 0) {
            C22193T1.m28764b(this.f73455c0, z17, str6);
        }
        this.f73647u0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f73648v0 != 0) {
                    return true;
                }
                return this.f73647u0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73648v0 = 131072L;
        }
        this.f73647u0.mo11697x();
        m11684b0();
    }
}
