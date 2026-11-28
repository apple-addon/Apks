package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.apple.android.music.common.recyclerview.SafeRecyclerView;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.library.FastScroller;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class A2 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final AbstractC5993l8 f69528X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final View f69529Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final FrameLayout f69530Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final FastScroller f69531a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final SafeRecyclerView f69532b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final SwipeRefreshLayout f69533c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final Loader f69534d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f69535e0;

    public A2(f fVar, View view, AbstractC5993l8 abstractC5993l8, View view2, FrameLayout frameLayout, FastScroller fastScroller, SafeRecyclerView safeRecyclerView, SwipeRefreshLayout swipeRefreshLayout, Loader loader) {
        super(fVar, view, 1);
        this.f69528X = abstractC5993l8;
        this.f69529Y = view2;
        this.f69530Z = frameLayout;
        this.f69531a0 = fastScroller;
        this.f69532b0 = safeRecyclerView;
        this.f69533c0 = swipeRefreshLayout;
        this.f69534d0 = loader;
    }

    public abstract void o0(boolean z10);
}
