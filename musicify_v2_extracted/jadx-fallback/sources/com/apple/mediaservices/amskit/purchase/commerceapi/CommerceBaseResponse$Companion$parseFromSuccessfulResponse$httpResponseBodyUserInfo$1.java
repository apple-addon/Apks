package com.apple.mediaservices.amskit.purchase.commerceapi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
public final class CommerceBaseResponse$Companion$parseFromSuccessfulResponse$httpResponseBodyUserInfo$1 implements p308oi.a<com.apple.mediaservices.amskit.datastorage.AMSAnyMap> {
    final /* synthetic */ com.apple.mediaservices.amskit.network.HTTPResponse $response;

    public CommerceBaseResponse$Companion$parseFromSuccessfulResponse$httpResponseBodyUserInfo$1(com.apple.mediaservices.amskit.network.HTTPResponse r1) {
            r0 = this;
            r0.$response = r1
            r0.<init>()
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p308oi.a
    public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap invoke() {
            r2 = this;
            com.apple.mediaservices.amskit.network.HTTPResponse r2 = r2.$response
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder r0 = new com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder
            r0.<init>()
            byte[] r2 = r2.getBody()
            java.lang.String r1 = "httpBody"
            r0.put(r1, r2)
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2 = r0.build()
            return r2
    }

    @Override // p308oi.a
    public /* bridge */ /* synthetic */ com.apple.mediaservices.amskit.datastorage.AMSAnyMap invoke() {
            r0 = this;
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.invoke()
            return r0
    }
}
