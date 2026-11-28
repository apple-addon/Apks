package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;
import eightbitlab.com.blurview.BlurTarget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class L4 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final BlurTarget f70415X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ComposeView f70416Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final FrameLayout f70417Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final ScrollInterceptingEpoxyRecyclerView f70418a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final SwipeRefreshLayout f70419b0;

    public L4(f fVar, View view, BlurTarget blurTarget, ComposeView composeView, FrameLayout frameLayout, ScrollInterceptingEpoxyRecyclerView scrollInterceptingEpoxyRecyclerView, SwipeRefreshLayout swipeRefreshLayout) {
        super(fVar, view, 0);
        this.f70415X = blurTarget;
        this.f70416Y = composeView;
        this.f70417Z = frameLayout;
        this.f70418a0 = scrollInterceptingEpoxyRecyclerView;
        this.f70419b0 = swipeRefreshLayout;
    }
}
