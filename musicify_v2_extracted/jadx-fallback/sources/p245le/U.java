package p245le;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U extends p245le.Y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p016ae.l f64375b;

    public U(p016ae.l r2) {
            r1 = this;
            r0 = 1
            r1.<init>(r0)
            r1.f64375b = r2
            return
    }

    @Override // p245le.Y
    public final void a(com.google.android.gms.common.api.Status r1) {
            r0 = this;
            ae.l r0 = r0.f64375b     // Catch: java.lang.IllegalStateException -> L5
            r0.m(r1)     // Catch: java.lang.IllegalStateException -> L5
        L5:
            return
    }

    @Override // p245le.Y
    public final void b(java.lang.RuntimeException r6) {
            r5 = this;
            com.google.android.gms.common.api.Status r0 = new com.google.android.gms.common.api.Status
            java.lang.Class r1 = r6.getClass()
            java.lang.String r1 = r1.getSimpleName()
            java.lang.String r6 = r6.getLocalizedMessage()
            int r2 = r1.length()
            java.lang.String r3 = java.lang.String.valueOf(r6)
            int r3 = r3.length()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            int r2 = r2 + 2
            int r2 = r2 + r3
            r4.<init>(r2)
            java.lang.String r2 = ": "
            java.lang.String r6 = F9.k.c(r4, r1, r2, r6)
            r1 = 0
            r2 = 10
            r0.<init>(r2, r6, r1, r1)
            ae.l r5 = r5.f64375b     // Catch: java.lang.IllegalStateException -> L33
            r5.m(r0)     // Catch: java.lang.IllegalStateException -> L33
        L33:
            return
    }

    @Override // p245le.Y
    public final void c(p245le.r r2, boolean r3) {
            r1 = this;
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            java.util.Map r0 = r2.f64451a
            ae.l r1 = r1.f64375b
            r0.put(r1, r3)
            le.f0 r3 = new le.f0
            r3.<init>(r2, r1)
            r1.b(r3)
            return
    }

    @Override // p245le.Y
    public final void d(p245le.C5419y r6) throws android.os.DeadObjectException {
            r5 = this;
            ae.l r0 = r5.f64375b     // Catch: java.lang.RuntimeException -> L2a
            ke.a$f r6 = r6.f64460g     // Catch: java.lang.RuntimeException -> L2a
            r0.getClass()     // Catch: java.lang.RuntimeException -> L2a
            r1 = 0
            r2 = 8
            r0.l(r6)     // Catch: android.os.RemoteException -> Le android.os.DeadObjectException -> L1c java.lang.RuntimeException -> L2a
            return
        Le:
            r6 = move-exception
            com.google.android.gms.common.api.Status r3 = new com.google.android.gms.common.api.Status     // Catch: java.lang.RuntimeException -> L2a
            java.lang.String r6 = r6.getLocalizedMessage()     // Catch: java.lang.RuntimeException -> L2a
            r3.<init>(r2, r6, r1, r1)     // Catch: java.lang.RuntimeException -> L2a
            r0.m(r3)     // Catch: java.lang.RuntimeException -> L2a
            return
        L1c:
            r6 = move-exception
            com.google.android.gms.common.api.Status r3 = new com.google.android.gms.common.api.Status     // Catch: java.lang.RuntimeException -> L2a
            java.lang.String r4 = r6.getLocalizedMessage()     // Catch: java.lang.RuntimeException -> L2a
            r3.<init>(r2, r4, r1, r1)     // Catch: java.lang.RuntimeException -> L2a
            r0.m(r3)     // Catch: java.lang.RuntimeException -> L2a
            throw r6     // Catch: java.lang.RuntimeException -> L2a
        L2a:
            r6 = move-exception
            r5.b(r6)
            return
    }
}
