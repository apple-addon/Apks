package p829q8;

import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: q8.C0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21904C0 extends AbstractC22329b0 {

    /* JADX INFO: renamed from: Z */
    public long f71392Z;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (190 != i10) {
            return false;
        }
        this.f73591Y = (String) obj;
        synchronized (this) {
            this.f71392Z |= 1;
        }
        notifyPropertyChanged(C13449BR.imageUrl);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f71392Z;
            this.f71392Z = 0L;
        }
        String str = (String) this.f73591Y;
        if ((j10 & 3) != 0) {
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, (CustomImageView) this.f73590X, str, null, null, null, null, null, null, 0.0f, null);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71392Z != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71392Z = 2L;
        }
        m11684b0();
    }
}
