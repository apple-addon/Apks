package p829q8;

import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.jb */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22484jb extends AbstractC22634s6 {

    /* JADX INFO: renamed from: f0 */
    public long f74435f0;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (447 == i10) {
            this.f75137b0 = (String) obj;
            synchronized (this) {
                this.f74435f0 |= 1;
            }
            notifyPropertyChanged(C13449BR.topTitle);
            m11684b0();
            return true;
        }
        if (444 == i10) {
            this.f75138c0 = (String) obj;
            synchronized (this) {
                this.f74435f0 |= 2;
            }
            notifyPropertyChanged(C13449BR.topBody);
            m11684b0();
            return true;
        }
        if (53 == i10) {
            this.f75139d0 = (String) obj;
            synchronized (this) {
                this.f74435f0 |= 4;
            }
            notifyPropertyChanged(53);
            m11684b0();
            return true;
        }
        if (48 != i10) {
            return false;
        }
        this.f75140e0 = (String) obj;
        synchronized (this) {
            this.f74435f0 |= 8;
        }
        notifyPropertyChanged(48);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f74435f0;
            this.f74435f0 = 0L;
        }
        String str = (String) this.f75137b0;
        String str2 = (String) this.f75138c0;
        String str3 = (String) this.f75139d0;
        String str4 = (String) this.f75140e0;
        long j11 = 17 & j10;
        long j12 = 18 & j10;
        long j13 = 20 & j10;
        if ((j10 & 24) != 0) {
            C2177e.m3548a(this.f75133X, str4);
        }
        if (j13 != 0) {
            C2177e.m3548a((CustomTextView) this.f75134Y, str3);
        }
        if (j12 != 0) {
            C2177e.m3548a((CustomTextView) this.f75135Z, str2);
        }
        if (j11 != 0) {
            C2177e.m3548a((CustomTextView) this.f75136a0, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74435f0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74435f0 = 16L;
        }
        m11684b0();
    }
}
