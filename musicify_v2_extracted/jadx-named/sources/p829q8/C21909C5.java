package p829q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.C5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21909C5 extends AbstractC21892B5 {

    /* JADX INFO: renamed from: a0 */
    public static final SparseIntArray f71412a0;

    /* JADX INFO: renamed from: Z */
    public long f71413Z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71412a0 = sparseIntArray;
        sparseIntArray.put(R.id.blur_target, 1);
        sparseIntArray.put(R.id.main_content, 2);
        sparseIntArray.put(R.id.floating_app_bar_container, 3);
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
            this.f71413Z = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71413Z != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71413Z = 1L;
        }
        m11684b0();
    }
}
