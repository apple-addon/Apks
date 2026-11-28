package com.apple.android.music.commerce.billing.repository;

import Nj.K;
import Re.N1;
import android.util.Log;
import com.android.billingclient.api.a;
import com.android.billingclient.api.b;
import com.android.billingclient.api.d;
import com.android.billingclient.api.e;
import com.android.billingclient.api.f;
import com.android.billingclient.api.i;
import com.apple.android.music.commerce.model.AMPurchase;
import com.apple.android.music.commerce.model.CommerceOffer;
import com.apple.android.music.commerce.model.FuseSkuDetailsResponse;
import com.apple.android.music.commerce.model.mappers.DataListMapper;
import com.apple.android.music.commerce.model.mappers.GoogleBillingResultMapper;
import com.apple.android.music.commerce.model.mappers.GoogleProductDetailsMapper;
import com.apple.android.music.commerce.model.mappers.GooglePurchaseMapper;
import com.apple.android.music.library3.W;
import com.google.android.gms.internal.play_billing.A;
import com.google.android.gms.internal.play_billing.A2;
import com.google.android.gms.internal.play_billing.C;
import com.google.android.gms.internal.play_billing.D;
import com.google.android.gms.internal.play_billing.F2;
import com.google.android.gms.internal.play_billing.J;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p108ei.g;
import p377s6.C6267k;
import p377s6.C6271o;
import p377s6.CallableC6281z;
import p377s6.InterfaceC6266j;
import p377s6.InterfaceC6269m;
import p377s6.O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u000e\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001%B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u000eH\u0096@¢\u0006\u0004\b\u0014\u0010\u0015J0\u0010\u001a\u001a\u00020\u0010*\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e0\u0018H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\u001dJ\u0017\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;", "Lcom/apple/android/music/commerce/billing/repository/FuseBillingClient;", "Lcom/android/billingclient/api/a;", "googleBillingClient", "<init>", "(Lcom/android/billingclient/api/a;)V", "", "productType", "", "fromServer", "Lcom/apple/android/music/commerce/model/AMPurchase$PurchaseResult;", "getPurchase", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/apple/android/music/commerce/model/CommerceOffer;", "commerceOffersList", "Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;", "getSkuDetails", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "commerceOffer", "getSkuDetailForOffer", "(Lcom/apple/android/music/commerce/model/CommerceOffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/android/billingclient/api/f;", "productDetailsParams", "", "skuIdToCommerceOfferMap", "querySkuDetails", "(Lcom/android/billingclient/api/a;Lcom/android/billingclient/api/f;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isServiceReady", "()Z", "isProductTypeFeatureSupported", "feature", "isFeatureAvailable", "(Ljava/lang/String;)Z", "Lcom/android/billingclient/api/a;", "getGoogleBillingClient", "()Lcom/android/billingclient/api/a;", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GoogleBillingClient implements FuseBillingClient {
    private final a googleBillingClient;
    public static final int $stable = 8;
    private static final String TAG = "GoogleBillingClient";

    public GoogleBillingClient(a googleBillingClient) {
        l.g(googleBillingClient, "googleBillingClient");
        this.googleBillingClient = googleBillingClient;
    }

    public final a getGoogleBillingClient() {
        return this.googleBillingClient;
    }

    @Override // com.apple.android.music.commerce.billing.repository.FuseBillingClient
    public Object getPurchase(String str, boolean z10, Continuation<? super AMPurchase.PurchaseResult> continuation) throws Throwable {
        String str2 = TAG;
        final g gVar = new g(W.c(continuation));
        if (isProductTypeFeatureSupported()) {
            a aVar = this.googleBillingClient;
            if (str == null) {
                throw new IllegalArgumentException("Product type must be set");
            }
            InterfaceC6269m interfaceC6269m = new InterfaceC6269m() { // from class: com.apple.android.music.commerce.billing.repository.GoogleBillingClient$getPurchase$2$1
                @Override // p377s6.InterfaceC6269m
                public final void onQueryPurchasesResponse(d billingResult, List<C6267k> mutableList) {
                    l.g(billingResult, "billingResult");
                    l.g(mutableList, "mutableList");
                    AMPurchase.PurchaseResult purchaseResult = new AMPurchase.PurchaseResult();
                    purchaseResult.setBillingResult(new GoogleBillingResultMapper().map(billingResult));
                    purchaseResult.setPurchaseList(new DataListMapper(new GooglePurchaseMapper()).map((List) mutableList));
                    gVar.resumeWith(purchaseResult);
                }
            };
            b bVar = (b) aVar;
            bVar.getClass();
            if (b.h(new CallableC6281z(bVar, interfaceC6269m, str), 30000L, new N1(bVar, interfaceC6269m), bVar.i(), bVar.g()) == null) {
                d dVarL = bVar.l();
                bVar.u(9, dVarL, A2.MISSING_RESULT_FROM_EXECUTE_ASYNC);
                A a10 = D.f53943b;
                interfaceC6269m.onQueryPurchasesResponse(dVarL, J.f53966e);
            }
        } else {
            K.c(Log.e(str2, "getPurchase: error! NA as feature not supported"));
        }
        Object objA = gVar.a();
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        return objA;
    }

    @Override // com.apple.android.music.commerce.billing.repository.FuseBillingClient
    public Object getSkuDetailForOffer(CommerceOffer commerceOffer, Continuation<? super FuseSkuDetailsResponse> continuation) {
        String str = TAG;
        if (commerceOffer != null) {
            commerceOffer.getSkuId();
        }
        R6.b.f(str, "getSkuDetails: got commerce offer " + (commerceOffer != null ? commerceOffer.getSkuId() : null), false);
        ArrayList arrayList = new ArrayList();
        f.b.a aVar = new f.b.a();
        aVar.f37713b = "subs";
        String skuId = commerceOffer != null ? commerceOffer.getSkuId() : null;
        l.d(skuId);
        aVar.f37712a = skuId;
        arrayList.add(aVar.a());
        f.a aVar2 = new f.a();
        aVar2.b(arrayList);
        f fVarA = aVar2.a();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String skuId2 = commerceOffer.getSkuId();
        l.d(skuId2);
        linkedHashMap.put(skuId2, commerceOffer);
        return querySkuDetails(this.googleBillingClient, fVarA, linkedHashMap, continuation);
    }

    @Override // com.apple.android.music.commerce.billing.repository.FuseBillingClient
    public Object getSkuDetails(List<? extends CommerceOffer> list, Continuation<? super FuseSkuDetailsResponse> continuation) {
        if (list != null) {
            new Integer(list.size());
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (list != null) {
            for (CommerceOffer commerceOffer : list) {
                String skuId = commerceOffer.getSkuId();
                l.d(skuId);
                linkedHashMap.put(skuId, commerceOffer);
            }
        }
        if (!isProductTypeFeatureSupported()) {
            return new FuseSkuDetailsResponse();
        }
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (CommerceOffer commerceOffer2 : list) {
                String str = TAG;
                commerceOffer2.getSkuId();
                R6.b.f(str, " getSkuDetails: new productIdList got commerce offer " + commerceOffer2.getSkuId(), false);
                String skuId2 = commerceOffer2.getSkuId();
                if (skuId2 != null) {
                    f.b.a aVar = new f.b.a();
                    aVar.f37713b = "subs";
                    aVar.f37712a = skuId2;
                    arrayList.add(aVar.a());
                }
            }
        }
        if (!arrayList.isEmpty()) {
            f.a aVar2 = new f.a();
            aVar2.b(arrayList);
            return querySkuDetails(this.googleBillingClient, aVar2.a(), linkedHashMap, continuation);
        }
        String str2 = TAG;
        W6.a aVar3 = R6.b.f16945b;
        if (aVar3 != null) {
            aVar3.a(5, str2, "getSkuDetails: Error! Not able to find appleProductIdList, sending empty response ", null, false);
        }
        return new FuseSkuDetailsResponse();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:68:0x0114  */
    @Override // com.apple.android.music.commerce.billing.repository.FuseBillingClient
    public boolean isFeatureAvailable(String feature) {
        boolean z10;
        d dVar;
        l.g(feature, "feature");
        b bVar = (b) this.googleBillingClient;
        if (bVar.H()) {
            d dVar2 = i.f37728a;
            z10 = false;
            switch (feature) {
                case "subscriptions":
                    dVar = bVar.f37643k ? i.f37736i : i.l;
                    bVar.t(2, dVar, A2.SUBSCRIPTIONS_NOT_SUPPORTED);
                    break;
                case "subscriptionsUpdate":
                    dVar = bVar.l ? i.f37736i : i.f37739m;
                    bVar.t(3, dVar, A2.SUBSCRIPTIONS_UPDATE_NOT_SUPPORTED);
                    break;
                case "priceChangeConfirmation":
                    dVar = bVar.f37646o ? i.f37736i : i.f37740n;
                    bVar.t(4, dVar, A2.PRICE_CHANGE_CONFIRMATION_NOT_SUPPORTED);
                    break;
                case "bbb":
                    dVar = bVar.f37648q ? i.f37736i : i.f37746t;
                    bVar.t(5, dVar, A2.IN_APP_MESSAGE_NOT_SUPPORTED);
                    break;
                case "aaa":
                    dVar = bVar.f37650s ? i.f37736i : i.f37741o;
                    bVar.t(6, dVar, A2.CROSS_APP_NOT_SUPPORTED);
                    break;
                case "ddd":
                    dVar = bVar.f37649r ? i.f37736i : i.f37743q;
                    bVar.t(7, dVar, A2.OFFER_ID_TOKEN_NOT_SUPPORTED);
                    break;
                case "ccc":
                    dVar = bVar.f37651t ? i.f37736i : i.f37742p;
                    bVar.t(8, dVar, A2.MULTI_ITEM_NOT_SUPPORTED);
                    break;
                case "eee":
                    dVar = bVar.f37651t ? i.f37736i : i.f37742p;
                    bVar.t(9, dVar, A2.PBL_FOR_PAYMENTS_GATEWAY_BUYFLOW_NOT_SUPPORTED);
                    break;
                case "fff":
                    dVar = bVar.f37652u ? i.f37736i : i.f37745s;
                    bVar.t(10, dVar, A2.PRODUCT_DETAILS_NOT_SUPPORTED);
                    break;
                case "ggg":
                    dVar = bVar.f37653v ? i.f37736i : i.f37751z;
                    bVar.t(11, dVar, A2.GET_BILLING_CONFIG_NOT_SUPPORTED);
                    break;
                case "hhh":
                    dVar = bVar.f37653v ? i.f37736i : i.f37722A;
                    bVar.t(12, dVar, A2.QUERY_PRODUCT_DETAILS_WITH_SERIALIZED_DOCID_NOT_SUPPORTED);
                    break;
                case "iii":
                    dVar = bVar.f37654x ? i.f37736i : i.f37724C;
                    bVar.t(13, dVar, A2.QUERY_PRODUCT_DETAILS_WITH_DEVELOPER_SPECIFIED_ACCOUNT_NOT_SUPPORTED);
                    break;
                case "jjj":
                    dVar = bVar.f37655y ? i.f37736i : i.f37725D;
                    bVar.t(14, dVar, A2.ALTERNATIVE_BILLING_ONLY_NOT_SUPPORTED);
                    break;
                case "kkk":
                    dVar = bVar.f37625A ? i.f37736i : i.f37747u;
                    bVar.t(18, dVar, A2.EXTERNAL_OFFER_NOT_SUPPORTED);
                    break;
                case "lll":
                    dVar = bVar.f37656z ? i.f37736i : i.f37748v;
                    bVar.t(19, dVar, A2.MULTI_ITEM_WITH_SEASON_PASS_NOT_SUPPORTED);
                    break;
                case "mmm":
                    dVar = bVar.f37625A ? i.f37736i : i.w;
                    bVar.t(20, dVar, A2.AUTO_PAY_NOT_SUPPORTED);
                    break;
                case "nnn":
                    dVar = bVar.f37626B ? i.f37736i : i.f37749x;
                    bVar.t(21, dVar, A2.INCLUDE_SUSPENDED_SUBSCRIPTIONS_NOT_SUPPORTED);
                    break;
                case "ooo":
                    dVar = bVar.f37627C ? i.f37736i : i.f37744r;
                    bVar.t(22, dVar, A2.GIFT_CODE_PURCHASE_NOT_SUPPORTED);
                    break;
                default:
                    "Unsupported feature: ".concat(feature);
                    int i10 = C.f53942a;
                    Log.isLoggable("BillingClient", 5);
                    dVar = i.f37750y;
                    bVar.t(1, dVar, A2.UNKNOWN_FEATURE);
                    break;
            }
        } else {
            dVar = i.f37737j;
            A2 a10 = A2.SERVICE_CONNECTION_NOT_READY;
            if (dVar.f37672a != 0) {
                bVar.u(5, dVar, a10);
            } else {
                try {
                    int i11 = O.f75262a;
                    bVar.C(O.c(5, F2.BROADCAST_ACTION_UNSPECIFIED));
                } catch (Throwable unused) {
                    C.h("BillingClient");
                }
            }
            z10 = false;
        }
        int i12 = dVar.f37672a;
        ((b) this.googleBillingClient).J();
        if (i12 == 0) {
            return true;
        }
        return z10;
    }

    public final boolean isProductTypeFeatureSupported() {
        isFeatureAvailable("fff");
        return isFeatureAvailable("fff");
    }

    @Override // com.apple.android.music.commerce.billing.repository.FuseBillingClient
    public boolean isServiceReady() {
        return ((b) this.googleBillingClient).J();
    }

    public final Object querySkuDetails(a aVar, f fVar, final Map<String, ? extends CommerceOffer> map, Continuation<? super FuseSkuDetailsResponse> continuation) throws Throwable {
        final g gVar = new g(W.c(continuation));
        String str = TAG;
        map.size();
        R6.b.f(str, "querySkuDetails: skuIdToCommerceOfferMap = " + map.size(), false);
        aVar.d(fVar, new InterfaceC6266j() { // from class: com.apple.android.music.commerce.billing.repository.GoogleBillingClient$querySkuDetails$2$1
            /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object, java.util.AbstractCollection, java.util.List] */
            @Override // p377s6.InterfaceC6266j
            public final void onProductDetailsResponse(d billingResult, C6271o queryProductDetailResult) {
                e.d dVar;
                l.g(billingResult, "billingResult");
                l.g(queryProductDetailResult, "queryProductDetailResult");
                FuseSkuDetailsResponse fuseSkuDetailsResponse = new FuseSkuDetailsResponse();
                fuseSkuDetailsResponse.setBillingResult(billingResult);
                ?? r10 = queryProductDetailResult.f75290a;
                l.f(r10, "getProductDetailsList(...)");
                String unused = GoogleBillingClient.TAG;
                r10.size();
                billingResult.toString();
                r10.toString();
                String str2 = GoogleBillingClient.TAG;
                int size = r10.size();
                ArrayList arrayList = ((e) r10.get(0)).f37687j;
                R6.b.f(str2, "querySkuDetails: google returned result " + billingResult + ", skulist: " + size + ", " + ((arrayList == null || (dVar = (e.d) arrayList.get(0)) == null) ? null : dVar.f37703a), false);
                fuseSkuDetailsResponse.setSkuList(new DataListMapper(new GoogleProductDetailsMapper(map)).map((List) r10));
                gVar.resumeWith(fuseSkuDetailsResponse);
            }
        });
        Object objA = gVar.a();
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        return objA;
    }
}
