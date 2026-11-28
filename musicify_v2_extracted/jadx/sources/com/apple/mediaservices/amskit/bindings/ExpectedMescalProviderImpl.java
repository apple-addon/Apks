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
@Name({"AMSCore::Expected<std::shared_ptr<AMSCore::IMescalProvider>, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedMescalProviderImpl extends NativeExpected<MescalProviderImpl> {
    public ExpectedMescalProviderImpl(MescalProviderImpl mescalProviderImpl) {
        allocate(mescalProviderImpl);
    }

    private native void allocate();

    @Name({"AMSCore::createSharedExpectedError<std::shared_ptr<AMSCore::IMescalProvider>, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @Name({"AMSCore::createSharedExpected<std::shared_ptr<AMSCore::IMescalProvider>, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) @SharedPtr("AMSCore::IMescalProvider") MescalProviderImpl mescalProviderImpl);

    @ByVal
    @Namespace("")
    @SharedPtr("AMSCore::IMescalProvider")
    @Name({"AMSCore::moveValue<std::shared_ptr<AMSCore::IMescalProvider>, AMSCore::Error>"})
    public static native MescalProviderImpl takeValue(@ByRef(true) ExpectedMescalProviderImpl expectedMescalProviderImpl);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public MescalProviderImpl value() {
        return takeValue(this);
    }

    public ExpectedMescalProviderImpl() {
        allocate();
    }

    public ExpectedMescalProviderImpl(Error error) {
        allocate(error);
    }
}
