package p829q8;

import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.common.views.AlphaGradientFrameLayout;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.VocalAttenuationControl;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.player.C13638Y0;
import com.apple.android.music.player.C13655e1;
import com.apple.android.music.player.PlayerTransitionImageView;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: renamed from: q8.X4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22264X4 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final ConstraintLayout f73206X;

    /* JADX INFO: renamed from: Y */
    public final FrameLayout f73207Y;

    /* JADX INFO: renamed from: Z */
    public final View f73208Z;

    /* JADX INFO: renamed from: a0 */
    public final ImageView f73209a0;

    /* JADX INFO: renamed from: b0 */
    public final ImageView f73210b0;

    /* JADX INFO: renamed from: c0 */
    public final FrameLayout f73211c0;

    /* JADX INFO: renamed from: d0 */
    public final RecyclerView f73212d0;

    /* JADX INFO: renamed from: e0 */
    public final MaterialCardView f73213e0;

    /* JADX INFO: renamed from: f0 */
    public final CustomTextView f73214f0;

    /* JADX INFO: renamed from: g0 */
    public final CustomTextView f73215g0;

    /* JADX INFO: renamed from: h0 */
    public final CustomTextView f73216h0;

    /* JADX INFO: renamed from: i0 */
    public final AbstractC22647t2 f73217i0;

    /* JADX INFO: renamed from: j0 */
    public final AlphaGradientFrameLayout f73218j0;

    /* JADX INFO: renamed from: k0 */
    public final Guideline f73219k0;

    /* JADX INFO: renamed from: l0 */
    public final LinearLayout f73220l0;

    /* JADX INFO: renamed from: m0 */
    public final PlayerTransitionImageView f73221m0;

    /* JADX INFO: renamed from: n0 */
    public final AbstractC22192T0 f73222n0;

    /* JADX INFO: renamed from: o0 */
    public final ImageView f73223o0;

    /* JADX INFO: renamed from: p0 */
    public final AbstractC22192T0 f73224p0;

    /* JADX INFO: renamed from: q0 */
    public final TextureView f73225q0;

    /* JADX INFO: renamed from: r0 */
    public final VocalAttenuationControl f73226r0;

    /* JADX INFO: renamed from: s0 */
    public final View f73227s0;

    /* JADX INFO: renamed from: t0 */
    public C13655e1 f73228t0;

    /* JADX INFO: renamed from: u0 */
    public PlaybackItem f73229u0;

    /* JADX INFO: renamed from: v0 */
    public CollectionItemView f73230v0;

    /* JADX INFO: renamed from: w0 */
    public C13638Y0 f73231w0;

    /* JADX INFO: renamed from: x0 */
    public String f73232x0;

    public AbstractC22264X4(InterfaceC8877f interfaceC8877f, View view, ConstraintLayout constraintLayout, FrameLayout frameLayout, View view2, ImageView imageView, ImageView imageView2, FrameLayout frameLayout2, RecyclerView recyclerView, MaterialCardView materialCardView, CustomTextView customTextView, CustomTextView customTextView2, CustomTextView customTextView3, AbstractC22647t2 abstractC22647t2, AlphaGradientFrameLayout alphaGradientFrameLayout, Guideline guideline, LinearLayout linearLayout, PlayerTransitionImageView playerTransitionImageView, AbstractC22192T0 abstractC22192T0, ImageView imageView3, AbstractC22192T0 abstractC22192T1, TextureView textureView, VocalAttenuationControl vocalAttenuationControl, View view3) {
        super(interfaceC8877f, view, 6);
        this.f73206X = constraintLayout;
        this.f73207Y = frameLayout;
        this.f73208Z = view2;
        this.f73209a0 = imageView;
        this.f73210b0 = imageView2;
        this.f73211c0 = frameLayout2;
        this.f73212d0 = recyclerView;
        this.f73213e0 = materialCardView;
        this.f73214f0 = customTextView;
        this.f73215g0 = customTextView2;
        this.f73216h0 = customTextView3;
        this.f73217i0 = abstractC22647t2;
        this.f73218j0 = alphaGradientFrameLayout;
        this.f73219k0 = guideline;
        this.f73220l0 = linearLayout;
        this.f73221m0 = playerTransitionImageView;
        this.f73222n0 = abstractC22192T0;
        this.f73223o0 = imageView3;
        this.f73224p0 = abstractC22192T1;
        this.f73225q0 = textureView;
        this.f73226r0 = vocalAttenuationControl;
        this.f73227s0 = view3;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28844o0(CollectionItemView collectionItemView);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28845p0(PlaybackItem playbackItem);

    /* JADX INFO: renamed from: q0 */
    public abstract void mo28846q0(C13655e1 c13655e1);

    /* JADX INFO: renamed from: r0 */
    public abstract void mo28847r0(C13638Y0 c13638y0);

    public abstract void setArtistId(String str);
}
