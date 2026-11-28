package com.apple.applemediaservices.onboardingkit.theme;

import O1.q;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p506z0.InterfaceC6988n;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\r\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\t\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;", "", "Lz1/X;", "linkTextStyle", "bodyStyle", "footnotePrimary", "headerStyle", "<init>", "(Lz1/X;Lz1/X;Lz1/X;Lz1/X;)V", "Lz1/X;", "getLinkTextStyle", "()Lz1/X;", "getBodyStyle", "getFootnotePrimary", "getHeaderStyle", "Companion", "onboardingkit-ui_tvRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OnBoardingKitTypography {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final X bodyStyle;
    private final X footnotePrimary;
    private final X headerStyle;
    private final X linkTextStyle;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography$Companion;", "", "<init>", "()V", "Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;", "preview$onboardingkit_ui_tvRelease", "(Lz0/n;I)Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;", "preview", "onboardingkit-ui_tvRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        public final OnBoardingKitTypography preview$onboardingkit_ui_tvRelease(InterfaceC6988n interfaceC6988n, int i10) {
            interfaceC6988n.P(307961811);
            X x10 = X.f86330d;
            OnBoardingKitTypography onBoardingKitTypography = new OnBoardingKitTypography(x10, x10, X.a(x10, 0L, q.k(13), null, null, 0L, null, 0, q.k(18), null, null, 0, 16646141), X.a(x10, 0L, q.k(32), null, null, 0L, null, 0, 0L, null, null, 0, 16777213));
            interfaceC6988n.J();
            return onBoardingKitTypography;
        }

        private Companion() {
        }
    }

    public OnBoardingKitTypography(X linkTextStyle, X bodyStyle, X footnotePrimary, X headerStyle) {
        l.g(linkTextStyle, "linkTextStyle");
        l.g(bodyStyle, "bodyStyle");
        l.g(footnotePrimary, "footnotePrimary");
        l.g(headerStyle, "headerStyle");
        this.linkTextStyle = linkTextStyle;
        this.bodyStyle = bodyStyle;
        this.footnotePrimary = footnotePrimary;
        this.headerStyle = headerStyle;
    }

    public final X getBodyStyle() {
        return this.bodyStyle;
    }

    public final X getFootnotePrimary() {
        return this.footnotePrimary;
    }

    public final X getHeaderStyle() {
        return this.headerStyle;
    }

    public final X getLinkTextStyle() {
        return this.linkTextStyle;
    }
}
