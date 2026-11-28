package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.lifecycle.H;
import com.apple.android.music.common.views.DialogFrameLayout;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class V extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final AbstractC6220yf f71286X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ComposeView f71287Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CoordinatorLayout f71288Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final DialogFrameLayout f71289a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final FrameLayout f71290b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public H<Integer> f71291c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public H<Integer> f71292d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public String f71293e0;

    public V(f fVar, View view, AbstractC6220yf abstractC6220yf, ComposeView composeView, CoordinatorLayout coordinatorLayout, DialogFrameLayout dialogFrameLayout, FrameLayout frameLayout) {
        super(fVar, view, 3);
        this.f71286X = abstractC6220yf;
        this.f71287Y = composeView;
        this.f71288Z = coordinatorLayout;
        this.f71289a0 = dialogFrameLayout;
        this.f71290b0 = frameLayout;
    }

    public abstract void o0(H<Integer> h3);

    public abstract void p0(H<Integer> h3);
}
