package com.apple.mediaservices.amskit.network;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0010\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerImpl;", "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;", "outer", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;)V", "Lcom/apple/mediaservices/amskit/bindings/DialogRequest;", "request", "Lcom/apple/mediaservices/amskit/bindings/DialogResultTask;", "handleDialog", "(Lcom/apple/mediaservices/amskit/bindings/DialogRequest;)Lcom/apple/mediaservices/amskit/bindings/DialogResultTask;", "Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;", "Lcom/apple/mediaservices/amskit/bindings/AuthenticateResultTask;", "handleAuthentication", "(Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;)Lcom/apple/mediaservices/amskit/bindings/AuthenticateResultTask;", "Lcom/apple/mediaservices/amskit/bindings/PageRequest;", "Lcom/apple/mediaservices/amskit/bindings/PageRequestResultTask;", "handlePageRequest", "(Lcom/apple/mediaservices/amskit/bindings/PageRequest;)Lcom/apple/mediaservices/amskit/bindings/PageRequestResultTask;", "Lcom/apple/mediaservices/amskit/bindings/AMSURL;", "url", "Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "handleOpenUrl", "(Lcom/apple/mediaservices/amskit/bindings/AMSURL;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "LNj/G;", "getScope", "()LNj/G;", "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;", "getOuter", "()Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class FinanceRequestHandlerImpl extends com.apple.mediaservices.amskit.network.FinanceRequestHandlerAdaptor {
    private final com.apple.mediaservices.amskit.network.FinanceRequestHandler outer;
    private final Nj.G scope;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handleAuthentication$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handleAuthentication$1", f = "FinanceRequestHandler.kt", l = {84}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.AuthenticateRequest $request;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.AuthenticateResultTask.Completable $task;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl r1, com.apple.mediaservices.amskit.bindings.AuthenticateRequest r2, com.apple.mediaservices.amskit.bindings.AuthenticateResultTask.Completable r3, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl.AnonymousClass1> r4) {
                r0 = this;
                r0.this$0 = r1
                r0.$request = r2
                r0.$task = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handleAuthentication$1 r3 = new com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handleAuthentication$1
                com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl r0 = r2.this$0
                com.apple.mediaservices.amskit.bindings.AuthenticateRequest r1 = r2.$request
                com.apple.mediaservices.amskit.bindings.AuthenticateResultTask$Completable r2 = r2.$task
                r3.<init>(r0, r1, r2, r4)
                return r3
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handleAuthentication$1 r0 = (com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl.AnonymousClass1) r0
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
                com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl r5 = r4.this$0
                com.apple.mediaservices.amskit.network.FinanceRequestHandler r5 = r5.getOuter()
                com.apple.mediaservices.amskit.authentication.AuthenticateRequest r1 = new com.apple.mediaservices.amskit.authentication.AuthenticateRequest
                com.apple.mediaservices.amskit.bindings.AuthenticateRequest r3 = r4.$request
                r1.<init>(r3)
                r4.label = r2
                java.lang.Object r5 = r5.handleAuthentication(r1, r4)
                if (r5 != r0) goto L2e
                return r0
            L2e:
                com.apple.mediaservices.amskit.bindings.Expected r5 = (com.apple.mediaservices.amskit.bindings.Expected) r5
                java.lang.Object r5 = r5.getOrThrow()
                com.apple.mediaservices.amskit.authentication.AuthenticateResult r5 = (com.apple.mediaservices.amskit.authentication.AuthenticateResult) r5
                com.apple.mediaservices.amskit.bindings.AuthenticateResultTask$Completable r4 = r4.$task
                com.apple.mediaservices.amskit.bindings.ExpectedAuthenticateResult r0 = new com.apple.mediaservices.amskit.bindings.ExpectedAuthenticateResult
                com.apple.mediaservices.amskit.bindings.AuthenticateResult r5 = r5.getInternal$AMSKit_fullRelease()
                r0.<init>(r5)
                r4.complete(r0)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handleDialog$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handleDialog$1", f = "FinanceRequestHandler.kt", l = {72}, m = "invokeSuspend")
    public static final class C42431 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.DialogRequest $request;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.DialogResultTask.Completable $task;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl this$0;

        public C42431(com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl r1, com.apple.mediaservices.amskit.bindings.DialogRequest r2, com.apple.mediaservices.amskit.bindings.DialogResultTask.Completable r3, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl.C42431> r4) {
                r0 = this;
                r0.this$0 = r1
                r0.$request = r2
                r0.$task = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handleDialog$1 r3 = new com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handleDialog$1
                com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl r0 = r2.this$0
                com.apple.mediaservices.amskit.bindings.DialogRequest r1 = r2.$request
                com.apple.mediaservices.amskit.bindings.DialogResultTask$Completable r2 = r2.$task
                r3.<init>(r0, r1, r2, r4)
                return r3
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handleDialog$1 r0 = (com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl.C42431) r0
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
                com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl r5 = r4.this$0
                com.apple.mediaservices.amskit.network.FinanceRequestHandler r5 = r5.getOuter()
                com.apple.mediaservices.amskit.dialoghandling.DialogRequest r1 = new com.apple.mediaservices.amskit.dialoghandling.DialogRequest
                com.apple.mediaservices.amskit.bindings.DialogRequest r3 = r4.$request
                r1.<init>(r3)
                r4.label = r2
                java.lang.Object r5 = r5.handleDialog(r1, r4)
                if (r5 != r0) goto L2e
                return r0
            L2e:
                com.apple.mediaservices.amskit.bindings.Expected r5 = (com.apple.mediaservices.amskit.bindings.Expected) r5
                java.lang.Object r5 = r5.getOrThrow()
                com.apple.mediaservices.amskit.dialoghandling.DialogResult r5 = (com.apple.mediaservices.amskit.dialoghandling.DialogResult) r5
                com.apple.mediaservices.amskit.bindings.DialogResultTask$Completable r4 = r4.$task
                com.apple.mediaservices.amskit.bindings.ExpectedDialogResult r0 = new com.apple.mediaservices.amskit.bindings.ExpectedDialogResult
                com.apple.mediaservices.amskit.bindings.DialogResult r5 = r5.getInternal$AMSKit_fullRelease()
                r0.<init>(r5)
                r4.complete(r0)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handleOpenUrl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handleOpenUrl$1", f = "FinanceRequestHandler.kt", l = {110}, m = "invokeSuspend")
    public static final class C42441 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.UnitTask.Completable $task;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.AMSURL $url;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl this$0;

        public C42441(com.apple.mediaservices.amskit.bindings.AMSURL r1, com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl r2, com.apple.mediaservices.amskit.bindings.UnitTask.Completable r3, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl.C42441> r4) {
                r0 = this;
                r0.$url = r1
                r0.this$0 = r2
                r0.$task = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handleOpenUrl$1 r3 = new com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handleOpenUrl$1
                com.apple.mediaservices.amskit.bindings.AMSURL r0 = r2.$url
                com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl r1 = r2.this$0
                com.apple.mediaservices.amskit.bindings.UnitTask$Completable r2 = r2.$task
                r3.<init>(r0, r1, r2, r4)
                return r3
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handleOpenUrl$1 r0 = (com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl.C42441) r0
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
                goto L32
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.mediaservices.amskit.bindings.AMSURL r4 = r3.$url
                r4.deswizzle()
                com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl r4 = r3.this$0
                com.apple.mediaservices.amskit.network.FinanceRequestHandler r4 = r4.getOuter()
                com.apple.mediaservices.amskit.bindings.AMSURL r1 = r3.$url
                java.net.URL r1 = r1.toURL$AMSKit_fullRelease()
                r3.label = r2
                java.lang.Object r4 = r4.handleOpenUrl(r1, r3)
                if (r4 != r0) goto L32
                return r0
            L32:
                com.apple.mediaservices.amskit.bindings.Expected r4 = (com.apple.mediaservices.amskit.bindings.Expected) r4
                r4.getOrThrow()
                com.apple.mediaservices.amskit.bindings.UnitTask$Completable r3 = r3.$task
                com.apple.mediaservices.amskit.bindings.ExpectedUnit r4 = new com.apple.mediaservices.amskit.bindings.ExpectedUnit
                r4.<init>()
                r3.complete(r4)
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handlePageRequest$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handlePageRequest$1", f = "FinanceRequestHandler.kt", l = {99}, m = "invokeSuspend")
    public static final class C42451 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.PageRequest $request;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.PageRequestResultTask.Completable $task;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl this$0;

        public C42451(com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl r1, com.apple.mediaservices.amskit.bindings.PageRequest r2, com.apple.mediaservices.amskit.bindings.PageRequestResultTask.Completable r3, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl.C42451> r4) {
                r0 = this;
                r0.this$0 = r1
                r0.$request = r2
                r0.$task = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handlePageRequest$1 r3 = new com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handlePageRequest$1
                com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl r0 = r2.this$0
                com.apple.mediaservices.amskit.bindings.PageRequest r1 = r2.$request
                com.apple.mediaservices.amskit.bindings.PageRequestResultTask$Completable r2 = r2.$task
                r3.<init>(r0, r1, r2, r4)
                return r3
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handlePageRequest$1 r0 = (com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl.C42451) r0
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
                com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl r5 = r4.this$0
                com.apple.mediaservices.amskit.network.FinanceRequestHandler r5 = r5.getOuter()
                com.apple.mediaservices.amskit.presentation.PageRequest r1 = new com.apple.mediaservices.amskit.presentation.PageRequest
                com.apple.mediaservices.amskit.bindings.PageRequest r3 = r4.$request
                r1.<init>(r3)
                r4.label = r2
                java.lang.Object r5 = r5.handlePageRequest(r1, r4)
                if (r5 != r0) goto L2e
                return r0
            L2e:
                com.apple.mediaservices.amskit.bindings.Expected r5 = (com.apple.mediaservices.amskit.bindings.Expected) r5
                java.lang.Object r5 = r5.getOrThrow()
                com.apple.mediaservices.amskit.presentation.PageRequestResult r5 = (com.apple.mediaservices.amskit.presentation.PageRequestResult) r5
                com.apple.mediaservices.amskit.bindings.PageRequestResultTask$Completable r4 = r4.$task
                com.apple.mediaservices.amskit.bindings.ExpectedPageRequestResult r0 = new com.apple.mediaservices.amskit.bindings.ExpectedPageRequestResult
                com.apple.mediaservices.amskit.bindings.PageRequestResult r5 = r5.getInternal$AMSKit_fullRelease()
                r0.<init>(r5)
                r4.complete(r0)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    public FinanceRequestHandlerImpl(com.apple.mediaservices.amskit.AMSKit r2, Nj.G r3, com.apple.mediaservices.amskit.network.FinanceRequestHandler r4) {
            r1 = this;
            java.lang.String r0 = "amsKit"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "outer"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>(r2)
            r1.scope = r3
            r1.outer = r4
            return
    }

    public final com.apple.mediaservices.amskit.network.FinanceRequestHandler getOuter() {
            r0 = this;
            com.apple.mediaservices.amskit.network.FinanceRequestHandler r0 = r0.outer
            return r0
    }

    public final Nj.G getScope() {
            r0 = this;
            Nj.G r0 = r0.scope
            return r0
    }

    @Override // com.apple.mediaservices.amskit.network.FinanceRequestHandlerAdaptor
    public com.apple.mediaservices.amskit.bindings.AuthenticateResultTask handleAuthentication(com.apple.mediaservices.amskit.bindings.AuthenticateRequest r5) {
            r4 = this;
            java.lang.String r0 = "request"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.mediaservices.amskit.bindings.AuthenticateResultTask$Completable r0 = com.apple.mediaservices.amskit.bindings.AuthenticateResultTask.Completable.make()
            Nj.G r1 = r4.scope
            kotlin.jvm.internal.l.d(r0)
            com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handleAuthentication$1 r2 = new com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handleAuthentication$1
            r3 = 0
            r2.<init>(r4, r5, r0, r3)
            com.apple.mediaservices.amskit.bindings.TaskKt.launchCatching(r1, r0, r2)
            com.apple.mediaservices.amskit.bindings.AuthenticateResultTask r4 = r0.takeTask()
            java.lang.String r5 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            return r4
    }

    @Override // com.apple.mediaservices.amskit.network.FinanceRequestHandlerAdaptor, com.apple.mediaservices.amskit.network.IHandlerAdaptor
    public com.apple.mediaservices.amskit.bindings.DialogResultTask handleDialog(com.apple.mediaservices.amskit.bindings.DialogRequest r5) {
            r4 = this;
            java.lang.String r0 = "request"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.mediaservices.amskit.bindings.DialogResultTask$Completable r0 = com.apple.mediaservices.amskit.bindings.DialogResultTask.Completable.make()
            Nj.G r1 = r4.scope
            kotlin.jvm.internal.l.d(r0)
            com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handleDialog$1 r2 = new com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handleDialog$1
            r3 = 0
            r2.<init>(r4, r5, r0, r3)
            com.apple.mediaservices.amskit.bindings.TaskKt.launchCatching(r1, r0, r2)
            com.apple.mediaservices.amskit.bindings.DialogResultTask r4 = r0.takeTask()
            java.lang.String r5 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            return r4
    }

    @Override // com.apple.mediaservices.amskit.network.FinanceRequestHandlerAdaptor, com.apple.mediaservices.amskit.network.IHandlerAdaptor
    public com.apple.mediaservices.amskit.bindings.UnitTask handleOpenUrl(com.apple.mediaservices.amskit.bindings.AMSURL r5) {
            r4 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.mediaservices.amskit.bindings.UnitTask$Completable r0 = com.apple.mediaservices.amskit.bindings.UnitTask.Completable.make()
            Nj.G r1 = r4.scope
            kotlin.jvm.internal.l.d(r0)
            com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handleOpenUrl$1 r2 = new com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handleOpenUrl$1
            r3 = 0
            r2.<init>(r5, r4, r0, r3)
            com.apple.mediaservices.amskit.bindings.TaskKt.launchCatching(r1, r0, r2)
            com.apple.mediaservices.amskit.bindings.UnitTask r4 = r0.takeTask()
            java.lang.String r5 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            return r4
    }

    @Override // com.apple.mediaservices.amskit.network.FinanceRequestHandlerAdaptor
    public com.apple.mediaservices.amskit.bindings.PageRequestResultTask handlePageRequest(com.apple.mediaservices.amskit.bindings.PageRequest r5) {
            r4 = this;
            java.lang.String r0 = "request"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.mediaservices.amskit.bindings.PageRequestResultTask$Completable r0 = com.apple.mediaservices.amskit.bindings.PageRequestResultTask.Completable.make()
            Nj.G r1 = r4.scope
            kotlin.jvm.internal.l.d(r0)
            com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handlePageRequest$1 r2 = new com.apple.mediaservices.amskit.network.FinanceRequestHandlerImpl$handlePageRequest$1
            r3 = 0
            r2.<init>(r4, r5, r0, r3)
            com.apple.mediaservices.amskit.bindings.TaskKt.launchCatching(r1, r0, r2)
            com.apple.mediaservices.amskit.bindings.PageRequestResultTask r4 = r0.takeTask()
            java.lang.String r5 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            return r4
    }
}
