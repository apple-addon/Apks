package p322pc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class W {
    public static final void a(java.util.List r22, float r23, X2.s.a r24, int r25, java.lang.Integer r26, float r27, H0.h r28, p506z0.InterfaceC6988n r29, int r30) {
            r1 = r22
            r2 = r23
            r5 = r26
            r8 = r30
            r0 = 1701160695(0x6565a6f7, float:6.7781368E22)
            r3 = r29
            z0.q r0 = r3.i(r0)
            r3 = r8 & 6
            r4 = 2
            if (r3 != 0) goto L21
            boolean r3 = r0.C(r1)
            if (r3 == 0) goto L1e
            r3 = 4
            goto L1f
        L1e:
            r3 = r4
        L1f:
            r3 = r3 | r8
            goto L22
        L21:
            r3 = r8
        L22:
            r6 = r8 & 48
            if (r6 != 0) goto L32
            boolean r6 = r0.d(r2)
            if (r6 == 0) goto L2f
            r6 = 32
            goto L31
        L2f:
            r6 = 16
        L31:
            r3 = r3 | r6
        L32:
            r6 = r3 | 384(0x180, float:5.38E-43)
            r7 = r8 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L3a
            r6 = r3 | 1408(0x580, float:1.973E-42)
        L3a:
            r3 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r3 != 0) goto L4a
            boolean r3 = r0.O(r5)
            if (r3 == 0) goto L47
            r3 = 16384(0x4000, float:2.2959E-41)
            goto L49
        L47:
            r3 = 8192(0x2000, float:1.148E-41)
        L49:
            r6 = r6 | r3
        L4a:
            r3 = 196608(0x30000, float:2.75506E-40)
            r3 = r3 | r6
            r6 = 1572864(0x180000, float:2.204052E-39)
            r6 = r6 & r8
            r7 = 1048576(0x100000, float:1.469368E-39)
            r12 = r28
            if (r6 != 0) goto L61
            boolean r6 = r0.C(r12)
            if (r6 == 0) goto L5e
            r6 = r7
            goto L60
        L5e:
            r6 = 524288(0x80000, float:7.34684E-40)
        L60:
            r3 = r3 | r6
        L61:
            r6 = 599187(0x92493, float:8.3964E-40)
            r6 = r6 & r3
            r9 = 599186(0x92492, float:8.39638E-40)
            if (r6 != r9) goto L7c
            boolean r6 = r0.j()
            if (r6 != 0) goto L71
            goto L7c
        L71:
            r0.I()
            r3 = r24
            r4 = r25
            r6 = r27
            goto L145
        L7c:
            r0.z0()
            r6 = r8 & 1
            r14 = 0
            r9 = 1
            if (r6 == 0) goto L9a
            boolean r6 = r0.g0()
            if (r6 == 0) goto L8c
            goto L9a
        L8c:
            r0.I()
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
            r10 = r27
            r6 = r3
            r11 = r4
            r3 = r24
            r4 = r25
            goto La4
        L9a:
            X2.s$a r6 = X2.s.a.f25535a
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
            float r10 = (float) r14
            r11 = r6
            r6 = r3
            r3 = r11
            r11 = r4
            r4 = r9
        La4:
            r0.Z()
            float r13 = p302oc.b.f67341j
            float r15 = p302oc.b.f67343m
            float r17 = r13 - r15
            if (r1 != 0) goto Lbf
            z0.S0 r9 = r0.a0()
            if (r9 == 0) goto L15c
            pc.P r0 = new pc.P
            r6 = r10
            r7 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f85921d = r0
            return
        Lbf:
            float r1 = (float) r11
            float r15 = r15 * r1
            float r13 = r15 + r23
            z0.E1 r2 = X2.j.f25516a
            java.lang.Object r2 = r0.y(r2)
            O1.h r2 = (O1.h) r2
            long r11 = r2.f14399a
            float r2 = O1.h.c(r11)
            float r1 = r1 * r17
            float r2 = r2 - r1
            if (r26 == 0) goto Ldc
            int r1 = r26.intValue()
        Lda:
            r11 = r1
            goto Le7
        Ldc:
            float r2 = r2 / r13
            int r1 = (int) r2
            r2 = 3
            int r1 = p425ui.j.h(r1, r9, r2)
            if (r1 >= r9) goto Lda
            r1 = r9
            goto Lda
        Le7:
            r1 = r22
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r1 = p042bi.v.S(r1, r11)
            X2.s r16 = p135g3.B.h(r3)
            r18 = 0
            r20 = 0
            r21 = 10
            r19 = r17
            X2.s r2 = p135g3.t.d(r16, r17, r18, r19, r20, r21)
            r5 = -276182897(0xffffffffef89c88f, float:-8.528381E28)
            r0.P(r5)
            boolean r5 = r0.C(r1)
            r8 = 3670016(0x380000, float:5.142788E-39)
            r8 = r8 & r6
            if (r8 != r7) goto L110
            r7 = r9
            goto L111
        L110:
            r7 = r14
        L111:
            r5 = r5 | r7
            boolean r7 = r0.e(r11)
            r5 = r5 | r7
            boolean r7 = r0.d(r13)
            r5 = r5 | r7
            r7 = 458752(0x70000, float:6.42848E-40)
            r6 = r6 & r7
            r7 = 131072(0x20000, float:1.83671E-40)
            if (r6 != r7) goto L124
            goto L125
        L124:
            r9 = r14
        L125:
            r5 = r5 | r9
            java.lang.Object r6 = r0.A()
            if (r5 != 0) goto L130
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            if (r6 != r5) goto L13c
        L130:
            pc.Q r8 = new pc.Q
            r12 = r28
            r9 = r1
            r8.<init>(r9, r10, r11, r12, r13)
            r0.t(r8)
            r6 = r8
        L13c:
            oi.l r6 = (p308oi.l) r6
            r0.Y(r14)
            p027b3.t.a(r2, r4, r6, r0, r14)
            r6 = r10
        L145:
            z0.S0 r9 = r0.a0()
            if (r9 == 0) goto L15c
            pc.S r0 = new pc.S
            r1 = r22
            r2 = r23
            r5 = r26
            r7 = r28
            r8 = r30
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f85921d = r0
        L15c:
            return
    }
}
