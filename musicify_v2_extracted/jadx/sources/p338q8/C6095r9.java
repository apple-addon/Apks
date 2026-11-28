package p338q8;

import I2.e;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.r9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6095r9 extends AbstractC6079q9 {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f73381Z;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (278 != i10) {
            return false;
        }
        o0((CharSequence) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f73381Z;
            this.f73381Z = 0L;
        }
        CharSequence charSequence = this.f73284Y;
        if ((j10 & 3) != 0) {
            e.a(this.f73283X, charSequence);
        }
    }

    @Override // p338q8.AbstractC6079q9
    public final void o0(CharSequence charSequence) {
        this.f73284Y = charSequence;
        synchronized (this) {
            this.f73381Z |= 1;
        }
        notifyPropertyChanged(BR.lyrics);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73381Z != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73381Z = 2L;
        }
        b0();
    }
}
