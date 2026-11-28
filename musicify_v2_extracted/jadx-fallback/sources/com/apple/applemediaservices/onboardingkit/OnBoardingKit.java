package com.apple.applemediaservices.onboardingkit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0012\u0010\t\u001a\u00020\n*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0012\u0010\u000b\u001a\u00020\n*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\f"}, d2 = {"Lcom/apple/applemediaservices/onboardingkit/OnBoardingKit;", "", "<init>", "()V", "getPrivacyContentVersion", "", "Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;", "context", "Landroid/content/Context;", "getAppName", "", "getPrivacyBundleIdentifier", "onboardingkit-assets_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OnBoardingKit {
    public static final com.apple.applemediaservices.onboardingkit.OnBoardingKit INSTANCE = null;

    static {
            com.apple.applemediaservices.onboardingkit.OnBoardingKit r0 = new com.apple.applemediaservices.onboardingkit.OnBoardingKit
            r0.<init>()
            com.apple.applemediaservices.onboardingkit.OnBoardingKit.INSTANCE = r0
            return
    }

    private OnBoardingKit() {
            r0 = this;
            r0.<init>()
            return
    }

    public final java.lang.String getAppName(com.apple.applemediaservices.onboardingkit.PrivacyBundle r1, android.content.Context r2) {
            r0 = this;
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            android.content.res.Resources r0 = r2.getResources()
            int r1 = r1.getAppName()
            java.lang.String r0 = r0.getString(r1)
            java.lang.String r1 = "getString(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            return r0
    }

    public final java.lang.String getPrivacyBundleIdentifier(com.apple.applemediaservices.onboardingkit.PrivacyBundle r1, android.content.Context r2) {
            r0 = this;
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            android.content.res.Resources r0 = r2.getResources()
            int r1 = r1.getBundleIdentifier()
            java.lang.String r0 = r0.getString(r1)
            java.lang.String r1 = "getString(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            return r0
    }

    public final int getPrivacyContentVersion(com.apple.applemediaservices.onboardingkit.PrivacyBundle r1, android.content.Context r2) {
            r0 = this;
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            android.content.res.Resources r0 = r2.getResources()
            int r1 = r1.getContentVersion()
            int r0 = r0.getInteger(r1)
            return r0
    }
}
