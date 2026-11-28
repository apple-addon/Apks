package p456wa;

/* JADX INFO: renamed from: wa.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6694o {
    public static final void a(O0.i r11, int r12, java.util.List r13, p506z0.InterfaceC6988n r14, int r15) {
            r0 = -75054078(0xfffffffffb86c402, float:-1.3994866E36)
            z0.q r9 = r14.i(r0)
            boolean r0 = r9.e(r12)
            if (r0 == 0) goto L10
            r0 = 32
            goto L12
        L10:
            r0 = 16
        L12:
            r0 = r0 | r15
            boolean r1 = r9.C(r13)
            if (r1 == 0) goto L1c
            r1 = 256(0x100, float:3.59E-43)
            goto L1e
        L1c:
            r1 = 128(0x80, float:1.8E-43)
        L1e:
            r0 = r0 | r1
            r0 = r0 & 147(0x93, float:2.06E-43)
            r1 = 146(0x92, float:2.05E-43)
            if (r0 != r1) goto L30
            boolean r0 = r9.j()
            if (r0 != 0) goto L2c
            goto L30
        L2c:
            r9.I()
            goto L82
        L30:
            r0 = -1
            if (r12 != r0) goto L34
            goto L38
        L34:
            int r0 = r12 + (-2015)
            int r0 = r0 % 10
        L38:
            boolean r1 = B3.h.m(r9)
            if (r1 == 0) goto L4c
            java.lang.Object r1 = p456wa.P0.f81971b
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r0 = r1.get(r0)
            java.util.List r0 = (java.util.List) r0
        L4a:
            r5 = r0
            goto L59
        L4c:
            java.lang.Object r1 = p456wa.P0.f81970a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r0 = r1.get(r0)
            java.util.List r0 = (java.util.List) r0
            goto L4a
        L59:
            r0 = r5
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L82
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L65
            goto L82
        L65:
            r0 = 0
            java.lang.Object r0 = p042bi.v.e0(r0, r13)
            r6 = r0
            android.graphics.Bitmap r6 = (android.graphics.Bitmap) r6
            r0 = 1
            java.lang.Object r0 = p042bi.v.e0(r0, r13)
            r7 = r0
            android.graphics.Bitmap r7 = (android.graphics.Bitmap) r7
            r0 = 2
            java.lang.Object r0 = p042bi.v.e0(r0, r13)
            r8 = r0
            android.graphics.Bitmap r8 = (android.graphics.Bitmap) r8
            r10 = 6
            r4 = r11
            b(r4, r5, r6, r7, r8, r9, r10)
        L82:
            z0.S0 r6 = r9.a0()
            if (r6 == 0) goto L94
            V.q r0 = new V.q
            r5 = 2
            r1 = r11
            r2 = r12
            r3 = r13
            r4 = r15
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        L94:
            return
    }

    public static final void b(O0.i r20, java.util.List r21, android.graphics.Bitmap r22, android.graphics.Bitmap r23, android.graphics.Bitmap r24, p506z0.InterfaceC6988n r25, int r26) {
            r1 = r20
            r2 = r21
            r3 = r22
            r4 = r23
            r5 = r24
            r6 = r26
            r0 = 1592193945(0x5ee6f399, float:8.3209066E18)
            r7 = r25
            z0.q r11 = r7.i(r0)
            r0 = r6 & 6
            if (r0 != 0) goto L24
            boolean r0 = r11.O(r1)
            if (r0 == 0) goto L21
            r0 = 4
            goto L22
        L21:
            r0 = 2
        L22:
            r0 = r0 | r6
            goto L25
        L24:
            r0 = r6
        L25:
            r7 = r6 & 48
            if (r7 != 0) goto L35
            boolean r7 = r11.C(r2)
            if (r7 == 0) goto L32
            r7 = 32
            goto L34
        L32:
            r7 = 16
        L34:
            r0 = r0 | r7
        L35:
            r7 = r6 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L45
            boolean r7 = r11.C(r3)
            if (r7 == 0) goto L42
            r7 = 256(0x100, float:3.59E-43)
            goto L44
        L42:
            r7 = 128(0x80, float:1.8E-43)
        L44:
            r0 = r0 | r7
        L45:
            r7 = r6 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L55
            boolean r7 = r11.C(r4)
            if (r7 == 0) goto L52
            r7 = 2048(0x800, float:2.87E-42)
            goto L54
        L52:
            r7 = 1024(0x400, float:1.435E-42)
        L54:
            r0 = r0 | r7
        L55:
            r7 = r6 & 24576(0x6000, float:3.4438E-41)
            if (r7 != 0) goto L65
            boolean r7 = r11.C(r5)
            if (r7 == 0) goto L62
            r7 = 16384(0x4000, float:2.2959E-41)
            goto L64
        L62:
            r7 = 8192(0x2000, float:1.148E-41)
        L64:
            r0 = r0 | r7
        L65:
            r0 = r0 & 9363(0x2493, float:1.312E-41)
            r7 = 9362(0x2492, float:1.3119E-41)
            if (r0 != r7) goto L77
            boolean r0 = r11.j()
            if (r0 != 0) goto L72
            goto L77
        L72:
            r11.I()
            goto L177
        L77:
            O0.e r0 = O0.c.a.f14339a
            r14 = 0
            m1.a0 r0 = S.C2076l.d(r0, r14)
            long r7 = r11.f86140T
            int r7 = java.lang.Long.hashCode(r7)
            z0.J0 r8 = r11.T()
            O0.i r9 = O0.h.c(r1, r11)
            o1.g$a r10 = p291o1.InterfaceC5563g.f66765I
            r10.getClass()
            o1.E$a r10 = p291o1.InterfaceC5563g.a.f66767b
            r11.G()
            boolean r12 = r11.f86139S
            if (r12 == 0) goto L9e
            r11.H(r10)
            goto La1
        L9e:
            r11.r()
        La1:
            o1.g$a$c r10 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r0, r10, r11)
            o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r8, r0, r11)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            o1.g$a$b r7 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r11, r0, r7)
            o1.g$a$a r0 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r11, r0)
            o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r9, r0, r11)
            S.q r0 = S.C2086q.f18836a
            java.lang.Object r7 = p042bi.v.e0(r14, r2)
            V0.y r7 = (V0.C2558y) r7
            r8 = -298319389(0xffffffffee3801e3, float:-1.4236881E28)
            r11.P(r8)
            O0.e r15 = O0.c.a.f14341c
            O0.i$a r8 = O0.i.a.f14365a
            if (r3 == 0) goto Lf3
            if (r7 == 0) goto Lf3
            O0.i r9 = r0.a(r8, r15)
            float r10 = p456wa.C6696p.f82128a
            r12 = 0
            O0.i r9 = F2.a.b(r9, r10, r10, r12)
            V0.g r10 = new V0.g
            r10.<init>(r3)
            long r12 = r7.f23313a
            r7 = r10
            r18 = r12
            r13 = r8
            r8 = r9
            r9 = r18
            r12 = 48
            p446w0.R1.a(r7, r8, r9, r11, r12)
            goto Lf4
        Lf3:
            r13 = r8
        Lf4:
            r11.Y(r14)
            r7 = 1
            java.lang.Object r8 = p042bi.v.e0(r7, r2)
            V0.y r8 = (V0.C2558y) r8
            r9 = -298302523(0xffffffffee3843c5, float:-1.4256793E28)
            r11.P(r9)
            V0.a0$a r9 = V0.a0.f23213a
            r10 = 0
            if (r4 == 0) goto L135
            if (r8 == 0) goto L135
            O0.i r12 = r0.a(r13, r15)
            float r14 = p456wa.C6696p.f82130c
            O0.i r12 = S.D0.c(r12, r10, r14, r7)
            float r14 = p456wa.C6696p.f82129b
            O0.i r12 = F2.a.b(r12, r14, r14, r9)
            r14 = r7
            V0.g r7 = new V0.g
            r7.<init>(r4)
            r16 = r12
            r12 = 48
            r17 = r11
            long r10 = r8.f23313a
            r14 = r9
            r9 = r10
            r8 = r16
            r11 = r17
            r1 = 0
            p446w0.R1.a(r7, r8, r9, r11, r12)
        L133:
            r7 = 0
            goto L138
        L135:
            r14 = r9
            r1 = r10
            goto L133
        L138:
            r11.Y(r7)
            r7 = 2
            java.lang.Object r8 = p042bi.v.e0(r7, r2)
            V0.y r8 = (V0.C2558y) r8
            r9 = -298286550(0xffffffffee38822a, float:-1.427565E28)
            r11.P(r9)
            if (r5 == 0) goto L16f
            if (r8 == 0) goto L16f
            r9 = 1065353216(0x3f800000, float:1.0)
            O0.i r9 = S.C2062f1.c(r13, r9)
            O0.i r0 = r0.a(r9, r15)
            float r9 = p456wa.C6696p.f82132e
            O0.i r0 = S.D0.c(r0, r9, r1, r7)
            float r1 = p456wa.C6696p.f82131d
            O0.i r0 = F2.a.b(r0, r1, r1, r14)
            V0.g r7 = new V0.g
            r7.<init>(r5)
            r12 = 48
            long r9 = r8.f23313a
            r8 = r0
            p446w0.R1.a(r7, r8, r9, r11, r12)
        L16f:
            r7 = 0
            r11.Y(r7)
            r14 = 1
            r11.Y(r14)
        L177:
            z0.S0 r7 = r11.a0()
            if (r7 == 0) goto L186
            wa.n r0 = new wa.n
            r1 = r20
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        L186:
            return
    }
}
