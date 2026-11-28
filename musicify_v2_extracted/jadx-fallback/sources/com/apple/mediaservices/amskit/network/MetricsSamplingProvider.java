package com.apple.mediaservices.amskit.network;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/apple/mediaservices/amskit/network/MetricsSamplingProvider;", "", "amskit", "Lcom/apple/mediaservices/amskit/AMSKit;", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;)V", "impl", "Lcom/apple/mediaservices/amskit/bindings/IMetricsSamplingProvider;", "kotlin.jvm.PlatformType", "shouldSendMetrics", "", "config", "Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MetricsSamplingProvider {
    private final com.apple.mediaservices.amskit.bindings.IMetricsSamplingProvider impl;

    public MetricsSamplingProvider(com.apple.mediaservices.amskit.AMSKit r2) {
            r1 = this;
            java.lang.String r0 = "amskit"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            com.apple.mediaservices.amskit.bindings.IMetricsSamplingProvider r2 = r2.getSamplingProvider$AMSKit_fullRelease()
            r1.impl = r2
            return
    }

    public final boolean shouldSendMetrics(com.apple.mediaservices.amskit.network.LoadURLMetricsEventConfig r2) {
            r1 = this;
            java.lang.String r0 = "config"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.IMetricsSamplingProvider r1 = r1.impl
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEventConfig r2 = r2.getConfig$AMSKit_fullRelease()
            boolean r1 = r1.shouldSendMetrics(r2)
            return r1
    }
}
