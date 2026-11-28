package p829q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.n9 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22552n9 extends AbstractC22535m9 {

    /* JADX INFO: renamed from: c0 */
    public static final SparseIntArray f74764c0;

    /* JADX INFO: renamed from: b0 */
    public long f74765b0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74764c0 = sparseIntArray;
        sparseIntArray.put(R.id.dot1, 1);
        sparseIntArray.put(R.id.dot2, 2);
        sparseIntArray.put(R.id.dot3, 3);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        synchronized (this) {
            this.f74765b0 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74765b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74765b0 = 1L;
        }
        m11684b0();
    }
}
