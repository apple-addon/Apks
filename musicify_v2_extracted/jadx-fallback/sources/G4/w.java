package G4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class w implements G4.C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p509z3.r f4992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C3.U f4993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Z3.M f4994c;

    public w(java.lang.String r3) {
            r2 = this;
            r2.<init>()
            z3.r$a r0 = new z3.r$a
            r0.<init>()
            java.lang.String r1 = "video/mp2t"
            java.lang.String r1 = p509z3.A.n(r1)
            r0.f86958m = r1
            java.lang.String r3 = p509z3.A.n(r3)
            r0.f86959n = r3
            z3.r r3 = new z3.r
            r3.<init>(r0)
            r2.f4992a = r3
            return
    }

    @Override // G4.C
    public final void a(C3.U r1, Z3.InterfaceC2808p r2, G4.K.c r3) {
            r0 = this;
            r0.f4993b = r1
            r3.a()
            r3.b()
            int r1 = r3.f4710d
            r3 = 5
            Z3.M r1 = r2.track(r1, r3)
            r0.f4994c = r1
            z3.r r0 = r0.f4992a
            r1.f(r0)
            return
    }

    @Override // G4.C
    public final void b(C3.K r14) {
            r13 = this;
            C3.U r0 = r13.f4993b
            r0.getClass()
            int r0 = C3.d0.f1720a
            C3.U r1 = r13.f4993b
            monitor-enter(r1)
            long r2 = r1.f1696c     // Catch: java.lang.Throwable -> L1a
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L1d
            long r6 = r1.f1695b     // Catch: java.lang.Throwable -> L1a
            long r2 = r2 + r6
        L18:
            r7 = r2
            goto L22
        L1a:
            r0 = move-exception
            r13 = r0
            goto L62
        L1d:
            long r2 = r1.d()     // Catch: java.lang.Throwable -> L1a
            goto L18
        L22:
            monitor-exit(r1)
            C3.U r2 = r13.f4993b
            monitor-enter(r2)
            long r0 = r2.f1695b     // Catch: java.lang.Throwable -> L5e
            monitor-exit(r2)
            int r2 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r2 == 0) goto L5d
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 != 0) goto L32
            goto L5d
        L32:
            z3.r r2 = r13.f4992a
            long r3 = r2.f86920t
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 == 0) goto L4c
            z3.r$a r2 = r2.a()
            r2.f86964s = r0
            z3.r r0 = new z3.r
            r0.<init>(r2)
            r13.f4992a = r0
            Z3.M r1 = r13.f4994c
            r1.f(r0)
        L4c:
            int r10 = r14.a()
            Z3.M r0 = r13.f4994c
            r0.b(r10, r14)
            Z3.M r6 = r13.f4994c
            r12 = 0
            r9 = 1
            r11 = 0
            r6.e(r7, r9, r10, r11, r12)
        L5d:
            return
        L5e:
            r0 = move-exception
            r13 = r0
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L5e
            throw r13
        L62:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1a
            throw r13
    }
}
