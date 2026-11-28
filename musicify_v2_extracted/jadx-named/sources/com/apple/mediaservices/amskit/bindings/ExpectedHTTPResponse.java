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
@Name({"AMSCore::Expected<AMSCore::HTTPResponse, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedHTTPResponse extends NativeExpected<HTTPResponse> {
    public ExpectedHTTPResponse(HTTPResponse hTTPResponse) {
        allocate(hTTPResponse);
    }

    @Name({"AMSCore::createSharedExpectedError<AMSCore::HTTPResponse, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @Name({"AMSCore::createSharedExpected<AMSCore::HTTPResponse, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) HTTPResponse hTTPResponse);

    @ByVal
    @Name({"AMSCore::moveValue<AMSCore::HTTPResponse, AMSCore::Error>"})
    @Namespace("")
    public static native HTTPResponse takeValue(@ByRef(true) ExpectedHTTPResponse expectedHTTPResponse);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public HTTPResponse value() {
        return takeValue(this);
    }

    public ExpectedHTTPResponse(Error error) {
        allocate(error);
    }
}
