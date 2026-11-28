package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.k2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22493k2 extends AbstractC22525m {

    /* JADX INFO: renamed from: b0 */
    public static final ViewDataBinding.C8869f f74475b0;

    /* JADX INFO: renamed from: c0 */
    public static final SparseIntArray f74476c0;

    /* JADX INFO: renamed from: Y */
    public final AbstractC22241Vf f74477Y;

    /* JADX INFO: renamed from: Z */
    public final AbstractC22040K0 f74478Z;

    /* JADX INFO: renamed from: a0 */
    public long f74479a0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(6);
        f74475b0 = c8869f;
        c8869f.m11700a(0, new String[]{"view_loader_include"}, new int[]{3}, new int[]{R.layout.view_loader_include});
        c8869f.m11700a(1, new String[]{"bottom_navigation"}, new int[]{2}, new int[]{R.layout.bottom_navigation});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74476c0 = sparseIntArray;
        sparseIntArray.put(R.id.content_layout, 4);
        sparseIntArray.put(R.id.list_view, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22493k2(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 6, f74475b0, f74476c0);
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArrM11671C[1];
        super(interfaceC8877f, view, coordinatorLayout);
        this.f74479a0 = -1L;
        this.f74637X.setTag(null);
        ((FrameLayout) objArrM11671C[0]).setTag(null);
        AbstractC22241Vf abstractC22241Vf = (AbstractC22241Vf) objArrM11671C[3];
        this.f74477Y = abstractC22241Vf;
        if (abstractC22241Vf != null) {
            abstractC22241Vf.f31024l = this;
        }
        AbstractC22040K0 abstractC22040K0 = (AbstractC22040K0) objArrM11671C[2];
        this.f74478Z = abstractC22040K0;
        if (abstractC22040K0 != null) {
            abstractC22040K0.f31024l = this;
        }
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
        synchronized (this) {
            this.f74479a0 = 0L;
        }
        this.f74478Z.m11692m();
        this.f74477Y.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f74479a0 != 0) {
                    return true;
                }
                return this.f74478Z.mo11696v() || this.f74477Y.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74479a0 = 1L;
        }
        this.f74478Z.mo11697x();
        this.f74477Y.mo11697x();
        m11684b0();
    }
}
