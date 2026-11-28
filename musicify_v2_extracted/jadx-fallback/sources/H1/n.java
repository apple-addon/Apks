package H1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n implements Re.Q, p158h6.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Pb.f f6005b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6006a;

    public /* synthetic */ n(int r1) {
            r0 = this;
            r0.f6006a = r1
            r0.<init>()
            return
    }

    public static final void c(O0.i r4, p308oi.l r5, p506z0.InterfaceC6988n r6, int r7) {
            r0 = -932836462(0xffffffffc8660b92, float:-235566.28)
            z0.q r6 = r6.i(r0)
            r0 = r7 & 6
            if (r0 != 0) goto L16
            boolean r0 = r6.O(r4)
            if (r0 == 0) goto L13
            r0 = 4
            goto L14
        L13:
            r0 = 2
        L14:
            r0 = r0 | r7
            goto L17
        L16:
            r0 = r7
        L17:
            r1 = r7 & 48
            if (r1 != 0) goto L27
            boolean r1 = r6.C(r5)
            if (r1 == 0) goto L24
            r1 = 32
            goto L26
        L24:
            r1 = 16
        L26:
            r0 = r0 | r1
        L27:
            r1 = r0 & 19
            r2 = 18
            r3 = 1
            if (r1 == r2) goto L30
            r1 = r3
            goto L31
        L30:
            r1 = 0
        L31:
            r0 = r0 & r3
            boolean r0 = r6.s(r0, r1)
            if (r0 == 0) goto L40
            O0.i r0 = S0.l.a(r4, r5)
            E1.M.c(r0, r6)
            goto L43
        L40:
            r6.I()
        L43:
            z0.S0 r6 = r6.a0()
            if (r6 == 0) goto L51
            K.N r0 = new K.N
            r1 = 0
            r0.<init>(r4, r5, r7, r1)
            r6.f85921d = r0
        L51:
            return
    }

    public static final void d(p114f3.a r2, H0.h r3, p506z0.InterfaceC6988n r4, int r5) {
            r0 = -1991437157(0xffffffff894d149b, float:-2.4685666E-33)
            z0.q r4 = r4.i(r0)
            boolean r0 = r4.O(r2)
            if (r0 == 0) goto Lf
            r0 = 4
            goto L10
        Lf:
            r0 = 2
        L10:
            r0 = r0 | r5
            r0 = r0 & 19
            r1 = 18
            if (r0 != r1) goto L22
            boolean r0 = r4.j()
            if (r0 != 0) goto L1e
            goto L22
        L1e:
            r4.I()
            goto L41
        L22:
            r4.z0()
            r0 = r5 & 1
            if (r0 == 0) goto L33
            boolean r0 = r4.g0()
            if (r0 == 0) goto L30
            goto L33
        L30:
            r4.I()
        L33:
            r4.Z()
            z0.E1 r0 = X2.j.f25520e
            z0.P0 r0 = r0.b(r2)
            r1 = 48
            p506z0.F.a(r0, r3, r4, r1)
        L41:
            z0.S0 r4 = r4.a0()
            if (r4 == 0) goto L4f
            X2.u r0 = new X2.u
            r1 = 0
            r0.<init>(r5, r1, r2, r3)
            r4.f85921d = r0
        L4f:
            return
    }

    public static final Pb.f e() {
            java.lang.Class<Pb.f> r0 = Pb.f.class
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            vi.d r0 = r1.b(r0)
            monitor-enter(r0)
            Pb.f r1 = H1.n.f6005b     // Catch: java.lang.Throwable -> L15
            if (r1 != 0) goto L17
            Pb.f r1 = new Pb.f     // Catch: java.lang.Throwable -> L15
            r1.<init>()     // Catch: java.lang.Throwable -> L15
            H1.n.f6005b = r1     // Catch: java.lang.Throwable -> L15
            goto L17
        L15:
            r1 = move-exception
            goto L26
        L17:
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L15
            monitor-exit(r0)
            Pb.f r0 = H1.n.f6005b
            if (r0 == 0) goto L1f
            return r0
        L1f:
            java.lang.String r0 = "storeApiUtilInstance"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
        L26:
            monitor-exit(r0)
            throw r1
    }

    public static final boolean f(float[] r49, float[] r50) {
            r0 = r49
            r1 = r50
            int r2 = r0.length
            r3 = 0
            r4 = 16
            if (r2 < r4) goto Ld
            int r2 = r1.length
            if (r2 >= r4) goto L11
        Ld:
            r19 = r3
            goto L1a3
        L11:
            r2 = r0[r3]
            r4 = 1
            r5 = r0[r4]
            r6 = 2
            r7 = r0[r6]
            r8 = 3
            r9 = r0[r8]
            r10 = 4
            r11 = r0[r10]
            r12 = 5
            r13 = r0[r12]
            r14 = 6
            r15 = r0[r14]
            r16 = 7
            r17 = r0[r16]
            r18 = 8
            r19 = r3
            r3 = r0[r18]
            r20 = 9
            r21 = r4
            r4 = r0[r20]
            r22 = 10
            r23 = r0[r22]
            r24 = 11
            r25 = r0[r24]
            r26 = 12
            r27 = r6
            r6 = r0[r26]
            r28 = 13
            r29 = r0[r28]
            r30 = 14
            r31 = r0[r30]
            r32 = 15
            r0 = r0[r32]
            float r33 = r2 * r13
            float r34 = r5 * r11
            float r33 = r33 - r34
            float r34 = r2 * r15
            float r35 = r7 * r11
            float r34 = r34 - r35
            float r35 = r2 * r17
            float r36 = r9 * r11
            float r35 = r35 - r36
            float r36 = r5 * r15
            float r37 = r7 * r13
            float r36 = r36 - r37
            float r37 = r5 * r17
            float r38 = r9 * r13
            float r37 = r37 - r38
            float r38 = r7 * r17
            float r39 = r9 * r15
            float r38 = r38 - r39
            float r39 = r3 * r29
            float r40 = r4 * r6
            float r39 = r39 - r40
            float r40 = r3 * r31
            float r41 = r23 * r6
            float r40 = r40 - r41
            float r41 = r3 * r0
            float r42 = r25 * r6
            float r41 = r41 - r42
            float r42 = r4 * r31
            float r43 = r23 * r29
            float r42 = r42 - r43
            float r43 = r4 * r0
            float r44 = r25 * r29
            float r43 = r43 - r44
            float r44 = r23 * r0
            float r45 = r25 * r31
            float r44 = r44 - r45
            float r45 = r33 * r44
            float r46 = r34 * r43
            float r45 = r45 - r46
            float r46 = r35 * r42
            float r46 = r46 + r45
            float r45 = r36 * r41
            float r45 = r45 + r46
            float r46 = r37 * r40
            float r45 = r45 - r46
            float r46 = r38 * r39
            float r46 = r46 + r45
            r45 = 0
            int r45 = (r46 > r45 ? 1 : (r46 == r45 ? 0 : -1))
            if (r45 != 0) goto Lb5
            goto L199
        Lb5:
            r47 = 1065353216(0x3f800000, float:1.0)
            float r47 = r47 / r46
            float r46 = r13 * r44
            float r48 = r15 * r43
            float r46 = r46 - r48
            float r48 = r17 * r42
            float r48 = r48 + r46
            float r48 = r48 * r47
            r1[r19] = r48
            r46 = r8
            float r8 = -r5
            float r8 = r8 * r44
            float r48 = r7 * r43
            float r48 = r48 + r8
            float r8 = r9 * r42
            float r48 = r48 - r8
            float r48 = r48 * r47
            r1[r21] = r48
            float r8 = r29 * r38
            float r48 = r31 * r37
            float r8 = r8 - r48
            float r48 = r0 * r36
            float r48 = r48 + r8
            float r48 = r48 * r47
            r1[r27] = r48
            float r8 = -r4
            float r8 = r8 * r38
            float r27 = r23 * r37
            float r27 = r27 + r8
            float r8 = r25 * r36
            float r27 = r27 - r8
            float r27 = r27 * r47
            r1[r46] = r27
            float r8 = -r11
            float r27 = r8 * r44
            float r46 = r15 * r41
            float r46 = r46 + r27
            float r27 = r17 * r40
            float r46 = r46 - r27
            float r46 = r46 * r47
            r1[r10] = r46
            float r44 = r44 * r2
            float r10 = r7 * r41
            float r44 = r44 - r10
            float r10 = r9 * r40
            float r10 = r10 + r44
            float r10 = r10 * r47
            r1[r12] = r10
            float r10 = -r6
            float r12 = r10 * r38
            float r27 = r31 * r35
            float r27 = r27 + r12
            float r12 = r0 * r34
            float r27 = r27 - r12
            float r27 = r27 * r47
            r1[r14] = r27
            float r38 = r38 * r3
            float r12 = r23 * r35
            float r38 = r38 - r12
            float r12 = r25 * r34
            float r12 = r12 + r38
            float r12 = r12 * r47
            r1[r16] = r12
            float r11 = r11 * r43
            float r12 = r13 * r41
            float r11 = r11 - r12
            float r17 = r17 * r39
            float r17 = r17 + r11
            float r17 = r17 * r47
            r1[r18] = r17
            float r11 = -r2
            float r11 = r11 * r43
            float r41 = r41 * r5
            float r41 = r41 + r11
            float r9 = r9 * r39
            float r41 = r41 - r9
            float r41 = r41 * r47
            r1[r20] = r41
            float r6 = r6 * r37
            float r9 = r29 * r35
            float r6 = r6 - r9
            float r0 = r0 * r33
            float r0 = r0 + r6
            float r0 = r0 * r47
            r1[r22] = r0
            float r0 = -r3
            float r0 = r0 * r37
            float r35 = r35 * r4
            float r35 = r35 + r0
            float r25 = r25 * r33
            float r35 = r35 - r25
            float r35 = r35 * r47
            r1[r24] = r35
            float r8 = r8 * r42
            float r13 = r13 * r40
            float r13 = r13 + r8
            float r15 = r15 * r39
            float r13 = r13 - r15
            float r13 = r13 * r47
            r1[r26] = r13
            float r2 = r2 * r42
            float r5 = r5 * r40
            float r2 = r2 - r5
            float r7 = r7 * r39
            float r7 = r7 + r2
            float r7 = r7 * r47
            r1[r28] = r7
            float r10 = r10 * r36
            float r29 = r29 * r34
            float r29 = r29 + r10
            float r31 = r31 * r33
            float r29 = r29 - r31
            float r29 = r29 * r47
            r1[r30] = r29
            float r3 = r3 * r36
            float r4 = r4 * r34
            float r3 = r3 - r4
            float r23 = r23 * r33
            float r23 = r23 + r3
            float r23 = r23 * r47
            r1[r32] = r23
        L199:
            if (r45 != 0) goto L19e
            r3 = r21
            goto L1a0
        L19e:
            r3 = r19
        L1a0:
            r0 = r3 ^ 1
            return r0
        L1a3:
            return r19
    }

    public static final void g(p213k0.h r20, p213k0.b r21, p213k0.b r22, p233l0.C5294n r23, boolean r24) {
            r0 = r20
            r1 = r21
            r2 = r22
            r3 = r23
            B0.c<l0.n$a> r4 = r3.f63333a
            int r5 = r4.f757c
            r6 = 1
            if (r5 <= r6) goto L2f
            n0.d r7 = new n0.d
            java.lang.CharSequence r3 = r1.f61738c
            java.lang.String r9 = r3.toString()
            java.lang.CharSequence r3 = r2.f61738c
            java.lang.String r10 = r3.toString()
            r15 = 0
            r17 = 0
            r8 = 0
            long r11 = r1.f61739d
            long r13 = r2.f61739d
            r18 = 32
            r7.<init>(r8, r9, r10, r11, r13, r15, r17, r18)
            r0.b(r7)
            return
        L2f:
            if (r5 != r6) goto L6e
            T[] r4 = r4.f755a
            r5 = 0
            r4 = r4[r5]
            l0.n$a r4 = (p233l0.C5294n.a) r4
            int r5 = r4.f63337c
            int r4 = r4.f63338d
            long r4 = Nj.C1727u0.d(r5, r4)
            long r6 = r3.c()
            boolean r3 = p507z1.W.d(r4)
            if (r3 == 0) goto L50
            boolean r3 = p507z1.W.d(r6)
            if (r3 != 0) goto L6e
        L50:
            n0.d r8 = new n0.d
            int r9 = p507z1.W.g(r4)
            java.lang.String r10 = Nj.C1727u0.o(r4, r1)
            java.lang.String r11 = Nj.C1727u0.o(r6, r2)
            r19 = 32
            r16 = 0
            long r12 = r1.f61739d
            long r14 = r2.f61739d
            r18 = r24
            r8.<init>(r9, r10, r11, r12, r14, r16, r18, r19)
            r0.b(r8)
        L6e:
            return
    }

    public static final void h(com.apple.android.music.storeapi.modelprivate.Response r8) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r8, r0)
            int r0 = r8.getStatusCode()
            r1 = 200(0xc8, float:2.8E-43)
            if (r1 > r0) goto L12
            r1 = 300(0x12c, float:4.2E-43)
            if (r0 >= r1) goto L12
            return
        L12:
            tb.g r2 = new tb.g
            int r3 = r8.getStatusCode()
            r5 = 0
            r6 = 0
            r4 = 0
            r7 = 14
            r2.<init>(r3, r4, r5, r6, r7)
            throw r2
    }

    public static final void i(p400tb.f r8) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r8, r0)
            B extends com.apple.android.music.storeapi.modelprivate.Response r8 = r8.f76211b
            int r0 = r8.getStatusCode()
            r1 = 200(0xc8, float:2.8E-43)
            if (r1 > r0) goto L14
            r1 = 300(0x12c, float:4.2E-43)
            if (r0 >= r1) goto L14
            return
        L14:
            java.lang.String r6 = r8.contentType()
            if (r6 == 0) goto L31
            java.lang.String r0 = "json"
            r1 = 0
            boolean r0 = Gj.A.F(r6, r0, r1)
            if (r0 != 0) goto L2b
            java.lang.String r0 = "xml"
            boolean r0 = Gj.A.F(r6, r0, r1)
            if (r0 == 0) goto L31
        L2b:
            java.lang.String r0 = r8.bodyAsString()
        L2f:
            r5 = r0
            goto L33
        L31:
            r0 = 0
            goto L2f
        L33:
            tb.g r2 = new tb.g
            int r3 = r8.getStatusCode()
            r7 = 2
            r4 = 0
            r2.<init>(r3, r4, r5, r6, r7)
            throw r2
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r0 = this;
            int r0 = r0.f6006a
            switch(r0) {
                case 4: goto L12;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.I4 r0 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r0 = r0.get()
            com.google.android.gms.internal.measurement.L4 r0 = (com.google.android.gms.internal.measurement.L4) r0
            java.lang.String r0 = r0.s0()
            return r0
        L12:
            com.google.android.gms.internal.measurement.E5 r0 = com.google.android.gms.internal.measurement.E5.f53430b
            java.lang.Object r0 = r0.get()
            com.google.android.gms.internal.measurement.D5 r0 = (com.google.android.gms.internal.measurement.D5) r0
            boolean r0 = r0.b()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }

    @Override // p158h6.f
    public boolean b() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // p158h6.f
    public void shutdown() {
            r0 = this;
            return
    }
}
