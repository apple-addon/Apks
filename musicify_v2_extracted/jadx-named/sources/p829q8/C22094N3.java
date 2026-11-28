package p829q8;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.view.animation.PathInterpolator;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.C11148b;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import java.text.DateFormat;
import p173I2.C2173a;
import p173I2.C2177e;
import p355Qj.InterfaceC4899x0;
import p709j7.EnumC19326a;
import p712ja.C19422c;

/* JADX INFO: renamed from: q8.N3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22094N3 extends AbstractC22077M3 {

    /* JADX INFO: renamed from: K0 */
    public static final ViewDataBinding.C8869f f72328K0;

    /* JADX INFO: renamed from: L0 */
    public static final SparseIntArray f72329L0;

    /* JADX INFO: renamed from: J0 */
    public long f72330J0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(25);
        f72328K0 = c8869f;
        c8869f.m11700a(0, new String[]{"button_group_play_shuffle_buttons", "button_group_play_shuffle_action_buttons"}, new int[]{16, 17}, new int[]{R.layout.button_group_play_shuffle_buttons, R.layout.button_group_play_shuffle_action_buttons});
        c8869f.m11700a(8, new String[]{"product_header_audio_badges"}, new int[]{15}, new int[]{R.layout.product_header_audio_badges});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72329L0 = sparseIntArray;
        sparseIntArray.put(R.id.non_uber_cover_art_begin, 18);
        sparseIntArray.put(R.id.non_uber_cover_art_end, 19);
        sparseIntArray.put(R.id.fake_non_uber_cover_art, 20);
        sparseIntArray.put(R.id.extend_color_gradient_parent, 21);
        sparseIntArray.put(R.id.legibility_gradient, 22);
        sparseIntArray.put(R.id.text_begin, 23);
        sparseIntArray.put(R.id.text_end, 24);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f72330J0 |= 1;
            }
            return true;
        }
        if (i10 == 1) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f72330J0 |= 2;
            }
            return true;
        }
        if (i10 == 2) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f72330J0 |= 4;
            }
            return true;
        }
        if (i10 == 3) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f72330J0 |= 8;
            }
            return true;
        }
        if (i10 != 4) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f72330J0 |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: g0 */
    public final void mo11685g0(InterfaceC9131C interfaceC9131C) {
        super.mo11685g0(interfaceC9131C);
        this.f72190X.mo11685g0(interfaceC9131C);
        this.f72207o0.mo11685g0(interfaceC9131C);
        this.f72206n0.mo11685g0(interfaceC9131C);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (442 == i10) {
            this.f72183C0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72330J0 |= 32;
            }
            notifyPropertyChanged(C13449BR.titleExistsInImage);
            m11684b0();
            return true;
        }
        if (252 == i10) {
            this.f72181A0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72330J0 |= 64;
            }
            notifyPropertyChanged(C13449BR.isSelectAllChecked);
            m11684b0();
            return true;
        }
        if (26 == i10) {
            this.f72185E0 = (Integer) obj;
            synchronized (this) {
                this.f72330J0 |= 128;
            }
            notifyPropertyChanged(26);
            m11684b0();
            return true;
        }
        if (140 == i10) {
            this.f72184D0 = (Float) obj;
            synchronized (this) {
                this.f72330J0 |= 256;
            }
            notifyPropertyChanged(140);
            m11684b0();
            return true;
        }
        if (305 == i10) {
            this.f72216x0 = (String) obj;
            synchronized (this) {
                this.f72330J0 |= 512;
            }
            notifyPropertyChanged(C13449BR.notes);
            m11684b0();
            return true;
        }
        if (7 == i10) {
            this.f72189I0 = (C11148b) obj;
            synchronized (this) {
                this.f72330J0 |= 1024;
            }
            notifyPropertyChanged(7);
            m11684b0();
            return true;
        }
        if (441 == i10) {
            this.f72213u0 = (String) obj;
            synchronized (this) {
                this.f72330J0 |= 2048;
            }
            notifyPropertyChanged(C13449BR.title);
            m11684b0();
            return true;
        }
        if (224 == i10) {
            this.f72187G0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72330J0 |= 4096;
            }
            notifyPropertyChanged(224);
            m11684b0();
            return true;
        }
        if (460 == i10) {
            this.f72211s0 = (String) obj;
            synchronized (this) {
                this.f72330J0 |= 8192;
            }
            notifyPropertyChanged(C13449BR.videoAssetUrl);
            m11684b0();
            return true;
        }
        if (205 == i10) {
            this.f72218z0 = (Boolean) obj;
            synchronized (this) {
                this.f72330J0 |= 16384;
            }
            notifyPropertyChanged(C13449BR.isAddMusicMode);
            m11684b0();
            return true;
        }
        if (139 == i10) {
            this.f72186F0 = (Integer) obj;
            synchronized (this) {
                this.f72330J0 |= 32768;
            }
            notifyPropertyChanged(C13449BR.extendGradientColor);
            m11684b0();
            return true;
        }
        if (32 == i10) {
            this.f72217y0 = (Integer) obj;
            synchronized (this) {
                this.f72330J0 |= 65536;
            }
            notifyPropertyChanged(32);
            m11684b0();
            return true;
        }
        if (108 == i10) {
            this.f72215w0 = (String) obj;
            synchronized (this) {
                this.f72330J0 |= 131072;
            }
            notifyPropertyChanged(108);
            m11684b0();
            return true;
        }
        if (424 == i10) {
            this.f72214v0 = (String) obj;
            synchronized (this) {
                this.f72330J0 |= 262144;
            }
            notifyPropertyChanged(C13449BR.subtitle);
            m11684b0();
            return true;
        }
        if (323 == i10) {
            this.f72188H0 = (Integer) obj;
            synchronized (this) {
                this.f72330J0 |= 524288;
            }
            notifyPropertyChanged(323);
            m11684b0();
            return true;
        }
        if (418 == i10) {
            AbstractC9138H<Integer> abstractC9138H = (AbstractC9138H) obj;
            m11693m0(3, abstractC9138H);
            this.f72210r0 = abstractC9138H;
            synchronized (this) {
                this.f72330J0 |= 8;
            }
            notifyPropertyChanged(C13449BR.statusBarHeight);
            m11684b0();
            return true;
        }
        if (131 == i10) {
            this.f72212t0 = (Integer) obj;
            synchronized (this) {
                this.f72330J0 |= 1048576;
            }
            notifyPropertyChanged(131);
            m11684b0();
            return true;
        }
        if (211 == i10) {
            this.f72182B0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72330J0 |= 2097152;
            }
            notifyPropertyChanged(C13449BR.isDarkArtwork);
            m11684b0();
            return true;
        }
        if (191 != i10) {
            return false;
        }
        AbstractC9138H<String[]> abstractC9138H2 = (AbstractC9138H) obj;
        m11693m0(4, abstractC9138H2);
        this.f72209q0 = abstractC9138H2;
        synchronized (this) {
            this.f72330J0 |= 16;
        }
        notifyPropertyChanged(C13449BR.imageUrls);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x005f A[PHI: r19
      0x005f: PHI (r19v1 long) = (r19v0 long), (r19v31 long) binds: [B:7:0x0047, B:13:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x009e A[PHI: r19
      0x009e: PHI (r19v3 long) = (r19v2 long), (r19v29 long) binds: [B:17:0x006a, B:25:0x0086] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:63:0x011e A[PHI: r19
      0x011e: PHI (r19v7 long) = (r19v6 long), (r19v24 long) binds: [B:54:0x0105, B:61:0x0119] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        int iM11677p;
        int i11;
        boolean z10;
        int i12;
        boolean z11;
        int i13;
        int i14;
        boolean z12;
        int i15;
        int i16;
        String[] strArr;
        boolean z13;
        int iM11674e0;
        Spanned spannedFromHtml;
        boolean z14;
        String str;
        CustomTextView customTextView;
        int i17;
        synchronized (this) {
            j10 = this.f72330J0;
            this.f72330J0 = 0L;
        }
        boolean z15 = this.f72183C0;
        boolean z16 = this.f72181A0;
        Integer num = this.f72185E0;
        Float f10 = this.f72184D0;
        String str2 = this.f72216x0;
        C11148b c11148b = this.f72189I0;
        String str3 = this.f72213u0;
        boolean z17 = this.f72187G0;
        String str4 = this.f72211s0;
        Boolean bool = this.f72218z0;
        Integer num2 = this.f72186F0;
        Integer num3 = this.f72217y0;
        String str5 = this.f72215w0;
        long j11 = j10;
        String str6 = this.f72214v0;
        Integer num4 = this.f72188H0;
        AbstractC9138H<Integer> abstractC9138H = this.f72210r0;
        Integer num5 = this.f72212t0;
        boolean z18 = this.f72182B0;
        Integer num6 = num2;
        AbstractC9138H<String[]> abstractC9138H2 = this.f72209q0;
        long j12 = j11 & 4194336;
        if (j12 == 0) {
            i10 = 0;
        } else {
            if (j12 != 0) {
                j11 |= z15 ? 1099511627776L : 549755813888L;
            }
            if (z15) {
                i10 = 4;
            } else {
                i10 = 0;
            }
        }
        if ((j11 & 6291584) == 0) {
            str2 = str2;
            iM11677p = 0;
        } else {
            if ((j11 & 6291456) != 0) {
                j11 |= z18 ? 4294967296L : 2147483648L;
            }
            if ((j11 & 6291456) != 0) {
                if (z18) {
                    customTextView = this.f72198f0;
                    i17 = R.color.white_alpha_60;
                } else {
                    customTextView = this.f72198f0;
                    i17 = R.color.black_alpha_60;
                }
                iM11677p = ViewDataBinding.m11677p(customTextView, i17);
            } else {
                str2 = str2;
                iM11677p = 0;
            }
        }
        long j13 = j11 & 4194816;
        if (j13 != 0) {
            z10 = str2 == null;
            if (j13 != 0) {
                j11 |= z10 ? 4466765987840L : 2233382993920L;
            }
            i11 = z10 ? 8 : 0;
        } else {
            i11 = 0;
            z10 = false;
        }
        long j14 = j11 & 4194304;
        if (j14 != 0 && j14 != 0) {
            DateFormat dateFormat = C21972G0.f71679a;
            j11 |= ((Boolean) ((InterfaceC4899x0) C19422c.f62308X.getValue()).getValue()).booleanValue() ? 274877906944L : 137438953472L;
        }
        long j15 = j11 & 4202496;
        if (j15 != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(str4);
            if (j15 != 0) {
                j11 |= zIsEmpty ? 268435456L : 134217728L;
            }
            if (zIsEmpty) {
                i12 = 8;
            } else {
                i12 = 0;
            }
        } else {
            i12 = 0;
        }
        long j16 = j11 & 4210688;
        if (j16 != 0) {
            boolean zM11675f0 = ViewDataBinding.m11675f0(bool);
            if (j16 != 0) {
                j11 |= zM11675f0 ? 70369817919488L : 35184908959744L;
            }
            boolean z19 = !zM11675f0;
            int i18 = zM11675f0 ? 8 : 0;
            i14 = zM11675f0 ? 0 : 8;
            z11 = z19;
            i13 = i18;
        } else {
            z11 = false;
            i13 = 0;
            i14 = 0;
        }
        long j17 = j11 & 4227200;
        if (j17 != 0) {
            z12 = num6 != null;
            if (j17 != 0) {
                j11 |= z12 ? 16777216L : 8388608L;
            }
        } else {
            z12 = false;
        }
        long j18 = j11 & 4325376;
        if (j18 != 0) {
            boolean z20 = str5 == null;
            if (j18 != 0) {
                j11 |= z20 ? 17179869184L : 8589934592L;
            }
            i15 = z20 ? 8 : 0;
        } else {
            i15 = 0;
        }
        long j19 = j11 & 4456448;
        if (j19 != 0) {
            boolean z21 = str6 == null;
            if (j19 != 0) {
                j11 |= z21 ? 67108864L : 33554432L;
            }
            i16 = z21 ? 2 : 1;
        } else {
            i16 = 0;
        }
        long j20 = j11 & 5767184;
        if (j20 != 0) {
            iM11674e0 = ViewDataBinding.m11674e0(num5);
            String[] value = abstractC9138H2 != null ? abstractC9138H2.getValue() : null;
            String[] strArr2 = value;
            boolean z22 = (value != null ? value.length : 0) == 1;
            if (j20 != 0) {
                j11 = z22 ? j11 | 17592186044416L : j11 | 8796093022208L;
            }
            z13 = z22;
            strArr = strArr2;
        } else {
            strArr = null;
            z13 = false;
            iM11674e0 = 0;
        }
        long j21 = j11 & 4194312;
        int iM11674e1 = j21 != 0 ? ViewDataBinding.m11674e0(abstractC9138H != null ? abstractC9138H.getValue() : null) : 0;
        String str7 = ((j11 & 17592186044416L) == 0 || strArr == 0) ? null : (String) ViewDataBinding.m11678r(strArr);
        long j22 = j11 & 4194816;
        if (j22 != 0) {
            if (z10) {
                str2 = "";
            }
            spannedFromHtml = Html.fromHtml(str2);
        } else {
            spannedFromHtml = null;
        }
        long j23 = j11 & 4227200;
        if (j23 == 0) {
            num6 = null;
        } else if (!z12) {
            num6 = num;
        }
        long j24 = j11 & 5767184;
        if (j24 == 0 || !z13) {
            str7 = null;
        }
        if ((j11 & 6291456) != 0) {
            this.f72190X.mo28589q0(Boolean.valueOf(z18));
            C22193T1.m28772j(this.f72194b0, Boolean.valueOf(z18));
            this.f72196d0.setDarkBg(z18);
            z14 = z18;
            C22193T1.m28778p(this.f72198f0, null, null, Integer.valueOf(iM11677p));
            C22193T1.m28772j(this.f72198f0, Boolean.valueOf(z14));
            C22193T1.m28771i(this.f72200h0, Boolean.valueOf(z14));
            this.f72206n0.mo28988q0(Boolean.valueOf(z14));
            this.f72207o0.mo29047p0(Boolean.valueOf(z14));
        } else {
            z14 = z18;
        }
        if ((j11 & 4194432) != 0) {
            this.f72190X.mo28587o0(num);
        }
        if ((j11 & 4259840) != 0) {
            this.f72190X.mo28588p0(num3);
        }
        if ((j11 & 6291584) != 0) {
            C22193T1.m28773k(this.f72191Y, Boolean.valueOf(z14), num);
            C22193T1.m28773k(this.f72193a0, Boolean.valueOf(z14), num);
            C22193T1.m28773k(this.f72195c0, Boolean.valueOf(z14), num);
            C22193T1.m28773k(this.f72196d0, Boolean.valueOf(z14), num);
        }
        if ((j11 & 4456448) != 0) {
            if (ViewDataBinding.f31006L >= 16) {
                this.f72194b0.setImportantForAccessibility(i16);
            }
            C2177e.m3548a(this.f72194b0, str6);
        }
        if ((j11 & 4194336) != 0) {
            this.f72194b0.setVisibility(i10);
            this.f72198f0.setVisibility(i10);
        }
        if ((j11 & 4210688) != 0) {
            this.f72194b0.setEnabled(z11);
            this.f72206n0.f31017d.setVisibility(i13);
            this.f72208p0.setVisibility(i14);
        }
        if ((j11 & 4325376) != 0) {
            C2177e.m3548a(this.f72195c0, str5);
            this.f72195c0.setVisibility(i15);
        }
        if (j22 != 0) {
            C2177e.m3548a(this.f72196d0, spannedFromHtml);
            this.f72196d0.setVisibility(i11);
        }
        if (j23 != 0) {
            this.f72197e0.setBackground(new ColorDrawable(num6.intValue()));
            this.f72201i0.setBackground(new ColorDrawable(num6.intValue()));
            View view = this.f72202j0;
            int iM11677p2 = ViewDataBinding.m11677p(view, android.R.color.transparent);
            PathInterpolator pathInterpolator = C22193T1.f72871a;
            int[] iArrM28766d = C22193T1.m28766d(iM11677p2, num6.intValue());
            float[] fArr = new float[20];
            for (int i19 = 0; i19 < 20; i19++) {
                fArr[i19] = i19 / (20 - 1.0f);
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
            gradientDrawable.setColors(iArrM28766d, fArr);
            gradientDrawable.setDither(true);
            view.setBackground(gradientDrawable);
        }
        if ((j11 & 4194304) != 0) {
            this.f72197e0.setDefaultBackgroundVisible(false);
            View view2 = this.f72200h0;
            DateFormat dateFormat2 = C21972G0.f71679a;
            view2.setVisibility(((Boolean) ((InterfaceC4899x0) C19422c.f62308X.getValue()).getValue()).booleanValue() ? 8 : 0);
            this.f72206n0.mo28989r0(true);
            this.f72206n0.mo28987p0(Boolean.FALSE);
            this.f72207o0.mo29048q0(true);
            this.f72207o0.mo29049r0(Boolean.TRUE);
        }
        if (j24 != 0) {
            C21972G0.m28623n((InterfaceC22696w0) this.f31023k, this.f72197e0, str7, null, null, false, EnumC19326a.SOURCE_SIZE, EnumC12444i0.SQUARE, num4, iM11674e0, false);
        }
        if ((j11 & 4196352) != 0) {
            str = str3;
            C2177e.m3548a(this.f72198f0, str);
        } else {
            str = str3;
        }
        if ((j11 & 4200448) != 0) {
            C22193T1.m28765c(this.f72198f0, z17, str);
        }
        if ((j11 & 4194560) != 0) {
            C22193T1.m28776n(this.f72202j0, f10);
        }
        if (j21 != 0) {
            C21972G0.m28603A(this.f72203k0, iM11674e1, 0.0f);
        }
        if ((j11 & 4202496) != 0) {
            this.f72205m0.setVisibility(i12);
        }
        if ((j11 & 4195328) != 0) {
            this.f72206n0.mo28986o0(c11148b);
        }
        if ((j11 & 4194368) != 0) {
            C2173a.m3547a(this.f72208p0, z16);
        }
        this.f72190X.m11692m();
        this.f72207o0.m11692m();
        this.f72206n0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f72330J0 != 0) {
                    return true;
                }
                return this.f72190X.mo11696v() || this.f72207o0.mo11696v() || this.f72206n0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72330J0 = 4194304L;
        }
        this.f72190X.mo11697x();
        this.f72207o0.mo11697x();
        this.f72206n0.mo11697x();
        m11684b0();
    }
}
