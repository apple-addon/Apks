package J3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class N0 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7911b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7912c;

    public /* synthetic */ N0(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f7910a = r2
            r0.f7911b = r1
            r0.f7912c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            int r0 = r3.f7910a
            switch(r0) {
                case 0: goto L33;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r3.f7911b
            vg.z r0 = (p443vg.z) r0
            java.lang.Object r3 = r3.f7912c
            java.util.HashMap r3 = (java.util.HashMap) r3
            vg.u r0 = r0.f77872h
            xg.o r0 = r0.f77841d
            xg.o$a r0 = r0.f83901d
            monitor-enter(r0)
            java.util.concurrent.atomic.AtomicMarkableReference<xg.e> r1 = r0.f83905a     // Catch: java.lang.Throwable -> L30
            java.lang.Object r1 = r1.getReference()     // Catch: java.lang.Throwable -> L30
            xg.e r1 = (p481xg.e) r1     // Catch: java.lang.Throwable -> L30
            r1.c(r3)     // Catch: java.lang.Throwable -> L30
            java.util.concurrent.atomic.AtomicMarkableReference<xg.e> r3 = r0.f83905a     // Catch: java.lang.Throwable -> L30
            java.lang.Object r1 = r3.getReference()     // Catch: java.lang.Throwable -> L30
            xg.e r1 = (p481xg.e) r1     // Catch: java.lang.Throwable -> L30
            r2 = 1
            r3.set(r1, r2)     // Catch: java.lang.Throwable -> L30
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L30
            r0.a()
            return
        L30:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L30
            throw r3
        L33:
            java.lang.Object r0 = r3.f7912c
            android.media.metrics.PlaybackMetrics r0 = (android.media.metrics.PlaybackMetrics) r0
            java.lang.Object r3 = r3.f7911b
            J3.O0 r3 = (J3.O0) r3
            android.media.metrics.PlaybackSession r3 = r3.f7918d
            J3.y0.a(r3, r0)
            return
    }
}
