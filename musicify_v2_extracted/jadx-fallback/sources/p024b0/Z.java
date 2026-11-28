package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Z {
    public static final void a(p251m0.q r4, boolean r5, H0.h r6, p506z0.InterfaceC6988n r7, int r8) {
            r0 = -1442752422(0xffffffffaa01585a, float:-1.1488155E-13)
            z0.q r7 = r7.i(r0)
            r0 = r8 & 6
            if (r0 != 0) goto L16
            boolean r0 = r7.C(r4)
            if (r0 == 0) goto L13
            r0 = 4
            goto L14
        L13:
            r0 = 2
        L14:
            r0 = r0 | r8
            goto L17
        L16:
            r0 = r8
        L17:
            r1 = r8 & 48
            if (r1 != 0) goto L27
            boolean r1 = r7.c(r5)
            if (r1 == 0) goto L24
            r1 = 32
            goto L26
        L24:
            r1 = 16
        L26:
            r0 = r0 | r1
        L27:
            r1 = r8 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L37
            boolean r1 = r7.C(r6)
            if (r1 == 0) goto L34
            r1 = 256(0x100, float:3.59E-43)
            goto L36
        L34:
            r1 = 128(0x80, float:1.8E-43)
        L36:
            r0 = r0 | r1
        L37:
            r1 = r0 & 147(0x93, float:2.06E-43)
            r2 = 146(0x92, float:2.05E-43)
            r3 = 0
            if (r1 == r2) goto L40
            r1 = 1
            goto L41
        L40:
            r1 = r3
        L41:
            r2 = r0 & 1
            boolean r1 = r7.s(r2, r1)
            if (r1 == 0) goto L8e
            r1 = -1299459355(0xffffffffb28bd2e5, float:-1.6277633E-8)
            r7.P(r1)
            if (r5 == 0) goto L78
            r1 = -1299415211(0xffffffffb28c7f55, float:-1.6356049E-8)
            r7.P(r1)
            boolean r1 = r7.C(r4)
            java.lang.Object r2 = r7.A()
            if (r1 != 0) goto L65
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r1) goto L6e
        L65:
            b0.Y r2 = new b0.Y
            r1 = 0
            r2.<init>(r4, r1)
            r7.t(r2)
        L6e:
            oi.p r2 = (p308oi.p) r2
            O0.i r1 = p153h0.i.a(r2)
            r7.Y(r3)
            goto L83
        L78:
            r1 = -1298836224(0xffffffffb2955500, float:-1.7384536E-8)
            r7.P(r1)
            r7.Y(r3)
            O0.i$a r1 = O0.i.a.f14365a
        L83:
            int r0 = r0 >> 3
            r0 = r0 & 112(0x70, float:1.57E-43)
            p132g0.u.b(r1, r6, r7, r0)
            r7.Y(r3)
            goto L91
        L8e:
            r7.I()
        L91:
            z0.S0 r7 = r7.a0()
            if (r7 == 0) goto L9e
            b0.W r0 = new b0.W
            r0.<init>(r4, r5, r6, r8)
            r7.f85921d = r0
        L9e:
            return
    }

    public static final void b(p311p0.p0 r8, H0.h r9, p506z0.InterfaceC6988n r10, int r11) {
            r0 = 1533506138(0x5b67725a, float:6.514645E16)
            z0.q r10 = r10.i(r0)
            r0 = r11 & 6
            if (r0 != 0) goto L16
            boolean r0 = r10.C(r8)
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
            r3 = 0
            if (r1 == r2) goto L30
            r1 = 1
            goto L31
        L30:
            r1 = r3
        L31:
            r2 = r0 & 1
            boolean r1 = r10.s(r2, r1)
            if (r1 == 0) goto L71
            r1 = -885604480(0xffffffffcb36bf80, float:-1.1976576E7)
            r10.P(r1)
            boolean r1 = r8.k()
            if (r1 != 0) goto L48
            O0.i$a r1 = O0.i.a.f14365a
            goto L68
        L48:
            p0.h0 r1 = new p0.h0
            r2 = 0
            r1.<init>(r8, r2)
            O0.i r1 = p153h0.i.a(r1)
            h0.q r4 = r8.f67681z
            p0.i0 r5 = new p0.i0
            r5.<init>(r8, r2)
            p0.j0 r6 = new p0.j0
            r6.<init>(r8, r2)
            bb.a r2 = new bb.a
            r7 = 5
            r2.<init>(r8, r7)
            O0.i r1 = p153h0.m.a(r1, r4, r5, r6, r2)
        L68:
            r0 = r0 & 112(0x70, float:1.57E-43)
            p132g0.u.b(r1, r9, r10, r0)
            r10.Y(r3)
            goto L74
        L71:
            r10.I()
        L74:
            z0.S0 r10 = r10.a0()
            if (r10 == 0) goto L81
            b0.X r0 = new b0.X
            r0.<init>(r8, r9, r11)
            r10.f85921d = r0
        L81:
            return
    }
}
