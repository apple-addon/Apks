package com.apple.mediaservices.amskit.idms;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\fR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\r"}, d2 = {"Lcom/apple/mediaservices/amskit/idms/IdMSStaticBag;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/IdMSStaticBag;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/IdMSStaticBag;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/IdMSStaticBag;", "getURL", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Ljava/net/URL;", "bagKey", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IdMSStaticBag {
    private final com.apple.mediaservices.amskit.bindings.IdMSStaticBag internal;

    public IdMSStaticBag(com.apple.mediaservices.amskit.bindings.IdMSStaticBag r2) {
            r1 = this;
            java.lang.String r0 = "internal"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.internal = r2
            return
    }

    public static /* synthetic */ java.net.URL a(com.apple.mediaservices.amskit.bindings.AMSURL r0) {
            java.net.URL r0 = getURL$lambda$0(r0)
            return r0
    }

    private static final java.net.URL getURL$lambda$0(com.apple.mediaservices.amskit.bindings.AMSURL r0) {
            java.net.URL r0 = r0.toURL$AMSKit_fullRelease()
            return r0
    }

    public final com.apple.mediaservices.amskit.bindings.IdMSStaticBag getInternal$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.IdMSStaticBag r0 = r0.internal
            return r0
    }

    public final com.apple.mediaservices.amskit.bindings.Expected<java.net.URL> getURL(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "bagKey"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.IdMSStaticBag r1 = r1.internal
            com.apple.mediaservices.amskit.bindings.ExpectedAMSURL r1 = r1.getURL(r2)
            com.apple.mediaservices.amskit.bindings.Expected r1 = r1.toExpected()
            I.X0 r2 = new I.X0
            r0 = 3
            r2.<init>(r0)
            com.apple.mediaservices.amskit.bindings.Expected r1 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r1, r2)
            return r1
    }
}
