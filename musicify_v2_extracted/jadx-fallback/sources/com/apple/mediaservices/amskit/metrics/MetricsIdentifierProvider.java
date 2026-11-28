package com.apple.mediaservices.amskit.metrics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0087@¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierProvider;", "", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;)V", "nativeProvider", "Lcom/apple/mediaservices/amskit/bindings/IMetricsIdentifierProvider;", "getNativeProvider", "()Lcom/apple/mediaservices/amskit/bindings/IMetricsIdentifierProvider;", "getMetricsIdentifier", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "key", "Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey;", "(Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MetricsIdentifierProvider {
    private final com.apple.mediaservices.amskit.AMSKit amsKit;

    public MetricsIdentifierProvider(com.apple.mediaservices.amskit.AMSKit r2) {
            r1 = this;
            java.lang.String r0 = "amsKit"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.amsKit = r2
            return
    }

    private final com.apple.mediaservices.amskit.bindings.IMetricsIdentifierProvider getNativeProvider() {
            r1 = this;
            com.apple.mediaservices.amskit.AMSKit r1 = r1.amsKit
            com.apple.mediaservices.amskit.bindings.IMetricsIdentifierProvider r1 = r1.getMetricsIdentifierProvider$AMSKit_fullRelease()
            java.lang.String r0 = "<get-metricsIdentifierProvider>(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public final java.lang.Object getMetricsIdentifier(com.apple.mediaservices.amskit.metrics.MetricsIdentifierKey r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<java.lang.String>> r2) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.IMetricsIdentifierProvider r0 = r0.getNativeProvider()
            com.apple.mediaservices.amskit.bindings.MetricsIdentifierKeyBinding r1 = r1.getBinding$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.StringTask r1 = r0.getMetricsIdentifier(r1)
            java.lang.Object r0 = r1.await(r0, r2)
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            if (r0 != r1) goto L15
            return r0
        L15:
            com.apple.mediaservices.amskit.bindings.Expected r0 = (com.apple.mediaservices.amskit.bindings.Expected) r0
            return r0
    }
}
