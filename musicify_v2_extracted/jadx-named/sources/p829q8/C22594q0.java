package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.p555ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import com.apple.android.music.library.FastScroller;
import com.apple.android.music.playback.C13449BR;
import p041Bj.C0433a;
import p173I2.C2178f;

/* JADX INFO: renamed from: q8.q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22594q0 extends AbstractC22577p0 {

    /* JADX INFO: renamed from: g0 */
    public static final ViewDataBinding.C8869f f74941g0;

    /* JADX INFO: renamed from: h0 */
    public static final SparseIntArray f74942h0;

    /* JADX INFO: renamed from: e0 */
    public final FrameLayout f74943e0;

    /* JADX INFO: renamed from: f0 */
    public long f74944f0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(7);
        f74941g0 = c8869f;
        c8869f.m11700a(0, new String[]{"view_loader_include"}, new int[]{3}, new int[]{R.layout.view_loader_include});
        c8869f.m11700a(1, new String[]{"bubble_tip_standard"}, new int[]{2}, new int[]{R.layout.bubble_tip_standard});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74942h0 = sparseIntArray;
        sparseIntArray.put(R.id.fastscroller, 4);
        sparseIntArray.put(R.id.recycler_view, 5);
        sparseIntArray.put(R.id.floating_app_bar_container, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22594q0(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 7, f74941g0, f74942h0);
        super(interfaceC8877f, view, (ConstraintLayout) objArrM11671C[1], (FastScroller) objArrM11671C[4], (ComposeView) objArrM11671C[6], (AbstractC22241Vf) objArrM11671C[3], (AbstractC22192T0) objArrM11671C[2], (ExclusiveViewPoolEpoxyRecyclerView) objArrM11671C[5]);
        this.f74944f0 = -1L;
        this.f74871X.setTag(null);
        AbstractC22241Vf abstractC22241Vf = this.f74874a0;
        if (abstractC22241Vf != null) {
            abstractC22241Vf.f31024l = this;
        }
        FrameLayout frameLayout = (FrameLayout) objArrM11671C[0];
        this.f74943e0 = frameLayout;
        frameLayout.setTag(null);
        AbstractC22192T0 abstractC22192T0 = this.f74875b0;
        if (abstractC22192T0 != null) {
            abstractC22192T0.f31024l = this;
        }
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
                this.f74944f0 |= 1;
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
            this.f74944f0 |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (363 != i10) {
            if (451 != i10) {
                return false;
            }
            ((Boolean) obj).getClass();
            return true;
        }
        this.f74877d0 = ((Integer) obj).intValue();
        synchronized (this) {
            this.f74944f0 |= 4;
        }
        notifyPropertyChanged(C13449BR.rootPaddingTop);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f74944f0;
            this.f74944f0 = 0L;
        }
        int i10 = this.f74877d0;
        if ((20 & j10) != 0) {
            C2178f.m3554f(this.f74943e0, i10);
        }
        if ((j10 & 16) != 0) {
            this.f74875b0.mo28752o0(this.f31017d.getResources().getDimension(R.dimen.endMargin));
            this.f74875b0.mo28757t0(true);
            this.f74875b0.mo28759v0(this.f31017d.getResources().getDimension(R.dimen.tooltip_arrow_height));
            this.f74875b0.mo28758u0(-1.0f);
            this.f74875b0.mo28751A0(true);
            this.f74875b0.mo28756s0(this.f31017d.getResources().getDimension(R.dimen.tooltip_image_width));
            this.f74875b0.mo28753p0(this.f31017d.getResources().getDimension(R.dimen.tooltip_image_height));
            this.f74875b0.mo28754q0(C0433a.m810f(this.f31017d.getContext(), R.drawable.ic_classical_tooltip));
            this.f74875b0.setTitle(this.f31017d.getResources().getString(R.string.tooltip_classical_title));
            this.f74875b0.mo28760w0(this.f31017d.getResources().getString(R.string.tooltip_classical_description_album));
        }
        this.f74875b0.m11692m();
        this.f74874a0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f74944f0 != 0) {
                    return true;
                }
                return this.f74875b0.mo11696v() || this.f74874a0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74944f0 = 16L;
        }
        this.f74875b0.mo11697x();
        this.f74874a0.mo11697x();
        m11684b0();
    }
}
