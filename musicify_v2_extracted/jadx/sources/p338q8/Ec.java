package p338q8;

import I2.e;
import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import p199j7.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Ec extends Dc {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final SparseIntArray f69877n0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public long f69878m0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f69877n0 = sparseIntArray;
        sparseIntArray.put(R.id.image_holder, 8);
        sparseIntArray.put(R.id.text_container, 9);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (399 == i10) {
            this.f69793f0 = (Integer) obj;
            synchronized (this) {
                this.f69878m0 |= 1;
            }
            notifyPropertyChanged(BR.sideImage);
            b0();
            return true;
        }
        if (424 == i10) {
            this.f69795h0 = (String) obj;
            synchronized (this) {
                this.f69878m0 |= 2;
            }
            notifyPropertyChanged(BR.subtitle);
            b0();
            return true;
        }
        if (342 == i10) {
            this.f69799l0 = (String) obj;
            synchronized (this) {
                this.f69878m0 |= 4;
            }
            notifyPropertyChanged(BR.profileUserName);
            b0();
            return true;
        }
        if (64 == i10) {
            this.f69796i0 = (Boolean) obj;
            synchronized (this) {
                this.f69878m0 |= 8;
            }
            notifyPropertyChanged(64);
            b0();
            return true;
        }
        if (341 == i10) {
            this.f69798k0 = (String) obj;
            synchronized (this) {
                this.f69878m0 |= 16;
            }
            notifyPropertyChanged(341);
            b0();
            return true;
        }
        if (441 == i10) {
            this.f69794g0 = (String) obj;
            synchronized (this) {
                this.f69878m0 |= 32;
            }
            notifyPropertyChanged(BR.title);
            b0();
            return true;
        }
        if (49 != i10) {
            return false;
        }
        this.f69797j0 = (Boolean) obj;
        synchronized (this) {
            this.f69878m0 |= 64;
        }
        notifyPropertyChanged(49);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0088 A[PHI: r2
      0x0088: PHI (r2v2 long) = (r2v1 long), (r2v20 long) binds: [B:31:0x006e, B:40:0x0083] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:54:0x00aa A[PHI: r2
      0x00aa: PHI (r2v4 long) = (r2v3 long), (r2v18 long) binds: [B:44:0x0090, B:51:0x00a4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:80:0x00f9 A[PHI: r2
      0x00f9: PHI (r2v7 long) = (r2v6 long), (r2v14 long) binds: [B:71:0x00e1, B:78:0x00f4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:93:0x0117 A[PHI: r2
      0x0117: PHI (r2v9 long) = (r2v8 long), (r2v12 long) binds: [B:82:0x00fe, B:91:0x0112] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int iE0;
        boolean z10;
        int i10;
        int i11;
        int i12;
        long j11;
        int i13;
        int i14;
        int i15;
        int i16;
        String str;
        int i17;
        synchronized (this) {
            j10 = this.f69878m0;
            this.f69878m0 = 0L;
        }
        Integer num = this.f69793f0;
        String str2 = this.f69795h0;
        String str3 = this.f69799l0;
        Boolean bool = this.f69796i0;
        String str4 = this.f69798k0;
        String str5 = this.f69794g0;
        Boolean bool2 = this.f69797j0;
        long j12 = j10 & 133;
        if (j12 != 0) {
            z10 = num == null;
            if (j12 != 0) {
                j10 = z10 ? j10 | 512 : j10 | 256;
            }
            if ((j10 & 129) != 0) {
                j10 |= z10 ? 8192L : 4096L;
            }
            long j13 = j10 & 129;
            i10 = (j13 == 0 || !z10) ? 0 : 8;
            iE0 = j13 != 0 ? ViewDataBinding.e0(num) : 0;
        } else {
            iE0 = 0;
            z10 = false;
            i10 = 0;
        }
        long j14 = j10 & 130;
        if (j14 == 0) {
            i11 = 0;
        } else {
            boolean z11 = str2 == null;
            if (j14 != 0) {
                j10 |= z11 ? 2048L : 1024L;
            }
            if (z11) {
                i11 = 8;
            } else {
                i11 = 0;
            }
        }
        long j15 = j10 & 136;
        if (j15 != 0) {
            boolean zF0 = ViewDataBinding.f0(bool);
            if (j15 != 0) {
                j10 |= zF0 ? 131072L : 65536L;
            }
            if (zF0) {
                i12 = 0;
            } else {
                i12 = 8;
            }
        } else {
            i12 = 0;
        }
        long j16 = j10 & 144;
        if (j16 != 0) {
            boolean z12 = str4 == null;
            if (j16 != 0) {
                j10 |= z12 ? 524288L : 262144L;
            }
            i13 = z12 ? 8 : 0;
            j11 = 0;
        } else {
            j11 = 0;
            i13 = 0;
        }
        long j17 = j10 & 192;
        if (j17 != j11) {
            boolean zF1 = ViewDataBinding.f0(bool2);
            if (j17 != j11) {
                j10 |= zF1 ? 32768L : 16384L;
            }
            if (zF1) {
                i14 = 8;
            } else {
                i14 = 0;
            }
        } else {
            i14 = 0;
        }
        long j18 = 512 & j10;
        if (j18 == j11) {
            i15 = 0;
        } else {
            boolean z13 = str3 == null;
            if (j18 != j11) {
                j10 |= z13 ? 2097152L : 1048576L;
            }
            if (z13) {
                i15 = 8;
            } else {
                i15 = 0;
            }
        }
        long j19 = 133 & j10;
        if (j19 != j11) {
            i16 = z10 ? i15 : 8;
        } else {
            i16 = 0;
        }
        if ((j10 & 192) != j11) {
            this.f69785X.setVisibility(i14);
        }
        if ((j10 & 136) != j11) {
            this.f69786Y.setVisibility(i12);
        }
        if ((132 & j10) != j11) {
            this.f69787Z.setUserName(str3);
        }
        if (j19 != j11) {
            this.f69787Z.setVisibility(i16);
        }
        if ((j10 & 144) != j11) {
            this.f69788a0.setVisibility(i13);
            str = str5;
            i17 = i11;
            G0.n((InterfaceC6171w0) this.f30570k, this.f69788a0, str4, null, null, false, a.SQUARE_CENTER_CROP, EnumC3607i0.CIRCLE, null, 37, false);
        } else {
            str = str5;
            i17 = i11;
        }
        if ((j10 & 129) != j11) {
            this.f69789b0.setImageResource(iE0);
            this.f69789b0.setVisibility(i10);
        }
        if ((j10 & 130) != j11) {
            e.a(this.f69791d0, str2);
            this.f69791d0.setVisibility(i17);
        }
        if ((j10 & 160) != j11) {
            e.a(this.f69792e0, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f69878m0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f69878m0 = 128L;
        }
        b0();
    }
}
