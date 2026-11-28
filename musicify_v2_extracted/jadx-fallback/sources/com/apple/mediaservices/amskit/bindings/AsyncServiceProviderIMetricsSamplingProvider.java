package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Name({"AMSCore::AsyncServiceProvider<AMSCore::IMetricsSamplingProvider>"})
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class AsyncServiceProviderIMetricsSamplingProvider extends com.apple.mediaservices.amskit.bindings.ServiceProviderIMetricsSamplingProvider {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public AsyncServiceProviderIMetricsSamplingProvider() {
            r0 = this;
            r0.<init>()
            return
    }

    public native void shutdown();
}
