package com.apple.mediaservices.amsuikit.pageview;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.PageViewKt$PageView$2$1", f = "PageView.kt", l = {}, m = "invokeSuspend")
public final class PageViewKt$PageView$2$1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewState $state;
    final /* synthetic */ long $themeTintColor;
    int label;

    public PageViewKt$PageView$2$1(com.apple.mediaservices.amsuikit.pageview.PageViewState r1, long r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.PageViewKt$PageView$2$1> r4) {
            r0 = this;
            r0.$state = r1
            r0.$themeTintColor = r2
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            com.apple.mediaservices.amsuikit.pageview.PageViewKt$PageView$2$1 r4 = new com.apple.mediaservices.amsuikit.pageview.PageViewKt$PageView$2$1
            com.apple.mediaservices.amsuikit.pageview.PageViewState r0 = r3.$state
            long r1 = r3.$themeTintColor
            r4.<init>(r0, r1, r5)
            return r4
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.mediaservices.amsuikit.pageview.PageViewKt$PageView$2$1 r0 = (com.apple.mediaservices.amsuikit.pageview.PageViewKt$PageView$2$1) r0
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
            if (r0 != 0) goto L30
            p020ai.r.b(r3)
            com.apple.mediaservices.amsuikit.pageview.PageViewState r3 = r2.$state
            com.apple.mediaservices.amsuikit.pageview.PageViewContext r3 = r3.getPageViewContext$AMSUIKit_release()
            Qj.j0 r3 = r3.getTintColorHint()
            java.lang.Object r3 = r3.getValue()
            if (r3 != 0) goto L2d
            com.apple.mediaservices.amsuikit.pageview.PageViewState r3 = r2.$state
            com.apple.mediaservices.amsuikit.pageview.PageViewContext r3 = r3.getPageViewContext$AMSUIKit_release()
            Qj.j0 r3 = r3.getTintColorHint()
            long r0 = r2.$themeTintColor
            V0.y r2 = new V0.y
            r2.<init>(r0)
            r3.setValue(r2)
        L2d:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L30:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            r2.<init>(r3)
            throw r2
    }
}
