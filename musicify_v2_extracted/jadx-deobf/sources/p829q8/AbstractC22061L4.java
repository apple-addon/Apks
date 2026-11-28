package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.p555ui.platform.ComposeView;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;
import eightbitlab.com.blurview.BlurTarget;

/* JADX INFO: renamed from: q8.L4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22061L4 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final BlurTarget f72123X;

    /* JADX INFO: renamed from: Y */
    public final ComposeView f72124Y;

    /* JADX INFO: renamed from: Z */
    public final FrameLayout f72125Z;

    /* JADX INFO: renamed from: a0 */
    public final ScrollInterceptingEpoxyRecyclerView f72126a0;

    /* JADX INFO: renamed from: b0 */
    public final SwipeRefreshLayout f72127b0;

    public AbstractC22061L4(InterfaceC8877f interfaceC8877f, View view, BlurTarget blurTarget, ComposeView composeView, FrameLayout frameLayout, ScrollInterceptingEpoxyRecyclerView scrollInterceptingEpoxyRecyclerView, SwipeRefreshLayout swipeRefreshLayout) {
        super(interfaceC8877f, view, 0);
        this.f72123X = blurTarget;
        this.f72124Y = composeView;
        this.f72125Z = frameLayout;
        this.f72126a0 = scrollInterceptingEpoxyRecyclerView;
        this.f72127b0 = swipeRefreshLayout;
    }
}
