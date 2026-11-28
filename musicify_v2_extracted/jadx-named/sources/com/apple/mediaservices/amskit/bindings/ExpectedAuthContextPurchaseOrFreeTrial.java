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
@Name({"AMSCore::Expected<AMSCore::AuthContext::PurchaseOrFreeTrial, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedAuthContextPurchaseOrFreeTrial extends NativeExpected<AuthContext.PurchaseOrFreeTrial> {
    public ExpectedAuthContextPurchaseOrFreeTrial(AuthContext.PurchaseOrFreeTrial purchaseOrFreeTrial) {
        allocate(purchaseOrFreeTrial);
    }

    @Name({"AMSCore::createSharedExpected<AMSCore::AuthContext::PurchaseOrFreeTrial, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) AuthContext.PurchaseOrFreeTrial purchaseOrFreeTrial);

    @Name({"AMSCore::createSharedExpectedError<AMSCore::AuthContext::PurchaseOrFreeTrial, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @ByVal
    @Name({"AMSCore::moveValue<AMSCore::AuthContext::PurchaseOrFreeTrial, AMSCore::Error>"})
    @Namespace("")
    public static native AuthContext.PurchaseOrFreeTrial takeValue(@ByRef(true) ExpectedAuthContextPurchaseOrFreeTrial expectedAuthContextPurchaseOrFreeTrial);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public AuthContext.PurchaseOrFreeTrial value() {
        return takeValue(this);
    }

    public ExpectedAuthContextPurchaseOrFreeTrial(Error error) {
        allocate(error);
    }
}
