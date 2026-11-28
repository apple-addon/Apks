package p829q8;

import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.x2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22715x2 extends AbstractC22698w2 {

    /* JADX INFO: renamed from: a0 */
    public long f75529a0;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (441 == i10) {
            this.f75441Y = (String) obj;
            synchronized (this) {
                this.f75529a0 |= 1;
            }
            notifyPropertyChanged(C13449BR.title);
            m11684b0();
            return true;
        }
        if (406 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (211 != i10) {
            return false;
        }
        this.f75442Z = (Boolean) obj;
        synchronized (this) {
            this.f75529a0 |= 4;
        }
        notifyPropertyChanged(C13449BR.isDarkArtwork);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f75529a0;
            this.f75529a0 = 0L;
        }
        String str = this.f75441Y;
        Boolean bool = this.f75442Z;
        long j11 = 9 & j10;
        long j12 = j10 & 12;
        if (j11 != 0) {
            C2177e.m3548a(this.f75440X, str);
        }
        if (j12 != 0) {
            C22193T1.m28773k(this.f75440X, bool, null);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f75529a0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75529a0 = 8L;
        }
        m11684b0();
    }
}
