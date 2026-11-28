package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Name({"AMSCore::ChannelLinkTask::Options"})
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class ChannelLinkTaskOptions extends org.bytedeco.javacpp.Pointer {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public ChannelLinkTaskOptions(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::IBundleInfo*"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r2, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.ByPtr @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IBag r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2, r3)
            return
    }

    public ChannelLinkTaskOptions(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private native void allocate(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::IBundleInfo*"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r1, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.ByPtr @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IBag r2);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.ByPtr
    @org.bytedeco.javacpp.annotation.SharedPtr
    public native com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor getAccount();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl getAdditionalLinkingParameters();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.ByPtr
    @org.bytedeco.javacpp.annotation.SharedPtr
    public native com.apple.mediaservices.amskit.bindings.IBag getBag();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::IBundleInfo*"})
    @org.bytedeco.javacpp.annotation.SharedPtr
    public native com.apple.mediaservices.amskit.bindings.BundleInfoWrapper getBundleInfo();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.SharedPtr
    public native com.apple.mediaservices.amskit.network.FinanceRequestHandlerAdaptor getHandler();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.mediaservices.amskit.bindings.ChannelLinkParams getLinkParams();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter
    public native java.lang.String getMSISDN();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl getMetricsOverlay();

    @org.bytedeco.javacpp.annotation.StdString
    public native org.bytedeco.javacpp.BytePointer getProductCode();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.mediaservices.amskit.bindings.StringSet getSupplementaryFields();
}
