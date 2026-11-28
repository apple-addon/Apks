package p245le;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class W extends p245le.H {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p245le.P f64377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ve.l f64378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ei.k0 f64379d;

    public W(int r1, p245le.P r2, Ve.l r3, Ei.k0 r4) {
            r0 = this;
            r0.<init>(r1)
            r0.f64378c = r3
            r0.f64377b = r2
            r0.f64379d = r4
            r0 = 2
            if (r1 != r0) goto L19
            boolean r0 = r2.f64444b
            if (r0 != 0) goto L11
            goto L19
        L11:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Best-effort write calls cannot pass methods that should auto-resolve missing features."
            r0.<init>(r1)
            throw r0
        L19:
            return
    }

    @Override // p245le.Y
    public final void a(com.google.android.gms.common.api.Status r2) {
            r1 = this;
            Ei.k0 r0 = r1.f64379d
            r0.getClass()
            ke.b r2 = O2.j.g(r2)
            Ve.l r1 = r1.f64378c
            r1.c(r2)
            return
    }

    @Override // p245le.Y
    public final void b(java.lang.RuntimeException r1) {
            r0 = this;
            Ve.l r0 = r0.f64378c
            r0.c(r1)
            return
    }

    @Override // p245le.Y
    public final void c(p245le.r r2, boolean r3) {
            r1 = this;
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            java.util.Map r0 = r2.f64452b
            Ve.l r1 = r1.f64378c
            r0.put(r1, r3)
            N5.w r3 = new N5.w
            r3.<init>(r2, r1)
            Ve.F r1 = r1.f24187a
            r1.b(r3)
            return
    }

    @Override // p245le.Y
    public final void d(p245le.C5419y r3) throws android.os.DeadObjectException {
            r2 = this;
            Ve.l r0 = r2.f64378c
            le.P r1 = r2.f64377b     // Catch: java.lang.RuntimeException -> Le android.os.RemoteException -> L13 android.os.DeadObjectException -> L1c
            ke.a$f r3 = r3.f64460g     // Catch: java.lang.RuntimeException -> Le android.os.RemoteException -> L13 android.os.DeadObjectException -> L1c
            le.p$a r1 = r1.f64373d     // Catch: java.lang.RuntimeException -> Le android.os.RemoteException -> L13 android.os.DeadObjectException -> L1c
            le.n r1 = r1.f64446a     // Catch: java.lang.RuntimeException -> Le android.os.RemoteException -> L13 android.os.DeadObjectException -> L1c
            r1.accept(r3, r0)     // Catch: java.lang.RuntimeException -> Le android.os.RemoteException -> L13 android.os.DeadObjectException -> L1c
            return
        Le:
            r2 = move-exception
            r0.c(r2)
            return
        L13:
            r3 = move-exception
            com.google.android.gms.common.api.Status r3 = p245le.Y.e(r3)
            r2.a(r3)
            return
        L1c:
            r2 = move-exception
            throw r2
    }

    @Override // p245le.H
    public final p206je.C5157d[] f(p245le.C5419y r1) {
            r0 = this;
            le.P r0 = r0.f64377b
            je.d[] r0 = r0.f64443a
            return r0
    }

    @Override // p245le.H
    public final boolean g(p245le.C5419y r1) {
            r0 = this;
            le.P r0 = r0.f64377b
            boolean r0 = r0.f64444b
            return r0
    }
}
