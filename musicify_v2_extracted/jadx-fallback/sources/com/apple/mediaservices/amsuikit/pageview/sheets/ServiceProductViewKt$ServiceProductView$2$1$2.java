package com.apple.mediaservices.amsuikit.pageview.sheets;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt$ServiceProductView$2$1$2", f = "ServiceProductView.kt", l = {111}, m = "invokeSuspend")
public final class ServiceProductViewKt$ServiceProductView$2$1$2 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action $action;
    final /* synthetic */ p308oi.l<com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action.Transacting, com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory> $makeHandlerFactory;
    final /* synthetic */ p308oi.l<com.apple.mediaservices.amsuikit.pageview.PageViewResult, kotlin.Unit> $onComplete;
    final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct $serviceProduct;
    final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewState $state;
    int label;

    public ServiceProductViewKt$ServiceProductView$2$1$2(com.apple.mediaservices.amsuikit.pageview.PageViewState r1, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action r2, p308oi.l<? super com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action.Transacting, com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory> r3, p308oi.l<? super com.apple.mediaservices.amsuikit.pageview.PageViewResult, kotlin.Unit> r4, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct r5, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt$ServiceProductView$2$1$2> r6) {
            r0 = this;
            r0.$state = r1
            r0.$action = r2
            r0.$makeHandlerFactory = r3
            r0.$onComplete = r4
            r0.$serviceProduct = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt$ServiceProductView$2$1$2 r0 = new com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt$ServiceProductView$2$1$2
            com.apple.mediaservices.amsuikit.pageview.PageViewState r1 = r7.$state
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action r2 = r7.$action
            oi.l<com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action$Transacting, com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$Factory> r3 = r7.$makeHandlerFactory
            oi.l<com.apple.mediaservices.amsuikit.pageview.PageViewResult, kotlin.Unit> r4 = r7.$onComplete
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct r5 = r7.$serviceProduct
            r6 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt$ServiceProductView$2$1$2 r0 = (com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt$ServiceProductView$2$1$2) r0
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
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.label
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L18
            if (r1 != r2) goto L10
            p020ai.r.b(r7)     // Catch: java.lang.Throwable -> Le com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L2e
            goto L2e
        Le:
            r7 = move-exception
            goto L38
        L10:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L18:
            p020ai.r.b(r7)
            com.apple.mediaservices.amsuikit.pageview.PageViewState r7 = r6.$state     // Catch: java.lang.Throwable -> Le com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L2e
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action r1 = r6.$action     // Catch: java.lang.Throwable -> Le com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L2e
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action$Transacting r1 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action.Transacting) r1     // Catch: java.lang.Throwable -> Le com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L2e
            oi.l<com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action$Transacting, com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$Factory> r4 = r6.$makeHandlerFactory     // Catch: java.lang.Throwable -> Le com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L2e
            oi.l<com.apple.mediaservices.amsuikit.pageview.PageViewResult, kotlin.Unit> r5 = r6.$onComplete     // Catch: java.lang.Throwable -> Le com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L2e
            r6.label = r2     // Catch: java.lang.Throwable -> Le com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L2e
            java.lang.Object r7 = com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt.access$perform(r7, r1, r4, r5, r6)     // Catch: java.lang.Throwable -> Le com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError -> L2e
            if (r7 != r0) goto L2e
            return r0
        L2e:
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct r6 = r6.$serviceProduct
            z0.t0 r6 = r6.getLoadingAction()
            r6.setValue(r3)
            goto L42
        L38:
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct r6 = r6.$serviceProduct
            z0.t0 r6 = r6.getLoadingAction()
            r6.setValue(r3)
            throw r7
        L42:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
