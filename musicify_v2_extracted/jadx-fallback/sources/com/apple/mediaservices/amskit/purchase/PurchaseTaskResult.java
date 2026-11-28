package com.apple.mediaservices.amskit.purchase;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\u000bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/PurchaseTaskResult;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskResult;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskResult;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskResult;", "getResponse", "Lcom/apple/mediaservices/amskit/network/HTTPResponse;", "getDecodedObject", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PurchaseTaskResult {
    private final com.apple.mediaservices.amskit.bindings.PurchaseTaskResult internal;

    public PurchaseTaskResult(com.apple.mediaservices.amskit.bindings.PurchaseTaskResult r2) {
            r1 = this;
            java.lang.String r0 = "internal"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.internal = r2
            return
    }

    public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap getDecodedObject() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.PurchaseTaskResult r0 = r0.internal
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0 = r0.getDecodedObject()
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.wrap()
            return r0
    }

    public final com.apple.mediaservices.amskit.bindings.PurchaseTaskResult getInternal$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.PurchaseTaskResult r0 = r0.internal
            return r0
    }

    public final com.apple.mediaservices.amskit.network.HTTPResponse getResponse() {
            r2 = this;
            com.apple.mediaservices.amskit.network.HTTPResponse r0 = new com.apple.mediaservices.amskit.network.HTTPResponse
            com.apple.mediaservices.amskit.bindings.PurchaseTaskResult r2 = r2.internal
            com.apple.mediaservices.amskit.bindings.HTTPResponse r2 = r2.getResponse()
            java.lang.String r1 = "getResponse(...)"
            kotlin.jvm.internal.l.f(r2, r1)
            r0.<init>(r2)
            return r0
    }
}
