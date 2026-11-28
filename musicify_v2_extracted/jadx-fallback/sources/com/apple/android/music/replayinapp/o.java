package com.apple.android.music.replayinapp;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class o {
    public static final void a(com.apple.android.music.replayinapp.s r29, com.apple.android.music.replayinapp.r r30, com.apple.android.music.replayinapp.b r31, com.apple.android.music.mediaapi.models.MediaEntity r32, p456wa.B0 r33, p456wa.E0 r34, p308oi.l r35, p308oi.l r36, p308oi.l r37, p308oi.q r38, p308oi.q r39, p308oi.p r40, p308oi.p r41, p308oi.a r42, p308oi.l r43, p506z0.InterfaceC6988n r44, int r45) {
            r1 = r29
            r2 = r30
            r3 = r31
            r6 = r34
            r7 = r35
            r8 = r36
            r9 = r37
            r10 = r38
            r11 = r39
            r12 = r40
            r13 = r41
            r0 = r42
            r15 = r43
            java.lang.String r4 = "yearSelectorUiState"
            kotlin.jvm.internal.l.g(r1, r4)
            java.lang.String r4 = "tabBarUiState"
            kotlin.jvm.internal.l.g(r2, r4)
            java.lang.String r4 = "mainContentUiState"
            kotlin.jvm.internal.l.g(r3, r4)
            java.lang.String r4 = "shaderBitmapHolder"
            kotlin.jvm.internal.l.g(r6, r4)
            java.lang.String r4 = "onYearSelected"
            kotlin.jvm.internal.l.g(r7, r4)
            java.lang.String r4 = "onTabSelected"
            kotlin.jvm.internal.l.g(r8, r4)
            java.lang.String r4 = "onHeaderClicked"
            kotlin.jvm.internal.l.g(r9, r4)
            java.lang.String r4 = "onLockupClicked"
            kotlin.jvm.internal.l.g(r10, r4)
            java.lang.String r4 = "onLockupLongClicked"
            kotlin.jvm.internal.l.g(r11, r4)
            java.lang.String r4 = "onHighlightReelClicked"
            kotlin.jvm.internal.l.g(r12, r4)
            java.lang.String r4 = "onLockupShareClicked"
            kotlin.jvm.internal.l.g(r13, r4)
            java.lang.String r4 = "onRetryButtonClicked"
            kotlin.jvm.internal.l.g(r0, r4)
            java.lang.String r4 = "onAppBarActionItemClicked"
            kotlin.jvm.internal.l.g(r15, r4)
            r4 = 626669466(0x255a379a, float:1.8927324E-16)
            r5 = r44
            z0.q r4 = r5.i(r4)
            boolean r5 = r4.O(r1)
            r16 = 4
            if (r5 == 0) goto L6f
            r5 = r16
            goto L70
        L6f:
            r5 = 2
        L70:
            r5 = r45 | r5
            boolean r17 = r4.O(r2)
            r18 = 16
            r19 = 32
            if (r17 == 0) goto L7f
            r17 = r19
            goto L81
        L7f:
            r17 = r18
        L81:
            r5 = r5 | r17
            boolean r17 = r4.O(r3)
            r20 = 128(0x80, float:1.8E-43)
            r21 = 256(0x100, float:3.59E-43)
            if (r17 == 0) goto L90
            r17 = r21
            goto L92
        L90:
            r17 = r20
        L92:
            r5 = r5 | r17
            r14 = r32
            boolean r17 = r4.C(r14)
            r22 = 1024(0x400, float:1.435E-42)
            r23 = 2048(0x800, float:2.87E-42)
            if (r17 == 0) goto La3
            r17 = r23
            goto La5
        La3:
            r17 = r22
        La5:
            r5 = r5 | r17
            r2 = r33
            boolean r17 = r4.O(r2)
            r24 = 8192(0x2000, float:1.148E-41)
            r25 = 16384(0x4000, float:2.2959E-41)
            if (r17 == 0) goto Lb6
            r17 = r25
            goto Lb8
        Lb6:
            r17 = r24
        Lb8:
            r5 = r5 | r17
            boolean r17 = r4.C(r6)
            if (r17 == 0) goto Lc3
            r17 = 131072(0x20000, float:1.83671E-40)
            goto Lc5
        Lc3:
            r17 = 65536(0x10000, float:9.1835E-41)
        Lc5:
            r5 = r5 | r17
            boolean r17 = r4.C(r7)
            if (r17 == 0) goto Ld0
            r17 = 1048576(0x100000, float:1.469368E-39)
            goto Ld2
        Ld0:
            r17 = 524288(0x80000, float:7.34684E-40)
        Ld2:
            r5 = r5 | r17
            boolean r17 = r4.C(r8)
            if (r17 == 0) goto Ldd
            r17 = 8388608(0x800000, float:1.1754944E-38)
            goto Ldf
        Ldd:
            r17 = 4194304(0x400000, float:5.877472E-39)
        Ldf:
            r5 = r5 | r17
            boolean r17 = r4.C(r9)
            if (r17 == 0) goto Lea
            r17 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lec
        Lea:
            r17 = 33554432(0x2000000, float:9.403955E-38)
        Lec:
            r5 = r5 | r17
            boolean r17 = r4.C(r10)
            if (r17 == 0) goto Lf7
            r17 = 536870912(0x20000000, float:1.0842022E-19)
            goto Lf9
        Lf7:
            r17 = 268435456(0x10000000, float:2.524355E-29)
        Lf9:
            r5 = r5 | r17
            boolean r17 = r4.C(r11)
            if (r17 == 0) goto L102
            goto L104
        L102:
            r16 = 2
        L104:
            boolean r17 = r4.C(r12)
            if (r17 == 0) goto L10c
            r18 = r19
        L10c:
            r16 = r16 | r18
            boolean r17 = r4.C(r13)
            if (r17 == 0) goto L116
            r20 = r21
        L116:
            r16 = r16 | r20
            boolean r17 = r4.C(r0)
            if (r17 == 0) goto L120
            r22 = r23
        L120:
            r16 = r16 | r22
            boolean r17 = r4.C(r15)
            if (r17 == 0) goto L12a
            r24 = r25
        L12a:
            r2 = r16 | r24
            r16 = 306783379(0x12492493, float:6.34695E-28)
            r5 = r5 & r16
            r3 = 306783378(0x12492492, float:6.3469493E-28)
            if (r5 != r3) goto L149
            r3 = r2 & 9363(0x2493, float:1.312E-41)
            r5 = 9362(0x2492, float:1.3119E-41)
            if (r3 != r5) goto L149
            boolean r3 = r4.j()
            if (r3 != 0) goto L143
            goto L149
        L143:
            r4.I()
        L146:
            r3 = r4
            goto L22f
        L149:
            boolean r3 = r1 instanceof com.apple.android.music.replayinapp.s.b
            r5 = 0
            if (r3 == 0) goto L15d
            r2 = -1943071917(0xffffffff8c2f1353, float:-1.3487325E-31)
            r4.P(r2)
            r2 = 0
            r3 = 1
            Sb.E1.a(r2, r4, r5, r3)
            r4.Y(r5)
            goto L146
        L15d:
            boolean r3 = r1 instanceof com.apple.android.music.replayinapp.s.c
            if (r3 == 0) goto L17d
            r2 = -1942974546(0xffffffff8c308fae, float:-1.3601784E-31)
            r4.P(r2)
            r17 = 0
            r18 = 0
            r16 = 0
            r20 = 0
            r21 = 7
            r19 = r4
            Sb.C2189f1.c(r16, r17, r18, r19, r20, r21)
            r3 = r19
            r3.Y(r5)
            goto L22f
        L17d:
            r3 = r4
            boolean r4 = r1 instanceof com.apple.android.music.replayinapp.s.a
            if (r4 == 0) goto L199
            r4 = -1942753578(0xffffffff8c33eed6, float:-1.386153E-31)
            r3.P(r4)
            r4 = r1
            com.apple.android.music.replayinapp.s$a r4 = (com.apple.android.music.replayinapp.s.a) r4
            int r2 = r2 >> 6
            r2 = r2 & 112(0x70, float:1.57E-43)
            java.util.List<com.apple.android.music.mediaapi.models.Error> r4 = r4.f48548a
            Sb.C2189f1.d(r4, r0, r3, r2, r5)
            r3.Y(r5)
            goto L22f
        L199:
            boolean r2 = r1 instanceof com.apple.android.music.replayinapp.s.d
            if (r2 == 0) goto L262
            r2 = -1942373704(0xffffffff8c39bab8, float:-1.430807E-31)
            r3.P(r2)
            O0.i$a r2 = O0.i.a.f14365a
            r4 = 1065353216(0x3f800000, float:1.0)
            O0.i r2 = S.C2062f1.d(r2, r4)
            O0.e r4 = O0.c.a.f14339a
            m1.a0 r4 = S.C2076l.d(r4, r5)
            long r5 = r3.f86140T
            int r5 = java.lang.Long.hashCode(r5)
            z0.J0 r6 = r3.T()
            O0.i r2 = O0.h.c(r2, r3)
            o1.g$a r17 = p291o1.InterfaceC5563g.f66765I
            r17.getClass()
            o1.E$a r0 = p291o1.InterfaceC5563g.a.f66767b
            r3.G()
            boolean r1 = r3.f86139S
            if (r1 == 0) goto L1d1
            r3.H(r0)
            goto L1d4
        L1d1:
            r3.r()
        L1d4:
            o1.g$a$c r0 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r4, r0, r3)
            o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r6, r0, r3)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            o1.g$a$b r1 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r3, r0, r1)
            o1.g$a$a r0 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r3, r0)
            o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r2, r0, r3)
            mh.w r4 = Gj.f.m(r3)
            z0.E1 r0 = Rb.n.f17007b
            z0.P0 r0 = r0.b(r4)
            r1 = r0
            wa.X r0 = new wa.X
            r5 = r29
            r2 = r30
            r27 = r1
            r26 = r3
            r6 = r7
            r1 = r14
            r3 = r31
            r7 = r33
            r14 = r13
            r13 = r12
            r12 = r11
            r11 = r10
            r10 = r9
            r9 = r8
            r8 = r34
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r1 = 2139576127(0x7f87573f, float:NaN)
            r3 = r26
            r2 = 1
            H0.h r0 = H0.i.c(r1, r2, r0, r3)
            r1 = 56
            r4 = r27
            p506z0.F.a(r4, r0, r3, r1)
            r3.Y(r2)
            r0 = 0
            r3.Y(r0)
        L22f:
            z0.S0 r0 = r3.a0()
            if (r0 == 0) goto L261
            r1 = r0
            wa.V r0 = new wa.V
            r2 = r30
            r3 = r31
            r4 = r32
            r5 = r33
            r6 = r34
            r7 = r35
            r8 = r36
            r9 = r37
            r10 = r38
            r11 = r39
            r12 = r40
            r13 = r41
            r14 = r42
            r15 = r43
            r16 = r45
            r28 = r1
            r1 = r29
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r1 = r28
            r1.f85921d = r0
        L261:
            return
        L262:
            r0 = r5
            r1 = -1863791221(0xffffffff90e8cd8b, float:-9.1824554E-29)
            ai.n r0 = J3.A.a(r1, r3, r0)
            throw r0
    }
}
