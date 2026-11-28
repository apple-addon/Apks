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
@Name({"AMSCore::Expected<AMSCore::EncodeHTTPRequestTask::OptionsBuilder, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedEncodeHTTPRequestTaskOptionsBuilder extends NativeExpected<EncodeHTTPRequestTaskOptionsBuilder> {
    public ExpectedEncodeHTTPRequestTaskOptionsBuilder(EncodeHTTPRequestTaskOptionsBuilder encodeHTTPRequestTaskOptionsBuilder) {
        allocate(encodeHTTPRequestTaskOptionsBuilder);
    }

    @Name({"AMSCore::createSharedExpected<AMSCore::EncodeHTTPRequestTask::OptionsBuilder, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) EncodeHTTPRequestTaskOptionsBuilder encodeHTTPRequestTaskOptionsBuilder);

    @Name({"AMSCore::createSharedExpectedError<AMSCore::EncodeHTTPRequestTask::OptionsBuilder, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @ByVal
    @Name({"AMSCore::moveValue<AMSCore::EncodeHTTPRequestTask::OptionsBuilder, AMSCore::Error>"})
    @Namespace("")
    public static native EncodeHTTPRequestTaskOptionsBuilder takeValue(@ByRef(true) ExpectedEncodeHTTPRequestTaskOptionsBuilder expectedEncodeHTTPRequestTaskOptionsBuilder);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public EncodeHTTPRequestTaskOptionsBuilder value() {
        return takeValue(this);
    }

    public ExpectedEncodeHTTPRequestTaskOptionsBuilder(Error error) {
        allocate(error);
    }
}
