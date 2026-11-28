package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"AMSCore::Expected<std::shared_ptr<AMSCore::IMetricsProvider>, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedIMetricsProvider extends NativeExpected<IMetricsProvider> {
    public ExpectedIMetricsProvider(IMetricsProvider iMetricsProvider) {
        allocate(iMetricsProvider);
    }

    private native void allocate();

    @Name({"AMSCore::createSharedExpectedError<std::shared_ptr<AMSCore::IMetricsProvider>, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @Name({"AMSCore::createSharedExpected<std::shared_ptr<AMSCore::IMetricsProvider>, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) @SharedPtr("AMSCore::IMetricsProvider") IMetricsProvider iMetricsProvider);

    @ByVal
    @Namespace("")
    @SharedPtr("AMSCore::IMetricsProvider")
    @Name({"AMSCore::moveValue<std::shared_ptr<AMSCore::IMetricsProvider>, AMSCore::Error>"})
    public static native IMetricsProvider takeValue(@ByRef(true) ExpectedIMetricsProvider expectedIMetricsProvider);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public IMetricsProvider value() {
        return takeValue(this);
    }

    public ExpectedIMetricsProvider() {
        allocate();
    }

    public ExpectedIMetricsProvider(Error error) {
        allocate(error);
    }
}
