package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class U4 extends T4 {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final SparseIntArray f71230Z;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public long f71231Y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71230Z = sparseIntArray;
        sparseIntArray.put(R.id.nested_nav_host_fragment, 1);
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
            this.f71231Y = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71231Y != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71231Y = 1L;
        }
        b0();
    }
}
