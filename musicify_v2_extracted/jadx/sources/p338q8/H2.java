package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class H2 extends G2 {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final SparseIntArray f70069Z;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public long f70070Y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70069Z = sparseIntArray;
        sparseIntArray.put(R.id.artwork, 1);
        sparseIntArray.put(R.id.title, 2);
        sparseIntArray.put(R.id.chevron, 3);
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
            this.f70070Y = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70070Y != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70070Y = 1L;
        }
        b0();
    }
}
