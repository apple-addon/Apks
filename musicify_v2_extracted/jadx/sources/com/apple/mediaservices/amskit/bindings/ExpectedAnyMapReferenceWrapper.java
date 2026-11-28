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
@Name({"AMSCore::Expected<std::reference_wrapper<const AMSCore::AnyMap>, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedAnyMapReferenceWrapper extends NativeExpected<AnyMapReferenceWrapper> {
    public ExpectedAnyMapReferenceWrapper(AnyMapReferenceWrapper anyMapReferenceWrapper) {
        allocate(anyMapReferenceWrapper);
    }

    @Name({"AMSCore::createSharedExpected<std::reference_wrapper<const AMSCore::AnyMap>, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) AnyMapReferenceWrapper anyMapReferenceWrapper);

    @Name({"AMSCore::createSharedExpectedError<std::reference_wrapper<const AMSCore::AnyMap>, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @ByVal
    @Name({"AMSCore::moveValue<std::reference_wrapper<const AMSCore::AnyMap>, AMSCore::Error>"})
    @Namespace("")
    public static native AnyMapReferenceWrapper takeValue(@ByRef(true) ExpectedAnyMapReferenceWrapper expectedAnyMapReferenceWrapper);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public AnyMapReferenceWrapper value() {
        return takeValue(this);
    }

    public ExpectedAnyMapReferenceWrapper(Error error) {
        allocate(error);
    }
}
