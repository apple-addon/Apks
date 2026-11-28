package com.apple.android.music.commerce.billing.repository;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u000e\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001%B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u000eH\u0096@¢\u0006\u0004\b\u0014\u0010\u0015J0\u0010\u001a\u001a\u00020\u0010*\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e0\u0018H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\u001dJ\u0017\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient;", "Lcom/apple/android/music/commerce/billing/repository/FuseBillingClient;", "Lcom/android/billingclient/api/a;", "googleBillingClient", "<init>", "(Lcom/android/billingclient/api/a;)V", "", "productType", "", "fromServer", "Lcom/apple/android/music/commerce/model/AMPurchase$PurchaseResult;", "getPurchase", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/apple/android/music/commerce/model/CommerceOffer;", "commerceOffersList", "Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;", "getSkuDetails", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "commerceOffer", "getSkuDetailForOffer", "(Lcom/apple/android/music/commerce/model/CommerceOffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/android/billingclient/api/f;", "productDetailsParams", "", "skuIdToCommerceOfferMap", "querySkuDetails", "(Lcom/android/billingclient/api/a;Lcom/android/billingclient/api/f;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isServiceReady", "()Z", "isProductTypeFeatureSupported", "feature", "isFeatureAvailable", "(Ljava/lang/String;)Z", "Lcom/android/billingclient/api/a;", "getGoogleBillingClient", "()Lcom/android/billingclient/api/a;", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GoogleBillingClient implements com.apple.android.music.commerce.billing.repository.FuseBillingClient {
    public static final int $stable = 0;
    public static final com.apple.android.music.commerce.billing.repository.GoogleBillingClient.Companion Companion = null;
    private static final java.lang.String TAG = null;
    private final com.android.billingclient.api.a googleBillingClient;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/commerce/billing/repository/GoogleBillingClient$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
            com.apple.android.music.commerce.billing.repository.GoogleBillingClient$Companion r0 = new com.apple.android.music.commerce.billing.repository.GoogleBillingClient$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.commerce.billing.repository.GoogleBillingClient.Companion = r0
            r0 = 8
            com.apple.android.music.commerce.billing.repository.GoogleBillingClient.$stable = r0
            java.lang.String r0 = "GoogleBillingClient"
            com.apple.android.music.commerce.billing.repository.GoogleBillingClient.TAG = r0
            return
    }

    public GoogleBillingClient(com.android.billingclient.api.a r2) {
            r1 = this;
            java.lang.String r0 = "googleBillingClient"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.googleBillingClient = r2
            return
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.commerce.billing.repository.GoogleBillingClient.TAG
            return r0
    }

    public final com.android.billingclient.api.a getGoogleBillingClient() {
            r0 = this;
            com.android.billingclient.api.a r0 = r0.googleBillingClient
            return r0
    }

    @Override // com.apple.android.music.commerce.billing.repository.FuseBillingClient
    public java.lang.Object getPurchase(java.lang.String r8, boolean r9, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.model.AMPurchase.PurchaseResult> r10) {
            r7 = this;
            java.lang.String r9 = com.apple.android.music.commerce.billing.repository.GoogleBillingClient.TAG
            ei.g r0 = new ei.g
            kotlin.coroutines.Continuation r10 = com.apple.android.music.library3.W.c(r10)
            r0.<init>(r10)
            boolean r10 = r7.isProductTypeFeatureSupported()
            if (r10 == 0) goto L54
            com.android.billingclient.api.a r7 = r7.googleBillingClient
            if (r8 == 0) goto L4c
            com.apple.android.music.commerce.billing.repository.GoogleBillingClient$getPurchase$2$1 r9 = new com.apple.android.music.commerce.billing.repository.GoogleBillingClient$getPurchase$2$1
            r9.<init>(r0)
            com.android.billingclient.api.b r7 = (com.android.billingclient.api.b) r7
            r7.getClass()
            s6.z r1 = new s6.z
            r1.<init>(r7, r9, r8)
            Re.N1 r4 = new Re.N1
            r4.<init>(r7, r9)
            android.os.Handler r5 = r7.i()
            java.util.concurrent.ExecutorService r6 = r7.g()
            r2 = 30000(0x7530, double:1.4822E-319)
            java.util.concurrent.Future r8 = com.android.billingclient.api.b.h(r1, r2, r4, r5, r6)
            if (r8 != 0) goto L5d
            com.android.billingclient.api.d r8 = r7.l()
            com.google.android.gms.internal.play_billing.A2 r10 = com.google.android.gms.internal.play_billing.A2.zzy
            r1 = 9
            r7.u(r1, r8, r10)
            com.google.android.gms.internal.play_billing.A r7 = com.google.android.gms.internal.play_billing.D.f53943b
            com.google.android.gms.internal.play_billing.J r7 = com.google.android.gms.internal.play_billing.J.f53966e
            r9.onQueryPurchasesResponse(r8, r7)
            goto L5d
        L4c:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "Product type must be set"
            r7.<init>(r8)
            throw r7
        L54:
            java.lang.String r7 = "getPurchase: error! NA as feature not supported"
            int r7 = android.util.Log.e(r9, r7)
            Nj.K.c(r7)
        L5d:
            java.lang.Object r7 = r0.a()
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            return r7
    }

    @Override // com.apple.android.music.commerce.billing.repository.FuseBillingClient
    public java.lang.Object getSkuDetailForOffer(com.apple.android.music.commerce.model.CommerceOffer r6, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.model.FuseSkuDetailsResponse> r7) {
            r5 = this;
            java.lang.String r0 = com.apple.android.music.commerce.billing.repository.GoogleBillingClient.TAG
            if (r6 == 0) goto L7
            r6.getSkuId()
        L7:
            r1 = 0
            if (r6 == 0) goto Lf
            java.lang.String r2 = r6.getSkuId()
            goto L10
        Lf:
            r2 = r1
        L10:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "getSkuDetails: got commerce offer "
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r3 = 0
            R6.b.f(r0, r2, r3)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.android.billingclient.api.f$b$a r2 = new com.android.billingclient.api.f$b$a
            r2.<init>()
            java.lang.String r3 = "subs"
            r2.f37713b = r3
            if (r6 == 0) goto L36
            java.lang.String r1 = r6.getSkuId()
        L36:
            kotlin.jvm.internal.l.d(r1)
            r2.f37712a = r1
            com.android.billingclient.api.f$b r1 = r2.a()
            r0.add(r1)
            com.android.billingclient.api.f$a r1 = new com.android.billingclient.api.f$a
            r1.<init>()
            r1.b(r0)
            com.android.billingclient.api.f r0 = r1.a()
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            java.lang.String r2 = r6.getSkuId()
            kotlin.jvm.internal.l.d(r2)
            r1.put(r2, r6)
            com.android.billingclient.api.a r6 = r5.googleBillingClient
            java.lang.Object r5 = r5.querySkuDetails(r6, r0, r1, r7)
            return r5
    }

    @Override // com.apple.android.music.commerce.billing.repository.FuseBillingClient
    public java.lang.Object getSkuDetails(java.util.List<? extends com.apple.android.music.commerce.model.CommerceOffer> r8, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.model.FuseSkuDetailsResponse> r9) {
            r7 = this;
            if (r8 == 0) goto Lb
            int r0 = r8.size()
            java.lang.Integer r1 = new java.lang.Integer
            r1.<init>(r0)
        Lb:
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            if (r8 == 0) goto L30
            r1 = r8
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L19:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L30
            java.lang.Object r2 = r1.next()
            com.apple.android.music.commerce.model.CommerceOffer r2 = (com.apple.android.music.commerce.model.CommerceOffer) r2
            java.lang.String r3 = r2.getSkuId()
            kotlin.jvm.internal.l.d(r3)
            r0.put(r3, r2)
            goto L19
        L30:
            boolean r1 = r7.isProductTypeFeatureSupported()
            if (r1 == 0) goto Lb1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            if (r8 == 0) goto L83
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.Iterator r8 = r8.iterator()
        L43:
            boolean r2 = r8.hasNext()
            if (r2 == 0) goto L83
            java.lang.Object r2 = r8.next()
            com.apple.android.music.commerce.model.CommerceOffer r2 = (com.apple.android.music.commerce.model.CommerceOffer) r2
            java.lang.String r3 = com.apple.android.music.commerce.billing.repository.GoogleBillingClient.TAG
            r2.getSkuId()
            java.lang.String r4 = r2.getSkuId()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = " getSkuDetails: new productIdList got commerce offer "
            r5.<init>(r6)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            r5 = 0
            R6.b.f(r3, r4, r5)
            java.lang.String r2 = r2.getSkuId()
            if (r2 == 0) goto L43
            com.android.billingclient.api.f$b$a r3 = new com.android.billingclient.api.f$b$a
            r3.<init>()
            java.lang.String r4 = "subs"
            r3.f37713b = r4
            r3.f37712a = r2
            com.android.billingclient.api.f$b r2 = r3.a()
            r1.add(r2)
            goto L43
        L83:
            boolean r8 = r1.isEmpty()
            if (r8 != 0) goto L9c
            com.android.billingclient.api.f$a r8 = new com.android.billingclient.api.f$a
            r8.<init>()
            r8.b(r1)
            com.android.billingclient.api.f r8 = r8.a()
            com.android.billingclient.api.a r1 = r7.googleBillingClient
            java.lang.Object r7 = r7.querySkuDetails(r1, r8, r0, r9)
            return r7
        L9c:
            java.lang.String r2 = com.apple.android.music.commerce.billing.repository.GoogleBillingClient.TAG
            W6.a r0 = R6.b.f16945b
            if (r0 != 0) goto La3
            goto Lab
        La3:
            r5 = 0
            r1 = 5
            java.lang.String r3 = "getSkuDetails: Error! Not able to find appleProductIdList, sending empty response "
            r4 = 0
            r0.a(r1, r2, r3, r4, r5)
        Lab:
            com.apple.android.music.commerce.model.FuseSkuDetailsResponse r7 = new com.apple.android.music.commerce.model.FuseSkuDetailsResponse
            r7.<init>()
            return r7
        Lb1:
            com.apple.android.music.commerce.model.FuseSkuDetailsResponse r7 = new com.apple.android.music.commerce.model.FuseSkuDetailsResponse
            r7.<init>()
            return r7
    }

    @Override // com.apple.android.music.commerce.billing.repository.FuseBillingClient
    public boolean isFeatureAvailable(java.lang.String r18) {
            r17 = this;
            r0 = r17
            r1 = r18
            java.lang.String r2 = "feature"
            kotlin.jvm.internal.l.g(r1, r2)
            com.android.billingclient.api.a r2 = r0.googleBillingClient
            com.android.billingclient.api.b r2 = (com.android.billingclient.api.b) r2
            boolean r3 = r2.H()
            java.lang.String r4 = "BillingClient"
            r6 = 1
            r7 = 5
            if (r3 != 0) goto L36
            com.android.billingclient.api.d r1 = com.android.billingclient.api.i.f37737j
            com.google.android.gms.internal.play_billing.A2 r3 = com.google.android.gms.internal.play_billing.A2.zzb
            int r8 = r1.f37672a
            if (r8 == 0) goto L26
            r2.u(r7, r1, r3)
        L22:
            r16 = 0
            goto L250
        L26:
            int r3 = p377s6.O.f75262a     // Catch: java.lang.Throwable -> L32
            com.google.android.gms.internal.play_billing.F2 r3 = com.google.android.gms.internal.play_billing.F2.zza     // Catch: java.lang.Throwable -> L32
            com.google.android.gms.internal.play_billing.x2 r3 = p377s6.O.c(r7, r3)     // Catch: java.lang.Throwable -> L32
            r2.C(r3)     // Catch: java.lang.Throwable -> L32
            goto L22
        L32:
            com.google.android.gms.internal.play_billing.C.h(r4)
            goto L22
        L36:
            com.android.billingclient.api.d r3 = com.android.billingclient.api.i.f37728a
            int r3 = r1.hashCode()
            r11 = 7
            r12 = 8
            r13 = 9
            r14 = 10
            r15 = 11
            r16 = 0
            r5 = 12
            r9 = 13
            r8 = 14
            r10 = 2
            switch(r3) {
                case -422092961: goto L10a;
                case 96321: goto L100;
                case 97314: goto Lf6;
                case 98307: goto Lec;
                case 99300: goto Le2;
                case 100293: goto Ld8;
                case 101286: goto Lce;
                case 102279: goto Lc4;
                case 103272: goto Lba;
                case 104265: goto Laf;
                case 105258: goto La4;
                case 106251: goto L99;
                case 107244: goto L8e;
                case 108237: goto L82;
                case 109230: goto L76;
                case 110223: goto L6a;
                case 207616302: goto L5f;
                case 1987365622: goto L53;
                default: goto L51;
            }
        L51:
            goto L114
        L53:
            java.lang.String r3 = "subscriptions"
            boolean r3 = r1.equals(r3)
            if (r3 == 0) goto L114
            r3 = r16
            goto L115
        L5f:
            java.lang.String r3 = "priceChangeConfirmation"
            boolean r3 = r1.equals(r3)
            if (r3 == 0) goto L114
            r3 = r10
            goto L115
        L6a:
            java.lang.String r3 = "ooo"
            boolean r3 = r1.equals(r3)
            if (r3 == 0) goto L114
            r3 = 17
            goto L115
        L76:
            java.lang.String r3 = "nnn"
            boolean r3 = r1.equals(r3)
            if (r3 == 0) goto L114
            r3 = 16
            goto L115
        L82:
            java.lang.String r3 = "mmm"
            boolean r3 = r1.equals(r3)
            if (r3 == 0) goto L114
            r3 = 15
            goto L115
        L8e:
            java.lang.String r3 = "lll"
            boolean r3 = r1.equals(r3)
            if (r3 == 0) goto L114
            r3 = r8
            goto L115
        L99:
            java.lang.String r3 = "kkk"
            boolean r3 = r1.equals(r3)
            if (r3 == 0) goto L114
            r3 = r9
            goto L115
        La4:
            java.lang.String r3 = "jjj"
            boolean r3 = r1.equals(r3)
            if (r3 == 0) goto L114
            r3 = r5
            goto L115
        Laf:
            java.lang.String r3 = "iii"
            boolean r3 = r1.equals(r3)
            if (r3 == 0) goto L114
            r3 = r15
            goto L115
        Lba:
            java.lang.String r3 = "hhh"
            boolean r3 = r1.equals(r3)
            if (r3 == 0) goto L114
            r3 = r14
            goto L115
        Lc4:
            java.lang.String r3 = "ggg"
            boolean r3 = r1.equals(r3)
            if (r3 == 0) goto L114
            r3 = r13
            goto L115
        Lce:
            java.lang.String r3 = "fff"
            boolean r3 = r1.equals(r3)
            if (r3 == 0) goto L114
            r3 = r12
            goto L115
        Ld8:
            java.lang.String r3 = "eee"
            boolean r3 = r1.equals(r3)
            if (r3 == 0) goto L114
            r3 = r11
            goto L115
        Le2:
            java.lang.String r3 = "ddd"
            boolean r3 = r1.equals(r3)
            if (r3 == 0) goto L114
            r3 = r7
            goto L115
        Lec:
            java.lang.String r3 = "ccc"
            boolean r3 = r1.equals(r3)
            if (r3 == 0) goto L114
            r3 = 6
            goto L115
        Lf6:
            java.lang.String r3 = "bbb"
            boolean r3 = r1.equals(r3)
            if (r3 == 0) goto L114
            r3 = 3
            goto L115
        L100:
            java.lang.String r3 = "aaa"
            boolean r3 = r1.equals(r3)
            if (r3 == 0) goto L114
            r3 = 4
            goto L115
        L10a:
            java.lang.String r3 = "subscriptionsUpdate"
            boolean r3 = r1.equals(r3)
            if (r3 == 0) goto L114
            r3 = r6
            goto L115
        L114:
            r3 = -1
        L115:
            switch(r3) {
                case 0: goto L242;
                case 1: goto L232;
                case 2: goto L222;
                case 3: goto L213;
                case 4: goto L203;
                case 5: goto L1f4;
                case 6: goto L1e5;
                case 7: goto L1d5;
                case 8: goto L1c5;
                case 9: goto L1b5;
                case 10: goto L1a5;
                case 11: goto L195;
                case 12: goto L185;
                case 13: goto L173;
                case 14: goto L161;
                case 15: goto L14f;
                case 16: goto L13d;
                case 17: goto L12b;
                default: goto L118;
            }
        L118:
            java.lang.String r3 = "Unsupported feature: "
            r3.concat(r1)
            int r1 = com.google.android.gms.internal.play_billing.C.f53942a
            android.util.Log.isLoggable(r4, r7)
            com.android.billingclient.api.d r1 = com.android.billingclient.api.i.f37750y
            com.google.android.gms.internal.play_billing.A2 r3 = com.google.android.gms.internal.play_billing.A2.zzH
            r2.t(r6, r1, r3)
            goto L250
        L12b:
            boolean r1 = r2.f37627C
            if (r1 == 0) goto L132
            com.android.billingclient.api.d r1 = com.android.billingclient.api.i.f37736i
            goto L134
        L132:
            com.android.billingclient.api.d r1 = com.android.billingclient.api.i.f37744r
        L134:
            com.google.android.gms.internal.play_billing.A2 r3 = com.google.android.gms.internal.play_billing.A2.zzbM
            r4 = 22
            r2.t(r4, r1, r3)
            goto L250
        L13d:
            boolean r1 = r2.f37626B
            if (r1 == 0) goto L144
            com.android.billingclient.api.d r1 = com.android.billingclient.api.i.f37736i
            goto L146
        L144:
            com.android.billingclient.api.d r1 = com.android.billingclient.api.i.f37749x
        L146:
            com.google.android.gms.internal.play_billing.A2 r3 = com.google.android.gms.internal.play_billing.A2.zzbH
            r4 = 21
            r2.t(r4, r1, r3)
            goto L250
        L14f:
            boolean r1 = r2.f37625A
            if (r1 == 0) goto L156
            com.android.billingclient.api.d r1 = com.android.billingclient.api.i.f37736i
            goto L158
        L156:
            com.android.billingclient.api.d r1 = com.android.billingclient.api.i.w
        L158:
            com.google.android.gms.internal.play_billing.A2 r3 = com.google.android.gms.internal.play_billing.A2.zzbo
            r4 = 20
            r2.t(r4, r1, r3)
            goto L250
        L161:
            boolean r1 = r2.f37656z
            if (r1 == 0) goto L168
            com.android.billingclient.api.d r1 = com.android.billingclient.api.i.f37736i
            goto L16a
        L168:
            com.android.billingclient.api.d r1 = com.android.billingclient.api.i.f37748v
        L16a:
            com.google.android.gms.internal.play_billing.A2 r3 = com.google.android.gms.internal.play_billing.A2.zzaZ
            r4 = 19
            r2.t(r4, r1, r3)
            goto L250
        L173:
            boolean r1 = r2.f37625A
            if (r1 == 0) goto L17a
            com.android.billingclient.api.d r1 = com.android.billingclient.api.i.f37736i
            goto L17c
        L17a:
            com.android.billingclient.api.d r1 = com.android.billingclient.api.i.f37747u
        L17c:
            com.google.android.gms.internal.play_billing.A2 r3 = com.google.android.gms.internal.play_billing.A2.zzaE
            r4 = 18
            r2.t(r4, r1, r3)
            goto L250
        L185:
            boolean r1 = r2.f37655y
            if (r1 == 0) goto L18c
            com.android.billingclient.api.d r1 = com.android.billingclient.api.i.f37736i
            goto L18e
        L18c:
            com.android.billingclient.api.d r1 = com.android.billingclient.api.i.f37725D
        L18e:
            com.google.android.gms.internal.play_billing.A2 r3 = com.google.android.gms.internal.play_billing.A2.zzan
            r2.t(r8, r1, r3)
            goto L250
        L195:
            boolean r1 = r2.f37654x
            if (r1 == 0) goto L19c
            com.android.billingclient.api.d r1 = com.android.billingclient.api.i.f37736i
            goto L19e
        L19c:
            com.android.billingclient.api.d r1 = com.android.billingclient.api.i.f37724C
        L19e:
            com.google.android.gms.internal.play_billing.A2 r3 = com.google.android.gms.internal.play_billing.A2.zzah
            r2.t(r9, r1, r3)
            goto L250
        L1a5:
            boolean r1 = r2.f37653v
            if (r1 == 0) goto L1ac
            com.android.billingclient.api.d r1 = com.android.billingclient.api.i.f37736i
            goto L1ae
        L1ac:
            com.android.billingclient.api.d r1 = com.android.billingclient.api.i.f37722A
        L1ae:
            com.google.android.gms.internal.play_billing.A2 r3 = com.google.android.gms.internal.play_billing.A2.zzG
            r2.t(r5, r1, r3)
            goto L250
        L1b5:
            boolean r1 = r2.f37653v
            if (r1 == 0) goto L1bc
            com.android.billingclient.api.d r1 = com.android.billingclient.api.i.f37736i
            goto L1be
        L1bc:
            com.android.billingclient.api.d r1 = com.android.billingclient.api.i.f37751z
        L1be:
            com.google.android.gms.internal.play_billing.A2 r3 = com.google.android.gms.internal.play_billing.A2.zzF
            r2.t(r15, r1, r3)
            goto L250
        L1c5:
            boolean r1 = r2.f37652u
            if (r1 == 0) goto L1cc
            com.android.billingclient.api.d r1 = com.android.billingclient.api.i.f37736i
            goto L1ce
        L1cc:
            com.android.billingclient.api.d r1 = com.android.billingclient.api.i.f37745s
        L1ce:
            com.google.android.gms.internal.play_billing.A2 r3 = com.google.android.gms.internal.play_billing.A2.zzt
            r2.t(r14, r1, r3)
            goto L250
        L1d5:
            boolean r1 = r2.f37651t
            if (r1 == 0) goto L1dc
            com.android.billingclient.api.d r1 = com.android.billingclient.api.i.f37736i
            goto L1de
        L1dc:
            com.android.billingclient.api.d r1 = com.android.billingclient.api.i.f37742p
        L1de:
            com.google.android.gms.internal.play_billing.A2 r3 = com.google.android.gms.internal.play_billing.A2.zzai
            r2.t(r13, r1, r3)
            goto L250
        L1e5:
            boolean r1 = r2.f37651t
            if (r1 == 0) goto L1ec
            com.android.billingclient.api.d r1 = com.android.billingclient.api.i.f37736i
            goto L1ee
        L1ec:
            com.android.billingclient.api.d r1 = com.android.billingclient.api.i.f37742p
        L1ee:
            com.google.android.gms.internal.play_billing.A2 r3 = com.google.android.gms.internal.play_billing.A2.zzs
            r2.t(r12, r1, r3)
            goto L250
        L1f4:
            boolean r1 = r2.f37649r
            if (r1 == 0) goto L1fb
            com.android.billingclient.api.d r1 = com.android.billingclient.api.i.f37736i
            goto L1fd
        L1fb:
            com.android.billingclient.api.d r1 = com.android.billingclient.api.i.f37743q
        L1fd:
            com.google.android.gms.internal.play_billing.A2 r3 = com.google.android.gms.internal.play_billing.A2.zzu
            r2.t(r11, r1, r3)
            goto L250
        L203:
            boolean r1 = r2.f37650s
            if (r1 == 0) goto L20a
            com.android.billingclient.api.d r1 = com.android.billingclient.api.i.f37736i
            goto L20c
        L20a:
            com.android.billingclient.api.d r1 = com.android.billingclient.api.i.f37741o
        L20c:
            com.google.android.gms.internal.play_billing.A2 r3 = com.google.android.gms.internal.play_billing.A2.zzE
            r4 = 6
            r2.t(r4, r1, r3)
            goto L250
        L213:
            boolean r1 = r2.f37648q
            if (r1 == 0) goto L21a
            com.android.billingclient.api.d r1 = com.android.billingclient.api.i.f37736i
            goto L21c
        L21a:
            com.android.billingclient.api.d r1 = com.android.billingclient.api.i.f37746t
        L21c:
            com.google.android.gms.internal.play_billing.A2 r3 = com.google.android.gms.internal.play_billing.A2.zzD
            r2.t(r7, r1, r3)
            goto L250
        L222:
            boolean r1 = r2.f37646o
            if (r1 == 0) goto L229
            com.android.billingclient.api.d r1 = com.android.billingclient.api.i.f37736i
            goto L22b
        L229:
            com.android.billingclient.api.d r1 = com.android.billingclient.api.i.f37740n
        L22b:
            com.google.android.gms.internal.play_billing.A2 r3 = com.google.android.gms.internal.play_billing.A2.zzI
            r4 = 4
            r2.t(r4, r1, r3)
            goto L250
        L232:
            boolean r1 = r2.l
            if (r1 == 0) goto L239
            com.android.billingclient.api.d r1 = com.android.billingclient.api.i.f37736i
            goto L23b
        L239:
            com.android.billingclient.api.d r1 = com.android.billingclient.api.i.f37739m
        L23b:
            com.google.android.gms.internal.play_billing.A2 r3 = com.google.android.gms.internal.play_billing.A2.zzj
            r4 = 3
            r2.t(r4, r1, r3)
            goto L250
        L242:
            boolean r1 = r2.f37643k
            if (r1 == 0) goto L249
            com.android.billingclient.api.d r1 = com.android.billingclient.api.i.f37736i
            goto L24b
        L249:
            com.android.billingclient.api.d r1 = com.android.billingclient.api.i.l
        L24b:
            com.google.android.gms.internal.play_billing.A2 r3 = com.google.android.gms.internal.play_billing.A2.zzi
            r2.t(r10, r1, r3)
        L250:
            int r1 = r1.f37672a
            com.android.billingclient.api.a r0 = r0.googleBillingClient
            com.android.billingclient.api.b r0 = (com.android.billingclient.api.b) r0
            r0.J()
            if (r1 != 0) goto L25c
            return r6
        L25c:
            return r16
    }

    public final boolean isProductTypeFeatureSupported() {
            r1 = this;
            java.lang.String r0 = "fff"
            r1.isFeatureAvailable(r0)
            boolean r1 = r1.isFeatureAvailable(r0)
            return r1
    }

    @Override // com.apple.android.music.commerce.billing.repository.FuseBillingClient
    public boolean isServiceReady() {
            r0 = this;
            com.android.billingclient.api.a r0 = r0.googleBillingClient
            com.android.billingclient.api.b r0 = (com.android.billingclient.api.b) r0
            boolean r0 = r0.J()
            return r0
    }

    public final java.lang.Object querySkuDetails(com.android.billingclient.api.a r4, com.android.billingclient.api.f r5, java.util.Map<java.lang.String, ? extends com.apple.android.music.commerce.model.CommerceOffer> r6, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.model.FuseSkuDetailsResponse> r7) {
            r3 = this;
            ei.g r3 = new ei.g
            kotlin.coroutines.Continuation r7 = com.apple.android.music.library3.W.c(r7)
            r3.<init>(r7)
            java.lang.String r7 = com.apple.android.music.commerce.billing.repository.GoogleBillingClient.TAG
            r6.size()
            int r0 = r6.size()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "querySkuDetails: skuIdToCommerceOfferMap = "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = 0
            R6.b.f(r7, r0, r1)
            com.apple.android.music.commerce.billing.repository.GoogleBillingClient$querySkuDetails$2$1 r7 = new com.apple.android.music.commerce.billing.repository.GoogleBillingClient$querySkuDetails$2$1
            r7.<init>(r3, r6)
            r4.d(r5, r7)
            java.lang.Object r3 = r3.a()
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            return r3
    }
}
