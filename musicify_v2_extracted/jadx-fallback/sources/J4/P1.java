package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class P1 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8224c;

    public /* synthetic */ P1(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f8222a = r2
            r0.f8223b = r1
            r0.f8224c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            java.lang.Object r0 = r3.f8224c
            java.lang.Object r1 = r3.f8223b
            int r3 = r3.f8222a
            switch(r3) {
                case 0: goto L44;
                case 1: goto L31;
                case 2: goto L25;
                case 3: goto L1b;
                case 4: goto L13;
                default: goto L9;
            }
        L9:
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            vg.u r1 = (p443vg.u) r1
            java.lang.String r0 = (java.lang.String) r0
            r1.c(r0, r3)
            return
        L13:
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient r1 = (com.apple.android.music.player.mediarouter.cast.CastRemoteClient) r1
            com.apple.android.music.playback.queue.MediaQueueItemsFactory$MediaQueueItems r0 = (com.apple.android.music.playback.queue.MediaQueueItemsFactory.MediaQueueItems) r0
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient.h(r1, r0)
            return
        L1b:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            Yj.f r1 = (Yj.f) r1
            Yj.b r0 = (Yj.b) r0
            r1.d(r0, r3)
            return
        L25:
            X3.e$a r1 = (X3.C2711e.a) r1
            X3.e r3 = r1.f25591b
            X3.J$a r3 = r3.f25587h
            z3.W r0 = (p509z3.W) r0
            r3.onVideoSizeChanged(r0)
            return
        L31:
            K3.q r1 = (K3.C1614q) r1
            r1.getClass()
            int r3 = C3.d0.f1720a
            androidx.media3.exoplayer.c$b r3 = r1.f10419b
            I3.b r0 = (I3.C1280b) r0
            androidx.media3.exoplayer.c r3 = r3.f31752a
            androidx.media3.exoplayer.c$a r3 = r3.f31689F
            androidx.media3.exoplayer.c.a.a(r3, r0)
            return
        L44:
            Zf.v r1 = (Zf.v) r1
            K4.g$g r0 = (K4.g.C0092g) r0
            r3 = 0
            java.lang.Object r1 = r1.get()     // Catch: java.lang.Throwable -> L5b
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Throwable -> L5b
            if (r1 != 0) goto L53
            r1 = r3
            goto L57
        L53:
            java.util.ArrayList r1 = J4.k4.g(r1)     // Catch: java.lang.Throwable -> L5b
        L57:
            r0.f(r1)     // Catch: java.lang.Throwable -> L5b
            goto L64
        L5b:
            r1 = move-exception
            java.lang.String r2 = "Library operation failed"
            C3.C1005x.h(r2, r1)
            r0.f(r3)
        L64:
            return
    }
}
