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
@Name({"AMSCore::Expected<std::shared_ptr<AMSCore::IBundleInfo>, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedBundleInfoWrapper extends NativeExpected<BundleInfoWrapper> {
    public ExpectedBundleInfoWrapper(BundleInfoWrapper bundleInfoWrapper) {
        allocate(bundleInfoWrapper);
    }

    private native void allocate();

    @Name({"AMSCore::createSharedExpected<std::shared_ptr<AMSCore::IBundleInfo>, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) @SharedPtr("AMSCore::IBundleInfo") BundleInfoWrapper bundleInfoWrapper);

    @Name({"AMSCore::createSharedExpectedError<std::shared_ptr<AMSCore::IBundleInfo>, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @ByVal
    @Namespace("")
    @SharedPtr("AMSCore::IBundleInfo")
    @Name({"AMSCore::moveValue<std::shared_ptr<AMSCore::IBundleInfo>, AMSCore::Error>"})
    public static native BundleInfoWrapper takeValue(@ByRef(true) ExpectedBundleInfoWrapper expectedBundleInfoWrapper);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public BundleInfoWrapper value() {
        return takeValue(this);
    }

    public ExpectedBundleInfoWrapper() {
        allocate();
    }

    public ExpectedBundleInfoWrapper(Error error) {
        allocate(error);
    }
}
