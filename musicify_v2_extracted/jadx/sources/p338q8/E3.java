package p338q8;

import I2.e;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class E3 extends D3 {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f69849Z;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (454 != i10) {
            return false;
        }
        o0((String) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f69849Z;
            this.f69849Z = 0L;
        }
        String str = this.f69757Y;
        if ((j10 & 3) != 0) {
            e.a(this.f69756X, str);
        }
    }

    @Override // p338q8.D3
    public final void o0(String str) {
        this.f69757Y = str;
        synchronized (this) {
            this.f69849Z |= 1;
        }
        notifyPropertyChanged(BR.upcomingTime);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f69849Z != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f69849Z = 2L;
        }
        b0();
    }
}
