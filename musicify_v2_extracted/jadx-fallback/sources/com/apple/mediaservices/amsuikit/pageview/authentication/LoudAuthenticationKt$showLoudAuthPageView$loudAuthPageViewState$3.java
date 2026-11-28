package com.apple.mediaservices.amsuikit.pageview.authentication;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt$showLoudAuthPageView$loudAuthPageViewState$3", f = "LoudAuthentication.kt", l = {112}, m = "invokeSuspend")
public final class LoudAuthenticationKt$showLoudAuthPageView$loudAuthPageViewState$3 extends p150gi.i implements p308oi.p<com.apple.mediaservices.amsuikit.pageview.PageViewResult, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ Nj.N<kotlin.Unit> $resultHandled;
    int label;

    public LoudAuthenticationKt$showLoudAuthPageView$loudAuthPageViewState$3(Nj.N<kotlin.Unit> r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt$showLoudAuthPageView$loudAuthPageViewState$3> r2) {
            r0 = this;
            r0.$resultHandled = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt$showLoudAuthPageView$loudAuthPageViewState$3 r1 = new com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt$showLoudAuthPageView$loudAuthPageViewState$3
            Nj.N<kotlin.Unit> r0 = r0.$resultHandled
            r1.<init>(r0, r2)
            return r1
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(com.apple.mediaservices.amsuikit.pageview.PageViewResult r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt$showLoudAuthPageView$loudAuthPageViewState$3 r0 = (com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt$showLoudAuthPageView$loudAuthPageViewState$3) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ java.lang.Object invoke(com.apple.mediaservices.amsuikit.pageview.PageViewResult r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            com.apple.mediaservices.amsuikit.pageview.PageViewResult r1 = (com.apple.mediaservices.amsuikit.pageview.PageViewResult) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r0 = r0.invoke2(r1, r2)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.label
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L23
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            Nj.N<kotlin.Unit> r4 = r3.$resultHandled
            r3.label = r2
            java.lang.Object r3 = r4.l(r3)
            if (r3 != r0) goto L23
            return r0
        L23:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
