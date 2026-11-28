package com.apple.mediaservices.amskit.network;

import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.IMetricsSamplingProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/MetricsSamplingProvider;", "", "amskit", "Lcom/apple/mediaservices/amskit/AMSKit;", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;)V", "impl", "Lcom/apple/mediaservices/amskit/bindings/IMetricsSamplingProvider;", "kotlin.jvm.PlatformType", "shouldSendMetrics", "", "config", "Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MetricsSamplingProvider {
    private final IMetricsSamplingProvider impl;

    public MetricsSamplingProvider(AMSKit amskit) {
        C19981l.m26525g(amskit, "amskit");
        this.impl = amskit.getSamplingProvider$AMSKit_fullRelease();
    }

    public final boolean shouldSendMetrics(LoadURLMetricsEventConfig config) {
        C19981l.m26525g(config, "config");
        return this.impl.shouldSendMetrics(config.getConfig());
    }
}
