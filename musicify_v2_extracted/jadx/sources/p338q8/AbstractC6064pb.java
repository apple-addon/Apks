package p338q8;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.MinimalSeekBar;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout;
import com.apple.android.music.player.Y0;
import com.apple.android.music.player.e1;

/* JADX INFO: renamed from: q8.pb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6064pb extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ImageView f73201X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final CustomTextView f73202Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final LinearLayout f73203Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final CustomTextView f73204a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final FullWidthAlphaGradientFlexboxLayout f73205b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final CustomTextView f73206c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final MinimalSeekBar f73207d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final LinearLayout f73208e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final CustomTextView f73209f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public Y0 f73210g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public e1 f73211h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public Float f73212i0;

    public AbstractC6064pb(f fVar, View view, ImageView imageView, CustomTextView customTextView, LinearLayout linearLayout, CustomTextView customTextView2, FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout, CustomTextView customTextView3, MinimalSeekBar minimalSeekBar, LinearLayout linearLayout2, CustomTextView customTextView4) {
        super(fVar, view, 1);
        this.f73201X = imageView;
        this.f73202Y = customTextView;
        this.f73203Z = linearLayout;
        this.f73204a0 = customTextView2;
        this.f73205b0 = fullWidthAlphaGradientFlexboxLayout;
        this.f73206c0 = customTextView3;
        this.f73207d0 = minimalSeekBar;
        this.f73208e0 = linearLayout2;
        this.f73209f0 = customTextView4;
    }

    public abstract void o0(e1 e1Var);

    public abstract void p0(Float f10);

    public abstract void q0(Y0 y10);
}
