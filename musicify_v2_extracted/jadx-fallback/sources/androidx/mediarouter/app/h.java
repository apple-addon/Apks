package androidx.mediarouter.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h implements android.view.animation.Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.mediarouter.app.i f32194a;

    public h(androidx.mediarouter.app.i r1) {
            r0 = this;
            r0.<init>()
            r0.f32194a = r1
            return
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(android.view.animation.Animation r1) {
            r0 = this;
            androidx.mediarouter.app.i r0 = r0.f32194a
            r1 = 1
            r0.j(r1)
            return
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(android.view.animation.Animation r1) {
            r0 = this;
            return
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(android.view.animation.Animation r1) {
            r0 = this;
            return
    }
}
