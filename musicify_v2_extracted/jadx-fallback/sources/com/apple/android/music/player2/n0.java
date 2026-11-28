package com.apple.android.music.player2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class n0 {
    public static final void a(boolean r19, long r20, long r22, p506z0.InterfaceC6988n r24, int r25) {
            r1 = r19
            r6 = r25
            r2 = 1024698956(0x3d13aa4c, float:0.03605108)
            r3 = r24
            z0.q r13 = r3.i(r2)
            r2 = r6 & 6
            if (r2 != 0) goto L1c
            boolean r2 = r13.c(r1)
            if (r2 == 0) goto L19
            r2 = 4
            goto L1a
        L19:
            r2 = 2
        L1a:
            r2 = r2 | r6
            goto L1d
        L1c:
            r2 = r6
        L1d:
            r4 = r6 & 48
            r9 = r20
            if (r4 != 0) goto L2f
            boolean r4 = r13.f(r9)
            if (r4 == 0) goto L2c
            r4 = 32
            goto L2e
        L2c:
            r4 = 16
        L2e:
            r2 = r2 | r4
        L2f:
            r4 = r6 & 384(0x180, float:5.38E-43)
            r11 = r22
            if (r4 != 0) goto L41
            boolean r4 = r13.f(r11)
            if (r4 == 0) goto L3e
            r4 = 256(0x100, float:3.59E-43)
            goto L40
        L3e:
            r4 = 128(0x80, float:1.8E-43)
        L40:
            r2 = r2 | r4
        L41:
            r2 = r2 & 147(0x93, float:2.06E-43)
            r4 = 146(0x92, float:2.05E-43)
            if (r2 != r4) goto L53
            boolean r2 = r13.j()
            if (r2 != 0) goto L4e
            goto L53
        L4e:
            r13.I()
            goto L232
        L53:
            androidx.lifecycle.g0 r2 = p393t3.a.a(r13)
            if (r2 == 0) goto L244
            boolean r4 = r2 instanceof androidx.lifecycle.InterfaceC2919q
            if (r4 == 0) goto L65
            r4 = r2
            androidx.lifecycle.q r4 = (androidx.lifecycle.InterfaceC2919q) r4
            s3.a r4 = r4.getDefaultViewModelCreationExtras()
            goto L67
        L65:
            s3.a$a r4 = p374s3.a.C0822a.f75177b
        L67:
            kotlin.jvm.internal.H r5 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.player2.FullScreenVideoViewModel> r7 = com.apple.android.music.player2.FullScreenVideoViewModel.class
            vi.d r5 = r5.b(r7)
            androidx.lifecycle.b0 r2 = p393t3.b.a(r5, r2, r4, r13)
            com.apple.android.music.player2.FullScreenVideoViewModel r2 = (com.apple.android.music.player2.FullScreenVideoViewModel) r2
            java.util.List r4 = r2.getLanguageTracks()
            java.util.Collection r4 = (java.util.Collection) r4
            r5 = 0
            if (r4 == 0) goto L87
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L85
            goto L87
        L85:
            r4 = r5
            goto L88
        L87:
            r4 = 1
        L88:
            java.util.List r7 = r2.getSubtitleTracks()
            java.util.Collection r7 = (java.util.Collection) r7
            if (r7 == 0) goto L9a
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L97
            goto L9a
        L97:
            r16 = r5
            goto L9c
        L9a:
            r16 = 1
        L9c:
            r7 = -2050279056(0xffffffff85cb3970, float:-1.9111127E-35)
            r13.P(r7)
            java.lang.Object r7 = r13.A()
            z0.n$a$a r15 = p506z0.InterfaceC6988n.a.f86081a
            if (r7 != r15) goto Ld8
            hi.a r7 = com.apple.android.music.player2.EnumC3996m.a()
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.Iterator r7 = r7.iterator()
        Lb7:
            boolean r14 = r7.hasNext()
            if (r14 == 0) goto Lcd
            java.lang.Object r14 = r7.next()
            r0 = r14
            com.apple.android.music.player2.m r0 = (com.apple.android.music.player2.EnumC3996m) r0
            com.apple.android.music.player2.m r3 = com.apple.android.music.player2.EnumC3996m.OVERFLOW
            if (r0 != r3) goto Lc9
            goto Lb7
        Lc9:
            r8.add(r14)
            goto Lb7
        Lcd:
            int r0 = r8.size()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
            r13.t(r7)
        Ld8:
            java.lang.Number r7 = (java.lang.Number) r7
            int r0 = r7.intValue()
            r13.Y(r5)
            O0.i$a r3 = O0.i.a.f14365a
            if (r1 != 0) goto Le8
            r7 = 2
            if (r0 > r7) goto Leb
        Le8:
            r0 = r3
            goto L156
        Leb:
            r0 = 867718799(0x33b8568f, float:8.5839126E-8)
            r13.P(r0)
            com.apple.android.music.player2.m r0 = com.apple.android.music.player2.EnumC3996m.OVERFLOW
            int r18 = r0.e()
            float r7 = com.apple.android.music.player2.H.f47262a
            float r7 = com.apple.android.music.player2.o0.f47447c
            r14 = 50
            r8 = 0
            com.apple.android.music.player2.H$a r14 = com.apple.android.music.player2.H.a(r7, r8, r9, r11, r13, r14)
            int r0 = r0.getTitle()
            java.lang.String r0 = O1.q.s(r13, r0)
            if (r4 != 0) goto L110
            if (r16 != 0) goto L110
            r4 = 1
            goto L111
        L110:
            r4 = r5
        L111:
            z0.E1 r7 = Rb.n.f17008c
            java.lang.Object r7 = r13.y(r7)
            bc.l r7 = (p036bc.l) r7
            float r8 = r7.f35810B
            r10 = 0
            r11 = 0
            r9 = 0
            r12 = 14
            r7 = r3
            O0.i r7 = S.O0.j(r7, r8, r9, r10, r11, r12)
            r3 = -2050197989(0xffffffff85cc761b, float:-1.9227453E-35)
            r13.P(r3)
            boolean r3 = r13.C(r2)
            java.lang.Object r8 = r13.A()
            if (r3 != 0) goto L137
            if (r8 != r15) goto L140
        L137:
            bb.b r8 = new bb.b
            r3 = 1
            r8.<init>(r2, r3)
            r13.t(r8)
        L140:
            r10 = r8
            oi.a r10 = (p308oi.a) r10
            r13.Y(r5)
            r9 = r14
            r14 = 48
            r15 = 0
            r12 = r0
            r11 = r4
            r8 = r18
            com.apple.android.music.player2.G.a(r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r13.Y(r5)
            goto L232
        L156:
            r3 = 866136094(0x33a0301e, float:7.459333E-8)
            r13.P(r3)
            r3 = -2050270610(0xffffffff85cb5a6e, float:-1.9123247E-35)
            r13.P(r3)
            if (r4 != 0) goto L1c8
            com.apple.android.music.player2.m r3 = com.apple.android.music.player2.EnumC3996m.LANGUAGES
            int r4 = r3.e()
            float r7 = com.apple.android.music.player2.H.f47262a
            float r7 = com.apple.android.music.player2.o0.f47445a
            r8 = 0
            r11 = 0
            r14 = 58
            r9 = r20
            com.apple.android.music.player2.H$a r14 = com.apple.android.music.player2.H.a(r7, r8, r9, r11, r13, r14)
            int r3 = r3.getTitle()
            java.lang.String r3 = O1.q.s(r13, r3)
            z0.E1 r7 = Rb.n.f17008c
            java.lang.Object r7 = r13.y(r7)
            bc.l r7 = (p036bc.l) r7
            float r8 = r7.f35810B
            r10 = 0
            r11 = 0
            r9 = 0
            r12 = 14
            r7 = r0
            O0.i r0 = S.O0.j(r7, r8, r9, r10, r11, r12)
            r17 = r7
            r7 = -2050251352(0xffffffff85cba5a8, float:-1.9150881E-35)
            r13.P(r7)
            boolean r7 = r13.C(r2)
            java.lang.Object r8 = r13.A()
            if (r7 != 0) goto L1a9
            if (r8 != r15) goto L1b2
        L1a9:
            F7.c r8 = new F7.c
            r7 = 5
            r8.<init>(r2, r7)
            r13.t(r8)
        L1b2:
            r10 = r8
            oi.a r10 = (p308oi.a) r10
            r13.Y(r5)
            r7 = r15
            r15 = 16
            r11 = 0
            r9 = r14
            r14 = 48
            r8 = r7
            r7 = r0
            r0 = r8
            r12 = r3
            r8 = r4
            com.apple.android.music.player2.G.a(r7, r8, r9, r10, r11, r12, r13, r14, r15)
            goto L1cb
        L1c8:
            r17 = r0
            r0 = r15
        L1cb:
            r13.Y(r5)
            if (r16 != 0) goto L22f
            com.apple.android.music.player2.m r3 = com.apple.android.music.player2.EnumC3996m.SUBTITLES
            int r4 = r3.e()
            float r7 = com.apple.android.music.player2.H.f47262a
            float r7 = com.apple.android.music.player2.o0.f47446b
            r8 = 0
            r11 = 0
            r14 = 58
            r9 = r20
            com.apple.android.music.player2.H$a r14 = com.apple.android.music.player2.H.a(r7, r8, r9, r11, r13, r14)
            int r3 = r3.getTitle()
            java.lang.String r3 = O1.q.s(r13, r3)
            z0.E1 r7 = Rb.n.f17008c
            java.lang.Object r7 = r13.y(r7)
            bc.l r7 = (p036bc.l) r7
            float r8 = r7.f35810B
            r10 = 0
            r11 = 0
            r9 = 0
            r12 = 14
            r7 = r17
            O0.i r7 = S.O0.j(r7, r8, r9, r10, r11, r12)
            r8 = -2050225560(0xffffffff85cc0a68, float:-1.918789E-35)
            r13.P(r8)
            boolean r8 = r13.C(r2)
            java.lang.Object r9 = r13.A()
            if (r8 != 0) goto L214
            if (r9 != r0) goto L21e
        L214:
            I.A0 r9 = new I.A0
            r0 = 10
            r9.<init>(r2, r0)
            r13.t(r9)
        L21e:
            r10 = r9
            oi.a r10 = (p308oi.a) r10
            r13.Y(r5)
            r15 = 16
            r11 = 0
            r9 = r14
            r14 = 48
            r12 = r3
            r8 = r4
            com.apple.android.music.player2.G.a(r7, r8, r9, r10, r11, r12, r13, r14, r15)
        L22f:
            r13.Y(r5)
        L232:
            z0.S0 r7 = r13.a0()
            if (r7 == 0) goto L243
            com.apple.android.music.player2.m0 r0 = new com.apple.android.music.player2.m0
            r2 = r20
            r4 = r22
            r0.<init>(r1, r2, r4, r6)
            r7.f85921d = r0
        L243:
            return
        L244:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
            r0.<init>(r1)
            throw r0
    }
}
