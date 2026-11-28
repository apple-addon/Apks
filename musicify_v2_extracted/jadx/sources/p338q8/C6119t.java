package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6119t extends AbstractC6102s {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final SparseIntArray f73495Z;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public long f73496Y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73495Z = sparseIntArray;
        sparseIntArray.put(R.id.main_container, 1);
        sparseIntArray.put(R.id.editTextName, 2);
        sparseIntArray.put(R.id.divider, 3);
        sparseIntArray.put(R.id.add_child_id_layout, 4);
        sparseIntArray.put(android.R.id.list, 5);
        sparseIntArray.put(R.id.add_member_loader, 6);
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
            this.f73496Y = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73496Y != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73496Y = 1L;
        }
        b0();
    }
}
