package Gf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements android.animation.ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5409b;

    public /* synthetic */ d(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f5408a = r2
            r0.f5409b = r1
            r0.<init>()
            return
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(android.animation.ValueAnimator r2) {
            r1 = this;
            int r0 = r1.f5408a
            java.lang.Object r1 = r1.f5409b
            switch(r0) {
                case 0: goto Ld;
                default: goto L7;
            }
        L7:
            android.view.View[] r1 = (android.view.View[]) r1
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.p(r1, r2)
            return
        Ld:
            Gf.g r1 = (Gf.g) r1
            r1.getClass()
            java.lang.Object r2 = r2.getAnimatedValue()
            java.lang.Float r2 = (java.lang.Float) r2
            float r2 = r2.floatValue()
            com.google.android.material.internal.CheckableImageButton r1 = r1.f5448d
            r1.setScaleX(r2)
            r1.setScaleY(r2)
            return
    }
}
