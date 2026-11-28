package p132g0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u {
    public static final void a(O0.i r11, H0.h r12, p506z0.InterfaceC6988n r13, int r14) {
            r0 = 0
            r2 = 790527681(0x2f1e7ec1, float:1.4415048E-10)
            z0.q r6 = r13.i(r2)
            r2 = 6
            r4 = r14 & 6
            r5 = 2
            if (r4 != 0) goto L19
            boolean r4 = r6.O(r11)
            if (r4 == 0) goto L16
            r4 = 4
            goto L17
        L16:
            r4 = r5
        L17:
            r4 = r4 | r14
            goto L1a
        L19:
            r4 = r14
        L1a:
            r7 = r14 & 48
            if (r7 != 0) goto L2a
            boolean r7 = r6.C(r12)
            if (r7 == 0) goto L27
            r7 = 32
            goto L29
        L27:
            r7 = 16
        L29:
            r4 = r4 | r7
        L2a:
            r7 = r4 & 19
            r8 = 18
            r9 = 1
            if (r7 == r8) goto L33
            r7 = r9
            goto L34
        L33:
            r7 = r0
        L34:
            r4 = r4 & r9
            boolean r4 = r6.s(r4, r7)
            if (r4 == 0) goto L94
            java.lang.Object r4 = r6.A()
            z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
            if (r4 != r7) goto L4f
            z0.v0 r4 = p506z0.C7004v0.f86196a
            z0.C0 r8 = new z0.C0
            r10 = 0
            r8.<init>(r10, r4)
            r6.t(r8)
            r4 = r8
        L4f:
            z0.t0 r4 = (p506z0.InterfaceC7000t0) r4
            java.lang.Object r8 = r6.A()
            if (r8 != r7) goto L5f
            g0.s r8 = new g0.s
            r8.<init>(r4, r0)
            r6.t(r8)
        L5f:
            oi.a r8 = (p308oi.a) r8
            S1.T r0 = p132g0.o.f58430a
            H0.h r0 = p132g0.k.f58420b
            i0.c r0 = p172i0.g.b(r0, r6, r2)
            g0.b r2 = p132g0.h.c(r8, r6, r5)
            z0.T r5 = p172i0.j.f59407b
            z0.P0 r2 = r5.b(r2)
            z0.T r5 = p172i0.j.f59406a
            z0.P0 r5 = r5.b(r0)
            z0.P0[] r7 = new p506z0.P0[]{r2, r5}
            r2 = r4
            r4 = r0
            g0.t r0 = new g0.t
            r1 = r11
            r3 = r12
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            r2 = 1070596993(0x3fd00381, float:1.6251069)
            H0.h r0 = H0.i.c(r2, r9, r0, r6)
            r2 = 56
            p506z0.F.b(r7, r0, r6, r2)
            goto L97
        L94:
            r6.I()
        L97:
            z0.S0 r0 = r6.a0()
            if (r0 == 0) goto La4
            cb.b1 r2 = new cb.b1
            r2.<init>(r11, r12, r14)
            r0.f85921d = r2
        La4:
            return
    }

    public static final void b(O0.i r9, H0.h r10, p506z0.InterfaceC6988n r11, int r12) {
            r0 = 155925518(0x94b3c0e, float:2.4463474E-33)
            z0.q r11 = r11.i(r0)
            r0 = r12 & 6
            if (r0 != 0) goto L16
            boolean r0 = r11.O(r9)
            if (r0 == 0) goto L13
            r0 = 4
            goto L14
        L13:
            r0 = 2
        L14:
            r0 = r0 | r12
            goto L17
        L16:
            r0 = r12
        L17:
            r1 = r12 & 48
            if (r1 != 0) goto L27
            boolean r1 = r11.C(r10)
            if (r1 == 0) goto L24
            r1 = 32
            goto L26
        L24:
            r1 = 16
        L26:
            r0 = r0 | r1
        L27:
            r1 = r0 & 19
            r2 = 18
            r3 = 1
            r4 = 0
            if (r1 == r2) goto L31
            r1 = r3
            goto L32
        L31:
            r1 = r4
        L32:
            r2 = r0 & 1
            boolean r1 = r11.s(r2, r1)
            if (r1 == 0) goto Ld9
            z0.T r1 = p172i0.j.f59406a
            java.lang.Object r1 = r11.y(r1)
            if (r1 == 0) goto L44
            r1 = r3
            goto L45
        L44:
            r1 = r4
        L45:
            z0.T r2 = p172i0.j.f59407b
            java.lang.Object r2 = r11.y(r2)
            if (r2 == 0) goto L4f
            r2 = r3
            goto L50
        L4f:
            r2 = r4
        L50:
            if (r1 == 0) goto La8
            if (r2 == 0) goto La8
            r1 = -1977187922(0xffffffff8a2681ae, float:-8.016999E-33)
            r11.P(r1)
            O0.e r1 = O0.c.a.f14339a
            m1.a0 r1 = S.C2076l.d(r1, r3)
            long r5 = r11.f86140T
            int r2 = java.lang.Long.hashCode(r5)
            z0.J0 r5 = r11.T()
            O0.i r6 = O0.h.c(r9, r11)
            o1.g$a r7 = p291o1.InterfaceC5563g.f66765I
            r7.getClass()
            o1.E$a r7 = p291o1.InterfaceC5563g.a.f66767b
            r11.G()
            boolean r8 = r11.f86139S
            if (r8 == 0) goto L80
            r11.H(r7)
            goto L83
        L80:
            r11.r()
        L83:
            o1.g$a$c r7 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r1, r7, r11)
            o1.g$a$e r1 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r5, r1, r11)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            o1.g$a$b r2 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r11, r1, r2)
            o1.g$a$a r1 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r11, r1)
            o1.g$a$d r1 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r6, r1, r11)
            int r0 = r0 >> 3
            r0 = r0 & 14
            G4.C1135c.e(r0, r10, r11, r3, r4)
            goto Ldc
        La8:
            if (r1 == 0) goto Lb9
            r1 = -1976997706(0xffffffff8a2968b6, float:-8.156748E-33)
            r11.P(r1)
            r0 = r0 & 126(0x7e, float:1.77E-43)
            p132g0.h.a(r9, r10, r11, r0)
            r11.Y(r4)
            goto Ldc
        Lb9:
            if (r2 == 0) goto Lca
            r1 = -1976846922(0xffffffff8a2bb5b6, float:-8.2675265E-33)
            r11.P(r1)
            r0 = r0 & 126(0x7e, float:1.77E-43)
            p132g0.o.d(r9, r10, r11, r0)
            r11.Y(r4)
            goto Ldc
        Lca:
            r1 = -1976716505(0xffffffff8a2db327, float:-8.363342E-33)
            r11.P(r1)
            r0 = r0 & 126(0x7e, float:1.77E-43)
            a(r9, r10, r11, r0)
            r11.Y(r4)
            goto Ldc
        Ld9:
            r11.I()
        Ldc:
            z0.S0 r11 = r11.a0()
            if (r11 == 0) goto Lea
            g0.r r0 = new g0.r
            r1 = 0
            r0.<init>(r9, r10, r12, r1)
            r11.f85921d = r0
        Lea:
            return
    }
}
