package p338q8;

import I2.e;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.df, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5865df extends AbstractC5848cf {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public long f72184n0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (186 == i10) {
            this.f72076k0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f72184n0 |= 1;
            }
            notifyPropertyChanged(BR.imageAspectRatio);
            b0();
            return true;
        }
        if (26 == i10) {
            this.f72070e0 = (String) obj;
            synchronized (this) {
                this.f72184n0 |= 2;
            }
            notifyPropertyChanged(26);
            b0();
            return true;
        }
        if (84 == i10) {
            this.f72078m0 = (Integer) obj;
            synchronized (this) {
                this.f72184n0 |= 4;
            }
            notifyPropertyChanged(84);
            b0();
            return true;
        }
        if (190 == i10) {
            this.f72069d0 = (String) obj;
            synchronized (this) {
                this.f72184n0 |= 8;
            }
            notifyPropertyChanged(BR.imageUrl);
            b0();
            return true;
        }
        if (424 == i10) {
            this.f72074i0 = (String) obj;
            synchronized (this) {
                this.f72184n0 |= 16;
            }
            notifyPropertyChanged(BR.subtitle);
            b0();
            return true;
        }
        if (323 == i10) {
            this.f72071f0 = (Integer) obj;
            synchronized (this) {
                this.f72184n0 |= 32;
            }
            notifyPropertyChanged(323);
            b0();
            return true;
        }
        if (28 == i10) {
            this.f72072g0 = (EnumC3607i0) obj;
            synchronized (this) {
                this.f72184n0 |= 64;
            }
            notifyPropertyChanged(28);
            b0();
            return true;
        }
        if (131 == i10) {
            this.f72075j0 = (Integer) obj;
            synchronized (this) {
                this.f72184n0 |= 128;
            }
            notifyPropertyChanged(131);
            b0();
            return true;
        }
        if (441 == i10) {
            this.f72073h0 = (String) obj;
            synchronized (this) {
                this.f72184n0 |= 256;
            }
            notifyPropertyChanged(BR.title);
            b0();
            return true;
        }
        if (211 != i10) {
            return false;
        }
        this.f72077l0 = (Boolean) obj;
        synchronized (this) {
            this.f72184n0 |= 512;
        }
        notifyPropertyChanged(BR.isDarkArtwork);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x0196  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c5  */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        String string;
        boolean z10;
        int i10;
        boolean z11;
        int i11;
        boolean z12;
        int i12;
        boolean z13;
        int iE0;
        Spanned spannedFromHtml;
        boolean z14;
        int i13;
        int i14;
        Spanned spanned;
        synchronized (this) {
            j10 = this.f72184n0;
            this.f72184n0 = 0L;
        }
        float f10 = this.f72076k0;
        String str = this.f72070e0;
        Integer num = this.f72078m0;
        String str2 = this.f72069d0;
        String str3 = this.f72074i0;
        Integer num2 = this.f72071f0;
        EnumC3607i0 enumC3607i0 = this.f72072g0;
        Integer num3 = this.f72075j0;
        String str4 = this.f72073h0;
        Boolean bool = this.f72077l0;
        long j11 = j10 & 1025;
        int i15 = 1;
        String str5 = null;
        int i16 = 0;
        if (j11 != 0) {
            boolean z15 = f10 > 1.0f;
            if (j11 != 0) {
                j10 |= z15 ? 16384L : 8192L;
            }
            string = z15 ? this.f72064Y.getResources().getString(R.string.widescreen_dimension_ratio) : this.f72064Y.getResources().getString(R.string.square_dimension_ratio);
        } else {
            string = null;
        }
        long j12 = j10 & 1540;
        if (j12 != r4) {
            z10 = num != null;
            if (j12 != r4) {
                j10 |= z10 ? 4096L : 2048L;
            }
        } else {
            z10 = false;
        }
        long j13 = j10;
        if ((j10 & 1256) != r4) {
            long j14 = j13 & 1088;
            if (j14 != 0) {
                z11 = enumC3607i0 == EnumC3607i0.CIRCLE;
                if (j14 != 0) {
                    j13 |= z11 ? 5637144576L : 2818572288L;
                }
                i10 = z11 ? 17 : 8388611;
                i11 = z11 ? 4 : 5;
            } else {
                i10 = 0;
                z11 = false;
                i11 = 0;
            }
        } else {
            i10 = 0;
            z11 = false;
            i11 = 0;
        }
        long j15 = j13 & 1040;
        if (j15 != r4) {
            z12 = str3 == null;
            boolean zIsEmpty = TextUtils.isEmpty(str3);
            if (j15 != r4) {
                j13 |= z12 ? 1048576L : 524288L;
            }
            if ((j13 & 1040) != r4) {
                j13 |= zIsEmpty ? 65536L : 32768L;
            }
            i12 = zIsEmpty ? 2 : 1;
        } else {
            z12 = false;
            i12 = 0;
        }
        if ((j13 & 1512) != r4) {
            iE0 = ViewDataBinding.e0(num3);
            long j16 = j13 & 1416;
            if (j16 != r4) {
                z13 = iE0 == 37;
                if (j16 != r4) {
                    j13 = z13 ? j13 | 67108864 : j13 | 33554432;
                }
            } else {
                z13 = false;
            }
        } else {
            z13 = false;
            iE0 = 0;
        }
        if ((j13 & 1040) != r4) {
            if (z12) {
                str3 = "";
            }
            spannedFromHtml = Html.fromHtml(str3);
        } else {
            spannedFromHtml = null;
        }
        long j17 = j13 & 67108864;
        if (j17 != r4) {
            z14 = str2 == null;
            if (j17 != r4) {
                j13 = z14 ? j13 | 4194304 : j13 | 2097152;
            }
        } else {
            z14 = false;
        }
        if ((j13 & 1540) == r4 || !z10) {
            bool = null;
        }
        if ((j13 & 2097152) == r4) {
            i13 = 0;
        } else {
            String strTrim = str2 != null ? str2.trim() : null;
            if ((strTrim != null ? strTrim.length() : 0) == 0) {
                i13 = 1;
            } else {
                i13 = 0;
            }
        }
        if ((j13 & 67108864) == r4) {
            i15 = 0;
        } else if (!z14) {
            i15 = i13;
        }
        long j18 = j13 & 1416;
        if (j18 != r4) {
            if (!z13) {
                i15 = 0;
            }
            if (j18 != r4) {
                j13 |= i15 != 0 ? 262144L : 131072L;
            }
            if ((j13 & 1160) != r4) {
                j13 |= i15 != 0 ? 16777216L : 8388608L;
            }
            if ((j13 & 1160) != r4 && i15 == 0) {
                i16 = 8;
            }
            i14 = i16;
            i16 = i15;
        } else {
            i14 = 0;
        }
        long j19 = j13 & 1416;
        if (j19 != r4 && i16 != 0) {
            str5 = str4;
        }
        if ((j13 & 1025) != r4) {
            this.f72063X.setAspectRatio(f10);
            G0.a(this.f72064Y, string);
        }
        if ((j13 & 1088) != r4) {
            this.f72063X.setCircularImage(z11);
            this.f72066a0.setGravity(i10);
            this.f72068c0.setGravity(i10);
            if (ViewDataBinding.f30553L >= 17) {
                int i17 = i11;
                this.f72066a0.setTextAlignment(i17);
                this.f72068c0.setTextAlignment(i17);
            }
        }
        if ((j13 & 1026) != r4) {
            this.f72063X.setBackgroundColor(str);
        }
        if ((j13 & 1256) != r4) {
            spanned = spannedFromHtml;
            G0.n((InterfaceC6171w0) this.f30570k, this.f72063X, str2, null, null, false, null, enumC3607i0, num2, iE0, false);
        } else {
            spanned = spannedFromHtml;
        }
        if ((j13 & 1160) != r4) {
            this.f72065Z.setVisibility(i14);
        }
        if (j19 != r4) {
            this.f72065Z.setUserName(str5);
        }
        if ((j13 & 1040) != r4) {
            e.a(this.f72066a0, spanned);
            this.f72068c0.setMaxLines(i12);
        }
        if ((j13 & 1540) != r4) {
            T1.k(this.f72066a0, bool, num);
            T1.j(this.f72068c0, bool);
        }
        if ((j13 & 1280) != r4) {
            e.a(this.f72068c0, str4);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72184n0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72184n0 = 1024L;
        }
        b0();
    }
}
