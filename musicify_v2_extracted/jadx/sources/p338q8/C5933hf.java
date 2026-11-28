package p338q8;

import I2.e;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.hf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5933hf extends AbstractC5916gf {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final SparseIntArray f72563n0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final CustomTextView f72564i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final CustomTextView f72565j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final CustomTextView f72566k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final CustomTextView f72567l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public long f72568m0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72563n0 = sparseIntArray;
        sparseIntArray.put(R.id.text_container, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5933hf(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 8, null, f72563n0);
        View view2 = (View) objArrC[6];
        CustomImageView customImageView = (CustomImageView) objArrC[1];
        super(view, view2, fVar, customImageView);
        this.f72568m0 = -1L;
        k(InterfaceC6171w0.class);
        this.f72476X.setTag(null);
        this.f72477Y.setTag(null);
        ((ConstraintLayout) objArrC[0]).setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrC[2];
        this.f72564i0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrC[3];
        this.f72565j0 = customTextView2;
        customTextView2.setTag(null);
        CustomTextView customTextView3 = (CustomTextView) objArrC[4];
        this.f72566k0 = customTextView3;
        customTextView3.setTag(null);
        CustomTextView customTextView4 = (CustomTextView) objArrC[5];
        this.f72567l0 = customTextView4;
        customTextView4.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (186 == i10) {
            this.f72482d0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f72568m0 |= 1;
            }
            notifyPropertyChanged(BR.imageAspectRatio);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f72478Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72568m0 |= 2;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (190 == i10) {
            this.f72484f0 = (String) obj;
            synchronized (this) {
                this.f72568m0 |= 4;
            }
            notifyPropertyChanged(BR.imageUrl);
            b0();
            return true;
        }
        if (108 == i10) {
            this.f72481c0 = (String) obj;
            synchronized (this) {
                this.f72568m0 |= 8;
            }
            notifyPropertyChanged(108);
            b0();
            return true;
        }
        if (424 == i10) {
            this.f72480b0 = (String) obj;
            synchronized (this) {
                this.f72568m0 |= 16;
            }
            notifyPropertyChanged(BR.subtitle);
            b0();
            return true;
        }
        if (323 == i10) {
            this.f72486h0 = (Integer) obj;
            synchronized (this) {
                this.f72568m0 |= 32;
            }
            notifyPropertyChanged(323);
            b0();
            return true;
        }
        if (26 == i10) {
            this.f72483e0 = (String) obj;
            synchronized (this) {
                this.f72568m0 |= 64;
            }
            notifyPropertyChanged(26);
            b0();
            return true;
        }
        if (441 == i10) {
            this.f72479a0 = (String) obj;
            synchronized (this) {
                this.f72568m0 |= 128;
            }
            notifyPropertyChanged(BR.title);
            b0();
            return true;
        }
        if (391 != i10) {
            return false;
        }
        this.f72485g0 = (String) obj;
        synchronized (this) {
            this.f72568m0 |= 256;
        }
        notifyPropertyChanged(391);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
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
            j10 = this.f72568m0;
            this.f72568m0 = 0L;
        }
        float f10 = this.f72482d0;
        int i13 = this.f72478Z;
        String str2 = this.f72484f0;
        String str3 = this.f72481c0;
        String str4 = this.f72480b0;
        Integer num = this.f72486h0;
        String str5 = this.f72483e0;
        String str6 = this.f72479a0;
        String str7 = this.f72485g0;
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
            this.f30570k.p().a(i13, this.f72476X, null);
        }
        if ((576 & j10) != j11) {
            this.f72477Y.setBackgroundColor(str5);
        }
        if ((513 & j10) != j11) {
            this.f72477Y.setAspectRatio(f10);
        }
        if ((548 & j10) != j11) {
            long j18 = j10;
            spanned = spannedFromHtml;
            str = str7;
            j12 = j18;
            G0.n((InterfaceC6171w0) this.f30570k, this.f72477Y, str2, null, null, false, null, null, num, 0, false);
        } else {
            j12 = j10;
            spanned = spannedFromHtml;
            str = str7;
        }
        if ((j12 & 640) != j11) {
            e.a(this.f72564i0, str6);
        }
        if (j16 != j11) {
            e.a(this.f72565j0, spanned);
            this.f72565j0.setVisibility(i11);
        }
        if (j17 != j11) {
            e.a(this.f72566k0, spannedFromHtml2);
            this.f72566k0.setVisibility(i10);
        }
        if ((j12 & 768) != j11) {
            e.a(this.f72567l0, str);
            this.f72567l0.setVisibility(i12);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72568m0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72568m0 = 512L;
        }
        b0();
    }
}
