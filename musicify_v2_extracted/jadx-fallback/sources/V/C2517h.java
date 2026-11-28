package V;

/* JADX INFO: renamed from: V.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2517h {
    public static final void a(V.InterfaceC2511b.a r20, O0.i r21, V.Z r22, S.T0 r23, S.C2057e.m r24, S.C2057e.InterfaceC0196e r25, O.C r26, boolean r27, K.X0 r28, p308oi.l r29, p506z0.InterfaceC6988n r30, int r31, int r32) {
            r1 = r20
            r6 = r25
            r0 = r31
            r2 = -2072102870(0xffffffff847e382a, float:-2.9883346E-36)
            r3 = r30
            z0.q r12 = r3.i(r2)
            r2 = r0 & 6
            r3 = 2
            r4 = 4
            if (r2 != 0) goto L20
            boolean r2 = r12.O(r1)
            if (r2 == 0) goto L1d
            r2 = r4
            goto L1e
        L1d:
            r2 = r3
        L1e:
            r2 = r2 | r0
            goto L21
        L20:
            r2 = r0
        L21:
            r5 = r0 & 48
            if (r5 != 0) goto L34
            r5 = r21
            boolean r8 = r12.O(r5)
            if (r8 == 0) goto L30
            r8 = 32
            goto L32
        L30:
            r8 = 16
        L32:
            r2 = r2 | r8
            goto L36
        L34:
            r5 = r21
        L36:
            r8 = r0 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L49
            r8 = r22
            boolean r9 = r12.O(r8)
            if (r9 == 0) goto L45
            r9 = 256(0x100, float:3.59E-43)
            goto L47
        L45:
            r9 = 128(0x80, float:1.8E-43)
        L47:
            r2 = r2 | r9
            goto L4b
        L49:
            r8 = r22
        L4b:
            r9 = r0 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L5e
            r9 = r23
            boolean r10 = r12.O(r9)
            if (r10 == 0) goto L5a
            r10 = 2048(0x800, float:2.87E-42)
            goto L5c
        L5a:
            r10 = 1024(0x400, float:1.435E-42)
        L5c:
            r2 = r2 | r10
            goto L60
        L5e:
            r9 = r23
        L60:
            r2 = r2 | 24576(0x6000, float:3.4438E-41)
            r10 = 196608(0x30000, float:2.75506E-40)
            r11 = r0 & r10
            if (r11 != 0) goto L7d
            r11 = r32 & 32
            if (r11 != 0) goto L77
            r11 = r24
            boolean r13 = r12.O(r11)
            if (r13 == 0) goto L79
            r13 = 131072(0x20000, float:1.83671E-40)
            goto L7b
        L77:
            r11 = r24
        L79:
            r13 = 65536(0x10000, float:9.1835E-41)
        L7b:
            r2 = r2 | r13
            goto L7f
        L7d:
            r11 = r24
        L7f:
            r13 = 1572864(0x180000, float:2.204052E-39)
            r13 = r13 & r0
            if (r13 != 0) goto L90
            boolean r13 = r12.O(r6)
            if (r13 == 0) goto L8d
            r13 = 1048576(0x100000, float:1.469368E-39)
            goto L8f
        L8d:
            r13 = 524288(0x80000, float:7.34684E-40)
        L8f:
            r2 = r2 | r13
        L90:
            r13 = 12582912(0xc00000, float:1.7632415E-38)
            r13 = r13 & r0
            if (r13 != 0) goto L98
            r13 = 4194304(0x400000, float:5.877472E-39)
            r2 = r2 | r13
        L98:
            r13 = 100663296(0x6000000, float:2.4074124E-35)
            r13 = r13 | r2
            r14 = 805306368(0x30000000, float:4.656613E-10)
            r14 = r14 & r0
            if (r14 != 0) goto La3
            r13 = 369098752(0x16000000, float:1.0339758E-25)
            r13 = r13 | r2
        La3:
            r11 = r29
            boolean r2 = r12.C(r11)
            if (r2 == 0) goto Lad
            r2 = r4
            goto Lae
        Lad:
            r2 = r3
        Lae:
            r14 = 306783379(0x12492493, float:6.34695E-28)
            r14 = r14 & r13
            r30 = r10
            r10 = 306783378(0x12492492, float:6.3469493E-28)
            r16 = 0
            if (r14 != r10) goto Lc3
            r10 = r2 & 3
            if (r10 == r3) goto Lc0
            goto Lc3
        Lc0:
            r3 = r16
            goto Lc4
        Lc3:
            r3 = 1
        Lc4:
            r10 = r13 & 1
            boolean r3 = r12.s(r10, r3)
            if (r3 == 0) goto L1ae
            r12.z0()
            r3 = r0 & 1
            z0.n$a$a r10 = p506z0.InterfaceC6988n.a.f86081a
            r14 = -1908408321(0xffffffff8e3fffff, float:-2.3665825E-30)
            r17 = -458753(0xfffffffffff8ffff, float:NaN)
            if (r3 == 0) goto Lf7
            boolean r3 = r12.g0()
            if (r3 == 0) goto Le2
            goto Lf7
        Le2:
            r12.I()
            r3 = r32 & 32
            if (r3 == 0) goto Leb
            r13 = r13 & r17
        Leb:
            r3 = r13 & r14
            r14 = r26
            r13 = r27
            r8 = r28
            r15 = r3
            r3 = r24
            goto L129
        Lf7:
            r3 = r32 & 32
            if (r3 == 0) goto L102
            S.e$l r3 = S.C2057e.f18733c
            r13 = r13 & r17
        Lff:
            r17 = r14
            goto L105
        L102:
            r3 = r24
            goto Lff
        L105:
            I.y r14 = H.e1.a(r12)
            boolean r18 = r12.O(r14)
            java.lang.Object r15 = r12.A()
            if (r18 != 0) goto L115
            if (r15 != r10) goto L11d
        L115:
            O.C r15 = new O.C
            r15.<init>(r14)
            r12.t(r15)
        L11d:
            r14 = r15
            O.C r14 = (O.C) r14
            K.X0 r15 = K.a1.a(r12)
            r13 = r13 & r17
            r8 = r15
            r15 = r13
            r13 = 1
        L129:
            r12.Z()
            r17 = r15 & 14
            int r18 = r15 >> 15
            r18 = r18 & 112(0x70, float:1.57E-43)
            r17 = r17 | r18
            r18 = r17 & 14
            r7 = r18 ^ 6
            if (r7 <= r4) goto L140
            boolean r7 = r12.O(r1)
            if (r7 != 0) goto L144
        L140:
            r7 = r17 & 6
            if (r7 != r4) goto L146
        L144:
            r4 = 1
            goto L148
        L146:
            r4 = r16
        L148:
            r7 = r17 & 112(0x70, float:1.57E-43)
            r7 = r7 ^ 48
            r0 = 32
            if (r7 <= r0) goto L156
            boolean r7 = r12.O(r6)
            if (r7 != 0) goto L15a
        L156:
            r7 = r17 & 48
            if (r7 != r0) goto L15d
        L15a:
            r19 = 1
            goto L15f
        L15d:
            r19 = r16
        L15f:
            r0 = r4 | r19
            java.lang.Object r4 = r12.A()
            if (r0 != 0) goto L169
            if (r4 != r10) goto L176
        L169:
            V.d r4 = new V.d
            V.g r0 = new V.g
            r0.<init>(r1, r6)
            r4.<init>(r0)
            r12.t(r4)
        L176:
            V.Q r4 = (V.Q) r4
            int r0 = r15 >> 3
            r7 = r0 & 14
            r7 = r7 | r30
            r10 = r0 & 112(0x70, float:1.57E-43)
            r7 = r7 | r10
            r10 = r15 & 7168(0x1c00, float:1.0045E-41)
            r7 = r7 | r10
            r10 = 57344(0xe000, float:8.0356E-41)
            r10 = r10 & r15
            r7 = r7 | r10
            r10 = 29360128(0x1c00000, float:7.052966E-38)
            r0 = r0 & r10
            r0 = r0 | r7
            int r7 = r15 << 12
            r10 = 1879048192(0x70000000, float:1.5845633E29)
            r7 = r7 & r10
            r0 = r0 | r7
            int r7 = r15 >> 18
            r7 = r7 & 14
            int r2 = r2 << 3
            r2 = r2 & 112(0x70, float:1.57E-43)
            r2 = r2 | r7
            r10 = r6
            r7 = r13
            r6 = r14
            r13 = r0
            r14 = r2
            r2 = r5
            r5 = r9
            r9 = r3
            r3 = r22
            V.D.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r5 = r9
            r9 = r8
            r8 = r7
            r7 = r6
            goto L1b9
        L1ae:
            r12.I()
            r5 = r24
            r7 = r26
            r8 = r27
            r9 = r28
        L1b9:
            z0.S0 r13 = r12.a0()
            if (r13 == 0) goto L1d4
            V.f r0 = new V.f
            r2 = r21
            r3 = r22
            r4 = r23
            r6 = r25
            r10 = r29
            r11 = r31
            r12 = r32
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r13.f85921d = r0
        L1d4:
            return
    }
}
