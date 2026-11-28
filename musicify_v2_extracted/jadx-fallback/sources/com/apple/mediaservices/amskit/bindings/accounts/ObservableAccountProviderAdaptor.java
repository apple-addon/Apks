package com.apple.mediaservices.amskit.bindings.accounts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ5\u0010\u0011\u001a\u00020\u00102$\u0010\u000f\u001a \b\u0001\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\nH\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u001d\u0010\u0016J\u0017\u0010 \u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u001eH\u0017¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0017¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020\u0018H\u0017¢\u0006\u0004\b'\u0010(J\u001f\u0010+\u001a\u00020&2\u0006\u0010%\u001a\u00020\u00182\u0006\u0010*\u001a\u00020)H\u0017¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010-R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010.R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010/¨\u00060"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor;", "Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderImpl;", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;", "accountProvider", "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;", "accountChangedSubject", "<init>", "(LNj/G;Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;)V", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "", "cb", "Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;", "handleMediaAccount", "(Loi/l;)Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;", "", "clientIdentifier", "getActiveOrLocalMediaAccount", "(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;", "getActiveMediaAccount", "Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;", "account", "Lcom/apple/mediaservices/amskit/bindings/HTTPCookieProviderImplTask;", "getCookieProvider", "(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Lcom/apple/mediaservices/amskit/bindings/HTTPCookieProviderImplTask;", "getLocalMediaAccount", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;", "identity", "getMediaAccount", "(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;", "Lcom/apple/mediaservices/amskit/bindings/IMediaAccountVectorTask;", "getMediaAccounts", "()Lcom/apple/mediaservices/amskit/bindings/IMediaAccountVectorTask;", "iMediaAccount", "Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "removeAccount", "(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "", "option", "saveAccount", "(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;B)Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "LNj/G;", "Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;", "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ObservableAccountProviderAdaptor extends com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderImpl {
    private final com.apple.mediaservices.amskit.accounts.AccountChangedSubject accountChangedSubject;
    private final com.apple.mediaservices.amskit.accounts.IAccountProvider accountProvider;
    private final Nj.G scope;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getActiveMediaAccount$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getActiveMediaAccount$1", f = "ObservableAccountProviderAdaptor.kt", l = {59}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.MediaAccount>>, java.lang.Object> {
        final /* synthetic */ java.lang.String $clientIdentifier;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor r1, java.lang.String r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor.AnonymousClass1> r3) {
                r0 = this;
                r0.this$0 = r1
                r0.$clientIdentifier = r2
                r1 = 1
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r3) {
                r2 = this;
                com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getActiveMediaAccount$1 r0 = new com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getActiveMediaAccount$1
                com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor r1 = r2.this$0
                java.lang.String r2 = r2.$clientIdentifier
                r0.<init>(r1, r2, r3)
                return r0
        }

        @Override // p308oi.l
        public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.MediaAccount>> r1) {
                r0 = this;
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                java.lang.Object r0 = r0.invoke2(r1)
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.MediaAccount>> r1) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1)
                com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getActiveMediaAccount$1 r0 = (com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor.AnonymousClass1) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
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
                return r4
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor r4 = r3.this$0
                com.apple.mediaservices.amskit.accounts.IAccountProvider r4 = com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor.access$getAccountProvider$p(r4)
                java.lang.String r1 = r3.$clientIdentifier
                r3.label = r2
                java.lang.Object r3 = r4.getActiveMediaAccount(r1, r3)
                if (r3 != r0) goto L29
                return r0
            L29:
                return r3
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getActiveOrLocalMediaAccount$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getActiveOrLocalMediaAccount$1", f = "ObservableAccountProviderAdaptor.kt", l = {39}, m = "invokeSuspend")
    public static final class C42311 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ java.lang.String $clientIdentifier;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask.Completable $task;
        private /* synthetic */ java.lang.Object L$0;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor this$0;

        public C42311(com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor r1, java.lang.String r2, com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask.Completable r3, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor.C42311> r4) {
                r0 = this;
                r0.this$0 = r1
                r0.$clientIdentifier = r2
                r0.$task = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                r3 = this;
                com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getActiveOrLocalMediaAccount$1 r0 = new com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getActiveOrLocalMediaAccount$1
                com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor r1 = r3.this$0
                java.lang.String r2 = r3.$clientIdentifier
                com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask$Completable r3 = r3.$task
                r0.<init>(r1, r2, r3, r5)
                r0.L$0 = r4
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getActiveOrLocalMediaAccount$1 r0 = (com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor.C42311) r0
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
                java.lang.Object r0 = r4.L$0
                Nj.G r0 = (Nj.G) r0
                p020ai.r.b(r5)
                goto L33
            L11:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L19:
                p020ai.r.b(r5)
                java.lang.Object r5 = r4.L$0
                Nj.G r5 = (Nj.G) r5
                com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor r1 = r4.this$0
                com.apple.mediaservices.amskit.accounts.IAccountProvider r1 = com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor.access$getAccountProvider$p(r1)
                java.lang.String r3 = r4.$clientIdentifier
                r4.L$0 = r5
                r4.label = r2
                java.lang.Object r5 = r1.getLocalMediaAccount(r3, r4)
                if (r5 != r0) goto L33
                return r0
            L33:
                com.apple.mediaservices.amskit.bindings.Expected r5 = (com.apple.mediaservices.amskit.bindings.Expected) r5
                com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask$Completable r0 = r4.$task
                boolean r1 = r5 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
                if (r1 == 0) goto L65
                com.apple.mediaservices.amskit.bindings.Expected$Success r5 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r5
                java.lang.Object r5 = r5.getValue()
                com.apple.mediaservices.amskit.accounts.MediaAccount r5 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r5
                if (r5 == 0) goto L57
                com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r5 = r5.getInternal$AMSKit_fullRelease()
                if (r5 == 0) goto L57
                com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptorUptr r5 = r5.clone()
                if (r5 == 0) goto L57
                com.apple.mediaservices.amskit.bindings.ExpectedMediaAccountAdaptorUptr r0 = new com.apple.mediaservices.amskit.bindings.ExpectedMediaAccountAdaptorUptr
                r0.<init>(r5)
                goto L5d
            L57:
                com.apple.mediaservices.amskit.bindings.ExpectedMediaAccountAdaptorUptr r0 = new com.apple.mediaservices.amskit.bindings.ExpectedMediaAccountAdaptorUptr
                r5 = 0
                r0.<init>(r5)
            L5d:
                com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask$Completable r4 = r4.$task
                r4.complete(r0)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
            L65:
                boolean r4 = r5 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
                if (r4 == 0) goto L80
                com.apple.mediaservices.amskit.bindings.Expected$Failure r5 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r5
                com.apple.mediaservices.amskit.AMSException r4 = r5.getException()
                com.apple.mediaservices.amskit.bindings.ExpectedMediaAccountAdaptorUptr r5 = new com.apple.mediaservices.amskit.bindings.ExpectedMediaAccountAdaptorUptr
                com.apple.mediaservices.amskit.bindings.Error$Companion r1 = com.apple.mediaservices.amskit.bindings.Error.Companion
                com.apple.mediaservices.amskit.bindings.Error r4 = r1.exceptionToError(r4)
                r5.<init>(r4)
                r0.complete(r5)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
            L80:
                ai.n r4 = new ai.n
                r4.<init>()
                throw r4
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getCookieProvider$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getCookieProvider$1", f = "ObservableAccountProviderAdaptor.kt", l = {66}, m = "invokeSuspend")
    public static final class C42321 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor $account;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.HTTPCookieProviderImplTask.Completable $task;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor this$0;

        public C42321(com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor r1, com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r2, com.apple.mediaservices.amskit.bindings.HTTPCookieProviderImplTask.Completable r3, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor.C42321> r4) {
                r0 = this;
                r0.this$0 = r1
                r0.$account = r2
                r0.$task = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getCookieProvider$1 r3 = new com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getCookieProvider$1
                com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor r0 = r2.this$0
                com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1 = r2.$account
                com.apple.mediaservices.amskit.bindings.HTTPCookieProviderImplTask$Completable r2 = r2.$task
                r3.<init>(r0, r1, r2, r4)
                return r3
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getCookieProvider$1 r0 = (com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor.C42321) r0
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
                com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor r5 = r4.this$0
                com.apple.mediaservices.amskit.accounts.IAccountProvider r5 = com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor.access$getAccountProvider$p(r5)
                com.apple.mediaservices.amskit.accounts.MediaAccount r1 = new com.apple.mediaservices.amskit.accounts.MediaAccount
                com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r3 = r4.$account
                r1.<init>(r3)
                r4.label = r2
                java.lang.Object r5 = r5.getCookieProvider(r1, r4)
                if (r5 != r0) goto L2e
                return r0
            L2e:
                com.apple.mediaservices.amskit.bindings.Expected r5 = (com.apple.mediaservices.amskit.bindings.Expected) r5
                boolean r0 = r5 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
                if (r0 == 0) goto L4b
                com.apple.mediaservices.amskit.bindings.HTTPCookieProviderImplTask$Completable r4 = r4.$task
                com.apple.mediaservices.amskit.bindings.ExpectedHTTPCookieProviderImpl r0 = new com.apple.mediaservices.amskit.bindings.ExpectedHTTPCookieProviderImpl
                com.apple.mediaservices.amskit.bindings.Error$Companion r1 = com.apple.mediaservices.amskit.bindings.Error.Companion
                com.apple.mediaservices.amskit.bindings.Expected$Failure r5 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r5
                com.apple.mediaservices.amskit.AMSException r5 = r5.getException()
                com.apple.mediaservices.amskit.bindings.Error r5 = r1.exceptionToError(r5)
                r0.<init>(r5)
                r4.complete(r0)
                goto L6c
            L4b:
                boolean r0 = r5 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
                if (r0 == 0) goto L6f
                com.apple.mediaservices.amskit.bindings.HTTPCookieProviderImplTask$Completable r0 = r4.$task
                com.apple.mediaservices.amskit.bindings.ExpectedHTTPCookieProviderImpl r1 = new com.apple.mediaservices.amskit.bindings.ExpectedHTTPCookieProviderImpl
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor r2 = new com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor
                com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor r4 = r4.this$0
                Nj.G r4 = com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor.access$getScope$p(r4)
                com.apple.mediaservices.amskit.bindings.Expected$Success r5 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r5
                java.lang.Object r5 = r5.getValue()
                com.apple.mediaservices.amskit.accounts.ICookieProvider r5 = (com.apple.mediaservices.amskit.accounts.ICookieProvider) r5
                r2.<init>(r4, r5)
                r1.<init>(r2)
                r0.complete(r1)
            L6c:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
            L6f:
                ai.n r4 = new ai.n
                r4.<init>()
                throw r4
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getLocalMediaAccount$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getLocalMediaAccount$1", f = "ObservableAccountProviderAdaptor.kt", l = {88}, m = "invokeSuspend")
    public static final class C42331 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ java.lang.String $clientIdentifier;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask.Completable $task;
        private /* synthetic */ java.lang.Object L$0;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor this$0;

        public C42331(com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor r1, java.lang.String r2, com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask.Completable r3, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor.C42331> r4) {
                r0 = this;
                r0.this$0 = r1
                r0.$clientIdentifier = r2
                r0.$task = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                r3 = this;
                com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getLocalMediaAccount$1 r0 = new com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getLocalMediaAccount$1
                com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor r1 = r3.this$0
                java.lang.String r2 = r3.$clientIdentifier
                com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask$Completable r3 = r3.$task
                r0.<init>(r1, r2, r3, r5)
                r0.L$0 = r4
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getLocalMediaAccount$1 r0 = (com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor.C42331) r0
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
                java.lang.Object r0 = r4.L$0
                Nj.G r0 = (Nj.G) r0
                p020ai.r.b(r5)
                goto L33
            L11:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L19:
                p020ai.r.b(r5)
                java.lang.Object r5 = r4.L$0
                Nj.G r5 = (Nj.G) r5
                com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor r1 = r4.this$0
                com.apple.mediaservices.amskit.accounts.IAccountProvider r1 = com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor.access$getAccountProvider$p(r1)
                java.lang.String r3 = r4.$clientIdentifier
                r4.L$0 = r5
                r4.label = r2
                java.lang.Object r5 = r1.getLocalMediaAccount(r3, r4)
                if (r5 != r0) goto L33
                return r0
            L33:
                com.apple.mediaservices.amskit.bindings.Expected r5 = (com.apple.mediaservices.amskit.bindings.Expected) r5
                com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask$Completable r0 = r4.$task
                boolean r1 = r5 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
                if (r1 == 0) goto L67
                com.apple.mediaservices.amskit.bindings.Expected$Success r5 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r5
                java.lang.Object r5 = r5.getValue()
                com.apple.mediaservices.amskit.accounts.MediaAccount r5 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r5
                if (r5 != 0) goto L52
                com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask$Completable r4 = r4.$task
                com.apple.mediaservices.amskit.bindings.ExpectedMediaAccountAdaptorUptr r5 = new com.apple.mediaservices.amskit.bindings.ExpectedMediaAccountAdaptorUptr
                r5.<init>()
                r4.complete(r5)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
            L52:
                com.apple.mediaservices.amskit.bindings.ExpectedMediaAccountAdaptorUptr r0 = new com.apple.mediaservices.amskit.bindings.ExpectedMediaAccountAdaptorUptr
                com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r5 = r5.getInternal$AMSKit_fullRelease()
                com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptorUptr r5 = r5.clone()
                r0.<init>(r5)
                com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask$Completable r4 = r4.$task
                r4.complete(r0)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
            L67:
                boolean r4 = r5 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
                if (r4 == 0) goto L82
                com.apple.mediaservices.amskit.bindings.Expected$Failure r5 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r5
                com.apple.mediaservices.amskit.AMSException r4 = r5.getException()
                com.apple.mediaservices.amskit.bindings.ExpectedMediaAccountAdaptorUptr r5 = new com.apple.mediaservices.amskit.bindings.ExpectedMediaAccountAdaptorUptr
                com.apple.mediaservices.amskit.bindings.Error$Companion r1 = com.apple.mediaservices.amskit.bindings.Error.Companion
                com.apple.mediaservices.amskit.bindings.Error r4 = r1.exceptionToError(r4)
                r5.<init>(r4)
                r0.complete(r5)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
            L82:
                ai.n r4 = new ai.n
                r4.<init>()
                throw r4
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getMediaAccount$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getMediaAccount$1", f = "ObservableAccountProviderAdaptor.kt", l = {111}, m = "invokeSuspend")
    public static final class C42341 extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.MediaAccount>>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl $identity;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor this$0;

        public C42341(com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor r1, com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor.C42341> r3) {
                r0 = this;
                r0.this$0 = r1
                r0.$identity = r2
                r1 = 1
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r3) {
                r2 = this;
                com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getMediaAccount$1 r0 = new com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getMediaAccount$1
                com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor r1 = r2.this$0
                com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r2 = r2.$identity
                r0.<init>(r1, r2, r3)
                return r0
        }

        @Override // p308oi.l
        public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.MediaAccount>> r1) {
                r0 = this;
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                java.lang.Object r0 = r0.invoke2(r1)
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.MediaAccount>> r1) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1)
                com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getMediaAccount$1 r0 = (com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor.C42341) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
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
                return r5
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor r5 = r4.this$0
                com.apple.mediaservices.amskit.accounts.IAccountProvider r5 = com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor.access$getAccountProvider$p(r5)
                com.apple.mediaservices.amskit.accounts.AccountIdentity r1 = new com.apple.mediaservices.amskit.accounts.AccountIdentity
                com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r3 = r4.$identity
                r1.<init>(r3)
                r4.label = r2
                java.lang.Object r4 = r5.getMediaAccount(r1, r4)
                if (r4 != r0) goto L2e
                return r0
            L2e:
                return r4
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getMediaAccounts$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getMediaAccounts$1", f = "ObservableAccountProviderAdaptor.kt", l = {119}, m = "invokeSuspend")
    public static final class C42351 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.IMediaAccountVectorTask.Completable $task;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor this$0;

        public C42351(com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor r1, com.apple.mediaservices.amskit.bindings.IMediaAccountVectorTask.Completable r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor.C42351> r3) {
                r0 = this;
                r0.this$0 = r1
                r0.$task = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getMediaAccounts$1 r2 = new com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getMediaAccounts$1
                com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor r0 = r1.this$0
                com.apple.mediaservices.amskit.bindings.IMediaAccountVectorTask$Completable r1 = r1.$task
                r2.<init>(r0, r1, r3)
                return r2
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getMediaAccounts$1 r0 = (com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor.C42351) r0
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
                goto L27
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor r4 = r3.this$0
                com.apple.mediaservices.amskit.accounts.IAccountProvider r4 = com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor.access$getAccountProvider$p(r4)
                r3.label = r2
                java.lang.Object r4 = r4.getMediaAccounts(r3)
                if (r4 != r0) goto L27
                return r0
            L27:
                com.apple.mediaservices.amskit.bindings.Expected r4 = (com.apple.mediaservices.amskit.bindings.Expected) r4
                com.apple.mediaservices.amskit.bindings.IMediaAccountVectorTask$Completable r0 = r3.$task
                boolean r1 = r4 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
                if (r1 == 0) goto L7d
                com.apple.mediaservices.amskit.bindings.Expected$Success r4 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r4
                java.lang.Object r4 = r4.getValue()
                java.util.List r4 = (java.util.List) r4
                com.apple.mediaservices.amskit.bindings.IMediaAccountVector r0 = new com.apple.mediaservices.amskit.bindings.IMediaAccountVector
                r0.<init>()
                java.util.Iterator r4 = r4.iterator()
            L40:
                boolean r1 = r4.hasNext()
                if (r1 == 0) goto L70
                java.lang.Object r1 = r4.next()
                com.apple.mediaservices.amskit.accounts.MediaAccount r1 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r1
                com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r2 = r1.getInternal$AMSKit_fullRelease()
                boolean r2 = r2.getIsLocal()
                if (r2 == 0) goto L62
                com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r2 = r1.getInternal$AMSKit_fullRelease()
                com.apple.mediaservices.amskit.bindings.StringVector r2 = r2.getActiveClients()
                boolean r2 = r2.empty()
            L62:
                com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor$Companion r2 = com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor.Companion
                com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1 = r1.getInternal$AMSKit_fullRelease()
                com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptorUptr r1 = r1.clone()
                r2.addToVector(r0, r1)
                goto L40
            L70:
                com.apple.mediaservices.amskit.bindings.IMediaAccountVectorTask$Completable r3 = r3.$task
                com.apple.mediaservices.amskit.bindings.ExpectedIMediaAccountVector r4 = new com.apple.mediaservices.amskit.bindings.ExpectedIMediaAccountVector
                r4.<init>(r0)
                r3.complete(r4)
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
            L7d:
                boolean r3 = r4 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
                if (r3 == 0) goto L98
                com.apple.mediaservices.amskit.bindings.Expected$Failure r4 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r4
                com.apple.mediaservices.amskit.AMSException r3 = r4.getException()
                com.apple.mediaservices.amskit.bindings.ExpectedIMediaAccountVector r4 = new com.apple.mediaservices.amskit.bindings.ExpectedIMediaAccountVector
                com.apple.mediaservices.amskit.bindings.Error$Companion r1 = com.apple.mediaservices.amskit.bindings.Error.Companion
                com.apple.mediaservices.amskit.bindings.Error r3 = r1.exceptionToError(r3)
                r4.<init>(r3)
                r0.complete(r4)
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
            L98:
                ai.n r3 = new ai.n
                r3.<init>()
                throw r3
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$handleMediaAccount$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$handleMediaAccount$1", f = "ObservableAccountProviderAdaptor.kt", l = {188}, m = "invokeSuspend")
    public static final class C42361 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ p308oi.l<kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.MediaAccount>>, java.lang.Object> $cb;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask.Completable $task;
        private /* synthetic */ java.lang.Object L$0;
        int label;

        public C42361(p308oi.l<? super kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.MediaAccount>>, ? extends java.lang.Object> r1, com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask.Completable r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor.C42361> r3) {
                r0 = this;
                r0.$cb = r1
                r0.$task = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$handleMediaAccount$1 r0 = new com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$handleMediaAccount$1
                oi.l<kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.MediaAccount>>, java.lang.Object> r1 = r2.$cb
                com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask$Completable r2 = r2.$task
                r0.<init>(r1, r2, r4)
                r0.L$0 = r3
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$handleMediaAccount$1 r0 = (com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor.C42361) r0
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
                java.lang.Object r0 = r3.L$0
                Nj.G r0 = (Nj.G) r0
                p020ai.r.b(r4)
                goto L2d
            L11:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L19:
                p020ai.r.b(r4)
                java.lang.Object r4 = r3.L$0
                Nj.G r4 = (Nj.G) r4
                oi.l<kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.MediaAccount>>, java.lang.Object> r1 = r3.$cb
                r3.L$0 = r4
                r3.label = r2
                java.lang.Object r4 = r1.invoke(r3)
                if (r4 != r0) goto L2d
                return r0
            L2d:
                com.apple.mediaservices.amskit.bindings.Expected r4 = (com.apple.mediaservices.amskit.bindings.Expected) r4
                com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask$Completable r0 = r3.$task
                boolean r1 = r4 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
                if (r1 == 0) goto L77
                com.apple.mediaservices.amskit.bindings.Expected$Success r4 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r4
                java.lang.Object r4 = r4.getValue()
                com.apple.mediaservices.amskit.accounts.MediaAccount r4 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r4
                if (r4 != 0) goto L4c
                com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask$Completable r3 = r3.$task
                com.apple.mediaservices.amskit.bindings.ExpectedMediaAccountAdaptorUptr r4 = new com.apple.mediaservices.amskit.bindings.ExpectedMediaAccountAdaptorUptr
                r4.<init>()
                r3.complete(r4)
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
            L4c:
                com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r0 = r4.getInternal$AMSKit_fullRelease()
                boolean r0 = r0.getIsLocal()
                if (r0 == 0) goto L62
                com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r0 = r4.getInternal$AMSKit_fullRelease()
                com.apple.mediaservices.amskit.bindings.StringVector r0 = r0.getActiveClients()
                boolean r0 = r0.empty()
            L62:
                com.apple.mediaservices.amskit.bindings.ExpectedMediaAccountAdaptorUptr r0 = new com.apple.mediaservices.amskit.bindings.ExpectedMediaAccountAdaptorUptr
                com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r4 = r4.getInternal$AMSKit_fullRelease()
                com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptorUptr r4 = r4.clone()
                r0.<init>(r4)
                com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask$Completable r3 = r3.$task
                r3.complete(r0)
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
            L77:
                boolean r3 = r4 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
                if (r3 == 0) goto L92
                com.apple.mediaservices.amskit.bindings.Expected$Failure r4 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r4
                com.apple.mediaservices.amskit.AMSException r3 = r4.getException()
                com.apple.mediaservices.amskit.bindings.ExpectedMediaAccountAdaptorUptr r4 = new com.apple.mediaservices.amskit.bindings.ExpectedMediaAccountAdaptorUptr
                com.apple.mediaservices.amskit.bindings.Error$Companion r1 = com.apple.mediaservices.amskit.bindings.Error.Companion
                com.apple.mediaservices.amskit.bindings.Error r3 = r1.exceptionToError(r3)
                r4.<init>(r3)
                r0.complete(r4)
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
            L92:
                ai.n r3 = new ai.n
                r3.<init>()
                throw r3
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$removeAccount$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$removeAccount$1", f = "ObservableAccountProviderAdaptor.kt", l = {145}, m = "invokeSuspend")
    public static final class C42371 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor $iMediaAccount;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.UnitTask.Completable $task;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor this$0;

        public C42371(com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor r1, com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r2, com.apple.mediaservices.amskit.bindings.UnitTask.Completable r3, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor.C42371> r4) {
                r0 = this;
                r0.this$0 = r1
                r0.$iMediaAccount = r2
                r0.$task = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$removeAccount$1 r3 = new com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$removeAccount$1
                com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor r0 = r2.this$0
                com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1 = r2.$iMediaAccount
                com.apple.mediaservices.amskit.bindings.UnitTask$Completable r2 = r2.$task
                r3.<init>(r0, r1, r2, r4)
                return r3
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$removeAccount$1 r0 = (com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor.C42371) r0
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
                com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor r5 = r4.this$0
                com.apple.mediaservices.amskit.accounts.IAccountProvider r5 = com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor.access$getAccountProvider$p(r5)
                com.apple.mediaservices.amskit.accounts.MediaAccount r1 = new com.apple.mediaservices.amskit.accounts.MediaAccount
                com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r3 = r4.$iMediaAccount
                r1.<init>(r3)
                r4.label = r2
                java.lang.Object r5 = r5.removeAccount(r1, r4)
                if (r5 != r0) goto L2e
                return r0
            L2e:
                com.apple.mediaservices.amskit.bindings.Expected r5 = (com.apple.mediaservices.amskit.bindings.Expected) r5
                com.apple.mediaservices.amskit.bindings.UnitTask$Completable r0 = r4.$task
                boolean r1 = r5 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
                if (r1 == 0) goto L48
                com.apple.mediaservices.amskit.bindings.Expected$Success r5 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r5
                r5.getValue()
                com.apple.mediaservices.amskit.bindings.UnitTask$Completable r4 = r4.$task
                com.apple.mediaservices.amskit.bindings.ExpectedUnit r5 = new com.apple.mediaservices.amskit.bindings.ExpectedUnit
                r5.<init>()
                r4.complete(r5)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
            L48:
                boolean r4 = r5 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
                if (r4 == 0) goto L63
                com.apple.mediaservices.amskit.bindings.Expected$Failure r5 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r5
                com.apple.mediaservices.amskit.AMSException r4 = r5.getException()
                com.apple.mediaservices.amskit.bindings.ExpectedUnit r5 = new com.apple.mediaservices.amskit.bindings.ExpectedUnit
                com.apple.mediaservices.amskit.bindings.Error$Companion r1 = com.apple.mediaservices.amskit.bindings.Error.Companion
                com.apple.mediaservices.amskit.bindings.Error r4 = r1.exceptionToError(r4)
                r5.<init>(r4)
                r0.complete(r5)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
            L63:
                ai.n r4 = new ai.n
                r4.<init>()
                throw r4
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$saveAccount$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$saveAccount$1", f = "ObservableAccountProviderAdaptor.kt", l = {170}, m = "invokeSuspend")
    public static final class C42381 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor $iMediaAccount;
        final /* synthetic */ byte $option;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.UnitTask.Completable $task;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor this$0;

        /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$saveAccount$1$EntriesMappings */
        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class EntriesMappings {
            public static final /* synthetic */ p169hi.a<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountSaveOption> entries$0 = null;

            static {
                    com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountSaveOption[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountSaveOption.values()
                    hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                    com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor.C42381.EntriesMappings.entries$0 = r0
                    return
            }
        }

        /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$saveAccount$1$WhenMappings */
        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

            static {
                    com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountSaveOption[] r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountSaveOption.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountSaveOption r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountSaveOption.Update     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountSaveOption r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountSaveOption.Create     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor.C42381.WhenMappings.$EnumSwitchMapping$0 = r0
                    return
            }
        }

        public C42381(com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor r1, com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r2, com.apple.mediaservices.amskit.bindings.UnitTask.Completable r3, byte r4, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor.C42381> r5) {
                r0 = this;
                r0.this$0 = r1
                r0.$iMediaAccount = r2
                r0.$task = r3
                r0.$option = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$saveAccount$1 r0 = new com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$saveAccount$1
                com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor r1 = r6.this$0
                com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r2 = r6.$iMediaAccount
                com.apple.mediaservices.amskit.bindings.UnitTask$Completable r3 = r6.$task
                byte r4 = r6.$option
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$saveAccount$1 r0 = (com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor.C42381) r0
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
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L5e
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                hi.a<com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountSaveOption> r6 = com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor.C42381.EntriesMappings.entries$0
                byte r1 = r5.$option
                java.util.Iterator r6 = r6.iterator()
            L20:
                boolean r3 = r6.hasNext()
                if (r3 == 0) goto L99
                java.lang.Object r3 = r6.next()
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountSaveOption r3 = (com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountSaveOption) r3
                byte r4 = r3.value
                if (r4 != r1) goto L20
                int[] r6 = com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor.C42381.WhenMappings.$EnumSwitchMapping$0
                int r1 = r3.ordinal()
                r6 = r6[r1]
                if (r6 == r2) goto L46
                r1 = 2
                if (r6 != r1) goto L40
                com.apple.mediaservices.amskit.accounts.IAccountProvider$AccountSaveOption r6 = com.apple.mediaservices.amskit.accounts.IAccountProvider.AccountSaveOption.Create
                goto L48
            L40:
                ai.n r5 = new ai.n
                r5.<init>()
                throw r5
            L46:
                com.apple.mediaservices.amskit.accounts.IAccountProvider$AccountSaveOption r6 = com.apple.mediaservices.amskit.accounts.IAccountProvider.AccountSaveOption.Update
            L48:
                com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor r1 = r5.this$0
                com.apple.mediaservices.amskit.accounts.IAccountProvider r1 = com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor.access$getAccountProvider$p(r1)
                com.apple.mediaservices.amskit.accounts.MediaAccount r3 = new com.apple.mediaservices.amskit.accounts.MediaAccount
                com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r4 = r5.$iMediaAccount
                r3.<init>(r4)
                r5.label = r2
                java.lang.Object r6 = r1.saveAccount(r3, r6, r5)
                if (r6 != r0) goto L5e
                return r0
            L5e:
                com.apple.mediaservices.amskit.bindings.Expected r6 = (com.apple.mediaservices.amskit.bindings.Expected) r6
                com.apple.mediaservices.amskit.bindings.UnitTask$Completable r0 = r5.$task
                boolean r1 = r6 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
                if (r1 == 0) goto L78
                com.apple.mediaservices.amskit.bindings.Expected$Success r6 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r6
                r6.getValue()
                com.apple.mediaservices.amskit.bindings.UnitTask$Completable r5 = r5.$task
                com.apple.mediaservices.amskit.bindings.ExpectedUnit r6 = new com.apple.mediaservices.amskit.bindings.ExpectedUnit
                r6.<init>()
                r5.complete(r6)
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
            L78:
                boolean r5 = r6 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
                if (r5 == 0) goto L93
                com.apple.mediaservices.amskit.bindings.Expected$Failure r6 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r6
                com.apple.mediaservices.amskit.AMSException r5 = r6.getException()
                com.apple.mediaservices.amskit.bindings.ExpectedUnit r6 = new com.apple.mediaservices.amskit.bindings.ExpectedUnit
                com.apple.mediaservices.amskit.bindings.Error$Companion r1 = com.apple.mediaservices.amskit.bindings.Error.Companion
                com.apple.mediaservices.amskit.bindings.Error r5 = r1.exceptionToError(r5)
                r6.<init>(r5)
                r0.complete(r6)
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
            L93:
                ai.n r5 = new ai.n
                r5.<init>()
                throw r5
            L99:
                java.util.NoSuchElementException r5 = new java.util.NoSuchElementException
                java.lang.String r6 = "Collection contains no element matching the predicate."
                r5.<init>(r6)
                throw r5
        }
    }

    public ObservableAccountProviderAdaptor(Nj.G r2, com.apple.mediaservices.amskit.accounts.IAccountProvider r3, com.apple.mediaservices.amskit.accounts.AccountChangedSubject r4) {
            r1 = this;
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "accountProvider"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "accountChangedSubject"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.mediaservices.amskit.bindings.accounts.AccountChangedSubjectImpl r0 = r4.getAccountChangedSubjectImpl$AMSKit_fullRelease()
            r1.<init>(r0)
            r1.scope = r2
            r1.accountProvider = r3
            r1.accountChangedSubject = r4
            return
    }

    public static final /* synthetic */ com.apple.mediaservices.amskit.accounts.IAccountProvider access$getAccountProvider$p(com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor r0) {
            com.apple.mediaservices.amskit.accounts.IAccountProvider r0 = r0.accountProvider
            return r0
    }

    public static final /* synthetic */ Nj.G access$getScope$p(com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor r0) {
            Nj.G r0 = r0.scope
            return r0
    }

    private final com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask handleMediaAccount(p308oi.l<? super kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.MediaAccount>>, ? extends java.lang.Object> r4) {
            r3 = this;
            com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask$Completable r0 = com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask.Completable.make()
            Nj.G r3 = r3.scope
            kotlin.jvm.internal.l.d(r0)
            com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$handleMediaAccount$1 r1 = new com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$handleMediaAccount$1
            r2 = 0
            r1.<init>(r4, r0, r2)
            com.apple.mediaservices.amskit.bindings.TaskKt.launchCatching(r3, r0, r1)
            com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask r3 = r0.takeTask()
            java.lang.String r4 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            return r3
    }

    @Override // com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl
    public com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask getActiveMediaAccount(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "clientIdentifier"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getActiveMediaAccount$1 r0 = new com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getActiveMediaAccount$1
            r1 = 0
            r0.<init>(r2, r3, r1)
            com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask r2 = r2.handleMediaAccount(r0)
            return r2
    }

    @Override // com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl
    public com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask getActiveOrLocalMediaAccount(java.lang.String r5) {
            r4 = this;
            java.lang.String r0 = "clientIdentifier"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask$Completable r0 = com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask.Completable.make()
            Nj.G r1 = r4.scope
            kotlin.jvm.internal.l.d(r0)
            com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getActiveOrLocalMediaAccount$1 r2 = new com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getActiveOrLocalMediaAccount$1
            r3 = 0
            r2.<init>(r4, r5, r0, r3)
            com.apple.mediaservices.amskit.bindings.TaskKt.launchCatching(r1, r0, r2)
            com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask r4 = r0.takeTask()
            java.lang.String r5 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            return r4
    }

    @Override // com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl
    public com.apple.mediaservices.amskit.bindings.HTTPCookieProviderImplTask getCookieProvider(com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r5) {
            r4 = this;
            java.lang.String r0 = "account"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.mediaservices.amskit.bindings.HTTPCookieProviderImplTask$Completable r0 = com.apple.mediaservices.amskit.bindings.HTTPCookieProviderImplTask.Completable.make()
            Nj.G r1 = r4.scope
            kotlin.jvm.internal.l.d(r0)
            com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getCookieProvider$1 r2 = new com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getCookieProvider$1
            r3 = 0
            r2.<init>(r4, r5, r0, r3)
            com.apple.mediaservices.amskit.bindings.TaskKt.launchCatching(r1, r0, r2)
            com.apple.mediaservices.amskit.bindings.HTTPCookieProviderImplTask r4 = r0.takeTask()
            java.lang.String r5 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            return r4
    }

    @Override // com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl
    public com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask getLocalMediaAccount(java.lang.String r5) {
            r4 = this;
            java.lang.String r0 = "clientIdentifier"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask$Completable r0 = com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask.Completable.make()
            Nj.G r1 = r4.scope
            kotlin.jvm.internal.l.d(r0)
            com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getLocalMediaAccount$1 r2 = new com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getLocalMediaAccount$1
            r3 = 0
            r2.<init>(r4, r5, r0, r3)
            com.apple.mediaservices.amskit.bindings.TaskKt.launchCatching(r1, r0, r2)
            com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask r4 = r0.takeTask()
            java.lang.String r5 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            return r4
    }

    @Override // com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl
    public com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask getMediaAccount(com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r3) {
            r2 = this;
            java.lang.String r0 = "identity"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getMediaAccount$1 r0 = new com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getMediaAccount$1
            r1 = 0
            r0.<init>(r2, r3, r1)
            com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask r2 = r2.handleMediaAccount(r0)
            return r2
    }

    @Override // com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl
    public com.apple.mediaservices.amskit.bindings.IMediaAccountVectorTask getMediaAccounts() {
            r4 = this;
            com.apple.mediaservices.amskit.bindings.IMediaAccountVectorTask$Completable r0 = com.apple.mediaservices.amskit.bindings.IMediaAccountVectorTask.Completable.make()
            Nj.G r1 = r4.scope
            kotlin.jvm.internal.l.d(r0)
            com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getMediaAccounts$1 r2 = new com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$getMediaAccounts$1
            r3 = 0
            r2.<init>(r4, r0, r3)
            com.apple.mediaservices.amskit.bindings.TaskKt.launchCatching(r1, r0, r2)
            com.apple.mediaservices.amskit.bindings.IMediaAccountVectorTask r4 = r0.takeTask()
            java.lang.String r0 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            return r4
    }

    @Override // com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl
    public com.apple.mediaservices.amskit.bindings.UnitTask removeAccount(com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r5) {
            r4 = this;
            java.lang.String r0 = "iMediaAccount"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.mediaservices.amskit.bindings.UnitTask$Completable r0 = com.apple.mediaservices.amskit.bindings.UnitTask.Completable.make()
            Nj.G r1 = r4.scope
            kotlin.jvm.internal.l.d(r0)
            com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$removeAccount$1 r2 = new com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$removeAccount$1
            r3 = 0
            r2.<init>(r4, r5, r0, r3)
            com.apple.mediaservices.amskit.bindings.TaskKt.launchCatching(r1, r0, r2)
            com.apple.mediaservices.amskit.bindings.UnitTask r4 = r0.takeTask()
            java.lang.String r5 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            return r4
    }

    @Override // com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl
    public com.apple.mediaservices.amskit.bindings.UnitTask saveAccount(com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r8, byte r9) {
            r7 = this;
            java.lang.String r0 = "iMediaAccount"
            kotlin.jvm.internal.l.g(r8, r0)
            com.apple.mediaservices.amskit.bindings.UnitTask$Completable r4 = com.apple.mediaservices.amskit.bindings.UnitTask.Completable.make()
            Nj.G r0 = r7.scope
            kotlin.jvm.internal.l.d(r4)
            com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$saveAccount$1 r1 = new com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor$saveAccount$1
            r6 = 0
            r2 = r7
            r3 = r8
            r5 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            com.apple.mediaservices.amskit.bindings.TaskKt.launchCatching(r0, r4, r1)
            com.apple.mediaservices.amskit.bindings.UnitTask r7 = r4.takeTask()
            java.lang.String r8 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r7, r8)
            return r7
    }
}
