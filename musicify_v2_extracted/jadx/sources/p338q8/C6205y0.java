package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6205y0 extends AbstractC6188x0 {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final SparseIntArray f73893Z;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public long f73894Y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73893Z = sparseIntArray;
        sparseIntArray.put(R.id.message, 1);
        sparseIntArray.put(R.id.offerslist, 2);
        sparseIntArray.put(R.id.offerspage_signIn, 3);
        sparseIntArray.put(R.id.offerspage_cancel, 4);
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
            this.f73894Y = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73894Y != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73894Y = 1L;
        }
        b0();
    }
}
