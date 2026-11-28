package p338q8;

import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.common.views.AlphaGradientFrameLayout;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.VocalAttenuationControl;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.player.PlayerTransitionImageView;
import com.apple.android.music.player.Y0;
import com.apple.android.music.player.e1;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class X4 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ConstraintLayout f71498X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final FrameLayout f71499Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final View f71500Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final ImageView f71501a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final ImageView f71502b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final FrameLayout f71503c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final RecyclerView f71504d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final MaterialCardView f71505e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final CustomTextView f71506f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final CustomTextView f71507g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final CustomTextView f71508h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final AbstractC6122t2 f71509i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final AlphaGradientFrameLayout f71510j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final Guideline f71511k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final LinearLayout f71512l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final PlayerTransitionImageView f71513m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final T0 f71514n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final ImageView f71515o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final T0 f71516p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final TextureView f71517q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final VocalAttenuationControl f71518r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final View f71519s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public e1 f71520t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public PlaybackItem f71521u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public CollectionItemView f71522v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public Y0 f71523w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public String f71524x0;

    public X4(f fVar, View view, ConstraintLayout constraintLayout, FrameLayout frameLayout, View view2, ImageView imageView, ImageView imageView2, FrameLayout frameLayout2, RecyclerView recyclerView, MaterialCardView materialCardView, CustomTextView customTextView, CustomTextView customTextView2, CustomTextView customTextView3, AbstractC6122t2 abstractC6122t2, AlphaGradientFrameLayout alphaGradientFrameLayout, Guideline guideline, LinearLayout linearLayout, PlayerTransitionImageView playerTransitionImageView, T0 t9, ImageView imageView3, T0 t10, TextureView textureView, VocalAttenuationControl vocalAttenuationControl, View view3) {
        super(fVar, view, 6);
        this.f71498X = constraintLayout;
        this.f71499Y = frameLayout;
        this.f71500Z = view2;
        this.f71501a0 = imageView;
        this.f71502b0 = imageView2;
        this.f71503c0 = frameLayout2;
        this.f71504d0 = recyclerView;
        this.f71505e0 = materialCardView;
        this.f71506f0 = customTextView;
        this.f71507g0 = customTextView2;
        this.f71508h0 = customTextView3;
        this.f71509i0 = abstractC6122t2;
        this.f71510j0 = alphaGradientFrameLayout;
        this.f71511k0 = guideline;
        this.f71512l0 = linearLayout;
        this.f71513m0 = playerTransitionImageView;
        this.f71514n0 = t9;
        this.f71515o0 = imageView3;
        this.f71516p0 = t10;
        this.f71517q0 = textureView;
        this.f71518r0 = vocalAttenuationControl;
        this.f71519s0 = view3;
    }

    public abstract void o0(CollectionItemView collectionItemView);

    public abstract void p0(PlaybackItem playbackItem);

    public abstract void q0(e1 e1Var);

    public abstract void r0(Y0 y10);

    public abstract void setArtistId(String str);
}
