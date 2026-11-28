package p338q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.apple.android.music.R;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;
import com.apple.android.music.common.views.Loader;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class G4 extends F4 {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final ViewDataBinding.f f69992d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final SparseIntArray f69993e0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final Vf f69994b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f69995c0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(5);
        f69992d0 = fVar;
        fVar.a(0, new String[]{"view_loader_include"}, new int[]{1}, new int[]{R.layout.view_loader_include});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f69993e0 = sparseIntArray;
        sparseIntArray.put(R.id.library_refresh_layout, 2);
        sparseIntArray.put(R.id.library_recycler, 3);
        sparseIntArray.put(R.id.init_import_progress_loader, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public G4(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 5, f69992d0, f69993e0);
        super(fVar, view, (Loader) objArrC[4], (FrameLayout) objArrC[0], (ScrollInterceptingEpoxyRecyclerView) objArrC[3], (SwipeRefreshLayout) objArrC[2]);
        this.f69995c0 = -1L;
        this.f69913Y.setTag(null);
        Vf vf2 = (Vf) objArrC[1];
        this.f69994b0 = vf2;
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
            this.f69995c0 = 0L;
        }
        this.f69994b0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f69995c0 != 0) {
                    return true;
                }
                return this.f69994b0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f69995c0 = 1L;
        }
        this.f69994b0.x();
        b0();
    }
}
