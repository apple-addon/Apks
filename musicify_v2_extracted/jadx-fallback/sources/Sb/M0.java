package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class M0 {
    public static final void a(long r9, p506z0.InterfaceC6988n r11, int r12) {
            r0 = 751196849(0x2cc65ab1, float:5.6375672E-12)
            z0.q r6 = r11.i(r0)
            boolean r11 = r6.f(r9)
            r0 = 2
            r1 = 4
            if (r11 == 0) goto L11
            r11 = r1
            goto L12
        L11:
            r11 = r0
        L12:
            r11 = r11 | r12
            r2 = r11 & 3
            if (r2 != r0) goto L22
            boolean r0 = r6.j()
            if (r0 != 0) goto L1e
            goto L22
        L1e:
            r6.I()
            goto L87
        L22:
            O0.i$a r0 = O0.i.a.f14365a
            float r2 = Sb.J0.f19583a
            O0.i r2 = S.C2062f1.n(r0, r2)
            r0 = -431721374(0xffffffffe6447462, float:-2.3193268E23)
            r6.P(r0)
            java.lang.Object r0 = r6.A()
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r3) goto L41
            Q7.b r0 = new Q7.b
            r4 = 2
            r0.<init>(r4)
            r6.t(r0)
        L41:
            oi.l r0 = (p308oi.l) r0
            r4 = 0
            r5 = -431714255(0xffffffffe6449031, float:-2.3206092E23)
            java.lang.Object r5 = J3.C.d(r5, r6, r4)
            if (r5 != r3) goto L56
            Sa.T r5 = new Sa.T
            r7 = 1
            r5.<init>(r7)
            r6.t(r5)
        L56:
            oi.l r5 = (p308oi.l) r5
            r6.Y(r4)
            r7 = -431719324(0xffffffffe6447c64, float:-2.319696E23)
            r6.P(r7)
            r11 = r11 & 14
            if (r11 != r1) goto L67
            r11 = 1
            goto L68
        L67:
            r11 = r4
        L68:
            java.lang.Object r1 = r6.A()
            if (r11 != 0) goto L70
            if (r1 != r3) goto L78
        L70:
            Sb.K0 r1 = new Sb.K0
            r1.<init>(r9)
            r6.t(r1)
        L78:
            oi.l r1 = (p308oi.l) r1
            r6.Y(r4)
            r8 = 4
            r3 = 0
            r7 = 3126(0xc36, float:4.38E-42)
            r4 = r5
            r5 = r1
            r1 = r0
            R1.e.a(r1, r2, r3, r4, r5, r6, r7, r8)
        L87:
            z0.S0 r11 = r6.a0()
            if (r11 == 0) goto L94
            Sb.L0 r0 = new Sb.L0
            r0.<init>(r9, r12)
            r11.f85921d = r0
        L94:
            return
    }
}
