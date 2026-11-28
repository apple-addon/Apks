package p245le;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p206je.C5155b f64335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p245le.B f64336b;

    public A(p245le.B r1, p206je.C5155b r2) {
            r0 = this;
            r0.<init>()
            r0.f64335a = r2
            java.util.Objects.requireNonNull(r1)
            r0.f64336b = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            le.B r0 = r4.f64336b
            le.e r1 = r0.f64342f
            java.util.concurrent.ConcurrentHashMap r1 = r1.f64414k
            le.a r2 = r0.f64338b
            java.lang.Object r1 = r1.get(r2)
            le.y r1 = (p245le.C5419y) r1
            if (r1 != 0) goto L11
            goto L4a
        L11:
            je.b r4 = r4.f64335a
            boolean r2 = r4.a0()
            r3 = 0
            if (r2 == 0) goto L4b
            r4 = 1
            r0.f64341e = r4
            ke.a$f r4 = r0.f64337a
            boolean r2 = r4.g()
            if (r2 != 0) goto L3d
            java.util.Set r0 = r4.i()     // Catch: java.lang.SecurityException -> L2d
            r4.h(r3, r0)     // Catch: java.lang.SecurityException -> L2d
            return
        L2d:
            java.lang.String r0 = "Failed to get service from broker."
            r4.a(r0)
            je.b r4 = new je.b
            r0 = 10
            r4.<init>(r0, r3, r3)
            r1.m(r4, r3)
            return
        L3d:
            boolean r1 = r0.f64341e
            if (r1 == 0) goto L4a
            ne.i r1 = r0.f64339c
            if (r1 == 0) goto L4a
            java.util.Set r0 = r0.f64340d
            r4.h(r1, r0)
        L4a:
            return
        L4b:
            r1.m(r4, r3)
            return
    }
}
