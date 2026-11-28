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
@Name({"AMSCore::Expected<std::uint32_t, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedInteger extends NativeExpected<Integer> {
    public ExpectedInteger(Integer num) {
        allocate(num.intValue());
    }

    @Name({"AMSCore::createSharedExpected<std::uint32_t, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) int i10);

    @Name({"AMSCore::createSharedExpectedError<std::uint32_t, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @ByVal
    @Name({"AMSCore::moveValue<std::uint32_t, AMSCore::Error>"})
    @Namespace("")
    public static native int takeValue(@ByRef(true) ExpectedInteger expectedInteger);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public Integer value() {
        return Integer.valueOf(takeValue(this));
    }

    public ExpectedInteger(Error error) {
        allocate(error);
    }
}
