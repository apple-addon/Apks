package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.p555ui.platform.ComposeView;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.apple.android.music.R;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;
import eightbitlab.com.blurview.BlurTarget;

/* JADX INFO: renamed from: q8.M4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22078M4 extends AbstractC22061L4 {

    /* JADX INFO: renamed from: e0 */
    public static final ViewDataBinding.C8869f f72219e0;

    /* JADX INFO: renamed from: f0 */
    public static final SparseIntArray f72220f0;

    /* JADX INFO: renamed from: c0 */
    public final AbstractC22241Vf f72221c0;

    /* JADX INFO: renamed from: d0 */
    public long f72222d0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(6);
        f72219e0 = c8869f;
        c8869f.m11700a(0, new String[]{"view_loader_include"}, new int[]{1}, new int[]{R.layout.view_loader_include});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72220f0 = sparseIntArray;
        sparseIntArray.put(R.id.blur_target, 2);
        sparseIntArray.put(R.id.listen_now_refresh_layout, 3);
        sparseIntArray.put(R.id.listen_now_recycler, 4);
        sparseIntArray.put(R.id.floating_app_bar_container, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22078M4(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 6, f72219e0, f72220f0);
        super(interfaceC8877f, view, (BlurTarget) objArrM11671C[2], (ComposeView) objArrM11671C[5], (FrameLayout) objArrM11671C[0], (ScrollInterceptingEpoxyRecyclerView) objArrM11671C[4], (SwipeRefreshLayout) objArrM11671C[3]);
        this.f72222d0 = -1L;
        this.f72125Z.setTag(null);
        AbstractC22241Vf abstractC22241Vf = (AbstractC22241Vf) objArrM11671C[1];
        this.f72221c0 = abstractC22241Vf;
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
            this.f72222d0 = 0L;
        }
        this.f72221c0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f72222d0 != 0) {
                    return true;
                }
                return this.f72221c0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72222d0 = 1L;
        }
        this.f72221c0.mo11697x();
        m11684b0();
    }
}
