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
@Name({"AMSCore::Expected<AMSCore::DataBuffer, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedDataBuffer extends NativeExpected<DataBuffer> {
    public ExpectedDataBuffer(DataBuffer dataBuffer) {
        allocate(dataBuffer);
    }

    @Name({"AMSCore::createSharedExpected<AMSCore::DataBuffer, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) DataBuffer dataBuffer);

    @Name({"AMSCore::createSharedExpectedError<AMSCore::DataBuffer, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @ByVal
    @Name({"AMSCore::moveValue<AMSCore::DataBuffer, AMSCore::Error>"})
    @Namespace("")
    public static native DataBuffer takeValue(@ByRef(true) ExpectedDataBuffer expectedDataBuffer);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public DataBuffer value() {
        return takeValue(this);
    }

    public ExpectedDataBuffer(Error error) {
        allocate(error);
    }
}
