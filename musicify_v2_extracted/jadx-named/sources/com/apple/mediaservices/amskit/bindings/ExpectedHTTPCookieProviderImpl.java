package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderImpl;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"AMSCore::Expected<std::shared_ptr<AMSCore::IHTTPCookieProvider>, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedHTTPCookieProviderImpl extends NativeExpected<HTTPCookieProviderImpl> {
    public ExpectedHTTPCookieProviderImpl(HTTPCookieProviderImpl hTTPCookieProviderImpl) {
        allocate(hTTPCookieProviderImpl);
    }

    private native void allocate();

    @Name({"AMSCore::createSharedExpectedError<std::shared_ptr<AMSCore::IHTTPCookieProvider>, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @Name({"AMSCore::createSharedExpected<std::shared_ptr<AMSCore::IHTTPCookieProvider>, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) @SharedPtr("AMSCore::IHTTPCookieProvider") HTTPCookieProviderImpl hTTPCookieProviderImpl);

    @ByVal
    @Namespace("")
    @SharedPtr("AMSCore::IHTTPCookieProvider")
    @Name({"AMSCore::moveValue<std::shared_ptr<AMSCore::IHTTPCookieProvider>, AMSCore::Error>"})
    public static native HTTPCookieProviderImpl takeValue(@ByRef(true) ExpectedHTTPCookieProviderImpl expectedHTTPCookieProviderImpl);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public HTTPCookieProviderImpl value() {
        return takeValue(this);
    }

    public ExpectedHTTPCookieProviderImpl() {
        allocate();
    }

    public ExpectedHTTPCookieProviderImpl(Error error) {
        allocate(error);
    }
}
