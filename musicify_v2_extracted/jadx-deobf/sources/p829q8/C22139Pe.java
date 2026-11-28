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
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import java.util.List;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.Pe */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22139Pe extends AbstractC22122Oe {

    /* JADX INFO: renamed from: r0 */
    public static final ViewDataBinding.C8869f f72560r0;

    /* JADX INFO: renamed from: p0 */
    public final AbstractC22171Rd f72561p0;

    /* JADX INFO: renamed from: q0 */
    public long f72562q0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(6);
        f72560r0 = c8869f;
        c8869f.m11700a(0, new String[]{"social_badges"}, new int[]{5}, new int[]{R.layout.social_badges});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22139Pe(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 6, f72560r0, null);
        CustomImageView customImageView = (CustomImageView) objArrM11671C[2];
        super(view, (FrameLayout) objArrM11671C[1], (ConstraintLayout) objArrM11671C[0], interfaceC8877f, customImageView, (CustomTextView) objArrM11671C[4], (CustomTextView) objArrM11671C[3]);
        this.f72562q0 = -1L;
        this.f72474X.setTag(null);
        this.f72475Y.setTag(null);
        AbstractC22171Rd abstractC22171Rd = (AbstractC22171Rd) objArrM11671C[5];
        this.f72561p0 = abstractC22171Rd;
        if (abstractC22171Rd != null) {
            abstractC22171Rd.f31024l = this;
        }
        this.f72476Z.setTag(null);
        this.f72477a0.setTag(null);
        this.f72478b0.setTag(null);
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
            this.f72562q0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: g0 */
    public final void mo11685g0(InterfaceC9131C interfaceC9131C) {
        super.mo11685g0(interfaceC9131C);
        this.f72561p0.mo11685g0(interfaceC9131C);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (186 == i10) {
            this.f72488l0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f72562q0 |= 2;
            }
            notifyPropertyChanged(C13449BR.imageAspectRatio);
            m11684b0();
            return true;
        }
        if (224 == i10) {
            this.f72489m0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72562q0 |= 4;
            }
            notifyPropertyChanged(224);
            m11684b0();
            return true;
        }
        if (223 == i10) {
            this.f72490n0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72562q0 |= 8;
            }
            notifyPropertyChanged(C13449BR.isExplicit);
            m11684b0();
            return true;
        }
        if (209 == i10) {
            this.f72481e0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72562q0 |= 16;
            }
            notifyPropertyChanged(C13449BR.isCloudIdUniversal);
            m11684b0();
            return true;
        }
        if (41 == i10) {
            this.f72491o0 = (List) obj;
            synchronized (this) {
                this.f72562q0 |= 32;
            }
            notifyPropertyChanged(41);
            m11684b0();
            return true;
        }
        if (26 == i10) {
            this.f72482f0 = (String) obj;
            synchronized (this) {
                this.f72562q0 |= 64;
            }
            notifyPropertyChanged(26);
            m11684b0();
            return true;
        }
        if (80 == i10) {
            this.f72480d0 = (String) obj;
            synchronized (this) {
                this.f72562q0 |= 128;
            }
            notifyPropertyChanged(80);
            m11684b0();
            return true;
        }
        if (424 == i10) {
            this.f72486j0 = (String) obj;
            synchronized (this) {
                this.f72562q0 |= 256;
            }
            notifyPropertyChanged(C13449BR.subtitle);
            m11684b0();
            return true;
        }
        if (323 == i10) {
            this.f72483g0 = (Integer) obj;
            synchronized (this) {
                this.f72562q0 |= 512;
            }
            notifyPropertyChanged(323);
            m11684b0();
            return true;
        }
        if (28 == i10) {
            this.f72484h0 = (EnumC12444i0) obj;
            synchronized (this) {
                this.f72562q0 |= 1024;
            }
            notifyPropertyChanged(28);
            m11684b0();
            return true;
        }
        if (131 == i10) {
            this.f72487k0 = (Integer) obj;
            synchronized (this) {
                this.f72562q0 |= 2048;
            }
            notifyPropertyChanged(131);
            m11684b0();
            return true;
        }
        if (441 == i10) {
            this.f72485i0 = (String) obj;
            synchronized (this) {
                this.f72562q0 |= 4096;
            }
            notifyPropertyChanged(C13449BR.title);
            m11684b0();
            return true;
        }
        if (191 != i10) {
            return false;
        }
        AbstractC9138H<String[]> abstractC9138H = (AbstractC9138H) obj;
        m11693m0(0, abstractC9138H);
        this.f72479c0 = abstractC9138H;
        synchronized (this) {
            this.f72562q0 |= 1;
        }
        notifyPropertyChanged(C13449BR.imageUrls);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        String string;
        boolean z10;
        int i10;
        int i11;
        boolean z11;
        int i12;
        boolean z12;
        String[] strArr;
        int i13;
        Spanned spannedFromHtml;
        boolean z13;
        int i14;
        int i15;
        synchronized (this) {
            j10 = this.f72562q0;
            this.f72562q0 = 0L;
        }
        float f10 = this.f72488l0;
        boolean z14 = this.f72489m0;
        boolean z15 = this.f72490n0;
        boolean z16 = this.f72481e0;
        List<C8544u<String, String, String>> list = this.f72491o0;
        String str = this.f72482f0;
        String str2 = this.f72480d0;
        String str3 = this.f72486j0;
        Integer num = this.f72483g0;
        EnumC12444i0 enumC12444i0 = this.f72484h0;
        Integer num2 = this.f72487k0;
        String str4 = this.f72485i0;
        AbstractC9138H<String[]> abstractC9138H = this.f72479c0;
        long j11 = j10 & 8194;
        long j12 = j10;
        boolean z17 = false;
        if (j11 != 0) {
            boolean z18 = f10 > 1.0f;
            if (j11 != 0) {
                j12 |= z18 ? 131072L : 65536L;
            }
            string = z18 ? this.f72475Y.getResources().getString(R.string.widescreen_dimension_ratio) : this.f72475Y.getResources().getString(R.string.square_dimension_ratio);
        } else {
            string = null;
        }
        if ((j12 & 11921) != 0) {
            long j13 = j12 & 9216;
            if (j13 != 0) {
                z13 = enumC12444i0 == EnumC12444i0.CIRCLE;
                if (j13 != 0) {
                    j12 |= z13 ? 578813952L : 289406976L;
                }
                i14 = z13 ? 17 : 8388611;
                i15 = z13 ? 4 : 5;
            } else {
                z13 = false;
                i14 = 0;
                i15 = 0;
            }
            int iM11674e0 = ViewDataBinding.m11674e0(num2);
            String[] value = abstractC9138H != null ? abstractC9138H.getValue() : null;
            boolean z19 = z13;
            int length = value != null ? value.length : 0;
            strArr = value;
            z12 = length == 1;
            boolean z20 = length > 1;
            if ((j12 & 11921) != 0) {
                j12 = z12 ? j12 | 134217728 : j12 | 67108864;
            }
            if ((j12 & 11921) != 0) {
                j12 |= z20 ? 32768L : 16384L;
            }
            i10 = i14;
            i11 = i15;
            z11 = z20;
            z10 = z19;
            i12 = iM11674e0;
        } else {
            z10 = false;
            i10 = 0;
            i11 = 0;
            z11 = false;
            i12 = 0;
            z12 = false;
            strArr = null;
        }
        long j14 = j12 & 8448;
        if (j14 != 0) {
            z17 = str3 == null;
            boolean zIsEmpty = TextUtils.isEmpty(str3);
            if (j14 != 0) {
                j12 |= z17 ? 2097152L : 1048576L;
            }
            if ((j12 & 8448) != 0) {
                j12 |= zIsEmpty ? 524288L : 262144L;
            }
            i13 = zIsEmpty ? 2 : 1;
        } else {
            i13 = 0;
        }
        long j15 = j12 & 11921;
        String[] strArr2 = (j15 == 0 || !z11) ? null : strArr;
        String str5 = ((j12 & 134217728) == 0 || strArr == null) ? null : (String) ViewDataBinding.m11678r(strArr);
        long j16 = j12 & 8448;
        if (j16 != 0) {
            if (z17) {
                str3 = "";
            }
            spannedFromHtml = Html.fromHtml(str3);
        } else {
            spannedFromHtml = null;
        }
        String str6 = (j15 == 0 || !z12) ? null : str5;
        if ((j12 & 8194) != 0) {
            this.f72474X.setAspectRatio(f10);
            C21972G0.m28610a(this.f72475Y, string);
        }
        if ((j12 & 9216) != 0) {
            this.f72474X.setCircularImage(z10);
            this.f72476Z.setGravity(i10);
            this.f72478b0.setGravity(i10);
            if (ViewDataBinding.f31006L >= 17) {
                this.f72476Z.setTextAlignment(i11);
                this.f72478b0.setTextAlignment(i11);
            }
        }
        if ((j12 & 8256) != 0) {
            this.f72474X.setBackgroundColor(str);
        }
        if (j15 != 0) {
            C21972G0.m28623n((InterfaceC22696w0) this.f31023k, this.f72474X, str6, strArr2, str2, z16, null, enumC12444i0, num, i12, false);
        }
        if ((j12 & 8224) != 0) {
            this.f72561p0.mo28736q0(list);
        }
        if (j16 != 0) {
            C2177e.m3548a(this.f72476Z, spannedFromHtml);
            this.f72478b0.setMaxLines(i13);
        }
        if ((j12 & 12288) != 0) {
            C2177e.m3548a(this.f72478b0, str4);
        }
        if ((j12 & 12300) != 0) {
            C22193T1.m28763a(this.f72478b0, z15, z14, str4);
        }
        this.f72561p0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f72562q0 != 0) {
                    return true;
                }
                return this.f72561p0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72562q0 = 8192L;
        }
        this.f72561p0.mo11697x();
        m11684b0();
    }
}
