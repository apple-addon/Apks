package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.p555ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.R;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import com.apple.android.music.library.FastScroller;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15557f1;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import eightbitlab.com.blurview.BlurTarget;
import p041Bj.C0433a;
import p173I2.C2178f;

/* JADX INFO: renamed from: q8.ub */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22673ub extends AbstractC22656tb {

    /* JADX INFO: renamed from: o0 */
    public static final ViewDataBinding.C8869f f75358o0;

    /* JADX INFO: renamed from: p0 */
    public static final SparseIntArray f75359p0;

    /* JADX INFO: renamed from: m0 */
    public final AbstractC22241Vf f75360m0;

    /* JADX INFO: renamed from: n0 */
    public long f75361n0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(13);
        f75358o0 = c8869f;
        c8869f.m11700a(0, new String[]{"collection_search_layout"}, new int[]{8}, new int[]{R.layout.collection_search_layout});
        c8869f.m11700a(1, new String[]{"view_loader_include"}, new int[]{7}, new int[]{R.layout.view_loader_include});
        c8869f.m11700a(3, new String[]{"collection_search_layout"}, new int[]{6}, new int[]{R.layout.collection_search_layout});
        c8869f.m11700a(5, new String[]{"bubble_tip_standard"}, new int[]{9}, new int[]{R.layout.bubble_tip_standard});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f75359p0 = sparseIntArray;
        sparseIntArray.put(R.id.blur_target, 10);
        sparseIntArray.put(R.id.fastscroller, 11);
        sparseIntArray.put(R.id.floating_app_bar_container, 12);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22673ub(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 13, f75358o0, f75359p0);
        super(interfaceC8877f, view, (BlurTarget) objArrM11671C[10], (ConstraintLayout) objArrM11671C[5], (AbstractC22192T0) objArrM11671C[9], (CollapsingToolbarLayout) objArrM11671C[3], (AppBarLayout) objArrM11671C[2], (FastScroller) objArrM11671C[11], (ComposeView) objArrM11671C[12], (AbstractC22159R1) objArrM11671C[6], (CoordinatorLayout) objArrM11671C[1], (FrameLayout) objArrM11671C[0], (ExclusiveViewPoolEpoxyRecyclerView) objArrM11671C[4], (AbstractC22159R1) objArrM11671C[8]);
        this.f75361n0 = -1L;
        this.f75271Y.setTag(null);
        AbstractC22192T0 abstractC22192T0 = this.f75272Z;
        if (abstractC22192T0 != null) {
            abstractC22192T0.f31024l = this;
        }
        this.f75273a0.setTag(null);
        this.f75274b0.setTag(null);
        AbstractC22241Vf abstractC22241Vf = (AbstractC22241Vf) objArrM11671C[7];
        this.f75360m0 = abstractC22241Vf;
        if (abstractC22241Vf != null) {
            abstractC22241Vf.f31024l = this;
        }
        AbstractC22159R1 abstractC22159R1 = this.f75277e0;
        if (abstractC22159R1 != null) {
            abstractC22159R1.f31024l = this;
        }
        this.f75278f0.setTag(null);
        this.f75279g0.setTag(null);
        this.f75280h0.setTag(null);
        AbstractC22159R1 abstractC22159R2 = this.f75281i0;
        if (abstractC22159R2 != null) {
            abstractC22159R2.f31024l = this;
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
                this.f75361n0 |= 1;
            }
            return true;
        }
        if (i10 == 1) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f75361n0 |= 2;
            }
            return true;
        }
        if (i10 == 2) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f75361n0 |= 4;
            }
            return true;
        }
        if (i10 != 3) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f75361n0 |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: g0 */
    public final void mo11685g0(InterfaceC9131C interfaceC9131C) {
        super.mo11685g0(interfaceC9131C);
        this.f75277e0.mo11685g0(interfaceC9131C);
        this.f75360m0.mo11685g0(interfaceC9131C);
        this.f75281i0.mo11685g0(interfaceC9131C);
        this.f75272Z.mo11685g0(interfaceC9131C);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (363 == i10) {
            mo29061p0(((Integer) obj).intValue());
            return true;
        }
        if (231 == i10) {
            mo29060o0(((Boolean) obj).booleanValue());
            return true;
        }
        if (451 == i10) {
            ((Boolean) obj).getClass();
            return true;
        }
        if (418 != i10) {
            return false;
        }
        mo29062q0((AbstractC9138H) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0034 A[PHI: r2
      0x0034: PHI (r2v1 long) = (r2v0 long), (r2v5 long) binds: [B:11:0x0022, B:17:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        synchronized (this) {
            j10 = this.f75361n0;
            this.f75361n0 = 0L;
        }
        int i11 = this.f75283k0;
        boolean z10 = this.f75284l0;
        AbstractC9138H<Integer> abstractC9138H = this.f75282j0;
        int iM19400d = 0;
        int i12 = (j10 & 144) != 0 ? -i11 : 0;
        long j11 = j10 & 160;
        if (j11 == 0) {
            i10 = 0;
        } else {
            if (j11 != 0) {
                j10 |= z10 ? 512L : 256L;
            }
            if (z10) {
                i10 = 0;
            } else {
                i10 = 2;
            }
        }
        long j12 = 136 & j10;
        if (j12 != 0) {
            iM19400d = C15557f1.m19400d(this.f31017d.getContext()) + ViewDataBinding.m11674e0(abstractC9138H != null ? abstractC9138H.getValue() : null);
        }
        if ((128 & j10) != 0) {
            this.f75272Z.mo28752o0(this.f31017d.getResources().getDimension(R.dimen.endMargin));
            this.f75272Z.mo28753p0(this.f31017d.getResources().getDimension(R.dimen.tooltip_symbol_height));
            this.f75272Z.mo28754q0(C0433a.m810f(this.f31017d.getContext(), R.drawable.bubbletip_collaboration));
            this.f75272Z.mo28755r0(Integer.valueOf(ViewDataBinding.m11677p(this.f31017d, R.color.label_color)));
            this.f75272Z.mo28756s0(this.f31017d.getResources().getDimension(R.dimen.tooltip_symbol_width));
            this.f75272Z.mo28757t0(true);
            this.f75272Z.mo28758u0(-1.0f);
            this.f75272Z.mo28759v0(this.f31017d.getResources().getDimension(R.dimen.tooltip_arrow_height));
            this.f75272Z.mo28760w0(this.f31017d.getResources().getString(R.string.tooltip_collaboration_playlist_description));
            this.f75272Z.setTitle(this.f31017d.getResources().getString(R.string.tooltip_collaboration_playlist_title));
            this.f75272Z.mo28751A0(true);
            this.f75277e0.mo28723q0(this.f31017d.getResources().getString(R.string.search));
            this.f75281i0.mo28721o0(true);
            this.f75281i0.mo28723q0(this.f31017d.getResources().getString(R.string.search));
        }
        if ((j10 & 144) != r4) {
            float f10 = i11;
            C2178f.m3554f(this.f75274b0, f10);
            C2178f.m3554f(this.f75280h0, f10);
            C21972G0.m28603A(this.f75280h0, i12, 0.0f);
        }
        if ((j10 & 160) != 0 && ViewDataBinding.f31006L >= 9) {
            this.f75280h0.setOverScrollMode(i10);
        }
        if (j12 != 0) {
            this.f75281i0.mo28722p0(iM19400d);
        }
        this.f75277e0.m11692m();
        this.f75360m0.m11692m();
        this.f75281i0.m11692m();
        this.f75272Z.m11692m();
    }

    @Override // p829q8.AbstractC22656tb
    /* JADX INFO: renamed from: o0 */
    public final void mo29060o0(boolean z10) {
        this.f75284l0 = z10;
        synchronized (this) {
            this.f75361n0 |= 32;
        }
        notifyPropertyChanged(C13449BR.isInUberHeader);
        m11684b0();
    }

    @Override // p829q8.AbstractC22656tb
    /* JADX INFO: renamed from: p0 */
    public final void mo29061p0(int i10) {
        this.f75283k0 = i10;
        synchronized (this) {
            this.f75361n0 |= 16;
        }
        notifyPropertyChanged(C13449BR.rootPaddingTop);
        m11684b0();
    }

    @Override // p829q8.AbstractC22656tb
    /* JADX INFO: renamed from: q0 */
    public final void mo29062q0(AbstractC9138H<Integer> abstractC9138H) {
        m11693m0(3, abstractC9138H);
        this.f75282j0 = abstractC9138H;
        synchronized (this) {
            this.f75361n0 |= 8;
        }
        notifyPropertyChanged(C13449BR.statusBarHeight);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f75361n0 != 0) {
                    return true;
                }
                return this.f75277e0.mo11696v() || this.f75360m0.mo11696v() || this.f75281i0.mo11696v() || this.f75272Z.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75361n0 = 128L;
        }
        this.f75277e0.mo11697x();
        this.f75360m0.mo11697x();
        this.f75281i0.mo11697x();
        this.f75272Z.mo11697x();
        m11684b0();
    }
}
