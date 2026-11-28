package p829q8;

import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.Y3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22280Y3 extends AbstractC22263X3 {

    /* JADX INFO: renamed from: b0 */
    public long f73320b0;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (441 == i10) {
            this.f73204Z = (String) obj;
            synchronized (this) {
                this.f73320b0 |= 1;
            }
            notifyPropertyChanged(C13449BR.title);
            m11684b0();
            return true;
        }
        if (406 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (108 != i10) {
            return false;
        }
        this.f73205a0 = (String) obj;
        synchronized (this) {
            this.f73320b0 |= 4;
        }
        notifyPropertyChanged(108);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f73320b0;
            this.f73320b0 = 0L;
        }
        String str = this.f73204Z;
        String str2 = this.f73205a0;
        long j11 = 9 & j10;
        if ((j10 & 12) != 0) {
            C2177e.m3548a(this.f73202X, str2);
        }
        if (j11 != 0) {
            C2177e.m3548a(this.f73203Y, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73320b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73320b0 = 8L;
        }
        m11684b0();
    }
}
