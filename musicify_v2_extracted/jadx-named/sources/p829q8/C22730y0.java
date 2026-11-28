package p829q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.y0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22730y0 extends AbstractC22713x0 {

    /* JADX INFO: renamed from: Z */
    public static final SparseIntArray f75601Z;

    /* JADX INFO: renamed from: Y */
    public long f75602Y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f75601Z = sparseIntArray;
        sparseIntArray.put(R.id.message, 1);
        sparseIntArray.put(R.id.offerslist, 2);
        sparseIntArray.put(R.id.offerspage_signIn, 3);
        sparseIntArray.put(R.id.offerspage_cancel, 4);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        synchronized (this) {
            this.f75602Y = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f75602Y != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75602Y = 1L;
        }
        m11684b0();
    }
}
