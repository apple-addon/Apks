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
@Name({"AMSCore::Expected<AMSCore::AuthContext::CIP, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedAuthContextCIP extends NativeExpected<AuthContext.CIP> {
    public ExpectedAuthContextCIP(AuthContext.CIP cip) {
        allocate(cip);
    }

    @Name({"AMSCore::createSharedExpected<AMSCore::AuthContext::CIP, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) AuthContext.CIP cip);

    @Name({"AMSCore::createSharedExpectedError<AMSCore::AuthContext::CIP, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @ByVal
    @Name({"AMSCore::moveValue<AMSCore::AuthContext::CIP, AMSCore::Error>"})
    @Namespace("")
    public static native AuthContext.CIP takeValue(@ByRef(true) ExpectedAuthContextCIP expectedAuthContextCIP);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public AuthContext.CIP value() {
        return takeValue(this);
    }

    public ExpectedAuthContextCIP(Error error) {
        allocate(error);
    }
}
