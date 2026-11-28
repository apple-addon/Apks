package p338q8;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.lifecycle.C;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class L0 extends K0 {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final ViewDataBinding.f f70403f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final SparseIntArray f70404g0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final AbstractC5996lb f70405d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f70406e0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(6);
        f70403f0 = fVar;
        fVar.a(1, new String[]{"player"}, new int[]{2}, new int[]{R.layout.player});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70404g0 = sparseIntArray;
        sparseIntArray.put(R.id.bottom_navigation_tabs_frame, 3);
        sparseIntArray.put(R.id.bottom_navigation, 4);
        sparseIntArray.put(R.id.navigation_tabs_divider, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public L0(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 6, f70403f0, f70404g0);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrC[0];
        super(fVar, view, null, constraintLayout, null, (View) objArrC[5], (CoordinatorLayout) objArrC[1]);
        this.f70406e0 = -1L;
        this.f70311Y.setTag(null);
        AbstractC5996lb abstractC5996lb = (AbstractC5996lb) objArrC[2];
        this.f70405d0 = abstractC5996lb;
        if (abstractC5996lb != null) {
            abstractC5996lb.l = this;
        }
        this.f70314b0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f70406e0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void g0(C c10) {
        super.g0(c10);
        this.f70405d0.g0(c10);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (297 == i10) {
            return true;
        }
        if (243 != i10) {
            return false;
        }
        this.f70315c0 = ((Boolean) obj).booleanValue();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f70406e0;
            this.f70406e0 = 0L;
        }
        if ((j10 & 4) != 0 && ViewDataBinding.f30553L >= 14) {
            ConstraintLayout constraintLayout = this.f70311Y;
            constraintLayout.setFitsSystemWindows(!constraintLayout.getResources().getBoolean(R.bool.draws_under_system_bars));
        }
        this.f70405d0.m();
    }

    @Override // p338q8.K0
    public final void o0(boolean z10) {
        this.f70315c0 = z10;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f70406e0 != 0) {
                    return true;
                }
                return this.f70405d0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70406e0 = 4L;
        }
        this.f70405d0.x();
        b0();
    }
}
