package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Name({"AMSCore::AsyncServiceProvider<AMSCore::IMetricsIdentifierProvider>"})
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class AsyncServiceProviderIMetricsIdentifierProvider extends com.apple.mediaservices.amskit.bindings.ServiceProviderIMetricsIdentifierProvider {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public AsyncServiceProviderIMetricsIdentifierProvider() {
            r0 = this;
            r0.<init>()
            return
    }

    public native void shutdown();
}
