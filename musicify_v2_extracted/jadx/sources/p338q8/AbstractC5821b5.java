package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.player.PlayerTransitionImageView;
import com.apple.android.music.player.Y0;
import com.apple.android.music.player.e1;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: renamed from: q8.b5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5821b5 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ConstraintLayout f71902X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final FrameLayout f71903Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final ImageView f71904Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final ImageView f71905a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final CustomTextView f71906b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final CustomTextView f71907c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final AbstractC5926h8 f71908d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final AbstractC6122t2 f71909e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final MaterialCardView f71910f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final PlayerTransitionImageView f71911g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public e1 f71912h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public PlaybackItem f71913i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public CollectionItemView f71914j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public Y0 f71915k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public String f71916l0;

    public AbstractC5821b5(f fVar, View view, ConstraintLayout constraintLayout, FrameLayout frameLayout, ImageView imageView, ImageView imageView2, CustomTextView customTextView, CustomTextView customTextView2, AbstractC5926h8 abstractC5926h8, AbstractC6122t2 abstractC6122t2, MaterialCardView materialCardView, PlayerTransitionImageView playerTransitionImageView) {
        super(fVar, view, 5);
        this.f71902X = constraintLayout;
        this.f71903Y = frameLayout;
        this.f71904Z = imageView;
        this.f71905a0 = imageView2;
        this.f71906b0 = customTextView;
        this.f71907c0 = customTextView2;
        this.f71908d0 = abstractC5926h8;
        this.f71909e0 = abstractC6122t2;
        this.f71910f0 = materialCardView;
        this.f71911g0 = playerTransitionImageView;
    }
}
