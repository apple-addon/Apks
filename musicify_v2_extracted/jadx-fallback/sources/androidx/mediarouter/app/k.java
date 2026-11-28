package androidx.mediarouter.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k implements android.view.animation.Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.mediarouter.app.i f32281a;

    public k(androidx.mediarouter.app.i r1) {
            r0 = this;
            r0.<init>()
            r0.f32281a = r1
            return
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(android.view.animation.Animation r1) {
            r0 = this;
            return
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(android.view.animation.Animation r1) {
            r0 = this;
            return
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(android.view.animation.Animation r5) {
            r4 = this;
            androidx.mediarouter.app.i r4 = r4.f32281a
            androidx.mediarouter.app.OverlayListView r5 = r4.f32231g0
            java.util.ArrayList r0 = r5.f32142a
            java.util.Iterator r0 = r0.iterator()
        La:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L24
            java.lang.Object r1 = r0.next()
            androidx.mediarouter.app.OverlayListView$a r1 = (androidx.mediarouter.app.OverlayListView.a) r1
            boolean r2 = r1.f32152j
            if (r2 != 0) goto La
            long r2 = r5.getDrawingTime()
            r1.f32151i = r2
            r2 = 1
            r1.f32152j = r2
            goto La
        L24:
            androidx.mediarouter.app.OverlayListView r5 = r4.f32231g0
            androidx.mediarouter.app.i$a r0 = r4.f32216Q0
            int r4 = r4.f32206J0
            long r1 = (long) r4
            r5.postDelayed(r0, r1)
            return
    }
}
