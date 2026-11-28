package com.apple.applemediaservices.onboardingkit;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0012\u0010\t\u001a\u00020\n*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0012\u0010\u000b\u001a\u00020\n*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\f"}, m26487d2 = {"Lcom/apple/applemediaservices/onboardingkit/OnBoardingKit;", "", "<init>", "()V", "getPrivacyContentVersion", "", "Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;", "context", "Landroid/content/Context;", "getAppName", "", "getPrivacyBundleIdentifier", "onboardingkit-assets_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class OnBoardingKit {
    public static final OnBoardingKit INSTANCE = new OnBoardingKit();

    private OnBoardingKit() {
    }

    public final String getAppName(PrivacyBundle privacyBundle, Context context) {
        C19981l.m26525g(privacyBundle, "<this>");
        C19981l.m26525g(context, "context");
        String string = context.getResources().getString(privacyBundle.getAppName());
        C19981l.m26524f(string, "getString(...)");
        return string;
    }

    public final String getPrivacyBundleIdentifier(PrivacyBundle privacyBundle, Context context) {
        C19981l.m26525g(privacyBundle, "<this>");
        C19981l.m26525g(context, "context");
        String string = context.getResources().getString(privacyBundle.getBundleIdentifier());
        C19981l.m26524f(string, "getString(...)");
        return string;
    }

    public final int getPrivacyContentVersion(PrivacyBundle privacyBundle, Context context) {
        C19981l.m26525g(privacyBundle, "<this>");
        C19981l.m26525g(context, "context");
        return context.getResources().getInteger(privacyBundle.getContentVersion());
    }
}
