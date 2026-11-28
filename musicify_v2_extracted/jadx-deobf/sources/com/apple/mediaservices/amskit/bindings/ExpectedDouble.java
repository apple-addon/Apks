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
@Name({"AMSCore::Expected<double, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedDouble extends NativeExpected<Double> {
    public ExpectedDouble(Double d10) {
        allocate(d10.doubleValue());
    }

    @Name({"AMSCore::createSharedExpected<double, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) double d10);

    @Name({"AMSCore::createSharedExpectedError<double, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @ByVal
    @Name({"AMSCore::moveValue<double, AMSCore::Error>"})
    @Namespace("")
    public static native double takeValue(@ByRef(true) ExpectedDouble expectedDouble);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public Double value() {
        return Double.valueOf(takeValue(this));
    }

    public ExpectedDouble(Error error) {
        allocate(error);
    }
}
