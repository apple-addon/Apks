package com.apple.mediaservices.amskit.bindings;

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
import org.bytedeco.javacpp.annotation.StdVector;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class MarketingItemAction extends Pointer {
    public static final byte Buy = 0;
    public static final byte ChannelLink = 1;
    public static final byte Link = 2;

    static {
        Loader.load();
    }

    public MarketingItemAction(Pointer pointer) {
        super(pointer);
    }

    @ByVal
    public static native ExpectedMarketingItemAction make(@ByVal @Cast({"const AMSCore::AnyMap*"}) @SharedPtr AMSAnyMapImpl.SPtr sPtr, @ByVal @Cast({"const AMSCore::AnyMap*"}) @SharedPtr AMSAnyMapImpl.SPtr sPtr2);

    @Const
    @OptionalRef
    public native AMSAnyMapImpl getBuyParams();

    @ByVal
    @OptionalRef
    public native BytePointer getCallToActionLabel();

    @ByVal
    @OptionalRef
    public native BytePointer getDisclaimerText();

    @Cast({"bool"})
    public native boolean getIsActiveSubscription();

    @Cast({"bool"})
    public native boolean getIsDefault();

    @Cast({"bool"})
    public native boolean getIsFamily();

    @Cast({"bool"})
    public native boolean getIsRecommended();

    @ByVal
    @OptionalRef
    public native BytePointer getLinkParams();

    @ByRef
    @Const
    public native AMSAnyMapImpl getMap();

    @Const
    @OptionalRef
    public native AMSAnyMapImpl getMetricsOverlay();

    @ByVal
    @OptionalRef
    public native BytePointer getOfferName();

    @ByVal
    @OptionalRef
    public native BytePointer getPriceDifferenceForDisplay();

    @ByVal
    @OptionalRef
    public native BytePointer getPriceForDisplay();

    @ByVal
    @OptionalRef
    public native BytePointer getProductCode();

    @ByVal
    @OptionalRef
    public native BytePointer getServiceTitle();

    @StdVector
    public native StringReferenceWrapper getServiceTypes();

    @ByVal
    @OptionalRef
    public native BytePointer getSubtitle();

    @Const
    @OptionalRef
    public native MarketingItemAction getSuccessAction();

    @Const
    @OptionalRef
    public native AMSAnyMapImpl getTemplateParameters();

    @ByVal
    @OptionalRef
    public native BytePointer getTitle();

    @Cast({"AMSCore::MarketingItemAction::Type"})
    public native byte getType();

    @Const
    @OptionalRef
    public native AMSURL getURL();

    @ByVal
    @OptionalRef
    public native BytePointer getValuePropositionDetails();

    @ByVal
    @OptionalRef
    public native BytePointer getValuePropositionInformation();
}
