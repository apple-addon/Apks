package com.apple.applemediaservices.onboardingkit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a/\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u000f\u0010\t\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\t\u0010\n¨\u0006\r²\u0006\f\u0010\f\u001a\u00020\u000b8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;", "privacyBundle", "LO0/i;", "modifier", "Lkotlin/Function0;", "", "onClick", "PrivacyLink", "(Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;LO0/i;Loi/a;Lz0/n;II)V", "PrivacyLinkPreview", "(Lz0/n;I)V", "", "animatedAlpha", "onboardingkit-ui_tvRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PrivacyLinkKt {
    public static final void PrivacyLink(com.apple.applemediaservices.onboardingkit.PrivacyBundle r47, O0.i r48, p308oi.a<kotlin.Unit> r49, p506z0.InterfaceC6988n r50, int r51, int r52) {
            r1 = r47
            r3 = r49
            r4 = r51
            java.lang.String r0 = "privacyBundle"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "onClick"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = -1059942615(0xffffffffc0d28f29, float:-6.5799756)
            r2 = r50
            z0.q r10 = r2.i(r0)
            r0 = r52 & 1
            if (r0 == 0) goto L20
            r0 = r4 | 6
            goto L30
        L20:
            r0 = r4 & 6
            if (r0 != 0) goto L2f
            boolean r0 = r10.C(r1)
            if (r0 == 0) goto L2c
            r0 = 4
            goto L2d
        L2c:
            r0 = 2
        L2d:
            r0 = r0 | r4
            goto L30
        L2f:
            r0 = r4
        L30:
            r2 = r52 & 2
            if (r2 == 0) goto L39
            r0 = r0 | 48
        L36:
            r5 = r48
            goto L4b
        L39:
            r5 = r4 & 48
            if (r5 != 0) goto L36
            r5 = r48
            boolean r6 = r10.O(r5)
            if (r6 == 0) goto L48
            r6 = 32
            goto L4a
        L48:
            r6 = 16
        L4a:
            r0 = r0 | r6
        L4b:
            r6 = r52 & 4
            r11 = 256(0x100, float:3.59E-43)
            if (r6 == 0) goto L54
            r0 = r0 | 384(0x180, float:5.38E-43)
            goto L63
        L54:
            r6 = r4 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L63
            boolean r6 = r10.C(r3)
            if (r6 == 0) goto L60
            r6 = r11
            goto L62
        L60:
            r6 = 128(0x80, float:1.8E-43)
        L62:
            r0 = r0 | r6
        L63:
            r6 = r0 & 147(0x93, float:2.06E-43)
            r7 = 146(0x92, float:2.05E-43)
            if (r6 != r7) goto L76
            boolean r6 = r10.j()
            if (r6 != 0) goto L70
            goto L76
        L70:
            r10.I()
            r2 = r5
            goto L258
        L76:
            O0.i$a r12 = O0.i.a.f14365a
            if (r2 == 0) goto L7c
            r2 = r12
            goto L7d
        L7c:
            r2 = r5
        L7d:
            r5 = 1849434622(0x6e3c21fe, float:1.4556069E28)
            r10.P(r5)
            java.lang.Object r5 = r10.A()
            z0.n$a$a r13 = p506z0.InterfaceC6988n.a.f86081a
            if (r5 != r13) goto L8f
            Q.l r5 = J3.C1344j.c(r10)
        L8f:
            r15 = r5
            Q.k r15 = (Q.k) r15
            r14 = 0
            r10.Y(r14)
            java.lang.Object r5 = r10.A()
            if (r5 != r13) goto La5
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            z0.C0 r5 = C4.f.h(r5)
            r10.t(r5)
        La5:
            z0.t0 r5 = (p506z0.InterfaceC7000t0) r5
            java.lang.Object r6 = r10.A()
            if (r6 != r13) goto Lb6
            Q.n r6 = new Q.n
            r7 = 0
            r6.<init>(r15, r5, r7)
            r10.t(r6)
        Lb6:
            oi.p r6 = (p308oi.p) r6
            p506z0.V.g(r15, r6, r10)
            java.lang.Object r5 = r5.getValue()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto Lca
            r5 = 1056964608(0x3f000000, float:0.5)
            goto Lcc
        Lca:
            r5 = 1065353216(0x3f800000, float:1.0)
        Lcc:
            r6 = 0
            java.lang.String r7 = "alpha"
            r9 = 3072(0xc00, float:4.305E-42)
            r26 = r10
            r10 = 22
            r8 = r26
            z0.D1 r5 = I.C1239g.b(r5, r6, r7, r8, r9, r10)
            r10 = r8
            O0.e$a r6 = O0.c.a.f14350m
            float r5 = PrivacyLink$lambda$1(r5)
            O0.i r5 = R6.b.d(r12, r5)
            r7 = 5004770(0x4c5de2, float:7.013177E-39)
            r10.P(r7)
            r0 = r0 & 896(0x380, float:1.256E-42)
            r7 = 1
            if (r0 != r11) goto Lf3
            r0 = r7
            goto Lf4
        Lf3:
            r0 = r14
        Lf4:
            java.lang.Object r8 = r10.A()
            if (r0 != 0) goto Lfc
            if (r8 != r13) goto L105
        Lfc:
            cb.i1 r8 = new cb.i1
            r0 = 1
            r8.<init>(r0, r3)
            r10.t(r8)
        L105:
            r19 = r8
            oi.a r19 = (p308oi.a) r19
            r10.Y(r14)
            r17 = 0
            r18 = 0
            r16 = 0
            r20 = 28
            r14 = r5
            O0.i r0 = K.U.b(r14, r15, r16, r17, r18, r19, r20)
            O0.i r0 = r0.d1(r2)
            S.e$l r5 = S.C2057e.f18733c
            r8 = 48
            S.z r5 = S.C2099x.a(r5, r6, r10, r8)
            long r8 = r10.f86140T
            int r6 = java.lang.Long.hashCode(r8)
            z0.J0 r8 = r10.T()
            O0.i r0 = O0.h.c(r0, r10)
            o1.g$a r9 = p291o1.InterfaceC5563g.f66765I
            r9.getClass()
            o1.E$a r9 = p291o1.InterfaceC5563g.a.f66767b
            r10.G()
            boolean r11 = r10.f86139S
            if (r11 == 0) goto L145
            r10.H(r9)
            goto L148
        L145:
            r10.r()
        L148:
            o1.g$a$c r9 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r5, r9, r10)
            o1.g$a$e r5 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r8, r5, r10)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r6)
            o1.g$a$b r6 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r10, r5, r6)
            o1.g$a$a r5 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r10, r5)
            o1.g$a$d r5 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r0, r5, r10)
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTheme r0 = com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTheme.INSTANCE
            r13 = 6
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorScheme r5 = r0.getColorScheme(r10, r13)
            long r5 = r5.m173getAccentColor0d7_KjU()
            r8 = 36
            float r8 = (float) r8
            O0.i r8 = S.C2062f1.f(r12, r8)
            r9 = r7
            r7 = r8
            r8 = 0
            r11 = r9
            r9 = 0
            r12 = r11
            r11 = 48
            r14 = r12
            r12 = 12
            com.apple.applemediaservices.onboardingkit.PrivacyIconKt.m172PrivacyIconeuL9pac(r5, r7, r8, r9, r10, r11, r12)
            int r5 = r1.getButton_caption()
            java.lang.String r5 = O1.q.s(r10, r5)
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTypography r6 = r0.getTypography(r10, r13)
            z1.X r15 = r6.getLinkTextStyle()
            r28 = 0
            r29 = 0
            r16 = 0
            r18 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r24 = 0
            r25 = 5
            r26 = 0
            int r45 = K1.e.f9862c
            r31 = 14647295(0xdf7fff, float:2.0525232E-38)
            r30 = r45
            z1.X r25 = p507z1.X.a(r15, r16, r18, r20, r21, r22, r24, r25, r26, r28, r29, r30, r31)
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorScheme r6 = r0.getColorScheme(r10, r13)
            long r7 = r6.m175getSystemGray0d7_KjU()
            r27 = 0
            r6 = 0
            r26 = r10
            r9 = 0
            r11 = 0
            r12 = 0
            r15 = r13
            r13 = 0
            r16 = r14
            r17 = r15
            r14 = 0
            r18 = r16
            r16 = 0
            r19 = r17
            r17 = 0
            r20 = r18
            r21 = r19
            r18 = 0
            r22 = r20
            r20 = 0
            r23 = r21
            r21 = 0
            r28 = r22
            r22 = 0
            r29 = r23
            r23 = 0
            r30 = r28
            r28 = 0
            r31 = r29
            r29 = 131066(0x1fffa, float:1.83663E-40)
            r1 = r31
            p446w0.S5.b(r5, r6, r7, r9, r11, r12, r13, r14, r16, r17, r18, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)
            r10 = r26
            int r5 = r47.getButton_title()
            java.lang.String r5 = O1.q.s(r10, r5)
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTypography r6 = r0.getTypography(r10, r1)
            z1.X r30 = r6.getLinkTextStyle()
            r43 = 0
            r44 = 0
            r31 = 0
            r33 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            r39 = 0
            r40 = 3
            r41 = 0
            r46 = 14647295(0xdf7fff, float:2.0525232E-38)
            z1.X r25 = p507z1.X.a(r30, r31, r33, r35, r36, r37, r39, r40, r41, r43, r44, r45, r46)
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorScheme r0 = r0.getColorScheme(r10, r1)
            long r7 = r0.m173getAccentColor0d7_KjU()
            r24 = 0
            r27 = 0
            r6 = 0
            r26 = r10
            r9 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r28 = 0
            r29 = 131066(0x1fffa, float:1.83663E-40)
            p446w0.S5.b(r5, r6, r7, r9, r11, r12, r13, r14, r16, r17, r18, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)
            r10 = r26
            r14 = 1
            r10.Y(r14)
        L258:
            z0.S0 r6 = r10.a0()
            if (r6 == 0) goto L269
            com.apple.applemediaservices.onboardingkit.d r0 = new com.apple.applemediaservices.onboardingkit.d
            r1 = r47
            r5 = r52
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        L269:
            return
    }

    private static final float PrivacyLink$lambda$1(p506z0.D1<java.lang.Float> r0) {
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            return r0
    }

    private static final kotlin.Unit PrivacyLink$lambda$3$lambda$2(p308oi.a r0) {
            r0.invoke()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit PrivacyLink$lambda$5(com.apple.applemediaservices.onboardingkit.PrivacyBundle r6, O0.i r7, p308oi.a r8, int r9, int r10, p506z0.InterfaceC6988n r11, int r12) {
            r9 = r9 | 1
            int r4 = com.apple.android.music.library3.librarypin.o.m(r9)
            r0 = r6
            r1 = r7
            r2 = r8
            r5 = r10
            r3 = r11
            PrivacyLink(r0, r1, r2, r3, r4, r5)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    private static final void PrivacyLinkPreview(p506z0.InterfaceC6988n r7, int r8) {
            r0 = 1449167300(0x566089c4, float:6.1720576E13)
            z0.q r4 = r7.i(r0)
            if (r8 != 0) goto L14
            boolean r7 = r4.j()
            if (r7 != 0) goto L10
            goto L14
        L10:
            r4.I()
            goto L22
        L14:
            com.apple.applemediaservices.onboardingkit.ComposableSingletons$PrivacyLinkKt r7 = com.apple.applemediaservices.onboardingkit.ComposableSingletons$PrivacyLinkKt.INSTANCE
            oi.p r3 = r7.getLambda$454759181$onboardingkit_ui_tvRelease()
            r1 = 0
            r2 = 0
            r5 = 384(0x180, float:5.38E-43)
            r6 = 3
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitThemeKt.PreviewOnboardingKitTheme(r1, r2, r3, r4, r5, r6)
        L22:
            z0.S0 r7 = r4.a0()
            if (r7 == 0) goto L30
            com.apple.applemediaservices.onboardingkit.e r0 = new com.apple.applemediaservices.onboardingkit.e
            r1 = 0
            r0.<init>(r8, r1)
            r7.f85921d = r0
        L30:
            return
    }

    private static final kotlin.Unit PrivacyLinkPreview$lambda$6(int r0, p506z0.InterfaceC6988n r1, int r2) {
            r0 = r0 | 1
            int r0 = com.apple.android.music.library3.librarypin.o.m(r0)
            PrivacyLinkPreview(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static /* synthetic */ kotlin.Unit a(p308oi.a r0) {
            kotlin.Unit r0 = PrivacyLink$lambda$3$lambda$2(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit b(com.apple.applemediaservices.onboardingkit.PrivacyBundle r0, O0.i r1, p308oi.a r2, int r3, int r4, p506z0.InterfaceC6988n r5, int r6) {
            kotlin.Unit r0 = PrivacyLink$lambda$5(r0, r1, r2, r3, r4, r5, r6)
            return r0
    }

    public static /* synthetic */ kotlin.Unit c(int r0, p506z0.InterfaceC6988n r1, int r2) {
            kotlin.Unit r0 = PrivacyLinkPreview$lambda$6(r0, r1, r2)
            return r0
    }
}
