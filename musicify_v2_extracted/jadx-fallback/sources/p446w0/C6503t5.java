package p446w0;

/* JADX INFO: renamed from: w0.t5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6503t5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f79772a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f79773b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f79774c = 0.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f79775d = 0.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f79776e = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final I.C1246j0<java.lang.Float> f79777f = null;

    static {
            float r0 = p486y0.Q.f84337p
            p446w0.C6503t5.f79772a = r0
            float r1 = p486y0.Q.f84346z
            p446w0.C6503t5.f79773b = r1
            float r1 = p486y0.Q.w
            p446w0.C6503t5.f79774c = r1
            float r1 = p486y0.Q.f84341t
            p446w0.C6503t5.f79775d = r1
            float r1 = r1 - r0
            r0 = 2
            float r0 = (float) r0
            float r1 = r1 / r0
            p446w0.C6503t5.f79776e = r1
            I.j0 r0 = new I.j0
            r1 = 0
            r0.<init>(r1)
            p446w0.C6503t5.f79777f = r0
            return
    }

    public static final void a(boolean r50, p308oi.l r51, O0.i r52, boolean r53, p446w0.C6476p5 r54, p506z0.InterfaceC6988n r55, int r56, int r57) {
            r2 = r51
            r6 = r56
            r0 = 16
            r1 = 4
            r3 = 1
            r4 = 32
            r5 = -263339167(0xfffffffff04dc361, float:-2.547225E29)
            r7 = r55
            z0.q r13 = r7.i(r5)
            r5 = r6 & 6
            r8 = r50
            if (r5 != 0) goto L24
            boolean r5 = r13.c(r8)
            if (r5 == 0) goto L21
            r5 = r1
            goto L22
        L21:
            r5 = 2
        L22:
            r5 = r5 | r6
            goto L25
        L24:
            r5 = r6
        L25:
            r9 = r6 & 48
            if (r9 != 0) goto L33
            boolean r9 = r13.C(r2)
            if (r9 == 0) goto L31
            r9 = r4
            goto L32
        L31:
            r9 = r0
        L32:
            r5 = r5 | r9
        L33:
            r1 = r57 & 4
            if (r1 == 0) goto L3c
            r5 = r5 | 384(0x180, float:5.38E-43)
        L39:
            r9 = r52
            goto L4e
        L3c:
            r9 = r6 & 384(0x180, float:5.38E-43)
            if (r9 != 0) goto L39
            r9 = r52
            boolean r10 = r13.O(r9)
            if (r10 == 0) goto L4b
            r10 = 256(0x100, float:3.59E-43)
            goto L4d
        L4b:
            r10 = 128(0x80, float:1.8E-43)
        L4d:
            r5 = r5 | r10
        L4e:
            r10 = r5 | 3072(0xc00, float:4.305E-42)
            r0 = r57 & 16
            if (r0 == 0) goto L59
            r10 = r5 | 27648(0x6c00, float:3.8743E-41)
        L56:
            r5 = r53
            goto L6b
        L59:
            r5 = r6 & 24576(0x6000, float:3.4438E-41)
            if (r5 != 0) goto L56
            r5 = r53
            boolean r11 = r13.c(r5)
            if (r11 == 0) goto L68
            r11 = 16384(0x4000, float:2.2959E-41)
            goto L6a
        L68:
            r11 = 8192(0x2000, float:1.148E-41)
        L6a:
            r10 = r10 | r11
        L6b:
            r11 = 196608(0x30000, float:2.75506E-40)
            r11 = r11 & r6
            if (r11 != 0) goto L85
            r11 = r57 & 32
            if (r11 != 0) goto L7f
            r11 = r54
            boolean r12 = r13.O(r11)
            if (r12 == 0) goto L81
            r12 = 131072(0x20000, float:1.83671E-40)
            goto L83
        L7f:
            r11 = r54
        L81:
            r12 = 65536(0x10000, float:9.1835E-41)
        L83:
            r10 = r10 | r12
            goto L87
        L85:
            r11 = r54
        L87:
            r12 = 1572864(0x180000, float:2.204052E-39)
            r10 = r10 | r12
            r12 = 599187(0x92493, float:8.3964E-40)
            r12 = r12 & r10
            r14 = 599186(0x92492, float:8.39638E-40)
            r15 = 0
            if (r12 == r14) goto L96
            r12 = r3
            goto L97
        L96:
            r12 = r15
        L97:
            r14 = r10 & 1
            boolean r12 = r13.s(r14, r12)
            if (r12 == 0) goto L1f0
            r13.z0()
            r12 = r6 & 1
            O0.i$a r14 = O0.i.a.f14365a
            r16 = -458753(0xfffffffffff8ffff, float:NaN)
            if (r12 == 0) goto Lc2
            boolean r12 = r13.g0()
            if (r12 == 0) goto Lb2
            goto Lc2
        Lb2:
            r13.I()
            r0 = r57 & 32
            if (r0 == 0) goto Lbb
            r10 = r10 & r16
        Lbb:
            r7 = r11
            r11 = r10
            r10 = r7
            r7 = r9
            r9 = r5
            goto L186
        Lc2:
            if (r1 == 0) goto Lc5
            r9 = r14
        Lc5:
            if (r0 == 0) goto Lc8
            goto Lc9
        Lc8:
            r3 = r5
        Lc9:
            r0 = r57 & 32
            if (r0 == 0) goto L181
            z0.E1 r0 = p446w0.C6478q0.f79637a
            java.lang.Object r0 = r13.y(r0)
            w0.o0 r0 = (p446w0.C6464o0) r0
            w0.p5 r1 = r0.f79530j0
            if (r1 != 0) goto L17e
            w0.p5 r17 = new w0.p5
            y0.m r1 = p486y0.Q.f84336o
            long r18 = p446w0.C6478q0.d(r0, r1)
            y0.m r1 = p486y0.Q.f84339r
            long r20 = p446w0.C6478q0.d(r0, r1)
            long r22 = V0.C2558y.f23310h
            y0.m r1 = p486y0.Q.f84338q
            long r24 = p446w0.C6478q0.d(r0, r1)
            y0.m r1 = p486y0.Q.f84345y
            long r26 = p446w0.C6478q0.d(r0, r1)
            y0.m r1 = p486y0.Q.f84322B
            long r28 = p446w0.C6478q0.d(r0, r1)
            y0.m r1 = p486y0.Q.f84344x
            long r30 = p446w0.C6478q0.d(r0, r1)
            y0.m r1 = p486y0.Q.f84321A
            long r32 = p446w0.C6478q0.d(r0, r1)
            y0.m r1 = p486y0.Q.f84323a
            long r4 = p446w0.C6478q0.d(r0, r1)
            float r1 = p486y0.Q.f84324b
            long r4 = V0.C2558y.b(r4, r1)
            long r11 = r0.f79537p
            long r34 = F3.m.A(r4, r11)
            y0.m r1 = p486y0.Q.f84327e
            long r4 = p446w0.C6478q0.d(r0, r1)
            float r1 = p486y0.Q.f84328f
            long r4 = V0.C2558y.b(r4, r1)
            long r36 = F3.m.A(r4, r11)
            y0.m r4 = p486y0.Q.f84325c
            long r4 = p446w0.C6478q0.d(r0, r4)
            float r7 = p486y0.Q.f84326d
            long r4 = V0.C2558y.b(r4, r7)
            long r40 = F3.m.A(r4, r11)
            y0.m r4 = p486y0.Q.f84329g
            long r4 = p446w0.C6478q0.d(r0, r4)
            float r7 = p486y0.Q.f84330h
            long r4 = V0.C2558y.b(r4, r7)
            long r42 = F3.m.A(r4, r11)
            y0.m r4 = p486y0.Q.f84333k
            long r4 = p446w0.C6478q0.d(r0, r4)
            long r4 = V0.C2558y.b(r4, r1)
            long r44 = F3.m.A(r4, r11)
            y0.m r4 = p486y0.Q.l
            long r4 = p446w0.C6478q0.d(r0, r4)
            long r4 = V0.C2558y.b(r4, r1)
            long r46 = F3.m.A(r4, r11)
            y0.m r1 = p486y0.Q.f84331i
            long r4 = p446w0.C6478q0.d(r0, r1)
            float r1 = p486y0.Q.f84332j
            long r4 = V0.C2558y.b(r4, r1)
            long r48 = F3.m.A(r4, r11)
            r38 = r22
            r17.<init>(r18, r20, r22, r24, r26, r28, r30, r32, r34, r36, r38, r40, r42, r44, r46, r48)
            r1 = r17
            r0.f79530j0 = r1
        L17e:
            r10 = r10 & r16
            r11 = r1
        L181:
            r7 = r11
            r11 = r10
            r10 = r7
            r7 = r9
            r9 = r3
        L186:
            r13.Z()
            r0 = 1768604058(0x696ac19a, float:1.7737681E25)
            r13.P(r0)
            java.lang.Object r0 = r13.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r1) goto L19b
            Q.l r0 = J3.C1344j.c(r13)
        L19b:
            Q.k r0 = (Q.k) r0
            r13.Y(r15)
            if (r2 == 0) goto L1b7
            m1.o r1 = p446w0.W1.f78708a
            r2 = r0
            w0.k2 r0 = p446w0.C6438k2.f79316a
            w1.l r4 = new w1.l
            r12 = 2
            r4.<init>(r12)
            r5 = r51
            r1 = r8
            r3 = r9
            O0.i r14 = Z.g.a(r0, r1, r2, r3, r4, r5)
            r9 = r3
            goto L1b9
        L1b7:
            r2 = r0
            r12 = 2
        L1b9:
            O0.i r0 = r7.d1(r14)
            O0.e r1 = O0.c.a.f14343e
            O0.i r0 = S.C2062f1.w(r0, r1, r12)
            float r1 = p446w0.C6503t5.f79774c
            float r3 = p446w0.C6503t5.f79775d
            O0.i r0 = S.C2062f1.l(r0, r1, r3)
            y0.J r1 = p486y0.Q.f84334m
            V0.f0 r12 = p446w0.C6391d4.b(r1, r13)
            int r1 = r11 << 3
            r3 = r1 & 112(0x70, float:1.57E-43)
            int r4 = r11 >> 6
            r5 = r4 & 896(0x380, float:1.256E-42)
            r3 = r3 | r5
            r4 = r4 & 7168(0x1c00, float:1.0045E-41)
            r3 = r3 | r4
            r4 = 57344(0xe000, float:8.0356E-41)
            r1 = r1 & r4
            r14 = r3 | r1
            r8 = r7
            r7 = r0
            r0 = r8
            r8 = r50
            r11 = r2
            b(r7, r8, r9, r10, r11, r12, r13, r14)
            r3 = r0
            r4 = r9
            r5 = r10
            goto L1f6
        L1f0:
            r13.I()
            r4 = r5
            r3 = r9
            r5 = r11
        L1f6:
            z0.S0 r8 = r13.a0()
            if (r8 == 0) goto L209
            w0.r5 r0 = new w0.r5
            r1 = r50
            r2 = r51
            r7 = r57
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f85921d = r0
        L209:
            return
    }

    public static final void b(O0.i r18, boolean r19, boolean r20, p446w0.C6476p5 r21, Q.k r22, V0.f0 r23, p506z0.InterfaceC6988n r24, int r25) {
            r1 = r18
            r2 = r19
            r3 = r20
            r4 = r21
            r5 = r22
            r6 = r23
            r7 = r25
            r0 = -670917213(0xffffffffd8029da3, float:-5.744542E14)
            r8 = r24
            z0.q r0 = r8.i(r0)
            r8 = r7 & 6
            if (r8 != 0) goto L26
            boolean r8 = r0.O(r1)
            if (r8 == 0) goto L23
            r8 = 4
            goto L24
        L23:
            r8 = 2
        L24:
            r8 = r8 | r7
            goto L27
        L26:
            r8 = r7
        L27:
            r11 = r7 & 48
            if (r11 != 0) goto L37
            boolean r11 = r0.c(r2)
            if (r11 == 0) goto L34
            r11 = 32
            goto L36
        L34:
            r11 = 16
        L36:
            r8 = r8 | r11
        L37:
            r11 = r7 & 384(0x180, float:5.38E-43)
            if (r11 != 0) goto L47
            boolean r11 = r0.c(r3)
            if (r11 == 0) goto L44
            r11 = 256(0x100, float:3.59E-43)
            goto L46
        L44:
            r11 = 128(0x80, float:1.8E-43)
        L46:
            r8 = r8 | r11
        L47:
            r11 = r7 & 3072(0xc00, float:4.305E-42)
            if (r11 != 0) goto L57
            boolean r11 = r0.O(r4)
            if (r11 == 0) goto L54
            r11 = 2048(0x800, float:2.87E-42)
            goto L56
        L54:
            r11 = 1024(0x400, float:1.435E-42)
        L56:
            r8 = r8 | r11
        L57:
            r11 = r7 & 24576(0x6000, float:3.4438E-41)
            if (r11 != 0) goto L68
            r11 = 0
            boolean r11 = r0.C(r11)
            if (r11 == 0) goto L65
            r11 = 16384(0x4000, float:2.2959E-41)
            goto L67
        L65:
            r11 = 8192(0x2000, float:1.148E-41)
        L67:
            r8 = r8 | r11
        L68:
            r11 = 196608(0x30000, float:2.75506E-40)
            r11 = r11 & r7
            if (r11 != 0) goto L79
            boolean r11 = r0.O(r5)
            if (r11 == 0) goto L76
            r11 = 131072(0x20000, float:1.83671E-40)
            goto L78
        L76:
            r11 = 65536(0x10000, float:9.1835E-41)
        L78:
            r8 = r8 | r11
        L79:
            r11 = 1572864(0x180000, float:2.204052E-39)
            r11 = r11 & r7
            if (r11 != 0) goto L8a
            boolean r11 = r0.O(r6)
            if (r11 == 0) goto L87
            r11 = 1048576(0x100000, float:1.469368E-39)
            goto L89
        L87:
            r11 = 524288(0x80000, float:7.34684E-40)
        L89:
            r8 = r8 | r11
        L8a:
            r11 = 599187(0x92493, float:8.3964E-40)
            r11 = r11 & r8
            r12 = 599186(0x92492, float:8.39638E-40)
            r14 = 1
            if (r11 == r12) goto L96
            r11 = r14
            goto L97
        L96:
            r11 = 0
        L97:
            r8 = r8 & r14
            boolean r8 = r0.s(r8, r11)
            if (r8 == 0) goto L1b6
            if (r3 == 0) goto La8
            if (r2 == 0) goto La5
            long r11 = r4.f79614b
            goto Laf
        La5:
            long r11 = r4.f79618f
            goto Laf
        La8:
            if (r2 == 0) goto Lad
            long r11 = r4.f79622j
            goto Laf
        Lad:
            long r11 = r4.f79625n
        Laf:
            if (r3 == 0) goto Lb9
            if (r2 == 0) goto Lb6
            long r14 = r4.f79613a
            goto Lc0
        Lb6:
            long r14 = r4.f79617e
            goto Lc0
        Lb9:
            if (r2 == 0) goto Lbe
            long r14 = r4.f79621i
            goto Lc0
        Lbe:
            long r14 = r4.f79624m
        Lc0:
            y0.J r8 = p486y0.Q.f84343v
            V0.f0 r8 = p446w0.C6391d4.b(r8, r0)
            float r9 = p486y0.Q.f84342u
            if (r3 == 0) goto Ld6
            if (r2 == 0) goto Ld1
            r16 = r14
            long r13 = r4.f79615c
            goto Ldf
        Ld1:
            r16 = r14
            long r13 = r4.f79619g
            goto Ldf
        Ld6:
            r16 = r14
            if (r2 == 0) goto Ldd
            long r13 = r4.f79623k
            goto Ldf
        Ldd:
            long r13 = r4.f79626o
        Ldf:
            O0.i r9 = K.E.a(r9, r13, r1, r8)
            O0.i r8 = K.C1565w.b(r9, r11, r8)
            O0.e r9 = O0.c.a.f14339a
            r11 = 0
            m1.a0 r9 = S.C2076l.d(r9, r11)
            int r11 = r0.K()
            z0.J0 r12 = r0.T()
            O0.i r8 = O0.h.c(r8, r0)
            o1.g$a r13 = p291o1.InterfaceC5563g.f66765I
            r13.getClass()
            o1.E$a r13 = p291o1.InterfaceC5563g.a.f66767b
            r0.G()
            boolean r14 = r0.f86139S
            if (r14 == 0) goto L10c
            r0.H(r13)
            goto L10f
        L10c:
            r0.r()
        L10f:
            o1.g$a$c r14 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r9, r14, r0)
            o1.g$a$e r9 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r12, r9, r0)
            o1.g$a$b r12 = p291o1.InterfaceC5563g.a.f66772g
            boolean r15 = r0.f86139S
            if (r15 != 0) goto L12d
            java.lang.Object r15 = r0.A()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r11)
            boolean r10 = kotlin.jvm.internal.l.c(r15, r10)
            if (r10 != 0) goto L130
        L12d:
            F9.b.b(r11, r0, r11, r12)
        L130:
            o1.g$a$d r10 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r8, r10, r0)
            S.q r8 = S.C2086q.f18836a
            O0.i$a r11 = O0.i.a.f14365a
            O0.e r15 = O0.c.a.f14342d
            O0.i r8 = r8.a(r11, r15)
            w0.T5 r11 = new w0.T5
            y0.A r15 = p486y0.A.FastSpatial
            I.E r15 = p446w0.U2.b(r15, r0)
            r11.<init>(r5, r2, r15)
            O0.i r8 = r8.d1(r11)
            float r11 = p486y0.Q.f84340s
            r15 = 2
            float r15 = (float) r15
            float r11 = r11 / r15
            r1 = 0
            r3 = 0
            r15 = 4
            w0.D3 r1 = p446w0.C3.a(r11, r15, r1, r3)
            O0.i r1 = K.E0.a(r8, r5, r1)
            r3 = r16
            O0.i r1 = K.C1565w.b(r1, r3, r6)
            O0.e r2 = O0.c.a.f14343e
            r11 = 0
            m1.a0 r2 = S.C2076l.d(r2, r11)
            int r3 = r0.K()
            z0.J0 r4 = r0.T()
            O0.i r1 = O0.h.c(r1, r0)
            r0.G()
            boolean r8 = r0.f86139S
            if (r8 == 0) goto L183
            r0.H(r13)
            goto L186
        L183:
            r0.r()
        L186:
            p506z0.H1.c(r2, r14, r0)
            p506z0.H1.c(r4, r9, r0)
            boolean r2 = r0.f86139S
            if (r2 != 0) goto L19e
            java.lang.Object r2 = r0.A()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            boolean r2 = kotlin.jvm.internal.l.c(r2, r4)
            if (r2 != 0) goto L1a1
        L19e:
            F9.b.b(r3, r0, r3, r12)
        L1a1:
            p506z0.H1.c(r1, r10, r0)
            r1 = 1236071411(0x49acf3f3, float:1416830.4)
            r0.P(r1)
            r11 = 0
            r0.Y(r11)
            r1 = 1
            r0.Y(r1)
            r0.Y(r1)
            goto L1b9
        L1b6:
            r0.I()
        L1b9:
            z0.S0 r8 = r0.a0()
            if (r8 == 0) goto L1ce
            w0.s5 r0 = new w0.s5
            r1 = r18
            r2 = r19
            r3 = r20
            r4 = r21
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f85921d = r0
        L1ce:
            return
    }
}
