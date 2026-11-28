package com.apple.applemediaservices.onboardingkit.theme;

import kotlin.Metadata;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000f\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m26487d2 = {"Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTheme;", "", "<init>", "()V", "Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;", "getColorScheme", "(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;", "colorScheme", "Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;", "getTypography", "(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;", "typography", "Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;", "getConstants", "(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;", "constants", "onboardingkit-ui_tvRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class OnBoardingKitTheme {
    public static final int $stable = 0;
    public static final OnBoardingKitTheme INSTANCE = new OnBoardingKitTheme();

    private OnBoardingKitTheme() {
    }

    public final OnBoardingKitColorScheme getColorScheme(InterfaceC25604n interfaceC25604n, int i10) {
        return (OnBoardingKitColorScheme) interfaceC25604n.mo31835y(OnBoardingKitColorSchemeKt.getLocalOnBoardingKitColorScheme());
    }

    public final OnBoardingKitConstants getConstants(InterfaceC25604n interfaceC25604n, int i10) {
        return (OnBoardingKitConstants) interfaceC25604n.mo31835y(OnBoardingKitConstantsKt.getLocalOnBoardingKitConstants());
    }

    public final OnBoardingKitTypography getTypography(InterfaceC25604n interfaceC25604n, int i10) {
        return (OnBoardingKitTypography) interfaceC25604n.mo31835y(OnBoardingKitTypographyKt.getLocalOnBoardingKitTypography());
    }
}
