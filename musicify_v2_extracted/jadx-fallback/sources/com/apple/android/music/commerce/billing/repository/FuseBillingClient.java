package com.apple.android.music.commerce.billing.repository;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ\u001e\u0010\t\u001a\u00020\n2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH¦@¢\u0006\u0002\u0010\u000eJ\u0018\u0010\u000f\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\rH¦@¢\u0006\u0002\u0010\u0011J\b\u0010\u0012\u001a\u00020\u0007H&J\u0010\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0005H&¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/apple/android/music/commerce/billing/repository/FuseBillingClient;", "", "getPurchase", "Lcom/apple/android/music/commerce/model/AMPurchase$PurchaseResult;", "skuType", "", "fromServer", "", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSkuDetails", "Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;", "commerceOfferList", "", "Lcom/apple/android/music/commerce/model/CommerceOffer;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSkuDetailForOffer", "commerceOffer", "(Lcom/apple/android/music/commerce/model/CommerceOffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isServiceReady", "isFeatureAvailable", "feature", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface FuseBillingClient {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ java.lang.Object getPurchase$default(com.apple.android.music.commerce.billing.repository.FuseBillingClient r0, java.lang.String r1, boolean r2, kotlin.coroutines.Continuation r3, int r4, java.lang.Object r5) {
                java.lang.Object r0 = com.apple.android.music.commerce.billing.repository.FuseBillingClient.getPurchase$default(r0, r1, r2, r3, r4, r5)
                return r0
        }
    }

    static /* synthetic */ java.lang.Object getPurchase$default(com.apple.android.music.commerce.billing.repository.FuseBillingClient r0, java.lang.String r1, boolean r2, kotlin.coroutines.Continuation r3, int r4, java.lang.Object r5) {
            if (r5 != 0) goto Lc
            r4 = r4 & 2
            if (r4 == 0) goto L7
            r2 = 0
        L7:
            java.lang.Object r0 = r0.getPurchase(r1, r2, r3)
            return r0
        Lc:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: getPurchase"
            r0.<init>(r1)
            throw r0
    }

    java.lang.Object getPurchase(java.lang.String r1, boolean r2, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.model.AMPurchase.PurchaseResult> r3);

    java.lang.Object getSkuDetailForOffer(com.apple.android.music.commerce.model.CommerceOffer r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.model.FuseSkuDetailsResponse> r2);

    java.lang.Object getSkuDetails(java.util.List<? extends com.apple.android.music.commerce.model.CommerceOffer> r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.model.FuseSkuDetailsResponse> r2);

    boolean isFeatureAvailable(java.lang.String r1);

    boolean isServiceReady();
}
