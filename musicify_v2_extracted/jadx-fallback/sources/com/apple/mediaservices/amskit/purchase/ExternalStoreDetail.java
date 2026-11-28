package com.apple.mediaservices.amskit.purchase;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJ2\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000bJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001d\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001e\u0010\u000b¨\u0006 "}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;", "", "Lcom/apple/mediaservices/amskit/purchase/google/StoreSKU;", "skuId", "Lcom/apple/mediaservices/amskit/purchase/google/OfferTag;", "offerId", "", "partner", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/g;)V", "component1-XDnIXWU", "()Ljava/lang/String;", "component1", "component2-T_o1NVU", "component2", "component3", "copy-tmYz-EA", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;", "copy", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSkuId-XDnIXWU", "getOfferId-T_o1NVU", "getPartner", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ExternalStoreDetail {
    public static final com.apple.mediaservices.amskit.purchase.ExternalStoreDetail.Companion Companion = null;
    public static final java.lang.String PARTNER_GOOGLE_PLAY = "EXTERNAL_STORE_PARTNER_GOOGLE_PLAY";
    private final java.lang.String offerId;
    private final java.lang.String partner;
    private final java.lang.String skuId;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail$Companion;", "", "<init>", "()V", "PARTNER_GOOGLE_PLAY", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            com.apple.mediaservices.amskit.purchase.ExternalStoreDetail$Companion r0 = new com.apple.mediaservices.amskit.purchase.ExternalStoreDetail$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.purchase.ExternalStoreDetail.Companion = r0
            return
    }

    private ExternalStoreDetail(java.lang.String r2, java.lang.String r3, java.lang.String r4) {
            r1 = this;
            java.lang.String r0 = "skuId"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.skuId = r2
            r1.offerId = r3
            r1.partner = r4
            return
    }

    public /* synthetic */ ExternalStoreDetail(java.lang.String r1, java.lang.String r2, java.lang.String r3, kotlin.jvm.internal.C5263g r4) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            return
    }

    /* JADX INFO: renamed from: copy-tmYz-EA$default, reason: not valid java name */
    public static /* synthetic */ com.apple.mediaservices.amskit.purchase.ExternalStoreDetail m306copytmYzEA$default(com.apple.mediaservices.amskit.purchase.ExternalStoreDetail r0, java.lang.String r1, java.lang.String r2, java.lang.String r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L6
            java.lang.String r1 = r0.skuId
        L6:
            r5 = r4 & 2
            if (r5 == 0) goto Lc
            java.lang.String r2 = r0.offerId
        Lc:
            r4 = r4 & 4
            if (r4 == 0) goto L12
            java.lang.String r3 = r0.partner
        L12:
            com.apple.mediaservices.amskit.purchase.ExternalStoreDetail r0 = r0.m309copytmYzEA(r1, r2, r3)
            return r0
    }

    /* JADX INFO: renamed from: component1-XDnIXWU, reason: not valid java name */
    public final java.lang.String m307component1XDnIXWU() {
            r0 = this;
            java.lang.String r0 = r0.skuId
            return r0
    }

    /* JADX INFO: renamed from: component2-T_o1NVU, reason: not valid java name */
    public final java.lang.String m308component2T_o1NVU() {
            r0 = this;
            java.lang.String r0 = r0.offerId
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.partner
            return r0
    }

    /* JADX INFO: renamed from: copy-tmYz-EA, reason: not valid java name */
    public final com.apple.mediaservices.amskit.purchase.ExternalStoreDetail m309copytmYzEA(java.lang.String r2, java.lang.String r3, java.lang.String r4) {
            r1 = this;
            java.lang.String r1 = "skuId"
            kotlin.jvm.internal.l.g(r2, r1)
            com.apple.mediaservices.amskit.purchase.ExternalStoreDetail r1 = new com.apple.mediaservices.amskit.purchase.ExternalStoreDetail
            r0 = 0
            r1.<init>(r2, r3, r4, r0)
            return r1
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.mediaservices.amskit.purchase.ExternalStoreDetail
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.mediaservices.amskit.purchase.ExternalStoreDetail r5 = (com.apple.mediaservices.amskit.purchase.ExternalStoreDetail) r5
            java.lang.String r1 = r4.skuId
            java.lang.String r3 = r5.skuId
            boolean r1 = com.apple.mediaservices.amskit.purchase.google.StoreSKU.m345equalsimpl0(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.offerId
            java.lang.String r3 = r5.offerId
            if (r1 != 0) goto L21
            if (r3 != 0) goto L23
            r1 = r0
            goto L29
        L21:
            if (r3 != 0) goto L25
        L23:
            r1 = r2
            goto L29
        L25:
            boolean r1 = com.apple.mediaservices.amskit.purchase.google.OfferTag.m331equalsimpl0(r1, r3)
        L29:
            if (r1 != 0) goto L2c
            return r2
        L2c:
            java.lang.String r4 = r4.partner
            java.lang.String r5 = r5.partner
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L37
            return r2
        L37:
            return r0
    }

    /* JADX INFO: renamed from: getOfferId-T_o1NVU, reason: not valid java name */
    public final java.lang.String m310getOfferIdT_o1NVU() {
            r0 = this;
            java.lang.String r0 = r0.offerId
            return r0
    }

    public final java.lang.String getPartner() {
            r0 = this;
            java.lang.String r0 = r0.partner
            return r0
    }

    /* JADX INFO: renamed from: getSkuId-XDnIXWU, reason: not valid java name */
    public final java.lang.String m311getSkuIdXDnIXWU() {
            r0 = this;
            java.lang.String r0 = r0.skuId
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.skuId
            int r0 = com.apple.mediaservices.amskit.purchase.google.StoreSKU.m346hashCodeimpl(r0)
            int r0 = r0 * 31
            java.lang.String r1 = r3.offerId
            r2 = 0
            if (r1 != 0) goto Lf
            r1 = r2
            goto L13
        Lf:
            int r1 = com.apple.mediaservices.amskit.purchase.google.OfferTag.m332hashCodeimpl(r1)
        L13:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r3 = r3.partner
            if (r3 != 0) goto L1b
            goto L1f
        L1b:
            int r2 = r3.hashCode()
        L1f:
            int r0 = r0 + r2
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ExternalStoreDetail(skuId="
            r0.<init>(r1)
            java.lang.String r1 = r2.skuId
            java.lang.String r1 = com.apple.mediaservices.amskit.purchase.google.StoreSKU.m347toStringimpl(r1)
            r0.append(r1)
            java.lang.String r1 = ", offerId="
            r0.append(r1)
            java.lang.String r1 = r2.offerId
            if (r1 != 0) goto L1c
            java.lang.String r1 = "null"
            goto L20
        L1c:
            java.lang.String r1 = com.apple.mediaservices.amskit.purchase.google.OfferTag.m333toStringimpl(r1)
        L20:
            r0.append(r1)
            java.lang.String r1 = ", partner="
            r0.append(r1)
            java.lang.String r2 = r2.partner
            r1 = 41
            java.lang.String r2 = H.C1151a.f(r0, r2, r1)
            return r2
    }
}
