package p338q8;

import I2.e;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.x2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6190x2 extends AbstractC6173w2 {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f73821a0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (441 == i10) {
            this.f73733Y = (String) obj;
            synchronized (this) {
                this.f73821a0 |= 1;
            }
            notifyPropertyChanged(BR.title);
            b0();
            return true;
        }
        if (406 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (211 != i10) {
            return false;
        }
        this.f73734Z = (Boolean) obj;
        synchronized (this) {
            this.f73821a0 |= 4;
        }
        notifyPropertyChanged(BR.isDarkArtwork);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f73821a0;
            this.f73821a0 = 0L;
        }
        String str = this.f73733Y;
        Boolean bool = this.f73734Z;
        long j11 = 9 & j10;
        long j12 = j10 & 12;
        if (j11 != 0) {
            e.a(this.f73732X, str);
        }
        if (j12 != 0) {
            T1.k(this.f73732X, bool, null);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73821a0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73821a0 = 8L;
        }
        b0();
    }
}
