package com.apple.applemediaservices.onboardingkit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aI\u0010\t\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lkotlin/Function0;", "", "onDismissRequest", "topBar", "Lw0/n4;", "sheetState", "Lkotlin/Function1;", "LS/A;", "content", "PrivacyModalBottomSheet", "(Loi/a;Loi/p;Lw0/n4;Loi/q;Lz0/n;II)V", "onboardingkit-ui_tvRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PrivacyModalBottomSheetKt {


    public static final void PrivacyModalBottomSheet(p308oi.a<kotlin.Unit> r27, p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r28, p446w0.C6461n4 r29, p308oi.q<? super S.A, ? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r30, p506z0.InterfaceC6988n r31, int r32, int r33) {
            r1 = r27
            r2 = r28
            r4 = r30
            r5 = r32
            java.lang.String r0 = "onDismissRequest"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "topBar"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "content"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = 1095023761(0x4144bc91, float:12.296037)
            r3 = r31
            z0.q r0 = r3.i(r0)
            r3 = r33 & 1
            r6 = 2
            r7 = 4
            if (r3 == 0) goto L29
            r3 = r5 | 6
            goto L39
        L29:
            r3 = r5 & 6
            if (r3 != 0) goto L38
            boolean r3 = r0.C(r1)
            if (r3 == 0) goto L35
            r3 = r7
            goto L36
        L35:
            r3 = r6
        L36:
            r3 = r3 | r5
            goto L39
        L38:
            r3 = r5
        L39:
            r8 = r33 & 2
            if (r8 == 0) goto L40
            r3 = r3 | 48
            goto L50
        L40:
            r8 = r5 & 48
            if (r8 != 0) goto L50
            boolean r8 = r0.C(r2)
            if (r8 == 0) goto L4d
            r8 = 32
            goto L4f
        L4d:
            r8 = 16
        L4f:
            r3 = r3 | r8
        L50:
            r8 = r5 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L69
            r8 = r33 & 4
            if (r8 != 0) goto L63
            r8 = r29
            boolean r9 = r0.O(r8)
            if (r9 == 0) goto L65
            r9 = 256(0x100, float:3.59E-43)
            goto L67
        L63:
            r8 = r29
        L65:
            r9 = 128(0x80, float:1.8E-43)
        L67:
            r3 = r3 | r9
            goto L6b
        L69:
            r8 = r29
        L6b:
            r9 = r33 & 8
            if (r9 == 0) goto L72
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L82
        L72:
            r9 = r5 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L82
            boolean r9 = r0.C(r4)
            if (r9 == 0) goto L7f
            r9 = 2048(0x800, float:2.87E-42)
            goto L81
        L7f:
            r9 = 1024(0x400, float:1.435E-42)
        L81:
            r3 = r3 | r9
        L82:
            r9 = r3 & 1171(0x493, float:1.641E-42)
            r10 = 1170(0x492, float:1.64E-42)
            if (r9 != r10) goto L95
            boolean r9 = r0.j()
            if (r9 != 0) goto L8f
            goto L95
        L8f:
            r0.I()
        L92:
            r3 = r8
            goto L1b2
        L95:
            r0.z0()
            r9 = r5 & 1
            r10 = 6
            r11 = 1
            if (r9 == 0) goto Laf
            boolean r9 = r0.g0()
            if (r9 == 0) goto La5
            goto Laf
        La5:
            r0.I()
            r9 = r33 & 4
            if (r9 == 0) goto Lb8
        Lac:
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
            goto Lb8
        Laf:
            r9 = r33 & 4
            if (r9 == 0) goto Lb8
            w0.n4 r8 = p446w0.N2.f(r11, r0, r10, r6)
            goto Lac
        Lb8:
            r0.Z()
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTheme r9 = com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTheme.INSTANCE
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitConstants r12 = r9.getConstants(r0, r10)
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitConstants$TabletMode r12 = r12.getTabletMode()
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitConstants$TabletMode$NotTablet r13 = com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitConstants.TabletMode.NotTablet.INSTANCE
            boolean r13 = kotlin.jvm.internal.l.c(r12, r13)
            O0.i$a r14 = O0.i.a.f14365a
            r15 = 0
            if (r13 == 0) goto Le6
            r6 = 1576690506(0x5dfa634a, float:2.2552932E18)
            r0.P(r6)
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitConstants r6 = r9.getConstants(r0, r10)
            S.t1 r6 = r6.getWindowInsets()
            O0.i r6 = S.y1.c(r14, r6)
            r0.Y(r15)
            goto L14d
        Le6:
            boolean r13 = r12 instanceof com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitConstants.TabletMode.Tablet
            if (r13 == 0) goto L1c2
            r13 = 1576874925(0x5dfd33ad, float:2.2806396E18)
            r0.P(r13)
            z0.T r13 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29971a
            java.lang.Object r13 = r0.y(r13)
            android.content.res.Configuration r13 = (android.content.res.Configuration) r13
            int r13 = r13.screenHeightDp
            float r13 = (float) r13
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitConstants$TabletMode$Tablet r12 = (com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitConstants.TabletMode.Tablet) r12
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitConstants$DialogSize r16 = r12.getDialogSize()
            float r16 = r16.m192getMaxHeightD9Ej5fM()
            float r13 = r13 - r16
            float r6 = (float) r6
            float r13 = r13 / r6
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitConstants$DialogSize r6 = r12.getDialogSize()
            float r6 = r6.m195getMinVerticalPaddingD9Ej5fM()
            float r6 = java.lang.Math.max(r13, r6)
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitConstants r13 = r9.getConstants(r0, r10)
            S.t1 r13 = r13.getWindowInsets()
            O0.i r13 = S.y1.c(r14, r13)
            r14 = 0
            O0.i r6 = S.O0.h(r13, r14, r6, r11)
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitConstants$DialogSize r13 = r12.getDialogSize()
            float r13 = r13.m192getMaxHeightD9Ej5fM()
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitConstants$DialogSize r14 = r12.getDialogSize()
            float r14 = r14.m194getMinHeightD9Ej5fM()
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitConstants$DialogSize r16 = r12.getDialogSize()
            float r11 = r16.m193getMaxWidthD9Ej5fM()
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitConstants$DialogSize r12 = r12.getDialogSize()
            float r12 = r12.m196getMinWidthD9Ej5fM()
            O0.i r6 = S.C2062f1.q(r6, r12, r14, r11, r13)
            r0.Y(r15)
        L14d:
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorScheme r11 = r9.getColorScheme(r0, r10)
            long r12 = r11.m174getSecondarySystemBackground0d7_KjU()
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitConstants r9 = r9.getConstants(r0, r10)
            V0.f0 r11 = r9.getDialogShape()
            r9 = 5004770(0x4c5de2, float:7.013177E-39)
            r0.P(r9)
            r9 = r3 & 14
            if (r9 != r7) goto L169
            r7 = 1
            goto L16a
        L169:
            r7 = r15
        L16a:
            java.lang.Object r9 = r0.A()
            if (r7 != 0) goto L174
            z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
            if (r9 != r7) goto L17d
        L174:
            G5.d r9 = new G5.d
            r7 = 5
            r9.<init>(r1, r7)
            r0.t(r9)
        L17d:
            oi.a r9 = (p308oi.a) r9
            r0.Y(r15)
            com.apple.applemediaservices.onboardingkit.ComposableSingletons$PrivacyModalBottomSheetKt r7 = com.apple.applemediaservices.onboardingkit.ComposableSingletons$PrivacyModalBottomSheetKt.INSTANCE
            oi.p r19 = r7.m170getLambda$875541306$onboardingkit_ui_tvRelease()
            com.apple.applemediaservices.onboardingkit.PrivacyModalBottomSheetKt$PrivacyModalBottomSheet$2 r7 = new com.apple.applemediaservices.onboardingkit.PrivacyModalBottomSheetKt$PrivacyModalBottomSheet$2
            r7.<init>(r2, r4)
            r10 = 258476403(0xf680973, float:1.1440303E-29)
            r14 = 1
            H0.h r22 = H0.i.c(r10, r14, r7, r0)
            r3 = r3 & 896(0x380, float:1.256E-42)
            r20 = 0
            r21 = 0
            r7 = r6
            r6 = r9
            r9 = 0
            r10 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r25 = 3078(0xc06, float:4.313E-42)
            r26 = 7064(0x1b98, float:9.899E-42)
            r23 = r0
            r24 = r3
            p446w0.N2.a(r6, r7, r8, r9, r10, r11, r12, r14, r16, r17, r19, r20, r21, r22, r23, r24, r25, r26)
            goto L92
        L1b2:
            z0.S0 r7 = r0.a0()
            if (r7 == 0) goto L1c1
            com.apple.applemediaservices.onboardingkit.i r0 = new com.apple.applemediaservices.onboardingkit.i
            r6 = r33
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        L1c1:
            return
        L1c2:
            r1 = 50858201(0x30808d9, float:3.9976965E-37)
            ai.n r0 = J3.A.a(r1, r0, r15)
            throw r0
    }

    private static final kotlin.Unit PrivacyModalBottomSheet$lambda$1$lambda$0(p308oi.a r0) {
            r0.invoke()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit PrivacyModalBottomSheet$lambda$2(p308oi.a r7, p308oi.p r8, p446w0.C6461n4 r9, p308oi.q r10, int r11, int r12, p506z0.InterfaceC6988n r13, int r14) {
            r11 = r11 | 1
            int r5 = com.apple.android.music.library3.librarypin.o.m(r11)
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r6 = r12
            r4 = r13
            PrivacyModalBottomSheet(r0, r1, r2, r3, r4, r5, r6)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }

    public static /* synthetic */ kotlin.Unit a(p308oi.a r0) {
            kotlin.Unit r0 = PrivacyModalBottomSheet$lambda$1$lambda$0(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit b(p308oi.a r0, p308oi.p r1, p446w0.C6461n4 r2, p308oi.q r3, int r4, int r5, p506z0.InterfaceC6988n r6, int r7) {
            kotlin.Unit r0 = PrivacyModalBottomSheet$lambda$2(r0, r1, r2, r3, r4, r5, r6, r7)
            return r0
    }
}
