package com.apple.mediaservices.amsuikit.pageview.webcontainer.webview;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\u001a?\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001f\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a/\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u00180\u0016H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0017\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\"\u0014\u0010!\u001a\u00020 8\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\"\"\u0014\u0010#\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010$\"\u0014\u0010%\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010$\"\u0014\u0010&\u001a\u00020 8\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010\"¨\u0006'"}, d2 = {"Ljava/net/URL;", "url", "Landroid/webkit/WebResourceRequest;", "request", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;", "webContainerScripts", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bag", "", "injectScripts", "Landroid/webkit/WebResourceResponse;", "handleAMSUrlInterception", "(Ljava/net/URL;Landroid/webkit/WebResourceRequest;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/Bag;Z)Landroid/webkit/WebResourceResponse;", "Lcom/apple/mediaservices/amskit/network/HTTPResponse;", "response", "", "applySetCookieHeaders", "(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)V", "toWebResourceResponseInjectScripts", "(Lcom/apple/mediaservices/amskit/network/HTTPResponse;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;)Landroid/webkit/WebResourceResponse;", "Lkotlin/Function1;", "", "Ljava/io/InputStream;", "getBody", "toWebResourceResponse", "(Lcom/apple/mediaservices/amskit/network/HTTPResponse;Loi/l;)Landroid/webkit/WebResourceResponse;", "", "error", "errorWebResourceResponse", "(Ljava/lang/Throwable;)Landroid/webkit/WebResourceResponse;", "", "MAX_PROGRESS", "I", "AMSKIT_URL_SCHEME", "Ljava/lang/String;", "TAG", "AMS_NETWORK_ERROR_STATUS_CODE", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UIKitAndroidWebViewKt {
    private static final java.lang.String AMSKIT_URL_SCHEME = "amskit";
    private static final int AMS_NETWORK_ERROR_STATUS_CODE = 502;
    private static final int MAX_PROGRESS = 100;
    private static final java.lang.String TAG = "UIKitAndroidWebView";

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebViewKt$handleAMSUrlInterception$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Landroid/webkit/WebResourceResponse;", "<anonymous>", "(LNj/G;)Landroid/webkit/WebResourceResponse;"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebViewKt$handleAMSUrlInterception$1", f = "UIKitAndroidWebView.kt", l = {380, 387}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super android.webkit.WebResourceResponse>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.AMSKit $amsKit;
        final /* synthetic */ com.apple.mediaservices.amskit.bag.Bag $bag;
        final /* synthetic */ boolean $injectScripts;
        final /* synthetic */ android.webkit.WebResourceRequest $request;
        final /* synthetic */ java.net.URL $url;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerScripts $webContainerScripts;
        java.lang.Object L$0;
        int label;

        public AnonymousClass1(com.apple.mediaservices.amskit.AMSKit r1, java.net.URL r2, com.apple.mediaservices.amskit.bag.Bag r3, android.webkit.WebResourceRequest r4, boolean r5, com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerScripts r6, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebViewKt.AnonymousClass1> r7) {
                r0 = this;
                r0.$amsKit = r1
                r0.$url = r2
                r0.$bag = r3
                r0.$request = r4
                r0.$injectScripts = r5
                r0.$webContainerScripts = r6
                r1 = 2
                r0.<init>(r1, r7)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r9, kotlin.coroutines.Continuation<?> r10) {
                r8 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebViewKt$handleAMSUrlInterception$1 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebViewKt$handleAMSUrlInterception$1
                com.apple.mediaservices.amskit.AMSKit r1 = r8.$amsKit
                java.net.URL r2 = r8.$url
                com.apple.mediaservices.amskit.bag.Bag r3 = r8.$bag
                android.webkit.WebResourceRequest r4 = r8.$request
                boolean r5 = r8.$injectScripts
                com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerScripts r6 = r8.$webContainerScripts
                r7 = r10
                r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super android.webkit.WebResourceResponse> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebViewKt$handleAMSUrlInterception$1 r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebViewKt.AnonymousClass1) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super android.webkit.WebResourceResponse> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.label
                r2 = 1
                r3 = 2
                r4 = 0
                if (r1 == 0) goto L25
                if (r1 == r2) goto L1d
                if (r1 != r3) goto L15
                p020ai.r.b(r10)     // Catch: java.lang.Throwable -> L12
                goto Lc2
            L12:
                r10 = move-exception
                goto L123
            L15:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L1d:
                java.lang.Object r1 = r9.L$0
                com.apple.mediaservices.amskit.AndroidBundleInfo r1 = (com.apple.mediaservices.amskit.AndroidBundleInfo) r1
                p020ai.r.b(r10)     // Catch: java.lang.Throwable -> L12
                goto L96
            L25:
                p020ai.r.b(r10)
                com.apple.mediaservices.amskit.AMSKit r10 = r9.$amsKit     // Catch: java.lang.Throwable -> L12
                com.apple.mediaservices.amskit.AndroidBundleInfo r1 = r10.getBundleInfo()     // Catch: java.lang.Throwable -> L12
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Options$Companion r10 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Options.Companion     // Catch: java.lang.Throwable -> L12
                java.net.URL r10 = r9.$url     // Catch: java.lang.Throwable -> L12
                com.apple.mediaservices.amskit.bag.Bag r5 = r9.$bag     // Catch: java.lang.Throwable -> L12
                android.webkit.WebResourceRequest r6 = r9.$request     // Catch: java.lang.Throwable -> L12
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$OptionsBuilder r7 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$OptionsBuilder     // Catch: java.lang.Throwable -> L12
                r7.<init>(r10, r5, r1)     // Catch: java.lang.Throwable -> L12
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod r5 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod.Get     // Catch: java.lang.Throwable -> L12
                r7.setMethod(r5)     // Catch: java.lang.Throwable -> L12
                java.util.Map r5 = r6.getRequestHeaders()     // Catch: java.lang.Throwable -> L12
                java.lang.String r6 = "getRequestHeaders(...)"
                kotlin.jvm.internal.l.f(r5, r6)     // Catch: java.lang.Throwable -> L12
                java.util.Set r5 = r5.entrySet()     // Catch: java.lang.Throwable -> L12
                java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Throwable -> L12
            L51:
                boolean r6 = r5.hasNext()     // Catch: java.lang.Throwable -> L12
                if (r6 == 0) goto L70
                java.lang.Object r6 = r5.next()     // Catch: java.lang.Throwable -> L12
                java.util.Map$Entry r6 = (java.util.Map.Entry) r6     // Catch: java.lang.Throwable -> L12
                java.lang.Object r8 = r6.getKey()     // Catch: java.lang.Throwable -> L12
                java.lang.String r8 = (java.lang.String) r8     // Catch: java.lang.Throwable -> L12
                java.lang.Object r6 = r6.getValue()     // Catch: java.lang.Throwable -> L12
                java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Throwable -> L12
                kotlin.jvm.internal.l.d(r8)     // Catch: java.lang.Throwable -> L12
                r7.withHeader(r8, r6)     // Catch: java.lang.Throwable -> L12
                goto L51
            L70:
                android.webkit.CookieManager r5 = android.webkit.CookieManager.getInstance()     // Catch: java.lang.Throwable -> L12
                java.lang.String r10 = r10.toString()     // Catch: java.lang.Throwable -> L12
                java.lang.String r10 = r5.getCookie(r10)     // Catch: java.lang.Throwable -> L12
                if (r10 == 0) goto L83
                java.lang.String r5 = "Cookie"
                r7.withHeader(r5, r10)     // Catch: java.lang.Throwable -> L12
            L83:
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Options r10 = r7.build()     // Catch: java.lang.Throwable -> L12
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask r5 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.INSTANCE     // Catch: java.lang.Throwable -> L12
                com.apple.mediaservices.amskit.AMSKit r6 = r9.$amsKit     // Catch: java.lang.Throwable -> L12
                r9.L$0 = r1     // Catch: java.lang.Throwable -> L12
                r9.label = r2     // Catch: java.lang.Throwable -> L12
                java.lang.Object r10 = r5.perform(r6, r10, r9)     // Catch: java.lang.Throwable -> L12
                if (r10 != r0) goto L96
                goto Lc1
            L96:
                com.apple.mediaservices.amskit.bindings.Expected r10 = (com.apple.mediaservices.amskit.bindings.Expected) r10     // Catch: java.lang.Throwable -> L12
                java.net.URL r2 = r9.$url     // Catch: java.lang.Throwable -> L12
                boolean r5 = r10 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success     // Catch: java.lang.Throwable -> L12
                if (r5 == 0) goto L108
                com.apple.mediaservices.amskit.bindings.Expected$Success r10 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r10     // Catch: java.lang.Throwable -> L12
                java.lang.Object r10 = r10.getValue()     // Catch: java.lang.Throwable -> L12
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Result r10 = (com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Result) r10     // Catch: java.lang.Throwable -> L12
                com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$Options$Companion r2 = com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.Options.Companion     // Catch: java.lang.Throwable -> L12
                com.apple.mediaservices.amskit.bag.Bag r2 = r9.$bag     // Catch: java.lang.Throwable -> L12
                com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$OptionsBuilder r5 = new com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$OptionsBuilder     // Catch: java.lang.Throwable -> L12
                r5.<init>(r2, r1)     // Catch: java.lang.Throwable -> L12
                com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask$Options r1 = r5.build()     // Catch: java.lang.Throwable -> L12
                com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask r2 = com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.INSTANCE     // Catch: java.lang.Throwable -> L12
                com.apple.mediaservices.amskit.AMSKit r5 = r9.$amsKit     // Catch: java.lang.Throwable -> L12
                r9.L$0 = r4     // Catch: java.lang.Throwable -> L12
                r9.label = r3     // Catch: java.lang.Throwable -> L12
                java.lang.Object r10 = r2.perform(r5, r10, r1, r9)     // Catch: java.lang.Throwable -> L12
                if (r10 != r0) goto Lc2
            Lc1:
                return r0
            Lc2:
                com.apple.mediaservices.amskit.bindings.Expected r10 = (com.apple.mediaservices.amskit.bindings.Expected) r10     // Catch: java.lang.Throwable -> L12
                java.net.URL r0 = r9.$url     // Catch: java.lang.Throwable -> L12
                boolean r1 = r10 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success     // Catch: java.lang.Throwable -> L12
                if (r1 == 0) goto Led
                com.apple.mediaservices.amskit.bindings.Expected$Success r10 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r10     // Catch: java.lang.Throwable -> L12
                java.lang.Object r10 = r10.getValue()     // Catch: java.lang.Throwable -> L12
                com.apple.mediaservices.amskit.network.HTTPResponse r10 = (com.apple.mediaservices.amskit.network.HTTPResponse) r10     // Catch: java.lang.Throwable -> L12
                boolean r0 = r9.$injectScripts     // Catch: java.lang.Throwable -> L12
                com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerScripts r1 = r9.$webContainerScripts     // Catch: java.lang.Throwable -> L12
                if (r0 == 0) goto Ldf
                android.webkit.WebResourceResponse r0 = com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebViewKt.access$toWebResourceResponseInjectScripts(r10, r1)     // Catch: java.lang.Throwable -> Ldd
                goto Le3
            Ldd:
                r0 = move-exception
                goto Le7
            Ldf:
                android.webkit.WebResourceResponse r0 = com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebViewKt.toWebResourceResponse$default(r10, r4, r3, r4)     // Catch: java.lang.Throwable -> Ldd
            Le3:
                N5.b0.b(r10, r4)     // Catch: java.lang.Throwable -> L12
                return r0
            Le7:
                throw r0     // Catch: java.lang.Throwable -> Le8
            Le8:
                r1 = move-exception
                N5.b0.b(r10, r0)     // Catch: java.lang.Throwable -> L12
                throw r1     // Catch: java.lang.Throwable -> L12
            Led:
                boolean r1 = r10 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure     // Catch: java.lang.Throwable -> L12
                if (r1 == 0) goto L102
                com.apple.mediaservices.amskit.bindings.Expected$Failure r10 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r10     // Catch: java.lang.Throwable -> L12
                com.apple.mediaservices.amskit.AMSException r10 = r10.getException()     // Catch: java.lang.Throwable -> L12
                java.util.Objects.toString(r0)     // Catch: java.lang.Throwable -> L12
                java.util.Objects.toString(r10)     // Catch: java.lang.Throwable -> L12
                android.webkit.WebResourceResponse r9 = com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebViewKt.access$errorWebResourceResponse(r10)     // Catch: java.lang.Throwable -> L12
                return r9
            L102:
                ai.n r10 = new ai.n     // Catch: java.lang.Throwable -> L12
                r10.<init>()     // Catch: java.lang.Throwable -> L12
                throw r10     // Catch: java.lang.Throwable -> L12
            L108:
                boolean r0 = r10 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure     // Catch: java.lang.Throwable -> L12
                if (r0 == 0) goto L11d
                com.apple.mediaservices.amskit.bindings.Expected$Failure r10 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r10     // Catch: java.lang.Throwable -> L12
                com.apple.mediaservices.amskit.AMSException r10 = r10.getException()     // Catch: java.lang.Throwable -> L12
                java.util.Objects.toString(r2)     // Catch: java.lang.Throwable -> L12
                java.util.Objects.toString(r10)     // Catch: java.lang.Throwable -> L12
                android.webkit.WebResourceResponse r9 = com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebViewKt.access$errorWebResourceResponse(r10)     // Catch: java.lang.Throwable -> L12
                return r9
            L11d:
                ai.n r10 = new ai.n     // Catch: java.lang.Throwable -> L12
                r10.<init>()     // Catch: java.lang.Throwable -> L12
                throw r10     // Catch: java.lang.Throwable -> L12
            L123:
                java.net.URL r9 = r9.$url
                java.util.Objects.toString(r9)
                r10.toString()
                android.webkit.WebResourceResponse r9 = com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebViewKt.access$errorWebResourceResponse(r10)
                return r9
        }
    }

    public static /* synthetic */ boolean a(kotlin.Pair r0) {
            boolean r0 = toWebResourceResponse$lambda$2(r0)
            return r0
    }

    public static final /* synthetic */ android.webkit.WebResourceResponse access$errorWebResourceResponse(java.lang.Throwable r0) {
            android.webkit.WebResourceResponse r0 = errorWebResourceResponse(r0)
            return r0
    }

    public static final /* synthetic */ android.webkit.WebResourceResponse access$handleAMSUrlInterception(java.net.URL r0, android.webkit.WebResourceRequest r1, com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerScripts r2, com.apple.mediaservices.amskit.AMSKit r3, com.apple.mediaservices.amskit.bag.Bag r4, boolean r5) {
            android.webkit.WebResourceResponse r0 = handleAMSUrlInterception(r0, r1, r2, r3, r4, r5)
            return r0
    }

    public static final /* synthetic */ android.webkit.WebResourceResponse access$toWebResourceResponseInjectScripts(com.apple.mediaservices.amskit.network.HTTPResponse r0, com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerScripts r1) {
            android.webkit.WebResourceResponse r0 = toWebResourceResponseInjectScripts(r0, r1)
            return r0
    }

    public static final void applySetCookieHeaders(com.apple.mediaservices.amskit.network.HTTPResponse r3) {
            java.lang.String r0 = "response"
            kotlin.jvm.internal.l.g(r3, r0)
            android.webkit.CookieManager r0 = android.webkit.CookieManager.getInstance()
            java.net.URL r1 = r3.getUrl()
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "toString(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r2 = 1
            r0.setAcceptCookie(r2)
            java.lang.String r2 = "Set-Cookie"
            Fj.i r3 = r3.getHeader(r2)
            java.util.Iterator r3 = r3.iterator()
        L24:
            boolean r2 = r3.hasNext()
            if (r2 == 0) goto L34
            java.lang.Object r2 = r3.next()
            java.lang.String r2 = (java.lang.String) r2
            r0.setCookie(r1, r2)
            goto L24
        L34:
            return
    }

    public static /* synthetic */ java.io.InputStream b(com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerScripts r0, com.apple.mediaservices.amskit.network.HTTPResponse r1, java.lang.String r2) {
            java.io.InputStream r0 = toWebResourceResponseInjectScripts$lambda$0(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ java.io.ByteArrayInputStream c(com.apple.mediaservices.amskit.network.HTTPResponse r0, java.lang.String r1) {
            java.io.ByteArrayInputStream r0 = toWebResourceResponse$lambda$1(r0, r1)
            return r0
    }

    private static final android.webkit.WebResourceResponse errorWebResourceResponse(java.lang.Throwable r7) {
            android.webkit.WebResourceResponse r0 = new android.webkit.WebResourceResponse
            bi.y r5 = p042bi.y.f36259a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "AMS networking error: "
            r1.<init>(r2)
            java.lang.Class r7 = r7.getClass()
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            vi.d r7 = r2.b(r7)
            java.lang.String r7 = r7.i()
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            java.nio.charset.Charset r1 = Gj.C1150b.f5517b
            java.io.ByteArrayInputStream r6 = new java.io.ByteArrayInputStream
            byte[] r7 = r7.getBytes(r1)
            java.lang.String r1 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r7, r1)
            r6.<init>(r7)
            r3 = 502(0x1f6, float:7.03E-43)
            java.lang.String r4 = "AMS Networking Error"
            java.lang.String r1 = "text/plain"
            r2 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    private static final android.webkit.WebResourceResponse handleAMSUrlInterception(java.net.URL r8, android.webkit.WebResourceRequest r9, com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerScripts r10, com.apple.mediaservices.amskit.AMSKit r11, com.apple.mediaservices.amskit.bag.Bag r12, boolean r13) {
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebViewKt$handleAMSUrlInterception$1 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebViewKt$handleAMSUrlInterception$1
            r7 = 0
            r2 = r8
            r4 = r9
            r6 = r10
            r1 = r11
            r3 = r12
            r5 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            ei.f r8 = p108ei.f.f57341a
            java.lang.Object r8 = Nj.C1699g.d(r8, r0)
            android.webkit.WebResourceResponse r8 = (android.webkit.WebResourceResponse) r8
            return r8
    }

    public static final android.webkit.WebResourceResponse toWebResourceResponse(com.apple.mediaservices.amskit.network.HTTPResponse r13, p308oi.l<? super java.lang.String, ? extends java.io.InputStream> r14) {
            java.lang.String r0 = "response"
            kotlin.jvm.internal.l.g(r13, r0)
            java.lang.String r0 = "getBody"
            kotlin.jvm.internal.l.g(r14, r0)
            java.lang.String r0 = "Content-Type"
            Fj.i r0 = r13.getHeader(r0)
            java.lang.Object r0 = Fj.t.E(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L28
            r1 = 59
            java.lang.String r0 = Gj.A.h0(r0, r1)
            java.lang.CharSequence r0 = Gj.A.k0(r0)
            java.lang.String r0 = r0.toString()
        L26:
            r2 = r0
            goto L2a
        L28:
            r0 = 0
            goto L26
        L2a:
            java.lang.String r0 = "Content-Encoding"
            Fj.i r0 = r13.getHeader(r0)
            java.lang.Object r0 = Fj.t.E(r0)
            r3 = r0
            java.lang.String r3 = (java.lang.String) r3
            boolean r0 = r13.isStatusCodeSuccessful()
            if (r0 == 0) goto L41
            java.lang.String r0 = "OK"
        L3f:
            r5 = r0
            goto L44
        L41:
            java.lang.String r0 = "Error"
            goto L3f
        L44:
            Fj.i r0 = r13.getAllHeaders()
            O.u r1 = new O.u
            r4 = 4
            r1.<init>(r4)
            Fj.e r0 = Fj.t.C(r0, r1)
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            Fj.e$a r4 = new Fj.e$a
            r4.<init>(r0)
        L5c:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L88
            java.lang.Object r0 = r4.next()
            kotlin.Pair r0 = (kotlin.Pair) r0
            java.lang.Object r6 = r0.getFirst()
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r7 = r1.get(r6)
            if (r7 != 0) goto L7c
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r1.put(r6, r7)
        L7c:
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r0 = r0.getSecond()
            java.lang.String r0 = (java.lang.String) r0
            r7.add(r0)
            goto L5c
        L88:
            java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
            int r0 = r1.size()
            int r0 = p042bi.G.n(r0)
            r6.<init>(r0)
            java.util.Set r0 = r1.entrySet()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L9f:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lc7
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r4 = r1.getKey()
            java.lang.Object r1 = r1.getValue()
            java.util.List r1 = (java.util.List) r1
            r7 = r1
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            r10 = 0
            r11 = 0
            java.lang.String r8 = ", "
            r9 = 0
            r12 = 62
            java.lang.String r1 = p042bi.v.j0(r7, r8, r9, r10, r11, r12)
            r6.put(r4, r1)
            goto L9f
        Lc7:
            applySetCookieHeaders(r13)
            java.lang.Object r14 = r14.invoke(r2)
            r7 = r14
            java.io.InputStream r7 = (java.io.InputStream) r7
            android.webkit.WebResourceResponse r1 = new android.webkit.WebResourceResponse
            int r4 = r13.getStatusCode()
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return r1
    }

    public static /* synthetic */ android.webkit.WebResourceResponse toWebResourceResponse$default(com.apple.mediaservices.amskit.network.HTTPResponse r0, p308oi.l r1, int r2, java.lang.Object r3) {
            r2 = r2 & 2
            if (r2 == 0) goto La
            Ck.j0 r1 = new Ck.j0
            r2 = 2
            r1.<init>(r0, r2)
        La:
            android.webkit.WebResourceResponse r0 = toWebResourceResponse(r0, r1)
            return r0
    }

    private static final java.io.ByteArrayInputStream toWebResourceResponse$lambda$1(com.apple.mediaservices.amskit.network.HTTPResponse r0, java.lang.String r1) {
            java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream
            byte[] r0 = r0.getBody()
            r1.<init>(r0)
            return r1
    }

    private static final boolean toWebResourceResponse$lambda$2(kotlin.Pair r2) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r2 = r2.getFirst()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r0 = "Set-Cookie"
            r1 = 1
            boolean r2 = Gj.w.y(r2, r0, r1)
            return r2
    }

    private static final android.webkit.WebResourceResponse toWebResourceResponseInjectScripts(com.apple.mediaservices.amskit.network.HTTPResponse r2, com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerScripts r3) {
            W.t r0 = new W.t
            r1 = 2
            r0.<init>(r3, r1, r2)
            android.webkit.WebResourceResponse r2 = toWebResourceResponse(r2, r0)
            return r2
    }

    private static final java.io.InputStream toWebResourceResponseInjectScripts$lambda$0(com.apple.mediaservices.amsuikit.pageview.webcontainer.WebContainerScripts r2, com.apple.mediaservices.amskit.network.HTTPResponse r3, java.lang.String r4) {
            java.lang.String r0 = "text/html"
            r1 = 1
            boolean r4 = Gj.w.y(r4, r0, r1)
            if (r4 == 0) goto L2c
            java.lang.String r2 = r2.getScriptsAsHTMLTags()
            java.nio.charset.Charset r4 = Gj.C1150b.f5517b
            java.io.ByteArrayInputStream r0 = new java.io.ByteArrayInputStream
            byte[] r2 = r2.getBytes(r4)
            java.lang.String r4 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r2, r4)
            r0.<init>(r2)
            java.io.SequenceInputStream r2 = new java.io.SequenceInputStream
            java.io.ByteArrayInputStream r4 = new java.io.ByteArrayInputStream
            byte[] r3 = r3.getBody()
            r4.<init>(r3)
            r2.<init>(r0, r4)
            return r2
        L2c:
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream
            byte[] r3 = r3.getBody()
            r2.<init>(r3)
            return r2
    }
}
