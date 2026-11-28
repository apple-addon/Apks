package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class IMetricsIdentifierProvider extends com.apple.mediaservices.amskit.bindings.ServiceProviderIMetricsIdentifierProvider {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public IMetricsIdentifierProvider() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.NoException(true)
    public native com.apple.mediaservices.amskit.bindings.StringTask getMetricsIdentifier(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.MetricsIdentifierKeyBinding r1);
}
