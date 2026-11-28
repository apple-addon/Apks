package p829q8;

import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.H8 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21997H8 extends AbstractC21980G8 {

    /* JADX INFO: renamed from: a0 */
    public long f71805a0;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (441 != i10) {
            return false;
        }
        this.f71721Z = (String) obj;
        synchronized (this) {
            this.f71805a0 |= 1;
        }
        notifyPropertyChanged(C13449BR.title);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f71805a0;
            this.f71805a0 = 0L;
        }
        String str = this.f71721Z;
        if ((j10 & 3) != 0) {
            C2177e.m3548a(this.f71720Y, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71805a0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71805a0 = 2L;
        }
        m11684b0();
    }
}
