package com.apple.android.music.commerce.billing.repository;

import com.apple.android.music.commerce.model.AMPurchase;
import com.apple.android.music.commerce.model.CommerceOffer;
import com.apple.android.music.commerce.model.FuseSkuDetailsResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ\u001e\u0010\t\u001a\u00020\n2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH¦@¢\u0006\u0002\u0010\u000eJ\u0018\u0010\u000f\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\rH¦@¢\u0006\u0002\u0010\u0011J\b\u0010\u0012\u001a\u00020\u0007H&J\u0010\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0005H&¨\u0006\u0015À\u0006\u0003"}, m26487d2 = {"Lcom/apple/android/music/commerce/billing/repository/FuseBillingClient;", "", "getPurchase", "Lcom/apple/android/music/commerce/model/AMPurchase$PurchaseResult;", "skuType", "", "fromServer", "", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSkuDetails", "Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;", "commerceOfferList", "", "Lcom/apple/android/music/commerce/model/CommerceOffer;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSkuDetailForOffer", "commerceOffer", "(Lcom/apple/android/music/commerce/model/CommerceOffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isServiceReady", "isFeatureAvailable", "feature", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface FuseBillingClient {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object getPurchase$default(FuseBillingClient fuseBillingClient, String str, boolean z10, Continuation continuation, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPurchase");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return fuseBillingClient.getPurchase(str, z10, continuation);
    }

    Object getPurchase(String str, boolean z10, Continuation<? super AMPurchase.PurchaseResult> continuation);

    Object getSkuDetailForOffer(CommerceOffer commerceOffer, Continuation<? super FuseSkuDetailsResponse> continuation);

    Object getSkuDetails(List<? extends CommerceOffer> list, Continuation<? super FuseSkuDetailsResponse> continuation);

    boolean isFeatureAvailable(String feature);

    boolean isServiceReady();
}
