package com.apple.mediaservices.amskit.marketing;

import ai.C8537n;
import bi.AbstractC10053E;
import bi.C10055G;
import bi.C10077p;
import bi.C10085x;
import com.apple.mediaservices.amskit.bindings.AnyMapReferenceWrapper;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.marketing.MediaArtworkMap;
import com.apple.mediaservices.amskit.bindings.utils.PointerExtKt;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import com.apple.mediaservices.amskit.utils.BytePointerUtilsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import p128Fj.C1471t;
import p170I.C2089Y0;
import p902ui.C23537h;
import p902ui.C23538i;
import p902ui.C23539j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0015\b\u0000\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rJ\b\u0010\u0010\u001a\u0004\u0018\u00010\u000eJ\b\u0010\u0011\u001a\u0004\u0018\u00010\u000eJ\u0006\u0010\u0012\u001a\u00020\u000eJ\u0006\u0010\u0013\u001a\u00020\u0014J\b\u0010\u0015\u001a\u0004\u0018\u00010\u000eJ\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\nJ\u0006\u0010\u0017\u001a\u00020\u000eJ\b\u0010\u0018\u001a\u0004\u0018\u00010\u000eJ\b\u0010\u0019\u001a\u0004\u0018\u00010\u000eJ\b\u0010\u001a\u001a\u0004\u0018\u00010\u0014J\b\u0010\u001b\u001a\u0004\u0018\u00010\u000eJ\b\u0010\u001c\u001a\u0004\u0018\u00010\u000eR\u0018\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u001e"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/marketing/MarketingItem;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/MarketingItem;", "Lcom/apple/mediaservices/amskit/marketing/MarketingItemBinding;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/MarketingItem;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/MarketingItem;", "getActions", "", "Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;", "getArtwork", "", "", "Lcom/apple/mediaservices/amskit/marketing/MediaArtwork;", "getBadge", "getCampaignID", "getIdentifier", "getMap", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getPlacement", "getRelatedContent", "getServiceType", "getSubtitle", "getTemplateID", "getTemplateParameters", "getTitle", "getType", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MarketingItem {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final com.apple.mediaservices.amskit.bindings.MarketingItem internal;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0000¢\u0006\u0002\b\t¨\u0006\n"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/marketing/MarketingItem$Companion;", "", "<init>", "()V", "make", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/marketing/MarketingItem;", "map", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "make$AMSKit_fullRelease", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final Expected<MarketingItem> make$AMSKit_fullRelease(AMSAnyMap map) {
            C19981l.m26525g(map, "map");
            Expected<com.apple.mediaservices.amskit.bindings.MarketingItem> expected = com.apple.mediaservices.amskit.bindings.MarketingItem.make(map.getInternal().copyToSharedPtr()).toExpected();
            if (expected instanceof Expected.Success) {
                com.apple.mediaservices.amskit.bindings.MarketingItem marketingItem = (com.apple.mediaservices.amskit.bindings.MarketingItem) ((Expected.Success) expected).getValue();
                Expected.Companion companion = Expected.INSTANCE;
                C19981l.m26522d(marketingItem);
                return companion.success(new MarketingItem(marketingItem));
            }
            if (!(expected instanceof Expected.Failure)) {
                throw new C8537n();
            }
            return Expected.INSTANCE.failure(((Expected.Failure) expected).getException());
        }

        private Companion() {
        }
    }

    public MarketingItem(com.apple.mediaservices.amskit.bindings.MarketingItem internal) {
        C19981l.m26525g(internal, "internal");
        this.internal = internal;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AMSAnyMap getRelatedContent$lambda$2(AnyMapReferenceWrapper anyMapReferenceWrapper) {
        return anyMapReferenceWrapper.get().wrap();
    }

    public final List<MarketingItemAction> getActions() {
        com.apple.mediaservices.amskit.bindings.MarketingItemAction actions = this.internal.getActions();
        if (actions == null) {
            return C10085x.f36819a;
        }
        C23538i c23538iM29867o = C23539j.m29867o(actions.limit());
        ArrayList arrayList = new ArrayList(C10077p.m14397A(c23538iM29867o, 10));
        Iterator<Long> it = c23538iM29867o.iterator();
        while (((C23537h) it).f78745c) {
            Pointer pointer = actions.getPointer(((AbstractC10053E) it).mo14315a());
            C19981l.m26524f(pointer, "getPointer(...)");
            arrayList.add(new MarketingItemAction((com.apple.mediaservices.amskit.bindings.MarketingItemAction) pointer));
        }
        return arrayList;
    }

    public final Map<String, MediaArtwork> getArtwork() {
        MediaArtworkMap artwork = this.internal.getArtwork();
        C19981l.m26524f(artwork, "getArtwork(...)");
        int iM14317n = C10055G.m14317n(C10077p.m14397A(artwork, 10));
        if (iM14317n < 16) {
            iM14317n = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM14317n);
        for (Pair<? extends String, ? extends com.apple.mediaservices.amskit.bindings.MediaArtwork> pair : artwork) {
            Pair pair2 = new Pair(pair.getFirst(), new MediaArtwork(pair.getSecond()));
            linkedHashMap.put(pair2.getFirst(), pair2.getSecond());
        }
        return linkedHashMap;
    }

    public final String getBadge() {
        BytePointer badge = this.internal.getBadge();
        if (badge != null) {
            return badge.getString();
        }
        return null;
    }

    public final String getCampaignID() {
        BytePointer campaignID = this.internal.getCampaignID();
        if (campaignID != null) {
            return campaignID.getString();
        }
        return null;
    }

    public final String getIdentifier() {
        return BytePointerUtilsKt.stringOrEmpty(this.internal.getIdentifier());
    }

    /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
    public final com.apple.mediaservices.amskit.bindings.MarketingItem getInternal() {
        return this.internal;
    }

    public final AMSAnyMap getMap() {
        return this.internal.getMap().wrap();
    }

    public final String getPlacement() {
        BytePointer placement = this.internal.getPlacement();
        if (placement != null) {
            return placement.getString();
        }
        return null;
    }

    public final List<AMSAnyMap> getRelatedContent() {
        return C1471t.m2521M(C1471t.m2516H(PointerExtKt.fromPointerVector(this.internal.getRelatedContent()), new C2089Y0(5)));
    }

    public final String getServiceType() {
        return BytePointerUtilsKt.stringOrEmpty(this.internal.getServiceType());
    }

    public final String getSubtitle() {
        BytePointer subtitle = this.internal.getSubtitle();
        if (subtitle != null) {
            return subtitle.getString();
        }
        return null;
    }

    public final String getTemplateID() {
        BytePointer templateID = this.internal.getTemplateID();
        if (templateID != null) {
            return templateID.getString();
        }
        return null;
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

    public final String getType() {
        BytePointer type = this.internal.getType();
        if (type != null) {
            return type.getString();
        }
        return null;
    }
}
