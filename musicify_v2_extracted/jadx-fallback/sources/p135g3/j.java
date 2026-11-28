package p135g3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {
    public static final void a(X2.s r9, int r10, int r11, H0.h r12, p506z0.InterfaceC6988n r13, int r14, int r15) {
            r0 = -474572032(0xffffffffe3b69b00, float:-6.7369527E21)
            z0.q r13 = r13.i(r0)
            r0 = r15 & 1
            if (r0 == 0) goto Le
            r1 = r14 | 6
            goto L18
        Le:
            boolean r1 = r13.O(r9)
            if (r1 == 0) goto L16
            r1 = 4
            goto L17
        L16:
            r1 = 2
        L17:
            r1 = r1 | r14
        L18:
            r2 = r15 & 2
            if (r2 == 0) goto L1f
            r1 = r1 | 48
            goto L2b
        L1f:
            boolean r3 = r13.e(r10)
            if (r3 == 0) goto L28
            r3 = 32
            goto L2a
        L28:
            r3 = 16
        L2a:
            r1 = r1 | r3
        L2b:
            r3 = r15 & 4
            if (r3 == 0) goto L32
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L3e
        L32:
            boolean r4 = r13.e(r11)
            if (r4 == 0) goto L3b
            r4 = 256(0x100, float:3.59E-43)
            goto L3d
        L3b:
            r4 = 128(0x80, float:1.8E-43)
        L3d:
            r1 = r1 | r4
        L3e:
            r1 = r1 & 1171(0x493, float:1.641E-42)
            r4 = 1170(0x492, float:1.64E-42)
            if (r1 != r4) goto L53
            boolean r1 = r13.j()
            if (r1 != 0) goto L4b
            goto L53
        L4b:
            r13.I()
        L4e:
            r3 = r9
            r4 = r10
            r5 = r11
            goto Ld5
        L53:
            if (r0 == 0) goto L57
            X2.s$a r9 = X2.s.a.f25535a
        L57:
            r0 = 0
            if (r2 == 0) goto L5b
            r10 = r0
        L5b:
            if (r3 == 0) goto L5e
            r11 = r0
        L5e:
            r1 = 1849434622(0x6e3c21fe, float:1.4556069E28)
            r13.z(r1)
            java.lang.Object r1 = r13.A()
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r2) goto L71
            g3.i r1 = p135g3.i.f58569a
            r13.t(r1)
        L71:
            vi.g r1 = (p445vi.g) r1
            r13.Y(r0)
            oi.a r1 = (p308oi.a) r1
            r2 = -683746039(0xffffffffd73edd09, float:-2.0985655E14)
            r13.z(r2)
            r2 = -548224868(0xffffffffdf52c09c, float:-1.518631E19)
            r13.z(r2)
            p.b r2 = r13.f86142a
            boolean r2 = r2 instanceof X2.C2700b
            if (r2 == 0) goto Le6
            r13.l()
            boolean r2 = r13.f86139S
            if (r2 == 0) goto L95
            r13.H(r1)
            goto L98
        L95:
            r13.r()
        L98:
            Ck.B r1 = new Ck.B
            r2 = 1
            r1.<init>(r2)
            p506z0.H1.c(r9, r1, r13)
            g3.a$a r1 = new g3.a$a
            r1.<init>(r11)
            Z2.v0 r2 = new Z2.v0
            r3 = 1
            r4 = 0
            r2.<init>(r3, r4)
            p506z0.H1.c(r1, r2, r13)
            g3.a$b r1 = new g3.a$b
            r1.<init>(r10)
            g3.g r2 = new g3.g
            r3 = 0
            r2.<init>(r3)
            p506z0.H1.c(r1, r2, r13)
            g3.l r1 = p135g3.l.f58570a
            r2 = 54
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r12.invoke(r1, r13, r2)
            r1 = 1
            r13.Y(r1)
            r13.Y(r0)
            r13.Y(r0)
            goto L4e
        Ld5:
            z0.S0 r9 = r13.a0()
            if (r9 == 0) goto Le5
            g3.h r2 = new g3.h
            r6 = r12
            r7 = r14
            r8 = r15
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r9.f85921d = r2
        Le5:
            return
        Le6:
            Nj.K.g()
            r9 = 0
            throw r9
    }
}
