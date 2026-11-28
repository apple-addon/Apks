package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.L1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22058L1 extends AbstractC22329b0 {

    /* JADX INFO: renamed from: b0 */
    public static final ViewDataBinding.C8869f f72115b0;

    /* JADX INFO: renamed from: c0 */
    public static final SparseIntArray f72116c0;

    /* JADX INFO: renamed from: Z */
    public final AbstractC22241Vf f72117Z;

    /* JADX INFO: renamed from: a0 */
    public long f72118a0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(5);
        f72115b0 = c8869f;
        c8869f.m11700a(0, new String[]{"view_loader_include"}, new int[]{3}, new int[]{R.layout.view_loader_include});
        c8869f.m11700a(1, new String[]{"view_loader_include"}, new int[]{2}, new int[]{R.layout.view_loader_include});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72116c0 = sparseIntArray;
        sparseIntArray.put(R.id.playlist_recyclerview, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22058L1(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 1);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 5, f72115b0, f72116c0);
        LinearLayout linearLayout = (LinearLayout) objArrM11671C[1];
        AbstractC22241Vf abstractC22241Vf = (AbstractC22241Vf) objArrM11671C[3];
        this.f73590X = linearLayout;
        this.f73591Y = abstractC22241Vf;
        this.f72118a0 = -1L;
        ((LinearLayout) this.f73590X).setTag(null);
        AbstractC22241Vf abstractC22241Vf2 = (AbstractC22241Vf) this.f73591Y;
        if (abstractC22241Vf2 != null) {
            abstractC22241Vf2.f31024l = this;
        }
        ((FrameLayout) objArrM11671C[0]).setTag(null);
        AbstractC22241Vf abstractC22241Vf3 = (AbstractC22241Vf) objArrM11671C[2];
        this.f72117Z = abstractC22241Vf3;
        if (abstractC22241Vf3 != null) {
            abstractC22241Vf3.f31024l = this;
        }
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
            this.f72118a0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        synchronized (this) {
            this.f72118a0 = 0L;
        }
        this.f72117Z.m11692m();
        ((AbstractC22241Vf) this.f73591Y).m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f72118a0 != 0) {
                    return true;
                }
                return this.f72117Z.mo11696v() || ((AbstractC22241Vf) this.f73591Y).mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72118a0 = 2L;
        }
        this.f72117Z.mo11697x();
        ((AbstractC22241Vf) this.f73591Y).mo11697x();
        m11684b0();
    }
}
