package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;
import com.apple.android.music.common.views.Loader;

/* JADX INFO: renamed from: q8.F4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC21959F4 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final Loader f71620X;

    /* JADX INFO: renamed from: Y */
    public final FrameLayout f71621Y;

    /* JADX INFO: renamed from: Z */
    public final ScrollInterceptingEpoxyRecyclerView f71622Z;

    /* JADX INFO: renamed from: a0 */
    public final SwipeRefreshLayout f71623a0;

    public AbstractC21959F4(InterfaceC8877f interfaceC8877f, View view, Loader loader, FrameLayout frameLayout, ScrollInterceptingEpoxyRecyclerView scrollInterceptingEpoxyRecyclerView, SwipeRefreshLayout swipeRefreshLayout) {
        super(interfaceC8877f, view, 0);
        this.f71620X = loader;
        this.f71621Y = frameLayout;
        this.f71622Z = scrollInterceptingEpoxyRecyclerView;
        this.f71623a0 = swipeRefreshLayout;
    }
}
