package Cg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2157b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2158c;

    public /* synthetic */ d(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f2156a = r2
            r0.f2157b = r1
            r0.f2158c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            java.lang.Object r0 = r4.f2158c
            java.lang.Object r1 = r4.f2157b
            int r4 = r4.f2156a
            switch(r4) {
                case 0: goto L42;
                case 1: goto L38;
                case 2: goto L25;
                case 3: goto L19;
                case 4: goto L11;
                default: goto L9;
            }
        L9:
            vg.z r1 = (p443vg.z) r1
            Dg.h r0 = (Dg.h) r0
            r1.a(r0)
            return
        L11:
            com.google.firebase.messaging.FirebaseMessaging r1 = (com.google.firebase.messaging.FirebaseMessaging) r1
            Ve.l r0 = (Ve.l) r0
            com.google.firebase.messaging.FirebaseMessaging.n(r1, r0)
            return
        L19:
            androidx.media3.exoplayer.drm.j$a r1 = (androidx.media3.exoplayer.drm.j.a) r1
            int r4 = r1.f31941a
            R3.v$b r1 = r1.f31942b
            androidx.media3.exoplayer.drm.j r0 = (androidx.media3.exoplayer.drm.j) r0
            r0.onDrmKeysRestored(r4, r1)
            return
        L25:
            X3.I r1 = (X3.I) r1
            r1.getClass()
            int r4 = C3.d0.f1720a
            I3.b r0 = (I3.C1280b) r0
            androidx.media3.exoplayer.c$b r4 = r1.f25573b
            androidx.media3.exoplayer.c r4 = r4.f31752a
            androidx.media3.exoplayer.c$a r4 = r4.f31690G
            androidx.media3.exoplayer.c.a.a(r4, r0)
            return
        L38:
            android.media.metrics.PlaybackStateEvent r0 = (android.media.metrics.PlaybackStateEvent) r0
            J3.O0 r1 = (J3.O0) r1
            android.media.metrics.PlaybackSession r4 = r1.f7918d
            J3.x0.b(r4, r0)
            return
        L42:
            Cg.e r1 = (Cg.e) r1
            r1.getClass()
            Ed.h<yg.F> r4 = r1.f2166h     // Catch: java.lang.Exception -> L7a
            Ed.e r1 = Ed.e.HIGHEST     // Catch: java.lang.Exception -> L7a
            boolean r2 = r4 instanceof Hd.x     // Catch: java.lang.Exception -> L7a
            if (r2 == 0) goto L62
            Hd.x r4 = (Hd.x) r4     // Catch: java.lang.Exception -> L7a
            Hd.l r4 = r4.f6296a     // Catch: java.lang.Exception -> L7a
            Hd.l r4 = r4.e(r1)     // Catch: java.lang.Exception -> L7a
            Hd.y r1 = Hd.y.a()     // Catch: java.lang.Exception -> L7a
            Nd.l r1 = r1.f6305d     // Catch: java.lang.Exception -> L7a
            r2 = 1
            r1.a(r4, r2)     // Catch: java.lang.Exception -> L7a
            goto L7a
        L62:
            java.lang.String r1 = "ForcedSender"
            java.lang.String r2 = "Expected instance of `TransportImpl`, got `%s`."
            java.lang.String r3 = "TRuntime."
            java.lang.String r1 = r3.concat(r1)     // Catch: java.lang.Exception -> L7a
            r3 = 5
            boolean r1 = android.util.Log.isLoggable(r1, r3)     // Catch: java.lang.Exception -> L7a
            if (r1 == 0) goto L7a
            java.lang.Object[] r4 = new java.lang.Object[]{r4}     // Catch: java.lang.Exception -> L7a
            java.lang.String.format(r2, r4)     // Catch: java.lang.Exception -> L7a
        L7a:
            java.util.concurrent.CountDownLatch r0 = (java.util.concurrent.CountDownLatch) r0
            r0.countDown()
            return
    }
}
