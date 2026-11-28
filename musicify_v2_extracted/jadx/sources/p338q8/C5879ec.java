package p338q8;

import I2.a;
import I2.e;
import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.common.SwipingAddDownloadStateButton;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.ec, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5879ec extends AbstractC5845cc {

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public static final ViewDataBinding.f f72248E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public static final SparseIntArray f72249F0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public long f72250D0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(16);
        f72248E0 = fVar;
        fVar.a(2, new String[]{"social_badges"}, new int[]{11}, new int[]{R.layout.social_badges});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72249F0 = sparseIntArray;
        sparseIntArray.put(R.id.artwork_end_spacing, 12);
        sparseIntArray.put(R.id.chart_playlist_track_position, 13);
        sparseIntArray.put(R.id.end_barrier, 14);
        sparseIntArray.put(R.id.divider, 15);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f72250D0 |= 1;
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
            this.f72250D0 |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (186 == i10) {
            ((Float) obj).floatValue();
            return true;
        }
        if (224 == i10) {
            this.f72020B0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72250D0 |= 8;
            }
            notifyPropertyChanged(224);
            b0();
            return true;
        }
        if (223 == i10) {
            this.f72019A0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72250D0 |= 16;
            }
            notifyPropertyChanged(BR.isExplicit);
            b0();
            return true;
        }
        if (205 == i10) {
            this.f72049y0 = (Boolean) obj;
            synchronized (this) {
                this.f72250D0 |= 32;
            }
            notifyPropertyChanged(BR.isAddMusicMode);
            b0();
            return true;
        }
        if (68 == i10) {
            this.f72040p0 = (String) obj;
            return true;
        }
        if (26 == i10) {
            this.f72037m0 = (String) obj;
            return true;
        }
        if (56 == i10) {
            this.f72046v0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72250D0 |= 256;
            }
            notifyPropertyChanged(56);
            b0();
            return true;
        }
        if (253 == i10) {
            this.f72050z0 = (Boolean) obj;
            synchronized (this) {
                this.f72250D0 |= 512;
            }
            notifyPropertyChanged(BR.isSelected);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f72042r0 = (Integer) obj;
            return true;
        }
        if (146 == i10) {
            this.f72044t0 = (String) obj;
            return true;
        }
        if (320 == i10) {
            this.f72047w0 = ((Long) obj).longValue();
            synchronized (this) {
                this.f72250D0 |= 4096;
            }
            notifyPropertyChanged(320);
            b0();
            return true;
        }
        if (190 == i10) {
            this.f72036l0 = (String) obj;
            synchronized (this) {
                this.f72250D0 |= 8192;
            }
            notifyPropertyChanged(BR.imageUrl);
            b0();
            return true;
        }
        if (240 == i10) {
            this.f72021C0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72250D0 |= 16384;
            }
            notifyPropertyChanged(240);
            b0();
            return true;
        }
        if (424 == i10) {
            this.f72043s0 = (String) obj;
            synchronized (this) {
                this.f72250D0 |= 32768;
            }
            notifyPropertyChanged(BR.subtitle);
            b0();
            return true;
        }
        if (407 == i10) {
            this.f72048x0 = (String) obj;
            synchronized (this) {
                this.f72250D0 |= 65536;
            }
            notifyPropertyChanged(407);
            b0();
            return true;
        }
        if (323 == i10) {
            this.f72038n0 = (Integer) obj;
            return true;
        }
        if (28 == i10) {
            this.f72039o0 = (EnumC3607i0) obj;
            return true;
        }
        if (131 == i10) {
            this.f72045u0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72250D0 |= 524288;
            }
            notifyPropertyChanged(131);
            b0();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        this.f72041q0 = (String) obj;
        synchronized (this) {
            this.f72250D0 |= 1048576;
        }
        notifyPropertyChanged(BR.title);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        int i11;
        int i12;
        boolean z10;
        String str;
        synchronized (this) {
            j10 = this.f72250D0;
            this.f72250D0 = 0L;
        }
        boolean z11 = this.f72020B0;
        boolean z12 = this.f72019A0;
        Boolean bool = this.f72049y0;
        int i13 = this.f72046v0;
        Boolean bool2 = this.f72050z0;
        long j11 = this.f72047w0;
        String str2 = this.f72036l0;
        boolean z13 = this.f72021C0;
        String str3 = this.f72043s0;
        String str4 = this.f72048x0;
        int i14 = this.f72045u0;
        String str5 = this.f72041q0;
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
            boolean zF0 = ViewDataBinding.f0(bool);
            if (j14 != 0) {
                j10 |= zF0 ? 570425344L : 285212672L;
            }
            int i16 = zF0 ? 8 : 0;
            i11 = zF0 ? 0 : 8;
            i12 = i16;
        } else {
            i11 = 0;
            i12 = 0;
        }
        boolean zF1 = (j10 & 2097664) != 0 ? ViewDataBinding.f0(bool2) : false;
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
            G0.n((InterfaceC6171w0) this.f30570k, this.f72024Z, str2, null, null, false, null, null, null, 0, false);
        } else {
            z10 = z13;
            str = str4;
        }
        if ((j18 & 2113536) != 0) {
            this.f72026b0.setVisibility(i17);
            this.f72026b0.setPlaying(z10);
        }
        if ((j18 & 2097160) != 0) {
            this.f72027c0.setVisibility(i10);
        }
        if ((j18 & 2097184) != 0) {
            this.f72028d0.setVisibility(i12);
            this.f72030f0.setVisibility(i11);
        }
        if ((j18 & 2097664) != 0) {
            a.a(this.f72030f0, zF1);
        }
        if (j16 != 0) {
            e.a(this.f72032h0, str3);
        }
        if ((j18 & 2625792) != 0) {
            SwipingAddDownloadStateButton.d(this.f72033i0, i13, i14, j11);
        }
        if ((j18 & 3145728) != 0) {
            e.a(this.f72034j0, str5);
        }
        if ((j18 & 3145744) != 0) {
            T1.b(this.f72034j0, z12, str5);
        }
        if (j17 != 0) {
            e.a(this.f72035k0, str);
        }
        this.f72031g0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f72250D0 != 0) {
                    return true;
                }
                return this.f72031g0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72250D0 = 2097152L;
        }
        this.f72031g0.x();
        b0();
    }
}
