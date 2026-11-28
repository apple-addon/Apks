package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class MarketingItemAction extends org.bytedeco.javacpp.Pointer {
    public static final byte Buy = 0;
    public static final byte ChannelLink = 1;
    public static final byte Link = 2;

    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public MarketingItemAction(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    public static native com.apple.mediaservices.amskit.bindings.ExpectedMarketingItemAction make(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::AnyMap*"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl.SPtr r0, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::AnyMap*"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl.SPtr r1);

    @org.bytedeco.javacpp.annotation.Const
    @com.apple.mediaservices.amskit.bindings.OptionalRef
    public native com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl getBuyParams();

    @org.bytedeco.javacpp.annotation.ByVal
    @com.apple.mediaservices.amskit.bindings.OptionalRef
    public native org.bytedeco.javacpp.BytePointer getCallToActionLabel();

    @org.bytedeco.javacpp.annotation.ByVal
    @com.apple.mediaservices.amskit.bindings.OptionalRef
    public native org.bytedeco.javacpp.BytePointer getDisclaimerText();

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    public native boolean getIsActiveSubscription();

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    public native boolean getIsDefault();

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    public native boolean getIsFamily();

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    public native boolean getIsRecommended();

    @org.bytedeco.javacpp.annotation.ByVal
    @com.apple.mediaservices.amskit.bindings.OptionalRef
    public native org.bytedeco.javacpp.BytePointer getLinkParams();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl getMap();

    @org.bytedeco.javacpp.annotation.Const
    @com.apple.mediaservices.amskit.bindings.OptionalRef
    public native com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl getMetricsOverlay();

    @org.bytedeco.javacpp.annotation.ByVal
    @com.apple.mediaservices.amskit.bindings.OptionalRef
    public native org.bytedeco.javacpp.BytePointer getOfferName();

    @org.bytedeco.javacpp.annotation.ByVal
    @com.apple.mediaservices.amskit.bindings.OptionalRef
    public native org.bytedeco.javacpp.BytePointer getPriceDifferenceForDisplay();

    @org.bytedeco.javacpp.annotation.ByVal
    @com.apple.mediaservices.amskit.bindings.OptionalRef
    public native org.bytedeco.javacpp.BytePointer getPriceForDisplay();

    @org.bytedeco.javacpp.annotation.ByVal
    @com.apple.mediaservices.amskit.bindings.OptionalRef
    public native org.bytedeco.javacpp.BytePointer getProductCode();

    @org.bytedeco.javacpp.annotation.ByVal
    @com.apple.mediaservices.amskit.bindings.OptionalRef
    public native org.bytedeco.javacpp.BytePointer getServiceTitle();

    @org.bytedeco.javacpp.annotation.StdVector
    public native com.apple.mediaservices.amskit.bindings.StringReferenceWrapper getServiceTypes();

    @org.bytedeco.javacpp.annotation.ByVal
    @com.apple.mediaservices.amskit.bindings.OptionalRef
    public native org.bytedeco.javacpp.BytePointer getSubtitle();

    @org.bytedeco.javacpp.annotation.Const
    @com.apple.mediaservices.amskit.bindings.OptionalRef
    public native com.apple.mediaservices.amskit.bindings.MarketingItemAction getSuccessAction();

    @org.bytedeco.javacpp.annotation.Const
    @com.apple.mediaservices.amskit.bindings.OptionalRef
    public native com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl getTemplateParameters();

    @org.bytedeco.javacpp.annotation.ByVal
    @com.apple.mediaservices.amskit.bindings.OptionalRef
    public native org.bytedeco.javacpp.BytePointer getTitle();

    @org.bytedeco.javacpp.annotation.Cast({"AMSCore::MarketingItemAction::Type"})
    public native byte getType();

    @org.bytedeco.javacpp.annotation.Const
    @com.apple.mediaservices.amskit.bindings.OptionalRef
    public native com.apple.mediaservices.amskit.bindings.AMSURL getURL();

    @org.bytedeco.javacpp.annotation.ByVal
    @com.apple.mediaservices.amskit.bindings.OptionalRef
    public native org.bytedeco.javacpp.BytePointer getValuePropositionDetails();

    @org.bytedeco.javacpp.annotation.ByVal
    @com.apple.mediaservices.amskit.bindings.OptionalRef
    public native org.bytedeco.javacpp.BytePointer getValuePropositionInformation();
}
