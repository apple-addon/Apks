package p027b3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class t {
    public static final void a(X2.s r6, int r7, p308oi.l r8, p506z0.InterfaceC6988n r9, int r10) {
            r0 = 1060451148(0x3f35334c, float:0.707814)
            z0.q r9 = r9.i(r0)
            r0 = r10 & 6
            if (r0 != 0) goto L16
            boolean r0 = r9.O(r6)
            if (r0 == 0) goto L13
            r0 = 4
            goto L14
        L13:
            r0 = 2
        L14:
            r0 = r0 | r10
            goto L17
        L16:
            r0 = r10
        L17:
            r1 = r10 & 48
            if (r1 != 0) goto L27
            boolean r1 = r9.e(r7)
            if (r1 == 0) goto L24
            r1 = 32
            goto L26
        L24:
            r1 = 16
        L26:
            r0 = r0 | r1
        L27:
            r1 = r10 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L37
            boolean r1 = r9.C(r8)
            if (r1 == 0) goto L34
            r1 = 256(0x100, float:3.59E-43)
            goto L36
        L34:
            r1 = 128(0x80, float:1.8E-43)
        L36:
            r0 = r0 | r1
        L37:
            r0 = r0 & 147(0x93, float:2.06E-43)
            r1 = 146(0x92, float:2.05E-43)
            if (r0 != r1) goto L49
            boolean r0 = r9.j()
            if (r0 != 0) goto L44
            goto L49
        L44:
            r9.I()
            goto Ld1
        L49:
            r9.z0()
            r0 = r10 & 1
            if (r0 == 0) goto L5a
            boolean r0 = r9.g0()
            if (r0 == 0) goto L57
            goto L5a
        L57:
            r9.I()
        L5a:
            r9.Z()
            java.lang.Object r0 = r9.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r1) goto L6a
            b3.o r0 = p027b3.o.f35023a
            r9.t(r0)
        L6a:
            vi.g r0 = (p445vi.g) r0
            oi.a r0 = (p308oi.a) r0
            g3.a r1 = new g3.a
            r2 = 1
            r1.<init>(r7, r2)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            b3.s r4 = new b3.s
            r4.<init>(r3)
            r8.invoke(r4)
            b3.i r4 = new b3.i
            r5 = 0
            r4.<init>(r3, r5, r1)
            H0.h r1 = new H0.h
            r3 = -1119459778(0xffffffffbd46663e, float:-0.04843735)
            r1.<init>(r3, r4, r2)
            r3 = -683746039(0xffffffffd73edd09, float:-2.0985655E14)
            r9.z(r3)
            r3 = -548224868(0xffffffffdf52c09c, float:-1.518631E19)
            r9.z(r3)
            p.b r3 = r9.f86142a
            boolean r3 = r3 instanceof X2.C2700b
            if (r3 == 0) goto Ldf
            r9.l()
            boolean r3 = r9.f86139S
            if (r3 == 0) goto Lac
            r9.H(r0)
            goto Laf
        Lac:
            r9.r()
        Laf:
            b3.m r0 = new b3.m
            r3 = 0
            r0.<init>(r3)
            p506z0.H1.c(r6, r0, r9)
            g3.a$a r0 = new g3.a$a
            r0.<init>(r7)
            L1.b r3 = new L1.b
            r4 = 2
            r3.<init>(r4)
            p506z0.H1.c(r0, r3, r9)
            r0 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            r1.invoke(r9, r3)
            F9.k.g(r9, r2, r0, r0)
        Ld1:
            z0.S0 r9 = r9.a0()
            if (r9 == 0) goto Lde
            b3.n r0 = new b3.n
            r0.<init>(r6, r7, r8, r10)
            r9.f85921d = r0
        Lde:
            return
        Ldf:
            Nj.K.g()
            r6 = 0
            throw r6
    }

    public static final void b(long r6, p135g3.C4987a r8, H0.h r9, p506z0.InterfaceC6988n r10, int r11) {
            r0 = 1266032519(0x4b761f87, float:1.6129927E7)
            z0.q r10 = r10.i(r0)
            boolean r0 = r10.f(r6)
            if (r0 == 0) goto Lf
            r0 = 4
            goto L10
        Lf:
            r0 = 2
        L10:
            r0 = r0 | r11
            boolean r1 = r10.O(r8)
            if (r1 == 0) goto L1a
            r1 = 32
            goto L1c
        L1a:
            r1 = 16
        L1c:
            r0 = r0 | r1
            r0 = r0 & 147(0x93, float:2.06E-43)
            r1 = 146(0x92, float:2.05E-43)
            if (r0 != r1) goto L2e
            boolean r0 = r10.j()
            if (r0 != 0) goto L2a
            goto L2e
        L2a:
            r10.I()
            goto L95
        L2e:
            java.lang.Long r0 = java.lang.Long.valueOf(r6)
            r1 = 1181514974(0x466c7cde, float:15135.217)
            r10.F(r1, r0)
            java.lang.Object r0 = r10.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r1) goto L45
            b3.p r0 = p027b3.p.f35024a
            r10.t(r0)
        L45:
            vi.g r0 = (p445vi.g) r0
            oi.a r0 = (p308oi.a) r0
            r1 = -683746039(0xffffffffd73edd09, float:-2.0985655E14)
            r10.z(r1)
            r1 = -548224868(0xffffffffdf52c09c, float:-1.518631E19)
            r10.z(r1)
            p.b r1 = r10.f86142a
            boolean r1 = r1 instanceof X2.C2700b
            if (r1 == 0) goto La7
            r10.l()
            boolean r1 = r10.f86139S
            if (r1 == 0) goto L66
            r10.H(r0)
            goto L69
        L66:
            r10.r()
        L69:
            java.lang.Long r0 = java.lang.Long.valueOf(r6)
            L0.t r1 = new L0.t
            r2 = 2
            r1.<init>(r2)
            p506z0.H1.c(r0, r1, r10)
            b3.k r0 = new b3.k
            r1 = 0
            r0.<init>(r1)
            p506z0.H1.c(r8, r0, r10)
            r0 = 6
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r9.invoke(r10, r0)
            r0 = 1
            r10.Y(r0)
            r0 = 0
            r10.Y(r0)
            r10.Y(r0)
            r10.Y(r0)
        L95:
            z0.S0 r10 = r10.a0()
            if (r10 == 0) goto La6
            b3.l r0 = new b3.l
            r1 = r6
            r3 = r8
            r4 = r9
            r5 = r11
            r0.<init>(r1, r3, r4, r5)
            r10.f85921d = r0
        La6:
            return
        La7:
            Nj.K.g()
            r6 = 0
            throw r6
    }
}
