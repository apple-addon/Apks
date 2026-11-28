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
@Name({"AMSCore::Expected<std::vector<std::unique_ptr<AMSCore::IMediaAccount> >, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedIMediaAccountVector extends NativeExpected<IMediaAccountVector> {
    public ExpectedIMediaAccountVector(IMediaAccountVector iMediaAccountVector) {
        allocate(iMediaAccountVector);
    }

    @Name({"AMSCore::createSharedExpectedError<std::vector<std::unique_ptr<AMSCore::IMediaAccount> >, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @Name({"AMSCore::createSharedExpected<std::vector<std::unique_ptr<AMSCore::IMediaAccount> >, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) IMediaAccountVector iMediaAccountVector);

    @ByVal
    @Name({"AMSCore::moveValue<std::vector<std::unique_ptr<AMSCore::IMediaAccount> >, AMSCore::Error>"})
    @Namespace("")
    public static native IMediaAccountVector takeValue(@ByRef(true) ExpectedIMediaAccountVector expectedIMediaAccountVector);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public IMediaAccountVector value() {
        return takeValue(this);
    }

    public ExpectedIMediaAccountVector(Error error) {
        allocate(error);
    }
}
