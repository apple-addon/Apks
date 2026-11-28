package p338q8;

import I2.e;
import android.text.Html;
import android.text.Spanned;
import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import p199j7.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class R7 extends Q7 {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final SparseIntArray f71003q0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public long f71004p0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71003q0 = sparseIntArray;
        sparseIntArray.put(R.id.top_guideline, 7);
        sparseIntArray.put(R.id.bottom_guideline, 8);
        sparseIntArray.put(R.id.mid_guideline, 9);
        sparseIntArray.put(R.id.height_calculation, 10);
        sparseIntArray.put(R.id.image_text_horizontal_space, 11);
        sparseIntArray.put(R.id.end_horizontal_space, 12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (186 == i10) {
            ((Float) obj).getClass();
            return true;
        }
        if (224 == i10) {
            this.f70909o0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71004p0 |= 2;
            }
            notifyPropertyChanged(224);
            b0();
            return true;
        }
        if (223 == i10) {
            this.f70908n0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71004p0 |= 4;
            }
            notifyPropertyChanged(BR.isExplicit);
            b0();
            return true;
        }
        if (68 == i10) {
            this.f70902h0 = (String) obj;
            synchronized (this) {
                this.f71004p0 |= 8;
            }
            notifyPropertyChanged(68);
            b0();
            return true;
        }
        if (26 == i10) {
            this.f70899e0 = (String) obj;
            synchronized (this) {
                this.f71004p0 |= 16;
            }
            notifyPropertyChanged(26);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f70904j0 = (Integer) obj;
            synchronized (this) {
                this.f71004p0 |= 32;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (146 == i10) {
            this.f70906l0 = (String) obj;
            synchronized (this) {
                this.f71004p0 |= 64;
            }
            notifyPropertyChanged(BR.footnote);
            b0();
            return true;
        }
        if (190 == i10) {
            this.f70898d0 = (String) obj;
            synchronized (this) {
                this.f71004p0 |= 128;
            }
            notifyPropertyChanged(BR.imageUrl);
            b0();
            return true;
        }
        if (424 == i10) {
            this.f70905k0 = (String) obj;
            synchronized (this) {
                this.f71004p0 |= 256;
            }
            notifyPropertyChanged(BR.subtitle);
            b0();
            return true;
        }
        if (323 == i10) {
            this.f70900f0 = (Integer) obj;
            synchronized (this) {
                this.f71004p0 |= 512;
            }
            notifyPropertyChanged(323);
            b0();
            return true;
        }
        if (28 == i10) {
            this.f70901g0 = (EnumC3607i0) obj;
            synchronized (this) {
                this.f71004p0 |= 1024;
            }
            notifyPropertyChanged(28);
            b0();
            return true;
        }
        if (131 == i10) {
            this.f70907m0 = (Integer) obj;
            synchronized (this) {
                this.f71004p0 |= 2048;
            }
            notifyPropertyChanged(131);
            b0();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        this.f70903i0 = (String) obj;
        synchronized (this) {
            this.f71004p0 |= 4096;
        }
        notifyPropertyChanged(BR.title);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004c A[PHI: r2
      0x004c: PHI (r2v1 long) = (r2v0 long), (r2v47 long) binds: [B:7:0x0030, B:16:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:32:0x0074 A[PHI: r2
      0x0074: PHI (r2v3 long) = (r2v2 long), (r2v45 long) binds: [B:20:0x0054, B:30:0x006f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        int i11;
        int i12;
        boolean z10;
        boolean z11;
        Spanned spannedFromHtml;
        synchronized (this) {
            j10 = this.f71004p0;
            this.f71004p0 = 0L;
        }
        boolean z12 = this.f70909o0;
        boolean z13 = this.f70908n0;
        String str = this.f70902h0;
        String str2 = this.f70899e0;
        Integer num = this.f70904j0;
        String str3 = this.f70906l0;
        String str4 = this.f70898d0;
        String str5 = this.f70905k0;
        Integer num2 = this.f70900f0;
        EnumC3607i0 enumC3607i0 = this.f70901g0;
        Integer num3 = this.f70907m0;
        String str6 = this.f70903i0;
        long j11 = j10 & 8200;
        if (j11 == 0) {
            i10 = 0;
        } else {
            boolean z14 = str == null;
            if (j11 != 0) {
                j10 |= z14 ? 524288L : 262144L;
            }
            if (z14) {
                i10 = 8;
            } else {
                i10 = 0;
            }
        }
        long j12 = j10 & 8224;
        if (j12 == 0) {
            i11 = 0;
        } else {
            boolean z15 = ViewDataBinding.e0(num) == 0;
            if (j12 != 0) {
                j10 |= z15 ? 8388608L : 4194304L;
            }
            if (z15) {
                i11 = 8;
            } else {
                i11 = 0;
            }
        }
        long j13 = j10 & 8256;
        if (j13 != 0) {
            boolean z16 = str3 == null;
            if (j13 != 0) {
                j10 |= z16 ? 131072L : 65536L;
            }
            i12 = z16 ? 8 : 0;
        } else {
            i12 = 0;
        }
        int iE0 = (j10 & 10880) != 0 ? ViewDataBinding.e0(num3) : 0;
        long j14 = j10 & 8448;
        if (j14 != 0) {
            z10 = str5 == null;
            if (j14 != 0) {
                j10 |= z10 ? 32768L : 16384L;
            }
        } else {
            z10 = false;
        }
        long j15 = j10 & 9216;
        long j16 = j10;
        if (j15 != 0) {
            boolean z17 = enumC3607i0 == EnumC3607i0.CIRCLE;
            if (j15 != 0) {
                j10 = j16 | (z17 ? 2097152L : 1048576L);
            } else {
                j10 = j16;
            }
            z11 = z17;
        } else {
            z11 = false;
        }
        long j17 = j10 & 8448;
        if (j17 != 0) {
            if (z10) {
                str5 = "";
            }
            spannedFromHtml = Html.fromHtml(str5);
        } else {
            spannedFromHtml = null;
        }
        long j18 = j10;
        if ((j10 & 8200) != 0) {
            e.a(this.f70892X, str);
            this.f70892X.setVisibility(i10);
        }
        if (j17 != 0) {
            e.a(this.f70893Y, spannedFromHtml);
        }
        if ((j18 & 8224) != 0) {
            this.f70894Z.setVisibility(i11);
        }
        if ((j18 & 8208) != 0) {
            this.f70895a0.setBackgroundColor(str2);
        }
        if ((j18 & 9216) != 0) {
            this.f70895a0.setCircularImage(z11);
        }
        if ((j18 & 10880) != 0) {
            G0.n((InterfaceC6171w0) this.f30570k, this.f70895a0, str4, null, null, false, a.SPECIFIC_RECTANGLE, null, num2, iE0, false);
        }
        if ((j18 & 8256) != 0) {
            e.a(this.f70896b0, str3);
            this.f70896b0.setVisibility(i12);
        }
        if ((j18 & 12288) != 0) {
            e.a(this.f70897c0, str6);
        }
        if ((j18 & 12294) != 0) {
            T1.a(this.f70897c0, z13, z12, str6);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71004p0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71004p0 = 8192L;
        }
        b0();
    }
}
