package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.Ka */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22050Ka extends AbstractC22661u {

    /* JADX INFO: renamed from: Z */
    public static final SparseIntArray f72055Z;

    /* JADX INFO: renamed from: X */
    public final RelativeLayout f72056X;

    /* JADX INFO: renamed from: Y */
    public long f72057Y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72055Z = sparseIntArray;
        sparseIntArray.put(R.id.btn_back, 1);
        sparseIntArray.put(R.id.btn_check, 2);
        sparseIntArray.put(R.id.searchview, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22050Ka(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 0);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, f72055Z);
        this.f72057Y = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArrM11671C[0];
        this.f72056X = relativeLayout;
        relativeLayout.setTag(null);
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
        synchronized (this) {
            j10 = this.f72057Y;
            this.f72057Y = 0L;
        }
        if ((j10 & 1) != 0) {
            RelativeLayout relativeLayout = this.f72056X;
            float dimension = relativeLayout.getResources().getDimension(R.dimen.endMargin);
            C21972G0.m28627r(relativeLayout, dimension, dimension);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72057Y != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72057Y = 1L;
        }
        m11684b0();
    }
}
