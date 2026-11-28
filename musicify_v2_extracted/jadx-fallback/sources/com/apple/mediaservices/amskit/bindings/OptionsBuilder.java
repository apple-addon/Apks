package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore::CampaignAttributionTask")
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class OptionsBuilder extends org.bytedeco.javacpp.Pointer {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public OptionsBuilder(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.AMSURL r2, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.ByPtr @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r3, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.BagService r4) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2, r3, r4)
            return
    }

    public OptionsBuilder(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.AMSURL r2, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.ByPtr @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r3, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.BagService r4, @org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r5) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2, r3, r4, r5)
            return
    }

    public OptionsBuilder(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Options r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2)
            return
    }

    public OptionsBuilder(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private native void allocate(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.AMSURL r1, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.ByPtr @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r2, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.BagService r3);

    private native void allocate(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.AMSURL r1, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.ByPtr @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r2, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.BagService r3, @org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r4);

    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Options r1);

    @org.bytedeco.javacpp.annotation.ByRef(true)
    public native com.apple.mediaservices.amskit.bindings.Options build();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.mediaservices.amskit.bindings.Options peek();

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.OptionsBuilder withHandler(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.network.IHandlerAdaptor r1);
}
