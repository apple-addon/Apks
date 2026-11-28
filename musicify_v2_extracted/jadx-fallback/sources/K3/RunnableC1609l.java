package K3;

/* JADX INFO: renamed from: K3.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1609l implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f10404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f10405c;

    public /* synthetic */ RunnableC1609l(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f10403a = r2
            r0.f10404b = r1
            r0.f10405c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            int r0 = r3.f10403a
            switch(r0) {
                case 0: goto L2b;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r3.f10404b
            pg.t r0 = (p326pg.t) r0
            java.lang.Object r3 = r3.f10405c
            Pg.b r3 = (Pg.b) r3
            Pg.b<T> r1 = r0.f68602b
            pg.s r2 = p326pg.t.f68600d
            if (r1 != r2) goto L23
            monitor-enter(r0)
            Pg.a$a<T> r1 = r0.f68601a     // Catch: java.lang.Throwable -> L20
            r2 = 0
            r0.f68601a = r2     // Catch: java.lang.Throwable -> L20
            r0.f68602b = r3     // Catch: java.lang.Throwable -> L20
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L20
            r1.d(r3)
            return
        L20:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L20
            throw r3
        L23:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = "provide() can be called only once."
            r3.<init>(r0)
            throw r3
        L2b:
            java.lang.Object r0 = r3.f10404b
            K3.q r0 = (K3.C1614q) r0
            r0.getClass()
            int r1 = C3.d0.f1720a
            androidx.media3.exoplayer.c$b r0 = r0.f10419b
            java.lang.Object r3 = r3.f10405c
            C4.f r3 = (C4.f) r3
            androidx.media3.exoplayer.c r0 = r0.f31752a
            J3.a r0 = r0.f31743s
            r0.v(r3)
            return
    }
}
