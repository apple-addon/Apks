package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.Carousel;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.player.LyricsBackgroundLayerView;
import com.apple.android.music.player.PlayerTransitionImageView;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: renamed from: q8.w5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22701w5 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final CoordinatorLayout f75450X;

    /* JADX INFO: renamed from: Y */
    public final FrameLayout f75451Y;

    /* JADX INFO: renamed from: Z */
    public final View f75452Z;

    /* JADX INFO: renamed from: a0 */
    public final LyricsBackgroundLayerView f75453a0;

    /* JADX INFO: renamed from: b0 */
    public final CustomTextView f75454b0;

    /* JADX INFO: renamed from: c0 */
    public final View f75455c0;

    /* JADX INFO: renamed from: d0 */
    public final View f75456d0;

    /* JADX INFO: renamed from: e0 */
    public final CustomTextView f75457e0;

    /* JADX INFO: renamed from: f0 */
    public final View f75458f0;

    /* JADX INFO: renamed from: g0 */
    public final ScrollInterceptingEpoxyRecyclerView f75459g0;

    /* JADX INFO: renamed from: h0 */
    public final MaterialCardView f75460h0;

    /* JADX INFO: renamed from: i0 */
    public final CustomTextView f75461i0;

    /* JADX INFO: renamed from: j0 */
    public final Carousel f75462j0;

    /* JADX INFO: renamed from: k0 */
    public final EpoxyRecyclerView f75463k0;

    /* JADX INFO: renamed from: l0 */
    public final PlayerTransitionImageView f75464l0;

    /* JADX INFO: renamed from: m0 */
    public final View f75465m0;

    /* JADX INFO: renamed from: n0 */
    public CollectionItemView f75466n0;

    /* JADX INFO: renamed from: o0 */
    public int f75467o0;

    /* JADX INFO: renamed from: p0 */
    public int f75468p0;

    /* JADX INFO: renamed from: q0 */
    public int f75469q0;

    public AbstractC22701w5(InterfaceC8877f interfaceC8877f, View view, CoordinatorLayout coordinatorLayout, FrameLayout frameLayout, View view2, LyricsBackgroundLayerView lyricsBackgroundLayerView, CustomTextView customTextView, View view3, View view4, CustomTextView customTextView2, View view5, ScrollInterceptingEpoxyRecyclerView scrollInterceptingEpoxyRecyclerView, MaterialCardView materialCardView, CustomTextView customTextView3, Carousel carousel, EpoxyRecyclerView epoxyRecyclerView, PlayerTransitionImageView playerTransitionImageView, View view6) {
        super(interfaceC8877f, view, 1);
        this.f75450X = coordinatorLayout;
        this.f75451Y = frameLayout;
        this.f75452Z = view2;
        this.f75453a0 = lyricsBackgroundLayerView;
        this.f75454b0 = customTextView;
        this.f75455c0 = view3;
        this.f75456d0 = view4;
        this.f75457e0 = customTextView2;
        this.f75458f0 = view5;
        this.f75459g0 = scrollInterceptingEpoxyRecyclerView;
        this.f75460h0 = materialCardView;
        this.f75461i0 = customTextView3;
        this.f75462j0 = carousel;
        this.f75463k0 = epoxyRecyclerView;
        this.f75464l0 = playerTransitionImageView;
        this.f75465m0 = view6;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo29071o0(int i10);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo29072p0(CollectionItemView collectionItemView);

    /* JADX INFO: renamed from: q0 */
    public abstract void mo29073q0(int i10);

    /* JADX INFO: renamed from: r0 */
    public abstract void mo29074r0(int i10);
}
