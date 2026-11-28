package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoException;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class IMetricsIdentifierProvider extends ServiceProviderIMetricsIdentifierProvider {
    static {
        Loader.load();
    }

    @ByVal
    @NoException(true)
    public native StringTask getMetricsIdentifier(@ByVal MetricsIdentifierKeyBinding metricsIdentifierKeyBinding);
}
