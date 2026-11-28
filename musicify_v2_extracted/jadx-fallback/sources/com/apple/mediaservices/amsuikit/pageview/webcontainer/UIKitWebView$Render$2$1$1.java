package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$Render$2$1$1", f = "UIKitWebView.kt", l = {}, m = "invokeSuspend")
public final class UIKitWebView$Render$2$1$1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ long $tint;
    int label;
    final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView this$0;

    public UIKitWebView$Render$2$1$1(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView r1, long r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$Render$2$1$1> r4) {
            r0 = this;
            r0.this$0 = r1
            r0.$tint = r2
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$Render$2$1$1 r4 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$Render$2$1$1
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView r0 = r3.this$0
            long r1 = r3.$tint
            r4.<init>(r0, r1, r5)
            return r4
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$Render$2$1$1 r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$Render$2$1$1) r0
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
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r4.label
            if (r0 != 0) goto L3f
            p020ai.r.b(r5)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView r5 = r4.this$0
            Qj.j0 r5 = r5.getTintColorHint()
            java.lang.Object r5 = r5.getValue()
            V0.y r5 = (V0.C2558y) r5
            if (r5 != 0) goto L19
            r5 = 0
            goto L21
        L19:
            long r0 = r4.$tint
            long r2 = r5.f23313a
            boolean r5 = V0.C2558y.c(r2, r0)
        L21:
            if (r5 != 0) goto L3c
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView r5 = r4.this$0
            Qj.j0 r5 = r5.getTintColorHint()
            long r0 = r4.$tint
            V0.y r2 = new V0.y
            r2.<init>(r0)
            r5.setValue(r2)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView r4 = r4.this$0
            com.apple.mediaservices.amskit.webcontainers.WebClientContext r4 = r4.getWebClientContext()
            r4.onPropertiesChanged()
        L3c:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L3f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
    }
}
