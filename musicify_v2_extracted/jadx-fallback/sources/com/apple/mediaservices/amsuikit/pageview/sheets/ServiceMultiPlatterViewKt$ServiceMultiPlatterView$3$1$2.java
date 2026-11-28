package com.apple.mediaservices.amsuikit.pageview.sheets;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2", f = "ServiceMultiPlatterView.kt", l = {95}, m = "invokeSuspend")
public final class ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory $handlerFactory;
    final /* synthetic */ p308oi.l<com.apple.mediaservices.amsuikit.pageview.PageViewResult, kotlin.Unit> $onComplete;
    final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter $page;
    final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter.Plan $plan;
    final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewState $state;
    int label;

    public ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2(com.apple.mediaservices.amsuikit.pageview.PageViewState r1, com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory r2, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter.Plan r3, p308oi.l<? super com.apple.mediaservices.amsuikit.pageview.PageViewResult, kotlin.Unit> r4, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter r5, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2> r6) {
            r0 = this;
            r0.$state = r1
            r0.$handlerFactory = r2
            r0.$plan = r3
            r0.$onComplete = r4
            r0.$page = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2 r0 = new com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2
            com.apple.mediaservices.amsuikit.pageview.PageViewState r1 = r7.$state
            com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$Factory r2 = r7.$handlerFactory
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceMultiPlatter$Plan r3 = r7.$plan
            oi.l<com.apple.mediaservices.amsuikit.pageview.PageViewResult, kotlin.Unit> r4 = r7.$onComplete
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceMultiPlatter r5 = r7.$page
            r6 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2 r0 = (com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt$ServiceMultiPlatterView$3$1$2) r0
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
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.label
            r2 = 1
            if (r1 == 0) goto L1a
            if (r1 != r2) goto L12
            p020ai.r.b(r8)     // Catch: java.lang.Throwable -> Le
            r6 = r7
            goto L3a
        Le:
            r0 = move-exception
            r8 = r0
            r6 = r7
            goto L4e
        L12:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1a:
            p020ai.r.b(r8)
            com.apple.mediaservices.amsuikit.pageview.PageViewState r1 = r7.$state     // Catch: java.lang.Throwable -> L4b
            r8 = r2
            com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$Factory r2 = r7.$handlerFactory     // Catch: java.lang.Throwable -> L4b
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceMultiPlatter$Plan r3 = r7.$plan     // Catch: java.lang.Throwable -> L4b
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3 = r3.getBuyParams()     // Catch: java.lang.Throwable -> L4b
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceMultiPlatter$Plan r4 = r7.$plan     // Catch: java.lang.Throwable -> L4b
            com.apple.mediaservices.amskit.purchase.ExternalStoreDetail r4 = r4.getExternalStoreDetail()     // Catch: java.lang.Throwable -> L4b
            oi.l<com.apple.mediaservices.amsuikit.pageview.PageViewResult, kotlin.Unit> r5 = r7.$onComplete     // Catch: java.lang.Throwable -> L4b
            r7.label = r8     // Catch: java.lang.Throwable -> L4b
            r6 = r7
            java.lang.Object r7 = com.apple.mediaservices.amsuikit.pageview.endpoints.BuyKt.buy(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L48
            if (r7 != r0) goto L3a
            return r0
        L3a:
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceMultiPlatter r7 = r6.$page
            z0.t0 r7 = r7.isLoading()
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            r7.setValue(r8)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L48:
            r0 = move-exception
        L49:
            r8 = r0
            goto L4e
        L4b:
            r0 = move-exception
            r6 = r7
            goto L49
        L4e:
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceMultiPlatter r7 = r6.$page
            z0.t0 r7 = r7.isLoading()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r7.setValue(r0)
            throw r8
    }
}
