package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.k0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22491k0 extends AbstractC22090N {

    /* JADX INFO: renamed from: d0 */
    public static final ViewDataBinding.C8869f f74469d0;

    /* JADX INFO: renamed from: e0 */
    public static final SparseIntArray f74470e0;

    /* JADX INFO: renamed from: b0 */
    public final AbstractC22241Vf f74471b0;

    /* JADX INFO: renamed from: c0 */
    public long f74472c0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(9);
        f74469d0 = c8869f;
        c8869f.m11700a(0, new String[]{"view_loader_include"}, new int[]{5}, new int[]{R.layout.view_loader_include});
        c8869f.m11700a(1, new String[]{"button_a"}, new int[]{4}, new int[]{R.layout.button_a});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74470e0 = sparseIntArray;
        sparseIntArray.put(R.id.error_view, 3);
        sparseIntArray.put(R.id.toolbar_actionbar, 6);
        sparseIntArray.put(R.id.container, 7);
        sparseIntArray.put(R.id.playlist_recyclerview, 8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22491k0(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 9, f74469d0, f74470e0);
        AbstractC22226V0 abstractC22226V0 = (AbstractC22226V0) objArrM11671C[4];
        View view2 = (View) objArrM11671C[3];
        super(interfaceC8877f, view, abstractC22226V0, view2);
        this.f74472c0 = -1L;
        AbstractC22226V0 abstractC22226V1 = this.f72318X;
        if (abstractC22226V1 != null) {
            abstractC22226V1.f31024l = this;
        }
        ((FrameLayout) objArrM11671C[0]).setTag(null);
        AbstractC22241Vf abstractC22241Vf = (AbstractC22241Vf) objArrM11671C[5];
        this.f74471b0 = abstractC22241Vf;
        if (abstractC22241Vf != null) {
            abstractC22241Vf.f31024l = this;
        }
        ((RelativeLayout) objArrM11671C[1]).setTag(null);
        ((FrameLayout) objArrM11671C[2]).setTag(null);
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
                this.f74472c0 |= 1;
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
            this.f74472c0 |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (95 == i10) {
            this.f72321a0 = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f74472c0 |= 4;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (400 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (336 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        m11695n0(1, collectionItemView);
        this.f72320Z = collectionItemView;
        synchronized (this) {
            this.f74472c0 |= 2;
        }
        notifyPropertyChanged(92);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f74472c0;
            this.f74472c0 = 0L;
        }
        InterfaceC11571R0 interfaceC11571R0 = this.f72321a0;
        CollectionItemView collectionItemView = this.f72320Z;
        long j11 = 36 & j10;
        if ((34 & j10) != 0) {
            this.f72318X.mo28796o0(collectionItemView);
        }
        if (j11 != 0) {
            this.f72318X.mo28797p0(interfaceC11571R0);
        }
        if ((j10 & 32) != 0) {
            this.f72318X.mo28798q0(this.f31017d.getResources().getDimension(R.dimen.margin_24));
        }
        this.f72318X.m11692m();
        this.f74471b0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f74472c0 != 0) {
                    return true;
                }
                return this.f72318X.mo11696v() || this.f74471b0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74472c0 = 32L;
        }
        this.f72318X.mo11697x();
        this.f74471b0.mo11697x();
        m11684b0();
    }
}
