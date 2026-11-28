package com.apple.mediaservices.amskit.network;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 32\u00020\u0001:\u00013B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0013\u001a\u00020\u00122\u0018\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000f0\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u001b¢\u0006\u0004\b\u0019\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u00102\b\u0010\u001e\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u001f\u0010 J'\u0010!\u001a\u00020\u00122\u0018\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000f0\u000e¢\u0006\u0004\b!\u0010\u0014J\u0015\u0010$\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b&\u0010\bJ\u001b\u0010*\u001a\u00020\u00122\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'¢\u0006\u0004\b*\u0010+J\u0015\u0010.\u001a\u00020\u00122\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u00100\u001a\u0004\b1\u00102¨\u00064"}, d2 = {"Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder;", "", "Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;", "internal", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;)V", "Ljava/net/URL;", "url", "(Ljava/net/URL;)V", "Lcom/apple/mediaservices/amskit/network/HTTPRequest;", "request", "(Lcom/apple/mediaservices/amskit/network/HTTPRequest;)V", "build", "()Lcom/apple/mediaservices/amskit/network/HTTPRequest;", "LFj/i;", "Lkotlin/Pair;", "", "headers", "", "withAdditionalHeaders", "(LFj/i;)V", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "body", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding;", "encoding", "withBody", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAny;Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding;)V", "", "([B)V", "name", "value", "withHeader", "(Ljava/lang/String;Ljava/lang/String;)V", "withHeaders", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;", "method", "withMethod", "(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;)V", "withURL", "", "", "characters", "withURLAdditionalEncodedCharacters", "(Ljava/util/Set;)V", "", "useOnlyCacheData", "withUseOnlyCacheData", "(Z)V", "Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/HTTPRequestBuilder;", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HTTPRequestBuilder {
    public static final com.apple.mediaservices.amskit.network.HTTPRequestBuilder.Companion Companion = null;
    private final com.apple.mediaservices.amskit.bindings.HTTPRequestBuilder internal;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\r"}, d2 = {"Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder$Companion;", "", "<init>", "()V", "Ljava/net/URL;", "url", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder;", "", "block", "Lcom/apple/mediaservices/amskit/network/HTTPRequest;", "build", "(Ljava/net/URL;Loi/l;)Lcom/apple/mediaservices/amskit/network/HTTPRequest;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amskit.network.HTTPRequest build$default(com.apple.mediaservices.amskit.network.HTTPRequestBuilder.Companion r0, java.net.URL r1, p308oi.l r2, int r3, java.lang.Object r4) {
                r0 = r3 & 2
                if (r0 == 0) goto L6
                com.apple.mediaservices.amskit.network.HTTPRequestBuilder$Companion$build$1 r2 = com.apple.mediaservices.amskit.network.HTTPRequestBuilder$Companion$build$1.INSTANCE
            L6:
                java.lang.String r0 = "url"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "block"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.network.HTTPRequestBuilder r0 = new com.apple.mediaservices.amskit.network.HTTPRequestBuilder
                r0.<init>(r1)
                r2.invoke(r0)
                com.apple.mediaservices.amskit.network.HTTPRequest r0 = r0.build()
                return r0
        }

        public final com.apple.mediaservices.amskit.network.HTTPRequest build(java.net.URL r1, p308oi.l<? super com.apple.mediaservices.amskit.network.HTTPRequestBuilder, kotlin.Unit> r2) {
                r0 = this;
                java.lang.String r0 = "url"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "block"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.network.HTTPRequestBuilder r0 = new com.apple.mediaservices.amskit.network.HTTPRequestBuilder
                r0.<init>(r1)
                r2.invoke(r0)
                com.apple.mediaservices.amskit.network.HTTPRequest r0 = r0.build()
                return r0
        }
    }

    static {
            com.apple.mediaservices.amskit.network.HTTPRequestBuilder$Companion r0 = new com.apple.mediaservices.amskit.network.HTTPRequestBuilder$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.network.HTTPRequestBuilder.Companion = r0
            return
    }

    public HTTPRequestBuilder(com.apple.mediaservices.amskit.bindings.HTTPRequestBuilder r2) {
            r1 = this;
            java.lang.String r0 = "internal"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.internal = r2
            return
    }

    public HTTPRequestBuilder(com.apple.mediaservices.amskit.network.HTTPRequest r2) {
            r1 = this;
            java.lang.String r0 = "request"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.HTTPRequestBuilder r0 = new com.apple.mediaservices.amskit.bindings.HTTPRequestBuilder
            com.apple.mediaservices.amskit.bindings.HTTPRequest r2 = r2.getInternal$AMSKit_fullRelease()
            r0.<init>(r2)
            r1.<init>(r0)
            return
    }

    public HTTPRequestBuilder(java.net.URL r4) {
            r3 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.mediaservices.amskit.bindings.HTTPRequestBuilder r0 = new com.apple.mediaservices.amskit.bindings.HTTPRequestBuilder
            com.apple.mediaservices.amskit.bindings.AMSURL$Companion r1 = com.apple.mediaservices.amskit.bindings.AMSURL.Companion
            java.lang.String r4 = r4.toString()
            java.lang.String r2 = "toString(...)"
            kotlin.jvm.internal.l.f(r4, r2)
            com.apple.mediaservices.amskit.bindings.ExpectedAMSURL r4 = r1.parse(r4)
            com.apple.mediaservices.amskit.bindings.Expected r4 = r4.toExpected()
            java.lang.Object r4 = r4.getOrThrow()
            java.lang.String r1 = "getOrThrow(...)"
            kotlin.jvm.internal.l.f(r4, r1)
            com.apple.mediaservices.amskit.bindings.AMSURL r4 = (com.apple.mediaservices.amskit.bindings.AMSURL) r4
            r0.<init>(r4)
            r3.<init>(r0)
            return
    }

    public final com.apple.mediaservices.amskit.network.HTTPRequest build() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.HTTPRequestBuilder r0 = r0.internal
            com.apple.mediaservices.amskit.bindings.HTTPRequest r0 = r0.buildSPtr()
            com.apple.mediaservices.amskit.network.HTTPRequest r0 = com.apple.mediaservices.amskit.bindings.HTTPRequestKt.wrap(r0)
            return r0
    }

    public final com.apple.mediaservices.amskit.bindings.HTTPRequestBuilder getInternal$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.HTTPRequestBuilder r0 = r0.internal
            return r0
    }

    public final void withAdditionalHeaders(Fj.i<kotlin.Pair<java.lang.String, java.lang.String>> r2) {
            r1 = this;
            java.lang.String r0 = "headers"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap$Companion r0 = com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap.Companion
            com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap r2 = r0.fromSequence$AMSKit_fullRelease(r2)
            com.apple.mediaservices.amskit.bindings.HTTPRequestBuilder r1 = r1.internal     // Catch: java.lang.Throwable -> L17
            r1.withAdditionalHeaders(r2)     // Catch: java.lang.Throwable -> L17
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L17
            r1 = 0
            N5.b0.b(r2, r1)
            return
        L17:
            r1 = move-exception
            throw r1     // Catch: java.lang.Throwable -> L19
        L19:
            r0 = move-exception
            N5.b0.b(r2, r1)
            throw r0
    }

    public final void withBody(com.apple.mediaservices.amskit.datastorage.AMSAny r2, com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding r3) {
            r1 = this;
            java.lang.String r0 = "body"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "encoding"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.bindings.HTTPRequestBuilder r1 = r1.internal
            com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r2 = r2.getInternal$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$NativeEnum r3 = r3.getInternal$AMSKit_fullRelease()
            byte r3 = r3.getValue()
            r1.withBody(r2, r3)
            return
    }

    public final void withBody(byte[] r2) {
            r1 = this;
            java.lang.String r0 = "body"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.DataBuffer r0 = new com.apple.mediaservices.amskit.bindings.DataBuffer
            r0.<init>(r2)
            com.apple.mediaservices.amskit.bindings.HTTPRequestBuilder r1 = r1.internal     // Catch: java.lang.Throwable -> L15
            r1.withBody(r0)     // Catch: java.lang.Throwable -> L15
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L15
            r0.close()
            return
        L15:
            r1 = move-exception
            throw r1     // Catch: java.lang.Throwable -> L17
        L17:
            r2 = move-exception
            N5.b0.b(r0, r1)
            throw r2
    }

    public final void withHeader(java.lang.String r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.HTTPRequestBuilder r1 = r1.internal
            r1.withHeader(r2, r3)
            return
    }

    public final void withHeaders(Fj.i<kotlin.Pair<java.lang.String, java.lang.String>> r2) {
            r1 = this;
            java.lang.String r0 = "headers"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap$Companion r0 = com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap.Companion
            com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap r2 = r0.fromSequence$AMSKit_fullRelease(r2)
            com.apple.mediaservices.amskit.bindings.HTTPRequestBuilder r1 = r1.internal     // Catch: java.lang.Throwable -> L17
            r1.withHeaders(r2)     // Catch: java.lang.Throwable -> L17
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L17
            r1 = 0
            N5.b0.b(r2, r1)
            return
        L17:
            r1 = move-exception
            throw r1     // Catch: java.lang.Throwable -> L19
        L19:
            r0 = move-exception
            N5.b0.b(r2, r1)
            throw r0
    }

    public final void withMethod(com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod r2) {
            r1 = this;
            java.lang.String r0 = "method"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.HTTPRequestBuilder r1 = r1.internal
            int r2 = r2.getValue$AMSKit_fullRelease()
            r1.withMethod(r2)
            return
    }

    public final void withURL(java.net.URL r2) {
            r1 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.HTTPRequestBuilder r1 = r1.internal
            com.apple.mediaservices.amskit.bindings.AMSURL r2 = com.apple.mediaservices.amskit.bindings.AMSURLKt.toAMSURL(r2)
            r1.withURL(r2)
            return
    }

    public final void withURLAdditionalEncodedCharacters(java.util.Set<java.lang.Byte> r3) {
            r2 = this;
            java.lang.String r0 = "characters"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.bindings.CharSet r0 = new com.apple.mediaservices.amskit.bindings.CharSet
            r0.<init>()
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L22
        Le:
            boolean r1 = r3.hasNext()     // Catch: java.lang.Throwable -> L22
            if (r1 == 0) goto L24
            java.lang.Object r1 = r3.next()     // Catch: java.lang.Throwable -> L22
            java.lang.Number r1 = (java.lang.Number) r1     // Catch: java.lang.Throwable -> L22
            byte r1 = r1.byteValue()     // Catch: java.lang.Throwable -> L22
            r0.insert(r1)     // Catch: java.lang.Throwable -> L22
            goto Le
        L22:
            r2 = move-exception
            goto L2f
        L24:
            com.apple.mediaservices.amskit.bindings.HTTPRequestBuilder r2 = r2.internal     // Catch: java.lang.Throwable -> L22
            r2.withURLAdditionalEncodedCharacters(r0)     // Catch: java.lang.Throwable -> L22
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L22
            r0.close()
            return
        L2f:
            throw r2     // Catch: java.lang.Throwable -> L30
        L30:
            r3 = move-exception
            N5.b0.b(r0, r2)
            throw r3
    }

    public final void withUseOnlyCacheData(boolean r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.HTTPRequestBuilder r0 = r0.internal
            r0.withUseOnlyCacheData(r1)
            return
    }
}
