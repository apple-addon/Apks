package G4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s implements G4.InterfaceC1144l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3.K f4951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z3.D.a f4952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f4953c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4954d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f4955e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Z3.M f4956f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.lang.String f4957g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4958h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4959i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4960j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4961k;
    public long l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4962m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f4963n;

    public s(java.lang.String r4, int r5, java.lang.String r6) {
            r3 = this;
            r3.<init>()
            r0 = 0
            r3.f4958h = r0
            C3.K r1 = new C3.K
            r2 = 4
            r1.<init>(r2)
            r3.f4951a = r1
            byte[] r1 = r1.f1638a
            r2 = -1
            r1[r0] = r2
            Z3.D$a r0 = new Z3.D$a
            r0.<init>()
            r3.f4952b = r0
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3.f4963n = r0
            r3.f4953c = r4
            r3.f4954d = r5
            r3.f4955e = r6
            return
    }

    @Override // G4.InterfaceC1144l
    public final void b(C3.K r12) {
            r11 = this;
            Z3.M r0 = r11.f4956f
            r0.getClass()
        L5:
            int r0 = r12.a()
            if (r0 <= 0) goto L12c
            int r0 = r11.f4958h
            r1 = 1
            C3.K r2 = r11.f4951a
            r3 = 0
            r4 = 2
            if (r0 == 0) goto Led
            if (r0 == r1) goto L62
            if (r0 != r4) goto L5c
            int r0 = r12.a()
            int r2 = r11.f4962m
            int r4 = r11.f4959i
            int r2 = r2 - r4
            int r0 = java.lang.Math.min(r0, r2)
            Z3.M r2 = r11.f4956f
            r2.b(r0, r12)
            int r2 = r11.f4959i
            int r2 = r2 + r0
            r11.f4959i = r2
            int r0 = r11.f4962m
            if (r2 >= r0) goto L34
            goto L5
        L34:
            long r4 = r11.f4963n
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 == 0) goto L40
            goto L41
        L40:
            r1 = r3
        L41:
            F3.m.y(r1)
            Z3.M r4 = r11.f4956f
            long r5 = r11.f4963n
            int r8 = r11.f4962m
            r7 = 1
            r9 = 0
            r10 = 0
            r4.e(r5, r7, r8, r9, r10)
            long r0 = r11.f4963n
            long r4 = r11.l
            long r0 = r0 + r4
            r11.f4963n = r0
            r11.f4959i = r3
            r11.f4958h = r3
            goto L5
        L5c:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            r11.<init>()
            throw r11
        L62:
            int r0 = r12.a()
            int r5 = r11.f4959i
            r6 = 4
            int r5 = 4 - r5
            int r0 = java.lang.Math.min(r0, r5)
            byte[] r5 = r2.f1638a
            int r7 = r11.f4959i
            r12.k(r5, r7, r0)
            int r5 = r11.f4959i
            int r5 = r5 + r0
            r11.f4959i = r5
            if (r5 >= r6) goto L7e
            goto L5
        L7e:
            r2.N(r3)
            int r0 = r2.m()
            Z3.D$a r5 = r11.f4952b
            boolean r0 = r5.a(r0)
            if (r0 != 0) goto L93
            r11.f4959i = r3
            r11.f4958h = r1
            goto L5
        L93:
            int r0 = r5.f27969c
            r11.f4962m = r0
            boolean r0 = r11.f4960j
            if (r0 != 0) goto Le1
            int r0 = r5.f27973g
            long r7 = (long) r0
            r9 = 1000000(0xf4240, double:4.940656E-318)
            long r7 = r7 * r9
            int r0 = r5.f27970d
            long r9 = (long) r0
            long r7 = r7 / r9
            r11.l = r7
            z3.r$a r0 = new z3.r$a
            r0.<init>()
            java.lang.String r7 = r11.f4957g
            r0.f86947a = r7
            java.lang.String r7 = r11.f4955e
            java.lang.String r7 = p509z3.A.n(r7)
            r0.f86958m = r7
            java.lang.String r7 = r5.f27968b
            java.lang.String r7 = p509z3.A.n(r7)
            r0.f86959n = r7
            r7 = 4096(0x1000, float:5.74E-42)
            r0.f86960o = r7
            int r7 = r5.f27971e
            r0.f86931F = r7
            int r5 = r5.f27970d
            r0.f86932G = r5
            java.lang.String r5 = r11.f4953c
            r0.f86950d = r5
            int r5 = r11.f4954d
            r0.f86952f = r5
            z3.r r5 = new z3.r
            r5.<init>(r0)
            Z3.M r0 = r11.f4956f
            r0.f(r5)
            r11.f4960j = r1
        Le1:
            r2.N(r3)
            Z3.M r0 = r11.f4956f
            r0.b(r6, r2)
            r11.f4958h = r4
            goto L5
        Led:
            byte[] r0 = r12.f1638a
            int r5 = r12.f1639b
            int r6 = r12.f1640c
        Lf3:
            if (r5 >= r6) goto L127
            r7 = r0[r5]
            r8 = r7 & 255(0xff, float:3.57E-43)
            r9 = 255(0xff, float:3.57E-43)
            if (r8 != r9) goto Lff
            r8 = r1
            goto L100
        Lff:
            r8 = r3
        L100:
            boolean r9 = r11.f4961k
            if (r9 == 0) goto L10c
            r7 = r7 & 224(0xe0, float:3.14E-43)
            r9 = 224(0xe0, float:3.14E-43)
            if (r7 != r9) goto L10c
            r7 = r1
            goto L10d
        L10c:
            r7 = r3
        L10d:
            r11.f4961k = r8
            if (r7 == 0) goto L124
            int r6 = r5 + 1
            r12.N(r6)
            r11.f4961k = r3
            byte[] r2 = r2.f1638a
            r0 = r0[r5]
            r2[r1] = r0
            r11.f4959i = r4
            r11.f4958h = r1
            goto L5
        L124:
            int r5 = r5 + 1
            goto Lf3
        L127:
            r12.N(r6)
            goto L5
        L12c:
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
            r1.f4957g = r0
            r3.b()
            int r3 = r3.f4710d
            r0 = 1
            Z3.M r2 = r2.track(r3, r0)
            r1.f4956f = r2
            return
    }

    @Override // G4.InterfaceC1144l
    public final void packetStarted(long r1, int r3) {
            r0 = this;
            r0.f4963n = r1
            return
    }

    @Override // G4.InterfaceC1144l
    public final void seek() {
            r2 = this;
            r0 = 0
            r2.f4958h = r0
            r2.f4959i = r0
            r2.f4961k = r0
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.f4963n = r0
            return
    }
}
