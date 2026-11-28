package p829q8;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.df */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22380df extends AbstractC22362cf {

    /* JADX INFO: renamed from: n0 */
    public long f73892n0;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (186 == i10) {
            this.f73784k0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f73892n0 |= 1;
            }
            notifyPropertyChanged(C13449BR.imageAspectRatio);
            m11684b0();
            return true;
        }
        if (26 == i10) {
            this.f73778e0 = (String) obj;
            synchronized (this) {
                this.f73892n0 |= 2;
            }
            notifyPropertyChanged(26);
            m11684b0();
            return true;
        }
        if (84 == i10) {
            this.f73786m0 = (Integer) obj;
            synchronized (this) {
                this.f73892n0 |= 4;
            }
            notifyPropertyChanged(84);
            m11684b0();
            return true;
        }
        if (190 == i10) {
            this.f73777d0 = (String) obj;
            synchronized (this) {
                this.f73892n0 |= 8;
            }
            notifyPropertyChanged(C13449BR.imageUrl);
            m11684b0();
            return true;
        }
        if (424 == i10) {
            this.f73782i0 = (String) obj;
            synchronized (this) {
                this.f73892n0 |= 16;
            }
            notifyPropertyChanged(C13449BR.subtitle);
            m11684b0();
            return true;
        }
        if (323 == i10) {
            this.f73779f0 = (Integer) obj;
            synchronized (this) {
                this.f73892n0 |= 32;
            }
            notifyPropertyChanged(323);
            m11684b0();
            return true;
        }
        if (28 == i10) {
            this.f73780g0 = (EnumC12444i0) obj;
            synchronized (this) {
                this.f73892n0 |= 64;
            }
            notifyPropertyChanged(28);
            m11684b0();
            return true;
        }
        if (131 == i10) {
            this.f73783j0 = (Integer) obj;
            synchronized (this) {
                this.f73892n0 |= 128;
            }
            notifyPropertyChanged(131);
            m11684b0();
            return true;
        }
        if (441 == i10) {
            this.f73781h0 = (String) obj;
            synchronized (this) {
                this.f73892n0 |= 256;
            }
            notifyPropertyChanged(C13449BR.title);
            m11684b0();
            return true;
        }
        if (211 != i10) {
            return false;
        }
        this.f73785l0 = (Boolean) obj;
        synchronized (this) {
            this.f73892n0 |= 512;
        }
        notifyPropertyChanged(C13449BR.isDarkArtwork);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x0196  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c5  */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        String string;
        boolean z10;
        int i10;
        boolean z11;
        int i11;
        boolean z12;
        int i12;
        boolean z13;
        int iM11674e0;
        Spanned spannedFromHtml;
        boolean z14;
        int i13;
        int i14;
        Spanned spanned;
        synchronized (this) {
            j10 = this.f73892n0;
            this.f73892n0 = 0L;
        }
        float f10 = this.f73784k0;
        String str = this.f73778e0;
        Integer num = this.f73786m0;
        String str2 = this.f73777d0;
        String str3 = this.f73782i0;
        Integer num2 = this.f73779f0;
        EnumC12444i0 enumC12444i0 = this.f73780g0;
        Integer num3 = this.f73783j0;
        String str4 = this.f73781h0;
        Boolean bool = this.f73785l0;
        long j11 = j10 & 1025;
        int i15 = 1;
        String str5 = null;
        int i16 = 0;
        if (j11 != 0) {
            boolean z15 = f10 > 1.0f;
            if (j11 != 0) {
                j10 |= z15 ? 16384L : 8192L;
            }
            string = z15 ? this.f73772Y.getResources().getString(R.string.widescreen_dimension_ratio) : this.f73772Y.getResources().getString(R.string.square_dimension_ratio);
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
                z11 = enumC12444i0 == EnumC12444i0.CIRCLE;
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
            iM11674e0 = ViewDataBinding.m11674e0(num3);
            long j16 = j13 & 1416;
            if (j16 != r4) {
                z13 = iM11674e0 == 37;
                if (j16 != r4) {
                    j13 = z13 ? j13 | 67108864 : j13 | 33554432;
                }
            } else {
                z13 = false;
            }
        } else {
            z13 = false;
            iM11674e0 = 0;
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
            this.f73771X.setAspectRatio(f10);
            C21972G0.m28610a(this.f73772Y, string);
        }
        if ((j13 & 1088) != r4) {
            this.f73771X.setCircularImage(z11);
            this.f73774a0.setGravity(i10);
            this.f73776c0.setGravity(i10);
            if (ViewDataBinding.f31006L >= 17) {
                int i17 = i11;
                this.f73774a0.setTextAlignment(i17);
                this.f73776c0.setTextAlignment(i17);
            }
        }
        if ((j13 & 1026) != r4) {
            this.f73771X.setBackgroundColor(str);
        }
        if ((j13 & 1256) != r4) {
            spanned = spannedFromHtml;
            C21972G0.m28623n((InterfaceC22696w0) this.f31023k, this.f73771X, str2, null, null, false, null, enumC12444i0, num2, iM11674e0, false);
        } else {
            spanned = spannedFromHtml;
        }
        if ((j13 & 1160) != r4) {
            this.f73773Z.setVisibility(i14);
        }
        if (j19 != r4) {
            this.f73773Z.setUserName(str5);
        }
        if ((j13 & 1040) != r4) {
            C2177e.m3548a(this.f73774a0, spanned);
            this.f73776c0.setMaxLines(i12);
        }
        if ((j13 & 1540) != r4) {
            C22193T1.m28773k(this.f73774a0, bool, num);
            C22193T1.m28772j(this.f73776c0, bool);
        }
        if ((j13 & 1280) != r4) {
            C2177e.m3548a(this.f73776c0, str4);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73892n0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73892n0 = 1024L;
        }
        m11684b0();
    }
}
