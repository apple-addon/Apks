package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.TrackActionButton;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.model.BaseShow;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class X7 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final CustomImageView f71531X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ImageView f71532Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final TintableImageView f71533Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final FrameLayout f71534a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final TrackActionButton f71535b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public BaseShow f71536c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public R0 f71537d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f71538e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f71539f0;

    public X7(f fVar, View view, CustomImageView customImageView, ImageView imageView, TintableImageView tintableImageView, FrameLayout frameLayout, TrackActionButton trackActionButton) {
        super(fVar, view, 1);
        this.f71531X = customImageView;
        this.f71532Y = imageView;
        this.f71533Z = tintableImageView;
        this.f71534a0 = frameLayout;
        this.f71535b0 = trackActionButton;
    }
}
