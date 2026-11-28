package G4;

/* JADX INFO: renamed from: G4.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1142j implements G4.InterfaceC1144l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3.K f4783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicInteger f4784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f4785c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4786d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f4787e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.lang.String f4788f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Z3.M f4789g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4790h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4791i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4792j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f4793k;
    public p509z3.r l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4794m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4795n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f4796o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4797p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f4798q;

    public C1142j(java.lang.String r3, int r4, int r5) {
            r2 = this;
            r2.<init>()
            C3.K r0 = new C3.K
            byte[] r5 = new byte[r5]
            r0.<init>(r5)
            r2.f4783a = r0
            r5 = 0
            r2.f4790h = r5
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.f4798q = r0
            java.util.concurrent.atomic.AtomicInteger r5 = new java.util.concurrent.atomic.AtomicInteger
            r5.<init>()
            r2.f4784b = r5
            r5 = -1
            r2.f4796o = r5
            r2.f4797p = r5
            r2.f4785c = r3
            r2.f4786d = r4
            java.lang.String r3 = "video/mp2t"
            r2.f4787e = r3
            return
    }

    public final boolean a(C3.K r3, byte[] r4, int r5) {
            r2 = this;
            int r0 = r3.a()
            int r1 = r2.f4791i
            int r1 = r5 - r1
            int r0 = java.lang.Math.min(r0, r1)
            int r1 = r2.f4791i
            r3.k(r4, r1, r0)
            int r3 = r2.f4791i
            int r3 = r3 + r0
            r2.f4791i = r3
            if (r3 != r5) goto L1a
            r2 = 1
            return r2
        L1a:
            r2 = 0
            return r2
    }

    @Override // G4.InterfaceC1144l
    public final void b(C3.K r41) throws p509z3.B {
            r40 = this;
            r0 = r40
            r1 = r41
            r4 = 4
            r8 = 1
            Z3.M r9 = r0.f4789g
            r9.getClass()
        Lb:
            int r9 = r1.a()
            if (r9 <= 0) goto L4db
            int r9 = r0.f4790h
            r16 = 32000(0x7d00, float:4.4842E-41)
            r17 = 44100(0xac44, float:6.1797E-41)
            r18 = 48000(0xbb80, float:6.7262E-41)
            r19 = 16
            r12 = 5
            r14 = 32
            r21 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r23 = -1
            r10 = 2
            r2 = 0
            r27 = 12
            C3.K r7 = r0.f4783a
            switch(r9) {
                case 0: goto L473;
                case 1: goto L37e;
                case 2: goto L353;
                case 3: goto L205;
                case 4: goto L1d4;
                case 5: goto L79;
                case 6: goto L36;
                default: goto L30;
            }
        L30:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L36:
            int r3 = r1.a()
            int r5 = r0.f4794m
            int r7 = r0.f4791i
            int r5 = r5 - r7
            int r3 = java.lang.Math.min(r3, r5)
            Z3.M r5 = r0.f4789g
            r5.b(r3, r1)
            int r5 = r0.f4791i
            int r5 = r5 + r3
            r0.f4791i = r5
            int r3 = r0.f4794m
            if (r5 != r3) goto Lb
            long r9 = r0.f4798q
            int r3 = (r9 > r21 ? 1 : (r9 == r21 ? 0 : -1))
            if (r3 == 0) goto L59
            r3 = r8
            goto L5a
        L59:
            r3 = r2
        L5a:
            F3.m.y(r3)
            Z3.M r9 = r0.f4789g
            long r10 = r0.f4798q
            int r3 = r0.f4795n
            if (r3 != r4) goto L67
            r12 = r2
            goto L68
        L67:
            r12 = r8
        L68:
            int r13 = r0.f4794m
            r14 = 0
            r15 = 0
            r9.e(r10, r12, r13, r14, r15)
            long r9 = r0.f4798q
            long r11 = r0.f4793k
            long r9 = r9 + r11
            r0.f4798q = r9
            r0.f4790h = r2
            goto Lb
        L79:
            byte[] r9 = r7.f1638a
            int r12 = r0.f4797p
            boolean r9 = r0.a(r1, r9, r12)
            if (r9 == 0) goto Lb
            byte[] r9 = r7.f1638a
            java.util.concurrent.atomic.AtomicInteger r12 = r0.f4784b
            r28 = r4
            C3.I r4 = Z3.C2805m.c(r9)
            int r14 = r4.g(r14)
            r29 = 8
            r6 = 1078008818(0x40411bf2, float:3.0173306)
            if (r14 != r6) goto L9a
            r6 = r8
            goto L9b
        L9a:
            r6 = r2
        L9b:
            int[] r14 = Z3.C2805m.f28112e
            int r14 = Z3.C2805m.d(r4, r14)
            int r24 = r14 + 1
            if (r6 == 0) goto L177
            boolean r20 = r4.f()
            if (r20 == 0) goto L170
            int r3 = r14 + (-1)
            r20 = r9[r3]
            int r20 = r20 << 8
            r25 = 65535(0xffff, float:9.1834E-41)
            r20 = r20 & r25
            r14 = r9[r14]
            r14 = r14 & 255(0xff, float:3.57E-43)
            r14 = r20 | r14
            int r20 = C3.d0.f1720a
            r5 = r2
            r2 = r25
        Lc1:
            if (r5 >= r3) goto Lef
            r15 = r9[r5]
            r11 = r15 & 255(0xff, float:3.57E-43)
            int r11 = r11 >> 4
            int r13 = r2 >> 12
            r13 = r13 & 255(0xff, float:3.57E-43)
            r11 = r11 ^ r13
            r11 = r11 & 255(0xff, float:3.57E-43)
            int r2 = r2 << 4
            r2 = r2 & r25
            int[] r13 = C3.d0.f1733o
            r11 = r13[r11]
            r2 = r2 ^ r11
            r2 = r2 & r25
            r11 = r15 & 15
            int r15 = r2 >> 12
            r15 = r15 & 255(0xff, float:3.57E-43)
            r11 = r11 ^ r15
            r11 = r11 & 255(0xff, float:3.57E-43)
            int r2 = r2 << 4
            r2 = r2 & r25
            r11 = r13[r11]
            r2 = r2 ^ r11
            r2 = r2 & r25
            int r5 = r5 + r8
            goto Lc1
        Lef:
            if (r14 != r2) goto L168
            int r2 = r4.g(r10)
            if (r2 == 0) goto L116
            if (r2 == r8) goto L113
            if (r2 != r10) goto Lff
            r3 = 384(0x180, float:5.38E-43)
        Lfd:
            r2 = 3
            goto L119
        Lff:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unsupported base duration index in DTS UHD header: "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r1 = 0
            z3.B r0 = p509z3.B.a(r1, r0)
            throw r0
        L113:
            r3 = 480(0x1e0, float:6.73E-43)
            goto Lfd
        L116:
            r2 = 3
            r3 = 512(0x200, float:7.17E-43)
        L119:
            int r5 = r4.g(r2)
            int r5 = r5 + r8
            int r5 = r5 * r3
            int r2 = r4.g(r10)
            if (r2 == 0) goto L143
            if (r2 == r8) goto L140
            if (r2 != r10) goto L12c
            r2 = r18
            goto L145
        L12c:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unsupported clock rate index in DTS UHD header: "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r1 = 0
            z3.B r0 = p509z3.B.a(r1, r0)
            throw r0
        L140:
            r2 = r17
            goto L145
        L143:
            r2 = r16
        L145:
            boolean r3 = r4.f()
            if (r3 == 0) goto L150
            r3 = 36
            r4.o(r3)
        L150:
            int r3 = r4.g(r10)
            int r3 = r8 << r3
            int r14 = r2 * r3
            long r9 = (long) r5
            long r2 = (long) r2
            java.math.RoundingMode r38 = java.math.RoundingMode.DOWN
            r34 = 1000000(0xf4240, double:4.940656E-318)
            r36 = r2
            r32 = r9
            long r2 = C3.d0.V(r32, r34, r36, r38)
            goto L17c
        L168:
            java.lang.String r0 = "CRC check failed"
            r1 = 0
            z3.B r0 = p509z3.B.a(r1, r0)
            throw r0
        L170:
            java.lang.String r0 = "Only supports full channel mask-based audio presentation"
            z3.B r0 = p509z3.B.c(r0)
            throw r0
        L177:
            r2 = r21
            r14 = -2147483647(0xffffffff80000001, float:-1.4E-45)
        L17c:
            r5 = 0
            r9 = 0
        L17e:
            if (r5 >= r6) goto L189
            int[] r10 = Z3.C2805m.f28113f
            int r10 = Z3.C2805m.d(r4, r10)
            int r9 = r9 + r10
            int r5 = r5 + r8
            goto L17e
        L189:
            if (r6 == 0) goto L194
            int[] r5 = Z3.C2805m.f28114g
            int r5 = Z3.C2805m.d(r4, r5)
            r12.set(r5)
        L194:
            int r5 = r12.get()
            if (r5 == 0) goto L1a1
            int[] r5 = Z3.C2805m.f28115h
            int r4 = Z3.C2805m.d(r4, r5)
            goto L1a2
        L1a1:
            r4 = 0
        L1a2:
            int r9 = r9 + r4
            int r15 = r9 + r24
            Z3.m$a r9 = new Z3.m$a
            java.lang.String r13 = "audio/vnd.dts.uhd;profile=p2"
            r10 = 2
            r11 = r2
            r9.<init>(r10, r11, r13, r14, r15)
            int r2 = r0.f4795n
            r3 = 3
            if (r2 != r3) goto L1b6
            r0.e(r9)
        L1b6:
            r0.f4794m = r15
            int r2 = (r11 > r21 ? 1 : (r11 == r21 ? 0 : -1))
            if (r2 != 0) goto L1bf
            r12 = 0
            goto L1c0
        L1bf:
            r12 = r11
        L1c0:
            r0.f4793k = r12
            r2 = 0
            r7.N(r2)
            Z3.M r2 = r0.f4789g
            int r3 = r0.f4797p
            r2.b(r3, r7)
            r2 = 6
            r0.f4790h = r2
        L1d0:
            r4 = r28
            goto Lb
        L1d4:
            r28 = r4
            r2 = 6
            r29 = 8
            byte[] r3 = r7.f1638a
            boolean r2 = r0.a(r1, r3, r2)
            if (r2 == 0) goto L1d0
            byte[] r2 = r7.f1638a
            C3.I r2 = Z3.C2805m.c(r2)
            r2.o(r14)
            int[] r3 = Z3.C2805m.f28116i
            int r2 = Z3.C2805m.d(r2, r3)
            int r2 = r2 + r8
            r0.f4797p = r2
            int r3 = r0.f4791i
            if (r3 <= r2) goto L202
            int r2 = r3 - r2
            int r3 = r3 - r2
            r0.f4791i = r3
            int r3 = r1.f1639b
            int r3 = r3 - r2
            r1.N(r3)
        L202:
            r0.f4790h = r12
            goto L1d0
        L205:
            r28 = r4
            r29 = 8
            byte[] r2 = r7.f1638a
            int r3 = r0.f4796o
            boolean r2 = r0.a(r1, r2, r3)
            if (r2 == 0) goto L350
            byte[] r2 = r7.f1638a
            C3.I r2 = Z3.C2805m.c(r2)
            r3 = 40
            r2.o(r3)
            int r3 = r2.g(r10)
            boolean r4 = r2.f()
            if (r4 != 0) goto L22d
            r4 = r19
            r5 = r29
            goto L231
        L22d:
            r4 = 20
            r5 = r27
        L231:
            r2.o(r5)
            int r5 = r2.g(r4)
            int r39 = r5 + 1
            boolean r5 = r2.f()
            if (r5 == 0) goto L29f
            int r6 = r2.g(r10)
            r9 = 3
            int r11 = r2.g(r9)
            int r11 = r11 + r8
            r13 = 512(0x200, float:7.17E-43)
            int r11 = r11 * r13
            boolean r13 = r2.f()
            if (r13 == 0) goto L258
            r13 = 36
            r2.o(r13)
        L258:
            int r13 = r2.g(r9)
            int r13 = r13 + r8
            int r9 = r2.g(r9)
            int r9 = r9 + r8
            if (r13 != r8) goto L298
            if (r9 != r8) goto L298
            int r3 = r3 + r8
            int r9 = r2.g(r3)
            r13 = 0
        L26c:
            if (r13 >= r3) goto L27c
            int r14 = r9 >> r13
            r14 = r14 & r8
            if (r14 != r8) goto L278
            r14 = r29
            r2.o(r14)
        L278:
            int r13 = r13 + r8
            r29 = 8
            goto L26c
        L27c:
            boolean r3 = r2.f()
            if (r3 == 0) goto L2a2
            r2.o(r10)
            int r3 = r2.g(r10)
            int r3 = r3 + r8
            int r3 = r3 << r10
            int r9 = r2.g(r10)
            int r9 = r9 + r8
            r13 = 0
        L291:
            if (r13 >= r9) goto L2a2
            r2.o(r3)
            int r13 = r13 + r8
            goto L291
        L298:
            java.lang.String r0 = "Multiple audio presentations or assets not supported"
            z3.B r0 = p509z3.B.c(r0)
            throw r0
        L29f:
            r6 = r23
            r11 = 0
        L2a2:
            r2.o(r4)
            r3 = r27
            r2.o(r3)
            if (r5 == 0) goto L2ea
            boolean r4 = r2.f()
            if (r4 == 0) goto L2b7
            r4 = r28
            r2.o(r4)
        L2b7:
            boolean r4 = r2.f()
            if (r4 == 0) goto L2c2
            r4 = 24
            r2.o(r4)
        L2c2:
            boolean r4 = r2.f()
            if (r4 == 0) goto L2d2
            r4 = 10
            int r4 = r2.g(r4)
            int r4 = r4 + r8
            r2.p(r4)
        L2d2:
            r2.o(r12)
            int[] r4 = Z3.C2805m.f28111d
            r9 = 4
            int r12 = r2.g(r9)
            r14 = r4[r12]
            r4 = 8
            int r2 = r2.g(r4)
            int r2 = r2 + r8
            r34 = r2
            r38 = r14
            goto L2ef
        L2ea:
            r34 = r23
            r38 = -2147483647(0xffffffff80000001, float:-1.4E-45)
        L2ef:
            if (r5 == 0) goto L325
            if (r6 == 0) goto L311
            if (r6 == r8) goto L30e
            if (r6 != r10) goto L2fa
            r2 = r18
            goto L313
        L2fa:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unsupported reference clock code in DTS HD header: "
            r0.<init>(r1)
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            r1 = 0
            z3.B r0 = p509z3.B.a(r1, r0)
            throw r0
        L30e:
            r2 = r17
            goto L313
        L311:
            r2 = r16
        L313:
            long r12 = (long) r11
            long r4 = (long) r2
            int r2 = C3.d0.f1720a
            java.math.RoundingMode r18 = java.math.RoundingMode.DOWN
            r14 = 1000000(0xf4240, double:4.940656E-318)
            r16 = r4
            long r4 = C3.d0.V(r12, r14, r16, r18)
            r35 = r4
            goto L327
        L325:
            r35 = r21
        L327:
            Z3.m$a r33 = new Z3.m$a
            java.lang.String r37 = "audio/vnd.dts.hd;profile=lbr"
            r33.<init>(r34, r35, r37, r38, r39)
            r2 = r33
            r5 = r39
            r0.e(r2)
            r0.f4794m = r5
            int r2 = (r35 > r21 ? 1 : (r35 == r21 ? 0 : -1))
            if (r2 != 0) goto L33e
            r12 = 0
            goto L340
        L33e:
            r12 = r35
        L340:
            r0.f4793k = r12
            r2 = 0
            r7.N(r2)
            Z3.M r2 = r0.f4789g
            int r4 = r0.f4796o
            r2.b(r4, r7)
            r2 = 6
            r0.f4790h = r2
        L350:
            r4 = 4
            goto Lb
        L353:
            r3 = r27
            byte[] r2 = r7.f1638a
            r4 = 7
            boolean r2 = r0.a(r1, r2, r4)
            if (r2 == 0) goto L350
            byte[] r2 = r7.f1638a
            C3.I r2 = Z3.C2805m.c(r2)
            r4 = 42
            r2.o(r4)
            boolean r4 = r2.f()
            if (r4 == 0) goto L371
            r4 = r3
            goto L373
        L371:
            r4 = 8
        L373:
            int r2 = r2.g(r4)
            int r2 = r2 + r8
            r0.f4796o = r2
            r2 = 3
            r0.f4790h = r2
            goto L350
        L37e:
            r3 = r27
            byte[] r2 = r7.f1638a
            r4 = 18
            boolean r2 = r0.a(r1, r2, r4)
            if (r2 == 0) goto L350
            byte[] r2 = r7.f1638a
            z3.r r5 = r0.l
            r6 = 60
            if (r5 != 0) goto L403
            java.lang.String r5 = r0.f4788f
            C3.I r9 = Z3.C2805m.c(r2)
            r9.o(r6)
            r11 = 6
            int r13 = r9.g(r11)
            int[] r11 = Z3.C2805m.f28108a
            r11 = r11[r13]
            r13 = 4
            int r15 = r9.g(r13)
            int[] r13 = Z3.C2805m.f28109b
            r13 = r13[r15]
            int r15 = r9.g(r12)
            r3 = 29
            if (r15 < r3) goto L3ba
            r3 = r23
        L3b7:
            r15 = 10
            goto L3c2
        L3ba:
            int[] r3 = Z3.C2805m.f28110c
            r3 = r3[r15]
            int r3 = r3 * 1000
            int r3 = r3 / r10
            goto L3b7
        L3c2:
            r9.o(r15)
            int r9 = r9.g(r10)
            if (r9 <= 0) goto L3cd
            r9 = r8
            goto L3ce
        L3cd:
            r9 = 0
        L3ce:
            int r11 = r11 + r9
            z3.r$a r9 = new z3.r$a
            r9.<init>()
            r9.f86947a = r5
            java.lang.String r5 = r0.f4787e
            java.lang.String r5 = p509z3.A.n(r5)
            r9.f86958m = r5
            java.lang.String r5 = "audio/vnd.dts"
            java.lang.String r5 = p509z3.A.n(r5)
            r9.f86959n = r5
            r9.f86954h = r3
            r9.f86931F = r11
            r9.f86932G = r13
            r3 = 0
            r9.f86963r = r3
            java.lang.String r3 = r0.f4785c
            r9.f86950d = r3
            int r3 = r0.f4786d
            r9.f86952f = r3
            z3.r r3 = new z3.r
            r3.<init>(r9)
            r0.l = r3
            Z3.M r5 = r0.f4789g
            r5.f(r3)
        L403:
            int r3 = Z3.C2805m.a(r2)
            r0.f4794m = r3
            r31 = 0
            r3 = r2[r31]
            r5 = -2
            if (r3 == r5) goto L445
            r5 = r23
            if (r3 == r5) goto L438
            r9 = 31
            if (r3 == r9) goto L428
            r28 = 4
            r3 = r2[r28]
            r3 = r3 & r8
            r30 = 6
            int r3 = r3 << 6
            r2 = r2[r12]
        L423:
            r2 = r2 & 252(0xfc, float:3.53E-43)
        L425:
            int r2 = r2 >> r10
            r2 = r2 | r3
            goto L453
        L428:
            r28 = 4
            r30 = 6
            r3 = r2[r12]
            r24 = 7
            r3 = r3 & 7
            int r3 = r3 << 4
            r2 = r2[r30]
        L436:
            r2 = r2 & r6
            goto L425
        L438:
            r24 = 7
            r28 = 4
            r3 = r2[r28]
            r3 = r3 & 7
            int r3 = r3 << 4
            r2 = r2[r24]
            goto L436
        L445:
            r5 = r23
            r28 = 4
            r3 = r2[r12]
            r3 = r3 & r8
            r30 = 6
            int r3 = r3 << 6
            r2 = r2[r28]
            goto L423
        L453:
            int r2 = r2 + r8
            int r2 = r2 * r14
            long r2 = (long) r2
            z3.r r6 = r0.l
            int r6 = r6.f86886H
            long r2 = C3.d0.T(r6, r2)
            int r2 = Yf.b.i1(r2)
            long r2 = (long) r2
            r0.f4793k = r2
            r2 = 0
            r7.N(r2)
            Z3.M r2 = r0.f4789g
            r2.b(r4, r7)
            r2 = 6
            r0.f4790h = r2
            goto L350
        L473:
            r5 = r23
        L475:
            int r2 = r1.a()
            if (r2 <= 0) goto L4d5
            int r2 = r0.f4792j
            r29 = 8
            int r2 = r2 << 8
            r0.f4792j = r2
            int r3 = r1.A()
            r2 = r2 | r3
            r0.f4792j = r2
            int r2 = Z3.C2805m.b(r2)
            r0.f4795n = r2
            if (r2 == 0) goto L4d0
            byte[] r3 = r7.f1638a
            int r4 = r0.f4792j
            r26 = 24
            int r6 = r4 >> 24
            r6 = r6 & 255(0xff, float:3.57E-43)
            byte r6 = (byte) r6
            r31 = 0
            r3[r31] = r6
            int r6 = r4 >> 16
            r6 = r6 & 255(0xff, float:3.57E-43)
            byte r6 = (byte) r6
            r3[r8] = r6
            r29 = 8
            int r6 = r4 >> 8
            r6 = r6 & 255(0xff, float:3.57E-43)
            byte r6 = (byte) r6
            r3[r10] = r6
            r4 = r4 & 255(0xff, float:3.57E-43)
            byte r4 = (byte) r4
            r9 = 3
            r3[r9] = r4
            r4 = 4
            r0.f4791i = r4
            r3 = 0
            r0.f4792j = r3
            if (r2 == r9) goto L4cc
            if (r2 != r4) goto L4c2
            goto L4cc
        L4c2:
            if (r2 != r8) goto L4c8
            r0.f4790h = r8
            goto Lb
        L4c8:
            r0.f4790h = r10
            goto Lb
        L4cc:
            r0.f4790h = r4
            goto Lb
        L4d0:
            r26 = 24
            r29 = 8
            goto L475
        L4d5:
            r26 = 24
            r29 = 8
            goto L350
        L4db:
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
            r1.f4788f = r0
            r3.b()
            int r3 = r3.f4710d
            r0 = 1
            Z3.M r2 = r2.track(r3, r0)
            r1.f4789g = r2
            return
    }

    public final void e(Z3.C2805m.a r5) {
            r4 = this;
            r0 = -2147483647(0xffffffff80000001, float:-1.4E-45)
            int r1 = r5.f28118b
            if (r1 == r0) goto L5b
            r0 = -1
            int r2 = r5.f28119c
            if (r2 != r0) goto Ld
            goto L5b
        Ld:
            z3.r r0 = r4.l
            java.lang.String r5 = r5.f28117a
            if (r0 == 0) goto L23
            int r3 = r0.f86885G
            if (r2 != r3) goto L23
            int r3 = r0.f86886H
            if (r1 != r3) goto L23
            java.lang.String r0 = r0.f86915o
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L5b
        L23:
            z3.r r0 = r4.l
            if (r0 != 0) goto L2d
            z3.r$a r0 = new z3.r$a
            r0.<init>()
            goto L31
        L2d:
            z3.r$a r0 = r0.a()
        L31:
            java.lang.String r3 = r4.f4788f
            r0.f86947a = r3
            java.lang.String r3 = r4.f4787e
            java.lang.String r3 = p509z3.A.n(r3)
            r0.f86958m = r3
            java.lang.String r5 = p509z3.A.n(r5)
            r0.f86959n = r5
            r0.f86931F = r2
            r0.f86932G = r1
            java.lang.String r5 = r4.f4785c
            r0.f86950d = r5
            int r5 = r4.f4786d
            r0.f86952f = r5
            z3.r r5 = new z3.r
            r5.<init>(r0)
            r4.l = r5
            Z3.M r4 = r4.f4789g
            r4.f(r5)
        L5b:
            return
    }

    @Override // G4.InterfaceC1144l
    public final void packetStarted(long r1, int r3) {
            r0 = this;
            r0.f4798q = r1
            return
    }

    @Override // G4.InterfaceC1144l
    public final void seek() {
            r3 = this;
            r0 = 0
            r3.f4790h = r0
            r3.f4791i = r0
            r3.f4792j = r0
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3.f4798q = r1
            java.util.concurrent.atomic.AtomicInteger r3 = r3.f4784b
            r3.set(r0)
            return
    }
}
