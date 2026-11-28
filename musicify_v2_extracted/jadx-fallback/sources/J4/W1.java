package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class W1 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8324d;

    public /* synthetic */ W1(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f8321a = r4
            r0.f8322b = r1
            r0.f8323c = r2
            r0.f8324d = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            int r0 = r2.f8321a
            switch(r0) {
                case 0: goto L25;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r2.f8323c
            T1.c$a r0 = (T1.c.a) r0
            java.lang.Object r1 = r2.f8324d
            oi.a r1 = (p308oi.a) r1
            java.lang.Object r2 = r2.f8322b
            java.util.concurrent.atomic.AtomicBoolean r2 = (java.util.concurrent.atomic.AtomicBoolean) r2
            boolean r2 = r2.get()
            if (r2 == 0) goto L18
            goto L24
        L18:
            java.lang.Object r2 = r1.invoke()     // Catch: java.lang.Throwable -> L20
            r0.a(r2)     // Catch: java.lang.Throwable -> L20
            goto L24
        L20:
            r2 = move-exception
            r0.c(r2)
        L24:
            return
        L25:
            java.lang.Object r0 = r2.f8322b
            J4.b2 r0 = (J4.C1377b2) r0
            r0.getClass()
            java.lang.Object r1 = r2.f8323c
            Zf.q r1 = (Zf.q) r1
            java.lang.Object r1 = J4.C1377b2.J(r1)
            J4.u r1 = (J4.C1468u) r1
            if (r1 == 0) goto L3f
            java.lang.Object r2 = r2.f8324d
            J4.q2$e r2 = (J4.C1452q2.e) r2
            r0.E(r2, r1)
        L3f:
            return
    }
}
