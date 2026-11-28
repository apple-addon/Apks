package com.apple.android.music.commerce.billing.network;

import com.apple.android.music.commerce.model.CommerceBaseResponse;
import com.apple.android.music.commerce.model.CommerceOffersResponse;
import com.apple.android.music.commerce.model.DeviceOffersResponse;
import com.apple.android.music.commerce.model.IAPRedeemCodeResponse;
import com.apple.android.music.commerce.model.RedeemCodeDetailsResponse;
import com.apple.android.music.commerce.model.RedeemCodeSrvResponse;
import com.apple.android.music.commerce.model.TpTokenResponse;
import com.apple.android.music.commerce.model.UpdateTokenResponse;
import com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003H¦@¢\u0006\u0002\u0010\u0004J<\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\bH¦@¢\u0006\u0002\u0010\rJ$\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\bH¦@¢\u0006\u0002\u0010\u0012J`\u0010\u0013\u001a\u0004\u0018\u00010\u00142&\u0010\u0015\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0016j\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u0001`\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\bH¦@¢\u0006\u0002\u0010\u001cJP\u0010\u001d\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\bH¦@¢\u0006\u0002\u0010#J\u0010\u0010$\u001a\u0004\u0018\u00010\u000fH¦@¢\u0006\u0002\u0010\u0004J \u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020\bH¦@¢\u0006\u0002\u0010\u0012J\u0018\u0010)\u001a\u0004\u0018\u00010*2\u0006\u0010+\u001a\u00020\bH¦@¢\u0006\u0002\u0010,J\u0010\u0010-\u001a\u0004\u0018\u00010.H¦@¢\u0006\u0002\u0010\u0004J\"\u0010/\u001a\u0004\u0018\u0001002\u0006\u0010+\u001a\u00020\b2\b\b\u0002\u00101\u001a\u000202H¦@¢\u0006\u0002\u00103J<\u00104\u001a\u0004\u0018\u0001052\u0006\u0010+\u001a\u00020\b2\"\u00106\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0016j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b`\u0017H¦@¢\u0006\u0002\u00107¨\u00068"}, m26487d2 = {"Lcom/apple/android/music/commerce/billing/network/CommerceApi;", "", "getOffers", "Lcom/apple/android/music/commerce/model/CommerceOffersResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateToken", "Lcom/apple/android/music/commerce/model/UpdateTokenResponse;", "skuId", "", "purchaseToken", "priceInfo", "Lcom/apple/android/music/commerce/billing/network/PriceInfo;", "marketplace", "(Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/commerce/billing/network/PriceInfo;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "changeSku", "Lcom/apple/android/music/commerce/model/CommerceBaseResponse;", "currentSkuId", "newSkuId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateUnidaysStatus", "Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;", "headers", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "studentId", "hashcode", "timestamp", "type", "(Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verifyEligibility", "prorationMode", "", "currentPurchaseToken", "externalOfferId", "localizedPrice", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isUserRestrictedAccount", "getTpToken", "Lcom/apple/android/music/commerce/model/TpTokenResponse;", "householdId", "encryptedHouseholdId", "redeemOffer", "Lcom/apple/android/music/commerce/model/IAPRedeemCodeResponse;", "code", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerDeviceForOffers", "Lcom/apple/android/music/commerce/model/DeviceOffersResponse;", "getRedeemCodeDetails", "Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;", "preRedeem", "", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "redeemCodeSrv", "Lcom/apple/android/music/commerce/model/RedeemCodeSrvResponse;", TtmlNode.TAG_BODY, "(Ljava/lang/String;Ljava/util/HashMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface CommerceApi {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ Object getRedeemCodeDetails$default(CommerceApi commerceApi, String str, boolean z10, Continuation continuation, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getRedeemCodeDetails");
            }
            if ((i10 & 2) != 0) {
                z10 = true;
            }
            return commerceApi.getRedeemCodeDetails(str, z10, continuation);
        }

        public static /* synthetic */ Object updateToken$default(CommerceApi commerceApi, String str, String str2, PriceInfo priceInfo, String str3, Continuation continuation, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateToken");
            }
            if ((i10 & 4) != 0) {
                priceInfo = null;
            }
            if ((i10 & 8) != 0) {
                str3 = null;
            }
            return commerceApi.updateToken(str, str2, priceInfo, str3, continuation);
        }

        public static /* synthetic */ Object verifyEligibility$default(CommerceApi commerceApi, String str, int i10, String str2, String str3, String str4, String str5, Continuation continuation, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: verifyEligibility");
            }
            if ((i11 & 8) != 0) {
                str3 = null;
            }
            if ((i11 & 16) != 0) {
                str4 = null;
            }
            if ((i11 & 32) != 0) {
                str5 = null;
            }
            return commerceApi.verifyEligibility(str, i10, str2, str3, str4, str5, continuation);
        }
    }

    Object changeSku(String str, String str2, Continuation<? super CommerceBaseResponse> continuation);

    Object getOffers(Continuation<? super CommerceOffersResponse> continuation);

    Object getRedeemCodeDetails(String str, boolean z10, Continuation<? super RedeemCodeDetailsResponse> continuation);

    Object getTpToken(String str, String str2, Continuation<? super TpTokenResponse> continuation);

    Object isUserRestrictedAccount(Continuation<? super CommerceBaseResponse> continuation);

    Object redeemCodeSrv(String str, HashMap<String, String> map, Continuation<? super RedeemCodeSrvResponse> continuation);

    Object redeemOffer(String str, Continuation<? super IAPRedeemCodeResponse> continuation);

    Object registerDeviceForOffers(Continuation<? super DeviceOffersResponse> continuation);

    Object updateToken(String str, String str2, PriceInfo priceInfo, String str3, Continuation<? super UpdateTokenResponse> continuation);

    Object updateUnidaysStatus(HashMap<String, String> map, String str, String str2, String str3, String str4, Continuation<? super UpdateUnidaysStatusResponse> continuation);

    Object verifyEligibility(String str, int i10, String str2, String str3, String str4, String str5, Continuation<? super CommerceBaseResponse> continuation);
}
