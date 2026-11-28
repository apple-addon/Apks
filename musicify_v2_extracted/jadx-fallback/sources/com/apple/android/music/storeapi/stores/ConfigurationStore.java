package com.apple.android.music.storeapi.stores;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\r\u0010\u000bJ \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u00102\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0087@¢\u0006\u0004\b\u0011\u0010\u0012JS\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\u00152\u001c\b\u0002\u0010\u0019\u001a\u0016\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00172\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJK\u0010\u001c\u001a\u00020\u00062\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\u00152\u001c\b\u0002\u0010\u0019\u001a\u0016\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00172\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001eJ+\u0010 \u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\u0015H\u0007¢\u0006\u0004\b \u0010!J\r\u0010#\u001a\u00020\"¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\"¢\u0006\u0004\b%\u0010$J\u000f\u0010&\u001a\u00020\u0013H\u0007¢\u0006\u0004\b&\u0010'R\u001c\u0010)\u001a\n (*\u0004\u0018\u00010\"0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020\"8\u0002X\u0082D¢\u0006\u0006\n\u0004\b+\u0010*R\u0018\u0010,\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\t0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\t018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103¨\u00064"}, d2 = {"Lcom/apple/android/music/storeapi/stores/ConfigurationStore;", "", "<init>", "()V", "Lcom/apple/android/music/storeapi/model/Bag;", "bag", "", "processNewBag", "(Lcom/apple/android/music/storeapi/model/Bag;)V", "Lcom/apple/android/music/storeapi/model/BagConfig;", "tryToLoadFromCache", "()Lcom/apple/android/music/storeapi/model/BagConfig;", "reset", "lastBagConfig", "", "readFromCacheIfEmpty", "LQj/g;", "bagConfigFlow", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LNj/G;", "scope", "Lkotlin/Function1;", "onSuccess", "Lkotlin/Function2;", "", "onError", "", "timeout", "awaitBagConfigWithTimeout", "(LNj/G;Loi/l;Loi/p;J)V", "(Loi/l;Loi/p;J)V", "onNewBagConfig", "setBagConfigListener", "(LNj/G;Loi/l;)V", "", "storeFrontLanguageOrDefault", "()Ljava/lang/String;", "countryCodeOrDefault", "UNIT_TESTS_GET_SCOPE", "()LNj/G;", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "DEFAULT_COUNTRY_CODE", "storeConfiguration", "Lcom/apple/android/music/storeapi/model/BagConfig;", "LQj/i0;", "_configFlow", "LQj/i0;", "LQj/n0;", "configFlow", "LQj/n0;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConfigurationStore {
    private final java.lang.String DEFAULT_COUNTRY_CODE;
    private final java.lang.String TAG;
    private final Qj.i0<com.apple.android.music.storeapi.model.BagConfig> _configFlow;
    private final Qj.n0<com.apple.android.music.storeapi.model.BagConfig> configFlow;
    private com.apple.android.music.storeapi.model.BagConfig storeConfiguration;

    /* JADX INFO: renamed from: com.apple.android.music.storeapi.stores.ConfigurationStore$awaitBagConfigWithTimeout$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.storeapi.stores.ConfigurationStore$awaitBagConfigWithTimeout$2", f = "ConfigurationStore.kt", l = {155}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ p308oi.l<com.apple.android.music.storeapi.model.BagConfig, kotlin.Unit> $onSuccess;
        final /* synthetic */ long $timeout;
        private /* synthetic */ java.lang.Object L$0;
        int label;
        final /* synthetic */ com.apple.android.music.storeapi.stores.ConfigurationStore this$0;

        /* JADX INFO: renamed from: com.apple.android.music.storeapi.stores.ConfigurationStore$awaitBagConfigWithTimeout$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
        @p150gi.e(c = "com.apple.android.music.storeapi.stores.ConfigurationStore$awaitBagConfigWithTimeout$2$1", f = "ConfigurationStore.kt", l = {157, 157}, m = "invokeSuspend")
        public static final class AnonymousClass1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            final /* synthetic */ p308oi.l<com.apple.android.music.storeapi.model.BagConfig, kotlin.Unit> $onSuccess;
            int label;
            final /* synthetic */ com.apple.android.music.storeapi.stores.ConfigurationStore this$0;

            public AnonymousClass1(com.apple.android.music.storeapi.stores.ConfigurationStore r1, p308oi.l<? super com.apple.android.music.storeapi.model.BagConfig, kotlin.Unit> r2, kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.stores.ConfigurationStore.AnonymousClass2.AnonymousClass1> r3) {
                    r0 = this;
                    r0.this$0 = r1
                    r0.$onSuccess = r2
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    com.apple.android.music.storeapi.stores.ConfigurationStore$awaitBagConfigWithTimeout$2$1 r2 = new com.apple.android.music.storeapi.stores.ConfigurationStore$awaitBagConfigWithTimeout$2$1
                    com.apple.android.music.storeapi.stores.ConfigurationStore r0 = r1.this$0
                    oi.l<com.apple.android.music.storeapi.model.BagConfig, kotlin.Unit> r1 = r1.$onSuccess
                    r2.<init>(r0, r1, r3)
                    return r2
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.storeapi.stores.ConfigurationStore$awaitBagConfigWithTimeout$2$1 r0 = (com.apple.android.music.storeapi.stores.ConfigurationStore.AnonymousClass2.AnonymousClass1) r0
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
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1c
                    if (r1 == r3) goto L18
                    if (r1 != r2) goto L10
                    p020ai.r.b(r6)
                    goto L37
                L10:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L18:
                    p020ai.r.b(r6)
                    goto L2c
                L1c:
                    p020ai.r.b(r6)
                    com.apple.android.music.storeapi.stores.ConfigurationStore r6 = r5.this$0
                    r5.label = r3
                    r1 = 0
                    r4 = 0
                    java.lang.Object r6 = com.apple.android.music.storeapi.stores.ConfigurationStore.bagConfigFlow$default(r6, r1, r5, r3, r4)
                    if (r6 != r0) goto L2c
                    goto L36
                L2c:
                    Qj.g r6 = (Qj.InterfaceC1832g) r6
                    r5.label = r2
                    java.lang.Object r6 = com.apple.android.music.library3.Q0.v(r6, r5)
                    if (r6 != r0) goto L37
                L36:
                    return r0
                L37:
                    com.apple.android.music.storeapi.model.BagConfig r6 = (com.apple.android.music.storeapi.model.BagConfig) r6
                    com.apple.android.music.storeapi.stores.ConfigurationStore r0 = r5.this$0
                    com.apple.android.music.storeapi.stores.ConfigurationStore.access$getTAG$p(r0)
                    oi.l<com.apple.android.music.storeapi.model.BagConfig, kotlin.Unit> r5 = r5.$onSuccess
                    r5.invoke(r6)
                    kotlin.Unit r5 = kotlin.Unit.f62964a
                    return r5
            }
        }

        public AnonymousClass2(long r1, com.apple.android.music.storeapi.stores.ConfigurationStore r3, p308oi.l<? super com.apple.android.music.storeapi.model.BagConfig, kotlin.Unit> r4, kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.stores.ConfigurationStore.AnonymousClass2> r5) {
                r0 = this;
                r0.$timeout = r1
                r0.this$0 = r3
                r0.$onSuccess = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.android.music.storeapi.stores.ConfigurationStore$awaitBagConfigWithTimeout$2 r0 = new com.apple.android.music.storeapi.stores.ConfigurationStore$awaitBagConfigWithTimeout$2
                long r1 = r6.$timeout
                com.apple.android.music.storeapi.stores.ConfigurationStore r3 = r6.this$0
                oi.l<com.apple.android.music.storeapi.model.BagConfig, kotlin.Unit> r4 = r6.$onSuccess
                r5 = r8
                r0.<init>(r1, r3, r4, r5)
                r0.L$0 = r7
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.storeapi.stores.ConfigurationStore$awaitBagConfigWithTimeout$2 r0 = (com.apple.android.music.storeapi.stores.ConfigurationStore.AnonymousClass2) r0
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
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.label
                r2 = 1
                if (r1 == 0) goto L1b
                if (r1 != r2) goto L13
                java.lang.Object r0 = r9.L$0
                Nj.G r0 = (Nj.G) r0
                p020ai.r.b(r10)     // Catch: Nj.Q0 -> L11
                goto L55
            L11:
                r10 = move-exception
                goto L3d
            L13:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L1b:
                p020ai.r.b(r10)
                java.lang.Object r10 = r9.L$0
                Nj.G r10 = (Nj.G) r10
                long r3 = r9.$timeout     // Catch: Nj.Q0 -> L39
                com.apple.android.music.storeapi.stores.ConfigurationStore$awaitBagConfigWithTimeout$2$1 r1 = new com.apple.android.music.storeapi.stores.ConfigurationStore$awaitBagConfigWithTimeout$2$1     // Catch: Nj.Q0 -> L39
                com.apple.android.music.storeapi.stores.ConfigurationStore r5 = r9.this$0     // Catch: Nj.Q0 -> L39
                oi.l<com.apple.android.music.storeapi.model.BagConfig, kotlin.Unit> r6 = r9.$onSuccess     // Catch: Nj.Q0 -> L39
                r7 = 0
                r1.<init>(r5, r6, r7)     // Catch: Nj.Q0 -> L39
                r9.L$0 = r10     // Catch: Nj.Q0 -> L39
                r9.label = r2     // Catch: Nj.Q0 -> L39
                java.lang.Object r9 = Nj.S0.b(r3, r1, r9)     // Catch: Nj.Q0 -> L39
                if (r9 != r0) goto L55
                return r0
            L39:
                r0 = move-exception
                r8 = r0
                r0 = r10
                r10 = r8
            L3d:
                long r1 = r9.$timeout
                java.lang.StringBuilder r9 = new java.lang.StringBuilder
                java.lang.String r3 = "awaitStoreConfiguration(): Waiting for a new store config from StoreApi did not complete within the timeout ("
                r9.<init>(r3)
                r9.append(r1)
                java.lang.String r1 = " ms)"
                r9.append(r1)
                java.lang.String r9 = r9.toString()
                Nj.H.c(r0, r9, r10)
            L55:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.storeapi.stores.ConfigurationStore$bagConfigFlow$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.storeapi.stores.ConfigurationStore", f = "ConfigurationStore.kt", l = {115}, m = "bagConfigFlow")
    public static final class AnonymousClass1 extends p150gi.c {
        java.lang.Object L$0;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.storeapi.stores.ConfigurationStore this$0;

        public AnonymousClass1(com.apple.android.music.storeapi.stores.ConfigurationStore r1, kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.stores.ConfigurationStore.AnonymousClass1> r2) {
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
                com.apple.android.music.storeapi.stores.ConfigurationStore r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.bagConfigFlow(r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.storeapi.stores.ConfigurationStore$setBagConfigListener$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.storeapi.stores.ConfigurationStore$setBagConfigListener$1", f = "ConfigurationStore.kt", l = {208, 208}, m = "invokeSuspend")
    public static final class C40811 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ p308oi.l<com.apple.android.music.storeapi.model.BagConfig, kotlin.Unit> $onNewBagConfig;
        int label;


        public C40811(p308oi.l<? super com.apple.android.music.storeapi.model.BagConfig, kotlin.Unit> r1, kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.stores.ConfigurationStore.C40811> r2) {
                r0 = this;
                r0.$onNewBagConfig = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.storeapi.stores.ConfigurationStore$setBagConfigListener$1 r1 = new com.apple.android.music.storeapi.stores.ConfigurationStore$setBagConfigListener$1
                oi.l<com.apple.android.music.storeapi.model.BagConfig, kotlin.Unit> r0 = r0.$onNewBagConfig
                r1.<init>(r0, r2)
                return r1
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.storeapi.stores.ConfigurationStore$setBagConfigListener$1 r0 = (com.apple.android.music.storeapi.stores.ConfigurationStore.C40811) r0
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
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r6)
                goto L44
            L10:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L18:
                p020ai.r.b(r6)
                goto L32
            L1c:
                p020ai.r.b(r6)
                lb.b r6 = D1.v.e()
                com.apple.android.music.storeapi.stores.ConfigurationStore r6 = r6.d()
                r5.label = r3
                r1 = 0
                r4 = 0
                java.lang.Object r6 = com.apple.android.music.storeapi.stores.ConfigurationStore.bagConfigFlow$default(r6, r1, r5, r3, r4)
                if (r6 != r0) goto L32
                goto L43
            L32:
                Qj.g r6 = (Qj.InterfaceC1832g) r6
                com.apple.android.music.storeapi.stores.ConfigurationStore$setBagConfigListener$1$1 r1 = new com.apple.android.music.storeapi.stores.ConfigurationStore$setBagConfigListener$1$1
                oi.l<com.apple.android.music.storeapi.model.BagConfig, kotlin.Unit> r3 = r5.$onNewBagConfig
                r1.<init>(r3)
                r5.label = r2
                java.lang.Object r5 = r6.collect(r1, r5)
                if (r5 != r0) goto L44
            L43:
                return r0
            L44:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    public ConfigurationStore() {
            r3 = this;
            r3.<init>()
            java.lang.String r0 = "ConfigurationStore"
            r3.TAG = r0
            java.lang.String r0 = "us"
            r3.DEFAULT_COUNTRY_CODE = r0
            Pj.a r0 = Pj.a.DROP_OLDEST
            r1 = 1
            r2 = 0
            Qj.o0 r0 = Qj.q0.a(r1, r2, r0)
            r3._configFlow = r0
            r3.configFlow = r0
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.a r1 = new com.apple.android.music.storeapi.stores.a
            r1.<init>(r3, r2)
            jb.j r3 = r0.f64294a
            r3.getClass()
            java.util.ArrayList r3 = r3.f61055d
            r3.add(r1)
            return
    }

    private static final kotlin.Unit _init_$lambda$0(com.apple.android.music.storeapi.stores.ConfigurationStore r0, com.apple.android.music.storeapi.model.Bag r1, android.content.Context r2) {
            java.lang.String r2 = "bag"
            kotlin.jvm.internal.l.g(r1, r2)
            java.lang.String r2 = r0.TAG
            r0.processNewBag(r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static /* synthetic */ kotlin.Unit a(com.apple.android.music.storeapi.stores.ConfigurationStore r0, p308oi.p r1, Nj.G r2, java.lang.Throwable r3) {
            kotlin.Unit r0 = awaitBagConfigWithTimeout$lambda$2(r0, r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$p(com.apple.android.music.storeapi.stores.ConfigurationStore r0) {
            java.lang.String r0 = r0.TAG
            return r0
    }

    public static /* synthetic */ void awaitBagConfigWithTimeout$default(com.apple.android.music.storeapi.stores.ConfigurationStore r6, Nj.G r7, p308oi.l r8, p308oi.p r9, long r10, int r12, java.lang.Object r13) {
            r13 = r12 & 4
            if (r13 == 0) goto L5
            r9 = 0
        L5:
            r3 = r9
            r9 = r12 & 8
            if (r9 == 0) goto Lc
            r10 = 5000(0x1388, double:2.4703E-320)
        Lc:
            r0 = r6
            r1 = r7
            r2 = r8
            r4 = r10
            r0.awaitBagConfigWithTimeout(r1, r2, r3, r4)
            return
    }

    public static /* synthetic */ void awaitBagConfigWithTimeout$default(com.apple.android.music.storeapi.stores.ConfigurationStore r0, p308oi.l r1, p308oi.p r2, long r3, int r5, java.lang.Object r6) {
            r6 = r5 & 2
            if (r6 == 0) goto L5
            r2 = 0
        L5:
            r5 = r5 & 4
            if (r5 == 0) goto Lb
            r3 = 5000(0x1388, double:2.4703E-320)
        Lb:
            r0.awaitBagConfigWithTimeout(r1, r2, r3)
            return
    }

    private static final kotlin.Unit awaitBagConfigWithTimeout$lambda$2(com.apple.android.music.storeapi.stores.ConfigurationStore r0, p308oi.p r1, Nj.G r2, java.lang.Throwable r3) {
            if (r3 != 0) goto L5
            java.lang.String r0 = r0.TAG
            goto Lc
        L5:
            java.lang.String r0 = r0.TAG
            if (r1 == 0) goto Lc
            r1.invoke(r3, r2)
        Lc:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static /* synthetic */ kotlin.Unit b(com.apple.android.music.storeapi.stores.ConfigurationStore r0, com.apple.android.music.storeapi.model.Bag r1, android.content.Context r2) {
            kotlin.Unit r0 = _init_$lambda$0(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ java.lang.Object bagConfigFlow$default(com.apple.android.music.storeapi.stores.ConfigurationStore r0, boolean r1, kotlin.coroutines.Continuation r2, int r3, java.lang.Object r4) {
            r4 = 1
            r3 = r3 & r4
            if (r3 == 0) goto L5
            r1 = r4
        L5:
            java.lang.Object r0 = r0.bagConfigFlow(r1, r2)
            return r0
    }

    private final void processNewBag(com.apple.android.music.storeapi.model.Bag r9) {
            r8 = this;
            java.util.Objects.toString(r9)
            com.apple.android.music.storeapi.model.BagConfig r0 = new com.apple.android.music.storeapi.model.BagConfig
            r0.<init>(r9)
            r8.storeConfiguration = r0
            lb.a r9 = Oc.c.h()
            java.io.File r9 = r9.i()
            java.lang.Class<com.apple.android.music.storeapi.model.BagConfig> r1 = com.apple.android.music.storeapi.model.BagConfig.class
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            vi.d r1 = r2.b(r1)
            java.lang.String r1 = r1.i()
            if (r1 != 0) goto L22
            java.lang.String r1 = "unknown"
        L22:
            java.lang.String r2 = ".json"
            java.lang.String r1 = r1.concat(r2)
            java.io.File r2 = new java.io.File
            r2.<init>(r9, r1)
            java.io.File r3 = new java.io.File
            java.lang.String r4 = ".tmp"
            java.lang.String r4 = A.c.d(r1, r4)
            r3.<init>(r9, r4)
            java.io.File r4 = new java.io.File
            java.lang.String r5 = ".bak"
            java.lang.String r1 = A.c.d(r1, r5)
            r4.<init>(r9, r1)
            jb.n r9 = p203jb.n.f61073a
            r9.getClass()
            r2.getAbsolutePath()
            java.lang.Class<com.apple.android.music.storeapi.model.BagConfig> r9 = com.apple.android.music.storeapi.model.BagConfig.class
            monitor-enter(r9)
            com.google.gson.Gson r1 = p203jb.n.c()     // Catch: java.lang.Throwable -> Lbc
            java.lang.Class<com.apple.android.music.storeapi.model.BagConfig> r5 = com.apple.android.music.storeapi.model.BagConfig.class
            java.lang.String r1 = r1.toJson(r0, r5)     // Catch: java.lang.Throwable -> Lbc
            java.io.FileOutputStream r5 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> Lc5
            r5.<init>(r3)     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> Lc5
            kotlin.jvm.internal.l.d(r1)     // Catch: java.lang.Throwable -> Lbe
            java.nio.charset.Charset r6 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r7 = "UTF_8"
            kotlin.jvm.internal.l.f(r6, r7)     // Catch: java.lang.Throwable -> Lbe
            byte[] r1 = r1.getBytes(r6)     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r6 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r1, r6)     // Catch: java.lang.Throwable -> Lbe
            r5.write(r1)     // Catch: java.lang.Throwable -> Lbe
            java.io.FileDescriptor r1 = r5.getFD()     // Catch: java.lang.Throwable -> Lbe
            r1.sync()     // Catch: java.lang.Throwable -> Lbe
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lbe
            r5.close()     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> Lc5
            boolean r1 = r2.exists()     // Catch: java.lang.Throwable -> L8f
            if (r1 == 0) goto L91
            p203jb.n.b(r2, r4)     // Catch: java.lang.Exception -> L89 java.lang.Throwable -> L8f
            goto L91
        L89:
            jb.n r1 = p203jb.n.f61073a     // Catch: java.lang.Throwable -> L8f
            r1.getClass()     // Catch: java.lang.Throwable -> L8f
            goto L91
        L8f:
            r8 = move-exception
            goto Ld3
        L91:
            jb.n r1 = p203jb.n.f61073a     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L9a
            r1.getClass()     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L9a
            p203jb.n.a(r3, r2)     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L9a
            goto La7
        L9a:
            r1 = move-exception
            jb.n r2 = p203jb.n.f61073a     // Catch: java.lang.Throwable -> L8f
            java.lang.String r4 = "Atomic move failed"
            r5 = 16
            p203jb.n.e(r2, r4, r1, r3, r5)     // Catch: java.lang.Throwable -> L8f
            E.a.e(r3)     // Catch: java.lang.Throwable -> L8f
        La7:
            jb.n r1 = p203jb.n.f61073a     // Catch: java.lang.Throwable -> Lbc
            r1.getClass()     // Catch: java.lang.Throwable -> Lbc
            java.nio.file.Path r1 = r3.toPath()     // Catch: java.lang.Throwable -> Lbc
            java.nio.file.Files.deleteIfExists(r1)     // Catch: java.lang.Throwable -> Lbc
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lbc
            monitor-exit(r9)
            Qj.i0<com.apple.android.music.storeapi.model.BagConfig> r8 = r8._configFlow
            r8.a(r0)
            return
        Lbc:
            r8 = move-exception
            goto Le0
        Lbe:
            r8 = move-exception
            throw r8     // Catch: java.lang.Throwable -> Lc0
        Lc0:
            r0 = move-exception
            Bd.c.g(r5, r8)     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> Lc5
            throw r0     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> Lc5
        Lc5:
            r8 = move-exception
            jb.n r0 = p203jb.n.f61073a     // Catch: java.lang.Throwable -> L8f
            java.lang.String r1 = "Failed to write temp file"
            r2 = 24
            p203jb.n.e(r0, r1, r8, r3, r2)     // Catch: java.lang.Throwable -> L8f
            E.a.e(r3)     // Catch: java.lang.Throwable -> L8f
            throw r8     // Catch: java.lang.Throwable -> L8f
        Ld3:
            jb.n r0 = p203jb.n.f61073a     // Catch: java.lang.Throwable -> Lbc
            r0.getClass()     // Catch: java.lang.Throwable -> Lbc
            java.nio.file.Path r0 = r3.toPath()     // Catch: java.lang.Throwable -> Lbc
            java.nio.file.Files.deleteIfExists(r0)     // Catch: java.lang.Throwable -> Lbc
            throw r8     // Catch: java.lang.Throwable -> Lbc
        Le0:
            monitor-exit(r9)
            throw r8
    }

    private final com.apple.android.music.storeapi.model.BagConfig tryToLoadFromCache() {
            r9 = this;
            java.lang.String r0 = "Content: "
            java.lang.String r1 = ".json"
            java.lang.String r2 = ".json"
            lb.a r3 = Oc.c.h()
            java.io.File r3 = r3.i()
            java.io.File r4 = new java.io.File
            java.lang.Class<com.apple.android.music.storeapi.model.BagConfig> r5 = com.apple.android.music.storeapi.model.BagConfig.class
            kotlin.jvm.internal.H r6 = kotlin.jvm.internal.G.f62970a
            vi.d r5 = r6.b(r5)
            java.lang.String r5 = r5.i()
            if (r5 != 0) goto L20
            java.lang.String r5 = "unknown"
        L20:
            java.lang.String r7 = ".json"
            java.lang.String r5 = r5.concat(r7)
            r4.<init>(r3, r5)
            jb.n r3 = p203jb.n.f61073a
            r3.getClass()
            r4.getAbsolutePath()
            java.lang.Class<com.apple.android.music.storeapi.model.BagConfig> r3 = com.apple.android.music.storeapi.model.BagConfig.class
            monitor-enter(r3)
            boolean r4 = r4.exists()     // Catch: java.lang.Throwable -> L154
            monitor-exit(r3)
            r3 = 0
            if (r4 == 0) goto L153
            lb.a r4 = Oc.c.h()     // Catch: java.lang.Exception -> L55
            java.io.File r4 = r4.i()     // Catch: java.lang.Exception -> L55
            java.io.File r5 = new java.io.File     // Catch: java.lang.Exception -> L55
            java.lang.Class<com.apple.android.music.storeapi.model.BagConfig> r7 = com.apple.android.music.storeapi.model.BagConfig.class
            vi.d r7 = r6.b(r7)     // Catch: java.lang.Exception -> L55
            java.lang.String r7 = r7.i()     // Catch: java.lang.Exception -> L55
            if (r7 != 0) goto L58
            java.lang.String r7 = "unknown"
            goto L58
        L55:
            r9 = move-exception
            goto L122
        L58:
            java.lang.String r2 = r7.concat(r2)     // Catch: java.lang.Exception -> L55
            r5.<init>(r4, r2)     // Catch: java.lang.Exception -> L55
            r5.getAbsolutePath()     // Catch: java.lang.Exception -> L55
            java.lang.Class<com.apple.android.music.storeapi.model.BagConfig> r2 = com.apple.android.music.storeapi.model.BagConfig.class
            monitor-enter(r2)     // Catch: java.lang.Exception -> L55
            boolean r4 = r5.exists()     // Catch: java.lang.Throwable -> L70
            if (r4 != 0) goto L73
            r5.getAbsolutePath()     // Catch: java.lang.Throwable -> L70
            monitor-exit(r2)     // Catch: java.lang.Exception -> L55
            goto L88
        L70:
            r9 = move-exception
            goto L120
        L73:
            java.nio.charset.Charset r4 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L112
            java.lang.String r7 = "UTF_8"
            kotlin.jvm.internal.l.f(r4, r7)     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L112
            java.lang.String r4 = li.d.j(r5, r4)     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L112
            int r7 = r4.length()     // Catch: java.lang.Throwable -> L70
            if (r7 != 0) goto L8a
            r5.getAbsolutePath()     // Catch: java.lang.Throwable -> L70
            monitor-exit(r2)     // Catch: java.lang.Exception -> L55
        L88:
            r0 = r3
            goto L98
        L8a:
            com.google.gson.Gson r7 = p203jb.n.c()     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> Leb
            java.lang.Class<com.apple.android.music.storeapi.model.BagConfig> r8 = com.apple.android.music.storeapi.model.BagConfig.class
            java.lang.Object r0 = r7.fromJson(r4, r8)     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> Leb
            if (r0 != 0) goto L97
            r0 = r3
        L97:
            monitor-exit(r2)     // Catch: java.lang.Exception -> L55
        L98:
            com.apple.android.music.storeapi.model.BagConfig r0 = (com.apple.android.music.storeapi.model.BagConfig) r0     // Catch: java.lang.Exception -> L55
            r9.storeConfiguration = r0     // Catch: java.lang.Exception -> L55
            lb.a r0 = Oc.c.h()     // Catch: java.lang.Exception -> L55
            r0.k()     // Catch: java.lang.Exception -> L55
            java.lang.String r0 = "1626"
            com.apple.android.music.storeapi.model.BagConfig r2 = r9.storeConfiguration     // Catch: java.lang.Exception -> L55
            if (r2 == 0) goto Lae
            java.lang.String r2 = r2.getStoreVersionCode()     // Catch: java.lang.Exception -> L55
            goto Laf
        Lae:
            r2 = r3
        Laf:
            boolean r0 = kotlin.jvm.internal.l.c(r2, r0)     // Catch: java.lang.Exception -> L55
            if (r0 != 0) goto Le8
            com.apple.android.music.storeapi.model.BagConfig r0 = r9.storeConfiguration     // Catch: java.lang.Exception -> L55
            if (r0 == 0) goto Lbc
            r0.getStoreVersionCode()     // Catch: java.lang.Exception -> L55
        Lbc:
            r9.storeConfiguration = r3     // Catch: java.lang.Exception -> L55
            lb.a r0 = Oc.c.h()     // Catch: java.lang.Exception -> L55
            java.io.File r0 = r0.i()     // Catch: java.lang.Exception -> L55
            java.io.File r2 = new java.io.File     // Catch: java.lang.Exception -> L55
            java.lang.Class<com.apple.android.music.storeapi.model.BagConfig> r4 = com.apple.android.music.storeapi.model.BagConfig.class
            vi.d r4 = r6.b(r4)     // Catch: java.lang.Exception -> L55
            java.lang.String r4 = r4.i()     // Catch: java.lang.Exception -> L55
            if (r4 != 0) goto Ld6
            java.lang.String r4 = "unknown"
        Ld6:
            java.lang.String r1 = r4.concat(r1)     // Catch: java.lang.Exception -> L55
            r2.<init>(r0, r1)     // Catch: java.lang.Exception -> L55
            java.lang.Class<com.apple.android.music.storeapi.model.BagConfig> r0 = com.apple.android.music.storeapi.model.BagConfig.class
            monitor-enter(r0)     // Catch: java.lang.Exception -> L55
            r2.delete()     // Catch: java.lang.Throwable -> Le5
            monitor-exit(r0)     // Catch: java.lang.Exception -> L55
            goto Le8
        Le5:
            r9 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Exception -> L55
            throw r9     // Catch: java.lang.Exception -> L55
        Le8:
            com.apple.android.music.storeapi.model.BagConfig r9 = r9.storeConfiguration     // Catch: java.lang.Exception -> L55
            return r9
        Leb:
            r9 = move-exception
            jb.n r1 = p203jb.n.f61073a     // Catch: java.lang.Throwable -> L70
            java.lang.String r6 = "Failed to parse JSON"
            r1.getClass()     // Catch: java.lang.Throwable -> L70
            r1 = 1
            p203jb.n.d(r6, r9, r5, r1, r4)     // Catch: java.lang.Throwable -> L70
            java.lang.RuntimeException r1 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L70
            java.lang.String r0 = r0.concat(r4)     // Catch: java.lang.Throwable -> L70
            r1.<init>(r0, r9)     // Catch: java.lang.Throwable -> L70
            com.google.firebase.crashlytics.FirebaseCrashlytics r0 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()     // Catch: java.lang.Throwable -> L70
            r0.recordException(r1)     // Catch: java.lang.Throwable -> L70
            com.google.firebase.crashlytics.FirebaseCrashlytics r0 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()     // Catch: java.lang.Throwable -> L70
            r0.sendUnsentReports()     // Catch: java.lang.Throwable -> L70
            E.a.e(r5)     // Catch: java.lang.Throwable -> L70
            throw r9     // Catch: java.lang.Throwable -> L70
        L112:
            r9 = move-exception
            jb.n r0 = p203jb.n.f61073a     // Catch: java.lang.Throwable -> L70
            java.lang.String r1 = "Failed to read preferences file"
            r4 = 24
            p203jb.n.e(r0, r1, r9, r5, r4)     // Catch: java.lang.Throwable -> L70
            E.a.e(r5)     // Catch: java.lang.Throwable -> L70
            throw r9     // Catch: java.lang.Throwable -> L70
        L120:
            monitor-exit(r2)     // Catch: java.lang.Exception -> L55
            throw r9     // Catch: java.lang.Exception -> L55
        L122:
            r9.getMessage()
            lb.a r9 = Oc.c.h()
            java.io.File r9 = r9.i()
            java.io.File r0 = new java.io.File
            java.lang.Class<com.apple.android.music.storeapi.model.BagConfig> r1 = com.apple.android.music.storeapi.model.BagConfig.class
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            vi.d r1 = r2.b(r1)
            java.lang.String r1 = r1.i()
            if (r1 != 0) goto L13f
            java.lang.String r1 = "unknown"
        L13f:
            java.lang.String r2 = ".json"
            java.lang.String r1 = r1.concat(r2)
            r0.<init>(r9, r1)
            java.lang.Class<com.apple.android.music.storeapi.model.BagConfig> r9 = com.apple.android.music.storeapi.model.BagConfig.class
            monitor-enter(r9)
            r0.delete()     // Catch: java.lang.Throwable -> L150
            monitor-exit(r9)
            goto L153
        L150:
            r0 = move-exception
            monitor-exit(r9)
            throw r0
        L153:
            return r3
        L154:
            r9 = move-exception
            monitor-exit(r3)
            throw r9
    }

    public final Nj.G UNIT_TESTS_GET_SCOPE() {
            r0 = this;
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Uj.d r0 = Nj.H.a(r0)
            return r0
    }

    public final void awaitBagConfigWithTimeout(Nj.G r10, p308oi.l<? super com.apple.android.music.storeapi.model.BagConfig, kotlin.Unit> r11) {
            r9 = this;
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "onSuccess"
            kotlin.jvm.internal.l.g(r11, r0)
            r7 = 12
            r8 = 0
            r4 = 0
            r5 = 0
            r1 = r9
            r2 = r10
            r3 = r11
            awaitBagConfigWithTimeout$default(r1, r2, r3, r4, r5, r7, r8)
            return
    }

    public final void awaitBagConfigWithTimeout(Nj.G r10, p308oi.l<? super com.apple.android.music.storeapi.model.BagConfig, kotlin.Unit> r11, p308oi.p<? super java.lang.Throwable, ? super Nj.G, kotlin.Unit> r12) {
            r9 = this;
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "onSuccess"
            kotlin.jvm.internal.l.g(r11, r0)
            r7 = 8
            r8 = 0
            r5 = 0
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            awaitBagConfigWithTimeout$default(r1, r2, r3, r4, r5, r7, r8)
            return
    }

    public final void awaitBagConfigWithTimeout(Nj.G r8, p308oi.l<? super com.apple.android.music.storeapi.model.BagConfig, kotlin.Unit> r9, p308oi.p<? super java.lang.Throwable, ? super Nj.G, kotlin.Unit> r10, long r11) {
            r7 = this;
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "onSuccess"
            kotlin.jvm.internal.l.g(r9, r0)
            com.apple.android.music.storeapi.model.BagConfig r0 = r7.lastBagConfig()
            if (r0 == 0) goto L14
            r9.invoke(r0)
            return
        L14:
            com.apple.android.music.storeapi.stores.ConfigurationStore$awaitBagConfigWithTimeout$2 r1 = new com.apple.android.music.storeapi.stores.ConfigurationStore$awaitBagConfigWithTimeout$2
            r6 = 0
            r4 = r7
            r5 = r9
            r2 = r11
            r1.<init>(r2, r4, r5, r6)
            r7 = 3
            r9 = 0
            Nj.J0 r7 = Nj.C1699g.c(r8, r9, r9, r1, r7)
            a9.j r9 = new a9.j
            r11 = 2
            r9.<init>(r4, r10, r8, r11)
            r7.G(r9)
            return
    }

    public final void awaitBagConfigWithTimeout(p308oi.l<? super com.apple.android.music.storeapi.model.BagConfig, kotlin.Unit> r9) {
            r8 = this;
            java.lang.String r0 = "onSuccess"
            kotlin.jvm.internal.l.g(r9, r0)
            r6 = 6
            r7 = 0
            r3 = 0
            r4 = 0
            r1 = r8
            r2 = r9
            awaitBagConfigWithTimeout$default(r1, r2, r3, r4, r6, r7)
            return
    }

    public final void awaitBagConfigWithTimeout(p308oi.l<? super com.apple.android.music.storeapi.model.BagConfig, kotlin.Unit> r9, p308oi.p<? super java.lang.Throwable, ? super Nj.G, kotlin.Unit> r10) {
            r8 = this;
            java.lang.String r0 = "onSuccess"
            kotlin.jvm.internal.l.g(r9, r0)
            r6 = 4
            r7 = 0
            r4 = 0
            r1 = r8
            r2 = r9
            r3 = r10
            awaitBagConfigWithTimeout$default(r1, r2, r3, r4, r6, r7)
            return
    }

    public final void awaitBagConfigWithTimeout(p308oi.l<? super com.apple.android.music.storeapi.model.BagConfig, kotlin.Unit> r8, p308oi.p<? super java.lang.Throwable, ? super Nj.G, kotlin.Unit> r9, long r10) {
            r7 = this;
            java.lang.String r0 = "onSuccess"
            kotlin.jvm.internal.l.g(r8, r0)
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Uj.d r2 = Nj.H.a(r0)
            r1 = r7
            r3 = r8
            r4 = r9
            r5 = r10
            r1.awaitBagConfigWithTimeout(r2, r3, r4, r5)
            return
    }

    public final java.lang.Object bagConfigFlow(kotlin.coroutines.Continuation<? super Qj.InterfaceC1832g<com.apple.android.music.storeapi.model.BagConfig>> r4) {
            r3 = this;
            r0 = 1
            r1 = 0
            r2 = 0
            java.lang.Object r3 = bagConfigFlow$default(r3, r2, r4, r0, r1)
            return r3
    }

    public final java.lang.Object bagConfigFlow(boolean r5, kotlin.coroutines.Continuation<? super Qj.InterfaceC1832g<com.apple.android.music.storeapi.model.BagConfig>> r6) {
            r4 = this;
            boolean r0 = r6 instanceof com.apple.android.music.storeapi.stores.ConfigurationStore.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.android.music.storeapi.stores.ConfigurationStore$bagConfigFlow$1 r0 = (com.apple.android.music.storeapi.stores.ConfigurationStore.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.storeapi.stores.ConfigurationStore$bagConfigFlow$1 r0 = new com.apple.android.music.storeapi.stores.ConfigurationStore$bagConfigFlow$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.L$0
            com.apple.android.music.storeapi.stores.ConfigurationStore r4 = (com.apple.android.music.storeapi.stores.ConfigurationStore) r4
            p020ai.r.b(r6)     // Catch: java.lang.Exception -> L2b
            goto L61
        L2b:
            r5 = move-exception
            goto L71
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            p020ai.r.b(r6)
            Qj.i0<com.apple.android.music.storeapi.model.BagConfig> r6 = r4._configFlow
            java.util.List r6 = r6.d()
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L8e
            if (r5 == 0) goto L4c
            com.apple.android.music.storeapi.model.BagConfig r5 = r4.tryToLoadFromCache()
            r4.storeConfiguration = r5
        L4c:
            com.apple.android.music.storeapi.model.BagConfig r5 = r4.storeConfiguration
            if (r5 != 0) goto L89
            lb.b r5 = D1.v.e()     // Catch: java.lang.Exception -> L2b
            r0.L$0 = r4     // Catch: java.lang.Exception -> L2b
            r0.label = r3     // Catch: java.lang.Exception -> L2b
            r6 = 0
            r2 = 3
            java.lang.Object r6 = p243lb.b.b(r5, r6, r0, r2)     // Catch: java.lang.Exception -> L2b
            if (r6 != r1) goto L61
            return r1
        L61:
            com.apple.android.music.storeapi.model.Bag r6 = (com.apple.android.music.storeapi.model.Bag) r6     // Catch: java.lang.Exception -> L2b
            com.apple.android.music.storeapi.model.Bag$Source r5 = r6.getSource()     // Catch: java.lang.Exception -> L2b
            com.apple.android.music.storeapi.model.Bag$Source r0 = com.apple.android.music.storeapi.model.Bag.Source.Cache     // Catch: java.lang.Exception -> L2b
            if (r5 != r0) goto L6e
            r4.processNewBag(r6)     // Catch: java.lang.Exception -> L2b
        L6e:
            kotlin.Unit r5 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L2b
            goto L8e
        L71:
            java.lang.String r6 = r4.TAG
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Failed to get the bag: "
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            int r5 = android.util.Log.i(r6, r5)
            Nj.K.c(r5)
            goto L8e
        L89:
            Qj.i0<com.apple.android.music.storeapi.model.BagConfig> r6 = r4._configFlow
            r6.a(r5)
        L8e:
            Qj.n0<com.apple.android.music.storeapi.model.BagConfig> r4 = r4.configFlow
            return r4
    }

    public final java.lang.String countryCodeOrDefault() {
            r1 = this;
            com.apple.android.music.storeapi.model.BagConfig r0 = r1.lastBagConfig()
            if (r0 == 0) goto Le
            java.lang.String r0 = r0.getCountryCode()
            if (r0 != 0) goto Ld
            goto Le
        Ld:
            return r0
        Le:
            java.lang.String r1 = r1.DEFAULT_COUNTRY_CODE
            return r1
    }

    public final com.apple.android.music.storeapi.model.BagConfig lastBagConfig() {
            r1 = this;
            com.apple.android.music.storeapi.model.BagConfig r0 = r1.storeConfiguration
            if (r0 != 0) goto La
            com.apple.android.music.storeapi.model.BagConfig r0 = r1.tryToLoadFromCache()
            r1.storeConfiguration = r0
        La:
            com.apple.android.music.storeapi.model.BagConfig r1 = r1.storeConfiguration
            return r1
    }

    public final void reset() {
            r3 = this;
            r0 = 0
            r3.storeConfiguration = r0
            lb.a r3 = Oc.c.h()
            java.io.File r3 = r3.i()
            java.io.File r0 = new java.io.File
            java.lang.Class<com.apple.android.music.storeapi.model.BagConfig> r1 = com.apple.android.music.storeapi.model.BagConfig.class
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            vi.d r1 = r2.b(r1)
            java.lang.String r1 = r1.i()
            if (r1 != 0) goto L1d
            java.lang.String r1 = "unknown"
        L1d:
            java.lang.String r2 = ".json"
            java.lang.String r1 = r1.concat(r2)
            r0.<init>(r3, r1)
            java.lang.Class<com.apple.android.music.storeapi.model.BagConfig> r3 = com.apple.android.music.storeapi.model.BagConfig.class
            monitor-enter(r3)
            r0.delete()     // Catch: java.lang.Throwable -> L2e
            monitor-exit(r3)
            return
        L2e:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
    }

    public final void setBagConfigListener(Nj.G r2, p308oi.l<? super com.apple.android.music.storeapi.model.BagConfig, kotlin.Unit> r3) {
            r1 = this;
            java.lang.String r1 = "scope"
            kotlin.jvm.internal.l.g(r2, r1)
            java.lang.String r1 = "onNewBagConfig"
            kotlin.jvm.internal.l.g(r3, r1)
            com.apple.android.music.storeapi.stores.ConfigurationStore$setBagConfigListener$1 r1 = new com.apple.android.music.storeapi.stores.ConfigurationStore$setBagConfigListener$1
            r0 = 0
            r1.<init>(r3, r0)
            r3 = 3
            Nj.C1699g.c(r2, r0, r0, r1, r3)
            return
    }

    public final java.lang.String storeFrontLanguageOrDefault() {
            r1 = this;
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.lang.String r1 = r1.toLanguageTag()
            java.lang.String r0 = "toLanguageTag(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }
}
