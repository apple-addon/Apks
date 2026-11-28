package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.lifecycle.H;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.CollapsingToolbarLayout;

/* JADX INFO: renamed from: q8.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5850d0 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CollapsingToolbarLayout f72098X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CoordinatorLayout f72099Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final FrameLayout f72100Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final RecyclerView f72101a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final Wc f72102b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public H<Integer> f72103c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f72104d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public String f72105e0;

    public AbstractC5850d0(f fVar, View view, CollapsingToolbarLayout collapsingToolbarLayout, CoordinatorLayout coordinatorLayout, FrameLayout frameLayout, RecyclerView recyclerView, Wc wc2) {
        super(fVar, view, 2);
        this.f72098X = collapsingToolbarLayout;
        this.f72099Y = coordinatorLayout;
        this.f72100Z = frameLayout;
        this.f72101a0 = recyclerView;
        this.f72102b0 = wc2;
    }

    public abstract void o0(int i10);

    public abstract void p0(H<Integer> h3);

    public abstract void setTitle(String str);
}
