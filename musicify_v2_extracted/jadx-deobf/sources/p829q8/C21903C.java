package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21903C extends AbstractC21886B {

    /* JADX INFO: renamed from: a0 */
    public static final ViewDataBinding.C8869f f71388a0;

    /* JADX INFO: renamed from: b0 */
    public static final SparseIntArray f71389b0;

    /* JADX INFO: renamed from: Y */
    public final AbstractC22241Vf f71390Y;

    /* JADX INFO: renamed from: Z */
    public long f71391Z;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(7);
        f71388a0 = c8869f;
        c8869f.m11700a(0, new String[]{"view_loader_include"}, new int[]{1}, new int[]{R.layout.view_loader_include});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71389b0 = sparseIntArray;
        sparseIntArray.put(R.id.child_account_ask_buy_text, 2);
        sparseIntArray.put(R.id.child_account_ask_to_buy_rg, 3);
        sparseIntArray.put(R.id.child_account_ask_buy_option_on, 4);
        sparseIntArray.put(R.id.child_account_ask_buy_option_off, 5);
        sparseIntArray.put(R.id.buttons_bottom_bar, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C21903C(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 7, f71388a0, f71389b0);
        super(interfaceC8877f, view, (FrameLayout) objArrM11671C[0]);
        this.f71391Z = -1L;
        this.f71289X.setTag(null);
        AbstractC22241Vf abstractC22241Vf = (AbstractC22241Vf) objArrM11671C[1];
        this.f71390Y = abstractC22241Vf;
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
        synchronized (this) {
            this.f71391Z = 0L;
        }
        this.f71390Y.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f71391Z != 0) {
                    return true;
                }
                return this.f71390Y.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71391Z = 1L;
        }
        this.f71390Y.mo11697x();
        m11684b0();
    }
}
