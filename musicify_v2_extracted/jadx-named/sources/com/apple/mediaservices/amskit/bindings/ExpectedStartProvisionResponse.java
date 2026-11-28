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
@Name({"AMSCore::Expected<AMSCore::INativeAnisetteProvider::StartProvisionResponse, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedStartProvisionResponse extends NativeExpected<INativeAnisetteProvider.StartProvisionResponse> {
    public ExpectedStartProvisionResponse(INativeAnisetteProvider.StartProvisionResponse startProvisionResponse) {
        allocate(startProvisionResponse);
    }

    @Name({"AMSCore::createSharedExpectedError<AMSCore::INativeAnisetteProvider::StartProvisionResponse, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @Name({"AMSCore::createSharedExpected<AMSCore::INativeAnisetteProvider::StartProvisionResponse, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) INativeAnisetteProvider.StartProvisionResponse startProvisionResponse);

    @ByVal
    @Name({"AMSCore::moveValue<AMSCore::INativeAnisetteProvider::StartProvisionResponse, AMSCore::Error>"})
    @Namespace("")
    public static native INativeAnisetteProvider.StartProvisionResponse takeValue(@ByRef(true) ExpectedStartProvisionResponse expectedStartProvisionResponse);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public INativeAnisetteProvider.StartProvisionResponse value() {
        return takeValue(this);
    }

    public ExpectedStartProvisionResponse(Error error) {
        allocate(error);
    }
}
