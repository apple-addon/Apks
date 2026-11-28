package Vb;

/* JADX INFO: renamed from: Vb.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2576h {
    public static final void a(com.apple.android.music.mediaapi.models.MediaEntity r35, O0.i r36, java.lang.String r37, java.lang.String r38, Sb.C2214i5 r39, p268mh.C5525w r40, p308oi.l r41, G5.f r42, p506z0.InterfaceC6988n r43, int r44) {
            r2 = r36
            r9 = r44
            r0 = 455869497(0x1b2c0439, float:1.4228871E-22)
            r1 = r43
            z0.q r7 = r1.i(r0)
            r0 = r9 & 6
            r1 = 2
            if (r0 != 0) goto L1f
            r0 = r35
            boolean r3 = r7.C(r0)
            if (r3 == 0) goto L1c
            r3 = 4
            goto L1d
        L1c:
            r3 = r1
        L1d:
            r3 = r3 | r9
            goto L22
        L1f:
            r0 = r35
            r3 = r9
        L22:
            r4 = r9 & 48
            if (r4 != 0) goto L32
            boolean r4 = r7.O(r2)
            if (r4 == 0) goto L2f
            r4 = 32
            goto L31
        L2f:
            r4 = 16
        L31:
            r3 = r3 | r4
        L32:
            r3 = r3 | 384(0x180, float:5.38E-43)
            r4 = r9 & 3072(0xc00, float:4.305E-42)
            if (r4 != 0) goto L47
            r4 = r37
            boolean r5 = r7.O(r4)
            if (r5 == 0) goto L43
            r5 = 2048(0x800, float:2.87E-42)
            goto L45
        L43:
            r5 = 1024(0x400, float:1.435E-42)
        L45:
            r3 = r3 | r5
            goto L49
        L47:
            r4 = r37
        L49:
            r5 = r9 & 24576(0x6000, float:3.4438E-41)
            if (r5 != 0) goto L5c
            r5 = r38
            boolean r6 = r7.O(r5)
            if (r6 == 0) goto L58
            r6 = 16384(0x4000, float:2.2959E-41)
            goto L5a
        L58:
            r6 = 8192(0x2000, float:1.148E-41)
        L5a:
            r3 = r3 | r6
            goto L5e
        L5c:
            r5 = r38
        L5e:
            r6 = 196608(0x30000, float:2.75506E-40)
            r6 = r6 & r9
            if (r6 != 0) goto L72
            r6 = r39
            boolean r8 = r7.O(r6)
            if (r8 == 0) goto L6e
            r8 = 131072(0x20000, float:1.83671E-40)
            goto L70
        L6e:
            r8 = 65536(0x10000, float:9.1835E-41)
        L70:
            r3 = r3 | r8
            goto L74
        L72:
            r6 = r39
        L74:
            r8 = 1572864(0x180000, float:2.204052E-39)
            r8 = r8 & r9
            r10 = r40
            if (r8 != 0) goto L87
            boolean r8 = r7.O(r10)
            if (r8 == 0) goto L84
            r8 = 1048576(0x100000, float:1.469368E-39)
            goto L86
        L84:
            r8 = 524288(0x80000, float:7.34684E-40)
        L86:
            r3 = r3 | r8
        L87:
            r8 = 12582912(0xc00000, float:1.7632415E-38)
            r8 = r8 & r9
            if (r8 != 0) goto L9b
            r8 = r41
            boolean r11 = r7.C(r8)
            if (r11 == 0) goto L97
            r11 = 8388608(0x800000, float:1.1754944E-38)
            goto L99
        L97:
            r11 = 4194304(0x400000, float:5.877472E-39)
        L99:
            r3 = r3 | r11
            goto L9d
        L9b:
            r8 = r41
        L9d:
            r11 = 100663296(0x6000000, float:2.4074124E-35)
            r11 = r11 & r9
            if (r11 != 0) goto Lb1
            r11 = r42
            boolean r12 = r7.C(r11)
            if (r12 == 0) goto Lad
            r12 = 67108864(0x4000000, float:1.5046328E-36)
            goto Laf
        Lad:
            r12 = 33554432(0x2000000, float:9.403955E-38)
        Laf:
            r3 = r3 | r12
            goto Lb3
        Lb1:
            r11 = r42
        Lb3:
            r12 = 38347923(0x2492493, float:1.4777644E-37)
            r3 = r3 & r12
            r12 = 38347922(0x2492492, float:1.4777643E-37)
            if (r3 != r12) goto Lc9
            boolean r3 = r7.j()
            if (r3 != 0) goto Lc3
            goto Lc9
        Lc3:
            r7.I()
            r0 = r2
            goto L251
        Lc9:
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            java.lang.String r23 = r0.getTitle()
            if (r23 != 0) goto Le7
            z0.S0 r12 = r7.a0()
            if (r12 == 0) goto L270
            Vb.d r0 = new Vb.d
            r1 = r35
            r3 = r4
            r4 = r5
            r5 = r6
            r7 = r8
            r6 = r10
            r8 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r12.f85921d = r0
            return
        Le7:
            r0 = r2
            java.lang.String r13 = r35.getImageUrl()
            float r12 = r35.getImageAspectRatio()
            boolean r15 = r35.isVideo()
            r2 = 0
            int r4 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            r5 = 1065353216(0x3f800000, float:1.0)
            r6 = 1
            r8 = 0
            if (r4 <= 0) goto L10c
            float r4 = r12 - r5
            float r4 = java.lang.Math.abs(r4)
            r9 = 1008981770(0x3c23d70a, float:0.01)
            int r4 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r4 <= 0) goto L10c
            r11 = r6
            goto L10d
        L10c:
            r11 = r8
        L10d:
            boolean r24 = r35.isFavorite()
            boolean r25 = r35.isExplicit()
            int r16 = com.apple.android.music.utils.C4170q0.c(r35)
            boolean r18 = Rb.I.d(r7)
            java.lang.String r4 = r35.getArtworkBGColor()
            if (r4 == 0) goto L132
            int r4 = com.apple.android.music.utils.F.o(r4)
            long r9 = F3.m.c(r4)
            V0.y r4 = new V0.y
            r4.<init>(r9)
        L130:
            r14 = r4
            goto L134
        L132:
            r4 = 0
            goto L130
        L134:
            O0.i r4 = S.C2062f1.e(r0, r5)
            float r5 = Vb.C2578i.f23941a
            O0.i r4 = S.O0.h(r4, r2, r5, r6)
            z0.E1 r5 = Rb.n.f17008c
            java.lang.Object r5 = r7.y(r5)
            bc.l r5 = (p036bc.l) r5
            float r5 = r5.f35817b
            O0.i r1 = S.O0.h(r4, r5, r2, r1)
            S.e$k r2 = S.C2057e.f18731a
            O0.e$b r4 = O0.c.a.f14348j
            S.a1 r2 = S.Y0.a(r2, r4, r7, r8)
            long r4 = r7.f86140T
            int r4 = java.lang.Long.hashCode(r4)
            z0.J0 r5 = r7.T()
            O0.i r1 = O0.h.c(r1, r7)
            o1.g$a r9 = p291o1.InterfaceC5563g.f66765I
            r9.getClass()
            o1.E$a r9 = p291o1.InterfaceC5563g.a.f66767b
            r7.G()
            boolean r10 = r7.f86139S
            if (r10 == 0) goto L174
            r7.H(r9)
            goto L177
        L174:
            r7.r()
        L177:
            o1.g$a$c r9 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r2, r9, r7)
            o1.g$a$e r2 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r5, r2, r7)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            o1.g$a$b r4 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r7, r2, r4)
            o1.g$a$a r2 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r7, r2)
            o1.g$a$d r2 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r1, r2, r7)
            z0.E1 r1 = Rb.n.f17011f
            java.lang.Object r1 = r7.y(r1)
            bc.f r1 = (p036bc.f) r1
            a0.g r9 = r1.f35685j
            long r1 = V0.C2558y.f23304b
            long r1 = Rb.C1872a.a(r1, r7, r8)
            r4 = 1996014164(0x76f8c254, float:2.5227169E33)
            r7.P(r4)
            boolean r4 = r7.f(r1)
            java.lang.Object r5 = r7.A()
            if (r4 != 0) goto L1b6
            if (r5 != r3) goto L1e7
        L1b6:
            long r4 = V0.C2558y.f23307e
            r10 = 1025758986(0x3d23d70a, float:0.04)
            long r4 = V0.C2558y.b(r4, r10)
            long r1 = F3.m.A(r4, r1)
            int r1 = F3.m.L(r1)
            com.apple.android.music.utils.F r2 = com.apple.android.music.utils.F.f51085a
            r2 = 3
            float[] r2 = new float[r2]
            android.graphics.Color.colorToHSV(r1, r2)
            r1 = r2[r6]
            r4 = 1053609165(0x3ecccccd, float:0.4)
            float r1 = r1 * r4
            r2[r6] = r1
            int r1 = android.graphics.Color.HSVToColor(r2)
            long r1 = F3.m.c(r1)
            V0.y r5 = new V0.y
            r5.<init>(r1)
            r7.t(r5)
        L1e7:
            V0.y r5 = (V0.C2558y) r5
            long r1 = r5.f23313a
            r7.Y(r8)
            r4 = 1996026438(0x76f8f246, float:2.5246162E33)
            r7.P(r4)
            boolean r4 = r7.f(r1)
            java.lang.Object r5 = r7.A()
            if (r4 != 0) goto L200
            if (r5 != r3) goto L212
        L200:
            w0.N r26 = new w0.N
            long r29 = V0.C2558y.f23311i
            r31 = r1
            r33 = r29
            r27 = r1
            r26.<init>(r27, r29, r31, r33)
            r5 = r26
            r7.t(r5)
        L212:
            r3 = r5
            w0.N r3 = (p446w0.N) r3
            r7.Y(r8)
            O0.i$a r1 = O0.i.a.f14365a
            float r2 = Vb.C2578i.f23942b
            O0.i r1 = S.C2062f1.f(r1, r2)
            float r2 = Vb.C2578i.f23944d
            long r4 = Vb.C2578i.f23945e
            O0.i r1 = K.E.a(r2, r4, r1, r9)
            Vb.g r8 = new Vb.g
            r20 = r35
            r22 = r37
            r26 = r38
            r17 = r39
            r10 = r40
            r19 = r41
            r21 = r42
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r2 = 38239887(0x2477e8f, float:1.4656532E-37)
            H0.h r2 = H0.i.c(r2, r6, r8, r7)
            r4 = 0
            r5 = 0
            r8 = 196608(0x30000, float:2.75506E-40)
            r10 = r6
            r6 = r2
            r2 = r9
            r9 = 24
            p446w0.T.a(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r7.Y(r10)
        L251:
            z0.S0 r10 = r7.a0()
            if (r10 == 0) goto L270
            Vb.e r0 = new Vb.e
            r1 = r35
            r2 = r36
            r3 = r37
            r4 = r38
            r5 = r39
            r6 = r40
            r7 = r41
            r8 = r42
            r9 = r44
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r10.f85921d = r0
        L270:
            return
    }
}
