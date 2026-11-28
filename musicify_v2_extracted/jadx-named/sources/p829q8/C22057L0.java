package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.L0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22057L0 extends AbstractC22040K0 {

    /* JADX INFO: renamed from: f0 */
    public static final ViewDataBinding.C8869f f72111f0;

    /* JADX INFO: renamed from: g0 */
    public static final SparseIntArray f72112g0;

    /* JADX INFO: renamed from: d0 */
    public final AbstractC22520lb f72113d0;

    /* JADX INFO: renamed from: e0 */
    public long f72114e0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(6);
        f72111f0 = c8869f;
        c8869f.m11700a(1, new String[]{"player"}, new int[]{2}, new int[]{R.layout.player});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72112g0 = sparseIntArray;
        sparseIntArray.put(R.id.bottom_navigation_tabs_frame, 3);
        sparseIntArray.put(R.id.bottom_navigation, 4);
        sparseIntArray.put(R.id.navigation_tabs_divider, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22057L0(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 6, f72111f0, f72112g0);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM11671C[0];
        super(interfaceC8877f, view, null, constraintLayout, null, (View) objArrM11671C[5], (CoordinatorLayout) objArrM11671C[1]);
        this.f72114e0 = -1L;
        this.f72019Y.setTag(null);
        AbstractC22520lb abstractC22520lb = (AbstractC22520lb) objArrM11671C[2];
        this.f72113d0 = abstractC22520lb;
        if (abstractC22520lb != null) {
            abstractC22520lb.f31024l = this;
        }
        this.f72022b0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f72114e0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: g0 */
    public final void mo11685g0(InterfaceC9131C interfaceC9131C) {
        super.mo11685g0(interfaceC9131C);
        this.f72113d0.mo11685g0(interfaceC9131C);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (297 == i10) {
            return true;
        }
        if (243 != i10) {
            return false;
        }
        this.f72023c0 = ((Boolean) obj).booleanValue();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f72114e0;
            this.f72114e0 = 0L;
        }
        if ((j10 & 4) != 0 && ViewDataBinding.f31006L >= 14) {
            ConstraintLayout constraintLayout = this.f72019Y;
            constraintLayout.setFitsSystemWindows(!constraintLayout.getResources().getBoolean(R.bool.draws_under_system_bars));
        }
        this.f72113d0.m11692m();
    }

    @Override // p829q8.AbstractC22040K0
    /* JADX INFO: renamed from: o0 */
    public final void mo28662o0(boolean z10) {
        this.f72023c0 = z10;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f72114e0 != 0) {
                    return true;
                }
                return this.f72113d0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72114e0 = 4L;
        }
        this.f72113d0.mo11697x();
        m11684b0();
    }
}
