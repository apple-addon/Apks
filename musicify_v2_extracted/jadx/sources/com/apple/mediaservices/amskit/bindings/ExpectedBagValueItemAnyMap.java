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
@Name({"AMSCore::Expected<AMSCore::BagValue::Item<AMSCore::AnyMap>, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedBagValueItemAnyMap extends NativeExpected<BagValue.BagValueItemAnyMap> {
    public ExpectedBagValueItemAnyMap(BagValue.BagValueItemAnyMap bagValueItemAnyMap) {
        allocate(bagValueItemAnyMap);
    }

    @Name({"AMSCore::createSharedExpected<AMSCore::BagValue::Item<AMSCore::AnyMap>, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) BagValue.BagValueItemAnyMap bagValueItemAnyMap);

    @Name({"AMSCore::createSharedExpectedError<AMSCore::BagValue::Item<AMSCore::AnyMap>, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @ByVal
    @Name({"AMSCore::moveValue<AMSCore::BagValue::Item<AMSCore::AnyMap>, AMSCore::Error>"})
    @Namespace("")
    public static native BagValue.BagValueItemAnyMap takeValue(@ByRef(true) ExpectedBagValueItemAnyMap expectedBagValueItemAnyMap);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public BagValue.BagValueItemAnyMap value() {
        return takeValue(this);
    }

    public ExpectedBagValueItemAnyMap(Error error) {
        allocate(error);
    }
}
