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
@Name({"AMSCore::Expected<std::shared_ptr<const AMSCore::IdMS::StaticBag>, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedIdMSStaticBag extends NativeExpected<IdMSStaticBag> {
    public ExpectedIdMSStaticBag(IdMSStaticBag idMSStaticBag) {
        allocate(idMSStaticBag);
    }

    private native void allocate();

    @Name({"AMSCore::createSharedExpectedError<std::shared_ptr<const AMSCore::IdMS::StaticBag>, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @Name({"AMSCore::createSharedExpected<std::shared_ptr<const AMSCore::IdMS::StaticBag>, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) @SharedPtr("const AMSCore::IdMS::StaticBag") IdMSStaticBag idMSStaticBag);

    @ByVal
    @Namespace("")
    @SharedPtr("const AMSCore::IdMS::StaticBag")
    @Name({"AMSCore::moveValue<std::shared_ptr<const AMSCore::IdMS::StaticBag>, AMSCore::Error>"})
    public static native IdMSStaticBag takeValue(@ByRef(true) ExpectedIdMSStaticBag expectedIdMSStaticBag);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public IdMSStaticBag value() {
        return takeValue(this);
    }

    public ExpectedIdMSStaticBag() {
        allocate();
    }

    public ExpectedIdMSStaticBag(Error error) {
        allocate(error);
    }
}
