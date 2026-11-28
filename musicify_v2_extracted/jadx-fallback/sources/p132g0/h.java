package p132g0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h {
    public static final void a(O0.i r3, H0.h r4, p506z0.InterfaceC6988n r5, int r6) {
            r0 = 2064964257(0x7b14daa1, float:7.7289426E35)
            z0.q r5 = r5.i(r0)
            r0 = r6 & 6
            if (r0 != 0) goto L16
            boolean r0 = r5.O(r3)
            if (r0 == 0) goto L13
            r0 = 4
            goto L14
        L13:
            r0 = 2
        L14:
            r0 = r0 | r6
            goto L17
        L16:
            r0 = r6
        L17:
            r1 = r6 & 48
            if (r1 != 0) goto L27
            boolean r1 = r5.C(r4)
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
            if (r1 == r2) goto L2f
            r1 = 1
            goto L30
        L2f:
            r1 = 0
        L30:
            r2 = r0 & 1
            boolean r1 = r5.s(r2, r1)
            if (r1 == 0) goto L45
            r1 = r0 & 14
            r1 = r1 | 48
            int r0 = r0 << 3
            r0 = r0 & 896(0x380, float:1.256E-42)
            r0 = r0 | r1
            b(r3, r4, r5, r0)
            goto L48
        L45:
            r5.I()
        L48:
            z0.S0 r5 = r5.a0()
            if (r5 == 0) goto L56
            K.N r0 = new K.N
            r1 = 1
            r0.<init>(r3, r4, r6, r1)
            r5.f85921d = r0
        L56:
            return
    }

    public static final void b(O0.i r6, H0.h r7, p506z0.InterfaceC6988n r8, int r9) {
            r0 = 771959668(0x2e032b74, float:2.9824546E-11)
            z0.q r8 = r8.i(r0)
            r0 = r9 & 6
            if (r0 != 0) goto L16
            boolean r0 = r8.O(r6)
            if (r0 == 0) goto L13
            r0 = 4
            goto L14
        L13:
            r0 = 2
        L14:
            r0 = r0 | r9
            goto L17
        L16:
            r0 = r9
        L17:
            r1 = r9 & 48
            r2 = 0
            if (r1 != 0) goto L28
            boolean r1 = r8.C(r2)
            if (r1 == 0) goto L25
            r1 = 32
            goto L27
        L25:
            r1 = 16
        L27:
            r0 = r0 | r1
        L28:
            r1 = r9 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L38
            boolean r1 = r8.C(r7)
            if (r1 == 0) goto L35
            r1 = 256(0x100, float:3.59E-43)
            goto L37
        L35:
            r1 = 128(0x80, float:1.8E-43)
        L37:
            r0 = r0 | r1
        L38:
            r1 = r0 & 147(0x93, float:2.06E-43)
            r3 = 1
            r4 = 146(0x92, float:2.05E-43)
            r5 = 0
            if (r1 == r4) goto L42
            r1 = r3
            goto L43
        L42:
            r1 = r5
        L43:
            r0 = r0 & r3
            boolean r0 = r8.s(r0, r1)
            if (r0 == 0) goto L8c
            java.lang.Object r0 = r8.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r1) goto L5d
            z0.v0 r0 = p506z0.C7004v0.f86196a
            z0.C0 r4 = new z0.C0
            r4.<init>(r2, r0)
            r8.t(r4)
            r0 = r4
        L5d:
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            java.lang.Object r2 = r8.A()
            if (r2 != r1) goto L6e
            g0.d r2 = new g0.d
            r1 = 0
            r2.<init>(r0, r1)
            r8.t(r2)
        L6e:
            oi.a r2 = (p308oi.a) r2
            g0.b r1 = c(r2, r8, r5)
            z0.T r2 = p172i0.j.f59407b
            z0.P0 r1 = r2.b(r1)
            g0.e r2 = new g0.e
            r2.<init>(r6, r0, r7)
            r0 = -291176396(0xffffffffeea50034, float:-2.5532636E28)
            H0.h r0 = H0.i.c(r0, r3, r2, r8)
            r2 = 56
            p506z0.F.a(r1, r0, r8, r2)
            goto L8f
        L8c:
            r8.I()
        L8f:
            z0.S0 r8 = r8.a0()
            if (r8 == 0) goto L9c
            g0.f r0 = new g0.f
            r0.<init>(r6, r7, r9)
            r8.f85921d = r0
        L9c:
            return
    }

    public static final p132g0.C4984b c(p308oi.a r3, p506z0.InterfaceC6988n r4, int r5) {
            z0.E1 r5 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29976f
            java.lang.Object r5 = r4.y(r5)
            android.view.View r5 = (android.view.View) r5
            boolean r0 = r4.O(r5)
            java.lang.Object r1 = r4.A()
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != 0) goto L16
            if (r1 != r2) goto L1f
        L16:
            g0.b r1 = new g0.b
            r0 = 0
            r1.<init>(r5, r0, r3)
            r4.t(r1)
        L1f:
            g0.b r1 = (p132g0.C4984b) r1
            boolean r3 = r4.C(r1)
            java.lang.Object r5 = r4.A()
            if (r3 != 0) goto L2d
            if (r5 != r2) goto L36
        L2d:
            Ck.k0 r5 = new Ck.k0
            r3 = 6
            r5.<init>(r1, r3)
            r4.t(r5)
        L36:
            oi.l r5 = (p308oi.l) r5
            p506z0.V.c(r1, r5, r4)
            return r1
    }
}
