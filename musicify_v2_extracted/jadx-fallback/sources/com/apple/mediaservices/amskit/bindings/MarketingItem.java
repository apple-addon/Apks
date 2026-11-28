package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class MarketingItem extends org.bytedeco.javacpp.Pointer {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public MarketingItem(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    public static native com.apple.mediaservices.amskit.bindings.ExpectedMarketingItem make(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::AnyMap*"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl.SPtr r0);

    @org.bytedeco.javacpp.annotation.StdVector
    public native com.apple.mediaservices.amskit.bindings.MarketingItemAction getActions();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.mediaservices.amskit.bindings.marketing.MediaArtworkMap getArtwork();

    @org.bytedeco.javacpp.annotation.ByVal
    @com.apple.mediaservices.amskit.bindings.OptionalRef
    public native org.bytedeco.javacpp.BytePointer getBadge();

    @org.bytedeco.javacpp.annotation.ByVal
    @com.apple.mediaservices.amskit.bindings.OptionalRef
    public native org.bytedeco.javacpp.BytePointer getCampaignID();

    @org.bytedeco.javacpp.annotation.StdString
    public native org.bytedeco.javacpp.BytePointer getIdentifier();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl getMap();

    @org.bytedeco.javacpp.annotation.ByVal
    @com.apple.mediaservices.amskit.bindings.OptionalRef
    public native org.bytedeco.javacpp.BytePointer getPlacement();

    @org.bytedeco.javacpp.annotation.StdVector
    public native com.apple.mediaservices.amskit.bindings.AnyMapReferenceWrapper getRelatedContent();

    @org.bytedeco.javacpp.annotation.StdString
    public native org.bytedeco.javacpp.BytePointer getServiceType();

    @org.bytedeco.javacpp.annotation.ByVal
    @com.apple.mediaservices.amskit.bindings.OptionalRef
    public native org.bytedeco.javacpp.BytePointer getSubtitle();

    @org.bytedeco.javacpp.annotation.ByVal
    @com.apple.mediaservices.amskit.bindings.OptionalRef
    public native org.bytedeco.javacpp.BytePointer getTemplateID();

    @org.bytedeco.javacpp.annotation.Const
    @com.apple.mediaservices.amskit.bindings.OptionalRef
    public native com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl getTemplateParameters();

    @org.bytedeco.javacpp.annotation.ByVal
    @com.apple.mediaservices.amskit.bindings.OptionalRef
    public native org.bytedeco.javacpp.BytePointer getTitle();

    @org.bytedeco.javacpp.annotation.ByVal
    @com.apple.mediaservices.amskit.bindings.OptionalRef
    public native org.bytedeco.javacpp.BytePointer getType();
}
