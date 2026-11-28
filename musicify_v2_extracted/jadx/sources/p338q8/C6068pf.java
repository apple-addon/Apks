package p338q8;

import com.apple.android.music.common.SwipingTrackActionButton;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.pf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6068pf extends AbstractC6051of {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f73225d0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (219 == i10) {
            q0(((Boolean) obj).booleanValue());
            return true;
        }
        if (13 == i10) {
            o0(((Boolean) obj).booleanValue());
            return true;
        }
        if (320 == i10) {
            setPersistentId(((Long) obj).longValue());
            return true;
        }
        if (343 == i10) {
            setProgress(((Float) obj).floatValue());
            return true;
        }
        if (56 != i10) {
            return false;
        }
        p0(((Integer) obj).intValue());
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f73225d0;
            this.f73225d0 = 0L;
        }
        boolean z10 = this.f73157Y;
        boolean z11 = this.f73158Z;
        long j11 = this.f73161c0;
        float f10 = this.f73159a0;
        int i10 = this.f73160b0;
        long j12 = j10 & 63;
        int i11 = 0;
        if (j12 != 0) {
            boolean zR = SwipingTrackActionButton.r(j11, z10, z11, f10, i10);
            if (j12 != 0) {
                j10 |= zR ? 128L : 64L;
            }
            if (!zR) {
                i11 = 8;
            }
        }
        if ((j10 & 63) != 0) {
            this.f73156X.setVisibility(i11);
        }
    }

    @Override // p338q8.AbstractC6051of
    public final void o0(boolean z10) {
        this.f73158Z = z10;
        synchronized (this) {
            this.f73225d0 |= 2;
        }
        notifyPropertyChanged(13);
        b0();
    }

    @Override // p338q8.AbstractC6051of
    public final void p0(int i10) {
        this.f73160b0 = i10;
        synchronized (this) {
            this.f73225d0 |= 16;
        }
        notifyPropertyChanged(56);
        b0();
    }

    @Override // p338q8.AbstractC6051of
    public final void q0(boolean z10) {
        this.f73157Y = z10;
        synchronized (this) {
            this.f73225d0 |= 1;
        }
        notifyPropertyChanged(219);
        b0();
    }

    @Override // p338q8.AbstractC6051of
    public final void setPersistentId(long j10) {
        this.f73161c0 = j10;
        synchronized (this) {
            this.f73225d0 |= 4;
        }
        notifyPropertyChanged(320);
        b0();
    }

    @Override // p338q8.AbstractC6051of
    public final void setProgress(float f10) {
        this.f73159a0 = f10;
        synchronized (this) {
            this.f73225d0 |= 8;
        }
        notifyPropertyChanged(BR.progress);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73225d0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73225d0 = 32L;
        }
        b0();
    }
}
