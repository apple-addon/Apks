package com.apple.applemediaservices.onboardingkit.theme;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\n\u001a\u0004\b\u000f\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\n\u001a\u0004\b\u0010\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;", "", "LV0/y;", "accentColor", "systemGray", "secondarySystemBackground", "tertiarySystemBackground", "textColor", "<init>", "(JJJJJLkotlin/jvm/internal/g;)V", "J", "getAccentColor-0d7_KjU", "()J", "getSystemGray-0d7_KjU", "getSecondarySystemBackground-0d7_KjU", "getTertiarySystemBackground-0d7_KjU", "getTextColor-0d7_KjU", "Companion", "onboardingkit-ui_tvRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OnBoardingKitColorScheme {
    public static final int $stable = 0;
    public static final com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorScheme.Companion Companion = null;
    private final long accentColor;
    private final long secondarySystemBackground;
    private final long systemGray;
    private final long tertiarySystemBackground;
    private final long textColor;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme$Companion;", "", "<init>", "()V", "Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;", "preview$onboardingkit_ui_tvRelease", "(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;", "preview", "onboardingkit-ui_tvRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorScheme preview$onboardingkit_ui_tvRelease(p506z0.InterfaceC6988n r13, int r14) {
                r12 = this;
                r12 = -1577172728(0xffffffffa1fe4108, float:-1.7228923E-18)
                r13.P(r12)
                com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorScheme r0 = new com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorScheme
                long r1 = com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorSchemeKt.getSystemBlue()
                long r3 = com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorSchemeKt.getSystemGray()
                long r5 = com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorSchemeKt.getLight_secondary_background()
                long r7 = com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorSchemeKt.getLight_tertiary_background()
                long r9 = V0.C2558y.f23304b
                r11 = 0
                r0.<init>(r1, r3, r5, r7, r9, r11)
                r13.J()
                return r0
        }
    }

    static {
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorScheme$Companion r0 = new com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorScheme$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorScheme.Companion = r0
            return
    }

    private OnBoardingKitColorScheme(long r1, long r3, long r5, long r7, long r9) {
            r0 = this;
            r0.<init>()
            r0.accentColor = r1
            r0.systemGray = r3
            r0.secondarySystemBackground = r5
            r0.tertiarySystemBackground = r7
            r0.textColor = r9
            return
    }

    public /* synthetic */ OnBoardingKitColorScheme(long r1, long r3, long r5, long r7, long r9, kotlin.jvm.internal.C5263g r11) {
            r0 = this;
            r0.<init>(r1, r3, r5, r7, r9)
            return
    }

    /* JADX INFO: renamed from: getAccentColor-0d7_KjU, reason: not valid java name */
    public final long m173getAccentColor0d7_KjU() {
            r2 = this;
            long r0 = r2.accentColor
            return r0
    }

    /* JADX INFO: renamed from: getSecondarySystemBackground-0d7_KjU, reason: not valid java name */
    public final long m174getSecondarySystemBackground0d7_KjU() {
            r2 = this;
            long r0 = r2.secondarySystemBackground
            return r0
    }

    /* JADX INFO: renamed from: getSystemGray-0d7_KjU, reason: not valid java name */
    public final long m175getSystemGray0d7_KjU() {
            r2 = this;
            long r0 = r2.systemGray
            return r0
    }

    /* JADX INFO: renamed from: getTertiarySystemBackground-0d7_KjU, reason: not valid java name */
    public final long m176getTertiarySystemBackground0d7_KjU() {
            r2 = this;
            long r0 = r2.tertiarySystemBackground
            return r0
    }

    /* JADX INFO: renamed from: getTextColor-0d7_KjU, reason: not valid java name */
    public final long m177getTextColor0d7_KjU() {
            r2 = this;
            long r0 = r2.textColor
            return r0
    }
}
