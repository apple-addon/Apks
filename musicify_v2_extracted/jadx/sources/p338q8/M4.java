package p338q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.apple.android.music.R;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;
import eightbitlab.com.blurview.BlurTarget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class M4 extends L4 {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final ViewDataBinding.f f70511e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final SparseIntArray f70512f0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final Vf f70513c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f70514d0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(6);
        f70511e0 = fVar;
        fVar.a(0, new String[]{"view_loader_include"}, new int[]{1}, new int[]{R.layout.view_loader_include});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70512f0 = sparseIntArray;
        sparseIntArray.put(R.id.blur_target, 2);
        sparseIntArray.put(R.id.listen_now_refresh_layout, 3);
        sparseIntArray.put(R.id.listen_now_recycler, 4);
        sparseIntArray.put(R.id.floating_app_bar_container, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public M4(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 6, f70511e0, f70512f0);
        super(fVar, view, (BlurTarget) objArrC[2], (ComposeView) objArrC[5], (FrameLayout) objArrC[0], (ScrollInterceptingEpoxyRecyclerView) objArrC[4], (SwipeRefreshLayout) objArrC[3]);
        this.f70514d0 = -1L;
        this.f70417Z.setTag(null);
        Vf vf2 = (Vf) objArrC[1];
        this.f70513c0 = vf2;
        if (vf2 != null) {
            vf2.l = this;
        }
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        synchronized (this) {
            this.f70514d0 = 0L;
        }
        this.f70513c0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f70514d0 != 0) {
                    return true;
                }
                return this.f70513c0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70514d0 = 1L;
        }
        this.f70513c0.x();
        b0();
    }
}
