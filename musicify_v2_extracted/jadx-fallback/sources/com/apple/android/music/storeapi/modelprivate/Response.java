package com.apple.android.music.storeapi.modelprivate;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0004\b\u0016\u0018\u0000 12\u00020\u0001:\u00011B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0005J\b\u0010*\u001a\u0004\u0018\u00010\u0007J\u0006\u0010+\u001a\u00020\u0007J\u0006\u0010,\u001a\u00020\u0013J\u0014\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0001\u0018\u00010.J\u0006\u0010/\u001a\u00020\u001fJ\b\u00100\u001a\u00020\u0007H\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010$\u001a\u0004\u0018\u00010%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u00062"}, d2 = {"Lcom/apple/android/music/storeapi/modelprivate/Response;", "", "<init>", "()V", "response", "(Lcom/apple/android/music/storeapi/modelprivate/Response;)V", "requestUrl", "", "getRequestUrl", "()Ljava/lang/String;", "setRequestUrl", "(Ljava/lang/String;)V", "body", "", "getBody", "()[B", "setBody", "([B)V", "bodyStream", "Ljava/io/InputStream;", "getBodyStream", "()Ljava/io/InputStream;", "setBodyStream", "(Ljava/io/InputStream;)V", "statusCode", "", "getStatusCode", "()I", "setStatusCode", "(I)V", "headers", "Lcom/apple/android/music/storeapi/modelprivate/Headers;", "getHeaders", "()Lcom/apple/android/music/storeapi/modelprivate/Headers;", "setHeaders", "(Lcom/apple/android/music/storeapi/modelprivate/Headers;)V", "error", "Lcom/apple/android/music/storeapi/modelprivate/Error;", "getError", "()Lcom/apple/android/music/storeapi/modelprivate/Error;", "setError", "(Lcom/apple/android/music/storeapi/modelprivate/Error;)V", "contentType", "bodyAsString", "bodyAsInputStream", "bodyAsMap", "", "headersIncludingBodyEmbedded", "toString", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class Response {
    public static final com.apple.android.music.storeapi.modelprivate.Response.Companion Companion = null;
    private static final java.io.ByteArrayInputStream EmptyStream = null;
    private static final java.lang.String FAILURE_TYPE = "failureType";
    private static final java.lang.String TAG = null;
    private byte[] body;
    private java.io.InputStream bodyStream;
    private com.apple.android.music.storeapi.modelprivate.Error error;
    private com.apple.android.music.storeapi.modelprivate.Headers headers;
    private java.lang.String requestUrl;
    private int statusCode;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u0002R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/apple/android/music/storeapi/modelprivate/Response$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "FAILURE_TYPE", "EmptyStream", "Ljava/io/ByteArrayInputStream;", "getEmptyStream", "()Ljava/io/ByteArrayInputStream;", "isParseable", "", "contentType", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public static final /* synthetic */ boolean access$isParseable(com.apple.android.music.storeapi.modelprivate.Response.Companion r0, java.lang.String r1) {
                boolean r0 = r0.isParseable(r1)
                return r0
        }

        private final boolean isParseable(java.lang.String r6) {
                r5 = this;
                r5 = 0
                if (r6 != 0) goto L4
                goto L56
            L4:
                r0 = 59
                java.lang.String r6 = Gj.A.h0(r6, r0)
                java.lang.CharSequence r6 = Gj.A.k0(r6)
                java.lang.String r6 = r6.toString()
                java.util.Locale r0 = java.util.Locale.ROOT
                java.lang.String r6 = r6.toLowerCase(r0)
                java.lang.String r0 = "toLowerCase(...)"
                kotlin.jvm.internal.l.f(r6, r0)
                java.lang.String r0 = "application/x-apple-plist"
                java.lang.String r1 = "text/xml"
                java.lang.String r2 = "application/json"
                java.lang.String r3 = "application/xml"
                java.lang.String r4 = "text/plain"
                java.lang.String[] r0 = new java.lang.String[]{r2, r0, r1, r3, r4}
                java.util.Set r0 = p042bi.n.q0(r0)
                java.lang.Iterable r0 = (java.lang.Iterable) r0
                boolean r1 = r0 instanceof java.util.Collection
                if (r1 == 0) goto L3f
                r1 = r0
                java.util.Collection r1 = (java.util.Collection) r1
                boolean r1 = r1.isEmpty()
                if (r1 == 0) goto L3f
                goto L56
            L3f:
                java.util.Iterator r0 = r0.iterator()
            L43:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L56
                java.lang.Object r1 = r0.next()
                java.lang.String r1 = (java.lang.String) r1
                boolean r1 = Gj.A.F(r6, r1, r5)
                if (r1 == 0) goto L43
                r5 = 1
            L56:
                return r5
        }

        public final java.io.ByteArrayInputStream getEmptyStream() {
                r0 = this;
                java.io.ByteArrayInputStream r0 = com.apple.android.music.storeapi.modelprivate.Response.access$getEmptyStream$cp()
                return r0
        }
    }

    static {
            com.apple.android.music.storeapi.modelprivate.Response$Companion r0 = new com.apple.android.music.storeapi.modelprivate.Response$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.modelprivate.Response.Companion = r0
            java.lang.String r0 = "Response"
            com.apple.android.music.storeapi.modelprivate.Response.TAG = r0
            java.io.ByteArrayInputStream r0 = new java.io.ByteArrayInputStream
            r1 = 0
            byte[] r1 = new byte[r1]
            r0.<init>(r1)
            com.apple.android.music.storeapi.modelprivate.Response.EmptyStream = r0
            return
    }

    public Response() {
            r1 = this;
            r1.<init>()
            r0 = 0
            byte[] r0 = new byte[r0]
            r1.body = r0
            java.io.ByteArrayInputStream r0 = com.apple.android.music.storeapi.modelprivate.Response.EmptyStream
            r1.bodyStream = r0
            com.apple.android.music.storeapi.modelprivate.Headers r0 = new com.apple.android.music.storeapi.modelprivate.Headers
            r0.<init>()
            r1.headers = r0
            return
    }

    public Response(com.apple.android.music.storeapi.modelprivate.Response r4) {
            r3 = this;
            java.lang.String r0 = "response"
            kotlin.jvm.internal.l.g(r4, r0)
            r3.<init>()
            r0 = 0
            byte[] r0 = new byte[r0]
            r3.body = r0
            java.io.ByteArrayInputStream r0 = com.apple.android.music.storeapi.modelprivate.Response.EmptyStream
            r3.bodyStream = r0
            com.apple.android.music.storeapi.modelprivate.Headers r0 = new com.apple.android.music.storeapi.modelprivate.Headers
            r0.<init>()
            r3.headers = r0
            byte[] r0 = r4.body
            r3.body = r0
            int r0 = r4.statusCode
            r3.statusCode = r0
            com.apple.android.music.storeapi.modelprivate.Headers r0 = r4.headers
            r3.headers = r0
            java.lang.String r0 = r3.contentType()
            if (r0 == 0) goto L5d
            java.lang.String r1 = "text/xml"
            boolean r0 = r0.equals(r1)
            r1 = 1
            if (r0 != r1) goto L5d
            java.io.ByteArrayInputStream r0 = new java.io.ByteArrayInputStream
            byte[] r4 = r4.body
            r0.<init>(r4)
            java.util.Map r4 = Pb.e.e(r0)
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L5d
            java.lang.String r0 = "failureType"
            java.lang.Object r4 = r4.get(r0)
            boolean r0 = r4 instanceof java.lang.String
            r1 = 0
            if (r0 == 0) goto L52
            java.lang.String r4 = (java.lang.String) r4
            goto L53
        L52:
            r4 = r1
        L53:
            if (r4 == 0) goto L5d
            com.apple.android.music.storeapi.modelprivate.Error r0 = new com.apple.android.music.storeapi.modelprivate.Error
            r2 = 2
            r0.<init>(r4, r1, r2, r1)
            r3.error = r0
        L5d:
            return
    }

    public static final /* synthetic */ java.io.ByteArrayInputStream access$getEmptyStream$cp() {
            java.io.ByteArrayInputStream r0 = com.apple.android.music.storeapi.modelprivate.Response.EmptyStream
            return r0
    }

    public final java.io.InputStream bodyAsInputStream() {
            r2 = this;
            java.io.InputStream r0 = r2.bodyStream
            java.io.ByteArrayInputStream r1 = com.apple.android.music.storeapi.modelprivate.Response.EmptyStream
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L12
            java.io.ByteArrayInputStream r0 = new java.io.ByteArrayInputStream
            byte[] r2 = r2.body
            r0.<init>(r2)
            return r0
        L12:
            java.io.InputStream r2 = r2.bodyStream
            return r2
    }

    public final java.util.Map<java.lang.String, java.lang.Object> bodyAsMap() {
            r5 = this;
            java.lang.String r0 = r5.contentType()
            java.lang.String r1 = "text/xml"
            boolean r1 = kotlin.jvm.internal.l.c(r0, r1)
            if (r1 == 0) goto L15
            java.io.InputStream r5 = r5.bodyAsInputStream()
            java.util.Map r5 = Pb.e.e(r5)
            return r5
        L15:
            java.lang.String r1 = "application/json"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto La7
            java.io.InputStream r5 = r5.bodyAsInputStream()
            bi.y r0 = p042bi.y.f36259a
            java.lang.String r1 = "responseBody"
            kotlin.jvm.internal.l.g(r5, r1)
            com.google.gson.Gson r1 = new com.google.gson.Gson     // Catch: java.lang.Exception -> La6
            r1.<init>()     // Catch: java.lang.Exception -> La6
            com.apple.android.music.storeapi.utils.ExtensionsKt$jsonMapFromResponse$type$1 r2 = new com.apple.android.music.storeapi.utils.ExtensionsKt$jsonMapFromResponse$type$1     // Catch: java.lang.Exception -> La6
            r2.<init>()     // Catch: java.lang.Exception -> La6
            java.lang.reflect.Type r2 = r2.getType()     // Catch: java.lang.Exception -> La6
            java.nio.charset.Charset r3 = Gj.C1150b.f5517b     // Catch: java.lang.Exception -> La6
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch: java.lang.Exception -> La6
            r4.<init>(r5, r3)     // Catch: java.lang.Exception -> La6
            java.lang.Object r5 = r1.fromJson(r4, r2)     // Catch: java.lang.Exception -> La6
            java.util.Map r5 = (java.util.Map) r5     // Catch: java.lang.Exception -> La6
            if (r5 == 0) goto La6
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap     // Catch: java.lang.Exception -> La6
            r1.<init>()     // Catch: java.lang.Exception -> La6
            java.util.Set r5 = r5.entrySet()     // Catch: java.lang.Exception -> La6
            java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Exception -> La6
        L52:
            boolean r2 = r5.hasNext()     // Catch: java.lang.Exception -> La6
            if (r2 == 0) goto L70
            java.lang.Object r2 = r5.next()     // Catch: java.lang.Exception -> La6
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch: java.lang.Exception -> La6
            java.lang.Object r3 = r2.getValue()     // Catch: java.lang.Exception -> La6
            if (r3 == 0) goto L52
            java.lang.Object r3 = r2.getKey()     // Catch: java.lang.Exception -> La6
            java.lang.Object r2 = r2.getValue()     // Catch: java.lang.Exception -> La6
            r1.put(r3, r2)     // Catch: java.lang.Exception -> La6
            goto L52
        L70:
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap     // Catch: java.lang.Exception -> La6
            int r2 = r1.size()     // Catch: java.lang.Exception -> La6
            int r2 = p042bi.G.n(r2)     // Catch: java.lang.Exception -> La6
            r5.<init>(r2)     // Catch: java.lang.Exception -> La6
            java.util.Set r1 = r1.entrySet()     // Catch: java.lang.Exception -> La6
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Exception -> La6
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Exception -> La6
        L87:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Exception -> La6
            if (r2 == 0) goto La5
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Exception -> La6
            r3 = r2
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3     // Catch: java.lang.Exception -> La6
            java.lang.Object r3 = r3.getKey()     // Catch: java.lang.Exception -> La6
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch: java.lang.Exception -> La6
            java.lang.Object r2 = r2.getValue()     // Catch: java.lang.Exception -> La6
            kotlin.jvm.internal.l.d(r2)     // Catch: java.lang.Exception -> La6
            r5.put(r3, r2)     // Catch: java.lang.Exception -> La6
            goto L87
        La5:
            r0 = r5
        La6:
            return r0
        La7:
            r5 = 0
            return r5
    }

    public final java.lang.String bodyAsString() {
            r2 = this;
            java.lang.String r0 = new java.lang.String
            byte[] r2 = r2.body
            java.nio.charset.Charset r1 = Gj.C1150b.f5517b
            r0.<init>(r2, r1)
            return r0
    }

    public final java.lang.String contentType() {
            r1 = this;
            com.apple.android.music.storeapi.modelprivate.Headers r1 = r1.headers
            java.lang.String r0 = "content-type"
            java.lang.String r1 = r1.get(r0)
            return r1
    }

    public final byte[] getBody() {
            r0 = this;
            byte[] r0 = r0.body
            return r0
    }

    public final java.io.InputStream getBodyStream() {
            r0 = this;
            java.io.InputStream r0 = r0.bodyStream
            return r0
    }

    public final com.apple.android.music.storeapi.modelprivate.Error getError() {
            r0 = this;
            com.apple.android.music.storeapi.modelprivate.Error r0 = r0.error
            return r0
    }

    public final com.apple.android.music.storeapi.modelprivate.Headers getHeaders() {
            r0 = this;
            com.apple.android.music.storeapi.modelprivate.Headers r0 = r0.headers
            return r0
    }

    public final java.lang.String getRequestUrl() {
            r0 = this;
            java.lang.String r0 = r0.requestUrl
            return r0
    }

    public final int getStatusCode() {
            r0 = this;
            int r0 = r0.statusCode
            return r0
    }

    public final com.apple.android.music.storeapi.modelprivate.Headers headersIncludingBodyEmbedded() {
            r4 = this;
            com.apple.android.music.storeapi.modelprivate.Headers r0 = new com.apple.android.music.storeapi.modelprivate.Headers
            r0.<init>()
            com.apple.android.music.storeapi.modelprivate.Headers r1 = r4.headers
            java.lang.String r2 = "content-type"
            java.lang.String r1 = r1.get(r2)
            com.apple.android.music.storeapi.modelprivate.Response$Companion r2 = com.apple.android.music.storeapi.modelprivate.Response.Companion
            boolean r1 = com.apple.android.music.storeapi.modelprivate.Response.Companion.access$isParseable(r2, r1)
            if (r1 == 0) goto L36
            java.util.Map r1 = r4.bodyAsMap()     // Catch: java.lang.Exception -> L23
            r2 = 0
            if (r1 == 0) goto L25
            java.lang.String r3 = "headers"
            java.lang.Object r1 = r1.get(r3)     // Catch: java.lang.Exception -> L23
            goto L26
        L23:
            r1 = move-exception
            goto L33
        L25:
            r1 = r2
        L26:
            boolean r3 = r1 instanceof java.util.Map     // Catch: java.lang.Exception -> L23
            if (r3 == 0) goto L2d
            r2 = r1
            java.util.Map r2 = (java.util.Map) r2     // Catch: java.lang.Exception -> L23
        L2d:
            if (r2 == 0) goto L36
            r0.putAllSingle(r2)     // Catch: java.lang.Exception -> L23
            goto L36
        L33:
            r1.getMessage()
        L36:
            com.apple.android.music.storeapi.modelprivate.Headers r4 = r4.headers
            java.util.Iterator r4 = r4.iterator()
        L3c:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L5a
            java.lang.Object r1 = r4.next()
            kotlin.Pair r1 = (kotlin.Pair) r1
            java.lang.Object r2 = r1.component1()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r1.component2()
            boolean r3 = r1 instanceof java.lang.String
            if (r3 == 0) goto L3c
            r0.set(r2, r1)
            goto L3c
        L5a:
            return r0
    }

    public final void setBody(byte[] r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.body = r2
            return
    }

    public final void setBodyStream(java.io.InputStream r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.bodyStream = r2
            return
    }

    public final void setError(com.apple.android.music.storeapi.modelprivate.Error r1) {
            r0 = this;
            r0.error = r1
            return
    }

    public final void setHeaders(com.apple.android.music.storeapi.modelprivate.Headers r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.headers = r2
            return
    }

    public final void setRequestUrl(java.lang.String r1) {
            r0 = this;
            r0.requestUrl = r1
            return
    }

    public final void setStatusCode(int r1) {
            r0 = this;
            r0.statusCode = r1
            return
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.String r0 = super.toString()
            int r1 = r3.statusCode
            java.lang.String r3 = r3.bodyAsString()
            r2 = 100
            java.lang.String r3 = Gj.B.q0(r2, r3)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r0)
            java.lang.String r0 = " StatusCode = "
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = " body = \""
            r2.append(r0)
            r2.append(r3)
            java.lang.String r3 = "\""
            r2.append(r3)
            java.lang.String r3 = r2.toString()
            return r3
    }
}
