package com.apple.android.music.storeapi.modelprivate;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010!\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0002MNB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010L\u001a\u00020 R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR&\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010%\u001a\u00020&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010+\u001a\u00020&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010(\"\u0004\b-\u0010*R\u001a\u0010.\u001a\u00020&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010(\"\u0004\b0\u0010*R\u001a\u00101\u001a\u000202X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001a\u00107\u001a\u000202X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00104\"\u0004\b9\u00106R\u001a\u0010:\u001a\u000202X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u00104\"\u0004\b<\u00106R\u001a\u0010=\u001a\u00020&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010(\"\u0004\b?\u0010*R&\u0010@\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\"\"\u0004\bB\u0010$R \u0010C\u001a\b\u0012\u0004\u0012\u00020 0DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u001a\u0010I\u001a\u00020&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010(\"\u0004\bK\u0010*¨\u0006O"}, d2 = {"Lcom/apple/android/music/storeapi/modelprivate/Request;", "", "builder", "Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;", "<init>", "(Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;)V", "uri", "Landroid/net/Uri;", "getUri", "()Landroid/net/Uri;", "setUri", "(Landroid/net/Uri;)V", "headers", "Lcom/apple/android/music/storeapi/modelprivate/Headers;", "getHeaders", "()Lcom/apple/android/music/storeapi/modelprivate/Headers;", "setHeaders", "(Lcom/apple/android/music/storeapi/modelprivate/Headers;)V", "body", "", "getBody", "()[B", "setBody", "([B)V", "method", "Lcom/apple/android/music/storeapi/modelprivate/Request$Method;", "getMethod", "()Lcom/apple/android/music/storeapi/modelprivate/Request$Method;", "setMethod", "(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V", "params", "", "", "getParams", "()Ljava/util/Map;", "setParams", "(Ljava/util/Map;)V", "streamMode", "", "getStreamMode", "()Z", "setStreamMode", "(Z)V", "shouldCache", "getShouldCache", "setShouldCache", "enforceIdmsOidPinning", "getEnforceIdmsOidPinning", "setEnforceIdmsOidPinning", "readTimeout", "", "getReadTimeout", "()I", "setReadTimeout", "(I)V", "writeTimeout", "getWriteTimeout", "setWriteTimeout", "connectTimeout", "getConnectTimeout", "setConnectTimeout", "followRedirects", "getFollowRedirects", "setFollowRedirects", "tagger", "getTagger", "setTagger", "extraCookies", "", "getExtraCookies", "()Ljava/util/List;", "setExtraCookies", "(Ljava/util/List;)V", "includeDefaultCookies", "getIncludeDefaultCookies", "setIncludeDefaultCookies", "urlWithParams", "Method", "Builder", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Request {
    private byte[] body;
    private int connectTimeout;
    private boolean enforceIdmsOidPinning;
    private java.util.List<java.lang.String> extraCookies;
    private boolean followRedirects;
    private com.apple.android.music.storeapi.modelprivate.Headers headers;
    private boolean includeDefaultCookies;
    private com.apple.android.music.storeapi.modelprivate.Request.Method method;
    private java.util.Map<java.lang.String, java.lang.String> params;
    private int readTimeout;
    private boolean shouldCache;
    private boolean streamMode;
    private java.util.Map<java.lang.String, java.lang.Object> tagger;
    private android.net.Uri uri;
    private int writeTimeout;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010!\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u00107\u001a\u0004\u0018\u00010\u0005J\u000e\u00108\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u00109\u001a\u00020:J\u0016\u0010;\u001a\u00020\u00002\u0006\u0010<\u001a\u00020\b2\u0006\u0010=\u001a\u00020\bJ\u001a\u0010>\u001a\u00020\u00002\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0?J\u0012\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007J\u000e\u0010A\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010B\u001a\u00020\u00002\u0006\u0010C\u001a\u00020\b2\u0006\u0010D\u001a\u00020\bJ\u001c\u0010E\u001a\u00020\u00002\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010?J\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0?J\u000e\u0010F\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\rJ\u0017\u0010F\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0002\bGJ\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\u0000J\u000e\u0010H\u001a\u00020\u00002\u0006\u0010I\u001a\u00020\u000fJ\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010J\u001a\u00020\u000fJ\u000e\u0010\u001e\u001a\u00020\u00002\u0006\u0010K\u001a\u00020\u001bJ\u000e\u0010\"\u001a\u00020\u00002\u0006\u0010K\u001a\u00020\u001bJ\u000e\u0010%\u001a\u00020\u00002\u0006\u0010K\u001a\u00020\u001bJ\u000e\u0010&\u001a\u00020\u00002\u0006\u0010L\u001a\u00020\u000fJ\u0016\u0010)\u001a\u00020\u00002\u0006\u0010<\u001a\u00020\b2\u0006\u0010=\u001a\u00020\u0001J\u000e\u0010M\u001a\u00020\u00002\u0006\u0010N\u001a\u00020\bJ\u000e\u00104\u001a\u00020\u00002\u0006\u0010O\u001a\u00020\u000fJ\u000e\u0010P\u001a\u00020Q2\u0006\u0010R\u001a\u00020\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\u001a\u0010\u0017\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001fR\u001a\u0010#\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010\u001fR\u001a\u0010&\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0011\"\u0004\b(\u0010\u0013R&\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R \u0010.\u001a\b\u0012\u0004\u0012\u00020\b0/X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001a\u00104\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0011\"\u0004\b6\u0010\u0013¨\u0006S"}, d2 = {"Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;", "", "<init>", "()V", "uri", "Landroid/net/Uri;", "headers", "", "", "method", "Lcom/apple/android/music/storeapi/modelprivate/Request$Method;", "params", "body", "", "streamMode", "", "getStreamMode", "()Z", "setStreamMode", "(Z)V", "shouldCache", "getShouldCache", "setShouldCache", "enforceIdmsOidPinning", "getEnforceIdmsOidPinning", "setEnforceIdmsOidPinning", "readTimeout", "", "getReadTimeout", "()I", "setReadTimeout", "(I)V", "writeTimeout", "getWriteTimeout", "setWriteTimeout", "connectTimeout", "getConnectTimeout", "setConnectTimeout", "followRedirects", "getFollowRedirects", "setFollowRedirects", "tagger", "getTagger", "()Ljava/util/Map;", "setTagger", "(Ljava/util/Map;)V", "extraCookies", "", "getExtraCookies", "()Ljava/util/List;", "setExtraCookies", "(Ljava/util/List;)V", "includeDefaultCookies", "getIncludeDefaultCookies", "setIncludeDefaultCookies", "getUri", "setUri", "build", "Lcom/apple/android/music/storeapi/modelprivate/Request;", "addHeader", "key", "value", "addHeaders", "", "getHeaders", "setMethod", "setParam", "paramName", "paramValue", "addParams", "setBody", "setBodyOptional", "enableCache", "cache", "enforce", "timeout", "follow", "setPerRequestCookie", "cookie", "include", "assignFrom", "", "requestBuilder", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Builder {
        private byte[] body;
        private int connectTimeout;
        private boolean enforceIdmsOidPinning;
        private java.util.List<java.lang.String> extraCookies;
        private boolean followRedirects;
        private final java.util.Map<java.lang.String, java.lang.String> headers;
        private boolean includeDefaultCookies;
        private com.apple.android.music.storeapi.modelprivate.Request.Method method;
        private java.util.Map<java.lang.String, java.lang.String> params;
        private int readTimeout;
        private boolean shouldCache;
        private boolean streamMode;
        private java.util.Map<java.lang.String, java.lang.Object> tagger;
        private android.net.Uri uri;
        private int writeTimeout;

        public Builder() {
                r2 = this;
                r2.<init>()
                java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
                r0.<init>()
                r2.headers = r0
                com.apple.android.music.storeapi.modelprivate.Request$Method r0 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
                r2.method = r0
                java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
                r0.<init>()
                r2.params = r0
                r0 = 0
                byte[] r0 = new byte[r0]
                r2.body = r0
                r0 = 1
                r2.followRedirects = r0
                java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
                r1.<init>()
                r2.tagger = r1
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                r2.extraCookies = r1
                r2.includeDefaultCookies = r0
                return
        }

        public final com.apple.android.music.storeapi.modelprivate.Request.Builder addHeader(java.lang.String r2, java.lang.String r3) {
                r1 = this;
                java.lang.String r0 = "key"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r3, r0)
                java.util.Map<java.lang.String, java.lang.String> r0 = r1.headers
                r0.put(r2, r3)
                return r1
        }

        public final com.apple.android.music.storeapi.modelprivate.Request.Builder addHeaders(java.util.Map<java.lang.String, java.lang.String> r3) {
                r2 = this;
                java.lang.String r0 = "headers"
                kotlin.jvm.internal.l.g(r3, r0)
                java.util.Set r3 = r3.entrySet()
                java.util.Iterator r3 = r3.iterator()
            Ld:
                boolean r0 = r3.hasNext()
                if (r0 == 0) goto L29
                java.lang.Object r0 = r3.next()
                java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                java.lang.Object r1 = r0.getKey()
                java.lang.String r1 = (java.lang.String) r1
                java.lang.Object r0 = r0.getValue()
                java.lang.String r0 = (java.lang.String) r0
                r2.addHeader(r1, r0)
                goto Ld
            L29:
                return r2
        }

        public final com.apple.android.music.storeapi.modelprivate.Request.Builder addParams(java.util.Map<java.lang.String, java.lang.String> r3) {
                r2 = this;
                if (r3 == 0) goto L26
                java.util.Set r3 = r3.entrySet()
                java.util.Iterator r3 = r3.iterator()
            La:
                boolean r0 = r3.hasNext()
                if (r0 == 0) goto L26
                java.lang.Object r0 = r3.next()
                java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                java.lang.Object r1 = r0.getKey()
                java.lang.String r1 = (java.lang.String) r1
                java.lang.Object r0 = r0.getValue()
                java.lang.String r0 = (java.lang.String) r0
                r2.setParam(r1, r0)
                goto La
            L26:
                return r2
        }

        public final void assignFrom(com.apple.android.music.storeapi.modelprivate.Request.Builder r3) {
                r2 = this;
                java.lang.String r0 = "requestBuilder"
                kotlin.jvm.internal.l.g(r3, r0)
                android.net.Uri r0 = r3.uri
                r2.uri = r0
                com.apple.android.music.storeapi.modelprivate.Request$Method r0 = r3.method
                r2.method = r0
                java.util.Map<java.lang.String, java.lang.String> r0 = r2.headers
                r0.clear()
                java.util.Map<java.lang.String, java.lang.String> r0 = r2.headers
                java.util.Map<java.lang.String, java.lang.String> r1 = r3.headers
                r0.putAll(r1)
                java.util.Map<java.lang.String, java.lang.String> r0 = r2.params
                r0.clear()
                java.util.Map<java.lang.String, java.lang.String> r0 = r2.params
                java.util.Map<java.lang.String, java.lang.String> r1 = r3.params
                r0.putAll(r1)
                byte[] r0 = r3.body
                r2.body = r0
                boolean r0 = r3.streamMode
                r2.streamMode = r0
                boolean r0 = r3.shouldCache
                r2.shouldCache = r0
                boolean r0 = r3.enforceIdmsOidPinning
                r2.enforceIdmsOidPinning = r0
                int r0 = r3.readTimeout
                r2.readTimeout = r0
                int r0 = r3.writeTimeout
                r2.writeTimeout = r0
                int r0 = r3.connectTimeout
                r2.connectTimeout = r0
                boolean r0 = r3.followRedirects
                r2.followRedirects = r0
                java.util.Map<java.lang.String, java.lang.Object> r0 = r3.tagger
                r2.tagger = r0
                java.util.List<java.lang.String> r0 = r3.extraCookies
                r2.extraCookies = r0
                boolean r3 = r3.includeDefaultCookies
                r2.includeDefaultCookies = r3
                return
        }

        public final byte[] body() {
                r0 = this;
                byte[] r0 = r0.body
                return r0
        }

        public final com.apple.android.music.storeapi.modelprivate.Request build() {
                r1 = this;
                com.apple.android.music.storeapi.modelprivate.Request r0 = new com.apple.android.music.storeapi.modelprivate.Request
                r0.<init>(r1)
                return r0
        }

        public final com.apple.android.music.storeapi.modelprivate.Request.Builder enableCache(boolean r1) {
                r0 = this;
                r0.shouldCache = r1
                return r0
        }

        public final com.apple.android.music.storeapi.modelprivate.Request.Builder enforceIdmsOidPinning(boolean r1) {
                r0 = this;
                r0.enforceIdmsOidPinning = r1
                return r0
        }

        public final com.apple.android.music.storeapi.modelprivate.Request.Builder followRedirects(boolean r1) {
                r0 = this;
                r0.followRedirects = r1
                return r0
        }

        public final int getConnectTimeout() {
                r0 = this;
                int r0 = r0.connectTimeout
                return r0
        }

        public final boolean getEnforceIdmsOidPinning() {
                r0 = this;
                boolean r0 = r0.enforceIdmsOidPinning
                return r0
        }

        public final java.util.List<java.lang.String> getExtraCookies() {
                r0 = this;
                java.util.List<java.lang.String> r0 = r0.extraCookies
                return r0
        }

        public final boolean getFollowRedirects() {
                r0 = this;
                boolean r0 = r0.followRedirects
                return r0
        }

        public final java.util.Map<java.lang.String, java.lang.String> getHeaders() {
                r0 = this;
                java.util.Map<java.lang.String, java.lang.String> r0 = r0.headers
                return r0
        }

        public final boolean getIncludeDefaultCookies() {
                r0 = this;
                boolean r0 = r0.includeDefaultCookies
                return r0
        }

        public final int getReadTimeout() {
                r0 = this;
                int r0 = r0.readTimeout
                return r0
        }

        public final boolean getShouldCache() {
                r0 = this;
                boolean r0 = r0.shouldCache
                return r0
        }

        public final boolean getStreamMode() {
                r0 = this;
                boolean r0 = r0.streamMode
                return r0
        }

        public final java.util.Map<java.lang.String, java.lang.Object> getTagger() {
                r0 = this;
                java.util.Map<java.lang.String, java.lang.Object> r0 = r0.tagger
                return r0
        }

        public final android.net.Uri getUri() {
                r0 = this;
                android.net.Uri r0 = r0.uri
                return r0
        }

        public final int getWriteTimeout() {
                r0 = this;
                int r0 = r0.writeTimeout
                return r0
        }

        public final com.apple.android.music.storeapi.modelprivate.Request.Builder includeDefaultCookies(boolean r1) {
                r0 = this;
                r0.includeDefaultCookies = r1
                return r0
        }

        public final com.apple.android.music.storeapi.modelprivate.Request.Method method() {
                r0 = this;
                com.apple.android.music.storeapi.modelprivate.Request$Method r0 = r0.method
                return r0
        }

        public final java.util.Map<java.lang.String, java.lang.String> params() {
                r0 = this;
                java.util.Map<java.lang.String, java.lang.String> r0 = r0.params
                return r0
        }

        public final com.apple.android.music.storeapi.modelprivate.Request.Builder setBody(byte[] r2) {
                r1 = this;
                java.lang.String r0 = "body"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.body = r2
                return r1
        }

        public final com.apple.android.music.storeapi.modelprivate.Request.Builder setBodyOptional(byte[] r1) {
                r0 = this;
                if (r1 == 0) goto L5
                r0.setBody(r1)
            L5:
                return r0
        }

        public final com.apple.android.music.storeapi.modelprivate.Request.Builder setConnectTimeout(int r1) {
                r0 = this;
                r0.connectTimeout = r1
                return r0
        }

        /* JADX INFO: renamed from: setConnectTimeout, reason: collision with other method in class */
        public final void m164setConnectTimeout(int r1) {
                r0 = this;
                r0.connectTimeout = r1
                return
        }

        public final void setEnforceIdmsOidPinning(boolean r1) {
                r0 = this;
                r0.enforceIdmsOidPinning = r1
                return
        }

        public final void setExtraCookies(java.util.List<java.lang.String> r2) {
                r1 = this;
                java.lang.String r0 = "<set-?>"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.extraCookies = r2
                return
        }

        public final void setFollowRedirects(boolean r1) {
                r0 = this;
                r0.followRedirects = r1
                return
        }

        public final void setIncludeDefaultCookies(boolean r1) {
                r0 = this;
                r0.includeDefaultCookies = r1
                return
        }

        public final com.apple.android.music.storeapi.modelprivate.Request.Builder setMethod(com.apple.android.music.storeapi.modelprivate.Request.Method r2) {
                r1 = this;
                java.lang.String r0 = "method"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.method = r2
                return r1
        }

        public final com.apple.android.music.storeapi.modelprivate.Request.Builder setParam(java.lang.String r2, java.lang.String r3) {
                r1 = this;
                java.lang.String r0 = "paramName"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "paramValue"
                kotlin.jvm.internal.l.g(r3, r0)
                java.util.Map<java.lang.String, java.lang.String> r0 = r1.params
                r0.put(r2, r3)
                return r1
        }

        public final com.apple.android.music.storeapi.modelprivate.Request.Builder setPerRequestCookie(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "cookie"
                kotlin.jvm.internal.l.g(r2, r0)
                java.util.List<java.lang.String> r0 = r1.extraCookies
                r0.add(r2)
                return r1
        }

        public final com.apple.android.music.storeapi.modelprivate.Request.Builder setReadTimeout(int r1) {
                r0 = this;
                r0.readTimeout = r1
                return r0
        }

        /* JADX INFO: renamed from: setReadTimeout, reason: collision with other method in class */
        public final void m165setReadTimeout(int r1) {
                r0 = this;
                r0.readTimeout = r1
                return
        }

        public final void setShouldCache(boolean r1) {
                r0 = this;
                r0.shouldCache = r1
                return
        }

        public final void setStreamMode(boolean r1) {
                r0 = this;
                r0.streamMode = r1
                return
        }

        public final void setTagger(java.util.Map<java.lang.String, java.lang.Object> r2) {
                r1 = this;
                java.lang.String r0 = "<set-?>"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.tagger = r2
                return
        }

        public final com.apple.android.music.storeapi.modelprivate.Request.Builder setUri(android.net.Uri r9) {
                r8 = this;
                java.lang.String r0 = "uri"
                kotlin.jvm.internal.l.g(r9, r0)
                java.util.Map<java.lang.String, java.lang.String> r0 = r8.params
                java.lang.String r1 = r9.getEncodedQuery()
                if (r1 == 0) goto L6f
                java.lang.String r2 = "&"
                java.lang.String[] r2 = new java.lang.String[]{r2}
                r3 = 6
                java.util.List r1 = Gj.A.a0(r1, r2, r3)
                java.lang.Iterable r1 = (java.lang.Iterable) r1
                r2 = 10
                int r2 = p042bi.p.A(r1, r2)
                int r2 = p042bi.G.n(r2)
                r4 = 16
                if (r2 >= r4) goto L29
                r2 = r4
            L29:
                java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
                r4.<init>(r2)
                java.util.Iterator r1 = r1.iterator()
            L32:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L71
                java.lang.Object r2 = r1.next()
                java.lang.String r2 = (java.lang.String) r2
                java.lang.String r5 = "="
                java.lang.String[] r5 = new java.lang.String[]{r5}
                java.util.List r2 = Gj.A.a0(r2, r5, r3)
                java.lang.Object r5 = p042bi.v.b0(r2)
                java.lang.String r5 = (java.lang.String) r5
                int r6 = r2.size()
                r7 = 1
                if (r6 <= r7) goto L5c
                java.lang.Object r2 = r2.get(r7)
                java.lang.String r2 = (java.lang.String) r2
                goto L5e
            L5c:
                java.lang.String r2 = ""
            L5e:
                kotlin.Pair r6 = new kotlin.Pair
                r6.<init>(r5, r2)
                java.lang.Object r2 = r6.getFirst()
                java.lang.Object r5 = r6.getSecond()
                r4.put(r2, r5)
                goto L32
            L6f:
                bi.y r4 = p042bi.y.f36259a
            L71:
                r0.putAll(r4)
                android.net.Uri$Builder r9 = r9.buildUpon()
                android.net.Uri$Builder r9 = r9.clearQuery()
                android.net.Uri r9 = r9.build()
                r8.uri = r9
                return r8
        }

        public final com.apple.android.music.storeapi.modelprivate.Request.Builder setWriteTimeout(int r1) {
                r0 = this;
                r0.writeTimeout = r1
                return r0
        }

        /* JADX INFO: renamed from: setWriteTimeout, reason: collision with other method in class */
        public final void m166setWriteTimeout(int r1) {
                r0 = this;
                r0.writeTimeout = r1
                return
        }

        public final com.apple.android.music.storeapi.modelprivate.Request.Builder streamMode() {
                r1 = this;
                r0 = 1
                r1.streamMode = r0
                return r1
        }

        public final com.apple.android.music.storeapi.modelprivate.Request.Builder tagger(java.lang.String r2, java.lang.Object r3) {
                r1 = this;
                java.lang.String r0 = "key"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r3, r0)
                java.util.Map<java.lang.String, java.lang.Object> r0 = r1.tagger
                r0.put(r2, r3)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/apple/android/music/storeapi/modelprivate/Request$Method;", "", "<init>", "(Ljava/lang/String;I)V", "GET", "POST", "Connect", "Delete", "Head", "Options", "Patch", "Put", "Trace", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum Method extends java.lang.Enum<com.apple.android.music.storeapi.modelprivate.Request.Method> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.storeapi.modelprivate.Request.Method[] $VALUES = null;
        public static final com.apple.android.music.storeapi.modelprivate.Request.Method Connect = null;
        public static final com.apple.android.music.storeapi.modelprivate.Request.Method Delete = null;
        public static final com.apple.android.music.storeapi.modelprivate.Request.Method GET = null;
        public static final com.apple.android.music.storeapi.modelprivate.Request.Method Head = null;
        public static final com.apple.android.music.storeapi.modelprivate.Request.Method Options = null;
        public static final com.apple.android.music.storeapi.modelprivate.Request.Method POST = null;
        public static final com.apple.android.music.storeapi.modelprivate.Request.Method Patch = null;
        public static final com.apple.android.music.storeapi.modelprivate.Request.Method Put = null;
        public static final com.apple.android.music.storeapi.modelprivate.Request.Method Trace = null;

        private static final /* synthetic */ com.apple.android.music.storeapi.modelprivate.Request.Method[] $values() {
                com.apple.android.music.storeapi.modelprivate.Request$Method r0 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
                com.apple.android.music.storeapi.modelprivate.Request$Method r1 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
                com.apple.android.music.storeapi.modelprivate.Request$Method r2 = com.apple.android.music.storeapi.modelprivate.Request.Method.Connect
                com.apple.android.music.storeapi.modelprivate.Request$Method r3 = com.apple.android.music.storeapi.modelprivate.Request.Method.Delete
                com.apple.android.music.storeapi.modelprivate.Request$Method r4 = com.apple.android.music.storeapi.modelprivate.Request.Method.Head
                com.apple.android.music.storeapi.modelprivate.Request$Method r5 = com.apple.android.music.storeapi.modelprivate.Request.Method.Options
                com.apple.android.music.storeapi.modelprivate.Request$Method r6 = com.apple.android.music.storeapi.modelprivate.Request.Method.Patch
                com.apple.android.music.storeapi.modelprivate.Request$Method r7 = com.apple.android.music.storeapi.modelprivate.Request.Method.Put
                com.apple.android.music.storeapi.modelprivate.Request$Method r8 = com.apple.android.music.storeapi.modelprivate.Request.Method.Trace
                com.apple.android.music.storeapi.modelprivate.Request$Method[] r0 = new com.apple.android.music.storeapi.modelprivate.Request.Method[]{r0, r1, r2, r3, r4, r5, r6, r7, r8}
                return r0
        }

        static {
                com.apple.android.music.storeapi.modelprivate.Request$Method r0 = new com.apple.android.music.storeapi.modelprivate.Request$Method
                java.lang.String r1 = "GET"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.storeapi.modelprivate.Request.Method.GET = r0
                com.apple.android.music.storeapi.modelprivate.Request$Method r0 = new com.apple.android.music.storeapi.modelprivate.Request$Method
                java.lang.String r1 = "POST"
                r2 = 1
                r0.<init>(r1, r2)
                com.apple.android.music.storeapi.modelprivate.Request.Method.POST = r0
                com.apple.android.music.storeapi.modelprivate.Request$Method r0 = new com.apple.android.music.storeapi.modelprivate.Request$Method
                java.lang.String r1 = "Connect"
                r2 = 2
                r0.<init>(r1, r2)
                com.apple.android.music.storeapi.modelprivate.Request.Method.Connect = r0
                com.apple.android.music.storeapi.modelprivate.Request$Method r0 = new com.apple.android.music.storeapi.modelprivate.Request$Method
                java.lang.String r1 = "Delete"
                r2 = 3
                r0.<init>(r1, r2)
                com.apple.android.music.storeapi.modelprivate.Request.Method.Delete = r0
                com.apple.android.music.storeapi.modelprivate.Request$Method r0 = new com.apple.android.music.storeapi.modelprivate.Request$Method
                java.lang.String r1 = "Head"
                r2 = 4
                r0.<init>(r1, r2)
                com.apple.android.music.storeapi.modelprivate.Request.Method.Head = r0
                com.apple.android.music.storeapi.modelprivate.Request$Method r0 = new com.apple.android.music.storeapi.modelprivate.Request$Method
                java.lang.String r1 = "Options"
                r2 = 5
                r0.<init>(r1, r2)
                com.apple.android.music.storeapi.modelprivate.Request.Method.Options = r0
                com.apple.android.music.storeapi.modelprivate.Request$Method r0 = new com.apple.android.music.storeapi.modelprivate.Request$Method
                java.lang.String r1 = "Patch"
                r2 = 6
                r0.<init>(r1, r2)
                com.apple.android.music.storeapi.modelprivate.Request.Method.Patch = r0
                com.apple.android.music.storeapi.modelprivate.Request$Method r0 = new com.apple.android.music.storeapi.modelprivate.Request$Method
                java.lang.String r1 = "Put"
                r2 = 7
                r0.<init>(r1, r2)
                com.apple.android.music.storeapi.modelprivate.Request.Method.Put = r0
                com.apple.android.music.storeapi.modelprivate.Request$Method r0 = new com.apple.android.music.storeapi.modelprivate.Request$Method
                java.lang.String r1 = "Trace"
                r2 = 8
                r0.<init>(r1, r2)
                com.apple.android.music.storeapi.modelprivate.Request.Method.Trace = r0
                com.apple.android.music.storeapi.modelprivate.Request$Method[] r0 = $values()
                com.apple.android.music.storeapi.modelprivate.Request.Method.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.storeapi.modelprivate.Request.Method.$ENTRIES = r0
                return
        }

        private Method(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static p169hi.a<com.apple.android.music.storeapi.modelprivate.Request.Method> getEntries() {
                hi.a r0 = com.apple.android.music.storeapi.modelprivate.Request.Method.$ENTRIES
                return r0
        }

        public static com.apple.android.music.storeapi.modelprivate.Request.Method valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.storeapi.modelprivate.Request$Method> r0 = com.apple.android.music.storeapi.modelprivate.Request.Method.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.storeapi.modelprivate.Request$Method r1 = (com.apple.android.music.storeapi.modelprivate.Request.Method) r1
                return r1
        }

        public static com.apple.android.music.storeapi.modelprivate.Request.Method[] values() {
                com.apple.android.music.storeapi.modelprivate.Request$Method[] r0 = com.apple.android.music.storeapi.modelprivate.Request.Method.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.storeapi.modelprivate.Request$Method[] r0 = (com.apple.android.music.storeapi.modelprivate.Request.Method[]) r0
                return r0
        }
    }

    public Request(com.apple.android.music.storeapi.modelprivate.Request.Builder r3) {
            r2 = this;
            java.lang.String r0 = "builder"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>()
            com.apple.android.music.storeapi.modelprivate.Headers r0 = new com.apple.android.music.storeapi.modelprivate.Headers
            r0.<init>()
            r2.headers = r0
            r0 = 0
            byte[] r0 = new byte[r0]
            r2.body = r0
            com.apple.android.music.storeapi.modelprivate.Request$Method r0 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            r2.method = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r2.params = r0
            r0 = 1
            r2.followRedirects = r0
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            r2.tagger = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2.extraCookies = r1
            r2.includeDefaultCookies = r0
            android.net.Uri r0 = r3.getUri()
            r2.uri = r0
            com.apple.android.music.storeapi.modelprivate.Headers r0 = r2.headers
            java.util.Map r1 = r3.getHeaders()
            r0.putAllSingle(r1)
            com.apple.android.music.storeapi.modelprivate.Request$Method r0 = r3.method()
            r2.method = r0
            java.util.Map<java.lang.String, java.lang.String> r0 = r2.params
            java.util.Map r1 = r3.params()
            r0.putAll(r1)
            byte[] r0 = r3.body()
            r2.body = r0
            boolean r0 = r3.getStreamMode()
            r2.streamMode = r0
            boolean r0 = r3.getShouldCache()
            r2.shouldCache = r0
            boolean r0 = r3.getEnforceIdmsOidPinning()
            r2.enforceIdmsOidPinning = r0
            int r0 = r3.getReadTimeout()
            r2.readTimeout = r0
            int r0 = r3.getWriteTimeout()
            r2.writeTimeout = r0
            int r0 = r3.getConnectTimeout()
            r2.connectTimeout = r0
            boolean r0 = r3.getFollowRedirects()
            r2.followRedirects = r0
            java.util.Map r0 = r3.getTagger()
            r2.tagger = r0
            java.util.List r0 = r3.getExtraCookies()
            r2.extraCookies = r0
            boolean r3 = r3.getIncludeDefaultCookies()
            r2.includeDefaultCookies = r3
            return
    }

    public final byte[] getBody() {
            r0 = this;
            byte[] r0 = r0.body
            return r0
    }

    public final int getConnectTimeout() {
            r0 = this;
            int r0 = r0.connectTimeout
            return r0
    }

    public final boolean getEnforceIdmsOidPinning() {
            r0 = this;
            boolean r0 = r0.enforceIdmsOidPinning
            return r0
    }

    public final java.util.List<java.lang.String> getExtraCookies() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.extraCookies
            return r0
    }

    public final boolean getFollowRedirects() {
            r0 = this;
            boolean r0 = r0.followRedirects
            return r0
    }

    public final com.apple.android.music.storeapi.modelprivate.Headers getHeaders() {
            r0 = this;
            com.apple.android.music.storeapi.modelprivate.Headers r0 = r0.headers
            return r0
    }

    public final boolean getIncludeDefaultCookies() {
            r0 = this;
            boolean r0 = r0.includeDefaultCookies
            return r0
    }

    public final com.apple.android.music.storeapi.modelprivate.Request.Method getMethod() {
            r0 = this;
            com.apple.android.music.storeapi.modelprivate.Request$Method r0 = r0.method
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.String> getParams() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.String> r0 = r0.params
            return r0
    }

    public final int getReadTimeout() {
            r0 = this;
            int r0 = r0.readTimeout
            return r0
    }

    public final boolean getShouldCache() {
            r0 = this;
            boolean r0 = r0.shouldCache
            return r0
    }

    public final boolean getStreamMode() {
            r0 = this;
            boolean r0 = r0.streamMode
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.Object> getTagger() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.tagger
            return r0
    }

    public final android.net.Uri getUri() {
            r0 = this;
            android.net.Uri r0 = r0.uri
            return r0
    }

    public final int getWriteTimeout() {
            r0 = this;
            int r0 = r0.writeTimeout
            return r0
    }

    public final void setBody(byte[] r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.body = r2
            return
    }

    public final void setConnectTimeout(int r1) {
            r0 = this;
            r0.connectTimeout = r1
            return
    }

    public final void setEnforceIdmsOidPinning(boolean r1) {
            r0 = this;
            r0.enforceIdmsOidPinning = r1
            return
    }

    public final void setExtraCookies(java.util.List<java.lang.String> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.extraCookies = r2
            return
    }

    public final void setFollowRedirects(boolean r1) {
            r0 = this;
            r0.followRedirects = r1
            return
    }

    public final void setHeaders(com.apple.android.music.storeapi.modelprivate.Headers r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.headers = r2
            return
    }

    public final void setIncludeDefaultCookies(boolean r1) {
            r0 = this;
            r0.includeDefaultCookies = r1
            return
    }

    public final void setMethod(com.apple.android.music.storeapi.modelprivate.Request.Method r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.method = r2
            return
    }

    public final void setParams(java.util.Map<java.lang.String, java.lang.String> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.params = r2
            return
    }

    public final void setReadTimeout(int r1) {
            r0 = this;
            r0.readTimeout = r1
            return
    }

    public final void setShouldCache(boolean r1) {
            r0 = this;
            r0.shouldCache = r1
            return
    }

    public final void setStreamMode(boolean r1) {
            r0 = this;
            r0.streamMode = r1
            return
    }

    public final void setTagger(java.util.Map<java.lang.String, java.lang.Object> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.tagger = r2
            return
    }

    public final void setUri(android.net.Uri r1) {
            r0 = this;
            r0.uri = r1
            return
    }

    public final void setWriteTimeout(int r1) {
            r0 = this;
            r0.writeTimeout = r1
            return
    }

    public final java.lang.String urlWithParams() {
            r7 = this;
            java.util.Map<java.lang.String, java.lang.String> r0 = r7.params
            java.util.Set r0 = r0.entrySet()
            r1 = r0
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            r4 = 0
            r5 = 0
            java.lang.String r2 = "&"
            r3 = 0
            r6 = 62
            java.lang.String r0 = p042bi.v.j0(r1, r2, r3, r4, r5, r6)
            android.net.Uri r7 = r7.uri
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r7)
            java.lang.String r7 = "?"
            r1.append(r7)
            r1.append(r0)
            java.lang.String r7 = r1.toString()
            return r7
    }
}
