package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.v2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6156v2 extends AbstractC6136u {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final SparseIntArray f73674Y;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public long f73675X;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73674Y = sparseIntArray;
        sparseIntArray.put(R.id.fuse_progress_indicator, 1);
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
            this.f73675X = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73675X != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73675X = 1L;
        }
        b0();
    }
}
