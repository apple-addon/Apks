package com.apple.android.music.commerce.billing.repository;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\fJ\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0086@¢\u0006\u0002\u0010\u000fJ\u0018\u0010\r\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0086@¢\u0006\u0002\u0010\u0012J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0014H\u0086@¢\u0006\u0002\u0010\u0015J\u0016\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0018H\u0086@¢\u0006\u0002\u0010\u0019J$\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001bH\u0086@¢\u0006\u0002\u0010\u001fJ\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u001c2\u0006\u0010 \u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010!J\u000e\u0010\"\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/apple/android/music/commerce/billing/repository/BillingDataRepository;", "", "billingClient", "Lcom/apple/android/music/commerce/billing/repository/FuseBillingClient;", "commerceApi", "Lcom/apple/android/music/commerce/billing/network/CommerceApi;", "<init>", "(Lcom/apple/android/music/commerce/billing/repository/FuseBillingClient;Lcom/apple/android/music/commerce/billing/network/CommerceApi;)V", "queryPurchases", "Lcom/apple/android/music/commerce/model/AMPurchase$PurchaseResult;", "fromServer", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "querySkuDetails", "Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "commerceResponse", "Lcom/apple/android/music/commerce/model/CommerceOffersResponse;", "(Lcom/apple/android/music/commerce/model/CommerceOffersResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sku", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "querySkuDetailsForOffer", "commerceOffer", "Lcom/apple/android/music/commerce/model/CommerceOffer;", "(Lcom/apple/android/music/commerce/model/CommerceOffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updatePurchaseToken", "", "Lcom/apple/android/music/commerce/model/UpdateTokenResponse;", "purchases", "Lcom/apple/android/music/commerce/model/AMPurchase;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "purchase", "(Lcom/apple/android/music/commerce/model/AMPurchase;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ackPurchases", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BillingDataRepository {
    public static final int $stable = 8;
    private final com.apple.android.music.commerce.billing.repository.FuseBillingClient billingClient;
    private final com.apple.android.music.commerce.billing.network.CommerceApi commerceApi;

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.repository.BillingDataRepository$ackPurchases$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.commerce.billing.repository.BillingDataRepository", f = "BillingDataRepository.kt", l = {111, 134}, m = "ackPurchases")
    public static final class AnonymousClass1 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.commerce.billing.repository.BillingDataRepository this$0;

        public AnonymousClass1(com.apple.android.music.commerce.billing.repository.BillingDataRepository r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.billing.repository.BillingDataRepository.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.commerce.billing.repository.BillingDataRepository r2 = r1.this$0
                java.lang.Object r1 = r2.ackPurchases(r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.repository.BillingDataRepository$querySkuDetails$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.commerce.billing.repository.BillingDataRepository", f = "BillingDataRepository.kt", l = {40, 44}, m = "querySkuDetails")
    public static final class C33521 extends p150gi.c {
        java.lang.Object L$0;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.commerce.billing.repository.BillingDataRepository this$0;

        public C33521(com.apple.android.music.commerce.billing.repository.BillingDataRepository r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.billing.repository.BillingDataRepository.C33521> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.commerce.billing.repository.BillingDataRepository r2 = r1.this$0
                java.lang.Object r1 = r2.querySkuDetails(r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.repository.BillingDataRepository$querySkuDetails$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.commerce.billing.repository.BillingDataRepository", f = "BillingDataRepository.kt", l = {62}, m = "querySkuDetails")
    public static final class AnonymousClass2 extends p150gi.c {
        java.lang.Object L$0;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.commerce.billing.repository.BillingDataRepository this$0;

        public AnonymousClass2(com.apple.android.music.commerce.billing.repository.BillingDataRepository r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.billing.repository.BillingDataRepository.AnonymousClass2> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.commerce.billing.repository.BillingDataRepository r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.querySkuDetails(r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.repository.BillingDataRepository$querySkuDetails$3, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.commerce.billing.repository.BillingDataRepository", f = "BillingDataRepository.kt", l = {78}, m = "querySkuDetails")
    public static final class AnonymousClass3 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.commerce.billing.repository.BillingDataRepository this$0;

        public AnonymousClass3(com.apple.android.music.commerce.billing.repository.BillingDataRepository r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.billing.repository.BillingDataRepository.AnonymousClass3> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.commerce.billing.repository.BillingDataRepository r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.querySkuDetails(r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.repository.BillingDataRepository$updatePurchaseToken$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.commerce.billing.repository.BillingDataRepository", f = "BillingDataRepository.kt", l = {99}, m = "updatePurchaseToken")
    public static final class C33531 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.commerce.billing.repository.BillingDataRepository this$0;

        public C33531(com.apple.android.music.commerce.billing.repository.BillingDataRepository r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.billing.repository.BillingDataRepository.C33531> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.commerce.billing.repository.BillingDataRepository r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.updatePurchaseToken(r0, r1)
                return r1
        }
    }

    public BillingDataRepository(com.apple.android.music.commerce.billing.repository.FuseBillingClient r2, com.apple.android.music.commerce.billing.network.CommerceApi r3) {
            r1 = this;
            java.lang.String r0 = "billingClient"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "commerceApi"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.billingClient = r2
            r1.commerceApi = r3
            return
    }

    public static /* synthetic */ java.lang.Object queryPurchases$default(com.apple.android.music.commerce.billing.repository.BillingDataRepository r0, boolean r1, kotlin.coroutines.Continuation r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L5
            r1 = 0
        L5:
            java.lang.Object r0 = r0.queryPurchases(r1, r2)
            return r0
    }

    public final java.lang.Object ackPurchases(kotlin.coroutines.Continuation<? super java.lang.Boolean> r11) {
            r10 = this;
            boolean r0 = r11 instanceof com.apple.android.music.commerce.billing.repository.BillingDataRepository.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r11
            com.apple.android.music.commerce.billing.repository.BillingDataRepository$ackPurchases$1 r0 = (com.apple.android.music.commerce.billing.repository.BillingDataRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.commerce.billing.repository.BillingDataRepository$ackPurchases$1 r0 = new com.apple.android.music.commerce.billing.repository.BillingDataRepository$ackPurchases$1
            r0.<init>(r10, r11)
        L18:
            java.lang.Object r11 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L50
            if (r2 == r5) goto L44
            if (r2 != r4) goto L3c
            java.lang.Object r10 = r0.L$3
            com.apple.android.music.commerce.model.AMPurchase r10 = (com.apple.android.music.commerce.model.AMPurchase) r10
            java.lang.Object r2 = r0.L$2
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r5 = r0.L$1
            kotlin.jvm.internal.B r5 = (kotlin.jvm.internal.B) r5
            java.lang.Object r6 = r0.L$0
            com.apple.android.music.commerce.billing.repository.BillingDataRepository r6 = (com.apple.android.music.commerce.billing.repository.BillingDataRepository) r6
            p020ai.r.b(r11)
            goto Lc3
        L3c:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L44:
            java.lang.Object r10 = r0.L$1
            kotlin.jvm.internal.B r10 = (kotlin.jvm.internal.B) r10
            java.lang.Object r2 = r0.L$0
            com.apple.android.music.commerce.billing.repository.BillingDataRepository r2 = (com.apple.android.music.commerce.billing.repository.BillingDataRepository) r2
            p020ai.r.b(r11)
            goto L6a
        L50:
            p020ai.r.b(r11)
            kotlin.jvm.internal.B r11 = new kotlin.jvm.internal.B
            r11.<init>()
            r0.L$0 = r10
            r0.L$1 = r11
            r0.label = r5
            r2 = 0
            java.lang.Object r2 = queryPurchases$default(r10, r2, r0, r5, r3)
            if (r2 != r1) goto L66
            goto Lc2
        L66:
            r9 = r2
            r2 = r10
            r10 = r11
            r11 = r9
        L6a:
            com.apple.android.music.commerce.model.AMPurchase$PurchaseResult r11 = (com.apple.android.music.commerce.model.AMPurchase.PurchaseResult) r11
            if (r11 == 0) goto L73
            java.util.List r5 = r11.getPurchaseList()
            goto L74
        L73:
            r5 = r3
        L74:
            java.util.Objects.toString(r5)
            if (r11 == 0) goto Lca
            java.util.List r11 = r11.getPurchaseList()
            if (r11 == 0) goto Lca
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.Iterator r11 = r11.iterator()
            r5 = r10
            r6 = r2
            r2 = r11
        L88:
            boolean r10 = r2.hasNext()
            if (r10 == 0) goto Lc9
            java.lang.Object r10 = r2.next()
            com.apple.android.music.commerce.model.AMPurchase r10 = (com.apple.android.music.commerce.model.AMPurchase) r10
            r10.isAcknowledged()
            boolean r11 = r10.isAcknowledged()
            if (r11 != 0) goto Lc3
            r10.getPurchaseToken()
            Xj.c r11 = Nj.Y.f13596a
            Xj.b r11 = Xj.b.f26480b
            Uj.d r11 = Nj.H.a(r11)
            com.apple.android.music.commerce.billing.repository.BillingDataRepository$ackPurchases$2$1 r7 = new com.apple.android.music.commerce.billing.repository.BillingDataRepository$ackPurchases$2$1
            r7.<init>(r10, r6, r5, r3)
            r8 = 3
            Nj.J0 r11 = Nj.C1699g.c(r11, r3, r3, r7, r8)
            r0.L$0 = r6
            r0.L$1 = r5
            r0.L$2 = r2
            r0.L$3 = r10
            r0.label = r4
            java.lang.Object r11 = r11.L(r0)
            if (r11 != r1) goto Lc3
        Lc2:
            return r1
        Lc3:
            boolean r11 = r5.f62965a
            java.util.Objects.toString(r10)
            goto L88
        Lc9:
            r10 = r5
        Lca:
            boolean r10 = r10.f62965a
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            return r10
    }

    public final java.lang.Object queryPurchases(boolean r3, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.model.AMPurchase.PurchaseResult> r4) {
            r2 = this;
            com.apple.android.music.commerce.billing.repository.FuseBillingClient r0 = r2.billingClient
            java.lang.String r1 = "fff"
            boolean r0 = r0.isFeatureAvailable(r1)
            if (r0 == 0) goto L13
            com.apple.android.music.commerce.billing.repository.FuseBillingClient r2 = r2.billingClient
            java.lang.String r0 = "subs"
            java.lang.Object r2 = r2.getPurchase(r0, r3, r4)
            return r2
        L13:
            r2 = 0
            return r2
    }

    public final java.lang.Object querySkuDetails(com.apple.android.music.commerce.model.CommerceOffersResponse r6, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.model.FuseSkuDetailsResponse> r7) {
            r5 = this;
            boolean r0 = r7 instanceof com.apple.android.music.commerce.billing.repository.BillingDataRepository.AnonymousClass2
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.android.music.commerce.billing.repository.BillingDataRepository$querySkuDetails$2 r0 = (com.apple.android.music.commerce.billing.repository.BillingDataRepository.AnonymousClass2) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.commerce.billing.repository.BillingDataRepository$querySkuDetails$2 r0 = new com.apple.android.music.commerce.billing.repository.BillingDataRepository$querySkuDetails$2
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.L$0
            r6 = r5
            com.apple.android.music.commerce.model.CommerceOffersResponse r6 = (com.apple.android.music.commerce.model.CommerceOffersResponse) r6
            p020ai.r.b(r7)
            goto L4d
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            p020ai.r.b(r7)
            if (r6 == 0) goto L3f
            java.util.List r7 = r6.getOffers()
            goto L40
        L3f:
            r7 = r4
        L40:
            com.apple.android.music.commerce.billing.repository.FuseBillingClient r5 = r5.billingClient
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r7 = r5.getSkuDetails(r7, r0)
            if (r7 != r1) goto L4d
            return r1
        L4d:
            com.apple.android.music.commerce.model.FuseSkuDetailsResponse r7 = (com.apple.android.music.commerce.model.FuseSkuDetailsResponse) r7
            java.util.List r5 = r7.getSkuList()
            java.util.Objects.toString(r5)
            if (r6 == 0) goto L5d
            java.lang.String r5 = r6.getDefaultSkuId()
            goto L5e
        L5d:
            r5 = r4
        L5e:
            r7.setDefaultSkuId(r5)
            if (r6 == 0) goto L68
            java.lang.String r5 = r6.getStudentVerificationUrl()
            goto L69
        L68:
            r5 = r4
        L69:
            r7.setStudentVerificationUrl(r5)
            if (r6 == 0) goto L79
            com.apple.android.music.commerce.model.UserInfo r5 = r6.getUserInfo()
            if (r5 == 0) goto L79
            boolean r5 = r5.isStudent()
            goto L7a
        L79:
            r5 = 0
        L7a:
            r7.setVerifiedStudent(r5)
            if (r6 == 0) goto L8f
            com.apple.android.music.commerce.model.UserInfo r5 = r6.getUserInfo()
            if (r5 == 0) goto L8f
            com.apple.android.music.commerce.model.PartnerSubscriptionInfo r5 = r5.getPartnerSubscriptionInfo()
            if (r5 == 0) goto L8f
            java.lang.String r4 = r5.getCurrentSkuId()
        L8f:
            r7.setCurrentSkuId(r4)
            return r7
    }

    public final java.lang.Object querySkuDetails(java.lang.String r5, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.model.FuseSkuDetailsResponse> r6) {
            r4 = this;
            boolean r0 = r6 instanceof com.apple.android.music.commerce.billing.repository.BillingDataRepository.AnonymousClass3
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.android.music.commerce.billing.repository.BillingDataRepository$querySkuDetails$3 r0 = (com.apple.android.music.commerce.billing.repository.BillingDataRepository.AnonymousClass3) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.commerce.billing.repository.BillingDataRepository$querySkuDetails$3 r0 = new com.apple.android.music.commerce.billing.repository.BillingDataRepository$querySkuDetails$3
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)
            goto L4d
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r6)
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            com.apple.android.music.commerce.model.CommerceOffer r2 = new com.apple.android.music.commerce.model.CommerceOffer
            r2.<init>()
            r2.setSkuId(r5)
            r6.add(r2)
            com.apple.android.music.commerce.billing.repository.FuseBillingClient r4 = r4.billingClient
            r0.label = r3
            java.lang.Object r6 = r4.getSkuDetails(r6, r0)
            if (r6 != r1) goto L4d
            return r1
        L4d:
            com.apple.android.music.commerce.model.FuseSkuDetailsResponse r6 = (com.apple.android.music.commerce.model.FuseSkuDetailsResponse) r6
            java.util.List r4 = r6.getSkuList()
            java.util.Objects.toString(r4)
            return r6
    }

    public final java.lang.Object querySkuDetails(kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.model.FuseSkuDetailsResponse> r9) {
            r8 = this;
            boolean r0 = r9 instanceof com.apple.android.music.commerce.billing.repository.BillingDataRepository.C33521
            if (r0 == 0) goto L13
            r0 = r9
            com.apple.android.music.commerce.billing.repository.BillingDataRepository$querySkuDetails$1 r0 = (com.apple.android.music.commerce.billing.repository.BillingDataRepository.C33521) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.commerce.billing.repository.BillingDataRepository$querySkuDetails$1 r0 = new com.apple.android.music.commerce.billing.repository.BillingDataRepository$querySkuDetails$1
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3f
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r8 = r0.L$0
            com.apple.android.music.commerce.model.CommerceOffersResponse r8 = (com.apple.android.music.commerce.model.CommerceOffersResponse) r8
            p020ai.r.b(r9)
            goto L80
        L2f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L37:
            java.lang.Object r8 = r0.L$0
            com.apple.android.music.commerce.billing.repository.BillingDataRepository r8 = (com.apple.android.music.commerce.billing.repository.BillingDataRepository) r8
            p020ai.r.b(r9)
            goto L4f
        L3f:
            p020ai.r.b(r9)
            com.apple.android.music.commerce.billing.network.CommerceApi r9 = r8.commerceApi
            r0.L$0 = r8
            r0.label = r4
            java.lang.Object r9 = r9.getOffers(r0)
            if (r9 != r1) goto L4f
            goto L7c
        L4f:
            com.apple.android.music.commerce.model.CommerceOffersResponse r9 = (com.apple.android.music.commerce.model.CommerceOffersResponse) r9
            if (r9 == 0) goto L58
            java.util.List r2 = r9.getOffers()
            goto L59
        L58:
            r2 = r5
        L59:
            if (r2 == 0) goto L64
            int r4 = r2.size()
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r4)
        L64:
            r4 = r2
            java.util.Collection r4 = (java.util.Collection) r4
            if (r4 == 0) goto Lba
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L70
            goto Lba
        L70:
            com.apple.android.music.commerce.billing.repository.FuseBillingClient r8 = r8.billingClient
            r0.L$0 = r9
            r0.label = r3
            java.lang.Object r8 = r8.getSkuDetails(r2, r0)
            if (r8 != r1) goto L7d
        L7c:
            return r1
        L7d:
            r7 = r9
            r9 = r8
            r8 = r7
        L80:
            com.apple.android.music.commerce.model.FuseSkuDetailsResponse r9 = (com.apple.android.music.commerce.model.FuseSkuDetailsResponse) r9
            java.util.List r0 = r9.getSkuList()
            java.util.Objects.toString(r0)
            java.lang.String r0 = r8.getDefaultSkuId()
            r9.setDefaultSkuId(r0)
            java.lang.String r0 = r8.getStudentVerificationUrl()
            r9.setStudentVerificationUrl(r0)
            com.apple.android.music.commerce.model.UserInfo r0 = r8.getUserInfo()
            if (r0 == 0) goto La2
            boolean r0 = r0.isStudent()
            goto La3
        La2:
            r0 = 0
        La3:
            r9.setVerifiedStudent(r0)
            com.apple.android.music.commerce.model.UserInfo r8 = r8.getUserInfo()
            if (r8 == 0) goto Lb6
            com.apple.android.music.commerce.model.PartnerSubscriptionInfo r8 = r8.getPartnerSubscriptionInfo()
            if (r8 == 0) goto Lb6
            java.lang.String r5 = r8.getCurrentSkuId()
        Lb6:
            r9.setCurrentSkuId(r5)
            return r9
        Lba:
            return r5
    }

    public final java.lang.Object querySkuDetailsForOffer(com.apple.android.music.commerce.model.CommerceOffer r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.model.FuseSkuDetailsResponse> r2) {
            r0 = this;
            com.apple.android.music.commerce.billing.repository.FuseBillingClient r0 = r0.billingClient
            java.lang.Object r0 = r0.getSkuDetailForOffer(r1, r2)
            return r0
    }

    public final java.lang.Object updatePurchaseToken(com.apple.android.music.commerce.model.AMPurchase r9, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.model.UpdateTokenResponse> r10) {
            r8 = this;
            com.apple.android.music.commerce.billing.network.CommerceApi r0 = r8.commerceApi
            java.lang.String r1 = r9.getSku()
            java.lang.String r2 = r9.getPurchaseToken()
            r6 = 12
            r7 = 0
            r3 = 0
            r4 = 0
            r5 = r10
            java.lang.Object r8 = com.apple.android.music.commerce.billing.network.CommerceApi.DefaultImpls.updateToken$default(r0, r1, r2, r3, r4, r5, r6, r7)
            return r8
    }

    public final java.lang.Object updatePurchaseToken(java.util.List<com.apple.android.music.commerce.model.AMPurchase> r13, kotlin.coroutines.Continuation<? super java.util.List<com.apple.android.music.commerce.model.UpdateTokenResponse>> r14) {
            r12 = this;
            boolean r0 = r14 instanceof com.apple.android.music.commerce.billing.repository.BillingDataRepository.C33531
            if (r0 == 0) goto L13
            r0 = r14
            com.apple.android.music.commerce.billing.repository.BillingDataRepository$updatePurchaseToken$1 r0 = (com.apple.android.music.commerce.billing.repository.BillingDataRepository.C33531) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.commerce.billing.repository.BillingDataRepository$updatePurchaseToken$1 r0 = new com.apple.android.music.commerce.billing.repository.BillingDataRepository$updatePurchaseToken$1
            r0.<init>(r12, r14)
        L18:
            java.lang.Object r14 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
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
            p020ai.r.b(r14)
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
            p020ai.r.b(r14)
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
    }
}
