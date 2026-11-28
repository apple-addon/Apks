package p829q8;

import ai.C8544u;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.TextureView;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15493F;
import com.google.android.material.card.MaterialCardView;
import java.util.List;
import p041Bj.C0433a;
import p173I2.C2177e;
import p709j7.EnumC19326a;

/* JADX INFO: renamed from: q8.Cb */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21915Cb extends AbstractC21898Bb {

    /* JADX INFO: renamed from: I0 */
    public static final ViewDataBinding.C8869f f71429I0;

    /* JADX INFO: renamed from: J0 */
    public static final SparseIntArray f71430J0;

    /* JADX INFO: renamed from: F0 */
    public final AbstractC22171Rd f71431F0;

    /* JADX INFO: renamed from: G0 */
    public long f71432G0;

    /* JADX INFO: renamed from: H0 */
    public long f71433H0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(20);
        f71429I0 = c8869f;
        c8869f.m11700a(1, new String[]{"social_badges", "entitled_upcoming_badge"}, new int[]{13, 14}, new int[]{R.layout.social_badges, R.layout.entitled_upcoming_badge});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71430J0 = sparseIntArray;
        sparseIntArray.put(R.id.live_badge, 12);
        sparseIntArray.put(R.id.card_aspect_ratio, 15);
        sparseIntArray.put(R.id.bottom_guideline, 16);
        sparseIntArray.put(R.id.start_guideline, 17);
        sparseIntArray.put(R.id.end_guideline, 18);
        sparseIntArray.put(R.id.badging_barrier_top, 19);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C21915Cb(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 20, f71429I0, f71430J0);
        View view2 = (View) objArrM11671C[15];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM11671C[1];
        CustomTextView customTextView = (CustomTextView) objArrM11671C[11];
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[7];
        CustomTextView customTextView3 = (CustomTextView) objArrM11671C[6];
        CustomTextView customTextView4 = (CustomTextView) objArrM11671C[8];
        CustomImageView customImageView = (CustomImageView) objArrM11671C[2];
        View view3 = (View) objArrM11671C[5];
        View view4 = (View) objArrM11671C[4];
        View view5 = (View) objArrM11671C[12];
        MaterialCardView materialCardView = (MaterialCardView) objArrM11671C[0];
        super(interfaceC8877f, view, view2, constraintLayout, customTextView, customTextView2, customTextView3, customTextView4, customImageView, view3, view4, view5, materialCardView, (CustomTextView) objArrM11671C[10], (CustomTextView) objArrM11671C[9], (AbstractC21924D3) objArrM11671C[14], (TextureView) objArrM11671C[3]);
        this.f71432G0 = -1L;
        this.f71433H0 = -1L;
        this.f71338Y.setTag(null);
        this.f71339Z.setTag(null);
        this.f71340a0.setTag(null);
        this.f71341b0.setTag(null);
        this.f71342c0.setTag(null);
        this.f71343d0.setTag(null);
        this.f71344e0.setTag(null);
        this.f71345f0.setTag(null);
        AbstractC22171Rd abstractC22171Rd = (AbstractC22171Rd) objArrM11671C[13];
        this.f71431F0 = abstractC22171Rd;
        if (abstractC22171Rd != null) {
            abstractC22171Rd.f31024l = this;
        }
        this.f71347h0.setTag(null);
        this.f71348i0.setTag(null);
        this.f71349j0.setTag(null);
        AbstractC21924D3 abstractC21924D3 = this.f71350k0;
        if (abstractC21924D3 != null) {
            abstractC21924D3.f31024l = this;
        }
        this.f71351l0.setTag(null);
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
            this.f71432G0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (223 == i10) {
            this.f71361v0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71432G0 |= 2;
            }
            notifyPropertyChanged(C13449BR.isExplicit);
            m11684b0();
            return true;
        }
        if (136 == i10) {
            this.f71352m0 = (String) obj;
            synchronized (this) {
                this.f71432G0 |= 4;
            }
            notifyPropertyChanged(C13449BR.explanation);
            m11684b0();
            return true;
        }
        if (411 == i10) {
            this.f71357r0 = (String) obj;
            synchronized (this) {
                this.f71432G0 |= 8;
            }
            notifyPropertyChanged(C13449BR.spotlightSubtitle);
            m11684b0();
            return true;
        }
        if (113 == i10) {
            this.f71365z0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71432G0 |= 16;
            }
            notifyPropertyChanged(113);
            m11684b0();
            return true;
        }
        if (26 == i10) {
            this.f71354o0 = (String) obj;
            synchronized (this) {
                this.f71432G0 |= 32;
            }
            notifyPropertyChanged(26);
            m11684b0();
            return true;
        }
        if (236 == i10) {
            this.f71333B0 = (Boolean) obj;
            synchronized (this) {
                this.f71432G0 |= 64;
            }
            notifyPropertyChanged(C13449BR.isLive);
            m11684b0();
            return true;
        }
        if (190 == i10) {
            this.f71353n0 = (String) obj;
            synchronized (this) {
                this.f71432G0 |= 128;
            }
            notifyPropertyChanged(C13449BR.imageUrl);
            m11684b0();
            return true;
        }
        if (412 == i10) {
            this.f71356q0 = (String) obj;
            synchronized (this) {
                this.f71432G0 |= 256;
            }
            notifyPropertyChanged(C13449BR.spotlightTitle);
            m11684b0();
            return true;
        }
        if (432 == i10) {
            this.f71362w0 = (Integer) obj;
            synchronized (this) {
                this.f71432G0 |= 512;
            }
            notifyPropertyChanged(C13449BR.textColorOverride);
            m11684b0();
            return true;
        }
        if (441 == i10) {
            this.f71358s0 = (String) obj;
            synchronized (this) {
                this.f71432G0 |= 1024;
            }
            notifyPropertyChanged(C13449BR.title);
            m11684b0();
            return true;
        }
        if (460 == i10) {
            this.f71355p0 = (String) obj;
            synchronized (this) {
                this.f71432G0 |= 2048;
            }
            notifyPropertyChanged(C13449BR.videoAssetUrl);
            m11684b0();
            return true;
        }
        if (222 == i10) {
            this.f71364y0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71432G0 |= 4096;
            }
            notifyPropertyChanged(C13449BR.isExplanationVisible);
            m11684b0();
            return true;
        }
        if (41 == i10) {
            this.f71336E0 = (List) obj;
            synchronized (this) {
                this.f71432G0 |= 8192;
            }
            notifyPropertyChanged(41);
            m11684b0();
            return true;
        }
        if (454 == i10) {
            this.f71335D0 = (String) obj;
            synchronized (this) {
                this.f71432G0 |= 16384;
            }
            notifyPropertyChanged(C13449BR.upcomingTime);
            m11684b0();
            return true;
        }
        if (153 == i10) {
            this.f71332A0 = (String) obj;
            synchronized (this) {
                this.f71432G0 |= 32768;
            }
            notifyPropertyChanged(C13449BR.gradientColorOverride);
            m11684b0();
            return true;
        }
        if (108 == i10) {
            this.f71360u0 = (String) obj;
            synchronized (this) {
                this.f71432G0 |= 65536;
            }
            notifyPropertyChanged(108);
            m11684b0();
            return true;
        }
        if (424 == i10) {
            this.f71359t0 = (String) obj;
            synchronized (this) {
                this.f71432G0 |= 131072;
            }
            notifyPropertyChanged(C13449BR.subtitle);
            m11684b0();
            return true;
        }
        if (323 == i10) {
            this.f71334C0 = (Integer) obj;
            synchronized (this) {
                this.f71432G0 |= 262144;
            }
            notifyPropertyChanged(323);
            m11684b0();
            return true;
        }
        if (131 != i10) {
            return false;
        }
        this.f71363x0 = (Integer) obj;
        synchronized (this) {
            this.f71432G0 |= 524288;
        }
        notifyPropertyChanged(131);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0085  */
    /* JADX WARN: Code duplicated, block: B:75:0x0158 A[PHI: r51
      0x0158: PHI (r51v3 long) = (r51v2 long), (r51v29 long) binds: [B:65:0x0140, B:72:0x0152] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        float f10;
        int i10;
        long j12;
        int i11;
        int i12;
        boolean z10;
        int i13;
        int i14;
        int i15;
        boolean z11;
        boolean z12;
        int i16;
        int i17;
        int i18;
        Drawable drawable;
        Drawable drawableM810f;
        boolean zIsEmpty;
        int i19;
        boolean z13;
        int i20;
        boolean z14;
        int i21;
        int iM11677p;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        boolean z15;
        boolean z16;
        Spanned spannedFromHtml;
        Integer num;
        Spanned spannedFromHtml2;
        Spanned spannedFromHtml3;
        boolean z17;
        boolean z18;
        int i27;
        boolean z19;
        int i28;
        CharSequence charSequence;
        long j13;
        synchronized (this) {
            j10 = this.f71432G0;
            this.f71432G0 = 0L;
            j11 = this.f71433H0;
            this.f71433H0 = 0L;
        }
        boolean z20 = this.f71361v0;
        String str = this.f71352m0;
        String str2 = this.f71357r0;
        boolean z21 = this.f71365z0;
        String str3 = this.f71354o0;
        Boolean bool = this.f71333B0;
        String str4 = this.f71353n0;
        String str5 = this.f71356q0;
        Integer num2 = this.f71362w0;
        String str6 = this.f71358s0;
        String str7 = this.f71355p0;
        long j14 = j10;
        boolean z22 = this.f71364y0;
        List<C8544u<String, String, String>> list = this.f71336E0;
        String str8 = this.f71335D0;
        String str9 = this.f71332A0;
        String str10 = this.f71360u0;
        String str11 = this.f71359t0;
        Integer num3 = this.f71334C0;
        Integer num4 = this.f71363x0;
        if ((j14 & 1049602) != 0) {
            long j15 = j14 & 1049600;
            if (j15 != 0) {
                boolean zIsEmpty2 = TextUtils.isEmpty(str6);
                if (j15 != 0) {
                    j14 = zIsEmpty2 ? j14 | 72058693549555712L : j14 | 36029346774777856L;
                }
                int i29 = zIsEmpty2 ? 8 : 0;
                f10 = zIsEmpty2 ? 1.0f : 0.8f;
                i10 = i29;
            } else {
                f10 = 0.0f;
                i10 = 0;
            }
        } else {
            f10 = 0.0f;
            i10 = 0;
        }
        float f11 = f10;
        long j16 = j14 & 1048584;
        boolean z23 = true;
        if (j16 != 0) {
            boolean zIsEmpty3 = TextUtils.isEmpty(str2);
            boolean z24 = str2 == null;
            if (j16 != 0) {
                if (zIsEmpty3) {
                    j14 |= 70368744177664L;
                    j11 |= 4;
                } else {
                    j14 |= 35184372088832L;
                    j11 |= 2;
                }
            }
            if ((j14 & 1048584) != 0) {
                j14 |= z24 ? 17179869184L : 8589934592L;
            }
            i11 = zIsEmpty3 ? 8 : 0;
            long j17 = j11;
            i12 = zIsEmpty3 ? 2 : 1;
            z10 = z24;
            j12 = j17;
        } else {
            j12 = j11;
            i11 = 0;
            i12 = 0;
            z10 = false;
        }
        if ((j14 & 1246492) != 0) {
            if ((j14 & 1246228) != 0) {
                j14 = z21 ? j14 | 4294967296L : j14 | 2147483648L;
            }
            if ((j14 & 1048856) != 0) {
                j12 = z21 ? j12 | 65536 : j12 | 32768;
            }
        }
        int iM19335o = (j14 & 1048608) != 0 ? C15493F.m19335o(str3) : 0;
        long j18 = j14 & 1048640;
        if (j18 != 0) {
            boolean zM11675f0 = ViewDataBinding.m11675f0(bool);
            if (j18 != 0) {
                j12 |= zM11675f0 ? 16L : 8L;
            }
            if (zM11675f0) {
                i13 = 0;
            } else {
                i13 = 8;
            }
        } else {
            i13 = 0;
        }
        int iM11674e0 = (j14 & 1835136) != 0 ? ViewDataBinding.m11674e0(num4) : 0;
        long j19 = j14 & 1048832;
        if (j19 != 0) {
            z11 = str5 == null;
            boolean zIsEmpty4 = TextUtils.isEmpty(str5);
            if (j19 != 0) {
                j14 = z11 ? j14 | 18014398509481984L : j14 | 9007199254740992L;
            }
            if ((j14 & 1048832) != 0) {
                if (zIsEmpty4) {
                    j14 |= 1152921504606846976L;
                    j12 |= 262144;
                } else {
                    j14 |= 576460752303423488L;
                    j12 |= 131072;
                }
            }
            i14 = zIsEmpty4 ? 2 : 1;
            i15 = zIsEmpty4 ? 8 : 0;
        } else {
            i14 = 0;
            i15 = 0;
            z11 = false;
        }
        long j20 = j14 & 1049088;
        if (j20 != 0) {
            z12 = num2 == null;
            if (j20 != 0) {
                if (z12) {
                    j14 |= 4611967562127769600L;
                    j13 = 64;
                } else {
                    j14 |= 2305983781063884800L;
                    j13 = 32;
                }
                j12 |= j13;
            }
        } else {
            z12 = false;
        }
        long j21 = j14 & 1050624;
        if (j21 != 0) {
            boolean zIsEmpty5 = TextUtils.isEmpty(str7);
            if (j21 != 0) {
                j14 |= zIsEmpty5 ? 1073741824L : 536870912L;
            }
            i16 = zIsEmpty5 ? 8 : 0;
        } else {
            i16 = 0;
        }
        long j22 = j14 & 1052672;
        if (j22 != 0) {
            if (j22 != 0) {
                if (z22) {
                    j12 |= 1;
                } else {
                    j14 |= Long.MIN_VALUE;
                }
            }
            i17 = z22 ? 0 : 8;
        } else {
            i17 = 0;
        }
        long j23 = j14 & 1064960;
        if (j23 != 0) {
            boolean zIsEmpty6 = TextUtils.isEmpty(str8);
            if (j23 != 0) {
                j14 |= zIsEmpty6 ? 16777216L : 8388608L;
            }
            i18 = zIsEmpty6 ? 8 : 0;
        } else {
            i18 = 0;
        }
        long j24 = j14 & 1081344;
        Spanned spannedFromHtml4 = null;
        if (j24 != 0) {
            zIsEmpty = TextUtils.isEmpty(str9);
            if (j24 != 0) {
                if (zIsEmpty) {
                    j14 |= 268435456;
                    j12 |= 1048832;
                } else {
                    j14 |= 134217728;
                    j12 |= 524416;
                }
            }
            Drawable drawableM810f2 = zIsEmpty ? C0433a.m810f(this.f71344e0.getContext(), R.drawable.power_swoosh_super_hero_legibility_gradient) : null;
            drawableM810f = zIsEmpty ? C0433a.m810f(this.f71345f0.getContext(), R.drawable.super_hero_editorial_spotlight_legibility_gradient) : null;
            drawable = drawableM810f2;
        } else {
            str4 = str4;
            drawable = null;
            drawableM810f = null;
            zIsEmpty = false;
        }
        long j25 = j14 & 1114112;
        if (j25 != 0) {
            z13 = str10 == null;
            boolean zIsEmpty7 = TextUtils.isEmpty(str10);
            if (j25 != 0) {
                j14 |= z13 ? 17592186044416L : 8796093022208L;
            }
            if ((j14 & 1114112) != 0) {
                j14 = zIsEmpty7 ? j14 | 288230376151711744L : j14 | 144115188075855872L;
            }
            i19 = zIsEmpty7 ? 8 : 0;
        } else {
            i19 = 0;
            z13 = false;
        }
        long j26 = j14 & 1179648;
        if (j26 != 0) {
            boolean zIsEmpty8 = TextUtils.isEmpty(str11);
            z14 = str11 == null;
            if (j26 != 0) {
                j12 |= zIsEmpty8 ? 4096L : 2048L;
            }
            if (j26 != 0) {
                j14 |= z14 ? 67108864L : 33554432L;
            }
            i20 = zIsEmpty8 ? 8 : 0;
        } else {
            i20 = 0;
            z14 = false;
        }
        if ((j14 & 1049088) != 0) {
            int iM11677p2 = z12 ? ViewDataBinding.m11677p(this.f71340a0, R.color.white) : num2.intValue();
            int iM11677p3 = z12 ? ViewDataBinding.m11677p(this.f71348i0, R.color.white) : num2.intValue();
            int iM11677p4 = z12 ? ViewDataBinding.m11677p(this.f71349j0, R.color.white) : num2.intValue();
            int iM11677p5 = z12 ? ViewDataBinding.m11677p(this.f71339Z, R.color.white) : num2.intValue();
            iM11677p = z12 ? ViewDataBinding.m11677p(this.f71341b0, R.color.white) : num2.intValue();
            int iM19325e = C15493F.m19325e(0.5f, iM11677p4);
            int i30 = i20;
            i24 = iM11677p4;
            i22 = iM11677p5;
            i21 = i30;
            i26 = iM19325e;
            i25 = iM11677p2;
            i23 = iM11677p3;
        } else {
            i21 = i20;
            iM11677p = 0;
            i22 = 0;
            i23 = 0;
            i24 = 0;
            i25 = 0;
            i26 = 0;
        }
        long j27 = j14 & 4294967296L;
        if (j27 != 0) {
            boolean zIsEmpty9 = TextUtils.isEmpty(str);
            z15 = !zIsEmpty9;
            if (j27 != 0) {
                j14 = !zIsEmpty9 ? j14 | 4398046511104L : j14 | 2199023255552L;
            }
        } else {
            z15 = false;
        }
        if (((j14 & 9007199254740992L) == 0 && (j12 & 65536) == 0) || (j12 & 65536) == 0) {
            z16 = false;
        } else {
            boolean zIsEmpty10 = TextUtils.isEmpty(str5);
            if ((j14 & 1048832) != 0) {
                if (zIsEmpty10) {
                    j14 |= 1152921504606846976L;
                    j12 |= 262144;
                } else {
                    j14 |= 576460752303423488L;
                    j12 |= 131072;
                }
            }
            z16 = !zIsEmpty10;
            if ((j12 & 65536) != 0) {
                j14 = !zIsEmpty10 ? j14 | 4503599627370496L : j14 | 2251799813685248L;
            }
        }
        Integer numValueOf = (j14 & 134217728) != 0 ? Integer.valueOf(C15493F.m19335o(str9)) : null;
        if ((j14 & 1179648) != 0) {
            spannedFromHtml = Html.fromHtml(z14 ? "" : str11);
        } else {
            spannedFromHtml = null;
        }
        if ((j14 & 1081344) != 0) {
            if (zIsEmpty) {
                numValueOf = null;
            }
            num = numValueOf;
        } else {
            num = null;
        }
        long j28 = j14 & 1048584;
        if (j28 != 0) {
            spannedFromHtml2 = Html.fromHtml(z10 ? "" : str2);
        } else {
            spannedFromHtml2 = null;
        }
        if ((j14 & 1114112) != 0) {
            spannedFromHtml3 = Html.fromHtml(z13 ? "" : str10);
        } else {
            spannedFromHtml3 = null;
        }
        if ((j14 & 1048832) != 0) {
            if (z11) {
                str5 = "";
            }
            spannedFromHtml4 = Html.fromHtml(str5);
        }
        int i31 = iM19335o;
        Spanned spanned = spannedFromHtml4;
        if ((j14 & 2251799813685248L) != 0) {
            boolean zIsEmpty11 = TextUtils.isEmpty(str2);
            if (j28 != 0) {
                if (zIsEmpty11) {
                    j14 |= 70368744177664L;
                    j12 |= 4;
                } else {
                    j14 |= 35184372088832L;
                    j12 |= 2;
                }
            }
            z17 = !zIsEmpty11;
        } else {
            z17 = false;
        }
        if ((j14 & 2199023255552L) != 0) {
            boolean zIsEmpty12 = TextUtils.isEmpty(str6);
            if ((j14 & 1049600) != 0) {
                j14 = zIsEmpty12 ? j14 | 72058693549555712L : j14 | 36029346774777856L;
            }
            z18 = !zIsEmpty12;
        } else {
            z18 = false;
        }
        long j29 = j14 & 4294967296L;
        if (j29 != 0) {
            if (z15) {
                z18 = true;
            }
            if (j29 != 0) {
                j14 = z18 ? j14 | 1125899906842624L : j14 | 562949953421312L;
            }
        } else {
            z18 = false;
        }
        if ((j12 & 65536) == 0) {
            z17 = false;
        } else if (z16) {
            z17 = true;
        }
        if ((j14 & 1048856) != 0) {
            if (!z21) {
                z17 = false;
            }
            i27 = z17 ? 0 : 8;
        } else {
            i27 = 0;
        }
        boolean z25 = (j14 & 562949953421312L) != 0 ? !TextUtils.isEmpty(str11) : false;
        long j30 = j14 & 4294967296L;
        if (j30 != 0) {
            if (z18) {
                z25 = true;
            }
            if (j30 != 0) {
                j14 = z25 ? j14 | 274877906944L : j14 | 137438953472L;
            }
        } else {
            z25 = false;
        }
        if ((j14 & 137438953472L) != 0) {
            boolean zIsEmpty13 = TextUtils.isEmpty(str10);
            if ((j14 & 1114112) != 0) {
                j14 = zIsEmpty13 ? j14 | 288230376151711744L : j14 | 144115188075855872L;
            }
            z19 = !zIsEmpty13;
        } else {
            z19 = false;
        }
        long j31 = j14;
        if ((j31 & 4294967296L) == 0) {
            z23 = false;
        } else if (!z25) {
            z23 = z19;
        }
        long j32 = j31 & 1246228;
        if (j32 != 0) {
            if (z21 == 0) {
                z23 = false;
            }
            i28 = z23 ? 0 : 8;
        } else {
            i28 = 0;
        }
        if ((j31 & 1049088) != 0) {
            this.f71339Z.setTextColor(i22);
            this.f71340a0.setTextColor(i25);
            this.f71341b0.setTextColor(iM11677p);
            this.f71348i0.setTextColor(i23);
            this.f71349j0.setTextColor(i24);
            this.f71349j0.setExplicitBadgeColor(Integer.valueOf(i26));
        }
        if ((j31 & 1114112) != 0) {
            C2177e.m3548a(this.f71339Z, spannedFromHtml3);
            this.f71339Z.setVisibility(i19);
        }
        if ((j31 & 1048584) != 0) {
            C2177e.m3548a(this.f71340a0, spannedFromHtml2);
            this.f71340a0.setVisibility(i11);
            this.f71341b0.setMaxLines(i12);
        }
        if ((j31 & 1048832) != 0) {
            this.f71340a0.setMaxLines(i14);
            C2177e.m3548a(this.f71341b0, spanned);
            this.f71341b0.setVisibility(i15);
        }
        if ((j31 & 1048580) != 0) {
            C2177e.m3548a(this.f71342c0, str);
        }
        if ((j31 & 1052672) != 0) {
            this.f71342c0.setVisibility(i17);
        }
        if ((j31 & 1048608) != 0) {
            this.f71343d0.setBackground(new ColorDrawable(i31));
            this.f71347h0.setCardBackgroundColor(i31);
        }
        if ((j31 & 1048576) != 0) {
            this.f71343d0.setDefaultBackgroundVisible(false);
        }
        if ((j31 & 1835136) != 0) {
            C21972G0.m28623n((InterfaceC22696w0) this.f31023k, this.f71343d0, str4, null, null, false, EnumC19326a.SPECIFIC_RECTANGLE, EnumC12444i0.SQUARE, num3, iM11674e0, false);
        }
        if ((j31 & 1081344) != 0) {
            this.f71344e0.setBackground(drawable);
            View view = this.f71344e0;
            Integer num5 = num;
            C22193T1.m28779q(view, Integer.valueOf(ViewDataBinding.m11677p(view, android.R.color.transparent)), num5);
            this.f71345f0.setBackground(drawableM810f);
            View view2 = this.f71345f0;
            C22193T1.m28779q(view2, num5, Integer.valueOf(ViewDataBinding.m11677p(view2, android.R.color.transparent)));
        }
        if (j32 != 0) {
            this.f71344e0.setVisibility(i28);
        }
        if ((j31 & 1048856) != 0) {
            this.f71345f0.setVisibility(i27);
        }
        if ((j31 & 1048640) != 0) {
            this.f71346g0.setVisibility(i13);
        }
        if ((j31 & 1056768) != 0) {
            this.f71431F0.mo28736q0(list);
        }
        if ((j31 & 1049600) != 0) {
            if (ViewDataBinding.f31006L >= 11) {
                this.f71348i0.setAlpha(f11);
            }
            charSequence = str6;
            C2177e.m3548a(this.f71349j0, charSequence);
            this.f71349j0.setVisibility(i10);
        } else {
            charSequence = str6;
        }
        if ((j31 & 1179648) != 0) {
            C2177e.m3548a(this.f71348i0, spannedFromHtml);
            this.f71348i0.setVisibility(i21);
        }
        if ((j31 & 1049602) != 0) {
            C22193T1.m28764b(this.f71349j0, z20, charSequence);
        }
        if ((j31 & 1064960) != 0) {
            this.f71350k0.mo28585o0(str8);
            this.f71350k0.f31017d.setVisibility(i18);
        }
        if ((j31 & 1050624) != 0) {
            this.f71351l0.setVisibility(i16);
        }
        this.f71431F0.m11692m();
        this.f71350k0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            if (this.f71432G0 == 0 && this.f71433H0 == 0) {
                return this.f71431F0.mo11696v() || this.f71350k0.mo11696v();
            }
            return true;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71432G0 = 1048576L;
            this.f71433H0 = 0L;
        }
        this.f71431F0.mo11697x();
        this.f71350k0.mo11697x();
        m11684b0();
    }
}
