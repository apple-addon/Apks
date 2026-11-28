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
@Name({"AMSCore::Expected<AMSCore::EncodeHTTPRequestTask::Result, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedEncodeHttpRequestResult extends NativeExpected<EncodeHttpRequestBindings.Result> {
    public ExpectedEncodeHttpRequestResult(EncodeHttpRequestBindings.Result result) {
        allocate(result);
    }

    @Name({"AMSCore::createSharedExpected<AMSCore::EncodeHTTPRequestTask::Result, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) EncodeHttpRequestBindings.Result result);

    @Name({"AMSCore::createSharedExpectedError<AMSCore::EncodeHTTPRequestTask::Result, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @ByVal
    @Name({"AMSCore::moveValue<AMSCore::EncodeHTTPRequestTask::Result, AMSCore::Error>"})
    @Namespace("")
    public static native EncodeHttpRequestBindings.Result takeValue(@ByRef(true) ExpectedEncodeHttpRequestResult expectedEncodeHttpRequestResult);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public EncodeHttpRequestBindings.Result value() {
        return takeValue(this);
    }

    public ExpectedEncodeHttpRequestResult(Error error) {
        allocate(error);
    }
}
