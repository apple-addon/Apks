package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b\u000f\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/MescalProviderAdaptor;", "Lcom/apple/mediaservices/amskit/bindings/MescalProviderImpl;", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;", "provider", "<init>", "(LNj/G;Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;)V", "Lcom/apple/mediaservices/amskit/bindings/DataBufferView;", "data", "Lcom/apple/mediaservices/amskit/bindings/IBag;", "bag", "Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;", "bundleInfoWrapper", "Lcom/apple/mediaservices/amskit/bindings/DataBufferTask;", "sign", "(Lcom/apple/mediaservices/amskit/bindings/DataBufferView;Lcom/apple/mediaservices/amskit/bindings/IBag;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;)Lcom/apple/mediaservices/amskit/bindings/DataBufferTask;", "", "reason", "(ILcom/apple/mediaservices/amskit/bindings/IBag;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;)Lcom/apple/mediaservices/amskit/bindings/DataBufferTask;", "LNj/G;", "getScope", "()LNj/G;", "Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;", "getProvider", "()Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MescalProviderAdaptor extends com.apple.mediaservices.amskit.bindings.MescalProviderImpl {
    private final com.apple.mediaservices.amskit.fairplay.IMescalProvider provider;
    private final Nj.G scope;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.MescalProviderAdaptor$sign$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.bindings.MescalProviderAdaptor$sign$1", f = "MescalProviderImpl.kt", l = {84}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.IBag $bag;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.BundleInfoWrapper $bundleInfoWrapper;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.DataBufferView $data;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.DataBufferTask.Completable $task;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.MescalProviderAdaptor this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r1, com.apple.mediaservices.amskit.bindings.MescalProviderAdaptor r2, com.apple.mediaservices.amskit.bindings.DataBufferView r3, com.apple.mediaservices.amskit.bindings.IBag r4, com.apple.mediaservices.amskit.bindings.DataBufferTask.Completable r5, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.MescalProviderAdaptor.AnonymousClass1> r6) {
                r0 = this;
                r0.$bundleInfoWrapper = r1
                r0.this$0 = r2
                r0.$data = r3
                r0.$bag = r4
                r0.$task = r5
                r1 = 2
                r0.<init>(r1, r6)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
                r7 = this;
                com.apple.mediaservices.amskit.bindings.MescalProviderAdaptor$sign$1 r0 = new com.apple.mediaservices.amskit.bindings.MescalProviderAdaptor$sign$1
                com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r1 = r7.$bundleInfoWrapper
                com.apple.mediaservices.amskit.bindings.MescalProviderAdaptor r2 = r7.this$0
                com.apple.mediaservices.amskit.bindings.DataBufferView r3 = r7.$data
                com.apple.mediaservices.amskit.bindings.IBag r4 = r7.$bag
                com.apple.mediaservices.amskit.bindings.DataBufferTask$Completable r5 = r7.$task
                r6 = r9
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.bindings.MescalProviderAdaptor$sign$1 r0 = (com.apple.mediaservices.amskit.bindings.MescalProviderAdaptor.AnonymousClass1) r0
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
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.label
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r7)
                goto L3a
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L15:
                p020ai.r.b(r7)
                com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r7 = r6.$bundleInfoWrapper
                com.apple.mediaservices.amskit.AndroidBundleInfo r7 = r7.toAndroidBundleInfo()
                com.apple.mediaservices.amskit.bindings.MescalProviderAdaptor r1 = r6.this$0
                com.apple.mediaservices.amskit.fairplay.IMescalProvider r1 = r1.getProvider()
                com.apple.mediaservices.amskit.bindings.DataBufferView r3 = r6.$data
                byte[] r3 = r3.getData()
                com.apple.mediaservices.amskit.bag.BagImpl r4 = new com.apple.mediaservices.amskit.bag.BagImpl
                com.apple.mediaservices.amskit.bindings.IBag r5 = r6.$bag
                r4.<init>(r5)
                r6.label = r2
                java.lang.Object r7 = r1.sign(r3, r4, r7, r6)
                if (r7 != r0) goto L3a
                return r0
            L3a:
                byte[] r7 = (byte[]) r7
                com.apple.mediaservices.amskit.bindings.DataBuffer r0 = new com.apple.mediaservices.amskit.bindings.DataBuffer
                r0.<init>(r7)
                com.apple.mediaservices.amskit.bindings.ExpectedDataBuffer r7 = new com.apple.mediaservices.amskit.bindings.ExpectedDataBuffer
                r7.<init>(r0)
                com.apple.mediaservices.amskit.bindings.DataBufferTask$Completable r6 = r6.$task
                r6.complete(r7)
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.MescalProviderAdaptor$sign$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.bindings.MescalProviderAdaptor$sign$2", f = "MescalProviderImpl.kt", l = {103}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.IBag $bag;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.BundleInfoWrapper $bundleInfoWrapper;
        final /* synthetic */ int $reason;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.DataBufferTask.Completable $task;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.MescalProviderAdaptor this$0;

        public AnonymousClass2(com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r1, com.apple.mediaservices.amskit.bindings.MescalProviderAdaptor r2, int r3, com.apple.mediaservices.amskit.bindings.IBag r4, com.apple.mediaservices.amskit.bindings.DataBufferTask.Completable r5, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.MescalProviderAdaptor.AnonymousClass2> r6) {
                r0 = this;
                r0.$bundleInfoWrapper = r1
                r0.this$0 = r2
                r0.$reason = r3
                r0.$bag = r4
                r0.$task = r5
                r1 = 2
                r0.<init>(r1, r6)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
                r7 = this;
                com.apple.mediaservices.amskit.bindings.MescalProviderAdaptor$sign$2 r0 = new com.apple.mediaservices.amskit.bindings.MescalProviderAdaptor$sign$2
                com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r1 = r7.$bundleInfoWrapper
                com.apple.mediaservices.amskit.bindings.MescalProviderAdaptor r2 = r7.this$0
                int r3 = r7.$reason
                com.apple.mediaservices.amskit.bindings.IBag r4 = r7.$bag
                com.apple.mediaservices.amskit.bindings.DataBufferTask$Completable r5 = r7.$task
                r6 = r9
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.bindings.MescalProviderAdaptor$sign$2 r0 = (com.apple.mediaservices.amskit.bindings.MescalProviderAdaptor.AnonymousClass2) r0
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
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.label
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r7)
                goto L3f
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L15:
                p020ai.r.b(r7)
                com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r7 = r6.$bundleInfoWrapper
                com.apple.mediaservices.amskit.AndroidBundleInfo r7 = r7.toAndroidBundleInfo()
                com.apple.mediaservices.amskit.bindings.MescalProviderAdaptor r1 = r6.this$0
                com.apple.mediaservices.amskit.fairplay.IMescalProvider r1 = r1.getProvider()
                com.apple.mediaservices.amskit.fairplay.PrimeReason$Companion r3 = com.apple.mediaservices.amskit.fairplay.PrimeReason.Companion
                int r4 = r6.$reason
                byte r4 = (byte) r4
                com.apple.mediaservices.amskit.fairplay.PrimeReason r3 = r3.fromByte(r4)
                if (r3 == 0) goto L53
                com.apple.mediaservices.amskit.bag.BagImpl r4 = new com.apple.mediaservices.amskit.bag.BagImpl
                com.apple.mediaservices.amskit.bindings.IBag r5 = r6.$bag
                r4.<init>(r5)
                r6.label = r2
                java.lang.Object r7 = r1.sign(r3, r4, r7, r6)
                if (r7 != r0) goto L3f
                return r0
            L3f:
                byte[] r7 = (byte[]) r7
                com.apple.mediaservices.amskit.bindings.DataBuffer r0 = new com.apple.mediaservices.amskit.bindings.DataBuffer
                r0.<init>(r7)
                com.apple.mediaservices.amskit.bindings.ExpectedDataBuffer r7 = new com.apple.mediaservices.amskit.bindings.ExpectedDataBuffer
                r7.<init>(r0)
                com.apple.mediaservices.amskit.bindings.DataBufferTask$Completable r6 = r6.$task
                r6.complete(r7)
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
            L53:
                java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Unknown PrimeReason value: "
                r0.<init>(r1)
                int r6 = r6.$reason
                r0.append(r6)
                java.lang.String r6 = r0.toString()
                r7.<init>(r6)
                throw r7
        }
    }

    public MescalProviderAdaptor(Nj.G r2, com.apple.mediaservices.amskit.fairplay.IMescalProvider r3) {
            r1 = this;
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "provider"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.scope = r2
            r1.provider = r3
            return
    }

    public final com.apple.mediaservices.amskit.fairplay.IMescalProvider getProvider() {
            r0 = this;
            com.apple.mediaservices.amskit.fairplay.IMescalProvider r0 = r0.provider
            return r0
    }

    public final Nj.G getScope() {
            r0 = this;
            Nj.G r0 = r0.scope
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.MescalProviderImpl
    public com.apple.mediaservices.amskit.bindings.DataBufferTask sign(int r9, com.apple.mediaservices.amskit.bindings.IBag r10, com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r11) {
            r8 = this;
            java.lang.String r0 = "bag"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "bundleInfoWrapper"
            kotlin.jvm.internal.l.g(r11, r0)
            com.apple.mediaservices.amskit.bindings.DataBufferTask$Completable r6 = com.apple.mediaservices.amskit.bindings.DataBufferTask.Completable.make()
            Nj.G r0 = r8.scope
            kotlin.jvm.internal.l.d(r6)
            com.apple.mediaservices.amskit.bindings.MescalProviderAdaptor$sign$2 r1 = new com.apple.mediaservices.amskit.bindings.MescalProviderAdaptor$sign$2
            r7 = 0
            r3 = r8
            r4 = r9
            r5 = r10
            r2 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7)
            com.apple.mediaservices.amskit.bindings.TaskKt.launchCatching(r0, r6, r1)
            com.apple.mediaservices.amskit.bindings.DataBufferTask r8 = r6.takeTask()
            java.lang.String r9 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r8, r9)
            return r8
    }

    @Override // com.apple.mediaservices.amskit.bindings.MescalProviderImpl
    public com.apple.mediaservices.amskit.bindings.DataBufferTask sign(com.apple.mediaservices.amskit.bindings.DataBufferView r9, @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IBag r10, @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r11) {
            r8 = this;
            java.lang.String r0 = "data"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "bag"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "bundleInfoWrapper"
            kotlin.jvm.internal.l.g(r11, r0)
            com.apple.mediaservices.amskit.bindings.DataBufferTask$Completable r6 = com.apple.mediaservices.amskit.bindings.DataBufferTask.Completable.make()
            Nj.G r0 = r8.scope
            kotlin.jvm.internal.l.d(r6)
            com.apple.mediaservices.amskit.bindings.MescalProviderAdaptor$sign$1 r1 = new com.apple.mediaservices.amskit.bindings.MescalProviderAdaptor$sign$1
            r7 = 0
            r3 = r8
            r4 = r9
            r5 = r10
            r2 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7)
            com.apple.mediaservices.amskit.bindings.TaskKt.launchCatching(r0, r6, r1)
            com.apple.mediaservices.amskit.bindings.DataBufferTask r8 = r6.takeTask()
            java.lang.String r9 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r8, r9)
            return r8
    }
}
