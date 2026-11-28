package p829q8;

import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.r9 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22620r9 extends AbstractC22603q9 {

    /* JADX INFO: renamed from: Z */
    public long f75089Z;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (278 != i10) {
            return false;
        }
        mo29028o0((CharSequence) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f75089Z;
            this.f75089Z = 0L;
        }
        CharSequence charSequence = this.f74992Y;
        if ((j10 & 3) != 0) {
            C2177e.m3548a(this.f74991X, charSequence);
        }
    }

    @Override // p829q8.AbstractC22603q9
    /* JADX INFO: renamed from: o0 */
    public final void mo29028o0(CharSequence charSequence) {
        this.f74992Y = charSequence;
        synchronized (this) {
            this.f75089Z |= 1;
        }
        notifyPropertyChanged(C13449BR.lyrics);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f75089Z != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75089Z = 2L;
        }
        m11684b0();
    }
}
