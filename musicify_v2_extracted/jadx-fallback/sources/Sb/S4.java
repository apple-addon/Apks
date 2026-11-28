package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class S4 {
    public static final void a(O0.i r47, java.lang.String r48, java.lang.String r49, boolean r50, boolean r51, boolean r52, boolean r53, p308oi.a r54, H0.h r55, H0.h r56, p506z0.InterfaceC6988n r57, int r58, int r59) {
            r0 = r48
            r4 = r50
            r5 = r54
            r7 = r58
            r8 = r59
            r1 = 256(0x100, float:3.59E-43)
            r10 = 48
            r6 = 4
            java.lang.String r11 = "title"
            kotlin.jvm.internal.l.g(r0, r11)
            r11 = -1752148485(0xffffffff979055fb, float:-9.327486E-25)
            r12 = r57
            z0.q r11 = r12.i(r11)
            r12 = 1
            r13 = r8 & 1
            if (r13 == 0) goto L29
            r15 = r7 | 6
            r16 = r15
            r15 = r47
            goto L41
        L29:
            r15 = r7 & 6
            if (r15 != 0) goto L3d
            r15 = r47
            boolean r16 = r11.O(r15)
            if (r16 == 0) goto L38
            r16 = r6
            goto L3a
        L38:
            r16 = 2
        L3a:
            r16 = r7 | r16
            goto L41
        L3d:
            r15 = r47
            r16 = r7
        L41:
            r17 = r7 & 48
            if (r17 != 0) goto L52
            boolean r17 = r11.O(r0)
            if (r17 == 0) goto L4e
            r17 = 32
            goto L50
        L4e:
            r17 = 16
        L50:
            r16 = r16 | r17
        L52:
            r2 = r16
            r17 = 16
            r6 = r6 & r8
            if (r6 == 0) goto L60
            r2 = r2 | 384(0x180, float:5.38E-43)
            r3 = r49
            r16 = 32
            goto L78
        L60:
            r16 = 32
            r3 = r7 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L76
            r3 = r49
            boolean r18 = r11.O(r3)
            if (r18 == 0) goto L71
            r18 = r1
            goto L73
        L71:
            r18 = 128(0x80, float:1.8E-43)
        L73:
            r2 = r2 | r18
            goto L78
        L76:
            r3 = r49
        L78:
            r12 = r7 & 3072(0xc00, float:4.305E-42)
            if (r12 != 0) goto L88
            boolean r12 = r11.c(r4)
            if (r12 == 0) goto L85
            r12 = 2048(0x800, float:2.87E-42)
            goto L87
        L85:
            r12 = 1024(0x400, float:1.435E-42)
        L87:
            r2 = r2 | r12
        L88:
            r12 = r8 & 32
            r16 = 196608(0x30000, float:2.75506E-40)
            if (r12 == 0) goto L93
            r2 = r2 | r16
            r10 = r52
            goto La6
        L93:
            r16 = r7 & r16
            r10 = r52
            if (r16 != 0) goto La6
            boolean r18 = r11.c(r10)
            if (r18 == 0) goto La2
            r18 = 131072(0x20000, float:1.83671E-40)
            goto La4
        La2:
            r18 = 65536(0x10000, float:9.1835E-41)
        La4:
            r2 = r2 | r18
        La6:
            r18 = 12582912(0xc00000, float:1.7632415E-38)
            r18 = r7 & r18
            if (r18 != 0) goto Lb9
            boolean r18 = r11.C(r5)
            if (r18 == 0) goto Lb5
            r18 = 8388608(0x800000, float:1.1754944E-38)
            goto Lb7
        Lb5:
            r18 = 4194304(0x400000, float:5.877472E-39)
        Lb7:
            r2 = r2 | r18
        Lb9:
            r1 = r1 & r8
            r18 = 100663296(0x6000000, float:2.4074124E-35)
            if (r1 == 0) goto Lc3
            r2 = r2 | r18
            r14 = r55
            goto Ld6
        Lc3:
            r18 = r7 & r18
            r14 = r55
            if (r18 != 0) goto Ld6
            boolean r19 = r11.C(r14)
            if (r19 == 0) goto Ld2
            r19 = 67108864(0x4000000, float:1.5046328E-36)
            goto Ld4
        Ld2:
            r19 = 33554432(0x2000000, float:9.403955E-38)
        Ld4:
            r2 = r2 | r19
        Ld6:
            r9 = r8 & 512(0x200, float:7.17E-43)
            r20 = 805306368(0x30000000, float:4.656613E-10)
            if (r9 == 0) goto Le3
            r2 = r2 | r20
            r0 = r56
        Le0:
            r37 = r2
            goto Lf7
        Le3:
            r20 = r7 & r20
            r0 = r56
            if (r20 != 0) goto Le0
            boolean r20 = r11.C(r0)
            if (r20 == 0) goto Lf2
            r20 = 536870912(0x20000000, float:1.0842022E-19)
            goto Lf4
        Lf2:
            r20 = 268435456(0x10000000, float:2.524355E-29)
        Lf4:
            r2 = r2 | r20
            goto Le0
        Lf7:
            r2 = 306250899(0x12410493, float:6.09057E-28)
            r2 = r37 & r2
            r0 = 306250898(0x12410492, float:6.0905695E-28)
            if (r2 != r0) goto L107
            boolean r0 = r11.j()
            if (r0 != 0) goto L109
        L107:
            r0 = r1
            goto L118
        L109:
            r11.I()
            r5 = r51
            r7 = r53
            r6 = r10
            r0 = r11
            r9 = r14
            r1 = r15
            r10 = r56
            goto L37c
        L118:
            O0.i$a r1 = O0.i.a.f14365a
            if (r13 == 0) goto L11e
            r13 = r1
            goto L11f
        L11e:
            r13 = r15
        L11f:
            r2 = 0
            if (r6 == 0) goto L125
            r25 = r2
            goto L127
        L125:
            r25 = r3
        L127:
            r3 = r8 & 16
            r15 = 0
            if (r3 == 0) goto L12f
            r38 = r15
            goto L131
        L12f:
            r38 = r51
        L131:
            if (r12 == 0) goto L136
            r39 = r15
            goto L138
        L136:
            r39 = r10
        L138:
            r3 = r8 & 64
            if (r3 == 0) goto L13f
            r40 = r15
            goto L141
        L13f:
            r40 = r53
        L141:
            if (r0 == 0) goto L145
            r0 = r2
            goto L146
        L145:
            r0 = r14
        L146:
            if (r9 == 0) goto L14a
            r9 = r2
            goto L14c
        L14a:
            r9 = r56
        L14c:
            r3 = 2131166597(0x7f070585, float:1.7947444E38)
            float r10 = E1.M.f(r11, r3)
            r3 = 2131166598(0x7f070586, float:1.7947446E38)
            float r12 = E1.M.f(r11, r3)
            r14 = 1065353216(0x3f800000, float:1.0)
            O0.i r3 = S.C2062f1.e(r13, r14)
            r6 = 3
            O0.i r2 = S.C2062f1.v(r3, r2, r6)
            r3 = 2131166531(0x7f070543, float:1.794731E38)
            float r3 = E1.M.f(r11, r3)
            r6 = 0
            r14 = 2
            O0.i r2 = S.C2062f1.h(r2, r3, r6, r14)
            if (r4 == 0) goto L177
            r3 = 1065353216(0x3f800000, float:1.0)
            goto L17a
        L177:
            r3 = 1052938076(0x3ec28f5c, float:0.38)
        L17a:
            O0.i r14 = R6.b.d(r2, r3)
            if (r5 != 0) goto L182
            r3 = r1
            goto L18c
        L182:
            r3 = 0
            r4 = 0
            r6 = 14
            r2 = r50
            O0.i r3 = K.U.c(r1, r2, r3, r4, r5, r6)
        L18c:
            O0.i r2 = r14.d1(r3)
            O0.i r2 = S.O0.g(r2, r10, r12)
            O0.e$b r3 = O0.c.a.f14349k
            S.e$k r4 = S.C2057e.f18731a
            r5 = 48
            S.a1 r3 = S.Y0.a(r4, r3, r11, r5)
            long r4 = r11.f86140T
            int r4 = java.lang.Long.hashCode(r4)
            z0.J0 r5 = r11.T()
            O0.i r2 = O0.h.c(r2, r11)
            o1.g$a r6 = p291o1.InterfaceC5563g.f66765I
            r6.getClass()
            o1.E$a r6 = p291o1.InterfaceC5563g.a.f66767b
            r11.G()
            boolean r10 = r11.f86139S
            if (r10 == 0) goto L1be
            r11.H(r6)
            goto L1c1
        L1be:
            r11.r()
        L1c1:
            o1.g$a$c r10 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r3, r10, r11)
            o1.g$a$e r3 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r5, r3, r11)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            o1.g$a$b r5 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r11, r4, r5)
            o1.g$a$a r4 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r11, r4)
            o1.g$a$d r12 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r2, r12, r11)
            r2 = -1397245138(0xffffffffacb7bb2e, float:-5.221954E-12)
            r11.P(r2)
            if (r0 == 0) goto L1ff
            int r2 = r37 >> 24
            r2 = r2 & 14
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.invoke(r11, r2)
            r2 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r2 = E1.M.f(r11, r2)
            O0.i r2 = S.C2062f1.s(r1, r2)
            E1.M.c(r2, r11)
        L1ff:
            r11.Y(r15)
            r2 = 1065353216(0x3f800000, float:1.0)
            double r7 = (double) r2
            r16 = 0
            int r7 = (r7 > r16 ? 1 : (r7 == r16 ? 0 : -1))
            if (r7 <= 0) goto L20c
            goto L211
        L20c:
            java.lang.String r7 = "invalid weight; must be greater than zero"
            T.a.a(r7)
        L211:
            S.x0 r7 = new S.x0
            r8 = 1
            r7.<init>(r2, r8)
            S.r1 r2 = new S.r1
            r2.<init>()
            O0.i r2 = r7.d1(r2)
            S.e$l r7 = S.C2057e.f18733c
            O0.e$a r14 = O0.c.a.f14350m
            S.z r7 = S.C2099x.a(r7, r14, r11, r15)
            r47 = r9
            long r8 = r11.f86140T
            int r8 = java.lang.Long.hashCode(r8)
            z0.J0 r9 = r11.T()
            O0.i r2 = O0.h.c(r2, r11)
            r11.G()
            boolean r14 = r11.f86139S
            if (r14 == 0) goto L243
            r11.H(r6)
            goto L246
        L243:
            r11.r()
        L246:
            p506z0.H1.c(r7, r10, r11)
            p506z0.H1.c(r9, r3, r11)
            J3.C1366x.f(r8, r11, r5, r11, r4)
            p506z0.H1.c(r2, r12, r11)
            z0.E1 r2 = Rb.n.f17010e
            java.lang.Object r3 = r11.y(r2)
            bc.g r3 = (p036bc.g) r3
            g8.a r3 = r3.l
            z1.X r20 = r3.d(r11)
            java.lang.String r3 = "basic_preference"
            O0.i r3 = com.apple.android.music.utils.ExtensionsKt.b(r1, r3, r11)
            z0.E1 r4 = Rb.n.f17009d
            java.lang.Object r5 = r11.y(r4)
            bc.a r5 = (p036bc.a) r5
            long r5 = r5.f35667z
            r19 = 3
            int r7 = r37 >> 3
            r22 = r7 & 14
            r18 = 0
            r19 = 0
            r8 = r1
            r7 = r2
            r1 = r3
            r2 = r5
            r6 = r4
            r4 = 0
            r9 = r6
            r6 = 0
            r10 = r7
            r7 = 0
            r12 = r8
            r8 = 0
            r16 = r9
            r14 = r10
            r9 = 0
            r21 = r11
            r11 = 0
            r17 = r12
            r12 = 0
            r23 = r13
            r24 = r14
            r13 = 0
            r26 = r15
            r15 = 0
            r27 = r16
            r16 = 0
            r28 = r17
            r17 = 0
            r29 = r23
            r23 = 0
            r30 = r24
            r24 = 131064(0x1fff8, float:1.8366E-40)
            r44 = r47
            r43 = r0
            r46 = r27
            r41 = r28
            r42 = r29
            r45 = r30
            r0 = r48
            p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r0 = r21
            r1 = -1131891232(0xffffffffbc88b5e0, float:-0.016688287)
            r0.P(r1)
            if (r25 != 0) goto L2cd
            r3 = r25
            r6 = r46
        L2cb:
            r1 = 0
            goto L327
        L2cd:
            r1 = 2131166632(0x7f0705a8, float:1.7947515E38)
            float r1 = E1.M.f(r0, r1)
            r8 = r41
            O0.i r1 = S.C2062f1.f(r8, r1)
            E1.M.c(r1, r0)
            java.lang.String r1 = "preference_summary"
            O0.i r13 = com.apple.android.music.utils.ExtensionsKt.b(r8, r1, r0)
            r7 = r45
            java.lang.Object r1 = r0.y(r7)
            bc.g r1 = (p036bc.g) r1
            g8.a r1 = r1.w
            z1.X r32 = r1.d(r0)
            r6 = r46
            java.lang.Object r1 = r0.y(r6)
            bc.a r1 = (p036bc.a) r1
            long r14 = r1.f35614A
            r31 = 0
            r34 = 0
            r16 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r23 = 0
            r24 = 0
            r12 = r25
            r25 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r35 = 0
            r36 = 131064(0x1fff8, float:1.8366E-40)
            r33 = r0
            p446w0.S5.b(r12, r13, r14, r16, r18, r19, r20, r21, r23, r24, r25, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36)
            r3 = r12
            kotlin.Unit r1 = kotlin.Unit.f62964a
            goto L2cb
        L327:
            r0.Y(r1)
            r8 = 1
            r0.Y(r8)
            r2 = -1397209848(0xffffffffacb84508, float:-5.2372585E-12)
            r0.P(r2)
            if (r39 == 0) goto L353
            r2 = 2131231966(0x7f0804de, float:1.8080028E38)
            r4 = 54
            b1.d r12 = p411u1.f.b(r2, r0, r4)
            java.lang.Object r2 = r0.y(r6)
            bc.a r2 = (p036bc.a) r2
            long r4 = r2.f35623J
            r13 = 0
            r14 = 0
            r18 = 48
            r19 = 4
            r17 = r0
            r15 = r4
            p446w0.R1.c(r12, r13, r14, r15, r17, r18, r19)
        L353:
            r0.Y(r1)
            r2 = -1397195534(0xffffffffacb87cf2, float:-5.2434663E-12)
            r0.P(r2)
            r2 = r44
            if (r2 == 0) goto L36b
            int r4 = r37 >> 27
            r4 = r4 & 14
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r2.invoke(r0, r4)
        L36b:
            r0.Y(r1)
            r0.Y(r8)
            r10 = r2
            r5 = r38
            r6 = r39
            r7 = r40
            r1 = r42
            r9 = r43
        L37c:
            z0.S0 r13 = r0.a0()
            if (r13 == 0) goto L393
            Sb.R4 r0 = new Sb.R4
            r2 = r48
            r4 = r50
            r8 = r54
            r11 = r58
            r12 = r59
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r13.f85921d = r0
        L393:
            return
    }
}
