package p311p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c0 {
    public static final void a(O0.i r7, H0.h r8, p506z0.InterfaceC6988n r9, int r10) {
            r0 = -1854833411(0xffffffff91717cfd, float:-1.9050063E-28)
            z0.q r9 = r9.i(r0)
            boolean r0 = r9.O(r7)
            if (r0 == 0) goto Lf
            r0 = 4
            goto L10
        Lf:
            r0 = 2
        L10:
            r0 = r0 | r10
            r1 = r0 & 19
            r2 = 18
            r3 = 1
            if (r1 == r2) goto L1a
            r1 = r3
            goto L1b
        L1a:
            r1 = 0
        L1b:
            r0 = r0 & r3
            boolean r0 = r9.s(r0, r1)
            if (r0 == 0) goto L76
            java.lang.Object r0 = r9.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r1) goto L2f
            p0.b0 r0 = p311p0.C5619b0.f67579a
            r9.t(r0)
        L2f:
            m1.a0 r0 = (p252m1.InterfaceC5434a0) r0
            long r1 = r9.f86140T
            int r1 = java.lang.Long.hashCode(r1)
            z0.J0 r2 = r9.T()
            O0.i r4 = O0.h.c(r7, r9)
            o1.g$a r5 = p291o1.InterfaceC5563g.f66765I
            r5.getClass()
            o1.E$a r5 = p291o1.InterfaceC5563g.a.f66767b
            r9.G()
            boolean r6 = r9.f86139S
            if (r6 == 0) goto L51
            r9.H(r5)
            goto L54
        L51:
            r9.r()
        L54:
            o1.g$a$c r5 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r0, r5, r9)
            o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r2, r0, r9)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            o1.g$a$b r1 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r9, r0, r1)
            o1.g$a$a r0 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r9, r0)
            o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r4, r0, r9)
            r0 = 6
            I.B0.g(r0, r8, r9, r3)
            goto L79
        L76:
            r9.I()
        L79:
            z0.S0 r9 = r9.a0()
            if (r9 == 0) goto L87
            com.apple.android.music.library3.i r0 = new com.apple.android.music.library3.i
            r1 = 2
            r0.<init>(r7, r8, r10, r1)
            r9.f85921d = r0
        L87:
            return
    }
}
