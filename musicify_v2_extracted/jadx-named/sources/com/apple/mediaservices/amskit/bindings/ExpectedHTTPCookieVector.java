package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"AMSCore::Expected<std::vector<std::unique_ptr<AMSCore::HTTPCookie> >, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedHTTPCookieVector extends NativeExpected<HTTPCookieVector> {
    public ExpectedHTTPCookieVector(HTTPCookieVector hTTPCookieVector) {
        allocate(hTTPCookieVector);
    }

    @Name({"AMSCore::createSharedExpectedError<std::vector<std::unique_ptr<AMSCore::HTTPCookie> >, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @Name({"AMSCore::createSharedExpected<std::vector<std::unique_ptr<AMSCore::HTTPCookie> >, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) HTTPCookieVector hTTPCookieVector);

    @ByVal
    @Name({"AMSCore::moveValue<std::vector<std::unique_ptr<AMSCore::HTTPCookie> >, AMSCore::Error>"})
    @Namespace("")
    public static native HTTPCookieVector takeValue(@ByRef(true) ExpectedHTTPCookieVector expectedHTTPCookieVector);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public HTTPCookieVector value() {
        return takeValue(this);
    }

    public ExpectedHTTPCookieVector(Error error) {
        allocate(error);
    }
}
