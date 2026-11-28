package G4;

/* JADX INFO: renamed from: G4.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1137e implements G4.InterfaceC1144l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3.I f4736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3.K f4737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f4738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f4740e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.lang.String f4741f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Z3.M f4742g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4743h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4744i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4745j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f4746k;
    public p509z3.r l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4747m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f4748n;

    public C1137e(java.lang.String r4, int r5, java.lang.String r6) {
            r3 = this;
            r3.<init>()
            C3.I r0 = new C3.I
            r1 = 16
            byte[] r2 = new byte[r1]
            r0.<init>(r2, r1)
            r3.f4736a = r0
            C3.K r1 = new C3.K
            byte[] r0 = r0.f1630a
            r1.<init>(r0)
            r3.f4737b = r1
            r0 = 0
            r3.f4743h = r0
            r3.f4744i = r0
            r3.f4745j = r0
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3.f4748n = r0
            r3.f4738c = r4
            r3.f4739d = r5
            r3.f4740e = r6
            return
    }

    @Override // G4.InterfaceC1144l
    public final void b(C3.K r13) {
            r12 = this;
            Z3.M r0 = r12.f4742g
            r0.getClass()
        L5:
            int r0 = r13.a()
            if (r0 <= 0) goto L128
            int r0 = r12.f4743h
            C3.K r1 = r12.f4737b
            r2 = 2
            r3 = 1
            r4 = 0
            if (r0 == 0) goto Le5
            if (r0 == r3) goto L5a
            if (r0 == r2) goto L19
            goto L5
        L19:
            int r0 = r13.a()
            int r1 = r12.f4747m
            int r2 = r12.f4744i
            int r1 = r1 - r2
            int r0 = java.lang.Math.min(r0, r1)
            Z3.M r1 = r12.f4742g
            r1.b(r0, r13)
            int r1 = r12.f4744i
            int r1 = r1 + r0
            r12.f4744i = r1
            int r0 = r12.f4747m
            if (r1 != r0) goto L5
            long r0 = r12.f4748n
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 == 0) goto L40
            goto L41
        L40:
            r3 = r4
        L41:
            F3.m.y(r3)
            Z3.M r5 = r12.f4742g
            long r6 = r12.f4748n
            int r9 = r12.f4747m
            r11 = 0
            r8 = 1
            r10 = 0
            r5.e(r6, r8, r9, r10, r11)
            long r0 = r12.f4748n
            long r2 = r12.f4746k
            long r0 = r0 + r2
            r12.f4748n = r0
            r12.f4743h = r4
            goto L5
        L5a:
            byte[] r0 = r1.f1638a
            int r3 = r13.a()
            int r5 = r12.f4744i
            r6 = 16
            int r5 = 16 - r5
            int r3 = java.lang.Math.min(r3, r5)
            int r5 = r12.f4744i
            r13.k(r0, r5, r3)
            int r0 = r12.f4744i
            int r0 = r0 + r3
            r12.f4744i = r0
            if (r0 != r6) goto L5
            C3.I r0 = r12.f4736a
            r0.m(r4)
            Z3.c$b r0 = Z3.C2795c.b(r0)
            z3.r r3 = r12.l
            java.lang.String r5 = "audio/ac4"
            int r7 = r0.f28038a
            if (r3 == 0) goto L97
            int r8 = r3.f86885G
            if (r2 != r8) goto L97
            int r8 = r3.f86886H
            if (r7 != r8) goto L97
            java.lang.String r3 = r3.f86915o
            boolean r3 = r5.equals(r3)
            if (r3 != 0) goto Lc6
        L97:
            z3.r$a r3 = new z3.r$a
            r3.<init>()
            java.lang.String r8 = r12.f4741f
            r3.f86947a = r8
            java.lang.String r8 = r12.f4740e
            java.lang.String r8 = p509z3.A.n(r8)
            r3.f86958m = r8
            java.lang.String r5 = p509z3.A.n(r5)
            r3.f86959n = r5
            r3.f86931F = r2
            r3.f86932G = r7
            java.lang.String r5 = r12.f4738c
            r3.f86950d = r5
            int r5 = r12.f4739d
            r3.f86952f = r5
            z3.r r5 = new z3.r
            r5.<init>(r3)
            r12.l = r5
            Z3.M r3 = r12.f4742g
            r3.f(r5)
        Lc6:
            int r3 = r0.f28039b
            r12.f4747m = r3
            int r0 = r0.f28040c
            long r7 = (long) r0
            r9 = 1000000(0xf4240, double:4.940656E-318)
            long r7 = r7 * r9
            z3.r r0 = r12.l
            int r0 = r0.f86886H
            long r9 = (long) r0
            long r7 = r7 / r9
            r12.f4746k = r7
            r1.N(r4)
            Z3.M r0 = r12.f4742g
            r0.b(r6, r1)
            r12.f4743h = r2
            goto L5
        Le5:
            int r0 = r13.a()
            if (r0 <= 0) goto L5
            boolean r0 = r12.f4745j
            r5 = 172(0xac, float:2.41E-43)
            if (r0 != 0) goto Lfd
            int r0 = r13.A()
            if (r0 != r5) goto Lf9
            r0 = r3
            goto Lfa
        Lf9:
            r0 = r4
        Lfa:
            r12.f4745j = r0
            goto Le5
        Lfd:
            int r0 = r13.A()
            if (r0 != r5) goto L105
            r5 = r3
            goto L106
        L105:
            r5 = r4
        L106:
            r12.f4745j = r5
            r5 = 65
            r6 = 64
            if (r0 == r6) goto L110
            if (r0 != r5) goto Le5
        L110:
            if (r0 != r5) goto L114
            r0 = r3
            goto L115
        L114:
            r0 = r4
        L115:
            r12.f4743h = r3
            byte[] r1 = r1.f1638a
            r7 = -84
            r1[r4] = r7
            if (r0 == 0) goto L120
            goto L121
        L120:
            r5 = r6
        L121:
            byte r0 = (byte) r5
            r1[r3] = r0
            r12.f4744i = r2
            goto L5
        L128:
            return
    }

    @Override // G4.InterfaceC1144l
    public final void c(boolean r1) {
            r0 = this;
            return
    }

    @Override // G4.InterfaceC1144l
    public final void d(Z3.InterfaceC2808p r2, G4.K.c r3) {
            r1 = this;
            r3.a()
            r3.b()
            java.lang.String r0 = r3.f4711e
            r1.f4741f = r0
            r3.b()
            int r3 = r3.f4710d
            r0 = 1
            Z3.M r2 = r2.track(r3, r0)
            r1.f4742g = r2
            return
    }

    @Override // G4.InterfaceC1144l
    public final void packetStarted(long r1, int r3) {
            r0 = this;
            r0.f4748n = r1
            return
    }

    @Override // G4.InterfaceC1144l
    public final void seek() {
            r2 = this;
            r0 = 0
            r2.f4743h = r0
            r2.f4744i = r0
            r2.f4745j = r0
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.f4748n = r0
            return
    }
}
