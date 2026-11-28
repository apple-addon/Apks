package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.c8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5841c8 extends AbstractC5824b8 {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final SparseIntArray f72002a0;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f72003Z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72002a0 = sparseIntArray;
        sparseIntArray.put(R.id.list_left_icon, 1);
        sparseIntArray.put(R.id.list_title, 2);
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
            this.f72003Z = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72003Z != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72003Z = 1L;
        }
        b0();
    }
}
