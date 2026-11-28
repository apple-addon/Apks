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
@Name({"AMSCore::Expected<AMSCore::AuthenticateResult, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedAuthenticateResult extends NativeExpected<AuthenticateResult> {
    public ExpectedAuthenticateResult(AuthenticateResult authenticateResult) {
        allocate(authenticateResult);
    }

    @Name({"AMSCore::createSharedExpected<AMSCore::AuthenticateResult, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) AuthenticateResult authenticateResult);

    @Name({"AMSCore::createSharedExpectedError<AMSCore::AuthenticateResult, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @ByVal
    @Name({"AMSCore::moveValue<AMSCore::AuthenticateResult, AMSCore::Error>"})
    @Namespace("")
    public static native AuthenticateResult takeValue(@ByRef(true) ExpectedAuthenticateResult expectedAuthenticateResult);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public AuthenticateResult value() {
        return takeValue(this);
    }

    public ExpectedAuthenticateResult(Error error) {
        allocate(error);
    }
}
