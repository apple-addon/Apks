package p338q8;

import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Monogram;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.player.PlayerTransitionImageView;
import com.apple.android.music.player.Y0;
import com.apple.android.music.player.e1;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: renamed from: q8.la, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5995la extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final FrameLayout f72877X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final PlayerTransitionImageView f72878Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomTextView f72879Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final ConstraintLayout f72880a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final View f72881b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final R0 f72882c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final Aa f72883d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final FrameLayout f72884e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final ImageButton f72885f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final MaterialCardView f72886g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final ImageView f72887h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final ImageView f72888i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final Monogram f72889j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final ConstraintLayout f72890k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final AbstractC6122t2 f72891l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final CustomImageView f72892m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final CustomTextView f72893n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final CustomTextView f72894o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final TextureView f72895p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public e1 f72896q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public PlaybackItem f72897r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public CollectionItemView f72898s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public Y0 f72899t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public String f72900u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public String f72901v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public String f72902w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public String f72903x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int f72904y0;

    public AbstractC5995la(f fVar, View view, FrameLayout frameLayout, PlayerTransitionImageView playerTransitionImageView, CustomTextView customTextView, ConstraintLayout constraintLayout, View view2, R0 r10, Aa aa2, FrameLayout frameLayout2, ImageButton imageButton, MaterialCardView materialCardView, ImageView imageView, ImageView imageView2, Monogram monogram, ConstraintLayout constraintLayout2, AbstractC6122t2 abstractC6122t2, CustomImageView customImageView, CustomTextView customTextView2, CustomTextView customTextView3, TextureView textureView) {
        super(fVar, view, 7);
        this.f72877X = frameLayout;
        this.f72878Y = playerTransitionImageView;
        this.f72879Z = customTextView;
        this.f72880a0 = constraintLayout;
        this.f72881b0 = view2;
        this.f72882c0 = r10;
        this.f72883d0 = aa2;
        this.f72884e0 = frameLayout2;
        this.f72885f0 = imageButton;
        this.f72886g0 = materialCardView;
        this.f72887h0 = imageView;
        this.f72888i0 = imageView2;
        this.f72889j0 = monogram;
        this.f72890k0 = constraintLayout2;
        this.f72891l0 = abstractC6122t2;
        this.f72892m0 = customImageView;
        this.f72893n0 = customTextView2;
        this.f72894o0 = customTextView3;
        this.f72895p0 = textureView;
    }

    public abstract void o0(CollectionItemView collectionItemView);

    public abstract void p0(PlaybackItem playbackItem);

    public abstract void q0(e1 e1Var);

    public abstract void r0(Y0 y10);

    public abstract void s0(String str);

    public abstract void setArtistId(String str);

    public abstract void t0(String str);

    public abstract void u0(int i10);

    public abstract void v0(String str);
}
