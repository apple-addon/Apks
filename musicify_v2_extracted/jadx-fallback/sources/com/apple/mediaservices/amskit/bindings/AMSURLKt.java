package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"toAMSURL", "Lcom/apple/mediaservices/amskit/bindings/AMSURL;", "Ljava/net/URL;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AMSURLKt {
    public static final com.apple.mediaservices.amskit.bindings.AMSURL toAMSURL(java.net.URL r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.AMSURL$Companion r0 = com.apple.mediaservices.amskit.bindings.AMSURL.Companion
            java.lang.String r2 = r2.toString()
            java.lang.String r1 = "toString(...)"
            kotlin.jvm.internal.l.f(r2, r1)
            com.apple.mediaservices.amskit.bindings.ExpectedAMSURL r2 = r0.parse(r2)
            com.apple.mediaservices.amskit.bindings.Expected r2 = r2.toExpected()
            java.lang.Object r2 = r2.getOrThrow()
            java.lang.String r0 = "getOrThrow(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            com.apple.mediaservices.amskit.bindings.AMSURL r2 = (com.apple.mediaservices.amskit.bindings.AMSURL) r2
            return r2
    }
}
