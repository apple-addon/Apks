package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class K4 extends J4 {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final SparseIntArray f70335a0;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f70336Z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70335a0 = sparseIntArray;
        sparseIntArray.put(R.id.library_upsell_recycler, 1);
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
            this.f70336Z = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70336Z != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70336Z = 1L;
        }
        b0();
    }
}
