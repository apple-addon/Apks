package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;
import com.apple.android.music.common.views.Loader;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class F4 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final Loader f69912X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final FrameLayout f69913Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final ScrollInterceptingEpoxyRecyclerView f69914Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final SwipeRefreshLayout f69915a0;

    public F4(f fVar, View view, Loader loader, FrameLayout frameLayout, ScrollInterceptingEpoxyRecyclerView scrollInterceptingEpoxyRecyclerView, SwipeRefreshLayout swipeRefreshLayout) {
        super(fVar, view, 0);
        this.f69912X = loader;
        this.f69913Y = frameLayout;
        this.f69914Z = scrollInterceptingEpoxyRecyclerView;
        this.f69915a0 = swipeRefreshLayout;
    }
}
