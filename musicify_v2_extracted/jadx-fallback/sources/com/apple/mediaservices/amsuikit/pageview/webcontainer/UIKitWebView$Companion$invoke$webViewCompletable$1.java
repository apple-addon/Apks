package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;", "<anonymous>", "(LNj/G;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$Companion$invoke$webViewCompletable$1", f = "UIKitWebView.kt", l = {93}, m = "invokeSuspend")
public final class UIKitWebView$Companion$invoke$webViewCompletable$1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView>, java.lang.Object> {
    final /* synthetic */ Qj.j0<java.lang.ref.WeakReference<android.content.Context>> $activityContext;
    final /* synthetic */ android.content.Context $applicationContext;
    final /* synthetic */ com.apple.mediaservices.amskit.bag.Bag $bag;
    final /* synthetic */ Nj.G $scope;
    final /* synthetic */ java.util.List<java.lang.String> $scripts;
    final /* synthetic */ p506z0.InterfaceC6995q0 $scrollY;
    final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.WebClientContext $webClientContext;
    private /* synthetic */ java.lang.Object L$0;
    int label;

    public UIKitWebView$Companion$invoke$webViewCompletable$1(Qj.j0<java.lang.ref.WeakReference<android.content.Context>> r1, android.content.Context r2, com.apple.mediaservices.amskit.webcontainers.WebClientContext r3, Nj.G r4, java.util.List<java.lang.String> r5, p506z0.InterfaceC6995q0 r6, com.apple.mediaservices.amskit.bag.Bag r7, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$Companion$invoke$webViewCompletable$1> r8) {
            r0 = this;
            r0.$activityContext = r1
            r0.$applicationContext = r2
            r0.$webClientContext = r3
            r0.$scope = r4
            r0.$scripts = r5
            r0.$scrollY = r6
            r0.$bag = r7
            r1 = 2
            r0.<init>(r1, r8)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r10, kotlin.coroutines.Continuation<?> r11) {
            r9 = this;
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$Companion$invoke$webViewCompletable$1 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$Companion$invoke$webViewCompletable$1
            Qj.j0<java.lang.ref.WeakReference<android.content.Context>> r1 = r9.$activityContext
            android.content.Context r2 = r9.$applicationContext
            com.apple.mediaservices.amskit.webcontainers.WebClientContext r3 = r9.$webClientContext
            Nj.G r4 = r9.$scope
            java.util.List<java.lang.String> r5 = r9.$scripts
            z0.q0 r6 = r9.$scrollY
            com.apple.mediaservices.amskit.bag.Bag r7 = r9.$bag
            r8 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r0.L$0 = r10
            return r0
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$Companion$invoke$webViewCompletable$1 r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$Companion$invoke$webViewCompletable$1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r0 = r0.invoke2(r1, r2)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            r10 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r10.label
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r0 = r10.L$0
            Nj.G r0 = (Nj.G) r0
            p020ai.r.b(r11)
            goto L34
        L11:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L19:
            p020ai.r.b(r11)
            java.lang.Object r11 = r10.L$0
            Nj.G r11 = (Nj.G) r11
            Qj.j0<java.lang.ref.WeakReference<android.content.Context>> r1 = r10.$activityContext
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$Companion$invoke$webViewCompletable$1$invokeSuspend$$inlined$mapNotNull$1 r3 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$Companion$invoke$webViewCompletable$1$invokeSuspend$$inlined$mapNotNull$1
            r3.<init>(r1)
            r10.L$0 = r11
            r10.label = r2
            java.lang.Object r1 = com.apple.android.music.library3.Q0.v(r3, r10)
            if (r1 != r0) goto L32
            return r0
        L32:
            r0 = r11
            r11 = r1
        L34:
            r3 = r11
            android.content.Context r3 = (android.content.Context) r3
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView r1 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView
            android.content.Context r2 = r10.$applicationContext
            com.apple.mediaservices.amskit.webcontainers.WebClientContext r11 = r10.$webClientContext
            com.apple.mediaservices.amskit.webcontainers.WebJSDataProvider r4 = r11.getWebJSDataProvider()
            Nj.G r5 = r10.$scope
            java.util.List<java.lang.String> r6 = r10.$scripts
            z0.q0 r7 = r10.$scrollY
            com.apple.mediaservices.amskit.bag.Bag r8 = r10.$bag
            com.apple.mediaservices.amskit.webcontainers.WebClientContext r10 = r10.$webClientContext
            com.apple.mediaservices.amskit.AMSKit r9 = r10.getAmsKit()
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            java.util.Objects.toString(r0)
            return r1
    }
}
