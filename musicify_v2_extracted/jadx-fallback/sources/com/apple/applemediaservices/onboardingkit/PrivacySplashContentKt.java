package com.apple.applemediaservices.onboardingkit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a\u000f\u0010\t\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"LO0/i;", "modifier", "Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;", "privacyBundle", "", "PrivacySplashContent", "(LO0/i;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lz0/n;II)V", "InnerContent", "(Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lz0/n;I)V", "PreviewSplash", "(Lz0/n;I)V", "onboardingkit-ui_tvRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PrivacySplashContentKt {
    private static final void InnerContent(com.apple.applemediaservices.onboardingkit.PrivacyBundle r65, p506z0.InterfaceC6988n r66, int r67) {
            r0 = r65
            r2 = -1536996801(0xffffffffa4634a3f, float:-4.9285668E-17)
            r3 = r66
            z0.q r8 = r3.i(r2)
            r2 = r67 & 6
            r3 = 2
            if (r2 != 0) goto L1c
            boolean r2 = r8.C(r0)
            if (r2 == 0) goto L18
            r2 = 4
            goto L19
        L18:
            r2 = r3
        L19:
            r2 = r67 | r2
            goto L1e
        L1c:
            r2 = r67
        L1e:
            r2 = r2 & 3
            if (r2 != r3) goto L2e
            boolean r2 = r8.j()
            if (r2 != 0) goto L29
            goto L2e
        L29:
            r8.I()
            goto L4b2
        L2e:
            O0.e$b r2 = O0.c.a.f14349k
            S.e$c r3 = S.C2057e.f18735e
            O0.i$a r12 = O0.i.a.f14365a
            r4 = 54
            S.a1 r2 = S.Y0.a(r3, r2, r8, r4)
            long r3 = r8.f86140T
            int r3 = java.lang.Long.hashCode(r3)
            z0.J0 r4 = r8.T()
            O0.i r5 = O0.h.c(r12, r8)
            o1.g$a r6 = p291o1.InterfaceC5563g.f66765I
            r6.getClass()
            o1.E$a r13 = p291o1.InterfaceC5563g.a.f66767b
            r8.G()
            boolean r6 = r8.f86139S
            if (r6 == 0) goto L5a
            r8.H(r13)
            goto L5d
        L5a:
            r8.r()
        L5d:
            o1.g$a$c r14 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r2, r14, r8)
            o1.g$a$e r2 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r4, r2, r8)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            o1.g$a$b r15 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r8, r3, r15)
            o1.g$a$a r3 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r8, r3)
            o1.g$a$d r4 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r5, r4, r8)
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTheme r5 = com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTheme.INSTANCE
            r6 = 6
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorScheme r7 = r5.getColorScheme(r8, r6)
            long r9 = r7.m173getAccentColor0d7_KjU()
            r7 = 56
            float r7 = (float) r7
            O0.i r7 = S.C2062f1.f(r12, r7)
            r16 = r5
            r5 = r7
            m1.k$a$c r7 = p252m1.InterfaceC5453k.a.f64981c
            r17 = r4
            r63 = r9
            r9 = r3
            r3 = r63
            r10 = 4
            r18 = r6
            r6 = 0
            r19 = r9
            r9 = 3120(0xc30, float:4.372E-42)
            r11 = r16
            r29 = r17
            r28 = r19
            r16 = r13
            r13 = r18
            com.apple.applemediaservices.onboardingkit.PrivacyIconKt.m172PrivacyIconeuL9pac(r3, r5, r6, r7, r8, r9, r10)
            r3 = 1
            r8.Y(r3)
            r4 = 20
            float r4 = (float) r4
            O0.i r4 = S.O0.f(r12, r4)
            E1.M.c(r4, r8)
            int r4 = r0.getSplash_title()
            java.lang.String r4 = O1.q.s(r8, r4)
            r5 = 1065353216(0x3f800000, float:1.0)
            r6 = r3
            r3 = r4
            O0.i r4 = S.C2062f1.e(r12, r5)
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTypography r7 = r11.getTypography(r8, r13)
            z1.X r30 = r7.getHeaderStyle()
            r43 = 0
            r44 = 0
            r31 = 0
            r33 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            r39 = 0
            r40 = 0
            r41 = 0
            int r45 = K1.e.f9862c
            r46 = 14680063(0xdfffff, float:2.057115E-38)
            z1.X r23 = p507z1.X.a(r30, r31, r33, r35, r36, r37, r39, r40, r41, r43, r44, r45, r46)
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorScheme r7 = r11.getColorScheme(r8, r13)
            long r9 = r7.m177getTextColor0d7_KjU()
            r7 = r15
            K1.h r15 = new K1.h
            r17 = r7
            r7 = 5
            r15.<init>(r7)
            r22 = 0
            r25 = 48
            r18 = r7
            r24 = r8
            r7 = 0
            r19 = r5
            r63 = r9
            r10 = r6
            r5 = r63
            r9 = 0
            r20 = r10
            r10 = 0
            r21 = r11
            r11 = 0
            r26 = r12
            r27 = r13
            r12 = 0
            r30 = r14
            r14 = 0
            r31 = r16
            r32 = r17
            r16 = 0
            r33 = r18
            r18 = 0
            r34 = r19
            r19 = 0
            r35 = r20
            r20 = 0
            r36 = r21
            r21 = 0
            r37 = r26
            r26 = 0
            r38 = r27
            r27 = 130040(0x1fbf8, float:1.82225E-40)
            r62 = r32
            r1 = r34
            r0 = r37
            r32 = r31
            r31 = r30
            r30 = r2
            r2 = r36
            p446w0.S5.b(r3, r4, r5, r7, r9, r10, r11, r12, r14, r15, r16, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            r8 = r24
            int r3 = r65.getSplash_summary()
            java.lang.String r3 = O1.q.s(r8, r3)
            O0.i r4 = S.C2062f1.e(r0, r1)
            r13 = 6
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTypography r1 = r2.getTypography(r8, r13)
            z1.X r1 = r1.getBodyStyle()
            r58 = 0
            r59 = 0
            r46 = 0
            r48 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r54 = 0
            r55 = 0
            r56 = 0
            r61 = 14680063(0xdfffff, float:2.057115E-38)
            r60 = r45
            r45 = r1
            z1.X r23 = p507z1.X.a(r45, r46, r48, r50, r51, r52, r54, r55, r56, r58, r59, r60, r61)
            r13 = 6
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorScheme r1 = r2.getColorScheme(r8, r13)
            long r5 = r1.m177getTextColor0d7_KjU()
            K1.h r15 = new K1.h
            r1 = 5
            r15.<init>(r1)
            r22 = 0
            r25 = 48
            r24 = r8
            r7 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r14 = 0
            r16 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r26 = 0
            r27 = 130040(0x1fbf8, float:1.82225E-40)
            p446w0.S5.b(r3, r4, r5, r7, r9, r10, r11, r12, r14, r15, r16, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            r8 = r24
            r1 = 12
            float r1 = (float) r1
            O0.i r3 = S.O0.f(r0, r1)
            E1.M.c(r3, r8)
            r3 = 414860812(0x18ba460c, float:4.8150602E-24)
            r8.P(r3)
            r13 = 6
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTypography r2 = r2.getTypography(r8, r13)
            z1.X r39 = r2.getFootnotePrimary()
            r2 = 414861360(0x18ba4830, float:4.8152764E-24)
            r8.P(r2)
            long r2 = r39.b()
            r33 = 16
            int r2 = (r2 > r33 ? 1 : (r2 == r33 ? 0 : -1))
            if (r2 != 0) goto L209
            z0.T r2 = p446w0.C6519w0.f79895a
            java.lang.Object r2 = r8.y(r2)
            V0.y r2 = (V0.C2558y) r2
            long r2 = r2.f23313a
            r53 = 0
            r54 = 0
            r42 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r52 = 0
            r55 = 16777214(0xfffffe, float:2.3509884E-38)
            r40 = r2
            z1.X r39 = p507z1.X.a(r39, r40, r42, r44, r45, r46, r48, r49, r50, r52, r53, r54, r55)
        L209:
            r23 = r39
            r2 = 0
            r8.Y(r2)
            r8.Y(r2)
            r3 = 18
            float r3 = (float) r3
            S.e$j r3 = S.C2057e.g(r3)
            O0.e$a r4 = O0.c.a.f14350m
            r13 = 6
            S.z r3 = S.C2099x.a(r3, r4, r8, r13)
            long r4 = r8.f86140T
            int r4 = java.lang.Long.hashCode(r4)
            z0.J0 r5 = r8.T()
            O0.i r6 = O0.h.c(r0, r8)
            r8.G()
            boolean r7 = r8.f86139S
            if (r7 == 0) goto L23d
            r7 = r32
            r8.H(r7)
        L23a:
            r7 = r31
            goto L241
        L23d:
            r8.r()
            goto L23a
        L241:
            p506z0.H1.c(r3, r7, r8)
            r3 = r30
            p506z0.H1.c(r5, r3, r8)
            r9 = r28
            r7 = r62
            J3.C1366x.f(r4, r8, r7, r8, r9)
            r3 = r29
            p506z0.H1.c(r6, r3, r8)
            r3 = 1881129453(0x701fc1ed, float:1.9777023E29)
            r8.P(r3)
            int r3 = r65.getBullet()
            z0.J r4 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29973c
            java.lang.Object r4 = r8.y(r4)
            android.content.res.Resources r4 = (android.content.res.Resources) r4
            java.lang.String[] r3 = r4.getStringArray(r3)
            int r4 = r3.length
            r5 = r2
        L26d:
            r6 = 8
            if (r5 >= r4) goto L343
            r28 = r3[r5]
            S.e$k r7 = S.C2057e.f18731a
            O0.e$b r9 = O0.c.a.f14348j
            S.a1 r7 = S.Y0.a(r7, r9, r8, r2)
            long r9 = r8.f86140T
            int r9 = java.lang.Long.hashCode(r9)
            z0.J0 r10 = r8.T()
            O0.i r11 = O0.h.c(r0, r8)
            o1.g$a r12 = p291o1.InterfaceC5563g.f66765I
            r12.getClass()
            o1.E$a r12 = p291o1.InterfaceC5563g.a.f66767b
            r8.G()
            boolean r13 = r8.f86139S
            if (r13 == 0) goto L29b
            r8.H(r12)
            goto L29e
        L29b:
            r8.r()
        L29e:
            o1.g$a$c r12 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r7, r12, r8)
            o1.g$a$e r7 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r10, r7, r8)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r9)
            o1.g$a$b r9 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r8, r7, r9)
            o1.g$a$a r7 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r8, r7)
            o1.g$a$d r7 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r11, r7, r8)
            long r9 = com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorSchemeKt.getSystemGray()
            r7 = 4
            float r13 = (float) r7
            float r15 = (float) r6
            r14 = 0
            r16 = 0
            r17 = 10
            r12 = r0
            O0.i r0 = S.O0.j(r12, r13, r14, r15, r16, r17)
            r37 = r12
            r22 = 0
            r25 = 432(0x1b0, float:6.05E-43)
            r6 = r3
            java.lang.String r3 = "•"
            r11 = r7
            r24 = r8
            r7 = 0
            r12 = r5
            r63 = r9
            r10 = r6
            r5 = r63
            r9 = 0
            r13 = r10
            r10 = 0
            r14 = r11
            r11 = 0
            r16 = r12
            r15 = r13
            r12 = 0
            r17 = r14
            r14 = 0
            r18 = r15
            r15 = 0
            r20 = r16
            r19 = r17
            r16 = 0
            r21 = r18
            r18 = 0
            r26 = r19
            r19 = 0
            r27 = r20
            r20 = 0
            r29 = r21
            r21 = 0
            r30 = r26
            r26 = 0
            r31 = r27
            r27 = 131064(0x1fff8, float:1.8366E-40)
            r32 = r31
            r31 = r4
            r4 = r0
            r0 = r37
            p446w0.S5.b(r3, r4, r5, r7, r9, r10, r11, r12, r14, r15, r16, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            r8 = r24
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTheme r3 = com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTheme.INSTANCE
            r13 = 6
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorScheme r3 = r3.getColorScheme(r8, r13)
            long r5 = r3.m177getTextColor0d7_KjU()
            r25 = 0
            r4 = 0
            r7 = 0
            r12 = 0
            r27 = 131066(0x1fffa, float:1.83663E-40)
            r3 = r28
            p446w0.S5.b(r3, r4, r5, r7, r9, r10, r11, r12, r14, r15, r16, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            r8 = r24
            r10 = 1
            r8.Y(r10)
            int r5 = r32 + 1
            r3 = r29
            r4 = r31
            goto L26d
        L343:
            r10 = 1
            r8.Y(r2)
            r8.Y(r10)
            r3 = 0
            O0.i r1 = S.O0.h(r0, r3, r1, r10)
            E1.M.c(r1, r8)
            r1 = 414899820(0x18bade6c, float:4.830446E-24)
            r8.P(r1)
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTheme r1 = com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTheme.INSTANCE
            r13 = 6
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTypography r1 = r1.getTypography(r8, r13)
            z1.X r14 = r1.getBodyStyle()
            r1 = 414900368(0x18bae090, float:4.8306623E-24)
            r8.P(r1)
            long r3 = r14.b()
            int r1 = (r3 > r33 ? 1 : (r3 == r33 ? 0 : -1))
            if (r1 != 0) goto L397
            z0.T r1 = p446w0.C6519w0.f79895a
            java.lang.Object r1 = r8.y(r1)
            V0.y r1 = (V0.C2558y) r1
            long r3 = r1.f23313a
            r28 = 0
            r29 = 0
            r17 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r27 = 0
            r30 = 16777214(0xfffffe, float:2.3509884E-38)
            r15 = r3
            z1.X r14 = p507z1.X.a(r14, r15, r17, r19, r20, r21, r23, r24, r25, r27, r28, r29, r30)
        L397:
            r20 = r14
            r8.Y(r2)
            r8.Y(r2)
            r1 = 414911511(0x18bb0c17, float:4.8350575E-24)
            r8.P(r1)
            z1.c$b r1 = new z1.c$b
            r1.<init>()
            int r3 = r65.getFooter_text()
            z0.J r4 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29973c
            java.lang.Object r4 = r8.y(r4)
            android.content.res.Resources r4 = (android.content.res.Resources) r4
            java.lang.String[] r3 = r4.getStringArray(r3)
            int r4 = r3.length
            r5 = r2
        L3bc:
            if (r5 >= r4) goto L3c6
            r7 = r3[r5]
            r1.c(r7)
            int r5 = r5 + 1
            goto L3bc
        L3c6:
            z1.c r3 = r1.i()
            r4 = 414917209(0x18bb2259, float:4.837305E-24)
            r8.P(r4)
            java.lang.String r3 = r3.f86347b
            Fj.i r3 = com.apple.applemediaservices.onboardingkit.util.LinkParserKt.findLinkLocationsInText(r3)
            java.util.Iterator r3 = r3.iterator()
        L3da:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L46b
            java.lang.Object r4 = r3.next()
            Gj.j r4 = (Gj.j) r4
            z1.L r39 = new z1.L
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTheme r5 = com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTheme.INSTANCE
            r13 = 6
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorScheme r5 = r5.getColorScheme(r8, r13)
            long r40 = r5.m173getAccentColor0d7_KjU()
            r56 = 0
            r57 = 0
            r42 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r58 = 65534(0xfffe, float:9.1833E-41)
            r39.<init>(r40, r42, r44, r45, r46, r47, r48, r49, r51, r52, r53, r54, r56, r57, r58)
            r5 = r39
            ui.f r7 = r4.a()
            int r7 = r7.f76976a
            ui.f r9 = r4.a()
            int r9 = r9.f76977b
            int r9 = r9 + r10
            r1.a(r5, r7, r9)
            java.lang.String r5 = r4.getValue()
            java.lang.String r7 = "https://"
            boolean r5 = Gj.w.E(r5, r7, r2)
            if (r5 != 0) goto L447
            java.lang.String r5 = r4.getValue()
            java.lang.String r9 = "http://"
            boolean r5 = Gj.w.E(r5, r9, r2)
            if (r5 == 0) goto L43e
            goto L447
        L43e:
            java.lang.String r5 = r4.getValue()
            java.lang.String r5 = r7.concat(r5)
            goto L44b
        L447:
            java.lang.String r5 = r4.getValue()
        L44b:
            z1.o$b r7 = new z1.o$b
            r9 = 0
            r13 = 6
            r7.<init>(r5, r9, r13)
            ui.f r5 = r4.a()
            int r5 = r5.f76976a
            ui.f r4 = r4.a()
            int r4 = r4.f76977b
            int r4 = r4 + r10
            java.util.ArrayList r9 = r1.f86352c
            z1.c$b$a r11 = new z1.c$b$a
            r11.<init>(r7, r5, r4, r6)
            r9.add(r11)
            goto L3da
        L46b:
            r8.Y(r2)
            z1.c r3 = r1.i()
            r8.Y(r2)
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTheme r1 = com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTheme.INSTANCE
            r13 = 6
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorScheme r2 = r1.getColorScheme(r8, r13)
            long r5 = r2.m177getTextColor0d7_KjU()
            r19 = 0
            r22 = 0
            r4 = 0
            r24 = r8
            r7 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r23 = 0
            r21 = r24
            r24 = 262138(0x3fffa, float:3.67334E-40)
            p446w0.S5.c(r3, r4, r5, r7, r9, r11, r12, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r8 = r21
            r13 = 6
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitConstants r1 = r1.getConstants(r8, r13)
            float r1 = r1.m183getInlineBottomPaddingD9Ej5fM()
            O0.i r0 = S.C2062f1.f(r0, r1)
            E1.M.c(r0, r8)
        L4b2:
            z0.S0 r0 = r8.a0()
            if (r0 == 0) goto L4c3
            com.apple.applemediaservices.onboardingkit.j r1 = new com.apple.applemediaservices.onboardingkit.j
            r2 = r65
            r3 = r67
            r1.<init>(r2, r3)
            r0.f85921d = r1
        L4c3:
            return
    }

    private static final kotlin.Unit InnerContent$lambda$8(com.apple.applemediaservices.onboardingkit.PrivacyBundle r0, int r1, p506z0.InterfaceC6988n r2, int r3) {
            r1 = r1 | 1
            int r1 = com.apple.android.music.library3.librarypin.o.m(r1)
            InnerContent(r0, r2, r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final void PreviewSplash(p506z0.InterfaceC6988n r7, int r8) {
            r0 = 2092088555(0x7cb2bceb, float:7.4244844E36)
            z0.q r4 = r7.i(r0)
            if (r8 != 0) goto L14
            boolean r7 = r4.j()
            if (r7 != 0) goto L10
            goto L14
        L10:
            r4.I()
            goto L22
        L14:
            com.apple.applemediaservices.onboardingkit.ComposableSingletons$PrivacySplashContentKt r7 = com.apple.applemediaservices.onboardingkit.ComposableSingletons$PrivacySplashContentKt.INSTANCE
            oi.p r3 = r7.m171getLambda$486180428$onboardingkit_ui_tvRelease()
            r1 = 0
            r2 = 0
            r5 = 384(0x180, float:5.38E-43)
            r6 = 3
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitThemeKt.PreviewOnboardingKitTheme(r1, r2, r3, r4, r5, r6)
        L22:
            z0.S0 r7 = r4.a0()
            if (r7 == 0) goto L2f
            com.apple.applemediaservices.onboardingkit.k r0 = new com.apple.applemediaservices.onboardingkit.k
            r0.<init>(r8)
            r7.f85921d = r0
        L2f:
            return
    }

    private static final kotlin.Unit PreviewSplash$lambda$9(int r0, p506z0.InterfaceC6988n r1, int r2) {
            r0 = r0 | 1
            int r0 = com.apple.android.music.library3.librarypin.o.m(r0)
            PreviewSplash(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static final void PrivacySplashContent(O0.i r7, com.apple.applemediaservices.onboardingkit.PrivacyBundle r8, p506z0.InterfaceC6988n r9, int r10, int r11) {
            java.lang.String r0 = "privacyBundle"
            kotlin.jvm.internal.l.g(r8, r0)
            r0 = 602349165(0x23e71e6d, float:2.5057956E-17)
            z0.q r9 = r9.i(r0)
            r0 = r11 & 1
            if (r0 == 0) goto L13
            r1 = r10 | 6
            goto L23
        L13:
            r1 = r10 & 6
            if (r1 != 0) goto L22
            boolean r1 = r9.O(r7)
            if (r1 == 0) goto L1f
            r1 = 4
            goto L20
        L1f:
            r1 = 2
        L20:
            r1 = r1 | r10
            goto L23
        L22:
            r1 = r10
        L23:
            r2 = r11 & 2
            if (r2 == 0) goto L2a
            r1 = r1 | 48
            goto L3a
        L2a:
            r2 = r10 & 48
            if (r2 != 0) goto L3a
            boolean r2 = r9.C(r8)
            if (r2 == 0) goto L37
            r2 = 32
            goto L39
        L37:
            r2 = 16
        L39:
            r1 = r1 | r2
        L3a:
            r2 = r1 & 19
            r3 = 18
            if (r2 != r3) goto L4b
            boolean r2 = r9.j()
            if (r2 != 0) goto L47
            goto L4b
        L47:
            r9.I()
            goto La4
        L4b:
            if (r0 == 0) goto L4f
            O0.i$a r7 = O0.i.a.f14365a
        L4f:
            O0.e$a r0 = O0.c.a.f14351n
            S.e$l r2 = S.C2057e.f18733c
            r3 = 48
            S.z r0 = S.C2099x.a(r2, r0, r9, r3)
            long r2 = r9.f86140T
            int r2 = java.lang.Long.hashCode(r2)
            z0.J0 r3 = r9.T()
            O0.i r4 = O0.h.c(r7, r9)
            o1.g$a r5 = p291o1.InterfaceC5563g.f66765I
            r5.getClass()
            o1.E$a r5 = p291o1.InterfaceC5563g.a.f66767b
            r9.G()
            boolean r6 = r9.f86139S
            if (r6 == 0) goto L79
            r9.H(r5)
            goto L7c
        L79:
            r9.r()
        L7c:
            o1.g$a$c r5 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r0, r5, r9)
            o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r3, r0, r9)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            o1.g$a$b r2 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r9, r0, r2)
            o1.g$a$a r0 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r9, r0)
            o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r4, r0, r9)
            int r0 = r1 >> 3
            r0 = r0 & 14
            InnerContent(r8, r9, r0)
            r0 = 1
            r9.Y(r0)
        La4:
            z0.S0 r9 = r9.a0()
            if (r9 == 0) goto Lb1
            com.apple.applemediaservices.onboardingkit.l r0 = new com.apple.applemediaservices.onboardingkit.l
            r0.<init>(r7, r8, r10, r11)
            r9.f85921d = r0
        Lb1:
            return
    }

    private static final kotlin.Unit PrivacySplashContent$lambda$1(O0.i r0, com.apple.applemediaservices.onboardingkit.PrivacyBundle r1, int r2, int r3, p506z0.InterfaceC6988n r4, int r5) {
            r2 = r2 | 1
            int r2 = com.apple.android.music.library3.librarypin.o.m(r2)
            PrivacySplashContent(r0, r1, r4, r2, r3)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static /* synthetic */ kotlin.Unit a(com.apple.applemediaservices.onboardingkit.PrivacyBundle r0, int r1, p506z0.InterfaceC6988n r2, int r3) {
            kotlin.Unit r0 = InnerContent$lambda$8(r0, r1, r2, r3)
            return r0
    }

    public static /* synthetic */ kotlin.Unit b(O0.i r0, com.apple.applemediaservices.onboardingkit.PrivacyBundle r1, int r2, int r3, p506z0.InterfaceC6988n r4, int r5) {
            kotlin.Unit r0 = PrivacySplashContent$lambda$1(r0, r1, r2, r3, r4, r5)
            return r0
    }

    public static /* synthetic */ kotlin.Unit c(int r0, p506z0.InterfaceC6988n r1, int r2) {
            kotlin.Unit r0 = PreviewSplash$lambda$9(r0, r1, r2)
            return r0
    }
}
