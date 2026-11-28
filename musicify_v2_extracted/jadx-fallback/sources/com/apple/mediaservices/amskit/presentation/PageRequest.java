package com.apple.mediaservices.amskit.presentation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/presentation/PageRequest;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/PageRequest;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/PageRequest;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/PageRequest;", "url", "Ljava/net/URL;", "getUrl", "()Ljava/net/URL;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PageRequest {
    private final com.apple.mediaservices.amskit.bindings.PageRequest internal;

    public PageRequest(com.apple.mediaservices.amskit.bindings.PageRequest r2) {
            r1 = this;
            java.lang.String r0 = "internal"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.internal = r2
            return
    }

    public final com.apple.mediaservices.amskit.bindings.PageRequest getInternal$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.PageRequest r0 = r0.internal
            return r0
    }

    public final java.net.URL getUrl() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.PageRequest r0 = r0.internal
            com.apple.mediaservices.amskit.bindings.AMSURL r0 = r0.getURL()
            java.net.URL r0 = r0.toURL$AMSKit_fullRelease()
            return r0
    }
}
