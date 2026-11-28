package J4;

/* JADX INFO: renamed from: J4.h2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1407h2 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8602c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8603d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8604e;

    public /* synthetic */ RunnableC1407h2(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, java.lang.Object r4, int r5) {
            r0 = this;
            r0.f8600a = r5
            r0.f8601b = r1
            r0.f8602c = r2
            r0.f8603d = r3
            r0.f8604e = r4
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r6 = this;
            int r0 = r6.f8600a
            switch(r0) {
                case 0: goto L19;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r6.f8601b
            N4.i$b r0 = (N4.i.b) r0
            java.lang.Object r1 = r6.f8604e
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            java.lang.Object r2 = r6.f8602c
            N4.a$a r2 = (N4.a.C0122a) r2
            java.lang.Object r6 = r6.f8603d
            N4.g r6 = (N4.g) r6
            r2.a(r0, r6, r1)
            return
        L19:
            java.lang.Object r0 = r6.f8602c
            J4.D r0 = (J4.D) r0
            java.lang.Object r1 = r6.f8603d
            J4.o2$b r1 = (J4.C1442o2.b) r1
            java.lang.Object r2 = r6.f8604e
            J4.q2 r2 = (J4.C1452q2) r2
            java.lang.Object r6 = r6.f8601b
            J4.o2 r6 = (J4.C1442o2) r6
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> L45
            r4 = 0
            java.lang.Object r0 = r0.get(r4, r3)     // Catch: java.lang.Throwable -> L45
            J4.B r0 = (J4.B) r0     // Catch: java.lang.Throwable -> L45
            boolean r3 = r6.e(r2)     // Catch: java.lang.Throwable -> L45
            if (r3 == 0) goto L41
            J4.q2 r3 = r1.f8896b     // Catch: java.lang.Throwable -> L45
            J4.k3 r4 = r1.f8895a     // Catch: java.lang.Throwable -> L45
            r5 = 0
            r4.g(r3, r5)     // Catch: java.lang.Throwable -> L45
        L41:
            r0.Y(r1)     // Catch: java.lang.Throwable -> L45
            goto L4a
        L45:
            J4.k3 r6 = r6.f8880a
            r6.h(r2)
        L4a:
            return
    }
}
