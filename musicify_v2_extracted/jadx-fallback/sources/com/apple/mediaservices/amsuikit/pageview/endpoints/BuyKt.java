package com.apple.mediaservices.amsuikit.pageview.endpoints;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u001aB\u0010\u000b\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0081@¢\u0006\u0004\b\u000b\u0010\f\"\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;", "handlerFactory", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "buyParams", "Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;", "externalStoreDetail", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "", "onComplete", "buy", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "TAG", "Ljava/lang/String;", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BuyKt {
    private static final java.lang.String TAG = "Buy";

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.endpoints.BuyKt$buy$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.endpoints.BuyKt$buy$2", f = "Buy.kt", l = {27, 39}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.datastorage.AMSAnyMap $buyParams;
        final /* synthetic */ com.apple.mediaservices.amskit.purchase.ExternalStoreDetail $externalStoreDetail;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory $handlerFactory;
        final /* synthetic */ p308oi.l<com.apple.mediaservices.amsuikit.pageview.PageViewResult, kotlin.Unit> $onComplete;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewState $this_buy;
        int label;

        public AnonymousClass2(com.apple.mediaservices.amsuikit.pageview.PageViewState r1, com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory r2, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3, com.apple.mediaservices.amskit.purchase.ExternalStoreDetail r4, p308oi.l<? super com.apple.mediaservices.amsuikit.pageview.PageViewResult, kotlin.Unit> r5, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.endpoints.BuyKt.AnonymousClass2> r6) {
                r0 = this;
                r0.$this_buy = r1
                r0.$handlerFactory = r2
                r0.$buyParams = r3
                r0.$externalStoreDetail = r4
                r0.$onComplete = r5
                r1 = 2
                r0.<init>(r1, r6)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
                r7 = this;
                com.apple.mediaservices.amsuikit.pageview.endpoints.BuyKt$buy$2 r0 = new com.apple.mediaservices.amsuikit.pageview.endpoints.BuyKt$buy$2
                com.apple.mediaservices.amsuikit.pageview.PageViewState r1 = r7.$this_buy
                com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$Factory r2 = r7.$handlerFactory
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3 = r7.$buyParams
                com.apple.mediaservices.amskit.purchase.ExternalStoreDetail r4 = r7.$externalStoreDetail
                oi.l<com.apple.mediaservices.amsuikit.pageview.PageViewResult, kotlin.Unit> r5 = r7.$onComplete
                r6 = r9
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amsuikit.pageview.endpoints.BuyKt$buy$2 r0 = (com.apple.mediaservices.amsuikit.pageview.endpoints.BuyKt.AnonymousClass2) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                r11 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r11.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r12)
                goto L59
            L10:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L18:
                p020ai.r.b(r12)
                goto L2a
            L1c:
                p020ai.r.b(r12)
                com.apple.mediaservices.amsuikit.pageview.PageViewState r12 = r11.$this_buy
                r11.label = r3
                java.lang.Object r12 = com.apple.mediaservices.amsuikit.pageview.PageViewStateKt.awaitActivity(r12, r11)
                if (r12 != r0) goto L2a
                goto L58
            L2a:
                r10 = r12
                android.app.Activity r10 = (android.app.Activity) r10
                com.apple.mediaservices.amsuikit.pageview.PageViewState r12 = r11.$this_buy
                com.apple.mediaservices.amskit.bag.BagService r5 = r12.getBagService$AMSUIKit_release()
                com.apple.mediaservices.amsuikit.pageview.PageViewState r12 = r11.$this_buy
                com.apple.mediaservices.amskit.accounts.MediaAccount r6 = r12.getAccount$AMSUIKit_release()
                com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$Factory r12 = r11.$handlerFactory
                com.apple.mediaservices.amskit.network.FinanceRequestHandler r7 = r12.make()
                com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask$Options r4 = new com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask$Options
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r8 = r11.$buyParams
                com.apple.mediaservices.amskit.purchase.ExternalStoreDetail r9 = r11.$externalStoreDetail
                r4.<init>(r5, r6, r7, r8, r9, r10)
                com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask r12 = com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask.INSTANCE
                com.apple.mediaservices.amsuikit.pageview.PageViewState r1 = r11.$this_buy
                com.apple.mediaservices.amskit.AMSKit r1 = r1.getAmsKit$AMSUIKit_release()
                r11.label = r2
                java.lang.Object r12 = r12.perform(r1, r4, r11)
                if (r12 != r0) goto L59
            L58:
                return r0
            L59:
                com.apple.mediaservices.amskit.bindings.Expected r12 = (com.apple.mediaservices.amskit.bindings.Expected) r12
                boolean r0 = r12 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
                if (r0 == 0) goto L83
                com.apple.mediaservices.amskit.bindings.Expected$Success r12 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r12
                java.lang.Object r12 = r12.getValue()
                com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask$Result r12 = (com.apple.mediaservices.amskit.purchase.AndroidPurchaseTask.Result) r12
                com.apple.mediaservices.amskit.accounts.MediaAccount r12 = r12.getAccount()
                if (r12 == 0) goto L76
                com.apple.mediaservices.amsuikit.pageview.PageViewState r0 = r11.$this_buy
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r0 = r0.getPageViewContext$AMSUIKit_release()
                r0.setAccount(r12)
            L76:
                oi.l<com.apple.mediaservices.amsuikit.pageview.PageViewResult, kotlin.Unit> r11 = r11.$onComplete
                com.apple.mediaservices.amsuikit.pageview.PageViewResult$UpsellComplete r12 = new com.apple.mediaservices.amsuikit.pageview.PageViewResult$UpsellComplete
                r12.<init>(r3)
                r11.invoke(r12)
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
            L83:
                boolean r11 = r12 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
                if (r11 == 0) goto L94
                com.apple.mediaservices.amskit.bindings.Expected$Failure r12 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r12
                com.apple.mediaservices.amskit.AMSException r11 = r12.getException()
                com.apple.mediaservices.amskit.AMSErrorCode r11 = r11.amsErrorCode
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r11 = com.apple.mediaservices.amskit.AMSErrorCode.Generic.Ok
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
            L94:
                ai.n r11 = new ai.n
                r11.<init>()
                throw r11
        }
    }

    public static final java.lang.Object buy(com.apple.mediaservices.amsuikit.pageview.PageViewState r8, com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory r9, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r10, com.apple.mediaservices.amskit.purchase.ExternalStoreDetail r11, p308oi.l<? super com.apple.mediaservices.amsuikit.pageview.PageViewResult, kotlin.Unit> r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
            Nj.G r0 = r8.getScope$AMSUIKit_release()
            ei.e r0 = r0.getCoroutineContext()
            com.apple.mediaservices.amsuikit.pageview.endpoints.BuyKt$buy$2 r1 = new com.apple.mediaservices.amsuikit.pageview.endpoints.BuyKt$buy$2
            r7 = 0
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7)
            java.lang.Object r8 = Nj.C1699g.f(r0, r1, r13)
            fi.a r9 = p129fi.a.COROUTINE_SUSPENDED
            if (r8 != r9) goto L1c
            return r8
        L1c:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
