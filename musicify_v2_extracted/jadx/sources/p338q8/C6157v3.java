package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.v3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6157v3 extends AbstractC6140u3 {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final SparseIntArray f73676d0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f73677c0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73676d0 = sparseIntArray;
        sparseIntArray.put(R.id.searchview, 1);
        sparseIntArray.put(R.id.tab_layout, 2);
        sparseIntArray.put(R.id.viewpager, 3);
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
            this.f73677c0 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73677c0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73677c0 = 1L;
        }
        b0();
    }
}
