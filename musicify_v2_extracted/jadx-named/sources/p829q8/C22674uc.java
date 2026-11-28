package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.uc */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22674uc extends AbstractC22525m {

    /* JADX INFO: renamed from: a0 */
    public static final ViewDataBinding.C8869f f75362a0;

    /* JADX INFO: renamed from: b0 */
    public static final SparseIntArray f75363b0;

    /* JADX INFO: renamed from: Y */
    public final AbstractC22241Vf f75364Y;

    /* JADX INFO: renamed from: Z */
    public long f75365Z;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(5);
        f75362a0 = c8869f;
        c8869f.m11700a(0, new String[]{"view_loader_include"}, new int[]{2}, new int[]{R.layout.view_loader_include});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f75363b0 = sparseIntArray;
        sparseIntArray.put(R.id.main_content, 3);
        sparseIntArray.put(R.id.dialog_view, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22674uc(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 5, f75362a0, f75363b0);
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArrM11671C[0];
        super(interfaceC8877f, view, coordinatorLayout);
        this.f75365Z = -1L;
        this.f74637X.setTag(null);
        AbstractC22241Vf abstractC22241Vf = (AbstractC22241Vf) objArrM11671C[2];
        this.f75364Y = abstractC22241Vf;
        if (abstractC22241Vf != null) {
            abstractC22241Vf.f31024l = this;
        }
        ((LinearLayout) objArrM11671C[1]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        mo11697x();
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
        long j10;
        synchronized (this) {
            j10 = this.f75365Z;
            this.f75365Z = 0L;
        }
        if ((j10 & 1) != 0) {
            C21972G0.m28625p(this.f74637X, 0.0f);
        }
        this.f75364Y.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f75365Z != 0) {
                    return true;
                }
                return this.f75364Y.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75365Z = 1L;
        }
        this.f75364Y.mo11697x();
        m11684b0();
    }
}
