package p341qc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class r {
    public static final void a(java.lang.String r18, java.lang.String r19, boolean r20, boolean r21, X2.s r22, p005a3.m r23, p506z0.InterfaceC6988n r24, int r25) {
            r1 = r18
            r2 = r19
            r4 = r21
            r6 = r23
            r0 = 708220116(0x2a3694d4, float:1.6216482E-13)
            r3 = r24
            z0.q r11 = r3.i(r0)
            boolean r0 = r11.O(r1)
            if (r0 == 0) goto L19
            r0 = 4
            goto L1a
        L19:
            r0 = 2
        L1a:
            r0 = r25 | r0
            boolean r3 = r11.O(r2)
            if (r3 == 0) goto L25
            r3 = 32
            goto L27
        L25:
            r3 = 16
        L27:
            r0 = r0 | r3
            boolean r3 = r11.c(r4)
            if (r3 == 0) goto L31
            r3 = 2048(0x800, float:2.87E-42)
            goto L33
        L31:
            r3 = 1024(0x400, float:1.435E-42)
        L33:
            r0 = r0 | r3
            r12 = r22
            boolean r3 = r11.O(r12)
            if (r3 == 0) goto L3f
            r3 = 16384(0x4000, float:2.2959E-41)
            goto L41
        L3f:
            r3 = 8192(0x2000, float:1.148E-41)
        L41:
            r0 = r0 | r3
            boolean r3 = r11.C(r6)
            if (r3 == 0) goto L4b
            r3 = 131072(0x20000, float:1.83671E-40)
            goto L4d
        L4b:
            r3 = 65536(0x10000, float:9.1835E-41)
        L4d:
            r0 = r0 | r3
            r3 = 74899(0x12493, float:1.04956E-40)
            r0 = r0 & r3
            r3 = 74898(0x12492, float:1.04954E-40)
            if (r0 != r3) goto L64
            boolean r0 = r11.j()
            if (r0 != 0) goto L5e
            goto L64
        L5e:
            r11.I()
            r3 = r20
            goto L96
        L64:
            if (r4 == 0) goto L6d
            float r0 = p341qc.s.f74258d
            float r3 = p302oc.b.f67348r
            float r0 = r0 + r3
        L6b:
            r15 = r0
            goto L70
        L6d:
            float r0 = p341qc.s.f74258d
            goto L6b
        L70:
            float r13 = p341qc.s.f74258d
            r14 = 0
            r16 = 0
            r17 = 10
            X2.s r0 = p135g3.t.d(r12, r13, r14, r15, r16, r17)
            X2.s r7 = G4.L.b(r0, r6)
            qc.i r0 = new qc.i
            r3 = r20
            r0.<init>(r1, r2, r3)
            r5 = 1317205048(0x4e82f438, float:1.0985216E9)
            r8 = 1
            H0.h r10 = H0.i.c(r5, r8, r0, r11)
            r8 = 0
            r9 = 1
            r12 = 3072(0xc00, float:4.305E-42)
            r13 = 2
            p135g3.y.a(r7, r8, r9, r10, r11, r12, r13)
        L96:
            z0.S0 r8 = r11.a0()
            if (r8 == 0) goto La7
            qc.f r0 = new qc.f
            r5 = r22
            r7 = r25
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f85921d = r0
        La7:
            return
    }

    @android.annotation.SuppressLint({"RestrictedApi"})
    public static final void b(float r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, boolean r20, mc.O.c r21, boolean r22, boolean r23, boolean r24, p506z0.InterfaceC6988n r25, int r26) {
            r1 = r16
            r0 = 1523477679(0x5ace6caf, float:2.9051672E16)
            r2 = r25
            z0.q r12 = r2.i(r0)
            boolean r0 = r12.d(r1)
            if (r0 == 0) goto L13
            r0 = 4
            goto L14
        L13:
            r0 = 2
        L14:
            r0 = r26 | r0
            r2 = r17
            boolean r3 = r12.O(r2)
            if (r3 == 0) goto L21
            r3 = 32
            goto L23
        L21:
            r3 = 16
        L23:
            r0 = r0 | r3
            r3 = r18
            boolean r4 = r12.O(r3)
            if (r4 == 0) goto L2f
            r4 = 256(0x100, float:3.59E-43)
            goto L31
        L2f:
            r4 = 128(0x80, float:1.8E-43)
        L31:
            r0 = r0 | r4
            r4 = r19
            boolean r5 = r12.O(r4)
            if (r5 == 0) goto L3d
            r5 = 2048(0x800, float:2.87E-42)
            goto L3f
        L3d:
            r5 = 1024(0x400, float:1.435E-42)
        L3f:
            r0 = r0 | r5
            r5 = r20
            boolean r6 = r12.c(r5)
            if (r6 == 0) goto L4b
            r6 = 16384(0x4000, float:2.2959E-41)
            goto L4d
        L4b:
            r6 = 8192(0x2000, float:1.148E-41)
        L4d:
            r0 = r0 | r6
            r6 = r21
            boolean r7 = r12.O(r6)
            if (r7 == 0) goto L59
            r7 = 131072(0x20000, float:1.83671E-40)
            goto L5b
        L59:
            r7 = 65536(0x10000, float:9.1835E-41)
        L5b:
            r0 = r0 | r7
            r7 = r22
            boolean r8 = r12.c(r7)
            if (r8 == 0) goto L67
            r8 = 1048576(0x100000, float:1.469368E-39)
            goto L69
        L67:
            r8 = 524288(0x80000, float:7.34684E-40)
        L69:
            r0 = r0 | r8
            r8 = r23
            boolean r9 = r12.c(r8)
            if (r9 == 0) goto L75
            r9 = 8388608(0x800000, float:1.1754944E-38)
            goto L77
        L75:
            r9 = 4194304(0x400000, float:5.877472E-39)
        L77:
            r0 = r0 | r9
            r9 = r24
            boolean r10 = r12.c(r9)
            if (r10 == 0) goto L83
            r10 = 67108864(0x4000000, float:1.5046328E-36)
            goto L85
        L83:
            r10 = 33554432(0x2000000, float:9.403955E-38)
        L85:
            r0 = r0 | r10
            r10 = 38347923(0x2492493, float:1.4777644E-37)
            r0 = r0 & r10
            r10 = 38347922(0x2492492, float:1.4777643E-37)
            if (r0 != r10) goto L9c
            boolean r0 = r12.j()
            if (r0 != 0) goto L96
            goto L9c
        L96:
            r12.I()
            r8 = r12
            goto L10e
        L9c:
            z0.E1 r0 = X2.j.f25516a
            java.lang.Object r10 = r12.y(r0)
            O1.h r10 = (O1.h) r10
            long r10 = r10.f14399a
            float r10 = O1.h.c(r10)
            float r11 = p341qc.s.f74267n
            int r10 = O1.f.a(r10, r11)
            r11 = 0
            r13 = 1
            if (r10 < 0) goto Lb6
            r6 = r13
            goto Lb7
        Lb6:
            r6 = r11
        Lb7:
            r10 = 1487692666(0x58ac637a, float:1.516346E15)
            r12.P(r10)
            if (r6 != 0) goto Ld5
            java.lang.Object r0 = r12.y(r0)
            O1.h r0 = (O1.h) r0
            long r14 = r0.f14399a
            float r0 = O1.h.c(r14)
            float r10 = p302oc.b.f67340i
            int r0 = O1.f.a(r0, r10)
            if (r0 < 0) goto Ld5
            r7 = r13
            goto Ld6
        Ld5:
            r7 = r11
        Ld6:
            r12.Y(r11)
            float r0 = p302oc.b.f67335d
            int r0 = O1.f.a(r1, r0)
            if (r0 >= 0) goto Le5
            float r0 = p341qc.s.f74264j
        Le3:
            r14 = r0
            goto Le8
        Le5:
            float r0 = p302oc.b.f67348r
            goto Le3
        Le8:
            qc.m r0 = new qc.m
            r10 = r4
            r4 = r3
            r3 = r10
            r10 = r8
            r11 = r9
            r9 = r22
            r8 = r5
            r5 = r21
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r1 = -9235958(0xffffffffff73120a, float:-3.2309607E38)
            H0.h r0 = H0.i.c(r1, r13, r0, r12)
            r3 = 0
            r6 = 0
            r1 = 1
            r2 = 0
            r9 = 1573254(0x180186, float:2.204598E-39)
            r10 = 34
            r4 = r7
            r8 = r12
            r5 = r14
            r7 = r0
            p322pc.C5708l.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
        L10e:
            z0.S0 r11 = r8.a0()
            if (r11 == 0) goto L12f
            qc.e r0 = new qc.e
            r1 = r16
            r2 = r17
            r3 = r18
            r4 = r19
            r5 = r20
            r6 = r21
            r7 = r22
            r8 = r23
            r9 = r24
            r10 = r26
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r11.f85921d = r0
        L12f:
            return
    }

    public static final void c(boolean r18, mc.O.c r19, boolean r20, boolean r21, boolean r22, X2.s r23, p506z0.InterfaceC6988n r24, int r25) {
            r6 = r23
            r0 = -1171531788(0xffffffffba2bd7f4, float:-6.555312E-4)
            r1 = r24
            z0.q r11 = r1.i(r0)
            r1 = r18
            boolean r0 = r11.c(r1)
            r2 = 2
            if (r0 == 0) goto L16
            r0 = 4
            goto L17
        L16:
            r0 = r2
        L17:
            r0 = r25 | r0
            r3 = r19
            boolean r4 = r11.O(r3)
            if (r4 == 0) goto L24
            r4 = 32
            goto L26
        L24:
            r4 = 16
        L26:
            r0 = r0 | r4
            r5 = r20
            boolean r4 = r11.c(r5)
            if (r4 == 0) goto L32
            r4 = 256(0x100, float:3.59E-43)
            goto L34
        L32:
            r4 = 128(0x80, float:1.8E-43)
        L34:
            r0 = r0 | r4
            r4 = r21
            boolean r7 = r11.c(r4)
            if (r7 == 0) goto L40
            r7 = 2048(0x800, float:2.87E-42)
            goto L42
        L40:
            r7 = 1024(0x400, float:1.435E-42)
        L42:
            r0 = r0 | r7
            r7 = r22
            boolean r8 = r11.c(r7)
            if (r8 == 0) goto L4e
            r8 = 16384(0x4000, float:2.2959E-41)
            goto L50
        L4e:
            r8 = 8192(0x2000, float:1.148E-41)
        L50:
            r0 = r0 | r8
            boolean r8 = r11.O(r6)
            if (r8 == 0) goto L5a
            r8 = 131072(0x20000, float:1.83671E-40)
            goto L5c
        L5a:
            r8 = 65536(0x10000, float:9.1835E-41)
        L5c:
            r0 = r0 | r8
            r8 = 74899(0x12493, float:1.04956E-40)
            r0 = r0 & r8
            r8 = 74898(0x12492, float:1.04954E-40)
            if (r0 != r8) goto L71
            boolean r0 = r11.j()
            if (r0 != 0) goto L6d
            goto L71
        L6d:
            r11.I()
            goto Ld4
        L71:
            z0.E1 r0 = X2.j.f25516a
            java.lang.Object r0 = r11.y(r0)
            O1.h r0 = (O1.h) r0
            long r8 = r0.f14399a
            float r0 = O1.h.c(r8)
            float r8 = p341qc.s.f74267n
            int r0 = O1.f.a(r0, r8)
            r8 = 1
            if (r0 < 0) goto L8a
            r0 = r8
            goto L8b
        L8a:
            r0 = 0
        L8b:
            X2.f r9 = p322pc.C5708l.b(r8, r11)
            if (r0 == 0) goto L9f
            X2.a r10 = new X2.a
            r12 = 2131232891(0x7f08087b, float:1.8081904E38)
            r10.<init>(r12)
            X2.s r2 = X2.C2701c.a(r6, r10, r9, r2)
        L9d:
            r12 = r2
            goto Lac
        L9f:
            X2.a r10 = new X2.a
            r12 = 2131232890(0x7f08087a, float:1.8081902E38)
            r10.<init>(r12)
            X2.s r2 = X2.C2701c.a(r6, r10, r9, r2)
            goto L9d
        Lac:
            if (r0 == 0) goto Laf
            goto Lbb
        Laf:
            float r14 = p341qc.s.f74265k
            r15 = 0
            r16 = 0
            r13 = 0
            r17 = 13
            X2.s r12 = p135g3.t.d(r12, r13, r14, r15, r16, r17)
        Lbb:
            qc.q r0 = new qc.q
            r2 = r4
            r4 = r1
            r1 = r3
            r3 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            r1 = -320603120(0xffffffffece3fc10, float:-2.204932E27)
            H0.h r10 = H0.i.c(r1, r8, r0, r11)
            r8 = 0
            r9 = 1
            r7 = r12
            r12 = 3072(0xc00, float:4.305E-42)
            r13 = 2
            p135g3.y.a(r7, r8, r9, r10, r11, r12, r13)
        Ld4:
            z0.S0 r8 = r11.a0()
            if (r8 == 0) goto Led
            qc.g r0 = new qc.g
            r1 = r18
            r2 = r19
            r3 = r20
            r4 = r21
            r5 = r22
            r7 = r25
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f85921d = r0
        Led:
            return
    }
}
