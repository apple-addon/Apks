package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.n5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22548n5 extends AbstractC22531m5 {

    /* JADX INFO: renamed from: c0 */
    public static final ViewDataBinding.C8869f f74747c0;

    /* JADX INFO: renamed from: d0 */
    public static final SparseIntArray f74748d0;

    /* JADX INFO: renamed from: a0 */
    public final AbstractC22241Vf f74749a0;

    /* JADX INFO: renamed from: b0 */
    public long f74750b0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(3);
        f74747c0 = c8869f;
        c8869f.m11700a(0, new String[]{"view_loader_include"}, new int[]{1}, new int[]{R.layout.view_loader_include});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74748d0 = sparseIntArray;
        sparseIntArray.put(R.id.search_results_recyclerview, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22548n5(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 3, f74747c0, f74748d0);
        super(interfaceC8877f, view, (View) objArrM11671C[0], (RecyclerView) objArrM11671C[2]);
        this.f74750b0 = -1L;
        this.f74652X.setTag(null);
        AbstractC22241Vf abstractC22241Vf = (AbstractC22241Vf) objArrM11671C[1];
        this.f74749a0 = abstractC22241Vf;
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
        this.f74654Z = (Float) obj;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        synchronized (this) {
            this.f74750b0 = 0L;
        }
        this.f74749a0.m11692m();
    }

    @Override // p829q8.AbstractC22531m5
    /* JADX INFO: renamed from: o0 */
    public final void mo28981o0(Float f10) {
        this.f74654Z = f10;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f74750b0 != 0) {
                    return true;
                }
                return this.f74749a0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74750b0 = 2L;
        }
        this.f74749a0.mo11697x();
        m11684b0();
    }
}
