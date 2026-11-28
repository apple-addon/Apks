package com.apple.applemediaservices.onboardingkit.theme;

import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p438V0.C7017y;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\n\u001a\u0004\b\u000f\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\n\u001a\u0004\b\u0010\u0010\f¨\u0006\u0012"}, m26487d2 = {"Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;", "", "LV0/y;", "accentColor", "systemGray", "secondarySystemBackground", "tertiarySystemBackground", "textColor", "<init>", "(JJJJJLkotlin/jvm/internal/g;)V", "J", "getAccentColor-0d7_KjU", "()J", "getSystemGray-0d7_KjU", "getSecondarySystemBackground-0d7_KjU", "getTertiarySystemBackground-0d7_KjU", "getTextColor-0d7_KjU", "Companion", "onboardingkit-ui_tvRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class OnBoardingKitColorScheme {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long accentColor;
    private final long secondarySystemBackground;
    private final long systemGray;
    private final long tertiarySystemBackground;
    private final long textColor;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m26487d2 = {"Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme$Companion;", "", "<init>", "()V", "Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;", "preview$onboardingkit_ui_tvRelease", "(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;", "preview", "onboardingkit-ui_tvRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final OnBoardingKitColorScheme preview$onboardingkit_ui_tvRelease(InterfaceC25604n interfaceC25604n, int i10) {
            interfaceC25604n.mo31810P(-1577172728);
            OnBoardingKitColorScheme onBoardingKitColorScheme = new OnBoardingKitColorScheme(OnBoardingKitColorSchemeKt.getSystemBlue(), OnBoardingKitColorSchemeKt.getSystemGray(), OnBoardingKitColorSchemeKt.getLight_secondary_background(), OnBoardingKitColorSchemeKt.getLight_tertiary_background(), C7017y.f23605b, null);
            interfaceC25604n.mo31804J();
            return onBoardingKitColorScheme;
        }

        private Companion() {
        }
    }

    public /* synthetic */ OnBoardingKitColorScheme(long j10, long j11, long j12, long j13, long j14, C19976g c19976g) {
        this(j10, j11, j12, j13, j14);
    }

    /* JADX INFO: renamed from: getAccentColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getAccentColor() {
        return this.accentColor;
    }

    /* JADX INFO: renamed from: getSecondarySystemBackground-0d7_KjU, reason: not valid java name and from getter */
    public final long getSecondarySystemBackground() {
        return this.secondarySystemBackground;
    }

    /* JADX INFO: renamed from: getSystemGray-0d7_KjU, reason: not valid java name and from getter */
    public final long getSystemGray() {
        return this.systemGray;
    }

    /* JADX INFO: renamed from: getTertiarySystemBackground-0d7_KjU, reason: not valid java name and from getter */
    public final long getTertiarySystemBackground() {
        return this.tertiarySystemBackground;
    }

    /* JADX INFO: renamed from: getTextColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getTextColor() {
        return this.textColor;
    }

    private OnBoardingKitColorScheme(long j10, long j11, long j12, long j13, long j14) {
        this.accentColor = j10;
        this.systemGray = j11;
        this.secondarySystemBackground = j12;
        this.tertiarySystemBackground = j13;
        this.textColor = j14;
    }
}
