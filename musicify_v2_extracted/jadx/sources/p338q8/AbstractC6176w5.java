package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.airbnb.epoxy.Carousel;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.player.LyricsBackgroundLayerView;
import com.apple.android.music.player.PlayerTransitionImageView;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: renamed from: q8.w5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6176w5 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CoordinatorLayout f73742X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final FrameLayout f73743Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final View f73744Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final LyricsBackgroundLayerView f73745a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final CustomTextView f73746b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final View f73747c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final View f73748d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final CustomTextView f73749e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final View f73750f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final ScrollInterceptingEpoxyRecyclerView f73751g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final MaterialCardView f73752h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final CustomTextView f73753i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final Carousel f73754j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final EpoxyRecyclerView f73755k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final PlayerTransitionImageView f73756l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final View f73757m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public CollectionItemView f73758n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f73759o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f73760p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f73761q0;

    public AbstractC6176w5(f fVar, View view, CoordinatorLayout coordinatorLayout, FrameLayout frameLayout, View view2, LyricsBackgroundLayerView lyricsBackgroundLayerView, CustomTextView customTextView, View view3, View view4, CustomTextView customTextView2, View view5, ScrollInterceptingEpoxyRecyclerView scrollInterceptingEpoxyRecyclerView, MaterialCardView materialCardView, CustomTextView customTextView3, Carousel carousel, EpoxyRecyclerView epoxyRecyclerView, PlayerTransitionImageView playerTransitionImageView, View view6) {
        super(fVar, view, 1);
        this.f73742X = coordinatorLayout;
        this.f73743Y = frameLayout;
        this.f73744Z = view2;
        this.f73745a0 = lyricsBackgroundLayerView;
        this.f73746b0 = customTextView;
        this.f73747c0 = view3;
        this.f73748d0 = view4;
        this.f73749e0 = customTextView2;
        this.f73750f0 = view5;
        this.f73751g0 = scrollInterceptingEpoxyRecyclerView;
        this.f73752h0 = materialCardView;
        this.f73753i0 = customTextView3;
        this.f73754j0 = carousel;
        this.f73755k0 = epoxyRecyclerView;
        this.f73756l0 = playerTransitionImageView;
        this.f73757m0 = view6;
    }

    public abstract void o0(int i10);

    public abstract void p0(CollectionItemView collectionItemView);

    public abstract void q0(int i10);

    public abstract void r0(int i10);
}
