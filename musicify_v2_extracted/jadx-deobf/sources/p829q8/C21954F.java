package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21954F extends AbstractC22661u {

    /* JADX INFO: renamed from: Z */
    public static final ViewDataBinding.C8869f f71600Z;

    /* JADX INFO: renamed from: a0 */
    public static final SparseIntArray f71601a0;

    /* JADX INFO: renamed from: X */
    public final AbstractC22241Vf f71602X;

    /* JADX INFO: renamed from: Y */
    public long f71603Y;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(9);
        f71600Z = c8869f;
        c8869f.m11700a(0, new String[]{"view_loader_include"}, new int[]{1}, new int[]{R.layout.view_loader_include});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71601a0 = sparseIntArray;
        sparseIntArray.put(R.id.fragment_container, 2);
        sparseIntArray.put(android.R.id.list, 3);
        sparseIntArray.put(R.id.payment_info, 4);
        sparseIntArray.put(R.id.image_creditcard, 5);
        sparseIntArray.put(R.id.paymenthod_maintitle, 6);
        sparseIntArray.put(R.id.paymenthod_details, 7);
        sparseIntArray.put(R.id.info_buttons_bottom_bar, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21954F(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 0);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 9, f71600Z, f71601a0);
        this.f71603Y = -1L;
        AbstractC22241Vf abstractC22241Vf = (AbstractC22241Vf) objArrM11671C[1];
        this.f71602X = abstractC22241Vf;
        if (abstractC22241Vf != null) {
            abstractC22241Vf.f31024l = this;
        }
        ((FrameLayout) objArrM11671C[0]).setTag(null);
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
        synchronized (this) {
            this.f71603Y = 0L;
        }
        this.f71602X.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f71603Y != 0) {
                    return true;
                }
                return this.f71602X.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71603Y = 1L;
        }
        this.f71602X.mo11697x();
        m11684b0();
    }
}
