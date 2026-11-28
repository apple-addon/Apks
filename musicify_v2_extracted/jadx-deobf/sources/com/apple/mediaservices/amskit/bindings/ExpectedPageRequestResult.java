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
@Name({"AMSCore::Expected<AMSCore::PageRequestResult, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedPageRequestResult extends NativeExpected<PageRequestResult> {
    public ExpectedPageRequestResult(PageRequestResult pageRequestResult) {
        allocate(pageRequestResult);
    }

    @Name({"AMSCore::createSharedExpectedError<AMSCore::PageRequestResult, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @Name({"AMSCore::createSharedExpected<AMSCore::PageRequestResult, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) PageRequestResult pageRequestResult);

    @ByVal
    @Name({"AMSCore::moveValue<AMSCore::PageRequestResult, AMSCore::Error>"})
    @Namespace("")
    public static native PageRequestResult takeValue(@ByRef(true) ExpectedPageRequestResult expectedPageRequestResult);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public PageRequestResult value() {
        return takeValue(this);
    }

    public ExpectedPageRequestResult(Error error) {
        allocate(error);
    }
}
