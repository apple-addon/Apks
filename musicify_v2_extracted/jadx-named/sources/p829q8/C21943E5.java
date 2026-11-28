package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;

/* JADX INFO: renamed from: q8.E5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21943E5 extends AbstractC21926D5 {

    /* JADX INFO: renamed from: c0 */
    public static final ViewDataBinding.C8869f f71560c0;

    /* JADX INFO: renamed from: d0 */
    public static final SparseIntArray f71561d0;

    /* JADX INFO: renamed from: a0 */
    public final AbstractC22241Vf f71562a0;

    /* JADX INFO: renamed from: b0 */
    public long f71563b0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(4);
        f71560c0 = c8869f;
        c8869f.m11700a(0, new String[]{"collection_search_layout", "view_loader_include"}, new int[]{1, 2}, new int[]{R.layout.collection_search_layout, R.layout.view_loader_include});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71561d0 = sparseIntArray;
        sparseIntArray.put(R.id.grouping_recycler, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C21943E5(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 4, f71560c0, f71561d0);
        super(interfaceC8877f, view, (ScrollInterceptingEpoxyRecyclerView) objArrM11671C[3], (AbstractC22159R1) objArrM11671C[1], (ConstraintLayout) objArrM11671C[0]);
        this.f71563b0 = -1L;
        AbstractC22241Vf abstractC22241Vf = (AbstractC22241Vf) objArrM11671C[2];
        this.f71562a0 = abstractC22241Vf;
        if (abstractC22241Vf != null) {
            abstractC22241Vf.f31024l = this;
        }
        AbstractC22159R1 abstractC22159R1 = this.f71469Y;
        if (abstractC22159R1 != null) {
            abstractC22159R1.f31024l = this;
        }
        this.f71470Z.setTag(null);
        view.setTag(R.id.dataBinding, this);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f71563b0 |= 1;
        }
        return true;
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
            j10 = this.f71563b0;
            this.f71563b0 = 0L;
        }
        if ((j10 & 2) != 0) {
            this.f71469Y.mo28723q0(this.f31017d.getResources().getString(R.string.search_hint_complete));
        }
        this.f71469Y.m11692m();
        this.f71562a0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f71563b0 != 0) {
                    return true;
                }
                return this.f71469Y.mo11696v() || this.f71562a0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71563b0 = 2L;
        }
        this.f71469Y.mo11697x();
        this.f71562a0.mo11697x();
        m11684b0();
    }
}
