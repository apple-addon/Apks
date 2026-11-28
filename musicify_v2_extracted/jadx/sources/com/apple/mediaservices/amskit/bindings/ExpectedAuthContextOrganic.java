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
@Name({"AMSCore::Expected<AMSCore::AuthContext::Organic, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedAuthContextOrganic extends NativeExpected<AuthContext.Organic> {
    public ExpectedAuthContextOrganic(AuthContext.Organic organic) {
        allocate(organic);
    }

    @Name({"AMSCore::createSharedExpected<AMSCore::AuthContext::Organic, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) AuthContext.Organic organic);

    @Name({"AMSCore::createSharedExpectedError<AMSCore::AuthContext::Organic, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @ByVal
    @Name({"AMSCore::moveValue<AMSCore::AuthContext::Organic, AMSCore::Error>"})
    @Namespace("")
    public static native AuthContext.Organic takeValue(@ByRef(true) ExpectedAuthContextOrganic expectedAuthContextOrganic);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public AuthContext.Organic value() {
        return takeValue(this);
    }

    public ExpectedAuthContextOrganic(Error error) {
        allocate(error);
    }
}
