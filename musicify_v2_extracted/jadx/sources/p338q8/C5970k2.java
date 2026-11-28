package p338q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.k2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5970k2 extends AbstractC6001m {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final ViewDataBinding.f f72767b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final SparseIntArray f72768c0;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final Vf f72769Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final K0 f72770Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f72771a0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(6);
        f72767b0 = fVar;
        fVar.a(0, new String[]{"view_loader_include"}, new int[]{3}, new int[]{R.layout.view_loader_include});
        fVar.a(1, new String[]{"bottom_navigation"}, new int[]{2}, new int[]{R.layout.bottom_navigation});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72768c0 = sparseIntArray;
        sparseIntArray.put(R.id.content_layout, 4);
        sparseIntArray.put(R.id.list_view, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5970k2(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 6, f72767b0, f72768c0);
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArrC[1];
        super(fVar, view, coordinatorLayout);
        this.f72771a0 = -1L;
        this.f72929X.setTag(null);
        ((FrameLayout) objArrC[0]).setTag(null);
        Vf vf2 = (Vf) objArrC[3];
        this.f72769Y = vf2;
        if (vf2 != null) {
            vf2.l = this;
        }
        K0 k10 = (K0) objArrC[2];
        this.f72770Z = k10;
        if (k10 != null) {
            k10.l = this;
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
            this.f72771a0 = 0L;
        }
        this.f72770Z.m();
        this.f72769Y.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f72771a0 != 0) {
                    return true;
                }
                return this.f72770Z.v() || this.f72769Y.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72771a0 = 1L;
        }
        this.f72770Z.x();
        this.f72769Y.x();
        b0();
    }
}
