package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.compose.p555ui.platform.ComposeView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.R;
import com.apple.android.music.common.views.DialogFrameLayout;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22242W extends AbstractC22225V {

    /* JADX INFO: renamed from: i0 */
    public static final ViewDataBinding.C8869f f73105i0;

    /* JADX INFO: renamed from: j0 */
    public static final SparseIntArray f73106j0;

    /* JADX INFO: renamed from: f0 */
    public final AbstractC22040K0 f73107f0;

    /* JADX INFO: renamed from: g0 */
    public final TextView f73108g0;

    /* JADX INFO: renamed from: h0 */
    public long f73109h0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(7);
        f73105i0 = c8869f;
        c8869f.m11700a(0, new String[]{"toolbar_collapsing_actionbar", "bottom_navigation"}, new int[]{3, 4}, new int[]{R.layout.toolbar_collapsing_actionbar, R.layout.bottom_navigation});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73106j0 = sparseIntArray;
        sparseIntArray.put(R.id.dialog_view, 5);
        sparseIntArray.put(R.id.compose_view, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22242W(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 7, f73105i0, f73106j0);
        super(interfaceC8877f, view, (AbstractC22745yf) objArrM11671C[3], (ComposeView) objArrM11671C[6], (CoordinatorLayout) objArrM11671C[0], (DialogFrameLayout) objArrM11671C[5], (FrameLayout) objArrM11671C[1]);
        this.f73109h0 = -1L;
        AbstractC22745yf abstractC22745yf = this.f72994X;
        if (abstractC22745yf != null) {
            abstractC22745yf.f31024l = this;
        }
        this.f72996Z.setTag(null);
        AbstractC22040K0 abstractC22040K0 = (AbstractC22040K0) objArrM11671C[4];
        this.f73107f0 = abstractC22040K0;
        if (abstractC22040K0 != null) {
            abstractC22040K0.f31024l = this;
        }
        TextView textView = (TextView) objArrM11671C[2];
        this.f73108g0 = textView;
        textView.setTag(null);
        this.f72998b0.setTag(null);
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
                this.f73109h0 |= 1;
            }
            return true;
        }
        if (i10 == 1) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f73109h0 |= 2;
            }
            return true;
        }
        if (i10 != 2) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f73109h0 |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: g0 */
    public final void mo11685g0(InterfaceC9131C interfaceC9131C) {
        super.mo11685g0(interfaceC9131C);
        this.f72994X.mo11685g0(interfaceC9131C);
        this.f73107f0.mo11685g0(interfaceC9131C);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (297 == i10) {
            mo28794o0((AbstractC9138H) obj);
            return true;
        }
        if (389 == i10) {
            return true;
        }
        if (418 == i10) {
            mo28795p0((AbstractC9138H) obj);
            return true;
        }
        if (287 != i10) {
            return false;
        }
        this.f73001e0 = (String) obj;
        synchronized (this) {
            this.f73109h0 |= 16;
        }
        notifyPropertyChanged(C13449BR.memoryUsageString);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int iM11674e0;
        synchronized (this) {
            j10 = this.f73109h0;
            this.f73109h0 = 0L;
        }
        AbstractC9138H<Integer> abstractC9138H = this.f73000d0;
        AbstractC9138H<Integer> abstractC9138H2 = this.f72999c0;
        String str = this.f73001e0;
        int i10 = 0;
        if ((j10 & 33) != 0) {
            iM11674e0 = ViewDataBinding.m11674e0(abstractC9138H != null ? abstractC9138H.getValue() : null);
        } else {
            iM11674e0 = 0;
        }
        if ((j10 & 34) != 0 && abstractC9138H2 != null) {
            abstractC9138H2.getValue();
        }
        long j11 = j10 & 48;
        if (j11 != 0) {
            boolean z10 = str != null;
            if (j11 != 0) {
                j10 |= z10 ? 128L : 64L;
            }
            if (!z10) {
                i10 = 8;
            }
        }
        if ((34 & j10) != 0) {
            this.f72994X.mo28575o0(abstractC9138H2);
        }
        if ((33 & j10) != 0) {
            this.f73107f0.getClass();
            C21972G0.m28603A(this.f72998b0, 0.0f, iM11674e0);
        }
        if ((j10 & 48) != 0) {
            this.f73108g0.setVisibility(i10);
            C2177e.m3548a(this.f73108g0, str);
        }
        this.f72994X.m11692m();
        this.f73107f0.m11692m();
    }

    @Override // p829q8.AbstractC22225V
    /* JADX INFO: renamed from: o0 */
    public final void mo28794o0(AbstractC9138H<Integer> abstractC9138H) {
        m11693m0(0, abstractC9138H);
        this.f73000d0 = abstractC9138H;
        synchronized (this) {
            this.f73109h0 |= 1;
        }
        notifyPropertyChanged(C13449BR.navBarHeight);
        m11684b0();
    }

    @Override // p829q8.AbstractC22225V
    /* JADX INFO: renamed from: p0 */
    public final void mo28795p0(AbstractC9138H<Integer> abstractC9138H) {
        m11693m0(1, abstractC9138H);
        this.f72999c0 = abstractC9138H;
        synchronized (this) {
            this.f73109h0 |= 2;
        }
        notifyPropertyChanged(C13449BR.statusBarHeight);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f73109h0 != 0) {
                    return true;
                }
                return this.f72994X.mo11696v() || this.f73107f0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73109h0 = 32L;
        }
        this.f72994X.mo11697x();
        this.f73107f0.mo11697x();
        m11684b0();
    }
}
