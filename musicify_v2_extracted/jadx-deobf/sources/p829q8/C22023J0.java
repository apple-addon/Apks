package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;
import p041Bj.C0433a;

/* JADX INFO: renamed from: q8.J0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22023J0 extends AbstractC22006I0 {

    /* JADX INFO: renamed from: d0 */
    public static final ViewDataBinding.C8869f f71916d0;

    /* JADX INFO: renamed from: e0 */
    public static final SparseIntArray f71917e0;

    /* JADX INFO: renamed from: b0 */
    public final AbstractC22241Vf f71918b0;

    /* JADX INFO: renamed from: c0 */
    public long f71919c0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(6);
        f71916d0 = c8869f;
        c8869f.m11700a(0, new String[]{"view_loader_include"}, new int[]{4}, new int[]{R.layout.view_loader_include});
        c8869f.m11700a(1, new String[]{"bubble_tip_standard", "bubble_tip_standard"}, new int[]{2, 3}, new int[]{R.layout.bubble_tip_standard, R.layout.bubble_tip_standard});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71917e0 = sparseIntArray;
        sparseIntArray.put(R.id.recycler_view, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22023J0(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 6, f71916d0, f71917e0);
        super(interfaceC8877f, view, (ConstraintLayout) objArrM11671C[1], (AbstractC22192T0) objArrM11671C[3], (AbstractC22192T0) objArrM11671C[2], (ScrollInterceptingEpoxyRecyclerView) objArrM11671C[5]);
        this.f71919c0 = -1L;
        this.f71840X.setTag(null);
        AbstractC22192T0 abstractC22192T0 = this.f71841Y;
        if (abstractC22192T0 != null) {
            abstractC22192T0.f31024l = this;
        }
        ((FrameLayout) objArrM11671C[0]).setTag(null);
        AbstractC22241Vf abstractC22241Vf = (AbstractC22241Vf) objArrM11671C[4];
        this.f71918b0 = abstractC22241Vf;
        if (abstractC22241Vf != null) {
            abstractC22241Vf.f31024l = this;
        }
        AbstractC22192T0 abstractC22192T1 = this.f71842Z;
        if (abstractC22192T1 != null) {
            abstractC22192T1.f31024l = this;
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
                this.f71919c0 |= 1;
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
            this.f71919c0 |= 2;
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
        long j10;
        synchronized (this) {
            j10 = this.f71919c0;
            this.f71919c0 = 0L;
        }
        if ((j10 & 4) != 0) {
            this.f71841Y.mo28752o0(this.f31017d.getResources().getDimension(R.dimen.endMargin));
            this.f71841Y.mo28757t0(true);
            this.f71841Y.mo28759v0(this.f31017d.getResources().getDimension(R.dimen.tooltip_arrow_height));
            this.f71841Y.mo28758u0(-1.0f);
            this.f71841Y.mo28751A0(true);
            this.f71841Y.mo28756s0(this.f31017d.getResources().getDimension(R.dimen.tooltip_symbol_width));
            this.f71841Y.mo28753p0(this.f31017d.getResources().getDimension(R.dimen.tooltip_symbol_height));
            this.f71841Y.mo28754q0(C0433a.m810f(this.f31017d.getContext(), R.drawable.tooltip_bubble_tip_artist));
            this.f71841Y.mo28755r0(Integer.valueOf(ViewDataBinding.m11677p(this.f31017d, R.color.secondary_label_color)));
            this.f71841Y.setTitle(this.f31017d.getResources().getString(R.string.tooltip_favorite_artists_title));
            this.f71841Y.mo28760w0(this.f31017d.getResources().getString(R.string.tooltip_favorite_artists_description));
            this.f71842Z.mo28752o0(this.f31017d.getResources().getDimension(R.dimen.endMargin));
            this.f71842Z.mo28757t0(true);
            this.f71842Z.mo28759v0(this.f31017d.getResources().getDimension(R.dimen.tooltip_arrow_height));
            this.f71842Z.mo28758u0(-1.0f);
            this.f71842Z.mo28751A0(true);
            this.f71842Z.mo28756s0(this.f31017d.getResources().getDimension(R.dimen.tooltip_image_width));
            this.f71842Z.mo28753p0(this.f31017d.getResources().getDimension(R.dimen.tooltip_image_height));
            this.f71842Z.mo28754q0(C0433a.m810f(this.f31017d.getContext(), R.drawable.ic_classical_tooltip));
            this.f71842Z.setTitle(this.f31017d.getResources().getString(R.string.tooltip_classical_title));
            this.f71842Z.mo28760w0(this.f31017d.getResources().getString(R.string.tooltip_classical_description_artist));
        }
        this.f71842Z.m11692m();
        this.f71841Y.m11692m();
        this.f71918b0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f71919c0 != 0) {
                    return true;
                }
                return this.f71842Z.mo11696v() || this.f71841Y.mo11696v() || this.f71918b0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71919c0 = 4L;
        }
        this.f71842Z.mo11697x();
        this.f71841Y.mo11697x();
        this.f71918b0.mo11697x();
        m11684b0();
    }
}
