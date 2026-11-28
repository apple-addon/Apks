package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class IMetricsSamplingProvider extends ServiceProviderIMetricsSamplingProvider {
    static {
        Loader.load();
    }

    @ByVal
    public static native ExpectedIMetricsSamplingProvider makeDefault(@ByRef @Const Session session);

    @Cast({"bool"})
    public native boolean shouldSendMetrics(@ByRef @Const LoadURLMetricsEventConfig loadURLMetricsEventConfig);
}
