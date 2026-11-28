package com.apple.applemediaservices.onboardingkit.theme;

import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p295O1.C4303q;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\r\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\t\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u0010"}, m26487d2 = {"Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;", "", "Lz1/X;", "linkTextStyle", "bodyStyle", "footnotePrimary", "headerStyle", "<init>", "(Lz1/X;Lz1/X;Lz1/X;Lz1/X;)V", "Lz1/X;", "getLinkTextStyle", "()Lz1/X;", "getBodyStyle", "getFootnotePrimary", "getHeaderStyle", "Companion", "onboardingkit-ui_tvRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class OnBoardingKitTypography {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final C25665X bodyStyle;
    private final C25665X footnotePrimary;
    private final C25665X headerStyle;
    private final C25665X linkTextStyle;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m26487d2 = {"Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography$Companion;", "", "<init>", "()V", "Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;", "preview$onboardingkit_ui_tvRelease", "(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;", "preview", "onboardingkit-ui_tvRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final OnBoardingKitTypography preview$onboardingkit_ui_tvRelease(InterfaceC25604n interfaceC25604n, int i10) {
            interfaceC25604n.mo31810P(307961811);
            C25665X c25665x = C25665X.f88248d;
            OnBoardingKitTypography onBoardingKitTypography = new OnBoardingKitTypography(c25665x, c25665x, C25665X.m31994a(c25665x, 0L, C4303q.m6512k(13), null, null, 0L, null, 0, C4303q.m6512k(18), null, null, 0, 16646141), C25665X.m31994a(c25665x, 0L, C4303q.m6512k(32), null, null, 0L, null, 0, 0L, null, null, 0, 16777213));
            interfaceC25604n.mo31804J();
            return onBoardingKitTypography;
        }

        private Companion() {
        }
    }

    public OnBoardingKitTypography(C25665X linkTextStyle, C25665X bodyStyle, C25665X footnotePrimary, C25665X headerStyle) {
        C19981l.m26525g(linkTextStyle, "linkTextStyle");
        C19981l.m26525g(bodyStyle, "bodyStyle");
        C19981l.m26525g(footnotePrimary, "footnotePrimary");
        C19981l.m26525g(headerStyle, "headerStyle");
        this.linkTextStyle = linkTextStyle;
        this.bodyStyle = bodyStyle;
        this.footnotePrimary = footnotePrimary;
        this.headerStyle = headerStyle;
    }

    public final C25665X getBodyStyle() {
        return this.bodyStyle;
    }

    public final C25665X getFootnotePrimary() {
        return this.footnotePrimary;
    }

    public final C25665X getHeaderStyle() {
        return this.headerStyle;
    }

    public final C25665X getLinkTextStyle() {
        return this.linkTextStyle;
    }
}
