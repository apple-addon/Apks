package p829q8;

import ai.C8544u;
import android.graphics.drawable.ColorDrawable;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.C11148b;
import com.apple.android.music.playback.C13449BR;
import java.util.List;
import p173I2.C2173a;
import p173I2.C2177e;
import p709j7.EnumC19326a;

/* JADX INFO: renamed from: q8.L3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22060L3 extends AbstractC22026J3 {

    /* JADX INFO: renamed from: H0 */
    public static final ViewDataBinding.C8869f f72120H0;

    /* JADX INFO: renamed from: I0 */
    public static final SparseIntArray f72121I0;

    /* JADX INFO: renamed from: G0 */
    public long f72122G0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(21);
        f72120H0 = c8869f;
        c8869f.m11700a(0, new String[]{"social_badges", "button_group_play_shuffle_buttons", "button_group_play_shuffle_action_buttons"}, new int[]{12, 14, 15}, new int[]{R.layout.social_badges, R.layout.button_group_play_shuffle_buttons, R.layout.button_group_play_shuffle_action_buttons});
        c8869f.m11700a(7, new String[]{"product_header_audio_badges"}, new int[]{13}, new int[]{R.layout.product_header_audio_badges});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72121I0 = sparseIntArray;
        sparseIntArray.put(R.id.cover_art_begin, 16);
        sparseIntArray.put(R.id.cover_art_top, 17);
        sparseIntArray.put(R.id.gutter, 18);
        sparseIntArray.put(R.id.title_barrier, 19);
        sparseIntArray.put(R.id.bottom_margin, 20);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f72122G0 |= 1;
            }
            return true;
        }
        if (i10 == 1) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f72122G0 |= 2;
            }
            return true;
        }
        if (i10 == 2) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f72122G0 |= 4;
            }
            return true;
        }
        if (i10 == 3) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f72122G0 |= 8;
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
            this.f72122G0 |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: g0 */
    public final void mo11685g0(InterfaceC9131C interfaceC9131C) {
        super.mo11685g0(interfaceC9131C);
        this.f71946o0.mo11685g0(interfaceC9131C);
        this.f71931Z.mo11685g0(interfaceC9131C);
        this.f71944m0.mo11685g0(interfaceC9131C);
        this.f71943l0.mo11685g0(interfaceC9131C);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (252 == i10) {
            this.f71957z0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72122G0 |= 32;
            }
            notifyPropertyChanged(C13449BR.isSelectAllChecked);
            m11684b0();
            return true;
        }
        if (26 == i10) {
            this.f71949r0 = (Integer) obj;
            synchronized (this) {
                this.f72122G0 |= 64;
            }
            notifyPropertyChanged(26);
            m11684b0();
            return true;
        }
        if (305 == i10) {
            this.f71955x0 = (String) obj;
            synchronized (this) {
                this.f72122G0 |= 128;
            }
            notifyPropertyChanged(C13449BR.notes);
            m11684b0();
            return true;
        }
        if (7 == i10) {
            this.f71927E0 = (C11148b) obj;
            synchronized (this) {
                this.f72122G0 |= 256;
            }
            notifyPropertyChanged(7);
            m11684b0();
            return true;
        }
        if (441 == i10) {
            this.f71952u0 = (String) obj;
            synchronized (this) {
                this.f72122G0 |= 512;
            }
            notifyPropertyChanged(C13449BR.title);
            m11684b0();
            return true;
        }
        if (224 == i10) {
            this.f71925C0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72122G0 |= 1024;
            }
            notifyPropertyChanged(224);
            m11684b0();
            return true;
        }
        if (460 == i10) {
            this.f71950s0 = (String) obj;
            synchronized (this) {
                this.f72122G0 |= 2048;
            }
            notifyPropertyChanged(C13449BR.videoAssetUrl);
            m11684b0();
            return true;
        }
        if (205 == i10) {
            this.f71956y0 = (Boolean) obj;
            synchronized (this) {
                this.f72122G0 |= 4096;
            }
            notifyPropertyChanged(C13449BR.isAddMusicMode);
            m11684b0();
            return true;
        }
        if (94 == i10) {
            this.f71928F0 = (Integer) obj;
            return true;
        }
        if (32 == i10) {
            this.f71923A0 = (Integer) obj;
            synchronized (this) {
                this.f72122G0 |= 16384;
            }
            notifyPropertyChanged(32);
            m11684b0();
            return true;
        }
        if (108 == i10) {
            this.f71954w0 = (String) obj;
            synchronized (this) {
                this.f72122G0 |= 32768;
            }
            notifyPropertyChanged(108);
            m11684b0();
            return true;
        }
        if (424 == i10) {
            this.f71953v0 = (String) obj;
            synchronized (this) {
                this.f72122G0 |= 65536;
            }
            notifyPropertyChanged(C13449BR.subtitle);
            m11684b0();
            return true;
        }
        if (323 == i10) {
            this.f71951t0 = (Integer) obj;
            synchronized (this) {
                this.f72122G0 |= 131072;
            }
            notifyPropertyChanged(323);
            m11684b0();
            return true;
        }
        if (211 == i10) {
            this.f71926D0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72122G0 |= 262144;
            }
            notifyPropertyChanged(C13449BR.isDarkArtwork);
            m11684b0();
            return true;
        }
        if (339 == i10) {
            this.f71924B0 = (List) obj;
            synchronized (this) {
                this.f72122G0 |= 524288;
            }
            notifyPropertyChanged(339);
            m11684b0();
            return true;
        }
        if (191 != i10) {
            return false;
        }
        AbstractC9138H<String[]> abstractC9138H = (AbstractC9138H) obj;
        m11693m0(4, abstractC9138H);
        this.f71948q0 = abstractC9138H;
        synchronized (this) {
            this.f72122G0 |= 16;
        }
        notifyPropertyChanged(C13449BR.imageUrls);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0095 A[PHI: r16
      0x0095: PHI (r16v2 long) = (r16v1 long), (r16v27 long) binds: [B:29:0x007c, B:36:0x0090] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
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
            j10 = this.f72122G0;
            this.f72122G0 = 0L;
        }
        boolean z14 = this.f71957z0;
        Integer num = this.f71949r0;
        String str2 = this.f71955x0;
        C11148b c11148b = this.f71927E0;
        String str3 = this.f71952u0;
        boolean z15 = this.f71925C0;
        String str4 = this.f71950s0;
        Boolean bool = this.f71956y0;
        Integer num2 = this.f71923A0;
        String str5 = this.f71954w0;
        String str6 = this.f71953v0;
        Integer num3 = this.f71951t0;
        boolean z16 = this.f71926D0;
        long j12 = j10;
        List<C8544u<String, String, String>> list = this.f71924B0;
        AbstractC9138H<String[]> abstractC9138H = this.f71948q0;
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
            boolean zM11675f0 = ViewDataBinding.m11675f0(bool);
            if (j15 != 0) {
                j12 |= zM11675f0 ? 274945015808L : 137472507904L;
            }
            boolean z17 = !zM11675f0;
            int i16 = zM11675f0 ? 8 : 0;
            i13 = zM11675f0 ? 0 : 8;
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
            String[] value = abstractC9138H != null ? abstractC9138H.getValue() : null;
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
        String str7 = ((j11 & 68719476736L) == 0 || strArr == null) ? null : (String) ViewDataBinding.m11678r(strArr);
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
            C22193T1.m28775m(this.f71930Y, num);
            this.f71931Z.mo28587o0(num);
            this.f71938g0.setBackground(new ColorDrawable(num.intValue()));
        }
        if ((j11 & 1310720) != 0) {
            this.f71931Z.mo28589q0(Boolean.valueOf(z16));
            C22193T1.m28772j(this.f71935d0, Boolean.valueOf(z16));
            this.f71937f0.setDarkBg(z16);
            C22193T1.m28778p(this.f71939h0, Boolean.valueOf(z16), null, null);
            C22193T1.m28772j(this.f71939h0, Boolean.valueOf(z16));
            this.f71943l0.mo28988q0(Boolean.valueOf(z16));
            this.f71944m0.mo29047p0(Boolean.valueOf(z16));
        }
        if ((j11 & 1064960) != 0) {
            this.f71931Z.mo28588p0(num2);
        }
        if ((j11 & 1310784) != 0) {
            C22193T1.m28773k(this.f71934c0, Boolean.valueOf(z16), num);
            C22193T1.m28773k(this.f71936e0, Boolean.valueOf(z16), num);
            C22193T1.m28773k(this.f71937f0, Boolean.valueOf(z16), num);
            C22193T1.m28774l(this.f71942k0, num, Boolean.valueOf(z16));
        }
        if ((j11 & 1114112) != 0) {
            C2177e.m3548a(this.f71935d0, str6);
            if (ViewDataBinding.f31006L >= 16) {
                this.f71935d0.setImportantForAccessibility(i15);
            }
        }
        if ((j11 & 1052672) != 0) {
            this.f71935d0.setEnabled(z11);
            this.f71943l0.f31017d.setVisibility(i12);
            this.f71945n0.setVisibility(i13);
        }
        if ((j11 & 1081344) != 0) {
            C2177e.m3548a(this.f71936e0, str5);
            this.f71936e0.setVisibility(i14);
        }
        if (j22 != 0) {
            C2177e.m3548a(this.f71937f0, spannedFromHtml);
            this.f71937f0.setVisibility(i10);
        }
        if ((j11 & 1048576) != 0) {
            this.f71938g0.setDefaultBackgroundVisible(false);
            this.f71943l0.mo28989r0(false);
            AbstractC22544n1 abstractC22544n1 = this.f71943l0;
            Boolean bool2 = Boolean.TRUE;
            abstractC22544n1.mo28987p0(bool2);
            this.f71944m0.mo29048q0(false);
            this.f71944m0.mo29049r0(bool2);
        }
        if (j21 != 0) {
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f71938g0, str7, null, EnumC19326a.BOUNDED_BOX, EnumC12444i0.SQUARE, strArr, num3, null, 0.0f, null);
        }
        if ((j11 & 1049088) != 0) {
            str = str3;
            C2177e.m3548a(this.f71939h0, str);
        } else {
            str = str3;
        }
        if ((j11 & 1050112) != 0) {
            C22193T1.m28765c(this.f71939h0, z15, str);
        }
        if ((j11 & 1048832) != 0) {
            this.f71943l0.mo28986o0(c11148b);
        }
        if ((j11 & 1048608) != 0) {
            C2173a.m3547a(this.f71945n0, z14);
        }
        if (j20 != 0) {
            this.f71946o0.mo28736q0(list);
        }
        if ((j11 & 1050624) != 0) {
            this.f71947p0.setVisibility(i11);
        }
        this.f71946o0.m11692m();
        this.f71931Z.m11692m();
        this.f71944m0.m11692m();
        this.f71943l0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f72122G0 != 0) {
                    return true;
                }
                return this.f71946o0.mo11696v() || this.f71931Z.mo11696v() || this.f71944m0.mo11696v() || this.f71943l0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72122G0 = 1048576L;
        }
        this.f71946o0.mo11697x();
        this.f71931Z.mo11697x();
        this.f71944m0.mo11697x();
        this.f71943l0.mo11697x();
        m11684b0();
    }
}
