package p829q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.w8 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22704w8 extends AbstractC22455i0 {

    /* JADX INFO: renamed from: b0 */
    public static final SparseIntArray f75482b0;

    /* JADX INFO: renamed from: a0 */
    public long f75483a0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f75482b0 = sparseIntArray;
        sparseIntArray.put(R.id.library_refresh_layout, 1);
        sparseIntArray.put(R.id.library_main_recyclerview, 2);
        sparseIntArray.put(R.id.fragment_container, 3);
        sparseIntArray.put(R.id.progress_loader, 4);
        sparseIntArray.put(R.id.library_loader, 5);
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
            this.f75483a0 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f75483a0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75483a0 = 1L;
        }
        m11684b0();
    }
}
