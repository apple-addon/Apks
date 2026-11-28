package Sb;

/* JADX INFO: renamed from: Sb.x2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2315x2 {
    public static final void a(java.util.List<Sa.Q> r49, java.io.Serializable r50, p308oi.l<? super java.io.Serializable, kotlin.Unit> r51, p506z0.InterfaceC6988n r52, int r53) {
            r0 = r49
            r1 = r50
            r2 = r51
            r5 = 2
            java.lang.String r6 = "selections"
            kotlin.jvm.internal.l.g(r0, r6)
            java.lang.String r6 = "selected"
            kotlin.jvm.internal.l.g(r1, r6)
            java.lang.String r6 = "onSelect"
            kotlin.jvm.internal.l.g(r2, r6)
            r6 = -1148154018(0xffffffffbb908f5e, float:-0.004411622)
            r7 = r52
            z0.q r11 = r7.i(r6)
            boolean r6 = r11.C(r0)
            if (r6 == 0) goto L27
            r6 = 4
            goto L28
        L27:
            r6 = r5
        L28:
            r6 = r53 | r6
            boolean r7 = r11.C(r1)
            if (r7 == 0) goto L33
            r7 = 32
            goto L35
        L33:
            r7 = 16
        L35:
            r6 = r6 | r7
            boolean r7 = r11.C(r2)
            if (r7 == 0) goto L3f
            r7 = 256(0x100, float:3.59E-43)
            goto L41
        L3f:
            r7 = 128(0x80, float:1.8E-43)
        L41:
            r6 = r6 | r7
            r7 = r6 & 147(0x93, float:2.06E-43)
            r9 = 146(0x92, float:2.05E-43)
            if (r7 != r9) goto L54
            boolean r7 = r11.j()
            if (r7 != 0) goto L4f
            goto L54
        L4f:
            r11.I()
            goto L374
        L54:
            O0.i$a r7 = O0.i.a.f14365a
            r9 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r9 = E1.M.f(r11, r9)
            r10 = 0
            O0.i r9 = S.O0.h(r7, r9, r10, r5)
            O0.i r9 = Bh.b.g(r9)
            S.e$l r12 = S.C2057e.f18733c
            O0.e$a r13 = O0.c.a.f14350m
            r14 = 0
            S.z r12 = S.C2099x.a(r12, r13, r11, r14)
            long r14 = r11.f86140T
            int r14 = java.lang.Long.hashCode(r14)
            z0.J0 r15 = r11.T()
            O0.i r9 = O0.h.c(r9, r11)
            o1.g$a r16 = p291o1.InterfaceC5563g.f66765I
            r16.getClass()
            r32 = 1
            o1.E$a r4 = p291o1.InterfaceC5563g.a.f66767b
            r11.G()
            boolean r8 = r11.f86139S
            if (r8 == 0) goto L91
            r11.H(r4)
            goto L94
        L91:
            r11.r()
        L94:
            o1.g$a$c r4 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r12, r4, r11)
            o1.g$a$e r4 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r15, r4, r11)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r14)
            o1.g$a$b r8 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r11, r4, r8)
            o1.g$a$a r4 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r11, r4)
            o1.g$a$d r4 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r9, r4, r11)
            r4 = -1722430437(0xffffffff9955cc1b, float:-1.1053061E-23)
            r11.P(r4)
            r4 = r0
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
            r8 = 0
        Lbf:
            boolean r9 = r4.hasNext()
            if (r9 == 0) goto L36b
            java.lang.Object r9 = r4.next()
            int r33 = r8 + 1
            if (r8 < 0) goto L366
            Sa.Q r9 = (Sa.Q) r9
            java.io.Serializable r12 = r9.f19232a
            boolean r18 = r1.equals(r12)
            if (r8 != 0) goto Lda
            r34 = r32
            goto Ldc
        Lda:
            r34 = 0
        Ldc:
            int r12 = r0.size()
            int r12 = r12 + (-1)
            if (r8 != r12) goto Le7
            r35 = r32
            goto Le9
        Le7:
            r35 = 0
        Le9:
            r8 = 1065353216(0x3f800000, float:1.0)
            O0.i r12 = S.C2062f1.e(r7, r8)
            r14 = 2131166531(0x7f070543, float:1.794731E38)
            float r14 = E1.M.f(r11, r14)
            O0.i r17 = S.C2062f1.h(r12, r14, r10, r5)
            w1.l r12 = new w1.l
            r14 = 3
            r12.<init>(r14)
            r14 = -7472479(0xffffffffff8dfaa1, float:NaN)
            r11.P(r14)
            r14 = r6 & 896(0x380, float:1.256E-42)
            r15 = 256(0x100, float:3.59E-43)
            if (r14 != r15) goto L10f
            r14 = r32
            goto L110
        L10f:
            r14 = 0
        L110:
            boolean r16 = r11.C(r9)
            r14 = r14 | r16
            java.lang.Object r10 = r11.A()
            if (r14 != 0) goto L120
            z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
            if (r10 != r14) goto L128
        L120:
            Ck.E r10 = new Ck.E
            r10.<init>(r2, r5, r9)
            r11.t(r10)
        L128:
            r21 = r10
            oi.a r21 = (p308oi.a) r21
            r10 = 0
            r11.Y(r10)
            r22 = 10
            r19 = 0
            r20 = r12
            O0.i r10 = Z.c.b(r17, r18, r19, r20, r21, r22)
            r36 = r18
            O0.e$b r12 = O0.c.a.f14349k
            S.e$k r14 = S.C2057e.f18731a
            r5 = 48
            S.a1 r5 = S.Y0.a(r14, r12, r11, r5)
            r12 = r9
            long r8 = r11.f86140T
            int r8 = java.lang.Long.hashCode(r8)
            z0.J0 r9 = r11.T()
            O0.i r10 = O0.h.c(r10, r11)
            o1.g$a r17 = p291o1.InterfaceC5563g.f66765I
            r17.getClass()
            r17 = r8
            o1.E$a r8 = p291o1.InterfaceC5563g.a.f66767b
            r11.G()
            boolean r14 = r11.f86139S
            if (r14 == 0) goto L169
            r11.H(r8)
            goto L16c
        L169:
            r11.r()
        L16c:
            o1.g$a$c r14 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r5, r14, r11)
            o1.g$a$e r5 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r9, r5, r11)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r17)
            r17 = r12
            o1.g$a$b r12 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r11, r9, r12)
            o1.g$a$a r9 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r11, r9)
            o1.g$a$d r15 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r10, r15, r11)
            r37 = r6
            r18 = r7
            r10 = 1065353216(0x3f800000, float:1.0)
            double r6 = (double) r10
            r20 = 0
            int r6 = (r6 > r20 ? 1 : (r6 == r20 ? 0 : -1))
            if (r6 <= 0) goto L199
            goto L19e
        L199:
            java.lang.String r6 = "invalid weight; must be greater than zero"
            T.a.a(r6)
        L19e:
            S.x0 r6 = new S.x0
            r7 = r32
            r6.<init>(r10, r7)
            S.e$l r7 = S.C2057e.f18733c
            r10 = 0
            S.z r7 = S.C2099x.a(r7, r13, r11, r10)
            long r0 = r11.f86140T
            int r0 = java.lang.Long.hashCode(r0)
            z0.J0 r1 = r11.T()
            O0.i r6 = O0.h.c(r6, r11)
            r11.G()
            boolean r10 = r11.f86139S
            if (r10 == 0) goto L1c5
            r11.H(r8)
            goto L1c8
        L1c5:
            r11.r()
        L1c8:
            p506z0.H1.c(r7, r14, r11)
            p506z0.H1.c(r1, r5, r11)
            J3.C1366x.f(r0, r11, r12, r11, r9)
            p506z0.H1.c(r6, r15, r11)
            z0.E1 r0 = Rb.n.f17009d
            java.lang.Object r1 = r11.y(r0)
            bc.a r1 = (p036bc.a) r1
            long r6 = r1.f35667z
            z0.E1 r1 = Rb.n.f17010e
            java.lang.Object r10 = r11.y(r1)
            bc.g r10 = (p036bc.g) r10
            g8.a r10 = r10.l
            z1.X r27 = r10.d(r11)
            r26 = 0
            r29 = 0
            r20 = r6
            r10 = r17
            java.lang.String r7 = r10.f19233b
            r6 = r8
            r8 = 0
            r28 = r11
            r17 = r12
            r11 = 0
            r22 = r13
            r13 = 0
            r23 = r14
            r14 = 0
            r24 = r15
            r15 = 0
            r30 = r17
            r25 = 0
            r16 = 0
            r31 = r18
            r18 = 0
            r38 = 256(0x100, float:3.59E-43)
            r19 = 0
            r40 = r9
            r39 = r10
            r9 = r20
            r20 = 0
            r41 = r22
            r22 = 0
            r42 = r23
            r23 = 0
            r43 = r24
            r24 = 0
            r44 = r25
            r25 = 0
            r45 = r30
            r30 = 0
            r46 = r31
            r31 = 131066(0x1fffa, float:1.83663E-40)
            r2 = r39
            r39 = r4
            r4 = r6
            r6 = r2
            r47 = r40
            r2 = r42
            r48 = r43
            r3 = r45
            p446w0.S5.b(r7, r8, r9, r11, r13, r14, r15, r16, r18, r19, r20, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31)
            r11 = r28
            r7 = -215258267(0xfffffffff32b6b65, float:-1.3581253E31)
            r11.P(r7)
            java.lang.String r7 = r6.f19234c
            if (r7 != 0) goto L255
        L253:
            r10 = 0
            goto L292
        L255:
            java.lang.Object r1 = r11.y(r1)
            bc.g r1 = (p036bc.g) r1
            g8.a r1 = r1.f35713q
            z1.X r27 = r1.d(r11)
            java.lang.Object r1 = r11.y(r0)
            bc.a r1 = (p036bc.a) r1
            long r9 = r1.f35614A
            r26 = 0
            r29 = 0
            r8 = 0
            r28 = r11
            r11 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r30 = 0
            r31 = 131066(0x1fffa, float:1.83663E-40)
            p446w0.S5.b(r7, r8, r9, r11, r13, r14, r15, r16, r18, r19, r20, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31)
            r11 = r28
            kotlin.Unit r1 = kotlin.Unit.f62964a
            goto L253
        L292:
            r11.Y(r10)
            r7 = 1
            r11.Y(r7)
            r1 = 2131166477(0x7f07050d, float:1.79472E38)
            float r13 = E1.M.f(r11, r1)
            r15 = 0
            r16 = 0
            r14 = 0
            r17 = 14
            r12 = r46
            O0.i r6 = S.O0.j(r12, r13, r14, r15, r16, r17)
            O0.e r7 = O0.c.a.f14339a
            r10 = 0
            m1.a0 r7 = S.C2076l.d(r7, r10)
            long r8 = r11.f86140T
            int r8 = java.lang.Long.hashCode(r8)
            z0.J0 r9 = r11.T()
            O0.i r6 = O0.h.c(r6, r11)
            r11.G()
            boolean r10 = r11.f86139S
            if (r10 == 0) goto L2cc
            r11.H(r4)
            goto L2cf
        L2cc:
            r11.r()
        L2cf:
            p506z0.H1.c(r7, r2, r11)
            p506z0.H1.c(r9, r5, r11)
            r2 = r47
            J3.C1366x.f(r8, r11, r3, r11, r2)
            r2 = r48
            p506z0.H1.c(r6, r2, r11)
            w0.x3 r13 = new w0.x3
            java.lang.Object r2 = r11.y(r0)
            bc.a r2 = (p036bc.a) r2
            long r14 = r2.f35623J
            java.lang.Object r2 = r11.y(r0)
            bc.a r2 = (p036bc.a) r2
            long r2 = r2.w
            java.lang.Object r4 = r11.y(r0)
            bc.a r4 = (p036bc.a) r4
            long r4 = r4.w
            java.lang.Object r0 = r11.y(r0)
            bc.a r0 = (p036bc.a) r0
            long r6 = r0.w
            r16 = r2
            r18 = r4
            r20 = r6
            r13.<init>(r14, r16, r18, r20)
            r10 = r13
            r0 = -215222170(0xfffffffff32bf866, float:-1.3624891E31)
            r11.P(r0)
            if (r34 == 0) goto L317
            r0 = 0
            float r2 = (float) r0
        L315:
            r14 = r2
            goto L31d
        L317:
            r0 = 0
            float r2 = E1.M.f(r11, r1)
            goto L315
        L31d:
            r11.Y(r0)
            r2 = -215211195(0xfffffffff32c2345, float:-1.3638159E31)
            r11.P(r2)
            if (r35 == 0) goto L32c
            float r1 = (float) r0
        L329:
            r16 = r1
            goto L331
        L32c:
            float r1 = E1.M.f(r11, r1)
            goto L329
        L331:
            r11.Y(r0)
            r13 = 0
            r15 = 0
            r17 = 5
            O0.i r8 = S.O0.j(r12, r13, r14, r15, r16, r17)
            r46 = r12
            r13 = 40
            r9 = 0
            r12 = 48
            r7 = r36
            p446w0.C6543z3.a(r7, r8, r9, r10, r11, r12, r13)
            r7 = 1
            r11.Y(r7)
            r11.Y(r7)
            r0 = r49
            r1 = r50
            r2 = r51
            r32 = r7
            r8 = r33
            r6 = r37
            r4 = r39
            r13 = r41
            r10 = r44
            r7 = r46
            r5 = 2
            goto Lbf
        L366:
            p042bi.o.z()
            r0 = 0
            throw r0
        L36b:
            r7 = r32
            r10 = 0
            r11.Y(r10)
            r11.Y(r7)
        L374:
            z0.S0 r0 = r11.a0()
            if (r0 == 0) goto L389
            Sb.w2 r1 = new Sb.w2
            r2 = r49
            r3 = r50
            r4 = r51
            r5 = r53
            r1.<init>(r2, r3, r4, r5)
            r0.f85921d = r1
        L389:
            return
    }
}
