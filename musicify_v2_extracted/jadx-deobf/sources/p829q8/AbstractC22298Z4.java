package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ViewSwitcher;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC9138H;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.player.C13638Y0;
import com.apple.android.music.player.C13655e1;
import com.apple.android.music.player.LyricsBackgroundLayerView;

/* JADX INFO: renamed from: q8.Z4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22298Z4 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final LyricsBackgroundLayerView f73395X;

    /* JADX INFO: renamed from: Y */
    public final Guideline f73396Y;

    /* JADX INFO: renamed from: Z */
    public final Guideline f73397Z;

    /* JADX INFO: renamed from: a0 */
    public final AbstractC22235V9 f73398a0;

    /* JADX INFO: renamed from: b0 */
    public final AbstractC22275Xf f73399b0;

    /* JADX INFO: renamed from: c0 */
    public final AbstractC22275Xf f73400c0;

    /* JADX INFO: renamed from: d0 */
    public final ViewSwitcher f73401d0;

    /* JADX INFO: renamed from: e0 */
    public final View f73402e0;

    /* JADX INFO: renamed from: f0 */
    public final FrameLayout f73403f0;

    /* JADX INFO: renamed from: g0 */
    public final ConstraintLayout f73404g0;

    /* JADX INFO: renamed from: h0 */
    public AbstractC9138H<Integer> f73405h0;

    /* JADX INFO: renamed from: i0 */
    public AbstractC9138H<Integer> f73406i0;

    /* JADX INFO: renamed from: j0 */
    public C13655e1 f73407j0;

    /* JADX INFO: renamed from: k0 */
    public PlaybackItem f73408k0;

    /* JADX INFO: renamed from: l0 */
    public CollectionItemView f73409l0;

    /* JADX INFO: renamed from: m0 */
    public C13638Y0 f73410m0;

    public AbstractC22298Z4(InterfaceC8877f interfaceC8877f, View view, LyricsBackgroundLayerView lyricsBackgroundLayerView, Guideline guideline, Guideline guideline2, AbstractC22235V9 abstractC22235V9, AbstractC22275Xf abstractC22275Xf, AbstractC22275Xf abstractC22275Xf2, ViewSwitcher viewSwitcher, View view2, FrameLayout frameLayout, ConstraintLayout constraintLayout) {
        super(interfaceC8877f, view, 8);
        this.f73395X = lyricsBackgroundLayerView;
        this.f73396Y = guideline;
        this.f73397Z = guideline2;
        this.f73398a0 = abstractC22235V9;
        this.f73399b0 = abstractC22275Xf;
        this.f73400c0 = abstractC22275Xf2;
        this.f73401d0 = viewSwitcher;
        this.f73402e0 = view2;
        this.f73403f0 = frameLayout;
        this.f73404g0 = constraintLayout;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28850o0(CollectionItemView collectionItemView);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28851p0(PlaybackItem playbackItem);

    /* JADX INFO: renamed from: q0 */
    public abstract void mo28852q0(C13655e1 c13655e1);

    /* JADX INFO: renamed from: r0 */
    public abstract void mo28853r0(AbstractC9138H<Integer> abstractC9138H);

    /* JADX INFO: renamed from: s0 */
    public abstract void mo28854s0(C13638Y0 c13638y0);

    /* JADX INFO: renamed from: t0 */
    public abstract void mo28855t0(AbstractC9138H<Integer> abstractC9138H);
}
