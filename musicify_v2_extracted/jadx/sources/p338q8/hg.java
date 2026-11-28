package p338q8;

import com.apple.android.music.common.R0;
import com.apple.android.music.common.TrackActionButton;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class hg extends gg {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f72569d0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f72569d0 |= 1;
        }
        return true;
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
        if (343 == i10) {
            setProgress(((Float) obj).floatValue());
            return true;
        }
        if (95 == i10) {
            this.f72489Z = (R0) obj;
            return true;
        }
        if (344 != i10) {
            return false;
        }
        r0((BaseContentItem) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f72569d0;
            this.f72569d0 = 0L;
        }
        boolean z10 = this.f72490a0;
        boolean z11 = this.f72491b0;
        float f10 = this.f72492c0;
        BaseContentItem baseContentItem = this.f72488Y;
        long j11 = j10 & 47;
        int i10 = 0;
        if (j11 != 0) {
            boolean zK = TrackActionButton.k(baseContentItem, z10, z11, f10);
            if (j11 != 0) {
                j10 |= zK ? 128L : 64L;
            }
            if (!zK) {
                i10 = 8;
            }
        }
        if ((j10 & 47) != 0) {
            this.f72487X.setVisibility(i10);
        }
    }

    @Override // p338q8.gg
    public final void o0(boolean z10) {
        this.f72491b0 = z10;
        synchronized (this) {
            this.f72569d0 |= 4;
        }
        notifyPropertyChanged(13);
        b0();
    }

    @Override // p338q8.gg
    public final void p0(R0 r10) {
        this.f72489Z = r10;
    }

    @Override // p338q8.gg
    public final void q0(boolean z10) {
        this.f72490a0 = z10;
        synchronized (this) {
            this.f72569d0 |= 2;
        }
        notifyPropertyChanged(219);
        b0();
    }

    @Override // p338q8.gg
    public final void r0(BaseContentItem baseContentItem) {
        n0(0, baseContentItem);
        this.f72488Y = baseContentItem;
        synchronized (this) {
            this.f72569d0 |= 1;
        }
        notifyPropertyChanged(BR.progressContentItem);
        b0();
    }

    @Override // p338q8.gg
    public final void setProgress(float f10) {
        this.f72492c0 = f10;
        synchronized (this) {
            this.f72569d0 |= 8;
        }
        notifyPropertyChanged(BR.progress);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72569d0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72569d0 = 32L;
        }
        b0();
    }
}
