package p252m1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class L {
    @p020ai.InterfaceC2824d
    public static final void a(O0.i r7, H0.h r8, p252m1.InterfaceC5434a0 r9, p506z0.InterfaceC6988n r10, int r11) {
            r0 = -1663319424(0xffffffff9cdbc280, float:-1.4542481E-21)
            z0.q r10 = r10.i(r0)
            boolean r0 = r10.O(r7)
            if (r0 == 0) goto Lf
            r0 = 4
            goto L10
        Lf:
            r0 = 2
        L10:
            r0 = r0 | r11
            boolean r1 = r10.O(r9)
            if (r1 == 0) goto L1a
            r1 = 256(0x100, float:3.59E-43)
            goto L1c
        L1a:
            r1 = 128(0x80, float:1.8E-43)
        L1c:
            r0 = r0 | r1
            r1 = r0 & 147(0x93, float:2.06E-43)
            r2 = 146(0x92, float:2.05E-43)
            r3 = 1
            if (r1 == r2) goto L26
            r1 = r3
            goto L27
        L26:
            r1 = 0
        L27:
            r0 = r0 & r3
            boolean r0 = r10.s(r0, r1)
            if (r0 == 0) goto L86
            int r0 = r10.K()
            int r0 = java.lang.Integer.hashCode(r0)
            O0.i r1 = O0.h.c(r7, r10)
            z0.J0 r2 = r10.T()
            o1.E$a r4 = p291o1.E.f66464v0
            r10.G()
            boolean r5 = r10.f86139S
            if (r5 == 0) goto L4b
            r10.H(r4)
            goto L4e
        L4b:
            r10.r()
        L4e:
            o1.g$a r4 = p291o1.InterfaceC5563g.f66765I
            r4.getClass()
            o1.g$a$c r4 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r9, r4, r10)
            o1.g$a$e r4 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r2, r4, r10)
            boolean r2 = r10.f86139S
            if (r2 == 0) goto L6e
            kotlin.Unit r2 = kotlin.Unit.f62964a
            oa.u r4 = new oa.u
            m1.H r5 = p252m1.H.f64832a
            r6 = 1
            r4.<init>(r5, r6)
            r10.a(r2, r4)
        L6e:
            o1.g$a$a r2 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r10, r2)
            o1.g$a$d r2 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r1, r2, r10)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            o1.g$a$b r1 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r10, r0, r1)
            r0 = 6
            I.B0.g(r0, r8, r10, r3)
            goto L89
        L86:
            r10.I()
        L89:
            z0.S0 r10 = r10.a0()
            if (r10 == 0) goto L96
            m1.I r0 = new m1.I
            r0.<init>(r7, r8, r9, r11)
            r10.f85921d = r0
        L96:
            return
    }
}
