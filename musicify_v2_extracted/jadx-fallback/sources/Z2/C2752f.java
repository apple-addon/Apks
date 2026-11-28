package Z2;

/* JADX INFO: renamed from: Z2.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2752f {
    public static final void a(android.widget.RemoteViews r3, X2.s r4, p506z0.InterfaceC6988n r5, int r6) {
            r0 = -647353345(0xffffffffd96a2bff, float:-4.119595E15)
            z0.q r5 = r5.i(r0)
            boolean r0 = r5.C(r3)
            if (r0 == 0) goto Lf
            r0 = 4
            goto L10
        Lf:
            r0 = 2
        L10:
            r0 = r0 | r6
            boolean r1 = r5.O(r4)
            if (r1 == 0) goto L1a
            r1 = 32
            goto L1c
        L1a:
            r1 = 16
        L1c:
            r0 = r0 | r1
            r1 = r0 & 19
            r2 = 18
            if (r1 != r2) goto L2e
            boolean r1 = r5.j()
            if (r1 != 0) goto L2a
            goto L2e
        L2a:
            r5.I()
            goto L3a
        L2e:
            r1 = r0 & 14
            r1 = r1 | 3120(0xc30, float:4.372E-42)
            int r0 = r0 << 3
            r0 = r0 & 896(0x380, float:1.256E-42)
            r0 = r0 | r1
            b(r3, r4, r5, r0)
        L3a:
            z0.S0 r5 = r5.a0()
            if (r5 == 0) goto L48
            Z2.d r0 = new Z2.d
            r1 = 0
            r0.<init>(r6, r1, r3, r4)
            r5.f85921d = r0
        L48:
            return
    }

    public static final void b(android.widget.RemoteViews r7, X2.s r8, p506z0.InterfaceC6988n r9, int r10) {
            H0.h r0 = Z2.C.f27625a
            r1 = 785555579(0x2ed2a07b, float:9.5782014E-11)
            z0.q r9 = r9.i(r1)
            r1 = r10 & 6
            if (r1 != 0) goto L18
            boolean r1 = r9.C(r7)
            if (r1 == 0) goto L15
            r1 = 4
            goto L16
        L15:
            r1 = 2
        L16:
            r1 = r1 | r10
            goto L19
        L18:
            r1 = r10
        L19:
            r2 = r10 & 48
            r3 = -1
            if (r2 != 0) goto L2a
            boolean r2 = r9.e(r3)
            if (r2 == 0) goto L27
            r2 = 32
            goto L29
        L27:
            r2 = 16
        L29:
            r1 = r1 | r2
        L2a:
            r2 = r10 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L3a
            boolean r2 = r9.O(r8)
            if (r2 == 0) goto L37
            r2 = 256(0x100, float:3.59E-43)
            goto L39
        L37:
            r2 = 128(0x80, float:1.8E-43)
        L39:
            r1 = r1 | r2
        L3a:
            r2 = r10 & 3072(0xc00, float:4.305E-42)
            if (r2 != 0) goto L4a
            boolean r2 = r9.C(r0)
            if (r2 == 0) goto L47
            r2 = 2048(0x800, float:2.87E-42)
            goto L49
        L47:
            r2 = 1024(0x400, float:1.435E-42)
        L49:
            r1 = r1 | r2
        L4a:
            r2 = r1 & 1171(0x493, float:1.641E-42)
            r4 = 1170(0x492, float:1.64E-42)
            if (r2 != r4) goto L5c
            boolean r2 = r9.j()
            if (r2 != 0) goto L57
            goto L5c
        L57:
            r9.I()
            goto Ld9
        L5c:
            java.lang.Object r2 = r9.A()
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r4) goto L69
            Z2.e r2 = Z2.C2750e.f27746a
            r9.t(r2)
        L69:
            vi.g r2 = (p445vi.g) r2
            oi.a r2 = (p308oi.a) r2
            int r1 = r1 >> 3
            r1 = r1 & 896(0x380, float:1.256E-42)
            r4 = 6
            r1 = r1 | r4
            r5 = -683746039(0xffffffffd73edd09, float:-2.0985655E14)
            r9.z(r5)
            r1 = r1 & 896(0x380, float:1.256E-42)
            r1 = r1 | r4
            r5 = -548224868(0xffffffffdf52c09c, float:-1.518631E19)
            r9.z(r5)
            p.b r5 = r9.f86142a
            boolean r5 = r5 instanceof X2.C2700b
            if (r5 == 0) goto Le8
            r9.l()
            boolean r5 = r9.f86139S
            if (r5 == 0) goto L93
            r9.H(r2)
            goto L96
        L93:
            r9.r()
        L96:
            Nj.x r2 = new Nj.x
            r5 = 1
            r2.<init>(r5)
            p506z0.H1.c(r7, r2, r9)
            Z2.b r2 = new Z2.b
            r2.<init>()
            boolean r5 = r9.f86139S
            if (r5 != 0) goto Lb6
            java.lang.Object r5 = r9.A()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)
            boolean r5 = kotlin.jvm.internal.l.c(r5, r6)
            if (r5 != 0) goto Lc4
        Lb6:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r3)
            r9.t(r5)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r9.a(r3, r2)
        Lc4:
            Nj.z r2 = new Nj.z
            r3 = 2
            r5 = 0
            r2.<init>(r3, r5)
            p506z0.H1.c(r8, r2, r9)
            int r1 = r1 >> r4
            r1 = r1 & 14
            r2 = 1
            r3 = 0
            G4.C1135c.e(r1, r0, r9, r2, r3)
            r9.Y(r3)
        Ld9:
            z0.S0 r9 = r9.a0()
            if (r9 == 0) goto Le7
            Z2.c r0 = new Z2.c
            r1 = 0
            r0.<init>(r10, r1, r7, r8)
            r9.f85921d = r0
        Le7:
            return
        Le8:
            Nj.K.g()
            r7 = 0
            throw r7
    }
}
