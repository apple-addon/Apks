package G4;

/* JADX INFO: renamed from: G4.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1134b implements G4.InterfaceC1144l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3.I f4720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3.K f4721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f4722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f4724e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.lang.String f4725f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Z3.M f4726g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4727h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4728i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4729j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f4730k;
    public p509z3.r l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4731m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f4732n;

    public C1134b(java.lang.String r3) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r0, r1, r3)
            return
    }

    public C1134b(java.lang.String r4, int r5, java.lang.String r6) {
            r3 = this;
            r3.<init>()
            C3.I r0 = new C3.I
            r1 = 128(0x80, float:1.8E-43)
            byte[] r2 = new byte[r1]
            r0.<init>(r2, r1)
            r3.f4720a = r0
            C3.K r1 = new C3.K
            byte[] r0 = r0.f1630a
            r1.<init>(r0)
            r3.f4721b = r1
            r0 = 0
            r3.f4727h = r0
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3.f4732n = r0
            r3.f4722c = r4
            r3.f4723d = r5
            r3.f4724e = r6
            return
    }

    @Override // G4.InterfaceC1144l
    public final void b(C3.K r23) {
            r22 = this;
            r0 = r22
            r1 = r23
            Z3.M r2 = r0.f4726g
            r2.getClass()
        L9:
            int r2 = r1.a()
            if (r2 <= 0) goto L3c4
            int r2 = r0.f4727h
            r3 = 2
            r4 = 1
            r5 = 11
            C3.K r6 = r0.f4721b
            r7 = 0
            if (r2 == 0) goto L38a
            if (r2 == r4) goto L60
            if (r2 == r3) goto L1f
            goto L9
        L1f:
            int r2 = r1.a()
            int r3 = r0.f4731m
            int r5 = r0.f4728i
            int r3 = r3 - r5
            int r2 = java.lang.Math.min(r2, r3)
            Z3.M r3 = r0.f4726g
            r3.b(r2, r1)
            int r3 = r0.f4728i
            int r3 = r3 + r2
            r0.f4728i = r3
            int r2 = r0.f4731m
            if (r3 != r2) goto L9
            long r2 = r0.f4732n
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 == 0) goto L46
            goto L47
        L46:
            r4 = r7
        L47:
            F3.m.y(r4)
            Z3.M r8 = r0.f4726g
            long r9 = r0.f4732n
            int r12 = r0.f4731m
            r14 = 0
            r11 = 1
            r13 = 0
            r8.e(r9, r11, r12, r13, r14)
            long r2 = r0.f4732n
            long r4 = r0.f4730k
            long r2 = r2 + r4
            r0.f4732n = r2
            r0.f4727h = r7
            goto L9
        L60:
            byte[] r2 = r6.f1638a
            int r8 = r1.a()
            int r9 = r0.f4728i
            r10 = 128(0x80, float:1.8E-43)
            int r9 = 128 - r9
            int r8 = java.lang.Math.min(r8, r9)
            int r9 = r0.f4728i
            r1.k(r2, r9, r8)
            int r2 = r0.f4728i
            int r2 = r2 + r8
            r0.f4728i = r2
            if (r2 != r10) goto L9
            C3.I r2 = r0.f4720a
            r2.m(r7)
            int r8 = r2.e()
            r9 = 40
            r2.o(r9)
            r9 = 5
            int r11 = r2.g(r9)
            r12 = 10
            if (r11 <= r12) goto L95
            r11 = r4
            goto L96
        L95:
            r11 = r7
        L96:
            r2.m(r8)
            int[] r8 = Z3.C2794b.f28027d
            int[] r13 = Z3.C2794b.f28025b
            java.lang.String r14 = "audio/ac3"
            r15 = 8
            r7 = 3
            if (r11 == 0) goto L2c4
            r11 = 16
            r2.o(r11)
            int r10 = r2.g(r3)
            if (r10 == 0) goto Lb9
            if (r10 == r4) goto Lb7
            if (r10 == r3) goto Lb5
            r10 = -1
            goto Lba
        Lb5:
            r10 = r3
            goto Lba
        Lb7:
            r10 = r4
            goto Lba
        Lb9:
            r10 = 0
        Lba:
            r2.o(r7)
            int r5 = r2.g(r5)
            int r5 = r5 + r4
            int r5 = r5 * r3
            int r11 = r2.g(r3)
            if (r11 != r7) goto Ld5
            int[] r13 = Z3.C2794b.f28026c
            int r16 = r2.g(r3)
            r13 = r13[r16]
            r19 = r7
            r3 = 6
            goto Le3
        Ld5:
            int r16 = r2.g(r3)
            int[] r18 = Z3.C2794b.f28024a
            r18 = r18[r16]
            r13 = r13[r11]
            r19 = r16
            r3 = r18
        Le3:
            int r4 = r3 * 256
            int r16 = r5 * r13
            int r20 = r3 * 32
            int r16 = r16 / r20
            int r9 = r2.g(r7)
            boolean r21 = r2.f()
            r8 = r8[r9]
            int r8 = r8 + r21
            r2.o(r12)
            boolean r12 = r2.f()
            if (r12 == 0) goto L103
            r2.o(r15)
        L103:
            if (r9 != 0) goto L112
            r12 = 5
            r2.o(r12)
            boolean r12 = r2.f()
            if (r12 == 0) goto L112
            r2.o(r15)
        L112:
            r12 = 1
            if (r10 != r12) goto L120
            boolean r12 = r2.f()
            if (r12 == 0) goto L120
            r12 = 16
            r2.o(r12)
        L120:
            boolean r12 = r2.f()
            if (r12 == 0) goto L254
            r12 = 2
            if (r9 <= r12) goto L12c
            r2.o(r12)
        L12c:
            r18 = r9 & 1
            if (r18 == 0) goto L137
            if (r9 <= r12) goto L137
            r12 = 6
            r2.o(r12)
            goto L138
        L137:
            r12 = 6
        L138:
            r17 = r9 & 4
            if (r17 == 0) goto L13f
            r2.o(r12)
        L13f:
            if (r21 == 0) goto L14b
            boolean r12 = r2.f()
            if (r12 == 0) goto L14b
            r12 = 5
            r2.o(r12)
        L14b:
            if (r10 != 0) goto L254
            boolean r12 = r2.f()
            if (r12 == 0) goto L158
            r12 = 6
            r2.o(r12)
            goto L159
        L158:
            r12 = 6
        L159:
            if (r9 != 0) goto L164
            boolean r17 = r2.f()
            if (r17 == 0) goto L164
            r2.o(r12)
        L164:
            boolean r17 = r2.f()
            if (r17 == 0) goto L16d
            r2.o(r12)
        L16d:
            r12 = 2
            int r15 = r2.g(r12)
            r7 = 1
            if (r15 != r7) goto L17c
            r7 = 5
            r2.o(r7)
            r15 = r12
            goto L21d
        L17c:
            r7 = 5
            if (r15 != r12) goto L187
            r12 = 12
            r2.o(r12)
        L184:
            r15 = 2
            goto L21d
        L187:
            r12 = 3
            if (r15 != r12) goto L184
            int r12 = r2.g(r7)
            boolean r15 = r2.f()
            if (r15 == 0) goto L1f1
            r2.o(r7)
            boolean r7 = r2.f()
            if (r7 == 0) goto L1a2
            r7 = 4
            r2.o(r7)
            goto L1a3
        L1a2:
            r7 = 4
        L1a3:
            boolean r15 = r2.f()
            if (r15 == 0) goto L1ac
            r2.o(r7)
        L1ac:
            boolean r15 = r2.f()
            if (r15 == 0) goto L1b5
            r2.o(r7)
        L1b5:
            boolean r15 = r2.f()
            if (r15 == 0) goto L1be
            r2.o(r7)
        L1be:
            boolean r15 = r2.f()
            if (r15 == 0) goto L1c7
            r2.o(r7)
        L1c7:
            boolean r15 = r2.f()
            if (r15 == 0) goto L1d0
            r2.o(r7)
        L1d0:
            boolean r15 = r2.f()
            if (r15 == 0) goto L1d9
            r2.o(r7)
        L1d9:
            boolean r15 = r2.f()
            if (r15 == 0) goto L1f1
            boolean r15 = r2.f()
            if (r15 == 0) goto L1e8
            r2.o(r7)
        L1e8:
            boolean r15 = r2.f()
            if (r15 == 0) goto L1f1
            r2.o(r7)
        L1f1:
            boolean r7 = r2.f()
            if (r7 == 0) goto L212
            r7 = 5
            r2.o(r7)
            boolean r7 = r2.f()
            if (r7 == 0) goto L212
            r7 = 7
            r2.o(r7)
            boolean r7 = r2.f()
            if (r7 == 0) goto L212
            r7 = 8
            r2.o(r7)
        L210:
            r15 = 2
            goto L215
        L212:
            r7 = 8
            goto L210
        L215:
            int r12 = r12 + r15
            int r12 = r12 * r7
            r2.o(r12)
            r2.c()
        L21d:
            if (r9 >= r15) goto L235
            boolean r7 = r2.f()
            r12 = 14
            if (r7 == 0) goto L22a
            r2.o(r12)
        L22a:
            if (r9 != 0) goto L235
            boolean r7 = r2.f()
            if (r7 == 0) goto L235
            r2.o(r12)
        L235:
            boolean r7 = r2.f()
            if (r7 == 0) goto L254
            r7 = r19
            if (r7 != 0) goto L244
            r12 = 5
            r2.o(r12)
            goto L256
        L244:
            r15 = 0
        L245:
            r12 = 5
            if (r15 >= r3) goto L256
            boolean r19 = r2.f()
            if (r19 == 0) goto L251
            r2.o(r12)
        L251:
            int r15 = r15 + 1
            goto L245
        L254:
            r7 = r19
        L256:
            boolean r3 = r2.f()
            if (r3 == 0) goto L28d
            r12 = 5
            r2.o(r12)
            r12 = 2
            if (r9 != r12) goto L267
            r3 = 4
            r2.o(r3)
        L267:
            r3 = 6
            if (r9 < r3) goto L26d
            r2.o(r12)
        L26d:
            boolean r3 = r2.f()
            if (r3 == 0) goto L279
            r3 = 8
            r2.o(r3)
            goto L27b
        L279:
            r3 = 8
        L27b:
            if (r9 != 0) goto L286
            boolean r9 = r2.f()
            if (r9 == 0) goto L286
            r2.o(r3)
        L286:
            r12 = 3
            if (r11 >= r12) goto L28e
            r2.n()
            goto L28e
        L28d:
            r12 = 3
        L28e:
            if (r10 != 0) goto L295
            if (r7 == r12) goto L295
            r2.n()
        L295:
            r15 = 2
            if (r10 != r15) goto L2a2
            if (r7 == r12) goto L2a0
            boolean r3 = r2.f()
            if (r3 == 0) goto L2a2
        L2a0:
            r12 = 6
            goto L2a4
        L2a2:
            r12 = 6
            goto L2a7
        L2a4:
            r2.o(r12)
        L2a7:
            boolean r3 = r2.f()
            if (r3 == 0) goto L2bf
            int r3 = r2.g(r12)
            r7 = 1
            if (r3 != r7) goto L2bf
            r3 = 8
            int r2 = r2.g(r3)
            if (r2 != r7) goto L2bf
            java.lang.String r2 = "audio/eac3-joc"
            goto L2c1
        L2bf:
            java.lang.String r2 = "audio/eac3"
        L2c1:
            r7 = r16
            goto L31e
        L2c4:
            r3 = 32
            r2.o(r3)
            r12 = 2
            int r3 = r2.g(r12)
            r12 = 3
            if (r3 != r12) goto L2d4
            r4 = 0
        L2d2:
            r12 = 6
            goto L2d6
        L2d4:
            r4 = r14
            goto L2d2
        L2d6:
            int r5 = r2.g(r12)
            int[] r7 = Z3.C2794b.f28028e
            int r9 = r5 / 2
            r7 = r7[r9]
            int r7 = r7 * 1000
            int r5 = Z3.C2794b.a(r3, r5)
            r9 = 8
            r2.o(r9)
            r12 = 3
            int r9 = r2.g(r12)
            r10 = r9 & 1
            if (r10 == 0) goto L2fc
            r12 = 1
            if (r9 == r12) goto L2fc
            r12 = 2
            r2.o(r12)
            goto L2fd
        L2fc:
            r12 = 2
        L2fd:
            r10 = r9 & 4
            if (r10 == 0) goto L304
            r2.o(r12)
        L304:
            if (r9 != r12) goto L309
            r2.o(r12)
        L309:
            r12 = 3
            if (r3 >= r12) goto L30f
            r15 = r13[r3]
            goto L310
        L30f:
            r15 = -1
        L310:
            boolean r2 = r2.f()
            r3 = r8[r9]
            int r8 = r3 + r2
            r2 = 1536(0x600, float:2.152E-42)
            r13 = r4
            r4 = r2
            r2 = r13
            r13 = r15
        L31e:
            z3.r r3 = r0.l
            if (r3 == 0) goto L332
            int r9 = r3.f86885G
            if (r8 != r9) goto L332
            int r9 = r3.f86886H
            if (r13 != r9) goto L332
            java.lang.String r3 = r3.f86915o
            boolean r3 = java.util.Objects.equals(r2, r3)
            if (r3 != 0) goto L36b
        L332:
            z3.r$a r3 = new z3.r$a
            r3.<init>()
            java.lang.String r9 = r0.f4725f
            r3.f86947a = r9
            java.lang.String r9 = r0.f4724e
            java.lang.String r9 = p509z3.A.n(r9)
            r3.f86958m = r9
            java.lang.String r9 = p509z3.A.n(r2)
            r3.f86959n = r9
            r3.f86931F = r8
            r3.f86932G = r13
            java.lang.String r8 = r0.f4722c
            r3.f86950d = r8
            int r8 = r0.f4723d
            r3.f86952f = r8
            r3.f86955i = r7
            boolean r2 = r14.equals(r2)
            if (r2 == 0) goto L35f
            r3.f86954h = r7
        L35f:
            z3.r r2 = new z3.r
            r2.<init>(r3)
            r0.l = r2
            Z3.M r3 = r0.f4726g
            r3.f(r2)
        L36b:
            r0.f4731m = r5
            r2 = 1000000(0xf4240, double:4.940656E-318)
            long r4 = (long) r4
            long r4 = r4 * r2
            z3.r r2 = r0.l
            int r2 = r2.f86886H
            long r2 = (long) r2
            long r4 = r4 / r2
            r0.f4730k = r4
            r2 = 0
            r6.N(r2)
            Z3.M r2 = r0.f4726g
            r3 = 128(0x80, float:1.8E-43)
            r2.b(r3, r6)
            r12 = 2
            r0.f4727h = r12
            goto L9
        L38a:
            int r2 = r1.a()
            if (r2 <= 0) goto L9
            boolean r2 = r0.f4729j
            if (r2 != 0) goto L3a0
            int r2 = r1.A()
            if (r2 != r5) goto L39c
            r12 = 1
            goto L39d
        L39c:
            r12 = 0
        L39d:
            r0.f4729j = r12
            goto L38a
        L3a0:
            int r2 = r1.A()
            r3 = 119(0x77, float:1.67E-43)
            if (r2 != r3) goto L3b9
            r12 = 0
            r0.f4729j = r12
            r7 = 1
            r0.f4727h = r7
            byte[] r2 = r6.f1638a
            r2[r12] = r5
            r2[r7] = r3
            r15 = 2
            r0.f4728i = r15
            goto L9
        L3b9:
            r7 = 1
            r12 = 0
            r15 = 2
            if (r2 != r5) goto L3c0
            r2 = r7
            goto L3c1
        L3c0:
            r2 = r12
        L3c1:
            r0.f4729j = r2
            goto L38a
        L3c4:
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
            r1.f4725f = r0
            r3.b()
            int r3 = r3.f4710d
            r0 = 1
            Z3.M r2 = r2.track(r3, r0)
            r1.f4726g = r2
            return
    }

    @Override // G4.InterfaceC1144l
    public final void packetStarted(long r1, int r3) {
            r0 = this;
            r0.f4732n = r1
            return
    }

    @Override // G4.InterfaceC1144l
    public final void seek() {
            r2 = this;
            r0 = 0
            r2.f4727h = r0
            r2.f4728i = r0
            r2.f4729j = r0
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.f4732n = r0
            return
    }
}
