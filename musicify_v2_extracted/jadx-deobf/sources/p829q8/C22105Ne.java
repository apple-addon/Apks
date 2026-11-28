package p829q8;

import ai.C8544u;
import android.content.res.Resources;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import java.util.List;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.Ne */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22105Ne extends AbstractC22088Me {

    /* JADX INFO: renamed from: w0 */
    public static final ViewDataBinding.C8869f f72381w0;

    /* JADX INFO: renamed from: u0 */
    public final AbstractC22171Rd f72382u0;

    /* JADX INFO: renamed from: v0 */
    public long f72383v0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(8);
        f72381w0 = c8869f;
        c8869f.m11700a(0, new String[]{"calendar_badge_extra_small", "social_badges"}, new int[]{6, 7}, new int[]{R.layout.calendar_badge_extra_small, R.layout.social_badges});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22105Ne(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 8, f72381w0, null);
        super(interfaceC8877f, view, (AbstractC22714x1) objArrM11671C[6], (CustomImageView) objArrM11671C[2], (FrameLayout) objArrM11671C[1], (CustomTextView) objArrM11671C[5], (CustomTextView) objArrM11671C[4], (ConstraintLayout) objArrM11671C[0], (CustomTextView) objArrM11671C[3]);
        this.f72383v0 = -1L;
        AbstractC22714x1 abstractC22714x1 = this.f72289X;
        if (abstractC22714x1 != null) {
            abstractC22714x1.f31024l = this;
        }
        this.f72290Y.setTag(null);
        this.f72291Z.setTag(null);
        AbstractC22171Rd abstractC22171Rd = (AbstractC22171Rd) objArrM11671C[7];
        this.f72382u0 = abstractC22171Rd;
        if (abstractC22171Rd != null) {
            abstractC22171Rd.f31024l = this;
        }
        this.f72292a0.setTag(null);
        this.f72293b0.setTag(null);
        this.f72294c0.setTag(null);
        this.f72295d0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f72383v0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (186 == i10) {
            this.f72304m0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f72383v0 |= 2;
            }
            notifyPropertyChanged(C13449BR.imageAspectRatio);
            m11684b0();
            return true;
        }
        if (224 == i10) {
            this.f72307p0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72383v0 |= 4;
            }
            notifyPropertyChanged(224);
            m11684b0();
            return true;
        }
        if (223 == i10) {
            this.f72306o0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72383v0 |= 8;
            }
            notifyPropertyChanged(C13449BR.isExplicit);
            m11684b0();
            return true;
        }
        if (41 == i10) {
            this.f72305n0 = (List) obj;
            synchronized (this) {
                this.f72383v0 |= 16;
            }
            notifyPropertyChanged(41);
            m11684b0();
            return true;
        }
        if (26 == i10) {
            this.f72297f0 = (String) obj;
            synchronized (this) {
                this.f72383v0 |= 32;
            }
            notifyPropertyChanged(26);
            m11684b0();
            return true;
        }
        if (425 == i10) {
            this.f72302k0 = (String) obj;
            synchronized (this) {
                this.f72383v0 |= 64;
            }
            notifyPropertyChanged(C13449BR.subtitle2);
            m11684b0();
            return true;
        }
        if (295 == i10) {
            this.f72308q0 = (String) obj;
            synchronized (this) {
                this.f72383v0 |= 128;
            }
            notifyPropertyChanged(C13449BR.month);
            m11684b0();
            return true;
        }
        if (84 == i10) {
            this.f72311t0 = (Integer) obj;
            synchronized (this) {
                this.f72383v0 |= 256;
            }
            notifyPropertyChanged(84);
            m11684b0();
            return true;
        }
        if (190 == i10) {
            this.f72296e0 = (String) obj;
            synchronized (this) {
                this.f72383v0 |= 512;
            }
            notifyPropertyChanged(C13449BR.imageUrl);
            m11684b0();
            return true;
        }
        if (424 == i10) {
            this.f72301j0 = (String) obj;
            synchronized (this) {
                this.f72383v0 |= 1024;
            }
            notifyPropertyChanged(C13449BR.subtitle);
            m11684b0();
            return true;
        }
        if (323 == i10) {
            this.f72298g0 = (Integer) obj;
            synchronized (this) {
                this.f72383v0 |= 2048;
            }
            notifyPropertyChanged(323);
            m11684b0();
            return true;
        }
        if (28 == i10) {
            this.f72299h0 = (EnumC12444i0) obj;
            synchronized (this) {
                this.f72383v0 |= 4096;
            }
            notifyPropertyChanged(28);
            m11684b0();
            return true;
        }
        if (131 == i10) {
            this.f72303l0 = (Integer) obj;
            synchronized (this) {
                this.f72383v0 |= 8192;
            }
            notifyPropertyChanged(131);
            m11684b0();
            return true;
        }
        if (103 == i10) {
            this.f72309r0 = (String) obj;
            synchronized (this) {
                this.f72383v0 |= 16384;
            }
            notifyPropertyChanged(103);
            m11684b0();
            return true;
        }
        if (441 == i10) {
            this.f72300i0 = (String) obj;
            synchronized (this) {
                this.f72383v0 |= 32768;
            }
            notifyPropertyChanged(C13449BR.title);
            m11684b0();
            return true;
        }
        if (211 != i10) {
            return false;
        }
        this.f72310s0 = (Boolean) obj;
        synchronized (this) {
            this.f72383v0 |= 65536;
        }
        notifyPropertyChanged(C13449BR.isDarkArtwork);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        String string;
        int i10;
        boolean z10;
        boolean z11;
        int i11;
        boolean z12;
        int i12;
        int iM11674e0;
        int i13;
        int i14;
        boolean z13;
        boolean zIsEmpty;
        Spanned spannedFromHtml;
        Spanned spannedFromHtml2;
        Boolean bool;
        String str;
        int i15;
        int i16;
        Resources resources;
        int i17;
        synchronized (this) {
            j10 = this.f72383v0;
            this.f72383v0 = 0L;
        }
        float f10 = this.f72304m0;
        boolean z14 = this.f72307p0;
        boolean z15 = this.f72306o0;
        List<C8544u<String, String, String>> list = this.f72305n0;
        String str2 = this.f72297f0;
        String str3 = this.f72302k0;
        String str4 = this.f72308q0;
        Integer num = this.f72311t0;
        String str5 = this.f72296e0;
        String str6 = this.f72301j0;
        Integer num2 = this.f72298g0;
        EnumC12444i0 enumC12444i0 = this.f72299h0;
        Integer num3 = this.f72303l0;
        long j11 = j10;
        String str7 = this.f72309r0;
        String str8 = this.f72300i0;
        long j12 = j11 & 131074;
        Boolean bool2 = this.f72310s0;
        int i18 = 0;
        if (j12 != 0) {
            boolean z16 = f10 > 1.0f;
            if (j12 != 0) {
                j11 |= z16 ? 33554432L : 16777216L;
            }
            if (z16) {
                resources = this.f72291Z.getResources();
                i17 = R.string.widescreen_dimension_ratio;
            } else {
                resources = this.f72291Z.getResources();
                i17 = R.string.square_dimension_ratio;
            }
            string = resources.getString(i17);
        } else {
            str3 = str3;
            string = null;
        }
        long j13 = j11 & 131136;
        if (j13 != 0) {
            boolean zIsEmpty2 = TextUtils.isEmpty(str3);
            z10 = str3 == null;
            if (j13 != 0) {
                j11 |= zIsEmpty2 ? 2097152L : 1048576L;
            }
            if ((j11 & 131136) != 0) {
                j11 |= z10 ? 137438953472L : 68719476736L;
            }
            i10 = zIsEmpty2 ? 8 : 0;
        } else {
            i10 = 0;
            z10 = false;
        }
        long j14 = j11 & 196864;
        if (j14 != 0) {
            z11 = num != null;
            if (j14 != 0) {
                j11 |= z11 ? 524288L : 262144L;
            }
        } else {
            z11 = false;
        }
        if ((j11 & 145920) != 0) {
            long j15 = j11 & 135168;
            if (j15 != 0) {
                z12 = enumC12444i0 == EnumC12444i0.CIRCLE;
                if (j15 != 0) {
                    j11 |= z12 ? 2241972928512L : 1120986464256L;
                }
                i15 = z12 ? 17 : 8388611;
                i16 = z12 ? 4 : 5;
            } else {
                z12 = false;
                i15 = 0;
                i16 = 0;
            }
            iM11674e0 = ViewDataBinding.m11674e0(num3);
            i11 = i15;
            i12 = i16;
        } else {
            i11 = 0;
            z12 = false;
            i12 = 0;
            iM11674e0 = 0;
        }
        long j16 = j11 & 132096;
        if (j16 != 0) {
            boolean z17 = str6 == null;
            boolean zIsEmpty3 = TextUtils.isEmpty(str6);
            if (j16 != 0) {
                j11 |= z17 ? 536870912L : 268435456L;
            }
            if ((j11 & 132096) != 0) {
                j11 |= zIsEmpty3 ? 2281701376L : 1140850688L;
            }
            i13 = zIsEmpty3 ? 2 : 1;
            z13 = z17;
            i14 = zIsEmpty3 ? 8 : 0;
        } else {
            i13 = 0;
            i14 = 0;
            z13 = false;
        }
        long j17 = j11 & 147584;
        if (j17 != 0) {
            zIsEmpty = TextUtils.isEmpty(str7);
            if (j17 != 0) {
                j11 = zIsEmpty ? j11 | 8388608 : j11 | 4194304;
            }
        } else {
            zIsEmpty = false;
        }
        if ((j11 & 132096) != 0) {
            spannedFromHtml = Html.fromHtml(z13 ? "" : str6);
        } else {
            spannedFromHtml = null;
        }
        boolean zIsEmpty4 = (j11 & 8388608) != 0 ? TextUtils.isEmpty(str4) : false;
        if ((j11 & 131136) != 0) {
            if (z10) {
                str3 = "";
            }
            spannedFromHtml2 = Html.fromHtml(str3);
        } else {
            spannedFromHtml2 = null;
        }
        if ((j11 & 196864) != 0) {
            if (!z11) {
                bool2 = null;
            }
            bool = bool2;
        } else {
            bool = null;
        }
        long j18 = j11 & 147584;
        if (j18 != 0) {
            if (!zIsEmpty) {
                zIsEmpty4 = false;
            }
            if (j18 != 0) {
                j11 |= zIsEmpty4 ? 549755813888L : 274877906944L;
            }
            if (zIsEmpty4) {
                i18 = 8;
            }
        }
        long j19 = j11;
        int i19 = i18;
        Spanned spanned = spannedFromHtml;
        if ((j19 & 147584) != 0) {
            this.f72289X.f31017d.setVisibility(i19);
        }
        if ((j19 & 131072) != 0) {
            this.f72289X.mo29077o0(ViewDataBinding.m11677p(this.f31017d, R.color.secondary_background_color));
            this.f72289X.mo29079q0(ViewDataBinding.m11677p(this.f31017d, R.color.label_color));
            this.f72289X.mo29081s0(ViewDataBinding.m11677p(this.f31017d, R.color.color_primary));
        }
        if ((j19 & 147456) != 0) {
            this.f72289X.mo29078p0(str7);
        }
        if ((j19 & 131200) != 0) {
            this.f72289X.mo29080r0(str4);
        }
        if ((j19 & 131074) != 0) {
            this.f72290Y.setAspectRatio(f10);
            C21972G0.m28610a(this.f72291Z, string);
        }
        if ((j19 & 135168) != 0) {
            this.f72290Y.setCircularImage(z12);
            this.f72292a0.setGravity(i11);
            this.f72293b0.setGravity(i11);
            this.f72295d0.setGravity(i11);
            if (ViewDataBinding.f31006L >= 17) {
                this.f72292a0.setTextAlignment(i12);
                this.f72293b0.setTextAlignment(i12);
                this.f72295d0.setTextAlignment(i12);
            }
        }
        if ((j19 & 131104) != 0) {
            this.f72290Y.setBackgroundColor(str2);
        }
        if ((j19 & 145920) != 0) {
            C21972G0.m28623n((InterfaceC22696w0) this.f31023k, this.f72290Y, str5, null, null, false, null, enumC12444i0, num2, iM11674e0, false);
        }
        if ((j19 & 131088) != 0) {
            this.f72382u0.mo28736q0(list);
        }
        if ((j19 & 131136) != 0) {
            C2177e.m3548a(this.f72292a0, spannedFromHtml2);
            this.f72292a0.setVisibility(i10);
        }
        if ((j19 & 196864) != 0) {
            Boolean bool3 = bool;
            C22193T1.m28773k(this.f72292a0, bool3, num);
            C22193T1.m28773k(this.f72293b0, bool3, num);
            C22193T1.m28777o(this.f72295d0, bool3, num);
            C22193T1.m28778p(this.f72295d0, bool3, num, null);
            C22193T1.m28772j(this.f72295d0, bool3);
        }
        if ((j19 & 132096) != 0) {
            C2177e.m3548a(this.f72293b0, spanned);
            this.f72293b0.setVisibility(i14);
            this.f72295d0.setMaxLines(i13);
        }
        if ((j19 & 163840) != 0) {
            str = str8;
            C2177e.m3548a(this.f72295d0, str);
        } else {
            str = str8;
        }
        if ((j19 & 163852) != 0) {
            C22193T1.m28763a(this.f72295d0, z15, z14, str);
        }
        this.f72289X.m11692m();
        this.f72382u0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f72383v0 != 0) {
                    return true;
                }
                return this.f72289X.mo11696v() || this.f72382u0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72383v0 = 131072L;
        }
        this.f72289X.mo11697x();
        this.f72382u0.mo11697x();
        m11684b0();
    }
}
