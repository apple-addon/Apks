package com.apple.mediaservices.amskit.metrics;

import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.IMetricsIdentifierProvider;
import fi.EnumC18475a;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0087@¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0010"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierProvider;", "", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;)V", "nativeProvider", "Lcom/apple/mediaservices/amskit/bindings/IMetricsIdentifierProvider;", "getNativeProvider", "()Lcom/apple/mediaservices/amskit/bindings/IMetricsIdentifierProvider;", "getMetricsIdentifier", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "key", "Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey;", "(Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MetricsIdentifierProvider {
    private final AMSKit amsKit;

    public MetricsIdentifierProvider(AMSKit amsKit) {
        C19981l.m26525g(amsKit, "amsKit");
        this.amsKit = amsKit;
    }

    private final IMetricsIdentifierProvider getNativeProvider() {
        IMetricsIdentifierProvider metricsIdentifierProvider$AMSKit_fullRelease = this.amsKit.getMetricsIdentifierProvider$AMSKit_fullRelease();
        C19981l.m26524f(metricsIdentifierProvider$AMSKit_fullRelease, "<get-metricsIdentifierProvider>(...)");
        return metricsIdentifierProvider$AMSKit_fullRelease;
    }

    public final Object getMetricsIdentifier(MetricsIdentifierKey metricsIdentifierKey, Continuation<? super Expected<String>> continuation) {
        IMetricsIdentifierProvider nativeProvider = getNativeProvider();
        Object objAwait = nativeProvider.getMetricsIdentifier(metricsIdentifierKey.getBinding()).await(nativeProvider, continuation);
        return objAwait == EnumC18475a.COROUTINE_SUSPENDED ? objAwait : (Expected) objAwait;
    }
}
