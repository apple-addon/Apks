package p221k8;

/* JADX INFO: renamed from: k8.y1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5243y1 {
    public static final void a(java.lang.String r38, p308oi.a r39, O0.i r40, H0.h r41, p003a0.g r42, p506z0.InterfaceC6988n r43, int r44, int r45) {
            r0 = r38
            r1 = r41
            r2 = r44
            java.lang.String r3 = "sectionHeader"
            kotlin.jvm.internal.l.g(r0, r3)
            r3 = 296744814(0x11aff76e, float:2.7762622E-28)
            r4 = r43
            z0.q r10 = r4.i(r3)
            r3 = r2 & 6
            r4 = 2
            if (r3 != 0) goto L24
            boolean r3 = r10.O(r0)
            if (r3 == 0) goto L21
            r3 = 4
            goto L22
        L21:
            r3 = r4
        L22:
            r3 = r3 | r2
            goto L25
        L24:
            r3 = r2
        L25:
            r5 = r45 & 2
            if (r5 == 0) goto L2e
            r3 = r3 | 48
        L2b:
            r6 = r39
            goto L40
        L2e:
            r6 = r2 & 48
            if (r6 != 0) goto L2b
            r6 = r39
            boolean r7 = r10.C(r6)
            if (r7 == 0) goto L3d
            r7 = 32
            goto L3f
        L3d:
            r7 = 16
        L3f:
            r3 = r3 | r7
        L40:
            r7 = r45 & 4
            if (r7 == 0) goto L49
            r3 = r3 | 384(0x180, float:5.38E-43)
        L46:
            r8 = r40
            goto L5b
        L49:
            r8 = r2 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L46
            r8 = r40
            boolean r9 = r10.O(r8)
            if (r9 == 0) goto L58
            r9 = 256(0x100, float:3.59E-43)
            goto L5a
        L58:
            r9 = 128(0x80, float:1.8E-43)
        L5a:
            r3 = r3 | r9
        L5b:
            r9 = r2 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L6b
            boolean r9 = r10.C(r1)
            if (r9 == 0) goto L68
            r9 = 2048(0x800, float:2.87E-42)
            goto L6a
        L68:
            r9 = 1024(0x400, float:1.435E-42)
        L6a:
            r3 = r3 | r9
        L6b:
            r9 = r2 & 24576(0x6000, float:3.4438E-41)
            if (r9 != 0) goto L7e
            r9 = r42
            boolean r11 = r10.O(r9)
            if (r11 == 0) goto L7a
            r11 = 16384(0x4000, float:2.2959E-41)
            goto L7c
        L7a:
            r11 = 8192(0x2000, float:1.148E-41)
        L7c:
            r3 = r3 | r11
            goto L80
        L7e:
            r9 = r42
        L80:
            r11 = r3 & 9363(0x2493, float:1.312E-41)
            r12 = 9362(0x2492, float:1.3119E-41)
            if (r11 != r12) goto L96
            boolean r11 = r10.j()
            if (r11 != 0) goto L8d
            goto L96
        L8d:
            r10.I()
            r2 = r6
            r3 = r8
            r25 = r10
            goto L26a
        L96:
            if (r5 == 0) goto L9a
            r5 = 0
            goto L9b
        L9a:
            r5 = r6
        L9b:
            O0.i$a r6 = O0.i.a.f14365a
            if (r7 == 0) goto La0
            r8 = r6
        La0:
            r7 = 1065353216(0x3f800000, float:1.0)
            O0.i r11 = S.C2062f1.e(r6, r7)
            float r12 = p221k8.C5246z1.f62577a
            r13 = 0
            O0.i r14 = S.C2062f1.h(r11, r12, r13, r4)
            float r16 = p221k8.C5246z1.f62578b
            float r18 = p221k8.C5246z1.f62579c
            r15 = 0
            r17 = 0
            r19 = 5
            O0.i r11 = S.O0.j(r14, r15, r16, r17, r18, r19)
            float r12 = p221k8.C5246z1.f62580d
            O0.i r4 = S.O0.h(r11, r12, r13, r4)
            O0.e r11 = O0.c.a.f14339a
            r12 = 0
            m1.a0 r11 = S.C2076l.d(r11, r12)
            long r13 = r10.f86140T
            int r13 = java.lang.Long.hashCode(r13)
            z0.J0 r14 = r10.T()
            O0.i r4 = O0.h.c(r4, r10)
            o1.g$a r15 = p291o1.InterfaceC5563g.f66765I
            r15.getClass()
            o1.E$a r15 = p291o1.InterfaceC5563g.a.f66767b
            r10.G()
            boolean r7 = r10.f86139S
            if (r7 == 0) goto Le7
            r10.H(r15)
            goto Lea
        Le7:
            r10.r()
        Lea:
            o1.g$a$c r7 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r11, r7, r10)
            o1.g$a$e r7 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r14, r7, r10)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r13)
            o1.g$a$b r11 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r10, r7, r11)
            o1.g$a$a r7 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r10, r7)
            o1.g$a$d r7 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r4, r7, r10)
            S.q r4 = S.C2086q.f18836a
            O0.e r7 = O0.c.a.f14342d
            O0.i r7 = r4.a(r6, r7)
            z0.E1 r11 = Rb.n.f17009d
            java.lang.Object r13 = r10.y(r11)
            bc.a r13 = (p036bc.a) r13
            long r13 = r13.f35667z
            z0.E1 r15 = Rb.n.f17010e
            java.lang.Object r16 = r10.y(r15)
            r12 = r16
            bc.g r12 = (p036bc.g) r12
            g8.a r12 = r12.f35710n
            z1.X r20 = r12.d(r10)
            r22 = r3 & 14
            r18 = 0
            r19 = 0
            r16 = r4
            r12 = r5
            r4 = 0
            r17 = r6
            r6 = 0
            r1 = r7
            r7 = 0
            r21 = r8
            r8 = 0
            r25 = r10
            r9 = 0
            r23 = r11
            r11 = 0
            r24 = r12
            r12 = 0
            r26 = r3
            r2 = r13
            r13 = 0
            r27 = r15
            r15 = 0
            r28 = r16
            r16 = 0
            r29 = r17
            r17 = 1
            r30 = r23
            r23 = 24576(0x6000, float:3.4438E-41)
            r31 = r24
            r24 = 114680(0x1bff8, float:1.60701E-40)
            r34 = r21
            r21 = r25
            r37 = r27
            r35 = r28
            r33 = r29
            r36 = r30
            r32 = r31
            r29 = r26
            p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r10 = r21
            r0 = 2121296481(0x7e706a61, float:7.9891767E37)
            r10.P(r0)
            r0 = r32
            if (r0 != 0) goto L183
            r2 = r36
            r1 = 0
            goto L1fd
        L183:
            O0.e r1 = O0.c.a.f14344f
            r2 = r33
            r3 = r35
            O0.i r4 = r3.a(r2, r1)
            r1 = -538419796(0xffffffffdfe85dac, float:-3.3487456E19)
            r10.P(r1)
            boolean r1 = r10.O(r0)
            java.lang.Object r2 = r10.A()
            if (r1 != 0) goto L1a1
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r1) goto L1aa
        L1a1:
            k8.v1 r2 = new k8.v1
            r1 = 0
            r2.<init>(r1, r0)
            r10.t(r2)
        L1aa:
            r8 = r2
            oi.a r8 = (p308oi.a) r8
            r1 = 0
            r10.Y(r1)
            r6 = 0
            r7 = 0
            r5 = 0
            r9 = 15
            O0.i r5 = K.U.c(r4, r5, r6, r7, r8, r9)
            r2 = 2132017920(0x7f140300, float:1.9674132E38)
            java.lang.String r4 = O1.q.s(r10, r2)
            r2 = r36
            java.lang.Object r3 = r10.y(r2)
            bc.a r3 = (p036bc.a) r3
            long r6 = r3.f35651h
            r3 = r37
            java.lang.Object r3 = r10.y(r3)
            bc.g r3 = (p036bc.g) r3
            g8.a r3 = r3.f35716t
            z1.X r24 = r3.d(r10)
            r23 = 0
            r26 = 0
            r8 = 0
            r25 = r10
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r27 = 0
            r28 = 131064(0x1fff8, float:1.8366E-40)
            p446w0.S5.b(r4, r5, r6, r8, r10, r11, r12, r13, r15, r16, r17, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r10 = r25
        L1fd:
            r10.Y(r1)
            r1 = 1
            r10.Y(r1)
            O0.i r3 = S.C2062f1.j()
            r4 = 1065353216(0x3f800000, float:1.0)
            O0.i r3 = S.C2062f1.e(r3, r4)
            r13 = r34
            O0.i r3 = r3.d1(r13)
            java.lang.String r4 = "concert_hub_location_section"
            O0.i r4 = com.apple.android.music.utils.ExtensionsKt.b(r3, r4, r10)
            w0.N r14 = new w0.N
            java.lang.Object r3 = r10.y(r2)
            bc.a r3 = (p036bc.a) r3
            long r5 = r3.f35666y
            java.lang.Object r3 = r10.y(r2)
            bc.a r3 = (p036bc.a) r3
            long r7 = r3.f35666y
            java.lang.Object r3 = r10.y(r2)
            bc.a r3 = (p036bc.a) r3
            long r11 = r3.f35666y
            java.lang.Object r2 = r10.y(r2)
            bc.a r2 = (p036bc.a) r2
            long r2 = r2.f35666y
            r21 = r2
            r15 = r5
            r17 = r7
            r19 = r11
            r14.<init>(r15, r17, r19, r21)
            k8.x1 r2 = new k8.x1
            r3 = r41
            r2.<init>(r3)
            r5 = -1014065440(0xffffffffc38e96e0, float:-285.1787)
            H0.h r9 = H0.i.c(r5, r1, r2, r10)
            int r1 = r29 >> 9
            r1 = r1 & 112(0x70, float:1.57E-43)
            r2 = 196608(0x30000, float:2.75506E-40)
            r11 = r1 | r2
            r7 = 0
            r8 = 0
            r12 = 24
            r5 = r42
            r6 = r14
            p446w0.T.a(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r25 = r10
            r2 = r0
            r3 = r13
        L26a:
            z0.S0 r8 = r25.a0()
            if (r8 == 0) goto L281
            k8.w1 r0 = new k8.w1
            r1 = r38
            r4 = r41
            r5 = r42
            r6 = r44
            r7 = r45
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f85921d = r0
        L281:
            return
    }
}
