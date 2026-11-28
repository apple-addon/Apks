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
@Name({"AMSCore::Expected<AMSCore::INativeAnisetteProvider::OTPResponse, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedOTPResponse extends NativeExpected<INativeAnisetteProvider.OTPResponse> {
    public ExpectedOTPResponse(INativeAnisetteProvider.OTPResponse oTPResponse) {
        allocate(oTPResponse);
    }

    @Name({"AMSCore::createSharedExpectedError<AMSCore::INativeAnisetteProvider::OTPResponse, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @Name({"AMSCore::createSharedExpected<AMSCore::INativeAnisetteProvider::OTPResponse, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) INativeAnisetteProvider.OTPResponse oTPResponse);

    @ByVal
    @Name({"AMSCore::moveValue<AMSCore::INativeAnisetteProvider::OTPResponse, AMSCore::Error>"})
    @Namespace("")
    public static native INativeAnisetteProvider.OTPResponse takeValue(@ByRef(true) ExpectedOTPResponse expectedOTPResponse);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public INativeAnisetteProvider.OTPResponse value() {
        return takeValue(this);
    }

    public ExpectedOTPResponse(Error error) {
        allocate(error);
    }
}
