package p829q8;

import android.graphics.drawable.ColorDrawable;
import android.util.SparseIntArray;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.d3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22368d3 extends AbstractC22525m {

    /* JADX INFO: renamed from: a0 */
    public static final ViewDataBinding.C8869f f73820a0;

    /* JADX INFO: renamed from: b0 */
    public static final SparseIntArray f73821b0;

    /* JADX INFO: renamed from: Y */
    public final AbstractC22241Vf f73822Y;

    /* JADX INFO: renamed from: Z */
    public long f73823Z;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(3);
        f73820a0 = c8869f;
        c8869f.m11700a(0, new String[]{"view_loader_include"}, new int[]{1}, new int[]{R.layout.view_loader_include});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73821b0 = sparseIntArray;
        sparseIntArray.put(R.id.fragment, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22368d3(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 3, f73820a0, f73821b0);
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArrM11671C[0];
        super(interfaceC8877f, view, coordinatorLayout);
        this.f73823Z = -1L;
        this.f74637X.setTag(null);
        AbstractC22241Vf abstractC22241Vf = (AbstractC22241Vf) objArrM11671C[1];
        this.f73822Y = abstractC22241Vf;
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
        long j10;
        CoordinatorLayout coordinatorLayout;
        int i10;
        synchronized (this) {
            j10 = this.f73823Z;
            this.f73823Z = 0L;
        }
        long j11 = j10 & 1;
        if (j11 != 0) {
            boolean z10 = this.f74637X.getResources().getBoolean(R.bool.is_tablet);
            if (j11 != 0) {
                j10 |= z10 ? 4L : 2L;
            }
        }
        if ((j10 & 1) != 0) {
            C21972G0.m28625p(this.f74637X, 0.0f);
            CoordinatorLayout coordinatorLayout2 = this.f74637X;
            if (coordinatorLayout2.getResources().getBoolean(R.bool.is_tablet)) {
                coordinatorLayout = this.f74637X;
                i10 = R.color.system_light_gray;
            } else {
                coordinatorLayout = this.f74637X;
                i10 = R.color.background_color;
            }
            coordinatorLayout2.setBackground(new ColorDrawable(ViewDataBinding.m11677p(coordinatorLayout, i10)));
        }
        this.f73822Y.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f73823Z != 0) {
                    return true;
                }
                return this.f73822Y.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73823Z = 1L;
        }
        this.f73822Y.mo11697x();
        m11684b0();
    }
}
