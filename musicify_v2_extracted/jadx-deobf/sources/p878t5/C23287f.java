package p878t5;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* JADX INFO: renamed from: t5.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23287f extends Animation {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SwipeRefreshLayout f77844a;

    public C23287f(SwipeRefreshLayout swipeRefreshLayout) {
        this.f77844a = swipeRefreshLayout;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f10, Transformation transformation) {
        this.f77844a.setAnimationProgress(1.0f - f10);
    }
}
