package p829q8;

import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.common.SwipingAddDownloadStateButton;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2173a;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.ec */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22395ec extends AbstractC22359cc {

    /* JADX INFO: renamed from: E0 */
    public static final ViewDataBinding.C8869f f73956E0;

    /* JADX INFO: renamed from: F0 */
    public static final SparseIntArray f73957F0;

    /* JADX INFO: renamed from: D0 */
    public long f73958D0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(16);
        f73956E0 = c8869f;
        c8869f.m11700a(2, new String[]{"social_badges"}, new int[]{11}, new int[]{R.layout.social_badges});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73957F0 = sparseIntArray;
        sparseIntArray.put(R.id.artwork_end_spacing, 12);
        sparseIntArray.put(R.id.chart_playlist_track_position, 13);
        sparseIntArray.put(R.id.end_barrier, 14);
        sparseIntArray.put(R.id.divider, 15);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f73958D0 |= 1;
            }
            return true;
        }
        if (i10 != 1) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f73958D0 |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (186 == i10) {
            ((Float) obj).floatValue();
            return true;
        }
        if (224 == i10) {
            this.f73728B0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73958D0 |= 8;
            }
            notifyPropertyChanged(224);
            m11684b0();
            return true;
        }
        if (223 == i10) {
            this.f73727A0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73958D0 |= 16;
            }
            notifyPropertyChanged(C13449BR.isExplicit);
            m11684b0();
            return true;
        }
        if (205 == i10) {
            this.f73757y0 = (Boolean) obj;
            synchronized (this) {
                this.f73958D0 |= 32;
            }
            notifyPropertyChanged(C13449BR.isAddMusicMode);
            m11684b0();
            return true;
        }
        if (68 == i10) {
            this.f73748p0 = (String) obj;
            return true;
        }
        if (26 == i10) {
            this.f73745m0 = (String) obj;
            return true;
        }
        if (56 == i10) {
            this.f73754v0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73958D0 |= 256;
            }
            notifyPropertyChanged(56);
            m11684b0();
            return true;
        }
        if (253 == i10) {
            this.f73758z0 = (Boolean) obj;
            synchronized (this) {
                this.f73958D0 |= 512;
            }
            notifyPropertyChanged(C13449BR.isSelected);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f73750r0 = (Integer) obj;
            return true;
        }
        if (146 == i10) {
            this.f73752t0 = (String) obj;
            return true;
        }
        if (320 == i10) {
            this.f73755w0 = ((Long) obj).longValue();
            synchronized (this) {
                this.f73958D0 |= 4096;
            }
            notifyPropertyChanged(320);
            m11684b0();
            return true;
        }
        if (190 == i10) {
            this.f73744l0 = (String) obj;
            synchronized (this) {
                this.f73958D0 |= 8192;
            }
            notifyPropertyChanged(C13449BR.imageUrl);
            m11684b0();
            return true;
        }
        if (240 == i10) {
            this.f73729C0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73958D0 |= 16384;
            }
            notifyPropertyChanged(240);
            m11684b0();
            return true;
        }
        if (424 == i10) {
            this.f73751s0 = (String) obj;
            synchronized (this) {
                this.f73958D0 |= 32768;
            }
            notifyPropertyChanged(C13449BR.subtitle);
            m11684b0();
            return true;
        }
        if (407 == i10) {
            this.f73756x0 = (String) obj;
            synchronized (this) {
                this.f73958D0 |= 65536;
            }
            notifyPropertyChanged(407);
            m11684b0();
            return true;
        }
        if (323 == i10) {
            this.f73746n0 = (Integer) obj;
            return true;
        }
        if (28 == i10) {
            this.f73747o0 = (EnumC12444i0) obj;
            return true;
        }
        if (131 == i10) {
            this.f73753u0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73958D0 |= 524288;
            }
            notifyPropertyChanged(131);
            m11684b0();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        this.f73749q0 = (String) obj;
        synchronized (this) {
            this.f73958D0 |= 1048576;
        }
        notifyPropertyChanged(C13449BR.title);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        int i11;
        int i12;
        boolean z10;
        String str;
        synchronized (this) {
            j10 = this.f73958D0;
            this.f73958D0 = 0L;
        }
        boolean z11 = this.f73728B0;
        boolean z12 = this.f73727A0;
        Boolean bool = this.f73757y0;
        int i13 = this.f73754v0;
        Boolean bool2 = this.f73758z0;
        long j11 = this.f73755w0;
        String str2 = this.f73744l0;
        boolean z13 = this.f73729C0;
        String str3 = this.f73751s0;
        String str4 = this.f73756x0;
        int i14 = this.f73753u0;
        String str5 = this.f73749q0;
        long j12 = j10 & 2097160;
        int i15 = 0;
        long j13 = j10;
        if (j12 != 0) {
            boolean z14 = z11;
            if (j12 != 0) {
                j13 |= z14 ? 134217728L : 67108864L;
            }
            i10 = z14 ? 0 : 4;
            j10 = j13;
        } else {
            i10 = 0;
        }
        long j14 = j10 & 2097184;
        if (j14 != 0) {
            boolean zM11675f0 = ViewDataBinding.m11675f0(bool);
            if (j14 != 0) {
                j10 |= zM11675f0 ? 570425344L : 285212672L;
            }
            int i16 = zM11675f0 ? 8 : 0;
            i11 = zM11675f0 ? 0 : 8;
            i12 = i16;
        } else {
            i11 = 0;
            i12 = 0;
        }
        boolean zM11675f1 = (j10 & 2097664) != 0 ? ViewDataBinding.m11675f0(bool2) : false;
        long j15 = j10 & 2113536;
        if (j15 != 0) {
            if (j15 != 0) {
                j10 |= z13 ? 8388608L : 4194304L;
            }
            if (!z13) {
                i15 = 8;
            }
        }
        int i17 = i15;
        long j16 = j10 & 2129920;
        long j17 = j10 & 2162688;
        long j18 = j10;
        if ((j10 & 2105344) != 0) {
            z10 = z13;
            str = str4;
            C21972G0.m28623n((InterfaceC22696w0) this.f31023k, this.f73732Z, str2, null, null, false, null, null, null, 0, false);
        } else {
            z10 = z13;
            str = str4;
        }
        if ((j18 & 2113536) != 0) {
            this.f73734b0.setVisibility(i17);
            this.f73734b0.setPlaying(z10);
        }
        if ((j18 & 2097160) != 0) {
            this.f73735c0.setVisibility(i10);
        }
        if ((j18 & 2097184) != 0) {
            this.f73736d0.setVisibility(i12);
            this.f73738f0.setVisibility(i11);
        }
        if ((j18 & 2097664) != 0) {
            C2173a.m3547a(this.f73738f0, zM11675f1);
        }
        if (j16 != 0) {
            C2177e.m3548a(this.f73740h0, str3);
        }
        if ((j18 & 2625792) != 0) {
            SwipingAddDownloadStateButton.m15859d(this.f73741i0, i13, i14, j11);
        }
        if ((j18 & 3145728) != 0) {
            C2177e.m3548a(this.f73742j0, str5);
        }
        if ((j18 & 3145744) != 0) {
            C22193T1.m28764b(this.f73742j0, z12, str5);
        }
        if (j17 != 0) {
            C2177e.m3548a(this.f73743k0, str);
        }
        this.f73739g0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f73958D0 != 0) {
                    return true;
                }
                return this.f73739g0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73958D0 = 2097152L;
        }
        this.f73739g0.mo11697x();
        m11684b0();
    }
}
