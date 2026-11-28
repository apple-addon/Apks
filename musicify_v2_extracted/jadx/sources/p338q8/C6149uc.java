package p338q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.uc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6149uc extends AbstractC6001m {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final ViewDataBinding.f f73654a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final SparseIntArray f73655b0;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final Vf f73656Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f73657Z;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(5);
        f73654a0 = fVar;
        fVar.a(0, new String[]{"view_loader_include"}, new int[]{2}, new int[]{R.layout.view_loader_include});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73655b0 = sparseIntArray;
        sparseIntArray.put(R.id.main_content, 3);
        sparseIntArray.put(R.id.dialog_view, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C6149uc(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 5, f73654a0, f73655b0);
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArrC[0];
        super(fVar, view, coordinatorLayout);
        this.f73657Z = -1L;
        this.f72929X.setTag(null);
        Vf vf2 = (Vf) objArrC[2];
        this.f73656Y = vf2;
        if (vf2 != null) {
            vf2.l = this;
        }
        ((LinearLayout) objArrC[1]).setTag(null);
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
        long j10;
        synchronized (this) {
            j10 = this.f73657Z;
            this.f73657Z = 0L;
        }
        if ((j10 & 1) != 0) {
            G0.p(this.f72929X, 0.0f);
        }
        this.f73656Y.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f73657Z != 0) {
                    return true;
                }
                return this.f73656Y.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73657Z = 1L;
        }
        this.f73656Y.x();
        b0();
    }
}
