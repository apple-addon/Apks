package com.apple.applemediaservices.onboardingkit.theme;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000f\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;", "", "<init>", "()V", "Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;", "getColorScheme", "(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;", "colorScheme", "Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;", "getTypography", "(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;", "typography", "Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;", "getConstants", "(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;", "constants", "onboardingkit-ui_tvRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OnBoardingKitTheme {
    public static final int $stable = 0;
    public static final com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTheme INSTANCE = null;

    static {
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTheme r0 = new com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTheme
            r0.<init>()
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTheme.INSTANCE = r0
            return
    }

    private OnBoardingKitTheme() {
            r0 = this;
            r0.<init>()
            return
    }

    public final com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorScheme getColorScheme(p506z0.InterfaceC6988n r1, int r2) {
            r0 = this;
            z0.O0 r0 = com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorSchemeKt.getLocalOnBoardingKitColorScheme()
            java.lang.Object r0 = r1.y(r0)
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorScheme r0 = (com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorScheme) r0
            return r0
    }

    public final com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitConstants getConstants(p506z0.InterfaceC6988n r1, int r2) {
            r0 = this;
            z0.O0 r0 = com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitConstantsKt.getLocalOnBoardingKitConstants()
            java.lang.Object r0 = r1.y(r0)
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitConstants r0 = (com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitConstants) r0
            return r0
    }

    public final com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTypography getTypography(p506z0.InterfaceC6988n r1, int r2) {
            r0 = this;
            z0.O0 r0 = com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTypographyKt.getLocalOnBoardingKitTypography()
            java.lang.Object r0 = r1.y(r0)
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTypography r0 = (com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTypography) r0
            return r0
    }
}
