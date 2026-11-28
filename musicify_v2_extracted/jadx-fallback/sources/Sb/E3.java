package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class E3 {
    public static final void a(O0.i r19, W8.c r20, java.util.List r21, java.lang.String r22, p308oi.l r23, p308oi.q r24, p308oi.p r25, S.T0 r26, p506z0.InterfaceC6988n r27, int r28, int r29) {
            r2 = r20
            r7 = r21
            r5 = r23
            r6 = r24
            r9 = r25
            r0 = r26
            java.lang.String r1 = "entities"
            kotlin.jvm.internal.l.g(r7, r1)
            java.lang.String r1 = "onLockupClicked"
            kotlin.jvm.internal.l.g(r6, r1)
            java.lang.String r1 = "onLockupLongClicked"
            kotlin.jvm.internal.l.g(r9, r1)
            r1 = 502265478(0x1deff686, float:6.3517673E-21)
            r3 = r27
            z0.q r13 = r3.i(r1)
            r1 = r19
            boolean r3 = r13.O(r1)
            if (r3 == 0) goto L2e
            r3 = 4
            goto L2f
        L2e:
            r3 = 2
        L2f:
            r3 = r28 | r3
            boolean r8 = r13.O(r2)
            if (r8 == 0) goto L3a
            r8 = 32
            goto L3c
        L3a:
            r8 = 16
        L3c:
            r3 = r3 | r8
            boolean r8 = r13.C(r7)
            if (r8 == 0) goto L46
            r8 = 256(0x100, float:3.59E-43)
            goto L48
        L46:
            r8 = 128(0x80, float:1.8E-43)
        L48:
            r3 = r3 | r8
            r8 = r29 & 8
            if (r8 == 0) goto L52
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            r11 = r22
            goto L60
        L52:
            r11 = r22
            boolean r12 = r13.O(r11)
            if (r12 == 0) goto L5d
            r12 = 2048(0x800, float:2.87E-42)
            goto L5f
        L5d:
            r12 = 1024(0x400, float:1.435E-42)
        L5f:
            r3 = r3 | r12
        L60:
            boolean r12 = r13.C(r5)
            if (r12 == 0) goto L69
            r12 = 16384(0x4000, float:2.2959E-41)
            goto L6b
        L69:
            r12 = 8192(0x2000, float:1.148E-41)
        L6b:
            r3 = r3 | r12
            boolean r12 = r13.C(r6)
            if (r12 == 0) goto L75
            r12 = 131072(0x20000, float:1.83671E-40)
            goto L77
        L75:
            r12 = 65536(0x10000, float:9.1835E-41)
        L77:
            r3 = r3 | r12
            boolean r12 = r13.C(r9)
            if (r12 == 0) goto L81
            r12 = 1048576(0x100000, float:1.469368E-39)
            goto L83
        L81:
            r12 = 524288(0x80000, float:7.34684E-40)
        L83:
            r3 = r3 | r12
            boolean r12 = r13.O(r0)
            if (r12 == 0) goto L8d
            r12 = 8388608(0x800000, float:1.1754944E-38)
            goto L8f
        L8d:
            r12 = 4194304(0x400000, float:5.877472E-39)
        L8f:
            r12 = r12 | r3
            r3 = 4793491(0x492493, float:6.717112E-39)
            r3 = r3 & r12
            r15 = 4793490(0x492492, float:6.71711E-39)
            if (r3 != r15) goto La6
            boolean r3 = r13.j()
            if (r3 != 0) goto La0
            goto La6
        La0:
            r13.I()
            r4 = r11
            goto L1c3
        La6:
            if (r8 == 0) goto Laa
            r3 = 0
            r11 = r3
        Laa:
            V.Z r15 = V.c0.a(r13)
            z0.E1 r3 = Rb.n.f17008c
            java.lang.Object r8 = r13.y(r3)
            bc.l r8 = (p036bc.l) r8
            oi.q<W8.c, z0.n, java.lang.Integer, W8.b> r8 = r8.f35816a
            int r17 = r12 >> 3
            r17 = r17 & 14
            java.lang.Integer r10 = java.lang.Integer.valueOf(r17)
            java.lang.Object r8 = r8.invoke(r2, r13, r10)
            W8.b r8 = (W8.b) r8
            float r8 = r8.f24803c
            int r8 = (int) r8
            r10 = -1258698406(0xffffffffb4f9c95a, float:-4.6526367E-7)
            r13.P(r10)
            if (r5 == 0) goto Lff
            r14 = -365482057(0xffffffffea372fb7, float:-5.536469E25)
            r13.P(r14)
            java.lang.Object r14 = r13.y(r3)
            bc.l r14 = (p036bc.l) r14
            float r14 = r14.f35817b
            java.lang.Object r18 = r13.y(r3)
            r10 = r18
            bc.l r10 = (p036bc.l) r10
            float r10 = r10.f35817b
            java.lang.Object r18 = r13.y(r3)
            r4 = r18
            bc.l r4 = (p036bc.l) r4
            float r4 = r4.f35823h
            r1 = 0
            r2 = 2
            S.T0 r1 = S.O0.b(r14, r1, r10, r4, r2)
            r2 = 0
            r13.Y(r2)
            r2 = 0
            goto L11f
        Lff:
            r1 = -365143196(0xffffffffea3c5b64, float:-5.692741E25)
            r13.P(r1)
            java.lang.Object r1 = r13.y(r3)
            bc.l r1 = (p036bc.l) r1
            float r1 = r1.f35817b
            java.lang.Object r2 = r13.y(r3)
            bc.l r2 = (p036bc.l) r2
            float r2 = r2.f35823h
            S.T0 r4 = new S.T0
            r4.<init>(r1, r2, r1, r2)
            r2 = 0
            r13.Y(r2)
            r1 = r4
        L11f:
            r4 = -1258697300(0xffffffffb4f9cdac, float:-4.652951E-7)
            r13.P(r4)
            if (r0 == 0) goto L12b
            S.T0 r1 = O2.j.j(r1, r0, r13)
        L12b:
            r13.Y(r2)
            r13.Y(r2)
            V.b$a r2 = new V.b$a
            r2.<init>(r8)
            S.e$k r4 = S.C2057e.f18731a
            java.lang.Object r4 = r13.y(r3)
            bc.l r4 = (p036bc.l) r4
            float r4 = r4.f35820e
            S.e$j r10 = S.C2057e.g(r4)
            java.lang.Object r3 = r13.y(r3)
            bc.l r3 = (p036bc.l) r3
            float r3 = r3.f35823h
            S.e$j r14 = S.C2057e.g(r3)
            r3 = -1258679631(0xffffffffb4fa12b1, float:-4.6579729E-7)
            r13.P(r3)
            r3 = 57344(0xe000, float:8.0356E-41)
            r3 = r3 & r12
            r8 = 16384(0x4000, float:2.2959E-41)
            if (r3 != r8) goto L160
            r3 = 1
            goto L161
        L160:
            r3 = 0
        L161:
            boolean r8 = r13.C(r7)
            r3 = r3 | r8
            r8 = r12 & 7168(0x1c00, float:1.0045E-41)
            r4 = 2048(0x800, float:2.87E-42)
            if (r8 != r4) goto L16e
            r4 = 1
            goto L16f
        L16e:
            r4 = 0
        L16f:
            r3 = r3 | r4
            r4 = 458752(0x70000, float:6.42848E-40)
            r4 = r4 & r12
            r8 = 131072(0x20000, float:1.83671E-40)
            if (r4 != r8) goto L179
            r4 = 1
            goto L17a
        L179:
            r4 = 0
        L17a:
            r3 = r3 | r4
            r4 = 3670016(0x380000, float:5.142788E-39)
            r4 = r4 & r12
            r8 = 1048576(0x100000, float:1.469368E-39)
            if (r4 != r8) goto L185
            r17 = 1
            goto L187
        L185:
            r17 = 0
        L187:
            r3 = r3 | r17
            java.lang.Object r4 = r13.A()
            if (r3 != 0) goto L197
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r4 != r3) goto L194
            goto L197
        L194:
            r16 = r11
            goto L1a6
        L197:
            O.s0 r3 = new O.s0
            r4 = 1
            r8 = r6
            r6 = r5
            r5 = r11
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r16 = r5
            r13.t(r3)
            r4 = r3
        L1a6:
            oi.l r4 = (p308oi.l) r4
            r3 = 0
            r13.Y(r3)
            int r3 = r12 << 3
            r3 = r3 & 112(0x70, float:1.57E-43)
            r8 = r10
            r10 = 0
            r11 = 0
            r9 = 0
            r5 = r15
            r15 = 912(0x390, float:1.278E-42)
            r6 = r1
            r12 = r4
            r7 = r14
            r4 = r19
            r14 = r3
            r3 = r2
            V.C2517h.a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r4 = r16
        L1c3:
            z0.S0 r11 = r13.a0()
            if (r11 == 0) goto L1e2
            Sb.C3 r0 = new Sb.C3
            r1 = r19
            r2 = r20
            r3 = r21
            r5 = r23
            r6 = r24
            r7 = r25
            r8 = r26
            r9 = r28
            r10 = r29
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r11.f85921d = r0
        L1e2:
            return
    }
}
