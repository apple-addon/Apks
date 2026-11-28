package com.apple.applemediaservices.onboardingkit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a/\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\n\u001a\u00020\u0005*\u00020\t2\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\f\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;", "privacyBundle", "Lw0/n4;", "sheetState", "Lkotlin/Function0;", "", "onDismissRequest", "PrivacySplashDialog", "(Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lw0/n4;Loi/a;Lz0/n;II)V", "LS/A;", "Content", "(LS/A;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lz0/n;I)V", "PreviewDialogSplash", "(Lz0/n;I)V", "onboardingkit-ui_tvRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PrivacySplashKt {

    /* JADX INFO: renamed from: com.apple.applemediaservices.onboardingkit.PrivacySplashKt$PrivacySplashDialog$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {
        final /* synthetic */ p308oi.a<kotlin.Unit> $onDismissRequest;
        final /* synthetic */ Nj.G $scope;
        final /* synthetic */ p446w0.C6461n4 $sheetState;

        public AnonymousClass1(Nj.G r1, p446w0.C6461n4 r2, p308oi.a<kotlin.Unit> r3) {
                r0 = this;
                r0.$scope = r1
                r0.$sheetState = r2
                r0.$onDismissRequest = r3
                r0.<init>()
                return
        }

        public static /* synthetic */ kotlin.Unit a(Nj.G r0, p446w0.C6461n4 r1, p308oi.a r2) {
                kotlin.Unit r0 = invoke$lambda$1$lambda$0(r0, r1, r2)
                return r0
        }

        private static final kotlin.Unit invoke$lambda$1$lambda$0(Nj.G r2, p446w0.C6461n4 r3, p308oi.a r4) {
                com.apple.applemediaservices.onboardingkit.PrivacySplashKt$PrivacySplashDialog$1$1$1$1 r0 = new com.apple.applemediaservices.onboardingkit.PrivacySplashKt$PrivacySplashDialog$1$1$1$1
                r1 = 0
                r0.<init>(r3, r4, r1)
                r3 = 3
                Nj.C1699g.c(r2, r1, r1, r0, r3)
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ kotlin.Unit invoke(p506z0.InterfaceC6988n r1, java.lang.Integer r2) {
                r0 = this;
                z0.n r1 = (p506z0.InterfaceC6988n) r1
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                r0.invoke(r1, r2)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }

        public final void invoke(p506z0.InterfaceC6988n r4, int r5) {
                r3 = this;
                r5 = r5 & 3
                r0 = 2
                if (r5 != r0) goto L10
                boolean r5 = r4.j()
                if (r5 != 0) goto Lc
                goto L10
            Lc:
                r4.I()
                return
            L10:
                r5 = -1746271574(0xffffffff97ea02aa, float:-1.5122568E-24)
                r4.P(r5)
                Nj.G r5 = r3.$scope
                boolean r5 = r4.C(r5)
                w0.n4 r0 = r3.$sheetState
                boolean r0 = r4.O(r0)
                r5 = r5 | r0
                oi.a<kotlin.Unit> r0 = r3.$onDismissRequest
                boolean r0 = r4.O(r0)
                r5 = r5 | r0
                Nj.G r0 = r3.$scope
                w0.n4 r1 = r3.$sheetState
                oi.a<kotlin.Unit> r3 = r3.$onDismissRequest
                java.lang.Object r2 = r4.A()
                if (r5 != 0) goto L3a
                z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
                if (r2 != r5) goto L42
            L3a:
                com.apple.applemediaservices.onboardingkit.p r2 = new com.apple.applemediaservices.onboardingkit.p
                r2.<init>(r0, r1, r3)
                r4.t(r2)
            L42:
                oi.a r2 = (p308oi.a) r2
                r4.J()
                r3 = 0
                com.apple.applemediaservices.onboardingkit.PrivacyBottomSheetTopBarKt.PrivacyBottomSheetTopBar(r2, r4, r3)
                return
        }
    }


    private static final void Content(S.A r11, com.apple.applemediaservices.onboardingkit.PrivacyBundle r12, p506z0.InterfaceC6988n r13, int r14) {
            r0 = -1418632512(0xffffffffab7162c0, float:-8.5757443E-13)
            z0.q r13 = r13.i(r0)
            r0 = r14 & 6
            r1 = 2
            if (r0 != 0) goto L17
            boolean r0 = r13.O(r11)
            if (r0 == 0) goto L14
            r0 = 4
            goto L15
        L14:
            r0 = r1
        L15:
            r0 = r0 | r14
            goto L18
        L17:
            r0 = r14
        L18:
            r2 = r14 & 48
            if (r2 != 0) goto L28
            boolean r2 = r13.C(r12)
            if (r2 == 0) goto L25
            r2 = 32
            goto L27
        L25:
            r2 = 16
        L27:
            r0 = r0 | r2
        L28:
            r2 = r0 & 19
            r3 = 18
            if (r2 != r3) goto L39
            boolean r2 = r13.j()
            if (r2 != 0) goto L35
            goto L39
        L35:
            r13.I()
            goto Lab
        L39:
            O0.i$a r2 = O0.i.a.f14365a
            r3 = 1065353216(0x3f800000, float:1.0)
            r4 = 1
            O0.i r3 = r11.a(r3, r4)
            K.p1 r5 = K.i1.b(r13)
            O0.i r3 = K.i1.c(r3, r5, r4, r4)
            S.e$l r5 = S.C2057e.f18733c
            O0.e$a r6 = O0.c.a.f14350m
            r7 = 0
            S.z r5 = S.C2099x.a(r5, r6, r13, r7)
            long r8 = r13.f86140T
            int r6 = java.lang.Long.hashCode(r8)
            z0.J0 r8 = r13.T()
            O0.i r3 = O0.h.c(r3, r13)
            o1.g$a r9 = p291o1.InterfaceC5563g.f66765I
            r9.getClass()
            o1.E$a r9 = p291o1.InterfaceC5563g.a.f66767b
            r13.G()
            boolean r10 = r13.f86139S
            if (r10 == 0) goto L73
            r13.H(r9)
            goto L76
        L73:
            r13.r()
        L76:
            o1.g$a$c r9 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r5, r9, r13)
            o1.g$a$e r5 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r8, r5, r13)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r6)
            o1.g$a$b r6 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r13, r5, r6)
            o1.g$a$a r5 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r13, r5)
            o1.g$a$d r5 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r3, r5, r13)
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTheme r3 = com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTheme.INSTANCE
            r5 = 6
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitConstants r3 = r3.getConstants(r13, r5)
            float r3 = r3.m182getHorizontalMarginsD9Ej5fM()
            r5 = 0
            O0.i r1 = S.O0.h(r2, r3, r5, r1)
            r0 = r0 & 112(0x70, float:1.57E-43)
            com.apple.applemediaservices.onboardingkit.PrivacySplashContentKt.PrivacySplashContent(r1, r12, r13, r0, r7)
            r13.Y(r4)
        Lab:
            z0.S0 r13 = r13.a0()
            if (r13 == 0) goto Lb8
            com.apple.applemediaservices.onboardingkit.m r0 = new com.apple.applemediaservices.onboardingkit.m
            r0.<init>(r11, r12, r14)
            r13.f85921d = r0
        Lb8:
            return
    }

    private static final kotlin.Unit Content$lambda$2(S.A r0, com.apple.applemediaservices.onboardingkit.PrivacyBundle r1, int r2, p506z0.InterfaceC6988n r3, int r4) {
            r2 = r2 | 1
            int r2 = com.apple.android.music.library3.librarypin.o.m(r2)
            Content(r0, r1, r3, r2)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final void PreviewDialogSplash(p506z0.InterfaceC6988n r7, int r8) {
            r0 = -240817150(0xfffffffff1a56c02, float:-1.6382592E30)
            z0.q r4 = r7.i(r0)
            if (r8 != 0) goto L14
            boolean r7 = r4.j()
            if (r7 != 0) goto L10
            goto L14
        L10:
            r4.I()
            goto L22
        L14:
            com.apple.applemediaservices.onboardingkit.ComposableSingletons$PrivacySplashKt r7 = com.apple.applemediaservices.onboardingkit.ComposableSingletons$PrivacySplashKt.INSTANCE
            oi.p r3 = r7.getLambda$2031317529$onboardingkit_ui_tvRelease()
            r1 = 0
            r2 = 0
            r5 = 384(0x180, float:5.38E-43)
            r6 = 3
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitThemeKt.PreviewOnboardingKitTheme(r1, r2, r3, r4, r5, r6)
        L22:
            z0.S0 r7 = r4.a0()
            if (r7 == 0) goto L2f
            com.apple.applemediaservices.onboardingkit.o r0 = new com.apple.applemediaservices.onboardingkit.o
            r0.<init>(r8)
            r7.f85921d = r0
        L2f:
            return
    }

    private static final kotlin.Unit PreviewDialogSplash$lambda$3(int r0, p506z0.InterfaceC6988n r1, int r2) {
            r0 = r0 | 1
            int r0 = com.apple.android.music.library3.librarypin.o.m(r0)
            PreviewDialogSplash(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static final void PrivacySplashDialog(com.apple.applemediaservices.onboardingkit.PrivacyBundle r10, p446w0.C6461n4 r11, p308oi.a<kotlin.Unit> r12, p506z0.InterfaceC6988n r13, int r14, int r15) {
            r0 = 4
            r1 = 6
            java.lang.String r2 = "privacyBundle"
            kotlin.jvm.internal.l.g(r10, r2)
            java.lang.String r2 = "onDismissRequest"
            kotlin.jvm.internal.l.g(r12, r2)
            r2 = -475163966(0xffffffffe3ad92c2, float:-6.4037235E21)
            z0.q r7 = r13.i(r2)
            r13 = 1
            r2 = r15 & 1
            r3 = 2
            if (r2 == 0) goto L1c
            r2 = r14 | 6
            goto L2c
        L1c:
            r2 = r14 & 6
            if (r2 != 0) goto L2b
            boolean r2 = r7.C(r10)
            if (r2 == 0) goto L28
            r2 = r0
            goto L29
        L28:
            r2 = r3
        L29:
            r2 = r2 | r14
            goto L2c
        L2b:
            r2 = r14
        L2c:
            r4 = r14 & 48
            if (r4 != 0) goto L40
            r4 = r15 & 2
            if (r4 != 0) goto L3d
            boolean r4 = r7.O(r11)
            if (r4 == 0) goto L3d
            r4 = 32
            goto L3f
        L3d:
            r4 = 16
        L3f:
            r2 = r2 | r4
        L40:
            r0 = r0 & r15
            if (r0 == 0) goto L46
            r2 = r2 | 384(0x180, float:5.38E-43)
            goto L56
        L46:
            r0 = r14 & 384(0x180, float:5.38E-43)
            if (r0 != 0) goto L56
            boolean r0 = r7.C(r12)
            if (r0 == 0) goto L53
            r0 = 256(0x100, float:3.59E-43)
            goto L55
        L53:
            r0 = 128(0x80, float:1.8E-43)
        L55:
            r2 = r2 | r0
        L56:
            r0 = r2 & 147(0x93, float:2.06E-43)
            r4 = 146(0x92, float:2.05E-43)
            if (r0 != r4) goto L69
            boolean r0 = r7.j()
            if (r0 != 0) goto L63
            goto L69
        L63:
            r7.I()
            r13 = r12
            r12 = r11
            goto Lcd
        L69:
            r7.z0()
            r0 = r14 & 1
            if (r0 == 0) goto L82
            boolean r0 = r7.g0()
            if (r0 == 0) goto L77
            goto L82
        L77:
            r7.I()
            r0 = r15 & 2
            if (r0 == 0) goto L80
        L7e:
            r2 = r2 & (-113(0xffffffffffffff8f, float:NaN))
        L80:
            r5 = r11
            goto L8b
        L82:
            r0 = r15 & 2
            if (r0 == 0) goto L80
            w0.n4 r11 = p446w0.N2.f(r13, r7, r1, r3)
            goto L7e
        L8b:
            r7.Z()
            java.lang.Object r11 = r7.A()
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r11 != r0) goto La0
            z0.S r11 = p506z0.V.f85954a
            ei.e r11 = r7.p()
            z0.e1 r11 = I.B0.f(r11, r7)
        La0:
            Nj.G r11 = (Nj.G) r11
            com.apple.applemediaservices.onboardingkit.PrivacySplashKt$PrivacySplashDialog$1 r0 = new com.apple.applemediaservices.onboardingkit.PrivacySplashKt$PrivacySplashDialog$1
            r0.<init>(r11, r5, r12)
            r11 = 1407959935(0x53ebc37f, float:2.0251944E12)
            H0.h r4 = H0.i.c(r11, r13, r0, r7)
            com.apple.applemediaservices.onboardingkit.PrivacySplashKt$PrivacySplashDialog$2 r11 = new com.apple.applemediaservices.onboardingkit.PrivacySplashKt$PrivacySplashDialog$2
            r11.<init>(r10)
            r0 = -1789747567(0xffffffff95529e91, float:-4.253425E-26)
            H0.h r6 = H0.i.c(r0, r13, r11, r7)
            int r11 = r2 >> 6
            r11 = r11 & 14
            r11 = r11 | 3120(0xc30, float:4.372E-42)
            int r13 = r2 << 3
            r13 = r13 & 896(0x380, float:1.256E-42)
            r8 = r11 | r13
            r9 = 0
            r3 = r12
            com.apple.applemediaservices.onboardingkit.PrivacyModalBottomSheetKt.PrivacyModalBottomSheet(r3, r4, r5, r6, r7, r8, r9)
            r13 = r3
            r12 = r5
        Lcd:
            z0.S0 r0 = r7.a0()
            if (r0 == 0) goto Ldb
            r11 = r10
            com.apple.applemediaservices.onboardingkit.n r10 = new com.apple.applemediaservices.onboardingkit.n
            r10.<init>(r11, r12, r13, r14, r15)
            r0.f85921d = r10
        Ldb:
            return
    }

    private static final kotlin.Unit PrivacySplashDialog$lambda$0(com.apple.applemediaservices.onboardingkit.PrivacyBundle r6, p446w0.C6461n4 r7, p308oi.a r8, int r9, int r10, p506z0.InterfaceC6988n r11, int r12) {
            r9 = r9 | 1
            int r4 = com.apple.android.music.library3.librarypin.o.m(r9)
            r0 = r6
            r1 = r7
            r2 = r8
            r5 = r10
            r3 = r11
            PrivacySplashDialog(r0, r1, r2, r3, r4, r5)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    public static /* synthetic */ kotlin.Unit a(S.A r0, com.apple.applemediaservices.onboardingkit.PrivacyBundle r1, int r2, p506z0.InterfaceC6988n r3, int r4) {
            kotlin.Unit r0 = Content$lambda$2(r0, r1, r2, r3, r4)
            return r0
    }

    public static final /* synthetic */ void access$Content(S.A r0, com.apple.applemediaservices.onboardingkit.PrivacyBundle r1, p506z0.InterfaceC6988n r2, int r3) {
            Content(r0, r1, r2, r3)
            return
    }

    public static /* synthetic */ kotlin.Unit b(int r0, p506z0.InterfaceC6988n r1, int r2) {
            kotlin.Unit r0 = PreviewDialogSplash$lambda$3(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ kotlin.Unit c(com.apple.applemediaservices.onboardingkit.PrivacyBundle r0, p446w0.C6461n4 r1, p308oi.a r2, int r3, int r4, p506z0.InterfaceC6988n r5, int r6) {
            kotlin.Unit r0 = PrivacySplashDialog$lambda$0(r0, r1, r2, r3, r4, r5, r6)
            return r0
    }
}
