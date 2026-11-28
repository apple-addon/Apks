package p829q8;

import android.content.res.Resources;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.Ve */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22240Ve extends AbstractC22223Ue {

    /* JADX INFO: renamed from: m0 */
    public long f73103m0;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (186 == i10) {
            this.f72989j0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f73103m0 |= 1;
            }
            notifyPropertyChanged(C13449BR.imageAspectRatio);
            m11684b0();
            return true;
        }
        if (224 == i10) {
            this.f72991l0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73103m0 |= 2;
            }
            notifyPropertyChanged(224);
            m11684b0();
            return true;
        }
        if (190 == i10) {
            this.f72982c0 = (String) obj;
            synchronized (this) {
                this.f73103m0 |= 4;
            }
            notifyPropertyChanged(C13449BR.imageUrl);
            m11684b0();
            return true;
        }
        if (223 == i10) {
            this.f72990k0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73103m0 |= 8;
            }
            notifyPropertyChanged(C13449BR.isExplicit);
            m11684b0();
            return true;
        }
        if (68 == i10) {
            this.f72987h0 = (String) obj;
            synchronized (this) {
                this.f73103m0 |= 16;
            }
            notifyPropertyChanged(68);
            m11684b0();
            return true;
        }
        if (323 == i10) {
            this.f72984e0 = (Integer) obj;
            synchronized (this) {
                this.f73103m0 |= 32;
            }
            notifyPropertyChanged(323);
            m11684b0();
            return true;
        }
        if (26 == i10) {
            this.f72983d0 = (String) obj;
            synchronized (this) {
                this.f73103m0 |= 64;
            }
            notifyPropertyChanged(26);
            m11684b0();
            return true;
        }
        if (28 == i10) {
            this.f72985f0 = (EnumC12444i0) obj;
            synchronized (this) {
                this.f73103m0 |= 128;
            }
            notifyPropertyChanged(28);
            m11684b0();
            return true;
        }
        if (131 == i10) {
            this.f72988i0 = (Integer) obj;
            synchronized (this) {
                this.f73103m0 |= 256;
            }
            notifyPropertyChanged(131);
            m11684b0();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        this.f72986g0 = (String) obj;
        synchronized (this) {
            this.f73103m0 |= 512;
        }
        notifyPropertyChanged(C13449BR.title);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        String string;
        int i10;
        int iM11674e0;
        boolean z10;
        int i11;
        boolean z11;
        int i12;
        Resources resources;
        int i13;
        synchronized (this) {
            j10 = this.f73103m0;
            this.f73103m0 = 0L;
        }
        float f10 = this.f72989j0;
        boolean z12 = this.f72991l0;
        String str = this.f72982c0;
        boolean z13 = this.f72990k0;
        String str2 = this.f72987h0;
        Integer num = this.f72984e0;
        String str3 = this.f72983d0;
        EnumC12444i0 enumC12444i0 = this.f72985f0;
        Integer num2 = this.f72988i0;
        String str4 = this.f72986g0;
        long j11 = j10 & 1025;
        int i14 = 0;
        if (j11 != 0) {
            boolean z14 = f10 > 1.0f;
            if (j11 != 0) {
                j10 |= z14 ? 4096L : 2048L;
            }
            if (z14) {
                resources = this.f72979Z.getResources();
                i13 = R.string.widescreen_dimension_ratio;
            } else {
                resources = this.f72979Z.getResources();
                i13 = R.string.square_dimension_ratio;
            }
            string = resources.getString(i13);
        } else {
            string = null;
        }
        if ((j10 & 1444) != 0) {
            long j12 = j10 & 1152;
            if (j12 != 0) {
                z10 = enumC12444i0 == EnumC12444i0.CIRCLE;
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
            iM11674e0 = ViewDataBinding.m11674e0(num2);
            i11 = i12;
        } else {
            i10 = 0;
            iM11674e0 = 0;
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
            C2177e.m3548a(this.f72977X, str2);
            this.f72977X.setVisibility(i15);
        }
        if ((j10 & 1152) != 0) {
            this.f72978Y.setCircularImage(z10);
            this.f72981b0.setGravity(i10);
            if (ViewDataBinding.f31006L >= 17) {
                this.f72981b0.setTextAlignment(i11);
            }
        }
        if (j14 != 0) {
            this.f72978Y.setBackgroundColor(str3);
        }
        if ((j10 & 1444) != 0) {
            z11 = z13;
            C21972G0.m28623n((InterfaceC22696w0) this.f31023k, this.f72978Y, str, null, null, false, null, enumC12444i0, num, iM11674e0, false);
        } else {
            z11 = z13;
        }
        if ((j10 & 1025) != 0) {
            C21972G0.m28610a(this.f72979Z, string);
        }
        if ((j10 & 1536) != 0) {
            C2177e.m3548a(this.f72981b0, str4);
        }
        if ((j10 & 1546) != 0) {
            C22193T1.m28763a(this.f72981b0, z11, z12, str4);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73103m0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73103m0 = 1024L;
        }
        m11684b0();
    }
}
