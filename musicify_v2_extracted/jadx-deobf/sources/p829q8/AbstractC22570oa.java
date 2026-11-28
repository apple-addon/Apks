package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.common.views.AlphaGradientFrameLayout;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.player.C13638Y0;
import com.apple.android.music.player.C13655e1;

/* JADX INFO: renamed from: q8.oa */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22570oa extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final ConstraintLayout f74842X;

    /* JADX INFO: renamed from: Y */
    public final FrameLayout f74843Y;

    /* JADX INFO: renamed from: Z */
    public final AbstractC22373d8 f74844Z;

    /* JADX INFO: renamed from: a0 */
    public final AbstractC22445h8 f74845a0;

    /* JADX INFO: renamed from: b0 */
    public final AbstractC22647t2 f74846b0;

    /* JADX INFO: renamed from: c0 */
    public final RecyclerView f74847c0;

    /* JADX INFO: renamed from: d0 */
    public final AlphaGradientFrameLayout f74848d0;

    /* JADX INFO: renamed from: e0 */
    public final FrameLayout f74849e0;

    /* JADX INFO: renamed from: f0 */
    public final FrameLayout f74850f0;

    /* JADX INFO: renamed from: g0 */
    public C13655e1 f74851g0;

    /* JADX INFO: renamed from: h0 */
    public PlaybackItem f74852h0;

    /* JADX INFO: renamed from: i0 */
    public CollectionItemView f74853i0;

    /* JADX INFO: renamed from: j0 */
    public C13638Y0 f74854j0;

    /* JADX INFO: renamed from: k0 */
    public String f74855k0;

    public AbstractC22570oa(InterfaceC8877f interfaceC8877f, View view, ConstraintLayout constraintLayout, FrameLayout frameLayout, AbstractC22373d8 abstractC22373d8, AbstractC22445h8 abstractC22445h8, AbstractC22647t2 abstractC22647t2, RecyclerView recyclerView, AlphaGradientFrameLayout alphaGradientFrameLayout, FrameLayout frameLayout2, FrameLayout frameLayout3) {
        super(interfaceC8877f, view, 6);
        this.f74842X = constraintLayout;
        this.f74843Y = frameLayout;
        this.f74844Z = abstractC22373d8;
        this.f74845a0 = abstractC22445h8;
        this.f74846b0 = abstractC22647t2;
        this.f74847c0 = recyclerView;
        this.f74848d0 = alphaGradientFrameLayout;
        this.f74849e0 = frameLayout2;
        this.f74850f0 = frameLayout3;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo29010o0(CollectionItemView collectionItemView);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo29011p0(PlaybackItem playbackItem);

    /* JADX INFO: renamed from: q0 */
    public abstract void mo29012q0(C13655e1 c13655e1);

    /* JADX INFO: renamed from: r0 */
    public abstract void mo29013r0(C13638Y0 c13638y0);

    public abstract void setArtistId(String str);
}
