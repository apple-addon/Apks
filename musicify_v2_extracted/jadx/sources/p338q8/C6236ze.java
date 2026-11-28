package p338q8;

import I2.e;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.SwipingAddDownloadStateButton;
import com.apple.android.music.common.SwipingTrackActionButton;
import com.apple.android.music.common.views.ContentArtDancingBarView;
import com.apple.android.music.common.views.CustomCheckBox;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;
import p199j7.a;

/* JADX INFO: renamed from: q8.ze, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6236ze extends AbstractC6219ye {

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public static final SparseIntArray f74103D0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public final ConstraintLayout f74104B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public long f74105C0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74103D0 = sparseIntArray;
        sparseIntArray.put(R.id.top_guideline, 12);
        sparseIntArray.put(R.id.bottom_guideline, 13);
        sparseIntArray.put(R.id.mid_guideline, 14);
        sparseIntArray.put(R.id.image_text_horizontal_space, 15);
        sparseIntArray.put(R.id.buttons_barrier, 16);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C6236ze(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 17, null, f74103D0);
        CustomTextView customTextView = (CustomTextView) objArrC[4];
        View view2 = (View) objArrC[11];
        CustomImageView customImageView = (CustomImageView) objArrC[2];
        ContentArtDancingBarView contentArtDancingBarView = (ContentArtDancingBarView) objArrC[3];
        ImageView imageView = (ImageView) objArrC[1];
        ImageView imageView2 = (ImageView) objArrC[9];
        CustomCheckBox customCheckBox = (CustomCheckBox) objArrC[10];
        CustomTextView customTextView2 = (CustomTextView) objArrC[7];
        CustomTextView customTextView3 = (CustomTextView) objArrC[6];
        SwipingTrackActionButton swipingTrackActionButton = (SwipingTrackActionButton) objArrC[8];
        CustomTextView customTextView4 = (CustomTextView) objArrC[5];
        super(fVar, view, customTextView, view2, customImageView, contentArtDancingBarView, imageView, imageView2, customCheckBox, customTextView2, customTextView3, swipingTrackActionButton, customTextView4);
        this.f74105C0 = -1L;
        this.f73969X.setTag(null);
        this.f73970Y.setTag(null);
        this.f73971Z.setTag(null);
        this.f73972a0.setTag(null);
        this.f73973b0.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrC[0];
        this.f74104B0 = constraintLayout;
        constraintLayout.setTag(null);
        this.f73974c0.setTag(null);
        this.f73975d0.setTag(null);
        this.f73976e0.setTag(null);
        this.f73977f0.setTag(null);
        this.f73978g0.setTag(null);
        this.f73979h0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // p338q8.AbstractC6219ye
    public final void A0(Integer num) {
        this.f73986o0 = num;
        synchronized (this) {
            this.f74105C0 |= 512;
        }
        notifyPropertyChanged(336);
        b0();
    }

    @Override // p338q8.AbstractC6219ye
    public final void B0(String str) {
        this.f73987p0 = str;
        synchronized (this) {
            this.f74105C0 |= 32768;
        }
        notifyPropertyChanged(BR.subtitle);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (186 == i10) {
            ((Float) obj).getClass();
            return true;
        }
        if (224 == i10) {
            v0(((Boolean) obj).booleanValue());
            return true;
        }
        if (223 == i10) {
            u0(((Boolean) obj).booleanValue());
            return true;
        }
        if (205 == i10) {
            t0(((Boolean) obj).booleanValue());
            return true;
        }
        if (68 == i10) {
            setCaption((String) obj);
            return true;
        }
        if (228 == i10) {
            this.f73997z0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f74105C0 |= 32;
            }
            notifyPropertyChanged(BR.isGreyedOut);
            b0();
            return true;
        }
        if (26 == i10) {
            setArtworkBGColor((String) obj);
            return true;
        }
        if (56 == i10) {
            p0(((Integer) obj).intValue());
            return true;
        }
        if (253 == i10) {
            x0((Boolean) obj);
            return true;
        }
        if (336 == i10) {
            A0((Integer) obj);
            return true;
        }
        if (146 == i10) {
            r0((String) obj);
            return true;
        }
        if (320 == i10) {
            setPersistentId(((Long) obj).longValue());
            return true;
        }
        if (190 == i10) {
            setImageUrl((String) obj);
            return true;
        }
        if (171 == i10) {
            s0(((Boolean) obj).booleanValue());
            return true;
        }
        if (240 == i10) {
            w0(((Boolean) obj).booleanValue());
            return true;
        }
        if (424 == i10) {
            B0((String) obj);
            return true;
        }
        if (323 == i10) {
            y0((Integer) obj);
            return true;
        }
        if (28 == i10) {
            o0((EnumC3607i0) obj);
            return true;
        }
        if (131 == i10) {
            q0(((Integer) obj).intValue());
            return true;
        }
        if (441 != i10) {
            return false;
        }
        setTitle((String) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01a3 A[PHI: r18
      0x01a3: PHI (r18v7 long) = (r18v6 long), (r18v17 long) binds: [B:93:0x018d, B:99:0x019d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        long j11;
        int i16;
        int i17;
        boolean z10;
        Spanned spannedFromHtml;
        String str;
        synchronized (this) {
            j10 = this.f74105C0;
            this.f74105C0 = 0L;
        }
        boolean z11 = this.f73995x0;
        boolean z12 = this.f73996y0;
        boolean z13 = this.f73994w0;
        String str2 = this.f73984m0;
        boolean z14 = this.f73997z0;
        String str3 = this.f73981j0;
        int i18 = this.f73990s0;
        Boolean bool = this.f73991t0;
        Integer num = this.f73986o0;
        String str4 = this.f73988q0;
        long j12 = this.f73992u0;
        String str5 = this.f73980i0;
        boolean z15 = this.f73993v0;
        boolean z16 = this.f73968A0;
        long j13 = j10;
        String str6 = this.f73987p0;
        Integer num2 = this.f73982k0;
        EnumC3607i0 enumC3607i0 = this.f73983l0;
        int i19 = this.f73989r0;
        String str7 = this.f73985n0;
        long j14 = j13 & 1048578;
        boolean z17 = false;
        if (j14 != 0) {
            if (j14 != 0) {
                j13 |= z11 ? 67108864L : 33554432L;
            }
            i10 = z11 ? 0 : 4;
        } else {
            i10 = 0;
        }
        long j15 = j13 & 1048584;
        if (j15 != 0) {
            if (j15 != 0) {
                j13 |= z13 ? 4415226380288L : 2207613190144L;
            }
            int i20 = z13 != 0 ? 8 : 0;
            i11 = z13 != 0 ? 0 : 8;
            i12 = i20;
        } else {
            i11 = 0;
            i12 = 0;
        }
        long j16 = j13 & 1048592;
        if (j16 != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(str2);
            if (j16 != 0) {
                j13 |= zIsEmpty ? 1073741824L : 536870912L;
            }
            i13 = zIsEmpty ? 8 : 0;
        } else {
            i13 = 0;
        }
        boolean zF0 = (j13 & 1048832) != 0 ? ViewDataBinding.f0(bool) : false;
        long j17 = j13 & 1049088;
        if (j17 != 0) {
            boolean z18 = ViewDataBinding.e0(num) == 0;
            if (j17 != 0) {
                j13 |= z18 ? 1099511627776L : 549755813888L;
            }
            i14 = z18 ? 8 : 0;
        } else {
            i14 = 0;
        }
        long j18 = j13 & 1049600;
        if (j18 != 0) {
            boolean zIsEmpty2 = TextUtils.isEmpty(str4);
            if (j18 != 0) {
                j13 |= zIsEmpty2 ? 274877906944L : 137438953472L;
            }
            i15 = zIsEmpty2 ? 8 : 0;
        } else {
            i15 = 0;
        }
        long j19 = j13 & 1056768;
        float dimension = 0.0f;
        if (j19 != 0) {
            if (j19 != 0) {
                j13 |= z15 ? 268435456L : 134217728L;
            }
            j11 = j12;
            if (!z15) {
                dimension = this.f74104B0.getResources().getDimension(R.dimen.endMargin);
            }
        } else {
            j11 = j12;
        }
        float f10 = dimension;
        long j20 = j13 & 1064960;
        if (j20 == 0) {
            i16 = 0;
        } else {
            if (j20 != 0) {
                j13 |= z16 ? 4194304L : 2097152L;
            }
            if (z16) {
                i16 = 0;
            } else {
                i16 = 8;
            }
        }
        long j21 = j13 & 1081344;
        if (j21 != 0) {
            z10 = str6 == null;
            boolean zIsEmpty3 = TextUtils.isEmpty(str6);
            if (j21 != 0) {
                j13 |= z10 ? 16777216L : 8388608L;
            }
            if ((j13 & 1081344) != 0) {
                j13 |= zIsEmpty3 ? 4294967296L : 2147483648L;
            }
            i17 = zIsEmpty3 ? 8 : 0;
        } else {
            i17 = 0;
            z10 = false;
        }
        long j22 = j13 & 1179648;
        int i21 = i17;
        if (j22 != 0) {
            z17 = enumC3607i0 == EnumC3607i0.CIRCLE;
            if (j22 != 0) {
                j13 |= z17 ? 68719476736L : 34359738368L;
            }
        }
        long j23 = j13;
        boolean z19 = z17;
        long j24 = j23 & 1081344;
        if (j24 != 0) {
            spannedFromHtml = Html.fromHtml(z10 ? "" : str6);
        } else {
            spannedFromHtml = null;
        }
        Spanned spanned = spannedFromHtml;
        if ((j23 & 1048592) != 0) {
            e.a(this.f73969X, str2);
            this.f73969X.setVisibility(i13);
        }
        if ((j23 & 1049088) != 0) {
            this.f73970Y.setVisibility(i14);
        }
        if ((j23 & 1048640) != 0) {
            this.f73971Z.setBackgroundColor(str3);
        }
        if ((j23 & 1179648) != 0) {
            this.f73971Z.setCircularImage(z19);
        }
        if ((j23 & 1380352) != 0) {
            G0.n((InterfaceC6171w0) this.f30570k, this.f73971Z, str5, null, null, false, a.SPECIFIC_RECTANGLE, null, num2, i19, false);
        }
        if ((j23 & 1064960) != 0) {
            this.f73972a0.setVisibility(i16);
            this.f73972a0.setPlaying(z16);
        }
        if ((j23 & 1048578) != 0) {
            this.f73973b0.setVisibility(i10);
        }
        if ((j23 & 1056768) != 0) {
            I2.f.d(this.f74104B0, f10);
        }
        if ((j23 & 1048584) != 0) {
            this.f73974c0.setVisibility(i12);
            this.f73975d0.setVisibility(i11);
            this.f73978g0.setVisibility(i12);
        }
        if ((j23 & 1048832) != 0) {
            I2.a.a(this.f73975d0, zF0);
        }
        if ((j23 & 1049600) != 0) {
            e.a(this.f73976e0, str4);
            this.f73976e0.setVisibility(i15);
        }
        if (j24 != 0) {
            e.a(this.f73977f0, spanned);
            this.f73977f0.setVisibility(i21);
        }
        if ((j23 & 1312896) != 0) {
            SwipingAddDownloadStateButton.d(this.f73978g0, i18, i19, j11);
        }
        if ((j23 & 1572864) != 0) {
            str = str7;
            e.a(this.f73979h0, str);
        } else {
            str = str7;
        }
        if ((j23 & 1048608) != 0) {
            this.f73979h0.setIsGreyedOut(z14);
        }
        if ((j23 & 1572868) != 0) {
            T1.b(this.f73979h0, z12, str);
        }
    }

    @Override // p338q8.AbstractC6219ye
    public final void o0(EnumC3607i0 enumC3607i0) {
        this.f73983l0 = enumC3607i0;
        synchronized (this) {
            this.f74105C0 |= 131072;
        }
        notifyPropertyChanged(28);
        b0();
    }

    @Override // p338q8.AbstractC6219ye
    public final void p0(int i10) {
        this.f73990s0 = i10;
        synchronized (this) {
            this.f74105C0 |= 128;
        }
        notifyPropertyChanged(56);
        b0();
    }

    @Override // p338q8.AbstractC6219ye
    public final void q0(int i10) {
        this.f73989r0 = i10;
        synchronized (this) {
            this.f74105C0 |= 262144;
        }
        notifyPropertyChanged(131);
        b0();
    }

    @Override // p338q8.AbstractC6219ye
    public final void r0(String str) {
        this.f73988q0 = str;
        synchronized (this) {
            this.f74105C0 |= 1024;
        }
        notifyPropertyChanged(BR.footnote);
        b0();
    }

    @Override // p338q8.AbstractC6219ye
    public final void s0(boolean z10) {
        this.f73993v0 = z10;
        synchronized (this) {
            this.f74105C0 |= 8192;
        }
        notifyPropertyChanged(BR.hideEndMargin);
        b0();
    }

    @Override // p338q8.AbstractC6219ye
    public final void setArtworkBGColor(String str) {
        this.f73981j0 = str;
        synchronized (this) {
            this.f74105C0 |= 64;
        }
        notifyPropertyChanged(26);
        b0();
    }

    @Override // p338q8.AbstractC6219ye
    public final void setCaption(String str) {
        this.f73984m0 = str;
        synchronized (this) {
            this.f74105C0 |= 16;
        }
        notifyPropertyChanged(68);
        b0();
    }

    @Override // p338q8.AbstractC6219ye
    public final void setImageUrl(String str) {
        this.f73980i0 = str;
        synchronized (this) {
            this.f74105C0 |= 4096;
        }
        notifyPropertyChanged(BR.imageUrl);
        b0();
    }

    @Override // p338q8.AbstractC6219ye
    public final void setPersistentId(long j10) {
        this.f73992u0 = j10;
        synchronized (this) {
            this.f74105C0 |= 2048;
        }
        notifyPropertyChanged(320);
        b0();
    }

    @Override // p338q8.AbstractC6219ye
    public final void setTitle(String str) {
        this.f73985n0 = str;
        synchronized (this) {
            this.f74105C0 |= 524288;
        }
        notifyPropertyChanged(BR.title);
        b0();
    }

    @Override // p338q8.AbstractC6219ye
    public final void t0(boolean z10) {
        this.f73994w0 = z10;
        synchronized (this) {
            this.f74105C0 |= 8;
        }
        notifyPropertyChanged(BR.isAddMusicMode);
        b0();
    }

    @Override // p338q8.AbstractC6219ye
    public final void u0(boolean z10) {
        this.f73996y0 = z10;
        synchronized (this) {
            this.f74105C0 |= 4;
        }
        notifyPropertyChanged(BR.isExplicit);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f74105C0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p338q8.AbstractC6219ye
    public final void v0(boolean z10) {
        this.f73995x0 = z10;
        synchronized (this) {
            this.f74105C0 |= 2;
        }
        notifyPropertyChanged(224);
        b0();
    }

    @Override // p338q8.AbstractC6219ye
    public final void w0(boolean z10) {
        this.f73968A0 = z10;
        synchronized (this) {
            this.f74105C0 |= 16384;
        }
        notifyPropertyChanged(240);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f74105C0 = 1048576L;
        }
        b0();
    }

    @Override // p338q8.AbstractC6219ye
    public final void x0(Boolean bool) {
        this.f73991t0 = bool;
        synchronized (this) {
            this.f74105C0 |= 256;
        }
        notifyPropertyChanged(BR.isSelected);
        b0();
    }

    @Override // p338q8.AbstractC6219ye
    public final void y0(Integer num) {
        this.f73982k0 = num;
        synchronized (this) {
            this.f74105C0 |= 65536;
        }
        notifyPropertyChanged(323);
        b0();
    }
}
