package com.apple.mediaservices.amskit.bindings.accounts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor;", "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderImpl;", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;", "cookieProvider", "<init>", "(LNj/G;Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;)V", "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;", "cookie", "Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "addCookieVirtual", "(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;", "cookies", "addCookiesVirtual", "(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "clearVirtual", "()Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "Lcom/apple/mediaservices/amskit/bindings/HTTPCookieVectorTask;", "getCookiesVirtual", "()Lcom/apple/mediaservices/amskit/bindings/HTTPCookieVectorTask;", "LNj/G;", "Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HTTPCookieProviderAdaptor extends com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderImpl {
    private final com.apple.mediaservices.amskit.accounts.ICookieProvider cookieProvider;
    private final Nj.G scope;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$addCookieVirtual$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$addCookieVirtual$1", f = "HTTPCookieProviderAdaptor.kt", l = {22}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImpl $cookie;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.UnitTask.Completable $task;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor r1, com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImpl r2, com.apple.mediaservices.amskit.bindings.UnitTask.Completable r3, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor.AnonymousClass1> r4) {
                r0 = this;
                r0.this$0 = r1
                r0.$cookie = r2
                r0.$task = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$addCookieVirtual$1 r3 = new com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$addCookieVirtual$1
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor r0 = r2.this$0
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImpl r1 = r2.$cookie
                com.apple.mediaservices.amskit.bindings.UnitTask$Completable r2 = r2.$task
                r3.<init>(r0, r1, r2, r4)
                return r3
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$addCookieVirtual$1 r0 = (com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor.AnonymousClass1) r0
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
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor r4 = r3.this$0
                com.apple.mediaservices.amskit.accounts.ICookieProvider r4 = com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor.access$getCookieProvider$p(r4)
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImpl r1 = r3.$cookie
                com.apple.mediaservices.amskit.accounts.Cookie r1 = com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImplKt.toJavaCookie(r1)
                r3.label = r2
                java.lang.Object r4 = r4.addCookie(r1, r3)
                if (r4 != r0) goto L2d
                return r0
            L2d:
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

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$addCookiesVirtual$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$addCookiesVirtual$1", f = "HTTPCookieProviderAdaptor.kt", l = {34}, m = "invokeSuspend")
    public static final class C42281 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector $cookies;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.UnitTask.Completable $task;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor this$0;

        public C42281(com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector r1, com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor r2, com.apple.mediaservices.amskit.bindings.UnitTask.Completable r3, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor.C42281> r4) {
                r0 = this;
                r0.$cookies = r1
                r0.this$0 = r2
                r0.$task = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amskit.accounts.Cookie c(com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImpl r0) {
                com.apple.mediaservices.amskit.accounts.Cookie r0 = invokeSuspend$lambda$0(r0)
                return r0
        }

        private static final com.apple.mediaservices.amskit.accounts.Cookie invokeSuspend$lambda$0(com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImpl r0) {
                com.apple.mediaservices.amskit.accounts.Cookie r0 = com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImplKt.toJavaCookie(r0)
                return r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$addCookiesVirtual$1 r3 = new com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$addCookiesVirtual$1
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector r0 = r2.$cookies
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor r1 = r2.this$0
                com.apple.mediaservices.amskit.bindings.UnitTask$Completable r2 = r2.$task
                r3.<init>(r0, r1, r2, r4)
                return r3
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$addCookiesVirtual$1 r0 = (com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor.C42281) r0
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
                goto L3a
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector r4 = r3.$cookies
                Fj.i r4 = r4.asSequence()
                com.apple.mediaservices.amskit.bindings.accounts.a r1 = new com.apple.mediaservices.amskit.bindings.accounts.a
                r1.<init>()
                Fj.x r4 = Fj.t.H(r4, r1)
                java.util.List r4 = Fj.t.M(r4)
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor r1 = r3.this$0
                com.apple.mediaservices.amskit.accounts.ICookieProvider r1 = com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor.access$getCookieProvider$p(r1)
                r3.label = r2
                java.lang.Object r4 = r1.addCookies(r4, r3)
                if (r4 != r0) goto L3a
                return r0
            L3a:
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

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$clearVirtual$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$clearVirtual$1", f = "HTTPCookieProviderAdaptor.kt", l = {45}, m = "invokeSuspend")
    public static final class C42291 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.UnitTask.Completable $task;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor this$0;

        public C42291(com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor r1, com.apple.mediaservices.amskit.bindings.UnitTask.Completable r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor.C42291> r3) {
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
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$clearVirtual$1 r2 = new com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$clearVirtual$1
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor r0 = r1.this$0
                com.apple.mediaservices.amskit.bindings.UnitTask$Completable r1 = r1.$task
                r2.<init>(r0, r1, r3)
                return r2
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$clearVirtual$1 r0 = (com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor.C42291) r0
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
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor r4 = r3.this$0
                com.apple.mediaservices.amskit.accounts.ICookieProvider r4 = com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor.access$getCookieProvider$p(r4)
                r3.label = r2
                java.lang.Object r4 = r4.clear(r3)
                if (r4 != r0) goto L27
                return r0
            L27:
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

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$getCookiesVirtual$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$getCookiesVirtual$1", f = "HTTPCookieProviderAdaptor.kt", l = {57}, m = "invokeSuspend")
    public static final class C42301 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.HTTPCookieVectorTask.Completable $task;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor this$0;

        public C42301(com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor r1, com.apple.mediaservices.amskit.bindings.HTTPCookieVectorTask.Completable r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor.C42301> r3) {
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
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$getCookiesVirtual$1 r2 = new com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$getCookiesVirtual$1
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor r0 = r1.this$0
                com.apple.mediaservices.amskit.bindings.HTTPCookieVectorTask$Completable r1 = r1.$task
                r2.<init>(r0, r1, r3)
                return r2
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$getCookiesVirtual$1 r0 = (com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor.C42301) r0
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
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor r4 = r3.this$0
                com.apple.mediaservices.amskit.accounts.ICookieProvider r4 = com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor.access$getCookieProvider$p(r4)
                r3.label = r2
                java.lang.Object r4 = r4.getCookies(r3)
                if (r4 != r0) goto L27
                return r0
            L27:
                com.apple.mediaservices.amskit.bindings.Expected r4 = (com.apple.mediaservices.amskit.bindings.Expected) r4
                com.apple.mediaservices.amskit.bindings.HTTPCookieVectorTask$Completable r0 = r3.$task
                boolean r1 = r4 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
                if (r1 == 0) goto L69
                com.apple.mediaservices.amskit.bindings.Expected$Success r4 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r4
                java.lang.Object r4 = r4.getValue()
                java.util.List r4 = (java.util.List) r4
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector r0 = new com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector
                r0.<init>()
                int r1 = r4.size()
                long r1 = (long) r1
                r0.reserve(r1)
                java.util.Iterator r4 = r4.iterator()
            L48:
                boolean r1 = r4.hasNext()
                if (r1 == 0) goto L5c
                java.lang.Object r1 = r4.next()
                com.apple.mediaservices.amskit.accounts.Cookie r1 = (com.apple.mediaservices.amskit.accounts.Cookie) r1
                com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImpl r1 = com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImplKt.toHTTPCookieImpl(r1)
                r0.emplaceBack(r1)
                goto L48
            L5c:
                com.apple.mediaservices.amskit.bindings.HTTPCookieVectorTask$Completable r3 = r3.$task
                com.apple.mediaservices.amskit.bindings.ExpectedHTTPCookieVector r4 = new com.apple.mediaservices.amskit.bindings.ExpectedHTTPCookieVector
                r4.<init>(r0)
                r3.complete(r4)
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
            L69:
                boolean r3 = r4 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
                if (r3 == 0) goto L84
                com.apple.mediaservices.amskit.bindings.Expected$Failure r4 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r4
                com.apple.mediaservices.amskit.AMSException r3 = r4.getException()
                com.apple.mediaservices.amskit.bindings.ExpectedHTTPCookieVector r4 = new com.apple.mediaservices.amskit.bindings.ExpectedHTTPCookieVector
                com.apple.mediaservices.amskit.bindings.Error$Companion r1 = com.apple.mediaservices.amskit.bindings.Error.Companion
                com.apple.mediaservices.amskit.bindings.Error r3 = r1.exceptionToError(r3)
                r4.<init>(r3)
                r0.complete(r4)
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
            L84:
                ai.n r3 = new ai.n
                r3.<init>()
                throw r3
        }
    }

    public HTTPCookieProviderAdaptor(Nj.G r2, com.apple.mediaservices.amskit.accounts.ICookieProvider r3) {
            r1 = this;
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "cookieProvider"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.scope = r2
            r1.cookieProvider = r3
            return
    }

    public static final /* synthetic */ com.apple.mediaservices.amskit.accounts.ICookieProvider access$getCookieProvider$p(com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor r0) {
            com.apple.mediaservices.amskit.accounts.ICookieProvider r0 = r0.cookieProvider
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderImpl
    public com.apple.mediaservices.amskit.bindings.UnitTask addCookieVirtual(com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImpl r5) {
            r4 = this;
            java.lang.String r0 = "cookie"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.mediaservices.amskit.bindings.UnitTask$Completable r0 = com.apple.mediaservices.amskit.bindings.UnitTask.Completable.make()
            Nj.G r1 = r4.scope
            kotlin.jvm.internal.l.d(r0)
            com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$addCookieVirtual$1 r2 = new com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$addCookieVirtual$1
            r3 = 0
            r2.<init>(r4, r5, r0, r3)
            com.apple.mediaservices.amskit.bindings.TaskKt.launchCatching(r1, r0, r2)
            com.apple.mediaservices.amskit.bindings.UnitTask r4 = r0.takeTask()
            java.lang.String r5 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            return r4
    }

    @Override // com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderImpl
    public com.apple.mediaservices.amskit.bindings.UnitTask addCookiesVirtual(com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector r5) {
            r4 = this;
            java.lang.String r0 = "cookies"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.mediaservices.amskit.bindings.UnitTask$Completable r0 = com.apple.mediaservices.amskit.bindings.UnitTask.Completable.make()
            Nj.G r1 = r4.scope
            kotlin.jvm.internal.l.d(r0)
            com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$addCookiesVirtual$1 r2 = new com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$addCookiesVirtual$1
            r3 = 0
            r2.<init>(r5, r4, r0, r3)
            com.apple.mediaservices.amskit.bindings.TaskKt.launchCatching(r1, r0, r2)
            com.apple.mediaservices.amskit.bindings.UnitTask r4 = r0.takeTask()
            java.lang.String r5 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            return r4
    }

    @Override // com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderImpl
    public com.apple.mediaservices.amskit.bindings.UnitTask clearVirtual() {
            r4 = this;
            com.apple.mediaservices.amskit.bindings.UnitTask$Completable r0 = com.apple.mediaservices.amskit.bindings.UnitTask.Completable.make()
            Nj.G r1 = r4.scope
            kotlin.jvm.internal.l.d(r0)
            com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$clearVirtual$1 r2 = new com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$clearVirtual$1
            r3 = 0
            r2.<init>(r4, r0, r3)
            com.apple.mediaservices.amskit.bindings.TaskKt.launchCatching(r1, r0, r2)
            com.apple.mediaservices.amskit.bindings.UnitTask r4 = r0.takeTask()
            java.lang.String r0 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            return r4
    }

    @Override // com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderImpl
    public com.apple.mediaservices.amskit.bindings.HTTPCookieVectorTask getCookiesVirtual() {
            r4 = this;
            com.apple.mediaservices.amskit.bindings.HTTPCookieVectorTask$Completable r0 = com.apple.mediaservices.amskit.bindings.HTTPCookieVectorTask.Completable.make()
            Nj.G r1 = r4.scope
            kotlin.jvm.internal.l.d(r0)
            com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$getCookiesVirtual$1 r2 = new com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$getCookiesVirtual$1
            r3 = 0
            r2.<init>(r4, r0, r3)
            com.apple.mediaservices.amskit.bindings.TaskKt.launchCatching(r1, r0, r2)
            com.apple.mediaservices.amskit.bindings.HTTPCookieVectorTask r4 = r0.takeTask()
            java.lang.String r0 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            return r4
    }
}
