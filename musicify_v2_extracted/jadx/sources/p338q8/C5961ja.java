package p338q8;

import I2.e;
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
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.F;
import com.google.android.material.card.MaterialCardView;
import java.util.List;
import p020ai.u;
import p199j7.a;

/* JADX INFO: renamed from: q8.ja, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5961ja extends AbstractC5945ia {

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public static final ViewDataBinding.f f72723A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public static final SparseIntArray f72724B0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final Rd f72725y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public long f72726z0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(17);
        f72723A0 = fVar;
        fVar.a(6, new String[]{"social_badges"}, new int[]{14}, new int[]{R.layout.social_badges});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72724B0 = sparseIntArray;
        sparseIntArray.put(R.id.text_barrier, 15);
        sparseIntArray.put(R.id.fill_mask, 16);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5961ja(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 17, f72723A0, f72724B0);
        View view2 = (View) objArrC[16];
        ImageView imageView = (ImageView) objArrC[3];
        CustomImageView customImageView = (CustomImageView) objArrC[8];
        CustomImageView customImageView2 = (CustomImageView) objArrC[7];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrC[0];
        CustomTextView customTextView = (CustomTextView) objArrC[2];
        CustomTextView customTextView2 = (CustomTextView) objArrC[1];
        CustomTextView customTextView3 = (CustomTextView) objArrC[12];
        CustomTextView customTextView4 = (CustomTextView) objArrC[11];
        ImageView imageView2 = (ImageView) objArrC[13];
        CustomTextView customTextView5 = (CustomTextView) objArrC[10];
        MaterialCardView materialCardView = (MaterialCardView) objArrC[5];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrC[6];
        super(fVar, view, view2, imageView, customImageView, customImageView2, constraintLayout, customTextView, customTextView2, customTextView3, customTextView4, imageView2, customTextView5, materialCardView, constraintLayout2, (Space) objArrC[4], (TextureView) objArrC[9]);
        this.f72726z0 = -1L;
        Rd rd2 = (Rd) objArrC[14];
        this.f72725y0 = rd2;
        if (rd2 != null) {
            rd2.l = this;
        }
        this.f72611Y.setTag(null);
        this.f72612Z.setTag(null);
        this.f72613a0.setTag(null);
        this.f72614b0.setTag(null);
        this.f72615c0.setTag(null);
        this.f72616d0.setTag(null);
        this.f72617e0.setTag(null);
        this.f72618f0.setTag(null);
        this.f72619g0.setTag(null);
        this.f72620h0.setTag(null);
        this.f72621i0.setTag(null);
        this.f72622j0.setTag(null);
        this.f72623k0.setTag(null);
        this.f72624l0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (460 == i10) {
            this.f72629q0 = (String) obj;
            synchronized (this) {
                this.f72726z0 |= 1;
            }
            notifyPropertyChanged(BR.videoAssetUrl);
            b0();
            return true;
        }
        if (440 == i10) {
            this.f72630r0 = (String) obj;
            synchronized (this) {
                this.f72726z0 |= 2;
            }
            notifyPropertyChanged(BR.timeCaption);
            b0();
            return true;
        }
        if (41 == i10) {
            this.f72634v0 = (List) obj;
            synchronized (this) {
                this.f72726z0 |= 4;
            }
            notifyPropertyChanged(41);
            b0();
            return true;
        }
        if (394 == i10) {
            this.f72631s0 = (String) obj;
            synchronized (this) {
                this.f72726z0 |= 8;
            }
            notifyPropertyChanged(394);
            b0();
            return true;
        }
        if (26 == i10) {
            this.f72627o0 = (String) obj;
            synchronized (this) {
                this.f72726z0 |= 16;
            }
            notifyPropertyChanged(26);
            b0();
            return true;
        }
        if (172 == i10) {
            this.f72636x0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72726z0 |= 32;
            }
            notifyPropertyChanged(172);
            b0();
            return true;
        }
        if (173 == i10) {
            this.f72635w0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72726z0 |= 64;
            }
            notifyPropertyChanged(BR.hideSchedule);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f72633u0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72726z0 |= 128;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (190 == i10) {
            this.f72628p0 = (String) obj;
            synchronized (this) {
                this.f72726z0 |= 256;
            }
            notifyPropertyChanged(BR.imageUrl);
            b0();
            return true;
        }
        if (417 == i10) {
            this.f72625m0 = (String) obj;
            synchronized (this) {
                this.f72726z0 |= 512;
            }
            notifyPropertyChanged(BR.stationTitle);
            b0();
            return true;
        }
        if (416 == i10) {
            this.f72626n0 = (String) obj;
            synchronized (this) {
                this.f72726z0 |= 1024;
            }
            notifyPropertyChanged(BR.stationSubTitle);
            b0();
            return true;
        }
        if (384 != i10) {
            return false;
        }
        this.f72632t0 = (String) obj;
        synchronized (this) {
            this.f72726z0 |= 2048;
        }
        notifyPropertyChanged(BR.showDescription);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0047 A[PHI: r2
      0x0047: PHI (r2v1 long) = (r2v0 long), (r2v23 long) binds: [B:7:0x002e, B:14:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:49:0x00a9 A[PHI: r2
      0x00a9: PHI (r2v5 long) = (r2v4 long), (r2v19 long) binds: [B:41:0x0090, B:47:0x00a4] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        boolean z10;
        boolean z11;
        int iP;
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
            j10 = this.f72726z0;
            this.f72726z0 = 0L;
        }
        String str3 = this.f72629q0;
        String str4 = this.f72630r0;
        List<u<String, String, String>> list = this.f72634v0;
        String str5 = this.f72631s0;
        String str6 = this.f72627o0;
        boolean z13 = this.f72636x0;
        boolean z14 = this.f72635w0;
        int i18 = this.f72633u0;
        String str7 = this.f72628p0;
        String str8 = this.f72625m0;
        String str9 = this.f72626n0;
        String str10 = this.f72632t0;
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
            iP = F.o(str6);
            z11 = iP != -1;
            if (j13 != 0) {
                j10 |= z11 ? 71303168L : 35651584L;
            }
        } else {
            z11 = false;
            iP = 0;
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
        String string = (j10 & 4224) != 0 ? this.f72621i0.getResources().getString(R.string.ax_multiply_showcase_container_template, Integer.valueOf(i18)) : null;
        if ((j16 & 5696) != 0) {
            long j17 = j16 & 4608;
            if (j17 != 0) {
                String string2 = this.f72619g0.getResources().getString(R.string.ax_multiply_play_button_template, str8);
                z12 = str8 == null;
                String string3 = this.f72611Y.getResources().getString(R.string.ax_multiply_full_schedule_label_template, str8);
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
            int iP2 = z11 != 0 ? iP : ViewDataBinding.p(this.f72613a0, R.color.artwork_background_color);
            if (!z11) {
                iP = ViewDataBinding.p(this.f72612Z, R.color.artwork_background_color);
            }
            i16 = iP2;
            i15 = iP;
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
            this.f72725y0.q0(list);
        }
        if ((j16 & 4608) != 0) {
            if (ViewDataBinding.f30553L >= 4) {
                this.f72611Y.setContentDescription(str2);
                this.f72619g0.setContentDescription(str);
            }
            e.a(this.f72616d0, spanned);
            this.f72616d0.setVisibility(i13);
        }
        if ((j16 & 4160) != 0) {
            this.f72611Y.setVisibility(i12);
        }
        if ((j16 & 4112) != 0) {
            this.f72612Z.setBackground(new ColorDrawable(i15));
            this.f72613a0.setBackground(new ColorDrawable(i16));
        }
        if ((j16 & 4096) != 0) {
            this.f72612Z.setDefaultBackgroundVisible(false);
            this.f72613a0.setDefaultBackgroundVisible(false);
            this.f72613a0.setTranslationStyle(CustomImageView.d.POSITIVE_Y_BY_VIEW_HEIGHT);
        }
        if ((j16 & 4352) != 0) {
            InterfaceC6171w0 interfaceC6171w0 = (InterfaceC6171w0) this.f30570k;
            CustomImageView customImageView = this.f72612Z;
            a aVar = a.SPECIFIC_RECTANGLE;
            G0.m(interfaceC6171w0, customImageView, str7, null, aVar, null, null, null, null, 0.0f, null);
            G0.m((InterfaceC6171w0) this.f30570k, this.f72613a0, str7, null, aVar, null, null, null, G0.c.MULTIPLY_SHOWCASE, 0.0f, null);
        }
        if ((j16 & 5120) != 0) {
            e.a(this.f72615c0, str9);
            this.f72615c0.setVisibility(i14);
        }
        if ((j16 & 6144) != 0) {
            e.a(this.f72617e0, str10);
        }
        if ((j16 & 4104) != 0) {
            e.a(this.f72618f0, str5);
        }
        if ((j16 & 4128) != 0) {
            this.f72619g0.setVisibility(i11);
        }
        if ((j16 & 4098) != 0) {
            e.a(this.f72620h0, spannedFromHtml);
        }
        if ((j16 & 4224) != 0 && ViewDataBinding.f30553L >= 4) {
            this.f72621i0.setContentDescription(string);
        }
        if ((j16 & 5696) != 0) {
            this.f72623k0.setVisibility(i19);
        }
        if ((j16 & 4097) != 0) {
            this.f72624l0.setVisibility(i10);
        }
        this.f72725y0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f72726z0 != 0) {
                    return true;
                }
                return this.f72725y0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72726z0 = 4096L;
        }
        this.f72725y0.x();
        b0();
    }
}
