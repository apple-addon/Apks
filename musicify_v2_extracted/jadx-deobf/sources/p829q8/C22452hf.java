package p829q8;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.hf */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22452hf extends AbstractC22434gf {

    /* JADX INFO: renamed from: n0 */
    public static final SparseIntArray f74271n0;

    /* JADX INFO: renamed from: i0 */
    public final CustomTextView f74272i0;

    /* JADX INFO: renamed from: j0 */
    public final CustomTextView f74273j0;

    /* JADX INFO: renamed from: k0 */
    public final CustomTextView f74274k0;

    /* JADX INFO: renamed from: l0 */
    public final CustomTextView f74275l0;

    /* JADX INFO: renamed from: m0 */
    public long f74276m0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74271n0 = sparseIntArray;
        sparseIntArray.put(R.id.text_container, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22452hf(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 8, null, f74271n0);
        View view2 = (View) objArrM11671C[6];
        CustomImageView customImageView = (CustomImageView) objArrM11671C[1];
        super(view, view2, interfaceC8877f, customImageView);
        this.f74276m0 = -1L;
        m11689k(InterfaceC22696w0.class);
        this.f74184X.setTag(null);
        this.f74185Y.setTag(null);
        ((ConstraintLayout) objArrM11671C[0]).setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[2];
        this.f74272i0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[3];
        this.f74273j0 = customTextView2;
        customTextView2.setTag(null);
        CustomTextView customTextView3 = (CustomTextView) objArrM11671C[4];
        this.f74274k0 = customTextView3;
        customTextView3.setTag(null);
        CustomTextView customTextView4 = (CustomTextView) objArrM11671C[5];
        this.f74275l0 = customTextView4;
        customTextView4.setTag(null);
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
            this.f74190d0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f74276m0 |= 1;
            }
            notifyPropertyChanged(C13449BR.imageAspectRatio);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f74186Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f74276m0 |= 2;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (190 == i10) {
            this.f74192f0 = (String) obj;
            synchronized (this) {
                this.f74276m0 |= 4;
            }
            notifyPropertyChanged(C13449BR.imageUrl);
            m11684b0();
            return true;
        }
        if (108 == i10) {
            this.f74189c0 = (String) obj;
            synchronized (this) {
                this.f74276m0 |= 8;
            }
            notifyPropertyChanged(108);
            m11684b0();
            return true;
        }
        if (424 == i10) {
            this.f74188b0 = (String) obj;
            synchronized (this) {
                this.f74276m0 |= 16;
            }
            notifyPropertyChanged(C13449BR.subtitle);
            m11684b0();
            return true;
        }
        if (323 == i10) {
            this.f74194h0 = (Integer) obj;
            synchronized (this) {
                this.f74276m0 |= 32;
            }
            notifyPropertyChanged(323);
            m11684b0();
            return true;
        }
        if (26 == i10) {
            this.f74191e0 = (String) obj;
            synchronized (this) {
                this.f74276m0 |= 64;
            }
            notifyPropertyChanged(26);
            m11684b0();
            return true;
        }
        if (441 == i10) {
            this.f74187a0 = (String) obj;
            synchronized (this) {
                this.f74276m0 |= 128;
            }
            notifyPropertyChanged(C13449BR.title);
            m11684b0();
            return true;
        }
        if (391 != i10) {
            return false;
        }
        this.f74193g0 = (String) obj;
        synchronized (this) {
            this.f74276m0 |= 256;
        }
        notifyPropertyChanged(391);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        int i10;
        boolean z10;
        boolean z11;
        int i11;
        int i12;
        Spanned spannedFromHtml;
        Spanned spannedFromHtml2;
        long j12;
        Spanned spanned;
        String str;
        synchronized (this) {
            j10 = this.f74276m0;
            this.f74276m0 = 0L;
        }
        float f10 = this.f74190d0;
        int i13 = this.f74186Z;
        String str2 = this.f74192f0;
        String str3 = this.f74189c0;
        String str4 = this.f74188b0;
        Integer num = this.f74194h0;
        String str5 = this.f74191e0;
        String str6 = this.f74187a0;
        String str7 = this.f74193g0;
        long j13 = j10 & 520;
        if (j13 != 0) {
            boolean z12 = str3 == null;
            boolean zIsEmpty = TextUtils.isEmpty(str3);
            if (j13 != 0) {
                j10 |= z12 ? 131072L : 65536L;
            }
            if ((j10 & 520) != 0) {
                j10 |= zIsEmpty ? 8192L : 4096L;
            }
            z10 = z12;
            j11 = 0;
            i10 = zIsEmpty ? 8 : 0;
        } else {
            j11 = 0;
            i10 = 0;
            z10 = false;
        }
        long j14 = j10 & 528;
        if (j14 != j11) {
            z11 = str4 == null;
            boolean zIsEmpty2 = TextUtils.isEmpty(str4);
            if (j14 != j11) {
                j10 |= z11 ? 32768L : 16384L;
            }
            if ((j10 & 528) != j11) {
                j10 |= zIsEmpty2 ? 2048L : 1024L;
            }
            i11 = zIsEmpty2 ? 8 : 0;
        } else {
            z11 = false;
            i11 = 0;
        }
        long j15 = j10 & 768;
        if (j15 != j11) {
            boolean zIsEmpty3 = TextUtils.isEmpty(str7);
            if (j15 != j11) {
                j10 |= zIsEmpty3 ? 524288L : 262144L;
            }
            i12 = zIsEmpty3 ? 8 : 0;
        } else {
            i12 = 0;
        }
        long j16 = j10 & 528;
        if (j16 != j11) {
            if (z11) {
                str4 = "";
            }
            spannedFromHtml = Html.fromHtml(str4);
        } else {
            spannedFromHtml = null;
        }
        long j17 = j10 & 520;
        if (j17 != j11) {
            if (z10) {
                str3 = "";
            }
            spannedFromHtml2 = Html.fromHtml(str3);
        } else {
            spannedFromHtml2 = null;
        }
        if ((j10 & 514) != j11) {
            this.f31023k.mo11711p().mo16523a(i13, this.f74184X, null);
        }
        if ((576 & j10) != j11) {
            this.f74185Y.setBackgroundColor(str5);
        }
        if ((513 & j10) != j11) {
            this.f74185Y.setAspectRatio(f10);
        }
        if ((548 & j10) != j11) {
            long j18 = j10;
            spanned = spannedFromHtml;
            str = str7;
            j12 = j18;
            C21972G0.m28623n((InterfaceC22696w0) this.f31023k, this.f74185Y, str2, null, null, false, null, null, num, 0, false);
        } else {
            j12 = j10;
            spanned = spannedFromHtml;
            str = str7;
        }
        if ((j12 & 640) != j11) {
            C2177e.m3548a(this.f74272i0, str6);
        }
        if (j16 != j11) {
            C2177e.m3548a(this.f74273j0, spanned);
            this.f74273j0.setVisibility(i11);
        }
        if (j17 != j11) {
            C2177e.m3548a(this.f74274k0, spannedFromHtml2);
            this.f74274k0.setVisibility(i10);
        }
        if ((j12 & 768) != j11) {
            C2177e.m3548a(this.f74275l0, str);
            this.f74275l0.setVisibility(i12);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74276m0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74276m0 = 512L;
        }
        m11684b0();
    }
}
