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
@Name({"AMSCore::Expected<std::uint8_t, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedByte extends NativeExpected<Byte> {
    public ExpectedByte(Byte b10) {
        allocate(b10.byteValue());
    }

    @Name({"AMSCore::createSharedExpected<std::uint8_t, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) byte b10);

    @Name({"AMSCore::createSharedExpectedError<std::uint8_t, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @ByVal
    @Name({"AMSCore::moveValue<std::uint8_t, AMSCore::Error>"})
    @Namespace("")
    public static native byte takeValue(@ByRef(true) ExpectedByte expectedByte);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public Byte value() {
        return Byte.valueOf(takeValue(this));
    }

    public ExpectedByte(Error error) {
        allocate(error);
    }
}
