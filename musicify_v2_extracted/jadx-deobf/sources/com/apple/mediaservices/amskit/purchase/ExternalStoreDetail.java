package com.apple.mediaservices.amskit.purchase;

import com.apple.mediaservices.amskit.purchase.google.OfferTag;
import com.apple.mediaservices.amskit.purchase.google.StoreSKU;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p150H.C1787a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJ2\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000bJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001d\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001e\u0010\u000b¨\u0006 "}, m26487d2 = {"Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;", "", "Lcom/apple/mediaservices/amskit/purchase/google/StoreSKU;", "skuId", "Lcom/apple/mediaservices/amskit/purchase/google/OfferTag;", "offerId", "", "partner", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/g;)V", "component1-XDnIXWU", "()Ljava/lang/String;", "component1", "component2-T_o1NVU", "component2", "component3", "copy-tmYz-EA", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;", "copy", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSkuId-XDnIXWU", "getOfferId-T_o1NVU", "getPartner", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class ExternalStoreDetail {
    public static final String PARTNER_GOOGLE_PLAY = "EXTERNAL_STORE_PARTNER_GOOGLE_PLAY";
    private final String offerId;
    private final String partner;
    private final String skuId;

    public /* synthetic */ ExternalStoreDetail(String str, String str2, String str3, C19976g c19976g) {
        this(str, str2, str3);
    }

    /* JADX INFO: renamed from: copy-tmYz-EA$default, reason: not valid java name */
    public static /* synthetic */ ExternalStoreDetail m32611copytmYzEA$default(ExternalStoreDetail externalStoreDetail, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = externalStoreDetail.skuId;
        }
        if ((i10 & 2) != 0) {
            str2 = externalStoreDetail.offerId;
        }
        if ((i10 & 4) != 0) {
            str3 = externalStoreDetail.partner;
        }
        return externalStoreDetail.m32614copytmYzEA(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1-XDnIXWU, reason: not valid java name and from getter */
    public final String getSkuId() {
        return this.skuId;
    }

    /* JADX INFO: renamed from: component2-T_o1NVU, reason: not valid java name and from getter */
    public final String getOfferId() {
        return this.offerId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPartner() {
        return this.partner;
    }

    /* JADX INFO: renamed from: copy-tmYz-EA, reason: not valid java name */
    public final ExternalStoreDetail m32614copytmYzEA(String skuId, String offerId, String partner) {
        C19981l.m26525g(skuId, "skuId");
        return new ExternalStoreDetail(skuId, offerId, partner, null);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0023  */
    public boolean equals(Object other) {
        boolean zM32636equalsimpl0;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExternalStoreDetail)) {
            return false;
        }
        ExternalStoreDetail externalStoreDetail = (ExternalStoreDetail) other;
        if (!StoreSKU.m32650equalsimpl0(this.skuId, externalStoreDetail.skuId)) {
            return false;
        }
        String str = this.offerId;
        String str2 = externalStoreDetail.offerId;
        if (str == null) {
            if (str2 == null) {
                zM32636equalsimpl0 = true;
            } else {
                zM32636equalsimpl0 = false;
            }
        } else if (str2 == null) {
            zM32636equalsimpl0 = false;
        } else {
            zM32636equalsimpl0 = OfferTag.m32636equalsimpl0(str, str2);
        }
        return zM32636equalsimpl0 && C19981l.m26521c(this.partner, externalStoreDetail.partner);
    }

    /* JADX INFO: renamed from: getOfferId-T_o1NVU, reason: not valid java name */
    public final String m32615getOfferIdT_o1NVU() {
        return this.offerId;
    }

    public final String getPartner() {
        return this.partner;
    }

    /* JADX INFO: renamed from: getSkuId-XDnIXWU, reason: not valid java name */
    public final String m32616getSkuIdXDnIXWU() {
        return this.skuId;
    }

    public int hashCode() {
        int iM32651hashCodeimpl = StoreSKU.m32651hashCodeimpl(this.skuId) * 31;
        String str = this.offerId;
        int iM32637hashCodeimpl = (iM32651hashCodeimpl + (str == null ? 0 : OfferTag.m32637hashCodeimpl(str))) * 31;
        String str2 = this.partner;
        return iM32637hashCodeimpl + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ExternalStoreDetail(skuId=");
        sb2.append((Object) StoreSKU.m32652toStringimpl(this.skuId));
        sb2.append(", offerId=");
        String str = this.offerId;
        sb2.append((Object) (str == null ? "null" : OfferTag.m32638toStringimpl(str)));
        sb2.append(", partner=");
        return C1787a.m3020f(sb2, this.partner, ')');
    }

    private ExternalStoreDetail(String skuId, String str, String str2) {
        C19981l.m26525g(skuId, "skuId");
        this.skuId = skuId;
        this.offerId = str;
        this.partner = str2;
    }
}
