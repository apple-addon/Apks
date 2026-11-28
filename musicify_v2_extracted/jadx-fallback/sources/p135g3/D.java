package p135g3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D {
    public static final void a(X2.s r3, p506z0.InterfaceC6988n r4, int r5) {
            r0 = 1380468206(0x524845ee, float:2.1504167E11)
            z0.q r4 = r4.i(r0)
            boolean r0 = r4.O(r3)
            r1 = 2
            if (r0 == 0) goto L10
            r0 = 4
            goto L11
        L10:
            r0 = r1
        L11:
            r0 = r0 | r5
            r0 = r0 & 3
            if (r0 != r1) goto L21
            boolean r0 = r4.j()
            if (r0 != 0) goto L1d
            goto L21
        L1d:
            r4.I()
            goto L74
        L21:
            r0 = 1849434622(0x6e3c21fe, float:1.4556069E28)
            r4.z(r0)
            java.lang.Object r0 = r4.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r1) goto L34
            g3.C r0 = p135g3.C.f58544a
            r4.t(r0)
        L34:
            vi.g r0 = (p445vi.g) r0
            r1 = 0
            r4.Y(r1)
            oi.a r0 = (p308oi.a) r0
            r2 = -1115894518(0xffffffffbd7ccd0a, float:-0.061718978)
            r4.z(r2)
            r2 = 1886828752(0x7076b8d0, float:3.0542695E29)
            r4.z(r2)
            p.b r2 = r4.f86142a
            boolean r2 = r2 instanceof X2.C2700b
            if (r2 == 0) goto L83
            r4.l()
            boolean r2 = r4.f86139S
            if (r2 == 0) goto L5e
            X2.t r2 = new X2.t
            r2.<init>(r0)
            r4.H(r2)
            goto L61
        L5e:
            r4.r()
        L61:
            Q7.c r0 = new Q7.c
            r2 = 2
            r0.<init>(r2)
            p506z0.H1.c(r3, r0, r4)
            r0 = 1
            r4.Y(r0)
            r4.Y(r1)
            r4.Y(r1)
        L74:
            z0.S0 r4 = r4.a0()
            if (r4 == 0) goto L82
            com.apple.android.music.library3.N r0 = new com.apple.android.music.library3.N
            r1 = 1
            r0.<init>(r5, r1, r3)
            r4.f85921d = r0
        L82:
            return
        L83:
            Nj.K.g()
            r3 = 0
            throw r3
    }
}
