package U5;

/* JADX INFO: renamed from: U5.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2441o implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f22149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f22150c;

    public /* synthetic */ C2441o(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f22148a = r2
            r0.f22150c = r3
            r0.f22149b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            int r0 = r4.f22148a
            switch(r0) {
                case 0: goto L19;
                default: goto L5;
            }
        L5:
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            java.lang.Object r5 = r4.f22150c
            mc.h r5 = (p263mc.AbstractC5489h) r5
            java.util.concurrent.ConcurrentHashMap r5 = r5.f65370b
            int r4 = r4.f22149b
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r5.remove(r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L19:
            java.lang.Object r0 = r4.f22150c
            java.lang.String r0 = (java.lang.String) r0
            int r4 = r4.f22149b
            o5.a r5 = (p295o5.a) r5
            java.lang.String r1 = "_connection"
            kotlin.jvm.internal.l.g(r5, r1)
            java.lang.String r1 = "SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?"
            o5.c r5 = r5.J0(r1)
            r1 = 1
            r5.J(r1, r0)     // Catch: java.lang.Throwable -> L61
            r0 = 2
            long r1 = (long) r4     // Catch: java.lang.Throwable -> L61
            r5.y(r0, r1)     // Catch: java.lang.Throwable -> L61
            java.lang.String r4 = "work_spec_id"
            int r4 = Bi.e.f(r5, r4)     // Catch: java.lang.Throwable -> L61
            java.lang.String r0 = "generation"
            int r0 = Bi.e.f(r5, r0)     // Catch: java.lang.Throwable -> L61
            java.lang.String r1 = "system_id"
            int r1 = Bi.e.f(r5, r1)     // Catch: java.lang.Throwable -> L61
            boolean r2 = r5.H0()     // Catch: java.lang.Throwable -> L61
            if (r2 == 0) goto L63
            java.lang.String r4 = r5.y0(r4)     // Catch: java.lang.Throwable -> L61
            long r2 = r5.n0(r0)     // Catch: java.lang.Throwable -> L61
            int r0 = (int) r2     // Catch: java.lang.Throwable -> L61
            long r1 = r5.n0(r1)     // Catch: java.lang.Throwable -> L61
            int r1 = (int) r1     // Catch: java.lang.Throwable -> L61
            U5.m r2 = new U5.m     // Catch: java.lang.Throwable -> L61
            r2.<init>(r4, r0, r1)     // Catch: java.lang.Throwable -> L61
            goto L64
        L61:
            r4 = move-exception
            goto L68
        L63:
            r2 = 0
        L64:
            r5.close()
            return r2
        L68:
            r5.close()
            throw r4
    }
}
