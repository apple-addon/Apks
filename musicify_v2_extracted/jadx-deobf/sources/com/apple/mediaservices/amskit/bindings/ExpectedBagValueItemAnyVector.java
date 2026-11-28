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
@Name({"AMSCore::Expected<AMSCore::BagValue::Item<AMSCore::AnyVector>, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedBagValueItemAnyVector extends NativeExpected<BagValue.BagValueItemAnyVector> {
    public ExpectedBagValueItemAnyVector(BagValue.BagValueItemAnyVector bagValueItemAnyVector) {
        allocate(bagValueItemAnyVector);
    }

    @Name({"AMSCore::createSharedExpected<AMSCore::BagValue::Item<AMSCore::AnyVector>, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) BagValue.BagValueItemAnyVector bagValueItemAnyVector);

    @Name({"AMSCore::createSharedExpectedError<AMSCore::BagValue::Item<AMSCore::AnyVector>, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @ByVal
    @Name({"AMSCore::moveValue<AMSCore::BagValue::Item<AMSCore::AnyVector>, AMSCore::Error>"})
    @Namespace("")
    public static native BagValue.BagValueItemAnyVector takeValue(@ByRef(true) ExpectedBagValueItemAnyVector expectedBagValueItemAnyVector);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public BagValue.BagValueItemAnyVector value() {
        return takeValue(this);
    }

    public ExpectedBagValueItemAnyVector(Error error) {
        allocate(error);
    }
}
