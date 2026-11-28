package p829q8;

import android.view.SurfaceView;
import android.view.View;
import androidx.compose.p555ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.media3.p556ui.SubtitleView;

/* JADX INFO: renamed from: q8.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC21971G extends ViewDataBinding {

    /* JADX INFO: renamed from: X */
    public final ConstraintLayout f71671X;

    /* JADX INFO: renamed from: Y */
    public final ComposeView f71672Y;

    /* JADX INFO: renamed from: Z */
    public final SubtitleView f71673Z;

    /* JADX INFO: renamed from: a0 */
    public final ConstraintLayout f71674a0;

    /* JADX INFO: renamed from: b0 */
    public final SurfaceView f71675b0;

    /* JADX INFO: renamed from: c0 */
    public boolean f71676c0;

    /* JADX INFO: renamed from: d0 */
    public String f71677d0;

    /* JADX INFO: renamed from: e0 */
    public boolean f71678e0;

    public AbstractC21971G(InterfaceC8877f interfaceC8877f, View view, ConstraintLayout constraintLayout, ComposeView composeView, SubtitleView subtitleView, ConstraintLayout constraintLayout2, SurfaceView surfaceView) {
        super(interfaceC8877f, view, 0);
        this.f71671X = constraintLayout;
        this.f71672Y = composeView;
        this.f71673Z = subtitleView;
        this.f71674a0 = constraintLayout2;
        this.f71675b0 = surfaceView;
    }

    /* JADX INFO: renamed from: o0 */
    public abstract void mo28601o0(String str);

    /* JADX INFO: renamed from: p0 */
    public abstract void mo28602p0(boolean z10);
}
