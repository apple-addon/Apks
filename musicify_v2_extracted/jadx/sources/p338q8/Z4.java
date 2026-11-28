package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ViewSwitcher;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.lifecycle.H;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.player.LyricsBackgroundLayerView;
import com.apple.android.music.player.Y0;
import com.apple.android.music.player.e1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Z4 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final LyricsBackgroundLayerView f71687X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final Guideline f71688Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final Guideline f71689Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final V9 f71690a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final Xf f71691b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final Xf f71692c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final ViewSwitcher f71693d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final View f71694e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final FrameLayout f71695f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final ConstraintLayout f71696g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public H<Integer> f71697h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public H<Integer> f71698i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public e1 f71699j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public PlaybackItem f71700k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public CollectionItemView f71701l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public Y0 f71702m0;

    public Z4(f fVar, View view, LyricsBackgroundLayerView lyricsBackgroundLayerView, Guideline guideline, Guideline guideline2, V9 v9, Xf xf2, Xf xf3, ViewSwitcher viewSwitcher, View view2, FrameLayout frameLayout, ConstraintLayout constraintLayout) {
        super(fVar, view, 8);
        this.f71687X = lyricsBackgroundLayerView;
        this.f71688Y = guideline;
        this.f71689Z = guideline2;
        this.f71690a0 = v9;
        this.f71691b0 = xf2;
        this.f71692c0 = xf3;
        this.f71693d0 = viewSwitcher;
        this.f71694e0 = view2;
        this.f71695f0 = frameLayout;
        this.f71696g0 = constraintLayout;
    }

    public abstract void o0(CollectionItemView collectionItemView);

    public abstract void p0(PlaybackItem playbackItem);

    public abstract void q0(e1 e1Var);

    public abstract void r0(H<Integer> h3);

    public abstract void s0(Y0 y10);

    public abstract void t0(H<Integer> h3);
}
