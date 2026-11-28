package com.apple.mediaservices.amskit.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/bindings/AndroidViewFactory;", "nativeWrapper", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;)Lcom/apple/mediaservices/amskit/bindings/AndroidViewFactory;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class IViewFactoryKt {
    public static final com.apple.mediaservices.amskit.bindings.AndroidViewFactory nativeWrapper(com.apple.mediaservices.amskit.webcontainers.IViewFactory r1, com.apple.mediaservices.amskit.AMSKit r2, Nj.G r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "amsKit"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.webcontainers.ViewFactoryWrapper r0 = new com.apple.mediaservices.amskit.webcontainers.ViewFactoryWrapper
            r0.<init>(r2, r3, r1)
            return r0
    }
}
