package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.lifecycle.H;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import com.apple.android.music.library.FastScroller;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import eightbitlab.com.blurview.BlurTarget;

/* JADX INFO: renamed from: q8.tb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6131tb extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final BlurTarget f73562X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ConstraintLayout f73563Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final T0 f73564Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final CollapsingToolbarLayout f73565a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final AppBarLayout f73566b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final FastScroller f73567c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final ComposeView f73568d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final R1 f73569e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final CoordinatorLayout f73570f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final FrameLayout f73571g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final ExclusiveViewPoolEpoxyRecyclerView f73572h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final R1 f73573i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public H<Integer> f73574j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f73575k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f73576l0;

    public AbstractC6131tb(f fVar, View view, BlurTarget blurTarget, ConstraintLayout constraintLayout, T0 t9, CollapsingToolbarLayout collapsingToolbarLayout, AppBarLayout appBarLayout, FastScroller fastScroller, ComposeView composeView, R1 r10, CoordinatorLayout coordinatorLayout, FrameLayout frameLayout, ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView, R1 r11) {
        super(fVar, view, 4);
        this.f73562X = blurTarget;
        this.f73563Y = constraintLayout;
        this.f73564Z = t9;
        this.f73565a0 = collapsingToolbarLayout;
        this.f73566b0 = appBarLayout;
        this.f73567c0 = fastScroller;
        this.f73568d0 = composeView;
        this.f73569e0 = r10;
        this.f73570f0 = coordinatorLayout;
        this.f73571g0 = frameLayout;
        this.f73572h0 = exclusiveViewPoolEpoxyRecyclerView;
        this.f73573i0 = r11;
    }

    public abstract void o0(boolean z10);

    public abstract void p0(int i10);

    public abstract void q0(H<Integer> h3);
}
