package p338q8;

import I2.e;
import android.graphics.drawable.ColorDrawable;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.TextureView;
import android.view.View;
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
import com.apple.android.music.utils.F;
import com.google.android.material.card.MaterialCardView;
import java.util.List;
import p020ai.u;
import p199j7.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Ab extends AbstractC6233zb {

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public static final ViewDataBinding.f f69564B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public static final SparseIntArray f69565C0;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public long f69566A0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final Rd f69567z0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(18);
        f69564B0 = fVar;
        fVar.a(1, new String[]{"social_badges", "entitled_upcoming_badge"}, new int[]{10, 11}, new int[]{R.layout.social_badges, R.layout.entitled_upcoming_badge});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f69565C0 = sparseIntArray;
        sparseIntArray.put(R.id.live_badge, 9);
        sparseIntArray.put(R.id.card_aspect_ratio, 12);
        sparseIntArray.put(R.id.top_guideline, 13);
        sparseIntArray.put(R.id.bottom_guideline, 14);
        sparseIntArray.put(R.id.start_guideline, 15);
        sparseIntArray.put(R.id.end_guideline, 16);
        sparseIntArray.put(R.id.badging_barrier_top, 17);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Ab(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 18, f69564B0, f69565C0);
        View view2 = (View) objArrC[12];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrC[1];
        CustomTextView customTextView = (CustomTextView) objArrC[8];
        CustomTextView customTextView2 = (CustomTextView) objArrC[5];
        CustomImageView customImageView = (CustomImageView) objArrC[3];
        MaterialCardView materialCardView = (MaterialCardView) objArrC[2];
        View view3 = (View) objArrC[9];
        MaterialCardView materialCardView2 = (MaterialCardView) objArrC[0];
        CustomTextView customTextView3 = (CustomTextView) objArrC[7];
        CustomTextView customTextView4 = (CustomTextView) objArrC[6];
        super(fVar, view, view2, constraintLayout, customTextView, customTextView2, customImageView, materialCardView, view3, materialCardView2, customTextView3, customTextView4, (D3) objArrC[11], (TextureView) objArrC[4]);
        this.f69566A0 = -1L;
        this.f74057Y.setTag(null);
        this.f74058Z.setTag(null);
        this.f74059a0.setTag(null);
        this.f74060b0.setTag(null);
        this.f74061c0.setTag(null);
        Rd rd2 = (Rd) objArrC[10];
        this.f69567z0 = rd2;
        if (rd2 != null) {
            rd2.l = this;
        }
        this.f74063e0.setTag(null);
        this.f74064f0.setTag(null);
        this.f74065g0.setTag(null);
        D3 d10 = this.f74066h0;
        if (d10 != null) {
            d10.l = this;
        }
        this.f74067i0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f69566A0 |= 1;
            }
            return true;
        }
        if (i10 != 1) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f69566A0 |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void g0(C c10) {
        super.g0(c10);
        this.f69567z0.g0(c10);
        this.f74066h0.g0(c10);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (72 == i10) {
            this.f74072n0 = (String) obj;
            synchronized (this) {
                this.f69566A0 |= 4;
            }
            notifyPropertyChanged(72);
            b0();
            return true;
        }
        if (460 == i10) {
            this.f74074p0 = (String) obj;
            synchronized (this) {
                this.f69566A0 |= 8;
            }
            notifyPropertyChanged(BR.videoAssetUrl);
            b0();
            return true;
        }
        if (223 == i10) {
            this.f74078t0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f69566A0 |= 16;
            }
            notifyPropertyChanged(BR.isExplicit);
            b0();
            return true;
        }
        if (136 == i10) {
            this.f74068j0 = (String) obj;
            synchronized (this) {
                this.f69566A0 |= 32;
            }
            notifyPropertyChanged(BR.explanation);
            b0();
            return true;
        }
        if (222 == i10) {
            this.f74080v0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f69566A0 |= 64;
            }
            notifyPropertyChanged(BR.isExplanationVisible);
            b0();
            return true;
        }
        if (209 == i10) {
            this.f74071m0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f69566A0 |= 128;
            }
            notifyPropertyChanged(BR.isCloudIdUniversal);
            b0();
            return true;
        }
        if (41 == i10) {
            this.f74083y0 = (List) obj;
            synchronized (this) {
                this.f69566A0 |= 256;
            }
            notifyPropertyChanged(41);
            b0();
            return true;
        }
        if (26 == i10) {
            this.f74073o0 = (String) obj;
            synchronized (this) {
                this.f69566A0 |= 512;
            }
            notifyPropertyChanged(26);
            b0();
            return true;
        }
        if (454 == i10) {
            this.f74082x0 = (String) obj;
            synchronized (this) {
                this.f69566A0 |= 1024;
            }
            notifyPropertyChanged(BR.upcomingTime);
            b0();
            return true;
        }
        if (236 == i10) {
            this.f74081w0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f69566A0 |= 2048;
            }
            notifyPropertyChanged(BR.isLive);
            b0();
            return true;
        }
        if (80 == i10) {
            this.f74070l0 = (String) obj;
            synchronized (this) {
                this.f69566A0 |= 4096;
            }
            notifyPropertyChanged(80);
            b0();
            return true;
        }
        if (108 == i10) {
            this.f74077s0 = (String) obj;
            synchronized (this) {
                this.f69566A0 |= 8192;
            }
            notifyPropertyChanged(108);
            b0();
            return true;
        }
        if (424 == i10) {
            this.f74076r0 = (String) obj;
            synchronized (this) {
                this.f69566A0 |= 16384;
            }
            notifyPropertyChanged(BR.subtitle);
            b0();
            return true;
        }
        if (131 == i10) {
            this.f74079u0 = (Integer) obj;
            synchronized (this) {
                this.f69566A0 |= 32768;
            }
            notifyPropertyChanged(131);
            b0();
            return true;
        }
        if (441 == i10) {
            this.f74075q0 = (String) obj;
            synchronized (this) {
                this.f69566A0 |= 65536;
            }
            notifyPropertyChanged(BR.title);
            b0();
            return true;
        }
        if (191 != i10) {
            return false;
        }
        H<String[]> h3 = (H) obj;
        m0(1, h3);
        this.f74069k0 = h3;
        synchronized (this) {
            this.f69566A0 |= 2;
        }
        notifyPropertyChanged(BR.imageUrls);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0067 A[PHI: r18
      0x0067: PHI (r18v1 long) = (r18v0 long), (r18v22 long) binds: [B:11:0x004c, B:18:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x00b0  */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        int i11;
        int iP;
        long j11;
        String[] strArr;
        boolean z10;
        int i12;
        boolean z11;
        int i13;
        boolean zIsEmpty;
        int i14;
        int i15;
        boolean z12;
        int i16;
        boolean z13;
        Spanned spannedFromHtml;
        boolean z14;
        Spanned spannedFromHtml2;
        int i17;
        String str;
        int i18;
        CustomTextView customTextView;
        synchronized (this) {
            j10 = this.f69566A0;
            this.f69566A0 = 0L;
        }
        String str2 = this.f74072n0;
        String str3 = this.f74074p0;
        boolean z15 = this.f74078t0;
        String str4 = this.f74068j0;
        boolean z16 = this.f74080v0;
        boolean z17 = this.f74071m0;
        List<u<String, String, String>> list = this.f74083y0;
        String str5 = this.f74073o0;
        String str6 = this.f74082x0;
        boolean z18 = this.f74081w0;
        String str7 = this.f74070l0;
        String str8 = this.f74077s0;
        String str9 = this.f74076r0;
        Integer num = this.f74079u0;
        String str10 = this.f74075q0;
        long j12 = j10;
        H<String[]> h3 = this.f74069k0;
        int iO = (j12 & 131076) != 0 ? F.o(str2) : 0;
        long j13 = j12 & 131080;
        if (j13 != 0) {
            boolean zIsEmpty2 = TextUtils.isEmpty(str3);
            if (j13 != 0) {
                j12 |= zIsEmpty2 ? 2147483648L : 1073741824L;
            }
            if (zIsEmpty2) {
                i10 = 8;
            } else {
                i10 = 0;
            }
        } else {
            i10 = 0;
        }
        long j14 = j12 & 196624;
        int i19 = R.color.white;
        if (j14 != 0) {
            long j15 = j12 & 196608;
            if (j15 != 0) {
                boolean zIsEmpty3 = TextUtils.isEmpty(str10);
                if (j15 != 0) {
                    j12 |= zIsEmpty3 ? 2748779069440L : 1374389534720L;
                }
                int i20 = zIsEmpty3 ? 8 : 0;
                if (zIsEmpty3) {
                    customTextView = this.f74064f0;
                } else {
                    customTextView = this.f74064f0;
                    i19 = R.color.white_alpha_80;
                }
                iP = ViewDataBinding.p(customTextView, i19);
                i11 = i20;
            } else {
                str8 = str8;
                i11 = 0;
                iP = 0;
            }
        } else {
            str8 = str8;
            i11 = 0;
            iP = 0;
        }
        long j16 = j12 & 134208;
        if (j16 != 0 && j16 != 0) {
            j12 = z16 ? j12 | 33554432 : j12 | 16777216;
        }
        long j17 = j12 & 168066;
        String str11 = null;
        if (j17 != 0) {
            int iE0 = ViewDataBinding.e0(num);
            String[] value = h3 != null ? h3.getValue() : null;
            int length = value != null ? value.length : 0;
            strArr = value;
            z11 = length == 1;
            z10 = length > 1;
            if (j17 != 0) {
                j12 = z11 ? j12 | 8796093022208L : j12 | 4398046511104L;
            }
            if ((j12 & 168066) != 0) {
                j12 |= z10 ? 524288L : 262144L;
            }
            i12 = iE0;
            j11 = j12;
        } else {
            j11 = j12;
            strArr = null;
            z10 = false;
            i12 = 0;
            z11 = false;
        }
        int iO2 = (j11 & 131584) != 0 ? F.o(str5) : 0;
        long j18 = j11 & 132096;
        if (j18 != 0) {
            zIsEmpty = TextUtils.isEmpty(str6);
            if (j18 != 0) {
                j11 = zIsEmpty ? j11 | 8388608 : j11 | 4194304;
            }
            i13 = zIsEmpty ? 8 : 0;
        } else {
            i13 = 0;
            zIsEmpty = false;
        }
        long j19 = j11 & 133120;
        if (j19 != 0) {
            if (j19 != 0) {
                j11 = z18 ? j11 | 34359738368L : j11 | 17179869184L;
            }
            i14 = z18 ? 0 : 8;
        } else {
            i14 = 0;
        }
        long j20 = j11 & 139264;
        if (j20 != 0) {
            z12 = str8 == null;
            boolean zIsEmpty4 = TextUtils.isEmpty(str8);
            if (j20 != 0) {
                j11 |= z12 ? 35184372088832L : 17592186044416L;
            }
            if ((j11 & 139264) != 0) {
                j11 |= zIsEmpty4 ? 2097152L : 1048576L;
            }
            i15 = zIsEmpty4 ? 8 : 0;
        } else {
            i15 = 0;
            z12 = false;
        }
        long j21 = j11 & 147456;
        if (j21 != 0) {
            z13 = str9 == null;
            boolean zIsEmpty5 = TextUtils.isEmpty(str9);
            if (j21 != 0) {
                j11 |= z13 ? 134217728L : 67108864L;
            }
            if ((j11 & 147456) != 0) {
                j11 |= zIsEmpty5 ? 137438953472L : 68719476736L;
            }
            i16 = zIsEmpty5 ? 8 : 0;
        } else {
            i16 = 0;
            z13 = false;
        }
        String[] strArr2 = ((j11 & 168066) == 0 || !z10) ? null : strArr;
        String str12 = ((j11 & 8796093022208L) == 0 || strArr == null) ? null : (String) ViewDataBinding.r(strArr);
        if ((j11 & 147456) != 0) {
            spannedFromHtml = Html.fromHtml(z13 ? "" : str9);
        } else {
            spannedFromHtml = null;
        }
        if ((j11 & 33554432) != 0) {
            if ((j11 & 133120) != 0) {
                j11 = z18 ? j11 | 34359738368L : j11 | 17179869184L;
            }
            z14 = !z18;
        } else {
            z14 = false;
        }
        if ((j11 & 139264) != 0) {
            if (z12) {
                str8 = "";
            }
            spannedFromHtml2 = Html.fromHtml(str8);
        } else {
            spannedFromHtml2 = null;
        }
        long j22 = j11 & 134208;
        if (j22 != 0) {
            if (!z16) {
                z14 = false;
            }
            if (j22 != 0) {
                j11 = z14 ? j11 | 8589934592L : j11 | 4294967296L;
            }
        } else {
            z14 = false;
        }
        if ((j11 & 168066) != 0 && z11) {
            str11 = str12;
        }
        if ((j11 & 8589934592L) != 0) {
            zIsEmpty = TextUtils.isEmpty(str6);
            if ((j11 & 132096) != 0) {
                j11 = zIsEmpty ? j11 | 8388608 : j11 | 4194304;
            }
        }
        long j23 = j11 & 134208;
        if (j23 != 0) {
            if (!z14) {
                zIsEmpty = false;
            }
            if (j23 != 0) {
                j11 |= zIsEmpty ? 536870912L : 268435456L;
            }
            i17 = zIsEmpty ? 0 : 8;
        } else {
            i17 = 0;
        }
        long j24 = j11;
        if ((j24 & 139264) != 0) {
            e.a(this.f74058Z, spannedFromHtml2);
            this.f74058Z.setVisibility(i15);
        }
        if ((j24 & 131104) != 0) {
            e.a(this.f74059a0, str4);
        }
        if ((j24 & 134208) != 0) {
            this.f74059a0.setVisibility(i17);
        }
        if ((j24 & 131584) != 0) {
            this.f74060b0.setBackground(new ColorDrawable(iO2));
            this.f74061c0.setCardBackgroundColor(iO2);
        }
        if ((j24 & 131072) != 0) {
            this.f74060b0.setDefaultBackgroundVisible(false);
            CustomTextView customTextView2 = this.f74065g0;
            customTextView2.setExplicitBadgeColor(Integer.valueOf(F.e(0.5f, ViewDataBinding.p(customTextView2, R.color.white))));
            if (ViewDataBinding.f30553L >= 21) {
                View view = this.f74062d0;
                view.setElevation(view.getResources().getDimension(R.dimen.power_swoosh_inset_art_shadow_elevation));
                this.f69567z0.f30564d.setElevation(this.f30564d.getResources().getDimension(R.dimen.power_swoosh_inset_art_shadow_elevation));
                this.f74066h0.f30564d.setElevation(this.f30564d.getResources().getDimension(R.dimen.power_swoosh_inset_art_shadow_elevation));
            }
        }
        if ((j24 & 168066) != 0) {
            str = str6;
            i18 = i13;
            G0.n((InterfaceC6171w0) this.f30570k, this.f74060b0, str11, strArr2, str7, z17, a.SPECIFIC_RECTANGLE, EnumC3607i0.SQUARE, null, i12, false);
        } else {
            str = str6;
            i18 = i13;
        }
        if ((j24 & 133120) != 0) {
            this.f74062d0.setVisibility(i14);
        }
        if ((j24 & 131328) != 0) {
            this.f69567z0.q0(list);
        }
        if ((j24 & 131076) != 0) {
            this.f74063e0.setCardBackgroundColor(iO);
        }
        if ((j24 & 196608) != 0) {
            this.f74064f0.setTextColor(iP);
            e.a(this.f74065g0, str10);
            this.f74065g0.setVisibility(i11);
        }
        if ((j24 & 147456) != 0) {
            e.a(this.f74064f0, spannedFromHtml);
            this.f74064f0.setVisibility(i16);
        }
        if ((j24 & 196624) != 0) {
            T1.b(this.f74065g0, z15, str10);
        }
        if ((j24 & 132096) != 0) {
            this.f74066h0.o0(str);
            this.f74066h0.f30564d.setVisibility(i18);
        }
        if ((j24 & 131080) != 0) {
            this.f74067i0.setVisibility(i10);
        }
        this.f69567z0.m();
        this.f74066h0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f69566A0 != 0) {
                    return true;
                }
                return this.f69567z0.v() || this.f74066h0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f69566A0 = 131072L;
        }
        this.f69567z0.x();
        this.f74066h0.x();
        b0();
    }
}
