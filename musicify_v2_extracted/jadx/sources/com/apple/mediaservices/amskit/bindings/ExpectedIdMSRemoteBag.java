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
@Name({"AMSCore::Expected<std::shared_ptr<const AMSCore::IdMS::RemoteBag>, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedIdMSRemoteBag extends NativeExpected<IdMSRemoteBag> {
    public ExpectedIdMSRemoteBag(IdMSRemoteBag idMSRemoteBag) {
        allocate(idMSRemoteBag);
    }

    private native void allocate();

    @Name({"AMSCore::createSharedExpectedError<std::shared_ptr<const AMSCore::IdMS::RemoteBag>, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @Name({"AMSCore::createSharedExpected<std::shared_ptr<const AMSCore::IdMS::RemoteBag>, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) @SharedPtr("const AMSCore::IdMS::RemoteBag") IdMSRemoteBag idMSRemoteBag);

    @ByVal
    @Namespace("")
    @SharedPtr("const AMSCore::IdMS::RemoteBag")
    @Name({"AMSCore::moveValue<std::shared_ptr<const AMSCore::IdMS::RemoteBag>, AMSCore::Error>"})
    public static native IdMSRemoteBag takeValue(@ByRef(true) ExpectedIdMSRemoteBag expectedIdMSRemoteBag);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public IdMSRemoteBag value() {
        return takeValue(this);
    }

    public ExpectedIdMSRemoteBag() {
        allocate();
    }

    public ExpectedIdMSRemoteBag(Error error) {
        allocate(error);
    }
}
