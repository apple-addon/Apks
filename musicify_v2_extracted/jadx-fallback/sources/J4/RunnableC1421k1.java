package J4;

/* JADX INFO: renamed from: J4.k1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1421k1 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8666b;

    public /* synthetic */ RunnableC1421k1(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f8665a = r2
            r0.f8666b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r5 = this;
            java.lang.Object r0 = r5.f8666b
            int r5 = r5.f8665a
            switch(r5) {
                case 0: goto L25;
                case 1: goto L1a;
                default: goto L7;
            }
        L7:
            com.google.android.material.search.e r0 = (com.google.android.material.search.e) r0
            r5 = 1
            android.animation.AnimatorSet r5 = r0.d(r5)
            com.google.android.material.search.a r1 = new com.google.android.material.search.a
            r1.<init>(r0)
            r5.addListener(r1)
            r5.start()
            return
        L1a:
            int r5 = com.apple.android.music.player.MediaPlaybackService.f46069U
            com.apple.android.music.player.MediaPlaybackService r0 = (com.apple.android.music.player.MediaPlaybackService) r0
            r0.stopSelf()
            r0.onDestroy()
            return
        L25:
            K4.d r5 = new K4.d
            J4.o1 r0 = (J4.C1441o1) r0
            J4.w4 r1 = r0.f8844c
            J4.w4$a r1 = r1.f9097a
            android.content.ComponentName r1 = r1.A()
            J4.o1$a r2 = new J4.o1$a
            r2.<init>(r0)
            J4.B r3 = r0.f8843b
            J4.B$b r3 = r3.f7996c
            android.os.Bundle r3 = r3.q0()
            android.content.Context r4 = r0.f8842a
            r5.<init>(r4, r1, r2, r3)
            r0.f8851j = r5
            java.lang.String r0 = "Connecting to a MediaBrowserService."
            C3.C1005x.b(r0)
            K4.d$f r5 = r5.f10537a
            android.media.browse.MediaBrowser r5 = r5.f10546b
            r5.connect()
            return
    }
}
