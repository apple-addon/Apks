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
@Name({"AMSCore::Expected<AMSCore::TimePoint, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedTimePoint extends NativeExpected<Chrono.TimePoint> {
    public ExpectedTimePoint(Chrono.TimePoint timePoint) {
        allocate(timePoint);
    }

    @Name({"AMSCore::createSharedExpected<AMSCore::TimePoint, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Chrono.TimePoint timePoint);

    @Name({"AMSCore::createSharedExpectedError<AMSCore::TimePoint, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @ByVal
    @Name({"AMSCore::moveValue<AMSCore::TimePoint, AMSCore::Error>"})
    @Namespace("")
    public static native Chrono.TimePoint takeValue(@ByRef(true) ExpectedTimePoint expectedTimePoint);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public Chrono.TimePoint value() {
        return takeValue(this);
    }

    public ExpectedTimePoint(Error error) {
        allocate(error);
    }
}
