package p338q8;

import android.view.TextureView;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.player.PlayerTransitionImageView;
import com.apple.android.music.player.e1;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: renamed from: q8.d8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5858d8 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ImageView f72147X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ImageView f72148Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomTextView f72149Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final CustomTextView f72150a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final MaterialCardView f72151b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final LinearLayout f72152c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final PlayerTransitionImageView f72153d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final TextureView f72154e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public e1 f72155f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public PlaybackItem f72156g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public CollectionItemView f72157h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public String f72158i0;

    public AbstractC5858d8(f fVar, View view, ImageView imageView, ImageView imageView2, CustomTextView customTextView, CustomTextView customTextView2, MaterialCardView materialCardView, LinearLayout linearLayout, PlayerTransitionImageView playerTransitionImageView, TextureView textureView) {
        super(fVar, view, 2);
        this.f72147X = imageView;
        this.f72148Y = imageView2;
        this.f72149Z = customTextView;
        this.f72150a0 = customTextView2;
        this.f72151b0 = materialCardView;
        this.f72152c0 = linearLayout;
        this.f72153d0 = playerTransitionImageView;
        this.f72154e0 = textureView;
    }

    public abstract void o0(CollectionItemView collectionItemView);

    public abstract void p0(PlaybackItem playbackItem);

    public abstract void q0(e1 e1Var);

    public abstract void setArtistId(String str);
}
