package com.apple.mediaservices.amskit.finance;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\b\u0000\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006B!\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\u0005\u0010\rJ\u0017\u0010\u0016\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00180\u0017H\u0010¢\u0006\u0002\b\u0019R\u0018\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR(\u0010\u0011\u001a\u0004\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/apple/mediaservices/amskit/finance/FinanceMetricsEvent;", "Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;", "internal", "Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEvent;", "Lcom/apple/mediaservices/amskit/finance/FinanceMetricsEventBinding;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEvent;)V", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "topic", "", "bundleInfo", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "(Lcom/apple/mediaservices/amskit/AMSKit;Ljava/lang/String;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEvent;", "value", "targetId", "getTargetId", "()Ljava/lang/String;", "setTargetId", "(Ljava/lang/String;)V", "takeValue", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/bindings/EventUPtr;", "takeValue$AMSKit_fullRelease", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FinanceMetricsEvent extends com.apple.mediaservices.amskit.metrics.MetricsProvider.Event {
    private final com.apple.mediaservices.amskit.bindings.FinanceMetricsEvent internal;

    public FinanceMetricsEvent(com.apple.mediaservices.amskit.AMSKit r3, java.lang.String r4, com.apple.mediaservices.amskit.AndroidBundleInfo r5) {
            r2 = this;
            java.lang.String r0 = "amsKit"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "topic"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "bundleInfo"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.mediaservices.amskit.bindings.FinanceMetricsEvent r0 = new com.apple.mediaservices.amskit.bindings.FinanceMetricsEvent
            com.apple.mediaservices.amskit.bindings.Session r3 = r3.getSessionOrThrow()
            com.apple.mediaservices.amskit.bindings.BundleInfoWrapper$Companion r1 = com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.Companion
            com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r5 = r1.invoke(r5)
            r0.<init>(r3, r4, r5)
            r2.<init>(r0)
            return
    }

    public FinanceMetricsEvent(com.apple.mediaservices.amskit.bindings.FinanceMetricsEvent r2) {
            r1 = this;
            java.lang.String r0 = "internal"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.EventUPtr$FinanceMetricsEventValueType r0 = new com.apple.mediaservices.amskit.bindings.EventUPtr$FinanceMetricsEventValueType
            r0.<init>(r2)
            r1.<init>(r0)
            r1.internal = r2
            return
    }

    public final com.apple.mediaservices.amskit.bindings.FinanceMetricsEvent getInternal$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.FinanceMetricsEvent r0 = r0.internal
            return r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.String getTargetId() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    public final void setTargetId(java.lang.String r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.FinanceMetricsEvent r0 = r0.internal
            r0.withTargetId(r1)
            return
    }

    @Override // com.apple.mediaservices.amskit.metrics.MetricsProvider.Event
    public com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.bindings.EventUPtr<?>> takeValue$AMSKit_fullRelease() {
            r1 = this;
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "FinanceMetricsEvent cannot be enqueued directly"
            r1.<init>(r0)
            throw r1
    }
}
