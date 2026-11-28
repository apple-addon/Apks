package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class IMetricsSamplingProvider extends com.apple.mediaservices.amskit.bindings.ServiceProviderIMetricsSamplingProvider {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public IMetricsSamplingProvider() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    public static native com.apple.mediaservices.amskit.bindings.ExpectedIMetricsSamplingProvider makeDefault(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Session r0);

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    public native boolean shouldSendMetrics(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.LoadURLMetricsEventConfig r1);
}
