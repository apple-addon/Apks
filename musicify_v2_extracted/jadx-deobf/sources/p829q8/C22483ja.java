package p829q8;

import ai.C8544u;
import android.graphics.drawable.ColorDrawable;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.TextureView;
import android.view.View;
import android.widget.ImageView;
import android.widget.Space;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15493F;
import com.google.android.material.card.MaterialCardView;
import java.util.List;
import p173I2.C2177e;
import p709j7.EnumC19326a;

/* JADX INFO: renamed from: q8.ja */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22483ja extends AbstractC22465ia {

    /* JADX INFO: renamed from: A0 */
    public static final ViewDataBinding.C8869f f74431A0;

    /* JADX INFO: renamed from: B0 */
    public static final SparseIntArray f74432B0;

    /* JADX INFO: renamed from: y0 */
    public final AbstractC22171Rd f74433y0;

    /* JADX INFO: renamed from: z0 */
    public long f74434z0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(17);
        f74431A0 = c8869f;
        c8869f.m11700a(6, new String[]{"social_badges"}, new int[]{14}, new int[]{R.layout.social_badges});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74432B0 = sparseIntArray;
        sparseIntArray.put(R.id.text_barrier, 15);
        sparseIntArray.put(R.id.fill_mask, 16);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22483ja(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 17, f74431A0, f74432B0);
        View view2 = (View) objArrM11671C[16];
        ImageView imageView = (ImageView) objArrM11671C[3];
        CustomImageView customImageView = (CustomImageView) objArrM11671C[8];
        CustomImageView customImageView2 = (CustomImageView) objArrM11671C[7];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM11671C[0];
        CustomTextView customTextView = (CustomTextView) objArrM11671C[2];
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[1];
        CustomTextView customTextView3 = (CustomTextView) objArrM11671C[12];
        CustomTextView customTextView4 = (CustomTextView) objArrM11671C[11];
        ImageView imageView2 = (ImageView) objArrM11671C[13];
        CustomTextView customTextView5 = (CustomTextView) objArrM11671C[10];
        MaterialCardView materialCardView = (MaterialCardView) objArrM11671C[5];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM11671C[6];
        super(interfaceC8877f, view, view2, imageView, customImageView, customImageView2, constraintLayout, customTextView, customTextView2, customTextView3, customTextView4, imageView2, customTextView5, materialCardView, constraintLayout2, (Space) objArrM11671C[4], (TextureView) objArrM11671C[9]);
        this.f74434z0 = -1L;
        AbstractC22171Rd abstractC22171Rd = (AbstractC22171Rd) objArrM11671C[14];
        this.f74433y0 = abstractC22171Rd;
        if (abstractC22171Rd != null) {
            abstractC22171Rd.f31024l = this;
        }
        this.f74319Y.setTag(null);
        this.f74320Z.setTag(null);
        this.f74321a0.setTag(null);
        this.f74322b0.setTag(null);
        this.f74323c0.setTag(null);
        this.f74324d0.setTag(null);
        this.f74325e0.setTag(null);
        this.f74326f0.setTag(null);
        this.f74327g0.setTag(null);
        this.f74328h0.setTag(null);
        this.f74329i0.setTag(null);
        this.f74330j0.setTag(null);
        this.f74331k0.setTag(null);
        this.f74332l0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (460 == i10) {
            this.f74337q0 = (String) obj;
            synchronized (this) {
                this.f74434z0 |= 1;
            }
            notifyPropertyChanged(C13449BR.videoAssetUrl);
            m11684b0();
            return true;
        }
        if (440 == i10) {
            this.f74338r0 = (String) obj;
            synchronized (this) {
                this.f74434z0 |= 2;
            }
            notifyPropertyChanged(C13449BR.timeCaption);
            m11684b0();
            return true;
        }
        if (41 == i10) {
            this.f74342v0 = (List) obj;
            synchronized (this) {
                this.f74434z0 |= 4;
            }
            notifyPropertyChanged(41);
            m11684b0();
            return true;
        }
        if (394 == i10) {
            this.f74339s0 = (String) obj;
            synchronized (this) {
                this.f74434z0 |= 8;
            }
            notifyPropertyChanged(394);
            m11684b0();
            return true;
        }
        if (26 == i10) {
            this.f74335o0 = (String) obj;
            synchronized (this) {
                this.f74434z0 |= 16;
            }
            notifyPropertyChanged(26);
            m11684b0();
            return true;
        }
        if (172 == i10) {
            this.f74344x0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f74434z0 |= 32;
            }
            notifyPropertyChanged(172);
            m11684b0();
            return true;
        }
        if (173 == i10) {
            this.f74343w0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f74434z0 |= 64;
            }
            notifyPropertyChanged(C13449BR.hideSchedule);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f74341u0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f74434z0 |= 128;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (190 == i10) {
            this.f74336p0 = (String) obj;
            synchronized (this) {
                this.f74434z0 |= 256;
            }
            notifyPropertyChanged(C13449BR.imageUrl);
            m11684b0();
            return true;
        }
        if (417 == i10) {
            this.f74333m0 = (String) obj;
            synchronized (this) {
                this.f74434z0 |= 512;
            }
            notifyPropertyChanged(C13449BR.stationTitle);
            m11684b0();
            return true;
        }
        if (416 == i10) {
            this.f74334n0 = (String) obj;
            synchronized (this) {
                this.f74434z0 |= 1024;
            }
            notifyPropertyChanged(C13449BR.stationSubTitle);
            m11684b0();
            return true;
        }
        if (384 != i10) {
            return false;
        }
        this.f74340t0 = (String) obj;
        synchronized (this) {
            this.f74434z0 |= 2048;
        }
        notifyPropertyChanged(C13449BR.showDescription);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0047 A[PHI: r2
      0x0047: PHI (r2v1 long) = (r2v0 long), (r2v23 long) binds: [B:7:0x002e, B:14:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:49:0x00a9 A[PHI: r2
      0x00a9: PHI (r2v5 long) = (r2v4 long), (r2v19 long) binds: [B:41:0x0090, B:47:0x00a4] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        boolean z10;
        boolean z11;
        int iM11677p;
        int i11;
        int i12;
        String str;
        String str2;
        int i13;
        boolean zIsEmpty;
        boolean z12;
        int i14;
        boolean zIsEmpty2;
        Spanned spannedFromHtml;
        int i15;
        int i16;
        int i17;
        synchronized (this) {
            j10 = this.f74434z0;
            this.f74434z0 = 0L;
        }
        String str3 = this.f74337q0;
        String str4 = this.f74338r0;
        List<C8544u<String, String, String>> list = this.f74342v0;
        String str5 = this.f74339s0;
        String str6 = this.f74335o0;
        boolean z13 = this.f74344x0;
        boolean z14 = this.f74343w0;
        int i18 = this.f74341u0;
        String str7 = this.f74336p0;
        String str8 = this.f74333m0;
        String str9 = this.f74334n0;
        String str10 = this.f74340t0;
        long j11 = j10 & 4097;
        if (j11 != 0) {
            boolean zIsEmpty3 = TextUtils.isEmpty(str3);
            if (j11 != 0) {
                j10 |= zIsEmpty3 ? 1048576L : 524288L;
            }
            if (zIsEmpty3) {
                i10 = 8;
            } else {
                i10 = 0;
            }
        } else {
            i10 = 0;
        }
        long j12 = j10 & 4098;
        if (j12 != 0) {
            z10 = str4 == null;
            if (j12 != 0) {
                j10 |= z10 ? 16384L : 8192L;
            }
        } else {
            z10 = false;
        }
        long j13 = j10 & 4112;
        if (j13 != 0) {
            iM11677p = C15493F.m19335o(str6);
            z11 = iM11677p != -1;
            if (j13 != 0) {
                j10 |= z11 ? 71303168L : 35651584L;
            }
        } else {
            z11 = false;
            iM11677p = 0;
        }
        long j14 = j10 & 4128;
        if (j14 == 0) {
            i11 = 0;
        } else {
            if (j14 != 0) {
                j10 |= z13 ? 17179869184L : 8589934592L;
            }
            if (z13) {
                i11 = 8;
            } else {
                i11 = 0;
            }
        }
        long j15 = j10 & 4160;
        if (j15 != 0) {
            if (j15 != 0) {
                j10 = z14 ? j10 | 16777216 : j10 | 8388608;
            }
            i12 = z14 ? 8 : 0;
        } else {
            i12 = 0;
        }
        Spanned spannedFromHtml2 = null;
        long j16 = j10;
        String string = (j10 & 4224) != 0 ? this.f74329i0.getResources().getString(R.string.ax_multiply_showcase_container_template, Integer.valueOf(i18)) : null;
        if ((j16 & 5696) != 0) {
            long j17 = j16 & 4608;
            if (j17 != 0) {
                String string2 = this.f74327g0.getResources().getString(R.string.ax_multiply_play_button_template, str8);
                z12 = str8 == null;
                String string3 = this.f74319Y.getResources().getString(R.string.ax_multiply_full_schedule_label_template, str8);
                if (j17 != 0) {
                    j16 |= z12 ? 68719476736L : 34359738368L;
                }
                str2 = string3;
                str = string2;
            } else {
                str = null;
                str2 = null;
                z12 = false;
            }
            zIsEmpty = TextUtils.isEmpty(str8);
            if ((j16 & 4608) != 0) {
                j16 |= zIsEmpty ? 65536L : 32768L;
            }
            if ((j16 & 5696) != 0) {
                j16 = zIsEmpty ? j16 | 4294967296L : j16 | 2147483648L;
            }
            if ((j16 & 4608) != 0) {
                i13 = zIsEmpty ? 8 : 0;
            } else {
                i13 = 0;
            }
        } else {
            str4 = str4;
            str = null;
            str2 = null;
            i13 = 0;
            zIsEmpty = false;
            z12 = false;
        }
        long j18 = j16 & 5120;
        if (j18 != 0) {
            zIsEmpty2 = TextUtils.isEmpty(str9);
            if (j18 != 0) {
                j16 |= !zIsEmpty2 ? 268435456L : 134217728L;
            }
            i14 = !zIsEmpty2 ? 0 : 8;
        } else {
            i14 = 0;
            zIsEmpty2 = false;
        }
        if ((j16 & 4098) != 0) {
            if (z10) {
                str4 = "";
            }
            spannedFromHtml = Html.fromHtml(str4);
        } else {
            spannedFromHtml = null;
        }
        if ((j16 & 4112) != 0) {
            int iM11677p2 = z11 != 0 ? iM11677p : ViewDataBinding.m11677p(this.f74321a0, R.color.artwork_background_color);
            if (!z11) {
                iM11677p = ViewDataBinding.m11677p(this.f74320Z, R.color.artwork_background_color);
            }
            i16 = iM11677p2;
            i15 = iM11677p;
        } else {
            i15 = 0;
            i16 = 0;
        }
        if ((j16 & 4294967296L) != 0) {
            zIsEmpty2 = TextUtils.isEmpty(str9);
        }
        if ((j16 & 4608) != 0) {
            spannedFromHtml2 = Html.fromHtml(z12 ? "" : str8);
        }
        Spanned spanned = spannedFromHtml2;
        long j19 = j16 & 5696;
        if (j19 != 0) {
            if (!zIsEmpty) {
                zIsEmpty2 = false;
            }
            if (j19 != 0) {
                j16 = zIsEmpty2 ? j16 | 1073741824 : j16 | 536870912;
            }
        } else {
            zIsEmpty2 = false;
        }
        if ((j16 & 1073741824) != 0 && (j16 & 4160) != 0) {
            j16 = z14 ? j16 | 16777216 : j16 | 8388608;
        }
        long j20 = j16 & 5696;
        if (j20 != 0) {
            if (!zIsEmpty2) {
                z14 = false;
            }
            if (j20 != 0) {
                j16 |= z14 ? 262144L : 131072L;
            }
            i17 = z14 ? 8 : 0;
        } else {
            i17 = 0;
        }
        int i19 = i17;
        if ((j16 & 4100) != 0) {
            this.f74433y0.mo28736q0(list);
        }
        if ((j16 & 4608) != 0) {
            if (ViewDataBinding.f31006L >= 4) {
                this.f74319Y.setContentDescription(str2);
                this.f74327g0.setContentDescription(str);
            }
            C2177e.m3548a(this.f74324d0, spanned);
            this.f74324d0.setVisibility(i13);
        }
        if ((j16 & 4160) != 0) {
            this.f74319Y.setVisibility(i12);
        }
        if ((j16 & 4112) != 0) {
            this.f74320Z.setBackground(new ColorDrawable(i15));
            this.f74321a0.setBackground(new ColorDrawable(i16));
        }
        if ((j16 & 4096) != 0) {
            this.f74320Z.setDefaultBackgroundVisible(false);
            this.f74321a0.setDefaultBackgroundVisible(false);
            this.f74321a0.setTranslationStyle(CustomImageView.EnumC11495d.POSITIVE_Y_BY_VIEW_HEIGHT);
        }
        if ((j16 & 4352) != 0) {
            InterfaceC22696w0 interfaceC22696w0 = (InterfaceC22696w0) this.f31023k;
            CustomImageView customImageView = this.f74320Z;
            EnumC19326a enumC19326a = EnumC19326a.SPECIFIC_RECTANGLE;
            C21972G0.m28622m(interfaceC22696w0, customImageView, str7, null, enumC19326a, null, null, null, null, 0.0f, null);
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f74321a0, str7, null, enumC19326a, null, null, null, C21972G0.c.MULTIPLY_SHOWCASE, 0.0f, null);
        }
        if ((j16 & 5120) != 0) {
            C2177e.m3548a(this.f74323c0, str9);
            this.f74323c0.setVisibility(i14);
        }
        if ((j16 & 6144) != 0) {
            C2177e.m3548a(this.f74325e0, str10);
        }
        if ((j16 & 4104) != 0) {
            C2177e.m3548a(this.f74326f0, str5);
        }
        if ((j16 & 4128) != 0) {
            this.f74327g0.setVisibility(i11);
        }
        if ((j16 & 4098) != 0) {
            C2177e.m3548a(this.f74328h0, spannedFromHtml);
        }
        if ((j16 & 4224) != 0 && ViewDataBinding.f31006L >= 4) {
            this.f74329i0.setContentDescription(string);
        }
        if ((j16 & 5696) != 0) {
            this.f74331k0.setVisibility(i19);
        }
        if ((j16 & 4097) != 0) {
            this.f74332l0.setVisibility(i10);
        }
        this.f74433y0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f74434z0 != 0) {
                    return true;
                }
                return this.f74433y0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74434z0 = 4096L;
        }
        this.f74433y0.mo11697x();
        m11684b0();
    }
}
