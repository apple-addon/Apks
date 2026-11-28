package com.apple.mediaservices.amskit.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\r2\u0006\u0010%\u001a\u00020\"H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\r2\u0006\u0010(\u001a\u00020\"H\u0016¢\u0006\u0004\b)\u0010'J\u000f\u0010*\u001a\u00020\"H\u0016¢\u0006\u0004\b*\u0010$J\u0017\u0010-\u001a\u00020\r2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\rH\u0016¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\r2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b1\u0010.J\u000f\u00103\u001a\u000202H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00106\u001a\u000205H\u0016¢\u0006\u0004\b6\u00107J\u001f\u0010<\u001a\u00020;2\u0006\u00108\u001a\u00020+2\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020;2\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\tH\u0016¢\u0006\u0004\b@\u0010\u000bJ\u0017\u0010B\u001a\u00020\t2\u0006\u0010A\u001a\u000209H\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010G\u001a\u00020F2\u0006\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\rH\u0016¢\u0006\u0004\bI\u00100J\u000f\u0010J\u001a\u00020\rH\u0016¢\u0006\u0004\bJ\u00100J\u000f\u0010K\u001a\u00020\rH\u0016¢\u0006\u0004\bK\u00100J\u000f\u0010L\u001a\u00020FH\u0016¢\u0006\u0004\bL\u0010MJ\u000f\u0010O\u001a\u00020NH\u0016¢\u0006\u0004\bO\u0010PJ\u0017\u0010T\u001a\u00020S2\u0006\u0010R\u001a\u00020QH\u0016¢\u0006\u0004\bT\u0010UJ!\u0010Z\u001a\u00020F2\u0006\u0010W\u001a\u00020V2\b\u0010Y\u001a\u0004\u0018\u00010XH\u0016¢\u0006\u0004\bZ\u0010[J\u000f\u0010\\\u001a\u000209H\u0016¢\u0006\u0004\b\\\u0010]J\u001f\u0010a\u001a\u00020F2\u0006\u0010^\u001a\u00020\t2\u0006\u0010`\u001a\u00020_H\u0016¢\u0006\u0004\ba\u0010bJ\u0017\u0010e\u001a\u00020d2\u0006\u0010c\u001a\u00020\tH\u0016¢\u0006\u0004\be\u0010fR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010g\u001a\u0004\bh\u0010iR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010j\u001a\u0004\bk\u0010l¨\u0006m"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WebViewNativeWrapper;", "Lcom/apple/mediaservices/amskit/bindings/AndroidWebView;", "Lcom/apple/mediaservices/amskit/bindings/IViewBase;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebView;", "view", "LNj/G;", "scope", "<init>", "(Lcom/apple/mediaservices/amskit/webcontainers/IWebView;LNj/G;)V", "", "getAccessibilityIdentifier", "()Ljava/lang/String;", "identifier", "", "setAccessibilityIdentifier", "(Ljava/lang/String;)V", "", "alpha", "Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;", "animationDuration", "setAlpha", "(DLcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;)V", "Lcom/apple/mediaservices/amskit/bindings/IViewColor;", "getBackgroundColor", "()Lcom/apple/mediaservices/amskit/bindings/IViewColor;", "color", "setBackgroundColor", "(Lcom/apple/mediaservices/amskit/bindings/IViewColor;)V", "Lcom/apple/mediaservices/amskit/bindings/StringTask;", "getTintColor", "()Lcom/apple/mediaservices/amskit/bindings/StringTask;", "Lcom/apple/mediaservices/amskit/bindings/ViewRect;", "getFrame", "()Lcom/apple/mediaservices/amskit/bindings/ViewRect;", "", "getEdgesPropagatingSafeAreaInsetsToSubviews", "()B", "edges", "setEdgesPropagatingSafeAreaInsetsToSubviews", "(B)V", "style", "setUserInterfaceStyle", "getUserInterfaceStyle", "Lcom/apple/mediaservices/amskit/bindings/IView;", "subview", "addSubview", "(Lcom/apple/mediaservices/amskit/bindings/IView;)V", "removeFromSuperview", "()V", "bringSubviewToFront", "Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;", "getJVMView", "()Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;", "Lcom/apple/mediaservices/amskit/bindings/IWindow;", "getWindow", "()Lcom/apple/mediaservices/amskit/bindings/IWindow;", "v", "", "animated", "Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;", "present", "(Lcom/apple/mediaservices/amskit/bindings/IView;Z)Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;", "dismiss", "(Z)Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;", "debugDescription", "fromRoot", "getViewHierarchyString", "(Z)Ljava/lang/String;", "Lcom/apple/mediaservices/amskit/bindings/StringVector;", "additionalScripts", "Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "updateUserScripts", "(Lcom/apple/mediaservices/amskit/bindings/StringVector;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "tearDownRefreshControl", "setUpRefreshControl", "setIsContentLoaded", "awaitNextStablePresentationUpdate", "()Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "Lcom/apple/mediaservices/amskit/bindings/IViewTask;", "takeSnapshot", "()Lcom/apple/mediaservices/amskit/bindings/IViewTask;", "Lcom/apple/mediaservices/amskit/bindings/WebJSRequest;", "jsRequest", "Lcom/apple/mediaservices/amskit/bindings/WebJSResponseTask;", "sendJSRequest", "(Lcom/apple/mediaservices/amskit/bindings/WebJSRequest;)Lcom/apple/mediaservices/amskit/bindings/WebJSResponseTask;", "Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;", "request", "Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;", "response", "loadRequest", "(Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "getIsContentLoaded", "()Z", "function", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;", "arguments", "callAsyncJavaScript", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "script", "Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask;", "evaluateJavaScript", "(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebView;", "getView", "()Lcom/apple/mediaservices/amskit/webcontainers/IWebView;", "LNj/G;", "getScope", "()LNj/G;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class WebViewNativeWrapper extends com.apple.mediaservices.amskit.bindings.AndroidWebView implements com.apple.mediaservices.amskit.bindings.IViewBase {
    private final Nj.G scope;
    private final com.apple.mediaservices.amskit.webcontainers.IWebView view;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$awaitNextStablePresentationUpdate$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$awaitNextStablePresentationUpdate$1", f = "IWebView.kt", l = {173}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.UnitTask.Completable $task;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.bindings.UnitTask.Completable r1, com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper.AnonymousClass1> r3) {
                r0 = this;
                r0.$task = r1
                r0.this$0 = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$awaitNextStablePresentationUpdate$1 r2 = new com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$awaitNextStablePresentationUpdate$1
                com.apple.mediaservices.amskit.bindings.UnitTask$Completable r0 = r1.$task
                com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper r1 = r1.this$0
                r2.<init>(r0, r1, r3)
                return r2
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$awaitNextStablePresentationUpdate$1 r0 = (com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper.AnonymousClass1) r0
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
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                p020ai.r.b(r4)     // Catch: java.lang.Throwable -> Ld
                goto L2b
            Ld:
                r4 = move-exception
                goto L5b
            Lf:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L17:
                p020ai.r.b(r4)
                com.apple.mediaservices.amskit.bindings.Expected$Companion r4 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper r4 = r3.this$0
                com.apple.mediaservices.amskit.webcontainers.IWebView r4 = r4.getView()     // Catch: java.lang.Throwable -> Ld
                r3.label = r2     // Catch: java.lang.Throwable -> Ld
                java.lang.Object r4 = r4.awaitNextStablePresentationUpdate(r3)     // Catch: java.lang.Throwable -> Ld
                if (r4 != r0) goto L2b
                return r0
            L2b:
                com.apple.mediaservices.amskit.bindings.Expected r4 = (com.apple.mediaservices.amskit.bindings.Expected) r4     // Catch: java.lang.Throwable -> Ld
                boolean r0 = r4 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure     // Catch: java.lang.Throwable -> Ld
                if (r0 == 0) goto L43
                com.apple.mediaservices.amskit.bindings.Error$Companion r0 = com.apple.mediaservices.amskit.bindings.Error.Companion     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.Expected$Failure r4 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r4     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.AMSException r4 = r4.getException()     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.Error r4 = r0.exceptionToError(r4)     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.ExpectedUnit r0 = new com.apple.mediaservices.amskit.bindings.ExpectedUnit     // Catch: java.lang.Throwable -> Ld
                r0.<init>(r4)     // Catch: java.lang.Throwable -> Ld
                goto L66
            L43:
                boolean r0 = r4 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success     // Catch: java.lang.Throwable -> Ld
                if (r0 == 0) goto L55
                com.apple.mediaservices.amskit.bindings.Expected$Success r4 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r4     // Catch: java.lang.Throwable -> Ld
                java.lang.Object r4 = r4.getValue()     // Catch: java.lang.Throwable -> Ld
                kotlin.Unit r4 = (kotlin.Unit) r4     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.ExpectedUnit r0 = new com.apple.mediaservices.amskit.bindings.ExpectedUnit     // Catch: java.lang.Throwable -> Ld
                r0.<init>(r4)     // Catch: java.lang.Throwable -> Ld
                goto L66
            L55:
                ai.n r4 = new ai.n     // Catch: java.lang.Throwable -> Ld
                r4.<init>()     // Catch: java.lang.Throwable -> Ld
                throw r4     // Catch: java.lang.Throwable -> Ld
            L5b:
                com.apple.mediaservices.amskit.bindings.Error$Companion r0 = com.apple.mediaservices.amskit.bindings.Error.Companion
                com.apple.mediaservices.amskit.bindings.Error r4 = r0.exceptionToError(r4)
                com.apple.mediaservices.amskit.bindings.ExpectedUnit r0 = new com.apple.mediaservices.amskit.bindings.ExpectedUnit
                r0.<init>(r4)
            L66:
                com.apple.mediaservices.amskit.bindings.UnitTask$Completable r3 = r3.$task
                r3.complete(r0)
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$callAsyncJavaScript$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$callAsyncJavaScript$1", f = "IWebView.kt", l = {238}, m = "invokeSuspend")
    public static final class C42621 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl $arguments;
        final /* synthetic */ java.lang.String $function;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.UnitTask.Completable $task;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper this$0;

        public C42621(com.apple.mediaservices.amskit.bindings.UnitTask.Completable r1, com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper r2, java.lang.String r3, com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r4, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper.C42621> r5) {
                r0 = this;
                r0.$task = r1
                r0.this$0 = r2
                r0.$function = r3
                r0.$arguments = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$callAsyncJavaScript$1 r0 = new com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$callAsyncJavaScript$1
                com.apple.mediaservices.amskit.bindings.UnitTask$Completable r1 = r6.$task
                com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper r2 = r6.this$0
                java.lang.String r3 = r6.$function
                com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r4 = r6.$arguments
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$callAsyncJavaScript$1 r0 = (com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper.C42621) r0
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
                int r1 = r4.label
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                p020ai.r.b(r5)     // Catch: java.lang.Throwable -> Ld
                goto L33
            Ld:
                r5 = move-exception
                goto L63
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                p020ai.r.b(r5)
                com.apple.mediaservices.amskit.bindings.Expected$Companion r5 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper r5 = r4.this$0
                java.lang.String r1 = r4.$function
                com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r3 = r4.$arguments
                com.apple.mediaservices.amskit.webcontainers.IWebView r5 = r5.getView()     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3 = r3.wrap()     // Catch: java.lang.Throwable -> Ld
                r4.label = r2     // Catch: java.lang.Throwable -> Ld
                java.lang.Object r5 = r5.callAsyncJavaScript(r1, r3, r4)     // Catch: java.lang.Throwable -> Ld
                if (r5 != r0) goto L33
                return r0
            L33:
                com.apple.mediaservices.amskit.bindings.Expected r5 = (com.apple.mediaservices.amskit.bindings.Expected) r5     // Catch: java.lang.Throwable -> Ld
                boolean r0 = r5 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure     // Catch: java.lang.Throwable -> Ld
                if (r0 == 0) goto L4b
                com.apple.mediaservices.amskit.bindings.Error$Companion r0 = com.apple.mediaservices.amskit.bindings.Error.Companion     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.Expected$Failure r5 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r5     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.AMSException r5 = r5.getException()     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.Error r5 = r0.exceptionToError(r5)     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.ExpectedUnit r0 = new com.apple.mediaservices.amskit.bindings.ExpectedUnit     // Catch: java.lang.Throwable -> Ld
                r0.<init>(r5)     // Catch: java.lang.Throwable -> Ld
                goto L6e
            L4b:
                boolean r0 = r5 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success     // Catch: java.lang.Throwable -> Ld
                if (r0 == 0) goto L5d
                com.apple.mediaservices.amskit.bindings.Expected$Success r5 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r5     // Catch: java.lang.Throwable -> Ld
                java.lang.Object r5 = r5.getValue()     // Catch: java.lang.Throwable -> Ld
                kotlin.Unit r5 = (kotlin.Unit) r5     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.ExpectedUnit r0 = new com.apple.mediaservices.amskit.bindings.ExpectedUnit     // Catch: java.lang.Throwable -> Ld
                r0.<init>(r5)     // Catch: java.lang.Throwable -> Ld
                goto L6e
            L5d:
                ai.n r5 = new ai.n     // Catch: java.lang.Throwable -> Ld
                r5.<init>()     // Catch: java.lang.Throwable -> Ld
                throw r5     // Catch: java.lang.Throwable -> Ld
            L63:
                com.apple.mediaservices.amskit.bindings.Error$Companion r0 = com.apple.mediaservices.amskit.bindings.Error.Companion
                com.apple.mediaservices.amskit.bindings.Error r5 = r0.exceptionToError(r5)
                com.apple.mediaservices.amskit.bindings.ExpectedUnit r0 = new com.apple.mediaservices.amskit.bindings.ExpectedUnit
                r0.<init>(r5)
            L6e:
                com.apple.mediaservices.amskit.bindings.UnitTask$Completable r4 = r4.$task
                r4.complete(r0)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$evaluateJavaScript$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$evaluateJavaScript$1", f = "IWebView.kt", l = {250}, m = "invokeSuspend")
    public static final class C42631 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ java.lang.String $script;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.AMSAnyImplTask.Completable $task;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper this$0;

        public C42631(com.apple.mediaservices.amskit.bindings.AMSAnyImplTask.Completable r1, com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper r2, java.lang.String r3, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper.C42631> r4) {
                r0 = this;
                r0.$task = r1
                r0.this$0 = r2
                r0.$script = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amskit.datastorage.AMSAnyImpl c(com.apple.mediaservices.amskit.datastorage.AMSAny r0) {
                com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r0 = invokeSuspend$lambda$2$lambda$1(r0)
                return r0
        }

        private static final com.apple.mediaservices.amskit.datastorage.AMSAnyImpl invokeSuspend$lambda$2$lambda$1(com.apple.mediaservices.amskit.datastorage.AMSAny r0) {
                com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r0 = r0.getInternal$AMSKit_fullRelease()
                return r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$evaluateJavaScript$1 r3 = new com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$evaluateJavaScript$1
                com.apple.mediaservices.amskit.bindings.AMSAnyImplTask$Completable r0 = r2.$task
                com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper r1 = r2.this$0
                java.lang.String r2 = r2.$script
                r3.<init>(r0, r1, r2, r4)
                return r3
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$evaluateJavaScript$1 r0 = (com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper.C42631) r0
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
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                p020ai.r.b(r4)     // Catch: java.lang.Throwable -> Ld
                goto L2d
            Ld:
                r4 = move-exception
                goto L66
            Lf:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L17:
                p020ai.r.b(r4)
                com.apple.mediaservices.amskit.bindings.Expected$Companion r4 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper r4 = r3.this$0
                java.lang.String r1 = r3.$script
                com.apple.mediaservices.amskit.webcontainers.IWebView r4 = r4.getView()     // Catch: java.lang.Throwable -> Ld
                r3.label = r2     // Catch: java.lang.Throwable -> Ld
                java.lang.Object r4 = r4.evaluateJavaScript(r1, r3)     // Catch: java.lang.Throwable -> Ld
                if (r4 != r0) goto L2d
                return r0
            L2d:
                com.apple.mediaservices.amskit.bindings.Expected r4 = (com.apple.mediaservices.amskit.bindings.Expected) r4     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.webcontainers.j r0 = new com.apple.mediaservices.amskit.webcontainers.j     // Catch: java.lang.Throwable -> Ld
                r0.<init>()     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.Expected r4 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r4, r0)     // Catch: java.lang.Throwable -> Ld
                boolean r0 = r4 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure     // Catch: java.lang.Throwable -> Ld
                if (r0 == 0) goto L4e
                com.apple.mediaservices.amskit.bindings.Error$Companion r0 = com.apple.mediaservices.amskit.bindings.Error.Companion     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.Expected$Failure r4 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r4     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.AMSException r4 = r4.getException()     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.Error r4 = r0.exceptionToError(r4)     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyImpl r0 = new com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyImpl     // Catch: java.lang.Throwable -> Ld
                r0.<init>(r4)     // Catch: java.lang.Throwable -> Ld
                goto L71
            L4e:
                boolean r0 = r4 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success     // Catch: java.lang.Throwable -> Ld
                if (r0 == 0) goto L60
                com.apple.mediaservices.amskit.bindings.Expected$Success r4 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r4     // Catch: java.lang.Throwable -> Ld
                java.lang.Object r4 = r4.getValue()     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r4 = (com.apple.mediaservices.amskit.datastorage.AMSAnyImpl) r4     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyImpl r0 = new com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyImpl     // Catch: java.lang.Throwable -> Ld
                r0.<init>(r4)     // Catch: java.lang.Throwable -> Ld
                goto L71
            L60:
                ai.n r4 = new ai.n     // Catch: java.lang.Throwable -> Ld
                r4.<init>()     // Catch: java.lang.Throwable -> Ld
                throw r4     // Catch: java.lang.Throwable -> Ld
            L66:
                com.apple.mediaservices.amskit.bindings.Error$Companion r0 = com.apple.mediaservices.amskit.bindings.Error.Companion
                com.apple.mediaservices.amskit.bindings.Error r4 = r0.exceptionToError(r4)
                com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyImpl r0 = new com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyImpl
                r0.<init>(r4)
            L71:
                com.apple.mediaservices.amskit.bindings.AMSAnyImplTask$Completable r3 = r3.$task
                r3.complete(r0)
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$getTintColor$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$getTintColor$1", f = "IWebView.kt", l = {105}, m = "invokeSuspend")
    public static final class C42641 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.StringTask.Completable $task;
        java.lang.Object L$0;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper this$0;

        public C42641(com.apple.mediaservices.amskit.bindings.StringTask.Completable r1, com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper.C42641> r3) {
                r0 = this;
                r0.$task = r1
                r0.this$0 = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$getTintColor$1 r2 = new com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$getTintColor$1
                com.apple.mediaservices.amskit.bindings.StringTask$Completable r0 = r1.$task
                com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper r1 = r1.this$0
                r2.<init>(r0, r1, r3)
                return r2
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$getTintColor$1 r0 = (com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper.C42641) r0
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
                int r1 = r4.label
                r2 = 1
                if (r1 == 0) goto L19
                if (r1 != r2) goto L11
                java.lang.Object r4 = r4.L$0
                com.apple.mediaservices.amskit.bindings.StringTask$Completable r4 = (com.apple.mediaservices.amskit.bindings.StringTask.Completable) r4
                p020ai.r.b(r5)
                goto L32
            L11:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L19:
                p020ai.r.b(r5)
                com.apple.mediaservices.amskit.bindings.StringTask$Completable r5 = r4.$task
                com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper r1 = r4.this$0
                com.apple.mediaservices.amskit.webcontainers.IWebView r1 = r1.getView()
                r4.L$0 = r5
                r4.label = r2
                java.lang.Object r4 = r1.getTint(r4)
                if (r4 != r0) goto L2f
                return r0
            L2f:
                r3 = r5
                r5 = r4
                r4 = r3
            L32:
                java.lang.String r5 = (java.lang.String) r5
                com.apple.mediaservices.amskit.bindings.ExpectedString r0 = new com.apple.mediaservices.amskit.bindings.ExpectedString
                r0.<init>(r5)
                r4.complete(r0)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$loadRequest$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$loadRequest$1", f = "IWebView.kt", l = {222}, m = "invokeSuspend")
    public static final class C42651 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.HTTPRequest $request;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.HTTPResponse $response;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.UnitTask.Completable $task;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper this$0;

        public C42651(com.apple.mediaservices.amskit.bindings.HTTPRequest r1, com.apple.mediaservices.amskit.bindings.HTTPResponse r2, com.apple.mediaservices.amskit.bindings.UnitTask.Completable r3, com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper r4, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper.C42651> r5) {
                r0 = this;
                r0.$request = r1
                r0.$response = r2
                r0.$task = r3
                r0.this$0 = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$loadRequest$1 r0 = new com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$loadRequest$1
                com.apple.mediaservices.amskit.bindings.HTTPRequest r1 = r6.$request
                com.apple.mediaservices.amskit.bindings.HTTPResponse r2 = r6.$response
                com.apple.mediaservices.amskit.bindings.UnitTask$Completable r3 = r6.$task
                com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper r4 = r6.this$0
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$loadRequest$1 r0 = (com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper.C42651) r0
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
                int r1 = r4.label
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                p020ai.r.b(r5)     // Catch: java.lang.Throwable -> Ld
                goto L45
            Ld:
                r5 = move-exception
                goto L75
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                p020ai.r.b(r5)
                com.apple.mediaservices.amskit.network.HTTPRequest r5 = new com.apple.mediaservices.amskit.network.HTTPRequest
                com.apple.mediaservices.amskit.bindings.HTTPRequest r1 = r4.$request
                r5.<init>(r1)
                com.apple.mediaservices.amskit.bindings.HTTPResponse r1 = r4.$response
                if (r1 == 0) goto L33
                boolean r1 = r1.isNull()
                if (r1 != 0) goto L33
                com.apple.mediaservices.amskit.network.HTTPResponse r1 = new com.apple.mediaservices.amskit.network.HTTPResponse
                com.apple.mediaservices.amskit.bindings.HTTPResponse r3 = r4.$response
                r1.<init>(r3)
                goto L34
            L33:
                r1 = 0
            L34:
                com.apple.mediaservices.amskit.bindings.Expected$Companion r3 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper r3 = r4.this$0
                com.apple.mediaservices.amskit.webcontainers.IWebView r3 = r3.getView()     // Catch: java.lang.Throwable -> Ld
                r4.label = r2     // Catch: java.lang.Throwable -> Ld
                java.lang.Object r5 = r3.loadRequest(r5, r1, r4)     // Catch: java.lang.Throwable -> Ld
                if (r5 != r0) goto L45
                return r0
            L45:
                com.apple.mediaservices.amskit.bindings.Expected r5 = (com.apple.mediaservices.amskit.bindings.Expected) r5     // Catch: java.lang.Throwable -> Ld
                boolean r0 = r5 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure     // Catch: java.lang.Throwable -> Ld
                if (r0 == 0) goto L5d
                com.apple.mediaservices.amskit.bindings.Error$Companion r0 = com.apple.mediaservices.amskit.bindings.Error.Companion     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.Expected$Failure r5 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r5     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.AMSException r5 = r5.getException()     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.Error r5 = r0.exceptionToError(r5)     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.ExpectedUnit r0 = new com.apple.mediaservices.amskit.bindings.ExpectedUnit     // Catch: java.lang.Throwable -> Ld
                r0.<init>(r5)     // Catch: java.lang.Throwable -> Ld
                goto L80
            L5d:
                boolean r0 = r5 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success     // Catch: java.lang.Throwable -> Ld
                if (r0 == 0) goto L6f
                com.apple.mediaservices.amskit.bindings.Expected$Success r5 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r5     // Catch: java.lang.Throwable -> Ld
                java.lang.Object r5 = r5.getValue()     // Catch: java.lang.Throwable -> Ld
                kotlin.Unit r5 = (kotlin.Unit) r5     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.ExpectedUnit r0 = new com.apple.mediaservices.amskit.bindings.ExpectedUnit     // Catch: java.lang.Throwable -> Ld
                r0.<init>(r5)     // Catch: java.lang.Throwable -> Ld
                goto L80
            L6f:
                ai.n r5 = new ai.n     // Catch: java.lang.Throwable -> Ld
                r5.<init>()     // Catch: java.lang.Throwable -> Ld
                throw r5     // Catch: java.lang.Throwable -> Ld
            L75:
                com.apple.mediaservices.amskit.bindings.Error$Companion r0 = com.apple.mediaservices.amskit.bindings.Error.Companion
                com.apple.mediaservices.amskit.bindings.Error r5 = r0.exceptionToError(r5)
                com.apple.mediaservices.amskit.bindings.ExpectedUnit r0 = new com.apple.mediaservices.amskit.bindings.ExpectedUnit
                r0.<init>(r5)
            L80:
                com.apple.mediaservices.amskit.bindings.UnitTask$Completable r4 = r4.$task
                r4.complete(r0)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$sendJSRequest$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$sendJSRequest$1", f = "IWebView.kt", l = {199}, m = "invokeSuspend")
    public static final class C42661 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.WebJSRequest $jsRequest;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.WebJSResponseTask.Completable $task;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper this$0;

        public C42661(com.apple.mediaservices.amskit.bindings.WebJSResponseTask.Completable r1, com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper r2, com.apple.mediaservices.amskit.bindings.WebJSRequest r3, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper.C42661> r4) {
                r0 = this;
                r0.$task = r1
                r0.this$0 = r2
                r0.$jsRequest = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amskit.bindings.WebJSResponse c(com.apple.mediaservices.amskit.webcontainers.WebJSResponse r0) {
                com.apple.mediaservices.amskit.bindings.WebJSResponse r0 = invokeSuspend$lambda$2$lambda$1(r0)
                return r0
        }

        private static final com.apple.mediaservices.amskit.bindings.WebJSResponse invokeSuspend$lambda$2$lambda$1(com.apple.mediaservices.amskit.webcontainers.WebJSResponse r0) {
                com.apple.mediaservices.amskit.bindings.WebJSResponse r0 = r0.getInternal$AMSKit_fullRelease()
                return r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$sendJSRequest$1 r3 = new com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$sendJSRequest$1
                com.apple.mediaservices.amskit.bindings.WebJSResponseTask$Completable r0 = r2.$task
                com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper r1 = r2.this$0
                com.apple.mediaservices.amskit.bindings.WebJSRequest r2 = r2.$jsRequest
                r3.<init>(r0, r1, r2, r4)
                return r3
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$sendJSRequest$1 r0 = (com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper.C42661) r0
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
                int r1 = r4.label
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                p020ai.r.b(r5)     // Catch: java.lang.Throwable -> Ld
                goto L32
            Ld:
                r5 = move-exception
                goto L6b
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                p020ai.r.b(r5)
                com.apple.mediaservices.amskit.bindings.Expected$Companion r5 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper r5 = r4.this$0
                com.apple.mediaservices.amskit.bindings.WebJSRequest r1 = r4.$jsRequest
                com.apple.mediaservices.amskit.webcontainers.IWebView r5 = r5.getView()     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.webcontainers.WebJSRequest r3 = new com.apple.mediaservices.amskit.webcontainers.WebJSRequest     // Catch: java.lang.Throwable -> Ld
                r3.<init>(r1)     // Catch: java.lang.Throwable -> Ld
                r4.label = r2     // Catch: java.lang.Throwable -> Ld
                java.lang.Object r5 = r5.sendJSRequest(r3, r4)     // Catch: java.lang.Throwable -> Ld
                if (r5 != r0) goto L32
                return r0
            L32:
                com.apple.mediaservices.amskit.bindings.Expected r5 = (com.apple.mediaservices.amskit.bindings.Expected) r5     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.webcontainers.k r0 = new com.apple.mediaservices.amskit.webcontainers.k     // Catch: java.lang.Throwable -> Ld
                r0.<init>()     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.Expected r5 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r5, r0)     // Catch: java.lang.Throwable -> Ld
                boolean r0 = r5 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure     // Catch: java.lang.Throwable -> Ld
                if (r0 == 0) goto L53
                com.apple.mediaservices.amskit.bindings.Error$Companion r0 = com.apple.mediaservices.amskit.bindings.Error.Companion     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.Expected$Failure r5 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r5     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.AMSException r5 = r5.getException()     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.Error r5 = r0.exceptionToError(r5)     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.ExpectedWebJSResponse r0 = new com.apple.mediaservices.amskit.bindings.ExpectedWebJSResponse     // Catch: java.lang.Throwable -> Ld
                r0.<init>(r5)     // Catch: java.lang.Throwable -> Ld
                goto L76
            L53:
                boolean r0 = r5 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success     // Catch: java.lang.Throwable -> Ld
                if (r0 == 0) goto L65
                com.apple.mediaservices.amskit.bindings.Expected$Success r5 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r5     // Catch: java.lang.Throwable -> Ld
                java.lang.Object r5 = r5.getValue()     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.WebJSResponse r5 = (com.apple.mediaservices.amskit.bindings.WebJSResponse) r5     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.ExpectedWebJSResponse r0 = new com.apple.mediaservices.amskit.bindings.ExpectedWebJSResponse     // Catch: java.lang.Throwable -> Ld
                r0.<init>(r5)     // Catch: java.lang.Throwable -> Ld
                goto L76
            L65:
                ai.n r5 = new ai.n     // Catch: java.lang.Throwable -> Ld
                r5.<init>()     // Catch: java.lang.Throwable -> Ld
                throw r5     // Catch: java.lang.Throwable -> Ld
            L6b:
                com.apple.mediaservices.amskit.bindings.Error$Companion r0 = com.apple.mediaservices.amskit.bindings.Error.Companion
                com.apple.mediaservices.amskit.bindings.Error r5 = r0.exceptionToError(r5)
                com.apple.mediaservices.amskit.bindings.ExpectedWebJSResponse r0 = new com.apple.mediaservices.amskit.bindings.ExpectedWebJSResponse
                r0.<init>(r5)
            L76:
                com.apple.mediaservices.amskit.bindings.WebJSResponseTask$Completable r4 = r4.$task
                r4.complete(r0)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$takeSnapshot$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$takeSnapshot$1", f = "IWebView.kt", l = {185}, m = "invokeSuspend")
    public static final class C42671 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.IViewTask.Completable $task;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper this$0;

        public C42671(com.apple.mediaservices.amskit.bindings.IViewTask.Completable r1, com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper.C42671> r3) {
                r0 = this;
                r0.$task = r1
                r0.this$0 = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amskit.bindings.IView c(com.apple.mediaservices.amskit.webcontainers.IView r0) {
                com.apple.mediaservices.amskit.bindings.IView r0 = invokeSuspend$lambda$2$lambda$1(r0)
                return r0
        }

        private static final com.apple.mediaservices.amskit.bindings.IView invokeSuspend$lambda$2$lambda$1(com.apple.mediaservices.amskit.webcontainers.IView r0) {
                com.apple.mediaservices.amskit.bindings.AndroidView r0 = com.apple.mediaservices.amskit.webcontainers.IViewKt.viewNativeWrapper(r0)
                return r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$takeSnapshot$1 r2 = new com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$takeSnapshot$1
                com.apple.mediaservices.amskit.bindings.IViewTask$Completable r0 = r1.$task
                com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper r1 = r1.this$0
                r2.<init>(r0, r1, r3)
                return r2
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$takeSnapshot$1 r0 = (com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper.C42671) r0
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
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                p020ai.r.b(r4)     // Catch: java.lang.Throwable -> Ld
                goto L2b
            Ld:
                r4 = move-exception
                goto L64
            Lf:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L17:
                p020ai.r.b(r4)
                com.apple.mediaservices.amskit.bindings.Expected$Companion r4 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper r4 = r3.this$0
                com.apple.mediaservices.amskit.webcontainers.IWebView r4 = r4.getView()     // Catch: java.lang.Throwable -> Ld
                r3.label = r2     // Catch: java.lang.Throwable -> Ld
                java.lang.Object r4 = r4.takeSnapshot(r3)     // Catch: java.lang.Throwable -> Ld
                if (r4 != r0) goto L2b
                return r0
            L2b:
                com.apple.mediaservices.amskit.bindings.Expected r4 = (com.apple.mediaservices.amskit.bindings.Expected) r4     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.webcontainers.l r0 = new com.apple.mediaservices.amskit.webcontainers.l     // Catch: java.lang.Throwable -> Ld
                r0.<init>()     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.Expected r4 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r4, r0)     // Catch: java.lang.Throwable -> Ld
                boolean r0 = r4 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure     // Catch: java.lang.Throwable -> Ld
                if (r0 == 0) goto L4c
                com.apple.mediaservices.amskit.bindings.Error$Companion r0 = com.apple.mediaservices.amskit.bindings.Error.Companion     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.Expected$Failure r4 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r4     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.AMSException r4 = r4.getException()     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.Error r4 = r0.exceptionToError(r4)     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.ExpectedIView r0 = new com.apple.mediaservices.amskit.bindings.ExpectedIView     // Catch: java.lang.Throwable -> Ld
                r0.<init>(r4)     // Catch: java.lang.Throwable -> Ld
                goto L6f
            L4c:
                boolean r0 = r4 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success     // Catch: java.lang.Throwable -> Ld
                if (r0 == 0) goto L5e
                com.apple.mediaservices.amskit.bindings.Expected$Success r4 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r4     // Catch: java.lang.Throwable -> Ld
                java.lang.Object r4 = r4.getValue()     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.IView r4 = (com.apple.mediaservices.amskit.bindings.IView) r4     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.ExpectedIView r0 = new com.apple.mediaservices.amskit.bindings.ExpectedIView     // Catch: java.lang.Throwable -> Ld
                r0.<init>(r4)     // Catch: java.lang.Throwable -> Ld
                goto L6f
            L5e:
                ai.n r4 = new ai.n     // Catch: java.lang.Throwable -> Ld
                r4.<init>()     // Catch: java.lang.Throwable -> Ld
                throw r4     // Catch: java.lang.Throwable -> Ld
            L64:
                com.apple.mediaservices.amskit.bindings.Error$Companion r0 = com.apple.mediaservices.amskit.bindings.Error.Companion
                com.apple.mediaservices.amskit.bindings.Error r4 = r0.exceptionToError(r4)
                com.apple.mediaservices.amskit.bindings.ExpectedIView r0 = new com.apple.mediaservices.amskit.bindings.ExpectedIView
                r0.<init>(r4)
            L6f:
                com.apple.mediaservices.amskit.bindings.IViewTask$Completable r3 = r3.$task
                r3.complete(r0)
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$updateUserScripts$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$updateUserScripts$1", f = "IWebView.kt", l = {148}, m = "invokeSuspend")
    public static final class C42681 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.StringVector $additionalScripts;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.UnitTask.Completable $task;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper this$0;

        public C42681(com.apple.mediaservices.amskit.bindings.UnitTask.Completable r1, com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper r2, com.apple.mediaservices.amskit.bindings.StringVector r3, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper.C42681> r4) {
                r0 = this;
                r0.$task = r1
                r0.this$0 = r2
                r0.$additionalScripts = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$updateUserScripts$1 r3 = new com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$updateUserScripts$1
                com.apple.mediaservices.amskit.bindings.UnitTask$Completable r0 = r2.$task
                com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper r1 = r2.this$0
                com.apple.mediaservices.amskit.bindings.StringVector r2 = r2.$additionalScripts
                r3.<init>(r0, r1, r2, r4)
                return r3
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$updateUserScripts$1 r0 = (com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper.C42681) r0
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
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                p020ai.r.b(r4)     // Catch: java.lang.Throwable -> Ld
                goto L35
            Ld:
                r4 = move-exception
                goto L65
            Lf:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L17:
                p020ai.r.b(r4)
                com.apple.mediaservices.amskit.bindings.Expected$Companion r4 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper r4 = r3.this$0
                com.apple.mediaservices.amskit.bindings.StringVector r1 = r3.$additionalScripts
                com.apple.mediaservices.amskit.webcontainers.IWebView r4 = r4.getView()     // Catch: java.lang.Throwable -> Ld
                Fj.i r1 = com.apple.mediaservices.amskit.bindings.StringVectorUtilsKt.asSequence(r1)     // Catch: java.lang.Throwable -> Ld
                java.util.List r1 = Fj.t.M(r1)     // Catch: java.lang.Throwable -> Ld
                r3.label = r2     // Catch: java.lang.Throwable -> Ld
                java.lang.Object r4 = r4.updateUserScripts(r1, r3)     // Catch: java.lang.Throwable -> Ld
                if (r4 != r0) goto L35
                return r0
            L35:
                com.apple.mediaservices.amskit.bindings.Expected r4 = (com.apple.mediaservices.amskit.bindings.Expected) r4     // Catch: java.lang.Throwable -> Ld
                boolean r0 = r4 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure     // Catch: java.lang.Throwable -> Ld
                if (r0 == 0) goto L4d
                com.apple.mediaservices.amskit.bindings.Error$Companion r0 = com.apple.mediaservices.amskit.bindings.Error.Companion     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.Expected$Failure r4 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r4     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.AMSException r4 = r4.getException()     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.Error r4 = r0.exceptionToError(r4)     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.ExpectedUnit r0 = new com.apple.mediaservices.amskit.bindings.ExpectedUnit     // Catch: java.lang.Throwable -> Ld
                r0.<init>(r4)     // Catch: java.lang.Throwable -> Ld
                goto L70
            L4d:
                boolean r0 = r4 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success     // Catch: java.lang.Throwable -> Ld
                if (r0 == 0) goto L5f
                com.apple.mediaservices.amskit.bindings.Expected$Success r4 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r4     // Catch: java.lang.Throwable -> Ld
                java.lang.Object r4 = r4.getValue()     // Catch: java.lang.Throwable -> Ld
                kotlin.Unit r4 = (kotlin.Unit) r4     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.ExpectedUnit r0 = new com.apple.mediaservices.amskit.bindings.ExpectedUnit     // Catch: java.lang.Throwable -> Ld
                r0.<init>(r4)     // Catch: java.lang.Throwable -> Ld
                goto L70
            L5f:
                ai.n r4 = new ai.n     // Catch: java.lang.Throwable -> Ld
                r4.<init>()     // Catch: java.lang.Throwable -> Ld
                throw r4     // Catch: java.lang.Throwable -> Ld
            L65:
                com.apple.mediaservices.amskit.bindings.Error$Companion r0 = com.apple.mediaservices.amskit.bindings.Error.Companion
                com.apple.mediaservices.amskit.bindings.Error r4 = r0.exceptionToError(r4)
                com.apple.mediaservices.amskit.bindings.ExpectedUnit r0 = new com.apple.mediaservices.amskit.bindings.ExpectedUnit
                r0.<init>(r4)
            L70:
                com.apple.mediaservices.amskit.bindings.UnitTask$Completable r3 = r3.$task
                r3.complete(r0)
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public WebViewNativeWrapper(com.apple.mediaservices.amskit.webcontainers.IWebView r2, Nj.G r3) {
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.view = r2
            r1.scope = r3
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void addSubview(com.apple.mediaservices.amskit.bindings.IView r2) {
            r1 = this;
            java.lang.String r0 = "subview"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.addSubviewImpl(r2)
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebView
    public com.apple.mediaservices.amskit.bindings.UnitTask awaitNextStablePresentationUpdate() {
            r4 = this;
            com.apple.mediaservices.amskit.bindings.UnitTask$Completable r0 = com.apple.mediaservices.amskit.bindings.UnitTask.Completable.make()
            Nj.G r1 = r4.scope
            kotlin.jvm.internal.l.d(r0)
            com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$awaitNextStablePresentationUpdate$1 r2 = new com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$awaitNextStablePresentationUpdate$1
            r3 = 0
            r2.<init>(r0, r4, r3)
            com.apple.mediaservices.amskit.bindings.TaskKt.launchCatching(r1, r0, r2)
            com.apple.mediaservices.amskit.bindings.UnitTask r4 = r0.takeTask()
            java.lang.String r0 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            return r4
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void bringSubviewToFront(com.apple.mediaservices.amskit.bindings.IView r2) {
            r1 = this;
            java.lang.String r0 = "subview"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.bringSubviewToFrontImpl(r2)
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebView
    public com.apple.mediaservices.amskit.bindings.UnitTask callAsyncJavaScript(java.lang.String r8, com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r9) {
            r7 = this;
            java.lang.String r0 = "function"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "arguments"
            kotlin.jvm.internal.l.g(r9, r0)
            com.apple.mediaservices.amskit.bindings.UnitTask$Completable r2 = com.apple.mediaservices.amskit.bindings.UnitTask.Completable.make()
            Nj.G r0 = r7.scope
            kotlin.jvm.internal.l.d(r2)
            com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$callAsyncJavaScript$1 r1 = new com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$callAsyncJavaScript$1
            r6 = 0
            r3 = r7
            r4 = r8
            r5 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            com.apple.mediaservices.amskit.bindings.TaskKt.launchCatching(r0, r2, r1)
            com.apple.mediaservices.amskit.bindings.UnitTask r7 = r2.takeTask()
            java.lang.String r8 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r7, r8)
            return r7
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public java.lang.String debugDescription() {
            r0 = this;
            java.lang.String r0 = r0.debugDescriptionImpl()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask dismiss(boolean r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask r0 = r0.dismissImpl(r1)
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebView
    public com.apple.mediaservices.amskit.bindings.AMSAnyImplTask evaluateJavaScript(java.lang.String r5) {
            r4 = this;
            java.lang.String r0 = "script"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.mediaservices.amskit.bindings.AMSAnyImplTask$Completable r0 = com.apple.mediaservices.amskit.bindings.AMSAnyImplTask.Completable.make()
            Nj.G r1 = r4.scope
            kotlin.jvm.internal.l.d(r0)
            com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$evaluateJavaScript$1 r2 = new com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$evaluateJavaScript$1
            r3 = 0
            r2.<init>(r0, r4, r5, r3)
            com.apple.mediaservices.amskit.bindings.TaskKt.launchCatching(r1, r0, r2)
            com.apple.mediaservices.amskit.bindings.AMSAnyImplTask r4 = r0.takeTask()
            java.lang.String r5 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            return r4
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public java.lang.String getAccessibilityIdentifier() {
            r0 = this;
            java.lang.String r0 = r0.getAccessibilityIdentifierImpl()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public com.apple.mediaservices.amskit.bindings.IViewColor getBackgroundColor() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.IViewColor r0 = r0.getBackgroundColorImpl()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public byte getEdgesPropagatingSafeAreaInsetsToSubviews() {
            r0 = this;
            byte r0 = r0.getEdgesPropagatingSafeAreaInsetsToSubviewsImpl()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public com.apple.mediaservices.amskit.bindings.ViewRect getFrame() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.ViewRect r0 = r0.getFrameImpl()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebView
    public boolean getIsContentLoaded() {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.IWebView r0 = r0.getView()
            boolean r0 = r0.isContentLoaded()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.AndroidWebView
    public com.apple.mediaservices.amskit.bindings.AndroidViewUtils.Wrapper getJVMView() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.AndroidViewUtils$Wrapper r0 = r0.getJVMViewImpl()
            return r0
    }

    public final Nj.G getScope() {
            r0 = this;
            Nj.G r0 = r0.scope
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebView
    public com.apple.mediaservices.amskit.bindings.StringTask getTintColor() {
            r4 = this;
            com.apple.mediaservices.amskit.bindings.StringTask$Completable r0 = com.apple.mediaservices.amskit.bindings.StringTask.Completable.make()
            Nj.G r1 = r4.scope
            kotlin.jvm.internal.l.d(r0)
            com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$getTintColor$1 r2 = new com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$getTintColor$1
            r3 = 0
            r2.<init>(r0, r4, r3)
            com.apple.mediaservices.amskit.bindings.TaskKt.launchCatching(r1, r0, r2)
            com.apple.mediaservices.amskit.bindings.StringTask r4 = r0.takeTask()
            java.lang.String r0 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            return r4
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public byte getUserInterfaceStyle() {
            r0 = this;
            byte r0 = r0.getUserInterfaceStyleImpl()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewBase
    public /* bridge */ /* synthetic */ com.apple.mediaservices.amskit.webcontainers.IView getView() {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.IWebView r0 = r0.getView()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewBase
    public com.apple.mediaservices.amskit.webcontainers.IWebView getView() {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.IWebView r0 = r0.view
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public java.lang.String getViewHierarchyString(boolean r1) {
            r0 = this;
            java.lang.String r0 = r0.getViewHierarchyStringImpl(r1)
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public com.apple.mediaservices.amskit.bindings.IWindow getWindow() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.IWindow r0 = r0.getWindowImpl()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebView
    public com.apple.mediaservices.amskit.bindings.UnitTask loadRequest(com.apple.mediaservices.amskit.bindings.HTTPRequest r8, com.apple.mediaservices.amskit.bindings.HTTPResponse r9) {
            r7 = this;
            java.lang.String r0 = "request"
            kotlin.jvm.internal.l.g(r8, r0)
            com.apple.mediaservices.amskit.bindings.UnitTask$Completable r4 = com.apple.mediaservices.amskit.bindings.UnitTask.Completable.make()
            Nj.G r0 = r7.scope
            kotlin.jvm.internal.l.d(r4)
            com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$loadRequest$1 r1 = new com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$loadRequest$1
            r6 = 0
            r5 = r7
            r2 = r8
            r3 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            com.apple.mediaservices.amskit.bindings.TaskKt.launchCatching(r0, r4, r1)
            com.apple.mediaservices.amskit.bindings.UnitTask r7 = r4.takeTask()
            java.lang.String r8 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r7, r8)
            return r7
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask present(com.apple.mediaservices.amskit.bindings.IView r2, boolean r3) {
            r1 = this;
            java.lang.String r0 = "v"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask r1 = r1.presentImpl(r2, r3)
            return r1
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void removeFromSuperview() {
            r0 = this;
            r0.removeFromSuperviewImpl()
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebView
    public com.apple.mediaservices.amskit.bindings.WebJSResponseTask sendJSRequest(com.apple.mediaservices.amskit.bindings.WebJSRequest r5) {
            r4 = this;
            java.lang.String r0 = "jsRequest"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.mediaservices.amskit.bindings.WebJSResponseTask$Completable r0 = com.apple.mediaservices.amskit.bindings.WebJSResponseTask.Completable.make()
            Nj.G r1 = r4.scope
            kotlin.jvm.internal.l.d(r0)
            com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$sendJSRequest$1 r2 = new com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$sendJSRequest$1
            r3 = 0
            r2.<init>(r0, r4, r5, r3)
            com.apple.mediaservices.amskit.bindings.TaskKt.launchCatching(r1, r0, r2)
            com.apple.mediaservices.amskit.bindings.WebJSResponseTask r4 = r0.takeTask()
            java.lang.String r5 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            return r4
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void setAccessibilityIdentifier(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "identifier"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.setAccessibilityIdentifierImpl(r2)
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void setAlpha(double r2, com.apple.mediaservices.amskit.bindings.Chrono.Milliseconds r4) {
            r1 = this;
            java.lang.String r0 = "animationDuration"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.setAlphaImpl(r2, r4)
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void setBackgroundColor(com.apple.mediaservices.amskit.bindings.IViewColor r2) {
            r1 = this;
            java.lang.String r0 = "color"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.setBackgroundColorImpl(r2)
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void setEdgesPropagatingSafeAreaInsetsToSubviews(byte r1) {
            r0 = this;
            r0.setEdgesPropagatingSafeAreaInsetsToSubviewsImpl(r1)
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebView
    public void setIsContentLoaded() {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.IWebView r0 = r0.getView()
            r0.setIsContentLoaded()
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebView
    public void setUpRefreshControl() {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.IWebView r0 = r0.getView()
            r0.setUpRefreshControl()
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void setUserInterfaceStyle(byte r1) {
            r0 = this;
            r0.setUserInterfaceStyleImpl(r1)
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebView
    public com.apple.mediaservices.amskit.bindings.IViewTask takeSnapshot() {
            r4 = this;
            com.apple.mediaservices.amskit.bindings.IViewTask$Completable r0 = com.apple.mediaservices.amskit.bindings.IViewTask.Completable.make()
            Nj.G r1 = r4.scope
            kotlin.jvm.internal.l.d(r0)
            com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$takeSnapshot$1 r2 = new com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$takeSnapshot$1
            r3 = 0
            r2.<init>(r0, r4, r3)
            com.apple.mediaservices.amskit.bindings.TaskKt.launchCatching(r1, r0, r2)
            com.apple.mediaservices.amskit.bindings.IViewTask r4 = r0.takeTask()
            java.lang.String r0 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            return r4
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebView
    public void tearDownRefreshControl() {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.IWebView r0 = r0.getView()
            r0.tearDownRefreshControl()
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebView
    public com.apple.mediaservices.amskit.bindings.UnitTask updateUserScripts(com.apple.mediaservices.amskit.bindings.StringVector r5) {
            r4 = this;
            java.lang.String r0 = "additionalScripts"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.mediaservices.amskit.bindings.UnitTask$Completable r0 = com.apple.mediaservices.amskit.bindings.UnitTask.Completable.make()
            Nj.G r1 = r4.scope
            kotlin.jvm.internal.l.d(r0)
            com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$updateUserScripts$1 r2 = new com.apple.mediaservices.amskit.webcontainers.WebViewNativeWrapper$updateUserScripts$1
            r3 = 0
            r2.<init>(r0, r4, r5, r3)
            com.apple.mediaservices.amskit.bindings.TaskKt.launchCatching(r1, r0, r2)
            com.apple.mediaservices.amskit.bindings.UnitTask r4 = r0.takeTask()
            java.lang.String r5 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            return r4
    }
}
