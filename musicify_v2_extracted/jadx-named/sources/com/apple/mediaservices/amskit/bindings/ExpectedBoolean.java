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
@Name({"AMSCore::Expected<bool, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedBoolean extends NativeExpected<Boolean> {
    public ExpectedBoolean(Boolean bool) {
        allocate(bool.booleanValue());
    }

    @Name({"AMSCore::createSharedExpectedError<bool, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @Name({"AMSCore::createSharedExpected<bool, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) boolean z10);

    @ByVal
    @Name({"AMSCore::moveValue<bool, AMSCore::Error>"})
    @Namespace("")
    public static native boolean takeValue(@ByRef(true) ExpectedBoolean expectedBoolean);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public Boolean value() {
        return Boolean.valueOf(takeValue(this));
    }

    public ExpectedBoolean(Error error) {
        allocate(error);
    }
}
