package p829q8;

import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.E3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21941E3 extends AbstractC21924D3 {

    /* JADX INFO: renamed from: Z */
    public long f71557Z;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (454 != i10) {
            return false;
        }
        mo28585o0((String) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f71557Z;
            this.f71557Z = 0L;
        }
        String str = this.f71465Y;
        if ((j10 & 3) != 0) {
            C2177e.m3548a(this.f71464X, str);
        }
    }

    @Override // p829q8.AbstractC21924D3
    /* JADX INFO: renamed from: o0 */
    public final void mo28585o0(String str) {
        this.f71465Y = str;
        synchronized (this) {
            this.f71557Z |= 1;
        }
        notifyPropertyChanged(C13449BR.upcomingTime);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71557Z != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71557Z = 2L;
        }
        m11684b0();
    }
}
