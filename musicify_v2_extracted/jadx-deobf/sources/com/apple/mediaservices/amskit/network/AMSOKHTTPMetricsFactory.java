package com.apple.mediaservices.amskit.network;

import ai.C8537n;
import ai.C8541r;
import android.content.Context;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.bag.Bag;
import com.apple.mediaservices.amskit.bag.BagService;
import com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.metrics.LoadURLMetricsEvent;
import com.apple.mediaservices.amskit.metrics.MetricsProvider;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.IOException;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p721jk.AbstractC19595p;
import p721jk.C19575D;
import p721jk.C19599t;
import p721jk.InterfaceC19584e;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 +2\u00020\u0001:\u0002,+B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0097@¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010!R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\"R\u001a\u0010$\u001a\u00020#8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006-"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;", "", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/bag/BagService;", "bagService", "Landroid/content/Context;", "context", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "bundleInfo", "LNj/G;", "scope", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Landroid/content/Context;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;LNj/G;)V", "Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;", "listener", "LNj/r0;", "enqueueMetric", "(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;)LNj/r0;", "Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;", "loadURLMetricsEvent", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "enqueueEvent", "(Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljk/e;", "call", "Ljk/p;", "create", "(Ljk/e;)Ljk/p;", "Lcom/apple/mediaservices/amskit/AMSKit;", "Lcom/apple/mediaservices/amskit/bag/BagService;", "Landroid/content/Context;", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "LNj/G;", "Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;", "metricsProvider", "Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;", "getMetricsProvider", "()Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;", "Lcom/apple/mediaservices/amskit/network/MetricsSamplingProvider;", "metricsSamplingProvider", "Lcom/apple/mediaservices/amskit/network/MetricsSamplingProvider;", "Companion", "EventListenerAdaptor", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class AMSOKHTTPMetricsFactory {
    public static final String TAG = "OKHTTPMetricsFactory";
    private final AMSKit amsKit;
    private final BagService bagService;
    private final AndroidBundleInfo bundleInfo;
    private final Context context;
    private final MetricsProvider metricsProvider;
    private final MetricsSamplingProvider metricsSamplingProvider;
    private final InterfaceC4052G scope;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R$\u0010\u0017\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R$\u0010%\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u0010,\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00102\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010\u001f\u001a\u0004\b3\u0010!\"\u0004\b4\u0010#¨\u00065"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory$EventListenerAdaptor;", "Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;", "Ljk/e;", "call", "Ljava/lang/ref/WeakReference;", "Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsFactory;", "factory", "<init>", "(Ljk/e;Ljava/lang/ref/WeakReference;)V", "", "callEnd", "(Ljk/e;)V", "Ljava/io/IOException;", "ioe", "callFailed", "(Ljk/e;Ljava/io/IOException;)V", "Ljk/D;", "response", "responseHeadersEnd", "(Ljk/e;Ljk/D;)V", "Ljava/lang/ref/WeakReference;", "getFactory", "()Ljava/lang/ref/WeakReference;", "error", "Ljava/io/IOException;", "getError", "()Ljava/io/IOException;", "setError", "(Ljava/io/IOException;)V", "", "requestURL", "Ljava/lang/String;", "getRequestURL", "()Ljava/lang/String;", "setRequestURL", "(Ljava/lang/String;)V", "", AMSException.ErrorStatusCode, "Ljava/lang/Long;", "getStatusCode", "()Ljava/lang/Long;", "setStatusCode", "(Ljava/lang/Long;)V", "Ljk/t;", "headers", "Ljk/t;", "getHeaders", "()Ljk/t;", "setHeaders", "(Ljk/t;)V", "requestMethod", "getRequestMethod", "setRequestMethod", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class EventListenerAdaptor extends AMSOKHTTPMetricsListener {
        private IOException error;
        private final WeakReference<AMSOKHTTPMetricsFactory> factory;
        private C19599t headers;
        private String requestMethod;
        private String requestURL;
        private Long statusCode;

        public EventListenerAdaptor(InterfaceC19584e call, WeakReference<AMSOKHTTPMetricsFactory> factory) {
            C19981l.m26525g(call, "call");
            C19981l.m26525g(factory, "factory");
            this.factory = factory;
            this.requestMethod = call.mo25996u().f62868b;
        }

        @Override // p721jk.AbstractC19595p
        public void callEnd(InterfaceC19584e call) {
            C19981l.m26525g(call, "call");
            super.callEnd(call);
            AMSOKHTTPMetricsFactory aMSOKHTTPMetricsFactory = this.factory.get();
            if (aMSOKHTTPMetricsFactory != null) {
                aMSOKHTTPMetricsFactory.enqueueMetric(this);
            }
        }

        @Override // p721jk.AbstractC19595p
        public void callFailed(InterfaceC19584e call, IOException ioe) {
            C19981l.m26525g(call, "call");
            C19981l.m26525g(ioe, "ioe");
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

        public final C19599t getHeaders() {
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

        @Override // com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener, p721jk.AbstractC19595p
        public void responseHeadersEnd(InterfaceC19584e call, C19575D response) {
            C19981l.m26525g(call, "call");
            C19981l.m26525g(response, "response");
            super.responseHeadersEnd(call, response);
            this.requestURL = response.f62882a.f62867a.f63055i;
            this.statusCode = Long.valueOf(response.f62885d);
            this.headers = response.f62887f;
        }

        public final void setError(IOException iOException) {
            this.error = iOException;
        }

        public final void setHeaders(C19599t c19599t) {
            this.headers = c19599t;
        }

        public final void setRequestMethod(String str) {
            C19981l.m26525g(str, "<set-?>");
            this.requestMethod = str;
        }

        public final void setRequestURL(String str) {
            this.requestURL = str;
        }

        public final void setStatusCode(Long l) {
            this.statusCode = l;
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory$enqueueMetric$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsFactory$enqueueMetric$1", m24904f = "AMSOKHTTPMetricsFactory.kt", m24905l = {78, 108}, m24906m = "invokeSuspend")
    public static final class C158751 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ EventListenerAdaptor $listener;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C158751(EventListenerAdaptor eventListenerAdaptor, Continuation<? super C158751> continuation) {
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
            C19599t headers = eventListenerAdaptor.getHeaders();
            if (headers != null) {
                String string = AppleMediaServicesCore.AppleTimingApp().getString();
                C19981l.m26524f(string, "getString(...)");
                loadURLMetricsEvent.setAppleTimingApp(headers.m26022d(string));
                String string2 = AppleMediaServicesCore.ClientCorrelationKey().getString();
                C19981l.m26524f(string2, "getString(...)");
                loadURLMetricsEvent.setCorrelationKey(headers.m26022d(string2));
                String string3 = AppleMediaServicesCore.XAppleApplicationSite().getString();
                C19981l.m26524f(string3, "getString(...)");
                loadURLMetricsEvent.setDataCenterEnvironment(headers.m26022d(string3));
                String string4 = AppleMediaServicesCore.XCache().getString();
                C19981l.m26524f(string4, "getString(...)");
                loadURLMetricsEvent.setEdgeNodeCacheStatus(headers.m26022d(string4));
                String string5 = AppleMediaServicesCore.m19694WT().getString();
                C19981l.m26524f(string5, "getString(...)");
                loadURLMetricsEvent.setWtResponseHeader(headers.m26022d(string5));
                String string6 = AppleMediaServicesCore.XXDC().getString();
                C19981l.m26524f(string6, "getString(...)");
                loadURLMetricsEvent.setXxdcResponseHeader(headers.m26022d(string6));
                String string7 = AppleMediaServicesCore.HeaderDate().getString();
                C19981l.m26524f(string7, "getString(...)");
                String strM26022d = headers.m26022d(string7);
                if (strM26022d != null) {
                    loadURLMetricsEvent.withResponseTimePoint(strM26022d);
                }
            }
            IOException error = eventListenerAdaptor.getError();
            if (error != null) {
                loadURLMetricsEvent.withError(error);
            }
            return Unit.f64582a;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AMSOKHTTPMetricsFactory.this.new C158751(this.$listener, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x008c, code lost:
        
            if (r15 == r0) goto L21;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objCreateBag$default;
            Object objEnqueueEvent;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                BagService bagService = AMSOKHTTPMetricsFactory.this.bagService;
                this.label = 1;
                objCreateBag$default = BagService.createBag$default(bagService, null, null, false, this, 7, null);
                if (objCreateBag$default != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
                objCreateBag$default = obj;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                objEnqueueEvent = obj;
            }
            ((Expected) objEnqueueEvent).getException();
            return Unit.f64582a;
            Expected expectedFlatMap = ExpectedKt.flatMap((Expected) objCreateBag$default, new C15886a());
            if (!(expectedFlatMap instanceof Expected.Success)) {
                if (!(expectedFlatMap instanceof Expected.Failure)) {
                    throw new C8537n();
                }
                ((Expected.Failure) expectedFlatMap).getException();
                return Unit.f64582a;
            }
            LoadURLMetricsEventConfig loadURLMetricsEventConfig = (LoadURLMetricsEventConfig) ((Expected.Success) expectedFlatMap).getValue();
            if (!AMSOKHTTPMetricsFactory.this.metricsSamplingProvider.shouldSendMetrics(loadURLMetricsEventConfig)) {
                return Unit.f64582a;
            }
            HTTPMetrics metrics = this.$listener.getMetrics(AMSOKHTTPMetricsFactory.this.context);
            AMSKit aMSKit = AMSOKHTTPMetricsFactory.this.amsKit;
            AndroidBundleInfo androidBundleInfo = AMSOKHTTPMetricsFactory.this.bundleInfo;
            final EventListenerAdaptor eventListenerAdaptor = this.$listener;
            LoadURLMetricsEvent loadURLMetricsEvent = new LoadURLMetricsEvent(aMSKit, androidBundleInfo, loadURLMetricsEventConfig, metrics, (InterfaceC21233l<? super LoadURLMetricsEvent, Unit>) new InterfaceC21233l() { // from class: com.apple.mediaservices.amskit.network.b
                @Override // p803oi.InterfaceC21233l
                public final Object invoke(Object obj2) {
                    return AMSOKHTTPMetricsFactory.C158751.invokeSuspend$lambda$5(eventListenerAdaptor, (LoadURLMetricsEvent) obj2);
                }
            });
            AMSOKHTTPMetricsFactory aMSOKHTTPMetricsFactory = AMSOKHTTPMetricsFactory.this;
            this.label = 2;
            objEnqueueEvent = aMSOKHTTPMetricsFactory.enqueueEvent(loadURLMetricsEvent, this);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C158751) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    public AMSOKHTTPMetricsFactory(AMSKit amsKit, BagService bagService, Context context, AndroidBundleInfo bundleInfo, InterfaceC4052G scope) {
        C19981l.m26525g(amsKit, "amsKit");
        C19981l.m26525g(bagService, "bagService");
        C19981l.m26525g(context, "context");
        C19981l.m26525g(bundleInfo, "bundleInfo");
        C19981l.m26525g(scope, "scope");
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
    public final InterfaceC4124r0 enqueueMetric(EventListenerAdaptor listener) {
        InterfaceC4052G interfaceC4052G = this.scope;
        C7858c c7858c = C4087Y.f13770a;
        return C4101g.m6221c(interfaceC4052G, ExecutorC7857b.f26834b, null, new C158751(listener, null), 2);
    }

    public AbstractC19595p create(InterfaceC19584e call) {
        C19981l.m26525g(call, "call");
        return new EventListenerAdaptor(call, new WeakReference(this));
    }

    public Object enqueueEvent(LoadURLMetricsEvent loadURLMetricsEvent, Continuation<? super Expected<Unit>> continuation) {
        return enqueueEvent$suspendImpl(this, loadURLMetricsEvent, continuation);
    }

    public final MetricsProvider getMetricsProvider() {
        return this.metricsProvider;
    }

    public /* synthetic */ AMSOKHTTPMetricsFactory(AMSKit aMSKit, BagService bagService, Context context, AndroidBundleInfo androidBundleInfo, InterfaceC4052G interfaceC4052G, int i10, C19976g c19976g) {
        this(aMSKit, bagService, context, (i10 & 8) != 0 ? aMSKit.getBundleInfo() : androidBundleInfo, (i10 & 16) != 0 ? aMSKit.getScope() : interfaceC4052G);
    }
}
