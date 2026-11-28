package com.apple.android.music.commerce.billing.repository;

import ai.C8541r;
import com.apple.android.music.commerce.billing.network.CommerceApi;
import com.apple.android.music.commerce.model.AMPurchase;
import com.apple.android.music.commerce.model.CommerceOffer;
import com.apple.android.music.commerce.model.CommerceOffersResponse;
import com.apple.android.music.commerce.model.FuseSkuDetailsResponse;
import com.apple.android.music.commerce.model.PartnerSubscriptionInfo;
import com.apple.android.music.commerce.model.UpdateTokenResponse;
import com.apple.android.music.commerce.model.UserInfo;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\fJ\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0086@¢\u0006\u0002\u0010\u000fJ\u0018\u0010\r\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0086@¢\u0006\u0002\u0010\u0012J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0014H\u0086@¢\u0006\u0002\u0010\u0015J\u0016\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0018H\u0086@¢\u0006\u0002\u0010\u0019J$\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001bH\u0086@¢\u0006\u0002\u0010\u001fJ\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u001c2\u0006\u0010 \u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010!J\u000e\u0010\"\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, m26487d2 = {"Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;", "", "billingClient", "Lcom/apple/android/music/commerce/billing/repository/FuseBillingClient;", "commerceApi", "Lcom/apple/android/music/commerce/billing/network/CommerceApi;", "<init>", "(Lcom/apple/android/music/commerce/billing/repository/FuseBillingClient;Lcom/apple/android/music/commerce/billing/network/CommerceApi;)V", "queryPurchases", "Lcom/apple/android/music/commerce/model/AMPurchase$PurchaseResult;", "fromServer", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "querySkuDetails", "Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "commerceResponse", "Lcom/apple/android/music/commerce/model/CommerceOffersResponse;", "(Lcom/apple/android/music/commerce/model/CommerceOffersResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sku", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "querySkuDetailsForOffer", "commerceOffer", "Lcom/apple/android/music/commerce/model/CommerceOffer;", "(Lcom/apple/android/music/commerce/model/CommerceOffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updatePurchaseToken", "", "Lcom/apple/android/music/commerce/model/UpdateTokenResponse;", "purchases", "Lcom/apple/android/music/commerce/model/AMPurchase;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "purchase", "(Lcom/apple/android/music/commerce/model/AMPurchase;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ackPurchases", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class BillingDataRepository {
    public static final int $stable = 8;
    private final FuseBillingClient billingClient;
    private final CommerceApi commerceApi;

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.repository.BillingDataRepository$ackPurchases$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.billing.repository.BillingDataRepository", m24904f = "BillingDataRepository.kt", m24905l = {111, 134}, m24906m = "ackPurchases")
    public static final class C112861 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C112861(Continuation<? super C112861> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BillingDataRepository.this.ackPurchases(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.repository.BillingDataRepository$querySkuDetails$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.billing.repository.BillingDataRepository", m24904f = "BillingDataRepository.kt", m24905l = {40, 44}, m24906m = "querySkuDetails")
    public static final class C112871 extends AbstractC18775c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C112871(Continuation<? super C112871> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BillingDataRepository.this.querySkuDetails(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.repository.BillingDataRepository$querySkuDetails$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.billing.repository.BillingDataRepository", m24904f = "BillingDataRepository.kt", m24905l = {62}, m24906m = "querySkuDetails")
    public static final class C112882 extends AbstractC18775c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C112882(Continuation<? super C112882> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BillingDataRepository.this.querySkuDetails((CommerceOffersResponse) null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.repository.BillingDataRepository$querySkuDetails$3 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.billing.repository.BillingDataRepository", m24904f = "BillingDataRepository.kt", m24905l = {78}, m24906m = "querySkuDetails")
    public static final class C112893 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C112893(Continuation<? super C112893> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BillingDataRepository.this.querySkuDetails((String) null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.repository.BillingDataRepository$updatePurchaseToken$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.billing.repository.BillingDataRepository", m24904f = "BillingDataRepository.kt", m24905l = {99}, m24906m = "updatePurchaseToken")
    public static final class C112901 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C112901(Continuation<? super C112901> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BillingDataRepository.this.updatePurchaseToken((List<AMPurchase>) null, this);
        }
    }

    public BillingDataRepository(FuseBillingClient billingClient, CommerceApi commerceApi) {
        C19981l.m26525g(billingClient, "billingClient");
        C19981l.m26525g(commerceApi, "commerceApi");
        this.billingClient = billingClient;
        this.commerceApi = commerceApi;
    }

    public static /* synthetic */ Object queryPurchases$default(BillingDataRepository billingDataRepository, boolean z10, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return billingDataRepository.queryPurchases(z10, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008e  */
    /* JADX WARN: Code duplicated, block: B:33:0x009d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x009b -> B:36:0x00c3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00c0 -> B:36:0x00c3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object ackPurchases(kotlin.coroutines.Continuation<? super java.lang.Boolean> r11) {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.commerce.billing.repository.BillingDataRepository.ackPurchases(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object queryPurchases(boolean z10, Continuation<? super AMPurchase.PurchaseResult> continuation) {
        if (this.billingClient.isFeatureAvailable("fff")) {
            return this.billingClient.getPurchase("subs", z10, continuation);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object querySkuDetails(CommerceOffersResponse commerceOffersResponse, Continuation<? super FuseSkuDetailsResponse> continuation) {
        C112882 c112882;
        UserInfo userInfo;
        PartnerSubscriptionInfo partnerSubscriptionInfo;
        UserInfo userInfo2;
        if (continuation instanceof C112882) {
            c112882 = (C112882) continuation;
            int i10 = c112882.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c112882.label = i10 - Integer.MIN_VALUE;
            } else {
                c112882 = new C112882(continuation);
            }
        } else {
            c112882 = new C112882(continuation);
        }
        Object skuDetails = c112882.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c112882.label;
        String currentSkuId = null;
        if (i11 == 0) {
            C8541r.m11034b(skuDetails);
            List<CommerceOffer> offers = commerceOffersResponse != null ? commerceOffersResponse.getOffers() : null;
            FuseBillingClient fuseBillingClient = this.billingClient;
            c112882.L$0 = commerceOffersResponse;
            c112882.label = 1;
            skuDetails = fuseBillingClient.getSkuDetails(offers, c112882);
            if (skuDetails == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            commerceOffersResponse = (CommerceOffersResponse) c112882.L$0;
            C8541r.m11034b(skuDetails);
        }
        FuseSkuDetailsResponse fuseSkuDetailsResponse = (FuseSkuDetailsResponse) skuDetails;
        Objects.toString(fuseSkuDetailsResponse.getSkuList());
        fuseSkuDetailsResponse.setDefaultSkuId(commerceOffersResponse != null ? commerceOffersResponse.getDefaultSkuId() : null);
        fuseSkuDetailsResponse.setStudentVerificationUrl(commerceOffersResponse != null ? commerceOffersResponse.getStudentVerificationUrl() : null);
        fuseSkuDetailsResponse.setVerifiedStudent((commerceOffersResponse == null || (userInfo2 = commerceOffersResponse.getUserInfo()) == null) ? false : userInfo2.isStudent());
        if (commerceOffersResponse != null && (userInfo = commerceOffersResponse.getUserInfo()) != null && (partnerSubscriptionInfo = userInfo.getPartnerSubscriptionInfo()) != null) {
            currentSkuId = partnerSubscriptionInfo.getCurrentSkuId();
        }
        fuseSkuDetailsResponse.setCurrentSkuId(currentSkuId);
        return fuseSkuDetailsResponse;
    }

    public final Object querySkuDetailsForOffer(CommerceOffer commerceOffer, Continuation<? super FuseSkuDetailsResponse> continuation) {
        return this.billingClient.getSkuDetailForOffer(commerceOffer, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005b  */
    /* JADX WARN: Code duplicated, block: B:19:0x0080 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0081  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0081 -> B:21:0x0085). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object updatePurchaseToken(java.util.List<com.apple.android.music.commerce.model.AMPurchase> r13, kotlin.coroutines.Continuation<? super java.util.List<com.apple.android.music.commerce.model.UpdateTokenResponse>> r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof com.apple.android.music.commerce.billing.repository.BillingDataRepository.C112901
            if (r0 == 0) goto L13
            r0 = r14
            com.apple.android.music.commerce.billing.repository.BillingDataRepository$updatePurchaseToken$1 r0 = (com.apple.android.music.commerce.billing.repository.BillingDataRepository.C112901) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.commerce.billing.repository.BillingDataRepository$updatePurchaseToken$1 r0 = new com.apple.android.music.commerce.billing.repository.BillingDataRepository$updatePurchaseToken$1
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.result
            fi.a r1 = fi.EnumC18475a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L42
            if (r2 != r3) goto L3a
            java.lang.Object r12 = r0.L$3
            java.util.List r12 = (java.util.List) r12
            java.lang.Object r13 = r0.L$2
            java.util.Iterator r13 = (java.util.Iterator) r13
            java.lang.Object r2 = r0.L$1
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r4 = r0.L$0
            com.apple.android.music.commerce.billing.repository.BillingDataRepository r4 = (com.apple.android.music.commerce.billing.repository.BillingDataRepository) r4
            ai.C8541r.m11034b(r14)
            r9 = r0
            r0 = r13
            r13 = r4
            goto L85
        L3a:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L42:
            ai.C8541r.m11034b(r14)
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.Iterator r13 = r13.iterator()
            r9 = r13
            r13 = r12
            r12 = r14
            r14 = r9
            r9 = r0
        L55:
            boolean r0 = r14.hasNext()
            if (r0 == 0) goto L8b
            java.lang.Object r0 = r14.next()
            com.apple.android.music.commerce.model.AMPurchase r0 = (com.apple.android.music.commerce.model.AMPurchase) r0
            com.apple.android.music.commerce.billing.network.CommerceApi r4 = r13.commerceApi
            java.lang.String r5 = r0.getSku()
            java.lang.String r6 = r0.getPurchaseToken()
            r9.L$0 = r13
            r9.L$1 = r12
            r9.L$2 = r14
            r9.L$3 = r12
            r9.label = r3
            r7 = 0
            r8 = 0
            r10 = 12
            r11 = 0
            java.lang.Object r0 = com.apple.android.music.commerce.billing.network.CommerceApi.DefaultImpls.updateToken$default(r4, r5, r6, r7, r8, r9, r10, r11)
            if (r0 != r1) goto L81
            return r1
        L81:
            r2 = r0
            r0 = r14
            r14 = r2
            r2 = r12
        L85:
            r12.add(r14)
            r14 = r0
            r12 = r2
            goto L55
        L8b:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.commerce.billing.repository.BillingDataRepository.updatePurchaseToken(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object updatePurchaseToken(AMPurchase aMPurchase, Continuation<? super UpdateTokenResponse> continuation) {
        return CommerceApi.DefaultImpls.updateToken$default(this.commerceApi, aMPurchase.getSku(), aMPurchase.getPurchaseToken(), null, null, continuation, 12, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object querySkuDetails(String str, Continuation<? super FuseSkuDetailsResponse> continuation) {
        C112893 c112893;
        if (continuation instanceof C112893) {
            c112893 = (C112893) continuation;
            int i10 = c112893.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c112893.label = i10 - Integer.MIN_VALUE;
            } else {
                c112893 = new C112893(continuation);
            }
        } else {
            c112893 = new C112893(continuation);
        }
        Object skuDetails = c112893.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c112893.label;
        if (i11 == 0) {
            C8541r.m11034b(skuDetails);
            ArrayList arrayList = new ArrayList();
            CommerceOffer commerceOffer = new CommerceOffer();
            commerceOffer.setSkuId(str);
            arrayList.add(commerceOffer);
            FuseBillingClient fuseBillingClient = this.billingClient;
            c112893.label = 1;
            skuDetails = fuseBillingClient.getSkuDetails(arrayList, c112893);
            if (skuDetails == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(skuDetails);
        }
        FuseSkuDetailsResponse fuseSkuDetailsResponse = (FuseSkuDetailsResponse) skuDetails;
        Objects.toString(fuseSkuDetailsResponse.getSkuList());
        return fuseSkuDetailsResponse;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009d  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object querySkuDetails(Continuation<? super FuseSkuDetailsResponse> continuation) {
        C112871 c112871;
        CommerceOffersResponse commerceOffersResponse;
        UserInfo userInfo;
        boolean zIsStudent;
        UserInfo userInfo2;
        PartnerSubscriptionInfo partnerSubscriptionInfo;
        if (continuation instanceof C112871) {
            c112871 = (C112871) continuation;
            int i10 = c112871.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c112871.label = i10 - Integer.MIN_VALUE;
            } else {
                c112871 = new C112871(continuation);
            }
        } else {
            c112871 = new C112871(continuation);
        }
        Object offers = c112871.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c112871.label;
        String currentSkuId = null;
        if (i11 == 0) {
            C8541r.m11034b(offers);
            CommerceApi commerceApi = this.commerceApi;
            c112871.L$0 = this;
            c112871.label = 1;
            offers = commerceApi.getOffers(c112871);
            if (offers != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            this = (BillingDataRepository) c112871.L$0;
            C8541r.m11034b(offers);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            commerceOffersResponse = (CommerceOffersResponse) c112871.L$0;
            C8541r.m11034b(offers);
        }
        FuseSkuDetailsResponse fuseSkuDetailsResponse = (FuseSkuDetailsResponse) offers;
        Objects.toString(fuseSkuDetailsResponse.getSkuList());
        fuseSkuDetailsResponse.setDefaultSkuId(commerceOffersResponse.getDefaultSkuId());
        fuseSkuDetailsResponse.setStudentVerificationUrl(commerceOffersResponse.getStudentVerificationUrl());
        userInfo = commerceOffersResponse.getUserInfo();
        if (userInfo != null) {
            zIsStudent = userInfo.isStudent();
        } else {
            zIsStudent = false;
        }
        fuseSkuDetailsResponse.setVerifiedStudent(zIsStudent);
        userInfo2 = commerceOffersResponse.getUserInfo();
        if (userInfo2 != null && (partnerSubscriptionInfo = userInfo2.getPartnerSubscriptionInfo()) != null) {
            currentSkuId = partnerSubscriptionInfo.getCurrentSkuId();
        }
        fuseSkuDetailsResponse.setCurrentSkuId(currentSkuId);
        return fuseSkuDetailsResponse;
        CommerceOffersResponse commerceOffersResponse2 = (CommerceOffersResponse) offers;
        List<CommerceOffer> offers2 = commerceOffersResponse2 != null ? commerceOffersResponse2.getOffers() : null;
        if (offers2 != null) {
            new Integer(offers2.size());
        }
        List<CommerceOffer> list = offers2;
        if (list == null || list.isEmpty()) {
            return null;
        }
        FuseBillingClient fuseBillingClient = this.billingClient;
        c112871.L$0 = commerceOffersResponse2;
        c112871.label = 2;
        Object skuDetails = fuseBillingClient.getSkuDetails(offers2, c112871);
        if (skuDetails != enumC18475a) {
            offers = skuDetails;
            commerceOffersResponse = commerceOffersResponse2;
            FuseSkuDetailsResponse fuseSkuDetailsResponse2 = (FuseSkuDetailsResponse) offers;
            Objects.toString(fuseSkuDetailsResponse2.getSkuList());
            fuseSkuDetailsResponse2.setDefaultSkuId(commerceOffersResponse.getDefaultSkuId());
            fuseSkuDetailsResponse2.setStudentVerificationUrl(commerceOffersResponse.getStudentVerificationUrl());
            userInfo = commerceOffersResponse.getUserInfo();
            if (userInfo != null) {
                zIsStudent = userInfo.isStudent();
            } else {
                zIsStudent = false;
            }
            fuseSkuDetailsResponse2.setVerifiedStudent(zIsStudent);
            userInfo2 = commerceOffersResponse.getUserInfo();
            if (userInfo2 != null) {
                currentSkuId = partnerSubscriptionInfo.getCurrentSkuId();
            }
            fuseSkuDetailsResponse2.setCurrentSkuId(currentSkuId);
            return fuseSkuDetailsResponse2;
        }
        return enumC18475a;
    }
}
