package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Name({"AMSCore::AgeGroupContentPolicyTask::Options"})
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class AgeGroupContentPolicyTaskOptions extends org.bytedeco.javacpp.Pointer {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public AgeGroupContentPolicyTaskOptions(@org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.AgeGroupContentPolicyTaskOptions r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2)
            return
    }

    public AgeGroupContentPolicyTaskOptions(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.AgeGroupContentPolicyTaskOptions r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.SharedPtr
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.ByPtr
    public native com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor getAccount();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.mediaservices.amskit.bindings.BagService getBagService();

    @org.bytedeco.javacpp.annotation.Cast({"AMSCore::AgeGroupContentPolicyMediaType"})
    public native byte getMediaType();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator ="})
    public native com.apple.mediaservices.amskit.bindings.AgeGroupContentPolicyTaskOptions put(@org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.AgeGroupContentPolicyTaskOptions r1);
}
