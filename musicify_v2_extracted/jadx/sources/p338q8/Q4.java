package p338q8;

import android.content.res.ColorStateList;
import android.view.View;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.fragment.app.FragmentContainerView;
import androidx.lifecycle.H;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import eightbitlab.com.blurview.BlurTarget;
import eightbitlab.com.blurview.BlurView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Q4 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final BlurTarget f70865X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final BlurView f70866Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final BottomNavigationView f70867Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final ConstraintLayout f70868a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final BlurView f70869b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final CoordinatorLayout f70870c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final FragmentContainerView f70871d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final ComposeView f70872e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final BlurView f70873f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final ComposeView f70874g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public H<Integer> f70875h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public H<Integer> f70876i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public H<Integer> f70877j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public ColorStateList f70878k0;

    public Q4(f fVar, View view, BlurTarget blurTarget, BlurView blurView, BottomNavigationView bottomNavigationView, ConstraintLayout constraintLayout, BlurView blurView2, CoordinatorLayout coordinatorLayout, FragmentContainerView fragmentContainerView, ComposeView composeView, BlurView blurView3, ComposeView composeView2) {
        super(fVar, view, 3);
        this.f70865X = blurTarget;
        this.f70866Y = blurView;
        this.f70867Z = bottomNavigationView;
        this.f70868a0 = constraintLayout;
        this.f70869b0 = blurView2;
        this.f70870c0 = coordinatorLayout;
        this.f70871d0 = fragmentContainerView;
        this.f70872e0 = composeView;
        this.f70873f0 = blurView3;
        this.f70874g0 = composeView2;
    }

    public abstract void o0(ColorStateList colorStateList);

    public abstract void p0(H<Integer> h3);

    public abstract void q0(H<Integer> h3);

    public abstract void r0(H<Integer> h3);
}
