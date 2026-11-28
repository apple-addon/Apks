package p245le;

/* JADX INFO: renamed from: le.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5413s extends p245le.c0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final F.C1094b f64453f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p245le.C5400e f64454g;

    public C5413s(p245le.InterfaceC5402g r2, p245le.C5400e r3, p206je.C5158e r4) {
            r1 = this;
            r1.<init>(r2, r4)
            F.b r4 = new F.b
            r0 = 0
            r4.<init>(r0)
            r1.f64453f = r4
            r1.f64454g = r3
            r2.L(r1)
            return
    }

    @Override // p245le.C5401f
    public final void d() {
            r1 = this;
            F.b r0 = r1.f64453f
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Ld
            le.e r0 = r1.f64454g
            r0.e(r1)
        Ld:
            return
    }

    @Override // p245le.C5401f
    public final void f() {
            r1 = this;
            r0 = 1
            r1.f64395b = r0
            F.b r0 = r1.f64453f
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L10
            le.e r0 = r1.f64454g
            r0.e(r1)
        L10:
            return
    }

    @Override // p245le.C5401f
    public final void g() {
            r3 = this;
            r0 = 0
            r3.f64395b = r0
            le.e r0 = r3.f64454g
            r0.getClass()
            java.lang.Object r1 = p245le.C5400e.f64401T
            monitor-enter(r1)
            le.s r2 = r0.l     // Catch: java.lang.Throwable -> L18
            if (r2 != r3) goto L1a
            r3 = 0
            r0.l = r3     // Catch: java.lang.Throwable -> L18
            F.b r3 = r0.f64415x     // Catch: java.lang.Throwable -> L18
            r3.clear()     // Catch: java.lang.Throwable -> L18
            goto L1a
        L18:
            r3 = move-exception
            goto L1c
        L1a:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L18
            return
        L1c:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L18
            throw r3
    }
}
