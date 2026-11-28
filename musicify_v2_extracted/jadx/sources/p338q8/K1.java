package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class K1 extends AbstractC6188x0 {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final SparseIntArray f70316Z;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public long f70317Y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70316Z = sparseIntArray;
        sparseIntArray.put(R.id.switch_approve_collab_text, 1);
        sparseIntArray.put(R.id.switch_approve_collab, 2);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (255 == i10) {
            return true;
        }
        if (441 == i10) {
            return true;
        }
        if (459 != i10) {
            return false;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        synchronized (this) {
            this.f70317Y = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70317Y != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70317Y = 8L;
        }
        b0();
    }
}
