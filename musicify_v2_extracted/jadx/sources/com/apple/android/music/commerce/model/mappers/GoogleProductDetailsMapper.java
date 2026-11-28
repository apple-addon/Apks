package com.apple.android.music.commerce.model.mappers;

import com.android.billingclient.api.e;
import com.apple.android.music.commerce.model.CommerceOffer;
import com.apple.android.music.commerce.model.FuseSkuDetails;
import com.apple.android.music.commerce.model.GoogleProductDetails;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001b\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/apple/android/music/commerce/model/mappers/GoogleProductDetailsMapper;", "Lcom/apple/android/music/commerce/model/mappers/DataMapper;", "Lcom/android/billingclient/api/e;", "Lcom/apple/android/music/commerce/model/FuseSkuDetails;", "", "", "Lcom/apple/android/music/commerce/model/CommerceOffer;", "skuIdToCommerceOfferMap", "<init>", "(Ljava/util/Map;)V", "input", "map", "(Lcom/android/billingclient/api/e;)Lcom/apple/android/music/commerce/model/FuseSkuDetails;", "Ljava/util/Map;", "getSkuIdToCommerceOfferMap", "()Ljava/util/Map;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GoogleProductDetailsMapper implements DataMapper<e, FuseSkuDetails> {
    private final Map<String, CommerceOffer> skuIdToCommerceOfferMap;

    /* JADX WARN: Multi-variable type inference failed */
    public GoogleProductDetailsMapper(Map<String, ? extends CommerceOffer> skuIdToCommerceOfferMap) {
        l.g(skuIdToCommerceOfferMap, "skuIdToCommerceOfferMap");
        this.skuIdToCommerceOfferMap = skuIdToCommerceOfferMap;
    }

    public final Map<String, CommerceOffer> getSkuIdToCommerceOfferMap() {
        return this.skuIdToCommerceOfferMap;
    }

    @Override // com.apple.android.music.commerce.model.mappers.DataMapper
    public FuseSkuDetails map(e input) {
        l.g(input, "input");
        input.toString();
        return new GoogleProductDetails(input, this.skuIdToCommerceOfferMap.get(input.f37680c));
    }
}
