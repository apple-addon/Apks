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
@Name({"AMSCore::Expected<AMSCore::PurchaseTask::Result, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedPurchaseTaskResult extends NativeExpected<PurchaseTaskResult> {
    public ExpectedPurchaseTaskResult(PurchaseTaskResult purchaseTaskResult) {
        allocate(purchaseTaskResult);
    }

    @Name({"AMSCore::createSharedExpectedError<AMSCore::PurchaseTask::Result, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @Name({"AMSCore::createSharedExpected<AMSCore::PurchaseTask::Result, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) PurchaseTaskResult purchaseTaskResult);

    @ByVal
    @Name({"AMSCore::moveValue<AMSCore::PurchaseTask::Result, AMSCore::Error>"})
    @Namespace("")
    public static native PurchaseTaskResult takeValue(@ByRef(true) ExpectedPurchaseTaskResult expectedPurchaseTaskResult);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public PurchaseTaskResult value() {
        return takeValue(this);
    }

    public ExpectedPurchaseTaskResult(Error error) {
        allocate(error);
    }
}
