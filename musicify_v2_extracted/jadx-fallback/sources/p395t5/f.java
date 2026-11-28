package p395t5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends android.view.animation.Animation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.swiperefreshlayout.widget.SwipeRefreshLayout f76099a;

    public f(androidx.swiperefreshlayout.widget.SwipeRefreshLayout r1) {
            r0 = this;
            r0.f76099a = r1
            r0.<init>()
            return
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float r1, android.view.animation.Transformation r2) {
            r0 = this;
            r2 = 1065353216(0x3f800000, float:1.0)
            float r2 = r2 - r1
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r0 = r0.f76099a
            r0.setAnimationProgress(r2)
            return
    }
}
