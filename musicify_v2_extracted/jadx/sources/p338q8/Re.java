package p338q8;

import I2.e;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Re extends Qe {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final SparseIntArray f71037o0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public long f71038n0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71037o0 = sparseIntArray;
        sparseIntArray.put(R.id.image_alignment_container, 5);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (186 == i10) {
            this.f70963k0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f71038n0 |= 1;
            }
            notifyPropertyChanged(BR.imageAspectRatio);
            b0();
            return true;
        }
        if (224 == i10) {
            this.f70965m0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71038n0 |= 2;
            }
            notifyPropertyChanged(224);
            b0();
            return true;
        }
        if (223 == i10) {
            this.f70964l0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71038n0 |= 4;
            }
            notifyPropertyChanged(BR.isExplicit);
            b0();
            return true;
        }
        if (26 == i10) {
            this.f70956d0 = (String) obj;
            synchronized (this) {
                this.f71038n0 |= 8;
            }
            notifyPropertyChanged(26);
            b0();
            return true;
        }
        if (190 == i10) {
            this.f70955c0 = (String) obj;
            synchronized (this) {
                this.f71038n0 |= 16;
            }
            notifyPropertyChanged(BR.imageUrl);
            b0();
            return true;
        }
        if (108 == i10) {
            this.f70961i0 = (String) obj;
            synchronized (this) {
                this.f71038n0 |= 32;
            }
            notifyPropertyChanged(108);
            b0();
            return true;
        }
        if (424 == i10) {
            this.f70960h0 = (String) obj;
            synchronized (this) {
                this.f71038n0 |= 64;
            }
            notifyPropertyChanged(BR.subtitle);
            b0();
            return true;
        }
        if (323 == i10) {
            this.f70957e0 = (Integer) obj;
            synchronized (this) {
                this.f71038n0 |= 128;
            }
            notifyPropertyChanged(323);
            b0();
            return true;
        }
        if (28 == i10) {
            this.f70958f0 = (EnumC3607i0) obj;
            synchronized (this) {
                this.f71038n0 |= 256;
            }
            notifyPropertyChanged(28);
            b0();
            return true;
        }
        if (131 == i10) {
            this.f70962j0 = (Integer) obj;
            synchronized (this) {
                this.f71038n0 |= 512;
            }
            notifyPropertyChanged(131);
            b0();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        this.f70959g0 = (String) obj;
        synchronized (this) {
            this.f71038n0 |= 1024;
        }
        notifyPropertyChanged(BR.title);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        int i10;
        int i11;
        int i12;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        Spanned spannedFromHtml;
        int i13;
        int i14;
        int i15;
        synchronized (this) {
            j10 = this.f71038n0;
            this.f71038n0 = 0L;
        }
        float f10 = this.f70963k0;
        boolean z15 = this.f70965m0;
        boolean z16 = this.f70964l0;
        String str = this.f70956d0;
        String str2 = this.f70955c0;
        String str3 = this.f70961i0;
        String str4 = this.f70960h0;
        Integer num = this.f70957e0;
        EnumC3607i0 enumC3607i0 = this.f70958f0;
        Integer num2 = this.f70962j0;
        String str5 = this.f70959g0;
        if ((j10 & 2704) != 0) {
            int iE0 = ViewDataBinding.e0(num2);
            long j12 = j10 & 2560;
            j11 = 0;
            if (j12 != 0) {
                boolean z17 = iE0 == 6;
                if (j12 != 0) {
                    j10 |= z17 ? 524288L : 262144L;
                }
                i10 = z17 ? 2 : 0;
                i11 = iE0;
            } else {
                i11 = iE0;
                i10 = 0;
            }
        } else {
            j11 = 0;
            i10 = 0;
            i11 = 0;
        }
        long j13 = j10 & 2080;
        int i16 = 8;
        if (j13 != j11) {
            z10 = str3 == null;
            boolean zIsEmpty = TextUtils.isEmpty(str3);
            if (j13 != j11) {
                j10 |= z10 ? 536870912L : 268435456L;
            }
            if ((j10 & 2080) != j11) {
                j10 |= zIsEmpty ? 8192L : 4096L;
            }
            i12 = zIsEmpty ? 8 : 0;
        } else {
            i12 = 0;
            z10 = false;
        }
        long j14 = j10 & 2112;
        if (j14 != j11) {
            z11 = str4 == null;
            boolean zIsEmpty2 = TextUtils.isEmpty(str4);
            if (j14 != j11) {
                j10 |= z11 ? 32768L : 16384L;
            }
            if ((j10 & 2112) != j11) {
                j10 |= zIsEmpty2 ? 2097152L : 1048576L;
            }
            if (!zIsEmpty2) {
                i16 = 0;
            }
        } else {
            i16 = 0;
            z11 = false;
        }
        long j15 = j10 & 2304;
        long j16 = j10;
        if (j15 != j11) {
            z12 = enumC3607i0 == EnumC3607i0.CIRCLE;
            z14 = enumC3607i0 != null;
            if (j15 != j11) {
                j16 |= z12 ? 8388608L : 4194304L;
            }
            if ((j16 & 2304) != j11) {
                j16 |= z14 ? 134217728L : 67108864L;
            }
            z13 = z12;
        } else {
            z12 = false;
            z13 = false;
            z14 = false;
        }
        Spanned spannedFromHtml2 = null;
        if ((j16 & 2112) != j11) {
            if (z11) {
                str4 = "";
            }
            spannedFromHtml = Html.fromHtml(str4);
        } else {
            spannedFromHtml = null;
        }
        long j17 = j16 & 2304;
        String str6 = str3;
        if (j17 != j11) {
            boolean z18 = z14 ? z13 : false;
            if (j17 != j11) {
                j16 |= z18 ? 33685504L : 16842752L;
            }
            i13 = z18 ? 17 : 8388611;
            i14 = z18 ? 4 : 5;
        } else {
            i13 = 0;
            i14 = 0;
        }
        long j18 = j16 & 2080;
        if (j18 != j11) {
            if (z10) {
                str6 = "";
            }
            spannedFromHtml2 = Html.fromHtml(str6);
        }
        Spanned spanned = spannedFromHtml2;
        if (j18 != j11) {
            e.a(this.f70950X, spanned);
            this.f70950X.setVisibility(i12);
        }
        if ((j16 & 2304) != j11) {
            this.f70950X.setGravity(i13);
            this.f70951Y.setCircularImage(z12);
            this.f70952Z.setGravity(i13);
            this.f70954b0.setGravity(i13);
            if (ViewDataBinding.f30553L >= 17) {
                this.f70952Z.setTextAlignment(i14);
            }
        }
        if ((j16 & 2049) != j11) {
            this.f70951Y.setAspectRatio(f10);
        }
        if ((j16 & 2056) != j11) {
            this.f70951Y.setBackgroundColor(str);
        }
        if ((j16 & 2704) != j11) {
            i15 = i16;
            G0.n((InterfaceC6171w0) this.f30570k, this.f70951Y, str2, null, null, false, null, null, num, i11, false);
        } else {
            i15 = i16;
        }
        if ((j16 & 2560) != j11) {
            this.f70952Z.setMinLines(i10);
        }
        if ((j16 & 2112) != j11) {
            e.a(this.f70952Z, spannedFromHtml);
            this.f70952Z.setVisibility(i15);
        }
        if ((j16 & 3072) != j11) {
            e.a(this.f70954b0, str5);
        }
        if ((j16 & 3078) != j11) {
            T1.a(this.f70954b0, z16, z15, str5);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71038n0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71038n0 = 2048L;
        }
        b0();
    }
}
