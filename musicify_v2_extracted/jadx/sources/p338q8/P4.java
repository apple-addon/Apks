package p338q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class P4 extends B {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final ViewDataBinding.f f70799a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final SparseIntArray f70800b0;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final Vf f70801Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f70802Z;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(4);
        f70799a0 = fVar;
        fVar.a(1, new String[]{"view_loader_include"}, new int[]{2}, new int[]{R.layout.view_loader_include});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70800b0 = sparseIntArray;
        sparseIntArray.put(R.id.content_list, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public P4(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 4, f70799a0, f70800b0);
        super(fVar, view, (FrameLayout) objArrC[1]);
        this.f70802Z = -1L;
        this.f69581X.setTag(null);
        ((CoordinatorLayout) objArrC[0]).setTag(null);
        Vf vf2 = (Vf) objArrC[2];
        this.f70801Y = vf2;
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
            this.f70802Z = 0L;
        }
        this.f70801Y.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f70802Z != 0) {
                    return true;
                }
                return this.f70801Y.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70802Z = 1L;
        }
        this.f70801Y.x();
        b0();
    }
}
