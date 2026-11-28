package p829q8;

import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.N1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22092N1 extends AbstractC22075M1 {

    /* JADX INFO: renamed from: e0 */
    public long f72326e0;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (441 == i10) {
            this.f72177b0 = (String) obj;
            synchronized (this) {
                this.f72326e0 |= 1;
            }
            notifyPropertyChanged(C13449BR.title);
            m11684b0();
            return true;
        }
        if (211 == i10) {
            this.f72179d0 = (Boolean) obj;
            synchronized (this) {
                this.f72326e0 |= 2;
            }
            notifyPropertyChanged(C13449BR.isDarkArtwork);
            m11684b0();
            return true;
        }
        if (424 != i10) {
            return false;
        }
        this.f72178c0 = (String) obj;
        synchronized (this) {
            this.f72326e0 |= 4;
        }
        notifyPropertyChanged(C13449BR.subtitle);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f72326e0;
            this.f72326e0 = 0L;
        }
        String str = this.f72177b0;
        Boolean bool = this.f72179d0;
        String str2 = this.f72178c0;
        long j11 = 9 & j10;
        long j12 = 10 & j10;
        long j13 = j10 & 12;
        if (j12 != 0) {
            C22193T1.m28769g(this.f72173X, bool);
            C22193T1.m28771i(this.f72174Y, bool);
            C22193T1.m28773k(this.f72175Z, bool, null);
            C22193T1.m28772j(this.f72176a0, bool);
        }
        if (j13 != 0) {
            C2177e.m3548a(this.f72175Z, str2);
        }
        if (j11 != 0) {
            C2177e.m3548a(this.f72176a0, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72326e0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72326e0 = 8L;
        }
        m11684b0();
    }
}
