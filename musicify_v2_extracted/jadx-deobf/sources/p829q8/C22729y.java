package p829q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22729y extends AbstractC22661u {

    /* JADX INFO: renamed from: Y */
    public static final SparseIntArray f75599Y;

    /* JADX INFO: renamed from: X */
    public long f75600X;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f75599Y = sparseIntArray;
        sparseIntArray.put(R.id.child_account_password, 1);
        sparseIntArray.put(R.id.child_account_confirm_password, 2);
        sparseIntArray.put(R.id.buttons_bottom_bar, 3);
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
            this.f75600X = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f75600X != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75600X = 1L;
        }
        m11684b0();
    }
}
