package G4;

/* JADX INFO: renamed from: G4.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1143k implements G4.InterfaceC1144l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.List<G4.K.a> f4799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z3.M[] f4800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4801c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4802d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4803e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f4804f;

    public C1143k(java.util.List r3) {
            r2 = this;
            r2.<init>()
            r2.f4799a = r3
            int r3 = r3.size()
            Z3.M[] r3 = new Z3.M[r3]
            r2.f4800b = r3
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.f4804f = r0
            return
    }

    @Override // G4.InterfaceC1144l
    public final void b(C3.K r7) {
            r6 = this;
            boolean r0 = r6.f4801c
            if (r0 == 0) goto L60
            int r0 = r6.f4802d
            r1 = 2
            r2 = 0
            r3 = 1
            if (r0 != r1) goto L27
            int r0 = r7.a()
            if (r0 != 0) goto L13
            r0 = r2
            goto L24
        L13:
            int r0 = r7.A()
            r1 = 32
            if (r0 == r1) goto L1d
            r6.f4801c = r2
        L1d:
            int r0 = r6.f4802d
            int r0 = r0 - r3
            r6.f4802d = r0
            boolean r0 = r6.f4801c
        L24:
            if (r0 != 0) goto L27
            goto L60
        L27:
            int r0 = r6.f4802d
            if (r0 != r3) goto L45
            int r0 = r7.a()
            if (r0 != 0) goto L33
            r0 = r2
            goto L42
        L33:
            int r0 = r7.A()
            if (r0 == 0) goto L3b
            r6.f4801c = r2
        L3b:
            int r0 = r6.f4802d
            int r0 = r0 - r3
            r6.f4802d = r0
            boolean r0 = r6.f4801c
        L42:
            if (r0 != 0) goto L45
            goto L60
        L45:
            int r0 = r7.f1639b
            int r1 = r7.a()
            Z3.M[] r3 = r6.f4800b
            int r4 = r3.length
        L4e:
            if (r2 >= r4) goto L5b
            r5 = r3[r2]
            r7.N(r0)
            r5.b(r1, r7)
            int r2 = r2 + 1
            goto L4e
        L5b:
            int r7 = r6.f4803e
            int r7 = r7 + r1
            r6.f4803e = r7
        L60:
            return
    }

    @Override // G4.InterfaceC1144l
    public final void c(boolean r11) {
            r10 = this;
            boolean r11 = r10.f4801c
            if (r11 == 0) goto L2d
            long r0 = r10.f4804f
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r11 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r0 = 0
            if (r11 == 0) goto L12
            r11 = 1
            goto L13
        L12:
            r11 = r0
        L13:
            F3.m.y(r11)
            Z3.M[] r11 = r10.f4800b
            int r1 = r11.length
            r2 = r0
        L1a:
            if (r2 >= r1) goto L2b
            r3 = r11[r2]
            long r4 = r10.f4804f
            int r7 = r10.f4803e
            r9 = 0
            r6 = 1
            r8 = 0
            r3.e(r4, r6, r7, r8, r9)
            int r2 = r2 + 1
            goto L1a
        L2b:
            r10.f4801c = r0
        L2d:
            return
    }

    @Override // G4.InterfaceC1144l
    public final void d(Z3.InterfaceC2808p r7, G4.K.c r8) {
            r6 = this;
            r0 = 0
        L1:
            Z3.M[] r1 = r6.f4800b
            int r2 = r1.length
            if (r0 >= r2) goto L4b
            java.util.List<G4.K$a> r2 = r6.f4799a
            java.lang.Object r2 = r2.get(r0)
            G4.K$a r2 = (G4.K.a) r2
            r8.a()
            r8.b()
            int r3 = r8.f4710d
            r4 = 3
            Z3.M r3 = r7.track(r3, r4)
            z3.r$a r4 = new z3.r$a
            r4.<init>()
            r8.b()
            java.lang.String r5 = r8.f4711e
            r4.f86947a = r5
            java.lang.String r5 = "video/mp2t"
            java.lang.String r5 = p509z3.A.n(r5)
            r4.f86958m = r5
            java.lang.String r5 = "application/dvbsubs"
            java.lang.String r5 = p509z3.A.n(r5)
            r4.f86959n = r5
            byte[] r5 = r2.f4702b
            java.util.List r5 = java.util.Collections.singletonList(r5)
            r4.f86962q = r5
            java.lang.String r2 = r2.f4701a
            r4.f86950d = r2
            J3.C1365w.a(r4, r3)
            r1[r0] = r3
            int r0 = r0 + 1
            goto L1
        L4b:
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
            r0.f4801c = r3
            r0.f4804f = r1
            r1 = 0
            r0.f4803e = r1
            r1 = 2
            r0.f4802d = r1
            return
    }

    @Override // G4.InterfaceC1144l
    public final void seek() {
            r2 = this;
            r0 = 0
            r2.f4801c = r0
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.f4804f = r0
            return
    }
}
