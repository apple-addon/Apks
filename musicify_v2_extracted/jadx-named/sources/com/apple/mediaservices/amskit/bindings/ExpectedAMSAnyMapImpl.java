package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"AMSCore::Expected<AMSCore::AnyMap, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedAMSAnyMapImpl extends NativeExpected<AMSAnyMapImpl> {
    public ExpectedAMSAnyMapImpl(AMSAnyMapImpl aMSAnyMapImpl) {
        allocate(aMSAnyMapImpl);
    }

    @Name({"AMSCore::createSharedExpectedError<AMSCore::AnyMap, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @Name({"AMSCore::createSharedExpected<AMSCore::AnyMap, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) AMSAnyMapImpl aMSAnyMapImpl);

    @ByVal
    @Name({"AMSCore::moveValue<AMSCore::AnyMap, AMSCore::Error>"})
    @Namespace("")
    public static native AMSAnyMapImpl takeValue(@ByRef(true) ExpectedAMSAnyMapImpl expectedAMSAnyMapImpl);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public AMSAnyMapImpl value() {
        return takeValue(this);
    }

    public ExpectedAMSAnyMapImpl(Error error) {
        allocate(error);
    }
}
