package com.apple.mediaservices.amskit.network;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0011\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0015\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R#\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u00170\u00168F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001f\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/apple/mediaservices/amskit/network/HTTPRequest;", "", "Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;", "internal", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;)V", "Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;", "", "useOnlyCacheData", "Z", "getUseOnlyCacheData", "()Z", "Ljava/net/URL;", "getUrl", "()Ljava/net/URL;", "url", "", "getBody", "()[B", "body", "LFj/i;", "Lkotlin/Pair;", "", "getHeaders", "()LFj/i;", "headers", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;", "getMethod", "()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;", "method", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HTTPRequest {
    private final com.apple.mediaservices.amskit.bindings.HTTPRequest internal;
    private final boolean useOnlyCacheData;

    public HTTPRequest(com.apple.mediaservices.amskit.bindings.HTTPRequest r2) {
            r1 = this;
            java.lang.String r0 = "internal"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.internal = r2
            boolean r2 = r2.getUseOnlyCacheData()
            r1.useOnlyCacheData = r2
            return
    }

    public final byte[] getBody() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.HTTPRequest r0 = r0.internal
            com.apple.mediaservices.amskit.bindings.DataBufferView r0 = r0.getBody()
            byte[] r0 = r0.getData()
            return r0
    }

    public final Fj.i<kotlin.Pair<java.lang.String, java.lang.String>> getHeaders() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.HTTPRequest r0 = r0.internal
            com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap r0 = r0.getHeaders()
            Fj.i r0 = r0.asSequence()
            return r0
    }

    public final com.apple.mediaservices.amskit.bindings.HTTPRequest getInternal$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.HTTPRequest r0 = r0.internal
            return r0
    }

    public final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod getMethod() {
            r3 = this;
            com.apple.mediaservices.amskit.bindings.HTTPRequest r3 = r3.internal
            int r3 = r3.getMethod()
            hi.a r0 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod.getEntries()
            java.util.Iterator r0 = r0.iterator()
        Le:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L21
            java.lang.Object r1 = r0.next()
            com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod r1 = (com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod) r1
            int r2 = r1.getValue$AMSKit_fullRelease()
            if (r2 != r3) goto Le
            return r1
        L21:
            java.util.NoSuchElementException r3 = new java.util.NoSuchElementException
            java.lang.String r0 = "Collection contains no element matching the predicate."
            r3.<init>(r0)
            throw r3
    }

    public final java.net.URL getUrl() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.HTTPRequest r0 = r0.internal
            com.apple.mediaservices.amskit.bindings.AMSURL r0 = r0.getURL()
            java.net.URL r0 = r0.toURL$AMSKit_fullRelease()
            return r0
    }

    public final boolean getUseOnlyCacheData() {
            r0 = this;
            boolean r0 = r0.useOnlyCacheData
            return r0
    }
}
