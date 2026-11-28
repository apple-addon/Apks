package com.apple.mediaservices.amskit.marketing;

import ai.C8537n;
import com.apple.mediaservices.amskit.bindings.AMSURL;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.utils.PointerExtKt;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import com.google.android.gms.internal.measurement.C17167h0;
import java.net.URL;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.BytePointer;
import p128Fj.C1471t;
import p170I.C2091Z0;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 (2\u00020\u0001:\u0002'(B\u0015\b\u0000\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\t\u001a\u0004\u0018\u00010\nJ\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\b\u0010\r\u001a\u0004\u0018\u00010\fJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u0006\u0010\u0011\u001a\u00020\u000fJ\u0006\u0010\u0012\u001a\u00020\u000fJ\b\u0010\u0013\u001a\u0004\u0018\u00010\fJ\u0006\u0010\u0014\u001a\u00020\nJ\b\u0010\u0015\u001a\u0004\u0018\u00010\nJ\b\u0010\u0016\u001a\u0004\u0018\u00010\fJ\b\u0010\u0017\u001a\u0004\u0018\u00010\fJ\b\u0010\u0018\u001a\u0004\u0018\u00010\fJ\b\u0010\u0019\u001a\u0004\u0018\u00010\fJ\b\u0010\u001a\u001a\u0004\u0018\u00010\fJ\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u001cJ\b\u0010\u001d\u001a\u0004\u0018\u00010\fJ\b\u0010\u001e\u001a\u0004\u0018\u00010\u0000J\b\u0010\u001f\u001a\u0004\u0018\u00010\nJ\b\u0010 \u001a\u0004\u0018\u00010\fJ\u0006\u0010!\u001a\u00020\"J\b\u0010#\u001a\u0004\u0018\u00010$J\b\u0010%\u001a\u0004\u0018\u00010\fJ\b\u0010&\u001a\u0004\u0018\u00010\fR\u0018\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006)"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;", "Lcom/apple/mediaservices/amskit/marketing/MarketingItemActionBinding;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;", "getBuyParams", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getCallToActionLabel", "", "getDisclaimerText", "getIsActiveSubscription", "", "getIsDefault", "getIsFamily", "getIsRecommended", "getLinkParams", "getMap", "getMetricsOverlay", "getOfferName", "getPriceDifferenceForDisplay", "getPriceForDisplay", "getProductCode", "getServiceTitle", "getServiceTypes", "", "getSubtitle", "getSuccessAction", "getTemplateParameters", "getTitle", "getType", "Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction$Type;", "getURL", "Ljava/net/URL;", "getValuePropositionDetails", "getValuePropositionInformation", "Type", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MarketingItemAction {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final com.apple.mediaservices.amskit.bindings.MarketingItemAction internal;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0002\b\n¨\u0006\u000b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction$Companion;", "", "<init>", "()V", "make", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;", "itemMap", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "actionMap", "make$AMSKit_fullRelease", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final Expected<MarketingItemAction> make$AMSKit_fullRelease(AMSAnyMap itemMap, AMSAnyMap actionMap) {
            C19981l.m26525g(itemMap, "itemMap");
            C19981l.m26525g(actionMap, "actionMap");
            Expected<com.apple.mediaservices.amskit.bindings.MarketingItemAction> expected = com.apple.mediaservices.amskit.bindings.MarketingItemAction.make(itemMap.getInternal().copyToSharedPtr(), actionMap.getInternal().copyToSharedPtr()).toExpected();
            if (expected instanceof Expected.Success) {
                com.apple.mediaservices.amskit.bindings.MarketingItemAction marketingItemAction = (com.apple.mediaservices.amskit.bindings.MarketingItemAction) ((Expected.Success) expected).getValue();
                Expected.Companion companion = Expected.INSTANCE;
                C19981l.m26522d(marketingItemAction);
                return companion.success(new MarketingItemAction(marketingItemAction));
            }
            if (!(expected instanceof Expected.Failure)) {
                throw new C8537n();
            }
            return Expected.INSTANCE.failure(((Expected.Failure) expected).getException());
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction$Type;", "", "value", "", "<init>", "(Ljava/lang/String;IB)V", "getValue$AMSKit_fullRelease", "()B", "Buy", "ChannelLink", "Link", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum Type {
        Buy((byte) 0),
        ChannelLink((byte) 1),
        Link((byte) 2);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());
        private final byte value;

        Type(byte b10) {
            this.value = b10;
        }

        public static InterfaceC18961a<Type> getEntries() {
            return $ENTRIES;
        }

        /* JADX INFO: renamed from: getValue$AMSKit_fullRelease, reason: from getter */
        public final byte getValue() {
            return this.value;
        }
    }

    public MarketingItemAction(com.apple.mediaservices.amskit.bindings.MarketingItemAction internal) {
        C19981l.m26525g(internal, "internal");
        this.internal = internal;
    }

    public final AMSAnyMap getBuyParams() {
        AMSAnyMapImpl buyParams = this.internal.getBuyParams();
        if (buyParams != null) {
            return buyParams.wrap();
        }
        return null;
    }

    public final String getCallToActionLabel() {
        BytePointer callToActionLabel = this.internal.getCallToActionLabel();
        if (callToActionLabel != null) {
            return callToActionLabel.getString();
        }
        return null;
    }

    public final String getDisclaimerText() {
        BytePointer disclaimerText = this.internal.getDisclaimerText();
        if (disclaimerText != null) {
            return disclaimerText.getString();
        }
        return null;
    }

    /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
    public final com.apple.mediaservices.amskit.bindings.MarketingItemAction getInternal() {
        return this.internal;
    }

    public final boolean getIsActiveSubscription() {
        return this.internal.getIsActiveSubscription();
    }

    public final boolean getIsDefault() {
        return this.internal.getIsDefault();
    }

    public final boolean getIsFamily() {
        return this.internal.getIsFamily();
    }

    public final boolean getIsRecommended() {
        return this.internal.getIsRecommended();
    }

    public final String getLinkParams() {
        return this.internal.getLinkParams().getString();
    }

    public final AMSAnyMap getMap() {
        return this.internal.getMap().wrap();
    }

    public final AMSAnyMap getMetricsOverlay() {
        AMSAnyMapImpl metricsOverlay = this.internal.getMetricsOverlay();
        if (metricsOverlay != null) {
            return metricsOverlay.wrap();
        }
        return null;
    }

    public final String getOfferName() {
        BytePointer offerName = this.internal.getOfferName();
        if (offerName != null) {
            return offerName.getString();
        }
        return null;
    }

    public final String getPriceDifferenceForDisplay() {
        BytePointer priceDifferenceForDisplay = this.internal.getPriceDifferenceForDisplay();
        if (priceDifferenceForDisplay != null) {
            return priceDifferenceForDisplay.getString();
        }
        return null;
    }

    public final String getPriceForDisplay() {
        BytePointer priceForDisplay = this.internal.getPriceForDisplay();
        if (priceForDisplay != null) {
            return priceForDisplay.getString();
        }
        return null;
    }

    public final String getProductCode() {
        return this.internal.getProductCode().getString();
    }

    public final String getServiceTitle() {
        BytePointer serviceTitle = this.internal.getServiceTitle();
        if (serviceTitle != null) {
            return serviceTitle.getString();
        }
        return null;
    }

    public final List<String> getServiceTypes() {
        return C1471t.m2521M(C1471t.m2516H(PointerExtKt.fromPointerVector(this.internal.getServiceTypes()), new C2091Z0(2)));
    }

    public final String getSubtitle() {
        BytePointer subtitle = this.internal.getSubtitle();
        if (subtitle != null) {
            return subtitle.getString();
        }
        return null;
    }

    public final MarketingItemAction getSuccessAction() {
        com.apple.mediaservices.amskit.bindings.MarketingItemAction successAction = this.internal.getSuccessAction();
        if (successAction == null) {
            return null;
        }
        return new MarketingItemAction(successAction);
    }

    public final AMSAnyMap getTemplateParameters() {
        AMSAnyMapImpl templateParameters = this.internal.getTemplateParameters();
        if (templateParameters != null) {
            return templateParameters.wrap();
        }
        return null;
    }

    public final String getTitle() {
        BytePointer title = this.internal.getTitle();
        if (title != null) {
            return title.getString();
        }
        return null;
    }

    public final Type getType() {
        byte type = this.internal.getType();
        for (Type type2 : Type.getEntries()) {
            if (type2.getValue() == type) {
                return type2;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final URL getURL() {
        AMSURL url = this.internal.getURL();
        if (url != null) {
            return url.toURL$AMSKit_fullRelease();
        }
        return null;
    }

    public final String getValuePropositionDetails() {
        BytePointer valuePropositionDetails = this.internal.getValuePropositionDetails();
        if (valuePropositionDetails != null) {
            return valuePropositionDetails.getString();
        }
        return null;
    }

    public final String getValuePropositionInformation() {
        BytePointer valuePropositionInformation = this.internal.getValuePropositionInformation();
        if (valuePropositionInformation != null) {
            return valuePropositionInformation.getString();
        }
        return null;
    }
}
