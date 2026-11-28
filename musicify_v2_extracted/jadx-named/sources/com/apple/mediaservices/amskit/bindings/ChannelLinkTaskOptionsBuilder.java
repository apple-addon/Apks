package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import com.apple.mediaservices.amskit.network.FinanceRequestHandlerAdaptor;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByPtr;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"AMSCore::ChannelLinkTask::OptionsBuilder"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ChannelLinkTaskOptionsBuilder extends Pointer {
    static {
        Loader.load();
    }

    public ChannelLinkTaskOptionsBuilder(Pointer pointer) {
        super(pointer);
    }

    private native void allocate(@ByVal @Cast({"const AMSCore::IBundleInfo*"}) @SharedPtr BundleInfoWrapper bundleInfoWrapper, @ByVal @ByPtr @SharedPtr IBag iBag);

    private native void allocate(@ByRef(true) ChannelLinkTaskOptions channelLinkTaskOptions);

    @ByRef(true)
    public native ChannelLinkTaskOptions build();

    @ByRef
    public native ChannelLinkTaskOptionsBuilder withAccount(@ByVal @ByPtr @SharedPtr MediaAccountAdaptor mediaAccountAdaptor);

    @ByRef
    public native ChannelLinkTaskOptionsBuilder withAdditionalLinkingParameters(@ByVal AMSAnyMapImpl aMSAnyMapImpl);

    @ByRef
    public native ChannelLinkTaskOptionsBuilder withHandler(@ByVal @SharedPtr FinanceRequestHandlerAdaptor financeRequestHandlerAdaptor);

    @ByRef
    public native ChannelLinkTaskOptionsBuilder withLinkParams(@ByVal ChannelLinkParams channelLinkParams);

    @ByRef
    public native ChannelLinkTaskOptionsBuilder withMSISDN(@StdString String str);

    @ByRef
    public native ChannelLinkTaskOptionsBuilder withMSISDN(@StdString BytePointer bytePointer);

    @ByRef
    public native ChannelLinkTaskOptionsBuilder withMetricsOverlay(@ByVal AMSAnyMapImpl aMSAnyMapImpl);

    @ByRef
    public native ChannelLinkTaskOptionsBuilder withProductCode(@StdString String str);

    @ByRef
    public native ChannelLinkTaskOptionsBuilder withProductCode(@StdString BytePointer bytePointer);

    @ByRef
    public native ChannelLinkTaskOptionsBuilder withSupplementaryFields(@ByVal StringSet stringSet);

    public ChannelLinkTaskOptionsBuilder(@ByVal @Cast({"const AMSCore::IBundleInfo*"}) @SharedPtr BundleInfoWrapper bundleInfoWrapper, @ByVal @ByPtr @SharedPtr IBag iBag) {
        super((Pointer) null);
        allocate(bundleInfoWrapper, iBag);
    }

    public ChannelLinkTaskOptionsBuilder(@ByRef(true) ChannelLinkTaskOptions channelLinkTaskOptions) {
        super((Pointer) null);
        allocate(channelLinkTaskOptions);
    }
}
