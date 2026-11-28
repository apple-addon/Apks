package com.apple.mediaservices.amskit.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0000*\u00020\u0006H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/bindings/AndroidNavigationView;", "nativeWrapper", "(Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;LNj/G;)Lcom/apple/mediaservices/amskit/bindings/AndroidNavigationView;", "Lcom/apple/mediaservices/amskit/bindings/INavigationView;", "unwrap", "(Lcom/apple/mediaservices/amskit/bindings/INavigationView;)Lcom/apple/mediaservices/amskit/webcontainers/INavigationView;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class INavigationViewKt {
    public static final com.apple.mediaservices.amskit.bindings.AndroidNavigationView nativeWrapper(com.apple.mediaservices.amskit.webcontainers.INavigationView r1, Nj.G r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.webcontainers.NavigationViewAdaptor r0 = new com.apple.mediaservices.amskit.webcontainers.NavigationViewAdaptor
            r0.<init>(r1, r2)
            return r0
    }

    public static final com.apple.mediaservices.amskit.webcontainers.INavigationView unwrap(com.apple.mediaservices.amskit.bindings.INavigationView r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.mediaservices.amskit.bindings.AndroidViewUtils$Companion r0 = com.apple.mediaservices.amskit.bindings.AndroidViewUtils.Companion
            com.apple.mediaservices.amskit.webcontainers.INavigationView r1 = r0.getInternalView(r1)
            return r1
    }
}
