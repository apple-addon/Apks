package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22347c0 extends AbstractC22329b0 {

    /* JADX INFO: renamed from: b0 */
    public static final ViewDataBinding.C8869f f73669b0;

    /* JADX INFO: renamed from: c0 */
    public static final SparseIntArray f73670c0;

    /* JADX INFO: renamed from: Z */
    public final AbstractC22241Vf f73671Z;

    /* JADX INFO: renamed from: a0 */
    public long f73672a0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(6);
        f73669b0 = c8869f;
        c8869f.m11700a(0, new String[]{"view_loader_include"}, new int[]{4}, new int[]{R.layout.view_loader_include});
        c8869f.m11700a(1, new String[]{"button_a", "button_a_inverse"}, new int[]{2, 3}, new int[]{R.layout.button_a, R.layout.button_a_inverse});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73670c0 = sparseIntArray;
        sparseIntArray.put(R.id.container, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22347c0(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 2);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 6, f73669b0, f73670c0);
        AbstractC22260X0 abstractC22260X0 = (AbstractC22260X0) objArrM11671C[3];
        AbstractC22226V0 abstractC22226V0 = (AbstractC22226V0) objArrM11671C[2];
        this.f73590X = abstractC22260X0;
        this.f73591Y = abstractC22226V0;
        this.f73672a0 = -1L;
        AbstractC22260X0 abstractC22260X1 = (AbstractC22260X0) this.f73590X;
        if (abstractC22260X1 != null) {
            abstractC22260X1.f31024l = this;
        }
        AbstractC22226V0 abstractC22226V1 = (AbstractC22226V0) this.f73591Y;
        if (abstractC22226V1 != null) {
            abstractC22226V1.f31024l = this;
        }
        ((FrameLayout) objArrM11671C[0]).setTag(null);
        AbstractC22241Vf abstractC22241Vf = (AbstractC22241Vf) objArrM11671C[4];
        this.f73671Z = abstractC22241Vf;
        if (abstractC22241Vf != null) {
            abstractC22241Vf.f31024l = this;
        }
        ((RelativeLayout) objArrM11671C[1]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f73672a0 |= 1;
            }
            return true;
        }
        if (i10 != 1) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f73672a0 |= 2;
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
            this.f73672a0 = 0L;
        }
        ((AbstractC22226V0) this.f73591Y).m11692m();
        ((AbstractC22260X0) this.f73590X).m11692m();
        this.f73671Z.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f73672a0 != 0) {
                    return true;
                }
                return ((AbstractC22226V0) this.f73591Y).mo11696v() || ((AbstractC22260X0) this.f73590X).mo11696v() || this.f73671Z.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73672a0 = 4L;
        }
        ((AbstractC22226V0) this.f73591Y).mo11697x();
        ((AbstractC22260X0) this.f73590X).mo11697x();
        this.f73671Z.mo11697x();
        m11684b0();
    }
}
