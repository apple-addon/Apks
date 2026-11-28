package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Name({"AMSCore::PurchaseTask::Options"})
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class PurchaseTaskOptions extends org.bytedeco.javacpp.Pointer {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public PurchaseTaskOptions(@org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.PurchaseTaskOptions r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2)
            return
    }

    @org.bytedeco.javacpp.annotation.NoException(true)
    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.PurchaseTaskOptions r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.ByPtr
    @org.bytedeco.javacpp.annotation.SharedPtr
    public native com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor getAccount();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap getAdditionalHTTPHeaders();

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl getAdditionalMetricFields();

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.BagService getBagService();

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl getBuyParams();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Cast({"AMSCore::IData::Encoding"})
    public native byte getEncoding();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.SharedPtr
    public native com.apple.mediaservices.amskit.purchase.PurchaseHandlerAdaptor getHandler();

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    public native boolean getIsRedownload();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter
    public native java.lang.String getStorefrontOverride();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Cast({"AMSCore::PurchaseTask::Type"})
    public native byte getType();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator ="})
    @org.bytedeco.javacpp.annotation.NoException(true)
    public native com.apple.mediaservices.amskit.bindings.PurchaseTaskOptions put(@org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.PurchaseTaskOptions r1);
}
