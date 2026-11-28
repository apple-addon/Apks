package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class W0 {
    public static final void a(O0.i r37, p507z1.C7015c r38, long r39, long r41, long r43, int r45, p507z1.X r46, p308oi.a<kotlin.Unit> r47, p506z0.InterfaceC6988n r48, int r49, int r50) {
            r2 = r38
            r7 = r47
            r0 = r49
            java.lang.String r1 = "text"
            kotlin.jvm.internal.l.g(r2, r1)
            java.lang.String r1 = "onClick"
            kotlin.jvm.internal.l.g(r7, r1)
            r1 = 1487911116(0x58afb8cc, float:1.5456659E15)
            r3 = r48
            z0.q r1 = r3.i(r1)
            r3 = r50 & 1
            if (r3 == 0) goto L23
            r4 = r0 | 6
            r5 = r4
            r4 = r37
            goto L37
        L23:
            r4 = r0 & 6
            if (r4 != 0) goto L34
            r4 = r37
            boolean r5 = r1.O(r4)
            if (r5 == 0) goto L31
            r5 = 4
            goto L32
        L31:
            r5 = 2
        L32:
            r5 = r5 | r0
            goto L37
        L34:
            r4 = r37
            r5 = r0
        L37:
            r6 = r0 & 48
            if (r6 != 0) goto L47
            boolean r6 = r1.O(r2)
            if (r6 == 0) goto L44
            r6 = 32
            goto L46
        L44:
            r6 = 16
        L46:
            r5 = r5 | r6
        L47:
            r6 = r0 & 384(0x180, float:5.38E-43)
            r9 = r39
            if (r6 != 0) goto L59
            boolean r6 = r1.f(r9)
            if (r6 == 0) goto L56
            r6 = 256(0x100, float:3.59E-43)
            goto L58
        L56:
            r6 = 128(0x80, float:1.8E-43)
        L58:
            r5 = r5 | r6
        L59:
            r6 = r0 & 3072(0xc00, float:4.305E-42)
            if (r6 != 0) goto L70
            r6 = r50 & 8
            r11 = r41
            if (r6 != 0) goto L6c
            boolean r6 = r1.f(r11)
            if (r6 == 0) goto L6c
            r6 = 2048(0x800, float:2.87E-42)
            goto L6e
        L6c:
            r6 = 1024(0x400, float:1.435E-42)
        L6e:
            r5 = r5 | r6
            goto L72
        L70:
            r11 = r41
        L72:
            r6 = r0 & 24576(0x6000, float:3.4438E-41)
            if (r6 != 0) goto L89
            r6 = r50 & 16
            r13 = r43
            if (r6 != 0) goto L85
            boolean r6 = r1.f(r13)
            if (r6 == 0) goto L85
            r6 = 16384(0x4000, float:2.2959E-41)
            goto L87
        L85:
            r6 = 8192(0x2000, float:1.148E-41)
        L87:
            r5 = r5 | r6
            goto L8b
        L89:
            r13 = r43
        L8b:
            r6 = r50 & 32
            r8 = 196608(0x30000, float:2.75506E-40)
            if (r6 == 0) goto L95
            r5 = r5 | r8
        L92:
            r8 = r45
            goto La7
        L95:
            r8 = r8 & r0
            if (r8 != 0) goto L92
            r8 = r45
            boolean r16 = r1.e(r8)
            if (r16 == 0) goto La3
            r16 = 131072(0x20000, float:1.83671E-40)
            goto La5
        La3:
            r16 = 65536(0x10000, float:9.1835E-41)
        La5:
            r5 = r5 | r16
        La7:
            r16 = 1572864(0x180000, float:2.204052E-39)
            r16 = r0 & r16
            r15 = r46
            if (r16 != 0) goto Lbc
            boolean r16 = r1.O(r15)
            if (r16 == 0) goto Lb8
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Lba
        Lb8:
            r16 = 524288(0x80000, float:7.34684E-40)
        Lba:
            r5 = r5 | r16
        Lbc:
            r16 = 12582912(0xc00000, float:1.7632415E-38)
            r16 = r0 & r16
            if (r16 != 0) goto Lcf
            boolean r16 = r1.C(r7)
            if (r16 == 0) goto Lcb
            r16 = 8388608(0x800000, float:1.1754944E-38)
            goto Lcd
        Lcb:
            r16 = 4194304(0x400000, float:5.877472E-39)
        Lcd:
            r5 = r5 | r16
        Lcf:
            r16 = 4793491(0x492493, float:6.717112E-39)
            r0 = r5 & r16
            r2 = 4793490(0x492492, float:6.71711E-39)
            if (r0 != r2) goto Le8
            boolean r0 = r1.j()
            if (r0 != 0) goto Le0
            goto Le8
        Le0:
            r1.I()
            r9 = r8
            r5 = r11
            r7 = r13
            goto L32f
        Le8:
            r1.z0()
            r0 = r49 & 1
            O0.i$a r2 = O0.i.a.f14365a
            r16 = -57345(0xffffffffffff1fff, float:NaN)
            if (r0 == 0) goto L110
            boolean r0 = r1.g0()
            if (r0 == 0) goto Lfb
            goto L110
        Lfb:
            r1.I()
            r0 = r50 & 8
            if (r0 == 0) goto L104
            r5 = r5 & (-7169(0xffffffffffffe3ff, float:NaN))
        L104:
            r0 = r50 & 16
            if (r0 == 0) goto L10a
            r5 = r5 & r16
        L10a:
            r3 = r4
            r0 = r8
            r22 = r11
            r11 = r5
            goto L139
        L110:
            if (r3 == 0) goto L113
            r4 = r2
        L113:
            r0 = r50 & 8
            if (r0 == 0) goto L11a
            r5 = r5 & (-7169(0xffffffffffffe3ff, float:NaN))
            r11 = r9
        L11a:
            r0 = r50 & 16
            if (r0 == 0) goto L134
            z0.E1 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r0 = r1.y(r0)
            android.content.Context r0 = (android.content.Context) r0
            r3 = 2131099697(0x7f060031, float:1.7811755E38)
            int r0 = r0.getColor(r3)
            long r13 = F3.m.c(r0)
            r0 = r5 & r16
            r5 = r0
        L134:
            if (r6 == 0) goto L10a
            r0 = 3
            r8 = r0
            goto L10a
        L139:
            r1.Z()
            r4 = 1115079470(0x4276c32e, float:61.690605)
            r1.P(r4)
            java.lang.Object r4 = r1.A()
            z0.n$a$a r12 = p506z0.InterfaceC6988n.a.f86081a
            if (r4 != r12) goto L152
            z0.A0 r4 = new z0.A0
            r4.<init>(r0)
            r1.t(r4)
        L152:
            z0.r0 r4 = (p506z0.InterfaceC6996r0) r4
            r5 = 0
            r1.Y(r5)
            r6 = r5
            r5 = 0
            r8 = r6
            r6 = 0
            r16 = r4
            r4 = 0
            r17 = r8
            r8 = 15
            r10 = r16
            r9 = r17
            O0.i r4 = K.U.c(r3, r4, r5, r6, r7, r8)
            r27 = r3
            O0.e r3 = O0.c.a.f14339a
            m1.a0 r3 = S.C2076l.d(r3, r9)
            long r5 = r1.f86140T
            int r5 = java.lang.Long.hashCode(r5)
            z0.J0 r6 = r1.T()
            O0.i r4 = O0.h.c(r4, r1)
            o1.g$a r7 = p291o1.InterfaceC5563g.f66765I
            r7.getClass()
            o1.E$a r7 = p291o1.InterfaceC5563g.a.f66767b
            r1.G()
            boolean r8 = r1.f86139S
            if (r8 == 0) goto L193
            r1.H(r7)
            goto L196
        L193:
            r1.r()
        L196:
            o1.g$a$c r7 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r3, r7, r1)
            o1.g$a$e r3 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r6, r3, r1)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
            o1.g$a$b r5 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r1, r3, r5)
            o1.g$a$a r3 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r1, r3)
            o1.g$a$d r3 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r4, r3, r1)
            S.q r3 = S.C2086q.f18836a
            r4 = 1058381314(0x3f159e02, float:0.58444226)
            r1.P(r4)
            java.lang.Object r4 = r1.A()
            if (r4 != r12) goto L1ca
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            z0.C0 r4 = C4.f.h(r4)
            r1.t(r4)
        L1ca:
            z0.t0 r4 = (p506z0.InterfaceC7000t0) r4
            r1.Y(r9)
            r5 = r13
            int r13 = r10.p()
            r7 = 1058389005(0x3f15bc0d, float:0.5849007)
            r1.P(r7)
            r7 = 458752(0x70000, float:6.42848E-40)
            r7 = r7 & r11
            r8 = 1
            r14 = 131072(0x20000, float:1.83671E-40)
            if (r7 != r14) goto L1e4
            r7 = r8
            goto L1e5
        L1e4:
            r7 = r9
        L1e5:
            java.lang.Object r14 = r1.A()
            if (r7 != 0) goto L1ed
            if (r14 != r12) goto L1f5
        L1ed:
            Sb.U0 r14 = new Sb.U0
            r14.<init>(r0, r4, r10)
            r1.t(r14)
        L1f5:
            r16 = r14
            oi.l r16 = (p308oi.l) r16
            r1.Y(r9)
            int r7 = r11 >> 3
            r10 = r7 & 14
            r12 = r11 & 896(0x380, float:1.256E-42)
            r19 = r10 | r12
            r10 = 234881024(0xe000000, float:1.5777218E-30)
            r12 = 6
            int r11 = r11 << r12
            r10 = r10 & r11
            r10 = r10 | 384(0x180, float:5.38E-43)
            r14 = 0
            r15 = 0
            r18 = r1
            r1 = 0
            r20 = r5
            r6 = r4
            r4 = 0
            r11 = r6
            r17 = r7
            r6 = 0
            r24 = r8
            r8 = 0
            r25 = r9
            r28 = r20
            r20 = r10
            r9 = 0
            r21 = r11
            r11 = 2
            r26 = r12
            r12 = 0
            r30 = r21
            r21 = 110586(0x1affa, float:1.54964E-40)
            r31 = r2
            r34 = r3
            r36 = r17
            r32 = r28
            r2 = r39
            r17 = r46
            r28 = r0
            r0 = r38
            p446w0.S5.c(r0, r1, r2, r4, r6, r8, r9, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            r0 = r18
            r1 = 1058398050(0x3f15df62, float:0.5854398)
            r0.P(r1)
            java.lang.Object r1 = r30.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L31d
            r1 = 2132018935(0x7f1406f7, float:1.967619E38)
            java.lang.String r1 = O1.q.s(r0, r1)
            java.util.Locale r2 = java.util.Locale.ROOT
            java.lang.String r2 = r1.toUpperCase(r2)
            java.lang.String r1 = "toUpperCase(...)"
            kotlin.jvm.internal.l.f(r2, r1)
            z0.E1 r1 = Rb.n.f17010e
            java.lang.Object r1 = r0.y(r1)
            bc.g r1 = (p036bc.g) r1
            g8.a r1 = r1.f35719x
            z1.X r1 = r1.d(r0)
            kotlin.Pair r3 = new kotlin.Pair
            r4 = 0
            java.lang.Float r5 = java.lang.Float.valueOf(r4)
            long r6 = V0.C2558y.f23310h
            V0.y r8 = new V0.y
            r8.<init>(r6)
            r3.<init>(r5, r8)
            kotlin.Pair r5 = new kotlin.Pair
            r6 = 1056964608(0x3f000000, float:0.5)
            java.lang.Float r7 = java.lang.Float.valueOf(r6)
            V0.y r8 = new V0.y
            r9 = r32
            r8.<init>(r9)
            r5.<init>(r7, r8)
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.Float r6 = java.lang.Float.valueOf(r6)
            V0.y r8 = new V0.y
            r8.<init>(r9)
            r7.<init>(r6, r8)
            kotlin.Pair r6 = new kotlin.Pair
            r8 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r8 = java.lang.Float.valueOf(r8)
            V0.y r11 = new V0.y
            r11.<init>(r9)
            r6.<init>(r8, r11)
            kotlin.Pair[] r3 = new kotlin.Pair[]{r3, r5, r7, r6}
            V0.S r3 = V0.AbstractC2555v.a.b(r3)
            r5 = 0
            r6 = r31
            r7 = 6
            O0.i r11 = K.C1565w.a(r6, r3, r5, r7)
            float r3 = Sb.T0.f19811b
            float r12 = com.apple.android.music.utils.ExtensionsKt.h(r3, r0)
            r14 = 0
            r15 = 0
            r13 = 0
            r16 = 14
            O0.i r3 = S.O0.j(r11, r12, r13, r14, r15, r16)
            float r5 = Sb.T0.f19810a
            float r5 = com.apple.android.music.utils.ExtensionsKt.h(r5, r0)
            r6 = 1
            O0.i r3 = S.O0.h(r3, r4, r5, r6)
            O0.e r4 = O0.c.a.f14347i
            r5 = r34
            O0.i r3 = r5.a(r3, r4)
            r4 = r36
            r4 = r4 & 896(0x380, float:1.256E-42)
            r20 = 0
            r21 = 0
            r35 = r6
            r6 = 0
            r8 = 0
            r32 = r9
            r9 = 0
            r10 = 0
            r11 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r25 = 0
            r26 = 131064(0x1fff8, float:1.8366E-40)
            r24 = r4
            r4 = r22
            r23 = r0
            r22 = r1
            r0 = r35
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r1 = r23
        L31b:
            r6 = 0
            goto L322
        L31d:
            r1 = r0
            r4 = r22
            r0 = 1
            goto L31b
        L322:
            r1.Y(r6)
            r1.Y(r0)
            r5 = r4
            r4 = r27
            r9 = r28
            r7 = r32
        L32f:
            z0.S0 r14 = r1.a0()
            if (r14 == 0) goto L349
            Sb.V0 r0 = new Sb.V0
            r2 = r38
            r10 = r46
            r11 = r47
            r12 = r49
            r13 = r50
            r1 = r4
            r3 = r39
            r0.<init>(r1, r2, r3, r5, r7, r9, r10, r11, r12, r13)
            r14.f85921d = r0
        L349:
            return
    }
}
