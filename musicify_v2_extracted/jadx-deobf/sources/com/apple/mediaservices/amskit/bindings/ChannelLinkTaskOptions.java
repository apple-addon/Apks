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
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"AMSCore::ChannelLinkTask::Options"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ChannelLinkTaskOptions extends Pointer {
    static {
        Loader.load();
    }

    public ChannelLinkTaskOptions(Pointer pointer) {
        super(pointer);
    }

    private native void allocate(@ByVal @Cast({"const AMSCore::IBundleInfo*"}) @SharedPtr BundleInfoWrapper bundleInfoWrapper, @ByVal @ByPtr @SharedPtr IBag iBag);

    @ByVal
    @ByPtr
    @SharedPtr
    public native MediaAccountAdaptor getAccount();

    @ByRef
    @Const
    public native AMSAnyMapImpl getAdditionalLinkingParameters();

    @ByVal
    @ByPtr
    @SharedPtr
    public native IBag getBag();

    @ByVal
    @Cast({"const AMSCore::IBundleInfo*"})
    @SharedPtr
    public native BundleInfoWrapper getBundleInfo();

    @ByVal
    @SharedPtr
    public native FinanceRequestHandlerAdaptor getHandler();

    @ByRef
    @Const
    public native ChannelLinkParams getLinkParams();

    @ByRef
    @Const
    @OptionalStringAdapter
    public native String getMSISDN();

    @ByRef
    @Const
    public native AMSAnyMapImpl getMetricsOverlay();

    @StdString
    public native BytePointer getProductCode();

    @ByRef
    @Const
    public native StringSet getSupplementaryFields();

    public ChannelLinkTaskOptions(@ByVal @Cast({"const AMSCore::IBundleInfo*"}) @SharedPtr BundleInfoWrapper bundleInfoWrapper, @ByVal @ByPtr @SharedPtr IBag iBag) {
        super((Pointer) null);
        allocate(bundleInfoWrapper, iBag);
    }
}
