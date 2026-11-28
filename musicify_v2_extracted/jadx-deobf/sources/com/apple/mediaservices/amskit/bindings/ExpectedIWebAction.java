package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"AMSCore::Expected<std::shared_ptr<AMSCore::IWebAction>, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedIWebAction extends NativeExpected<IWebAction> {
    public ExpectedIWebAction(IWebAction iWebAction) {
        allocate(iWebAction);
    }

    private native void allocate();

    @Name({"AMSCore::createSharedExpectedError<std::shared_ptr<AMSCore::IWebAction>, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @Name({"AMSCore::createSharedExpected<std::shared_ptr<AMSCore::IWebAction>, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) @SharedPtr("AMSCore::IWebAction") IWebAction iWebAction);

    @ByVal
    @Namespace("")
    @SharedPtr("AMSCore::IWebAction")
    @Name({"AMSCore::moveValue<std::shared_ptr<AMSCore::IWebAction>, AMSCore::Error>"})
    public static native IWebAction takeValue(@ByRef(true) ExpectedIWebAction expectedIWebAction);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public IWebAction value() {
        return takeValue(this);
    }

    public ExpectedIWebAction() {
        allocate();
    }

    public ExpectedIWebAction(Error error) {
        allocate(error);
    }
}
