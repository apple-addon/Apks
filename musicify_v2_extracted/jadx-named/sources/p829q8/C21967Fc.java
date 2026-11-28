package p829q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.Fc */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21967Fc extends AbstractC22329b0 {

    /* JADX INFO: renamed from: a0 */
    public static final SparseIntArray f71650a0;

    /* JADX INFO: renamed from: Z */
    public long f71651Z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71650a0 = sparseIntArray;
        sparseIntArray.put(R.id.error_layout, 2);
        sparseIntArray.put(R.id.library_progress_bar, 3);
        sparseIntArray.put(R.id.library_refresh_layout, 4);
        sparseIntArray.put(R.id.library_details_list, 5);
        sparseIntArray.put(R.id.fastscroller, 6);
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
            this.f71651Z = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71651Z != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71651Z = 1L;
        }
        m11684b0();
    }
}
