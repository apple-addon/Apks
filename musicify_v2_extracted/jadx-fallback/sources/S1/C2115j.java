package S1;

/* JADX INFO: renamed from: S1.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2115j {
    public static final void a(p308oi.a r16, S1.H r17, H0.h r18, p506z0.InterfaceC6988n r19, int r20) {
            r1 = r16
            r2 = r17
            r7 = r18
            r8 = r20
            r0 = 826668973(0x3145f7ad, float:2.880806E-9)
            r3 = r19
            z0.q r9 = r3.i(r0)
            r0 = r8 & 6
            if (r0 != 0) goto L20
            boolean r0 = r9.C(r1)
            if (r0 == 0) goto L1d
            r0 = 4
            goto L1e
        L1d:
            r0 = 2
        L1e:
            r0 = r0 | r8
            goto L21
        L20:
            r0 = r8
        L21:
            r3 = r8 & 48
            if (r3 != 0) goto L31
            boolean r3 = r9.O(r2)
            if (r3 == 0) goto L2e
            r3 = 32
            goto L30
        L2e:
            r3 = 16
        L30:
            r0 = r0 | r3
        L31:
            r12 = r0
            r0 = r12 & 147(0x93, float:2.06E-43)
            r13 = 1
            r3 = 146(0x92, float:2.05E-43)
            r14 = 0
            if (r0 == r3) goto L3c
            r0 = r13
            goto L3d
        L3c:
            r0 = r14
        L3d:
            r3 = r12 & 1
            boolean r0 = r9.s(r3, r0)
            if (r0 == 0) goto L108
            z0.E1 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29976f
            java.lang.Object r0 = r9.y(r0)
            r3 = r0
            android.view.View r3 = (android.view.View) r3
            z0.E1 r0 = p312p1.C5675o0.f67966h
            java.lang.Object r0 = r9.y(r0)
            r5 = r0
            O1.c r5 = (O1.c) r5
            z0.E1 r0 = p312p1.C5675o0.f67971n
            java.lang.Object r0 = r9.y(r0)
            r4 = r0
            O1.n r4 = (O1.n) r4
            z0.q$b r15 = r9.L()
            z0.t0 r0 = C4.f.j(r7, r9)
            java.lang.Object[] r6 = new java.lang.Object[r14]
            java.lang.Object r14 = r9.A()
            z0.n$a$a r11 = p506z0.InterfaceC6988n.a.f86081a
            if (r14 != r11) goto L77
            S1.g r14 = S1.C2112g.f19048a
            r9.t(r14)
        L77:
            oi.a r14 = (p308oi.a) r14
            r10 = 48
            java.lang.Object r6 = L0.d.d(r6, r14, r9, r10)
            java.util.UUID r6 = (java.util.UUID) r6
            boolean r10 = r9.O(r3)
            boolean r14 = r9.O(r5)
            r10 = r10 | r14
            java.lang.Object r14 = r9.A()
            if (r10 != 0) goto L92
            if (r14 != r11) goto Lb8
        L92:
            r10 = r0
            S1.J r0 = new S1.J
            r0.<init>(r1, r2, r3, r4, r5, r6)
            S1.f r3 = new S1.f
            r3.<init>(r10)
            H0.h r5 = new H0.h
            r6 = 346960332(0x14ae31cc, float:1.7589151E-26)
            r5.<init>(r6, r3, r13)
            S1.G r3 = r0.f18992g
            r3.setParentCompositionContext(r15)
            z0.C0 r6 = r3.l
            r6.setValue(r5)
            r3.f18976L = r13
            r3.c()
            r9.t(r0)
            r14 = r0
        Lb8:
            S1.J r14 = (S1.J) r14
            boolean r0 = r9.C(r14)
            java.lang.Object r3 = r9.A()
            if (r0 != 0) goto Lc6
            if (r3 != r11) goto Lce
        Lc6:
            S1.b r3 = new S1.b
            r3.<init>(r14)
            r9.t(r3)
        Lce:
            oi.l r3 = (p308oi.l) r3
            p506z0.V.c(r14, r3, r9)
            boolean r0 = r9.C(r14)
            r3 = r12 & 14
            r5 = 4
            if (r3 != r5) goto Lde
            r3 = r13
            goto Ldf
        Lde:
            r3 = 0
        Ldf:
            r0 = r0 | r3
            r3 = r12 & 112(0x70, float:1.57E-43)
            r5 = 32
            if (r3 != r5) goto Le7
            goto Le8
        Le7:
            r13 = 0
        Le8:
            r0 = r0 | r13
            int r3 = r4.ordinal()
            boolean r3 = r9.e(r3)
            r0 = r0 | r3
            java.lang.Object r3 = r9.A()
            if (r0 != 0) goto Lfa
            if (r3 != r11) goto L102
        Lfa:
            S1.c r3 = new S1.c
            r3.<init>(r14, r1, r2, r4)
            r9.t(r3)
        L102:
            oi.a r3 = (p308oi.a) r3
            r9.D(r3)
            goto L10b
        L108:
            r9.I()
        L10b:
            z0.S0 r0 = r9.a0()
            if (r0 == 0) goto L118
            S1.d r3 = new S1.d
            r3.<init>(r1, r2, r7, r8)
            r0.f85921d = r3
        L118:
            return
    }

    public static final void b(O0.i r8, p308oi.p r9, p506z0.InterfaceC6988n r10, int r11) {
            r0 = 1090521195(0x4100086b, float:8.002055)
            z0.q r10 = r10.i(r0)
            r0 = r11 & 6
            if (r0 != 0) goto L16
            boolean r0 = r10.O(r8)
            if (r0 == 0) goto L13
            r0 = 4
            goto L14
        L13:
            r0 = 2
        L14:
            r0 = r0 | r11
            goto L17
        L16:
            r0 = r11
        L17:
            r1 = r11 & 48
            if (r1 != 0) goto L27
            boolean r1 = r10.C(r9)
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
            if (r1 == r2) goto L30
            r1 = r3
            goto L31
        L30:
            r1 = 0
        L31:
            r2 = r0 & 1
            boolean r1 = r10.s(r2, r1)
            if (r1 == 0) goto La8
            java.lang.Object r1 = r10.A()
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r2) goto L46
            S1.h r1 = S1.C2113h.f19049a
            r10.t(r1)
        L46:
            m1.a0 r1 = (p252m1.InterfaceC5434a0) r1
            int r2 = r0 >> 3
            r2 = r2 & 14
            r2 = r2 | 384(0x180, float:5.38E-43)
            int r0 = r0 << 3
            r0 = r0 & 112(0x70, float:1.57E-43)
            r0 = r0 | r2
            long r4 = r10.f86140T
            int r2 = java.lang.Long.hashCode(r4)
            z0.J0 r4 = r10.T()
            O0.i r5 = O0.h.c(r8, r10)
            o1.g$a r6 = p291o1.InterfaceC5563g.f66765I
            r6.getClass()
            o1.E$a r6 = p291o1.InterfaceC5563g.a.f66767b
            int r0 = r0 << 6
            r0 = r0 & 896(0x380, float:1.256E-42)
            r0 = r0 | 6
            r10.G()
            boolean r7 = r10.f86139S
            if (r7 == 0) goto L79
            r10.H(r6)
            goto L7c
        L79:
            r10.r()
        L7c:
            o1.g$a$c r6 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r1, r6, r10)
            o1.g$a$e r1 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r4, r1, r10)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            o1.g$a$b r2 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r10, r1, r2)
            o1.g$a$a r1 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r10, r1)
            o1.g$a$d r1 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r5, r1, r10)
            int r0 = r0 >> 6
            r0 = r0 & 14
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r9.invoke(r10, r0)
            r10.Y(r3)
            goto Lab
        La8:
            r10.I()
        Lab:
            z0.S0 r10 = r10.a0()
            if (r10 == 0) goto Lb8
            S1.i r0 = new S1.i
            r0.<init>(r8, r9, r11)
            r10.f85921d = r0
        Lb8:
            return
    }
}
