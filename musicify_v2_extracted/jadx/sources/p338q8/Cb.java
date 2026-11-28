package p338q8;

import Bj.a;
import I2.e;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.TextureView;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.F;
import com.google.android.material.card.MaterialCardView;
import java.util.List;
import p020ai.u;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Cb extends Bb {

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public static final ViewDataBinding.f f69721I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public static final SparseIntArray f69722J0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public final Rd f69723F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public long f69724G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public long f69725H0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(20);
        f69721I0 = fVar;
        fVar.a(1, new String[]{"social_badges", "entitled_upcoming_badge"}, new int[]{13, 14}, new int[]{R.layout.social_badges, R.layout.entitled_upcoming_badge});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f69722J0 = sparseIntArray;
        sparseIntArray.put(R.id.live_badge, 12);
        sparseIntArray.put(R.id.card_aspect_ratio, 15);
        sparseIntArray.put(R.id.bottom_guideline, 16);
        sparseIntArray.put(R.id.start_guideline, 17);
        sparseIntArray.put(R.id.end_guideline, 18);
        sparseIntArray.put(R.id.badging_barrier_top, 19);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Cb(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 20, f69721I0, f69722J0);
        View view2 = (View) objArrC[15];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrC[1];
        CustomTextView customTextView = (CustomTextView) objArrC[11];
        CustomTextView customTextView2 = (CustomTextView) objArrC[7];
        CustomTextView customTextView3 = (CustomTextView) objArrC[6];
        CustomTextView customTextView4 = (CustomTextView) objArrC[8];
        CustomImageView customImageView = (CustomImageView) objArrC[2];
        View view3 = (View) objArrC[5];
        View view4 = (View) objArrC[4];
        View view5 = (View) objArrC[12];
        MaterialCardView materialCardView = (MaterialCardView) objArrC[0];
        super(fVar, view, view2, constraintLayout, customTextView, customTextView2, customTextView3, customTextView4, customImageView, view3, view4, view5, materialCardView, (CustomTextView) objArrC[10], (CustomTextView) objArrC[9], (D3) objArrC[14], (TextureView) objArrC[3]);
        this.f69724G0 = -1L;
        this.f69725H0 = -1L;
        this.f69630Y.setTag(null);
        this.f69631Z.setTag(null);
        this.f69632a0.setTag(null);
        this.f69633b0.setTag(null);
        this.f69634c0.setTag(null);
        this.f69635d0.setTag(null);
        this.f69636e0.setTag(null);
        this.f69637f0.setTag(null);
        Rd rd2 = (Rd) objArrC[13];
        this.f69723F0 = rd2;
        if (rd2 != null) {
            rd2.l = this;
        }
        this.f69639h0.setTag(null);
        this.f69640i0.setTag(null);
        this.f69641j0.setTag(null);
        D3 d10 = this.f69642k0;
        if (d10 != null) {
            d10.l = this;
        }
        this.f69643l0.setTag(null);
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
            this.f69724G0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (223 == i10) {
            this.f69653v0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f69724G0 |= 2;
            }
            notifyPropertyChanged(BR.isExplicit);
            b0();
            return true;
        }
        if (136 == i10) {
            this.f69644m0 = (String) obj;
            synchronized (this) {
                this.f69724G0 |= 4;
            }
            notifyPropertyChanged(BR.explanation);
            b0();
            return true;
        }
        if (411 == i10) {
            this.f69649r0 = (String) obj;
            synchronized (this) {
                this.f69724G0 |= 8;
            }
            notifyPropertyChanged(BR.spotlightSubtitle);
            b0();
            return true;
        }
        if (113 == i10) {
            this.f69657z0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f69724G0 |= 16;
            }
            notifyPropertyChanged(113);
            b0();
            return true;
        }
        if (26 == i10) {
            this.f69646o0 = (String) obj;
            synchronized (this) {
                this.f69724G0 |= 32;
            }
            notifyPropertyChanged(26);
            b0();
            return true;
        }
        if (236 == i10) {
            this.f69625B0 = (Boolean) obj;
            synchronized (this) {
                this.f69724G0 |= 64;
            }
            notifyPropertyChanged(BR.isLive);
            b0();
            return true;
        }
        if (190 == i10) {
            this.f69645n0 = (String) obj;
            synchronized (this) {
                this.f69724G0 |= 128;
            }
            notifyPropertyChanged(BR.imageUrl);
            b0();
            return true;
        }
        if (412 == i10) {
            this.f69648q0 = (String) obj;
            synchronized (this) {
                this.f69724G0 |= 256;
            }
            notifyPropertyChanged(BR.spotlightTitle);
            b0();
            return true;
        }
        if (432 == i10) {
            this.f69654w0 = (Integer) obj;
            synchronized (this) {
                this.f69724G0 |= 512;
            }
            notifyPropertyChanged(BR.textColorOverride);
            b0();
            return true;
        }
        if (441 == i10) {
            this.f69650s0 = (String) obj;
            synchronized (this) {
                this.f69724G0 |= 1024;
            }
            notifyPropertyChanged(BR.title);
            b0();
            return true;
        }
        if (460 == i10) {
            this.f69647p0 = (String) obj;
            synchronized (this) {
                this.f69724G0 |= 2048;
            }
            notifyPropertyChanged(BR.videoAssetUrl);
            b0();
            return true;
        }
        if (222 == i10) {
            this.f69656y0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f69724G0 |= 4096;
            }
            notifyPropertyChanged(BR.isExplanationVisible);
            b0();
            return true;
        }
        if (41 == i10) {
            this.f69628E0 = (List) obj;
            synchronized (this) {
                this.f69724G0 |= 8192;
            }
            notifyPropertyChanged(41);
            b0();
            return true;
        }
        if (454 == i10) {
            this.f69627D0 = (String) obj;
            synchronized (this) {
                this.f69724G0 |= 16384;
            }
            notifyPropertyChanged(BR.upcomingTime);
            b0();
            return true;
        }
        if (153 == i10) {
            this.f69624A0 = (String) obj;
            synchronized (this) {
                this.f69724G0 |= 32768;
            }
            notifyPropertyChanged(BR.gradientColorOverride);
            b0();
            return true;
        }
        if (108 == i10) {
            this.f69652u0 = (String) obj;
            synchronized (this) {
                this.f69724G0 |= 65536;
            }
            notifyPropertyChanged(108);
            b0();
            return true;
        }
        if (424 == i10) {
            this.f69651t0 = (String) obj;
            synchronized (this) {
                this.f69724G0 |= 131072;
            }
            notifyPropertyChanged(BR.subtitle);
            b0();
            return true;
        }
        if (323 == i10) {
            this.f69626C0 = (Integer) obj;
            synchronized (this) {
                this.f69724G0 |= 262144;
            }
            notifyPropertyChanged(323);
            b0();
            return true;
        }
        if (131 != i10) {
            return false;
        }
        this.f69655x0 = (Integer) obj;
        synchronized (this) {
            this.f69724G0 |= 524288;
        }
        notifyPropertyChanged(131);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0085  */
    /* JADX WARN: Code duplicated, block: B:75:0x0158 A[PHI: r51
      0x0158: PHI (r51v3 long) = (r51v2 long), (r51v29 long) binds: [B:65:0x0140, B:72:0x0152] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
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
        Drawable drawableF;
        boolean zIsEmpty;
        int i19;
        boolean z13;
        int i20;
        boolean z14;
        int i21;
        int iP;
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
            j10 = this.f69724G0;
            this.f69724G0 = 0L;
            j11 = this.f69725H0;
            this.f69725H0 = 0L;
        }
        boolean z20 = this.f69653v0;
        String str = this.f69644m0;
        String str2 = this.f69649r0;
        boolean z21 = this.f69657z0;
        String str3 = this.f69646o0;
        Boolean bool = this.f69625B0;
        String str4 = this.f69645n0;
        String str5 = this.f69648q0;
        Integer num2 = this.f69654w0;
        String str6 = this.f69650s0;
        String str7 = this.f69647p0;
        long j14 = j10;
        boolean z22 = this.f69656y0;
        List<u<String, String, String>> list = this.f69628E0;
        String str8 = this.f69627D0;
        String str9 = this.f69624A0;
        String str10 = this.f69652u0;
        String str11 = this.f69651t0;
        Integer num3 = this.f69626C0;
        Integer num4 = this.f69655x0;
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
        int iO = (j14 & 1048608) != 0 ? F.o(str3) : 0;
        long j18 = j14 & 1048640;
        if (j18 != 0) {
            boolean zF0 = ViewDataBinding.f0(bool);
            if (j18 != 0) {
                j12 |= zF0 ? 16L : 8L;
            }
            if (zF0) {
                i13 = 0;
            } else {
                i13 = 8;
            }
        } else {
            i13 = 0;
        }
        int iE0 = (j14 & 1835136) != 0 ? ViewDataBinding.e0(num4) : 0;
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
            Drawable drawableF2 = zIsEmpty ? a.f(this.f69636e0.getContext(), R.drawable.power_swoosh_super_hero_legibility_gradient) : null;
            drawableF = zIsEmpty ? a.f(this.f69637f0.getContext(), R.drawable.super_hero_editorial_spotlight_legibility_gradient) : null;
            drawable = drawableF2;
        } else {
            str4 = str4;
            drawable = null;
            drawableF = null;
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
            int iP2 = z12 ? ViewDataBinding.p(this.f69632a0, R.color.white) : num2.intValue();
            int iP3 = z12 ? ViewDataBinding.p(this.f69640i0, R.color.white) : num2.intValue();
            int iP4 = z12 ? ViewDataBinding.p(this.f69641j0, R.color.white) : num2.intValue();
            int iP5 = z12 ? ViewDataBinding.p(this.f69631Z, R.color.white) : num2.intValue();
            iP = z12 ? ViewDataBinding.p(this.f69633b0, R.color.white) : num2.intValue();
            int iE = F.e(0.5f, iP4);
            int i30 = i20;
            i24 = iP4;
            i22 = iP5;
            i21 = i30;
            i26 = iE;
            i25 = iP2;
            i23 = iP3;
        } else {
            i21 = i20;
            iP = 0;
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
        Integer numValueOf = (j14 & 134217728) != 0 ? Integer.valueOf(F.o(str9)) : null;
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
        int i31 = iO;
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
            this.f69631Z.setTextColor(i22);
            this.f69632a0.setTextColor(i25);
            this.f69633b0.setTextColor(iP);
            this.f69640i0.setTextColor(i23);
            this.f69641j0.setTextColor(i24);
            this.f69641j0.setExplicitBadgeColor(Integer.valueOf(i26));
        }
        if ((j31 & 1114112) != 0) {
            e.a(this.f69631Z, spannedFromHtml3);
            this.f69631Z.setVisibility(i19);
        }
        if ((j31 & 1048584) != 0) {
            e.a(this.f69632a0, spannedFromHtml2);
            this.f69632a0.setVisibility(i11);
            this.f69633b0.setMaxLines(i12);
        }
        if ((j31 & 1048832) != 0) {
            this.f69632a0.setMaxLines(i14);
            e.a(this.f69633b0, spanned);
            this.f69633b0.setVisibility(i15);
        }
        if ((j31 & 1048580) != 0) {
            e.a(this.f69634c0, str);
        }
        if ((j31 & 1052672) != 0) {
            this.f69634c0.setVisibility(i17);
        }
        if ((j31 & 1048608) != 0) {
            this.f69635d0.setBackground(new ColorDrawable(i31));
            this.f69639h0.setCardBackgroundColor(i31);
        }
        if ((j31 & 1048576) != 0) {
            this.f69635d0.setDefaultBackgroundVisible(false);
        }
        if ((j31 & 1835136) != 0) {
            G0.n((InterfaceC6171w0) this.f30570k, this.f69635d0, str4, null, null, false, p199j7.a.SPECIFIC_RECTANGLE, EnumC3607i0.SQUARE, num3, iE0, false);
        }
        if ((j31 & 1081344) != 0) {
            this.f69636e0.setBackground(drawable);
            View view = this.f69636e0;
            Integer num5 = num;
            T1.q(view, Integer.valueOf(ViewDataBinding.p(view, android.R.color.transparent)), num5);
            this.f69637f0.setBackground(drawableF);
            View view2 = this.f69637f0;
            T1.q(view2, num5, Integer.valueOf(ViewDataBinding.p(view2, android.R.color.transparent)));
        }
        if (j32 != 0) {
            this.f69636e0.setVisibility(i28);
        }
        if ((j31 & 1048856) != 0) {
            this.f69637f0.setVisibility(i27);
        }
        if ((j31 & 1048640) != 0) {
            this.f69638g0.setVisibility(i13);
        }
        if ((j31 & 1056768) != 0) {
            this.f69723F0.q0(list);
        }
        if ((j31 & 1049600) != 0) {
            if (ViewDataBinding.f30553L >= 11) {
                this.f69640i0.setAlpha(f11);
            }
            charSequence = str6;
            e.a(this.f69641j0, charSequence);
            this.f69641j0.setVisibility(i10);
        } else {
            charSequence = str6;
        }
        if ((j31 & 1179648) != 0) {
            e.a(this.f69640i0, spannedFromHtml);
            this.f69640i0.setVisibility(i21);
        }
        if ((j31 & 1049602) != 0) {
            T1.b(this.f69641j0, z20, charSequence);
        }
        if ((j31 & 1064960) != 0) {
            this.f69642k0.o0(str8);
            this.f69642k0.f30564d.setVisibility(i18);
        }
        if ((j31 & 1050624) != 0) {
            this.f69643l0.setVisibility(i16);
        }
        this.f69723F0.m();
        this.f69642k0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            if (this.f69724G0 == 0 && this.f69725H0 == 0) {
                return this.f69723F0.v() || this.f69642k0.v();
            }
            return true;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f69724G0 = 1048576L;
            this.f69725H0 = 0L;
        }
        this.f69723F0.x();
        this.f69642k0.x();
        b0();
    }
}
