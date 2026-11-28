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
@Name({"AMSCore::Expected<AMSCore::LoadURLMetricsEventConfig, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedLoadURLMetricsEventConfig extends NativeExpected<LoadURLMetricsEventConfig> {
    public ExpectedLoadURLMetricsEventConfig(LoadURLMetricsEventConfig loadURLMetricsEventConfig) {
        allocate(loadURLMetricsEventConfig);
    }

    @Name({"AMSCore::createSharedExpectedError<AMSCore::LoadURLMetricsEventConfig, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @Name({"AMSCore::createSharedExpected<AMSCore::LoadURLMetricsEventConfig, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) LoadURLMetricsEventConfig loadURLMetricsEventConfig);

    @ByVal
    @Name({"AMSCore::moveValue<AMSCore::LoadURLMetricsEventConfig, AMSCore::Error>"})
    @Namespace("")
    public static native LoadURLMetricsEventConfig takeValue(@ByRef(true) ExpectedLoadURLMetricsEventConfig expectedLoadURLMetricsEventConfig);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public LoadURLMetricsEventConfig value() {
        return takeValue(this);
    }

    public ExpectedLoadURLMetricsEventConfig(Error error) {
        allocate(error);
    }
}
