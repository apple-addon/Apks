package p829q8;

import ai.C8544u;
import android.graphics.drawable.ColorDrawable;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.TextureView;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15493F;
import com.google.android.material.card.MaterialCardView;
import java.util.List;
import p173I2.C2177e;
import p709j7.EnumC19326a;

/* JADX INFO: renamed from: q8.Ab */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21881Ab extends AbstractC22758zb {

    /* JADX INFO: renamed from: B0 */
    public static final ViewDataBinding.C8869f f71272B0;

    /* JADX INFO: renamed from: C0 */
    public static final SparseIntArray f71273C0;

    /* JADX INFO: renamed from: A0 */
    public long f71274A0;

    /* JADX INFO: renamed from: z0 */
    public final AbstractC22171Rd f71275z0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(18);
        f71272B0 = c8869f;
        c8869f.m11700a(1, new String[]{"social_badges", "entitled_upcoming_badge"}, new int[]{10, 11}, new int[]{R.layout.social_badges, R.layout.entitled_upcoming_badge});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71273C0 = sparseIntArray;
        sparseIntArray.put(R.id.live_badge, 9);
        sparseIntArray.put(R.id.card_aspect_ratio, 12);
        sparseIntArray.put(R.id.top_guideline, 13);
        sparseIntArray.put(R.id.bottom_guideline, 14);
        sparseIntArray.put(R.id.start_guideline, 15);
        sparseIntArray.put(R.id.end_guideline, 16);
        sparseIntArray.put(R.id.badging_barrier_top, 17);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C21881Ab(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 18, f71272B0, f71273C0);
        View view2 = (View) objArrM11671C[12];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM11671C[1];
        CustomTextView customTextView = (CustomTextView) objArrM11671C[8];
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[5];
        CustomImageView customImageView = (CustomImageView) objArrM11671C[3];
        MaterialCardView materialCardView = (MaterialCardView) objArrM11671C[2];
        View view3 = (View) objArrM11671C[9];
        MaterialCardView materialCardView2 = (MaterialCardView) objArrM11671C[0];
        CustomTextView customTextView3 = (CustomTextView) objArrM11671C[7];
        CustomTextView customTextView4 = (CustomTextView) objArrM11671C[6];
        super(interfaceC8877f, view, view2, constraintLayout, customTextView, customTextView2, customImageView, materialCardView, view3, materialCardView2, customTextView3, customTextView4, (AbstractC21924D3) objArrM11671C[11], (TextureView) objArrM11671C[4]);
        this.f71274A0 = -1L;
        this.f75765Y.setTag(null);
        this.f75766Z.setTag(null);
        this.f75767a0.setTag(null);
        this.f75768b0.setTag(null);
        this.f75769c0.setTag(null);
        AbstractC22171Rd abstractC22171Rd = (AbstractC22171Rd) objArrM11671C[10];
        this.f71275z0 = abstractC22171Rd;
        if (abstractC22171Rd != null) {
            abstractC22171Rd.f31024l = this;
        }
        this.f75771e0.setTag(null);
        this.f75772f0.setTag(null);
        this.f75773g0.setTag(null);
        AbstractC21924D3 abstractC21924D3 = this.f75774h0;
        if (abstractC21924D3 != null) {
            abstractC21924D3.f31024l = this;
        }
        this.f75775i0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f71274A0 |= 1;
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
            this.f71274A0 |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: g0 */
    public final void mo11685g0(InterfaceC9131C interfaceC9131C) {
        super.mo11685g0(interfaceC9131C);
        this.f71275z0.mo11685g0(interfaceC9131C);
        this.f75774h0.mo11685g0(interfaceC9131C);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (72 == i10) {
            this.f75780n0 = (String) obj;
            synchronized (this) {
                this.f71274A0 |= 4;
            }
            notifyPropertyChanged(72);
            m11684b0();
            return true;
        }
        if (460 == i10) {
            this.f75782p0 = (String) obj;
            synchronized (this) {
                this.f71274A0 |= 8;
            }
            notifyPropertyChanged(C13449BR.videoAssetUrl);
            m11684b0();
            return true;
        }
        if (223 == i10) {
            this.f75786t0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71274A0 |= 16;
            }
            notifyPropertyChanged(C13449BR.isExplicit);
            m11684b0();
            return true;
        }
        if (136 == i10) {
            this.f75776j0 = (String) obj;
            synchronized (this) {
                this.f71274A0 |= 32;
            }
            notifyPropertyChanged(C13449BR.explanation);
            m11684b0();
            return true;
        }
        if (222 == i10) {
            this.f75788v0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71274A0 |= 64;
            }
            notifyPropertyChanged(C13449BR.isExplanationVisible);
            m11684b0();
            return true;
        }
        if (209 == i10) {
            this.f75779m0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71274A0 |= 128;
            }
            notifyPropertyChanged(C13449BR.isCloudIdUniversal);
            m11684b0();
            return true;
        }
        if (41 == i10) {
            this.f75791y0 = (List) obj;
            synchronized (this) {
                this.f71274A0 |= 256;
            }
            notifyPropertyChanged(41);
            m11684b0();
            return true;
        }
        if (26 == i10) {
            this.f75781o0 = (String) obj;
            synchronized (this) {
                this.f71274A0 |= 512;
            }
            notifyPropertyChanged(26);
            m11684b0();
            return true;
        }
        if (454 == i10) {
            this.f75790x0 = (String) obj;
            synchronized (this) {
                this.f71274A0 |= 1024;
            }
            notifyPropertyChanged(C13449BR.upcomingTime);
            m11684b0();
            return true;
        }
        if (236 == i10) {
            this.f75789w0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71274A0 |= 2048;
            }
            notifyPropertyChanged(C13449BR.isLive);
            m11684b0();
            return true;
        }
        if (80 == i10) {
            this.f75778l0 = (String) obj;
            synchronized (this) {
                this.f71274A0 |= 4096;
            }
            notifyPropertyChanged(80);
            m11684b0();
            return true;
        }
        if (108 == i10) {
            this.f75785s0 = (String) obj;
            synchronized (this) {
                this.f71274A0 |= 8192;
            }
            notifyPropertyChanged(108);
            m11684b0();
            return true;
        }
        if (424 == i10) {
            this.f75784r0 = (String) obj;
            synchronized (this) {
                this.f71274A0 |= 16384;
            }
            notifyPropertyChanged(C13449BR.subtitle);
            m11684b0();
            return true;
        }
        if (131 == i10) {
            this.f75787u0 = (Integer) obj;
            synchronized (this) {
                this.f71274A0 |= 32768;
            }
            notifyPropertyChanged(131);
            m11684b0();
            return true;
        }
        if (441 == i10) {
            this.f75783q0 = (String) obj;
            synchronized (this) {
                this.f71274A0 |= 65536;
            }
            notifyPropertyChanged(C13449BR.title);
            m11684b0();
            return true;
        }
        if (191 != i10) {
            return false;
        }
        AbstractC9138H<String[]> abstractC9138H = (AbstractC9138H) obj;
        m11693m0(1, abstractC9138H);
        this.f75777k0 = abstractC9138H;
        synchronized (this) {
            this.f71274A0 |= 2;
        }
        notifyPropertyChanged(C13449BR.imageUrls);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0067 A[PHI: r18
      0x0067: PHI (r18v1 long) = (r18v0 long), (r18v22 long) binds: [B:11:0x004c, B:18:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x00b0  */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        int i11;
        int iM11677p;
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
            j10 = this.f71274A0;
            this.f71274A0 = 0L;
        }
        String str2 = this.f75780n0;
        String str3 = this.f75782p0;
        boolean z15 = this.f75786t0;
        String str4 = this.f75776j0;
        boolean z16 = this.f75788v0;
        boolean z17 = this.f75779m0;
        List<C8544u<String, String, String>> list = this.f75791y0;
        String str5 = this.f75781o0;
        String str6 = this.f75790x0;
        boolean z18 = this.f75789w0;
        String str7 = this.f75778l0;
        String str8 = this.f75785s0;
        String str9 = this.f75784r0;
        Integer num = this.f75787u0;
        String str10 = this.f75783q0;
        long j12 = j10;
        AbstractC9138H<String[]> abstractC9138H = this.f75777k0;
        int iM19335o = (j12 & 131076) != 0 ? C15493F.m19335o(str2) : 0;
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
                    customTextView = this.f75772f0;
                } else {
                    customTextView = this.f75772f0;
                    i19 = R.color.white_alpha_80;
                }
                iM11677p = ViewDataBinding.m11677p(customTextView, i19);
                i11 = i20;
            } else {
                str8 = str8;
                i11 = 0;
                iM11677p = 0;
            }
        } else {
            str8 = str8;
            i11 = 0;
            iM11677p = 0;
        }
        long j16 = j12 & 134208;
        if (j16 != 0 && j16 != 0) {
            j12 = z16 ? j12 | 33554432 : j12 | 16777216;
        }
        long j17 = j12 & 168066;
        String str11 = null;
        if (j17 != 0) {
            int iM11674e0 = ViewDataBinding.m11674e0(num);
            String[] value = abstractC9138H != null ? abstractC9138H.getValue() : null;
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
            i12 = iM11674e0;
            j11 = j12;
        } else {
            j11 = j12;
            strArr = null;
            z10 = false;
            i12 = 0;
            z11 = false;
        }
        int iM19335o2 = (j11 & 131584) != 0 ? C15493F.m19335o(str5) : 0;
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
        String str12 = ((j11 & 8796093022208L) == 0 || strArr == null) ? null : (String) ViewDataBinding.m11678r(strArr);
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
            C2177e.m3548a(this.f75766Z, spannedFromHtml2);
            this.f75766Z.setVisibility(i15);
        }
        if ((j24 & 131104) != 0) {
            C2177e.m3548a(this.f75767a0, str4);
        }
        if ((j24 & 134208) != 0) {
            this.f75767a0.setVisibility(i17);
        }
        if ((j24 & 131584) != 0) {
            this.f75768b0.setBackground(new ColorDrawable(iM19335o2));
            this.f75769c0.setCardBackgroundColor(iM19335o2);
        }
        if ((j24 & 131072) != 0) {
            this.f75768b0.setDefaultBackgroundVisible(false);
            CustomTextView customTextView2 = this.f75773g0;
            customTextView2.setExplicitBadgeColor(Integer.valueOf(C15493F.m19325e(0.5f, ViewDataBinding.m11677p(customTextView2, R.color.white))));
            if (ViewDataBinding.f31006L >= 21) {
                View view = this.f75770d0;
                view.setElevation(view.getResources().getDimension(R.dimen.power_swoosh_inset_art_shadow_elevation));
                this.f71275z0.f31017d.setElevation(this.f31017d.getResources().getDimension(R.dimen.power_swoosh_inset_art_shadow_elevation));
                this.f75774h0.f31017d.setElevation(this.f31017d.getResources().getDimension(R.dimen.power_swoosh_inset_art_shadow_elevation));
            }
        }
        if ((j24 & 168066) != 0) {
            str = str6;
            i18 = i13;
            C21972G0.m28623n((InterfaceC22696w0) this.f31023k, this.f75768b0, str11, strArr2, str7, z17, EnumC19326a.SPECIFIC_RECTANGLE, EnumC12444i0.SQUARE, null, i12, false);
        } else {
            str = str6;
            i18 = i13;
        }
        if ((j24 & 133120) != 0) {
            this.f75770d0.setVisibility(i14);
        }
        if ((j24 & 131328) != 0) {
            this.f71275z0.mo28736q0(list);
        }
        if ((j24 & 131076) != 0) {
            this.f75771e0.setCardBackgroundColor(iM19335o);
        }
        if ((j24 & 196608) != 0) {
            this.f75772f0.setTextColor(iM11677p);
            C2177e.m3548a(this.f75773g0, str10);
            this.f75773g0.setVisibility(i11);
        }
        if ((j24 & 147456) != 0) {
            C2177e.m3548a(this.f75772f0, spannedFromHtml);
            this.f75772f0.setVisibility(i16);
        }
        if ((j24 & 196624) != 0) {
            C22193T1.m28764b(this.f75773g0, z15, str10);
        }
        if ((j24 & 132096) != 0) {
            this.f75774h0.mo28585o0(str);
            this.f75774h0.f31017d.setVisibility(i18);
        }
        if ((j24 & 131080) != 0) {
            this.f75775i0.setVisibility(i10);
        }
        this.f71275z0.m11692m();
        this.f75774h0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f71274A0 != 0) {
                    return true;
                }
                return this.f71275z0.mo11696v() || this.f75774h0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71274A0 = 131072L;
        }
        this.f71275z0.mo11697x();
        this.f75774h0.mo11697x();
        m11684b0();
    }
}
