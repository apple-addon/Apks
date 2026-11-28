package p338q8;

import I2.e;
import android.content.res.Resources;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Ve extends Ue {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public long f71395m0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (186 == i10) {
            this.f71281j0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f71395m0 |= 1;
            }
            notifyPropertyChanged(BR.imageAspectRatio);
            b0();
            return true;
        }
        if (224 == i10) {
            this.f71283l0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71395m0 |= 2;
            }
            notifyPropertyChanged(224);
            b0();
            return true;
        }
        if (190 == i10) {
            this.f71274c0 = (String) obj;
            synchronized (this) {
                this.f71395m0 |= 4;
            }
            notifyPropertyChanged(BR.imageUrl);
            b0();
            return true;
        }
        if (223 == i10) {
            this.f71282k0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71395m0 |= 8;
            }
            notifyPropertyChanged(BR.isExplicit);
            b0();
            return true;
        }
        if (68 == i10) {
            this.f71279h0 = (String) obj;
            synchronized (this) {
                this.f71395m0 |= 16;
            }
            notifyPropertyChanged(68);
            b0();
            return true;
        }
        if (323 == i10) {
            this.f71276e0 = (Integer) obj;
            synchronized (this) {
                this.f71395m0 |= 32;
            }
            notifyPropertyChanged(323);
            b0();
            return true;
        }
        if (26 == i10) {
            this.f71275d0 = (String) obj;
            synchronized (this) {
                this.f71395m0 |= 64;
            }
            notifyPropertyChanged(26);
            b0();
            return true;
        }
        if (28 == i10) {
            this.f71277f0 = (EnumC3607i0) obj;
            synchronized (this) {
                this.f71395m0 |= 128;
            }
            notifyPropertyChanged(28);
            b0();
            return true;
        }
        if (131 == i10) {
            this.f71280i0 = (Integer) obj;
            synchronized (this) {
                this.f71395m0 |= 256;
            }
            notifyPropertyChanged(131);
            b0();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        this.f71278g0 = (String) obj;
        synchronized (this) {
            this.f71395m0 |= 512;
        }
        notifyPropertyChanged(BR.title);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        String string;
        int i10;
        int iE0;
        boolean z10;
        int i11;
        boolean z11;
        int i12;
        Resources resources;
        int i13;
        synchronized (this) {
            j10 = this.f71395m0;
            this.f71395m0 = 0L;
        }
        float f10 = this.f71281j0;
        boolean z12 = this.f71283l0;
        String str = this.f71274c0;
        boolean z13 = this.f71282k0;
        String str2 = this.f71279h0;
        Integer num = this.f71276e0;
        String str3 = this.f71275d0;
        EnumC3607i0 enumC3607i0 = this.f71277f0;
        Integer num2 = this.f71280i0;
        String str4 = this.f71278g0;
        long j11 = j10 & 1025;
        int i14 = 0;
        if (j11 != 0) {
            boolean z14 = f10 > 1.0f;
            if (j11 != 0) {
                j10 |= z14 ? 4096L : 2048L;
            }
            if (z14) {
                resources = this.f71271Z.getResources();
                i13 = R.string.widescreen_dimension_ratio;
            } else {
                resources = this.f71271Z.getResources();
                i13 = R.string.square_dimension_ratio;
            }
            string = resources.getString(i13);
        } else {
            string = null;
        }
        if ((j10 & 1444) != 0) {
            long j12 = j10 & 1152;
            if (j12 != 0) {
                z10 = enumC3607i0 == EnumC3607i0.CIRCLE;
                if (j12 != 0) {
                    j10 |= z10 ? 1376256L : 688128L;
                }
                i10 = z10 ? 17 : 8388611;
                i12 = z10 ? 4 : 5;
            } else {
                i10 = 0;
                z10 = false;
                i12 = 0;
            }
            iE0 = ViewDataBinding.e0(num2);
            i11 = i12;
        } else {
            i10 = 0;
            iE0 = 0;
            z10 = false;
            i11 = 0;
        }
        long j13 = j10 & 1040;
        if (j13 != 0) {
            boolean z15 = str2 != null;
            if (j13 != 0) {
                j10 |= z15 ? 16384L : 8192L;
            }
            if (!z15) {
                i14 = 8;
            }
        }
        int i15 = i14;
        long j14 = j10 & 1088;
        if ((j10 & 1040) != 0) {
            e.a(this.f71269X, str2);
            this.f71269X.setVisibility(i15);
        }
        if ((j10 & 1152) != 0) {
            this.f71270Y.setCircularImage(z10);
            this.f71273b0.setGravity(i10);
            if (ViewDataBinding.f30553L >= 17) {
                this.f71273b0.setTextAlignment(i11);
            }
        }
        if (j14 != 0) {
            this.f71270Y.setBackgroundColor(str3);
        }
        if ((j10 & 1444) != 0) {
            z11 = z13;
            G0.n((InterfaceC6171w0) this.f30570k, this.f71270Y, str, null, null, false, null, enumC3607i0, num, iE0, false);
        } else {
            z11 = z13;
        }
        if ((j10 & 1025) != 0) {
            G0.a(this.f71271Z, string);
        }
        if ((j10 & 1536) != 0) {
            e.a(this.f71273b0, str4);
        }
        if ((j10 & 1546) != 0) {
            T1.a(this.f71273b0, z11, z12, str4);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71395m0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71395m0 = 1024L;
        }
        b0();
    }
}
