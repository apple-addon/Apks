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
@Name({"AMSCore::Expected<std::vector<std::string>, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedStringVector extends NativeExpected<StringVector> {
    public ExpectedStringVector(StringVector stringVector) {
        allocate(stringVector);
    }

    @Name({"AMSCore::createSharedExpectedError<std::vector<std::string>, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @Name({"AMSCore::createSharedExpected<std::vector<std::string>, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) StringVector stringVector);

    @ByVal
    @Name({"AMSCore::moveValue<std::vector<std::string>, AMSCore::Error>"})
    @Namespace("")
    public static native StringVector takeValue(@ByRef(true) ExpectedStringVector expectedStringVector);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public StringVector value() {
        return takeValue(this);
    }

    public ExpectedStringVector(Error error) {
        allocate(error);
    }
}
