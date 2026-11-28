package p507z1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f86296a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f86297b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f86298c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final K1.k f86299d = null;

    static {
            r0 = 14
            long r0 = O1.q.k(r0)
            p507z1.M.f86296a = r0
            r0 = 0
            long r0 = O1.q.k(r0)
            p507z1.M.f86297b = r0
            long r0 = V0.C2558y.f23310h
            p507z1.M.f86298c = r0
            long r0 = V0.C2558y.f23304b
            r2 = 16
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L21
            K1.c r2 = new K1.c
            r2.<init>(r0)
            goto L23
        L21:
            K1.k$a r2 = K1.k.a.f9880a
        L23:
            p507z1.M.f86299d = r2
            return
    }

    public static final p507z1.L a(p507z1.L r24, long r25, V0.AbstractC2555v r27, float r28, long r29, D1.p r31, D1.n r32, D1.o r33, D1.f r34, java.lang.String r35, long r36, K1.a r38, K1.l r39, G1.c r40, long r41, K1.i r43, V0.e0 r44, p507z1.C r45, X0.f r46) {
            r0 = r24
            r1 = r25
            r3 = r27
            r5 = r29
            r7 = r31
            r8 = r32
            r9 = r33
            r10 = r34
            r11 = r35
            r12 = r36
            r4 = r43
            O1.r[] r16 = O1.p.f14408b
            r16 = 1095216660480(0xff00000000, double:5.41108926696E-312)
            long r18 = r5 & r16
            r20 = 0
            int r18 = (r18 > r20 ? 1 : (r18 == r20 ? 0 : -1))
            if (r18 != 0) goto L28
            r19 = 1
            goto L2a
        L28:
            r19 = 0
        L2a:
            r22 = 16
            if (r19 != 0) goto L41
            long r14 = r0.f86282b
            boolean r14 = O1.p.a(r5, r14)
            if (r14 == 0) goto L37
            goto L41
        L37:
            r15 = r38
        L39:
            r6 = r44
        L3b:
            r7 = r45
        L3d:
            r14 = r46
            goto L114
        L41:
            if (r3 != 0) goto L53
            int r14 = (r1 > r22 ? 1 : (r1 == r22 ? 0 : -1))
            if (r14 == 0) goto L53
            K1.k r14 = r0.f86281a
            long r14 = r14.a()
            boolean r14 = V0.C2558y.c(r1, r14)
            if (r14 == 0) goto L37
        L53:
            if (r8 == 0) goto L5d
            D1.n r14 = r0.f86284d
            boolean r14 = r8.equals(r14)
            if (r14 == 0) goto L37
        L5d:
            if (r7 == 0) goto L67
            D1.p r14 = r0.f86283c
            boolean r14 = r7.equals(r14)
            if (r14 == 0) goto L37
        L67:
            if (r10 == 0) goto L6d
            D1.f r14 = r0.f86286f
            if (r10 != r14) goto L37
        L6d:
            long r14 = r12 & r16
            int r14 = (r14 > r20 ? 1 : (r14 == r20 ? 0 : -1))
            if (r14 != 0) goto L74
            goto L7c
        L74:
            long r14 = r0.f86288h
            boolean r14 = O1.p.a(r12, r14)
            if (r14 == 0) goto L37
        L7c:
            if (r4 == 0) goto L86
            K1.i r14 = r0.f86292m
            boolean r14 = r4.equals(r14)
            if (r14 == 0) goto L37
        L86:
            K1.k r14 = r0.f86281a
            V0.v r14 = r14.d()
            boolean r14 = kotlin.jvm.internal.l.c(r3, r14)
            if (r14 == 0) goto L37
            if (r3 == 0) goto L9e
            K1.k r14 = r0.f86281a
            float r14 = r14.getAlpha()
            int r14 = (r28 > r14 ? 1 : (r28 == r14 ? 0 : -1))
            if (r14 != 0) goto L37
        L9e:
            if (r9 == 0) goto La8
            D1.o r14 = r0.f86285e
            boolean r14 = r9.equals(r14)
            if (r14 == 0) goto L37
        La8:
            if (r11 == 0) goto Lb2
            java.lang.String r14 = r0.f86287g
            boolean r14 = r11.equals(r14)
            if (r14 == 0) goto L37
        Lb2:
            if (r38 == 0) goto Lbf
            K1.a r14 = r0.f86289i
            r15 = r38
            boolean r14 = r15.equals(r14)
            if (r14 == 0) goto L39
            goto Lc1
        Lbf:
            r15 = r38
        Lc1:
            if (r39 == 0) goto Lce
            K1.l r14 = r0.f86290j
            r4 = r39
            boolean r14 = r4.equals(r14)
            if (r14 == 0) goto L39
            goto Ld0
        Lce:
            r4 = r39
        Ld0:
            if (r40 == 0) goto Ldf
            G1.c r14 = r0.f86291k
            r4 = r40
            boolean r14 = r4.equals(r14)
            if (r14 == 0) goto L39
        Ldc:
            r4 = r41
            goto Le2
        Ldf:
            r4 = r40
            goto Ldc
        Le2:
            int r6 = (r4 > r22 ? 1 : (r4 == r22 ? 0 : -1))
            if (r6 == 0) goto Lee
            long r6 = r0.l
            boolean r6 = V0.C2558y.c(r4, r6)
            if (r6 == 0) goto L39
        Lee:
            r6 = r44
            if (r6 == 0) goto Lfa
            V0.e0 r7 = r0.f86293n
            boolean r7 = r6.equals(r7)
            if (r7 == 0) goto L3b
        Lfa:
            r7 = r45
            if (r7 == 0) goto L106
            z1.C r14 = r0.f86294o
            boolean r14 = r7.equals(r14)
            if (r14 == 0) goto L3d
        L106:
            r14 = r46
            if (r14 == 0) goto L113
            X0.f r4 = r0.f86295p
            boolean r4 = r14.equals(r4)
            if (r4 != 0) goto L113
            goto L114
        L113:
            return r0
        L114:
            K1.k$a r4 = K1.k.a.f9880a
            if (r3 == 0) goto L146
            boolean r1 = r3 instanceof V0.i0
            if (r1 == 0) goto L131
            r1 = r3
            V0.i0 r1 = (V0.i0) r1
            long r1 = r1.f23277a
            r5 = r28
            long r1 = C3.C0984b.k(r1, r5)
            int r3 = (r1 > r22 ? 1 : (r1 == r22 ? 0 : -1))
            if (r3 == 0) goto L14f
            K1.c r4 = new K1.c
            r4.<init>(r1)
            goto L14f
        L131:
            r5 = r28
            boolean r1 = r3 instanceof V0.d0
            if (r1 == 0) goto L140
            K1.b r4 = new K1.b
            r1 = r3
            V0.d0 r1 = (V0.d0) r1
            r4.<init>(r1, r5)
            goto L14f
        L140:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L146:
            int r3 = (r1 > r22 ? 1 : (r1 == r22 ? 0 : -1))
            if (r3 == 0) goto L14f
            K1.c r4 = new K1.c
            r4.<init>(r1)
        L14f:
            K1.k r1 = r0.f86281a
            K1.k r1 = r1.c(r4)
            if (r10 != 0) goto L15a
            D1.f r2 = r0.f86286f
            r10 = r2
        L15a:
            if (r18 != 0) goto L15f
            long r2 = r0.f86282b
            goto L161
        L15f:
            r2 = r29
        L161:
            if (r31 != 0) goto L166
            D1.p r4 = r0.f86283c
            goto L168
        L166:
            r4 = r31
        L168:
            if (r8 != 0) goto L16d
            D1.n r5 = r0.f86284d
            goto L16e
        L16d:
            r5 = r8
        L16e:
            if (r9 != 0) goto L173
            D1.o r8 = r0.f86285e
            r9 = r8
        L173:
            if (r11 != 0) goto L178
            java.lang.String r8 = r0.f86287g
            r11 = r8
        L178:
            long r16 = r12 & r16
            int r8 = (r16 > r20 ? 1 : (r16 == r20 ? 0 : -1))
            if (r8 != 0) goto L180
            long r12 = r0.f86288h
        L180:
            if (r15 != 0) goto L185
            K1.a r8 = r0.f86289i
            r15 = r8
        L185:
            if (r39 != 0) goto L18a
            K1.l r8 = r0.f86290j
            goto L18c
        L18a:
            r8 = r39
        L18c:
            r25 = r1
            if (r40 != 0) goto L193
            G1.c r1 = r0.f86291k
            goto L195
        L193:
            r1 = r40
        L195:
            int r16 = (r41 > r22 ? 1 : (r41 == r22 ? 0 : -1))
            if (r16 == 0) goto L1a0
            r37 = r1
            r26 = r2
            r1 = r41
            goto L1a6
        L1a0:
            r37 = r1
            r26 = r2
            long r1 = r0.l
        L1a6:
            if (r43 != 0) goto L1ab
            K1.i r3 = r0.f86292m
            goto L1ad
        L1ab:
            r3 = r43
        L1ad:
            if (r6 != 0) goto L1b1
            V0.e0 r6 = r0.f86293n
        L1b1:
            r38 = r1
            z1.C r1 = r0.f86294o
            if (r1 != 0) goto L1b8
            r1 = r7
        L1b8:
            if (r14 != 0) goto L1bd
            X0.f r0 = r0.f86295p
            r14 = r0
        L1bd:
            z1.L r0 = new z1.L
            r24 = r0
            r42 = r1
            r40 = r3
            r28 = r4
            r29 = r5
            r41 = r6
            r36 = r8
            r30 = r9
            r31 = r10
            r32 = r11
            r33 = r12
            r43 = r14
            r35 = r15
            r24.<init>(r25, r26, r28, r29, r30, r31, r32, r33, r35, r36, r37, r38, r40, r41, r42, r43)
            return r0
    }

    public static final java.lang.Object b(float r4, java.lang.Object r5, java.lang.Object r6) {
            double r0 = (double) r4
            r2 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 >= 0) goto L8
            return r5
        L8:
            return r6
    }

    public static final long c(long r7, long r9, float r11) {
            O1.r[] r0 = O1.p.f14408b
            r0 = 1095216660480(0xff00000000, double:5.41108926696E-312)
            long r2 = r7 & r0
            r4 = 0
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 != 0) goto L10
            goto L15
        L10:
            long r0 = r0 & r9
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 != 0) goto L28
        L15:
            O1.p r0 = new O1.p
            r0.<init>(r7)
            O1.p r7 = new O1.p
            r7.<init>(r9)
            java.lang.Object r7 = b(r11, r0, r7)
            O1.p r7 = (O1.p) r7
            long r7 = r7.f14410a
            return r7
        L28:
            if (r6 != 0) goto L2b
            goto L2d
        L2b:
            if (r0 != 0) goto L32
        L2d:
            java.lang.String r0 = "Cannot perform operation for Unspecified type."
            O1.i.a(r0)
        L32:
            long r0 = O1.p.b(r7)
            long r4 = O1.p.b(r9)
            boolean r0 = O1.r.a(r0, r4)
            if (r0 != 0) goto L69
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Cannot perform operation for "
            r0.<init>(r1)
            long r4 = O1.p.b(r7)
            java.lang.String r1 = O1.r.b(r4)
            r0.append(r1)
            java.lang.String r1 = " and "
            r0.append(r1)
            long r4 = O1.p.b(r9)
            java.lang.String r1 = O1.r.b(r4)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            O1.i.a(r0)
        L69:
            float r7 = O1.p.c(r7)
            float r8 = O1.p.c(r9)
            float r7 = O1.q.m(r7, r8, r11)
            long r7 = O1.q.p(r2, r7)
            return r7
    }
}
