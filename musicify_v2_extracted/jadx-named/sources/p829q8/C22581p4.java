package p829q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.p4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22581p4 extends AbstractC22259X {

    /* JADX INFO: renamed from: Z */
    public static final SparseIntArray f74886Z;

    /* JADX INFO: renamed from: Y */
    public long f74887Y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74886Z = sparseIntArray;
        sparseIntArray.put(R.id.floating_app_bar_container, 1);
        sparseIntArray.put(R.id.pager_sliding_tabs, 2);
        sparseIntArray.put(R.id.pager, 3);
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
            this.f74887Y = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74887Y != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74887Y = 1L;
        }
        m11684b0();
    }
}
