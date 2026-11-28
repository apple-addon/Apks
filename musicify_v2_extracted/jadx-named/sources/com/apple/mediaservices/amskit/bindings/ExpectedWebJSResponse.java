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
@Name({"AMSCore::Expected<std::shared_ptr<AMSCore::WebJSResponse>, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedWebJSResponse extends NativeExpected<WebJSResponse> {
    public ExpectedWebJSResponse(WebJSResponse webJSResponse) {
        allocate(webJSResponse);
    }

    private native void allocate();

    @Name({"AMSCore::createSharedExpectedError<std::shared_ptr<AMSCore::WebJSResponse>, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @Name({"AMSCore::createSharedExpected<std::shared_ptr<AMSCore::WebJSResponse>, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) @SharedPtr("AMSCore::WebJSResponse") WebJSResponse webJSResponse);

    @ByVal
    @Namespace("")
    @SharedPtr("AMSCore::WebJSResponse")
    @Name({"AMSCore::moveValue<std::shared_ptr<AMSCore::WebJSResponse>, AMSCore::Error>"})
    public static native WebJSResponse takeValue(@ByRef(true) ExpectedWebJSResponse expectedWebJSResponse);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public WebJSResponse value() {
        return takeValue(this);
    }

    public ExpectedWebJSResponse() {
        allocate();
    }

    public ExpectedWebJSResponse(Error error) {
        allocate(error);
    }
}
