package p338q8;

import android.content.res.ColorStateList;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.player.NowPlayingContentView;
import com.apple.android.music.player.Y0;
import com.apple.android.music.player.e1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class V9 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ImageView f71354X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ImageView f71355Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final ImageView f71356Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final CustomTextView f71357a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final ImageView f71358b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final ConstraintLayout f71359c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final View f71360d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final View f71361e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final CustomTextView f71362f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final FrameLayout f71363g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final CustomTextView f71364h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final ImageView f71365i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final ImageView f71366j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final NowPlayingContentView f71367k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final CardView f71368l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public e1 f71369m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public PlaybackItem f71370n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public CollectionItemView f71371o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public Y0 f71372p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public String f71373q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public String f71374r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public Integer f71375s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public Integer f71376t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public ColorStateList f71377u0;

    public V9(f fVar, View view, ImageView imageView, ImageView imageView2, ImageView imageView3, CustomTextView customTextView, ImageView imageView4, ConstraintLayout constraintLayout, View view2, View view3, CustomTextView customTextView2, FrameLayout frameLayout, CustomTextView customTextView3, ImageView imageView5, ImageView imageView6, NowPlayingContentView nowPlayingContentView, CardView cardView) {
        super(fVar, view, 3);
        this.f71354X = imageView;
        this.f71355Y = imageView2;
        this.f71356Z = imageView3;
        this.f71357a0 = customTextView;
        this.f71358b0 = imageView4;
        this.f71359c0 = constraintLayout;
        this.f71360d0 = view2;
        this.f71361e0 = view3;
        this.f71362f0 = customTextView2;
        this.f71363g0 = frameLayout;
        this.f71364h0 = customTextView3;
        this.f71365i0 = imageView5;
        this.f71366j0 = imageView6;
        this.f71367k0 = nowPlayingContentView;
        this.f71368l0 = cardView;
    }

    public abstract void o0(CollectionItemView collectionItemView);

    public abstract void p0(PlaybackItem playbackItem);

    public abstract void q0(e1 e1Var);

    public abstract void r0(Integer num);

    public abstract void s0(String str);

    public abstract void t0(String str);

    public abstract void u0(Y0 y10);

    public abstract void v0(Integer num);

    public abstract void w0(ColorStateList colorStateList);
}
