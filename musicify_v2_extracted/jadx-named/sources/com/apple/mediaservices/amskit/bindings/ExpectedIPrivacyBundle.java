package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.bindings.privacy.IPrivacyBundle;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.UniquePtr;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"AMSCore::Expected<std::unique_ptr<AMSCore::IPrivacyBundle>, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedIPrivacyBundle extends NativeExpected<IPrivacyBundle> {
    public ExpectedIPrivacyBundle(IPrivacyBundle iPrivacyBundle) {
        allocate(iPrivacyBundle);
    }

    private native void allocate();

    @Name({"AMSCore::createSharedExpectedError<std::unique_ptr<AMSCore::IPrivacyBundle>, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @Name({"AMSCore::createSharedExpected<std::unique_ptr<AMSCore::IPrivacyBundle>, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) @UniquePtr("AMSCore::IPrivacyBundle") IPrivacyBundle iPrivacyBundle);

    @ByVal
    @Namespace("")
    @UniquePtr("AMSCore::IPrivacyBundle")
    @Name({"AMSCore::moveValue<std::unique_ptr<AMSCore::IPrivacyBundle>, AMSCore::Error>"})
    public static native IPrivacyBundle takeValue(@ByRef(true) ExpectedIPrivacyBundle expectedIPrivacyBundle);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public IPrivacyBundle value() {
        return takeValue(this);
    }

    public ExpectedIPrivacyBundle() {
        allocate();
    }

    public ExpectedIPrivacyBundle(Error error) {
        allocate(error);
    }
}
