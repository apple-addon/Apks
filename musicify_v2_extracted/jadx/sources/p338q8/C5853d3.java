package p338q8;

import android.graphics.drawable.ColorDrawable;
import android.util.SparseIntArray;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.d3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5853d3 extends AbstractC6001m {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final ViewDataBinding.f f72112a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final SparseIntArray f72113b0;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final Vf f72114Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f72115Z;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(3);
        f72112a0 = fVar;
        fVar.a(0, new String[]{"view_loader_include"}, new int[]{1}, new int[]{R.layout.view_loader_include});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72113b0 = sparseIntArray;
        sparseIntArray.put(R.id.fragment, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5853d3(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 3, f72112a0, f72113b0);
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArrC[0];
        super(fVar, view, coordinatorLayout);
        this.f72115Z = -1L;
        this.f72929X.setTag(null);
        Vf vf2 = (Vf) objArrC[1];
        this.f72114Y = vf2;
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
        long j10;
        CoordinatorLayout coordinatorLayout;
        int i10;
        synchronized (this) {
            j10 = this.f72115Z;
            this.f72115Z = 0L;
        }
        long j11 = j10 & 1;
        if (j11 != 0) {
            boolean z10 = this.f72929X.getResources().getBoolean(R.bool.is_tablet);
            if (j11 != 0) {
                j10 |= z10 ? 4L : 2L;
            }
        }
        if ((j10 & 1) != 0) {
            G0.p(this.f72929X, 0.0f);
            CoordinatorLayout coordinatorLayout2 = this.f72929X;
            if (coordinatorLayout2.getResources().getBoolean(R.bool.is_tablet)) {
                coordinatorLayout = this.f72929X;
                i10 = R.color.system_light_gray;
            } else {
                coordinatorLayout = this.f72929X;
                i10 = R.color.background_color;
            }
            coordinatorLayout2.setBackground(new ColorDrawable(ViewDataBinding.p(coordinatorLayout, i10)));
        }
        this.f72114Y.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f72115Z != 0) {
                    return true;
                }
                return this.f72114Y.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72115Z = 1L;
        }
        this.f72114Y.x();
        b0();
    }
}
