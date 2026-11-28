package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.datastorage.AMSAnyImpl;
import com.apple.mediaservices.amskit.network.HTTPMetrics;
import kotlin.Metadata;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.Raw;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Android/library/src/main/cpp/CallMethod.hpp", "AMSKit/Android/library/src/main/cpp/AndroidHTTPMetricsExtractor.hpp"})
@Namespace("")
@Metadata(m26486d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\u0006\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0087 J#\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\fH\u0087 J#\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\rH\u0087 J%\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\tH\u0087 J%\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000eH\u0087 J#\u0010\u000f\u001a\u00020\u00102\b\b\u0001\u0010\u0011\u001a\u00020\u00122\u000e\b\u0003\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014H\u0087 ¨\u0006\u0015"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/MetricsProviderExtension;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "withValue", "", "metricsProvider", "Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;", "key", "", "value", "", "", "", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;", "toNativeHttpMetricsExtern", "Lcom/apple/mediaservices/amskit/bindings/ExpectedHTTPTransactionMetrics;", "httpMetrics", "Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;", "clazz", "Ljava/lang/Class;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@Name({""})
public final class MetricsProviderExtension extends Pointer {
    public static final MetricsProviderExtension INSTANCE = new MetricsProviderExtension();

    private MetricsProviderExtension() {
    }

    @ByVal
    @Name({"AndroidHTTPMetricsExtractor::convert"})
    @Namespace("AMSCore")
    public static final native ExpectedHTTPTransactionMetrics toNativeHttpMetricsExtern(@Raw(withEnv = true) HTTPMetrics.Internal httpMetrics, @Raw Class<HTTPMetrics.Internal> clazz);

    public static /* synthetic */ ExpectedHTTPTransactionMetrics toNativeHttpMetricsExtern$default(HTTPMetrics.Internal internal, Class cls, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            cls = HTTPMetrics.Internal.class;
        }
        return toNativeHttpMetricsExtern(internal, cls);
    }

    @Name({"CallMethod(&AMSCore::IMetricsProvider::Event::withValue<double>)"})
    @Namespace("")
    public static final native void withValue(IMetricsProvider.Event metricsProvider, @StdString String key, double value);

    @Name({"CallMethod(&AMSCore::IMetricsProvider::Event::withValue<std::int64_t>)"})
    @Namespace("")
    public static final native void withValue(IMetricsProvider.Event metricsProvider, @StdString String key, long value);

    @Name({"CallMethod(&AMSCore::IMetricsProvider::Event::withValue<AMSCore::Any>)"})
    @Namespace("")
    public static final native void withValue(IMetricsProvider.Event metricsProvider, @StdString String key, @ByVal AMSAnyImpl value);

    @Name({"CallMethod(&AMSCore::IMetricsProvider::Event::withValue<std::string>)"})
    @Namespace("")
    public static final native void withValue(IMetricsProvider.Event metricsProvider, @StdString String key, @StdString String value);

    @Name({"CallMethod(&AMSCore::IMetricsProvider::Event::withValue<bool>)"})
    @Namespace("")
    public static final native void withValue(IMetricsProvider.Event metricsProvider, @StdString String key, @Cast({"bool"}) boolean value);
}
