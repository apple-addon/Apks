package com.apple.mediaservices.amsuikit.pageview;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001:\u0001!B3\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u0013J\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u000f2\u0006\u0010\u0011\u001a\u00020\u0016H\u0096@¢\u0006\u0002\u0010\u0017J\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u000f2\u0006\u0010\u0011\u001a\u00020\u001aH\u0096@¢\u0006\u0002\u0010\u001bJ\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u000f2\u0006\u0010\u001e\u001a\u00020\u001fH\u0096@¢\u0006\u0002\u0010 R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler;", "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;", "modalState", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "dialogHandler", "Lcom/apple/mediaservices/amsuikit/pageview/IUIDialogHandler;", "webContainerPageContentsHandler", "Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;", "pageViewContext", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;", "<init>", "(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Lcom/apple/mediaservices/amsuikit/pageview/IUIDialogHandler;Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;)V", "handleAuthentication", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;", "request", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;", "(Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handlePageRequest", "Lcom/apple/mediaservices/amskit/presentation/PageRequestResult;", "Lcom/apple/mediaservices/amskit/presentation/PageRequest;", "(Lcom/apple/mediaservices/amskit/presentation/PageRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleDialog", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleOpenUrl", "", "url", "Ljava/net/URL;", "(Ljava/net/URL;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Factory", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PageViewFinanceHandler implements com.apple.mediaservices.amskit.network.FinanceRequestHandler {
    public static final int $stable = 8;
    private final com.apple.mediaservices.amsuikit.pageview.IUIDialogHandler dialogHandler;
    private final com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> modalState;
    private final com.apple.mediaservices.amsuikit.pageview.PageViewContext pageViewContext;
    private final com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebContainerPageContentsHandler webContainerPageContentsHandler;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B?\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010\u0012\u001a\u00020\u0013R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;", "", "modalState", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "dialogHandler", "Lcom/apple/mediaservices/amsuikit/pageview/IUIDialogHandler;", "webContainerPageContentsHandler", "Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;", "pageViewContext", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;", "defaultAuthContext", "Lcom/apple/mediaservices/amskit/authentication/AuthContext;", "<init>", "(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;Lcom/apple/mediaservices/amsuikit/pageview/IUIDialogHandler;Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebContainerPageContentsHandler;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;Lcom/apple/mediaservices/amskit/authentication/AuthContext;)V", "getPageViewContext", "()Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;", "make", "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Factory {
        public static final int $stable = 8;
        private final com.apple.mediaservices.amskit.authentication.AuthContext defaultAuthContext;
        private final com.apple.mediaservices.amsuikit.pageview.IUIDialogHandler dialogHandler;
        private final com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> modalState;
        private final com.apple.mediaservices.amsuikit.pageview.PageViewContext pageViewContext;
        private final com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebContainerPageContentsHandler webContainerPageContentsHandler;

        public Factory(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r2, com.apple.mediaservices.amsuikit.pageview.IUIDialogHandler r3, com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebContainerPageContentsHandler r4, com.apple.mediaservices.amsuikit.pageview.PageViewContext r5, com.apple.mediaservices.amskit.authentication.AuthContext r6) {
                r1 = this;
                java.lang.String r0 = "modalState"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "dialogHandler"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "webContainerPageContentsHandler"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.String r0 = "pageViewContext"
                kotlin.jvm.internal.l.g(r5, r0)
                r1.<init>()
                r1.modalState = r2
                r1.dialogHandler = r3
                r1.webContainerPageContentsHandler = r4
                r1.pageViewContext = r5
                r1.defaultAuthContext = r6
                return
        }

        public /* synthetic */ Factory(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState r7, com.apple.mediaservices.amsuikit.pageview.IUIDialogHandler r8, com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebContainerPageContentsHandler r9, com.apple.mediaservices.amsuikit.pageview.PageViewContext r10, com.apple.mediaservices.amskit.authentication.AuthContext r11, int r12, kotlin.jvm.internal.C5263g r13) {
                r6 = this;
                r12 = r12 & 16
                if (r12 == 0) goto L5
                r11 = 0
            L5:
                r0 = r6
                r1 = r7
                r2 = r8
                r3 = r9
                r4 = r10
                r5 = r11
                r0.<init>(r1, r2, r3, r4, r5)
                return
        }

        public static final /* synthetic */ com.apple.mediaservices.amskit.authentication.AuthContext access$getDefaultAuthContext$p(com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory r0) {
                com.apple.mediaservices.amskit.authentication.AuthContext r0 = r0.defaultAuthContext
                return r0
        }

        public final com.apple.mediaservices.amsuikit.pageview.PageViewContext getPageViewContext() {
                r0 = this;
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r0 = r0.pageViewContext
                return r0
        }

        public final com.apple.mediaservices.amskit.network.FinanceRequestHandler make() {
                r5 = this;
                com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler
                com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r1 = r5.modalState
                com.apple.mediaservices.amsuikit.pageview.IUIDialogHandler r2 = r5.dialogHandler
                com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebContainerPageContentsHandler r3 = r5.webContainerPageContentsHandler
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r4 = r5.pageViewContext
                r0.<init>(r1, r2, r3, r4)
                com.apple.mediaservices.amskit.authentication.AuthContext r1 = r5.defaultAuthContext
                if (r1 == 0) goto L17
                com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$Factory$make$1 r1 = new com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$Factory$make$1
                r1.<init>(r0, r5)
                return r1
            L17:
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$handleAuthentication$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler", f = "PageViewFinanceHandler.kt", l = {40}, m = "handleAuthentication")
    public static final class AnonymousClass1 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler this$0;

        public AnonymousClass1(com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.AnonymousClass1> r2) {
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
                com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.handleAuthentication(r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$handleOpenUrl$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LNj/G;", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "<anonymous>", "(LNj/G;)Lcom/apple/mediaservices/amskit/bindings/Expected;"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$handleOpenUrl$2", f = "PageViewFinanceHandler.kt", l = {139}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>>, java.lang.Object> {
        final /* synthetic */ java.net.URL $url;
        int label;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler this$0;

        public AnonymousClass2(com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler r1, java.net.URL r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.AnonymousClass2> r3) {
                r0 = this;
                r0.this$0 = r1
                r0.$url = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$handleOpenUrl$2 r2 = new com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$handleOpenUrl$2
                com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler r0 = r1.this$0
                java.net.URL r1 = r1.$url
                r2.<init>(r0, r1, r3)
                return r2
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$handleOpenUrl$2 r0 = (com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.AnonymousClass2) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r2) {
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
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L2b
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler r5 = r4.this$0
                com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebContainerPageContentsHandler r5 = com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.access$getWebContainerPageContentsHandler$p(r5)
                java.net.URL r1 = r4.$url
                com.apple.mediaservices.amskit.webcontainers.IWebHandler$OpenURLType r3 = com.apple.mediaservices.amskit.webcontainers.IWebHandler.OpenURLType.AttemptApp
                r4.label = r2
                java.lang.Object r4 = r5.handleOpenUrl(r1, r3, r4)
                if (r4 != r0) goto L2b
                return r0
            L2b:
                com.apple.mediaservices.amskit.bindings.Expected$Companion r4 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                kotlin.Unit r5 = kotlin.Unit.f62964a
                com.apple.mediaservices.amskit.bindings.Expected r4 = r4.success(r5)
                return r4
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$handlePageRequest$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler", f = "PageViewFinanceHandler.kt", l = {171}, m = "handlePageRequest")
    public static final class C42711 extends p150gi.c {
        java.lang.Object L$0;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler this$0;

        public C42711(com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.C42711> r2) {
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
                com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.handlePageRequest(r0, r1)
                return r1
        }
    }

    public PageViewFinanceHandler(com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r2, com.apple.mediaservices.amsuikit.pageview.IUIDialogHandler r3, com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebContainerPageContentsHandler r4, com.apple.mediaservices.amsuikit.pageview.PageViewContext r5) {
            r1 = this;
            java.lang.String r0 = "modalState"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "dialogHandler"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "webContainerPageContentsHandler"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "pageViewContext"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>()
            r1.modalState = r2
            r1.dialogHandler = r3
            r1.webContainerPageContentsHandler = r4
            r1.pageViewContext = r5
            return
    }

    public static final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.IUIDialogHandler access$getDialogHandler$p(com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler r0) {
            com.apple.mediaservices.amsuikit.pageview.IUIDialogHandler r0 = r0.dialogHandler
            return r0
    }

    public static final /* synthetic */ com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState access$getModalState$p(com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler r0) {
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r0 = r0.modalState
            return r0
    }

    public static final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewContext access$getPageViewContext$p(com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler r0) {
            com.apple.mediaservices.amsuikit.pageview.PageViewContext r0 = r0.pageViewContext
            return r0
    }

    public static final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebContainerPageContentsHandler access$getWebContainerPageContentsHandler$p(com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler r0) {
            com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebContainerPageContentsHandler r0 = r0.webContainerPageContentsHandler
            return r0
    }

    @Override // com.apple.mediaservices.amskit.network.FinanceRequestHandler
    public java.lang.Object handleAuthentication(com.apple.mediaservices.amskit.authentication.AuthenticateRequest r5, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.authentication.AuthenticateResult>> r6) {
            r4 = this;
            boolean r0 = r6 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$handleAuthentication$1 r0 = (com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$handleAuthentication$1 r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$handleAuthentication$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)
            goto L3d
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r6)
            com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebContainerPageContentsHandler r6 = r4.webContainerPageContentsHandler
            r0.label = r3
            java.lang.Object r6 = r6.handleAuthentication(r5, r0)
            if (r6 != r1) goto L3d
            return r1
        L3d:
            com.apple.mediaservices.amskit.bindings.Expected r6 = (com.apple.mediaservices.amskit.bindings.Expected) r6
            boolean r5 = r6 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r5 == 0) goto L5b
            com.apple.mediaservices.amskit.bindings.Expected$Success r6 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r6
            java.lang.Object r5 = r6.getValue()
            com.apple.mediaservices.amskit.authentication.AuthenticateResult r5 = (com.apple.mediaservices.amskit.authentication.AuthenticateResult) r5
            com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebContainerPageContentsHandler r4 = r4.webContainerPageContentsHandler
            com.apple.mediaservices.amskit.accounts.MediaAccount r6 = r5.getAccount()
            r4.updateAccount(r6)
            com.apple.mediaservices.amskit.bindings.Expected$Companion r4 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.bindings.Expected r4 = r4.success(r5)
            return r4
        L5b:
            boolean r4 = r6 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r4 == 0) goto L6c
            com.apple.mediaservices.amskit.bindings.Expected$Failure r6 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r6
            com.apple.mediaservices.amskit.AMSException r4 = r6.getException()
            com.apple.mediaservices.amskit.bindings.Expected$Companion r5 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.bindings.Expected r4 = r5.failure(r4)
            return r4
        L6c:
            ai.n r4 = new ai.n
            r4.<init>()
            throw r4
    }

    @Override // com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.IHandler
    public java.lang.Object handleDialog(com.apple.mediaservices.amskit.dialoghandling.DialogRequest r10, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.dialoghandling.DialogResult>> r11) {
            r9 = this;
            Nj.l r0 = new Nj.l
            kotlin.coroutines.Continuation r11 = com.apple.android.music.library3.W.c(r11)
            r1 = 1
            r0.<init>(r1, r11)
            r0.s()
            com.apple.mediaservices.amsuikit.pageview.PageViewState$Dialog r2 = new com.apple.mediaservices.amsuikit.pageview.PageViewState$Dialog
            com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$handleDialog$2$dialog$1 r6 = new com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$handleDialog$2$dialog$1
            r6.<init>(r0)
            r4 = 0
            r5 = 0
            r7 = 6
            r8 = 0
            r3 = r10
            r2.<init>(r3, r4, r5, r6, r7, r8)
            com.apple.mediaservices.amsuikit.pageview.IUIDialogHandler r10 = access$getDialogHandler$p(r9)
            r10.handleDialog(r2)
            com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$handleDialog$2$1 r10 = new com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$handleDialog$2$1
            r10.<init>(r2, r9)
            r0.u(r10)
            java.lang.Object r9 = r0.r()
            fi.a r10 = p129fi.a.COROUTINE_SUSPENDED
            return r9
    }

    @Override // com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask.IHandler
    public java.lang.Object handleOpenUrl(java.net.URL r4, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r5) {
            r3 = this;
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$handleOpenUrl$2 r1 = new com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$handleOpenUrl$2
            r2 = 0
            r1.<init>(r3, r4, r2)
            java.lang.Object r3 = Nj.C1699g.f(r0, r1, r5)
            return r3
    }

    @Override // com.apple.mediaservices.amskit.network.FinanceRequestHandler
    public java.lang.Object handlePageRequest(com.apple.mediaservices.amskit.presentation.PageRequest r10, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.presentation.PageRequestResult>> r11) {
            r9 = this;
            boolean r0 = r11 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.C42711
            if (r0 == 0) goto L13
            r0 = r11
            com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$handlePageRequest$1 r0 = (com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.C42711) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$handlePageRequest$1 r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$handlePageRequest$1
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r9 = r0.L$0
            com.apple.mediaservices.amskit.presentation.PageRequest r9 = (com.apple.mediaservices.amskit.presentation.PageRequest) r9
            p020ai.r.b(r11)
            goto L8a
        L2b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L33:
            p020ai.r.b(r11)
            r0.L$0 = r10
            r0.label = r3
            Nj.l r11 = new Nj.l
            kotlin.coroutines.Continuation r0 = com.apple.android.music.library3.W.c(r0)
            r11.<init>(r3, r0)
            r11.s()
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$Companion r0 = com.apple.mediaservices.amsuikit.pageview.PageViewContents.Companion
            com.apple.mediaservices.amsuikit.pageview.PageViewContents r3 = r0.loading()
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState r2 = access$getModalState$p(r9)
            com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$handlePageRequest$interruptionResult$1$modal$1 r6 = new com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$handlePageRequest$interruptionResult$1$modal$1
            r6.<init>(r11)
            r4 = 0
            r5 = 0
            r7 = 6
            r8 = 0
            com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal r2 = com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.addModal$default(r2, r3, r4, r5, r6, r7, r8)
            com.apple.mediaservices.amsuikit.pageview.PageViewStyle$DynamicPage r4 = new com.apple.mediaservices.amsuikit.pageview.PageViewStyle$DynamicPage
            java.net.URL r10 = r10.getUrl()
            java.lang.String r10 = r10.toString()
            java.lang.String r5 = "toString(...)"
            kotlin.jvm.internal.l.f(r10, r5)
            r4.<init>(r10)
            com.apple.mediaservices.amsuikit.pageview.PageViewContext r10 = access$getPageViewContext$p(r9)
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$Companion$FromStyleResult r10 = r0.fromStyle(r4, r10, r3, r2)
            boolean r10 = r10 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewContents.Companion.FromStyleResult.Contents
            if (r10 == 0) goto L108
            com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$handlePageRequest$interruptionResult$1$2 r10 = new com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$handlePageRequest$interruptionResult$1$2
            r10.<init>(r9, r2)
            r11.u(r10)
            java.lang.Object r11 = r11.r()
            if (r11 != r1) goto L8a
            return r1
        L8a:
            com.apple.mediaservices.amsuikit.pageview.PageViewResult r11 = (com.apple.mediaservices.amsuikit.pageview.PageViewResult) r11
            if (r11 != 0) goto La6
            com.apple.mediaservices.amskit.bindings.Expected$Companion r9 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.userCancelled
            com.apple.mediaservices.amskit.AMSException$Category r2 = com.apple.mediaservices.amskit.AMSException.Category.Generic
            r5 = 0
            r6 = 0
            java.lang.String r3 = "User exited the dynamic page without completing it"
            r4 = 0
            r7 = 56
            r8 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            com.apple.mediaservices.amskit.bindings.Expected r9 = r9.failure(r0)
            return r9
        La6:
            com.apple.mediaservices.amsuikit.pageview.PageViewResult$SMSVerified r9 = com.apple.mediaservices.amsuikit.pageview.PageViewResult.SMSVerified.INSTANCE
            boolean r9 = r11.equals(r9)
            if (r9 == 0) goto Lbd
            r11.toString()
            com.apple.mediaservices.amskit.bindings.Expected$Companion r9 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.presentation.PageRequestResult r10 = new com.apple.mediaservices.amskit.presentation.PageRequestResult
            r10.<init>()
            com.apple.mediaservices.amskit.bindings.Expected r9 = r9.success(r10)
            return r9
        Lbd:
            boolean r9 = r11 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewResult.Error
            if (r9 == 0) goto Le1
            com.apple.mediaservices.amsuikit.pageview.PageViewResult$Error r11 = (com.apple.mediaservices.amsuikit.pageview.PageViewResult.Error) r11
            r11.getException()
            com.apple.mediaservices.amskit.bindings.Expected$Companion r9 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniError
            com.apple.mediaservices.amskit.AMSException$Category r2 = com.apple.mediaservices.amskit.AMSException.Category.Jni
            java.lang.Throwable r5 = r11.getException()
            r4 = 0
            r6 = 0
            java.lang.String r3 = "Dynamic page exited with an error"
            r7 = 40
            r8 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            com.apple.mediaservices.amskit.bindings.Expected r9 = r9.failure(r0)
            return r9
        Le1:
            r11.toString()
            com.apple.mediaservices.amskit.bindings.Expected$Companion r9 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.inconsistentState
            com.apple.mediaservices.amskit.AMSException$Category r2 = com.apple.mediaservices.amskit.AMSException.Category.Generic
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r3 = "Dynamic page exited unexpected result "
            r10.<init>(r3)
            r10.append(r11)
            java.lang.String r3 = r10.toString()
            r5 = 0
            r6 = 0
            r4 = 0
            r7 = 56
            r8 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            com.apple.mediaservices.amskit.bindings.Expected r9 = r9.failure(r0)
            return r9
        L108:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r10 = "from style should never produce a dialog here"
            r9.<init>(r10)
            throw r9
    }
}
