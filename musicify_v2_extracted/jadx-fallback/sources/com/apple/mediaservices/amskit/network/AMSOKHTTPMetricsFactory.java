package com.apple.mediaservices.amskit.network;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 +2\u00020\u0001:\u0002,+B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0097@¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010!R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\"R\u001a\u0010$\u001a\u00020#8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006-"}, d2 = {"Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;", "", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/bag/BagService;", "bagService", "Landroid/content/Context;", "context", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "bundleInfo", "LNj/G;", "scope", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Landroid/content/Context;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;LNj/G;)V", "Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;", "listener", "LNj/r0;", "enqueueMetric", "(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;)LNj/r0;", "Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;", "loadURLMetricsEvent", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "enqueueEvent", "(Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljk/e;", "call", "Ljk/p;", "create", "(Ljk/e;)Ljk/p;", "Lcom/apple/mediaservices/amskit/AMSKit;", "Lcom/apple/mediaservices/amskit/bag/BagService;", "Landroid/content/Context;", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "LNj/G;", "Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;", "metricsProvider", "Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;", "getMetricsProvider", "()Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;", "Lcom/apple/mediaservices/amskit/network/MetricsSamplingProvider;", "metricsSamplingProvider", "Lcom/apple/mediaservices/amskit/network/MetricsSamplingProvider;", "Companion", "EventListenerAdaptor", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class AMSOKHTTPMetricsFactory {
    public static final com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory.Companion Companion = null;
    public static final java.lang.String TAG = "OKHTTPMetricsFactory";
    private final com.apple.mediaservices.amskit.AMSKit amsKit;
    private final com.apple.mediaservices.amskit.bag.BagService bagService;
    private final com.apple.mediaservices.amskit.AndroidBundleInfo bundleInfo;
    private final android.content.Context context;
    private final com.apple.mediaservices.amskit.metrics.MetricsProvider metricsProvider;
    private final com.apple.mediaservices.amskit.network.MetricsSamplingProvider metricsSamplingProvider;
    private final Nj.G scope;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$Companion;", "", "<init>", "()V", "TAG", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R$\u0010\u0017\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R$\u0010%\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u0010,\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00102\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010\u001f\u001a\u0004\b3\u0010!\"\u0004\b4\u0010#¨\u00065"}, d2 = {"Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;", "Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;", "Ljk/e;", "call", "Ljava/lang/ref/WeakReference;", "Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;", "factory", "<init>", "(Ljk/e;Ljava/lang/ref/WeakReference;)V", "", "callEnd", "(Ljk/e;)V", "Ljava/io/IOException;", "ioe", "callFailed", "(Ljk/e;Ljava/io/IOException;)V", "Ljk/D;", "response", "responseHeadersEnd", "(Ljk/e;Ljk/D;)V", "Ljava/lang/ref/WeakReference;", "getFactory", "()Ljava/lang/ref/WeakReference;", "error", "Ljava/io/IOException;", "getError", "()Ljava/io/IOException;", "setError", "(Ljava/io/IOException;)V", "", "requestURL", "Ljava/lang/String;", "getRequestURL", "()Ljava/lang/String;", "setRequestURL", "(Ljava/lang/String;)V", "", "statusCode", "Ljava/lang/Long;", "getStatusCode", "()Ljava/lang/Long;", "setStatusCode", "(Ljava/lang/Long;)V", "Ljk/t;", "headers", "Ljk/t;", "getHeaders", "()Ljk/t;", "setHeaders", "(Ljk/t;)V", "requestMethod", "getRequestMethod", "setRequestMethod", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class EventListenerAdaptor extends com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener {
        private java.io.IOException error;
        private final java.lang.ref.WeakReference<com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory> factory;
        private jk.t headers;
        private java.lang.String requestMethod;
        private java.lang.String requestURL;
        private java.lang.Long statusCode;

        public EventListenerAdaptor(jk.InterfaceC5166e r2, java.lang.ref.WeakReference<com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory> r3) {
                r1 = this;
                java.lang.String r0 = "call"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "factory"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.<init>()
                r1.factory = r3
                jk.A r2 = r2.u()
                java.lang.String r2 = r2.f61279b
                r1.requestMethod = r2
                return
        }

        @Override // jk.p
        public void callEnd(jk.InterfaceC5166e r2) {
                r1 = this;
                java.lang.String r0 = "call"
                kotlin.jvm.internal.l.g(r2, r0)
                super.callEnd(r2)
                java.lang.ref.WeakReference<com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory> r2 = r1.factory
                java.lang.Object r2 = r2.get()
                com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory r2 = (com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory) r2
                if (r2 == 0) goto L15
                com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory.access$enqueueMetric(r2, r1)
            L15:
                return
        }

        @Override // jk.p
        public void callFailed(jk.InterfaceC5166e r2, java.io.IOException r3) {
                r1 = this;
                java.lang.String r0 = "call"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "ioe"
                kotlin.jvm.internal.l.g(r3, r0)
                super.callFailed(r2, r3)
                r1.error = r3
                java.lang.ref.WeakReference<com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory> r2 = r1.factory
                java.lang.Object r2 = r2.get()
                com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory r2 = (com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory) r2
                if (r2 == 0) goto L1c
                com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory.access$enqueueMetric(r2, r1)
            L1c:
                return
        }

        public final java.io.IOException getError() {
                r0 = this;
                java.io.IOException r0 = r0.error
                return r0
        }

        public final java.lang.ref.WeakReference<com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory> getFactory() {
                r0 = this;
                java.lang.ref.WeakReference<com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory> r0 = r0.factory
                return r0
        }

        public final jk.t getHeaders() {
                r0 = this;
                jk.t r0 = r0.headers
                return r0
        }

        public final java.lang.String getRequestMethod() {
                r0 = this;
                java.lang.String r0 = r0.requestMethod
                return r0
        }

        public final java.lang.String getRequestURL() {
                r0 = this;
                java.lang.String r0 = r0.requestURL
                return r0
        }

        public final java.lang.Long getStatusCode() {
                r0 = this;
                java.lang.Long r0 = r0.statusCode
                return r0
        }

        @Override // com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener, jk.p
        public void responseHeadersEnd(jk.InterfaceC5166e r3, jk.D r4) {
                r2 = this;
                java.lang.String r0 = "call"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "response"
                kotlin.jvm.internal.l.g(r4, r0)
                super.responseHeadersEnd(r3, r4)
                jk.A r3 = r4.f61293a
                jk.u r3 = r3.f61278a
                java.lang.String r3 = r3.f61460i
                r2.requestURL = r3
                int r3 = r4.f61296d
                long r0 = (long) r3
                java.lang.Long r3 = java.lang.Long.valueOf(r0)
                r2.statusCode = r3
                jk.t r3 = r4.f61298f
                r2.headers = r3
                return
        }

        public final void setError(java.io.IOException r1) {
                r0 = this;
                r0.error = r1
                return
        }

        public final void setHeaders(jk.t r1) {
                r0 = this;
                r0.headers = r1
                return
        }

        public final void setRequestMethod(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "<set-?>"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.requestMethod = r2
                return
        }

        public final void setRequestURL(java.lang.String r1) {
                r0 = this;
                r0.requestURL = r1
                return
        }

        public final void setStatusCode(java.lang.Long r1) {
                r0 = this;
                r0.statusCode = r1
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory$enqueueMetric$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory$enqueueMetric$1", f = "AMSOKHTTPMetricsFactory.kt", l = {78, 108}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory.EventListenerAdaptor $listener;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory r1, com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory.EventListenerAdaptor r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory.AnonymousClass1> r3) {
                r0 = this;
                r0.this$0 = r1
                r0.$listener = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        public static /* synthetic */ kotlin.Unit c(com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory.EventListenerAdaptor r0, com.apple.mediaservices.amskit.metrics.LoadURLMetricsEvent r1) {
                kotlin.Unit r0 = invokeSuspend$lambda$5(r0, r1)
                return r0
        }

        public static /* synthetic */ com.apple.mediaservices.amskit.bindings.Expected i(com.apple.mediaservices.amskit.bag.Bag r0) {
                com.apple.mediaservices.amskit.bindings.Expected r0 = invokeSuspend$lambda$0(r0)
                return r0
        }

        private static final com.apple.mediaservices.amskit.bindings.Expected invokeSuspend$lambda$0(com.apple.mediaservices.amskit.bag.Bag r1) {
                com.apple.mediaservices.amskit.network.LoadURLMetricsEventConfig$Companion r0 = com.apple.mediaservices.amskit.network.LoadURLMetricsEventConfig.Companion
                com.apple.mediaservices.amskit.bindings.Expected r1 = r0.fromBag(r1)
                return r1
        }

        private static final kotlin.Unit invokeSuspend$lambda$5(com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory.EventListenerAdaptor r3, com.apple.mediaservices.amskit.metrics.LoadURLMetricsEvent r4) {
                java.lang.String r0 = r3.getRequestURL()
                r4.setRequestURL(r0)
                java.lang.Long r0 = r3.getStatusCode()
                r4.setStatusCode(r0)
                java.lang.String r0 = r3.getRequestMethod()
                r4.withRequestMethod(r0)
                jk.t r0 = r3.getHeaders()
                if (r0 == 0) goto L9d
                org.bytedeco.javacpp.BytePointer r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AppleTimingApp()
                java.lang.String r1 = r1.getString()
                java.lang.String r2 = "getString(...)"
                kotlin.jvm.internal.l.f(r1, r2)
                java.lang.String r1 = r0.d(r1)
                r4.setAppleTimingApp(r1)
                org.bytedeco.javacpp.BytePointer r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ClientCorrelationKey()
                java.lang.String r1 = r1.getString()
                kotlin.jvm.internal.l.f(r1, r2)
                java.lang.String r1 = r0.d(r1)
                r4.setCorrelationKey(r1)
                org.bytedeco.javacpp.BytePointer r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.XAppleApplicationSite()
                java.lang.String r1 = r1.getString()
                kotlin.jvm.internal.l.f(r1, r2)
                java.lang.String r1 = r0.d(r1)
                r4.setDataCenterEnvironment(r1)
                org.bytedeco.javacpp.BytePointer r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.XCache()
                java.lang.String r1 = r1.getString()
                kotlin.jvm.internal.l.f(r1, r2)
                java.lang.String r1 = r0.d(r1)
                r4.setEdgeNodeCacheStatus(r1)
                org.bytedeco.javacpp.BytePointer r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WT()
                java.lang.String r1 = r1.getString()
                kotlin.jvm.internal.l.f(r1, r2)
                java.lang.String r1 = r0.d(r1)
                r4.setWtResponseHeader(r1)
                org.bytedeco.javacpp.BytePointer r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.XXDC()
                java.lang.String r1 = r1.getString()
                kotlin.jvm.internal.l.f(r1, r2)
                java.lang.String r1 = r0.d(r1)
                r4.setXxdcResponseHeader(r1)
                org.bytedeco.javacpp.BytePointer r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.HeaderDate()
                java.lang.String r1 = r1.getString()
                kotlin.jvm.internal.l.f(r1, r2)
                java.lang.String r0 = r0.d(r1)
                if (r0 == 0) goto L9d
                r4.withResponseTimePoint(r0)
            L9d:
                java.io.IOException r3 = r3.getError()
                if (r3 == 0) goto La6
                r4.withError(r3)
            La6:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory$enqueueMetric$1 r2 = new com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory$enqueueMetric$1
                com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory r0 = r1.this$0
                com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory$EventListenerAdaptor r1 = r1.$listener
                r2.<init>(r0, r1, r3)
                return r2
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory$enqueueMetric$1 r0 = (com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory.AnonymousClass1) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r16) {
                r15 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r15.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L21
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                p020ai.r.b(r16)
                r15 = r16
                goto L8f
            L13:
                java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r15.<init>(r0)
                throw r15
            L1b:
                p020ai.r.b(r16)
                r1 = r16
                goto L39
            L21:
                p020ai.r.b(r16)
                com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory r1 = r15.this$0
                com.apple.mediaservices.amskit.bag.BagService r4 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory.access$getBagService$p(r1)
                r15.label = r3
                r6 = 0
                r7 = 0
                r5 = 0
                r9 = 7
                r10 = 0
                r8 = r15
                java.lang.Object r1 = com.apple.mediaservices.amskit.bag.BagService.createBag$default(r4, r5, r6, r7, r8, r9, r10)
                if (r1 != r0) goto L39
                goto L8e
            L39:
                com.apple.mediaservices.amskit.bindings.Expected r1 = (com.apple.mediaservices.amskit.bindings.Expected) r1
                com.apple.mediaservices.amskit.network.a r3 = new com.apple.mediaservices.amskit.network.a
                r3.<init>()
                com.apple.mediaservices.amskit.bindings.Expected r1 = com.apple.mediaservices.amskit.bindings.ExpectedKt.flatMap(r1, r3)
                boolean r3 = r1 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
                if (r3 == 0) goto L97
                com.apple.mediaservices.amskit.bindings.Expected$Success r1 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r1
                java.lang.Object r1 = r1.getValue()
                r12 = r1
                com.apple.mediaservices.amskit.network.LoadURLMetricsEventConfig r12 = (com.apple.mediaservices.amskit.network.LoadURLMetricsEventConfig) r12
                com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory r1 = r15.this$0
                com.apple.mediaservices.amskit.network.MetricsSamplingProvider r1 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory.access$getMetricsSamplingProvider$p(r1)
                boolean r1 = r1.shouldSendMetrics(r12)
                if (r1 != 0) goto L60
                kotlin.Unit r15 = kotlin.Unit.f62964a
                return r15
            L60:
                com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory$EventListenerAdaptor r1 = r15.$listener
                com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory r3 = r15.this$0
                android.content.Context r3 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory.access$getContext$p(r3)
                com.apple.mediaservices.amskit.network.HTTPMetrics r13 = r1.getMetrics(r3)
                com.apple.mediaservices.amskit.metrics.LoadURLMetricsEvent r9 = new com.apple.mediaservices.amskit.metrics.LoadURLMetricsEvent
                com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory r1 = r15.this$0
                com.apple.mediaservices.amskit.AMSKit r10 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory.access$getAmsKit$p(r1)
                com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory r1 = r15.this$0
                com.apple.mediaservices.amskit.AndroidBundleInfo r11 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory.access$getBundleInfo$p(r1)
                com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory$EventListenerAdaptor r1 = r15.$listener
                com.apple.mediaservices.amskit.network.b r14 = new com.apple.mediaservices.amskit.network.b
                r14.<init>(r1)
                r9.<init>(r10, r11, r12, r13, r14)
                com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory r1 = r15.this$0
                r15.label = r2
                java.lang.Object r15 = r1.enqueueEvent(r9, r15)
                if (r15 != r0) goto L8f
            L8e:
                return r0
            L8f:
                com.apple.mediaservices.amskit.bindings.Expected r15 = (com.apple.mediaservices.amskit.bindings.Expected) r15
                r15.exceptionOrNull()
                kotlin.Unit r15 = kotlin.Unit.f62964a
                return r15
            L97:
                boolean r15 = r1 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
                if (r15 == 0) goto La3
                com.apple.mediaservices.amskit.bindings.Expected$Failure r1 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r1
                r1.getException()
                kotlin.Unit r15 = kotlin.Unit.f62964a
                return r15
            La3:
                ai.n r15 = new ai.n
                r15.<init>()
                throw r15
        }
    }

    static {
            com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory$Companion r0 = new com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory.Companion = r0
            return
    }

    public AMSOKHTTPMetricsFactory(com.apple.mediaservices.amskit.AMSKit r2, com.apple.mediaservices.amskit.bag.BagService r3, android.content.Context r4, com.apple.mediaservices.amskit.AndroidBundleInfo r5, Nj.G r6) {
            r1 = this;
            java.lang.String r0 = "amsKit"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "bagService"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "bundleInfo"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r6, r0)
            r1.<init>()
            r1.amsKit = r2
            r1.bagService = r3
            r1.context = r4
            r1.bundleInfo = r5
            r1.scope = r6
            com.apple.mediaservices.amskit.metrics.MetricsProvider r3 = new com.apple.mediaservices.amskit.metrics.MetricsProvider
            r3.<init>(r2)
            r1.metricsProvider = r3
            com.apple.mediaservices.amskit.network.MetricsSamplingProvider r3 = new com.apple.mediaservices.amskit.network.MetricsSamplingProvider
            r3.<init>(r2)
            r1.metricsSamplingProvider = r3
            return
    }

    public /* synthetic */ AMSOKHTTPMetricsFactory(com.apple.mediaservices.amskit.AMSKit r7, com.apple.mediaservices.amskit.bag.BagService r8, android.content.Context r9, com.apple.mediaservices.amskit.AndroidBundleInfo r10, Nj.G r11, int r12, kotlin.jvm.internal.C5263g r13) {
            r6 = this;
            r13 = r12 & 8
            if (r13 == 0) goto L8
            com.apple.mediaservices.amskit.AndroidBundleInfo r10 = r7.getBundleInfo()
        L8:
            r4 = r10
            r10 = r12 & 16
            if (r10 == 0) goto L11
            Nj.G r11 = r7.getScope$AMSKit_fullRelease()
        L11:
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public static final /* synthetic */ Nj.InterfaceC1721r0 access$enqueueMetric(com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory r0, com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory.EventListenerAdaptor r1) {
            Nj.r0 r0 = r0.enqueueMetric(r1)
            return r0
    }

    public static final /* synthetic */ com.apple.mediaservices.amskit.AMSKit access$getAmsKit$p(com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory r0) {
            com.apple.mediaservices.amskit.AMSKit r0 = r0.amsKit
            return r0
    }

    public static final /* synthetic */ com.apple.mediaservices.amskit.bag.BagService access$getBagService$p(com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory r0) {
            com.apple.mediaservices.amskit.bag.BagService r0 = r0.bagService
            return r0
    }

    public static final /* synthetic */ com.apple.mediaservices.amskit.AndroidBundleInfo access$getBundleInfo$p(com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory r0) {
            com.apple.mediaservices.amskit.AndroidBundleInfo r0 = r0.bundleInfo
            return r0
    }

    public static final /* synthetic */ android.content.Context access$getContext$p(com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory r0) {
            android.content.Context r0 = r0.context
            return r0
    }

    public static final /* synthetic */ com.apple.mediaservices.amskit.network.MetricsSamplingProvider access$getMetricsSamplingProvider$p(com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory r0) {
            com.apple.mediaservices.amskit.network.MetricsSamplingProvider r0 = r0.metricsSamplingProvider
            return r0
    }

    public static /* synthetic */ java.lang.Object enqueueEvent$suspendImpl(com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory r0, com.apple.mediaservices.amskit.metrics.LoadURLMetricsEvent r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r2) {
            com.apple.mediaservices.amskit.metrics.MetricsProvider r0 = r0.metricsProvider
            java.lang.Object r0 = r0.enqueueEvent(r1, r2)
            return r0
    }

    private final Nj.InterfaceC1721r0 enqueueMetric(com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory.EventListenerAdaptor r5) {
            r4 = this;
            Nj.G r0 = r4.scope
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory$enqueueMetric$1 r2 = new com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory$enqueueMetric$1
            r3 = 0
            r2.<init>(r4, r5, r3)
            r4 = 2
            Nj.J0 r4 = Nj.C1699g.c(r0, r1, r3, r2, r4)
            return r4
    }

    public jk.p create(jk.InterfaceC5166e r3) {
            r2 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory$EventListenerAdaptor r0 = new com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory$EventListenerAdaptor
            java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference
            r1.<init>(r2)
            r0.<init>(r3, r1)
            return r0
    }

    public java.lang.Object enqueueEvent(com.apple.mediaservices.amskit.metrics.LoadURLMetricsEvent r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r2) {
            r0 = this;
            java.lang.Object r0 = enqueueEvent$suspendImpl(r0, r1, r2)
            return r0
    }

    public final com.apple.mediaservices.amskit.metrics.MetricsProvider getMetricsProvider() {
            r0 = this;
            com.apple.mediaservices.amskit.metrics.MetricsProvider r0 = r0.metricsProvider
            return r0
    }
}
