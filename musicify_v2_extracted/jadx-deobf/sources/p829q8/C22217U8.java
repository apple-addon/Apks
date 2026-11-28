package p829q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.U8 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22217U8 extends AbstractC22580p3 {

    /* JADX INFO: renamed from: a0 */
    public static final SparseIntArray f72957a0;

    /* JADX INFO: renamed from: Z */
    public long f72958Z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72957a0 = sparseIntArray;
        sparseIntArray.put(R.id.subtitle, 2);
    }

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
        this.f74885Y = (String) obj;
        synchronized (this) {
            this.f72958Z |= 1;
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
            j10 = this.f72958Z;
            this.f72958Z = 0L;
        }
        String str = this.f74885Y;
        if ((j10 & 3) != 0) {
            C2177e.m3548a(this.f74884X, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72958Z != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72958Z = 2L;
        }
        m11684b0();
    }
}
