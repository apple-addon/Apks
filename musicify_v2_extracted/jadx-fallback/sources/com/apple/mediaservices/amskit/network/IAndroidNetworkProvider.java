package com.apple.mediaservices.amskit.network;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0003\u0012\u0013\u0014J\b\u0010\u0002\u001a\u00020\u0003H&JJ\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0018\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\f0\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H¦@¢\u0006\u0002\u0010\u0011ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0015À\u0006\u0001"}, d2 = {"Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;", "", "shutdown", "", "submitRequest", "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$Response;", "urlString", "", "method", "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$HTTPMethod;", "headers", "", "Lkotlin/Pair;", "body", "", "msTimeout", "", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$HTTPMethod;Ljava/lang/Iterable;[BILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Response", "HTTPMethod", "AndroidNetworkProviderException", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface IAndroidNetworkProvider {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$AndroidNetworkProviderException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "cause", "", "metrics", "Lcom/apple/mediaservices/amskit/network/HTTPMetrics;", "<init>", "(Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/network/HTTPMetrics;)V", "getMetrics", "()Lcom/apple/mediaservices/amskit/network/HTTPMetrics;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AndroidNetworkProviderException extends java.lang.Exception {
        private final com.apple.mediaservices.amskit.network.HTTPMetrics metrics;

        public AndroidNetworkProviderException(java.lang.Throwable r2, com.apple.mediaservices.amskit.network.HTTPMetrics r3) {
                r1 = this;
                java.lang.String r0 = "cause"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "metrics"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.<init>(r2)
                r1.metrics = r3
                return
        }

        public final com.apple.mediaservices.amskit.network.HTTPMetrics getMetrics() {
                r0 = this;
                com.apple.mediaservices.amskit.network.HTTPMetrics r0 = r0.metrics
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$HTTPMethod;", "", "<init>", "(Ljava/lang/String;I)V", "Connect", "Delete", "Get", "Head", "Options", "Patch", "Post", "Put", "Trace", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum HTTPMethod extends java.lang.Enum<com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod Connect = null;
        public static final com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod Delete = null;
        public static final com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod Get = null;
        public static final com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod Head = null;
        public static final com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod Options = null;
        public static final com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod Patch = null;
        public static final com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod Post = null;
        public static final com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod Put = null;
        public static final com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod Trace = null;

        private static final /* synthetic */ com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod[] $values() {
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r0 = com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Connect
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r1 = com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Delete
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r2 = com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Get
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r3 = com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Head
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r4 = com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Options
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r5 = com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Patch
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r6 = com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Post
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r7 = com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Put
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r8 = com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Trace
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod[] r0 = new com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod[]{r0, r1, r2, r3, r4, r5, r6, r7, r8}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r0 = new com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod
                java.lang.String r1 = "Connect"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Connect = r0
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r0 = new com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod
                java.lang.String r1 = "Delete"
                r2 = 1
                r0.<init>(r1, r2)
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Delete = r0
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r0 = new com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod
                java.lang.String r1 = "Get"
                r2 = 2
                r0.<init>(r1, r2)
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Get = r0
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r0 = new com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod
                java.lang.String r1 = "Head"
                r2 = 3
                r0.<init>(r1, r2)
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Head = r0
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r0 = new com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod
                java.lang.String r1 = "Options"
                r2 = 4
                r0.<init>(r1, r2)
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Options = r0
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r0 = new com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod
                java.lang.String r1 = "Patch"
                r2 = 5
                r0.<init>(r1, r2)
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Patch = r0
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r0 = new com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod
                java.lang.String r1 = "Post"
                r2 = 6
                r0.<init>(r1, r2)
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Post = r0
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r0 = new com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod
                java.lang.String r1 = "Put"
                r2 = 7
                r0.<init>(r1, r2)
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Put = r0
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r0 = new com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod
                java.lang.String r1 = "Trace"
                r2 = 8
                r0.<init>(r1, r2)
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Trace = r0
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod[] r0 = $values()
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.$ENTRIES = r0
                return
        }

        private HTTPMethod(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod> r0 = com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r1 = (com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod[] values() {
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod[] r0 = com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod[] r0 = (com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00060\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u0012\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R$\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00060\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$Response;", "", "status", "", "headers", "", "Lkotlin/Pair;", "", "body", "", "metrics", "Lcom/apple/mediaservices/amskit/network/HTTPMetrics;", "<init>", "(ILjava/lang/Iterable;[BLcom/apple/mediaservices/amskit/network/HTTPMetrics;)V", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Response {
        public byte[] body;
        public java.lang.Iterable<kotlin.Pair<java.lang.String, java.lang.String>> headers;
        public final com.apple.mediaservices.amskit.network.HTTPMetrics metrics;
        public int status;

        public Response(int r2, java.lang.Iterable<kotlin.Pair<java.lang.String, java.lang.String>> r3, byte[] r4, com.apple.mediaservices.amskit.network.HTTPMetrics r5) {
                r1 = this;
                java.lang.String r0 = "headers"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "body"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.String r0 = "metrics"
                kotlin.jvm.internal.l.g(r5, r0)
                r1.<init>()
                r1.status = r2
                r1.headers = r3
                r1.body = r4
                r1.metrics = r5
                return
        }
    }

    void shutdown();

    java.lang.Object submitRequest(java.lang.String r1, com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod r2, java.lang.Iterable<kotlin.Pair<java.lang.String, java.lang.String>> r3, byte[] r4, int r5, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.Response> r6) throws java.lang.Exception;
}
