package com.apple.android.music.player2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class D0 {
    public static final void a(O0.i r18, boolean r19, p308oi.a r20, com.apple.android.music.player2.H.a r21, boolean r22, p506z0.InterfaceC6988n r23, int r24, int r25) {
            r3 = r20
            r4 = r21
            r0 = r24
            r1 = 2
            java.lang.String r2 = "onClick"
            kotlin.jvm.internal.l.g(r3, r2)
            r2 = 183227289(0xaebd399, float:2.2709271E-32)
            r5 = r23
            z0.q r2 = r5.i(r2)
            r10 = r18
            boolean r5 = r2.O(r10)
            if (r5 == 0) goto L1f
            r5 = 4
            goto L20
        L1f:
            r5 = r1
        L20:
            r5 = r5 | r0
            boolean r6 = r2.C(r3)
            r7 = 256(0x100, float:3.59E-43)
            if (r6 == 0) goto L2b
            r6 = r7
            goto L2d
        L2b:
            r6 = 128(0x80, float:1.8E-43)
        L2d:
            r5 = r5 | r6
            boolean r6 = r2.O(r4)
            if (r6 == 0) goto L37
            r6 = 2048(0x800, float:2.87E-42)
            goto L39
        L37:
            r6 = 1024(0x400, float:1.435E-42)
        L39:
            r5 = r5 | r6
            r6 = r25 & 16
            if (r6 == 0) goto L43
            r5 = r5 | 24576(0x6000, float:3.4438E-41)
        L40:
            r8 = r22
            goto L55
        L43:
            r8 = r0 & 24576(0x6000, float:3.4438E-41)
            if (r8 != 0) goto L40
            r8 = r22
            boolean r9 = r2.c(r8)
            if (r9 == 0) goto L52
            r9 = 16384(0x4000, float:2.2959E-41)
            goto L54
        L52:
            r9 = 8192(0x2000, float:1.148E-41)
        L54:
            r5 = r5 | r9
        L55:
            r9 = 196608(0x30000, float:2.75506E-40)
            r11 = r5 | r9
            r5 = 74899(0x12493, float:1.04956E-40)
            r5 = r5 & r11
            r9 = 74898(0x12492, float:1.04954E-40)
            if (r5 != r9) goto L70
            boolean r5 = r2.j()
            if (r5 != 0) goto L69
            goto L70
        L69:
            r2.I()
            r9 = r2
            r5 = r8
            goto L152
        L70:
            if (r6 == 0) goto L74
            r13 = 1
            goto L75
        L74:
            r13 = r8
        L75:
            java.lang.Object r5 = r2.A()
            z0.n$a$a r6 = p506z0.InterfaceC6988n.a.f86081a
            if (r5 != r6) goto L87
            z0.S r5 = p506z0.V.f85954a
            ei.e r5 = r2.p()
            z0.e1 r5 = I.B0.f(r5, r2)
        L87:
            Nj.G r5 = (Nj.G) r5
            r8 = 297793664(0x11bff880, float:3.0287637E-28)
            r2.P(r8)
            java.lang.Object r8 = r2.A()
            if (r8 != r6) goto L9d
            r8 = 0
            I.c r8 = I.C1235e.a(r8)
            r2.t(r8)
        L9d:
            I.c r8 = (I.C1231c) r8
            r9 = 0
            r2.Y(r9)
            r14 = 297795648(0x11c00040, float:3.0292413E-28)
            r2.P(r14)
            boolean r14 = r2.C(r5)
            boolean r15 = r2.C(r8)
            r14 = r14 | r15
            java.lang.Object r15 = r2.A()
            if (r14 != 0) goto Lbe
            if (r15 != r6) goto Lbb
            goto Lbe
        Lbb:
            r14 = r19
            goto Lc8
        Lbe:
            com.apple.android.music.player2.x0 r15 = new com.apple.android.music.player2.x0
            r14 = r19
            r15.<init>(r5, r8, r14)
            r2.t(r15)
        Lc8:
            oi.a r15 = (p308oi.a) r15
            r2.Y(r9)
            r5 = 297804832(0x11c02420, float:3.0314523E-28)
            r2.P(r5)
            r5 = 0
            boolean r16 = r2.C(r5)
            boolean r17 = r2.O(r15)
            r16 = r16 | r17
            java.lang.Object r12 = r2.A()
            if (r16 != 0) goto Le6
            if (r12 != r6) goto Lee
        Le6:
            com.apple.android.music.player2.z0 r12 = new com.apple.android.music.player2.z0
            r12.<init>(r15, r5)
            r2.t(r12)
        Lee:
            oi.p r12 = (p308oi.p) r12
            r2.Y(r9)
            p506z0.V.g(r5, r12, r2)
            if (r13 == 0) goto Lfb
            long r9 = r4.f47265c
            goto Lfd
        Lfb:
            long r9 = r4.f47266d
        Lfd:
            r5 = 297814596(0x11c04a44, float:3.0338028E-28)
            r2.P(r5)
            r5 = r11 & 896(0x380, float:1.256E-42)
            if (r5 != r7) goto L109
            r5 = 1
            goto L10a
        L109:
            r5 = 0
        L10a:
            boolean r7 = r2.O(r15)
            r5 = r5 | r7
            java.lang.Object r7 = r2.A()
            if (r5 != 0) goto L117
            if (r7 != r6) goto L11f
        L117:
            Rb.F r7 = new Rb.F
            r7.<init>(r3, r1, r15)
            r2.t(r7)
        L11f:
            r1 = r7
            oi.a r1 = (p308oi.a) r1
            r5 = 0
            r2.Y(r5)
            com.apple.android.music.player2.B0 r4 = new com.apple.android.music.player2.B0
            r7 = r21
            r6 = r8
            r8 = r9
            r5 = r14
            r4.<init>(r5, r6, r7, r8)
            r5 = -1834824(0xffffffffffe400b8, float:NaN)
            r6 = 1
            H0.h r8 = H0.i.c(r5, r6, r4, r2)
            r4 = r11 & 14
            r4 = r4 | 24576(0x6000, float:3.4438E-41)
            int r5 = r11 >> 6
            r5 = r5 & 112(0x70, float:1.57E-43)
            r4 = r4 | r5
            int r5 = r11 >> 3
            r5 = r5 & 7168(0x1c00, float:1.0045E-41)
            r10 = r4 | r5
            r4 = r18
            r5 = r21
            r6 = r1
            r9 = r2
            r7 = r13
            com.apple.android.music.player2.G.b(r4, r5, r6, r7, r8, r9, r10)
            r5 = r7
        L152:
            z0.S0 r8 = r9.a0()
            if (r8 == 0) goto L169
            com.apple.android.music.player2.y0 r0 = new com.apple.android.music.player2.y0
            r1 = r18
            r2 = r19
            r4 = r21
            r6 = r24
            r7 = r25
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f85921d = r0
        L169:
            return
    }
}
