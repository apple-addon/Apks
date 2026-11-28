package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6018n extends AbstractC6001m {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final SparseIntArray f73003Z;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public long f73004Y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73003Z = sparseIntArray;
        sparseIntArray.put(R.id.content_root_view, 2);
        sparseIntArray.put(R.id.recycler_view, 3);
        sparseIntArray.put(R.id.main_content, 4);
        sparseIntArray.put(R.id.activity_loader, 5);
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
            this.f73004Y = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73004Y != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73004Y = 1L;
        }
        b0();
    }
}
