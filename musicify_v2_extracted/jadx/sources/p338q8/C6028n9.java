package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.n9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6028n9 extends AbstractC6011m9 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final SparseIntArray f73056c0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f73057b0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73056c0 = sparseIntArray;
        sparseIntArray.put(R.id.dot1, 1);
        sparseIntArray.put(R.id.dot2, 2);
        sparseIntArray.put(R.id.dot3, 3);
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
            this.f73057b0 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73057b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73057b0 = 1L;
        }
        b0();
    }
}
