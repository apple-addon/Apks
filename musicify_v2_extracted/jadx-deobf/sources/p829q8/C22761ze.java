package p829q8;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.SwipingAddDownloadStateButton;
import com.apple.android.music.common.SwipingTrackActionButton;
import com.apple.android.music.common.views.ContentArtDancingBarView;
import com.apple.android.music.common.views.CustomCheckBox;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2173a;
import p173I2.C2177e;
import p173I2.C2178f;
import p709j7.EnumC19326a;

/* JADX INFO: renamed from: q8.ze */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22761ze extends AbstractC22744ye {

    /* JADX INFO: renamed from: D0 */
    public static final SparseIntArray f75811D0;

    /* JADX INFO: renamed from: B0 */
    public final ConstraintLayout f75812B0;

    /* JADX INFO: renamed from: C0 */
    public long f75813C0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f75811D0 = sparseIntArray;
        sparseIntArray.put(R.id.top_guideline, 12);
        sparseIntArray.put(R.id.bottom_guideline, 13);
        sparseIntArray.put(R.id.mid_guideline, 14);
        sparseIntArray.put(R.id.image_text_horizontal_space, 15);
        sparseIntArray.put(R.id.buttons_barrier, 16);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22761ze(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 17, null, f75811D0);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[4];
        View view2 = (View) objArrM11671C[11];
        CustomImageView customImageView = (CustomImageView) objArrM11671C[2];
        ContentArtDancingBarView contentArtDancingBarView = (ContentArtDancingBarView) objArrM11671C[3];
        ImageView imageView = (ImageView) objArrM11671C[1];
        ImageView imageView2 = (ImageView) objArrM11671C[9];
        CustomCheckBox customCheckBox = (CustomCheckBox) objArrM11671C[10];
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[7];
        CustomTextView customTextView3 = (CustomTextView) objArrM11671C[6];
        SwipingTrackActionButton swipingTrackActionButton = (SwipingTrackActionButton) objArrM11671C[8];
        CustomTextView customTextView4 = (CustomTextView) objArrM11671C[5];
        super(interfaceC8877f, view, customTextView, view2, customImageView, contentArtDancingBarView, imageView, imageView2, customCheckBox, customTextView2, customTextView3, swipingTrackActionButton, customTextView4);
        this.f75813C0 = -1L;
        this.f75677X.setTag(null);
        this.f75678Y.setTag(null);
        this.f75679Z.setTag(null);
        this.f75680a0.setTag(null);
        this.f75681b0.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM11671C[0];
        this.f75812B0 = constraintLayout;
        constraintLayout.setTag(null);
        this.f75682c0.setTag(null);
        this.f75683d0.setTag(null);
        this.f75684e0.setTag(null);
        this.f75685f0.setTag(null);
        this.f75686g0.setTag(null);
        this.f75687h0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        mo11697x();
    }

    @Override // p829q8.AbstractC22744ye
    /* JADX INFO: renamed from: A0 */
    public final void mo29090A0(Integer num) {
        this.f75694o0 = num;
        synchronized (this) {
            this.f75813C0 |= 512;
        }
        notifyPropertyChanged(336);
        m11684b0();
    }

    @Override // p829q8.AbstractC22744ye
    /* JADX INFO: renamed from: B0 */
    public final void mo29091B0(String str) {
        this.f75695p0 = str;
        synchronized (this) {
            this.f75813C0 |= 32768;
        }
        notifyPropertyChanged(C13449BR.subtitle);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (186 == i10) {
            ((Float) obj).getClass();
            return true;
        }
        if (224 == i10) {
            mo29099v0(((Boolean) obj).booleanValue());
            return true;
        }
        if (223 == i10) {
            mo29098u0(((Boolean) obj).booleanValue());
            return true;
        }
        if (205 == i10) {
            mo29097t0(((Boolean) obj).booleanValue());
            return true;
        }
        if (68 == i10) {
            setCaption((String) obj);
            return true;
        }
        if (228 == i10) {
            this.f75705z0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f75813C0 |= 32;
            }
            notifyPropertyChanged(C13449BR.isGreyedOut);
            m11684b0();
            return true;
        }
        if (26 == i10) {
            setArtworkBGColor((String) obj);
            return true;
        }
        if (56 == i10) {
            mo29093p0(((Integer) obj).intValue());
            return true;
        }
        if (253 == i10) {
            mo29101x0((Boolean) obj);
            return true;
        }
        if (336 == i10) {
            mo29090A0((Integer) obj);
            return true;
        }
        if (146 == i10) {
            mo29095r0((String) obj);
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
            mo29096s0(((Boolean) obj).booleanValue());
            return true;
        }
        if (240 == i10) {
            mo29100w0(((Boolean) obj).booleanValue());
            return true;
        }
        if (424 == i10) {
            mo29091B0((String) obj);
            return true;
        }
        if (323 == i10) {
            mo29102y0((Integer) obj);
            return true;
        }
        if (28 == i10) {
            mo29092o0((EnumC12444i0) obj);
            return true;
        }
        if (131 == i10) {
            mo29094q0(((Integer) obj).intValue());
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
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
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
            j10 = this.f75813C0;
            this.f75813C0 = 0L;
        }
        boolean z11 = this.f75703x0;
        boolean z12 = this.f75704y0;
        boolean z13 = this.f75702w0;
        String str2 = this.f75692m0;
        boolean z14 = this.f75705z0;
        String str3 = this.f75689j0;
        int i18 = this.f75698s0;
        Boolean bool = this.f75699t0;
        Integer num = this.f75694o0;
        String str4 = this.f75696q0;
        long j12 = this.f75700u0;
        String str5 = this.f75688i0;
        boolean z15 = this.f75701v0;
        boolean z16 = this.f75676A0;
        long j13 = j10;
        String str6 = this.f75695p0;
        Integer num2 = this.f75690k0;
        EnumC12444i0 enumC12444i0 = this.f75691l0;
        int i19 = this.f75697r0;
        String str7 = this.f75693n0;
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
        boolean zM11675f0 = (j13 & 1048832) != 0 ? ViewDataBinding.m11675f0(bool) : false;
        long j17 = j13 & 1049088;
        if (j17 != 0) {
            boolean z18 = ViewDataBinding.m11674e0(num) == 0;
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
                dimension = this.f75812B0.getResources().getDimension(R.dimen.endMargin);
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
            z17 = enumC12444i0 == EnumC12444i0.CIRCLE;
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
            C2177e.m3548a(this.f75677X, str2);
            this.f75677X.setVisibility(i13);
        }
        if ((j23 & 1049088) != 0) {
            this.f75678Y.setVisibility(i14);
        }
        if ((j23 & 1048640) != 0) {
            this.f75679Z.setBackgroundColor(str3);
        }
        if ((j23 & 1179648) != 0) {
            this.f75679Z.setCircularImage(z19);
        }
        if ((j23 & 1380352) != 0) {
            C21972G0.m28623n((InterfaceC22696w0) this.f31023k, this.f75679Z, str5, null, null, false, EnumC19326a.SPECIFIC_RECTANGLE, null, num2, i19, false);
        }
        if ((j23 & 1064960) != 0) {
            this.f75680a0.setVisibility(i16);
            this.f75680a0.setPlaying(z16);
        }
        if ((j23 & 1048578) != 0) {
            this.f75681b0.setVisibility(i10);
        }
        if ((j23 & 1056768) != 0) {
            C2178f.m3552d(this.f75812B0, f10);
        }
        if ((j23 & 1048584) != 0) {
            this.f75682c0.setVisibility(i12);
            this.f75683d0.setVisibility(i11);
            this.f75686g0.setVisibility(i12);
        }
        if ((j23 & 1048832) != 0) {
            C2173a.m3547a(this.f75683d0, zM11675f0);
        }
        if ((j23 & 1049600) != 0) {
            C2177e.m3548a(this.f75684e0, str4);
            this.f75684e0.setVisibility(i15);
        }
        if (j24 != 0) {
            C2177e.m3548a(this.f75685f0, spanned);
            this.f75685f0.setVisibility(i21);
        }
        if ((j23 & 1312896) != 0) {
            SwipingAddDownloadStateButton.m15859d(this.f75686g0, i18, i19, j11);
        }
        if ((j23 & 1572864) != 0) {
            str = str7;
            C2177e.m3548a(this.f75687h0, str);
        } else {
            str = str7;
        }
        if ((j23 & 1048608) != 0) {
            this.f75687h0.setIsGreyedOut(z14);
        }
        if ((j23 & 1572868) != 0) {
            C22193T1.m28764b(this.f75687h0, z12, str);
        }
    }

    @Override // p829q8.AbstractC22744ye
    /* JADX INFO: renamed from: o0 */
    public final void mo29092o0(EnumC12444i0 enumC12444i0) {
        this.f75691l0 = enumC12444i0;
        synchronized (this) {
            this.f75813C0 |= 131072;
        }
        notifyPropertyChanged(28);
        m11684b0();
    }

    @Override // p829q8.AbstractC22744ye
    /* JADX INFO: renamed from: p0 */
    public final void mo29093p0(int i10) {
        this.f75698s0 = i10;
        synchronized (this) {
            this.f75813C0 |= 128;
        }
        notifyPropertyChanged(56);
        m11684b0();
    }

    @Override // p829q8.AbstractC22744ye
    /* JADX INFO: renamed from: q0 */
    public final void mo29094q0(int i10) {
        this.f75697r0 = i10;
        synchronized (this) {
            this.f75813C0 |= 262144;
        }
        notifyPropertyChanged(131);
        m11684b0();
    }

    @Override // p829q8.AbstractC22744ye
    /* JADX INFO: renamed from: r0 */
    public final void mo29095r0(String str) {
        this.f75696q0 = str;
        synchronized (this) {
            this.f75813C0 |= 1024;
        }
        notifyPropertyChanged(C13449BR.footnote);
        m11684b0();
    }

    @Override // p829q8.AbstractC22744ye
    /* JADX INFO: renamed from: s0 */
    public final void mo29096s0(boolean z10) {
        this.f75701v0 = z10;
        synchronized (this) {
            this.f75813C0 |= 8192;
        }
        notifyPropertyChanged(C13449BR.hideEndMargin);
        m11684b0();
    }

    @Override // p829q8.AbstractC22744ye
    public final void setArtworkBGColor(String str) {
        this.f75689j0 = str;
        synchronized (this) {
            this.f75813C0 |= 64;
        }
        notifyPropertyChanged(26);
        m11684b0();
    }

    @Override // p829q8.AbstractC22744ye
    public final void setCaption(String str) {
        this.f75692m0 = str;
        synchronized (this) {
            this.f75813C0 |= 16;
        }
        notifyPropertyChanged(68);
        m11684b0();
    }

    @Override // p829q8.AbstractC22744ye
    public final void setImageUrl(String str) {
        this.f75688i0 = str;
        synchronized (this) {
            this.f75813C0 |= 4096;
        }
        notifyPropertyChanged(C13449BR.imageUrl);
        m11684b0();
    }

    @Override // p829q8.AbstractC22744ye
    public final void setPersistentId(long j10) {
        this.f75700u0 = j10;
        synchronized (this) {
            this.f75813C0 |= 2048;
        }
        notifyPropertyChanged(320);
        m11684b0();
    }

    @Override // p829q8.AbstractC22744ye
    public final void setTitle(String str) {
        this.f75693n0 = str;
        synchronized (this) {
            this.f75813C0 |= 524288;
        }
        notifyPropertyChanged(C13449BR.title);
        m11684b0();
    }

    @Override // p829q8.AbstractC22744ye
    /* JADX INFO: renamed from: t0 */
    public final void mo29097t0(boolean z10) {
        this.f75702w0 = z10;
        synchronized (this) {
            this.f75813C0 |= 8;
        }
        notifyPropertyChanged(C13449BR.isAddMusicMode);
        m11684b0();
    }

    @Override // p829q8.AbstractC22744ye
    /* JADX INFO: renamed from: u0 */
    public final void mo29098u0(boolean z10) {
        this.f75704y0 = z10;
        synchronized (this) {
            this.f75813C0 |= 4;
        }
        notifyPropertyChanged(C13449BR.isExplicit);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f75813C0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p829q8.AbstractC22744ye
    /* JADX INFO: renamed from: v0 */
    public final void mo29099v0(boolean z10) {
        this.f75703x0 = z10;
        synchronized (this) {
            this.f75813C0 |= 2;
        }
        notifyPropertyChanged(224);
        m11684b0();
    }

    @Override // p829q8.AbstractC22744ye
    /* JADX INFO: renamed from: w0 */
    public final void mo29100w0(boolean z10) {
        this.f75676A0 = z10;
        synchronized (this) {
            this.f75813C0 |= 16384;
        }
        notifyPropertyChanged(240);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75813C0 = 1048576L;
        }
        m11684b0();
    }

    @Override // p829q8.AbstractC22744ye
    /* JADX INFO: renamed from: x0 */
    public final void mo29101x0(Boolean bool) {
        this.f75699t0 = bool;
        synchronized (this) {
            this.f75813C0 |= 256;
        }
        notifyPropertyChanged(C13449BR.isSelected);
        m11684b0();
    }

    @Override // p829q8.AbstractC22744ye
    /* JADX INFO: renamed from: y0 */
    public final void mo29102y0(Integer num) {
        this.f75690k0 = num;
        synchronized (this) {
            this.f75813C0 |= 65536;
        }
        notifyPropertyChanged(323);
        m11684b0();
    }
}
