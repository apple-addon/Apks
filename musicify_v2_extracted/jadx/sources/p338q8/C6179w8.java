package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.w8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6179w8 extends AbstractC5935i0 {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final SparseIntArray f73774b0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f73775a0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73774b0 = sparseIntArray;
        sparseIntArray.put(R.id.library_refresh_layout, 1);
        sparseIntArray.put(R.id.library_main_recyclerview, 2);
        sparseIntArray.put(R.id.fragment_container, 3);
        sparseIntArray.put(R.id.progress_loader, 4);
        sparseIntArray.put(R.id.library_loader, 5);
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
            this.f73775a0 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73775a0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73775a0 = 1L;
        }
        b0();
    }
}
