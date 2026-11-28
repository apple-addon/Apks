package com.apple.android.music.commerce.billing.repository;

import android.util.Log;
import com.android.billingclient.api.AbstractC10473a;
import com.android.billingclient.api.C10474b;
import com.android.billingclient.api.C10476d;
import com.android.billingclient.api.C10477e;
import com.android.billingclient.api.C10478f;
import com.android.billingclient.api.C10481i;
import com.apple.android.music.commerce.model.AMPurchase;
import com.apple.android.music.commerce.model.CommerceOffer;
import com.apple.android.music.commerce.model.FuseSkuDetailsResponse;
import com.apple.android.music.commerce.model.mappers.DataListMapper;
import com.apple.android.music.commerce.model.mappers.GoogleBillingResultMapper;
import com.apple.android.music.commerce.model.mappers.GoogleProductDetailsMapper;
import com.apple.android.music.commerce.model.mappers.GooglePurchaseMapper;
import com.apple.android.music.library3.C12957W;
import com.google.android.gms.internal.play_billing.AbstractC17311D;
import com.google.android.gms.internal.play_billing.C17299A;
import com.google.android.gms.internal.play_billing.C17307C;
import com.google.android.gms.internal.play_billing.C17335J;
import com.google.android.gms.internal.play_billing.EnumC17302A2;
import com.google.android.gms.internal.play_billing.EnumC17322F2;
import fi.EnumC18475a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4060K;
import p363R6.C5033b;
import p371Re.RunnableC5180N1;
import p464W6.C7418a;
import p625ei.C18312g;
import p868s6.C23045O;
import p868s6.C23067k;
import p868s6.C23071o;
import p868s6.CallableC23082z;
import p868s6.InterfaceC23066j;
import p868s6.InterfaceC23069m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u000e\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001%B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u000eH\u0096@¢\u0006\u0004\b\u0014\u0010\u0015J0\u0010\u001a\u001a\u00020\u0010*\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e0\u0018H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\u001dJ\u0017\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010$¨\u0006&"}, m26487d2 = {"Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;", "Lcom/apple/android/music/commerce/billing/repository/FuseBillingClient;", "Lcom/android/billingclient/api/a;", "googleBillingClient", "<init>", "(Lcom/android/billingclient/api/a;)V", "", "productType", "", "fromServer", "Lcom/apple/android/music/commerce/model/AMPurchase$PurchaseResult;", "getPurchase", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/apple/android/music/commerce/model/CommerceOffer;", "commerceOffersList", "Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;", "getSkuDetails", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "commerceOffer", "getSkuDetailForOffer", "(Lcom/apple/android/music/commerce/model/CommerceOffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/android/billingclient/api/f;", "productDetailsParams", "", "skuIdToCommerceOfferMap", "querySkuDetails", "(Lcom/android/billingclient/api/a;Lcom/android/billingclient/api/f;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isServiceReady", "()Z", "isProductTypeFeatureSupported", "feature", "isFeatureAvailable", "(Ljava/lang/String;)Z", "Lcom/android/billingclient/api/a;", "getGoogleBillingClient", "()Lcom/android/billingclient/api/a;", "Companion", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class GoogleBillingClient implements FuseBillingClient {
    private final AbstractC10473a googleBillingClient;
    public static final int $stable = 8;
    private static final String TAG = "GoogleBillingClient";

    public GoogleBillingClient(AbstractC10473a googleBillingClient) {
        C19981l.m26525g(googleBillingClient, "googleBillingClient");
        this.googleBillingClient = googleBillingClient;
    }

    public final AbstractC10473a getGoogleBillingClient() {
        return this.googleBillingClient;
    }

    @Override // com.apple.android.music.commerce.billing.repository.FuseBillingClient
    public Object getPurchase(String str, boolean z10, Continuation<? super AMPurchase.PurchaseResult> continuation) throws Throwable {
        String str2 = TAG;
        final C18312g c18312g = new C18312g(C12957W.m16698c(continuation));
        if (isProductTypeFeatureSupported()) {
            AbstractC10473a abstractC10473a = this.googleBillingClient;
            if (str == null) {
                throw new IllegalArgumentException("Product type must be set");
            }
            InterfaceC23069m interfaceC23069m = new InterfaceC23069m() { // from class: com.apple.android.music.commerce.billing.repository.GoogleBillingClient$getPurchase$2$1
                @Override // p868s6.InterfaceC23069m
                public final void onQueryPurchasesResponse(C10476d billingResult, List<C23067k> mutableList) {
                    C19981l.m26525g(billingResult, "billingResult");
                    C19981l.m26525g(mutableList, "mutableList");
                    AMPurchase.PurchaseResult purchaseResult = new AMPurchase.PurchaseResult();
                    purchaseResult.setBillingResult(new GoogleBillingResultMapper().map(billingResult));
                    purchaseResult.setPurchaseList(new DataListMapper(new GooglePurchaseMapper()).map((List) mutableList));
                    c18312g.resumeWith(purchaseResult);
                }
            };
            C10474b c10474b = (C10474b) abstractC10473a;
            c10474b.getClass();
            if (C10474b.m15005h(new CallableC23082z(c10474b, interfaceC23069m, str), 30000L, new RunnableC5180N1(c10474b, interfaceC23069m), c10474b.m15022i(), c10474b.m15021g()) == null) {
                C10476d c10476dM15025l = c10474b.m15025l();
                c10474b.m15030u(9, c10476dM15025l, EnumC17302A2.MISSING_RESULT_FROM_EXECUTE_ASYNC);
                C17299A c17299a = AbstractC17311D.f55388b;
                interfaceC23069m.onQueryPurchasesResponse(c10476dM15025l, C17335J.f55411e);
            }
        } else {
            C4060K.m6151c(Log.e(str2, "getPurchase: error! NA as feature not supported"));
        }
        Object objM24333a = c18312g.m24333a();
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        return objM24333a;
    }

    @Override // com.apple.android.music.commerce.billing.repository.FuseBillingClient
    public Object getSkuDetailForOffer(CommerceOffer commerceOffer, Continuation<? super FuseSkuDetailsResponse> continuation) {
        String str = TAG;
        if (commerceOffer != null) {
            commerceOffer.getSkuId();
        }
        C5033b.m7330f(str, "getSkuDetails: got commerce offer " + (commerceOffer != null ? commerceOffer.getSkuId() : null), false);
        ArrayList arrayList = new ArrayList();
        C10478f.b.a aVar = new C10478f.b.a();
        aVar.f38304b = "subs";
        String skuId = commerceOffer != null ? commerceOffer.getSkuId() : null;
        C19981l.m26522d(skuId);
        aVar.f38303a = skuId;
        arrayList.add(aVar.m15042a());
        C10478f.a aVar2 = new C10478f.a();
        aVar2.m15041b(arrayList);
        C10478f c10478fM15040a = aVar2.m15040a();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String skuId2 = commerceOffer.getSkuId();
        C19981l.m26522d(skuId2);
        linkedHashMap.put(skuId2, commerceOffer);
        return querySkuDetails(this.googleBillingClient, c10478fM15040a, linkedHashMap, continuation);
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
                C19981l.m26522d(skuId);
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
                C5033b.m7330f(str, " getSkuDetails: new productIdList got commerce offer " + commerceOffer2.getSkuId(), false);
                String skuId2 = commerceOffer2.getSkuId();
                if (skuId2 != null) {
                    C10478f.b.a aVar = new C10478f.b.a();
                    aVar.f38304b = "subs";
                    aVar.f38303a = skuId2;
                    arrayList.add(aVar.m15042a());
                }
            }
        }
        if (!arrayList.isEmpty()) {
            C10478f.a aVar2 = new C10478f.a();
            aVar2.m15041b(arrayList);
            return querySkuDetails(this.googleBillingClient, aVar2.m15040a(), linkedHashMap, continuation);
        }
        String str2 = TAG;
        C7418a c7418a = C5033b.f17161b;
        if (c7418a != null) {
            c7418a.m9859a(5, str2, "getSkuDetails: Error! Not able to find appleProductIdList, sending empty response ", null, false);
        }
        return new FuseSkuDetailsResponse();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:68:0x0114  */
    @Override // com.apple.android.music.commerce.billing.repository.FuseBillingClient
    public boolean isFeatureAvailable(String feature) {
        boolean z10;
        C10476d c10476d;
        C19981l.m26525g(feature, "feature");
        C10474b c10474b = (C10474b) this.googleBillingClient;
        if (c10474b.m15017H()) {
            C10476d c10476d2 = C10481i.f38319a;
            z10 = false;
            switch (feature) {
                case "subscriptions":
                    c10476d = c10474b.f38232k ? C10481i.f38327i : C10481i.f38330l;
                    c10474b.m15029t(2, c10476d, EnumC17302A2.SUBSCRIPTIONS_NOT_SUPPORTED);
                    break;
                case "subscriptionsUpdate":
                    c10476d = c10474b.f38233l ? C10481i.f38327i : C10481i.f38331m;
                    c10474b.m15029t(3, c10476d, EnumC17302A2.SUBSCRIPTIONS_UPDATE_NOT_SUPPORTED);
                    break;
                case "priceChangeConfirmation":
                    c10476d = c10474b.f38236o ? C10481i.f38327i : C10481i.f38332n;
                    c10474b.m15029t(4, c10476d, EnumC17302A2.PRICE_CHANGE_CONFIRMATION_NOT_SUPPORTED);
                    break;
                case "bbb":
                    c10476d = c10474b.f38238q ? C10481i.f38327i : C10481i.f38338t;
                    c10474b.m15029t(5, c10476d, EnumC17302A2.IN_APP_MESSAGE_NOT_SUPPORTED);
                    break;
                case "aaa":
                    c10476d = c10474b.f38240s ? C10481i.f38327i : C10481i.f38333o;
                    c10474b.m15029t(6, c10476d, EnumC17302A2.CROSS_APP_NOT_SUPPORTED);
                    break;
                case "ddd":
                    c10476d = c10474b.f38239r ? C10481i.f38327i : C10481i.f38335q;
                    c10474b.m15029t(7, c10476d, EnumC17302A2.OFFER_ID_TOKEN_NOT_SUPPORTED);
                    break;
                case "ccc":
                    c10476d = c10474b.f38241t ? C10481i.f38327i : C10481i.f38334p;
                    c10474b.m15029t(8, c10476d, EnumC17302A2.MULTI_ITEM_NOT_SUPPORTED);
                    break;
                case "eee":
                    c10476d = c10474b.f38241t ? C10481i.f38327i : C10481i.f38334p;
                    c10474b.m15029t(9, c10476d, EnumC17302A2.PBL_FOR_PAYMENTS_GATEWAY_BUYFLOW_NOT_SUPPORTED);
                    break;
                case "fff":
                    c10476d = c10474b.f38242u ? C10481i.f38327i : C10481i.f38337s;
                    c10474b.m15029t(10, c10476d, EnumC17302A2.PRODUCT_DETAILS_NOT_SUPPORTED);
                    break;
                case "ggg":
                    c10476d = c10474b.f38243v ? C10481i.f38327i : C10481i.f38344z;
                    c10474b.m15029t(11, c10476d, EnumC17302A2.GET_BILLING_CONFIG_NOT_SUPPORTED);
                    break;
                case "hhh":
                    c10476d = c10474b.f38243v ? C10481i.f38327i : C10481i.f38313A;
                    c10474b.m15029t(12, c10476d, EnumC17302A2.QUERY_PRODUCT_DETAILS_WITH_SERIALIZED_DOCID_NOT_SUPPORTED);
                    break;
                case "iii":
                    c10476d = c10474b.f38245x ? C10481i.f38327i : C10481i.f38315C;
                    c10474b.m15029t(13, c10476d, EnumC17302A2.QUERY_PRODUCT_DETAILS_WITH_DEVELOPER_SPECIFIED_ACCOUNT_NOT_SUPPORTED);
                    break;
                case "jjj":
                    c10476d = c10474b.f38246y ? C10481i.f38327i : C10481i.f38316D;
                    c10474b.m15029t(14, c10476d, EnumC17302A2.ALTERNATIVE_BILLING_ONLY_NOT_SUPPORTED);
                    break;
                case "kkk":
                    c10476d = c10474b.f38214A ? C10481i.f38327i : C10481i.f38339u;
                    c10474b.m15029t(18, c10476d, EnumC17302A2.EXTERNAL_OFFER_NOT_SUPPORTED);
                    break;
                case "lll":
                    c10476d = c10474b.f38247z ? C10481i.f38327i : C10481i.f38340v;
                    c10474b.m15029t(19, c10476d, EnumC17302A2.MULTI_ITEM_WITH_SEASON_PASS_NOT_SUPPORTED);
                    break;
                case "mmm":
                    c10476d = c10474b.f38214A ? C10481i.f38327i : C10481i.f38341w;
                    c10474b.m15029t(20, c10476d, EnumC17302A2.AUTO_PAY_NOT_SUPPORTED);
                    break;
                case "nnn":
                    c10476d = c10474b.f38215B ? C10481i.f38327i : C10481i.f38342x;
                    c10474b.m15029t(21, c10476d, EnumC17302A2.INCLUDE_SUSPENDED_SUBSCRIPTIONS_NOT_SUPPORTED);
                    break;
                case "ooo":
                    c10476d = c10474b.f38216C ? C10481i.f38327i : C10481i.f38336r;
                    c10474b.m15029t(22, c10476d, EnumC17302A2.GIFT_CODE_PURCHASE_NOT_SUPPORTED);
                    break;
                default:
                    "Unsupported feature: ".concat(feature);
                    int i10 = C17307C.f55387a;
                    Log.isLoggable("BillingClient", 5);
                    c10476d = C10481i.f38343y;
                    c10474b.m15029t(1, c10476d, EnumC17302A2.UNKNOWN_FEATURE);
                    break;
            }
        } else {
            c10476d = C10481i.f38328j;
            EnumC17302A2 enumC17302A2 = EnumC17302A2.SERVICE_CONNECTION_NOT_READY;
            if (c10476d.f38263a != 0) {
                c10474b.m15030u(5, c10476d, enumC17302A2);
            } else {
                try {
                    int i11 = C23045O.f76990a;
                    c10474b.m15012C(C23045O.m29371c(5, EnumC17322F2.BROADCAST_ACTION_UNSPECIFIED));
                } catch (Throwable unused) {
                    C17307C.m21795h("BillingClient");
                }
            }
            z10 = false;
        }
        int i12 = c10476d.f38263a;
        ((C10474b) this.googleBillingClient).m15019J();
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
        return ((C10474b) this.googleBillingClient).m15019J();
    }

    public final Object querySkuDetails(AbstractC10473a abstractC10473a, C10478f c10478f, final Map<String, ? extends CommerceOffer> map, Continuation<? super FuseSkuDetailsResponse> continuation) throws Throwable {
        final C18312g c18312g = new C18312g(C12957W.m16698c(continuation));
        String str = TAG;
        map.size();
        C5033b.m7330f(str, "querySkuDetails: skuIdToCommerceOfferMap = " + map.size(), false);
        abstractC10473a.mo15000d(c10478f, new InterfaceC23066j() { // from class: com.apple.android.music.commerce.billing.repository.GoogleBillingClient$querySkuDetails$2$1
            /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object, java.util.AbstractCollection, java.util.List] */
            @Override // p868s6.InterfaceC23066j
            public final void onProductDetailsResponse(C10476d billingResult, C23071o queryProductDetailResult) {
                C10477e.d dVar;
                C19981l.m26525g(billingResult, "billingResult");
                C19981l.m26525g(queryProductDetailResult, "queryProductDetailResult");
                FuseSkuDetailsResponse fuseSkuDetailsResponse = new FuseSkuDetailsResponse();
                fuseSkuDetailsResponse.setBillingResult(billingResult);
                ?? r10 = queryProductDetailResult.f77018a;
                C19981l.m26524f(r10, "getProductDetailsList(...)");
                String unused = GoogleBillingClient.TAG;
                r10.size();
                billingResult.toString();
                r10.toString();
                String str2 = GoogleBillingClient.TAG;
                int size = r10.size();
                ArrayList arrayList = ((C10477e) r10.get(0)).f38278j;
                C5033b.m7330f(str2, "querySkuDetails: google returned result " + billingResult + ", skulist: " + size + ", " + ((arrayList == null || (dVar = (C10477e.d) arrayList.get(0)) == null) ? null : dVar.f38294a), false);
                fuseSkuDetailsResponse.setSkuList(new DataListMapper(new GoogleProductDetailsMapper(map)).map((List) r10));
                c18312g.resumeWith(fuseSkuDetailsResponse);
            }
        });
        Object objM24333a = c18312g.m24333a();
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        return objM24333a;
    }
}
