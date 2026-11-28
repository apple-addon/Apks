package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"AMSCore::Expected<AMSCore::AnyVector, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedAMSAnyVectorImpl extends NativeExpected<AMSAnyVectorImpl> {
    public ExpectedAMSAnyVectorImpl(AMSAnyVectorImpl aMSAnyVectorImpl) {
        allocate(aMSAnyVectorImpl);
    }

    @Name({"AMSCore::createSharedExpectedError<AMSCore::AnyVector, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @Name({"AMSCore::createSharedExpected<AMSCore::AnyVector, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) AMSAnyVectorImpl aMSAnyVectorImpl);

    @ByVal
    @Name({"AMSCore::moveValue<AMSCore::AnyVector, AMSCore::Error>"})
    @Namespace("")
    public static native AMSAnyVectorImpl takeValue(@ByRef(true) ExpectedAMSAnyVectorImpl expectedAMSAnyVectorImpl);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public AMSAnyVectorImpl value() {
        return takeValue(this);
    }

    public ExpectedAMSAnyVectorImpl(Error error) {
        allocate(error);
    }
}
