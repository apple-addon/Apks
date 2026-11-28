package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.TrackActionButton;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.model.BaseShow;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class P9 extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ImageView f70827X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final TintableImageView f70828Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final FrameLayout f70829Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final TrackActionButton f70830a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public BaseShow f70831b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public R0 f70832c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f70833d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f70834e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f70835f0;

    public P9(f fVar, View view, ImageView imageView, TintableImageView tintableImageView, FrameLayout frameLayout, TrackActionButton trackActionButton) {
        super(fVar, view, 1);
        this.f70827X = imageView;
        this.f70828Y = tintableImageView;
        this.f70829Z = frameLayout;
        this.f70830a0 = trackActionButton;
    }
}
