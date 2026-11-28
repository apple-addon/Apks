package p829q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.K1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22041K1 extends AbstractC22713x0 {

    /* JADX INFO: renamed from: Z */
    public static final SparseIntArray f72024Z;

    /* JADX INFO: renamed from: Y */
    public long f72025Y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72024Z = sparseIntArray;
        sparseIntArray.put(R.id.switch_approve_collab_text, 1);
        sparseIntArray.put(R.id.switch_approve_collab, 2);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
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
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        synchronized (this) {
            this.f72025Y = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72025Y != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72025Y = 8L;
        }
        m11684b0();
    }
}
