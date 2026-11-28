package com.apple.mediaservices.amsuikit.pageview.pageviewcontents;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\t2\u0006\u0010\u0011\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u0013J\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\t2\u0006\u0010\u0016\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u0017J\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\t2\u0006\u0010\u0011\u001a\u00020\u001aH\u0096@¢\u0006\u0002\u0010\u001bJ\"\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00150\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0096@¢\u0006\u0002\u0010\u001dJ$\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\t2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0096@¢\u0006\u0002\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020%H\u0016J\u0016\u0010'\u001a\u00020(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\tH\u0016J\b\u0010+\u001a\u00020(H\u0016J\u001c\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\t2\u0006\u0010.\u001a\u00020/H\u0096@¢\u0006\u0002\u00100R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u00061"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/WebHandler;", "Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebHandlerWithResult;", "webContainerOptions", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;", "webContainerPageContentsHandler", "Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;", "<init>", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;)V", "result", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getResult", "()Lcom/apple/mediaservices/amskit/bindings/Expected;", "setResult", "(Lcom/apple/mediaservices/amskit/bindings/Expected;)V", "handleAuthenticateRequest", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;", "request", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;", "(Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleAction", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "action", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleDialogRequest", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "didResolveWithResult", "(Lcom/apple/mediaservices/amskit/bindings/Expected;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleOpenUrl", "url", "Ljava/net/URL;", "type", "Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler$OpenURLType;", "(Ljava/net/URL;Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler$OpenURLType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "didEncodeNetworkRequest", "Lcom/apple/mediaservices/amskit/network/HTTPRequest;", "httpRequest", "didFinishPurchaseWithResult", "", "expected", "Lcom/apple/mediaservices/amskit/purchase/PurchaseTaskResult;", "didDismissController", "presentPrivacySplash", "Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyBundle;", "privacyIdentifier", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class WebHandler implements com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebHandlerWithResult {
    private volatile com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAnyMap> result;
    private final com.apple.mediaservices.amsuikit.pageview.PageViewState.WebContainerOptions webContainerOptions;
    private final com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebContainerPageContentsHandler webContainerPageContentsHandler;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebHandler$handleOpenUrl$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebHandler", f = "WebContainerPageContents.kt", l = {154}, m = "handleOpenUrl")
    public static final class AnonymousClass1 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebHandler this$0;

        public AnonymousClass1(com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebHandler r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebHandler.AnonymousClass1> r2) {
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
                com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebHandler r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.handleOpenUrl(r0, r0, r1)
                return r1
        }
    }

    public WebHandler(com.apple.mediaservices.amsuikit.pageview.PageViewState.WebContainerOptions r2, com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebContainerPageContentsHandler r3) {
            r1 = this;
            java.lang.String r0 = "webContainerOptions"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "webContainerPageContentsHandler"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.webContainerOptions = r2
            r1.webContainerPageContentsHandler = r3
            return
    }

    public static final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebContainerPageContentsHandler access$getWebContainerPageContentsHandler$p(com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebHandler r0) {
            com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebContainerPageContentsHandler r0 = r0.webContainerPageContentsHandler
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebHandler
    public void didDismissController() {
            r0 = this;
            return
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebHandler
    public com.apple.mediaservices.amskit.network.HTTPRequest didEncodeNetworkRequest(com.apple.mediaservices.amskit.network.HTTPRequest r2) {
            r1 = this;
            java.lang.String r0 = "httpRequest"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amsuikit.pageview.PageViewState$WebContainerOptions r1 = r1.webContainerOptions
            java.lang.String r1 = r1.getUserAgentOverride()
            if (r1 != 0) goto Lf
            r1 = 0
            return r1
        Lf:
            com.apple.mediaservices.amskit.network.HTTPRequestBuilder r0 = new com.apple.mediaservices.amskit.network.HTTPRequestBuilder
            r0.<init>(r2)
            java.lang.String r2 = "user-agent"
            r0.withHeader(r2, r1)
            com.apple.mediaservices.amskit.network.HTTPRequest r1 = r0.build()
            return r1
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebHandler
    public void didFinishPurchaseWithResult(com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.purchase.PurchaseTaskResult> r1) {
            r0 = this;
            java.lang.String r0 = "expected"
            kotlin.jvm.internal.l.g(r1, r0)
            r1.toString()
            return
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebHandler
    public java.lang.Object didResolveWithResult(com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAnyMap> r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAny>> r2) {
            r0 = this;
            java.util.Objects.toString(r1)
            r0.setResult(r1)
            com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.datastorage.AMSAny r1 = new com.apple.mediaservices.amskit.datastorage.AMSAny
            r1.<init>()
            com.apple.mediaservices.amskit.bindings.Expected r0 = r0.success(r1)
            return r0
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebHandlerWithResult
    public com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAnyMap> getResult() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAnyMap> r0 = r0.result
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebHandler
    public java.lang.Object handleAction(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAny>> r2) {
            r0 = this;
            ai.o r0 = new ai.o
            java.lang.String r1 = "An operation is not implemented: Not yet implemented handleAction"
            r0.<init>(r1)
            throw r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebHandler
    public java.lang.Object handleAuthenticateRequest(com.apple.mediaservices.amskit.authentication.AuthenticateRequest r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.authentication.AuthenticateResult>> r2) {
            r0 = this;
            com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebContainerPageContentsHandler r0 = r0.webContainerPageContentsHandler
            java.lang.Object r0 = r0.handleAuthentication(r1, r2)
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebHandler
    public java.lang.Object handleDialogRequest(com.apple.mediaservices.amskit.dialoghandling.DialogRequest r10, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.dialoghandling.DialogResult>> r11) {
            r9 = this;
            Nj.l r0 = new Nj.l
            kotlin.coroutines.Continuation r11 = com.apple.android.music.library3.W.c(r11)
            r1 = 1
            r0.<init>(r1, r11)
            r0.s()
            com.apple.mediaservices.amsuikit.pageview.PageViewState$Dialog r2 = new com.apple.mediaservices.amsuikit.pageview.PageViewState$Dialog
            com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebHandler$handleDialogRequest$2$dialog$1 r6 = new com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebHandler$handleDialogRequest$2$dialog$1
            r6.<init>(r0)
            r7 = 6
            r8 = 0
            r4 = 0
            r5 = 0
            r3 = r10
            r2.<init>(r3, r4, r5, r6, r7, r8)
            com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebContainerPageContentsHandler r9 = access$getWebContainerPageContentsHandler$p(r9)
            r9.handleDialog(r2)
            java.lang.Object r9 = r0.r()
            fi.a r10 = p129fi.a.COROUTINE_SUSPENDED
            return r9
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebHandler
    public java.lang.Object handleOpenUrl(java.net.URL r10, com.apple.mediaservices.amskit.webcontainers.IWebHandler.OpenURLType r11, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAny>> r12) {
            r9 = this;
            boolean r0 = r12 instanceof com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebHandler.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r12
            com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebHandler$handleOpenUrl$1 r0 = (com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebHandler.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebHandler$handleOpenUrl$1 r0 = new com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebHandler$handleOpenUrl$1
            r0.<init>(r9, r12)
        L18:
            java.lang.Object r12 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L36
            java.lang.Object r9 = r0.L$1
            com.apple.mediaservices.amskit.bindings.Expected$Companion r9 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r9
            java.lang.Object r10 = r0.L$0
            com.apple.mediaservices.amskit.bindings.Expected$Companion r10 = (com.apple.mediaservices.amskit.bindings.Expected.Companion) r10
            p020ai.r.b(r12)     // Catch: java.lang.Throwable -> L2f com.apple.mediaservices.amskit.AMSException -> L33
            goto L5a
        L2f:
            r0 = move-exception
            r9 = r0
            r5 = r9
            goto L6e
        L33:
            r0 = move-exception
            r9 = r0
            goto L83
        L36:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3e:
            p020ai.r.b(r12)
            java.util.Objects.toString(r10)
            java.util.Objects.toString(r11)
            com.apple.mediaservices.amskit.bindings.Expected$Companion r12 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebContainerPageContentsHandler r9 = r9.webContainerPageContentsHandler     // Catch: java.lang.Throwable -> L65 com.apple.mediaservices.amskit.AMSException -> L6a
            r0.L$0 = r12     // Catch: java.lang.Throwable -> L65 com.apple.mediaservices.amskit.AMSException -> L6a
            r0.L$1 = r12     // Catch: java.lang.Throwable -> L65 com.apple.mediaservices.amskit.AMSException -> L6a
            r0.label = r3     // Catch: java.lang.Throwable -> L65 com.apple.mediaservices.amskit.AMSException -> L6a
            java.lang.Object r9 = r9.handleOpenUrl(r10, r11, r0)     // Catch: java.lang.Throwable -> L65 com.apple.mediaservices.amskit.AMSException -> L6a
            if (r9 != r1) goto L58
            return r1
        L58:
            r9 = r12
            r10 = r9
        L5a:
            com.apple.mediaservices.amskit.datastorage.AMSAny r11 = new com.apple.mediaservices.amskit.datastorage.AMSAny     // Catch: java.lang.Throwable -> L2f com.apple.mediaservices.amskit.AMSException -> L33
            r12 = 0
            r11.<init>(r12)     // Catch: java.lang.Throwable -> L2f com.apple.mediaservices.amskit.AMSException -> L33
            com.apple.mediaservices.amskit.bindings.Expected r9 = r9.success(r11)     // Catch: java.lang.Throwable -> L2f com.apple.mediaservices.amskit.AMSException -> L33
            return r9
        L65:
            r0 = move-exception
            r9 = r0
            r5 = r9
            r10 = r12
            goto L6e
        L6a:
            r0 = move-exception
            r9 = r0
            r10 = r12
            goto L83
        L6e:
            com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniError
            com.apple.mediaservices.amskit.AMSException$Category r2 = com.apple.mediaservices.amskit.AMSException.Category.Jni
            r7 = 40
            r8 = 0
            java.lang.String r3 = "unknown jni error"
            r4 = 0
            r6 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            com.apple.mediaservices.amskit.bindings.Expected r9 = r10.failure(r0)
            goto L87
        L83:
            com.apple.mediaservices.amskit.bindings.Expected r9 = r10.failure(r9)
        L87:
            return r9
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebHandler
    public java.lang.Object presentPrivacySplash(java.lang.String r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.bindings.privacy.IPrivacyBundle>> r2) {
            r0 = this;
            com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebContainerPageContentsHandler r0 = r0.webContainerPageContentsHandler
            java.lang.Object r0 = r0.presentPrivacySplash(r1, r2)
            return r0
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebHandlerWithResult
    public void setResult(com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAnyMap> r1) {
            r0 = this;
            r0.result = r1
            return
    }
}
