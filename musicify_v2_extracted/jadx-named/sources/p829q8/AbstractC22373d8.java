package p829q8;

import android.view.TextureView;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.player.C13655e1;
import com.apple.android.music.player.PlayerTransitionImageView;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: renamed from: q8.d8 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22373d8 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final ImageView f73855X;

    /* JADX INFO: renamed from: Y */
    public final ImageView f73856Y;

    /* JADX INFO: renamed from: Z */
    public final CustomTextView f73857Z;

    /* JADX INFO: renamed from: a0 */
    public final CustomTextView f73858a0;

    /* JADX INFO: renamed from: b0 */
    public final MaterialCardView f73859b0;

    /* JADX INFO: renamed from: c0 */
    public final LinearLayout f73860c0;

    /* JADX INFO: renamed from: d0 */
    public final PlayerTransitionImageView f73861d0;

    /* JADX INFO: renamed from: e0 */
    public final TextureView f73862e0;

    /* JADX INFO: renamed from: f0 */
    public C13655e1 f73863f0;

    /* JADX INFO: renamed from: g0 */
    public PlaybackItem f73864g0;

    /* JADX INFO: renamed from: h0 */
    public CollectionItemView f73865h0;

    /* JADX INFO: renamed from: i0 */
    public String f73866i0;

    public AbstractC22373d8(InterfaceC8877f interfaceC8877f, View view, ImageView imageView, ImageView imageView2, CustomTextView customTextView, CustomTextView customTextView2, MaterialCardView materialCardView, LinearLayout linearLayout, PlayerTransitionImageView playerTransitionImageView, TextureView textureView) {
        super(interfaceC8877f, view, 2);
        this.f73855X = imageView;
        this.f73856Y = imageView2;
        this.f73857Z = customTextView;
        this.f73858a0 = customTextView2;
        this.f73859b0 = materialCardView;
        this.f73860c0 = linearLayout;
        this.f73861d0 = playerTransitionImageView;
        this.f73862e0 = textureView;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28875o0(CollectionItemView collectionItemView);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28876p0(PlaybackItem playbackItem);

    /* JADX INFO: renamed from: q0 */
    public abstract void mo28877q0(C13655e1 c13655e1);

    public abstract void setArtistId(String str);
}
