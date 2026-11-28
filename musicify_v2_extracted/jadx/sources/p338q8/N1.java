package p338q8;

import I2.e;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class N1 extends M1 {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f70618e0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (441 == i10) {
            this.f70469b0 = (String) obj;
            synchronized (this) {
                this.f70618e0 |= 1;
            }
            notifyPropertyChanged(BR.title);
            b0();
            return true;
        }
        if (211 == i10) {
            this.f70471d0 = (Boolean) obj;
            synchronized (this) {
                this.f70618e0 |= 2;
            }
            notifyPropertyChanged(BR.isDarkArtwork);
            b0();
            return true;
        }
        if (424 != i10) {
            return false;
        }
        this.f70470c0 = (String) obj;
        synchronized (this) {
            this.f70618e0 |= 4;
        }
        notifyPropertyChanged(BR.subtitle);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f70618e0;
            this.f70618e0 = 0L;
        }
        String str = this.f70469b0;
        Boolean bool = this.f70471d0;
        String str2 = this.f70470c0;
        long j11 = 9 & j10;
        long j12 = 10 & j10;
        long j13 = j10 & 12;
        if (j12 != 0) {
            T1.g(this.f70465X, bool);
            T1.i(this.f70466Y, bool);
            T1.k(this.f70467Z, bool, null);
            T1.j(this.f70468a0, bool);
        }
        if (j13 != 0) {
            e.a(this.f70467Z, str2);
        }
        if (j11 != 0) {
            e.a(this.f70468a0, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70618e0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70618e0 = 8L;
        }
        b0();
    }
}
