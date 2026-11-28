package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Android/library/src/main/cpp/CallMethod.hpp", "AMSKit/Android/library/src/main/cpp/AndroidHTTPMetricsExtractor.hpp"})
@org.bytedeco.javacpp.annotation.Namespace("")
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\u0006\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0087 J#\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\fH\u0087 J#\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\rH\u0087 J%\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\tH\u0087 J%\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000eH\u0087 J#\u0010\u000f\u001a\u00020\u00102\b\b\u0001\u0010\u0011\u001a\u00020\u00122\u000e\b\u0003\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014H\u0087 ¨\u0006\u0015"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/MetricsProviderExtension;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "withValue", "", "metricsProvider", "Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;", "key", "", "value", "", "", "", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;", "toNativeHttpMetricsExtern", "Lcom/apple/mediaservices/amskit/bindings/ExpectedHTTPTransactionMetrics;", "httpMetrics", "Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;", "clazz", "Ljava/lang/Class;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@org.bytedeco.javacpp.annotation.Name({""})
public final class MetricsProviderExtension extends org.bytedeco.javacpp.Pointer {
    public static final com.apple.mediaservices.amskit.bindings.MetricsProviderExtension INSTANCE = null;

    static {
            com.apple.mediaservices.amskit.bindings.MetricsProviderExtension r0 = new com.apple.mediaservices.amskit.bindings.MetricsProviderExtension
            r0.<init>()
            com.apple.mediaservices.amskit.bindings.MetricsProviderExtension.INSTANCE = r0
            return
    }

    private MetricsProviderExtension() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"AndroidHTTPMetricsExtractor::convert"})
    @org.bytedeco.javacpp.annotation.Namespace("AMSCore")
    public static final native com.apple.mediaservices.amskit.bindings.ExpectedHTTPTransactionMetrics toNativeHttpMetricsExtern(@org.bytedeco.javacpp.annotation.Raw(withEnv = true) com.apple.mediaservices.amskit.network.HTTPMetrics.Internal r0, @org.bytedeco.javacpp.annotation.Raw java.lang.Class<com.apple.mediaservices.amskit.network.HTTPMetrics.Internal> r1);

    public static /* synthetic */ com.apple.mediaservices.amskit.bindings.ExpectedHTTPTransactionMetrics toNativeHttpMetricsExtern$default(com.apple.mediaservices.amskit.network.HTTPMetrics.Internal r0, java.lang.Class r1, int r2, java.lang.Object r3) {
            r2 = r2 & 2
            if (r2 == 0) goto L6
            java.lang.Class<com.apple.mediaservices.amskit.network.HTTPMetrics$Internal> r1 = com.apple.mediaservices.amskit.network.HTTPMetrics.Internal.class
        L6:
            com.apple.mediaservices.amskit.bindings.ExpectedHTTPTransactionMetrics r0 = toNativeHttpMetricsExtern(r0, r1)
            return r0
    }

    @org.bytedeco.javacpp.annotation.Name({"CallMethod(&AMSCore::IMetricsProvider::Event::withValue<double>)"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static final native void withValue(com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event r0, @org.bytedeco.javacpp.annotation.StdString java.lang.String r1, double r2);

    @org.bytedeco.javacpp.annotation.Name({"CallMethod(&AMSCore::IMetricsProvider::Event::withValue<std::int64_t>)"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static final native void withValue(com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event r0, @org.bytedeco.javacpp.annotation.StdString java.lang.String r1, long r2);

    @org.bytedeco.javacpp.annotation.Name({"CallMethod(&AMSCore::IMetricsProvider::Event::withValue<AMSCore::Any>)"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static final native void withValue(com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event r0, @org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r2);

    @org.bytedeco.javacpp.annotation.Name({"CallMethod(&AMSCore::IMetricsProvider::Event::withValue<std::string>)"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static final native void withValue(com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event r0, @org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.StdString java.lang.String r2);

    @org.bytedeco.javacpp.annotation.Name({"CallMethod(&AMSCore::IMetricsProvider::Event::withValue<bool>)"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static final native void withValue(com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event r0, @org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r2);
}
