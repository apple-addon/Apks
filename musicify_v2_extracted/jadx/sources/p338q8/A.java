package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class A extends AbstractC6136u {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final SparseIntArray f69518Y;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public long f69519X;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f69518Y = sparseIntArray;
        sparseIntArray.put(R.id.buttons_bottom_bar, 1);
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
            this.f69519X = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f69519X != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f69519X = 1L;
        }
        b0();
    }
}
