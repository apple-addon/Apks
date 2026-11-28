package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22276Y extends AbstractC22259X {

    /* JADX INFO: renamed from: a0 */
    public static final ViewDataBinding.C8869f f73301a0;

    /* JADX INFO: renamed from: b0 */
    public static final SparseIntArray f73302b0;

    /* JADX INFO: renamed from: Y */
    public final AbstractC22241Vf f73303Y;

    /* JADX INFO: renamed from: Z */
    public long f73304Z;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(4);
        f73301a0 = c8869f;
        c8869f.m11700a(1, new String[]{"view_loader_include"}, new int[]{2}, new int[]{R.layout.view_loader_include});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73302b0 = sparseIntArray;
        sparseIntArray.put(R.id.multiroom_recyclerview, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22276Y(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 4, f73301a0, f73302b0);
        LinearLayout linearLayout = (LinearLayout) objArrM11671C[0];
        super(interfaceC8877f, view, linearLayout);
        this.f73304Z = -1L;
        this.f73181X.setTag(null);
        ((FrameLayout) objArrM11671C[1]).setTag(null);
        AbstractC22241Vf abstractC22241Vf = (AbstractC22241Vf) objArrM11671C[2];
        this.f73303Y = abstractC22241Vf;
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
            this.f73304Z = 0L;
        }
        this.f73303Y.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f73304Z != 0) {
                    return true;
                }
                return this.f73303Y.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73304Z = 1L;
        }
        this.f73303Y.mo11697x();
        m11684b0();
    }
}
