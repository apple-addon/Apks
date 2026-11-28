package G4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q implements G4.InterfaceC1144l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3.K f4924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Z3.M f4925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f4927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4928e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4929f;

    public q() {
            r2 = this;
            r2.<init>()
            C3.K r0 = new C3.K
            r1 = 10
            r0.<init>(r1)
            r2.f4924a = r0
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.f4927d = r0
            return
    }

    @Override // G4.InterfaceC1144l
    public final void b(C3.K r9) {
            r8 = this;
            Z3.M r0 = r8.f4925b
            r0.getClass()
            boolean r0 = r8.f4926c
            if (r0 != 0) goto La
            return
        La:
            int r0 = r9.a()
            int r1 = r8.f4929f
            r2 = 10
            if (r1 >= r2) goto L5d
            int r1 = 10 - r1
            int r1 = java.lang.Math.min(r0, r1)
            byte[] r3 = r9.f1638a
            int r4 = r9.f1639b
            C3.K r5 = r8.f4924a
            byte[] r6 = r5.f1638a
            int r7 = r8.f4929f
            java.lang.System.arraycopy(r3, r4, r6, r7, r1)
            int r3 = r8.f4929f
            int r3 = r3 + r1
            if (r3 != r2) goto L5d
            r1 = 0
            r5.N(r1)
            r3 = 73
            int r4 = r5.A()
            if (r3 != r4) goto L55
            r3 = 68
            int r4 = r5.A()
            if (r3 != r4) goto L55
            r3 = 51
            int r4 = r5.A()
            if (r3 == r4) goto L49
            goto L55
        L49:
            r1 = 3
            r5.O(r1)
            int r1 = r5.z()
            int r1 = r1 + r2
            r8.f4928e = r1
            goto L5d
        L55:
            java.lang.String r9 = "Discarding invalid ID3 tag"
            C3.C1005x.g(r9)
            r8.f4926c = r1
            return
        L5d:
            int r1 = r8.f4928e
            int r2 = r8.f4929f
            int r1 = r1 - r2
            int r0 = java.lang.Math.min(r0, r1)
            Z3.M r1 = r8.f4925b
            r1.b(r0, r9)
            int r9 = r8.f4929f
            int r9 = r9 + r0
            r8.f4929f = r9
            return
    }

    @Override // G4.InterfaceC1144l
    public final void c(boolean r9) {
            r8 = this;
            Z3.M r9 = r8.f4925b
            r9.getClass()
            boolean r9 = r8.f4926c
            if (r9 == 0) goto L32
            int r9 = r8.f4928e
            if (r9 == 0) goto L32
            int r0 = r8.f4929f
            if (r0 == r9) goto L12
            goto L32
        L12:
            long r0 = r8.f4927d
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r9 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r0 = 0
            if (r9 == 0) goto L20
            r9 = 1
            goto L21
        L20:
            r9 = r0
        L21:
            F3.m.y(r9)
            Z3.M r1 = r8.f4925b
            long r2 = r8.f4927d
            int r5 = r8.f4928e
            r7 = 0
            r4 = 1
            r6 = 0
            r1.e(r2, r4, r5, r6, r7)
            r8.f4926c = r0
        L32:
            return
    }

    @Override // G4.InterfaceC1144l
    public final void d(Z3.InterfaceC2808p r3, G4.K.c r4) {
            r2 = this;
            r4.a()
            r4.b()
            int r0 = r4.f4710d
            r1 = 5
            Z3.M r3 = r3.track(r0, r1)
            r2.f4925b = r3
            z3.r$a r2 = new z3.r$a
            r2.<init>()
            r4.b()
            java.lang.String r4 = r4.f4711e
            r2.f86947a = r4
            java.lang.String r4 = "video/mp2t"
            java.lang.String r4 = p509z3.A.n(r4)
            r2.f86958m = r4
            java.lang.String r4 = "application/id3"
            java.lang.String r4 = p509z3.A.n(r4)
            r2.f86959n = r4
            J3.C1365w.a(r2, r3)
            return
    }

    @Override // G4.InterfaceC1144l
    public final void packetStarted(long r1, int r3) {
            r0 = this;
            r3 = r3 & 4
            if (r3 != 0) goto L5
            return
        L5:
            r3 = 1
            r0.f4926c = r3
            r0.f4927d = r1
            r1 = 0
            r0.f4928e = r1
            r0.f4929f = r1
            return
    }

    @Override // G4.InterfaceC1144l
    public final void seek() {
            r2 = this;
            r0 = 0
            r2.f4926c = r0
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.f4927d = r0
            return
    }
}
