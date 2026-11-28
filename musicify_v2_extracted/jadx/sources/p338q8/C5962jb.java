package p338q8;

import I2.e;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.jb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5962jb extends AbstractC6109s6 {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f72727f0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (447 == i10) {
            this.f73429b0 = (String) obj;
            synchronized (this) {
                this.f72727f0 |= 1;
            }
            notifyPropertyChanged(BR.topTitle);
            b0();
            return true;
        }
        if (444 == i10) {
            this.f73430c0 = (String) obj;
            synchronized (this) {
                this.f72727f0 |= 2;
            }
            notifyPropertyChanged(BR.topBody);
            b0();
            return true;
        }
        if (53 == i10) {
            this.f73431d0 = (String) obj;
            synchronized (this) {
                this.f72727f0 |= 4;
            }
            notifyPropertyChanged(53);
            b0();
            return true;
        }
        if (48 != i10) {
            return false;
        }
        this.f73432e0 = (String) obj;
        synchronized (this) {
            this.f72727f0 |= 8;
        }
        notifyPropertyChanged(48);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f72727f0;
            this.f72727f0 = 0L;
        }
        String str = (String) this.f73429b0;
        String str2 = (String) this.f73430c0;
        String str3 = (String) this.f73431d0;
        String str4 = (String) this.f73432e0;
        long j11 = 17 & j10;
        long j12 = 18 & j10;
        long j13 = 20 & j10;
        if ((j10 & 24) != 0) {
            e.a(this.f73425X, str4);
        }
        if (j13 != 0) {
            e.a((CustomTextView) this.f73426Y, str3);
        }
        if (j12 != 0) {
            e.a((CustomTextView) this.f73427Z, str2);
        }
        if (j11 != 0) {
            e.a((CustomTextView) this.f73428a0, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72727f0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72727f0 = 16L;
        }
        b0();
    }
}
