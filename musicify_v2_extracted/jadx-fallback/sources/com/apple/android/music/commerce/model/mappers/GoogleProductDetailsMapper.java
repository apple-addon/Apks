package com.apple.android.music.commerce.model.mappers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001b\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/apple/android/music/commerce/model/mappers/GoogleProductDetailsMapper;", "Lcom/apple/android/music/commerce/model/mappers/DataMapper;", "Lcom/android/billingclient/api/e;", "Lcom/apple/android/music/commerce/model/FuseSkuDetails;", "", "", "Lcom/apple/android/music/commerce/model/CommerceOffer;", "skuIdToCommerceOfferMap", "<init>", "(Ljava/util/Map;)V", "input", "map", "(Lcom/android/billingclient/api/e;)Lcom/apple/android/music/commerce/model/FuseSkuDetails;", "Ljava/util/Map;", "getSkuIdToCommerceOfferMap", "()Ljava/util/Map;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GoogleProductDetailsMapper implements com.apple.android.music.commerce.model.mappers.DataMapper<com.android.billingclient.api.e, com.apple.android.music.commerce.model.FuseSkuDetails> {
    private final java.util.Map<java.lang.String, com.apple.android.music.commerce.model.CommerceOffer> skuIdToCommerceOfferMap;

    public GoogleProductDetailsMapper(java.util.Map<java.lang.String, ? extends com.apple.android.music.commerce.model.CommerceOffer> r2) {
            r1 = this;
            java.lang.String r0 = "skuIdToCommerceOfferMap"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.skuIdToCommerceOfferMap = r2
            return
    }

    public final java.util.Map<java.lang.String, com.apple.android.music.commerce.model.CommerceOffer> getSkuIdToCommerceOfferMap() {
            r0 = this;
            java.util.Map<java.lang.String, com.apple.android.music.commerce.model.CommerceOffer> r0 = r0.skuIdToCommerceOfferMap
            return r0
    }

    /* JADX INFO: renamed from: map, reason: avoid collision after fix types in other method */
    public com.apple.android.music.commerce.model.FuseSkuDetails map2(com.android.billingclient.api.e r3) {
            r2 = this;
            java.lang.String r0 = "input"
            kotlin.jvm.internal.l.g(r3, r0)
            r3.toString()
            com.apple.android.music.commerce.model.GoogleProductDetails r0 = new com.apple.android.music.commerce.model.GoogleProductDetails
            java.util.Map<java.lang.String, com.apple.android.music.commerce.model.CommerceOffer> r2 = r2.skuIdToCommerceOfferMap
            java.lang.String r1 = r3.f37680c
            java.lang.Object r2 = r2.get(r1)
            com.apple.android.music.commerce.model.CommerceOffer r2 = (com.apple.android.music.commerce.model.CommerceOffer) r2
            r0.<init>(r3, r2)
            return r0
    }

    @Override // com.apple.android.music.commerce.model.mappers.DataMapper
    public /* bridge */ /* synthetic */ com.apple.android.music.commerce.model.FuseSkuDetails map(com.android.billingclient.api.e r1) {
            r0 = this;
            com.android.billingclient.api.e r1 = (com.android.billingclient.api.e) r1
            com.apple.android.music.commerce.model.FuseSkuDetails r0 = r0.map2(r1)
            return r0
    }
}
