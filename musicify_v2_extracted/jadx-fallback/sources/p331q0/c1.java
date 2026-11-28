package p331q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c1 {
    public static final void a(O0.i r18, V0.f0 r19, long r20, long r22, float r24, H0.h r25, p506z0.InterfaceC6988n r26, int r27, int r28) {
            r5 = r22
            r9 = r27
            r0 = 174096871(0xa6081e7, float:1.08096396E-32)
            r1 = r26
            z0.q r0 = r1.i(r0)
            r1 = r9 & 6
            r11 = r18
            if (r1 != 0) goto L1e
            boolean r1 = r0.O(r11)
            if (r1 == 0) goto L1b
            r1 = 4
            goto L1c
        L1b:
            r1 = 2
        L1c:
            r1 = r1 | r9
            goto L1f
        L1e:
            r1 = r9
        L1f:
            r2 = r28 & 2
            if (r2 == 0) goto L28
            r1 = r1 | 48
        L25:
            r3 = r19
            goto L3a
        L28:
            r3 = r9 & 48
            if (r3 != 0) goto L25
            r3 = r19
            boolean r4 = r0.O(r3)
            if (r4 == 0) goto L37
            r4 = 32
            goto L39
        L37:
            r4 = 16
        L39:
            r1 = r1 | r4
        L3a:
            r4 = r9 & 384(0x180, float:5.38E-43)
            r13 = r20
            if (r4 != 0) goto L4c
            boolean r4 = r0.f(r13)
            if (r4 == 0) goto L49
            r4 = 256(0x100, float:3.59E-43)
            goto L4b
        L49:
            r4 = 128(0x80, float:1.8E-43)
        L4b:
            r1 = r1 | r4
        L4c:
            r4 = r9 & 3072(0xc00, float:4.305E-42)
            if (r4 != 0) goto L5c
            boolean r4 = r0.f(r5)
            if (r4 == 0) goto L59
            r4 = 2048(0x800, float:2.87E-42)
            goto L5b
        L59:
            r4 = 1024(0x400, float:1.435E-42)
        L5b:
            r1 = r1 | r4
        L5c:
            r4 = r1 | 24576(0x6000, float:3.4438E-41)
            r7 = r28 & 32
            if (r7 == 0) goto L69
            r4 = 221184(0x36000, float:3.09945E-40)
            r4 = r4 | r1
        L66:
            r1 = r24
            goto L7c
        L69:
            r1 = 196608(0x30000, float:2.75506E-40)
            r1 = r1 & r9
            if (r1 != 0) goto L66
            r1 = r24
            boolean r8 = r0.d(r1)
            if (r8 == 0) goto L79
            r8 = 131072(0x20000, float:1.83671E-40)
            goto L7b
        L79:
            r8 = 65536(0x10000, float:9.1835E-41)
        L7b:
            r4 = r4 | r8
        L7c:
            r8 = 1572864(0x180000, float:2.204052E-39)
            r8 = r8 & r9
            if (r8 != 0) goto L90
            r8 = r25
            boolean r10 = r0.C(r8)
            if (r10 == 0) goto L8c
            r10 = 1048576(0x100000, float:1.469368E-39)
            goto L8e
        L8c:
            r10 = 524288(0x80000, float:7.34684E-40)
        L8e:
            r4 = r4 | r10
            goto L92
        L90:
            r8 = r25
        L92:
            r10 = 599187(0x92493, float:8.3964E-40)
            r10 = r10 & r4
            r15 = 599186(0x92492, float:8.39638E-40)
            r26 = 1
            r12 = 0
            if (r10 == r15) goto La1
            r10 = r26
            goto La2
        La1:
            r10 = r12
        La2:
            r4 = r4 & 1
            boolean r4 = r0.s(r4, r10)
            if (r4 == 0) goto L10b
            r0.z0()
            r4 = r9 & 1
            if (r4 == 0) goto Lbf
            boolean r4 = r0.g0()
            if (r4 == 0) goto Lb8
            goto Lbf
        Lb8:
            r0.I()
            r16 = r1
            r12 = r3
            goto Lcb
        Lbf:
            if (r2 == 0) goto Lc4
            V0.a0$a r2 = V0.a0.f23213a
            goto Lc5
        Lc4:
            r2 = r3
        Lc5:
            if (r7 == 0) goto Lc8
            float r1 = (float) r12
        Lc8:
            r16 = r1
            r12 = r2
        Lcb:
            r0.Z()
            z0.T r1 = p331q0.Q.f68999b
            java.lang.Object r2 = r0.y(r1)
            O1.f r2 = (O1.f) r2
            float r2 = r2.f14397a
            float r15 = r2 + r16
            z0.T r2 = p331q0.C5792x.f69329a
            V0.y r3 = new V0.y
            r3.<init>(r5)
            z0.P0 r2 = r2.b(r3)
            O1.f r3 = new O1.f
            r3.<init>(r15)
            z0.P0 r1 = r1.b(r3)
            z0.P0[] r1 = new p506z0.P0[]{r2, r1}
            q0.X0 r10 = new q0.X0
            r2 = r26
            r17 = r8
            r10.<init>(r11, r12, r13, r15, r16, r17)
            r3 = -2004281689(0xffffffff888916a7, float:-8.250713E-34)
            H0.h r2 = H0.i.c(r3, r2, r10, r0)
            r3 = 56
            p506z0.F.b(r1, r2, r0, r3)
            r2 = r12
            r7 = r16
            goto L110
        L10b:
            r0.I()
            r7 = r1
            r2 = r3
        L110:
            z0.S0 r11 = r0.a0()
            if (r11 == 0) goto L125
            q0.Y0 r0 = new q0.Y0
            r1 = r18
            r3 = r20
            r8 = r25
            r10 = r28
            r0.<init>(r1, r2, r3, r5, r7, r8, r9, r10)
            r11.f85921d = r0
        L125:
            return
    }

    public static final void b(p308oi.a r20, O0.i r21, boolean r22, V0.f0 r23, long r24, long r26, float r28, Q.k r29, H0.h r30, p506z0.InterfaceC6988n r31, int r32, int r33) {
            r7 = r26
            r9 = r28
            r0 = r32
            r1 = 2141308794(0x7fa1c77a, float:NaN)
            r2 = r31
            z0.q r1 = r2.i(r1)
            r2 = r0 & 6
            if (r2 != 0) goto L20
            r2 = r20
            boolean r3 = r1.C(r2)
            if (r3 == 0) goto L1d
            r3 = 4
            goto L1e
        L1d:
            r3 = 2
        L1e:
            r3 = r3 | r0
            goto L23
        L20:
            r2 = r20
            r3 = r0
        L23:
            r4 = r0 & 48
            r10 = r21
            if (r4 != 0) goto L35
            boolean r4 = r1.O(r10)
            if (r4 == 0) goto L32
            r4 = 32
            goto L34
        L32:
            r4 = 16
        L34:
            r3 = r3 | r4
        L35:
            r4 = r33 & 4
            if (r4 == 0) goto L3e
            r3 = r3 | 384(0x180, float:5.38E-43)
        L3b:
            r5 = r22
            goto L50
        L3e:
            r5 = r0 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L3b
            r5 = r22
            boolean r6 = r1.c(r5)
            if (r6 == 0) goto L4d
            r6 = 256(0x100, float:3.59E-43)
            goto L4f
        L4d:
            r6 = 128(0x80, float:1.8E-43)
        L4f:
            r3 = r3 | r6
        L50:
            r6 = r0 & 3072(0xc00, float:4.305E-42)
            r11 = r23
            if (r6 != 0) goto L62
            boolean r6 = r1.O(r11)
            if (r6 == 0) goto L5f
            r6 = 2048(0x800, float:2.87E-42)
            goto L61
        L5f:
            r6 = 1024(0x400, float:1.435E-42)
        L61:
            r3 = r3 | r6
        L62:
            r6 = r0 & 24576(0x6000, float:3.4438E-41)
            r12 = r24
            if (r6 != 0) goto L74
            boolean r6 = r1.f(r12)
            if (r6 == 0) goto L71
            r6 = 16384(0x4000, float:2.2959E-41)
            goto L73
        L71:
            r6 = 8192(0x2000, float:1.148E-41)
        L73:
            r3 = r3 | r6
        L74:
            r6 = 196608(0x30000, float:2.75506E-40)
            r6 = r6 & r0
            if (r6 != 0) goto L85
            boolean r6 = r1.f(r7)
            if (r6 == 0) goto L82
            r6 = 131072(0x20000, float:1.83671E-40)
            goto L84
        L82:
            r6 = 65536(0x10000, float:9.1835E-41)
        L84:
            r3 = r3 | r6
        L85:
            r6 = r33 & 64
            r14 = 1572864(0x180000, float:2.204052E-39)
            if (r6 == 0) goto L8d
            r3 = r3 | r14
            goto L9e
        L8d:
            r6 = r0 & r14
            if (r6 != 0) goto L9e
            r6 = 0
            boolean r6 = r1.O(r6)
            if (r6 == 0) goto L9b
            r6 = 1048576(0x100000, float:1.469368E-39)
            goto L9d
        L9b:
            r6 = 524288(0x80000, float:7.34684E-40)
        L9d:
            r3 = r3 | r6
        L9e:
            r6 = 12582912(0xc00000, float:1.7632415E-38)
            r6 = r6 & r0
            if (r6 != 0) goto Laf
            boolean r6 = r1.d(r9)
            if (r6 == 0) goto Lac
            r6 = 8388608(0x800000, float:1.1754944E-38)
            goto Lae
        Lac:
            r6 = 4194304(0x400000, float:5.877472E-39)
        Lae:
            r3 = r3 | r6
        Laf:
            r6 = 100663296(0x6000000, float:2.4074124E-35)
            r6 = r6 & r0
            if (r6 != 0) goto Lc3
            r6 = r29
            boolean r14 = r1.O(r6)
            if (r14 == 0) goto Lbf
            r14 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lc1
        Lbf:
            r14 = 33554432(0x2000000, float:9.403955E-38)
        Lc1:
            r3 = r3 | r14
            goto Lc5
        Lc3:
            r6 = r29
        Lc5:
            r14 = 805306368(0x30000000, float:4.656613E-10)
            r14 = r14 & r0
            if (r14 != 0) goto Ld9
            r14 = r30
            boolean r15 = r1.C(r14)
            if (r15 == 0) goto Ld5
            r15 = 536870912(0x20000000, float:1.0842022E-19)
            goto Ld7
        Ld5:
            r15 = 268435456(0x10000000, float:2.524355E-29)
        Ld7:
            r3 = r3 | r15
            goto Ldb
        Ld9:
            r14 = r30
        Ldb:
            r15 = 306783379(0x12492493, float:6.34695E-28)
            r15 = r15 & r3
            r31 = 1
            r0 = 306783378(0x12492492, float:6.3469493E-28)
            if (r15 == r0) goto Le9
            r0 = r31
            goto Lea
        Le9:
            r0 = 0
        Lea:
            r3 = r3 & 1
            boolean r0 = r1.s(r3, r0)
            if (r0 == 0) goto L150
            r1.z0()
            r0 = r32 & 1
            if (r0 == 0) goto L106
            boolean r0 = r1.g0()
            if (r0 == 0) goto L100
            goto L106
        L100:
            r1.I()
        L103:
            r17 = r5
            goto L10b
        L106:
            if (r4 == 0) goto L103
            r5 = r31
            goto L103
        L10b:
            r1.Z()
            z0.T r0 = p331q0.Q.f68999b
            java.lang.Object r3 = r1.y(r0)
            O1.f r3 = (O1.f) r3
            float r3 = r3.f14397a
            float r3 = r3 + r9
            z0.T r4 = p331q0.C5792x.f69329a
            V0.y r5 = new V0.y
            r5.<init>(r7)
            z0.P0 r4 = r4.b(r5)
            O1.f r5 = new O1.f
            r5.<init>(r3)
            z0.P0 r0 = r0.b(r5)
            z0.P0[] r0 = new p506z0.P0[]{r4, r0}
            q0.Z0 r9 = new q0.Z0
            r15 = r28
            r18 = r2
            r16 = r6
            r19 = r14
            r14 = r3
            r9.<init>(r10, r11, r12, r14, r15, r16, r17, r18, r19)
            r2 = -1766606150(0xffffffff96b3baba, float:-2.903685E-25)
            r3 = r31
            H0.h r2 = H0.i.c(r2, r3, r9, r1)
            r3 = 56
            p506z0.F.b(r0, r2, r1, r3)
            r3 = r17
            goto L154
        L150:
            r1.I()
            r3 = r5
        L154:
            z0.S0 r14 = r1.a0()
            if (r14 == 0) goto L173
            q0.a1 r0 = new q0.a1
            r1 = r20
            r2 = r21
            r4 = r23
            r5 = r24
            r9 = r28
            r10 = r29
            r11 = r30
            r12 = r32
            r13 = r33
            r0.<init>(r1, r2, r3, r4, r5, r7, r9, r10, r11, r12, r13)
            r14.f85921d = r0
        L173:
            return
    }

    public static final O0.i c(float r7, long r8, O0.i r10, V0.f0 r11) {
            r3 = 0
            r4 = 0
            r6 = 24
            r1 = r7
            r0 = r10
            r2 = r11
            O0.i r7 = S0.w.a(r0, r1, r2, r3, r4, r6)
            O0.i$a r10 = O0.i.a.f14365a
            O0.i r7 = r7.d1(r10)
            O0.i r7 = K.C1565w.b(r7, r8, r2)
            O0.i r7 = Kf.f.f(r7, r2)
            return r7
    }

    public static final long d(long r7, p331q0.P r9, float r10, p506z0.InterfaceC6988n r11) {
            z0.E1 r0 = p331q0.C5777p.f69253a
            java.lang.Object r0 = r11.y(r0)
            q0.o r0 = (p331q0.C5775o) r0
            long r0 = r0.c()
            boolean r0 = V0.C2558y.c(r7, r0)
            if (r0 == 0) goto L27
            if (r9 == 0) goto L27
            r0 = -1124614454(0xffffffffbcf7beca, float:-0.030242343)
            r11.P(r0)
            r6 = 0
            r2 = r7
            r1 = r9
            r4 = r10
            r5 = r11
            long r7 = r1.a(r2, r4, r5, r6)
            r5.J()
            return r7
        L27:
            r2 = r7
            r5 = r11
            r7 = -1124546347(0xffffffffbcf8c8d5, float:-0.030369202)
            r5.P(r7)
            r5.J()
            return r2
    }
}
