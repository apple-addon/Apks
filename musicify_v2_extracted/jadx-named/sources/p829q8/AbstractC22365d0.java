package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC9138H;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.CollapsingToolbarLayout;

/* JADX INFO: renamed from: q8.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22365d0 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final CollapsingToolbarLayout f73806X;

    /* JADX INFO: renamed from: Y */
    public final CoordinatorLayout f73807Y;

    /* JADX INFO: renamed from: Z */
    public final FrameLayout f73808Z;

    /* JADX INFO: renamed from: a0 */
    public final RecyclerView f73809a0;

    /* JADX INFO: renamed from: b0 */
    public final AbstractC22255Wc f73810b0;

    /* JADX INFO: renamed from: c0 */
    public AbstractC9138H<Integer> f73811c0;

    /* JADX INFO: renamed from: d0 */
    public int f73812d0;

    /* JADX INFO: renamed from: e0 */
    public String f73813e0;

    public AbstractC22365d0(InterfaceC8877f interfaceC8877f, View view, CollapsingToolbarLayout collapsingToolbarLayout, CoordinatorLayout coordinatorLayout, FrameLayout frameLayout, RecyclerView recyclerView, AbstractC22255Wc abstractC22255Wc) {
        super(interfaceC8877f, view, 2);
        this.f73806X = collapsingToolbarLayout;
        this.f73807Y = coordinatorLayout;
        this.f73808Z = frameLayout;
        this.f73809a0 = recyclerView;
        this.f73810b0 = abstractC22255Wc;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28862o0(int i10);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28863p0(AbstractC9138H<Integer> abstractC9138H);

    public abstract void setTitle(String str);
}
