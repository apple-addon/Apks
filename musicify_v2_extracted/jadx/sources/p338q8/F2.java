package p338q8;

import I2.e;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class F2 extends E2 {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final SparseIntArray f69906l0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public long f69907k0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f69906l0 = sparseIntArray;
        sparseIntArray.put(R.id.artwork_container_view, 5);
        sparseIntArray.put(R.id.compose_view, 6);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (38 == i10) {
            o0((Integer) obj);
            return true;
        }
        if (39 == i10) {
            p0((Drawable) obj);
            return true;
        }
        if (148 == i10) {
            q0((Drawable) obj);
            return true;
        }
        if (431 == i10) {
            r0((Integer) obj);
            return true;
        }
        if (441 == i10) {
            setTitle((String) obj);
            return true;
        }
        if (191 != i10) {
            return false;
        }
        setImageUrls((String[]) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:93:0x0111 A[PHI: r2
      0x0111: PHI (r2v4 long) = (r2v3 long), (r2v7 long) binds: [B:82:0x00fb, B:91:0x010e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        boolean z10;
        boolean z11;
        long j11;
        boolean z12;
        int i11;
        boolean z13;
        String[] strArr;
        int i12;
        Integer numValueOf;
        synchronized (this) {
            j10 = this.f69907k0;
            this.f69907k0 = 0L;
        }
        Integer num = this.f69844f0;
        Drawable drawable = this.f69845g0;
        Drawable drawable2 = this.f69846h0;
        Integer num2 = this.f69847i0;
        String str = this.f69843e0;
        String[] strArr2 = this.f69848j0;
        long j12 = j10 & 65;
        int i13 = 0;
        if (j12 != 0) {
            z10 = num != null;
            if (j12 != 0) {
                j10 |= z10 ? 327680L : 163840L;
            }
            i10 = z10 ? 0 : 8;
        } else {
            i10 = 0;
            z10 = false;
        }
        long j13 = j10 & 70;
        if (j13 != 0) {
            z11 = drawable == null;
            if (j13 != 0) {
                j10 = z11 ? j10 | 256 : j10 | 128;
            }
        } else {
            z11 = false;
        }
        int iE0 = (j10 & 72) != 0 ? ViewDataBinding.e0(num2) : 0;
        long j14 = j10 & 96;
        if (j14 != 0) {
            boolean z14 = strArr2 == null;
            if (j14 != 0) {
                j10 |= z14 ? 4096L : 2048L;
            }
            j11 = 0;
            int length = strArr2 != null ? strArr2.length : 0;
            i11 = z14 ? 8 : 0;
            z13 = length > 1;
            z12 = length == 1;
            if ((j10 & 96) != 0) {
                j10 |= z13 ? 1024L : 512L;
            }
            if ((j10 & 96) != 0) {
                j10 = z12 ? j10 | 1048576 : j10 | 524288;
            }
        } else {
            j11 = 0;
            z12 = false;
            i11 = 0;
            z13 = false;
        }
        String str2 = null;
        if ((j10 & 96) != j11) {
            strArr = z13 ? strArr2 : null;
        } else {
            strArr = null;
        }
        String str3 = ((j10 & 1048576) == j11 || strArr2 == null) ? null : (String) ViewDataBinding.r(strArr2);
        long j15 = j10 & 256;
        if (j15 != j11) {
            boolean z15 = drawable2 == null;
            if (j15 != j11) {
                j10 |= z15 ? 16384L : 8192L;
            }
            i12 = z15 ? 8 : 0;
        }
        long j16 = 65 & j10;
        if (j16 != j11) {
            numValueOf = Integer.valueOf(z10 ? num.intValue() : 0);
        } else {
            numValueOf = null;
        }
        long j17 = j10 & 70;
        if (j17 != j11 && z11) {
            i13 = i12;
        }
        int i14 = i13;
        long j18 = j10 & 96;
        if (j18 != j11 && z12) {
            str2 = str3;
        }
        String str4 = str2;
        if ((j10 & 66) != j11) {
            this.f69836X.setBackground(drawable);
        }
        if ((j10 & 68) != j11 && ViewDataBinding.f30553L >= 23) {
            this.f69836X.setForeground(drawable2);
        }
        if (j17 != j11) {
            this.f69836X.setVisibility(i14);
        }
        if (j16 != j11) {
            this.f69838Z.setBackground(new ColorDrawable(numValueOf.intValue()));
            this.f69838Z.setVisibility(i10);
        }
        if (j18 != j11) {
            this.f69841c0.setVisibility(i11);
            G0.n((InterfaceC6171w0) this.f30570k, this.f69841c0, str4, strArr, null, false, null, null, null, 0, false);
        }
        if ((80 & j10) != j11) {
            e.a(this.f69842d0, str);
        }
        if ((j10 & 72) != j11) {
            this.f69842d0.setTextColor(iE0);
        }
    }

    @Override // p338q8.E2
    public final void o0(Integer num) {
        this.f69844f0 = num;
        synchronized (this) {
            this.f69907k0 |= 1;
        }
        notifyPropertyChanged(38);
        b0();
    }

    @Override // p338q8.E2
    public final void p0(Drawable drawable) {
        this.f69845g0 = drawable;
        synchronized (this) {
            this.f69907k0 |= 2;
        }
        notifyPropertyChanged(39);
        b0();
    }

    @Override // p338q8.E2
    public final void q0(Drawable drawable) {
        this.f69846h0 = drawable;
        synchronized (this) {
            this.f69907k0 |= 4;
        }
        notifyPropertyChanged(BR.foregroundDrawable);
        b0();
    }

    @Override // p338q8.E2
    public final void r0(Integer num) {
        this.f69847i0 = num;
        synchronized (this) {
            this.f69907k0 |= 8;
        }
        notifyPropertyChanged(BR.textColor);
        b0();
    }

    @Override // p338q8.E2
    public final void setImageUrls(String[] strArr) {
        this.f69848j0 = strArr;
        synchronized (this) {
            this.f69907k0 |= 32;
        }
        notifyPropertyChanged(BR.imageUrls);
        b0();
    }

    @Override // p338q8.E2
    public final void setTitle(String str) {
        this.f69843e0 = str;
        synchronized (this) {
            this.f69907k0 |= 16;
        }
        notifyPropertyChanged(BR.title);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f69907k0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f69907k0 = 64L;
        }
        b0();
    }
}
