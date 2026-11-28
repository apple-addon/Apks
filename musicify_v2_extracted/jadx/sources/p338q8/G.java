package p338q8;

import android.view.SurfaceView;
import android.view.View;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.media3.ui.SubtitleView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class G extends ViewDataBinding {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final ConstraintLayout f69963X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final ComposeView f69964Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final SubtitleView f69965Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final ConstraintLayout f69966a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final SurfaceView f69967b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f69968c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public String f69969d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f69970e0;

    public G(f fVar, View view, ConstraintLayout constraintLayout, ComposeView composeView, SubtitleView subtitleView, ConstraintLayout constraintLayout2, SurfaceView surfaceView) {
        super(fVar, view, 0);
        this.f69963X = constraintLayout;
        this.f69964Y = composeView;
        this.f69965Z = subtitleView;
        this.f69966a0 = constraintLayout2;
        this.f69967b0 = surfaceView;
    }

    public abstract void o0(String str);

    public abstract void p0(boolean z10);
}
