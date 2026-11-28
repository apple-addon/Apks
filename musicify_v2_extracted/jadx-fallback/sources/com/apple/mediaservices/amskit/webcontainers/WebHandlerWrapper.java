package com.apple.mediaservices.amskit.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\t\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010%\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\nH\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010,\u001a\u00020+2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020.H\u0016¢\u0006\u0004\b1\u00100R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00102\u001a\u0004\b3\u00104R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00105\u001a\u0004\b6\u00107¨\u00068"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper;", "Lcom/apple/mediaservices/amskit/bindings/IWebHandler;", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler;", "webHandler", "<init>", "(LNj/G;Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler;)V", "Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;", "request", "", "didEncodeNetworkRequest", "(Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;)V", "Lcom/apple/mediaservices/amskit/bindings/ExpectedPurchaseTaskResult;", "result", "didFinishPurchaseWithResult", "(Lcom/apple/mediaservices/amskit/bindings/ExpectedPurchaseTaskResult;)V", "Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;", "Lcom/apple/mediaservices/amskit/bindings/AuthenticateResultTask;", "handleAuthenticateRequest", "(Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;)Lcom/apple/mediaservices/amskit/bindings/AuthenticateResultTask;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;", "action", "Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask;", "handleAction", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask;", "Lcom/apple/mediaservices/amskit/bindings/DialogRequest;", "Lcom/apple/mediaservices/amskit/bindings/DialogResultTask;", "handleDialogRequest", "(Lcom/apple/mediaservices/amskit/bindings/DialogRequest;)Lcom/apple/mediaservices/amskit/bindings/DialogResultTask;", "Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSAnyMapImpl;", "didResolveWithResult", "(Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSAnyMapImpl;)Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask;", "Lcom/apple/mediaservices/amskit/bindings/AMSURL;", "url", "", "type", "handleOpenURL", "(Lcom/apple/mediaservices/amskit/bindings/AMSURL;B)Lcom/apple/mediaservices/amskit/bindings/AMSAnyImplTask;", "didDismissController", "()V", "", "privacyIdentifier", "Lcom/apple/mediaservices/amskit/bindings/IPrivacyBundleTask;", "presentPrivacySplash", "(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/IPrivacyBundleTask;", "Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "resumeInUIContext", "()Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "performSafeTransition", "LNj/G;", "getScope", "()LNj/G;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler;", "getWebHandler", "()Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class WebHandlerWrapper extends com.apple.mediaservices.amskit.bindings.IWebHandler {
    private final Nj.G scope;
    private final com.apple.mediaservices.amskit.webcontainers.IWebHandler webHandler;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$didResolveWithResult$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$didResolveWithResult$1", f = "IWebHandler.kt", l = {155}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyMapImpl $result;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.AMSAnyImplTask.Completable $task;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyMapImpl r1, com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper r2, com.apple.mediaservices.amskit.bindings.AMSAnyImplTask.Completable r3, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper.AnonymousClass1> r4) {
                r0 = this;
                r0.$result = r1
                r0.this$0 = r2
                r0.$task = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amskit.datastorage.AMSAnyImpl c(com.apple.mediaservices.amskit.datastorage.AMSAny r0) {
                com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r0 = invokeSuspend$lambda$3$lambda$2(r0)
                return r0
        }

        public static /* synthetic */ com.apple.mediaservices.amskit.datastorage.AMSAnyMap i(com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0) {
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = invokeSuspend$lambda$0(r0)
                return r0
        }

        private static final com.apple.mediaservices.amskit.datastorage.AMSAnyMap invokeSuspend$lambda$0(com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0) {
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.wrap()
                return r0
        }

        private static final com.apple.mediaservices.amskit.datastorage.AMSAnyImpl invokeSuspend$lambda$3$lambda$2(com.apple.mediaservices.amskit.datastorage.AMSAny r0) {
                com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r0 = r0.getInternal$AMSKit_fullRelease()
                return r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$didResolveWithResult$1 r3 = new com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$didResolveWithResult$1
                com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyMapImpl r0 = r2.$result
                com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper r1 = r2.this$0
                com.apple.mediaservices.amskit.bindings.AMSAnyImplTask$Completable r2 = r2.$task
                r3.<init>(r0, r1, r2, r4)
                return r3
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$didResolveWithResult$1 r0 = (com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper.AnonymousClass1) r0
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
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L36
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyMapImpl r4 = r3.$result
                com.apple.mediaservices.amskit.bindings.Expected r4 = r4.toExpected()
                com.apple.mediaservices.amskit.webcontainers.c r1 = new com.apple.mediaservices.amskit.webcontainers.c
                r1.<init>()
                com.apple.mediaservices.amskit.bindings.Expected r4 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r4, r1)
                com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper r1 = r3.this$0
                com.apple.mediaservices.amskit.webcontainers.IWebHandler r1 = r1.getWebHandler()
                r3.label = r2
                java.lang.Object r4 = r1.didResolveWithResult(r4, r3)
                if (r4 != r0) goto L36
                return r0
            L36:
                com.apple.mediaservices.amskit.bindings.Expected r4 = (com.apple.mediaservices.amskit.bindings.Expected) r4
                com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                com.apple.mediaservices.amskit.webcontainers.d r0 = new com.apple.mediaservices.amskit.webcontainers.d     // Catch: java.lang.Throwable -> L59
                r0.<init>()     // Catch: java.lang.Throwable -> L59
                com.apple.mediaservices.amskit.bindings.Expected r4 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r4, r0)     // Catch: java.lang.Throwable -> L59
                boolean r0 = r4 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure     // Catch: java.lang.Throwable -> L59
                if (r0 == 0) goto L5b
                com.apple.mediaservices.amskit.bindings.Error$Companion r0 = com.apple.mediaservices.amskit.bindings.Error.Companion     // Catch: java.lang.Throwable -> L59
                com.apple.mediaservices.amskit.bindings.Expected$Failure r4 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r4     // Catch: java.lang.Throwable -> L59
                com.apple.mediaservices.amskit.AMSException r4 = r4.getException()     // Catch: java.lang.Throwable -> L59
                com.apple.mediaservices.amskit.bindings.Error r4 = r0.exceptionToError(r4)     // Catch: java.lang.Throwable -> L59
                com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyImpl r0 = new com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyImpl     // Catch: java.lang.Throwable -> L59
                r0.<init>(r4)     // Catch: java.lang.Throwable -> L59
                goto L7e
            L59:
                r4 = move-exception
                goto L73
            L5b:
                boolean r0 = r4 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success     // Catch: java.lang.Throwable -> L59
                if (r0 == 0) goto L6d
                com.apple.mediaservices.amskit.bindings.Expected$Success r4 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r4     // Catch: java.lang.Throwable -> L59
                java.lang.Object r4 = r4.getValue()     // Catch: java.lang.Throwable -> L59
                com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r4 = (com.apple.mediaservices.amskit.datastorage.AMSAnyImpl) r4     // Catch: java.lang.Throwable -> L59
                com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyImpl r0 = new com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyImpl     // Catch: java.lang.Throwable -> L59
                r0.<init>(r4)     // Catch: java.lang.Throwable -> L59
                goto L7e
            L6d:
                ai.n r4 = new ai.n     // Catch: java.lang.Throwable -> L59
                r4.<init>()     // Catch: java.lang.Throwable -> L59
                throw r4     // Catch: java.lang.Throwable -> L59
            L73:
                com.apple.mediaservices.amskit.bindings.Error$Companion r0 = com.apple.mediaservices.amskit.bindings.Error.Companion
                com.apple.mediaservices.amskit.bindings.Error r4 = r0.exceptionToError(r4)
                com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyImpl r0 = new com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyImpl
                r0.<init>(r4)
            L7e:
                com.apple.mediaservices.amskit.bindings.AMSAnyImplTask$Completable r3 = r3.$task
                r3.complete(r0)
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$handleAction$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$handleAction$1", f = "IWebHandler.kt", l = {119}, m = "invokeSuspend")
    public static final class C42561 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl $action;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.AMSAnyImplTask.Completable $task;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper this$0;

        public C42561(com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper r1, com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r2, com.apple.mediaservices.amskit.bindings.AMSAnyImplTask.Completable r3, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper.C42561> r4) {
                r0 = this;
                r0.this$0 = r1
                r0.$action = r2
                r0.$task = r3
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
                com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$handleAction$1 r3 = new com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$handleAction$1
                com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper r0 = r2.this$0
                com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1 = r2.$action
                com.apple.mediaservices.amskit.bindings.AMSAnyImplTask$Completable r2 = r2.$task
                r3.<init>(r0, r1, r2, r4)
                return r3
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$handleAction$1 r0 = (com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper.C42561) r0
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
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L2d
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper r4 = r3.this$0
                com.apple.mediaservices.amskit.webcontainers.IWebHandler r4 = r4.getWebHandler()
                com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1 = r3.$action
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = r1.wrap()
                r3.label = r2
                java.lang.Object r4 = r4.handleAction(r1, r3)
                if (r4 != r0) goto L2d
                return r0
            L2d:
                com.apple.mediaservices.amskit.bindings.Expected r4 = (com.apple.mediaservices.amskit.bindings.Expected) r4
                com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                com.apple.mediaservices.amskit.webcontainers.e r0 = new com.apple.mediaservices.amskit.webcontainers.e     // Catch: java.lang.Throwable -> L50
                r0.<init>()     // Catch: java.lang.Throwable -> L50
                com.apple.mediaservices.amskit.bindings.Expected r4 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r4, r0)     // Catch: java.lang.Throwable -> L50
                boolean r0 = r4 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure     // Catch: java.lang.Throwable -> L50
                if (r0 == 0) goto L52
                com.apple.mediaservices.amskit.bindings.Error$Companion r0 = com.apple.mediaservices.amskit.bindings.Error.Companion     // Catch: java.lang.Throwable -> L50
                com.apple.mediaservices.amskit.bindings.Expected$Failure r4 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r4     // Catch: java.lang.Throwable -> L50
                com.apple.mediaservices.amskit.AMSException r4 = r4.getException()     // Catch: java.lang.Throwable -> L50
                com.apple.mediaservices.amskit.bindings.Error r4 = r0.exceptionToError(r4)     // Catch: java.lang.Throwable -> L50
                com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyImpl r0 = new com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyImpl     // Catch: java.lang.Throwable -> L50
                r0.<init>(r4)     // Catch: java.lang.Throwable -> L50
                goto L75
            L50:
                r4 = move-exception
                goto L6a
            L52:
                boolean r0 = r4 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success     // Catch: java.lang.Throwable -> L50
                if (r0 == 0) goto L64
                com.apple.mediaservices.amskit.bindings.Expected$Success r4 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r4     // Catch: java.lang.Throwable -> L50
                java.lang.Object r4 = r4.getValue()     // Catch: java.lang.Throwable -> L50
                com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r4 = (com.apple.mediaservices.amskit.datastorage.AMSAnyImpl) r4     // Catch: java.lang.Throwable -> L50
                com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyImpl r0 = new com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyImpl     // Catch: java.lang.Throwable -> L50
                r0.<init>(r4)     // Catch: java.lang.Throwable -> L50
                goto L75
            L64:
                ai.n r4 = new ai.n     // Catch: java.lang.Throwable -> L50
                r4.<init>()     // Catch: java.lang.Throwable -> L50
                throw r4     // Catch: java.lang.Throwable -> L50
            L6a:
                com.apple.mediaservices.amskit.bindings.Error$Companion r0 = com.apple.mediaservices.amskit.bindings.Error.Companion
                com.apple.mediaservices.amskit.bindings.Error r4 = r0.exceptionToError(r4)
                com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyImpl r0 = new com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyImpl
                r0.<init>(r4)
            L75:
                com.apple.mediaservices.amskit.bindings.AMSAnyImplTask$Completable r3 = r3.$task
                r3.complete(r0)
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$handleAuthenticateRequest$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$handleAuthenticateRequest$1", f = "IWebHandler.kt", l = {99}, m = "invokeSuspend")
    public static final class C42571 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.AuthenticateRequest $request;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.AuthenticateResultTask.Completable $task;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper this$0;

        public C42571(com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper r1, com.apple.mediaservices.amskit.bindings.AuthenticateRequest r2, com.apple.mediaservices.amskit.bindings.AuthenticateResultTask.Completable r3, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper.C42571> r4) {
                r0 = this;
                r0.this$0 = r1
                r0.$request = r2
                r0.$task = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amskit.bindings.AuthenticateResult c(com.apple.mediaservices.amskit.authentication.AuthenticateResult r0) {
                com.apple.mediaservices.amskit.bindings.AuthenticateResult r0 = invokeSuspend$lambda$2$lambda$1(r0)
                return r0
        }

        private static final com.apple.mediaservices.amskit.bindings.AuthenticateResult invokeSuspend$lambda$2$lambda$1(com.apple.mediaservices.amskit.authentication.AuthenticateResult r0) {
                com.apple.mediaservices.amskit.bindings.AuthenticateResult r0 = r0.getInternal$AMSKit_fullRelease()
                return r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$handleAuthenticateRequest$1 r3 = new com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$handleAuthenticateRequest$1
                com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper r0 = r2.this$0
                com.apple.mediaservices.amskit.bindings.AuthenticateRequest r1 = r2.$request
                com.apple.mediaservices.amskit.bindings.AuthenticateResultTask$Completable r2 = r2.$task
                r3.<init>(r0, r1, r2, r4)
                return r3
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$handleAuthenticateRequest$1 r0 = (com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper.C42571) r0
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
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L2e
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper r5 = r4.this$0
                com.apple.mediaservices.amskit.webcontainers.IWebHandler r5 = r5.getWebHandler()
                com.apple.mediaservices.amskit.authentication.AuthenticateRequest r1 = new com.apple.mediaservices.amskit.authentication.AuthenticateRequest
                com.apple.mediaservices.amskit.bindings.AuthenticateRequest r3 = r4.$request
                r1.<init>(r3)
                r4.label = r2
                java.lang.Object r5 = r5.handleAuthenticateRequest(r1, r4)
                if (r5 != r0) goto L2e
                return r0
            L2e:
                com.apple.mediaservices.amskit.bindings.Expected r5 = (com.apple.mediaservices.amskit.bindings.Expected) r5
                com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                com.apple.mediaservices.amskit.webcontainers.f r0 = new com.apple.mediaservices.amskit.webcontainers.f     // Catch: java.lang.Throwable -> L51
                r0.<init>()     // Catch: java.lang.Throwable -> L51
                com.apple.mediaservices.amskit.bindings.Expected r5 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r5, r0)     // Catch: java.lang.Throwable -> L51
                boolean r0 = r5 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure     // Catch: java.lang.Throwable -> L51
                if (r0 == 0) goto L53
                com.apple.mediaservices.amskit.bindings.Error$Companion r0 = com.apple.mediaservices.amskit.bindings.Error.Companion     // Catch: java.lang.Throwable -> L51
                com.apple.mediaservices.amskit.bindings.Expected$Failure r5 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r5     // Catch: java.lang.Throwable -> L51
                com.apple.mediaservices.amskit.AMSException r5 = r5.getException()     // Catch: java.lang.Throwable -> L51
                com.apple.mediaservices.amskit.bindings.Error r5 = r0.exceptionToError(r5)     // Catch: java.lang.Throwable -> L51
                com.apple.mediaservices.amskit.bindings.ExpectedAuthenticateResult r0 = new com.apple.mediaservices.amskit.bindings.ExpectedAuthenticateResult     // Catch: java.lang.Throwable -> L51
                r0.<init>(r5)     // Catch: java.lang.Throwable -> L51
                goto L76
            L51:
                r5 = move-exception
                goto L6b
            L53:
                boolean r0 = r5 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success     // Catch: java.lang.Throwable -> L51
                if (r0 == 0) goto L65
                com.apple.mediaservices.amskit.bindings.Expected$Success r5 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r5     // Catch: java.lang.Throwable -> L51
                java.lang.Object r5 = r5.getValue()     // Catch: java.lang.Throwable -> L51
                com.apple.mediaservices.amskit.bindings.AuthenticateResult r5 = (com.apple.mediaservices.amskit.bindings.AuthenticateResult) r5     // Catch: java.lang.Throwable -> L51
                com.apple.mediaservices.amskit.bindings.ExpectedAuthenticateResult r0 = new com.apple.mediaservices.amskit.bindings.ExpectedAuthenticateResult     // Catch: java.lang.Throwable -> L51
                r0.<init>(r5)     // Catch: java.lang.Throwable -> L51
                goto L76
            L65:
                ai.n r5 = new ai.n     // Catch: java.lang.Throwable -> L51
                r5.<init>()     // Catch: java.lang.Throwable -> L51
                throw r5     // Catch: java.lang.Throwable -> L51
            L6b:
                com.apple.mediaservices.amskit.bindings.Error$Companion r0 = com.apple.mediaservices.amskit.bindings.Error.Companion
                com.apple.mediaservices.amskit.bindings.Error r5 = r0.exceptionToError(r5)
                com.apple.mediaservices.amskit.bindings.ExpectedAuthenticateResult r0 = new com.apple.mediaservices.amskit.bindings.ExpectedAuthenticateResult
                r0.<init>(r5)
            L76:
                com.apple.mediaservices.amskit.bindings.AuthenticateResultTask$Completable r4 = r4.$task
                r4.complete(r0)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$handleDialogRequest$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$handleDialogRequest$1", f = "IWebHandler.kt", l = {137}, m = "invokeSuspend")
    public static final class C42581 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.DialogRequest $request;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.DialogResultTask.Completable $task;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper this$0;

        public C42581(com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper r1, com.apple.mediaservices.amskit.bindings.DialogRequest r2, com.apple.mediaservices.amskit.bindings.DialogResultTask.Completable r3, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper.C42581> r4) {
                r0 = this;
                r0.this$0 = r1
                r0.$request = r2
                r0.$task = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amskit.bindings.DialogResult c(com.apple.mediaservices.amskit.dialoghandling.DialogResult r0) {
                com.apple.mediaservices.amskit.bindings.DialogResult r0 = invokeSuspend$lambda$2$lambda$1(r0)
                return r0
        }

        private static final com.apple.mediaservices.amskit.bindings.DialogResult invokeSuspend$lambda$2$lambda$1(com.apple.mediaservices.amskit.dialoghandling.DialogResult r0) {
                com.apple.mediaservices.amskit.bindings.DialogResult r0 = r0.getInternal$AMSKit_fullRelease()
                return r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$handleDialogRequest$1 r3 = new com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$handleDialogRequest$1
                com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper r0 = r2.this$0
                com.apple.mediaservices.amskit.bindings.DialogRequest r1 = r2.$request
                com.apple.mediaservices.amskit.bindings.DialogResultTask$Completable r2 = r2.$task
                r3.<init>(r0, r1, r2, r4)
                return r3
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$handleDialogRequest$1 r0 = (com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper.C42581) r0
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
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L2e
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper r5 = r4.this$0
                com.apple.mediaservices.amskit.webcontainers.IWebHandler r5 = r5.getWebHandler()
                com.apple.mediaservices.amskit.dialoghandling.DialogRequest r1 = new com.apple.mediaservices.amskit.dialoghandling.DialogRequest
                com.apple.mediaservices.amskit.bindings.DialogRequest r3 = r4.$request
                r1.<init>(r3)
                r4.label = r2
                java.lang.Object r5 = r5.handleDialogRequest(r1, r4)
                if (r5 != r0) goto L2e
                return r0
            L2e:
                com.apple.mediaservices.amskit.bindings.Expected r5 = (com.apple.mediaservices.amskit.bindings.Expected) r5
                com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                com.apple.mediaservices.amskit.webcontainers.g r0 = new com.apple.mediaservices.amskit.webcontainers.g     // Catch: java.lang.Throwable -> L51
                r0.<init>()     // Catch: java.lang.Throwable -> L51
                com.apple.mediaservices.amskit.bindings.Expected r5 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r5, r0)     // Catch: java.lang.Throwable -> L51
                boolean r0 = r5 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure     // Catch: java.lang.Throwable -> L51
                if (r0 == 0) goto L53
                com.apple.mediaservices.amskit.bindings.Error$Companion r0 = com.apple.mediaservices.amskit.bindings.Error.Companion     // Catch: java.lang.Throwable -> L51
                com.apple.mediaservices.amskit.bindings.Expected$Failure r5 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r5     // Catch: java.lang.Throwable -> L51
                com.apple.mediaservices.amskit.AMSException r5 = r5.getException()     // Catch: java.lang.Throwable -> L51
                com.apple.mediaservices.amskit.bindings.Error r5 = r0.exceptionToError(r5)     // Catch: java.lang.Throwable -> L51
                com.apple.mediaservices.amskit.bindings.ExpectedDialogResult r0 = new com.apple.mediaservices.amskit.bindings.ExpectedDialogResult     // Catch: java.lang.Throwable -> L51
                r0.<init>(r5)     // Catch: java.lang.Throwable -> L51
                goto L76
            L51:
                r5 = move-exception
                goto L6b
            L53:
                boolean r0 = r5 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success     // Catch: java.lang.Throwable -> L51
                if (r0 == 0) goto L65
                com.apple.mediaservices.amskit.bindings.Expected$Success r5 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r5     // Catch: java.lang.Throwable -> L51
                java.lang.Object r5 = r5.getValue()     // Catch: java.lang.Throwable -> L51
                com.apple.mediaservices.amskit.bindings.DialogResult r5 = (com.apple.mediaservices.amskit.bindings.DialogResult) r5     // Catch: java.lang.Throwable -> L51
                com.apple.mediaservices.amskit.bindings.ExpectedDialogResult r0 = new com.apple.mediaservices.amskit.bindings.ExpectedDialogResult     // Catch: java.lang.Throwable -> L51
                r0.<init>(r5)     // Catch: java.lang.Throwable -> L51
                goto L76
            L65:
                ai.n r5 = new ai.n     // Catch: java.lang.Throwable -> L51
                r5.<init>()     // Catch: java.lang.Throwable -> L51
                throw r5     // Catch: java.lang.Throwable -> L51
            L6b:
                com.apple.mediaservices.amskit.bindings.Error$Companion r0 = com.apple.mediaservices.amskit.bindings.Error.Companion
                com.apple.mediaservices.amskit.bindings.Error r5 = r0.exceptionToError(r5)
                com.apple.mediaservices.amskit.bindings.ExpectedDialogResult r0 = new com.apple.mediaservices.amskit.bindings.ExpectedDialogResult
                r0.<init>(r5)
            L76:
                com.apple.mediaservices.amskit.bindings.DialogResultTask$Completable r4 = r4.$task
                r4.complete(r0)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$handleOpenURL$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$handleOpenURL$1", f = "IWebHandler.kt", l = {173}, m = "invokeSuspend")
    public static final class C42591 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.AMSAnyImplTask.Completable $task;
        final /* synthetic */ byte $type;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.AMSURL $url;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper this$0;

        public C42591(com.apple.mediaservices.amskit.bindings.AMSAnyImplTask.Completable r1, com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper r2, com.apple.mediaservices.amskit.bindings.AMSURL r3, byte r4, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper.C42591> r5) {
                r0 = this;
                r0.$task = r1
                r0.this$0 = r2
                r0.$url = r3
                r0.$type = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amskit.datastorage.AMSAnyImpl c(com.apple.mediaservices.amskit.datastorage.AMSAny r0) {
                com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r0 = invokeSuspend$lambda$3$lambda$2(r0)
                return r0
        }

        private static final com.apple.mediaservices.amskit.datastorage.AMSAnyImpl invokeSuspend$lambda$3$lambda$2(com.apple.mediaservices.amskit.datastorage.AMSAny r0) {
                com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r0 = r0.getInternal$AMSKit_fullRelease()
                return r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$handleOpenURL$1 r0 = new com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$handleOpenURL$1
                com.apple.mediaservices.amskit.bindings.AMSAnyImplTask$Completable r1 = r6.$task
                com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper r2 = r6.this$0
                com.apple.mediaservices.amskit.bindings.AMSURL r3 = r6.$url
                byte r4 = r6.$type
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$handleOpenURL$1 r0 = (com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper.C42591) r0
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
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.label
                r2 = 1
                if (r1 == 0) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r8)     // Catch: java.lang.Throwable -> Ld
                goto L51
            Ld:
                r8 = move-exception
                goto L92
            L10:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L18:
                p020ai.r.b(r8)
                com.apple.mediaservices.amskit.bindings.Expected$Companion r8 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper r8 = r7.this$0
                com.apple.mediaservices.amskit.bindings.AMSURL r1 = r7.$url
                byte r3 = r7.$type
                hi.a r4 = com.apple.mediaservices.amskit.webcontainers.IWebHandler.OpenURLType.getEntries()     // Catch: java.lang.Throwable -> Ld
                java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> Ld
            L2b:
                boolean r5 = r4.hasNext()     // Catch: java.lang.Throwable -> Ld
                if (r5 == 0) goto L8a
                java.lang.Object r5 = r4.next()     // Catch: java.lang.Throwable -> Ld
                r6 = r5
                com.apple.mediaservices.amskit.webcontainers.IWebHandler$OpenURLType r6 = (com.apple.mediaservices.amskit.webcontainers.IWebHandler.OpenURLType) r6     // Catch: java.lang.Throwable -> Ld
                byte r6 = r6.getValue$AMSKit_fullRelease()     // Catch: java.lang.Throwable -> Ld
                if (r6 != r3) goto L2b
                com.apple.mediaservices.amskit.webcontainers.IWebHandler$OpenURLType r5 = (com.apple.mediaservices.amskit.webcontainers.IWebHandler.OpenURLType) r5     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.webcontainers.IWebHandler r8 = r8.getWebHandler()     // Catch: java.lang.Throwable -> Ld
                java.net.URL r1 = r1.toURL$AMSKit_fullRelease()     // Catch: java.lang.Throwable -> Ld
                r7.label = r2     // Catch: java.lang.Throwable -> Ld
                java.lang.Object r8 = r8.handleOpenUrl(r1, r5, r7)     // Catch: java.lang.Throwable -> Ld
                if (r8 != r0) goto L51
                return r0
            L51:
                com.apple.mediaservices.amskit.bindings.Expected r8 = (com.apple.mediaservices.amskit.bindings.Expected) r8     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.webcontainers.h r0 = new com.apple.mediaservices.amskit.webcontainers.h     // Catch: java.lang.Throwable -> Ld
                r0.<init>()     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.Expected r8 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r8, r0)     // Catch: java.lang.Throwable -> Ld
                boolean r0 = r8 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure     // Catch: java.lang.Throwable -> Ld
                if (r0 == 0) goto L72
                com.apple.mediaservices.amskit.bindings.Error$Companion r0 = com.apple.mediaservices.amskit.bindings.Error.Companion     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.Expected$Failure r8 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r8     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.AMSException r8 = r8.getException()     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.Error r8 = r0.exceptionToError(r8)     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyImpl r0 = new com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyImpl     // Catch: java.lang.Throwable -> Ld
                r0.<init>(r8)     // Catch: java.lang.Throwable -> Ld
                goto L9d
            L72:
                boolean r0 = r8 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success     // Catch: java.lang.Throwable -> Ld
                if (r0 == 0) goto L84
                com.apple.mediaservices.amskit.bindings.Expected$Success r8 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r8     // Catch: java.lang.Throwable -> Ld
                java.lang.Object r8 = r8.getValue()     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r8 = (com.apple.mediaservices.amskit.datastorage.AMSAnyImpl) r8     // Catch: java.lang.Throwable -> Ld
                com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyImpl r0 = new com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyImpl     // Catch: java.lang.Throwable -> Ld
                r0.<init>(r8)     // Catch: java.lang.Throwable -> Ld
                goto L9d
            L84:
                ai.n r8 = new ai.n     // Catch: java.lang.Throwable -> Ld
                r8.<init>()     // Catch: java.lang.Throwable -> Ld
                throw r8     // Catch: java.lang.Throwable -> Ld
            L8a:
                java.util.NoSuchElementException r8 = new java.util.NoSuchElementException     // Catch: java.lang.Throwable -> Ld
                java.lang.String r0 = "Collection contains no element matching the predicate."
                r8.<init>(r0)     // Catch: java.lang.Throwable -> Ld
                throw r8     // Catch: java.lang.Throwable -> Ld
            L92:
                com.apple.mediaservices.amskit.bindings.Error$Companion r0 = com.apple.mediaservices.amskit.bindings.Error.Companion
                com.apple.mediaservices.amskit.bindings.Error r8 = r0.exceptionToError(r8)
                com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyImpl r0 = new com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyImpl
                r0.<init>(r8)
            L9d:
                com.apple.mediaservices.amskit.bindings.AMSAnyImplTask$Completable r7 = r7.$task
                r7.complete(r0)
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$presentPrivacySplash$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$presentPrivacySplash$1", f = "IWebHandler.kt", l = {189}, m = "invokeSuspend")
    public static final class C42601 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ java.lang.String $privacyIdentifier;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.IPrivacyBundleTask.Completable $task;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper this$0;

        public C42601(com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper r1, java.lang.String r2, com.apple.mediaservices.amskit.bindings.IPrivacyBundleTask.Completable r3, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper.C42601> r4) {
                r0 = this;
                r0.this$0 = r1
                r0.$privacyIdentifier = r2
                r0.$task = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amskit.bindings.privacy.IPrivacyBundle c(com.apple.mediaservices.amskit.bindings.privacy.IPrivacyBundle r0) {
                com.apple.mediaservices.amskit.bindings.privacy.IPrivacyBundle r0 = invokeSuspend$lambda$2$lambda$1(r0)
                return r0
        }

        private static final com.apple.mediaservices.amskit.bindings.privacy.IPrivacyBundle invokeSuspend$lambda$2$lambda$1(com.apple.mediaservices.amskit.bindings.privacy.IPrivacyBundle r0) {
                return r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$presentPrivacySplash$1 r3 = new com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$presentPrivacySplash$1
                com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper r0 = r2.this$0
                java.lang.String r1 = r2.$privacyIdentifier
                com.apple.mediaservices.amskit.bindings.IPrivacyBundleTask$Completable r2 = r2.$task
                r3.<init>(r0, r1, r2, r4)
                return r3
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$presentPrivacySplash$1 r0 = (com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper.C42601) r0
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
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L29
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper r4 = r3.this$0
                com.apple.mediaservices.amskit.webcontainers.IWebHandler r4 = r4.getWebHandler()
                java.lang.String r1 = r3.$privacyIdentifier
                r3.label = r2
                java.lang.Object r4 = r4.presentPrivacySplash(r1, r3)
                if (r4 != r0) goto L29
                return r0
            L29:
                com.apple.mediaservices.amskit.bindings.Expected r4 = (com.apple.mediaservices.amskit.bindings.Expected) r4
                com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                com.apple.mediaservices.amskit.webcontainers.i r0 = new com.apple.mediaservices.amskit.webcontainers.i     // Catch: java.lang.Throwable -> L4c
                r0.<init>()     // Catch: java.lang.Throwable -> L4c
                com.apple.mediaservices.amskit.bindings.Expected r4 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r4, r0)     // Catch: java.lang.Throwable -> L4c
                boolean r0 = r4 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure     // Catch: java.lang.Throwable -> L4c
                if (r0 == 0) goto L4e
                com.apple.mediaservices.amskit.bindings.Error$Companion r0 = com.apple.mediaservices.amskit.bindings.Error.Companion     // Catch: java.lang.Throwable -> L4c
                com.apple.mediaservices.amskit.bindings.Expected$Failure r4 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r4     // Catch: java.lang.Throwable -> L4c
                com.apple.mediaservices.amskit.AMSException r4 = r4.getException()     // Catch: java.lang.Throwable -> L4c
                com.apple.mediaservices.amskit.bindings.Error r4 = r0.exceptionToError(r4)     // Catch: java.lang.Throwable -> L4c
                com.apple.mediaservices.amskit.bindings.ExpectedIPrivacyBundle r0 = new com.apple.mediaservices.amskit.bindings.ExpectedIPrivacyBundle     // Catch: java.lang.Throwable -> L4c
                r0.<init>(r4)     // Catch: java.lang.Throwable -> L4c
                goto L71
            L4c:
                r4 = move-exception
                goto L66
            L4e:
                boolean r0 = r4 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success     // Catch: java.lang.Throwable -> L4c
                if (r0 == 0) goto L60
                com.apple.mediaservices.amskit.bindings.Expected$Success r4 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r4     // Catch: java.lang.Throwable -> L4c
                java.lang.Object r4 = r4.getValue()     // Catch: java.lang.Throwable -> L4c
                com.apple.mediaservices.amskit.bindings.privacy.IPrivacyBundle r4 = (com.apple.mediaservices.amskit.bindings.privacy.IPrivacyBundle) r4     // Catch: java.lang.Throwable -> L4c
                com.apple.mediaservices.amskit.bindings.ExpectedIPrivacyBundle r0 = new com.apple.mediaservices.amskit.bindings.ExpectedIPrivacyBundle     // Catch: java.lang.Throwable -> L4c
                r0.<init>(r4)     // Catch: java.lang.Throwable -> L4c
                goto L71
            L60:
                ai.n r4 = new ai.n     // Catch: java.lang.Throwable -> L4c
                r4.<init>()     // Catch: java.lang.Throwable -> L4c
                throw r4     // Catch: java.lang.Throwable -> L4c
            L66:
                com.apple.mediaservices.amskit.bindings.Error$Companion r0 = com.apple.mediaservices.amskit.bindings.Error.Companion
                com.apple.mediaservices.amskit.bindings.Error r4 = r0.exceptionToError(r4)
                com.apple.mediaservices.amskit.bindings.ExpectedIPrivacyBundle r0 = new com.apple.mediaservices.amskit.bindings.ExpectedIPrivacyBundle
                r0.<init>(r4)
            L71:
                com.apple.mediaservices.amskit.bindings.IPrivacyBundleTask$Completable r3 = r3.$task
                r3.complete(r0)
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public WebHandlerWrapper(Nj.G r2, com.apple.mediaservices.amskit.webcontainers.IWebHandler r3) {
            r1 = this;
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "webHandler"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.scope = r2
            r1.webHandler = r3
            return
    }

    private static final com.apple.mediaservices.amskit.purchase.PurchaseTaskResult didFinishPurchaseWithResult$lambda$0(com.apple.mediaservices.amskit.bindings.PurchaseTaskResult r0) {
            kotlin.jvm.internal.l.d(r0)
            com.apple.mediaservices.amskit.purchase.PurchaseTaskResult r0 = com.apple.mediaservices.amskit.purchase.PurchaseTaskResultKt.wrap(r0)
            return r0
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.purchase.PurchaseTaskResult u(com.apple.mediaservices.amskit.bindings.PurchaseTaskResult r0) {
            com.apple.mediaservices.amskit.purchase.PurchaseTaskResult r0 = didFinishPurchaseWithResult$lambda$0(r0)
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebHandler
    public void didDismissController() {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.IWebHandler r0 = r0.webHandler
            r0.didDismissController()
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebHandler
    public void didEncodeNetworkRequest(com.apple.mediaservices.amskit.bindings.HTTPRequest r2) {
            r1 = this;
            java.lang.String r0 = "request"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.webcontainers.IWebHandler r1 = r1.webHandler
            com.apple.mediaservices.amskit.network.HTTPRequest r0 = com.apple.mediaservices.amskit.bindings.HTTPRequestKt.wrap(r2)
            com.apple.mediaservices.amskit.network.HTTPRequest r1 = r1.didEncodeNetworkRequest(r0)
            if (r1 == 0) goto L18
            com.apple.mediaservices.amskit.bindings.HTTPRequest r1 = r1.getInternal$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.AndroidWebViewUtils.reassignHTTPRequestReference(r2, r1)
        L18:
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebHandler
    public void didFinishPurchaseWithResult(com.apple.mediaservices.amskit.bindings.ExpectedPurchaseTaskResult r2) {
            r1 = this;
            java.lang.String r0 = "result"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.webcontainers.IWebHandler r1 = r1.webHandler
            com.apple.mediaservices.amskit.bindings.Expected r2 = r2.toExpected()
            com.apple.mediaservices.amskit.webcontainers.b r0 = new com.apple.mediaservices.amskit.webcontainers.b
            r0.<init>()
            com.apple.mediaservices.amskit.bindings.Expected r2 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r2, r0)
            r1.didFinishPurchaseWithResult(r2)
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebHandler
    public com.apple.mediaservices.amskit.bindings.AMSAnyImplTask didResolveWithResult(com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyMapImpl r5) {
            r4 = this;
            java.lang.String r0 = "result"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.mediaservices.amskit.bindings.AMSAnyImplTask$Completable r0 = com.apple.mediaservices.amskit.bindings.AMSAnyImplTask.Completable.make()
            Nj.G r1 = r4.scope
            kotlin.jvm.internal.l.d(r0)
            com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$didResolveWithResult$1 r2 = new com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$didResolveWithResult$1
            r3 = 0
            r2.<init>(r5, r4, r0, r3)
            com.apple.mediaservices.amskit.bindings.TaskKt.launchCatching(r1, r0, r2)
            com.apple.mediaservices.amskit.bindings.AMSAnyImplTask r4 = r0.takeTask()
            java.lang.String r5 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            return r4
    }

    public final Nj.G getScope() {
            r0 = this;
            Nj.G r0 = r0.scope
            return r0
    }

    public final com.apple.mediaservices.amskit.webcontainers.IWebHandler getWebHandler() {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.IWebHandler r0 = r0.webHandler
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebHandler
    public com.apple.mediaservices.amskit.bindings.AMSAnyImplTask handleAction(com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r5) {
            r4 = this;
            java.lang.String r0 = "action"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.mediaservices.amskit.bindings.AMSAnyImplTask$Completable r0 = com.apple.mediaservices.amskit.bindings.AMSAnyImplTask.Completable.make()
            Nj.G r1 = r4.scope
            kotlin.jvm.internal.l.d(r0)
            com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$handleAction$1 r2 = new com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$handleAction$1
            r3 = 0
            r2.<init>(r4, r5, r0, r3)
            com.apple.mediaservices.amskit.bindings.TaskKt.launchCatching(r1, r0, r2)
            com.apple.mediaservices.amskit.bindings.AMSAnyImplTask r4 = r0.takeTask()
            java.lang.String r5 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            return r4
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebHandler
    public com.apple.mediaservices.amskit.bindings.AuthenticateResultTask handleAuthenticateRequest(com.apple.mediaservices.amskit.bindings.AuthenticateRequest r5) {
            r4 = this;
            java.lang.String r0 = "request"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.mediaservices.amskit.bindings.AuthenticateResultTask$Completable r0 = com.apple.mediaservices.amskit.bindings.AuthenticateResultTask.Completable.make()
            Nj.G r1 = r4.scope
            kotlin.jvm.internal.l.d(r0)
            com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$handleAuthenticateRequest$1 r2 = new com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$handleAuthenticateRequest$1
            r3 = 0
            r2.<init>(r4, r5, r0, r3)
            com.apple.mediaservices.amskit.bindings.TaskKt.launchCatching(r1, r0, r2)
            com.apple.mediaservices.amskit.bindings.AuthenticateResultTask r4 = r0.takeTask()
            java.lang.String r5 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            return r4
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebHandler
    public com.apple.mediaservices.amskit.bindings.DialogResultTask handleDialogRequest(com.apple.mediaservices.amskit.bindings.DialogRequest r5) {
            r4 = this;
            java.lang.String r0 = "request"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.mediaservices.amskit.bindings.DialogResultTask$Completable r0 = com.apple.mediaservices.amskit.bindings.DialogResultTask.Completable.make()
            Nj.G r1 = r4.scope
            kotlin.jvm.internal.l.d(r0)
            com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$handleDialogRequest$1 r2 = new com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$handleDialogRequest$1
            r3 = 0
            r2.<init>(r4, r5, r0, r3)
            com.apple.mediaservices.amskit.bindings.TaskKt.launchCatching(r1, r0, r2)
            com.apple.mediaservices.amskit.bindings.DialogResultTask r4 = r0.takeTask()
            java.lang.String r5 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            return r4
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebHandler
    public com.apple.mediaservices.amskit.bindings.AMSAnyImplTask handleOpenURL(com.apple.mediaservices.amskit.bindings.AMSURL r8, byte r9) {
            r7 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.g(r8, r0)
            com.apple.mediaservices.amskit.bindings.AMSAnyImplTask$Completable r2 = com.apple.mediaservices.amskit.bindings.AMSAnyImplTask.Completable.make()
            Nj.G r0 = r7.scope
            kotlin.jvm.internal.l.d(r2)
            com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$handleOpenURL$1 r1 = new com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$handleOpenURL$1
            r6 = 0
            r3 = r7
            r4 = r8
            r5 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            com.apple.mediaservices.amskit.bindings.TaskKt.launchCatching(r0, r2, r1)
            com.apple.mediaservices.amskit.bindings.AMSAnyImplTask r7 = r2.takeTask()
            java.lang.String r8 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r7, r8)
            return r7
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebHandler
    public com.apple.mediaservices.amskit.bindings.UnitTask performSafeTransition() {
            r2 = this;
            com.apple.mediaservices.amskit.bindings.UnitTask$Completable r2 = com.apple.mediaservices.amskit.bindings.UnitTask.Completable.make()
            com.apple.mediaservices.amskit.bindings.ExpectedUnit r0 = new com.apple.mediaservices.amskit.bindings.ExpectedUnit
            kotlin.Unit r1 = kotlin.Unit.f62964a
            r0.<init>(r1)
            r2.complete(r0)
            com.apple.mediaservices.amskit.bindings.UnitTask r2 = r2.takeTask()
            java.lang.String r0 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            return r2
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebHandler
    public com.apple.mediaservices.amskit.bindings.IPrivacyBundleTask presentPrivacySplash(java.lang.String r5) {
            r4 = this;
            java.lang.String r0 = "privacyIdentifier"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.mediaservices.amskit.bindings.IPrivacyBundleTask$Completable r0 = com.apple.mediaservices.amskit.bindings.IPrivacyBundleTask.Completable.make()
            Nj.G r1 = r4.scope
            kotlin.jvm.internal.l.d(r0)
            com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$presentPrivacySplash$1 r2 = new com.apple.mediaservices.amskit.webcontainers.WebHandlerWrapper$presentPrivacySplash$1
            r3 = 0
            r2.<init>(r4, r5, r0, r3)
            com.apple.mediaservices.amskit.bindings.TaskKt.launchCatching(r1, r0, r2)
            com.apple.mediaservices.amskit.bindings.IPrivacyBundleTask r4 = r0.takeTask()
            java.lang.String r5 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            return r4
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebHandler
    public com.apple.mediaservices.amskit.bindings.UnitTask resumeInUIContext() {
            r2 = this;
            com.apple.mediaservices.amskit.bindings.UnitTask$Completable r2 = com.apple.mediaservices.amskit.bindings.UnitTask.Completable.make()
            com.apple.mediaservices.amskit.bindings.ExpectedUnit r0 = new com.apple.mediaservices.amskit.bindings.ExpectedUnit
            kotlin.Unit r1 = kotlin.Unit.f62964a
            r0.<init>(r1)
            r2.complete(r0)
            com.apple.mediaservices.amskit.bindings.UnitTask r2 = r2.takeTask()
            java.lang.String r0 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            return r2
    }
}
