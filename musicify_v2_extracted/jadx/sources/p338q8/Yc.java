package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Yc extends AbstractC6102s {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final SparseIntArray f71651Z;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public long f71652Y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71651Z = sparseIntArray;
        sparseIntArray.put(R.id.action_sheet_outside, 1);
        sparseIntArray.put(R.id.action_sheet_coordinator, 2);
        sparseIntArray.put(R.id.action_sheet_list, 3);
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
            this.f71652Y = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71652Y != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71652Y = 1L;
        }
        b0();
    }
}
