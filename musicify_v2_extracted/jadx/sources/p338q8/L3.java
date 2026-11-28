package p338q8;

import I2.e;
import android.graphics.drawable.ColorDrawable;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.C;
import androidx.lifecycle.H;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.C3348b;
import com.apple.android.music.playback.BR;
import java.util.List;
import p020ai.u;
import p199j7.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class L3 extends J3 {

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public static final ViewDataBinding.f f70412H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public static final SparseIntArray f70413I0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public long f70414G0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(21);
        f70412H0 = fVar;
        fVar.a(0, new String[]{"social_badges", "button_group_play_shuffle_buttons", "button_group_play_shuffle_action_buttons"}, new int[]{12, 14, 15}, new int[]{R.layout.social_badges, R.layout.button_group_play_shuffle_buttons, R.layout.button_group_play_shuffle_action_buttons});
        fVar.a(7, new String[]{"product_header_audio_badges"}, new int[]{13}, new int[]{R.layout.product_header_audio_badges});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70413I0 = sparseIntArray;
        sparseIntArray.put(R.id.cover_art_begin, 16);
        sparseIntArray.put(R.id.cover_art_top, 17);
        sparseIntArray.put(R.id.gutter, 18);
        sparseIntArray.put(R.id.title_barrier, 19);
        sparseIntArray.put(R.id.bottom_margin, 20);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f70414G0 |= 1;
            }
            return true;
        }
        if (i10 == 1) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f70414G0 |= 2;
            }
            return true;
        }
        if (i10 == 2) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f70414G0 |= 4;
            }
            return true;
        }
        if (i10 == 3) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f70414G0 |= 8;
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
            this.f70414G0 |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void g0(C c10) {
        super.g0(c10);
        this.f70238o0.g0(c10);
        this.f70223Z.g0(c10);
        this.f70236m0.g0(c10);
        this.f70235l0.g0(c10);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (252 == i10) {
            this.f70249z0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f70414G0 |= 32;
            }
            notifyPropertyChanged(BR.isSelectAllChecked);
            b0();
            return true;
        }
        if (26 == i10) {
            this.f70241r0 = (Integer) obj;
            synchronized (this) {
                this.f70414G0 |= 64;
            }
            notifyPropertyChanged(26);
            b0();
            return true;
        }
        if (305 == i10) {
            this.f70247x0 = (String) obj;
            synchronized (this) {
                this.f70414G0 |= 128;
            }
            notifyPropertyChanged(BR.notes);
            b0();
            return true;
        }
        if (7 == i10) {
            this.f70219E0 = (C3348b) obj;
            synchronized (this) {
                this.f70414G0 |= 256;
            }
            notifyPropertyChanged(7);
            b0();
            return true;
        }
        if (441 == i10) {
            this.f70244u0 = (String) obj;
            synchronized (this) {
                this.f70414G0 |= 512;
            }
            notifyPropertyChanged(BR.title);
            b0();
            return true;
        }
        if (224 == i10) {
            this.f70217C0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f70414G0 |= 1024;
            }
            notifyPropertyChanged(224);
            b0();
            return true;
        }
        if (460 == i10) {
            this.f70242s0 = (String) obj;
            synchronized (this) {
                this.f70414G0 |= 2048;
            }
            notifyPropertyChanged(BR.videoAssetUrl);
            b0();
            return true;
        }
        if (205 == i10) {
            this.f70248y0 = (Boolean) obj;
            synchronized (this) {
                this.f70414G0 |= 4096;
            }
            notifyPropertyChanged(BR.isAddMusicMode);
            b0();
            return true;
        }
        if (94 == i10) {
            this.f70220F0 = (Integer) obj;
            return true;
        }
        if (32 == i10) {
            this.f70215A0 = (Integer) obj;
            synchronized (this) {
                this.f70414G0 |= 16384;
            }
            notifyPropertyChanged(32);
            b0();
            return true;
        }
        if (108 == i10) {
            this.f70246w0 = (String) obj;
            synchronized (this) {
                this.f70414G0 |= 32768;
            }
            notifyPropertyChanged(108);
            b0();
            return true;
        }
        if (424 == i10) {
            this.f70245v0 = (String) obj;
            synchronized (this) {
                this.f70414G0 |= 65536;
            }
            notifyPropertyChanged(BR.subtitle);
            b0();
            return true;
        }
        if (323 == i10) {
            this.f70243t0 = (Integer) obj;
            synchronized (this) {
                this.f70414G0 |= 131072;
            }
            notifyPropertyChanged(323);
            b0();
            return true;
        }
        if (211 == i10) {
            this.f70218D0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f70414G0 |= 262144;
            }
            notifyPropertyChanged(BR.isDarkArtwork);
            b0();
            return true;
        }
        if (339 == i10) {
            this.f70216B0 = (List) obj;
            synchronized (this) {
                this.f70414G0 |= 524288;
            }
            notifyPropertyChanged(339);
            b0();
            return true;
        }
        if (191 != i10) {
            return false;
        }
        H<String[]> h3 = (H) obj;
        m0(4, h3);
        this.f70240q0 = h3;
        synchronized (this) {
            this.f70414G0 |= 16;
        }
        notifyPropertyChanged(BR.imageUrls);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0095 A[PHI: r16
      0x0095: PHI (r16v2 long) = (r16v1 long), (r16v27 long) binds: [B:29:0x007c, B:36:0x0090] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        boolean z10;
        int i11;
        boolean z11;
        int i12;
        int i13;
        int i14;
        int i15;
        long j11;
        String[] strArr;
        boolean z12;
        boolean z13;
        Spanned spannedFromHtml;
        String str;
        synchronized (this) {
            j10 = this.f70414G0;
            this.f70414G0 = 0L;
        }
        boolean z14 = this.f70249z0;
        Integer num = this.f70241r0;
        String str2 = this.f70247x0;
        C3348b c3348b = this.f70219E0;
        String str3 = this.f70244u0;
        boolean z15 = this.f70217C0;
        String str4 = this.f70242s0;
        Boolean bool = this.f70248y0;
        Integer num2 = this.f70215A0;
        String str5 = this.f70246w0;
        String str6 = this.f70245v0;
        Integer num3 = this.f70243t0;
        boolean z16 = this.f70218D0;
        long j12 = j10;
        List<u<String, String, String>> list = this.f70216B0;
        H<String[]> h3 = this.f70240q0;
        long j13 = j12 & 1048704;
        if (j13 != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(str2);
            z10 = str2 == null;
            if (j13 != 0) {
                j12 |= zIsEmpty ? 268435456L : 134217728L;
            }
            if ((j12 & 1048704) != 0) {
                j12 |= z10 ? 17179869184L : 8589934592L;
            }
            i10 = zIsEmpty ? 8 : 0;
        } else {
            i10 = 0;
            z10 = false;
        }
        long j14 = j12 & 1050624;
        if (j14 != 0) {
            boolean zIsEmpty2 = TextUtils.isEmpty(str4);
            if (j14 != 0) {
                j12 |= zIsEmpty2 ? 16777216L : 8388608L;
            }
            if (zIsEmpty2) {
                i11 = 8;
            } else {
                i11 = 0;
            }
        } else {
            i11 = 0;
        }
        long j15 = j12 & 1052672;
        if (j15 != 0) {
            boolean zF0 = ViewDataBinding.f0(bool);
            if (j15 != 0) {
                j12 |= zF0 ? 274945015808L : 137472507904L;
            }
            boolean z17 = !zF0;
            int i16 = zF0 ? 8 : 0;
            i13 = zF0 ? 0 : 8;
            z11 = z17;
            i12 = i16;
        } else {
            z11 = false;
            i12 = 0;
            i13 = 0;
        }
        long j16 = j12 & 1081344;
        if (j16 != 0) {
            boolean z18 = str5 == null;
            if (j16 != 0) {
                j12 |= z18 ? 4294967296L : 2147483648L;
            }
            i14 = z18 ? 8 : 0;
        } else {
            i14 = 0;
        }
        long j17 = j12 & 1114112;
        if (j17 != 0) {
            boolean z19 = str6 == null;
            if (j17 != 0) {
                j12 |= z19 ? 4194304L : 2097152L;
            }
            i15 = z19 ? 2 : 1;
        } else {
            i15 = 0;
        }
        long j18 = j12 & 1179664;
        if (j18 != 0) {
            String[] value = h3 != null ? h3.getValue() : null;
            int length = value != null ? value.length : 0;
            String[] strArr2 = value;
            boolean z20 = length == 1;
            boolean z21 = length > 1;
            if (j18 != 0) {
                j12 = z20 ? j12 | 68719476736L : j12 | 34359738368L;
            }
            if ((j12 & 1179664) != 0) {
                j12 |= z21 ? 1073741824L : 536870912L;
            }
            long j19 = j12;
            z13 = z20;
            j11 = j19;
            z12 = z21;
            strArr = strArr2;
        } else {
            j11 = j12;
            strArr = null;
            z12 = false;
            z13 = false;
        }
        long j20 = j11 & 1572864;
        String str7 = ((j11 & 68719476736L) == 0 || strArr == null) ? null : (String) ViewDataBinding.r(strArr);
        long j21 = j11 & 1179664;
        if (j21 == 0 || !z12) {
            strArr = null;
        }
        long j22 = j11 & 1048704;
        if (j22 != 0) {
            spannedFromHtml = Html.fromHtml(z10 ? "" : str2);
        } else {
            spannedFromHtml = null;
        }
        if (j21 == 0 || !z13) {
            str7 = null;
        }
        if ((j11 & 1048640) != 0) {
            T1.m(this.f70222Y, num);
            this.f70223Z.o0(num);
            this.f70230g0.setBackground(new ColorDrawable(num.intValue()));
        }
        if ((j11 & 1310720) != 0) {
            this.f70223Z.q0(Boolean.valueOf(z16));
            T1.j(this.f70227d0, Boolean.valueOf(z16));
            this.f70229f0.setDarkBg(z16);
            T1.p(this.f70231h0, Boolean.valueOf(z16), null, null);
            T1.j(this.f70231h0, Boolean.valueOf(z16));
            this.f70235l0.q0(Boolean.valueOf(z16));
            this.f70236m0.p0(Boolean.valueOf(z16));
        }
        if ((j11 & 1064960) != 0) {
            this.f70223Z.p0(num2);
        }
        if ((j11 & 1310784) != 0) {
            T1.k(this.f70226c0, Boolean.valueOf(z16), num);
            T1.k(this.f70228e0, Boolean.valueOf(z16), num);
            T1.k(this.f70229f0, Boolean.valueOf(z16), num);
            T1.l(this.f70234k0, num, Boolean.valueOf(z16));
        }
        if ((j11 & 1114112) != 0) {
            e.a(this.f70227d0, str6);
            if (ViewDataBinding.f30553L >= 16) {
                this.f70227d0.setImportantForAccessibility(i15);
            }
        }
        if ((j11 & 1052672) != 0) {
            this.f70227d0.setEnabled(z11);
            this.f70235l0.f30564d.setVisibility(i12);
            this.f70237n0.setVisibility(i13);
        }
        if ((j11 & 1081344) != 0) {
            e.a(this.f70228e0, str5);
            this.f70228e0.setVisibility(i14);
        }
        if (j22 != 0) {
            e.a(this.f70229f0, spannedFromHtml);
            this.f70229f0.setVisibility(i10);
        }
        if ((j11 & 1048576) != 0) {
            this.f70230g0.setDefaultBackgroundVisible(false);
            this.f70235l0.r0(false);
            AbstractC6020n1 abstractC6020n1 = this.f70235l0;
            Boolean bool2 = Boolean.TRUE;
            abstractC6020n1.p0(bool2);
            this.f70236m0.q0(false);
            this.f70236m0.r0(bool2);
        }
        if (j21 != 0) {
            G0.m((InterfaceC6171w0) this.f30570k, this.f70230g0, str7, null, a.BOUNDED_BOX, EnumC3607i0.SQUARE, strArr, num3, null, 0.0f, null);
        }
        if ((j11 & 1049088) != 0) {
            str = str3;
            e.a(this.f70231h0, str);
        } else {
            str = str3;
        }
        if ((j11 & 1050112) != 0) {
            T1.c(this.f70231h0, z15, str);
        }
        if ((j11 & 1048832) != 0) {
            this.f70235l0.o0(c3348b);
        }
        if ((j11 & 1048608) != 0) {
            I2.a.a(this.f70237n0, z14);
        }
        if (j20 != 0) {
            this.f70238o0.q0(list);
        }
        if ((j11 & 1050624) != 0) {
            this.f70239p0.setVisibility(i11);
        }
        this.f70238o0.m();
        this.f70223Z.m();
        this.f70236m0.m();
        this.f70235l0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f70414G0 != 0) {
                    return true;
                }
                return this.f70238o0.v() || this.f70223Z.v() || this.f70236m0.v() || this.f70235l0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70414G0 = 1048576L;
        }
        this.f70238o0.x();
        this.f70223Z.x();
        this.f70236m0.x();
        this.f70235l0.x();
        b0();
    }
}
