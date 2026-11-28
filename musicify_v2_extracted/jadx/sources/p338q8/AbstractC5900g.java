package p338q8;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import com.apple.android.music.model.CollectionItemView;
import java.util.List;

/* JADX INFO: renamed from: q8.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5900g extends ViewDataBinding {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final /* synthetic */ int f72389i0 = 0;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final LinearLayout f72390X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final LinearLayout f72391Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final Ld f72392Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final Ld f72393a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final ImageView f72394b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final CoordinatorLayout f72395c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final ExclusiveViewPoolEpoxyRecyclerView f72396d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final View f72397e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public List<CollectionItemView> f72398f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f72399g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public R0 f72400h0;

    public AbstractC5900g(f fVar, View view, LinearLayout linearLayout, LinearLayout linearLayout2, Ld ld, Ld ld2, ImageView imageView, CoordinatorLayout coordinatorLayout, ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView, View view2) {
        super(fVar, view, 4);
        this.f72390X = linearLayout;
        this.f72391Y = linearLayout2;
        this.f72392Z = ld;
        this.f72393a0 = ld2;
        this.f72394b0 = imageView;
        this.f72395c0 = coordinatorLayout;
        this.f72396d0 = exclusiveViewPoolEpoxyRecyclerView;
        this.f72397e0 = view2;
    }

    public abstract void o0(R0 r10);

    public abstract void p0(List<CollectionItemView> list);

    public abstract void q0(int i10);
}
