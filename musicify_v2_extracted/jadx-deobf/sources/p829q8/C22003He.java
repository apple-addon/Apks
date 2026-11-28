package p829q8;

import ai.C8544u;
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

/* JADX INFO: renamed from: q8.He */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22003He extends AbstractC21986Ge {

    /* JADX INFO: renamed from: s0 */
    public static final ViewDataBinding.C8869f f71831s0;

    /* JADX INFO: renamed from: q0 */
    public final AbstractC22171Rd f71832q0;

    /* JADX INFO: renamed from: r0 */
    public long f71833r0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(7);
        f71831s0 = c8869f;
        c8869f.m11700a(0, new String[]{"social_badges"}, new int[]{6}, new int[]{R.layout.social_badges});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22003He(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 7, f71831s0, null);
        super(interfaceC8877f, view, (CustomImageView) objArrM11671C[2], (FrameLayout) objArrM11671C[1], (CustomTextView) objArrM11671C[5], (CustomTextView) objArrM11671C[4], (ConstraintLayout) objArrM11671C[0], (CustomTextView) objArrM11671C[3]);
        this.f71833r0 = -1L;
        this.f71747X.setTag(null);
        this.f71748Y.setTag(null);
        AbstractC22171Rd abstractC22171Rd = (AbstractC22171Rd) objArrM11671C[6];
        this.f71832q0 = abstractC22171Rd;
        if (abstractC22171Rd != null) {
            abstractC22171Rd.f31024l = this;
        }
        this.f71749Z.setTag(null);
        this.f71750a0.setTag(null);
        this.f71751b0.setTag(null);
        this.f71752c0.setTag(null);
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
        if (186 == i10) {
            this.f71761l0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f71833r0 |= 1;
            }
            notifyPropertyChanged(C13449BR.imageAspectRatio);
            m11684b0();
            return true;
        }
        if (224 == i10) {
            this.f71764o0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71833r0 |= 2;
            }
            notifyPropertyChanged(224);
            m11684b0();
            return true;
        }
        if (223 == i10) {
            this.f71763n0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71833r0 |= 4;
            }
            notifyPropertyChanged(C13449BR.isExplicit);
            m11684b0();
            return true;
        }
        if (181 == i10) {
            this.f71765p0 = (Float) obj;
            synchronized (this) {
                this.f71833r0 |= 8;
            }
            notifyPropertyChanged(C13449BR.horizontalMarginOverride);
            m11684b0();
            return true;
        }
        if (41 == i10) {
            this.f71762m0 = (List) obj;
            synchronized (this) {
                this.f71833r0 |= 16;
            }
            notifyPropertyChanged(41);
            m11684b0();
            return true;
        }
        if (26 == i10) {
            this.f71754e0 = (String) obj;
            synchronized (this) {
                this.f71833r0 |= 32;
            }
            notifyPropertyChanged(26);
            m11684b0();
            return true;
        }
        if (425 == i10) {
            this.f71759j0 = (String) obj;
            synchronized (this) {
                this.f71833r0 |= 64;
            }
            notifyPropertyChanged(C13449BR.subtitle2);
            m11684b0();
            return true;
        }
        if (190 == i10) {
            this.f71753d0 = (String) obj;
            synchronized (this) {
                this.f71833r0 |= 128;
            }
            notifyPropertyChanged(C13449BR.imageUrl);
            m11684b0();
            return true;
        }
        if (424 == i10) {
            this.f71758i0 = (String) obj;
            synchronized (this) {
                this.f71833r0 |= 256;
            }
            notifyPropertyChanged(C13449BR.subtitle);
            m11684b0();
            return true;
        }
        if (323 == i10) {
            this.f71755f0 = (Integer) obj;
            synchronized (this) {
                this.f71833r0 |= 512;
            }
            notifyPropertyChanged(323);
            m11684b0();
            return true;
        }
        if (28 == i10) {
            this.f71756g0 = (EnumC12444i0) obj;
            synchronized (this) {
                this.f71833r0 |= 1024;
            }
            notifyPropertyChanged(28);
            m11684b0();
            return true;
        }
        if (131 == i10) {
            this.f71760k0 = (Integer) obj;
            synchronized (this) {
                this.f71833r0 |= 2048;
            }
            notifyPropertyChanged(131);
            m11684b0();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        this.f71757h0 = (String) obj;
        synchronized (this) {
            this.f71833r0 |= 4096;
        }
        notifyPropertyChanged(C13449BR.title);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        String string;
        int i10;
        boolean z10;
        boolean z11;
        int iM11674e0;
        int i11;
        Spanned spannedFromHtml;
        synchronized (this) {
            j10 = this.f71833r0;
            this.f71833r0 = 0L;
        }
        float f10 = this.f71761l0;
        boolean z12 = this.f71764o0;
        boolean z13 = this.f71763n0;
        Float f11 = this.f71765p0;
        List<C8544u<String, String, String>> list = this.f71762m0;
        String str = this.f71754e0;
        String str2 = this.f71759j0;
        String str3 = this.f71753d0;
        String str4 = this.f71758i0;
        Integer num = this.f71755f0;
        EnumC12444i0 enumC12444i0 = this.f71756g0;
        Integer num2 = this.f71760k0;
        String str5 = this.f71757h0;
        long j12 = j10 & 8193;
        Spanned spannedFromHtml2 = null;
        int i12 = 0;
        if (j12 != 0) {
            boolean z14 = f10 > 1.0f;
            if (j12 != 0) {
                j10 |= z14 ? 131072L : 65536L;
            }
            j11 = j10;
            string = this.f71748Y.getResources().getString(z14 ? R.string.widescreen_dimension_ratio : R.string.square_dimension_ratio);
        } else {
            j11 = j10;
            string = null;
        }
        float fM11673c0 = (j11 & 8200) != 0 ? ViewDataBinding.m11673c0(f11) : 0.0f;
        long j13 = j11 & 8256;
        if (j13 != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(str2);
            z10 = str2 == null;
            if (j13 != 0) {
                j11 |= zIsEmpty ? 32768L : 16384L;
            }
            if ((j11 & 8256) != 0) {
                j11 |= z10 ? 33554432L : 16777216L;
            }
            i10 = zIsEmpty ? 8 : 0;
        } else {
            i10 = 0;
            z10 = false;
        }
        if ((j11 & 11904) != 0) {
            long j14 = j11 & 9216;
            if (j14 != 0) {
                z11 = enumC12444i0 == EnumC12444i0.CIRCLE;
                if (j14 != 0) {
                    j11 |= z11 ? 8388608L : 4194304L;
                }
            } else {
                z11 = false;
            }
            iM11674e0 = ViewDataBinding.m11674e0(num2);
        } else {
            z11 = false;
            iM11674e0 = 0;
        }
        long j15 = j11 & 8448;
        if (j15 != 0) {
            int i13 = str4 != null ? 0 : 1;
            boolean zIsEmpty2 = TextUtils.isEmpty(str4);
            if (j15 != 0) {
                j11 |= i13 != 0 ? 524288L : 262144L;
            }
            if ((j11 & 8448) != 0) {
                j11 |= zIsEmpty2 ? 2097152L : 1048576L;
            }
            i11 = zIsEmpty2 ? 8 : 0;
            i12 = i13;
        } else {
            i11 = 0;
        }
        long j16 = j11 & 8448;
        if (j16 != 0) {
            if (i12 != 0) {
                str4 = "";
            }
            spannedFromHtml = Html.fromHtml(str4);
        } else {
            spannedFromHtml = null;
        }
        long j17 = j11 & 8256;
        if (j17 != 0) {
            if (z10) {
                str2 = "";
            }
            spannedFromHtml2 = Html.fromHtml(str2);
        }
        Spanned spanned = spannedFromHtml2;
        if ((j11 & 8193) != 0) {
            this.f71747X.setAspectRatio(f10);
            C21972G0.m28610a(this.f71748Y, string);
        }
        if ((j11 & 9216) != 0) {
            this.f71747X.setCircularImage(z11);
        }
        if ((j11 & 8224) != 0) {
            this.f71747X.setBackgroundColor(str);
        }
        if ((j11 & 11904) != 0) {
            C21972G0.m28623n((InterfaceC22696w0) this.f31023k, this.f71747X, str3, null, null, false, null, enumC12444i0, num, iM11674e0, false);
        }
        if ((j11 & 8208) != 0) {
            this.f71832q0.mo28736q0(list);
        }
        if (j17 != 0) {
            C2177e.m3548a(this.f71749Z, spanned);
            this.f71749Z.setVisibility(i10);
        }
        if (j16 != 0) {
            C2177e.m3548a(this.f71750a0, spannedFromHtml);
            this.f71750a0.setVisibility(i11);
        }
        if ((j11 & 8200) != 0) {
            C21972G0.m28635z(this.f71751b0, fM11673c0);
            C21972G0.m28634y(this.f71751b0, fM11673c0);
        }
        if ((j11 & 12288) != 0) {
            C2177e.m3548a(this.f71752c0, str5);
        }
        if ((j11 & 12294) != 0) {
            C22193T1.m28763a(this.f71752c0, z13, z12, str5);
        }
        this.f71832q0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f71833r0 != 0) {
                    return true;
                }
                return this.f71832q0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71833r0 = 8192L;
        }
        this.f71832q0.mo11697x();
        m11684b0();
    }
}
