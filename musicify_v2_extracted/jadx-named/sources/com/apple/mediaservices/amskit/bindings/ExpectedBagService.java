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
@Name({"AMSCore::Expected<AMSCore::BagService, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedBagService extends NativeExpected<BagService> {
    public ExpectedBagService(BagService bagService) {
        allocate(bagService);
    }

    @Name({"AMSCore::createSharedExpected<AMSCore::BagService, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) BagService bagService);

    @Name({"AMSCore::createSharedExpectedError<AMSCore::BagService, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @ByVal
    @Name({"AMSCore::moveValue<AMSCore::BagService, AMSCore::Error>"})
    @Namespace("")
    public static native BagService takeValue(@ByRef(true) ExpectedBagService expectedBagService);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public BagService value() {
        return takeValue(this);
    }

    public ExpectedBagService(Error error) {
        allocate(error);
    }
}
