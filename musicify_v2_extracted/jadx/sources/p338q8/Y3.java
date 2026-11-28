package p338q8;

import I2.e;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Y3 extends X3 {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f71612b0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (441 == i10) {
            this.f71496Z = (String) obj;
            synchronized (this) {
                this.f71612b0 |= 1;
            }
            notifyPropertyChanged(BR.title);
            b0();
            return true;
        }
        if (406 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (108 != i10) {
            return false;
        }
        this.f71497a0 = (String) obj;
        synchronized (this) {
            this.f71612b0 |= 4;
        }
        notifyPropertyChanged(108);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f71612b0;
            this.f71612b0 = 0L;
        }
        String str = this.f71496Z;
        String str2 = this.f71497a0;
        long j11 = 9 & j10;
        if ((j10 & 12) != 0) {
            e.a(this.f71494X, str2);
        }
        if (j11 != 0) {
            e.a(this.f71495Y, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71612b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71612b0 = 8L;
        }
        b0();
    }
}
