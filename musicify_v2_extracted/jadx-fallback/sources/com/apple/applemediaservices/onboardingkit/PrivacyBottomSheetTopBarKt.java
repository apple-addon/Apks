package com.apple.applemediaservices.onboardingkit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u001d\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\u0005\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0003¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lkotlin/Function0;", "", "onDismissRequest", "PrivacyBottomSheetTopBar", "(Loi/a;Lz0/n;I)V", "xButton", "onboardingkit-ui_tvRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PrivacyBottomSheetTopBarKt {
    public static final void PrivacyBottomSheetTopBar(p308oi.a<kotlin.Unit> r7, p506z0.InterfaceC6988n r8, int r9) {
            java.lang.String r0 = "onDismissRequest"
            kotlin.jvm.internal.l.g(r7, r0)
            r0 = -647502518(0xffffffffd967e54a, float:-4.0795516E15)
            z0.q r8 = r8.i(r0)
            r0 = r9 & 6
            r1 = 2
            if (r0 != 0) goto L1c
            boolean r0 = r8.C(r7)
            if (r0 == 0) goto L19
            r0 = 4
            goto L1a
        L19:
            r0 = r1
        L1a:
            r0 = r0 | r9
            goto L1d
        L1c:
            r0 = r9
        L1d:
            r2 = r0 & 3
            if (r2 != r1) goto L2c
            boolean r1 = r8.j()
            if (r1 != 0) goto L28
            goto L2c
        L28:
            r8.I()
            goto L90
        L2c:
            O0.e$a r1 = O0.c.a.f14352o
            O0.i$a r2 = O0.i.a.f14365a
            r3 = 6
            float r3 = (float) r3
            r4 = 13
            float r4 = (float) r4
            O0.i r2 = S.O0.g(r2, r4, r3)
            r3 = 1065353216(0x3f800000, float:1.0)
            O0.i r2 = S.C2062f1.e(r2, r3)
            S.e$l r3 = S.C2057e.f18733c
            r4 = 48
            S.z r1 = S.C2099x.a(r3, r1, r8, r4)
            long r3 = r8.f86140T
            int r3 = java.lang.Long.hashCode(r3)
            z0.J0 r4 = r8.T()
            O0.i r2 = O0.h.c(r2, r8)
            o1.g$a r5 = p291o1.InterfaceC5563g.f66765I
            r5.getClass()
            o1.E$a r5 = p291o1.InterfaceC5563g.a.f66767b
            r8.G()
            boolean r6 = r8.f86139S
            if (r6 == 0) goto L67
            r8.H(r5)
            goto L6a
        L67:
            r8.r()
        L6a:
            o1.g$a$c r5 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r1, r5, r8)
            o1.g$a$e r1 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r4, r1, r8)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            o1.g$a$b r3 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r8, r1, r3)
            o1.g$a$a r1 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r8, r1)
            o1.g$a$d r1 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r2, r1, r8)
            r0 = r0 & 14
            xButton(r7, r8, r0)
            r0 = 1
            r8.Y(r0)
        L90:
            z0.S0 r8 = r8.a0()
            if (r8 == 0) goto L9e
            com.apple.android.music.collection.mediaapi.fragment.V0 r0 = new com.apple.android.music.collection.mediaapi.fragment.V0
            r1 = 1
            r0.<init>(r9, r1, r7)
            r8.f85921d = r0
        L9e:
            return
    }

    private static final kotlin.Unit PrivacyBottomSheetTopBar$lambda$1(p308oi.a r0, int r1, p506z0.InterfaceC6988n r2, int r3) {
            r1 = r1 | 1
            int r1 = com.apple.android.music.library3.librarypin.o.m(r1)
            PrivacyBottomSheetTopBar(r0, r2, r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static /* synthetic */ kotlin.Unit a(long r0, X0.e r2) {
            kotlin.Unit r0 = xButton$lambda$5$lambda$4$lambda$3(r0, r2)
            return r0
    }

    public static /* synthetic */ kotlin.Unit b(p308oi.a r0, int r1, p506z0.InterfaceC6988n r2, int r3) {
            kotlin.Unit r0 = PrivacyBottomSheetTopBar$lambda$1(r0, r1, r2, r3)
            return r0
    }

    public static /* synthetic */ kotlin.Unit c(p308oi.a r0, int r1, p506z0.InterfaceC6988n r2, int r3) {
            kotlin.Unit r0 = xButton$lambda$6(r0, r1, r2, r3)
            return r0
    }

    private static final void xButton(p308oi.a<kotlin.Unit> r19, p506z0.InterfaceC6988n r20, int r21) {
            r5 = r19
            r7 = r21
            r0 = 808233190(0x302ca8e6, float:6.2813255E-10)
            r1 = r20
            z0.q r15 = r1.i(r0)
            r0 = r7 & 6
            r1 = 4
            r2 = 2
            if (r0 != 0) goto L1e
            boolean r0 = r15.C(r5)
            if (r0 == 0) goto L1b
            r0 = r1
            goto L1c
        L1b:
            r0 = r2
        L1c:
            r0 = r0 | r7
            goto L1f
        L1e:
            r0 = r7
        L1f:
            r0 = r0 & 3
            if (r0 != r2) goto L2f
            boolean r0 = r15.j()
            if (r0 != 0) goto L2a
            goto L2f
        L2a:
            r15.I()
            goto L10b
        L2f:
            O0.e r8 = O0.c.a.f14343e
            O0.i$a r9 = O0.i.a.f14365a
            r0 = 7
            float r11 = (float) r0
            r10 = 0
            r12 = 0
            r14 = 5
            r13 = r11
            O0.i r0 = S.O0.j(r9, r10, r11, r12, r13, r14)
            r2 = 1849434622(0x6e3c21fe, float:1.4556069E28)
            r15.P(r2)
            java.lang.Object r2 = r15.A()
            z0.n$a$a r10 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r10) goto L4f
            Q.l r2 = J3.C1344j.c(r15)
        L4f:
            Q.k r2 = (Q.k) r2
            r11 = 0
            r15.Y(r11)
            r3 = 20
            float r3 = (float) r3
            r12 = 0
            w0.D3 r1 = p446w0.C3.a(r3, r1, r12, r11)
            r3 = 0
            r4 = 0
            r6 = 28
            r18 = r2
            r2 = r1
            r1 = r18
            O0.i r0 = K.U.b(r0, r1, r2, r3, r4, r5, r6)
            m1.a0 r1 = S.C2076l.d(r8, r11)
            long r2 = r15.f86140T
            int r2 = java.lang.Long.hashCode(r2)
            z0.J0 r3 = r15.T()
            O0.i r0 = O0.h.c(r0, r15)
            o1.g$a r4 = p291o1.InterfaceC5563g.f66765I
            r4.getClass()
            o1.E$a r4 = p291o1.InterfaceC5563g.a.f66767b
            r15.G()
            boolean r6 = r15.f86139S
            if (r6 == 0) goto L8f
            r15.H(r4)
            goto L92
        L8f:
            r15.r()
        L92:
            o1.g$a$c r4 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r1, r4, r15)
            o1.g$a$e r1 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r3, r1, r15)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            o1.g$a$b r2 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r15, r1, r2)
            o1.g$a$a r1 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r15, r1)
            o1.g$a$d r1 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r0, r1, r15)
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTheme r0 = com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTheme.INSTANCE
            r1 = 6
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorScheme r2 = r0.getColorScheme(r15, r1)
            long r2 = r2.m176getTertiarySystemBackground0d7_KjU()
            r4 = 30
            float r4 = (float) r4
            O0.i r6 = S.C2062f1.n(r9, r4)
            r8 = 5004770(0x4c5de2, float:7.013177E-39)
            r15.P(r8)
            boolean r8 = r15.f(r2)
            java.lang.Object r12 = r15.A()
            if (r8 != 0) goto Ld3
            if (r12 != r10) goto Ldb
        Ld3:
            com.apple.applemediaservices.onboardingkit.b r12 = new com.apple.applemediaservices.onboardingkit.b
            r12.<init>(r2)
            r15.t(r12)
        Ldb:
            oi.l r12 = (p308oi.l) r12
            r15.Y(r11)
            H1.n.c(r6, r12, r15, r1)
            int r2 = com.apple.applemediaservices.onboardingkit.ui.R.drawable.ic_player_exit
            Z0.c r8 = p411u1.c.a(r2, r15, r11)
            O0.i r10 = S.C2062f1.f(r9, r4)
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorScheme r0 = r0.getColorScheme(r15, r1)
            long r0 = r0.m173getAccentColor0d7_KjU()
            V0.r r14 = new V0.r
            r2 = 5
            r14.<init>(r0, r2)
            r12 = 0
            r13 = 0
            java.lang.String r9 = "Exit"
            r11 = 0
            r16 = 440(0x1b8, float:6.17E-43)
            r17 = 56
            K.A0.a(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r0 = 1
            r15.Y(r0)
        L10b:
            z0.S0 r0 = r15.a0()
            if (r0 == 0) goto L119
            V.p r1 = new V.p
            r2 = 1
            r1.<init>(r7, r2, r5)
            r0.f85921d = r1
        L119:
            return
    }

    private static final kotlin.Unit xButton$lambda$5$lambda$4$lambda$3(long r11, X0.e r13) {
            java.lang.String r0 = "$this$Canvas"
            kotlin.jvm.internal.l.g(r13, r0)
            r8 = 0
            r9 = 0
            r4 = 0
            r5 = 0
            r7 = 0
            r10 = 126(0x7e, float:1.77E-43)
            r2 = r11
            r1 = r13
            X0.e.k1(r1, r2, r4, r5, r7, r8, r9, r10)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }

    private static final kotlin.Unit xButton$lambda$6(p308oi.a r0, int r1, p506z0.InterfaceC6988n r2, int r3) {
            r1 = r1 | 1
            int r1 = com.apple.android.music.library3.librarypin.o.m(r1)
            xButton(r0, r2, r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
