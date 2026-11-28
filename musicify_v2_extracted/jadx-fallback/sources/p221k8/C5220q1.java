package p221k8;

/* JADX INFO: renamed from: k8.q1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5220q1 {
    public static final void a(p200j8.C r42, p025b1.d r43, p308oi.a<kotlin.Unit> r44, boolean r45, boolean r46, boolean r47, p506z0.InterfaceC6988n r48, int r49, int r50) {
            r1 = r42
            r3 = r44
            r7 = r49
            r2 = 16
            r4 = 32
            r5 = 2
            java.lang.String r6 = "onClick"
            kotlin.jvm.internal.l.g(r3, r6)
            r6 = 1236251696(0x49afb430, float:1439366.0)
            r8 = r48
            z0.q r12 = r8.i(r6)
            r6 = r7 & 6
            if (r6 != 0) goto L28
            boolean r6 = r12.O(r1)
            if (r6 == 0) goto L25
            r6 = 4
            goto L26
        L25:
            r6 = r5
        L26:
            r6 = r6 | r7
            goto L29
        L28:
            r6 = r7
        L29:
            r8 = r50 & 2
            r9 = 48
            if (r8 == 0) goto L33
            r6 = r6 | r9
            r10 = r43
            goto L3f
        L33:
            r10 = r43
            boolean r11 = r12.O(r10)
            if (r11 == 0) goto L3d
            r11 = r4
            goto L3e
        L3d:
            r11 = r2
        L3e:
            r6 = r6 | r11
        L3f:
            r11 = r7 & 384(0x180, float:5.38E-43)
            if (r11 != 0) goto L4f
            boolean r11 = r12.C(r3)
            if (r11 == 0) goto L4c
            r11 = 256(0x100, float:3.59E-43)
            goto L4e
        L4c:
            r11 = 128(0x80, float:1.8E-43)
        L4e:
            r6 = r6 | r11
        L4f:
            r11 = r50 & 8
            if (r11 == 0) goto L58
            r6 = r6 | 3072(0xc00, float:4.305E-42)
            r14 = r45
            goto L66
        L58:
            r14 = r45
            boolean r15 = r12.c(r14)
            if (r15 == 0) goto L63
            r15 = 2048(0x800, float:2.87E-42)
            goto L65
        L63:
            r15 = 1024(0x400, float:1.435E-42)
        L65:
            r6 = r6 | r15
        L66:
            r2 = r50 & 16
            if (r2 == 0) goto L6f
            r6 = r6 | 24576(0x6000, float:3.4438E-41)
        L6c:
            r15 = r46
            goto L82
        L6f:
            r15 = r7 & 24576(0x6000, float:3.4438E-41)
            if (r15 != 0) goto L6c
            r15 = r46
            boolean r16 = r12.c(r15)
            if (r16 == 0) goto L7e
            r16 = 16384(0x4000, float:2.2959E-41)
            goto L80
        L7e:
            r16 = 8192(0x2000, float:1.148E-41)
        L80:
            r6 = r6 | r16
        L82:
            r4 = r50 & 32
            r16 = 196608(0x30000, float:2.75506E-40)
            if (r4 == 0) goto L8d
            r6 = r6 | r16
            r9 = r47
            goto La0
        L8d:
            r16 = r7 & r16
            r9 = r47
            if (r16 != 0) goto La0
            boolean r16 = r12.c(r9)
            if (r16 == 0) goto L9c
            r16 = 131072(0x20000, float:1.83671E-40)
            goto L9e
        L9c:
            r16 = 65536(0x10000, float:9.1835E-41)
        L9e:
            r6 = r6 | r16
        La0:
            r16 = 74899(0x12493, float:1.04956E-40)
            r0 = r6 & r16
            r13 = 74898(0x12492, float:1.04954E-40)
            if (r0 != r13) goto Lba
            boolean r0 = r12.j()
            if (r0 != 0) goto Lb1
            goto Lba
        Lb1:
            r12.I()
            r6 = r9
            r2 = r10
            r4 = r14
            r5 = r15
            goto L3d9
        Lba:
            if (r8 == 0) goto Lbe
            r8 = 0
            goto Lbf
        Lbe:
            r8 = r10
        Lbf:
            r10 = 0
            if (r11 == 0) goto Lc5
            r33 = r10
            goto Lc7
        Lc5:
            r33 = r14
        Lc7:
            if (r2 == 0) goto Lcb
            r2 = r10
            goto Lcc
        Lcb:
            r2 = r15
        Lcc:
            if (r4 == 0) goto Ld0
            r4 = r10
            goto Ld1
        Ld0:
            r4 = r9
        Ld1:
            z0.E1 r9 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r9 = r12.y(r9)
            android.content.Context r9 = (android.content.Context) r9
            O0.i$a r11 = O0.i.a.f14365a
            r13 = 0
            if (r2 == 0) goto Le5
            float r14 = p221k8.C5222r1.f62505b
            O0.i r5 = S.C2062f1.h(r11, r14, r13, r5)
            goto Leb
        Le5:
            float r14 = p221k8.C5222r1.f62504a
            O0.i r5 = S.C2062f1.h(r11, r14, r13, r5)
        Leb:
            r13 = 1065353216(0x3f800000, float:1.0)
            O0.i r17 = S.C2062f1.e(r5, r13)
            r5 = 1363709987(0x51489023, float:5.383823E10)
            r12.P(r5)
            r5 = r6 & 896(0x380, float:1.256E-42)
            r13 = 256(0x100, float:3.59E-43)
            if (r5 != r13) goto Lff
            r5 = 1
            goto L100
        Lff:
            r5 = r10
        L100:
            java.lang.Object r13 = r12.A()
            if (r5 != 0) goto L10a
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            if (r13 != r5) goto L113
        L10a:
            com.apple.mediaservices.amsuikit.ui.components.c r13 = new com.apple.mediaservices.amsuikit.ui.components.c
            r5 = 1
            r13.<init>(r5, r3)
            r12.t(r13)
        L113:
            r21 = r13
            oi.a r21 = (p308oi.a) r21
            r12.Y(r10)
            r19 = 0
            r20 = 0
            r18 = 0
            r22 = 15
            O0.i r5 = K.U.c(r17, r18, r19, r20, r21, r22)
            java.lang.String r13 = "concert_hub_location_row"
            O0.i r5 = com.apple.android.music.utils.ExtensionsKt.b(r5, r13, r12)
            O0.e$b r13 = O0.c.a.f14349k
            S.e$k r14 = S.C2057e.f18731a
            r15 = 48
            S.a1 r13 = S.Y0.a(r14, r13, r12, r15)
            long r14 = r12.f86140T
            int r14 = java.lang.Long.hashCode(r14)
            z0.J0 r15 = r12.T()
            O0.i r5 = O0.h.c(r5, r12)
            o1.g$a r16 = p291o1.InterfaceC5563g.f66765I
            r16.getClass()
            o1.E$a r0 = p291o1.InterfaceC5563g.a.f66767b
            r12.G()
            boolean r10 = r12.f86139S
            if (r10 == 0) goto L156
            r12.H(r0)
            goto L159
        L156:
            r12.r()
        L159:
            o1.g$a$c r10 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r13, r10, r12)
            o1.g$a$e r13 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r15, r13, r12)
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            o1.g$a$b r15 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r12, r14, r15)
            o1.g$a$a r14 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r12, r14)
            r45 = r9
            o1.g$a$d r9 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r5, r9, r12)
            r5 = 1140419113(0x43f96a29, float:498.82938)
            r12.P(r5)
            if (r8 != 0) goto L194
            r46 = r2
            r47 = r4
            r37 = r8
            r36 = r9
            r4 = r10
            r3 = r11
            r6 = r13
            r35 = r14
            r34 = r15
            r5 = 0
            r2 = r45
            goto L278
        L194:
            float r18 = p221k8.C5222r1.f62508e
            r20 = 0
            r21 = 0
            r19 = 0
            r22 = 14
            r17 = r11
            O0.i r5 = S.O0.j(r17, r18, r19, r20, r21, r22)
            r46 = r2
            float r2 = p221k8.C5222r1.f62506c
            O0.i r2 = S.C2062f1.n(r5, r2)
            if (r4 == 0) goto L1c5
            r5 = -2012362404(0xffffffff880dc95c, float:-4.266734E-34)
            r12.P(r5)
            z0.E1 r5 = Rb.n.f17009d
            java.lang.Object r5 = r12.y(r5)
            bc.a r5 = (p036bc.a) r5
            r47 = r4
            long r3 = r5.f35623J
        L1c0:
            r5 = 0
            r12.Y(r5)
            goto L1d8
        L1c5:
            r47 = r4
            r3 = -2012361044(0xffffffff880dceac, float:-4.2673586E-34)
            r12.P(r3)
            z0.E1 r3 = Rb.n.f17009d
            java.lang.Object r3 = r12.y(r3)
            bc.a r3 = (p036bc.a) r3
            long r3 = r3.f35660r
            goto L1c0
        L1d8:
            a0.g r5 = p003a0.h.f28635a
            O0.i r2 = K.C1565w.b(r2, r3, r5)
            O0.e r3 = O0.c.a.f14343e
            r5 = 0
            m1.a0 r3 = S.C2076l.d(r3, r5)
            long r4 = r12.f86140T
            int r4 = java.lang.Long.hashCode(r4)
            z0.J0 r5 = r12.T()
            O0.i r2 = O0.h.c(r2, r12)
            r12.G()
            r16 = r6
            boolean r6 = r12.f86139S
            if (r6 == 0) goto L200
            r12.H(r0)
            goto L203
        L200:
            r12.r()
        L203:
            p506z0.H1.c(r3, r10, r12)
            p506z0.H1.c(r5, r13, r12)
            J3.C1366x.f(r4, r12, r15, r12, r14)
            p506z0.H1.c(r2, r9, r12)
            if (r47 == 0) goto L227
            r2 = 1352363838(0x509b6f3e, float:2.086207E10)
            r12.P(r2)
            z0.E1 r2 = Rb.n.f17009d
            java.lang.Object r2 = r12.y(r2)
            bc.a r2 = (p036bc.a) r2
            long r2 = r2.l
            r5 = 0
            r12.Y(r5)
            r5 = 0
            goto L23b
        L227:
            r2 = 1352365272(0x509b74d8, float:2.0865008E10)
            r12.P(r2)
            z0.E1 r2 = Rb.n.f17009d
            java.lang.Object r2 = r12.y(r2)
            bc.a r2 = (p036bc.a) r2
            long r2 = r2.f35667z
            r5 = 0
            r12.Y(r5)
        L23b:
            r4 = 24
            float r4 = (float) r4
            O0.i r4 = S.C2062f1.n(r11, r4)
            int r6 = r16 >> 3
            r6 = r6 & 14
            r6 = r6 | 432(0x1b0, float:6.05E-43)
            r16 = r15
            r15 = 0
            r17 = r9
            r9 = 0
            r34 = r10
            r10 = r4
            r4 = r34
            r35 = r14
            r34 = r16
            r36 = r17
            r14 = r6
            r6 = r13
            r13 = r12
            r40 = r2
            r2 = r45
            r3 = r11
            r11 = r40
            p446w0.R1.c(r8, r9, r10, r11, r13, r14, r15)
            r37 = r8
            r12 = r13
            r8 = 1
            r12.Y(r8)
            float r8 = p221k8.C5222r1.f62507d
            O0.i r8 = S.C2062f1.s(r3, r8)
            E1.M.c(r8, r12)
            kotlin.Unit r8 = kotlin.Unit.f62964a
        L278:
            r12.Y(r5)
            float r20 = p221k8.C5222r1.f62508e
            r19 = 0
            r21 = 0
            r18 = 0
            r22 = 11
            r17 = r3
            O0.i r3 = S.O0.j(r17, r18, r19, r20, r21, r22)
            r38 = r17
            r39 = r20
            S.e$l r8 = S.C2057e.f18733c
            O0.e$a r9 = O0.c.a.f14350m
            S.z r8 = S.C2099x.a(r8, r9, r12, r5)
            long r9 = r12.f86140T
            int r9 = java.lang.Long.hashCode(r9)
            z0.J0 r10 = r12.T()
            O0.i r3 = O0.h.c(r3, r12)
            r12.G()
            boolean r11 = r12.f86139S
            if (r11 == 0) goto L2b0
            r12.H(r0)
            goto L2b3
        L2b0:
            r12.r()
        L2b3:
            p506z0.H1.c(r8, r4, r12)
            p506z0.H1.c(r10, r6, r12)
            r0 = r34
            r4 = r35
            J3.C1366x.f(r9, r12, r0, r12, r4)
            r0 = r36
            p506z0.H1.c(r3, r0, r12)
            com.apple.android.music.utils.i r0 = com.apple.android.music.utils.C4153i.f51285a
            r0.getClass()
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "android.permission.ACCESS_COARSE_LOCATION"
            int r0 = p235l2.a.a(r2, r0)
            if (r0 != 0) goto L2d9
            r0 = 1
            goto L2da
        L2d9:
            r0 = r5
        L2da:
            if (r1 == 0) goto L2df
            java.lang.String r2 = r1.f60247d
            goto L2e0
        L2df:
            r2 = 0
        L2e0:
            r3 = -2012334045(0xffffffff880e3823, float:-4.279756E-34)
            r12.P(r3)
            if (r2 != 0) goto L2f4
            if (r0 == 0) goto L2f6
            r2 = 2042206933(0x79b99ad5, float:1.2046441E35)
            r3 = 2132019090(0x7f140792, float:1.9676505E38)
            java.lang.String r2 = I.W.c(r12, r2, r3, r12, r5)
        L2f4:
            r8 = r2
            goto L301
        L2f6:
            r2 = 2042301080(0x79bb0a98, float:1.213968E35)
            r3 = 2132019070(0x7f14077e, float:1.9676465E38)
            java.lang.String r2 = I.W.c(r12, r2, r3, r12, r5)
            goto L2f4
        L301:
            r12.Y(r5)
            z0.E1 r2 = Rb.n.f17010e
            java.lang.Object r3 = r12.y(r2)
            bc.g r3 = (p036bc.g) r3
            g8.a r3 = r3.f35713q
            z1.X r28 = r3.d(r12)
            z0.E1 r3 = Rb.n.f17009d
            java.lang.Object r4 = r12.y(r3)
            bc.a r4 = (p036bc.a) r4
            long r10 = r4.f35667z
            r27 = 0
            r30 = 0
            r9 = 0
            r29 = r12
            r12 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r31 = 0
            r32 = 131066(0x1fffa, float:1.83663E-40)
            p446w0.S5.b(r8, r9, r10, r12, r14, r15, r16, r17, r19, r20, r21, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            r12 = r29
            if (r1 == 0) goto L348
            java.lang.String r4 = r1.f60248e
            goto L349
        L348:
            r4 = 0
        L349:
            r6 = -2012320142(0xffffffff880e6e72, float:-4.28614E-34)
            r12.P(r6)
            if (r4 != 0) goto L35d
            if (r0 == 0) goto L35f
            r0 = 2042640623(0x79c038ef, float:1.2475947E35)
            r4 = 2132019089(0x7f140791, float:1.9676503E38)
            java.lang.String r4 = I.W.c(r12, r0, r4, r12, r5)
        L35d:
            r8 = r4
            goto L36a
        L35f:
            r0 = 2042740722(0x79c1bff2, float:1.257508E35)
            r4 = 2132019069(0x7f14077d, float:1.9676462E38)
            java.lang.String r4 = I.W.c(r12, r0, r4, r12, r5)
            goto L35d
        L36a:
            r12.Y(r5)
            java.lang.Object r0 = r12.y(r2)
            bc.g r0 = (p036bc.g) r0
            g8.a r0 = r0.f35713q
            z1.X r28 = r0.d(r12)
            java.lang.Object r0 = r12.y(r3)
            bc.a r0 = (p036bc.a) r0
            long r10 = r0.f35614A
            r27 = 0
            r30 = 0
            r9 = 0
            r29 = r12
            r12 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r23 = 0
            r24 = 0
            r25 = 2
            r26 = 0
            r31 = 24576(0x6000, float:3.4438E-41)
            r32 = 114682(0x1bffa, float:1.60704E-40)
            p446w0.S5.b(r8, r9, r10, r12, r14, r15, r16, r17, r19, r20, r21, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            r12 = r29
            r8 = 1
            r12.Y(r8)
            r12.Y(r8)
            if (r33 == 0) goto L3d1
            if (r37 == 0) goto L3c5
            float r18 = p221k8.C5222r1.f62509f
            r19 = 0
            r21 = 0
            r22 = 10
            r17 = r38
            r20 = r39
            O0.i r11 = S.O0.j(r17, r18, r19, r20, r21, r22)
            r8 = r11
            goto L3c9
        L3c5:
            r17 = r38
            r8 = r17
        L3c9:
            r9 = 0
            r10 = 0
            r13 = 0
            r14 = 6
            p446w0.C1.a(r8, r9, r10, r12, r13, r14)
        L3d1:
            r5 = r46
            r6 = r47
            r4 = r33
            r2 = r37
        L3d9:
            z0.S0 r9 = r12.a0()
            if (r9 == 0) goto L3ea
            k8.p1 r0 = new k8.p1
            r3 = r44
            r8 = r50
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f85921d = r0
        L3ea:
            return
    }
}
