package com.apple.applemediaservices.onboardingkit.theme;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a7\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a5\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\r\u001a1\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;", "colorScheme", "Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;", "typography", "", "isTablet", "Lkotlin/Function0;", "", "content", "OnBoardingKitTheme", "(Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;ZLoi/p;Lz0/n;II)V", "Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;", "constants", "(Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;Loi/p;Lz0/n;I)V", "PreviewOnboardingKitTheme", "(Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;Loi/p;Lz0/n;II)V", "onboardingkit-ui_tvRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class OnBoardingKitThemeKt {
    public static final void OnBoardingKitTheme(com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorScheme r6, com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTypography r7, com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitConstants r8, p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r9, p506z0.InterfaceC6988n r10, int r11) {
            java.lang.String r0 = "colorScheme"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "typography"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "constants"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "content"
            kotlin.jvm.internal.l.g(r9, r0)
            r0 = -70931157(0xfffffffffbc5ad2b, float:-2.0527895E36)
            z0.q r10 = r10.i(r0)
            r0 = r11 & 6
            if (r0 != 0) goto L2a
            boolean r0 = r10.O(r6)
            if (r0 == 0) goto L27
            r0 = 4
            goto L28
        L27:
            r0 = 2
        L28:
            r0 = r0 | r11
            goto L2b
        L2a:
            r0 = r11
        L2b:
            r1 = r11 & 48
            if (r1 != 0) goto L3b
            boolean r1 = r10.O(r7)
            if (r1 == 0) goto L38
            r1 = 32
            goto L3a
        L38:
            r1 = 16
        L3a:
            r0 = r0 | r1
        L3b:
            r1 = r11 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L4b
            boolean r1 = r10.O(r8)
            if (r1 == 0) goto L48
            r1 = 256(0x100, float:3.59E-43)
            goto L4a
        L48:
            r1 = 128(0x80, float:1.8E-43)
        L4a:
            r0 = r0 | r1
        L4b:
            r1 = r11 & 3072(0xc00, float:4.305E-42)
            if (r1 != 0) goto L5b
            boolean r1 = r10.C(r9)
            if (r1 == 0) goto L58
            r1 = 2048(0x800, float:2.87E-42)
            goto L5a
        L58:
            r1 = 1024(0x400, float:1.435E-42)
        L5a:
            r0 = r0 | r1
        L5b:
            r1 = r0 & 1171(0x493, float:1.641E-42)
            r2 = 1170(0x492, float:1.64E-42)
            if (r1 != r2) goto L6c
            boolean r1 = r10.j()
            if (r1 != 0) goto L68
            goto L6c
        L68:
            r10.I()
            goto L92
        L6c:
            z0.O0 r1 = com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTypographyKt.getLocalOnBoardingKitTypography()
            z0.P0 r1 = r1.b(r7)
            z0.O0 r2 = com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorSchemeKt.getLocalOnBoardingKitColorScheme()
            z0.P0 r2 = r2.b(r6)
            z0.O0 r3 = com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitConstantsKt.getLocalOnBoardingKitConstants()
            z0.P0 r3 = r3.b(r8)
            z0.P0[] r1 = new p506z0.P0[]{r1, r2, r3}
            int r0 = r0 >> 6
            r0 = r0 & 112(0x70, float:1.57E-43)
            r2 = 8
            r0 = r0 | r2
            p506z0.F.b(r1, r9, r10, r0)
        L92:
            z0.S0 r10 = r10.a0()
            if (r10 == 0) goto La4
            zc.c r0 = new zc.c
            r1 = r6
            r2 = r7
            r3 = r8
            r4 = r9
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            r10.f85921d = r0
        La4:
            return
    }

    public static final void OnBoardingKitTheme(com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorScheme r17, com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTypography r18, boolean r19, p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r20, p506z0.InterfaceC6988n r21, int r22, int r23) {
            r0 = r17
            r1 = r18
            r3 = r20
            r6 = r22
            java.lang.String r2 = "colorScheme"
            kotlin.jvm.internal.l.g(r0, r2)
            java.lang.String r2 = "typography"
            kotlin.jvm.internal.l.g(r1, r2)
            java.lang.String r2 = "content"
            kotlin.jvm.internal.l.g(r3, r2)
            r2 = -1982593855(0xffffffff89d404c1, float:-5.1041614E-33)
            r4 = r21
            z0.q r14 = r4.i(r2)
            r2 = r23 & 1
            if (r2 == 0) goto L27
            r2 = r6 | 6
            goto L37
        L27:
            r2 = r6 & 6
            if (r2 != 0) goto L36
            boolean r2 = r14.O(r0)
            if (r2 == 0) goto L33
            r2 = 4
            goto L34
        L33:
            r2 = 2
        L34:
            r2 = r2 | r6
            goto L37
        L36:
            r2 = r6
        L37:
            r4 = r23 & 2
            if (r4 == 0) goto L3e
            r2 = r2 | 48
            goto L4e
        L3e:
            r4 = r6 & 48
            if (r4 != 0) goto L4e
            boolean r4 = r14.O(r1)
            if (r4 == 0) goto L4b
            r4 = 32
            goto L4d
        L4b:
            r4 = 16
        L4d:
            r2 = r2 | r4
        L4e:
            r4 = r6 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L67
            r4 = r23 & 4
            if (r4 != 0) goto L61
            r4 = r19
            boolean r5 = r14.c(r4)
            if (r5 == 0) goto L63
            r5 = 256(0x100, float:3.59E-43)
            goto L65
        L61:
            r4 = r19
        L63:
            r5 = 128(0x80, float:1.8E-43)
        L65:
            r2 = r2 | r5
            goto L69
        L67:
            r4 = r19
        L69:
            r5 = r23 & 8
            if (r5 == 0) goto L70
            r2 = r2 | 3072(0xc00, float:4.305E-42)
            goto L80
        L70:
            r5 = r6 & 3072(0xc00, float:4.305E-42)
            if (r5 != 0) goto L80
            boolean r5 = r14.C(r3)
            if (r5 == 0) goto L7d
            r5 = 2048(0x800, float:2.87E-42)
            goto L7f
        L7d:
            r5 = 1024(0x400, float:1.435E-42)
        L7f:
            r2 = r2 | r5
        L80:
            r5 = r2 & 1171(0x493, float:1.641E-42)
            r7 = 1170(0x492, float:1.64E-42)
            if (r5 != r7) goto L92
            boolean r5 = r14.j()
            if (r5 != 0) goto L8d
            goto L92
        L8d:
            r14.I()
            r3 = r4
            goto Le2
        L92:
            r14.z0()
            r5 = r6 & 1
            if (r5 == 0) goto Lab
            boolean r5 = r14.g0()
            if (r5 == 0) goto La0
            goto Lab
        La0:
            r14.I()
            r5 = r23 & 4
            if (r5 == 0) goto La9
        La7:
            r2 = r2 & (-897(0xfffffffffffffc7f, float:NaN))
        La9:
            r8 = r4
            goto Lc2
        Lab:
            r5 = r23 & 4
            if (r5 == 0) goto La9
            z0.E1 r4 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r4 = r14.y(r4)
            android.content.Context r4 = (android.content.Context) r4
            android.content.res.Resources r4 = r4.getResources()
            int r5 = com.apple.applemediaservices.onboardingkit.ui.R.bool.isTabletLayout
            boolean r4 = r4.getBoolean(r5)
            goto La7
        Lc2:
            r14.Z()
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitConstants$Companion r7 = com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitConstants.Companion
            int r4 = r2 >> 6
            r4 = r4 & 14
            r5 = 1572864(0x180000, float:2.204052E-39)
            r15 = r4 | r5
            r12 = 0
            r13 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r16 = 62
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitConstants r4 = r7.m184invokeZUYZQmM(r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r5 = r2 & 7294(0x1c7e, float:1.0221E-41)
            r2 = r4
            r4 = r14
            OnBoardingKitTheme(r0, r1, r2, r3, r4, r5)
            r3 = r8
        Le2:
            z0.S0 r7 = r14.a0()
            if (r7 == 0) goto Lf8
            zc.b r0 = new zc.b
            r1 = r17
            r2 = r18
            r4 = r20
            r5 = r6
            r6 = r23
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        Lf8:
            return
    }

    private static final kotlin.Unit OnBoardingKitTheme$lambda$0(com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorScheme r7, com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTypography r8, boolean r9, p308oi.p r10, int r11, int r12, p506z0.InterfaceC6988n r13, int r14) {
            r11 = r11 | 1
            int r5 = com.apple.android.music.library3.librarypin.o.m(r11)
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r6 = r12
            r4 = r13
            OnBoardingKitTheme(r0, r1, r2, r3, r4, r5, r6)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }

    private static final kotlin.Unit OnBoardingKitTheme$lambda$1(com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorScheme r6, com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTypography r7, com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitConstants r8, p308oi.p r9, int r10, p506z0.InterfaceC6988n r11, int r12) {
            r10 = r10 | 1
            int r5 = com.apple.android.music.library3.librarypin.o.m(r10)
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r11
            OnBoardingKitTheme(r0, r1, r2, r3, r4, r5)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    public static final void PreviewOnboardingKitTheme(com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorScheme r8, com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTypography r9, p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r10, p506z0.InterfaceC6988n r11, int r12, int r13) {
            java.lang.String r0 = "content"
            kotlin.jvm.internal.l.g(r10, r0)
            r0 = -1758012087(0xffffffff9736dd49, float:-5.9086673E-25)
            z0.q r5 = r11.i(r0)
            r11 = r12 & 6
            if (r11 != 0) goto L1f
            r11 = r13 & 1
            if (r11 != 0) goto L1c
            boolean r11 = r5.O(r8)
            if (r11 == 0) goto L1c
            r11 = 4
            goto L1d
        L1c:
            r11 = 2
        L1d:
            r11 = r11 | r12
            goto L20
        L1f:
            r11 = r12
        L20:
            r0 = r12 & 48
            if (r0 != 0) goto L34
            r0 = r13 & 2
            if (r0 != 0) goto L31
            boolean r0 = r5.O(r9)
            if (r0 == 0) goto L31
            r0 = 32
            goto L33
        L31:
            r0 = 16
        L33:
            r11 = r11 | r0
        L34:
            r0 = r13 & 4
            if (r0 == 0) goto L3b
            r11 = r11 | 384(0x180, float:5.38E-43)
            goto L4b
        L3b:
            r0 = r12 & 384(0x180, float:5.38E-43)
            if (r0 != 0) goto L4b
            boolean r0 = r5.C(r10)
            if (r0 == 0) goto L48
            r0 = 256(0x100, float:3.59E-43)
            goto L4a
        L48:
            r0 = 128(0x80, float:1.8E-43)
        L4a:
            r11 = r11 | r0
        L4b:
            r0 = r11 & 147(0x93, float:2.06E-43)
            r1 = 146(0x92, float:2.05E-43)
            if (r0 != r1) goto L5f
            boolean r0 = r5.j()
            if (r0 != 0) goto L58
            goto L5f
        L58:
            r5.I()
            r11 = r10
            r10 = r9
            r9 = r8
            goto Lab
        L5f:
            r5.z0()
            r0 = r12 & 1
            if (r0 == 0) goto L7f
            boolean r0 = r5.g0()
            if (r0 == 0) goto L6d
            goto L7f
        L6d:
            r5.I()
            r0 = r13 & 1
            if (r0 == 0) goto L76
            r11 = r11 & (-15)
        L76:
            r0 = r13 & 2
            if (r0 == 0) goto L7c
        L7a:
            r11 = r11 & (-113(0xffffffffffffff8f, float:NaN))
        L7c:
            r1 = r8
            r2 = r9
            goto L97
        L7f:
            r0 = r13 & 1
            r1 = 6
            if (r0 == 0) goto L8c
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorScheme$Companion r8 = com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorScheme.Companion
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorScheme r8 = r8.preview$onboardingkit_ui_tvRelease(r5, r1)
            r11 = r11 & (-15)
        L8c:
            r0 = r13 & 2
            if (r0 == 0) goto L7c
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTypography$Companion r9 = com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTypography.Companion
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTypography r9 = r9.preview$onboardingkit_ui_tvRelease(r5, r1)
            goto L7a
        L97:
            r5.Z()
            r8 = r11 & 126(0x7e, float:1.77E-43)
            int r9 = r11 << 3
            r9 = r9 & 7168(0x1c00, float:1.0045E-41)
            r6 = r8 | r9
            r7 = 4
            r3 = 0
            r4 = r10
            OnBoardingKitTheme(r1, r2, r3, r4, r5, r6, r7)
            r11 = r4
            r9 = r1
            r10 = r2
        Lab:
            z0.S0 r0 = r5.a0()
            if (r0 == 0) goto Lb8
            zc.a r8 = new zc.a
            r8.<init>(r9, r10, r11, r12, r13)
            r0.f85921d = r8
        Lb8:
            return
    }

    private static final kotlin.Unit PreviewOnboardingKitTheme$lambda$2(com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorScheme r6, com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTypography r7, p308oi.p r8, int r9, int r10, p506z0.InterfaceC6988n r11, int r12) {
            r9 = r9 | 1
            int r4 = com.apple.android.music.library3.librarypin.o.m(r9)
            r0 = r6
            r1 = r7
            r2 = r8
            r5 = r10
            r3 = r11
            PreviewOnboardingKitTheme(r0, r1, r2, r3, r4, r5)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    public static /* synthetic */ kotlin.Unit a(com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorScheme r0, com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTypography r1, boolean r2, p308oi.p r3, int r4, int r5, p506z0.InterfaceC6988n r6, int r7) {
            kotlin.Unit r0 = OnBoardingKitTheme$lambda$0(r0, r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    public static /* synthetic */ kotlin.Unit b(com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorScheme r0, com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTypography r1, p308oi.p r2, int r3, int r4, p506z0.InterfaceC6988n r5, int r6) {
            kotlin.Unit r0 = PreviewOnboardingKitTheme$lambda$2(r0, r1, r2, r3, r4, r5, r6)
            return r0
    }

    public static /* synthetic */ kotlin.Unit c(com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorScheme r0, com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTypography r1, com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitConstants r2, p308oi.p r3, int r4, p506z0.InterfaceC6988n r5, int r6) {
            kotlin.Unit r0 = OnBoardingKitTheme$lambda$1(r0, r1, r2, r3, r4, r5, r6)
            return r0
    }
}
