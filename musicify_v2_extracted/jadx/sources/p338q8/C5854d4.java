package p338q8;

import I2.e;
import android.text.Html;
import android.text.Spanned;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.d4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5854d4 extends AbstractC5837c4 {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final CustomImageView f72116i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final Space f72117j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public long f72118k0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C5854d4(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 6, null, null);
        super(fVar, view, (CustomTextView) objArrC[4], (CustomTextView) objArrC[5], (CustomTextView) objArrC[2]);
        this.f72118k0 = -1L;
        this.f71977X.setTag(null);
        this.f71978Y.setTag(null);
        ((LinearLayout) objArrC[0]).setTag(null);
        CustomImageView customImageView = (CustomImageView) objArrC[1];
        this.f72116i0 = customImageView;
        customImageView.setTag(null);
        Space space = (Space) objArrC[3];
        this.f72117j0 = space;
        space.setTag(null);
        this.f71979Z.setTag(null);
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
            this.f71985f0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f72118k0 |= 1;
            }
            notifyPropertyChanged(BR.imageAspectRatio);
            b0();
            return true;
        }
        if (224 == i10) {
            this.f71986g0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72118k0 |= 2;
            }
            notifyPropertyChanged(224);
            b0();
            return true;
        }
        if (336 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (190 == i10) {
            this.f71984e0 = (String) obj;
            synchronized (this) {
                this.f72118k0 |= 8;
            }
            notifyPropertyChanged(BR.imageUrl);
            b0();
            return true;
        }
        if (223 == i10) {
            this.f71987h0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72118k0 |= 16;
            }
            notifyPropertyChanged(BR.isExplicit);
            b0();
            return true;
        }
        if (108 == i10) {
            this.f71982c0 = (String) obj;
            synchronized (this) {
                this.f72118k0 |= 32;
            }
            notifyPropertyChanged(108);
            b0();
            return true;
        }
        if (424 == i10) {
            this.f71981b0 = (String) obj;
            synchronized (this) {
                this.f72118k0 |= 64;
            }
            notifyPropertyChanged(BR.subtitle);
            b0();
            return true;
        }
        if (131 == i10) {
            this.f71983d0 = (Integer) obj;
            synchronized (this) {
                this.f72118k0 |= 128;
            }
            notifyPropertyChanged(131);
            b0();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        this.f71980a0 = (String) obj;
        synchronized (this) {
            this.f72118k0 |= 256;
        }
        notifyPropertyChanged(BR.title);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        EnumC3607i0 enumC3607i0;
        int i10;
        int i11;
        boolean z10;
        boolean z11;
        String str;
        synchronized (this) {
            j10 = this.f72118k0;
            this.f72118k0 = 0L;
        }
        float f10 = this.f71985f0;
        boolean z12 = this.f71986g0;
        String str2 = this.f71984e0;
        boolean z13 = this.f71987h0;
        String str3 = this.f71982c0;
        String str4 = this.f71981b0;
        Integer num = this.f71983d0;
        String str5 = this.f71980a0;
        Spanned spannedFromHtml = null;
        int i12 = 0;
        if ((j10 & 648) != 0) {
            int iE0 = ViewDataBinding.e0(num);
            long j12 = j10 & 640;
            j11 = 0;
            if (j12 != 0) {
                boolean z14 = iE0 == 3;
                if (j12 != 0) {
                    j10 |= z14 ? 131072L : 65536L;
                }
                i10 = z14 ? 2 : 1;
            } else {
                i10 = 0;
            }
            boolean z15 = iE0 == 6;
            if ((j10 & 648) != 0) {
                j10 |= z15 ? 8192L : 4096L;
            }
            enumC3607i0 = z15 ? EnumC3607i0.CIRCLE : EnumC3607i0.SQUARE;
        } else {
            j11 = 0;
            enumC3607i0 = null;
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
            e.a(this.f71977X, str4);
            this.f71977X.setVisibility(i13);
            this.f72117j0.setVisibility(i13);
        }
        if (j15 != j11) {
            e.a(this.f71978Y, spanned);
            this.f71978Y.setVisibility(i11);
        }
        if ((513 & j10) != j11) {
            this.f72116i0.setAspectRatio(f10);
        }
        if ((j10 & 648) != j11) {
            z11 = z13;
            EnumC3607i0 enumC3607i1 = enumC3607i0;
            str = str5;
            G0.n((InterfaceC6171w0) this.f30570k, this.f72116i0, str2, null, null, false, null, enumC3607i1, null, 0, false);
        } else {
            z11 = z13;
            str = str5;
        }
        if ((j10 & 640) != j11) {
            this.f71979Z.setMaxLines(i10);
        }
        if ((768 & j10) != j11) {
            e.a(this.f71979Z, str);
        }
        if ((j10 & 786) != j11) {
            T1.a(this.f71979Z, z11, z12, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72118k0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72118k0 = 512L;
        }
        b0();
    }
}
