package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.q5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22599q5 extends AbstractC22582p5 {

    /* JADX INFO: renamed from: d0 */
    public static final ViewDataBinding.C8869f f74966d0;

    /* JADX INFO: renamed from: e0 */
    public static final SparseIntArray f74967e0;

    /* JADX INFO: renamed from: b0 */
    public final AbstractC22241Vf f74968b0;

    /* JADX INFO: renamed from: c0 */
    public long f74969c0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(5);
        f74966d0 = c8869f;
        c8869f.m11700a(0, new String[]{"view_loader_include"}, new int[]{1}, new int[]{R.layout.view_loader_include});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74967e0 = sparseIntArray;
        sparseIntArray.put(R.id.search_results_recyclerview, 2);
        sparseIntArray.put(R.id.fragment_container, 3);
        sparseIntArray.put(R.id.progress_loader, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22599q5(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 5, f74966d0, f74967e0);
        RelativeLayout relativeLayout = (RelativeLayout) objArrM11671C[0];
        super(interfaceC8877f, view, null, relativeLayout, (RecyclerView) objArrM11671C[2]);
        this.f74969c0 = -1L;
        this.f74889Y.setTag(null);
        AbstractC22241Vf abstractC22241Vf = (AbstractC22241Vf) objArrM11671C[1];
        this.f74968b0 = abstractC22241Vf;
        if (abstractC22241Vf != null) {
            abstractC22241Vf.f31024l = this;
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
        if (181 != i10) {
            return false;
        }
        this.f74891a0 = (Float) obj;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        synchronized (this) {
            this.f74969c0 = 0L;
        }
        this.f74968b0.m11692m();
    }

    @Override // p829q8.AbstractC22582p5
    /* JADX INFO: renamed from: o0 */
    public final void mo29018o0(Float f10) {
        this.f74891a0 = f10;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f74969c0 != 0) {
                    return true;
                }
                return this.f74968b0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74969c0 = 2L;
        }
        this.f74968b0.mo11697x();
        m11684b0();
    }
}
