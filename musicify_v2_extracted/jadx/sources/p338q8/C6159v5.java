package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.v5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6159v5 extends AbstractC6142u5 {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final SparseIntArray f73680b0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f73681a0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73680b0 = sparseIntArray;
        sparseIntArray.put(R.id.action_sheet_outside, 1);
        sparseIntArray.put(R.id.action_sheet_list, 2);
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
            this.f73681a0 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73681a0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73681a0 = 1L;
        }
        b0();
    }
}
