package com.apple.mediaservices.amsuikit.pageview.webcontainer.webview;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00142\b\b\u0001\u0010\u0018\u001a\u00020\u0017H\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u0017H\u0017¢\u0006\u0004\b\u001c\u0010\u001aJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001f\u0010 J\u001e\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"2\u0006\u0010!\u001a\u00020\nH\u0096@¢\u0006\u0004\b$\u0010%J\u0018\u0010'\u001a\u00020\n2\u0006\u0010&\u001a\u00020\nH\u0096@¢\u0006\u0004\b'\u0010%J+\u0010+\u001a\u00020\u00142\u0006\u0010(\u001a\u00020\n2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0)H\u0016¢\u0006\u0004\b+\u0010,J?\u00103\u001a\u00020\u00142\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010/\u001a\u00020\n2\b\u00100\u001a\u0004\u0018\u00010\n2\b\u00101\u001a\u0004\u0018\u00010\n2\b\u00102\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b3\u00104J\u001e\u00106\u001a\u00020\u00142\f\u00105\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0096@¢\u0006\u0004\b6\u00107R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u00108\u001a\u0004\b9\u0010:R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010;R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010<\u001a\u0004\b=\u0010>R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010?\u001a\u0004\b@\u0010AR\u0014\u0010C\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010F\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020I0H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010L\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010O\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010R\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010T\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010MR\u0018\u0010U\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0017\u0010X\u001a\u00020W8\u0006¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[¨\u0006\\"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView;", "Landroid/content/Context;", "applicationContext", "activityContext", "Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;", "webJSDataProvider", "LNj/G;", "scope", "", "", "scripts", "Lz0/q0;", "scrollYPx", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bag", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "<init>", "(Landroid/content/Context;Landroid/content/Context;Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;LNj/G;Ljava/util/List;Lz0/q0;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AMSKit;)V", "", "awaitLoadingComplete", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "newTheme", "setXMLTheme", "(I)V", "topPx", "setPadding", "context", "Landroid/view/View;", "getView", "(Landroid/content/Context;)Landroid/view/View;", "js", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "callAsyncJavaScriptRaw", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "script", "evaluateJavascriptAsync", "url", "", "additionalHttpHeaders", "loadUrlWithAMSScripts", "(Ljava/lang/String;Ljava/util/Map;)V", "Ljava/net/URL;", "baseUrl", "data", "mimeType", "encoding", "historyUrl", "loadDataWithBaseURLWithAMSScripts", "(Ljava/net/URL;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/net/URL;)V", "additionalScripts", "updateUserScripts", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LNj/G;", "getScope", "()LNj/G;", "Lz0/q0;", "Lcom/apple/mediaservices/amskit/bag/Bag;", "getBag", "()Lcom/apple/mediaservices/amskit/bag/Bag;", "Lcom/apple/mediaservices/amskit/AMSKit;", "getAmsKit", "()Lcom/apple/mediaservices/amskit/AMSKit;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;", "webContainerScripts", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface;", "asyncJSCallbackInterface", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface;", "LQj/j0;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView$WebViewState;", "_loadingState", "LQj/j0;", "currentThemeResId", "I", "Landroid/content/MutableContextWrapper;", "mutableContextWrapper", "Landroid/content/MutableContextWrapper;", "Landroid/view/ContextThemeWrapper;", "currentThemeWrapper", "Landroid/view/ContextThemeWrapper;", "_lastSetTopPaddingValue", "_currentScaledTopPaddingPx", "Ljava/lang/Integer;", "Landroid/webkit/WebView;", "androidWebView", "Landroid/webkit/WebView;", "getAndroidWebView", "()Landroid/webkit/WebView;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@android.annotation.SuppressLint({"ViewConstructor"})
public final class UIKitAndroidWebView implements com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView {
    public static final int $stable = 8;
    private java.lang.Integer _currentScaledTopPaddingPx;
    private int _lastSetTopPaddingValue;
    private final Qj.j0<com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView.WebViewState> _loadingState;
    private final com.apple.mediaservices.amskit.AMSKit amsKit;
    private final android.webkit.WebView androidWebView;
    private final com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.AsyncJSCallbackInterface asyncJSCallbackInterface;
    private final com.apple.mediaservices.amskit.bag.Bag bag;
    private int currentThemeResId;
    private final android.view.ContextThemeWrapper currentThemeWrapper;
    private final android.content.MutableContextWrapper mutableContextWrapper;
    private final Nj.G scope;
    private final p506z0.InterfaceC6995q0 scrollYPx;
    private final com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerScripts webContainerScripts;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$awaitLoadingComplete$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/IUIKitAndroidWebView$WebViewState;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$awaitLoadingComplete$2", f = "UIKitAndroidWebView.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends p150gi.i implements p308oi.p<com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView.WebViewState, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {
        /* synthetic */ java.lang.Object L$0;
        int label;

        public AnonymousClass2(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView.AnonymousClass2> r2) {
                r1 = this;
                r0 = 2
                r1.<init>(r0, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$awaitLoadingComplete$2 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$awaitLoadingComplete$2
                r0.<init>(r2)
                r0.L$0 = r1
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView.WebViewState r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$awaitLoadingComplete$2 r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView.AnonymousClass2) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView.WebViewState r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
                r0 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView$WebViewState r1 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView.WebViewState) r1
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
                java.lang.Object r1 = r1.L$0
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView$WebViewState r1 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView.WebViewState) r1
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView$WebViewState r2 = com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView.WebViewState.Done
                if (r1 != r2) goto L13
                r1 = 1
                goto L14
            L13:
                r1 = 0
            L14:
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                return r1
            L19:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$callAsyncJavaScriptRaw$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView", f = "UIKitAndroidWebView.kt", l = {283, 284}, m = "callAsyncJavaScriptRaw")
    public static final class AnonymousClass1 extends p150gi.c {
        java.lang.Object L$0;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView this$0;

        public AnonymousClass1(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.callAsyncJavaScriptRaw(r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$evaluateJavascriptAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView", f = "UIKitAndroidWebView.kt", l = {288, 289}, m = "evaluateJavascriptAsync")
    public static final class C43351 extends p150gi.c {
        java.lang.Object L$0;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView this$0;

        public C43351(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView.C43351> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.evaluateJavascriptAsync(r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$updateUserScripts$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView", f = "UIKitAndroidWebView.kt", l = {336, 338}, m = "updateUserScripts")
    public static final class C43361 extends p150gi.c {
        java.lang.Object L$0;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView this$0;

        public C43361(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView.C43361> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.updateUserScripts(r0, r1)
                return r1
        }
    }

    public UIKitAndroidWebView(android.content.Context r2, android.content.Context r3, com.apple.mediaservices.amskit.webcontainers.WebJSDataProvider r4, Nj.G r5, java.util.List<java.lang.String> r6, p506z0.InterfaceC6995q0 r7, com.apple.mediaservices.amskit.bag.Bag r8, com.apple.mediaservices.amskit.AMSKit r9) {
            r1 = this;
            java.lang.String r0 = "applicationContext"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "webJSDataProvider"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "scripts"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "scrollYPx"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "bag"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "amsKit"
            kotlin.jvm.internal.l.g(r9, r0)
            r1.<init>()
            r1.scope = r5
            r1.scrollYPx = r7
            r1.bag = r8
            r1.amsKit = r9
            com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerScripts r7 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerScripts
            r7.<init>(r2, r6)
            r1.webContainerScripts = r7
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.AsyncJSCallbackInterface r6 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.AsyncJSCallbackInterface
            r6.<init>(r1, r5)
            r1.asyncJSCallbackInterface = r6
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView$WebViewState r7 = com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView.WebViewState.Loading
            Qj.y0 r7 = Qj.z0.a(r7)
            r1._loadingState = r7
            int r7 = com.apple.applemediaservices.amsuikit.R.style.Theme_AMSWebViewTheme_Light
            r1.currentThemeResId = r7
            android.content.MutableContextWrapper r7 = new android.content.MutableContextWrapper
            if (r3 != 0) goto L4d
            goto L4e
        L4d:
            r2 = r3
        L4e:
            r7.<init>(r2)
            r1.mutableContextWrapper = r7
            android.view.ContextThemeWrapper r2 = new android.view.ContextThemeWrapper
            int r3 = r1.currentThemeResId
            r2.<init>(r7, r3)
            r1.currentThemeWrapper = r2
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$androidWebView$1 r3 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$androidWebView$1
            r3.<init>(r1, r2)
            r2 = 0
            r3.setBackgroundColor(r2)
            r2 = 1
            r3.setImportantForAutofill(r2)
            android.webkit.WebSettings r7 = r3.getSettings()
            r7.setDomStorageEnabled(r2)
            r7.setJavaScriptEnabled(r2)
            r7.setSupportMultipleWindows(r2)
            android.content.Context r2 = r3.getContext()
            java.lang.String r7 = "getContext(...)"
            kotlin.jvm.internal.l.f(r2, r7)
            boolean r2 = com.apple.mediaservices.amsuikit.utils.ApplicationUtilsKt.isApplicationDebuggable(r2)
            if (r2 == 0) goto L90
            r3.getSettings()
            android.view.View$AccessibilityDelegate r2 = new android.view.View$AccessibilityDelegate
            r2.<init>()
            r3.setAccessibilityDelegate(r2)
        L90:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$androidWebView$2$3 r2 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$androidWebView$2$3
            r2.<init>(r1, r4)
            r3.setWebViewClient(r2)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$androidWebView$2$4 r2 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$androidWebView$2$4
            r2.<init>(r1)
            r3.setWebChromeClient(r2)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface r2 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface
            r2.<init>(r3, r5, r4)
            java.lang.String r4 = "AMSCoreAction"
            r3.addJavascriptInterface(r2, r4)
            java.lang.String r2 = "AMSCoreCallService"
            r3.addJavascriptInterface(r6, r2)
            r1.androidWebView = r3
            return
    }

    public static final /* synthetic */ java.lang.Object access$awaitLoadingComplete(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.awaitLoadingComplete(r1)
            return r0
    }

    public static final /* synthetic */ p506z0.InterfaceC6995q0 access$getScrollYPx$p(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView r0) {
            z0.q0 r0 = r0.scrollYPx
            return r0
    }

    public static final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerScripts access$getWebContainerScripts$p(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView r0) {
            com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerScripts r0 = r0.webContainerScripts
            return r0
    }

    public static final /* synthetic */ int access$get_lastSetTopPaddingValue$p(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView r0) {
            int r0 = r0._lastSetTopPaddingValue
            return r0
    }

    public static final /* synthetic */ Qj.j0 access$get_loadingState$p(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView r0) {
            Qj.j0<com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView$WebViewState> r0 = r0._loadingState
            return r0
    }

    private final java.lang.Object awaitLoadingComplete(kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r2 = this;
            Qj.j0<com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView$WebViewState> r2 = r2._loadingState
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$awaitLoadingComplete$2 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$awaitLoadingComplete$2
            r1 = 0
            r0.<init>(r1)
            java.lang.Object r2 = com.apple.android.music.library3.Q0.w(r2, r0, r3)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto L11
            return r2
        L11:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView
    public java.lang.Object callAsyncJavaScriptRaw(java.lang.String r6, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAny>> r7) {
            r5 = this;
            boolean r0 = r7 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$callAsyncJavaScriptRaw$1 r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$callAsyncJavaScriptRaw$1 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$callAsyncJavaScriptRaw$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p020ai.r.b(r7)
            return r7
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            p020ai.r.b(r7)
            goto L48
        L3a:
            p020ai.r.b(r7)
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r7 = r5.awaitLoadingComplete(r0)
            if (r7 != r1) goto L48
            goto L55
        L48:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.AsyncJSCallbackInterface r5 = r5.asyncJSCallbackInterface
            r7 = 0
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r5 = r5.callAsyncJavaScriptRaw(r6, r0)
            if (r5 != r1) goto L56
        L55:
            return r1
        L56:
            return r5
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView
    public java.lang.Object evaluateJavascriptAsync(java.lang.String r6, kotlin.coroutines.Continuation<? super java.lang.String> r7) {
            r5 = this;
            boolean r0 = r7 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView.C43351
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$evaluateJavascriptAsync$1 r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView.C43351) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$evaluateJavascriptAsync$1 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$evaluateJavascriptAsync$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r5 = r0.L$0
            java.lang.String r5 = (java.lang.String) r5
            p020ai.r.b(r7)
            return r7
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L36:
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            p020ai.r.b(r7)
            goto L4c
        L3e:
            p020ai.r.b(r7)
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r7 = r5.awaitLoadingComplete(r0)
            if (r7 != r1) goto L4c
            goto L69
        L4c:
            r0.L$0 = r6
            r0.label = r3
            ei.g r7 = new ei.g
            kotlin.coroutines.Continuation r0 = com.apple.android.music.library3.W.c(r0)
            r7.<init>(r0)
            android.webkit.WebView r5 = r5.androidWebView
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$evaluateJavascriptAsync$2$1 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$evaluateJavascriptAsync$2$1
            r0.<init>(r7)
            r5.evaluateJavascript(r6, r0)
            java.lang.Object r5 = r7.a()
            if (r5 != r1) goto L6a
        L69:
            return r1
        L6a:
            return r5
    }

    public final com.apple.mediaservices.amskit.AMSKit getAmsKit() {
            r0 = this;
            com.apple.mediaservices.amskit.AMSKit r0 = r0.amsKit
            return r0
    }

    public final android.webkit.WebView getAndroidWebView() {
            r0 = this;
            android.webkit.WebView r0 = r0.androidWebView
            return r0
    }

    public final com.apple.mediaservices.amskit.bag.Bag getBag() {
            r0 = this;
            com.apple.mediaservices.amskit.bag.Bag r0 = r0.bag
            return r0
    }

    public final Nj.G getScope() {
            r0 = this;
            Nj.G r0 = r0.scope
            return r0
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView
    public android.view.View getView(android.content.Context r3) {
            r2 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r3, r0)
            android.app.Activity r0 = com.apple.mediaservices.amsuikit.utils.ContextUtilsKt.findActivity(r3)
            android.content.MutableContextWrapper r1 = r2.mutableContextWrapper
            android.app.Activity r1 = com.apple.mediaservices.amsuikit.utils.ContextUtilsKt.findActivity(r1)
            if (r0 == r1) goto L16
            android.content.MutableContextWrapper r0 = r2.mutableContextWrapper
            r0.setBaseContext(r3)
        L16:
            android.webkit.WebView r3 = r2.androidWebView
            android.view.ViewParent r3 = r3.getParent()
            boolean r0 = r3 instanceof android.view.ViewGroup
            if (r0 == 0) goto L23
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            goto L24
        L23:
            r3 = 0
        L24:
            if (r3 == 0) goto L2b
            android.webkit.WebView r0 = r2.androidWebView
            r3.removeView(r0)
        L2b:
            android.webkit.WebView r2 = r2.androidWebView
            return r2
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView
    public void loadDataWithBaseURLWithAMSScripts(java.net.URL r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.net.URL r7) {
            r2 = this;
            java.lang.String r0 = "data"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerScripts r0 = r2.webContainerScripts
            java.lang.String r0 = r0.getScriptsAsHTMLTags()
            android.webkit.WebView r2 = r2.androidWebView
            r1 = 0
            if (r3 == 0) goto L15
            java.lang.String r3 = r3.toExternalForm()
            goto L16
        L15:
            r3 = r1
        L16:
            java.lang.String r4 = A.c.d(r0, r4)
            if (r7 == 0) goto L20
            java.lang.String r1 = r7.toExternalForm()
        L20:
            r7 = r1
            r2.loadDataWithBaseURL(r3, r4, r5, r6, r7)
            return
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView
    public void loadUrlWithAMSScripts(java.lang.String r2, java.util.Map<java.lang.String, java.lang.String> r3) {
            r1 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "additionalHttpHeaders"
            kotlin.jvm.internal.l.g(r3, r0)
            java.nio.charset.Charset r0 = Gj.C1150b.f5517b
            byte[] r2 = r2.getBytes(r0)
            java.lang.String r0 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            r0 = 8
            byte[] r2 = android.util.Base64.encode(r2, r0)
            java.lang.String r0 = "encode(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            java.lang.String r2 = Gj.w.w(r2)
            java.lang.String r0 = "amskit://"
            java.lang.String r2 = r0.concat(r2)
            android.webkit.WebView r1 = r1.androidWebView
            r1.loadUrl(r2, r3)
            return
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView
    public void setPadding(int r3) {
            r2 = this;
            float r0 = (float) r3
            android.webkit.WebView r1 = r2.androidWebView
            float r1 = r1.getScale()
            float r0 = r0 / r1
            int r0 = (int) r0
            java.lang.Integer r1 = r2._currentScaledTopPaddingPx
            if (r1 != 0) goto Le
            goto L14
        Le:
            int r1 = r1.intValue()
            if (r1 == r0) goto L16
        L14:
            r1 = 1
            goto L17
        L16:
            r1 = 0
        L17:
            r2._lastSetTopPaddingValue = r3
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            r2._currentScaledTopPaddingPx = r3
            if (r1 == 0) goto L3a
            android.webkit.WebView r2 = r2.androidWebView
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r1 = "document.body.style.paddingTop=\""
            r3.<init>(r1)
            r3.append(r0)
            java.lang.String r0 = "px\";"
            r3.append(r0)
            java.lang.String r3 = r3.toString()
            r0 = 0
            r2.evaluateJavascript(r3, r0)
        L3a:
            return
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView
    public void setXMLTheme(int r2) {
            r1 = this;
            int r0 = r1.currentThemeResId
            if (r2 != r0) goto L5
            return
        L5:
            r1.currentThemeResId = r2
            android.view.ContextThemeWrapper r1 = r1.currentThemeWrapper
            r1.setTheme(r2)
            return
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.IUIKitAndroidWebView
    public java.lang.Object updateUserScripts(java.util.List<java.lang.String> r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            r5 = this;
            boolean r0 = r7 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView.C43361
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$updateUserScripts$1 r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView.C43361) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$updateUserScripts$1 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView$updateUserScripts$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r6 = r0.L$0
            java.util.Iterator r6 = (java.util.Iterator) r6
            p020ai.r.b(r7)
            goto L5b
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L36:
            p020ai.r.b(r7)
            goto L51
        L3a:
            p020ai.r.b(r7)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerScripts r7 = r5.webContainerScripts
            boolean r6 = r7.replaceUserScripts(r6)
            if (r6 != 0) goto L48
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L48:
            r0.label = r4
            java.lang.Object r6 = r5.awaitLoadingComplete(r0)
            if (r6 != r1) goto L51
            goto L71
        L51:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerScripts r6 = r5.webContainerScripts
            Fj.i r6 = r6.getUserScriptsOnly$AMSUIKit_release()
            java.util.Iterator r6 = r6.iterator()
        L5b:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L72
            java.lang.Object r7 = r6.next()
            java.lang.String r7 = (java.lang.String) r7
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r7 = r5.evaluateJavascriptAsync(r7, r0)
            if (r7 != r1) goto L5b
        L71:
            return r1
        L72:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
