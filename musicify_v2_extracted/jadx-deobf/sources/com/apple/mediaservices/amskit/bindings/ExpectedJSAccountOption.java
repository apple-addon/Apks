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
@Name({"AMSCore::Expected<AMSCore::JSAccountOption, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedJSAccountOption extends NativeExpected<JSAccountOption> {
    public ExpectedJSAccountOption(JSAccountOption jSAccountOption) {
        allocate(jSAccountOption);
    }

    @Name({"AMSCore::createSharedExpectedError<AMSCore::JSAccountOption, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @Name({"AMSCore::createSharedExpected<AMSCore::JSAccountOption, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) JSAccountOption jSAccountOption);

    @ByVal
    @Name({"AMSCore::moveValue<AMSCore::JSAccountOption, AMSCore::Error>"})
    @Namespace("")
    public static native JSAccountOption takeValue(@ByRef(true) ExpectedJSAccountOption expectedJSAccountOption);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public JSAccountOption value() {
        return takeValue(this);
    }

    public ExpectedJSAccountOption(Error error) {
        allocate(error);
    }
}
