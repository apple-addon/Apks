package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Fc extends AbstractC5816b0 {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final SparseIntArray f69942a0;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f69943Z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f69942a0 = sparseIntArray;
        sparseIntArray.put(R.id.error_layout, 2);
        sparseIntArray.put(R.id.library_progress_bar, 3);
        sparseIntArray.put(R.id.library_refresh_layout, 4);
        sparseIntArray.put(R.id.library_details_list, 5);
        sparseIntArray.put(R.id.fastscroller, 6);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        synchronized (this) {
            this.f69943Z = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f69943Z != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f69943Z = 1L;
        }
        b0();
    }
}
