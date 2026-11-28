package com.apple.applemediaservices.onboardingkit;

import android.content.Context;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0012\u0010\t\u001a\u00020\n*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0012\u0010\u000b\u001a\u00020\n*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\f"}, d2 = {"Lcom/apple/applemediaservices/onboardingkit/OnBoardingKit;", "", "<init>", "()V", "getPrivacyContentVersion", "", "Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;", "context", "Landroid/content/Context;", "getAppName", "", "getPrivacyBundleIdentifier", "onboardingkit-assets_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OnBoardingKit {
    public static final OnBoardingKit INSTANCE = new OnBoardingKit();

    private OnBoardingKit() {
    }

    public final String getAppName(PrivacyBundle privacyBundle, Context context) {
        kotlin.jvm.internal.l.g(privacyBundle, "<this>");
        kotlin.jvm.internal.l.g(context, "context");
        String string = context.getResources().getString(privacyBundle.getAppName());
        kotlin.jvm.internal.l.f(string, "getString(...)");
        return string;
    }

    public final String getPrivacyBundleIdentifier(PrivacyBundle privacyBundle, Context context) {
        kotlin.jvm.internal.l.g(privacyBundle, "<this>");
        kotlin.jvm.internal.l.g(context, "context");
        String string = context.getResources().getString(privacyBundle.getBundleIdentifier());
        kotlin.jvm.internal.l.f(string, "getString(...)");
        return string;
    }

    public final int getPrivacyContentVersion(PrivacyBundle privacyBundle, Context context) {
        kotlin.jvm.internal.l.g(privacyBundle, "<this>");
        kotlin.jvm.internal.l.g(context, "context");
        return context.getResources().getInteger(privacyBundle.getContentVersion());
    }
}
