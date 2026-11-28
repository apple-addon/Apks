package com.apple.mediaservices.amskit.network;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\f0\t¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0014H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0019\u001a\u00020\u0018H\u0096\u0001¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001b\u0010&\u001a\u00020!8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R!\u0010,\u001a\b\u0012\u0004\u0012\u00020(0'8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b)\u0010#\u001a\u0004\b*\u0010+R\u0017\u0010.\u001a\u00020-8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001b\u00106\u001a\u0002028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b3\u0010#\u001a\u0004\b4\u00105R\u001b\u0010;\u001a\u0002078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b8\u0010#\u001a\u0004\b9\u0010:R\u001b\u0010>\u001a\u00020<8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b=\u0010#\u001a\u0004\b>\u0010?R\u001b\u0010A\u001a\u00020<8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b@\u0010#\u001a\u0004\bA\u0010?R\u001b\u0010C\u001a\u00020<8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bB\u0010#\u001a\u0004\bC\u0010?R\u001b\u0010E\u001a\u00020<8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bD\u0010#\u001a\u0004\bE\u0010?R\u001b\u0010J\u001a\u00020F8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bG\u0010#\u001a\u0004\bH\u0010I¨\u0006K"}, d2 = {"Lcom/apple/mediaservices/amskit/network/HTTPResponse;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;", "native", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;)V", "", "key", "LFj/i;", "getHeader", "(Ljava/lang/String;)LFj/i;", "Lkotlin/Pair;", "getAllHeaders", "()LFj/i;", "Ljava/nio/ByteBuffer;", "getBodyAsByteBuffer", "()Ljava/nio/ByteBuffer;", "toString", "()Ljava/lang/String;", "Lcom/apple/mediaservices/amskit/AMSException;", "successfulStatusCodeOrError$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/AMSException;", "successfulStatusCodeOrError", "", "close", "()V", "Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;", "getNative$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;", "Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;", "headers", "Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;", "", "body$delegate", "Lai/k;", "getBody", "()[B", "body", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "decodedObject$delegate", "getDecodedObject", "()Lcom/apple/mediaservices/amskit/bindings/Expected;", "decodedObject", "", "bodySize", "J", "getBodySize", "()J", "Ljava/net/URL;", "url$delegate", "getUrl", "()Ljava/net/URL;", "url", "", "statusCode$delegate", "getStatusCode", "()I", "statusCode", "", "isStatusCodeRedirect$delegate", "isStatusCodeRedirect", "()Z", "isStatusCodeSuccessful$delegate", "isStatusCodeSuccessful", "isStatusCodeClientError$delegate", "isStatusCodeClientError", "isStatusCodeServerError$delegate", "isStatusCodeServerError", "Lcom/apple/mediaservices/amskit/network/HTTPMetrics;", "metrics$delegate", "getMetrics", "()Lcom/apple/mediaservices/amskit/network/HTTPMetrics;", "metrics", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HTTPResponse implements java.lang.AutoCloseable {
    private final p020ai.k body$delegate;
    private final long bodySize;
    private final p020ai.k decodedObject$delegate;
    private final com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap headers;
    private final p020ai.k isStatusCodeClientError$delegate;
    private final p020ai.k isStatusCodeRedirect$delegate;
    private final p020ai.k isStatusCodeServerError$delegate;
    private final p020ai.k isStatusCodeSuccessful$delegate;
    private final p020ai.k metrics$delegate;

    /* JADX INFO: renamed from: native, reason: not valid java name */
    private final com.apple.mediaservices.amskit.bindings.HTTPResponse f14native;
    private final p020ai.k statusCode$delegate;
    private final p020ai.k url$delegate;

    public HTTPResponse(com.apple.mediaservices.amskit.bindings.HTTPResponse r3) {
            r2 = this;
            java.lang.String r0 = "native"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>()
            r2.f14native = r3
            com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap r0 = r3.getHeaders()
            r2.headers = r0
            K.b r0 = new K.b
            r1 = 2
            r0.<init>(r2, r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.body$delegate = r0
            Ck.F r0 = new Ck.F
            r1 = 4
            r0.<init>(r2, r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.decodedObject$delegate = r0
            com.apple.mediaservices.amskit.bindings.DataBufferView r3 = r3.getBody()
            int r3 = r3.size()
            long r0 = (long) r3
            r2.bodySize = r0
            Ck.G r3 = new Ck.G
            r0 = 7
            r3.<init>(r2, r0)
            ai.t r3 = p020ai.l.b(r3)
            r2.url$delegate = r3
            E5.a r3 = new E5.a
            r0 = 8
            r3.<init>(r2, r0)
            ai.t r3 = p020ai.l.b(r3)
            r2.statusCode$delegate = r3
            Sa.o r3 = new Sa.o
            r0 = 10
            r3.<init>(r2, r0)
            ai.t r3 = p020ai.l.b(r3)
            r2.isStatusCodeRedirect$delegate = r3
            Sa.p r3 = new Sa.p
            r0 = 8
            r3.<init>(r2, r0)
            ai.t r3 = p020ai.l.b(r3)
            r2.isStatusCodeSuccessful$delegate = r3
            Ck.V r3 = new Ck.V
            r0 = 6
            r3.<init>(r2, r0)
            ai.t r3 = p020ai.l.b(r3)
            r2.isStatusCodeClientError$delegate = r3
            Sa.r r3 = new Sa.r
            r3.<init>(r2, r0)
            ai.t r3 = p020ai.l.b(r3)
            r2.isStatusCodeServerError$delegate = r3
            Sa.s r3 = new Sa.s
            r0 = 5
            r3.<init>(r2, r0)
            ai.t r3 = p020ai.l.b(r3)
            r2.metrics$delegate = r3
            return
    }

    public static /* synthetic */ boolean a(com.apple.mediaservices.amskit.network.HTTPResponse r0) {
            boolean r0 = isStatusCodeClientError_delegate$lambda$8(r0)
            return r0
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.bindings.Expected b(com.apple.mediaservices.amskit.network.HTTPResponse r0) {
            com.apple.mediaservices.amskit.bindings.Expected r0 = decodedObject_delegate$lambda$3(r0)
            return r0
    }

    private static final byte[] body_delegate$lambda$0(com.apple.mediaservices.amskit.network.HTTPResponse r0) {
            com.apple.mediaservices.amskit.bindings.HTTPResponse r0 = r0.f14native
            com.apple.mediaservices.amskit.bindings.DataBufferView r0 = r0.getBody()
            byte[] r0 = r0.getData()
            return r0
    }

    public static /* synthetic */ byte[] c(com.apple.mediaservices.amskit.network.HTTPResponse r0) {
            byte[] r0 = body_delegate$lambda$0(r0)
            return r0
    }

    private static final com.apple.mediaservices.amskit.bindings.Expected decodedObject_delegate$lambda$3(com.apple.mediaservices.amskit.network.HTTPResponse r2) {
            com.apple.mediaservices.amskit.bindings.HTTPResponse r2 = r2.f14native
            com.apple.mediaservices.amskit.bindings.ExpectedAnyMapReferenceWrapper r2 = r2.getDecodedObject()
            com.apple.mediaservices.amskit.bindings.Expected r2 = r2.toExpected()
            b0.A r0 = new b0.A
            r1 = 3
            r0.<init>(r1)
            com.apple.mediaservices.amskit.bindings.Expected r2 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r2, r0)
            return r2
    }

    private static final com.apple.mediaservices.amskit.datastorage.AMSAnyMap decodedObject_delegate$lambda$3$lambda$2(com.apple.mediaservices.amskit.bindings.AnyMapReferenceWrapper r2) {
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0 = r2.get()     // Catch: java.lang.Throwable -> L10
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.wrap()     // Catch: java.lang.Throwable -> L10
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.copy()     // Catch: java.lang.Throwable -> L10
            r2.close()
            return r0
        L10:
            r0 = move-exception
            throw r0     // Catch: java.lang.Throwable -> L12
        L12:
            r1 = move-exception
            N5.b0.b(r2, r0)
            throw r1
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.network.HTTPMetrics h(com.apple.mediaservices.amskit.network.HTTPResponse r0) {
            com.apple.mediaservices.amskit.network.HTTPMetrics r0 = metrics_delegate$lambda$10(r0)
            return r0
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.datastorage.AMSAnyMap i(com.apple.mediaservices.amskit.bindings.AnyMapReferenceWrapper r0) {
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = decodedObject_delegate$lambda$3$lambda$2(r0)
            return r0
    }

    private static final boolean isStatusCodeClientError_delegate$lambda$8(com.apple.mediaservices.amskit.network.HTTPResponse r0) {
            com.apple.mediaservices.amskit.bindings.HTTPResponse r0 = r0.f14native
            boolean r0 = r0.getIsStatusCodeClientError()
            return r0
    }

    private static final boolean isStatusCodeRedirect_delegate$lambda$6(com.apple.mediaservices.amskit.network.HTTPResponse r0) {
            com.apple.mediaservices.amskit.bindings.HTTPResponse r0 = r0.f14native
            boolean r0 = r0.getIsStatusCodeRedirect()
            return r0
    }

    private static final boolean isStatusCodeServerError_delegate$lambda$9(com.apple.mediaservices.amskit.network.HTTPResponse r0) {
            com.apple.mediaservices.amskit.bindings.HTTPResponse r0 = r0.f14native
            boolean r0 = r0.getIsStatusCodeServerError()
            return r0
    }

    private static final boolean isStatusCodeSuccessful_delegate$lambda$7(com.apple.mediaservices.amskit.network.HTTPResponse r0) {
            com.apple.mediaservices.amskit.bindings.HTTPResponse r0 = r0.f14native
            boolean r0 = r0.getIsStatusCodeSuccessful()
            return r0
    }

    public static /* synthetic */ int j(com.apple.mediaservices.amskit.network.HTTPResponse r0) {
            int r0 = statusCode_delegate$lambda$5(r0)
            return r0
    }

    public static /* synthetic */ java.net.URL k(com.apple.mediaservices.amskit.network.HTTPResponse r0) {
            java.net.URL r0 = url_delegate$lambda$4(r0)
            return r0
    }

    public static /* synthetic */ boolean l(com.apple.mediaservices.amskit.network.HTTPResponse r0) {
            boolean r0 = isStatusCodeRedirect_delegate$lambda$6(r0)
            return r0
    }

    public static /* synthetic */ boolean m(com.apple.mediaservices.amskit.network.HTTPResponse r0) {
            boolean r0 = isStatusCodeServerError_delegate$lambda$9(r0)
            return r0
    }

    private static final com.apple.mediaservices.amskit.network.HTTPMetrics metrics_delegate$lambda$10(com.apple.mediaservices.amskit.network.HTTPResponse r1) {
            com.apple.mediaservices.amskit.network.HTTPMetrics$Companion r0 = com.apple.mediaservices.amskit.network.HTTPMetrics.Companion
            com.apple.mediaservices.amskit.bindings.HTTPResponse r1 = r1.f14native
            com.apple.mediaservices.amskit.bindings.HTTPTransactionMetrics r1 = r1.getMetrics()
            com.apple.mediaservices.amskit.network.HTTPMetrics r1 = r0.fromNative$AMSKit_fullRelease(r1)
            return r1
    }

    public static /* synthetic */ boolean n(com.apple.mediaservices.amskit.network.HTTPResponse r0) {
            boolean r0 = isStatusCodeSuccessful_delegate$lambda$7(r0)
            return r0
    }

    private static final int statusCode_delegate$lambda$5(com.apple.mediaservices.amskit.network.HTTPResponse r0) {
            com.apple.mediaservices.amskit.bindings.HTTPResponse r0 = r0.f14native
            int r0 = r0.getStatusCode()
            return r0
    }

    private static final java.net.URL url_delegate$lambda$4(com.apple.mediaservices.amskit.network.HTTPResponse r1) {
            java.net.URL r0 = new java.net.URL
            com.apple.mediaservices.amskit.bindings.HTTPResponse r1 = r1.f14native
            java.lang.String r1 = r1.getURL()
            r0.<init>(r1)
            return r0
    }

    @Override // java.lang.AutoCloseable
    public void close() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.HTTPResponse r0 = r0.f14native
            r0.close()
            return
    }

    public final Fj.i<kotlin.Pair<java.lang.String, java.lang.String>> getAllHeaders() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap r0 = r0.headers
            Fj.i r0 = r0.asSequence()
            return r0
    }

    public final byte[] getBody() {
            r0 = this;
            ai.k r0 = r0.body$delegate
            java.lang.Object r0 = r0.getValue()
            byte[] r0 = (byte[]) r0
            return r0
    }

    @com.apple.mediaservices.amskit.bindings.DangerousSharedMemoryApi
    public final java.nio.ByteBuffer getBodyAsByteBuffer() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.HTTPResponse r0 = r0.f14native
            com.apple.mediaservices.amskit.bindings.DataBufferView r0 = r0.getBody()
            java.nio.ByteBuffer r0 = r0.getDataAsByteBuffer()
            return r0
    }

    public final long getBodySize() {
            r2 = this;
            long r0 = r2.bodySize
            return r0
    }

    public final com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAnyMap> getDecodedObject() {
            r0 = this;
            ai.k r0 = r0.decodedObject$delegate
            java.lang.Object r0 = r0.getValue()
            com.apple.mediaservices.amskit.bindings.Expected r0 = (com.apple.mediaservices.amskit.bindings.Expected) r0
            return r0
    }

    public final Fj.i<java.lang.String> getHeader(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap r1 = r1.headers
            Fj.i r1 = r1.asSequence(r2)
            return r1
    }

    public final com.apple.mediaservices.amskit.network.HTTPMetrics getMetrics() {
            r0 = this;
            ai.k r0 = r0.metrics$delegate
            java.lang.Object r0 = r0.getValue()
            com.apple.mediaservices.amskit.network.HTTPMetrics r0 = (com.apple.mediaservices.amskit.network.HTTPMetrics) r0
            return r0
    }

    public final com.apple.mediaservices.amskit.bindings.HTTPResponse getNative$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.HTTPResponse r0 = r0.f14native
            return r0
    }

    public final int getStatusCode() {
            r0 = this;
            ai.k r0 = r0.statusCode$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            return r0
    }

    public final java.net.URL getUrl() {
            r0 = this;
            ai.k r0 = r0.url$delegate
            java.lang.Object r0 = r0.getValue()
            java.net.URL r0 = (java.net.URL) r0
            return r0
    }

    public final boolean isStatusCodeClientError() {
            r0 = this;
            ai.k r0 = r0.isStatusCodeClientError$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final boolean isStatusCodeRedirect() {
            r0 = this;
            ai.k r0 = r0.isStatusCodeRedirect$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final boolean isStatusCodeServerError() {
            r0 = this;
            ai.k r0 = r0.isStatusCodeServerError$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final boolean isStatusCodeSuccessful() {
            r0 = this;
            ai.k r0 = r0.isStatusCodeSuccessful$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final com.apple.mediaservices.amskit.AMSException successfulStatusCodeOrError$AMSKit_fullRelease() {
            r9 = this;
            boolean r0 = r9.isStatusCodeSuccessful()
            if (r0 == 0) goto L8
            r9 = 0
            return r9
        L8:
            com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.invalidResponse
            com.apple.mediaservices.amskit.AMSException$Category r2 = com.apple.mediaservices.amskit.AMSException.Category.Network
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "response contained error status code "
            r0.<init>(r3)
            int r3 = r9.getStatusCode()
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder r0 = new com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder
            r0.<init>()
            byte[] r9 = r9.getBody()
            java.lang.String r4 = "httpBody"
            r0.put(r4, r9)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r6 = r0.build()
            com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
            r7 = 24
            r8 = 0
            r4 = 0
            r5 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
    }

    public java.lang.String toString() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.HTTPResponse r0 = r0.f14native
            java.lang.String r0 = com.apple.mediaservices.amskit.bindings.ToStringAdaptor.toString(r0)
            return r0
    }
}
