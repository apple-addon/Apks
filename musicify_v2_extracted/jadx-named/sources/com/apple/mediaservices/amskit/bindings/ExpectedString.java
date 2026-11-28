package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"AMSCore::Expected<std::string, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedString extends NativeExpected<String> {
    public ExpectedString(String str) {
        allocate(str);
    }

    @Name({"AMSCore::createSharedExpectedError<std::string, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @Name({"AMSCore::createSharedExpected<std::string, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) @StdString String str);

    @ByVal
    @Namespace("")
    @Name({"AMSCore::moveValue<std::string, AMSCore::Error>"})
    @StdString
    public static native String takeValue(@ByRef(true) ExpectedString expectedString);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public String value() {
        return takeValue(this);
    }

    public ExpectedString(Error error) {
        allocate(error);
    }
}
