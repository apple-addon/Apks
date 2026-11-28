package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class P6 extends AbstractC5816b0 {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final SparseIntArray f70814a0;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f70815Z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70814a0 = sparseIntArray;
        sparseIntArray.put(R.id.divider, 1);
        sparseIntArray.put(R.id.header_main_title_textview, 2);
        sparseIntArray.put(R.id.header_see_all_textview, 3);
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
            this.f70815Z = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70815Z != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70815Z = 1L;
        }
        b0();
    }
}
