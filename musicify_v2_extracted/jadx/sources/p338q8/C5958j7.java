package p338q8;

import I2.e;
import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import p199j7.a;

/* JADX INFO: renamed from: q8.j7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5958j7 extends AbstractC5942i7 {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final SparseIntArray f72715l0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public long f72716k0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72715l0 = sparseIntArray;
        sparseIntArray.put(R.id.image_container, 6);
        sparseIntArray.put(R.id.edit_button, 7);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (255 == i10) {
            this.f72598e0 = (Boolean) obj;
            synchronized (this) {
                this.f72716k0 |= 1;
            }
            notifyPropertyChanged(255);
            b0();
            return true;
        }
        if (459 == i10) {
            p0((String) obj);
            return true;
        }
        if (323 == i10) {
            this.f72603j0 = (Integer) obj;
            synchronized (this) {
                this.f72716k0 |= 4;
            }
            notifyPropertyChanged(323);
            b0();
            return true;
        }
        if (341 == i10) {
            o0((String) obj);
            return true;
        }
        if (441 == i10) {
            setTitle((String) obj);
            return true;
        }
        if (401 != i10) {
            return false;
        }
        this.f72602i0 = (Boolean) obj;
        synchronized (this) {
            this.f72716k0 |= 32;
        }
        notifyPropertyChanged(401);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0034 A[PHI: r2
      0x0034: PHI (r2v1 long) = (r2v0 long), (r2v20 long) binds: [B:7:0x001f, B:14:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x005c  */
    /* JADX WARN: Code duplicated, block: B:60:0x00cd A[PHI: r2
      0x00cd: PHI (r2v9 long) = (r2v4 long), (r2v14 long) binds: [B:48:0x00b3, B:57:0x00c8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:74:0x00ea A[PHI: r2
      0x00ea: PHI (r2v11 long) = (r2v10 long), (r2v12 long) binds: [B:62:0x00d3, B:71:0x00e5] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        int i10;
        boolean z10;
        float dimension;
        float dimension2;
        int i11;
        int i12;
        int i13;
        String str;
        synchronized (this) {
            j10 = this.f72716k0;
            j11 = 0;
            this.f72716k0 = 0L;
        }
        Boolean bool = this.f72598e0;
        String str2 = this.f72599f0;
        Integer num = this.f72603j0;
        String str3 = this.f72601h0;
        String str4 = this.f72600g0;
        Boolean bool2 = this.f72602i0;
        long j12 = j10 & 65;
        int i14 = 0;
        if (j12 != 0) {
            boolean zF0 = ViewDataBinding.f0(bool);
            if (j12 != 0) {
                j10 |= zF0 ? 256L : 128L;
            }
            if (zF0) {
                i10 = 8;
            } else {
                i10 = 0;
            }
        } else {
            i10 = 0;
        }
        if ((78 & j10) != 0) {
            long j13 = j10 & 74;
            if (j13 != 0) {
                z10 = str3 == null;
                if (j13 != 0) {
                    j10 = z10 ? j10 | 1052672 : j10 | 526336;
                }
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        long j14 = j10 & 96;
        if (j14 != 0) {
            boolean zF1 = ViewDataBinding.f0(bool2);
            if (j14 != 0) {
                j10 |= zF1 ? 66560L : 33280L;
            }
            dimension = zF1 ? 0.0f : this.f72593Z.getResources().getDimension(R.dimen.light_identity_platter_side_margin);
            dimension2 = zF1 ? 0.0f : this.f72595b0.getResources().getDimension(R.dimen.light_identity_platter_label_side_margin);
        } else {
            j11 = 0;
            dimension = 0.0f;
            dimension2 = 0.0f;
        }
        if ((1052672 & j10) != j11) {
            long j15 = 1048576 & j10;
            if (j15 == j11) {
                i11 = 0;
            } else {
                boolean z11 = str2 == null;
                if (j15 != j11) {
                    j10 |= z11 ? 262144L : 131072L;
                }
                if (z11) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
            }
            long j16 = 4096 & j10;
            if (j16 == j11) {
                i12 = 0;
            } else {
                boolean z12 = str2 != null;
                if (j16 != j11) {
                    j10 |= z12 ? 16384L : 8192L;
                }
                if (z12) {
                    i12 = 0;
                } else {
                    i12 = 8;
                }
            }
        } else {
            i11 = 0;
            i12 = 0;
        }
        long j17 = j10 & 74;
        if (j17 != j11) {
            i13 = z10 ? i12 : 8;
            if (z10) {
                i14 = i11;
            }
        } else {
            i13 = 0;
        }
        if (j17 != j11) {
            this.f72592Y.setVisibility(i14);
            this.f72594a0.setVisibility(i13);
        }
        if ((76 & j10) != j11) {
            str = str4;
            G0.n((InterfaceC6171w0) this.f30570k, this.f72592Y, str3, null, null, false, a.SQUARE_CENTER_CROP, EnumC3607i0.CIRCLE, num, 37, false);
        } else {
            str = str4;
        }
        if ((j10 & 96) != j11) {
            I8.z(this.f72593Z, dimension);
            I8.y(this.f72593Z, dimension);
            I8.z(this.f72595b0, dimension2);
            I8.y(this.f72595b0, dimension2);
        }
        if ((j10 & 65) != j11) {
            this.f72593Z.setVisibility(i10);
            this.f72596c0.setVisibility(i10);
        }
        if ((j10 & 66) != j11) {
            this.f72594a0.setUserName(str2);
            e.a(this.f72597d0, str2);
        }
        if ((j10 & 80) != j11) {
            e.a(this.f72595b0, str);
        }
    }

    @Override // p338q8.AbstractC5942i7
    public final void o0(String str) {
        this.f72601h0 = str;
        synchronized (this) {
            this.f72716k0 |= 8;
        }
        notifyPropertyChanged(341);
        b0();
    }

    @Override // p338q8.AbstractC5942i7
    public final void p0(String str) {
        this.f72599f0 = str;
        synchronized (this) {
            this.f72716k0 |= 2;
        }
        notifyPropertyChanged(BR.userName);
        b0();
    }

    @Override // p338q8.AbstractC5942i7
    public final void setTitle(String str) {
        this.f72600g0 = str;
        synchronized (this) {
            this.f72716k0 |= 16;
        }
        notifyPropertyChanged(BR.title);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72716k0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72716k0 = 64L;
        }
        b0();
    }
}
