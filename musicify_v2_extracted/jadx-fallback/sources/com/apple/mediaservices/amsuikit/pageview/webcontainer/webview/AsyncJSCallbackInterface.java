package com.apple.mediaservices.amsuikit.pageview.webcontainer.webview;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0087@¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0018\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001e\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR,\u0010\"\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/AsyncJSCallbackInterface;", "", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;", "webView", "LNj/G;", "scope", "<init>", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;LNj/G;)V", "", "id", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "result", "", "handleCallServiceResponse", "(ILcom/apple/mediaservices/amskit/bindings/Expected;)V", "", "js", "callAsyncJavaScriptRaw", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "json", "callServiceResponse", "(ILjava/lang/String;)V", "errorMessage", "callServiceError", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;", "LNj/G;", "LZj/a;", "mutex", "LZj/a;", "idCounter", "I", "", "LNj/r;", "callServiceResultMap", "Ljava/util/Map;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AsyncJSCallbackInterface {
    public static final int $stable = 8;
    private final java.util.Map<java.lang.Integer, Nj.r<com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAny>>> callServiceResultMap;
    private int idCounter;
    private final Zj.a mutex;
    private final Nj.G scope;
    private final com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView webView;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.AsyncJSCallbackInterface$callAsyncJavaScriptRaw$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.AsyncJSCallbackInterface", f = "AsyncJSCallbackInterface.kt", l = {116, 61, 68}, m = "callAsyncJavaScriptRaw")
    public static final class AnonymousClass1 extends p150gi.c {
        int I$0;
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.AsyncJSCallbackInterface this$0;

        public AnonymousClass1(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.AsyncJSCallbackInterface r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.AsyncJSCallbackInterface.AnonymousClass1> r2) {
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
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.AsyncJSCallbackInterface r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.callAsyncJavaScriptRaw(r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.AsyncJSCallbackInterface$handleCallServiceResponse$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.AsyncJSCallbackInterface$handleCallServiceResponse$1", f = "AsyncJSCallbackInterface.kt", l = {116}, m = "invokeSuspend")
    public static final class C43341 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ int $id;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAny> $result;
        int I$0;
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        int label;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.AsyncJSCallbackInterface this$0;

        public C43341(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.AsyncJSCallbackInterface r1, int r2, com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAny> r3, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.AsyncJSCallbackInterface.C43341> r4) {
                r0 = this;
                r0.this$0 = r1
                r0.$id = r2
                r0.$result = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.AsyncJSCallbackInterface$handleCallServiceResponse$1 r3 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.AsyncJSCallbackInterface$handleCallServiceResponse$1
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.AsyncJSCallbackInterface r0 = r2.this$0
                int r1 = r2.$id
                com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAny> r2 = r2.$result
                r3.<init>(r0, r1, r2, r4)
                return r3
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.AsyncJSCallbackInterface$handleCallServiceResponse$1 r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.AsyncJSCallbackInterface.C43341) r0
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
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.label
                r2 = 1
                if (r1 == 0) goto L23
                if (r1 != r2) goto L1b
                int r0 = r5.I$0
                java.lang.Object r1 = r5.L$2
                com.apple.mediaservices.amskit.bindings.Expected r1 = (com.apple.mediaservices.amskit.bindings.Expected) r1
                java.lang.Object r2 = r5.L$1
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.AsyncJSCallbackInterface r2 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.AsyncJSCallbackInterface) r2
                java.lang.Object r5 = r5.L$0
                Zj.a r5 = (Zj.a) r5
                p020ai.r.b(r6)
                goto L47
            L1b:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L23:
                p020ai.r.b(r6)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.AsyncJSCallbackInterface r6 = r5.this$0
                Zj.a r6 = com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.AsyncJSCallbackInterface.access$getMutex$p(r6)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.AsyncJSCallbackInterface r1 = r5.this$0
                int r3 = r5.$id
                com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAny> r4 = r5.$result
                r5.L$0 = r6
                r5.L$1 = r1
                r5.L$2 = r4
                r5.I$0 = r3
                r5.label = r2
                java.lang.Object r5 = r6.a(r5)
                if (r5 != r0) goto L43
                return r0
            L43:
                r5 = r6
                r2 = r1
                r0 = r3
                r1 = r4
            L47:
                r6 = 0
                java.util.Map r2 = com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.AsyncJSCallbackInterface.access$getCallServiceResultMap$p(r2)     // Catch: java.lang.Throwable -> L64
                java.lang.Integer r3 = new java.lang.Integer     // Catch: java.lang.Throwable -> L64
                r3.<init>(r0)     // Catch: java.lang.Throwable -> L64
                java.lang.Object r0 = r2.remove(r3)     // Catch: java.lang.Throwable -> L64
                Nj.r r0 = (Nj.r) r0     // Catch: java.lang.Throwable -> L64
                if (r0 == 0) goto L66
                r0.u(r1)     // Catch: java.lang.Throwable -> L64
                kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L64
                r5.b(r6)
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
            L64:
                r0 = move-exception
                goto L6e
            L66:
                java.lang.String r0 = "Error got response for call service call that wasn't expected"
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L64
                r1.<init>(r0)     // Catch: java.lang.Throwable -> L64
                throw r1     // Catch: java.lang.Throwable -> L64
            L6e:
                r5.b(r6)
                throw r0
        }
    }

    public AsyncJSCallbackInterface(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView r2, Nj.G r3) {
            r1 = this;
            java.lang.String r0 = "webView"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.webView = r2
            r1.scope = r3
            Zj.c r2 = Zj.d.a()
            r1.mutex = r2
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            r1.callServiceResultMap = r2
            return
    }

    public static final /* synthetic */ java.util.Map access$getCallServiceResultMap$p(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.AsyncJSCallbackInterface r0) {
            java.util.Map<java.lang.Integer, Nj.r<com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAny>>> r0 = r0.callServiceResultMap
            return r0
    }

    public static final /* synthetic */ Zj.a access$getMutex$p(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.AsyncJSCallbackInterface r0) {
            Zj.a r0 = r0.mutex
            return r0
    }

    private final void handleCallServiceResponse(int r5, com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAny> r6) {
            r4 = this;
            Nj.G r0 = r4.scope
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.AsyncJSCallbackInterface$handleCallServiceResponse$1 r2 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.AsyncJSCallbackInterface$handleCallServiceResponse$1
            r3 = 0
            r2.<init>(r4, r5, r6, r3)
            r4 = 2
            Nj.C1699g.c(r0, r1, r3, r2, r4)
            return
    }

    public final java.lang.Object callAsyncJavaScriptRaw(java.lang.String r11, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAny>> r12) {
            r10 = this;
            boolean r0 = r12 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.AsyncJSCallbackInterface.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r12
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.AsyncJSCallbackInterface$callAsyncJavaScriptRaw$1 r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.AsyncJSCallbackInterface.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.AsyncJSCallbackInterface$callAsyncJavaScriptRaw$1 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.AsyncJSCallbackInterface$callAsyncJavaScriptRaw$1
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            r4 = 3
            r5 = 2
            r6 = 0
            if (r2 == 0) goto L51
            if (r2 == r3) goto L41
            if (r2 == r5) goto L36
            if (r2 != r4) goto L2e
            p020ai.r.b(r12)
            return r12
        L2e:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L36:
            int r11 = r0.I$0
            java.lang.Object r2 = r0.L$0
            Nj.r r2 = (Nj.r) r2
            p020ai.r.b(r12)
            goto Lbe
        L41:
            java.lang.Object r11 = r0.L$2
            Zj.a r11 = (Zj.a) r11
            java.lang.Object r2 = r0.L$1
            Nj.r r2 = (Nj.r) r2
            java.lang.Object r3 = r0.L$0
            java.lang.String r3 = (java.lang.String) r3
            p020ai.r.b(r12)
            goto L6e
        L51:
            p020ai.r.b(r12)
            Nj.s r12 = new Nj.s
            r12.<init>()
            Zj.a r2 = r10.mutex
            r0.L$0 = r11
            r0.L$1 = r12
            r0.L$2 = r2
            r0.label = r3
            java.lang.Object r3 = r2.a(r0)
            if (r3 != r1) goto L6b
            goto Le3
        L6b:
            r3 = r11
            r11 = r2
            r2 = r12
        L6e:
            int r12 = r10.idCounter     // Catch: java.lang.Throwable -> Le5
            int r7 = r12 + 1
            r10.idCounter = r7     // Catch: java.lang.Throwable -> Le5
            java.lang.Integer r7 = new java.lang.Integer     // Catch: java.lang.Throwable -> Le5
            r7.<init>(r12)     // Catch: java.lang.Throwable -> Le5
            java.util.Map<java.lang.Integer, Nj.r<com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAny>>> r8 = r10.callServiceResultMap     // Catch: java.lang.Throwable -> Le5
            r8.put(r7, r2)     // Catch: java.lang.Throwable -> Le5
            r11.b(r6)
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r7 = "\n            (()=>{\n                (async () => {\n                    "
            r11.<init>(r7)
            r11.append(r3)
            java.lang.String r3 = "\n                })()\n                .then((result)=> {\n                    AMSCoreCallService.callServiceResponse("
            r11.append(r3)
            r11.append(r12)
            java.lang.String r3 = ", result ? JSON.stringify(result) : null)\n                }).catch((e)=> {\n                    AMSCoreCallService.callServiceError("
            r11.append(r3)
            r11.append(r12)
            java.lang.String r3 = ", e.toString())\n                });\n                return 0;\n            })();\n        "
            r11.append(r3)
            java.lang.String r11 = r11.toString()
            java.lang.String r11 = Gj.s.l(r11)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView r3 = r10.webView
            r0.L$0 = r2
            r0.L$1 = r6
            r0.L$2 = r6
            r0.I$0 = r12
            r0.label = r5
            java.lang.Object r11 = r3.evaluateJavascriptAsync(r11, r0)
            if (r11 != r1) goto Lbb
            goto Le3
        Lbb:
            r9 = r12
            r12 = r11
            r11 = r9
        Lbe:
            java.lang.String r12 = (java.lang.String) r12
            java.lang.String r3 = "0"
            boolean r3 = kotlin.jvm.internal.l.c(r12, r3)
            if (r3 != 0) goto Ld9
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "JS failed to execute. Result="
            r3.<init>(r5)
            r3.append(r12)
            java.lang.String r12 = r3.toString()
            r10.callServiceError(r11, r12)
        Ld9:
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r10 = r2.l(r0)
            if (r10 != r1) goto Le4
        Le3:
            return r1
        Le4:
            return r10
        Le5:
            r10 = move-exception
            r11.b(r6)
            throw r10
    }

    @android.webkit.JavascriptInterface
    public final void callServiceError(int r11, java.lang.String r12) {
            r10 = this;
            java.lang.String r0 = "errorMessage"
            kotlin.jvm.internal.l.g(r12, r0)
            com.apple.mediaservices.amskit.AMSException r1 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r2 = com.apple.mediaservices.amskit.AMSException.ErrorCode.unknown
            com.apple.mediaservices.amskit.AMSException$Category r3 = com.apple.mediaservices.amskit.AMSException.Category.Generic
            r8 = 56
            r9 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r4 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            com.apple.mediaservices.amskit.bindings.Expected$Companion r12 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.bindings.Expected r12 = r12.failure(r1)
            r10.handleCallServiceResponse(r11, r12)
            return
    }

    @android.webkit.JavascriptInterface
    public final void callServiceResponse(int r3, java.lang.String r4) {
            r2 = this;
            if (r4 != 0) goto Lf
            com.apple.mediaservices.amskit.bindings.Expected$Companion r4 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.datastorage.AMSAny r0 = new com.apple.mediaservices.amskit.datastorage.AMSAny
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.bindings.Expected r4 = r4.success(r0)
            goto L15
        Lf:
            com.apple.mediaservices.amskit.datastorage.AMSAny$Companion r0 = com.apple.mediaservices.amskit.datastorage.AMSAny.Companion
            com.apple.mediaservices.amskit.bindings.Expected r4 = r0.fromJson(r4)
        L15:
            r2.handleCallServiceResponse(r3, r4)
            return
    }
}
