package p338q8;

import I2.e;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.o3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6039o3 extends AbstractC6022n3 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f73105c0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (125 == i10) {
            o0((String) obj);
            return true;
        }
        if (160 != i10) {
            return false;
        }
        p0((Boolean) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f73105c0;
            this.f73105c0 = 0L;
        }
        String str = this.f73033a0;
        Boolean bool = this.f73034b0;
        long j11 = j10 & 6;
        int i10 = 0;
        if (j11 != 0) {
            boolean zF0 = ViewDataBinding.f0(bool);
            if (j11 != 0) {
                j10 |= zF0 ? 16L : 8L;
            }
            if (!zF0) {
                i10 = 8;
            }
        }
        if ((5 & j10) != 0) {
            e.a(this.f73031Y, str);
        }
        if ((j10 & 6) != 0) {
            this.f73032Z.setVisibility(i10);
        }
    }

    @Override // p338q8.AbstractC6022n3
    public final void o0(String str) {
        this.f73033a0 = str;
        synchronized (this) {
            this.f73105c0 |= 1;
        }
        notifyPropertyChanged(125);
        b0();
    }

    @Override // p338q8.AbstractC6022n3
    public final void p0(Boolean bool) {
        this.f73034b0 = bool;
        synchronized (this) {
            this.f73105c0 |= 2;
        }
        notifyPropertyChanged(BR.hasVariation);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73105c0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73105c0 = 4L;
        }
        b0();
    }
}
