package p338q8;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;

/* JADX INFO: renamed from: q8.u5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6142u5 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CoordinatorLayout f73611X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ScrollInterceptingEpoxyRecyclerView f73612Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final View f73613Z;

    public AbstractC6142u5(f fVar, View view, CoordinatorLayout coordinatorLayout, ScrollInterceptingEpoxyRecyclerView scrollInterceptingEpoxyRecyclerView, View view2) {
        super(fVar, view, 0);
        this.f73611X = coordinatorLayout;
        this.f73612Y = scrollInterceptingEpoxyRecyclerView;
        this.f73613Z = view2;
    }
}
