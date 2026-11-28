package com.apple.mediaservices.amskit.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WebNavigationBarModel;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/WebNavigationBarModel;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/WebNavigationBarModel;)V", "()V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/WebNavigationBarModel;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebNavigationBarModel {
    private final com.apple.mediaservices.amskit.bindings.WebNavigationBarModel internal;

    public WebNavigationBarModel() {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.WebNavigationBarModel r0 = new com.apple.mediaservices.amskit.bindings.WebNavigationBarModel
            r0.<init>()
            r1.<init>(r0)
            return
    }

    public WebNavigationBarModel(com.apple.mediaservices.amskit.bindings.WebNavigationBarModel r2) {
            r1 = this;
            java.lang.String r0 = "internal"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.internal = r2
            return
    }

    public final com.apple.mediaservices.amskit.bindings.WebNavigationBarModel getInternal$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.WebNavigationBarModel r0 = r0.internal
            return r0
    }
}
