package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Name({"AMSCore::ChannelLinkTask::OptionsBuilder"})
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class ChannelLinkTaskOptionsBuilder extends org.bytedeco.javacpp.Pointer {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public ChannelLinkTaskOptionsBuilder(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::IBundleInfo*"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r2, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.ByPtr @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IBag r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2, r3)
            return
    }

    public ChannelLinkTaskOptionsBuilder(@org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptions r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2)
            return
    }

    public ChannelLinkTaskOptionsBuilder(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private native void allocate(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::IBundleInfo*"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r1, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.ByPtr @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IBag r2);

    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptions r1);

    @org.bytedeco.javacpp.annotation.ByRef(true)
    public native com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptions build();

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptionsBuilder withAccount(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.ByPtr @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptionsBuilder withAdditionalLinkingParameters(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptionsBuilder withHandler(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.network.FinanceRequestHandlerAdaptor r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptionsBuilder withLinkParams(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.ChannelLinkParams r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptionsBuilder withMSISDN(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptionsBuilder withMSISDN(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptionsBuilder withMetricsOverlay(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptionsBuilder withProductCode(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptionsBuilder withProductCode(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.ChannelLinkTaskOptionsBuilder withSupplementaryFields(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.StringSet r1);
}
