package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.datastorage.AMSAnyImpl;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"AMSCore::Expected<AMSCore::Any, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedAMSAnyImpl extends NativeExpected<AMSAnyImpl> {
    public ExpectedAMSAnyImpl(AMSAnyImpl aMSAnyImpl) {
        allocate(aMSAnyImpl);
    }

    @Name({"AMSCore::createSharedExpectedError<AMSCore::Any, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @Name({"AMSCore::createSharedExpected<AMSCore::Any, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) AMSAnyImpl aMSAnyImpl);

    @ByVal
    @Name({"AMSCore::moveValue<AMSCore::Any, AMSCore::Error>"})
    @Namespace("")
    public static native AMSAnyImpl takeValue(@ByRef(true) ExpectedAMSAnyImpl expectedAMSAnyImpl);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public AMSAnyImpl value() {
        return takeValue(this);
    }

    public ExpectedAMSAnyImpl(Error error) {
        allocate(error);
    }
}
