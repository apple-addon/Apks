package com.apple.android.music.player2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class r implements p308oi.r<U.InterfaceC2404d, java.lang.Integer, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f47457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<com.apple.android.music.player2.l0, java.lang.Integer, kotlin.Unit> f47458b;

    public r(java.util.ArrayList r1, p308oi.p r2) {
            r0 = this;
            r0.<init>()
            r0.f47457a = r1
            r0.f47458b = r2
            return
    }

    @Override // p308oi.r
    public final kotlin.Unit invoke(U.InterfaceC2404d r40, java.lang.Integer r41, p506z0.InterfaceC6988n r42, java.lang.Integer r43) {
            r39 = this;
            r0 = r39
            r1 = r40
            U.d r1 = (U.InterfaceC2404d) r1
            r2 = r41
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r8 = r42
            z0.n r8 = (p506z0.InterfaceC6988n) r8
            r3 = r43
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.String r4 = "$this$items"
            kotlin.jvm.internal.l.g(r1, r4)
            r1 = r3 & 48
            if (r1 != 0) goto L2f
            boolean r1 = r8.e(r2)
            if (r1 == 0) goto L2c
            r1 = 32
            goto L2e
        L2c:
            r1 = 16
        L2e:
            r3 = r3 | r1
        L2f:
            r1 = r3 & 145(0x91, float:2.03E-43)
            r3 = 144(0x90, float:2.02E-43)
            if (r1 != r3) goto L41
            boolean r1 = r8.j()
            if (r1 != 0) goto L3c
            goto L41
        L3c:
            r8.I()
            goto L42e
        L41:
            java.util.ArrayList r1 = r0.f47457a
            java.lang.Object r1 = r1.get(r2)
            com.apple.android.music.player2.p r1 = (com.apple.android.music.player2.EnumC3999p) r1
            z0.E1 r2 = p312p1.C5675o0.f67966h
            java.lang.Object r2 = r8.y(r2)
            O1.c r2 = (O1.c) r2
            float r2 = r2.y1()
            O0.i$a r11 = O0.i.a.f14365a
            r12 = 1065353216(0x3f800000, float:1.0)
            O0.i r3 = S.C2062f1.e(r11, r12)
            r13 = 0
            r14 = 3
            O0.i r15 = S.C2062f1.v(r3, r13, r14)
            r3 = 2034582723(0x794544c3, float:6.401732E34)
            r8.P(r3)
            oi.p<com.apple.android.music.player2.l0, java.lang.Integer, kotlin.Unit> r0 = r0.f47458b
            boolean r3 = r8.O(r0)
            boolean r4 = r8.O(r1)
            r3 = r3 | r4
            java.lang.Object r4 = r8.A()
            if (r3 != 0) goto L7e
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r4 != r3) goto L87
        L7e:
            Gj.m r4 = new Gj.m
            r3 = 4
            r4.<init>(r0, r3, r1)
            r8.t(r4)
        L87:
            r19 = r4
            oi.a r19 = (p308oi.a) r19
            r8.J()
            r17 = 0
            r20 = 15
            r16 = 0
            r18 = 0
            O0.i r0 = K.U.c(r15, r16, r17, r18, r19, r20)
            S.e$k r3 = S.C2057e.f18731a
            O0.e$b r4 = O0.c.a.f14349k
            r15 = 54
            S.a1 r3 = S.Y0.a(r3, r4, r8, r15)
            long r4 = r8.m()
            int r4 = java.lang.Long.hashCode(r4)
            z0.J0 r5 = r8.q()
            O0.i r0 = O0.h.c(r0, r8)
            o1.g$a r6 = p291o1.InterfaceC5563g.f66765I
            r6.getClass()
            o1.E$a r6 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r7 = r8.k()
            if (r7 == 0) goto L442
            r8.G()
            boolean r7 = r8.g()
            if (r7 == 0) goto Lce
            r8.H(r6)
            goto Ld1
        Lce:
            r8.r()
        Ld1:
            o1.g$a$c r7 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r3, r7, r8)
            o1.g$a$e r3 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r5, r3, r8)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            o1.g$a$b r5 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r8, r4, r5)
            o1.g$a$a r4 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r8, r4)
            o1.g$a$d r9 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r0, r9, r8)
            int r0 = r1.getTitle()
            java.lang.String r0 = O1.q.s(r8, r0)
            float r10 = com.apple.android.music.ui.modal.H.f50686g
            float r10 = r10 * r2
            O0.i r16 = S.C2062f1.f(r11, r10)
            z0.E1 r10 = Rb.n.f17008c
            java.lang.Object r17 = r8.y(r10)
            r13 = r17
            bc.l r13 = (p036bc.l) r13
            float r13 = r13.f35822g
            r17 = 0
            r21 = 11
            r18 = 0
            r20 = 0
            r19 = r13
            O0.i r13 = S.O0.j(r16, r17, r18, r19, r20, r21)
            r14 = 2131231945(0x7f0804c9, float:1.8079985E38)
            b1.d r14 = p411u1.f.b(r14, r8, r15)
            r15 = 914020108(0x367ad70c, float:3.7378077E-6)
            r8.P(r15)
            r15 = 1337565357(0x4fb9a0ad, float:6.22863E9)
            r8.P(r15)
            androidx.lifecycle.g0 r15 = p393t3.a.a(r8)
            r42 = r11
            java.lang.String r11 = "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
            if (r15 == 0) goto L43b
            boolean r12 = r15 instanceof androidx.lifecycle.InterfaceC2919q
            if (r12 == 0) goto L142
            r12 = r15
            androidx.lifecycle.q r12 = (androidx.lifecycle.InterfaceC2919q) r12
            s3.a r12 = r12.getDefaultViewModelCreationExtras()
        L13f:
            r16 = r11
            goto L145
        L142:
            s3.a$a r12 = p374s3.a.C0822a.f75177b
            goto L13f
        L145:
            kotlin.jvm.internal.H r11 = kotlin.jvm.internal.G.f62970a
            r17 = r13
            java.lang.Class<com.apple.android.music.player2.FullScreenVideoViewModel> r13 = com.apple.android.music.player2.FullScreenVideoViewModel.class
            r18 = r0
            vi.d r0 = r11.b(r13)
            androidx.lifecycle.b0 r0 = p393t3.b.a(r0, r15, r12, r8)
            com.apple.android.music.player2.FullScreenVideoViewModel r0 = (com.apple.android.music.player2.FullScreenVideoViewModel) r0
            com.apple.android.music.playback.model.MediaPlayerTrackInfo r0 = r0.getSelectedSubtitleTrack()
            if (r0 == 0) goto L15f
            r0 = 1
            goto L160
        L15f:
            r0 = 0
        L160:
            com.apple.android.music.player2.p r15 = com.apple.android.music.player2.EnumC3999p.ON
            if (r1 != r15) goto L165
            goto L16e
        L165:
            com.apple.android.music.player2.p r15 = com.apple.android.music.player2.EnumC3999p.OFF
            if (r1 != r15) goto L16d
            if (r0 != 0) goto L16d
            r0 = 1
            goto L16e
        L16d:
            r0 = 0
        L16e:
            r8.J()
            if (r0 == 0) goto L17f
            z0.E1 r0 = Rb.n.f17009d
            java.lang.Object r0 = r8.y(r0)
            bc.a r0 = (p036bc.a) r0
            r15 = r13
            long r12 = r0.f35667z
            goto L182
        L17f:
            r15 = r13
            long r12 = V0.C2558y.f23310h
        L182:
            r8.J()
            r0 = r9
            r9 = 0
            r21 = r10
            r10 = 0
            r28 = r1
            r29 = r2
            r1 = r4
            r4 = r18
            r30 = r21
            r2 = r0
            r0 = r6
            r37 = r12
            r13 = r3
            r12 = r7
            r6 = r37
            r3 = r14
            r14 = r5
            r5 = r17
            p446w0.R1.c(r3, r4, r5, r6, r8, r9, r10)
            r3 = 1065353216(0x3f800000, float:1.0)
            double r4 = (double) r3
            r6 = 0
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 <= 0) goto L1ac
            goto L1b1
        L1ac:
            java.lang.String r4 = "invalid weight; must be greater than zero"
            T.a.a(r4)
        L1b1:
            S.x0 r4 = new S.x0
            r5 = 1
            r4.<init>(r3, r5)
            r3 = 0
            r6 = 3
            O0.i r4 = H.W.a(r4, r3, r6)
            O0.e r6 = O0.c.a.f14342d
            r7 = 2
            O0.i r4 = S.C2062f1.w(r4, r6, r7)
            float r6 = (float) r7
            S.e$j r6 = S.C2057e.g(r6)
            O0.e$a r9 = O0.c.a.f14350m
            r10 = 6
            S.z r6 = S.C2099x.a(r6, r9, r8, r10)
            long r9 = r8.m()
            int r9 = java.lang.Long.hashCode(r9)
            z0.J0 r10 = r8.q()
            O0.i r4 = O0.h.c(r4, r8)
            z0.c r17 = r8.k()
            if (r17 == 0) goto L437
            r8.G()
            boolean r17 = r8.g()
            if (r17 == 0) goto L1f3
            r8.H(r0)
            goto L1f6
        L1f3:
            r8.r()
        L1f6:
            p506z0.H1.c(r6, r12, r8)
            p506z0.H1.c(r10, r13, r8)
            F9.k.e(r9, r8, r14, r8, r1)
            p506z0.H1.c(r4, r2, r8)
            z0.E1 r0 = Rb.n.f17010e
            java.lang.Object r1 = r8.y(r0)
            bc.g r1 = (p036bc.g) r1
            g8.a r1 = r1.l
            z1.X r23 = r1.d(r8)
            z0.E1 r1 = Rb.n.f17009d
            java.lang.Object r2 = r8.y(r1)
            bc.a r2 = (p036bc.a) r2
            long r9 = r2.f35667z
            r26 = 384(0x180, float:5.38E-43)
            r27 = 126970(0x1effa, float:1.77923E-40)
            r4 = 0
            r2 = r7
            r24 = r8
            r7 = 0
            r20 = r5
            r5 = r9
            r9 = 0
            r10 = 0
            r12 = r11
            r11 = 0
            r14 = r12
            r12 = 0
            r17 = r14
            r14 = 0
            r21 = r15
            r15 = 0
            r22 = r16
            r25 = r17
            r16 = 0
            r31 = r3
            r3 = r18
            r18 = 2
            r32 = 0
            r19 = 0
            r33 = r20
            r20 = 0
            r34 = r21
            r21 = 0
            r35 = r22
            r22 = 0
            r36 = r25
            r25 = 0
            r43 = r0
            r41 = r1
            r2 = r33
            r0 = r34
            r1 = r36
            p446w0.S5.b(r3, r4, r5, r7, r9, r10, r11, r12, r14, r15, r16, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            r8 = r24
            r3 = -1358601885(0xffffffffaf056163, float:-1.2130878E-10)
            r8.P(r3)
            int[] r3 = com.apple.android.music.player2.C4000q.f47454a
            int r4 = r28.ordinal()
            r3 = r3[r4]
            if (r3 == r2) goto L33f
            r2 = 2
            if (r3 == r2) goto L283
            r0 = -755238682(0xffffffffd2fbf8e6, float:-5.411063E11)
            r8.P(r0)
            r8.J()
            r3 = 0
            goto L375
        L283:
            r2 = -757143849(0xffffffffd2dee6d7, float:-4.786778E11)
            r8.P(r2)
            androidx.lifecycle.g0 r2 = p393t3.a.a(r8)
            if (r2 == 0) goto L337
            boolean r3 = r2 instanceof androidx.lifecycle.InterfaceC2919q
            if (r3 == 0) goto L29b
            r3 = r2
            androidx.lifecycle.q r3 = (androidx.lifecycle.InterfaceC2919q) r3
            s3.a r3 = r3.getDefaultViewModelCreationExtras()
            goto L29d
        L29b:
            s3.a$a r3 = p374s3.a.C0822a.f75177b
        L29d:
            vi.d r0 = r1.b(r0)
            androidx.lifecycle.b0 r0 = p393t3.b.a(r0, r2, r3, r8)
            com.apple.android.music.player2.FullScreenVideoViewModel r0 = (com.apple.android.music.player2.FullScreenVideoViewModel) r0
            Qj.x0 r0 = r0.getSelectedSubtitleStyle()
            z0.t0 r0 = p333q3.b.c(r0, r8)
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.player2.a r0 = (com.apple.android.music.player2.C3980a) r0
            if (r0 == 0) goto L327
            boolean r1 = r0.a()
            if (r1 == 0) goto L2bf
            goto L327
        L2bf:
            r1 = -1
            r2 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            int r3 = r0.f47360c
            int r4 = r0.f47358a
            boolean r5 = r0.f47361d
            boolean r0 = r0.f47359b
            if (r0 == 0) goto L2de
            if (r5 == 0) goto L2de
            if (r4 != r1) goto L2de
            if (r3 != r2) goto L2de
            r0 = -756608169(0xffffffffd2e71357, float:-4.9623096E11)
            r1 = 2132020182(0x7f140bd6, float:1.967872E38)
            java.lang.String r0 = C3.C0993k.b(r8, r0, r1, r8)
        L2dc:
            r13 = r0
            goto L332
        L2de:
            if (r0 == 0) goto L2f1
            if (r5 == 0) goto L2f1
            if (r4 != r2) goto L2f1
            if (r3 != r1) goto L2f1
            r0 = -756242121(0xffffffffd2eca937, float:-5.0822562E11)
            r1 = 2132020177(0x7f140bd1, float:1.967871E38)
            java.lang.String r0 = C3.C0993k.b(r8, r0, r1, r8)
            goto L2dc
        L2f1:
            r1 = -256(0xffffffffffffff00, float:NaN)
            if (r0 == 0) goto L306
            if (r5 == 0) goto L306
            if (r4 != r1) goto L306
            if (r3 != r2) goto L306
            r0 = -755875050(0xffffffffd2f24316, float:-5.202538E11)
            r1 = 2132020183(0x7f140bd7, float:1.9678722E38)
            java.lang.String r0 = C3.C0993k.b(r8, r0, r1, r8)
            goto L2dc
        L306:
            if (r0 == 0) goto L31c
            if (r5 == 0) goto L31c
            if (r4 != r1) goto L31c
            r0 = -16776961(0xffffffffff0000ff, float:-1.7014636E38)
            if (r3 != r0) goto L31c
            r0 = -755508041(0xffffffffd2f7dcb7, float:-5.3227995E11)
            r1 = 2132020184(0x7f140bd8, float:1.9678724E38)
            java.lang.String r0 = C3.C0993k.b(r8, r0, r1, r8)
            goto L2dc
        L31c:
            r0 = -755376353(0xffffffffd2f9df1f, float:-5.365951E11)
            r1 = 2132020178(0x7f140bd2, float:1.9678712E38)
            java.lang.String r0 = C3.C0993k.b(r8, r0, r1, r8)
            goto L2dc
        L327:
            r0 = -756967490(0xffffffffd2e197be, float:-4.8445673E11)
            r1 = 2132020179(0x7f140bd3, float:1.9678714E38)
            java.lang.String r0 = C3.C0993k.b(r8, r0, r1, r8)
            goto L2dc
        L332:
            r8.J()
        L335:
            r3 = r13
            goto L375
        L337:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r2 = r35
            r0.<init>(r2)
            throw r0
        L33f:
            r2 = r35
            r3 = -757367204(0xffffffffd2db7e5c, float:-4.713589E11)
            r8.P(r3)
            androidx.lifecycle.g0 r3 = p393t3.a.a(r8)
            if (r3 == 0) goto L431
            boolean r2 = r3 instanceof androidx.lifecycle.InterfaceC2919q
            if (r2 == 0) goto L359
            r2 = r3
            androidx.lifecycle.q r2 = (androidx.lifecycle.InterfaceC2919q) r2
            s3.a r2 = r2.getDefaultViewModelCreationExtras()
            goto L35b
        L359:
            s3.a$a r2 = p374s3.a.C0822a.f75177b
        L35b:
            vi.d r0 = r1.b(r0)
            androidx.lifecycle.b0 r0 = p393t3.b.a(r0, r3, r2, r8)
            com.apple.android.music.player2.FullScreenVideoViewModel r0 = (com.apple.android.music.player2.FullScreenVideoViewModel) r0
            com.apple.android.music.playback.model.MediaPlayerTrackInfo r0 = r0.getSelectedSubtitleTrack()
            if (r0 == 0) goto L370
            java.lang.String r13 = r0.getDisplayName()
            goto L371
        L370:
            r13 = 0
        L371:
            r8.J()
            goto L335
        L375:
            r8.J()
            r0 = -1622310040(0xffffffff9f4d8368, float:-4.3519135E-20)
            r8.P(r0)
            if (r3 != 0) goto L383
            r0 = r41
            goto L3c1
        L383:
            r0 = r43
            java.lang.Object r0 = r8.y(r0)
            bc.g r0 = (p036bc.g) r0
            g8.a r0 = r0.w
            z1.X r23 = r0.d(r8)
            r0 = r41
            java.lang.Object r1 = r8.y(r0)
            bc.a r1 = (p036bc.a) r1
            long r5 = r1.f35615B
            r26 = 384(0x180, float:5.38E-43)
            r27 = 126970(0x1effa, float:1.77923E-40)
            r4 = 0
            r24 = r8
            r7 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r18 = 2
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r25 = 0
            p446w0.S5.b(r3, r4, r5, r7, r9, r10, r11, r12, r14, r15, r16, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            r8 = r24
            kotlin.Unit r1 = kotlin.Unit.f62964a
        L3c1:
            r8.J()
            r8.u()
            r1 = 2131231986(0x7f0804f2, float:1.8080068E38)
            r2 = 54
            b1.d r3 = p411u1.f.b(r1, r8, r2)
            float r2 = r3.f34823c
            float r2 = r2 * r29
            r11 = r42
            O0.i r12 = S.C2062f1.f(r11, r2)
            r2 = r30
            java.lang.Object r2 = r8.y(r2)
            bc.l r2 = (p036bc.l) r2
            float r15 = r2.f35822g
            r13 = 0
            r17 = 11
            r14 = 0
            r16 = 0
            O0.i r5 = S.O0.j(r12, r13, r14, r15, r16, r17)
            r2 = 54
            b1.d r3 = p411u1.f.b(r1, r8, r2)
            r1 = 914076038(0x367bb186, float:3.7505247E-6)
            r8.P(r1)
            boolean r1 = r28.e()
            if (r1 == 0) goto L40a
            java.lang.Object r0 = r8.y(r0)
            bc.a r0 = (p036bc.a) r0
            long r0 = r0.f35667z
        L408:
            r6 = r0
            goto L40d
        L40a:
            long r0 = V0.C2558y.f23310h
            goto L408
        L40d:
            r8.J()
            r4 = 0
            r9 = 48
            r10 = 0
            p446w0.R1.c(r3, r4, r5, r6, r8, r9, r10)
            r8.u()
            boolean r0 = r28.a()
            if (r0 == 0) goto L42e
            float r0 = com.apple.android.music.player2.C4001s.f47460b
            O0.i r0 = S.C2062f1.f(r11, r0)
            E1.M.c(r0, r8)
            r0 = 0
            r3 = 0
            com.apple.android.music.ui.modal.J.a(r3, r8, r0)
        L42e:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L431:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r2)
            throw r0
        L437:
            Nj.K.g()
            throw r3
        L43b:
            r2 = r11
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r2)
            throw r0
        L442:
            r3 = r13
            Nj.K.g()
            throw r3
    }
}
