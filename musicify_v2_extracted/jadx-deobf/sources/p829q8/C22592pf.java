package p829q8;

import com.apple.android.music.common.SwipingTrackActionButton;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: q8.pf */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22592pf extends AbstractC22575of {

    /* JADX INFO: renamed from: d0 */
    public long f74933d0;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (219 == i10) {
            mo29016q0(((Boolean) obj).booleanValue());
            return true;
        }
        if (13 == i10) {
            mo29014o0(((Boolean) obj).booleanValue());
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
        mo29015p0(((Integer) obj).intValue());
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f74933d0;
            this.f74933d0 = 0L;
        }
        boolean z10 = this.f74865Y;
        boolean z11 = this.f74866Z;
        long j11 = this.f74869c0;
        float f10 = this.f74867a0;
        int i10 = this.f74868b0;
        long j12 = j10 & 63;
        int i11 = 0;
        if (j12 != 0) {
            boolean zM15876r = SwipingTrackActionButton.m15876r(j11, z10, z11, f10, i10);
            if (j12 != 0) {
                j10 |= zM15876r ? 128L : 64L;
            }
            if (!zM15876r) {
                i11 = 8;
            }
        }
        if ((j10 & 63) != 0) {
            this.f74864X.setVisibility(i11);
        }
    }

    @Override // p829q8.AbstractC22575of
    /* JADX INFO: renamed from: o0 */
    public final void mo29014o0(boolean z10) {
        this.f74866Z = z10;
        synchronized (this) {
            this.f74933d0 |= 2;
        }
        notifyPropertyChanged(13);
        m11684b0();
    }

    @Override // p829q8.AbstractC22575of
    /* JADX INFO: renamed from: p0 */
    public final void mo29015p0(int i10) {
        this.f74868b0 = i10;
        synchronized (this) {
            this.f74933d0 |= 16;
        }
        notifyPropertyChanged(56);
        m11684b0();
    }

    @Override // p829q8.AbstractC22575of
    /* JADX INFO: renamed from: q0 */
    public final void mo29016q0(boolean z10) {
        this.f74865Y = z10;
        synchronized (this) {
            this.f74933d0 |= 1;
        }
        notifyPropertyChanged(219);
        m11684b0();
    }

    @Override // p829q8.AbstractC22575of
    public final void setPersistentId(long j10) {
        this.f74869c0 = j10;
        synchronized (this) {
            this.f74933d0 |= 4;
        }
        notifyPropertyChanged(320);
        m11684b0();
    }

    @Override // p829q8.AbstractC22575of
    public final void setProgress(float f10) {
        this.f74867a0 = f10;
        synchronized (this) {
            this.f74933d0 |= 8;
        }
        notifyPropertyChanged(C13449BR.progress);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74933d0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74933d0 = 32L;
        }
        m11684b0();
    }
}
