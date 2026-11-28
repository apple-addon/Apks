package Ub;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class r {
    public static final void a(O0.i r9, p242la.C5370r0 r10, O0.e r11, H0.h r12, p506z0.InterfaceC6988n r13, int r14, int r15) {
            float r0 = p242la.F1.f63542a
            float r1 = p242la.F1.f63543b
            float r2 = p242la.F1.f63544c
            r3 = -1648109034(0xffffffff9dc3da16, float:-5.1841566E-21)
            z0.q r13 = r13.i(r3)
            r3 = r15 & 1
            r4 = 2
            if (r3 == 0) goto L15
            r5 = r14 | 6
            goto L1f
        L15:
            boolean r5 = r13.O(r9)
            if (r5 == 0) goto L1d
            r5 = 4
            goto L1e
        L1d:
            r5 = r4
        L1e:
            r5 = r5 | r14
        L1f:
            boolean r6 = r13.O(r10)
            if (r6 == 0) goto L28
            r6 = 32
            goto L2a
        L28:
            r6 = 16
        L2a:
            r5 = r5 | r6
            r6 = 196608(0x30000, float:2.75506E-40)
            r5 = r5 | r6
            r6 = 599187(0x92493, float:8.3964E-40)
            r5 = r5 & r6
            r6 = 599186(0x92492, float:8.39638E-40)
            if (r5 != r6) goto L44
            boolean r5 = r13.j()
            if (r5 != 0) goto L3e
            goto L44
        L3e:
            r13.I()
        L41:
            r3 = r9
            r5 = r11
            goto Lb9
        L44:
            if (r3 == 0) goto L48
            O0.i$a r9 = O0.i.a.f14365a
        L48:
            O0.e r11 = O0.c.a.f14343e
            a0.g r2 = p003a0.h.a(r2)
            r3 = 3
            O0.i r3 = S.C2062f1.x(r9, r3)
            r5 = 0
            O0.i r0 = S.C2062f1.h(r3, r0, r5, r4)
            O0.i r0 = Kf.f.f(r0, r2)
            long r6 = r10.f64145b
            O0.i r0 = K.C1565w.b(r0, r6, r2)
            float r3 = r10.f64147d
            long r6 = r10.f64146c
            O0.i r0 = K.E.a(r3, r6, r0, r2)
            O0.i r0 = S.O0.h(r0, r1, r5, r4)
            r1 = 0
            m1.a0 r1 = S.C2076l.d(r11, r1)
            long r2 = r13.f86140T
            int r2 = java.lang.Long.hashCode(r2)
            z0.J0 r3 = r13.T()
            O0.i r0 = O0.h.c(r0, r13)
            o1.g$a r4 = p291o1.InterfaceC5563g.f66765I
            r4.getClass()
            o1.E$a r4 = p291o1.InterfaceC5563g.a.f66767b
            r13.G()
            boolean r5 = r13.f86139S
            if (r5 == 0) goto L93
            r13.H(r4)
            goto L96
        L93:
            r13.r()
        L96:
            o1.g$a$c r4 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r1, r4, r13)
            o1.g$a$e r1 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r3, r1, r13)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            o1.g$a$b r2 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r13, r1, r2)
            o1.g$a$a r1 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r13, r1)
            o1.g$a$d r1 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r0, r1, r13)
            r0 = 6
            r1 = 1
            I.B0.g(r0, r12, r13, r1)
            goto L41
        Lb9:
            z0.S0 r9 = r13.a0()
            if (r9 == 0) goto Lca
            Ub.q r2 = new Ub.q
            r4 = r10
            r6 = r12
            r7 = r14
            r8 = r15
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r9.f85921d = r2
        Lca:
            return
    }
}
