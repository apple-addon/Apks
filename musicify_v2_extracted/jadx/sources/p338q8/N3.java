package p338q8;

import I2.e;
import Qj.x0;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.view.animation.PathInterpolator;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.C;
import androidx.lifecycle.H;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.C3348b;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;
import java.text.DateFormat;
import p199j7.a;
import p202ja.C5107c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class N3 extends M3 {

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public static final ViewDataBinding.f f70620K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public static final SparseIntArray f70621L0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public long f70622J0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(25);
        f70620K0 = fVar;
        fVar.a(0, new String[]{"button_group_play_shuffle_buttons", "button_group_play_shuffle_action_buttons"}, new int[]{16, 17}, new int[]{R.layout.button_group_play_shuffle_buttons, R.layout.button_group_play_shuffle_action_buttons});
        fVar.a(8, new String[]{"product_header_audio_badges"}, new int[]{15}, new int[]{R.layout.product_header_audio_badges});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70621L0 = sparseIntArray;
        sparseIntArray.put(R.id.non_uber_cover_art_begin, 18);
        sparseIntArray.put(R.id.non_uber_cover_art_end, 19);
        sparseIntArray.put(R.id.fake_non_uber_cover_art, 20);
        sparseIntArray.put(R.id.extend_color_gradient_parent, 21);
        sparseIntArray.put(R.id.legibility_gradient, 22);
        sparseIntArray.put(R.id.text_begin, 23);
        sparseIntArray.put(R.id.text_end, 24);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f70622J0 |= 1;
            }
            return true;
        }
        if (i10 == 1) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f70622J0 |= 2;
            }
            return true;
        }
        if (i10 == 2) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f70622J0 |= 4;
            }
            return true;
        }
        if (i10 == 3) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f70622J0 |= 8;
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
            this.f70622J0 |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void g0(C c10) {
        super.g0(c10);
        this.f70482X.g0(c10);
        this.f70499o0.g0(c10);
        this.f70498n0.g0(c10);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (442 == i10) {
            this.f70475C0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f70622J0 |= 32;
            }
            notifyPropertyChanged(BR.titleExistsInImage);
            b0();
            return true;
        }
        if (252 == i10) {
            this.f70473A0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f70622J0 |= 64;
            }
            notifyPropertyChanged(BR.isSelectAllChecked);
            b0();
            return true;
        }
        if (26 == i10) {
            this.f70477E0 = (Integer) obj;
            synchronized (this) {
                this.f70622J0 |= 128;
            }
            notifyPropertyChanged(26);
            b0();
            return true;
        }
        if (140 == i10) {
            this.f70476D0 = (Float) obj;
            synchronized (this) {
                this.f70622J0 |= 256;
            }
            notifyPropertyChanged(140);
            b0();
            return true;
        }
        if (305 == i10) {
            this.f70508x0 = (String) obj;
            synchronized (this) {
                this.f70622J0 |= 512;
            }
            notifyPropertyChanged(BR.notes);
            b0();
            return true;
        }
        if (7 == i10) {
            this.f70481I0 = (C3348b) obj;
            synchronized (this) {
                this.f70622J0 |= 1024;
            }
            notifyPropertyChanged(7);
            b0();
            return true;
        }
        if (441 == i10) {
            this.f70505u0 = (String) obj;
            synchronized (this) {
                this.f70622J0 |= 2048;
            }
            notifyPropertyChanged(BR.title);
            b0();
            return true;
        }
        if (224 == i10) {
            this.f70479G0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f70622J0 |= 4096;
            }
            notifyPropertyChanged(224);
            b0();
            return true;
        }
        if (460 == i10) {
            this.f70503s0 = (String) obj;
            synchronized (this) {
                this.f70622J0 |= 8192;
            }
            notifyPropertyChanged(BR.videoAssetUrl);
            b0();
            return true;
        }
        if (205 == i10) {
            this.f70510z0 = (Boolean) obj;
            synchronized (this) {
                this.f70622J0 |= 16384;
            }
            notifyPropertyChanged(BR.isAddMusicMode);
            b0();
            return true;
        }
        if (139 == i10) {
            this.f70478F0 = (Integer) obj;
            synchronized (this) {
                this.f70622J0 |= 32768;
            }
            notifyPropertyChanged(BR.extendGradientColor);
            b0();
            return true;
        }
        if (32 == i10) {
            this.f70509y0 = (Integer) obj;
            synchronized (this) {
                this.f70622J0 |= 65536;
            }
            notifyPropertyChanged(32);
            b0();
            return true;
        }
        if (108 == i10) {
            this.f70507w0 = (String) obj;
            synchronized (this) {
                this.f70622J0 |= 131072;
            }
            notifyPropertyChanged(108);
            b0();
            return true;
        }
        if (424 == i10) {
            this.f70506v0 = (String) obj;
            synchronized (this) {
                this.f70622J0 |= 262144;
            }
            notifyPropertyChanged(BR.subtitle);
            b0();
            return true;
        }
        if (323 == i10) {
            this.f70480H0 = (Integer) obj;
            synchronized (this) {
                this.f70622J0 |= 524288;
            }
            notifyPropertyChanged(323);
            b0();
            return true;
        }
        if (418 == i10) {
            H<Integer> h3 = (H) obj;
            m0(3, h3);
            this.f70502r0 = h3;
            synchronized (this) {
                this.f70622J0 |= 8;
            }
            notifyPropertyChanged(BR.statusBarHeight);
            b0();
            return true;
        }
        if (131 == i10) {
            this.f70504t0 = (Integer) obj;
            synchronized (this) {
                this.f70622J0 |= 1048576;
            }
            notifyPropertyChanged(131);
            b0();
            return true;
        }
        if (211 == i10) {
            this.f70474B0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f70622J0 |= 2097152;
            }
            notifyPropertyChanged(BR.isDarkArtwork);
            b0();
            return true;
        }
        if (191 != i10) {
            return false;
        }
        H<String[]> h10 = (H) obj;
        m0(4, h10);
        this.f70501q0 = h10;
        synchronized (this) {
            this.f70622J0 |= 16;
        }
        notifyPropertyChanged(BR.imageUrls);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x005f A[PHI: r19
      0x005f: PHI (r19v1 long) = (r19v0 long), (r19v31 long) binds: [B:7:0x0047, B:13:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x009e A[PHI: r19
      0x009e: PHI (r19v3 long) = (r19v2 long), (r19v29 long) binds: [B:17:0x006a, B:25:0x0086] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:63:0x011e A[PHI: r19
      0x011e: PHI (r19v7 long) = (r19v6 long), (r19v24 long) binds: [B:54:0x0105, B:61:0x0119] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        int iP;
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
        int iE0;
        Spanned spannedFromHtml;
        boolean z14;
        String str;
        CustomTextView customTextView;
        int i17;
        synchronized (this) {
            j10 = this.f70622J0;
            this.f70622J0 = 0L;
        }
        boolean z15 = this.f70475C0;
        boolean z16 = this.f70473A0;
        Integer num = this.f70477E0;
        Float f10 = this.f70476D0;
        String str2 = this.f70508x0;
        C3348b c3348b = this.f70481I0;
        String str3 = this.f70505u0;
        boolean z17 = this.f70479G0;
        String str4 = this.f70503s0;
        Boolean bool = this.f70510z0;
        Integer num2 = this.f70478F0;
        Integer num3 = this.f70509y0;
        String str5 = this.f70507w0;
        long j11 = j10;
        String str6 = this.f70506v0;
        Integer num4 = this.f70480H0;
        H<Integer> h3 = this.f70502r0;
        Integer num5 = this.f70504t0;
        boolean z18 = this.f70474B0;
        Integer num6 = num2;
        H<String[]> h10 = this.f70501q0;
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
            iP = 0;
        } else {
            if ((j11 & 6291456) != 0) {
                j11 |= z18 ? 4294967296L : 2147483648L;
            }
            if ((j11 & 6291456) != 0) {
                if (z18) {
                    customTextView = this.f70490f0;
                    i17 = R.color.white_alpha_60;
                } else {
                    customTextView = this.f70490f0;
                    i17 = R.color.black_alpha_60;
                }
                iP = ViewDataBinding.p(customTextView, i17);
            } else {
                str2 = str2;
                iP = 0;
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
            DateFormat dateFormat = G0.f69971a;
            j11 |= ((Boolean) ((x0) C5107c.f60728X.getValue()).getValue()).booleanValue() ? 274877906944L : 137438953472L;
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
            boolean zF0 = ViewDataBinding.f0(bool);
            if (j16 != 0) {
                j11 |= zF0 ? 70369817919488L : 35184908959744L;
            }
            boolean z19 = !zF0;
            int i18 = zF0 ? 8 : 0;
            i14 = zF0 ? 0 : 8;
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
            iE0 = ViewDataBinding.e0(num5);
            String[] value = h10 != null ? h10.getValue() : null;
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
            iE0 = 0;
        }
        long j21 = j11 & 4194312;
        int iE1 = j21 != 0 ? ViewDataBinding.e0(h3 != null ? h3.getValue() : null) : 0;
        String str7 = ((j11 & 17592186044416L) == 0 || strArr == 0) ? null : (String) ViewDataBinding.r(strArr);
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
            this.f70482X.q0(Boolean.valueOf(z18));
            T1.j(this.f70486b0, Boolean.valueOf(z18));
            this.f70488d0.setDarkBg(z18);
            z14 = z18;
            T1.p(this.f70490f0, null, null, Integer.valueOf(iP));
            T1.j(this.f70490f0, Boolean.valueOf(z14));
            T1.i(this.f70492h0, Boolean.valueOf(z14));
            this.f70498n0.q0(Boolean.valueOf(z14));
            this.f70499o0.p0(Boolean.valueOf(z14));
        } else {
            z14 = z18;
        }
        if ((j11 & 4194432) != 0) {
            this.f70482X.o0(num);
        }
        if ((j11 & 4259840) != 0) {
            this.f70482X.p0(num3);
        }
        if ((j11 & 6291584) != 0) {
            T1.k(this.f70483Y, Boolean.valueOf(z14), num);
            T1.k(this.f70485a0, Boolean.valueOf(z14), num);
            T1.k(this.f70487c0, Boolean.valueOf(z14), num);
            T1.k(this.f70488d0, Boolean.valueOf(z14), num);
        }
        if ((j11 & 4456448) != 0) {
            if (ViewDataBinding.f30553L >= 16) {
                this.f70486b0.setImportantForAccessibility(i16);
            }
            e.a(this.f70486b0, str6);
        }
        if ((j11 & 4194336) != 0) {
            this.f70486b0.setVisibility(i10);
            this.f70490f0.setVisibility(i10);
        }
        if ((j11 & 4210688) != 0) {
            this.f70486b0.setEnabled(z11);
            this.f70498n0.f30564d.setVisibility(i13);
            this.f70500p0.setVisibility(i14);
        }
        if ((j11 & 4325376) != 0) {
            e.a(this.f70487c0, str5);
            this.f70487c0.setVisibility(i15);
        }
        if (j22 != 0) {
            e.a(this.f70488d0, spannedFromHtml);
            this.f70488d0.setVisibility(i11);
        }
        if (j23 != 0) {
            this.f70489e0.setBackground(new ColorDrawable(num6.intValue()));
            this.f70493i0.setBackground(new ColorDrawable(num6.intValue()));
            View view = this.f70494j0;
            int iP2 = ViewDataBinding.p(view, android.R.color.transparent);
            PathInterpolator pathInterpolator = T1.f71163a;
            int[] iArrD = T1.d(iP2, num6.intValue());
            float[] fArr = new float[20];
            for (int i19 = 0; i19 < 20; i19++) {
                fArr[i19] = i19 / (20 - 1.0f);
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
            gradientDrawable.setColors(iArrD, fArr);
            gradientDrawable.setDither(true);
            view.setBackground(gradientDrawable);
        }
        if ((j11 & 4194304) != 0) {
            this.f70489e0.setDefaultBackgroundVisible(false);
            View view2 = this.f70492h0;
            DateFormat dateFormat2 = G0.f69971a;
            view2.setVisibility(((Boolean) ((x0) C5107c.f60728X.getValue()).getValue()).booleanValue() ? 8 : 0);
            this.f70498n0.r0(true);
            this.f70498n0.p0(Boolean.FALSE);
            this.f70499o0.q0(true);
            this.f70499o0.r0(Boolean.TRUE);
        }
        if (j24 != 0) {
            G0.n((InterfaceC6171w0) this.f30570k, this.f70489e0, str7, null, null, false, a.SOURCE_SIZE, EnumC3607i0.SQUARE, num4, iE0, false);
        }
        if ((j11 & 4196352) != 0) {
            str = str3;
            e.a(this.f70490f0, str);
        } else {
            str = str3;
        }
        if ((j11 & 4200448) != 0) {
            T1.c(this.f70490f0, z17, str);
        }
        if ((j11 & 4194560) != 0) {
            T1.n(this.f70494j0, f10);
        }
        if (j21 != 0) {
            G0.A(this.f70495k0, iE1, 0.0f);
        }
        if ((j11 & 4202496) != 0) {
            this.f70497m0.setVisibility(i12);
        }
        if ((j11 & 4195328) != 0) {
            this.f70498n0.o0(c3348b);
        }
        if ((j11 & 4194368) != 0) {
            I2.a.a(this.f70500p0, z16);
        }
        this.f70482X.m();
        this.f70499o0.m();
        this.f70498n0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f70622J0 != 0) {
                    return true;
                }
                return this.f70482X.v() || this.f70499o0.v() || this.f70498n0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70622J0 = 4194304L;
        }
        this.f70482X.x();
        this.f70499o0.x();
        this.f70498n0.x();
        b0();
    }
}
