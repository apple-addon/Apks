package Vb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class F0 {
    public static final void a(O0.i r37, java.lang.String r38, java.lang.String r39, java.util.Map r40, java.util.Map r41, p199j7.a r42, p308oi.l r43, p506z0.InterfaceC6988n r44, int r45) {
            r1 = r37
            r2 = r38
            r0 = r40
            r12 = r41
            r3 = -1700900110(0xffffffff9a9e52f2, float:-6.5481274E-23)
            r4 = r44
            z0.q r9 = r4.i(r3)
            boolean r3 = r9.O(r1)
            if (r3 == 0) goto L19
            r3 = 4
            goto L1a
        L19:
            r3 = 2
        L1a:
            r3 = r45 | r3
            boolean r4 = r9.O(r2)
            if (r4 == 0) goto L25
            r4 = 32
            goto L27
        L25:
            r4 = 16
        L27:
            r3 = r3 | r4
            r5 = r39
            boolean r4 = r9.O(r5)
            if (r4 == 0) goto L33
            r4 = 256(0x100, float:3.59E-43)
            goto L35
        L33:
            r4 = 128(0x80, float:1.8E-43)
        L35:
            r3 = r3 | r4
            boolean r4 = r9.C(r0)
            if (r4 == 0) goto L3f
            r4 = 2048(0x800, float:2.87E-42)
            goto L41
        L3f:
            r4 = 1024(0x400, float:1.435E-42)
        L41:
            r3 = r3 | r4
            boolean r4 = r9.C(r12)
            if (r4 == 0) goto L4b
            r4 = 16384(0x4000, float:2.2959E-41)
            goto L4d
        L4b:
            r4 = 8192(0x2000, float:1.148E-41)
        L4d:
            r3 = r3 | r4
            r4 = 196608(0x30000, float:2.75506E-40)
            r3 = r3 | r4
            r7 = r43
            boolean r4 = r9.C(r7)
            if (r4 == 0) goto L5c
            r4 = 1048576(0x100000, float:1.469368E-39)
            goto L5e
        L5c:
            r4 = 524288(0x80000, float:7.34684E-40)
        L5e:
            r29 = r3 | r4
            r3 = 599187(0x92493, float:8.3964E-40)
            r3 = r29 & r3
            r4 = 599186(0x92492, float:8.39638E-40)
            if (r3 != r4) goto L78
            boolean r3 = r9.j()
            if (r3 != 0) goto L71
            goto L78
        L71:
            r9.I()
            r6 = r42
            goto L356
        L78:
            j7.a r30 = p199j7.a.SPECIFIC_RECTANGLE
            z0.E1 r3 = Rb.n.f17008c
            java.lang.Object r4 = r9.y(r3)
            bc.l r4 = (p036bc.l) r4
            boolean r4 = r4.f35827m
            if (r4 == 0) goto L89
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r4 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.WIDE_21x9
            goto L8b
        L89:
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r4 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.TALL_3x4
        L8b:
            if (r12 == 0) goto L98
            java.lang.String r8 = r4.getTitle()
            java.lang.Object r8 = r12.get(r8)
            com.apple.android.music.mediaapi.models.internals.EditorialVideo r8 = (com.apple.android.music.mediaapi.models.internals.EditorialVideo) r8
            goto L99
        L98:
            r8 = 0
        L99:
            r10 = -2066057616(0xffffffff84da7670, float:-5.136032E-36)
            r9.P(r10)
            java.lang.Object r10 = r9.A()
            z0.n$a$a r11 = p506z0.InterfaceC6988n.a.f86081a
            if (r10 != r11) goto Lb3
            ja.u0 r10 = p202ja.C5143u0.f60961a
            r10.getClass()
            Qj.b0 r10 = p202ja.C5143u0.l()
            r9.t(r10)
        Lb3:
            Qj.g r10 = (Qj.InterfaceC1832g) r10
            r11 = 0
            r9.Y(r11)
            java.lang.Boolean r13 = java.lang.Boolean.TRUE
            r14 = 48
            z0.t0 r10 = p333q3.b.b(r10, r13, r9, r14)
            java.lang.Object r13 = r10.getValue()
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto Ld5
            if (r8 == 0) goto Ld5
            java.lang.String r13 = r8.getPreviewFrameImageUrl()
        Ld3:
            r14 = r13
            goto L105
        Ld5:
            if (r0 == 0) goto Led
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r13 = r4.getFallbackArt()
            java.lang.String r13 = r13.getTitle()
            java.lang.Object r13 = r0.get(r13)
            com.apple.android.music.mediaapi.models.internals.Artwork r13 = (com.apple.android.music.mediaapi.models.internals.Artwork) r13
            if (r13 == 0) goto Led
            java.lang.String r13 = r13.getUrl()
            if (r13 != 0) goto Ld3
        Led:
            if (r0 == 0) goto L104
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r13 = r4.getFallbackArt()
            java.lang.String r13 = r13.getTitle()
            java.lang.Object r13 = r0.get(r13)
            com.apple.android.music.mediaapi.models.internals.Artwork r13 = (com.apple.android.music.mediaapi.models.internals.Artwork) r13
            if (r13 == 0) goto L104
            java.lang.String r13 = r13.getUrl()
            goto Ld3
        L104:
            r14 = 0
        L105:
            java.lang.Object r13 = r10.getValue()
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto L118
            if (r8 == 0) goto L118
            java.lang.String r4 = r8.getPreviewFrameArtworkBGColor()
            goto L14b
        L118:
            if (r0 == 0) goto L133
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r13 = r4.getFallbackArt()
            java.lang.String r13 = r13.getTitle()
            java.lang.Object r13 = r0.get(r13)
            com.apple.android.music.mediaapi.models.internals.Artwork r13 = (com.apple.android.music.mediaapi.models.internals.Artwork) r13
            if (r13 == 0) goto L133
            java.lang.String r13 = r13.getBgColor()
            if (r13 != 0) goto L131
            goto L133
        L131:
            r4 = r13
            goto L14b
        L133:
            if (r0 == 0) goto L14a
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r4 = r4.getFallbackArt()
            java.lang.String r4 = r4.getTitle()
            java.lang.Object r4 = r0.get(r4)
            com.apple.android.music.mediaapi.models.internals.Artwork r4 = (com.apple.android.music.mediaapi.models.internals.Artwork) r4
            if (r4 == 0) goto L14a
            java.lang.String r4 = r4.getBgColor()
            goto L14b
        L14a:
            r4 = 0
        L14b:
            if (r4 == 0) goto L15d
            int r4 = com.apple.android.music.utils.F.o(r4)
            long r6 = F3.m.c(r4)
            V0.y r4 = new V0.y
            r4.<init>(r6)
            r20 = r4
            goto L15f
        L15d:
            r20 = 0
        L15f:
            java.lang.Object r4 = r10.getValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L172
            if (r8 == 0) goto L172
            java.lang.String r4 = r8.getHlsVideoUrl()
            goto L173
        L172:
            r4 = 0
        L173:
            z0.E1 r6 = Rb.n.f17011f
            java.lang.Object r7 = r9.y(r6)
            bc.f r7 = (p036bc.f) r7
            a0.g r7 = r7.f35684i
            O0.i r7 = Kf.f.f(r1, r7)
            O0.e r8 = O0.c.a.f14346h
            m1.a0 r10 = S.C2076l.d(r8, r11)
            long r11 = r9.f86140T
            int r11 = java.lang.Long.hashCode(r11)
            z0.J0 r12 = r9.T()
            O0.i r7 = O0.h.c(r7, r9)
            o1.g$a r13 = p291o1.InterfaceC5563g.f66765I
            r13.getClass()
            o1.E$a r13 = p291o1.InterfaceC5563g.a.f66767b
            r9.G()
            boolean r15 = r9.f86139S
            if (r15 == 0) goto L1a7
            r9.H(r13)
            goto L1aa
        L1a7:
            r9.r()
        L1aa:
            o1.g$a$c r15 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r10, r15, r9)
            o1.g$a$e r10 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r12, r10, r9)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            o1.g$a$b r12 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r9, r11, r12)
            o1.g$a$a r11 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r9, r11)
            r31 = r11
            o1.g$a$d r11 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r7, r11, r9)
            S.q r7 = S.C2086q.f18836a
            java.lang.String r19 = r30.a()
            java.lang.Object r3 = r9.y(r3)
            bc.l r3 = (p036bc.l) r3
            float r3 = r3.l
            java.lang.Object r6 = r9.y(r6)
            bc.f r6 = (p036bc.f) r6
            a0.g r6 = r6.f35684i
            r24 = 0
            r26 = 0
            r16 = r13
            r13 = 0
            r17 = r15
            r15 = 0
            r18 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r27 = 0
            r28 = 3877(0xf25, float:5.433E-42)
            r25 = r16
            r16 = r3
            r3 = r25
            r25 = r17
            r17 = r6
            r6 = r25
            r25 = r9
            Sb.G1.a(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r13 = -1967080367(0xffffffff8ac0bc51, float:-1.8559764E-32)
            r9.P(r13)
            if (r4 == 0) goto L240
            O0.i r7 = r7.b()
            int r13 = r29 << 3
            r14 = r13 & 896(0x380, float:1.256E-42)
            r14 = r14 | 24576(0x6000, float:3.4438E-41)
            r13 = r13 & 7168(0x1c00, float:1.0045E-41)
            r13 = r13 | r14
            r14 = 3670016(0x380000, float:5.142788E-39)
            r14 = r29 & r14
            r13 = r13 | r14
            r17 = r6
            java.lang.String r6 = "PosterItem"
            r2 = r7
            r7 = 0
            r14 = r11
            r11 = 32
            r32 = r3
            r3 = r4
            r15 = r8
            r34 = r10
            r10 = r13
            r36 = r14
            r33 = r17
            r35 = r31
            r13 = 0
            r14 = 0
            r4 = r38
            r8 = r43
            Sb.V1.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            goto L24d
        L240:
            r32 = r3
            r33 = r6
            r15 = r8
            r34 = r10
            r36 = r11
            r35 = r31
            r13 = 0
            r14 = 0
        L24d:
            r9.Y(r14)
            r2 = -1967067085(0xffffffff8ac0f033, float:-1.857928E-32)
            r9.P(r2)
            if (r38 == 0) goto L34c
            O0.i$a r3 = O0.i.a.f14365a
            r4 = 2131166676(0x7f0705d4, float:1.7947604E38)
            float r4 = E1.M.f(r9, r4)
            O0.i r4 = S.C2062f1.f(r3, r4)
            r5 = 1065353216(0x3f800000, float:1.0)
            O0.i r4 = S.C2062f1.e(r4, r5)
            r6 = 0
            java.lang.Float r7 = java.lang.Float.valueOf(r6)
            long r10 = V0.C2558y.f23310h
            V0.y r8 = new V0.y
            r8.<init>(r10)
            kotlin.Pair r10 = new kotlin.Pair
            r10.<init>(r7, r8)
            r7 = 1056964608(0x3f000000, float:0.5)
            java.lang.Float r7 = java.lang.Float.valueOf(r7)
            r8 = 2131099712(0x7f060040, float:1.7811785E38)
            r44 = r3
            long r2 = p411u1.a.a(r9, r8)
            V0.y r8 = new V0.y
            r8.<init>(r2)
            kotlin.Pair r2 = new kotlin.Pair
            r2.<init>(r7, r8)
            java.lang.Float r3 = java.lang.Float.valueOf(r5)
            r5 = 2131099715(0x7f060043, float:1.7811791E38)
            long r7 = p411u1.a.a(r9, r5)
            V0.y r5 = new V0.y
            r5.<init>(r7)
            kotlin.Pair r7 = new kotlin.Pair
            r7.<init>(r3, r5)
            kotlin.Pair[] r2 = new kotlin.Pair[]{r10, r2, r7}
            r3 = 14
            V0.S r2 = V0.AbstractC2555v.a.h(r2, r6, r6, r3)
            r5 = 6
            O0.i r2 = K.C1565w.a(r4, r2, r13, r5)
            m1.a0 r4 = S.C2076l.d(r15, r14)
            long r5 = r9.f86140T
            int r5 = java.lang.Long.hashCode(r5)
            z0.J0 r6 = r9.T()
            O0.i r2 = O0.h.c(r2, r9)
            r9.G()
            boolean r7 = r9.f86139S
            if (r7 == 0) goto L2da
            r7 = r32
            r9.H(r7)
        L2d7:
            r7 = r33
            goto L2de
        L2da:
            r9.r()
            goto L2d7
        L2de:
            p506z0.H1.c(r4, r7, r9)
            r4 = r34
            p506z0.H1.c(r6, r4, r9)
            r4 = r35
            J3.C1366x.f(r5, r9, r12, r9, r4)
            r4 = r36
            p506z0.H1.c(r2, r4, r9)
            float r2 = Vb.G0.f23760a
            r4 = r44
            O0.i r2 = S.O0.f(r4, r2)
            z0.E1 r4 = Rb.n.f17010e
            java.lang.Object r4 = r9.y(r4)
            bc.g r4 = (p036bc.g) r4
            g8.a r4 = r4.f35716t
            z1.X r22 = r4.d(r9)
            long r4 = V0.C2558y.f23307e
            r6 = r14
            K1.h r14 = new K1.h
            r7 = 3
            r14.<init>(r7)
            int r7 = r29 >> 3
            r3 = r3 & r7
            r3 = r3 | 432(0x1b0, float:6.05E-43)
            r20 = 0
            r21 = 0
            r8 = r6
            r6 = 0
            r10 = r8
            r8 = 0
            r23 = r9
            r9 = 0
            r11 = r10
            r10 = 0
            r13 = r11
            r11 = 0
            r15 = r13
            r13 = 0
            r17 = r15
            r15 = 0
            r18 = r17
            r17 = 2
            r19 = r18
            r18 = 0
            r24 = r19
            r19 = 3
            r25 = 24960(0x6180, float:3.4976E-41)
            r26 = 109560(0x1abf8, float:1.53526E-40)
            r24 = r3
            r0 = 1
            r3 = r2
            r2 = r38
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r9 = r23
            r9.Y(r0)
            r8 = 0
            goto L34e
        L34c:
            r0 = 1
            r8 = r14
        L34e:
            r9.Y(r8)
            r9.Y(r0)
            r6 = r30
        L356:
            z0.S0 r9 = r9.a0()
            if (r9 == 0) goto L36f
            Vb.E0 r0 = new Vb.E0
            r2 = r38
            r3 = r39
            r4 = r40
            r5 = r41
            r7 = r43
            r8 = r45
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f85921d = r0
        L36f:
            return
    }
}
