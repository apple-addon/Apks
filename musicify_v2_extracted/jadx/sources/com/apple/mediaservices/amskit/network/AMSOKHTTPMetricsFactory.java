package com.apple.mediaservices.amskit.network;

import Nj.C1699g;
import Nj.G;
import Nj.InterfaceC1721r0;
import Nj.Y;
import android.content.Context;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.bag.Bag;
import com.apple.mediaservices.amskit.bag.BagService;
import com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.metrics.LoadURLMetricsEvent;
import com.apple.mediaservices.amskit.metrics.MetricsProvider;
import java.io.IOException;
import java.lang.ref.WeakReference;
import jk.D;
import jk.InterfaceC5166e;
import jk.t;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 +2\u00020\u0001:\u0002,+B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0097@¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010!R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\"R\u001a\u0010$\u001a\u00020#8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006-"}, d2 = {"Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;", "", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/bag/BagService;", "bagService", "Landroid/content/Context;", "context", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "bundleInfo", "LNj/G;", "scope", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Landroid/content/Context;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;LNj/G;)V", "Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;", "listener", "LNj/r0;", "enqueueMetric", "(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;)LNj/r0;", "Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;", "loadURLMetricsEvent", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "enqueueEvent", "(Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljk/e;", "call", "Ljk/p;", "create", "(Ljk/e;)Ljk/p;", "Lcom/apple/mediaservices/amskit/AMSKit;", "Lcom/apple/mediaservices/amskit/bag/BagService;", "Landroid/content/Context;", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "LNj/G;", "Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;", "metricsProvider", "Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;", "getMetricsProvider", "()Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;", "Lcom/apple/mediaservices/amskit/network/MetricsSamplingProvider;", "metricsSamplingProvider", "Lcom/apple/mediaservices/amskit/network/MetricsSamplingProvider;", "Companion", "EventListenerAdaptor", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class AMSOKHTTPMetricsFactory {
    public static final String TAG = "OKHTTPMetricsFactory";
    private final AMSKit amsKit;
    private final BagService bagService;
    private final AndroidBundleInfo bundleInfo;
    private final Context context;
    private final MetricsProvider metricsProvider;
    private final MetricsSamplingProvider metricsSamplingProvider;
    private final G scope;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R$\u0010\u0017\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R$\u0010%\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u0010,\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00102\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010\u001f\u001a\u0004\b3\u0010!\"\u0004\b4\u0010#¨\u00065"}, d2 = {"Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;", "Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;", "Ljk/e;", "call", "Ljava/lang/ref/WeakReference;", "Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;", "factory", "<init>", "(Ljk/e;Ljava/lang/ref/WeakReference;)V", "", "callEnd", "(Ljk/e;)V", "Ljava/io/IOException;", "ioe", "callFailed", "(Ljk/e;Ljava/io/IOException;)V", "Ljk/D;", "response", "responseHeadersEnd", "(Ljk/e;Ljk/D;)V", "Ljava/lang/ref/WeakReference;", "getFactory", "()Ljava/lang/ref/WeakReference;", "error", "Ljava/io/IOException;", "getError", "()Ljava/io/IOException;", "setError", "(Ljava/io/IOException;)V", "", "requestURL", "Ljava/lang/String;", "getRequestURL", "()Ljava/lang/String;", "setRequestURL", "(Ljava/lang/String;)V", "", AMSException.ErrorStatusCode, "Ljava/lang/Long;", "getStatusCode", "()Ljava/lang/Long;", "setStatusCode", "(Ljava/lang/Long;)V", "Ljk/t;", "headers", "Ljk/t;", "getHeaders", "()Ljk/t;", "setHeaders", "(Ljk/t;)V", "requestMethod", "getRequestMethod", "setRequestMethod", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class EventListenerAdaptor extends AMSOKHTTPMetricsListener {
        private IOException error;
        private final WeakReference<AMSOKHTTPMetricsFactory> factory;
        private t headers;
        private String requestMethod;
        private String requestURL;
        private Long statusCode;

        public EventListenerAdaptor(InterfaceC5166e call, WeakReference<AMSOKHTTPMetricsFactory> factory) {
            l.g(call, "call");
            l.g(factory, "factory");
            this.factory = factory;
            this.requestMethod = call.u().f61279b;
        }

        @Override // jk.p
        public void callEnd(InterfaceC5166e call) {
            l.g(call, "call");
            super.callEnd(call);
            AMSOKHTTPMetricsFactory aMSOKHTTPMetricsFactory = this.factory.get();
            if (aMSOKHTTPMetricsFactory != null) {
                aMSOKHTTPMetricsFactory.enqueueMetric(this);
            }
        }

        @Override // jk.p
        public void callFailed(InterfaceC5166e call, IOException ioe) {
            l.g(call, "call");
            l.g(ioe, "ioe");
            super.callFailed(call, ioe);
            this.error = ioe;
            AMSOKHTTPMetricsFactory aMSOKHTTPMetricsFactory = this.factory.get();
            if (aMSOKHTTPMetricsFactory != null) {
                aMSOKHTTPMetricsFactory.enqueueMetric(this);
            }
        }

        public final IOException getError() {
            return this.error;
        }

        public final WeakReference<AMSOKHTTPMetricsFactory> getFactory() {
            return this.factory;
        }

        public final t getHeaders() {
            return this.headers;
        }

        public final String getRequestMethod() {
            return this.requestMethod;
        }

        public final String getRequestURL() {
            return this.requestURL;
        }

        public final Long getStatusCode() {
            return this.statusCode;
        }

        @Override // com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener, jk.p
        public void responseHeadersEnd(InterfaceC5166e call, D response) {
            l.g(call, "call");
            l.g(response, "response");
            super.responseHeadersEnd(call, response);
            this.requestURL = response.f61293a.f61278a.f61460i;
            this.statusCode = Long.valueOf(response.f61296d);
            this.headers = response.f61298f;
        }

        public final void setError(IOException iOException) {
            this.error = iOException;
        }

        public final void setHeaders(t tVar) {
            this.headers = tVar;
        }

        public final void setRequestMethod(String str) {
            l.g(str, "<set-?>");
            this.requestMethod = str;
        }

        public final void setRequestURL(String str) {
            this.requestURL = str;
        }

        public final void setStatusCode(Long l) {
            this.statusCode = l;
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory$enqueueMetric$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory$enqueueMetric$1", f = "AMSOKHTTPMetricsFactory.kt", l = {78, 108}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ EventListenerAdaptor $listener;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(EventListenerAdaptor eventListenerAdaptor, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$listener = eventListenerAdaptor;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Expected invokeSuspend$lambda$0(Bag bag) {
            return LoadURLMetricsEventConfig.INSTANCE.fromBag(bag);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$5(EventListenerAdaptor eventListenerAdaptor, LoadURLMetricsEvent loadURLMetricsEvent) {
            loadURLMetricsEvent.setRequestURL(eventListenerAdaptor.getRequestURL());
            loadURLMetricsEvent.setStatusCode(eventListenerAdaptor.getStatusCode());
            loadURLMetricsEvent.withRequestMethod(eventListenerAdaptor.getRequestMethod());
            t headers = eventListenerAdaptor.getHeaders();
            if (headers != null) {
                String string = AppleMediaServicesCore.AppleTimingApp().getString();
                l.f(string, "getString(...)");
                loadURLMetricsEvent.setAppleTimingApp(headers.d(string));
                String string2 = AppleMediaServicesCore.ClientCorrelationKey().getString();
                l.f(string2, "getString(...)");
                loadURLMetricsEvent.setCorrelationKey(headers.d(string2));
                String string3 = AppleMediaServicesCore.XAppleApplicationSite().getString();
                l.f(string3, "getString(...)");
                loadURLMetricsEvent.setDataCenterEnvironment(headers.d(string3));
                String string4 = AppleMediaServicesCore.XCache().getString();
                l.f(string4, "getString(...)");
                loadURLMetricsEvent.setEdgeNodeCacheStatus(headers.d(string4));
                String string5 = AppleMediaServicesCore.WT().getString();
                l.f(string5, "getString(...)");
                loadURLMetricsEvent.setWtResponseHeader(headers.d(string5));
                String string6 = AppleMediaServicesCore.XXDC().getString();
                l.f(string6, "getString(...)");
                loadURLMetricsEvent.setXxdcResponseHeader(headers.d(string6));
                String string7 = AppleMediaServicesCore.HeaderDate().getString();
                l.f(string7, "getString(...)");
                String strD = headers.d(string7);
                if (strD != null) {
                    loadURLMetricsEvent.withResponseTimePoint(strD);
                }
            }
            IOException error = eventListenerAdaptor.getError();
            if (error != null) {
                loadURLMetricsEvent.withError(error);
            }
            return Unit.f62964a;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AMSOKHTTPMetricsFactory.this.new AnonymousClass1(this.$listener, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x008c, code lost:
        
            if (r15 == r0) goto L21;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r16) {
            /*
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
                com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory r1 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory.this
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
                com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory r1 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory.this
                com.apple.mediaservices.amskit.network.MetricsSamplingProvider r1 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory.access$getMetricsSamplingProvider$p(r1)
                boolean r1 = r1.shouldSendMetrics(r12)
                if (r1 != 0) goto L60
                kotlin.Unit r15 = kotlin.Unit.f62964a
                return r15
            L60:
                com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory$EventListenerAdaptor r1 = r15.$listener
                com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory r3 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory.this
                android.content.Context r3 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory.access$getContext$p(r3)
                com.apple.mediaservices.amskit.network.HTTPMetrics r13 = r1.getMetrics(r3)
                com.apple.mediaservices.amskit.metrics.LoadURLMetricsEvent r9 = new com.apple.mediaservices.amskit.metrics.LoadURLMetricsEvent
                com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory r1 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory.this
                com.apple.mediaservices.amskit.AMSKit r10 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory.access$getAmsKit$p(r1)
                com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory r1 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory.this
                com.apple.mediaservices.amskit.AndroidBundleInfo r11 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory.access$getBundleInfo$p(r1)
                com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory$EventListenerAdaptor r1 = r15.$listener
                com.apple.mediaservices.amskit.network.b r14 = new com.apple.mediaservices.amskit.network.b
                r14.<init>()
                r9.<init>(r10, r11, r12, r13, r14)
                com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory r1 = com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory.this
                r15.label = r2
                java.lang.Object r15 = r1.enqueueEvent(r9, r15)
                if (r15 != r0) goto L8f
            L8e:
                return r0
            L8f:
                com.apple.mediaservices.amskit.bindings.Expected r15 = (com.apple.mediaservices.amskit.bindings.Expected) r15
                r15.getException()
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
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    public AMSOKHTTPMetricsFactory(AMSKit amsKit, BagService bagService, Context context, AndroidBundleInfo bundleInfo, G scope) {
        l.g(amsKit, "amsKit");
        l.g(bagService, "bagService");
        l.g(context, "context");
        l.g(bundleInfo, "bundleInfo");
        l.g(scope, "scope");
        this.amsKit = amsKit;
        this.bagService = bagService;
        this.context = context;
        this.bundleInfo = bundleInfo;
        this.scope = scope;
        this.metricsProvider = new MetricsProvider(amsKit);
        this.metricsSamplingProvider = new MetricsSamplingProvider(amsKit);
    }

    public static /* synthetic */ Object enqueueEvent$suspendImpl(AMSOKHTTPMetricsFactory aMSOKHTTPMetricsFactory, LoadURLMetricsEvent loadURLMetricsEvent, Continuation<? super Expected<Unit>> continuation) {
        return aMSOKHTTPMetricsFactory.metricsProvider.enqueueEvent(loadURLMetricsEvent, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC1721r0 enqueueMetric(EventListenerAdaptor listener) {
        G g10 = this.scope;
        Xj.c cVar = Y.f13596a;
        return C1699g.c(g10, Xj.b.f26480b, null, new AnonymousClass1(listener, null), 2);
    }

    public jk.p create(InterfaceC5166e call) {
        l.g(call, "call");
        return new EventListenerAdaptor(call, new WeakReference(this));
    }

    public Object enqueueEvent(LoadURLMetricsEvent loadURLMetricsEvent, Continuation<? super Expected<Unit>> continuation) {
        return enqueueEvent$suspendImpl(this, loadURLMetricsEvent, continuation);
    }

    public final MetricsProvider getMetricsProvider() {
        return this.metricsProvider;
    }

    public /* synthetic */ AMSOKHTTPMetricsFactory(AMSKit aMSKit, BagService bagService, Context context, AndroidBundleInfo androidBundleInfo, G g10, int i10, C5263g c5263g) {
        this(aMSKit, bagService, context, (i10 & 8) != 0 ? aMSKit.getBundleInfo() : androidBundleInfo, (i10 & 16) != 0 ? aMSKit.getScope() : g10);
    }
}
