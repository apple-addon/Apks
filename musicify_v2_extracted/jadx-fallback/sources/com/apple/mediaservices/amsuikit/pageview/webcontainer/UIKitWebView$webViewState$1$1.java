package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lz0/M0;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;", "", "<anonymous>", "(Lz0/M0;)V"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$webViewState$1$1", f = "UIKitWebView.kt", l = {311}, m = "invokeSuspend")
public final class UIKitWebView$webViewState$1$1 extends p150gi.i implements p308oi.p<p506z0.M0<com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    private /* synthetic */ java.lang.Object L$0;
    int label;
    final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView this$0;

    public UIKitWebView$webViewState$1$1(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$webViewState$1$1> r2) {
            r0 = this;
            r0.this$0 = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$webViewState$1$1 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$webViewState$1$1
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView r1 = r1.this$0
            r0.<init>(r1, r3)
            r0.L$0 = r2
            return r0
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ java.lang.Object invoke(p506z0.M0<com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            z0.M0 r1 = (p506z0.M0) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r0 = r0.invoke2(r1, r2)
            return r0
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(p506z0.M0<com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$webViewState$1$1 r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$webViewState$1$1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r4 = r4.L$0
            z0.M0 r4 = (p506z0.M0) r4
            p020ai.r.b(r5)
            goto L34
        L11:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L19:
            p020ai.r.b(r5)
            java.lang.Object r5 = r4.L$0
            z0.M0 r5 = (p506z0.M0) r5
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView r1 = r4.this$0
            Nj.N r1 = r1.getWebViewCompletable()
            r4.L$0 = r5
            r4.label = r2
            java.lang.Object r4 = r1.l(r4)
            if (r4 != r0) goto L31
            return r0
        L31:
            r3 = r5
            r5 = r4
            r4 = r3
        L34:
            r4.setValue(r5)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
