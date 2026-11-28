package G4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r implements G4.InterfaceC1144l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f4930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3.K f4932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C3.I f4933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Z3.M f4934e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.lang.String f4935f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p509z3.r f4936g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4937h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4938i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4939j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4940k;
    public long l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f4941m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4942n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f4943o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4944p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f4945q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f4946r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4947s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f4948t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f4949u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public java.lang.String f4950v;

    public r(java.lang.String r2, int r3) {
            r1 = this;
            r1.<init>()
            r1.f4930a = r2
            r1.f4931b = r3
            C3.K r2 = new C3.K
            r3 = 1024(0x400, float:1.435E-42)
            r2.<init>(r3)
            r1.f4932c = r2
            C3.I r3 = new C3.I
            byte[] r2 = r2.f1638a
            int r0 = r2.length
            r3.<init>(r2, r0)
            r1.f4933d = r3
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r1.l = r2
            return
    }

    @Override // G4.InterfaceC1144l
    public final void b(C3.K r24) throws p509z3.B {
            r23 = this;
            r0 = r23
            Z3.M r1 = r0.f4934e
            r1.getClass()
        L7:
            int r1 = r24.a()
            if (r1 <= 0) goto L271
            int r1 = r0.f4937h
            r2 = 1
            r3 = 86
            if (r1 == 0) goto L265
            r4 = 2
            r5 = 0
            if (r1 == r2) goto L24c
            r3 = 3
            r6 = 8
            C3.K r7 = r0.f4932c
            C3.I r8 = r0.f4933d
            if (r1 == r4) goto L226
            if (r1 != r3) goto L220
            int r1 = r24.a()
            int r9 = r0.f4939j
            int r10 = r0.f4938i
            int r9 = r9 - r10
            int r1 = java.lang.Math.min(r1, r9)
            byte[] r9 = r8.f1630a
            int r10 = r0.f4938i
            r11 = r24
            r11.k(r9, r10, r1)
            int r9 = r0.f4938i
            int r9 = r9 + r1
            r0.f4938i = r9
            int r1 = r0.f4939j
            if (r9 != r1) goto L7
            r8.m(r5)
            boolean r1 = r8.f()
            r9 = 0
            if (r1 != 0) goto L19c
            r0.f4941m = r2
            int r1 = r8.g(r2)
            if (r1 != r2) goto L59
            int r10 = r8.g(r2)
            goto L5a
        L59:
            r10 = r5
        L5a:
            r0.f4942n = r10
            if (r10 != 0) goto L197
            if (r1 != r2) goto L69
            int r10 = r8.g(r4)
            int r10 = r10 + r2
            int r10 = r10 * r6
            r8.g(r10)
        L69:
            boolean r10 = r8.f()
            if (r10 == 0) goto L192
            r10 = 6
            int r12 = r8.g(r10)
            r0.f4943o = r12
            r12 = 4
            int r13 = r8.g(r12)
            int r14 = r8.g(r3)
            if (r13 != 0) goto L18d
            if (r14 != 0) goto L18d
            if (r1 != 0) goto Lff
            int r13 = r8.e()
            int r14 = r8.b()
            Z3.a$a r15 = Z3.C2793a.b(r8, r2)
            java.lang.String r5 = r15.f28023c
            r0.f4950v = r5
            int r5 = r15.f28021a
            r0.f4947s = r5
            int r5 = r15.f28022b
            r0.f4949u = r5
            int r5 = r8.b()
            int r14 = r14 - r5
            r8.m(r13)
            int r5 = r14 + 7
            int r5 = r5 / r6
            byte[] r5 = new byte[r5]
            r8.h(r14, r5)
            z3.r$a r13 = new z3.r$a
            r13.<init>()
            java.lang.String r14 = r0.f4935f
            r13.f86947a = r14
            java.lang.String r14 = "video/mp2t"
            java.lang.String r14 = p509z3.A.n(r14)
            r13.f86958m = r14
            java.lang.String r14 = "audio/mp4a-latm"
            java.lang.String r14 = p509z3.A.n(r14)
            r13.f86959n = r14
            java.lang.String r14 = r0.f4950v
            r13.f86956j = r14
            int r14 = r0.f4949u
            r13.f86931F = r14
            int r14 = r0.f4947s
            r13.f86932G = r14
            java.util.List r5 = java.util.Collections.singletonList(r5)
            r13.f86962q = r5
            java.lang.String r5 = r0.f4930a
            r13.f86950d = r5
            int r5 = r0.f4931b
            r13.f86952f = r5
            z3.r r5 = new z3.r
            r5.<init>(r13)
            z3.r r13 = r0.f4936g
            boolean r13 = r5.equals(r13)
            if (r13 != 0) goto L128
            r0.f4936g = r5
            int r13 = r5.f86886H
            long r13 = (long) r13
            r16 = 1024000000(0x3d090000, double:5.059232213E-315)
            long r13 = r16 / r13
            r0.f4948t = r13
            Z3.M r13 = r0.f4934e
            r13.f(r5)
            goto L128
        Lff:
            int r5 = r8.g(r4)
            int r5 = r5 + r2
            int r5 = r5 * r6
            int r5 = r8.g(r5)
            long r13 = (long) r5
            int r5 = (int) r13
            int r13 = r8.b()
            Z3.a$a r14 = Z3.C2793a.b(r8, r2)
            java.lang.String r15 = r14.f28023c
            r0.f4950v = r15
            int r15 = r14.f28021a
            r0.f4947s = r15
            int r14 = r14.f28022b
            r0.f4949u = r14
            int r14 = r8.b()
            int r13 = r13 - r14
            int r5 = r5 - r13
            r8.o(r5)
        L128:
            int r5 = r8.g(r3)
            r0.f4944p = r5
            if (r5 == 0) goto L153
            if (r5 == r2) goto L14d
            if (r5 == r3) goto L149
            if (r5 == r12) goto L149
            r3 = 5
            if (r5 == r3) goto L149
            if (r5 == r10) goto L145
            r3 = 7
            if (r5 != r3) goto L13f
            goto L145
        L13f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L145:
            r8.o(r2)
            goto L156
        L149:
            r8.o(r10)
            goto L156
        L14d:
            r3 = 9
            r8.o(r3)
            goto L156
        L153:
            r8.o(r6)
        L156:
            boolean r3 = r8.f()
            r0.f4945q = r3
            r12 = 0
            r0.f4946r = r12
            if (r3 == 0) goto L183
            if (r1 != r2) goto L172
            int r1 = r8.g(r4)
            int r1 = r1 + r2
            int r1 = r1 * r6
            int r1 = r8.g(r1)
            long r3 = (long) r1
            r0.f4946r = r3
            goto L183
        L172:
            boolean r1 = r8.f()
            long r3 = r0.f4946r
            long r3 = r3 << r6
            int r5 = r8.g(r6)
            long r12 = (long) r5
            long r3 = r3 + r12
            r0.f4946r = r3
            if (r1 != 0) goto L172
        L183:
            boolean r1 = r8.f()
            if (r1 == 0) goto L1a1
            r8.o(r6)
            goto L1a1
        L18d:
            z3.B r0 = p509z3.B.a(r9, r9)
            throw r0
        L192:
            z3.B r0 = p509z3.B.a(r9, r9)
            throw r0
        L197:
            z3.B r0 = p509z3.B.a(r9, r9)
            throw r0
        L19c:
            boolean r1 = r0.f4941m
            if (r1 != 0) goto L1a1
            goto L209
        L1a1:
            int r1 = r0.f4942n
            if (r1 != 0) goto L21b
            int r1 = r0.f4943o
            if (r1 != 0) goto L216
            int r1 = r0.f4944p
            if (r1 != 0) goto L211
            r1 = 0
        L1ae:
            int r3 = r8.g(r6)
            int r1 = r1 + r3
            r4 = 255(0xff, float:3.57E-43)
            if (r3 == r4) goto L20e
            int r3 = r8.e()
            r4 = r3 & 7
            if (r4 != 0) goto L1c5
            int r3 = r3 >> 3
            r7.N(r3)
            goto L1d0
        L1c5:
            byte[] r3 = r7.f1638a
            int r4 = r1 * 8
            r8.h(r4, r3)
            r3 = 0
            r7.N(r3)
        L1d0:
            Z3.M r3 = r0.f4934e
            r3.b(r1, r7)
            long r3 = r0.l
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L1e1
            goto L1e2
        L1e1:
            r2 = 0
        L1e2:
            F3.m.y(r2)
            Z3.M r2 = r0.f4934e
            long r3 = r0.l
            r21 = 0
            r22 = 0
            r19 = 1
            r20 = r1
            r16 = r2
            r17 = r3
            r16.e(r17, r19, r20, r21, r22)
            long r1 = r0.l
            long r3 = r0.f4948t
            long r1 = r1 + r3
            r0.l = r1
            boolean r1 = r0.f4945q
            if (r1 == 0) goto L209
            long r1 = r0.f4946r
            int r1 = (int) r1
            r8.o(r1)
        L209:
            r3 = 0
            r0.f4937h = r3
            goto L7
        L20e:
            r20 = r1
            goto L1ae
        L211:
            z3.B r0 = p509z3.B.a(r9, r9)
            throw r0
        L216:
            z3.B r0 = p509z3.B.a(r9, r9)
            throw r0
        L21b:
            z3.B r0 = p509z3.B.a(r9, r9)
            throw r0
        L220:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L226:
            r11 = r24
            int r1 = r0.f4940k
            r1 = r1 & (-225(0xffffffffffffff1f, float:NaN))
            int r1 = r1 << r6
            int r2 = r11.A()
            r1 = r1 | r2
            r0.f4939j = r1
            byte[] r2 = r7.f1638a
            int r2 = r2.length
            if (r1 <= r2) goto L245
            r7.K(r1)
            byte[] r1 = r7.f1638a
            r8.getClass()
            int r2 = r1.length
            r8.l(r1, r2)
        L245:
            r1 = 0
            r0.f4938i = r1
            r0.f4937h = r3
            goto L7
        L24c:
            r11 = r24
            int r1 = r11.A()
            r2 = r1 & 224(0xe0, float:3.14E-43)
            r5 = 224(0xe0, float:3.14E-43)
            if (r2 != r5) goto L25e
            r0.f4940k = r1
            r0.f4937h = r4
            goto L7
        L25e:
            if (r1 == r3) goto L7
            r3 = 0
            r0.f4937h = r3
            goto L7
        L265:
            r11 = r24
            int r1 = r11.A()
            if (r1 != r3) goto L7
            r0.f4937h = r2
            goto L7
        L271:
            return
    }

    @Override // G4.InterfaceC1144l
    public final void c(boolean r1) {
            r0 = this;
            return
    }

    @Override // G4.InterfaceC1144l
    public final void d(Z3.InterfaceC2808p r3, G4.K.c r4) {
            r2 = this;
            r4.a()
            r4.b()
            int r0 = r4.f4710d
            r1 = 1
            Z3.M r3 = r3.track(r0, r1)
            r2.f4934e = r3
            r4.b()
            java.lang.String r3 = r4.f4711e
            r2.f4935f = r3
            return
    }

    @Override // G4.InterfaceC1144l
    public final void packetStarted(long r1, int r3) {
            r0 = this;
            r0.l = r1
            return
    }

    @Override // G4.InterfaceC1144l
    public final void seek() {
            r3 = this;
            r0 = 0
            r3.f4937h = r0
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3.l = r1
            r3.f4941m = r0
            return
    }
}
