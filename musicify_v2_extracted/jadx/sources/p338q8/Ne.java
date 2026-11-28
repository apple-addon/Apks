package p338q8;

import I2.e;
import android.content.res.Resources;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;
import java.util.List;
import p020ai.u;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Ne extends Me {

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final ViewDataBinding.f f70673w0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final Rd f70674u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public long f70675v0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(8);
        f70673w0 = fVar;
        fVar.a(0, new String[]{"calendar_badge_extra_small", "social_badges"}, new int[]{6, 7}, new int[]{R.layout.calendar_badge_extra_small, R.layout.social_badges});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Ne(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 8, f70673w0, null);
        super(fVar, view, (AbstractC6189x1) objArrC[6], (CustomImageView) objArrC[2], (FrameLayout) objArrC[1], (CustomTextView) objArrC[5], (CustomTextView) objArrC[4], (ConstraintLayout) objArrC[0], (CustomTextView) objArrC[3]);
        this.f70675v0 = -1L;
        AbstractC6189x1 abstractC6189x1 = this.f70581X;
        if (abstractC6189x1 != null) {
            abstractC6189x1.l = this;
        }
        this.f70582Y.setTag(null);
        this.f70583Z.setTag(null);
        Rd rd2 = (Rd) objArrC[7];
        this.f70674u0 = rd2;
        if (rd2 != null) {
            rd2.l = this;
        }
        this.f70584a0.setTag(null);
        this.f70585b0.setTag(null);
        this.f70586c0.setTag(null);
        this.f70587d0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f70675v0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (186 == i10) {
            this.f70596m0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f70675v0 |= 2;
            }
            notifyPropertyChanged(BR.imageAspectRatio);
            b0();
            return true;
        }
        if (224 == i10) {
            this.f70599p0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f70675v0 |= 4;
            }
            notifyPropertyChanged(224);
            b0();
            return true;
        }
        if (223 == i10) {
            this.f70598o0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f70675v0 |= 8;
            }
            notifyPropertyChanged(BR.isExplicit);
            b0();
            return true;
        }
        if (41 == i10) {
            this.f70597n0 = (List) obj;
            synchronized (this) {
                this.f70675v0 |= 16;
            }
            notifyPropertyChanged(41);
            b0();
            return true;
        }
        if (26 == i10) {
            this.f70589f0 = (String) obj;
            synchronized (this) {
                this.f70675v0 |= 32;
            }
            notifyPropertyChanged(26);
            b0();
            return true;
        }
        if (425 == i10) {
            this.f70594k0 = (String) obj;
            synchronized (this) {
                this.f70675v0 |= 64;
            }
            notifyPropertyChanged(BR.subtitle2);
            b0();
            return true;
        }
        if (295 == i10) {
            this.f70600q0 = (String) obj;
            synchronized (this) {
                this.f70675v0 |= 128;
            }
            notifyPropertyChanged(BR.month);
            b0();
            return true;
        }
        if (84 == i10) {
            this.f70603t0 = (Integer) obj;
            synchronized (this) {
                this.f70675v0 |= 256;
            }
            notifyPropertyChanged(84);
            b0();
            return true;
        }
        if (190 == i10) {
            this.f70588e0 = (String) obj;
            synchronized (this) {
                this.f70675v0 |= 512;
            }
            notifyPropertyChanged(BR.imageUrl);
            b0();
            return true;
        }
        if (424 == i10) {
            this.f70593j0 = (String) obj;
            synchronized (this) {
                this.f70675v0 |= 1024;
            }
            notifyPropertyChanged(BR.subtitle);
            b0();
            return true;
        }
        if (323 == i10) {
            this.f70590g0 = (Integer) obj;
            synchronized (this) {
                this.f70675v0 |= 2048;
            }
            notifyPropertyChanged(323);
            b0();
            return true;
        }
        if (28 == i10) {
            this.f70591h0 = (EnumC3607i0) obj;
            synchronized (this) {
                this.f70675v0 |= 4096;
            }
            notifyPropertyChanged(28);
            b0();
            return true;
        }
        if (131 == i10) {
            this.f70595l0 = (Integer) obj;
            synchronized (this) {
                this.f70675v0 |= 8192;
            }
            notifyPropertyChanged(131);
            b0();
            return true;
        }
        if (103 == i10) {
            this.f70601r0 = (String) obj;
            synchronized (this) {
                this.f70675v0 |= 16384;
            }
            notifyPropertyChanged(103);
            b0();
            return true;
        }
        if (441 == i10) {
            this.f70592i0 = (String) obj;
            synchronized (this) {
                this.f70675v0 |= 32768;
            }
            notifyPropertyChanged(BR.title);
            b0();
            return true;
        }
        if (211 != i10) {
            return false;
        }
        this.f70602s0 = (Boolean) obj;
        synchronized (this) {
            this.f70675v0 |= 65536;
        }
        notifyPropertyChanged(BR.isDarkArtwork);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        String string;
        int i10;
        boolean z10;
        boolean z11;
        int i11;
        boolean z12;
        int i12;
        int iE0;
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
            j10 = this.f70675v0;
            this.f70675v0 = 0L;
        }
        float f10 = this.f70596m0;
        boolean z14 = this.f70599p0;
        boolean z15 = this.f70598o0;
        List<u<String, String, String>> list = this.f70597n0;
        String str2 = this.f70589f0;
        String str3 = this.f70594k0;
        String str4 = this.f70600q0;
        Integer num = this.f70603t0;
        String str5 = this.f70588e0;
        String str6 = this.f70593j0;
        Integer num2 = this.f70590g0;
        EnumC3607i0 enumC3607i0 = this.f70591h0;
        Integer num3 = this.f70595l0;
        long j11 = j10;
        String str7 = this.f70601r0;
        String str8 = this.f70592i0;
        long j12 = j11 & 131074;
        Boolean bool2 = this.f70602s0;
        int i18 = 0;
        if (j12 != 0) {
            boolean z16 = f10 > 1.0f;
            if (j12 != 0) {
                j11 |= z16 ? 33554432L : 16777216L;
            }
            if (z16) {
                resources = this.f70583Z.getResources();
                i17 = R.string.widescreen_dimension_ratio;
            } else {
                resources = this.f70583Z.getResources();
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
                z12 = enumC3607i0 == EnumC3607i0.CIRCLE;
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
            iE0 = ViewDataBinding.e0(num3);
            i11 = i15;
            i12 = i16;
        } else {
            i11 = 0;
            z12 = false;
            i12 = 0;
            iE0 = 0;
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
            this.f70581X.f30564d.setVisibility(i19);
        }
        if ((j19 & 131072) != 0) {
            this.f70581X.o0(ViewDataBinding.p(this.f30564d, R.color.secondary_background_color));
            this.f70581X.q0(ViewDataBinding.p(this.f30564d, R.color.label_color));
            this.f70581X.s0(ViewDataBinding.p(this.f30564d, R.color.color_primary));
        }
        if ((j19 & 147456) != 0) {
            this.f70581X.p0(str7);
        }
        if ((j19 & 131200) != 0) {
            this.f70581X.r0(str4);
        }
        if ((j19 & 131074) != 0) {
            this.f70582Y.setAspectRatio(f10);
            G0.a(this.f70583Z, string);
        }
        if ((j19 & 135168) != 0) {
            this.f70582Y.setCircularImage(z12);
            this.f70584a0.setGravity(i11);
            this.f70585b0.setGravity(i11);
            this.f70587d0.setGravity(i11);
            if (ViewDataBinding.f30553L >= 17) {
                this.f70584a0.setTextAlignment(i12);
                this.f70585b0.setTextAlignment(i12);
                this.f70587d0.setTextAlignment(i12);
            }
        }
        if ((j19 & 131104) != 0) {
            this.f70582Y.setBackgroundColor(str2);
        }
        if ((j19 & 145920) != 0) {
            G0.n((InterfaceC6171w0) this.f30570k, this.f70582Y, str5, null, null, false, null, enumC3607i0, num2, iE0, false);
        }
        if ((j19 & 131088) != 0) {
            this.f70674u0.q0(list);
        }
        if ((j19 & 131136) != 0) {
            e.a(this.f70584a0, spannedFromHtml2);
            this.f70584a0.setVisibility(i10);
        }
        if ((j19 & 196864) != 0) {
            Boolean bool3 = bool;
            T1.k(this.f70584a0, bool3, num);
            T1.k(this.f70585b0, bool3, num);
            T1.o(this.f70587d0, bool3, num);
            T1.p(this.f70587d0, bool3, num, null);
            T1.j(this.f70587d0, bool3);
        }
        if ((j19 & 132096) != 0) {
            e.a(this.f70585b0, spanned);
            this.f70585b0.setVisibility(i14);
            this.f70587d0.setMaxLines(i13);
        }
        if ((j19 & 163840) != 0) {
            str = str8;
            e.a(this.f70587d0, str);
        } else {
            str = str8;
        }
        if ((j19 & 163852) != 0) {
            T1.a(this.f70587d0, z15, z14, str);
        }
        this.f70581X.m();
        this.f70674u0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f70675v0 != 0) {
                    return true;
                }
                return this.f70581X.v() || this.f70674u0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70675v0 = 131072L;
        }
        this.f70581X.x();
        this.f70674u0.x();
        b0();
    }
}
