package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "wv", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$evaluateJavaScript$result$1", f = "UIKitWebView.kt", l = {202}, m = "invokeSuspend")
public final class UIKitWebView$evaluateJavaScript$result$1 extends p150gi.i implements p308oi.p<com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView, kotlin.coroutines.Continuation<? super java.lang.String>, java.lang.Object> {
    final /* synthetic */ java.lang.String $function;
    /* synthetic */ java.lang.Object L$0;
    int label;

    public UIKitWebView$evaluateJavaScript$result$1(java.lang.String r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$evaluateJavaScript$result$1> r2) {
            r0 = this;
            r0.$function = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$evaluateJavaScript$result$1 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$evaluateJavaScript$result$1
            java.lang.String r1 = r1.$function
            r0.<init>(r1, r3)
            r0.L$0 = r2
            return r0
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView r1, kotlin.coroutines.Continuation<? super java.lang.String> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$evaluateJavaScript$result$1 r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$evaluateJavaScript$result$1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ java.lang.Object invoke(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView r1, kotlin.coroutines.Continuation<? super java.lang.String> r2) {
            r0 = this;
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView r1 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView) r1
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
            return r4
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            java.lang.Object r4 = r3.L$0
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView r4 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView) r4
            java.lang.String r1 = r3.$function
            r3.label = r2
            java.lang.Object r3 = r4.evaluateJavascriptAsync(r1, r3)
            if (r3 != r0) goto L27
            return r0
        L27:
            return r3
    }
}
