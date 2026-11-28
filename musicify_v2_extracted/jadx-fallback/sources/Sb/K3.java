package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class K3 {
    public static final void a(O0.i r26, java.util.List r27, p308oi.l r28, java.lang.String r29, boolean r30, boolean r31, p308oi.q r32, p308oi.p r33, boolean r34, S.T0 r35, p506z0.InterfaceC6988n r36, int r37, int r38) {
            r2 = r27
            r3 = r28
            r7 = r30
            r4 = r32
            r5 = r33
            r10 = r35
            r11 = r37
            r12 = r38
            java.lang.String r0 = "entities"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "onLockupClicked"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "onLockupLongClicked"
            kotlin.jvm.internal.l.g(r5, r0)
            r0 = 1856410033(0x6ea691b1, float:2.577532E28)
            r1 = r36
            z0.q r8 = r1.i(r0)
            r0 = r11 & 6
            r13 = r26
            if (r0 != 0) goto L39
            boolean r0 = r8.O(r13)
            if (r0 == 0) goto L36
            r0 = 4
            goto L37
        L36:
            r0 = 2
        L37:
            r0 = r0 | r11
            goto L3a
        L39:
            r0 = r11
        L3a:
            r1 = r11 & 48
            if (r1 != 0) goto L4a
            boolean r1 = r8.C(r2)
            if (r1 == 0) goto L47
            r1 = 32
            goto L49
        L47:
            r1 = 16
        L49:
            r0 = r0 | r1
        L4a:
            r1 = r11 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L5a
            boolean r1 = r8.C(r3)
            if (r1 == 0) goto L57
            r1 = 256(0x100, float:3.59E-43)
            goto L59
        L57:
            r1 = 128(0x80, float:1.8E-43)
        L59:
            r0 = r0 | r1
        L5a:
            r1 = r12 & 8
            if (r1 == 0) goto L63
            r0 = r0 | 3072(0xc00, float:4.305E-42)
        L60:
            r14 = r29
            goto L75
        L63:
            r14 = r11 & 3072(0xc00, float:4.305E-42)
            if (r14 != 0) goto L60
            r14 = r29
            boolean r15 = r8.O(r14)
            if (r15 == 0) goto L72
            r15 = 2048(0x800, float:2.87E-42)
            goto L74
        L72:
            r15 = 1024(0x400, float:1.435E-42)
        L74:
            r0 = r0 | r15
        L75:
            r15 = r11 & 24576(0x6000, float:3.4438E-41)
            if (r15 != 0) goto L85
            boolean r15 = r8.c(r7)
            if (r15 == 0) goto L82
            r15 = 16384(0x4000, float:2.2959E-41)
            goto L84
        L82:
            r15 = 8192(0x2000, float:1.148E-41)
        L84:
            r0 = r0 | r15
        L85:
            r15 = r12 & 32
            r16 = 196608(0x30000, float:2.75506E-40)
            if (r15 == 0) goto L90
            r0 = r0 | r16
            r9 = r31
            goto La3
        L90:
            r16 = r11 & r16
            r9 = r31
            if (r16 != 0) goto La3
            boolean r16 = r8.c(r9)
            if (r16 == 0) goto L9f
            r16 = 131072(0x20000, float:1.83671E-40)
            goto La1
        L9f:
            r16 = 65536(0x10000, float:9.1835E-41)
        La1:
            r0 = r0 | r16
        La3:
            r16 = 1572864(0x180000, float:2.204052E-39)
            r16 = r11 & r16
            if (r16 != 0) goto Lb6
            boolean r16 = r8.C(r4)
            if (r16 == 0) goto Lb2
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Lb4
        Lb2:
            r16 = 524288(0x80000, float:7.34684E-40)
        Lb4:
            r0 = r0 | r16
        Lb6:
            r16 = 12582912(0xc00000, float:1.7632415E-38)
            r16 = r11 & r16
            if (r16 != 0) goto Lc9
            boolean r16 = r8.C(r5)
            if (r16 == 0) goto Lc5
            r16 = 8388608(0x800000, float:1.1754944E-38)
            goto Lc7
        Lc5:
            r16 = 4194304(0x400000, float:5.877472E-39)
        Lc7:
            r0 = r0 | r16
        Lc9:
            r6 = r12 & 256(0x100, float:3.59E-43)
            r19 = r0
            r20 = 100663296(0x6000000, float:2.4074124E-35)
            if (r6 == 0) goto Ld6
            r19 = r19 | r20
            r0 = r34
            goto Le9
        Ld6:
            r20 = r11 & r20
            r0 = r34
            if (r20 != 0) goto Le9
            boolean r21 = r8.c(r0)
            if (r21 == 0) goto Le5
            r21 = 67108864(0x4000000, float:1.5046328E-36)
            goto Le7
        Le5:
            r21 = 33554432(0x2000000, float:9.403955E-38)
        Le7:
            r19 = r19 | r21
        Le9:
            r21 = 805306368(0x30000000, float:4.656613E-10)
            r21 = r11 & r21
            if (r21 != 0) goto Lfc
            boolean r21 = r8.O(r10)
            if (r21 == 0) goto Lf8
            r21 = 536870912(0x20000000, float:1.0842022E-19)
            goto Lfa
        Lf8:
            r21 = 268435456(0x10000000, float:2.524355E-29)
        Lfa:
            r19 = r19 | r21
        Lfc:
            r7 = r19
            r19 = 306783379(0x12492493, float:6.34695E-28)
            r0 = r7 & r19
            r19 = r1
            r1 = 306783378(0x12492492, float:6.3469493E-28)
            if (r0 != r1) goto L11c
            boolean r0 = r8.j()
            if (r0 != 0) goto L111
            goto L11c
        L111:
            r8.I()
            r22 = r8
            r6 = r9
            r4 = r14
            r9 = r34
            goto L238
        L11c:
            if (r19 == 0) goto L120
            r0 = 0
            r14 = r0
        L120:
            r0 = 0
            if (r15 == 0) goto L124
            r9 = r0
        L124:
            if (r6 == 0) goto L128
            r6 = r0
            goto L12a
        L128:
            r6 = r34
        L12a:
            r1 = 3
            U.L r15 = U.O.a(r0, r8, r1)
            r1 = 1854726522(0x6e8ce17a, float:2.1800243E28)
            r8.P(r1)
            r1 = 1854714299(0x6e8cb1bb, float:2.1771382E28)
            r8.P(r1)
            if (r3 == 0) goto L13f
            float r1 = (float) r0
            goto L149
        L13f:
            z0.E1 r1 = Rb.n.f17008c
            java.lang.Object r1 = r8.y(r1)
            bc.l r1 = (p036bc.l) r1
            float r1 = r1.f35823h
        L149:
            r8.Y(r0)
            r0 = 1854717339(0x6e8cbd9b, float:2.177856E28)
            r8.P(r0)
            if (r3 == 0) goto L157
            r0 = 0
            float r3 = (float) r0
            goto L162
        L157:
            r0 = 0
            z0.E1 r3 = Rb.n.f17008c
            java.lang.Object r3 = r8.y(r3)
            bc.l r3 = (p036bc.l) r3
            float r3 = r3.f35823h
        L162:
            r8.Y(r0)
            r0 = 1854720365(0x6e8cc96d, float:2.1785705E28)
            r8.P(r0)
            if (r30 != 0) goto L16f
            if (r28 == 0) goto L171
        L16f:
            r0 = 0
            goto L17e
        L171:
            z0.E1 r0 = Rb.n.f17008c
            java.lang.Object r0 = r8.y(r0)
            bc.l r0 = (p036bc.l) r0
            float r0 = r0.f35817b
            r4 = r0
            r0 = 0
            goto L17f
        L17e:
            float r4 = (float) r0
        L17f:
            r8.Y(r0)
            r0 = 1854723864(0x6e8cd718, float:2.1793967E28)
            r8.P(r0)
            if (r9 == 0) goto L18d
            r0 = 0
            float r5 = (float) r0
            goto L198
        L18d:
            r0 = 0
            z0.E1 r5 = Rb.n.f17008c
            java.lang.Object r5 = r8.y(r5)
            bc.l r5 = (p036bc.l) r5
            float r5 = r5.f35817b
        L198:
            r8.Y(r0)
            S.T0 r0 = new S.T0
            r0.<init>(r4, r1, r5, r3)
            r1 = 1854727508(0x6e8ce554, float:2.180257E28)
            r8.P(r1)
            if (r10 == 0) goto L1ac
            S.T0 r0 = O2.j.j(r0, r10, r8)
        L1ac:
            r19 = r0
            r0 = 0
            r8.Y(r0)
            r8.Y(r0)
            r1 = 1854736410(0x6e8d081a, float:2.182359E28)
            r8.P(r1)
            r1 = r7 & 896(0x380, float:1.256E-42)
            r3 = 1
            r4 = 256(0x100, float:3.59E-43)
            if (r1 != r4) goto L1c4
            r1 = r3
            goto L1c5
        L1c4:
            r1 = r0
        L1c5:
            boolean r4 = r8.C(r2)
            r1 = r1 | r4
            r4 = r7 & 7168(0x1c00, float:1.0045E-41)
            r5 = 2048(0x800, float:2.87E-42)
            if (r4 != r5) goto L1d2
            r4 = r3
            goto L1d3
        L1d2:
            r4 = r0
        L1d3:
            r1 = r1 | r4
            r4 = 3670016(0x380000, float:5.142788E-39)
            r4 = r4 & r7
            r5 = 1048576(0x100000, float:1.469368E-39)
            if (r4 != r5) goto L1dd
            r4 = r3
            goto L1de
        L1dd:
            r4 = r0
        L1de:
            r1 = r1 | r4
            r4 = 29360128(0x1c00000, float:7.052966E-38)
            r4 = r4 & r7
            r5 = 8388608(0x800000, float:1.1754944E-38)
            if (r4 != r5) goto L1e8
            r4 = r3
            goto L1e9
        L1e8:
            r4 = r0
        L1e9:
            r1 = r1 | r4
            r4 = 234881024(0xe000000, float:1.5777218E-30)
            r4 = r4 & r7
            r5 = 67108864(0x4000000, float:1.5046328E-36)
            if (r4 != r5) goto L1f2
            goto L1f3
        L1f2:
            r3 = r0
        L1f3:
            r1 = r1 | r3
            java.lang.Object r3 = r8.A()
            if (r1 != 0) goto L1fe
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r1) goto L200
        L1fe:
            r1 = r0
            goto L207
        L200:
            r25 = r14
            r14 = r0
            r0 = r3
            r3 = r25
            goto L217
        L207:
            Sb.H3 r0 = new Sb.H3
            r4 = r32
            r5 = r33
            r3 = r14
            r14 = r1
            r1 = r28
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r8.t(r0)
        L217:
            r21 = r0
            oi.l r21 = (p308oi.l) r21
            r8.Y(r14)
            r23 = r7 & 14
            r14 = r15
            r15 = r19
            r19 = 0
            r20 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r24 = 504(0x1f8, float:7.06E-43)
            r22 = r8
            U.C2403c.a(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r4 = r9
            r9 = r6
            r6 = r4
            r4 = r3
        L238:
            z0.S0 r13 = r22.a0()
            if (r13 == 0) goto L251
            Sb.I3 r0 = new Sb.I3
            r1 = r26
            r2 = r27
            r3 = r28
            r5 = r30
            r7 = r32
            r8 = r33
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r13.f85921d = r0
        L251:
            return
    }
}
