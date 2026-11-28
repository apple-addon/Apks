package Le;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Le.v f11698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.HashMap f11699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.HashMap f11700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.HashMap f11701d;

    public n(Le.v r2) {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f11699b = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f11700c = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f11701d = r0
            r1.f11698a = r2
            return
    }

    public final void a(Le.q r11, p245le.C5403h r12, Pe.j r13) throws android.os.RemoteException {
            r10 = this;
            Le.v r0 = r10.f11698a
            Le.w r0 = r0.f11721a
            r0.r()
            le.h$a r0 = r12.f64425c
            if (r0 != 0) goto Le
            r12 = 0
        Lc:
            r8 = r12
            goto L2c
        Le:
            java.util.HashMap r1 = r10.f11701d
            monitor-enter(r1)
            java.util.HashMap r2 = r10.f11701d     // Catch: java.lang.Throwable -> L22
            java.lang.Object r2 = r2.get(r0)     // Catch: java.lang.Throwable -> L22
            Le.k r2 = (Le.k) r2     // Catch: java.lang.Throwable -> L22
            if (r2 != 0) goto L20
            Le.k r2 = new Le.k     // Catch: java.lang.Throwable -> L22
            r2.<init>(r12)     // Catch: java.lang.Throwable -> L22
        L20:
            r12 = r2
            goto L25
        L22:
            r0 = move-exception
            r10 = r0
            goto L43
        L25:
            java.util.HashMap r2 = r10.f11701d     // Catch: java.lang.Throwable -> L22
            r2.put(r0, r12)     // Catch: java.lang.Throwable -> L22
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L22
            goto Lc
        L2c:
            if (r8 != 0) goto L2f
            return
        L2f:
            Le.v r10 = r10.f11698a
            Le.h r10 = r10.a()
            Le.s r3 = new Le.s
            r7 = 0
            r4 = 1
            r6 = 0
            r5 = r11
            r9 = r13
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r10.A1(r3)
            return
        L43:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L22
            throw r10
    }

    public final void b() throws android.os.RemoteException {
            r10 = this;
            java.util.HashMap r1 = r10.f11699b
            monitor-enter(r1)
            java.util.HashMap r0 = r10.f11699b     // Catch: java.lang.Throwable -> L30
            java.util.Collection r0 = r0.values()     // Catch: java.lang.Throwable -> L30
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L30
        Ld:
            boolean r2 = r0.hasNext()     // Catch: java.lang.Throwable -> L30
            if (r2 == 0) goto L34
            java.lang.Object r2 = r0.next()     // Catch: java.lang.Throwable -> L30
            r6 = r2
            Le.m r6 = (Le.m) r6     // Catch: java.lang.Throwable -> L30
            if (r6 == 0) goto Ld
            Le.v r2 = r10.f11698a     // Catch: java.lang.Throwable -> L30
            Le.h r2 = r2.a()     // Catch: java.lang.Throwable -> L30
            Le.s r3 = new Le.s     // Catch: java.lang.Throwable -> L30
            r7 = 0
            r8 = 0
            r4 = 2
            r5 = 0
            r9 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L30
            r2.A1(r3)     // Catch: java.lang.Throwable -> L30
            goto Ld
        L30:
            r0 = move-exception
            r10 = r0
            goto Lad
        L34:
            java.util.HashMap r0 = r10.f11699b     // Catch: java.lang.Throwable -> L30
            r0.clear()     // Catch: java.lang.Throwable -> L30
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L30
            java.util.HashMap r2 = r10.f11701d
            monitor-enter(r2)
            java.util.HashMap r0 = r10.f11701d     // Catch: java.lang.Throwable -> L6a
            java.util.Collection r0 = r0.values()     // Catch: java.lang.Throwable -> L6a
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L6a
        L47:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L6a
            if (r1 == 0) goto L6d
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L6a
            r8 = r1
            Le.k r8 = (Le.k) r8     // Catch: java.lang.Throwable -> L6a
            if (r8 == 0) goto L47
            Le.v r1 = r10.f11698a     // Catch: java.lang.Throwable -> L6a
            Le.h r1 = r1.a()     // Catch: java.lang.Throwable -> L6a
            Le.s r3 = new Le.s     // Catch: java.lang.Throwable -> L6a
            r6 = 0
            r7 = 0
            r9 = 0
            r4 = 2
            r5 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L6a
            r1.A1(r3)     // Catch: java.lang.Throwable -> L6a
            goto L47
        L6a:
            r0 = move-exception
            r10 = r0
            goto Lab
        L6d:
            java.util.HashMap r0 = r10.f11701d     // Catch: java.lang.Throwable -> L6a
            r0.clear()     // Catch: java.lang.Throwable -> L6a
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L6a
            java.util.HashMap r1 = r10.f11700c
            monitor-enter(r1)
            java.util.HashMap r0 = r10.f11700c     // Catch: java.lang.Throwable -> L9f
            java.util.Collection r0 = r0.values()     // Catch: java.lang.Throwable -> L9f
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L9f
        L80:
            boolean r2 = r0.hasNext()     // Catch: java.lang.Throwable -> L9f
            if (r2 == 0) goto La2
            java.lang.Object r2 = r0.next()     // Catch: java.lang.Throwable -> L9f
            Le.l r2 = (Le.l) r2     // Catch: java.lang.Throwable -> L9f
            if (r2 == 0) goto L80
            Le.v r3 = r10.f11698a     // Catch: java.lang.Throwable -> L9f
            Le.h r3 = r3.a()     // Catch: java.lang.Throwable -> L9f
            Le.z r4 = new Le.z     // Catch: java.lang.Throwable -> L9f
            r5 = 2
            r6 = 0
            r4.<init>(r5, r6, r2, r6)     // Catch: java.lang.Throwable -> L9f
            r3.U0(r4)     // Catch: java.lang.Throwable -> L9f
            goto L80
        L9f:
            r0 = move-exception
            r10 = r0
            goto La9
        La2:
            java.util.HashMap r10 = r10.f11700c     // Catch: java.lang.Throwable -> L9f
            r10.clear()     // Catch: java.lang.Throwable -> L9f
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9f
            return
        La9:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9f
            throw r10
        Lab:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L6a
            throw r10
        Lad:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L30
            throw r10
    }
}
