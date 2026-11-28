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
public final class G5 extends B {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final ViewDataBinding.f f69996a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final SparseIntArray f69997b0;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final Vf f69998Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f69999Z;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(4);
        f69996a0 = fVar;
        fVar.a(1, new String[]{"view_loader_include"}, new int[]{2}, new int[]{R.layout.view_loader_include});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f69997b0 = sparseIntArray;
        sparseIntArray.put(R.id.list_view, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public G5(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 4, f69996a0, f69997b0);
        FrameLayout frameLayout = (FrameLayout) objArrC[1];
        super(fVar, view, frameLayout);
        this.f69999Z = -1L;
        this.f69581X.setTag(null);
        ((CoordinatorLayout) objArrC[0]).setTag(null);
        Vf vf2 = (Vf) objArrC[2];
        this.f69998Y = vf2;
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
            this.f69999Z = 0L;
        }
        this.f69998Y.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f69999Z != 0) {
                    return true;
                }
                return this.f69998Y.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f69999Z = 1L;
        }
        this.f69998Y.x();
        b0();
    }
}
