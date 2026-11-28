package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class V2 {
    public static final void a(Sb.R2 r17, int r18, p252m1.InterfaceC5453k r19, O0.i r20, p308oi.a r21, p506z0.InterfaceC6988n r22, int r23) {
            r1 = r17
            r2 = r18
            r4 = r20
            r5 = r21
            r6 = r23
            r0 = -729838865(0xffffffffd47f8aef, float:-4.3901903E12)
            r3 = r22
            z0.q r14 = r3.i(r0)
            r0 = r6 & 6
            if (r0 != 0) goto L22
            boolean r0 = r14.O(r1)
            if (r0 == 0) goto L1f
            r0 = 4
            goto L20
        L1f:
            r0 = 2
        L20:
            r0 = r0 | r6
            goto L23
        L22:
            r0 = r6
        L23:
            r3 = r6 & 48
            if (r3 != 0) goto L33
            boolean r3 = r14.e(r2)
            if (r3 == 0) goto L30
            r3 = 32
            goto L32
        L30:
            r3 = 16
        L32:
            r0 = r0 | r3
        L33:
            r3 = r6 & 384(0x180, float:5.38E-43)
            r11 = r19
            if (r3 != 0) goto L45
            boolean r3 = r14.O(r11)
            if (r3 == 0) goto L42
            r3 = 256(0x100, float:3.59E-43)
            goto L44
        L42:
            r3 = 128(0x80, float:1.8E-43)
        L44:
            r0 = r0 | r3
        L45:
            r3 = r6 & 3072(0xc00, float:4.305E-42)
            if (r3 != 0) goto L55
            boolean r3 = r14.O(r4)
            if (r3 == 0) goto L52
            r3 = 2048(0x800, float:2.87E-42)
            goto L54
        L52:
            r3 = 1024(0x400, float:1.435E-42)
        L54:
            r0 = r0 | r3
        L55:
            r3 = r6 & 24576(0x6000, float:3.4438E-41)
            r7 = 16384(0x4000, float:2.2959E-41)
            if (r3 != 0) goto L66
            boolean r3 = r14.C(r5)
            if (r3 == 0) goto L63
            r3 = r7
            goto L65
        L63:
            r3 = 8192(0x2000, float:1.148E-41)
        L65:
            r0 = r0 | r3
        L66:
            r3 = r0 & 9363(0x2493, float:1.312E-41)
            r8 = 9362(0x2492, float:1.3119E-41)
            if (r3 != r8) goto L78
            boolean r3 = r14.j()
            if (r3 != 0) goto L73
            goto L78
        L73:
            r14.I()
            goto L129
        L78:
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            r8 = 107544267(0x668fecb, float:4.3821543E-35)
            r14.P(r8)
            r8 = 57344(0xe000, float:8.0356E-41)
            r9 = r0 & r8
            r10 = 0
            if (r9 != r7) goto L8a
            r7 = 1
            goto L8b
        L8a:
            r7 = r10
        L8b:
            java.lang.Object r9 = r14.A()
            if (r7 != 0) goto L93
            if (r9 != r3) goto L9c
        L93:
            Sb.S2 r9 = new Sb.S2
            r7 = 0
            r9.<init>(r7, r5)
            r14.t(r9)
        L9c:
            oi.l r9 = (p308oi.l) r9
            r14.Y(r10)
            O0.i r9 = V0.L.a(r4, r9)
            boolean r7 = r1 instanceof Sb.R2.b
            r12 = 56
            if (r7 == 0) goto Lea
            r7 = -960925540(0xffffffffc6b9709c, float:-23736.305)
            r14.P(r7)
            r7 = r1
            Sb.R2$b r7 = (Sb.R2.b) r7
            r13 = 107550504(0x6691728, float:4.3839442E-35)
            r14.P(r13)
            V0.g r7 = r7.f19745a
            boolean r13 = r14.O(r7)
            java.lang.Object r15 = r14.A()
            if (r13 != 0) goto Lc8
            if (r15 != r3) goto Ld0
        Lc8:
            Z0.a r15 = new Z0.a
            r15.<init>(r7)
            r14.t(r15)
        Ld0:
            r7 = r15
            Z0.a r7 = (Z0.a) r7
            r14.Y(r10)
            int r0 = r0 << 6
            r0 = r0 & r8
            r15 = r12 | r0
            r12 = 0
            r13 = 0
            r8 = 0
            r0 = r10
            r10 = 0
            r16 = 104(0x68, float:1.46E-43)
            r3 = r0
            K.A0.a(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r14.Y(r3)
            goto L129
        Lea:
            r3 = r10
            Sb.R2$c r7 = Sb.R2.c.f19747a
            boolean r7 = r1.equals(r7)
            if (r7 == 0) goto L115
            r7 = -960673200(0xffffffffc6bd4a50, float:-24229.156)
            r14.P(r7)
            int r7 = r0 >> 3
            r7 = r7 & 14
            Z0.c r7 = p411u1.c.a(r2, r14, r7)
            int r0 = r0 << 6
            r0 = r0 & r8
            r15 = r12 | r0
            r12 = 0
            r13 = 0
            r8 = 0
            r10 = 0
            r16 = 104(0x68, float:1.46E-43)
            r11 = r19
            K.A0.a(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r14.Y(r3)
            goto L129
        L115:
            Sb.R2$a r0 = Sb.R2.a.f19744a
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L139
            r0 = 107571401(0x66968c9, float:4.3899413E-35)
            r14.P(r0)
            E1.M.c(r4, r14)
            r14.Y(r3)
        L129:
            z0.S0 r7 = r14.a0()
            if (r7 == 0) goto L138
            Sb.T2 r0 = new Sb.T2
            r3 = r19
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        L138:
            return
        L139:
            r0 = 107546173(0x669063d, float:4.3827013E-35)
            ai.n r0 = J3.A.a(r0, r14, r3)
            throw r0
    }

    public static final Sb.R2 b(java.lang.String r12, float r13, float r14, float r15, java.lang.String r16, p506z0.InterfaceC6988n r17) {
            r4 = r16
            r10 = r17
            r0 = 2139888171(0x7f8c1a2b, float:NaN)
            r10.P(r0)
            com.apple.android.music.common.coil.a r0 = com.apple.android.music.common.coil.a.PNG
            java.lang.String r5 = r0.a()
            z0.E1 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r0 = r10.y(r0)
            r6 = r0
            android.content.Context r6 = (android.content.Context) r6
            z0.E1 r0 = p312p1.C5675o0.f67966h
            java.lang.Object r0 = r10.y(r0)
            O1.c r0 = (O1.c) r0
            int r13 = r0.x0(r13)
            int r7 = r0.x0(r14)
            if (r12 == 0) goto Ldb
            boolean r14 = Gj.A.Q(r12)
            if (r14 == 0) goto L33
            goto Ldb
        L33:
            if (r13 <= 0) goto Ld5
            if (r7 > 0) goto L39
            goto Ld5
        L39:
            r14 = 1654393131(0x629c092b, float:1.4391763E21)
            r10.P(r14)
            boolean r14 = r10.O(r12)
            boolean r0 = r10.e(r13)
            r14 = r14 | r0
            boolean r0 = r10.e(r7)
            r14 = r14 | r0
            boolean r0 = r10.O(r4)
            r14 = r14 | r0
            boolean r0 = r10.O(r5)
            r14 = r14 | r0
            java.lang.Object r0 = r10.A()
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            if (r14 != 0) goto L61
            if (r0 != r8) goto L6a
        L61:
            Sb.R2$a r14 = Sb.R2.a.f19744a
            z0.C0 r0 = C4.f.h(r14)
            r10.t(r0)
        L6a:
            r14 = r0
            z0.t0 r14 = (p506z0.InterfaceC7000t0) r14
            r10.J()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r13)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r7)
            java.lang.Float r3 = java.lang.Float.valueOf(r15)
            r0 = r12
            java.lang.Object[] r11 = new java.lang.Object[]{r0, r1, r2, r3, r4, r5}
            r1 = 1654406317(0x629c3cad, float:1.4410321E21)
            r10.P(r1)
            boolean r1 = r10.C(r6)
            boolean r2 = r10.O(r12)
            r1 = r1 | r2
            boolean r2 = r10.O(r4)
            r1 = r1 | r2
            boolean r2 = r10.O(r5)
            r1 = r1 | r2
            boolean r2 = r10.e(r13)
            r1 = r1 | r2
            boolean r2 = r10.e(r7)
            r1 = r1 | r2
            boolean r2 = r10.O(r14)
            r1 = r1 | r2
            java.lang.Object r2 = r10.A()
            if (r1 != 0) goto Lb4
            if (r2 != r8) goto Lb2
            goto Lb4
        Lb2:
            r8 = r14
            goto Lc3
        Lb4:
            Sb.U2 r0 = new Sb.U2
            r9 = 0
            r2 = r12
            r8 = r14
            r3 = r15
            r1 = r6
            r6 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r10.t(r0)
            r2 = r0
        Lc3:
            oi.p r2 = (p308oi.p) r2
            r10.J()
            p506z0.V.h(r11, r2, r10)
            java.lang.Object r12 = r8.getValue()
            Sb.R2 r12 = (Sb.R2) r12
            r10.J()
            return r12
        Ld5:
            Sb.R2$a r12 = Sb.R2.a.f19744a
            r10.J()
            return r12
        Ldb:
            Sb.R2$c r12 = Sb.R2.c.f19747a
            r10.J()
            return r12
    }

    public static final p506z0.D1 c(Sb.R2 r7, java.lang.String r8, p506z0.InterfaceC6988n r9) {
            java.lang.String r0 = "artwork"
            kotlin.jvm.internal.l.g(r7, r0)
            r0 = 899376556(0x359b65ac, float:1.157799E-6)
            r9.P(r0)
            boolean r0 = r7 instanceof Sb.R2.a
            if (r0 == 0) goto L12
            r0 = 0
        L10:
            r1 = r0
            goto L15
        L12:
            r0 = 1065353216(0x3f800000, float:1.0)
            goto L10
        L15:
            boolean r0 = r7 instanceof Sb.R2.b
            r2 = 0
            if (r0 == 0) goto L1d
            Sb.R2$b r7 = (Sb.R2.b) r7
            goto L1e
        L1d:
            r7 = r2
        L1e:
            if (r7 == 0) goto L2b
            r0 = 1
            boolean r7 = r7.f19746b
            if (r7 != r0) goto L2b
            I.j0 r7 = I.C1251m.d()
        L29:
            r2 = r7
            goto L34
        L2b:
            r7 = 6
            r0 = 100
            r3 = 0
            I.R0 r7 = I.C1251m.f(r0, r3, r2, r7)
            goto L29
        L34:
            r5 = 3072(0xc00, float:4.305E-42)
            r6 = 20
            r3 = r8
            r4 = r9
            z0.D1 r7 = I.C1239g.b(r1, r2, r3, r4, r5, r6)
            r4.J()
            return r7
    }
}
