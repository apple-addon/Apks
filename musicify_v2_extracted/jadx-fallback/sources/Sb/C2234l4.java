package Sb;

/* JADX INFO: renamed from: Sb.l4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2234l4 {
    public static final void a(p140g8.a r17, long r18, p003a0.g r20, float r21, S.T0 r22, p506z0.InterfaceC6988n r23, int r24) {
            r7 = r24
            r0 = -822937772(0xffffffffcef2f754, float:-2.0381476E9)
            r1 = r23
            z0.q r15 = r1.i(r0)
            r0 = r7 | 27794(0x6c92, float:3.8948E-41)
            r0 = r0 & 9363(0x2493, float:1.312E-41)
            r1 = 9362(0x2492, float:1.3119E-41)
            if (r0 != r1) goto L29
            boolean r0 = r15.j()
            if (r0 != 0) goto L1a
            goto L29
        L1a:
            r15.I()
            r1 = r17
            r2 = r18
            r4 = r20
            r5 = r21
            r6 = r22
            goto L88
        L29:
            r15.z0()
            r0 = r7 & 1
            if (r0 == 0) goto L45
            boolean r0 = r15.g0()
            if (r0 == 0) goto L37
            goto L45
        L37:
            r15.I()
            r9 = r17
            r10 = r18
            r12 = r20
            r13 = r21
            r14 = r22
            goto L73
        L45:
            z0.E1 r0 = Rb.n.f17010e
            java.lang.Object r0 = r15.y(r0)
            bc.g r0 = (p036bc.g) r0
            g8.a r0 = r0.f35690C
            z0.E1 r1 = Rb.n.f17009d
            java.lang.Object r1 = r15.y(r1)
            bc.a r1 = (p036bc.a) r1
            long r1 = r1.f35667z
            z0.E1 r3 = Rb.n.f17011f
            java.lang.Object r3 = r15.y(r3)
            bc.f r3 = (p036bc.f) r3
            a0.g r3 = r3.f35680e
            float r4 = Sb.C2206h4.f20196a
            float r5 = Sb.C2206h4.f20197b
            float r6 = Sb.C2206h4.f20198c
            S.T0 r8 = new S.T0
            r8.<init>(r5, r6, r5, r6)
            r9 = r0
            r10 = r1
            r12 = r3
            r13 = r4
            r14 = r8
        L73:
            r15.Z()
            r0 = 2132019681(0x7f1409e1, float:1.9677704E38)
            java.lang.String r8 = O1.q.s(r15, r0)
            r16 = 221184(0x36000, float:3.09945E-40)
            b(r8, r9, r10, r12, r13, r14, r15, r16)
            r1 = r9
            r2 = r10
            r4 = r12
            r5 = r13
            r6 = r14
        L88:
            z0.S0 r8 = r15.a0()
            if (r8 == 0) goto L95
            Sb.i4 r0 = new Sb.i4
            r0.<init>(r1, r2, r4, r5, r6, r7)
            r8.f85921d = r0
        L95:
            return
    }

    public static final void b(java.lang.String r28, p140g8.a r29, long r30, p003a0.g r32, float r33, S.T0 r34, p506z0.InterfaceC6988n r35, int r36) {
            r2 = r29
            r3 = r30
            r0 = r32
            r1 = r33
            r5 = r34
            r6 = r36
            r7 = -1369055820(0xffffffffae65ddb4, float:-5.2265484E-11)
            r8 = r35
            z0.q r7 = r8.i(r7)
            r8 = r6 & 6
            if (r8 != 0) goto L26
            r8 = r28
            boolean r9 = r7.O(r8)
            if (r9 == 0) goto L23
            r9 = 4
            goto L24
        L23:
            r9 = 2
        L24:
            r9 = r9 | r6
            goto L29
        L26:
            r8 = r28
            r9 = r6
        L29:
            r10 = r6 & 48
            if (r10 != 0) goto L39
            boolean r10 = r7.C(r2)
            if (r10 == 0) goto L36
            r10 = 32
            goto L38
        L36:
            r10 = 16
        L38:
            r9 = r9 | r10
        L39:
            r10 = r6 & 384(0x180, float:5.38E-43)
            if (r10 != 0) goto L49
            boolean r10 = r7.f(r3)
            if (r10 == 0) goto L46
            r10 = 256(0x100, float:3.59E-43)
            goto L48
        L46:
            r10 = 128(0x80, float:1.8E-43)
        L48:
            r9 = r9 | r10
        L49:
            r10 = r6 & 3072(0xc00, float:4.305E-42)
            if (r10 != 0) goto L59
            boolean r10 = r7.O(r0)
            if (r10 == 0) goto L56
            r10 = 2048(0x800, float:2.87E-42)
            goto L58
        L56:
            r10 = 1024(0x400, float:1.435E-42)
        L58:
            r9 = r9 | r10
        L59:
            r10 = r6 & 24576(0x6000, float:3.4438E-41)
            if (r10 != 0) goto L69
            boolean r10 = r7.d(r1)
            if (r10 == 0) goto L66
            r10 = 16384(0x4000, float:2.2959E-41)
            goto L68
        L66:
            r10 = 8192(0x2000, float:1.148E-41)
        L68:
            r9 = r9 | r10
        L69:
            r10 = 196608(0x30000, float:2.75506E-40)
            r10 = r10 & r6
            if (r10 != 0) goto L7a
            boolean r10 = r7.O(r5)
            if (r10 == 0) goto L77
            r10 = 131072(0x20000, float:1.83671E-40)
            goto L79
        L77:
            r10 = 65536(0x10000, float:9.1835E-41)
        L79:
            r9 = r9 | r10
        L7a:
            r10 = 74899(0x12493, float:1.04956E-40)
            r10 = r10 & r9
            r11 = 74898(0x12492, float:1.04954E-40)
            if (r10 != r11) goto L90
            boolean r10 = r7.j()
            if (r10 != 0) goto L8a
            goto L90
        L8a:
            r7.I()
            r24 = r7
            goto Lda
        L90:
            r7.z0()
            r10 = r6 & 1
            if (r10 == 0) goto La1
            boolean r10 = r7.g0()
            if (r10 == 0) goto L9e
            goto La1
        L9e:
            r7.I()
        La1:
            r7.Z()
            O0.i$a r10 = O0.i.a.f14365a
            O0.i r10 = K.E.a(r1, r3, r10, r0)
            O0.i r10 = S.O0.e(r10, r5)
            z1.X r23 = r2.d(r7)
            r9 = r9 & 910(0x38e, float:1.275E-42)
            r21 = 0
            r22 = 0
            r24 = r7
            r7 = 0
            r25 = r9
            r9 = 0
            r4 = r10
            r10 = 0
            r11 = 0
            r12 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r18 = 0
            r19 = 0
            r20 = 1
            r26 = 24576(0x6000, float:3.4438E-41)
            r27 = 114680(0x1bff8, float:1.60701E-40)
            r3 = r28
            r5 = r30
            p446w0.S5.b(r3, r4, r5, r7, r9, r10, r11, r12, r14, r15, r16, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
        Lda:
            z0.S0 r9 = r24.a0()
            if (r9 == 0) goto Lf2
            Sb.k4 r0 = new Sb.k4
            r3 = r30
            r5 = r32
            r7 = r34
            r8 = r36
            r6 = r1
            r1 = r28
            r0.<init>(r1, r2, r3, r5, r6, r7, r8)
            r9.f85921d = r0
        Lf2:
            return
    }

    public static final void c(p140g8.a r17, long r18, p003a0.g r20, float r21, S.T0 r22, p506z0.InterfaceC6988n r23, int r24) {
            r7 = r24
            r0 = -435420340(0xffffffffe60c034c, float:-1.6529803E23)
            r1 = r23
            z0.q r15 = r1.i(r0)
            r0 = r7 | 27794(0x6c92, float:3.8948E-41)
            r0 = r0 & 9363(0x2493, float:1.312E-41)
            r1 = 9362(0x2492, float:1.3119E-41)
            if (r0 != r1) goto L29
            boolean r0 = r15.j()
            if (r0 != 0) goto L1a
            goto L29
        L1a:
            r15.I()
            r1 = r17
            r2 = r18
            r4 = r20
            r5 = r21
            r6 = r22
            goto L88
        L29:
            r15.z0()
            r0 = r7 & 1
            if (r0 == 0) goto L45
            boolean r0 = r15.g0()
            if (r0 == 0) goto L37
            goto L45
        L37:
            r15.I()
            r9 = r17
            r10 = r18
            r12 = r20
            r13 = r21
            r14 = r22
            goto L73
        L45:
            z0.E1 r0 = Rb.n.f17010e
            java.lang.Object r0 = r15.y(r0)
            bc.g r0 = (p036bc.g) r0
            g8.a r0 = r0.f35690C
            z0.E1 r1 = Rb.n.f17009d
            java.lang.Object r1 = r15.y(r1)
            bc.a r1 = (p036bc.a) r1
            long r1 = r1.f35667z
            z0.E1 r3 = Rb.n.f17011f
            java.lang.Object r3 = r15.y(r3)
            bc.f r3 = (p036bc.f) r3
            a0.g r3 = r3.f35680e
            float r4 = Sb.C2206h4.f20196a
            float r5 = Sb.C2206h4.f20197b
            float r6 = Sb.C2206h4.f20198c
            S.T0 r8 = new S.T0
            r8.<init>(r5, r6, r5, r6)
            r9 = r0
            r10 = r1
            r12 = r3
            r13 = r4
            r14 = r8
        L73:
            r15.Z()
            r0 = 2132019692(0x7f1409ec, float:1.9677726E38)
            java.lang.String r8 = O1.q.s(r15, r0)
            r16 = 221184(0x36000, float:3.09945E-40)
            b(r8, r9, r10, r12, r13, r14, r15, r16)
            r1 = r9
            r2 = r10
            r4 = r12
            r5 = r13
            r6 = r14
        L88:
            z0.S0 r8 = r15.a0()
            if (r8 == 0) goto L95
            Sb.j4 r0 = new Sb.j4
            r0.<init>(r1, r2, r4, r5, r6, r7)
            r8.f85921d = r0
        L95:
            return
    }
}
