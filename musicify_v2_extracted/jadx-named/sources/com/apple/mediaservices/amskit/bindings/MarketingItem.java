package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.bindings.marketing.MediaArtworkMap;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.StdString;
import org.bytedeco.javacpp.annotation.StdVector;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class MarketingItem extends Pointer {
    static {
        Loader.load();
    }

    public MarketingItem(Pointer pointer) {
        super(pointer);
    }

    @ByVal
    public static native ExpectedMarketingItem make(@ByVal @Cast({"const AMSCore::AnyMap*"}) @SharedPtr AMSAnyMapImpl.SPtr sPtr);

    @StdVector
    public native MarketingItemAction getActions();

    @ByRef
    @Const
    public native MediaArtworkMap getArtwork();

    @ByVal
    @OptionalRef
    public native BytePointer getBadge();

    @ByVal
    @OptionalRef
    public native BytePointer getCampaignID();

    @StdString
    public native BytePointer getIdentifier();

    @ByRef
    @Const
    public native AMSAnyMapImpl getMap();

    @ByVal
    @OptionalRef
    public native BytePointer getPlacement();

    @StdVector
    public native AnyMapReferenceWrapper getRelatedContent();

    @StdString
    public native BytePointer getServiceType();

    @ByVal
    @OptionalRef
    public native BytePointer getSubtitle();

    @ByVal
    @OptionalRef
    public native BytePointer getTemplateID();

    @Const
    @OptionalRef
    public native AMSAnyMapImpl getTemplateParameters();

    @ByVal
    @OptionalRef
    public native BytePointer getTitle();

    @ByVal
    @OptionalRef
    public native BytePointer getType();
}
