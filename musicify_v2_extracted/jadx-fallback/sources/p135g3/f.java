package p135g3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {
    public static final void a(X2.s r8, p135g3.C4987a r9, H0.h r10, p506z0.InterfaceC6988n r11, int r12, int r13) {
            r0 = 227045628(0xd8870fc, float:8.408847E-31)
            z0.q r11 = r11.i(r0)
            r0 = r13 & 1
            if (r0 == 0) goto Le
            r1 = r12 | 6
            goto L18
        Le:
            boolean r1 = r11.O(r8)
            if (r1 == 0) goto L16
            r1 = 4
            goto L17
        L16:
            r1 = 2
        L17:
            r1 = r1 | r12
        L18:
            r2 = r13 & 2
            if (r2 == 0) goto L1f
            r1 = r1 | 48
            goto L2b
        L1f:
            boolean r3 = r11.O(r9)
            if (r3 == 0) goto L28
            r3 = 32
            goto L2a
        L28:
            r3 = 16
        L2a:
            r1 = r1 | r3
        L2b:
            r1 = r1 & 147(0x93, float:2.06E-43)
            r3 = 146(0x92, float:2.05E-43)
            if (r1 != r3) goto L3e
            boolean r1 = r11.j()
            if (r1 != 0) goto L38
            goto L3e
        L38:
            r11.I()
        L3b:
            r3 = r8
            r4 = r9
            goto La6
        L3e:
            if (r0 == 0) goto L42
            X2.s$a r8 = X2.s.a.f25535a
        L42:
            if (r2 == 0) goto L46
            g3.a r9 = p135g3.C4987a.f58546c
        L46:
            r0 = 1849434622(0x6e3c21fe, float:1.4556069E28)
            r11.z(r0)
            java.lang.Object r0 = r11.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r1) goto L59
            g3.e r0 = p135g3.C4991e.f58562a
            r11.t(r0)
        L59:
            vi.g r0 = (p445vi.g) r0
            r1 = 0
            r11.Y(r1)
            oi.a r0 = (p308oi.a) r0
            r2 = -683746039(0xffffffffd73edd09, float:-2.0985655E14)
            r11.z(r2)
            r2 = -548224868(0xffffffffdf52c09c, float:-1.518631E19)
            r11.z(r2)
            p.b r2 = r11.f86142a
            boolean r2 = r2 instanceof X2.C2700b
            if (r2 == 0) goto Lb7
            r11.l()
            boolean r2 = r11.f86139S
            if (r2 == 0) goto L7e
            r11.H(r0)
            goto L81
        L7e:
            r11.r()
        L81:
            g3.b r0 = new g3.b
            r2 = 0
            r0.<init>(r2)
            p506z0.H1.c(r8, r0, r11)
            g3.c r0 = new g3.c
            r2 = 0
            r0.<init>(r2)
            p506z0.H1.c(r9, r0, r11)
            r0 = 6
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r10.invoke(r11, r0)
            r0 = 1
            r11.Y(r0)
            r11.Y(r1)
            r11.Y(r1)
            goto L3b
        La6:
            z0.S0 r8 = r11.a0()
            if (r8 == 0) goto Lb6
            g3.d r2 = new g3.d
            r5 = r10
            r6 = r12
            r7 = r13
            r2.<init>(r3, r4, r5, r6, r7)
            r8.f85921d = r2
        Lb6:
            return
        Lb7:
            Nj.K.g()
            r8 = 0
            throw r8
    }
}
