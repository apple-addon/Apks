package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.p555ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC9138H;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import com.apple.android.music.library.FastScroller;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import eightbitlab.com.blurview.BlurTarget;

/* JADX INFO: renamed from: q8.tb */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22656tb extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final BlurTarget f75270X;

    /* JADX INFO: renamed from: Y */
    public final ConstraintLayout f75271Y;

    /* JADX INFO: renamed from: Z */
    public final AbstractC22192T0 f75272Z;

    /* JADX INFO: renamed from: a0 */
    public final CollapsingToolbarLayout f75273a0;

    /* JADX INFO: renamed from: b0 */
    public final AppBarLayout f75274b0;

    /* JADX INFO: renamed from: c0 */
    public final FastScroller f75275c0;

    /* JADX INFO: renamed from: d0 */
    public final ComposeView f75276d0;

    /* JADX INFO: renamed from: e0 */
    public final AbstractC22159R1 f75277e0;

    /* JADX INFO: renamed from: f0 */
    public final CoordinatorLayout f75278f0;

    /* JADX INFO: renamed from: g0 */
    public final FrameLayout f75279g0;

    /* JADX INFO: renamed from: h0 */
    public final ExclusiveViewPoolEpoxyRecyclerView f75280h0;

    /* JADX INFO: renamed from: i0 */
    public final AbstractC22159R1 f75281i0;

    /* JADX INFO: renamed from: j0 */
    public AbstractC9138H<Integer> f75282j0;

    /* JADX INFO: renamed from: k0 */
    public int f75283k0;

    /* JADX INFO: renamed from: l0 */
    public boolean f75284l0;

    public AbstractC22656tb(InterfaceC8877f interfaceC8877f, View view, BlurTarget blurTarget, ConstraintLayout constraintLayout, AbstractC22192T0 abstractC22192T0, CollapsingToolbarLayout collapsingToolbarLayout, AppBarLayout appBarLayout, FastScroller fastScroller, ComposeView composeView, AbstractC22159R1 abstractC22159R1, CoordinatorLayout coordinatorLayout, FrameLayout frameLayout, ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView, AbstractC22159R1 abstractC22159R2) {
        super(interfaceC8877f, view, 4);
        this.f75270X = blurTarget;
        this.f75271Y = constraintLayout;
        this.f75272Z = abstractC22192T0;
        this.f75273a0 = collapsingToolbarLayout;
        this.f75274b0 = appBarLayout;
        this.f75275c0 = fastScroller;
        this.f75276d0 = composeView;
        this.f75277e0 = abstractC22159R1;
        this.f75278f0 = coordinatorLayout;
        this.f75279g0 = frameLayout;
        this.f75280h0 = exclusiveViewPoolEpoxyRecyclerView;
        this.f75281i0 = abstractC22159R2;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo29060o0(boolean z10);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo29061p0(int i10);

    /* JADX INFO: renamed from: q0 */
    public abstract void mo29062q0(AbstractC9138H<Integer> abstractC9138H);
}
