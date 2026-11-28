package p829q8;

import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Monogram;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.player.C13638Y0;
import com.apple.android.music.player.C13655e1;
import com.apple.android.music.player.PlayerTransitionImageView;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: renamed from: q8.la */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22519la extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final FrameLayout f74585X;

    /* JADX INFO: renamed from: Y */
    public final PlayerTransitionImageView f74586Y;

    /* JADX INFO: renamed from: Z */
    public final CustomTextView f74587Z;

    /* JADX INFO: renamed from: a0 */
    public final ConstraintLayout f74588a0;

    /* JADX INFO: renamed from: b0 */
    public final View f74589b0;

    /* JADX INFO: renamed from: c0 */
    public final AbstractC22158R0 f74590c0;

    /* JADX INFO: renamed from: d0 */
    public final AbstractC21880Aa f74591d0;

    /* JADX INFO: renamed from: e0 */
    public final FrameLayout f74592e0;

    /* JADX INFO: renamed from: f0 */
    public final ImageButton f74593f0;

    /* JADX INFO: renamed from: g0 */
    public final MaterialCardView f74594g0;

    /* JADX INFO: renamed from: h0 */
    public final ImageView f74595h0;

    /* JADX INFO: renamed from: i0 */
    public final ImageView f74596i0;

    /* JADX INFO: renamed from: j0 */
    public final Monogram f74597j0;

    /* JADX INFO: renamed from: k0 */
    public final ConstraintLayout f74598k0;

    /* JADX INFO: renamed from: l0 */
    public final AbstractC22647t2 f74599l0;

    /* JADX INFO: renamed from: m0 */
    public final CustomImageView f74600m0;

    /* JADX INFO: renamed from: n0 */
    public final CustomTextView f74601n0;

    /* JADX INFO: renamed from: o0 */
    public final CustomTextView f74602o0;

    /* JADX INFO: renamed from: p0 */
    public final TextureView f74603p0;

    /* JADX INFO: renamed from: q0 */
    public C13655e1 f74604q0;

    /* JADX INFO: renamed from: r0 */
    public PlaybackItem f74605r0;

    /* JADX INFO: renamed from: s0 */
    public CollectionItemView f74606s0;

    /* JADX INFO: renamed from: t0 */
    public C13638Y0 f74607t0;

    /* JADX INFO: renamed from: u0 */
    public String f74608u0;

    /* JADX INFO: renamed from: v0 */
    public String f74609v0;

    /* JADX INFO: renamed from: w0 */
    public String f74610w0;

    /* JADX INFO: renamed from: x0 */
    public String f74611x0;

    /* JADX INFO: renamed from: y0 */
    public int f74612y0;

    public AbstractC22519la(InterfaceC8877f interfaceC8877f, View view, FrameLayout frameLayout, PlayerTransitionImageView playerTransitionImageView, CustomTextView customTextView, ConstraintLayout constraintLayout, View view2, AbstractC22158R0 abstractC22158R0, AbstractC21880Aa abstractC21880Aa, FrameLayout frameLayout2, ImageButton imageButton, MaterialCardView materialCardView, ImageView imageView, ImageView imageView2, Monogram monogram, ConstraintLayout constraintLayout2, AbstractC22647t2 abstractC22647t2, CustomImageView customImageView, CustomTextView customTextView2, CustomTextView customTextView3, TextureView textureView) {
        super(interfaceC8877f, view, 7);
        this.f74585X = frameLayout;
        this.f74586Y = playerTransitionImageView;
        this.f74587Z = customTextView;
        this.f74588a0 = constraintLayout;
        this.f74589b0 = view2;
        this.f74590c0 = abstractC22158R0;
        this.f74591d0 = abstractC21880Aa;
        this.f74592e0 = frameLayout2;
        this.f74593f0 = imageButton;
        this.f74594g0 = materialCardView;
        this.f74595h0 = imageView;
        this.f74596i0 = imageView2;
        this.f74597j0 = monogram;
        this.f74598k0 = constraintLayout2;
        this.f74599l0 = abstractC22647t2;
        this.f74600m0 = customImageView;
        this.f74601n0 = customTextView2;
        this.f74602o0 = customTextView3;
        this.f74603p0 = textureView;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28972o0(CollectionItemView collectionItemView);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28973p0(PlaybackItem playbackItem);

    /* JADX INFO: renamed from: q0 */
    public abstract void mo28974q0(C13655e1 c13655e1);

    /* JADX INFO: renamed from: r0 */
    public abstract void mo28975r0(C13638Y0 c13638y0);

    /* JADX INFO: renamed from: s0 */
    public abstract void mo28976s0(String str);

    public abstract void setArtistId(String str);

    /* JADX INFO: renamed from: t0 */
    public abstract void mo28977t0(String str);

    /* JADX INFO: renamed from: u0 */
    public abstract void mo28978u0(int i10);

    /* JADX INFO: renamed from: v0 */
    public abstract void mo28979v0(String str);
}
