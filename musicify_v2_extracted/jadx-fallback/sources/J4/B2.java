package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class B2 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8010b;

    public /* synthetic */ B2(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f8009a = r2
            r0.f8010b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r5 = this;
            int r0 = r5.f8009a
            java.lang.Object r5 = r5.f8010b
            switch(r0) {
                case 0: goto L42;
                case 1: goto Ld;
                default: goto L7;
            }
        L7:
            com.apple.android.music.common.SwipingAddDownloadStateButton r5 = (com.apple.android.music.common.SwipingAddDownloadStateButton) r5
            com.apple.android.music.common.SwipingAddDownloadStateButton.a(r5)
            return
        Ld:
            O3.g r5 = (O3.g) r5
            java.lang.Object r0 = r5.f14458a
            monitor-enter(r0)
            boolean r1 = r5.f14469m     // Catch: java.lang.Throwable -> L18
            if (r1 == 0) goto L1a
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L18
            goto L3f
        L18:
            r5 = move-exception
            goto L40
        L1a:
            long r1 = r5.l     // Catch: java.lang.Throwable -> L18
            r3 = 1
            long r1 = r1 - r3
            r5.l = r1     // Catch: java.lang.Throwable -> L18
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L29
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L18
            goto L3f
        L29:
            if (r1 >= 0) goto L3b
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L18
            r1.<init>()     // Catch: java.lang.Throwable -> L18
            java.lang.Object r2 = r5.f14458a     // Catch: java.lang.Throwable -> L18
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L18
            r5.f14470n = r1     // Catch: java.lang.Throwable -> L38
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L38
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L18
            goto L3f
        L38:
            r5 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L38
            throw r5     // Catch: java.lang.Throwable -> L18
        L3b:
            r5.a()     // Catch: java.lang.Throwable -> L18
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L18
        L3f:
            return
        L40:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L18
            throw r5
        L42:
            J4.G2 r5 = (J4.G2) r5
            J4.G2.a(r5)
            return
    }
}
