package p338q8;

import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.FragmentContainerView;
import androidx.lifecycle.H;
import com.apple.android.music.common.views.CustomTextView;
import com.google.android.material.navigation.NavigationView;
import eightbitlab.com.blurview.BlurTarget;
import eightbitlab.com.blurview.BlurView;
import kotlin.Unit;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class S extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final BlurTarget f71047X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ComposeView f71048Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final BlurView f71049Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final ConstraintLayout f71050a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final DrawerLayout f71051b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final NavigationView f71052c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final View f71053d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final CustomTextView f71054e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final Toolbar f71055f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final FragmentContainerView f71056g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final ComposeView f71057h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public H<Integer> f71058i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public H<Integer> f71059j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public H<Float> f71060k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public H<Integer> f71061l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public H<String> f71062m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public H<Float> f71063n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public l<View, Unit> f71064o0;

    public S(f fVar, View view, BlurTarget blurTarget, ComposeView composeView, BlurView blurView, ConstraintLayout constraintLayout, DrawerLayout drawerLayout, NavigationView navigationView, View view2, CustomTextView customTextView, Toolbar toolbar, FragmentContainerView fragmentContainerView, ComposeView composeView2) {
        super(fVar, view, 6);
        this.f71047X = blurTarget;
        this.f71048Y = composeView;
        this.f71049Z = blurView;
        this.f71050a0 = constraintLayout;
        this.f71051b0 = drawerLayout;
        this.f71052c0 = navigationView;
        this.f71053d0 = view2;
        this.f71054e0 = customTextView;
        this.f71055f0 = toolbar;
        this.f71056g0 = fragmentContainerView;
        this.f71057h0 = composeView2;
    }

    public abstract void o0(H<Float> h3);

    public abstract void p0(H<String> h3);

    public abstract void q0(H<Integer> h3);

    public abstract void r0(H<Float> h3);

    public abstract void s0(l<View, Unit> lVar);

    public abstract void t0(H<Integer> h3);

    public abstract void u0(H<Integer> h3);
}
