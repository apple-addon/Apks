package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.apple.android.music.common.recyclerview.SafeRecyclerView;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.library.FastScroller;

/* JADX INFO: renamed from: q8.A2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC21872A2 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final AbstractC22517l8 f71236X;

    /* JADX INFO: renamed from: Y */
    public final View f71237Y;

    /* JADX INFO: renamed from: Z */
    public final FrameLayout f71238Z;

    /* JADX INFO: renamed from: a0 */
    public final FastScroller f71239a0;

    /* JADX INFO: renamed from: b0 */
    public final SafeRecyclerView f71240b0;

    /* JADX INFO: renamed from: c0 */
    public final SwipeRefreshLayout f71241c0;

    /* JADX INFO: renamed from: d0 */
    public final Loader f71242d0;

    /* JADX INFO: renamed from: e0 */
    public boolean f71243e0;

    public AbstractC21872A2(InterfaceC8877f interfaceC8877f, View view, AbstractC22517l8 abstractC22517l8, View view2, FrameLayout frameLayout, FastScroller fastScroller, SafeRecyclerView safeRecyclerView, SwipeRefreshLayout swipeRefreshLayout, Loader loader) {
        super(interfaceC8877f, view, 1);
        this.f71236X = abstractC22517l8;
        this.f71237Y = view2;
        this.f71238Z = frameLayout;
        this.f71239a0 = fastScroller;
        this.f71240b0 = safeRecyclerView;
        this.f71241c0 = swipeRefreshLayout;
        this.f71242d0 = loader;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28562o0(boolean z10);
}
