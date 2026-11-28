package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.player.C13638Y0;
import com.apple.android.music.player.C13655e1;
import com.apple.android.music.player.PlayerTransitionImageView;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: renamed from: q8.b5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22334b5 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final ConstraintLayout f73610X;

    /* JADX INFO: renamed from: Y */
    public final FrameLayout f73611Y;

    /* JADX INFO: renamed from: Z */
    public final ImageView f73612Z;

    /* JADX INFO: renamed from: a0 */
    public final ImageView f73613a0;

    /* JADX INFO: renamed from: b0 */
    public final CustomTextView f73614b0;

    /* JADX INFO: renamed from: c0 */
    public final CustomTextView f73615c0;

    /* JADX INFO: renamed from: d0 */
    public final AbstractC22445h8 f73616d0;

    /* JADX INFO: renamed from: e0 */
    public final AbstractC22647t2 f73617e0;

    /* JADX INFO: renamed from: f0 */
    public final MaterialCardView f73618f0;

    /* JADX INFO: renamed from: g0 */
    public final PlayerTransitionImageView f73619g0;

    /* JADX INFO: renamed from: h0 */
    public C13655e1 f73620h0;

    /* JADX INFO: renamed from: i0 */
    public PlaybackItem f73621i0;

    /* JADX INFO: renamed from: j0 */
    public CollectionItemView f73622j0;

    /* JADX INFO: renamed from: k0 */
    public C13638Y0 f73623k0;

    /* JADX INFO: renamed from: l0 */
    public String f73624l0;

    public AbstractC22334b5(InterfaceC8877f interfaceC8877f, View view, ConstraintLayout constraintLayout, FrameLayout frameLayout, ImageView imageView, ImageView imageView2, CustomTextView customTextView, CustomTextView customTextView2, AbstractC22445h8 abstractC22445h8, AbstractC22647t2 abstractC22647t2, MaterialCardView materialCardView, PlayerTransitionImageView playerTransitionImageView) {
        super(interfaceC8877f, view, 5);
        this.f73610X = constraintLayout;
        this.f73611Y = frameLayout;
        this.f73612Z = imageView;
        this.f73613a0 = imageView2;
        this.f73614b0 = customTextView;
        this.f73615c0 = customTextView2;
        this.f73616d0 = abstractC22445h8;
        this.f73617e0 = abstractC22647t2;
        this.f73618f0 = materialCardView;
        this.f73619g0 = playerTransitionImageView;
    }
}
