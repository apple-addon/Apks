package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"AMSCore::AsyncServiceProvider<AMSCore::IMetricsProvider>"})
@Properties(inherit = {NativeLibraryConfig.class})
public class AsyncServiceProviderIMetricsProvider extends ServiceProviderIMetricsProvider {
    static {
        Loader.load();
    }

    public native void shutdown();
}
