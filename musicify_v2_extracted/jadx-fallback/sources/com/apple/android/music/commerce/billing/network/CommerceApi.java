package com.apple.android.music.commerce.billing.network;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003H¦@¢\u0006\u0002\u0010\u0004J<\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\bH¦@¢\u0006\u0002\u0010\rJ$\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\bH¦@¢\u0006\u0002\u0010\u0012J`\u0010\u0013\u001a\u0004\u0018\u00010\u00142&\u0010\u0015\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0016j\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u0001`\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\bH¦@¢\u0006\u0002\u0010\u001cJP\u0010\u001d\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\bH¦@¢\u0006\u0002\u0010#J\u0010\u0010$\u001a\u0004\u0018\u00010\u000fH¦@¢\u0006\u0002\u0010\u0004J \u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020\bH¦@¢\u0006\u0002\u0010\u0012J\u0018\u0010)\u001a\u0004\u0018\u00010*2\u0006\u0010+\u001a\u00020\bH¦@¢\u0006\u0002\u0010,J\u0010\u0010-\u001a\u0004\u0018\u00010.H¦@¢\u0006\u0002\u0010\u0004J\"\u0010/\u001a\u0004\u0018\u0001002\u0006\u0010+\u001a\u00020\b2\b\b\u0002\u00101\u001a\u000202H¦@¢\u0006\u0002\u00103J<\u00104\u001a\u0004\u0018\u0001052\u0006\u0010+\u001a\u00020\b2\"\u00106\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0016j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b`\u0017H¦@¢\u0006\u0002\u00107¨\u00068"}, d2 = {"Lcom/apple/android/music/commerce/billing/network/CommerceApi;", "", "getOffers", "Lcom/apple/android/music/commerce/model/CommerceOffersResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateToken", "Lcom/apple/android/music/commerce/model/UpdateTokenResponse;", "skuId", "", "purchaseToken", "priceInfo", "Lcom/apple/android/music/commerce/billing/network/PriceInfo;", "marketplace", "(Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/commerce/billing/network/PriceInfo;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "changeSku", "Lcom/apple/android/music/commerce/model/CommerceBaseResponse;", "currentSkuId", "newSkuId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateUnidaysStatus", "Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;", "headers", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "studentId", "hashcode", "timestamp", "type", "(Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verifyEligibility", "prorationMode", "", "currentPurchaseToken", "externalOfferId", "localizedPrice", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isUserRestrictedAccount", "getTpToken", "Lcom/apple/android/music/commerce/model/TpTokenResponse;", "householdId", "encryptedHouseholdId", "redeemOffer", "Lcom/apple/android/music/commerce/model/IAPRedeemCodeResponse;", "code", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerDeviceForOffers", "Lcom/apple/android/music/commerce/model/DeviceOffersResponse;", "getRedeemCodeDetails", "Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;", "preRedeem", "", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "redeemCodeSrv", "Lcom/apple/android/music/commerce/model/RedeemCodeSrvResponse;", "body", "(Ljava/lang/String;Ljava/util/HashMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CommerceApi {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ java.lang.Object getRedeemCodeDetails$default(com.apple.android.music.commerce.billing.network.CommerceApi r0, java.lang.String r1, boolean r2, kotlin.coroutines.Continuation r3, int r4, java.lang.Object r5) {
                if (r5 != 0) goto Lc
                r4 = r4 & 2
                if (r4 == 0) goto L7
                r2 = 1
            L7:
                java.lang.Object r0 = r0.getRedeemCodeDetails(r1, r2, r3)
                return r0
            Lc:
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Super calls with default arguments not supported in this target, function: getRedeemCodeDetails"
                r0.<init>(r1)
                throw r0
        }

        public static /* synthetic */ java.lang.Object updateToken$default(com.apple.android.music.commerce.billing.network.CommerceApi r1, java.lang.String r2, java.lang.String r3, com.apple.android.music.commerce.billing.network.PriceInfo r4, java.lang.String r5, kotlin.coroutines.Continuation r6, int r7, java.lang.Object r8) {
                if (r8 != 0) goto L12
                r8 = r7 & 4
                r0 = 0
                if (r8 == 0) goto L8
                r4 = r0
            L8:
                r7 = r7 & 8
                if (r7 == 0) goto Ld
                r5 = r0
            Ld:
                java.lang.Object r1 = r1.updateToken(r2, r3, r4, r5, r6)
                return r1
            L12:
                java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
                java.lang.String r2 = "Super calls with default arguments not supported in this target, function: updateToken"
                r1.<init>(r2)
                throw r1
        }

        public static /* synthetic */ java.lang.Object verifyEligibility$default(com.apple.android.music.commerce.billing.network.CommerceApi r1, java.lang.String r2, int r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, kotlin.coroutines.Continuation r8, int r9, java.lang.Object r10) {
                if (r10 != 0) goto L17
                r10 = r9 & 8
                r0 = 0
                if (r10 == 0) goto L8
                r5 = r0
            L8:
                r10 = r9 & 16
                if (r10 == 0) goto Ld
                r6 = r0
            Ld:
                r9 = r9 & 32
                if (r9 == 0) goto L12
                r7 = r0
            L12:
                java.lang.Object r1 = r1.verifyEligibility(r2, r3, r4, r5, r6, r7, r8)
                return r1
            L17:
                java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
                java.lang.String r2 = "Super calls with default arguments not supported in this target, function: verifyEligibility"
                r1.<init>(r2)
                throw r1
        }
    }

    java.lang.Object changeSku(java.lang.String r1, java.lang.String r2, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.model.CommerceBaseResponse> r3);

    java.lang.Object getOffers(kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.model.CommerceOffersResponse> r1);

    java.lang.Object getRedeemCodeDetails(java.lang.String r1, boolean r2, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.model.RedeemCodeDetailsResponse> r3);

    java.lang.Object getTpToken(java.lang.String r1, java.lang.String r2, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.model.TpTokenResponse> r3);

    java.lang.Object isUserRestrictedAccount(kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.model.CommerceBaseResponse> r1);

    java.lang.Object redeemCodeSrv(java.lang.String r1, java.util.HashMap<java.lang.String, java.lang.String> r2, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.model.RedeemCodeSrvResponse> r3);

    java.lang.Object redeemOffer(java.lang.String r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.model.IAPRedeemCodeResponse> r2);

    java.lang.Object registerDeviceForOffers(kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.model.DeviceOffersResponse> r1);

    java.lang.Object updateToken(java.lang.String r1, java.lang.String r2, com.apple.android.music.commerce.billing.network.PriceInfo r3, java.lang.String r4, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.model.UpdateTokenResponse> r5);

    java.lang.Object updateUnidaysStatus(java.util.HashMap<java.lang.String, java.lang.String> r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse> r6);

    java.lang.Object verifyEligibility(java.lang.String r1, int r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.model.CommerceBaseResponse> r7);
}
