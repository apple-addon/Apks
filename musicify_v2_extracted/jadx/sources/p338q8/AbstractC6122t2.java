package p338q8;

import android.content.res.ColorStateList;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.player.Y0;
import com.apple.android.music.player.e1;
import com.apple.android.music.player.mediarouter.cast.CustomMediaRouteButton;

/* JADX INFO: renamed from: q8.t2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6122t2 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ImageView f73509X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final AbstractC6030nb f73510Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomMediaRouteButton f73511Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final TintableImageView f73512a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final CustomTextView f73513b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final ImageView f73514c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final ImageView f73515d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final ImageView f73516e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final TintableImageView f73517f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final CustomTextView f73518g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final AbstractC6064pb f73519h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final LinearLayout f73520i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final ImageView f73521j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public e1 f73522k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public PlaybackItem f73523l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public CollectionItemView f73524m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public Y0 f73525n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public ColorStateList f73526o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public ColorStateList f73527p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public Integer f73528q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public Integer f73529r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public Boolean f73530s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public View.OnClickListener f73531t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public String f73532u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public String f73533v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public String f73534w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public Float f73535x0;

    public AbstractC6122t2(f fVar, View view, ImageView imageView, AbstractC6030nb abstractC6030nb, CustomMediaRouteButton customMediaRouteButton, TintableImageView tintableImageView, CustomTextView customTextView, ImageView imageView2, ImageView imageView3, ImageView imageView4, TintableImageView tintableImageView2, CustomTextView customTextView2, AbstractC6064pb abstractC6064pb, LinearLayout linearLayout, ImageView imageView5) {
        super(fVar, view, 5);
        this.f73509X = imageView;
        this.f73510Y = abstractC6030nb;
        this.f73511Z = customMediaRouteButton;
        this.f73512a0 = tintableImageView;
        this.f73513b0 = customTextView;
        this.f73514c0 = imageView2;
        this.f73515d0 = imageView3;
        this.f73516e0 = imageView4;
        this.f73517f0 = tintableImageView2;
        this.f73518g0 = customTextView2;
        this.f73519h0 = abstractC6064pb;
        this.f73520i0 = linearLayout;
        this.f73521j0 = imageView5;
    }

    public abstract void o0(CollectionItemView collectionItemView);

    public abstract void p0(PlaybackItem playbackItem);

    public abstract void q0(e1 e1Var);

    public abstract void r0(Boolean bool);

    public abstract void s0(View.OnClickListener onClickListener);

    public abstract void t0(String str);

    public abstract void u0(String str);

    public abstract void v0(String str);

    public abstract void w0(Y0 y10);

    public abstract void x0(Float f10);
}
