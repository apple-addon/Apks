package p829q8;

import android.text.Html;
import android.text.Spanned;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.d4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22369d4 extends AbstractC22351c4 {

    /* JADX INFO: renamed from: i0 */
    public final CustomImageView f73824i0;

    /* JADX INFO: renamed from: j0 */
    public final Space f73825j0;

    /* JADX INFO: renamed from: k0 */
    public long f73826k0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22369d4(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 6, null, null);
        super(interfaceC8877f, view, (CustomTextView) objArrM11671C[4], (CustomTextView) objArrM11671C[5], (CustomTextView) objArrM11671C[2]);
        this.f73826k0 = -1L;
        this.f73685X.setTag(null);
        this.f73686Y.setTag(null);
        ((LinearLayout) objArrM11671C[0]).setTag(null);
        CustomImageView customImageView = (CustomImageView) objArrM11671C[1];
        this.f73824i0 = customImageView;
        customImageView.setTag(null);
        Space space = (Space) objArrM11671C[3];
        this.f73825j0 = space;
        space.setTag(null);
        this.f73687Z.setTag(null);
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
            this.f73693f0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f73826k0 |= 1;
            }
            notifyPropertyChanged(C13449BR.imageAspectRatio);
            m11684b0();
            return true;
        }
        if (224 == i10) {
            this.f73694g0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73826k0 |= 2;
            }
            notifyPropertyChanged(224);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (190 == i10) {
            this.f73692e0 = (String) obj;
            synchronized (this) {
                this.f73826k0 |= 8;
            }
            notifyPropertyChanged(C13449BR.imageUrl);
            m11684b0();
            return true;
        }
        if (223 == i10) {
            this.f73695h0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73826k0 |= 16;
            }
            notifyPropertyChanged(C13449BR.isExplicit);
            m11684b0();
            return true;
        }
        if (108 == i10) {
            this.f73690c0 = (String) obj;
            synchronized (this) {
                this.f73826k0 |= 32;
            }
            notifyPropertyChanged(108);
            m11684b0();
            return true;
        }
        if (424 == i10) {
            this.f73689b0 = (String) obj;
            synchronized (this) {
                this.f73826k0 |= 64;
            }
            notifyPropertyChanged(C13449BR.subtitle);
            m11684b0();
            return true;
        }
        if (131 == i10) {
            this.f73691d0 = (Integer) obj;
            synchronized (this) {
                this.f73826k0 |= 128;
            }
            notifyPropertyChanged(131);
            m11684b0();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        this.f73688a0 = (String) obj;
        synchronized (this) {
            this.f73826k0 |= 256;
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
        EnumC12444i0 enumC12444i0;
        int i10;
        int i11;
        boolean z10;
        boolean z11;
        String str;
        synchronized (this) {
            j10 = this.f73826k0;
            this.f73826k0 = 0L;
        }
        float f10 = this.f73693f0;
        boolean z12 = this.f73694g0;
        String str2 = this.f73692e0;
        boolean z13 = this.f73695h0;
        String str3 = this.f73690c0;
        String str4 = this.f73689b0;
        Integer num = this.f73691d0;
        String str5 = this.f73688a0;
        Spanned spannedFromHtml = null;
        int i12 = 0;
        if ((j10 & 648) != 0) {
            int iM11674e0 = ViewDataBinding.m11674e0(num);
            long j12 = j10 & 640;
            j11 = 0;
            if (j12 != 0) {
                boolean z14 = iM11674e0 == 3;
                if (j12 != 0) {
                    j10 |= z14 ? 131072L : 65536L;
                }
                i10 = z14 ? 2 : 1;
            } else {
                i10 = 0;
            }
            boolean z15 = iM11674e0 == 6;
            if ((j10 & 648) != 0) {
                j10 |= z15 ? 8192L : 4096L;
            }
            enumC12444i0 = z15 ? EnumC12444i0.CIRCLE : EnumC12444i0.SQUARE;
        } else {
            j11 = 0;
            enumC12444i0 = null;
            i10 = 0;
        }
        long j13 = j10 & 544;
        if (j13 != j11) {
            z10 = str3 == null;
            if (j13 != j11) {
                j10 |= z10 ? 557056L : 278528L;
            }
            i11 = z10 ? 8 : 0;
        } else {
            i11 = 0;
            z10 = false;
        }
        long j14 = j10 & 576;
        if (j14 != j11) {
            boolean z16 = str4 == null;
            if (j14 != j11) {
                j10 |= z16 ? 2048L : 1024L;
            }
            if (z16) {
                i12 = 8;
            }
        }
        int i13 = i12;
        long j15 = j10 & 544;
        if (j15 != j11) {
            if (z10) {
                str3 = "";
            }
            spannedFromHtml = Html.fromHtml(str3);
        }
        Spanned spanned = spannedFromHtml;
        if ((j10 & 576) != j11) {
            C2177e.m3548a(this.f73685X, str4);
            this.f73685X.setVisibility(i13);
            this.f73825j0.setVisibility(i13);
        }
        if (j15 != j11) {
            C2177e.m3548a(this.f73686Y, spanned);
            this.f73686Y.setVisibility(i11);
        }
        if ((513 & j10) != j11) {
            this.f73824i0.setAspectRatio(f10);
        }
        if ((j10 & 648) != j11) {
            z11 = z13;
            EnumC12444i0 enumC12444i1 = enumC12444i0;
            str = str5;
            C21972G0.m28623n((InterfaceC22696w0) this.f31023k, this.f73824i0, str2, null, null, false, null, enumC12444i1, null, 0, false);
        } else {
            z11 = z13;
            str = str5;
        }
        if ((j10 & 640) != j11) {
            this.f73687Z.setMaxLines(i10);
        }
        if ((768 & j10) != j11) {
            C2177e.m3548a(this.f73687Z, str);
        }
        if ((j10 & 786) != j11) {
            C22193T1.m28763a(this.f73687Z, z11, z12, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73826k0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73826k0 = 512L;
        }
        m11684b0();
    }
}
