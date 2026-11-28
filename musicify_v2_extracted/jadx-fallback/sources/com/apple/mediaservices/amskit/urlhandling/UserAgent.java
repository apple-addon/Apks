package com.apple.mediaservices.amskit.urlhandling;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007¨\u0006\n"}, d2 = {"Lcom/apple/mediaservices/amskit/urlhandling/UserAgent;", "", "<init>", "()V", "create", "", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "bundleInfo", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserAgent {
    public static final com.apple.mediaservices.amskit.urlhandling.UserAgent INSTANCE = null;

    static {
            com.apple.mediaservices.amskit.urlhandling.UserAgent r0 = new com.apple.mediaservices.amskit.urlhandling.UserAgent
            r0.<init>()
            com.apple.mediaservices.amskit.urlhandling.UserAgent.INSTANCE = r0
            return
    }

    private UserAgent() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final java.lang.String create(com.apple.mediaservices.amskit.AMSKit r1, com.apple.mediaservices.amskit.AndroidBundleInfo r2) {
            java.lang.String r0 = "amsKit"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "bundleInfo"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.Session r1 = r1.getSessionOrThrow()
            com.apple.mediaservices.amskit.bindings.BundleInfoWrapper$Companion r0 = com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.Companion
            com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r2 = r0.invoke(r2)
            java.lang.String r1 = com.apple.mediaservices.amskit.bindings.UserAgentNative.create(r1, r2)
            return r1
    }
}
