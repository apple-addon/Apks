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
@Name({"AMSCore::Expected<AMSCore::INativeAnisetteProvider::SyncResponse, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedSyncResponse extends NativeExpected<INativeAnisetteProvider.SyncResponse> {
    public ExpectedSyncResponse(INativeAnisetteProvider.SyncResponse syncResponse) {
        allocate(syncResponse);
    }

    @Name({"AMSCore::createSharedExpectedError<AMSCore::INativeAnisetteProvider::SyncResponse, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @Name({"AMSCore::createSharedExpected<AMSCore::INativeAnisetteProvider::SyncResponse, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) INativeAnisetteProvider.SyncResponse syncResponse);

    @ByVal
    @Name({"AMSCore::moveValue<AMSCore::INativeAnisetteProvider::SyncResponse, AMSCore::Error>"})
    @Namespace("")
    public static native INativeAnisetteProvider.SyncResponse takeValue(@ByRef(true) ExpectedSyncResponse expectedSyncResponse);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public INativeAnisetteProvider.SyncResponse value() {
        return takeValue(this);
    }

    public ExpectedSyncResponse(Error error) {
        allocate(error);
    }
}
