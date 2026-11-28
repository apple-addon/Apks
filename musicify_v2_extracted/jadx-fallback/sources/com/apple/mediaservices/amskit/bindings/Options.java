package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore::CampaignAttributionTask")
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class Options extends org.bytedeco.javacpp.Pointer {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public Options(@org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.Options r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2)
            return
    }

    public Options(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.Options r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.ByPtr
    @org.bytedeco.javacpp.annotation.SharedPtr
    public native com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor getAccount();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.mediaservices.amskit.bindings.BagService getBagService();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.SharedPtr
    public native com.apple.mediaservices.amskit.network.IHandlerAdaptor getHandler();

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    public native boolean getIgnoreMarketing();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.mediaservices.amskit.bindings.AMSURL getURL();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator ="})
    public native com.apple.mediaservices.amskit.bindings.Options put(@org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.Options r1);
}
