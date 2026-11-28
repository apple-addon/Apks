package p338q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import eightbitlab.com.blurview.BlurTarget;

/* JADX INFO: renamed from: q8.o4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6040o4 extends AbstractC6023n4 {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final ViewDataBinding.f f73106d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final SparseIntArray f73107e0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final Vf f73108b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f73109c0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(5);
        f73106d0 = fVar;
        fVar.a(0, new String[]{"view_loader_include"}, new int[]{1}, new int[]{R.layout.view_loader_include});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73107e0 = sparseIntArray;
        sparseIntArray.put(R.id.blur_target, 2);
        sparseIntArray.put(R.id.room_epoxy_recycler, 3);
        sparseIntArray.put(R.id.floating_app_bar_container, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C6040o4(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 5, f73106d0, f73107e0);
        super(fVar, view, (FrameLayout) objArrC[0], (BlurTarget) objArrC[2], (ComposeView) objArrC[4], (ExclusiveViewPoolEpoxyRecyclerView) objArrC[3]);
        this.f73109c0 = -1L;
        this.f73035X.setTag(null);
        Vf vf2 = (Vf) objArrC[1];
        this.f73108b0 = vf2;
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
            this.f73109c0 = 0L;
        }
        this.f73108b0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f73109c0 != 0) {
                    return true;
                }
                return this.f73108b0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73109c0 = 1L;
        }
        this.f73108b0.x();
        b0();
    }
}
