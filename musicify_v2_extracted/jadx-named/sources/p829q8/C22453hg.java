package p829q8;

import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.TrackActionButton;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: q8.hg */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22453hg extends AbstractC22435gg {

    /* JADX INFO: renamed from: d0 */
    public long f74277d0;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f74277d0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (219 == i10) {
            mo28918q0(((Boolean) obj).booleanValue());
            return true;
        }
        if (13 == i10) {
            mo28916o0(((Boolean) obj).booleanValue());
            return true;
        }
        if (343 == i10) {
            setProgress(((Float) obj).floatValue());
            return true;
        }
        if (95 == i10) {
            this.f74197Z = (InterfaceC11571R0) obj;
            return true;
        }
        if (344 != i10) {
            return false;
        }
        mo28919r0((BaseContentItem) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f74277d0;
            this.f74277d0 = 0L;
        }
        boolean z10 = this.f74198a0;
        boolean z11 = this.f74199b0;
        float f10 = this.f74200c0;
        BaseContentItem baseContentItem = this.f74196Y;
        long j11 = j10 & 47;
        int i10 = 0;
        if (j11 != 0) {
            boolean zM15879k = TrackActionButton.m15879k(baseContentItem, z10, z11, f10);
            if (j11 != 0) {
                j10 |= zM15879k ? 128L : 64L;
            }
            if (!zM15879k) {
                i10 = 8;
            }
        }
        if ((j10 & 47) != 0) {
            this.f74195X.setVisibility(i10);
        }
    }

    @Override // p829q8.AbstractC22435gg
    /* JADX INFO: renamed from: o0 */
    public final void mo28916o0(boolean z10) {
        this.f74199b0 = z10;
        synchronized (this) {
            this.f74277d0 |= 4;
        }
        notifyPropertyChanged(13);
        m11684b0();
    }

    @Override // p829q8.AbstractC22435gg
    /* JADX INFO: renamed from: p0 */
    public final void mo28917p0(InterfaceC11571R0 interfaceC11571R0) {
        this.f74197Z = interfaceC11571R0;
    }

    @Override // p829q8.AbstractC22435gg
    /* JADX INFO: renamed from: q0 */
    public final void mo28918q0(boolean z10) {
        this.f74198a0 = z10;
        synchronized (this) {
            this.f74277d0 |= 2;
        }
        notifyPropertyChanged(219);
        m11684b0();
    }

    @Override // p829q8.AbstractC22435gg
    /* JADX INFO: renamed from: r0 */
    public final void mo28919r0(BaseContentItem baseContentItem) {
        m11695n0(0, baseContentItem);
        this.f74196Y = baseContentItem;
        synchronized (this) {
            this.f74277d0 |= 1;
        }
        notifyPropertyChanged(C13449BR.progressContentItem);
        m11684b0();
    }

    @Override // p829q8.AbstractC22435gg
    public final void setProgress(float f10) {
        this.f74200c0 = f10;
        synchronized (this) {
            this.f74277d0 |= 8;
        }
        notifyPropertyChanged(C13449BR.progress);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74277d0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74277d0 = 32L;
        }
        m11684b0();
    }
}
