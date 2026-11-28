package com.apple.mediaservices.amskit.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0002*\u00020\u0004H\u0000¨\u0006\u0005"}, d2 = {"nativeWrapper", "Lcom/apple/mediaservices/amskit/bindings/AndroidWindowScene;", "Lcom/apple/mediaservices/amskit/webcontainers/IWindowScene;", "unwrap", "Lcom/apple/mediaservices/amskit/bindings/IWindowScene;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class IWindowSceneKt {
    public static final com.apple.mediaservices.amskit.bindings.AndroidWindowScene nativeWrapper(com.apple.mediaservices.amskit.webcontainers.IWindowScene r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.mediaservices.amskit.webcontainers.WindowSceneAdaptor r0 = new com.apple.mediaservices.amskit.webcontainers.WindowSceneAdaptor
            r0.<init>(r1)
            return r0
    }

    public static final com.apple.mediaservices.amskit.webcontainers.IWindowScene unwrap(com.apple.mediaservices.amskit.bindings.IWindowScene r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.mediaservices.amskit.bindings.AndroidViewUtils$Companion r0 = com.apple.mediaservices.amskit.bindings.AndroidViewUtils.Companion
            com.apple.mediaservices.amskit.webcontainers.IWindowScene r1 = r0.getInternalView(r1)
            return r1
    }
}
