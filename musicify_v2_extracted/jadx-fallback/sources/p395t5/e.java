package p395t5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends android.view.animation.Animation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.swiperefreshlayout.widget.SwipeRefreshLayout f76098a;

    public e(androidx.swiperefreshlayout.widget.SwipeRefreshLayout r1) {
            r0 = this;
            r0.f76098a = r1
            r0.<init>()
            return
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float r1, android.view.animation.Transformation r2) {
            r0 = this;
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r0 = r0.f76098a
            r0.setAnimationProgress(r1)
            return
    }
}
