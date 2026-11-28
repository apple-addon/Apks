package p829q8;

import android.content.res.ColorStateList;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.player.C13638Y0;
import com.apple.android.music.player.C13655e1;
import com.apple.android.music.player.NowPlayingContentView;

/* JADX INFO: renamed from: q8.V9 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC22235V9 extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final ImageView f73062X;

    /* JADX INFO: renamed from: Y */
    public final ImageView f73063Y;

    /* JADX INFO: renamed from: Z */
    public final ImageView f73064Z;

    /* JADX INFO: renamed from: a0 */
    public final CustomTextView f73065a0;

    /* JADX INFO: renamed from: b0 */
    public final ImageView f73066b0;

    /* JADX INFO: renamed from: c0 */
    public final ConstraintLayout f73067c0;

    /* JADX INFO: renamed from: d0 */
    public final View f73068d0;

    /* JADX INFO: renamed from: e0 */
    public final View f73069e0;

    /* JADX INFO: renamed from: f0 */
    public final CustomTextView f73070f0;

    /* JADX INFO: renamed from: g0 */
    public final FrameLayout f73071g0;

    /* JADX INFO: renamed from: h0 */
    public final CustomTextView f73072h0;

    /* JADX INFO: renamed from: i0 */
    public final ImageView f73073i0;

    /* JADX INFO: renamed from: j0 */
    public final ImageView f73074j0;

    /* JADX INFO: renamed from: k0 */
    public final NowPlayingContentView f73075k0;

    /* JADX INFO: renamed from: l0 */
    public final CardView f73076l0;

    /* JADX INFO: renamed from: m0 */
    public C13655e1 f73077m0;

    /* JADX INFO: renamed from: n0 */
    public PlaybackItem f73078n0;

    /* JADX INFO: renamed from: o0 */
    public CollectionItemView f73079o0;

    /* JADX INFO: renamed from: p0 */
    public C13638Y0 f73080p0;

    /* JADX INFO: renamed from: q0 */
    public String f73081q0;

    /* JADX INFO: renamed from: r0 */
    public String f73082r0;

    /* JADX INFO: renamed from: s0 */
    public Integer f73083s0;

    /* JADX INFO: renamed from: t0 */
    public Integer f73084t0;

    /* JADX INFO: renamed from: u0 */
    public ColorStateList f73085u0;

    public AbstractC22235V9(InterfaceC8877f interfaceC8877f, View view, ImageView imageView, ImageView imageView2, ImageView imageView3, CustomTextView customTextView, ImageView imageView4, ConstraintLayout constraintLayout, View view2, View view3, CustomTextView customTextView2, FrameLayout frameLayout, CustomTextView customTextView3, ImageView imageView5, ImageView imageView6, NowPlayingContentView nowPlayingContentView, CardView cardView) {
        super(interfaceC8877f, view, 3);
        this.f73062X = imageView;
        this.f73063Y = imageView2;
        this.f73064Z = imageView3;
        this.f73065a0 = customTextView;
        this.f73066b0 = imageView4;
        this.f73067c0 = constraintLayout;
        this.f73068d0 = view2;
        this.f73069e0 = view3;
        this.f73070f0 = customTextView2;
        this.f73071g0 = frameLayout;
        this.f73072h0 = customTextView3;
        this.f73073i0 = imageView5;
        this.f73074j0 = imageView6;
        this.f73075k0 = nowPlayingContentView;
        this.f73076l0 = cardView;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28808o0(CollectionItemView collectionItemView);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28809p0(PlaybackItem playbackItem);

    /* JADX INFO: renamed from: q0 */
    public abstract void mo28810q0(C13655e1 c13655e1);

    /* JADX INFO: renamed from: r0 */
    public abstract void mo28811r0(Integer num);

    /* JADX INFO: renamed from: s0 */
    public abstract void mo28812s0(String str);

    /* JADX INFO: renamed from: t0 */
    public abstract void mo28813t0(String str);

    /* JADX INFO: renamed from: u0 */
    public abstract void mo28814u0(C13638Y0 c13638y0);

    /* JADX INFO: renamed from: v0 */
    public abstract void mo28815v0(Integer num);

    /* JADX INFO: renamed from: w0 */
    public abstract void mo28816w0(ColorStateList colorStateList);
}
