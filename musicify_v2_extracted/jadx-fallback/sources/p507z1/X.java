package p507z1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class X {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p507z1.X f86330d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p507z1.L f86331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p507z1.C7036y f86332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p507z1.D f86333c;

    static {
            z1.X r0 = new z1.X
            r12 = 0
            r13 = 0
            r1 = 0
            r3 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 0
            r15 = 16777215(0xffffff, float:2.3509886E-38)
            r0.<init>(r1, r3, r5, r6, r7, r8, r9, r11, r12, r13, r15)
            p507z1.X.f86330d = r0
            return
    }

    public X(long r27, long r29, D1.p r31, D1.n r32, D1.f r33, java.lang.String r34, long r35, int r37, int r38, long r39, int r41) {
            r26 = this;
            r0 = r41
            r1 = r0 & 1
            if (r1 == 0) goto La
            long r1 = V0.C2558y.f23311i
            r4 = r1
            goto Lc
        La:
            r4 = r27
        Lc:
            r1 = r0 & 2
            if (r1 == 0) goto L14
            long r1 = O1.p.f14409c
            r6 = r1
            goto L16
        L14:
            r6 = r29
        L16:
            r1 = r0 & 4
            r22 = 0
            if (r1 == 0) goto L1f
            r8 = r22
            goto L21
        L1f:
            r8 = r31
        L21:
            r1 = r0 & 8
            if (r1 == 0) goto L28
            r9 = r22
            goto L2a
        L28:
            r9 = r32
        L2a:
            r1 = r0 & 32
            if (r1 == 0) goto L31
            r11 = r22
            goto L33
        L31:
            r11 = r33
        L33:
            r1 = r0 & 64
            if (r1 == 0) goto L3a
            r12 = r22
            goto L3c
        L3a:
            r12 = r34
        L3c:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L44
            long r1 = O1.p.f14409c
            r13 = r1
            goto L46
        L44:
            r13 = r35
        L46:
            long r18 = V0.C2558y.f23311i
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            r2 = 0
            if (r1 == 0) goto L51
            r1 = r2
            goto L53
        L51:
            r1 = r37
        L53:
            r3 = 65536(0x10000, float:9.1835E-41)
            r3 = r3 & r0
            if (r3 == 0) goto L5b
            r23 = r2
            goto L5d
        L5b:
            r23 = r38
        L5d:
            r3 = 131072(0x20000, float:1.83671E-40)
            r3 = r3 & r0
            if (r3 == 0) goto L67
            long r15 = O1.p.f14409c
            r24 = r15
            goto L69
        L67:
            r24 = r39
        L69:
            r3 = 4194304(0x400000, float:5.877472E-39)
            r0 = r0 & r3
            if (r0 == 0) goto L6f
            goto L70
        L6f:
            r2 = 2
        L70:
            z1.L r3 = new z1.L
            r10 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r20 = 0
            r21 = 0
            r3.<init>(r4, r6, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r20, r21, r22)
            z1.y r0 = new z1.y
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r27 = r0
            r28 = r1
            r36 = r2
            r32 = r4
            r34 = r5
            r35 = r6
            r37 = r7
            r33 = r22
            r29 = r23
            r30 = r24
            r27.<init>(r28, r29, r30, r32, r33, r34, r35, r36, r37)
            r1 = 0
            r2 = r26
            r2.<init>(r3, r0, r1)
            return
    }

    public X(p507z1.L r4, p507z1.C7036y r5) {
            r3 = this;
            z1.C r0 = r4.f86294o
            z1.B r1 = r5.f86424e
            if (r0 != 0) goto La
            if (r1 != 0) goto La
            r0 = 0
            goto L10
        La:
            z1.D r2 = new z1.D
            r2.<init>(r0, r1)
            r0 = r2
        L10:
            r3.<init>(r4, r5, r0)
            return
    }

    public X(p507z1.L r1, p507z1.C7036y r2, p507z1.D r3) {
            r0 = this;
            r0.<init>()
            r0.f86331a = r1
            r0.f86332b = r2
            r0.f86333c = r3
            return
    }

    public static p507z1.X a(p507z1.X r30, long r31, long r33, D1.p r35, D1.f r36, long r37, V0.e0 r39, int r40, long r41, p507z1.D r43, K1.f r44, int r45, int r46) {
            r0 = r30
            r1 = r46
            r2 = r1 & 1
            if (r2 == 0) goto L11
            z1.L r2 = r0.f86331a
            K1.k r2 = r2.f86281a
            long r2 = r2.a()
            goto L13
        L11:
            r2 = r31
        L13:
            r4 = r1 & 2
            if (r4 == 0) goto L1d
            z1.L r4 = r0.f86331a
            long r4 = r4.f86282b
            r8 = r4
            goto L1f
        L1d:
            r8 = r33
        L1f:
            r4 = r1 & 4
            if (r4 == 0) goto L29
            z1.L r4 = r0.f86331a
            D1.p r4 = r4.f86283c
            r10 = r4
            goto L2b
        L29:
            r10 = r35
        L2b:
            z1.L r4 = r0.f86331a
            D1.n r11 = r4.f86284d
            D1.o r12 = r4.f86285e
            r5 = r1 & 32
            if (r5 == 0) goto L39
            D1.f r5 = r4.f86286f
            r13 = r5
            goto L3b
        L39:
            r13 = r36
        L3b:
            java.lang.String r14 = r4.f86287g
            r5 = r1 & 128(0x80, float:1.8E-43)
            if (r5 == 0) goto L45
            long r5 = r4.f86288h
            r15 = r5
            goto L47
        L45:
            r15 = r37
        L47:
            K1.a r5 = r4.f86289i
            K1.l r6 = r4.f86290j
            G1.c r7 = r4.f86291k
            r17 = r5
            r18 = r6
            long r5 = r4.l
            r20 = r5
            K1.i r5 = r4.f86292m
            r6 = r1 & 8192(0x2000, float:1.148E-41)
            if (r6 == 0) goto L60
            V0.e0 r6 = r4.f86293n
            r23 = r6
            goto L62
        L60:
            r23 = r39
        L62:
            X0.f r6 = r4.f86295p
            r19 = 32768(0x8000, float:4.5918E-41)
            r19 = r1 & r19
            if (r19 == 0) goto L70
            z1.y r1 = r0.f86332b
            int r1 = r1.f86420a
            goto L72
        L70:
            r1 = r40
        L72:
            r19 = 65536(0x10000, float:9.1835E-41)
            r19 = r46 & r19
            r31 = r1
            if (r19 == 0) goto L7f
            z1.y r1 = r0.f86332b
            int r1 = r1.f86421b
            goto L80
        L7f:
            r1 = 3
        L80:
            r19 = 131072(0x20000, float:1.83671E-40)
            r19 = r46 & r19
            r32 = r1
            if (r19 == 0) goto L93
            z1.y r1 = r0.f86332b
            r22 = r5
            r25 = r6
            long r5 = r1.f86422c
            r26 = r5
            goto L99
        L93:
            r22 = r5
            r25 = r6
            r26 = r41
        L99:
            z1.y r1 = r0.f86332b
            K1.m r5 = r1.f86423d
            r6 = 524288(0x80000, float:7.34684E-40)
            r6 = r46 & r6
            if (r6 == 0) goto La6
            z1.D r0 = r0.f86333c
            goto La8
        La6:
            r0 = r43
        La8:
            r6 = 1048576(0x100000, float:1.469368E-39)
            r6 = r46 & r6
            if (r6 == 0) goto Lb3
            K1.f r6 = r1.f86425f
            r28 = r6
            goto Lb5
        Lb3:
            r28 = r44
        Lb5:
            r6 = 2097152(0x200000, float:2.938736E-39)
            r6 = r46 & r6
            if (r6 == 0) goto Lc0
            int r6 = r1.f86426g
            r29 = r6
            goto Lc2
        Lc0:
            r29 = r45
        Lc2:
            int r6 = r1.f86427h
            K1.n r1 = r1.f86428i
            r40 = r1
            z1.X r1 = new z1.X
            r19 = r6
            z1.L r6 = new z1.L
            r35 = r5
            K1.k r5 = r4.f86281a
            r30 = r6
            long r5 = r5.a()
            boolean r5 = V0.C2558y.c(r2, r5)
            if (r5 == 0) goto Le1
            K1.k r2 = r4.f86281a
            goto Lf0
        Le1:
            r4 = 16
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 == 0) goto Lee
            K1.c r4 = new K1.c
            r4.<init>(r2)
            r2 = r4
            goto Lf0
        Lee:
            K1.k$a r2 = K1.k.a.f9880a
        Lf0:
            r3 = 0
            if (r0 == 0) goto L100
            z1.C r4 = r0.f86239a
            r24 = r4
        Lf7:
            r6 = r7
            r7 = r2
            r2 = r19
            r19 = r6
            r6 = r30
            goto L103
        L100:
            r24 = r3
            goto Lf7
        L103:
            r6.<init>(r7, r8, r10, r11, r12, r13, r14, r15, r17, r18, r19, r20, r22, r23, r24, r25)
            z1.y r4 = new z1.y
            if (r0 == 0) goto L10c
            z1.B r3 = r0.f86240b
        L10c:
            r39 = r2
            r36 = r3
            r30 = r4
            r33 = r26
            r37 = r28
            r38 = r29
            r30.<init>(r31, r32, r33, r35, r36, r37, r38, r39, r40)
            r2 = r30
            r1.<init>(r6, r2, r0)
            return r1
    }

    public static p507z1.X e(p507z1.X r29, long r30, long r32, D1.p r34, D1.n r35, D1.f r36, long r37, K1.i r39, int r40, long r41, int r43) {
            r0 = r29
            r1 = r43
            r2 = r1 & 1
            if (r2 == 0) goto Lc
            long r2 = V0.C2558y.f23311i
            r5 = r2
            goto Le
        Lc:
            r5 = r30
        Le:
            r2 = r1 & 2
            if (r2 == 0) goto L16
            long r2 = O1.p.f14409c
            r9 = r2
            goto L18
        L16:
            r9 = r32
        L18:
            r2 = r1 & 4
            r25 = 0
            if (r2 == 0) goto L21
            r11 = r25
            goto L23
        L21:
            r11 = r34
        L23:
            r2 = r1 & 8
            if (r2 == 0) goto L2a
            r12 = r25
            goto L2c
        L2a:
            r12 = r35
        L2c:
            r2 = r1 & 32
            if (r2 == 0) goto L33
            r14 = r25
            goto L35
        L33:
            r14 = r36
        L35:
            r2 = r1 & 128(0x80, float:1.8E-43)
            if (r2 == 0) goto L3e
            long r2 = O1.p.f14409c
            r16 = r2
            goto L40
        L3e:
            r16 = r37
        L40:
            long r21 = V0.C2558y.f23311i
            r2 = r1 & 4096(0x1000, float:5.74E-42)
            if (r2 == 0) goto L49
            r23 = r25
            goto L4b
        L49:
            r23 = r39
        L4b:
            r2 = 32768(0x8000, float:4.5918E-41)
            r2 = r2 & r1
            if (r2 == 0) goto L53
            r2 = 0
            goto L55
        L53:
            r2 = r40
        L55:
            r3 = 131072(0x20000, float:1.83671E-40)
            r1 = r1 & r3
            if (r1 == 0) goto L5f
            long r3 = O1.p.f14409c
            r27 = r3
            goto L61
        L5f:
            r27 = r41
        L61:
            z1.L r4 = r0.f86331a
            r7 = 0
            r8 = 2143289344(0x7fc00000, float:NaN)
            r13 = 0
            r15 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r24 = 0
            r26 = 0
            z1.L r1 = p507z1.M.a(r4, r5, r7, r8, r9, r11, r12, r13, r14, r15, r16, r18, r19, r20, r21, r23, r24, r25, r26)
            z1.y r3 = r0.f86332b
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r31 = r2
            r30 = r3
            r32 = r4
            r35 = r5
            r37 = r6
            r38 = r7
            r39 = r8
            r40 = r9
            r36 = r25
            r33 = r27
            z1.y r2 = p507z1.C7037z.a(r30, r31, r32, r33, r35, r36, r37, r38, r39, r40)
            z1.L r3 = r0.f86331a
            if (r3 != r1) goto L9f
            z1.y r3 = r0.f86332b
            if (r3 != r2) goto L9f
            return r0
        L9f:
            z1.X r0 = new z1.X
            r0.<init>(r1, r2)
            return r0
    }

    public final long b() {
            r2 = this;
            z1.L r2 = r2.f86331a
            K1.k r2 = r2.f86281a
            long r0 = r2.a()
            return r0
    }

    public final boolean c(p507z1.X r3) {
            r2 = this;
            if (r2 == r3) goto L19
            z1.y r0 = r3.f86332b
            z1.y r1 = r2.f86332b
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 == 0) goto L17
            z1.L r2 = r2.f86331a
            z1.L r3 = r3.f86331a
            boolean r2 = r2.a(r3)
            if (r2 == 0) goto L17
            goto L19
        L17:
            r2 = 0
            return r2
        L19:
            r2 = 1
            return r2
    }

    public final p507z1.X d(p507z1.X r4) {
            r3 = this;
            if (r4 == 0) goto L21
            z1.X r0 = p507z1.X.f86330d
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto Lb
            goto L21
        Lb:
            z1.X r0 = new z1.X
            z1.L r1 = r3.f86331a
            z1.L r2 = r4.f86331a
            z1.L r1 = r1.c(r2)
            z1.y r3 = r3.f86332b
            z1.y r4 = r4.f86332b
            z1.y r3 = r3.a(r4)
            r0.<init>(r1, r3)
            return r0
        L21:
            return r3
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p507z1.X
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            z1.X r5 = (p507z1.X) r5
            z1.L r1 = r5.f86331a
            z1.L r3 = r4.f86331a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            z1.y r1 = r4.f86332b
            z1.y r3 = r5.f86332b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            z1.D r4 = r4.f86333c
            z1.D r5 = r5.f86333c
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            z1.L r0 = r2.f86331a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            z1.y r1 = r2.f86332b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            z1.D r2 = r2.f86333c
            if (r2 == 0) goto L1a
            int r2 = r2.hashCode()
            goto L1b
        L1a:
            r2 = 0
        L1b:
            int r1 = r1 + r2
            return r1
    }

    public final java.lang.String toString() {
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TextStyle(color="
            r0.<init>(r1)
            long r1 = r5.b()
            java.lang.String r1 = V0.C2558y.i(r1)
            r0.append(r1)
            java.lang.String r1 = ", brush="
            r0.append(r1)
            z1.L r1 = r5.f86331a
            K1.k r2 = r1.f86281a
            V0.v r2 = r2.d()
            r0.append(r2)
            java.lang.String r2 = ", alpha="
            r0.append(r2)
            K1.k r2 = r1.f86281a
            float r2 = r2.getAlpha()
            r0.append(r2)
            java.lang.String r2 = ", fontSize="
            r0.append(r2)
            long r2 = r1.f86282b
            java.lang.String r2 = O1.p.e(r2)
            r0.append(r2)
            java.lang.String r2 = ", fontWeight="
            r0.append(r2)
            D1.p r2 = r1.f86283c
            r0.append(r2)
            java.lang.String r2 = ", fontStyle="
            r0.append(r2)
            D1.n r2 = r1.f86284d
            r0.append(r2)
            java.lang.String r2 = ", fontSynthesis="
            r0.append(r2)
            D1.o r2 = r1.f86285e
            r0.append(r2)
            java.lang.String r2 = ", fontFamily="
            r0.append(r2)
            D1.f r2 = r1.f86286f
            r0.append(r2)
            java.lang.String r2 = ", fontFeatureSettings="
            r0.append(r2)
            java.lang.String r2 = r1.f86287g
            r0.append(r2)
            java.lang.String r2 = ", letterSpacing="
            r0.append(r2)
            long r2 = r1.f86288h
            java.lang.String r2 = O1.p.e(r2)
            r0.append(r2)
            java.lang.String r2 = ", baselineShift="
            r0.append(r2)
            K1.a r2 = r1.f86289i
            r0.append(r2)
            java.lang.String r2 = ", textGeometricTransform="
            r0.append(r2)
            K1.l r2 = r1.f86290j
            r0.append(r2)
            java.lang.String r2 = ", localeList="
            r0.append(r2)
            G1.c r2 = r1.f86291k
            r0.append(r2)
            java.lang.String r2 = ", background="
            r0.append(r2)
            long r2 = r1.l
            java.lang.String r4 = ", textDecoration="
            G4.C1135c.f(r2, r4, r0)
            K1.i r2 = r1.f86292m
            r0.append(r2)
            java.lang.String r2 = ", shadow="
            r0.append(r2)
            V0.e0 r2 = r1.f86293n
            r0.append(r2)
            java.lang.String r2 = ", drawStyle="
            r0.append(r2)
            X0.f r1 = r1.f86295p
            r0.append(r1)
            java.lang.String r1 = ", textAlign="
            r0.append(r1)
            z1.y r1 = r5.f86332b
            int r2 = r1.f86420a
            java.lang.String r2 = K1.h.a(r2)
            r0.append(r2)
            java.lang.String r2 = ", textDirection="
            r0.append(r2)
            int r2 = r1.f86421b
            java.lang.String r2 = K1.j.a(r2)
            r0.append(r2)
            java.lang.String r2 = ", lineHeight="
            r0.append(r2)
            long r2 = r1.f86422c
            java.lang.String r2 = O1.p.e(r2)
            r0.append(r2)
            java.lang.String r2 = ", textIndent="
            r0.append(r2)
            K1.m r2 = r1.f86423d
            r0.append(r2)
            java.lang.String r2 = ", platformStyle="
            r0.append(r2)
            z1.D r5 = r5.f86333c
            r0.append(r5)
            java.lang.String r5 = ", lineHeightStyle="
            r0.append(r5)
            K1.f r5 = r1.f86425f
            r0.append(r5)
            java.lang.String r5 = ", lineBreak="
            r0.append(r5)
            int r5 = r1.f86426g
            java.lang.String r5 = K1.e.a(r5)
            r0.append(r5)
            java.lang.String r5 = ", hyphens="
            r0.append(r5)
            int r5 = r1.f86427h
            java.lang.String r5 = K1.d.a(r5)
            r0.append(r5)
            java.lang.String r5 = ", textMotion="
            r0.append(r5)
            K1.n r5 = r1.f86428i
            r0.append(r5)
            r5 = 41
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            return r5
    }
}
