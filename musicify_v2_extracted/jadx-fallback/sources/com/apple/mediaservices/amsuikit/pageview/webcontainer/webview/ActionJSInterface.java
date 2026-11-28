package com.apple.mediaservices.amsuikit.pageview.webcontainer.webview;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0014\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/ActionJSInterface;", "", "Landroid/webkit/WebView;", "webView", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;", "webJSDataProvider", "<init>", "(Landroid/webkit/WebView;LNj/G;Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;)V", "", "eventId", "", "resultJsonString", "LNj/r0;", "handleResponse", "(ILjava/lang/String;)LNj/r0;", "", "error", "", "handleError", "(ILjava/lang/Throwable;)V", "Lcom/apple/mediaservices/amskit/AMSException;", "(ILcom/apple/mediaservices/amskit/AMSException;)LNj/r0;", "args", "postMessage", "(ILjava/lang/String;)V", "Landroid/webkit/WebView;", "getWebView", "()Landroid/webkit/WebView;", "LNj/G;", "getScope", "()LNj/G;", "Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;", "getWebJSDataProvider", "()Lcom/apple/mediaservices/amskit/webcontainers/WebJSDataProvider;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ActionJSInterface {
    public static final int $stable = 8;
    private final Nj.G scope;
    private final com.apple.mediaservices.amskit.webcontainers.WebJSDataProvider webJSDataProvider;
    private final android.webkit.WebView webView;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface$handleError$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface$handleError$1", f = "ActionJSInterface.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.AMSException $error;
        final /* synthetic */ int $eventId;
        int label;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.AMSException r1, com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface r2, int r3, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface.AnonymousClass1> r4) {
                r0 = this;
                r0.$error = r1
                r0.this$0 = r2
                r0.$eventId = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface$handleError$1 r3 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface$handleError$1
                com.apple.mediaservices.amskit.AMSException r0 = r2.$error
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface r1 = r2.this$0
                int r2 = r2.$eventId
                r3.<init>(r0, r1, r2, r4)
                return r3
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface$handleError$1 r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface.AnonymousClass1) r0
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
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                r11 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r0 = r11.label
                if (r0 != 0) goto L6b
                p020ai.r.b(r12)
                com.apple.mediaservices.amskit.AMSException r12 = r11.$error
                long r0 = r12.errorCode
                int r4 = (int) r0
                java.lang.String r5 = r12.getCategory()
                com.apple.mediaservices.amskit.AMSException r12 = r11.$error
                java.lang.String r12 = r12.getMessage()
                if (r12 != 0) goto L1c
                java.lang.String r12 = ""
            L1c:
                r7 = r12
                gk.z r12 = new gk.z
                r12.<init>()
                kotlin.Unit r0 = kotlin.Unit.f62964a
                gk.y r8 = r12.a()
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError r2 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError
                r9 = 1
                r10 = 0
                r3 = 0
                java.lang.String r6 = ""
                r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
                gk.c$a r12 = gk.AbstractC5005c.f58899d
                r12.getClass()
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError$Companion r0 = com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.WebJSError.Companion
                bk.c r0 = r0.serializer()
                java.lang.String r12 = r12.d(r0, r2)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface r0 = r11.this$0
                android.webkit.WebView r0 = r0.getWebView()
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "window.webkit.messageHandlers.callback._handleError("
                r1.<init>(r2)
                int r11 = r11.$eventId
                r1.append(r11)
                java.lang.String r11 = ", "
                r1.append(r11)
                r1.append(r12)
                r11 = 41
                r1.append(r11)
                java.lang.String r11 = r1.toString()
                r12 = 0
                r0.evaluateJavascript(r11, r12)
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
            L6b:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface$handleResponse$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface$handleResponse$1", f = "ActionJSInterface.kt", l = {}, m = "invokeSuspend")
    public static final class C43321 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ int $eventId;
        final /* synthetic */ java.lang.String $resultJsonString;
        int label;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface this$0;

        public C43321(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface r1, int r2, java.lang.String r3, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface.C43321> r4) {
                r0 = this;
                r0.this$0 = r1
                r0.$eventId = r2
                r0.$resultJsonString = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface$handleResponse$1 r3 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface$handleResponse$1
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface r0 = r2.this$0
                int r1 = r2.$eventId
                java.lang.String r2 = r2.$resultJsonString
                r3.<init>(r0, r1, r2, r4)
                return r3
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface$handleResponse$1 r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface.C43321) r0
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
                if (r0 != 0) goto L35
                p020ai.r.b(r3)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface r3 = r2.this$0
                android.webkit.WebView r3 = r3.getWebView()
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "window.webkit.messageHandlers.callback._handleResponse("
                r0.<init>(r1)
                int r1 = r2.$eventId
                r0.append(r1)
                java.lang.String r1 = ", "
                r0.append(r1)
                java.lang.String r2 = r2.$resultJsonString
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                r0 = 0
                r3.evaluateJavascript(r2, r0)
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
            L35:
                java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
                r2.<init>(r3)
                throw r2
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface$postMessage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface$postMessage$1", f = "ActionJSInterface.kt", l = {28}, m = "invokeSuspend")
    public static final class C43331 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ java.lang.String $args;
        final /* synthetic */ int $eventId;
        int label;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface this$0;

        public C43331(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface r1, java.lang.String r2, int r3, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface.C43331> r4) {
                r0 = this;
                r0.this$0 = r1
                r0.$args = r2
                r0.$eventId = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface$postMessage$1 r3 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface$postMessage$1
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface r0 = r2.this$0
                java.lang.String r1 = r2.$args
                int r2 = r2.$eventId
                r3.<init>(r0, r1, r2, r4)
                return r3
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface$postMessage$1 r0 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface.C43331) r0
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
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.label
                r2 = 1
                if (r1 == 0) goto L19
                if (r1 != r2) goto L11
                p020ai.r.b(r4)     // Catch: java.lang.Throwable -> Ld com.apple.mediaservices.amskit.AMSException -> Lf
                goto L2d
            Ld:
                r4 = move-exception
                goto L41
            Lf:
                r4 = move-exception
                goto L49
            L11:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L19:
                p020ai.r.b(r4)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface r4 = r3.this$0     // Catch: java.lang.Throwable -> Ld com.apple.mediaservices.amskit.AMSException -> Lf
                com.apple.mediaservices.amskit.webcontainers.WebJSDataProvider r4 = r4.getWebJSDataProvider()     // Catch: java.lang.Throwable -> Ld com.apple.mediaservices.amskit.AMSException -> Lf
                java.lang.String r1 = r3.$args     // Catch: java.lang.Throwable -> Ld com.apple.mediaservices.amskit.AMSException -> Lf
                r3.label = r2     // Catch: java.lang.Throwable -> Ld com.apple.mediaservices.amskit.AMSException -> Lf
                java.lang.Object r4 = r4.postMessage(r1, r3)     // Catch: java.lang.Throwable -> Ld com.apple.mediaservices.amskit.AMSException -> Lf
                if (r4 != r0) goto L2d
                return r0
            L2d:
                com.apple.mediaservices.amskit.bindings.Expected r4 = (com.apple.mediaservices.amskit.bindings.Expected) r4     // Catch: java.lang.Throwable -> Ld com.apple.mediaservices.amskit.AMSException -> Lf
                java.lang.Object r4 = r4.getOrThrow()     // Catch: java.lang.Throwable -> Ld com.apple.mediaservices.amskit.AMSException -> Lf
                byte[] r4 = (byte[]) r4     // Catch: java.lang.Throwable -> Ld com.apple.mediaservices.amskit.AMSException -> Lf
                java.lang.String r4 = Gj.w.w(r4)     // Catch: java.lang.Throwable -> Ld com.apple.mediaservices.amskit.AMSException -> Lf
                int r0 = r3.$eventId     // Catch: java.lang.Throwable -> Ld com.apple.mediaservices.amskit.AMSException -> Lf
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface r1 = r3.this$0     // Catch: java.lang.Throwable -> Ld com.apple.mediaservices.amskit.AMSException -> Lf
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface.access$handleResponse(r1, r0, r4)     // Catch: java.lang.Throwable -> Ld com.apple.mediaservices.amskit.AMSException -> Lf
                goto L50
            L41:
                int r0 = r3.$eventId
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface r3 = r3.this$0
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface.access$handleError(r3, r0, r4)
                goto L50
            L49:
                int r0 = r3.$eventId
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface r3 = r3.this$0
                com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface.access$handleError(r3, r0, r4)
            L50:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public ActionJSInterface(android.webkit.WebView r2, Nj.G r3, com.apple.mediaservices.amskit.webcontainers.WebJSDataProvider r4) {
            r1 = this;
            java.lang.String r0 = "webView"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "webJSDataProvider"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.webView = r2
            r1.scope = r3
            r1.webJSDataProvider = r4
            return
    }

    public static final /* synthetic */ Nj.InterfaceC1721r0 access$handleError(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface r0, int r1, com.apple.mediaservices.amskit.AMSException r2) {
            Nj.r0 r0 = r0.handleError(r1, r2)
            return r0
    }

    public static final /* synthetic */ void access$handleError(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface r0, int r1, java.lang.Throwable r2) {
            r0.handleError(r1, r2)
            return
    }

    public static final /* synthetic */ Nj.InterfaceC1721r0 access$handleResponse(com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface r0, int r1, java.lang.String r2) {
            Nj.r0 r0 = r0.handleResponse(r1, r2)
            return r0
    }

    private final Nj.InterfaceC1721r0 handleError(int r5, com.apple.mediaservices.amskit.AMSException r6) {
            r4 = this;
            Nj.G r0 = r4.scope
            Xj.c r1 = Nj.Y.f13596a
            Oj.e r1 = Uj.q.f22955a
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface$handleError$1 r2 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface$handleError$1
            r3 = 0
            r2.<init>(r6, r4, r5, r3)
            r4 = 2
            Nj.J0 r4 = Nj.C1699g.c(r0, r1, r3, r2, r4)
            return r4
    }

    private final void handleError(int r10, java.lang.Throwable r11) {
            r9 = this;
            com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.unknown
            com.apple.mediaservices.amskit.AMSException$Category r2 = com.apple.mediaservices.amskit.AMSException.Category.Generic
            java.lang.String r11 = r11.getMessage()
            if (r11 != 0) goto Le
            java.lang.String r11 = ""
        Le:
            r3 = r11
            r7 = 56
            r8 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.handleError(r10, r0)
            return
    }

    private final Nj.InterfaceC1721r0 handleResponse(int r5, java.lang.String r6) {
            r4 = this;
            Nj.G r0 = r4.scope
            Xj.c r1 = Nj.Y.f13596a
            Oj.e r1 = Uj.q.f22955a
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface$handleResponse$1 r2 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface$handleResponse$1
            r3 = 0
            r2.<init>(r4, r5, r6, r3)
            r4 = 2
            Nj.J0 r4 = Nj.C1699g.c(r0, r1, r3, r2, r4)
            return r4
    }

    public final Nj.G getScope() {
            r0 = this;
            Nj.G r0 = r0.scope
            return r0
    }

    public final com.apple.mediaservices.amskit.webcontainers.WebJSDataProvider getWebJSDataProvider() {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.WebJSDataProvider r0 = r0.webJSDataProvider
            return r0
    }

    public final android.webkit.WebView getWebView() {
            r0 = this;
            android.webkit.WebView r0 = r0.webView
            return r0
    }

    @android.webkit.JavascriptInterface
    public final void postMessage(int r5, java.lang.String r6) {
            r4 = this;
            java.lang.String r0 = "args"
            kotlin.jvm.internal.l.g(r6, r0)
            Nj.G r0 = r4.scope
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface$postMessage$1 r2 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.ActionJSInterface$postMessage$1
            r3 = 0
            r2.<init>(r4, r6, r5, r3)
            r4 = 2
            Nj.C1699g.c(r0, r1, r3, r2, r4)
            return
    }
}
