package p878t5;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* JADX INFO: renamed from: t5.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23286e extends Animation {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SwipeRefreshLayout f77843a;

    public C23286e(SwipeRefreshLayout swipeRefreshLayout) {
        this.f77843a = swipeRefreshLayout;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f10, Transformation transformation) {
        this.f77843a.setAnimationProgress(f10);
    }
}
