package p338q8;

import android.view.TextureView;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.player.PlayerTransitionImageView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Xf extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final View f71588X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final View f71589Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final View f71590Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final PlayerTransitionImageView f71591a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final TextureView f71592b0;

    public Xf(f fVar, View view, View view2, View view3, View view4, PlayerTransitionImageView playerTransitionImageView, TextureView textureView) {
        super(fVar, view, 0);
        this.f71588X = view2;
        this.f71589Y = view3;
        this.f71590Z = view4;
        this.f71591a0 = playerTransitionImageView;
        this.f71592b0 = textureView;
    }
}
