package Le;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends Le.w {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final Le.n f11702h0;

    public o(android.content.Context r1, android.os.Looper r2, p245le.C5419y r3, p245le.C5419y r4, p283ne.C5529d r5) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5)
            Le.n r1 = new Le.n
            Le.v r2 = r0.f11723g0
            r1.<init>(r2)
            r0.f11702h0 = r1
            return
    }

    @Override // p283ne.AbstractC5527b
    public final boolean F() {
            r0 = this;
            r0 = 1
            return r0
    }

    public final void I(p245le.C5403h.a r10, Pe.i r11) throws android.os.RemoteException {
            r9 = this;
            Le.n r9 = r9.f11702h0
            Le.v r0 = r9.f11698a
            Le.w r0 = r0.f11721a
            r0.r()
            java.lang.String r0 = "Invalid null listener key"
            p283ne.C5538m.i(r10, r0)
            java.util.HashMap r1 = r9.f11701d
            monitor-enter(r1)
            java.util.HashMap r0 = r9.f11701d     // Catch: java.lang.Throwable -> L39
            java.lang.Object r10 = r0.remove(r10)     // Catch: java.lang.Throwable -> L39
            r7 = r10
            Le.k r7 = (Le.k) r7     // Catch: java.lang.Throwable -> L39
            if (r7 == 0) goto L40
            monitor-enter(r7)     // Catch: java.lang.Throwable -> L39
            le.h<Pe.b> r10 = r7.f11697g     // Catch: java.lang.Throwable -> L3c
            r0 = 0
            r10.f64424b = r0     // Catch: java.lang.Throwable -> L3c
            r10.f64425c = r0     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L39
            Le.v r9 = r9.f11698a     // Catch: java.lang.Throwable -> L39
            Le.h r9 = r9.a()     // Catch: java.lang.Throwable -> L39
            Le.s r2 = new Le.s     // Catch: java.lang.Throwable -> L39
            r5 = 0
            r6 = 0
            r3 = 2
            r4 = 0
            r8 = r11
            r2.<init>(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L39
            r9.A1(r2)     // Catch: java.lang.Throwable -> L39
            goto L40
        L39:
            r0 = move-exception
            r9 = r0
            goto L42
        L3c:
            r0 = move-exception
            r9 = r0
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L3c
            throw r9     // Catch: java.lang.Throwable -> L39
        L40:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L39
            return
        L42:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L39
            throw r9
    }

    @Override // p283ne.AbstractC5527b, ke.a.f
    public final void j() {
            r2 = this;
            Le.n r0 = r2.f11702h0
            monitor-enter(r0)
            boolean r1 = r2.k()     // Catch: java.lang.Throwable -> L14
            if (r1 == 0) goto L16
            Le.n r1 = r2.f11702h0     // Catch: java.lang.Throwable -> L14 java.lang.Exception -> L16
            r1.b()     // Catch: java.lang.Throwable -> L14 java.lang.Exception -> L16
            Le.n r1 = r2.f11702h0     // Catch: java.lang.Throwable -> L14 java.lang.Exception -> L16
            r1.getClass()     // Catch: java.lang.Throwable -> L14 java.lang.Exception -> L16
            goto L16
        L14:
            r2 = move-exception
            goto L1b
        L16:
            super.j()     // Catch: java.lang.Throwable -> L14
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            return
        L1b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            throw r2
    }
}
