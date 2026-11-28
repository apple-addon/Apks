package p829q8;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import com.apple.android.music.model.CollectionItemView;
import java.util.List;

/* JADX INFO: renamed from: q8.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22418g extends ViewDataBinding {

    /* JADX INFO: renamed from: i0 */
    public static final /* synthetic */ int f74097i0 = 0;

    /* JADX INFO: renamed from: X */
    public final LinearLayout f74098X;

    /* JADX INFO: renamed from: Y */
    public final LinearLayout f74099Y;

    /* JADX INFO: renamed from: Z */
    public final AbstractC22070Ld f74100Z;

    /* JADX INFO: renamed from: a0 */
    public final AbstractC22070Ld f74101a0;

    /* JADX INFO: renamed from: b0 */
    public final ImageView f74102b0;

    /* JADX INFO: renamed from: c0 */
    public final CoordinatorLayout f74103c0;

    /* JADX INFO: renamed from: d0 */
    public final ExclusiveViewPoolEpoxyRecyclerView f74104d0;

    /* JADX INFO: renamed from: e0 */
    public final View f74105e0;

    /* JADX INFO: renamed from: f0 */
    public List<CollectionItemView> f74106f0;

    /* JADX INFO: renamed from: g0 */
    public int f74107g0;

    /* JADX INFO: renamed from: h0 */
    public InterfaceC11571R0 f74108h0;

    public AbstractC22418g(InterfaceC8877f interfaceC8877f, View view, LinearLayout linearLayout, LinearLayout linearLayout2, AbstractC22070Ld abstractC22070Ld, AbstractC22070Ld abstractC22070Ld2, ImageView imageView, CoordinatorLayout coordinatorLayout, ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView, View view2) {
        super(interfaceC8877f, view, 4);
        this.f74098X = linearLayout;
        this.f74099Y = linearLayout2;
        this.f74100Z = abstractC22070Ld;
        this.f74101a0 = abstractC22070Ld2;
        this.f74102b0 = imageView;
        this.f74103c0 = coordinatorLayout;
        this.f74104d0 = exclusiveViewPoolEpoxyRecyclerView;
        this.f74105e0 = view2;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28911o0(InterfaceC11571R0 interfaceC11571R0);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28912p0(List<CollectionItemView> list);

    /* JADX INFO: renamed from: q0 */
    public abstract void mo28913q0(int i10);
}
