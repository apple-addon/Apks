package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class W3 extends AbstractC6001m {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final SparseIntArray f71417Z;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public long f71418Y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71417Z = sparseIntArray;
        sparseIntArray.put(R.id.content_root_view, 1);
        sparseIntArray.put(R.id.recycler_view, 2);
        sparseIntArray.put(R.id.main_content, 3);
        sparseIntArray.put(R.id.activity_loader, 4);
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
            this.f71418Y = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71418Y != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71418Y = 1L;
        }
        b0();
    }
}
