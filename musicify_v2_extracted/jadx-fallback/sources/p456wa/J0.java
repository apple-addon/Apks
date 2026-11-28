package p456wa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class J0 {
    public static final void a(O0.i r16, int r17, java.util.List r18, p506z0.InterfaceC6988n r19, int r20) {
            r0 = r17
            r1 = r18
            r2 = r20
            r3 = 819893986(0x30de96e2, float:1.6195509E-9)
            r4 = r19
            z0.q r14 = r4.i(r3)
            boolean r3 = r14.e(r0)
            if (r3 == 0) goto L18
            r3 = 32
            goto L1a
        L18:
            r3 = 16
        L1a:
            r3 = r3 | r2
            boolean r4 = r14.C(r1)
            if (r4 == 0) goto L24
            r4 = 256(0x100, float:3.59E-43)
            goto L26
        L24:
            r4 = 128(0x80, float:1.8E-43)
        L26:
            r3 = r3 | r4
            r3 = r3 & 147(0x93, float:2.06E-43)
            r4 = 146(0x92, float:2.05E-43)
            if (r3 != r4) goto L39
            boolean r3 = r14.j()
            if (r3 != 0) goto L34
            goto L39
        L34:
            r14.I()
            goto Lb4
        L39:
            r3 = -1
            if (r0 != r3) goto L3d
            goto L41
        L3d:
            int r3 = r0 + (-2015)
            int r3 = r3 % 10
        L41:
            boolean r4 = B3.h.m(r14)
            if (r4 == 0) goto L55
            java.lang.Object r4 = p456wa.P0.f81971b
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r3 = r4.get(r3)
            java.util.List r3 = (java.util.List) r3
        L53:
            r5 = r3
            goto L62
        L55:
            java.lang.Object r4 = p456wa.P0.f81970a
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r3 = r4.get(r3)
            java.util.List r3 = (java.util.List) r3
            goto L53
        L62:
            r3 = r5
            java.util.Collection r3 = (java.util.Collection) r3
            if (r3 == 0) goto Lb4
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L6e
            goto Lb4
        L6e:
            r3 = 0
            java.lang.Object r3 = p042bi.v.e0(r3, r1)
            r6 = r3
            android.graphics.Bitmap r6 = (android.graphics.Bitmap) r6
            r3 = 1
            java.lang.Object r3 = p042bi.v.e0(r3, r1)
            r7 = r3
            android.graphics.Bitmap r7 = (android.graphics.Bitmap) r7
            r3 = 2
            java.lang.Object r3 = p042bi.v.e0(r3, r1)
            r8 = r3
            android.graphics.Bitmap r8 = (android.graphics.Bitmap) r8
            r3 = 3
            java.lang.Object r3 = p042bi.v.e0(r3, r1)
            r9 = r3
            android.graphics.Bitmap r9 = (android.graphics.Bitmap) r9
            r3 = 4
            java.lang.Object r3 = p042bi.v.e0(r3, r1)
            r10 = r3
            android.graphics.Bitmap r10 = (android.graphics.Bitmap) r10
            r3 = 5
            java.lang.Object r3 = p042bi.v.e0(r3, r1)
            r11 = r3
            android.graphics.Bitmap r11 = (android.graphics.Bitmap) r11
            r3 = 6
            java.lang.Object r3 = p042bi.v.e0(r3, r1)
            r12 = r3
            android.graphics.Bitmap r12 = (android.graphics.Bitmap) r12
            r3 = 7
            java.lang.Object r3 = p042bi.v.e0(r3, r1)
            r13 = r3
            android.graphics.Bitmap r13 = (android.graphics.Bitmap) r13
            r15 = 6
            r4 = r16
            b(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
        Lb4:
            z0.S0 r3 = r14.a0()
            if (r3 == 0) goto Lc3
            com.apple.mediaservices.amsuikit.ui.components.d r4 = new com.apple.mediaservices.amsuikit.ui.components.d
            r5 = r16
            r4.<init>(r5, r0, r1, r2)
            r3.f85921d = r4
        Lc3:
            return
    }

    public static final void b(O0.i r23, java.util.List r24, android.graphics.Bitmap r25, android.graphics.Bitmap r26, android.graphics.Bitmap r27, android.graphics.Bitmap r28, android.graphics.Bitmap r29, android.graphics.Bitmap r30, android.graphics.Bitmap r31, android.graphics.Bitmap r32, p506z0.InterfaceC6988n r33, int r34) {
            r1 = r23
            r2 = r24
            r3 = r25
            r4 = r26
            r5 = r27
            r6 = r28
            r7 = r29
            r8 = r30
            r9 = r31
            r10 = r32
            r11 = r34
            java.lang.String r0 = "colors"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 1021777815(0x3ce71797, float:0.02820949)
            r12 = r33
            z0.q r0 = r12.i(r0)
            r12 = r11 & 6
            if (r12 != 0) goto L33
            boolean r12 = r0.O(r1)
            if (r12 == 0) goto L30
            r12 = 4
            goto L31
        L30:
            r12 = 2
        L31:
            r12 = r12 | r11
            goto L34
        L33:
            r12 = r11
        L34:
            r14 = r11 & 48
            if (r14 != 0) goto L44
            boolean r14 = r0.C(r2)
            if (r14 == 0) goto L41
            r14 = 32
            goto L43
        L41:
            r14 = 16
        L43:
            r12 = r12 | r14
        L44:
            r14 = r11 & 384(0x180, float:5.38E-43)
            if (r14 != 0) goto L54
            boolean r14 = r0.C(r3)
            if (r14 == 0) goto L51
            r14 = 256(0x100, float:3.59E-43)
            goto L53
        L51:
            r14 = 128(0x80, float:1.8E-43)
        L53:
            r12 = r12 | r14
        L54:
            r14 = r11 & 3072(0xc00, float:4.305E-42)
            if (r14 != 0) goto L64
            boolean r14 = r0.C(r4)
            if (r14 == 0) goto L61
            r14 = 2048(0x800, float:2.87E-42)
            goto L63
        L61:
            r14 = 1024(0x400, float:1.435E-42)
        L63:
            r12 = r12 | r14
        L64:
            r14 = r11 & 24576(0x6000, float:3.4438E-41)
            if (r14 != 0) goto L74
            boolean r14 = r0.C(r5)
            if (r14 == 0) goto L71
            r14 = 16384(0x4000, float:2.2959E-41)
            goto L73
        L71:
            r14 = 8192(0x2000, float:1.148E-41)
        L73:
            r12 = r12 | r14
        L74:
            r14 = 196608(0x30000, float:2.75506E-40)
            r14 = r14 & r11
            if (r14 != 0) goto L85
            boolean r14 = r0.C(r6)
            if (r14 == 0) goto L82
            r14 = 131072(0x20000, float:1.83671E-40)
            goto L84
        L82:
            r14 = 65536(0x10000, float:9.1835E-41)
        L84:
            r12 = r12 | r14
        L85:
            r14 = 1572864(0x180000, float:2.204052E-39)
            r14 = r14 & r11
            if (r14 != 0) goto L96
            boolean r14 = r0.C(r7)
            if (r14 == 0) goto L93
            r14 = 1048576(0x100000, float:1.469368E-39)
            goto L95
        L93:
            r14 = 524288(0x80000, float:7.34684E-40)
        L95:
            r12 = r12 | r14
        L96:
            r14 = 12582912(0xc00000, float:1.7632415E-38)
            r14 = r14 & r11
            if (r14 != 0) goto La7
            boolean r14 = r0.C(r8)
            if (r14 == 0) goto La4
            r14 = 8388608(0x800000, float:1.1754944E-38)
            goto La6
        La4:
            r14 = 4194304(0x400000, float:5.877472E-39)
        La6:
            r12 = r12 | r14
        La7:
            r14 = 100663296(0x6000000, float:2.4074124E-35)
            r14 = r14 & r11
            if (r14 != 0) goto Lb8
            boolean r14 = r0.C(r9)
            if (r14 == 0) goto Lb5
            r14 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lb7
        Lb5:
            r14 = 33554432(0x2000000, float:9.403955E-38)
        Lb7:
            r12 = r12 | r14
        Lb8:
            r14 = 805306368(0x30000000, float:4.656613E-10)
            r14 = r14 & r11
            if (r14 != 0) goto Lc9
            boolean r14 = r0.C(r10)
            if (r14 == 0) goto Lc6
            r14 = 536870912(0x20000000, float:1.0842022E-19)
            goto Lc8
        Lc6:
            r14 = 268435456(0x10000000, float:2.524355E-29)
        Lc8:
            r12 = r12 | r14
        Lc9:
            r14 = 306783379(0x12492493, float:6.34695E-28)
            r12 = r12 & r14
            r14 = 306783378(0x12492492, float:6.3469493E-28)
            if (r12 != r14) goto Ldf
            boolean r12 = r0.j()
            if (r12 != 0) goto Ld9
            goto Ldf
        Ld9:
            r0.I()
            r12 = r0
            goto L2da
        Ldf:
            O0.e r12 = O0.c.a.f14339a
            r14 = 0
            m1.a0 r15 = S.C2076l.d(r12, r14)
            long r13 = r0.f86140T
            int r13 = java.lang.Long.hashCode(r13)
            z0.J0 r14 = r0.T()
            O0.i r11 = O0.h.c(r1, r0)
            o1.g$a r17 = p291o1.InterfaceC5563g.f66765I
            r17.getClass()
            o1.E$a r1 = p291o1.InterfaceC5563g.a.f66767b
            r0.G()
            r17 = r13
            boolean r13 = r0.f86139S
            if (r13 == 0) goto L108
            r0.H(r1)
            goto L10b
        L108:
            r0.r()
        L10b:
            o1.g$a$c r1 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r15, r1, r0)
            o1.g$a$e r1 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r14, r1, r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r17)
            o1.g$a$b r13 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r0, r1, r13)
            o1.g$a$a r1 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r0, r1)
            o1.g$a$d r1 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r11, r1, r0)
            S.q r1 = S.C2086q.f18836a
            r11 = 0
            java.lang.Object r13 = p042bi.v.e0(r11, r2)
            V0.y r13 = (V0.C2558y) r13
            r14 = 489503335(0x1d2d3a67, float:2.2926553E-21)
            r0.P(r14)
            O0.i$a r14 = O0.i.a.f14365a
            r15 = 0
            if (r3 == 0) goto L169
            if (r13 == 0) goto L169
            O0.i r11 = r1.a(r14, r12)
            r17 = r0
            float r0 = p456wa.K0.f81932a
            O0.i r0 = F2.a.b(r11, r0, r0, r15)
            r11 = r12
            V0.g r12 = new V0.g
            r12.<init>(r3)
            r16 = r17
            r18 = 0
            r17 = 48
            r19 = r14
            r20 = r15
            long r14 = r13.f23313a
            r21 = r13
            r22 = r19
            r13 = r0
            r0 = r18
            p446w0.R1.a(r12, r13, r14, r16, r17)
            r12 = r16
            goto L173
        L169:
            r21 = r12
            r12 = r0
            r0 = r11
            r11 = r21
            r21 = r13
            r22 = r14
        L173:
            r12.Y(r0)
            r13 = 489516519(0x1d2d6de7, float:2.2953178E-21)
            r12.P(r13)
            if (r4 == 0) goto L1ac
            r13 = r21
            if (r13 == 0) goto L1a8
            r14 = r22
            O0.i r15 = r1.a(r14, r11)
            float r0 = p456wa.K0.f81933b
            r3 = 0
            O0.i r0 = F2.a.b(r15, r0, r0, r3)
            r16 = r12
            V0.g r12 = new V0.g
            r12.<init>(r4)
            r17 = 48
            r22 = r14
            long r14 = r13.f23313a
            r3 = r13
            r13 = r0
            r0 = r3
            r3 = r22
            p446w0.R1.a(r12, r13, r14, r16, r17)
            r12 = r16
        L1a6:
            r13 = 0
            goto L1af
        L1a8:
            r0 = r13
        L1a9:
            r3 = r22
            goto L1a6
        L1ac:
            r0 = r21
            goto L1a9
        L1af:
            r12.Y(r13)
            r13 = 489529703(0x1d2da167, float:2.2979802E-21)
            r12.P(r13)
            if (r5 == 0) goto L1d7
            if (r0 == 0) goto L1d7
            O0.i r13 = r1.a(r3, r11)
            float r14 = p456wa.K0.f81934c
            r15 = 0
            O0.i r13 = F2.a.b(r13, r14, r14, r15)
            r16 = r12
            V0.g r12 = new V0.g
            r12.<init>(r5)
            r17 = 48
            long r14 = r0.f23313a
            p446w0.R1.a(r12, r13, r14, r16, r17)
            r12 = r16
        L1d7:
            r13 = 0
            r12.Y(r13)
            r0 = 1
            java.lang.Object r13 = p042bi.v.e0(r0, r2)
            V0.y r13 = (V0.C2558y) r13
            r14 = 489546155(0x1d2de1ab, float:2.3013027E-21)
            r12.P(r14)
            O0.e r14 = O0.c.a.f14347i
            r15 = 0
            if (r6 == 0) goto L21d
            if (r13 == 0) goto L21d
            O0.i r4 = r1.a(r3, r14)
            float r5 = p456wa.K0.f81940i
            O0.i r4 = S.D0.c(r4, r15, r5, r0)
            float r5 = p456wa.K0.f81935d
            r15 = 0
            O0.i r4 = F2.a.b(r4, r5, r5, r15)
            r17 = r12
            V0.g r12 = new V0.g
            r12.<init>(r6)
            r16 = r17
            r5 = 0
            r17 = 48
            r19 = r14
            long r14 = r13.f23313a
            r6 = r13
            r13 = r4
            r4 = r6
            r6 = r5
            r5 = r19
            p446w0.R1.a(r12, r13, r14, r16, r17)
            r12 = r16
        L21b:
            r13 = 0
            goto L221
        L21d:
            r4 = r13
            r5 = r14
            r6 = r15
            goto L21b
        L221:
            r12.Y(r13)
            r13 = 489561548(0x1d2e1dcc, float:2.3044113E-21)
            r12.P(r13)
            if (r7 == 0) goto L24f
            if (r4 == 0) goto L24f
            O0.i r13 = r1.a(r3, r5)
            float r14 = p456wa.K0.f81941j
            O0.i r13 = S.D0.c(r13, r6, r14, r0)
            float r14 = p456wa.K0.f81936e
            r15 = 0
            O0.i r13 = F2.a.b(r13, r14, r14, r15)
            r16 = r12
            V0.g r12 = new V0.g
            r12.<init>(r7)
            r17 = 48
            long r14 = r4.f23313a
            p446w0.R1.a(r12, r13, r14, r16, r17)
            r12 = r16
        L24f:
            r13 = 0
            r12.Y(r13)
            r4 = 2
            java.lang.Object r4 = p042bi.v.e0(r4, r2)
            V0.y r4 = (V0.C2558y) r4
            r13 = 489579946(0x1d2e65aa, float:2.3081267E-21)
            r12.P(r13)
            if (r8 == 0) goto L285
            if (r4 == 0) goto L285
            O0.i r13 = r1.a(r3, r11)
            float r14 = p456wa.K0.f81942k
            O0.i r6 = S.D0.c(r13, r6, r14, r0)
            float r13 = p456wa.K0.f81937f
            r15 = 0
            O0.i r13 = F2.a.b(r6, r13, r13, r15)
            r16 = r12
            V0.g r12 = new V0.g
            r12.<init>(r8)
            r17 = 48
            long r14 = r4.f23313a
            p446w0.R1.a(r12, r13, r14, r16, r17)
            r12 = r16
        L285:
            r13 = 0
            r12.Y(r13)
            r4 = 489595963(0x1d2ea43b, float:2.3113613E-21)
            r12.P(r4)
            if (r9 == 0) goto L2ac
            O0.i r4 = r1.a(r3, r5)
            float r5 = p456wa.K0.f81938g
            r15 = 0
            O0.i r13 = F2.a.b(r4, r5, r5, r15)
            r16 = r12
            V0.g r12 = new V0.g
            r12.<init>(r9)
            long r14 = V0.C2558y.f23307e
            r17 = 3120(0xc30, float:4.372E-42)
            p446w0.R1.a(r12, r13, r14, r16, r17)
            r12 = r16
        L2ac:
            r13 = 0
            r12.Y(r13)
            r4 = 489608762(0x1d2ed63a, float:2.313946E-21)
            r12.P(r4)
            if (r10 == 0) goto L2d3
            O0.i r1 = r1.a(r3, r11)
            float r3 = p456wa.K0.f81939h
            r15 = 0
            O0.i r13 = F2.a.b(r1, r3, r3, r15)
            r16 = r12
            V0.g r12 = new V0.g
            r12.<init>(r10)
            long r14 = V0.C2558y.f23307e
            r17 = 3120(0xc30, float:4.372E-42)
            p446w0.R1.a(r12, r13, r14, r16, r17)
            r12 = r16
        L2d3:
            r13 = 0
            r12.Y(r13)
            r12.Y(r0)
        L2da:
            z0.S0 r12 = r12.a0()
            if (r12 == 0) goto L2f3
            wa.I0 r0 = new wa.I0
            r1 = r23
            r3 = r25
            r4 = r26
            r5 = r27
            r6 = r28
            r11 = r34
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r12.f85921d = r0
        L2f3:
            return
    }
}
