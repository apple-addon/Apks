package com.apple.mediaservices.amskit.presentation;

import java.net.URL;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/presentation/PageRequest;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/PageRequest;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/PageRequest;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/PageRequest;", "url", "Ljava/net/URL;", "getUrl", "()Ljava/net/URL;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PageRequest {
    private final com.apple.mediaservices.amskit.bindings.PageRequest internal;

    public PageRequest(com.apple.mediaservices.amskit.bindings.PageRequest internal) {
        l.g(internal, "internal");
        this.internal = internal;
    }

    /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
    public final com.apple.mediaservices.amskit.bindings.PageRequest getInternal() {
        return this.internal;
    }

    public final URL getUrl() {
        return this.internal.getURL().toURL$AMSKit_fullRelease();
    }
}
