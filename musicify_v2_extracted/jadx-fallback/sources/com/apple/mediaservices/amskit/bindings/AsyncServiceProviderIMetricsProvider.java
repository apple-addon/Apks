package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Name({"AMSCore::AsyncServiceProvider<AMSCore::IMetricsProvider>"})
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class AsyncServiceProviderIMetricsProvider extends com.apple.mediaservices.amskit.bindings.ServiceProviderIMetricsProvider {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public AsyncServiceProviderIMetricsProvider() {
            r0 = this;
            r0.<init>()
            return
    }

    public native void shutdown();
}
