package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$4$1$newNavView$1$1", f = "UIKitViewFactory.kt", l = {}, m = "invokeSuspend")
public final class UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$4$1$newNavView$1$1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.PageInfo $pageInfo;
    final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.INavigationView $this_apply;
    final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView $view;
    int label;

    public UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$4$1$newNavView$1$1(com.apple.mediaservices.amskit.webcontainers.INavigationView r1, com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r2, com.apple.mediaservices.amsuikit.pageview.webcontainer.PageInfo r3, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$4$1$newNavView$1$1> r4) {
            r0 = this;
            r0.$this_apply = r1
            r0.$view = r2
            r0.$pageInfo = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$4$1$newNavView$1$1 r3 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$4$1$newNavView$1$1
            com.apple.mediaservices.amskit.webcontainers.INavigationView r0 = r2.$this_apply
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r1 = r2.$view
            com.apple.mediaservices.amsuikit.pageview.webcontainer.PageInfo r2 = r2.$pageInfo
            r3.<init>(r0, r1, r2, r4)
            return r3
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$4$1$newNavView$1$1 r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$4$1$newNavView$1$1) r0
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
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r1.label
            if (r0 != 0) goto L19
            p020ai.r.b(r2)
            com.apple.mediaservices.amskit.webcontainers.INavigationView r2 = r1.$this_apply
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r0 = r1.$view
            com.apple.mediaservices.amsuikit.pageview.webcontainer.PageInfo r1 = r1.$pageInfo
            com.apple.mediaservices.amskit.webcontainers.ViewAnimation r1 = r1.push()
            r2.swapTo(r0, r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L19:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
    }
}
