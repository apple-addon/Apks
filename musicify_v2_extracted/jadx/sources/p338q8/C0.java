package p338q8;

import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C0 extends AbstractC5816b0 {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f69684Z;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (190 != i10) {
            return false;
        }
        this.f71883Y = (String) obj;
        synchronized (this) {
            this.f69684Z |= 1;
        }
        notifyPropertyChanged(BR.imageUrl);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f69684Z;
            this.f69684Z = 0L;
        }
        String str = (String) this.f71883Y;
        if ((j10 & 3) != 0) {
            G0.m((InterfaceC6171w0) this.f30570k, (CustomImageView) this.f71882X, str, null, null, null, null, null, null, 0.0f, null);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f69684Z != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f69684Z = 2L;
        }
        b0();
    }
}
