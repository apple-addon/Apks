package p829q8;

import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.m0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22526m0 extends AbstractC22509l0 {

    /* JADX INFO: renamed from: b0 */
    public static final ViewDataBinding.C8869f f74638b0;

    /* JADX INFO: renamed from: c0 */
    public static final SparseIntArray f74639c0;

    /* JADX INFO: renamed from: a0 */
    public long f74640a0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(4);
        f74638b0 = c8869f;
        c8869f.m11700a(0, new String[]{"view_loader_include", "welcome_offer"}, new int[]{1, 2}, new int[]{R.layout.view_loader_include, R.layout.welcome_offer});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74639c0 = sparseIntArray;
        sparseIntArray.put(R.id.dialog_view, 3);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f74640a0 |= 1;
            }
            return true;
        }
        if (i10 != 1) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f74640a0 |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (315 != i10) {
            return false;
        }
        ((Boolean) obj).getClass();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        synchronized (this) {
            this.f74640a0 = 0L;
        }
        this.f74534Y.m11692m();
        this.f74535Z.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f74640a0 != 0) {
                    return true;
                }
                return this.f74534Y.mo11696v() || this.f74535Z.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74640a0 = 8L;
        }
        this.f74534Y.mo11697x();
        this.f74535Z.mo11697x();
        m11684b0();
    }
}
