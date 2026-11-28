package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.apple.android.music.R;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;
import com.apple.android.music.common.views.Loader;

/* JADX INFO: renamed from: q8.G4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21976G4 extends AbstractC21959F4 {

    /* JADX INFO: renamed from: d0 */
    public static final ViewDataBinding.C8869f f71700d0;

    /* JADX INFO: renamed from: e0 */
    public static final SparseIntArray f71701e0;

    /* JADX INFO: renamed from: b0 */
    public final AbstractC22241Vf f71702b0;

    /* JADX INFO: renamed from: c0 */
    public long f71703c0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(5);
        f71700d0 = c8869f;
        c8869f.m11700a(0, new String[]{"view_loader_include"}, new int[]{1}, new int[]{R.layout.view_loader_include});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71701e0 = sparseIntArray;
        sparseIntArray.put(R.id.library_refresh_layout, 2);
        sparseIntArray.put(R.id.library_recycler, 3);
        sparseIntArray.put(R.id.init_import_progress_loader, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C21976G4(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 5, f71700d0, f71701e0);
        super(interfaceC8877f, view, (Loader) objArrM11671C[4], (FrameLayout) objArrM11671C[0], (ScrollInterceptingEpoxyRecyclerView) objArrM11671C[3], (SwipeRefreshLayout) objArrM11671C[2]);
        this.f71703c0 = -1L;
        this.f71621Y.setTag(null);
        AbstractC22241Vf abstractC22241Vf = (AbstractC22241Vf) objArrM11671C[1];
        this.f71702b0 = abstractC22241Vf;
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
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        synchronized (this) {
            this.f71703c0 = 0L;
        }
        this.f71702b0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f71703c0 != 0) {
                    return true;
                }
                return this.f71702b0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71703c0 = 1L;
        }
        this.f71702b0.mo11697x();
        m11684b0();
    }
}
