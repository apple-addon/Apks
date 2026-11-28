package p311p0;

/* JADX INFO: renamed from: p0.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5627j {
    public static final void a(p311p0.r r8, O0.c r9, H0.h r10, p506z0.InterfaceC6988n r11, int r12) {
            r0 = -1090171650(0xffffffffbf054cfe, float:-0.52070606)
            z0.q r5 = r11.i(r0)
            r11 = r12 & 6
            r0 = 4
            if (r11 != 0) goto L20
            r11 = r12 & 8
            if (r11 != 0) goto L15
            boolean r11 = r5.O(r8)
            goto L19
        L15:
            boolean r11 = r5.C(r8)
        L19:
            if (r11 == 0) goto L1d
            r11 = r0
            goto L1e
        L1d:
            r11 = 2
        L1e:
            r11 = r11 | r12
            goto L21
        L20:
            r11 = r12
        L21:
            r1 = r12 & 48
            r2 = 32
            if (r1 != 0) goto L32
            boolean r1 = r5.O(r9)
            if (r1 == 0) goto L2f
            r1 = r2
            goto L31
        L2f:
            r1 = 16
        L31:
            r11 = r11 | r1
        L32:
            r1 = r12 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L42
            boolean r1 = r5.C(r10)
            if (r1 == 0) goto L3f
            r1 = 256(0x100, float:3.59E-43)
            goto L41
        L3f:
            r1 = 128(0x80, float:1.8E-43)
        L41:
            r11 = r11 | r1
        L42:
            r1 = r11 & 147(0x93, float:2.06E-43)
            r3 = 146(0x92, float:2.05E-43)
            r4 = 1
            r6 = 0
            if (r1 == r3) goto L4c
            r1 = r4
            goto L4d
        L4c:
            r1 = r6
        L4d:
            r3 = r11 & 1
            boolean r1 = r5.s(r3, r1)
            if (r1 == 0) goto L96
            r1 = r11 & 112(0x70, float:1.57E-43)
            if (r1 != r2) goto L5b
            r1 = r4
            goto L5c
        L5b:
            r1 = r6
        L5c:
            r2 = r11 & 14
            if (r2 == r0) goto L6c
            r0 = r11 & 8
            if (r0 == 0) goto L6b
            boolean r0 = r5.O(r8)
            if (r0 == 0) goto L6b
            goto L6c
        L6b:
            r4 = r6
        L6c:
            r0 = r1 | r4
            java.lang.Object r1 = r5.A()
            if (r0 != 0) goto L78
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r0) goto L80
        L78:
            p0.p r1 = new p0.p
            r1.<init>(r9, r8)
            r5.t(r1)
        L80:
            p0.p r1 = (p311p0.C5633p) r1
            S1.T r3 = new S1.T
            S1.U r0 = S1.U.Inherit
            r3.<init>(r6, r0, r6)
            int r11 = r11 << 3
            r11 = r11 & 7168(0x1c00, float:1.0045E-41)
            r6 = r11 | 384(0x180, float:5.38E-43)
            r7 = 2
            r2 = 0
            r4 = r10
            S1.C2116k.a(r1, r2, r3, r4, r5, r6, r7)
            goto L9a
        L96:
            r4 = r10
            r5.I()
        L9a:
            z0.S0 r10 = r5.a0()
            if (r10 == 0) goto La7
            p0.h r11 = new p0.h
            r11.<init>(r8, r9, r4, r12)
            r10.f85921d = r11
        La7:
            return
    }

    public static final void b(p311p0.r r19, boolean r20, K1.g r21, boolean r22, long r23, float r25, O0.i r26, p506z0.InterfaceC6988n r27, int r28, int r29) {
            r6 = r19
            r7 = r20
            r8 = r21
            r9 = r22
            r10 = r26
            r11 = r28
            r12 = 1
            r0 = 16
            r1 = -466280168(0xffffffffe4352118, float:-1.3364981E22)
            r2 = r27
            z0.q r13 = r2.i(r1)
            r1 = r11 & 6
            r2 = 4
            if (r1 != 0) goto L31
            r1 = r11 & 8
            if (r1 != 0) goto L26
            boolean r1 = r13.O(r6)
            goto L2a
        L26:
            boolean r1 = r13.C(r6)
        L2a:
            if (r1 == 0) goto L2e
            r1 = r2
            goto L2f
        L2e:
            r1 = 2
        L2f:
            r1 = r1 | r11
            goto L32
        L31:
            r1 = r11
        L32:
            r3 = r11 & 48
            r4 = 32
            if (r3 != 0) goto L42
            boolean r3 = r13.c(r7)
            if (r3 == 0) goto L40
            r3 = r4
            goto L41
        L40:
            r3 = r0
        L41:
            r1 = r1 | r3
        L42:
            r3 = r11 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L56
            int r3 = r8.ordinal()
            boolean r3 = r13.e(r3)
            if (r3 == 0) goto L53
            r3 = 256(0x100, float:3.59E-43)
            goto L55
        L53:
            r3 = 128(0x80, float:1.8E-43)
        L55:
            r1 = r1 | r3
        L56:
            r3 = r11 & 3072(0xc00, float:4.305E-42)
            if (r3 != 0) goto L66
            boolean r3 = r13.c(r9)
            if (r3 == 0) goto L63
            r3 = 2048(0x800, float:2.87E-42)
            goto L65
        L63:
            r3 = 1024(0x400, float:1.435E-42)
        L65:
            r1 = r1 | r3
        L66:
            r3 = r11 & 24576(0x6000, float:3.4438E-41)
            if (r3 != 0) goto L7d
            r3 = r29 & 16
            r14 = r23
            if (r3 != 0) goto L79
            boolean r3 = r13.f(r14)
            if (r3 == 0) goto L79
            r3 = 16384(0x4000, float:2.2959E-41)
            goto L7b
        L79:
            r3 = 8192(0x2000, float:1.148E-41)
        L7b:
            r1 = r1 | r3
            goto L7f
        L7d:
            r14 = r23
        L7f:
            r3 = 1572864(0x180000, float:2.204052E-39)
            r3 = r3 & r11
            if (r3 != 0) goto L90
            boolean r3 = r13.O(r10)
            if (r3 == 0) goto L8d
            r3 = 1048576(0x100000, float:1.469368E-39)
            goto L8f
        L8d:
            r3 = 524288(0x80000, float:7.34684E-40)
        L8f:
            r1 = r1 | r3
        L90:
            r3 = 533651(0x82493, float:7.47804E-40)
            r3 = r3 & r1
            r5 = 533650(0x82492, float:7.47803E-40)
            r16 = r0
            r0 = 0
            if (r3 == r5) goto L9e
            r3 = r12
            goto L9f
        L9e:
            r3 = r0
        L9f:
            r5 = r1 & 1
            boolean r3 = r13.s(r5, r3)
            if (r3 == 0) goto L157
            r13.z0()
            r3 = r11 & 1
            r5 = -57345(0xffffffffffff1fff, float:NaN)
            if (r3 == 0) goto Lc1
            boolean r3 = r13.g0()
            if (r3 == 0) goto Lb8
            goto Lc1
        Lb8:
            r13.I()
            r3 = r29 & 16
            if (r3 == 0) goto Lcb
            r1 = r1 & r5
            goto Lcb
        Lc1:
            r3 = r29 & 16
            if (r3 == 0) goto Lcb
            r1 = r1 & r5
            r14 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
        Lcb:
            r13.Z()
            if (r7 == 0) goto Ldf
            float r3 = p311p0.S.f67554a
            K1.g r3 = K1.g.Ltr
            if (r8 != r3) goto Ld8
            if (r9 == 0) goto Lf2
        Ld8:
            K1.g r3 = K1.g.Rtl
            if (r8 != r3) goto Lf4
            if (r9 == 0) goto Lf4
            goto Lf2
        Ldf:
            float r3 = p311p0.S.f67554a
            K1.g r3 = K1.g.Ltr
            if (r8 != r3) goto Le7
            if (r9 == 0) goto Led
        Le7:
            K1.g r3 = K1.g.Rtl
            if (r8 != r3) goto Lef
            if (r9 == 0) goto Lef
        Led:
            r3 = r12
            goto Lf0
        Lef:
            r3 = r0
        Lf0:
            if (r3 != 0) goto Lf4
        Lf2:
            r3 = r12
            goto Lf5
        Lf4:
            r3 = r0
        Lf5:
            if (r3 == 0) goto Lfa
            O0.d r5 = O0.a.f14335b
            goto Lfc
        Lfa:
            O0.d r5 = O0.a.f14334a
        Lfc:
            r12 = r1 & 14
            if (r12 == r2) goto L10d
            r2 = r1 & 8
            if (r2 == 0) goto L10b
            boolean r2 = r13.C(r6)
            if (r2 == 0) goto L10b
            goto L10d
        L10b:
            r2 = r0
            goto L10e
        L10d:
            r2 = 1
        L10e:
            r1 = r1 & 112(0x70, float:1.57E-43)
            if (r1 != r4) goto L114
            r1 = 1
            goto L115
        L114:
            r1 = r0
        L115:
            r1 = r1 | r2
            boolean r2 = r13.c(r3)
            r1 = r1 | r2
            java.lang.Object r2 = r13.A()
            if (r1 != 0) goto L125
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r1) goto L12d
        L125:
            p0.e r2 = new p0.e
            r2.<init>(r6, r7, r3)
            r13.t(r2)
        L12d:
            oi.l r2 = (p308oi.l) r2
            O0.i r0 = p447w1.v.b(r10, r0, r2)
            z0.E1 r1 = p312p1.C5675o0.f67976s
            java.lang.Object r1 = r13.y(r1)
            p1.p1 r1 = (p312p1.p1) r1
            r2 = r5
            r5 = r0
            p0.f r0 = new p0.f
            r4 = r3
            r17 = r14
            r14 = r2
            r2 = r17
            r0.<init>(r1, r2, r4, r5, r6)
            r1 = 1365123137(0x515e2041, float:5.962649E10)
            r4 = 1
            H0.h r0 = H0.i.c(r1, r4, r0, r13)
            r1 = r12 | 384(0x180, float:5.38E-43)
            a(r6, r14, r0, r13, r1)
            r14 = r2
            goto L15a
        L157:
            r13.I()
        L15a:
            z0.S0 r12 = r13.a0()
            if (r12 == 0) goto L172
            p0.g r0 = new p0.g
            r1 = r6
            r2 = r7
            r3 = r8
            r4 = r9
            r8 = r10
            r9 = r11
            r5 = r14
            r7 = r25
            r10 = r29
            r0.<init>(r1, r2, r3, r4, r5, r7, r8, r9, r10)
            r12.f85921d = r0
        L172:
            return
    }

    public static final void c(O0.i r4, p308oi.a<java.lang.Boolean> r5, boolean r6, p506z0.InterfaceC6988n r7, int r8) {
            r0 = 2111672474(0x7ddd909a, float:3.6813775E37)
            z0.q r7 = r7.i(r0)
            r0 = r8 & 6
            if (r0 != 0) goto L16
            boolean r0 = r7.O(r4)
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
            boolean r1 = r7.C(r5)
            if (r1 == 0) goto L20
            r1 = 32
            goto L22
        L20:
            r1 = 16
        L22:
            r0 = r0 | r1
            boolean r1 = r7.c(r6)
            if (r1 == 0) goto L2c
            r1 = 256(0x100, float:3.59E-43)
            goto L2e
        L2c:
            r1 = 128(0x80, float:1.8E-43)
        L2e:
            r0 = r0 | r1
            r1 = r0 & 147(0x93, float:2.06E-43)
            r2 = 146(0x92, float:2.05E-43)
            r3 = 1
            if (r1 == r2) goto L38
            r1 = r3
            goto L39
        L38:
            r1 = 0
        L39:
            r0 = r0 & r3
            boolean r0 = r7.s(r0, r1)
            if (r0 == 0) goto L57
            float r0 = p311p0.S.f67554a
            float r1 = p311p0.S.f67555b
            O0.i r0 = S.C2062f1.p(r4, r0, r1)
            p0.a r1 = new p0.a
            r1.<init>(r5, r6)
            p1.G0$a r2 = p312p1.G0.f67799a
            O0.i r0 = O0.h.a(r0, r2, r1)
            E1.M.c(r0, r7)
            goto L5a
        L57:
            r7.I()
        L5a:
            z0.S0 r7 = r7.a0()
            if (r7 == 0) goto L67
            p0.b r0 = new p0.b
            r0.<init>(r4, r5, r6, r8)
            r7.f85921d = r0
        L67:
            return
    }

    public static final V0.O d(S0.f r31, float r32) {
            r0 = r31
            r3 = r32
            double r1 = (double) r3
            double r1 = java.lang.Math.ceil(r1)
            float r1 = (float) r1
            int r1 = (int) r1
            int r1 = r1 * 2
            V0.g r2 = Fd.d.f4394b
            V0.b r4 = Fd.d.f4395c
            X0.a r5 = Fd.d.f4396d
            if (r2 == 0) goto L29
            if (r4 == 0) goto L29
            android.graphics.Bitmap r6 = r2.f23254a
            int r7 = r6.getWidth()
            if (r1 > r7) goto L29
            int r6 = r6.getHeight()
            if (r1 <= r6) goto L26
            goto L29
        L26:
            r10 = r2
            r11 = r4
            goto L37
        L29:
            r2 = 1
            V0.g r2 = com.apple.android.music.library3.librarypin.o.b(r1, r1, r2)
            Fd.d.f4394b = r2
            V0.b r4 = p242la.C5335f0.b(r2)
            Fd.d.f4395c = r4
            goto L26
        L37:
            if (r5 != 0) goto L40
            X0.a r5 = new X0.a
            r5.<init>()
            Fd.d.f4396d = r5
        L40:
            r12 = r5
            S0.b r1 = r0.f18920a
            O1.n r1 = r1.getLayoutDirection()
            android.graphics.Bitmap r2 = r10.f23254a
            int r4 = r2.getWidth()
            float r4 = (float) r4
            int r2 = r2.getHeight()
            float r2 = (float) r2
            int r4 = java.lang.Float.floatToRawIntBits(r4)
            long r4 = (long) r4
            int r2 = java.lang.Float.floatToRawIntBits(r2)
            long r6 = (long) r2
            r2 = 32
            long r4 = r4 << r2
            r8 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r8
            long r4 = r4 | r6
            X0.a$a r6 = r12.f25366a
            O1.c r7 = r6.f25370a
            O1.n r13 = r6.f25371b
            V0.x r14 = r6.f25372c
            r22 = r8
            r9 = r7
            long r7 = r6.f25373d
            r6.f25370a = r0
            r6.f25371b = r1
            r6.f25372c = r11
            r6.f25373d = r4
            r11.save()
            r0 = r13
            r1 = r14
            long r13 = V0.C2558y.f23304b
            long r17 = r12.c()
            r19 = 0
            r20 = 0
            r15 = 0
            r21 = 58
            X0.e.u1(r12, r13, r15, r17, r19, r20, r21)
            r4 = 4278190080(0xff000000, double:2.113706745E-314)
            long r13 = F3.m.e(r4)
            int r15 = java.lang.Float.floatToRawIntBits(r3)
            r24 = r2
            long r2 = (long) r15
            int r15 = java.lang.Float.floatToRawIntBits(r32)
            r25 = r4
            long r4 = (long) r15
            long r2 = r2 << r24
            long r4 = r4 & r22
            long r17 = r2 | r4
            r19 = 0
            r20 = 0
            r15 = 0
            r21 = 120(0x78, float:1.68E-43)
            X0.e.u1(r12, r13, r15, r17, r19, r20, r21)
            long r2 = F3.m.e(r25)
            int r4 = java.lang.Float.floatToRawIntBits(r32)
            long r4 = (long) r4
            int r13 = java.lang.Float.floatToRawIntBits(r32)
            long r13 = (long) r13
            long r4 = r4 << r24
            long r13 = r13 & r22
            long r4 = r4 | r13
            r13 = r7
            r7 = 0
            r8 = 0
            r15 = r6
            r6 = 0
            r16 = r9
            r9 = 120(0x78, float:1.68E-43)
            r17 = r11
            r27 = r2
            r3 = r32
            r29 = r13
            r13 = r0
            r14 = r1
            r1 = r27
            r0 = r12
            r12 = r16
            r16 = r10
            r10 = r29
            X0.e.k1(r0, r1, r3, r4, r6, r7, r8, r9)
            r17.g()
            r15.f25370a = r12
            r15.f25371b = r13
            r15.f25372c = r14
            r15.f25373d = r10
            return r16
    }
}
