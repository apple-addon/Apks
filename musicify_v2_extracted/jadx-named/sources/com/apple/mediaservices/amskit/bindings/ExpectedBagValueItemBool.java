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
@Name({"AMSCore::Expected<AMSCore::BagValue::Item<bool>, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedBagValueItemBool extends NativeExpected<BagValue.BagValueItemBool> {
    public ExpectedBagValueItemBool(BagValue.BagValueItemBool bagValueItemBool) {
        allocate(bagValueItemBool);
    }

    @Name({"AMSCore::createSharedExpected<AMSCore::BagValue::Item<bool>, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) BagValue.BagValueItemBool bagValueItemBool);

    @Name({"AMSCore::createSharedExpectedError<AMSCore::BagValue::Item<bool>, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @ByVal
    @Name({"AMSCore::moveValue<AMSCore::BagValue::Item<bool>, AMSCore::Error>"})
    @Namespace("")
    public static native BagValue.BagValueItemBool takeValue(@ByRef(true) ExpectedBagValueItemBool expectedBagValueItemBool);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public BagValue.BagValueItemBool value() {
        return takeValue(this);
    }

    public ExpectedBagValueItemBool(Error error) {
        allocate(error);
    }
}
