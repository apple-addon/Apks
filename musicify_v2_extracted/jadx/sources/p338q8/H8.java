package p338q8;

import I2.e;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class H8 extends G8 {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f70097a0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (441 != i10) {
            return false;
        }
        this.f70013Z = (String) obj;
        synchronized (this) {
            this.f70097a0 |= 1;
        }
        notifyPropertyChanged(BR.title);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f70097a0;
            this.f70097a0 = 0L;
        }
        String str = this.f70013Z;
        if ((j10 & 3) != 0) {
            e.a(this.f70012Y, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70097a0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70097a0 = 2L;
        }
        b0();
    }
}
