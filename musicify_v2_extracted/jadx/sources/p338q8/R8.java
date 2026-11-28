package p338q8;

import I2.e;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class R8 extends P8 {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f71005e0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (190 == i10) {
            this.f70826d0 = (String) obj;
            synchronized (this) {
                this.f71005e0 |= 1;
            }
            notifyPropertyChanged(BR.imageUrl);
            b0();
            return true;
        }
        if (441 == i10) {
            this.f70824b0 = (String) obj;
            synchronized (this) {
                this.f71005e0 |= 2;
            }
            notifyPropertyChanged(BR.title);
            b0();
            return true;
        }
        if (352 != i10) {
            return false;
        }
        this.f70825c0 = (String) obj;
        synchronized (this) {
            this.f71005e0 |= 4;
        }
        notifyPropertyChanged(BR.reaction);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        String str;
        synchronized (this) {
            j10 = this.f71005e0;
            this.f71005e0 = 0L;
        }
        String str2 = this.f70826d0;
        String str3 = this.f70824b0;
        String str4 = this.f70825c0;
        long j11 = j10 & 9;
        int i10 = 0;
        if (j11 != 0) {
            boolean z10 = str2 != null;
            if (j11 != 0) {
                j10 |= z10 ? 32L : 16L;
            }
            if (!z10) {
                i10 = 8;
            }
        }
        long j12 = 12 & j10;
        if ((10 & j10) != 0) {
            this.f70820X.setUserName(str3);
            e.a(this.f70823a0, str3);
        }
        if ((j10 & 9) != 0) {
            this.f70821Y.setVisibility(i10);
            str = str4;
            G0.m((InterfaceC6171w0) this.f30570k, this.f70821Y, str2, null, null, null, null, null, null, 0.0f, null);
        } else {
            str = str4;
        }
        if (j12 != 0) {
            e.a(this.f70822Z, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71005e0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71005e0 = 8L;
        }
        b0();
    }
}
