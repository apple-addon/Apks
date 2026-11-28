package Vb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class m0 {
    public static final void a(O0.i r19, java.lang.String r20, java.util.Date r21, java.util.Date r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, V0.C2558y r26, p199j7.a r27, p506z0.InterfaceC6988n r28, int r29) {
            r0 = 1910468566(0x71df6fd6, float:2.2128115E30)
            r1 = r28
            z0.q r7 = r1.i(r0)
            r9 = r19
            boolean r0 = r7.O(r9)
            if (r0 == 0) goto L13
            r0 = 4
            goto L14
        L13:
            r0 = 2
        L14:
            r0 = r29 | r0
            r10 = r20
            boolean r1 = r7.O(r10)
            if (r1 == 0) goto L21
            r1 = 32
            goto L23
        L21:
            r1 = 16
        L23:
            r0 = r0 | r1
            r11 = r21
            boolean r1 = r7.C(r11)
            if (r1 == 0) goto L2f
            r1 = 256(0x100, float:3.59E-43)
            goto L31
        L2f:
            r1 = 128(0x80, float:1.8E-43)
        L31:
            r0 = r0 | r1
            r12 = r22
            boolean r1 = r7.C(r12)
            if (r1 == 0) goto L3d
            r1 = 2048(0x800, float:2.87E-42)
            goto L3f
        L3d:
            r1 = 1024(0x400, float:1.435E-42)
        L3f:
            r0 = r0 | r1
            r13 = r23
            boolean r1 = r7.O(r13)
            if (r1 == 0) goto L4b
            r1 = 16384(0x4000, float:2.2959E-41)
            goto L4d
        L4b:
            r1 = 8192(0x2000, float:1.148E-41)
        L4d:
            r0 = r0 | r1
            r14 = r24
            boolean r1 = r7.O(r14)
            if (r1 == 0) goto L59
            r1 = 131072(0x20000, float:1.83671E-40)
            goto L5b
        L59:
            r1 = 65536(0x10000, float:9.1835E-41)
        L5b:
            r0 = r0 | r1
            r15 = r25
            boolean r1 = r7.O(r15)
            if (r1 == 0) goto L67
            r1 = 1048576(0x100000, float:1.469368E-39)
            goto L69
        L67:
            r1 = 524288(0x80000, float:7.34684E-40)
        L69:
            r0 = r0 | r1
            r1 = r26
            boolean r2 = r7.O(r1)
            if (r2 == 0) goto L75
            r2 = 8388608(0x800000, float:1.1754944E-38)
            goto L77
        L75:
            r2 = 4194304(0x400000, float:5.877472E-39)
        L77:
            r0 = r0 | r2
            r2 = 100663296(0x6000000, float:2.4074124E-35)
            r0 = r0 | r2
            r2 = 38347923(0x2492493, float:1.4777644E-37)
            r2 = r2 & r0
            r3 = 38347922(0x2492492, float:1.4777643E-37)
            if (r2 != r3) goto L91
            boolean r2 = r7.j()
            if (r2 != 0) goto L8b
            goto L91
        L8b:
            r7.I()
            r17 = r27
            goto Ldc
        L91:
            j7.a r11 = p199j7.a.SPECIFIC_RECTANGLE
            z0.E1 r2 = Rb.n.f17011f
            java.lang.Object r2 = r7.y(r2)
            bc.f r2 = (p036bc.f) r2
            a0.g r2 = r2.f35684i
            r3 = 2131165631(0x7f0701bf, float:1.7945485E38)
            float r3 = E1.M.f(r7, r3)
            z0.E1 r4 = Rb.n.f17009d
            java.lang.Object r4 = r7.y(r4)
            bc.a r4 = (p036bc.a) r4
            long r4 = r4.f35629P
            K.M r5 = Bd.c.b(r4, r3)
            Vb.l0 r10 = new Vb.l0
            r16 = r12
            r17 = r13
            r18 = r14
            r12 = r15
            r14 = r20
            r15 = r21
            r13 = r1
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18)
            r1 = -1331035228(0xffffffffb0aa03a4, float:-1.2370163E-9)
            r3 = 1
            H0.h r6 = H0.i.c(r1, r3, r10, r7)
            r0 = r0 & 14
            r1 = 196608(0x30000, float:2.75506E-40)
            r8 = r0 | r1
            r3 = 0
            r4 = 0
            r9 = 12
            r1 = r19
            p446w0.T.a(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r17 = r11
        Ldc:
            z0.S0 r0 = r7.a0()
            if (r0 == 0) goto Lfb
            Vb.k0 r8 = new Vb.k0
            r9 = r19
            r10 = r20
            r11 = r21
            r12 = r22
            r13 = r23
            r14 = r24
            r15 = r25
            r16 = r26
            r18 = r29
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r0.f85921d = r8
        Lfb:
            return
    }
}
