package com.apple.mediaservices.amsuikit.pageview;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1", f = "PageEventMetricsHandler.kt", l = {}, m = "invokeSuspend")
public final class PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ p308oi.l<gk.z, kotlin.Unit> $builderAction;
    final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> $didAppearState;
    final /* synthetic */ com.apple.mediaservices.amskit.datastorage.AMSAnyMap $metricsOverlay;
    final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewState $state;
    int label;

    public PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1(p506z0.InterfaceC7000t0<java.lang.Boolean> r1, com.apple.mediaservices.amsuikit.pageview.PageViewState r2, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3, p308oi.l<? super gk.z, kotlin.Unit> r4, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1> r5) {
            r0 = this;
            r0.$didAppearState = r1
            r0.$state = r2
            r0.$metricsOverlay = r3
            r0.$builderAction = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            com.apple.mediaservices.amsuikit.pageview.PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1 r0 = new com.apple.mediaservices.amsuikit.pageview.PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1
            z0.t0<java.lang.Boolean> r1 = r6.$didAppearState
            com.apple.mediaservices.amsuikit.pageview.PageViewState r2 = r6.$state
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3 = r6.$metricsOverlay
            oi.l<gk.z, kotlin.Unit> r4 = r6.$builderAction
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.mediaservices.amsuikit.pageview.PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1 r0 = (com.apple.mediaservices.amsuikit.pageview.PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1) r0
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
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
            r2 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r2.label
            if (r0 != 0) goto L3b
            p020ai.r.b(r3)
            z0.t0<java.lang.Boolean> r3 = r2.$didAppearState
            java.lang.Object r3 = r3.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L1a
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L1a:
            z0.t0<java.lang.Boolean> r3 = r2.$didAppearState
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r3.setValue(r0)
            com.apple.mediaservices.amsuikit.pageview.PageViewState r3 = r2.$state
            oi.l r3 = r3.getOnMetricsEvent$AMSUIKit_release()
            if (r3 != 0) goto L2c
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L2c:
            com.apple.mediaservices.amsuikit.AMSUIMetricsEvent$Page r0 = new com.apple.mediaservices.amsuikit.AMSUIMetricsEvent$Page
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = r2.$metricsOverlay
            oi.l<gk.z, kotlin.Unit> r2 = r2.$builderAction
            r0.<init>(r1, r2)
            r3.invoke(r0)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L3b:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            r2.<init>(r3)
            throw r2
    }
}
