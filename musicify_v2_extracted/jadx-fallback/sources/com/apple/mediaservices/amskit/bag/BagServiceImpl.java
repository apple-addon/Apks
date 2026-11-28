package com.apple.mediaservices.amskit.bag;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B)\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0004\u0010\rJ.\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0097@¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001aH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;", "Lcom/apple/mediaservices/amskit/bag/BagService;", "Lcom/apple/mediaservices/amskit/bindings/BagService;", "bag", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/BagService;)V", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "", "profile", "profileVersion", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "bundleInfo", "(Lcom/apple/mediaservices/amskit/AMSKit;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)V", "Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage;", "expiredDataUsage", "Lcom/apple/mediaservices/amskit/bag/BagService$AutoUpdatePolicy;", "autoUpdatePolicy", "", "permitPersistedData", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/bag/Bag;", "createBag", "(Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage;Lcom/apple/mediaservices/amskit/bag/BagService$AutoUpdatePolicy;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "limitedToKeys", "LQj/g;", "Lcom/apple/mediaservices/amskit/bag/BagService$BagChange;", "addChangeObserver", "(Ljava/util/Set;)LQj/g;", "", "addInvalidatedObserver", "()LQj/g;", "Lcom/apple/mediaservices/amskit/bindings/BagService;", "getBag", "()Lcom/apple/mediaservices/amskit/bindings/BagService;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BagServiceImpl implements com.apple.mediaservices.amskit.bag.BagService {
    private final com.apple.mediaservices.amskit.bindings.BagService bag;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                com.apple.mediaservices.amskit.bag.BagService$AutoUpdatePolicy[] r0 = com.apple.mediaservices.amskit.bag.BagService.AutoUpdatePolicy.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.mediaservices.amskit.bag.BagService$AutoUpdatePolicy r1 = com.apple.mediaservices.amskit.bag.BagService.AutoUpdatePolicy.Never     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.mediaservices.amskit.bag.BagService$AutoUpdatePolicy r1 = com.apple.mediaservices.amskit.bag.BagService.AutoUpdatePolicy.Opportunistically     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.mediaservices.amskit.bag.BagServiceImpl.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bag.BagServiceImpl$addChangeObserver$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LPj/t;", "Lcom/apple/mediaservices/amskit/bag/BagService$BagChange;", "", "<anonymous>", "(LPj/t;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.bag.BagServiceImpl$addChangeObserver$1", f = "BagServiceImpl.kt", l = {121}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.i implements p308oi.p<Pj.t<? super com.apple.mediaservices.amskit.bag.BagService.BagChange>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ java.util.Set<java.lang.String> $limitedToKeys;
        private /* synthetic */ java.lang.Object L$0;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.bag.BagServiceImpl this$0;

        public AnonymousClass1(java.util.Set<java.lang.String> r1, com.apple.mediaservices.amskit.bag.BagServiceImpl r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bag.BagServiceImpl.AnonymousClass1> r3) {
                r0 = this;
                r0.$limitedToKeys = r1
                r0.this$0 = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        public static /* synthetic */ kotlin.Unit c(com.apple.mediaservices.amskit.bindings.BagUtils.ChangeObserverToken r0, com.apple.mediaservices.amskit.bag.BagServiceImpl$addChangeObserver$1$callback$1 r1) {
                kotlin.Unit r0 = invokeSuspend$lambda$4(r0, r1)
                return r0
        }

        private static final kotlin.Unit invokeSuspend$lambda$4(com.apple.mediaservices.amskit.bindings.BagUtils.ChangeObserverToken r0, com.apple.mediaservices.amskit.bag.BagServiceImpl$addChangeObserver$1$callback$1 r1) {
                r0.reset()
                r0.close()
                r1.close()
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.mediaservices.amskit.bag.BagServiceImpl$addChangeObserver$1 r0 = new com.apple.mediaservices.amskit.bag.BagServiceImpl$addChangeObserver$1
                java.util.Set<java.lang.String> r1 = r2.$limitedToKeys
                com.apple.mediaservices.amskit.bag.BagServiceImpl r2 = r2.this$0
                r0.<init>(r1, r2, r4)
                r0.L$0 = r3
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Pj.t<? super com.apple.mediaservices.amskit.bag.BagService.BagChange> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.bag.BagServiceImpl$addChangeObserver$1 r0 = (com.apple.mediaservices.amskit.bag.BagServiceImpl.AnonymousClass1) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Pj.t<? super com.apple.mediaservices.amskit.bag.BagService.BagChange> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Pj.t r1 = (Pj.t) r1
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
                if (r1 == 0) goto L16
                if (r1 != r2) goto Le
                p020ai.r.b(r8)
                goto L86
            Le:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L16:
                p020ai.r.b(r8)
                java.lang.Object r8 = r7.L$0
                Pj.t r8 = (Pj.t) r8
                com.apple.mediaservices.amskit.bag.BagServiceImpl$addChangeObserver$1$callback$1 r1 = new com.apple.mediaservices.amskit.bag.BagServiceImpl$addChangeObserver$1$callback$1
                com.apple.mediaservices.amskit.bag.BagServiceImpl r3 = r7.this$0
                r1.<init>(r8, r3)
                java.util.Set<java.lang.String> r3 = r7.$limitedToKeys
                r4 = 0
                if (r3 != 0) goto L45
                com.apple.mediaservices.amskit.bindings.BagUtils$ChangeObserver r3 = com.apple.mediaservices.amskit.bindings.BagUtils.createChangeObserver(r1)
                com.apple.mediaservices.amskit.bag.BagServiceImpl r5 = r7.this$0
                com.apple.mediaservices.amskit.bindings.BagService r5 = r5.getBag()     // Catch: java.lang.Throwable -> L3e
                com.apple.mediaservices.amskit.bindings.BagUtils$ChangeObserverToken r5 = r5.observeChanged(r3)     // Catch: java.lang.Throwable -> L3e
                N5.b0.b(r3, r4)
                kotlin.jvm.internal.l.d(r5)
                goto L78
            L3e:
                r7 = move-exception
                throw r7     // Catch: java.lang.Throwable -> L40
            L40:
                r8 = move-exception
                N5.b0.b(r3, r7)
                throw r8
            L45:
                com.apple.mediaservices.amskit.bindings.BagUtils$StringSet r3 = new com.apple.mediaservices.amskit.bindings.BagUtils$StringSet
                r3.<init>()
                java.util.Set<java.lang.String> r5 = r7.$limitedToKeys
                java.util.Iterator r5 = r5.iterator()
            L50:
                boolean r6 = r5.hasNext()
                if (r6 == 0) goto L60
                java.lang.Object r6 = r5.next()
                java.lang.String r6 = (java.lang.String) r6
                r3.insert(r6)
                goto L50
            L60:
                com.apple.mediaservices.amskit.bindings.BagUtils$ChangeObserver r5 = com.apple.mediaservices.amskit.bindings.BagUtils.createChangeObserver(r1)
                com.apple.mediaservices.amskit.bag.BagServiceImpl r6 = r7.this$0
                com.apple.mediaservices.amskit.bindings.BagService r6 = r6.getBag()     // Catch: java.lang.Throwable -> L89
                com.apple.mediaservices.amskit.bindings.BagUtils$ChangeObserverToken r6 = r6.observeChanged(r3, r5)     // Catch: java.lang.Throwable -> L89
                r3.close()     // Catch: java.lang.Throwable -> L90
                N5.b0.b(r5, r4)
                kotlin.jvm.internal.l.d(r6)
                r5 = r6
            L78:
                com.apple.mediaservices.amskit.bag.a r3 = new com.apple.mediaservices.amskit.bag.a
                r3.<init>(r5, r1)
                r7.label = r2
                java.lang.Object r7 = Pj.r.a(r8, r3, r7)
                if (r7 != r0) goto L86
                return r0
            L86:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
            L89:
                r7 = move-exception
                throw r7     // Catch: java.lang.Throwable -> L8b
            L8b:
                r8 = move-exception
                N5.b0.b(r3, r7)     // Catch: java.lang.Throwable -> L90
                throw r8     // Catch: java.lang.Throwable -> L90
            L90:
                r7 = move-exception
                throw r7     // Catch: java.lang.Throwable -> L92
            L92:
                r8 = move-exception
                N5.b0.b(r5, r7)
                throw r8
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bag.BagServiceImpl$addInvalidatedObserver$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LPj/t;", "", "<anonymous>", "(LPj/t;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.bag.BagServiceImpl$addInvalidatedObserver$1", f = "BagServiceImpl.kt", l = {139}, m = "invokeSuspend")
    public static final class C42241 extends p150gi.i implements p308oi.p<Pj.t<? super kotlin.Unit>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        private /* synthetic */ java.lang.Object L$0;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.bag.BagServiceImpl this$0;

        public C42241(com.apple.mediaservices.amskit.bag.BagServiceImpl r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bag.BagServiceImpl.C42241> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        public static /* synthetic */ kotlin.Unit c(com.apple.mediaservices.amskit.bindings.BagUtils.InvalidatedObserverToken r0, com.apple.mediaservices.amskit.bag.BagServiceImpl$addInvalidatedObserver$1$callback$1 r1) {
                kotlin.Unit r0 = invokeSuspend$lambda$1(r0, r1)
                return r0
        }

        private static final kotlin.Unit invokeSuspend$lambda$1(com.apple.mediaservices.amskit.bindings.BagUtils.InvalidatedObserverToken r0, com.apple.mediaservices.amskit.bag.BagServiceImpl$addInvalidatedObserver$1$callback$1 r1) {
                r0.reset()
                r0.close()
                r1.close()
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.mediaservices.amskit.bag.BagServiceImpl$addInvalidatedObserver$1 r0 = new com.apple.mediaservices.amskit.bag.BagServiceImpl$addInvalidatedObserver$1
                com.apple.mediaservices.amskit.bag.BagServiceImpl r1 = r1.this$0
                r0.<init>(r1, r3)
                r0.L$0 = r2
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Pj.t<? super kotlin.Unit> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.bag.BagServiceImpl$addInvalidatedObserver$1 r0 = (com.apple.mediaservices.amskit.bag.BagServiceImpl.C42241) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Pj.t<? super kotlin.Unit> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Pj.t r1 = (Pj.t) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.label
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r7)
                goto L41
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L15:
                p020ai.r.b(r7)
                java.lang.Object r7 = r6.L$0
                Pj.t r7 = (Pj.t) r7
                com.apple.mediaservices.amskit.bag.BagServiceImpl$addInvalidatedObserver$1$callback$1 r1 = new com.apple.mediaservices.amskit.bag.BagServiceImpl$addInvalidatedObserver$1$callback$1
                r1.<init>(r7)
                com.apple.mediaservices.amskit.bindings.BagUtils$InvalidatedObserver r3 = com.apple.mediaservices.amskit.bindings.BagUtils.createInvalidateObserver(r1)
                com.apple.mediaservices.amskit.bag.BagServiceImpl r4 = r6.this$0
                com.apple.mediaservices.amskit.bindings.BagService r4 = r4.getBag()     // Catch: java.lang.Throwable -> L44
                com.apple.mediaservices.amskit.bindings.BagUtils$InvalidatedObserverToken r4 = r4.observeInvalidated(r3)     // Catch: java.lang.Throwable -> L44
                r5 = 0
                N5.b0.b(r3, r5)
                com.apple.mediaservices.amskit.bag.b r3 = new com.apple.mediaservices.amskit.bag.b
                r3.<init>(r4, r1)
                r6.label = r2
                java.lang.Object r6 = Pj.r.a(r7, r3, r6)
                if (r6 != r0) goto L41
                return r0
            L41:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
            L44:
                r6 = move-exception
                throw r6     // Catch: java.lang.Throwable -> L46
            L46:
                r7 = move-exception
                N5.b0.b(r3, r6)
                throw r7
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bag.BagServiceImpl$createBag$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.bag.BagServiceImpl", f = "BagServiceImpl.kt", l = {75}, m = "createBag")
    public static final class C42251 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.bag.BagServiceImpl this$0;

        public C42251(com.apple.mediaservices.amskit.bag.BagServiceImpl r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bag.BagServiceImpl.C42251> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                r2.result = r3
                int r3 = r2.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r3 | r0
                r2.label = r3
                com.apple.mediaservices.amskit.bag.BagServiceImpl r3 = r2.this$0
                r0 = 0
                r1 = 0
                java.lang.Object r2 = r3.createBag(r0, r0, r1, r2)
                return r2
        }
    }

    public BagServiceImpl(com.apple.mediaservices.amskit.AMSKit r3, java.lang.String r4, java.lang.String r5, com.apple.mediaservices.amskit.AndroidBundleInfo r6) {
            r2 = this;
            java.lang.String r0 = "amsKit"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "profile"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "profileVersion"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "bundleInfo"
            kotlin.jvm.internal.l.g(r6, r0)
            com.apple.mediaservices.amskit.bindings.BagService r0 = new com.apple.mediaservices.amskit.bindings.BagService
            com.apple.mediaservices.amskit.bindings.Session r3 = r3.getSessionOrThrow()
            com.apple.mediaservices.amskit.bindings.BundleInfoWrapper$Companion r1 = com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.Companion
            com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r6 = r1.invoke(r6)
            r0.<init>(r3, r4, r5, r6)
            r2.<init>(r0)
            return
    }

    public BagServiceImpl(com.apple.mediaservices.amskit.bindings.BagService r2) {
            r1 = this;
            java.lang.String r0 = "bag"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.bag = r2
            return
    }

    @Override // com.apple.mediaservices.amskit.bag.BagService
    public Qj.InterfaceC1832g<com.apple.mediaservices.amskit.bag.BagService.BagChange> addChangeObserver(java.util.Set<java.lang.String> r3) {
            r2 = this;
            com.apple.mediaservices.amskit.bag.BagServiceImpl$addChangeObserver$1 r0 = new com.apple.mediaservices.amskit.bag.BagServiceImpl$addChangeObserver$1
            r1 = 0
            r0.<init>(r3, r2, r1)
            Qj.b r2 = com.apple.android.music.library3.Q0.h(r0)
            return r2
    }

    @Override // com.apple.mediaservices.amskit.bag.BagService
    public Qj.InterfaceC1832g<kotlin.Unit> addInvalidatedObserver() {
            r2 = this;
            com.apple.mediaservices.amskit.bag.BagServiceImpl$addInvalidatedObserver$1 r0 = new com.apple.mediaservices.amskit.bag.BagServiceImpl$addInvalidatedObserver$1
            r1 = 0
            r0.<init>(r2, r1)
            Qj.b r2 = com.apple.android.music.library3.Q0.h(r0)
            return r2
    }

    @Override // com.apple.mediaservices.amskit.bag.BagService
    public java.lang.Object createBag(com.apple.mediaservices.amskit.bag.BagService.ExpiredDataUsage r7, com.apple.mediaservices.amskit.bag.BagService.AutoUpdatePolicy r8, boolean r9, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.bag.Bag>> r10) {
            r6 = this;
            boolean r0 = r10 instanceof com.apple.mediaservices.amskit.bag.BagServiceImpl.C42251
            if (r0 == 0) goto L13
            r0 = r10
            com.apple.mediaservices.amskit.bag.BagServiceImpl$createBag$1 r0 = (com.apple.mediaservices.amskit.bag.BagServiceImpl.C42251) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.bag.BagServiceImpl$createBag$1 r0 = new com.apple.mediaservices.amskit.bag.BagServiceImpl$createBag$1
            r0.<init>(r6, r10)
        L18:
            java.lang.Object r10 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L28
            p020ai.r.b(r10)
            goto La2
        L28:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L30:
            p020ai.r.b(r10)
            com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy r10 = new com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy
            r10.<init>()
            com.apple.mediaservices.amskit.bag.BagService$ExpiredDataUsage$NotPermitted r2 = com.apple.mediaservices.amskit.bag.BagService.ExpiredDataUsage.NotPermitted.INSTANCE
            boolean r2 = kotlin.jvm.internal.l.c(r7, r2)
            if (r2 == 0) goto L45
            com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy$ExpiredDataPermission r7 = com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy.ExpiredDataPermission.notPermitted()
            goto L6d
        L45:
            com.apple.mediaservices.amskit.bag.BagService$ExpiredDataUsage$Permitted r2 = com.apple.mediaservices.amskit.bag.BagService.ExpiredDataUsage.Permitted.INSTANCE
            boolean r2 = kotlin.jvm.internal.l.c(r7, r2)
            if (r2 == 0) goto L52
            com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy$ExpiredDataPermission r7 = com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy.ExpiredDataPermission.permitted()
            goto L6d
        L52:
            boolean r2 = r7 instanceof com.apple.mediaservices.amskit.bag.BagService.ExpiredDataUsage.permittedWithMaxExpirationDuration
            if (r2 == 0) goto Ld6
            com.apple.mediaservices.amskit.bindings.Chrono$Seconds r2 = new com.apple.mediaservices.amskit.bindings.Chrono$Seconds
            com.apple.mediaservices.amskit.bag.BagService$ExpiredDataUsage$permittedWithMaxExpirationDuration r7 = (com.apple.mediaservices.amskit.bag.BagService.ExpiredDataUsage.permittedWithMaxExpirationDuration) r7
            long r4 = r7.m206getMaxExpirationDurationUwyO8pc()
            int r7 = Hj.a.f6551d
            Hj.c r7 = Hj.c.SECONDS
            long r4 = Hj.a.t(r4, r7)
            r2.<init>(r4)
            com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy$ExpiredDataPermission r7 = com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy.ExpiredDataPermission.permittedWithMaxExpirationDuration(r2)
        L6d:
            r10.expiredDataPermission(r7)
            int[] r7 = com.apple.mediaservices.amskit.bag.BagServiceImpl.WhenMappings.$EnumSwitchMapping$0
            int r8 = r8.ordinal()
            r7 = r7[r8]
            r8 = 2
            if (r7 == r3) goto L87
            if (r7 != r8) goto L81
            r10.mutability(r3)
            goto L8b
        L81:
            ai.n r6 = new ai.n
            r6.<init>()
            throw r6
        L87:
            r7 = 0
            r10.mutability(r7)
        L8b:
            if (r9 == 0) goto L8e
            r8 = 3
        L8e:
            r10.permittedDataOrigin(r8)
            com.apple.mediaservices.amskit.bindings.BagService r7 = r6.bag
            com.apple.mediaservices.amskit.bindings.IBagTask r7 = r7.getSynchronousBag(r10)
            com.apple.mediaservices.amskit.bindings.BagService r6 = r6.bag
            r0.label = r3
            java.lang.Object r10 = r7.await(r6, r0)
            if (r10 != r1) goto La2
            return r1
        La2:
            com.apple.mediaservices.amskit.bindings.Expected r10 = (com.apple.mediaservices.amskit.bindings.Expected) r10
            boolean r6 = r10 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r6 == 0) goto Lbf
            com.apple.mediaservices.amskit.bindings.Expected$Success r10 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r10
            java.lang.Object r6 = r10.getValue()
            com.apple.mediaservices.amskit.bindings.IBag r6 = (com.apple.mediaservices.amskit.bindings.IBag) r6
            com.apple.mediaservices.amskit.bindings.Expected$Companion r7 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.bag.BagImpl r8 = new com.apple.mediaservices.amskit.bag.BagImpl
            kotlin.jvm.internal.l.d(r6)
            r8.<init>(r6)
            com.apple.mediaservices.amskit.bindings.Expected r6 = r7.success(r8)
            return r6
        Lbf:
            boolean r6 = r10 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r6 == 0) goto Ld0
            com.apple.mediaservices.amskit.bindings.Expected$Failure r10 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r10
            com.apple.mediaservices.amskit.AMSException r6 = r10.getException()
            com.apple.mediaservices.amskit.bindings.Expected$Companion r7 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.bindings.Expected r6 = r7.failure(r6)
            return r6
        Ld0:
            ai.n r6 = new ai.n
            r6.<init>()
            throw r6
        Ld6:
            ai.n r6 = new ai.n
            r6.<init>()
            throw r6
    }

    public final com.apple.mediaservices.amskit.bindings.BagService getBag() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.BagService r0 = r0.bag
            return r0
    }
}
