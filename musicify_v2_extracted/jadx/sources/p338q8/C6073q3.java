package p338q8;

import I2.e;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.q3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6073q3 extends AbstractC6056p3 {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f73243Z;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (441 != i10) {
            return false;
        }
        this.f73177Y = (String) obj;
        synchronized (this) {
            this.f73243Z |= 1;
        }
        notifyPropertyChanged(BR.title);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f73243Z;
            this.f73243Z = 0L;
        }
        String str = this.f73177Y;
        if ((j10 & 3) != 0) {
            e.a(this.f73176X, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73243Z != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73243Z = 2L;
        }
        b0();
    }
}
