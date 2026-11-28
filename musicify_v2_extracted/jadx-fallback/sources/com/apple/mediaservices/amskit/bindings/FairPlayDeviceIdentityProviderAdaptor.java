package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderAdaptor;", "Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;", "provider", "<init>", "(LNj/G;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;)V", "Lcom/apple/mediaservices/amskit/bindings/DataBufferView;", "data", "Lcom/apple/mediaservices/amskit/bindings/IBag;", "bag", "Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;", "bundleInfoWrapper", "", "type", "Lcom/apple/mediaservices/amskit/bindings/DataBufferTask;", "sign", "(Lcom/apple/mediaservices/amskit/bindings/DataBufferView;Lcom/apple/mediaservices/amskit/bindings/IBag;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;B)Lcom/apple/mediaservices/amskit/bindings/DataBufferTask;", "LNj/G;", "getScope", "()LNj/G;", "Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;", "getProvider", "()Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FairPlayDeviceIdentityProviderAdaptor extends com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderImpl {
    private final com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider provider;
    private final Nj.G scope;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderAdaptor$sign$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderAdaptor$sign$1", f = "FairPlayDeviceIdentityProviderImpl.kt", l = {88}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.IBag $bag;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.BundleInfoWrapper $bundleInfoWrapper;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.DataBufferView $data;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.DataBufferTask.Completable $task;
        final /* synthetic */ byte $type;
        int label;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderAdaptor this$0;

        public AnonymousClass1(byte r1, com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderAdaptor r2, com.apple.mediaservices.amskit.bindings.DataBufferView r3, com.apple.mediaservices.amskit.bindings.IBag r4, com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r5, com.apple.mediaservices.amskit.bindings.DataBufferTask.Completable r6, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderAdaptor.AnonymousClass1> r7) {
                r0 = this;
                r0.$type = r1
                r0.this$0 = r2
                r0.$data = r3
                r0.$bag = r4
                r0.$bundleInfoWrapper = r5
                r0.$task = r6
                r1 = 2
                r0.<init>(r1, r7)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r9, kotlin.coroutines.Continuation<?> r10) {
                r8 = this;
                com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderAdaptor$sign$1 r0 = new com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderAdaptor$sign$1
                byte r1 = r8.$type
                com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderAdaptor r2 = r8.this$0
                com.apple.mediaservices.amskit.bindings.DataBufferView r3 = r8.$data
                com.apple.mediaservices.amskit.bindings.IBag r4 = r8.$bag
                com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r5 = r8.$bundleInfoWrapper
                com.apple.mediaservices.amskit.bindings.DataBufferTask$Completable r6 = r8.$task
                r7 = r10
                r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderAdaptor$sign$1 r0 = (com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderAdaptor.AnonymousClass1) r0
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
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                r10 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r10.label
                r2 = 1
                if (r1 == 0) goto L16
                if (r1 != r2) goto Le
                p020ai.r.b(r11)
                r9 = r10
                goto L62
            Le:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L16:
                p020ai.r.b(r11)
                hi.a r11 = com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType.getEntries()
                byte r1 = r10.$type
                java.util.Iterator r11 = r11.iterator()
            L23:
                boolean r3 = r11.hasNext()
                if (r3 == 0) goto L39
                java.lang.Object r3 = r11.next()
                r4 = r3
                com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType r4 = (com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType) r4
                com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType r4 = r4.getValue$AMSKit_fullRelease()
                byte r4 = r4.value
                if (r4 != r1) goto L23
                goto L3a
            L39:
                r3 = 0
            L3a:
                r8 = r3
                com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType r8 = (com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType) r8
                if (r8 == 0) goto L76
                com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderAdaptor r11 = r10.this$0
                com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider r4 = r11.getProvider()
                com.apple.mediaservices.amskit.bindings.DataBufferView r11 = r10.$data
                byte[] r5 = r11.getData()
                com.apple.mediaservices.amskit.bag.BagImpl r6 = new com.apple.mediaservices.amskit.bag.BagImpl
                com.apple.mediaservices.amskit.bindings.IBag r11 = r10.$bag
                r6.<init>(r11)
                com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r11 = r10.$bundleInfoWrapper
                com.apple.mediaservices.amskit.AndroidBundleInfo r7 = r11.toAndroidBundleInfo()
                r10.label = r2
                r9 = r10
                java.lang.Object r11 = r4.sign(r5, r6, r7, r8, r9)
                if (r11 != r0) goto L62
                return r0
            L62:
                byte[] r11 = (byte[]) r11
                com.apple.mediaservices.amskit.bindings.DataBuffer r10 = new com.apple.mediaservices.amskit.bindings.DataBuffer
                r10.<init>(r11)
                com.apple.mediaservices.amskit.bindings.ExpectedDataBuffer r11 = new com.apple.mediaservices.amskit.bindings.ExpectedDataBuffer
                r11.<init>(r10)
                com.apple.mediaservices.amskit.bindings.DataBufferTask$Completable r10 = r9.$task
                r10.complete(r11)
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
            L76:
                r9 = r10
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.StringBuilder r11 = new java.lang.StringBuilder
                java.lang.String r0 = "Unknown enum type for FPDIType "
                r11.<init>(r0)
                byte r0 = r9.$type
                r11.append(r0)
                java.lang.String r11 = r11.toString()
                java.lang.String r11 = r11.toString()
                r10.<init>(r11)
                throw r10
        }
    }

    public FairPlayDeviceIdentityProviderAdaptor(Nj.G r2, com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider r3) {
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

    public final com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider getProvider() {
            r0 = this;
            com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider r0 = r0.provider
            return r0
    }

    public final Nj.G getScope() {
            r0 = this;
            Nj.G r0 = r0.scope
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderImpl
    public com.apple.mediaservices.amskit.bindings.DataBufferTask sign(com.apple.mediaservices.amskit.bindings.DataBufferView r10, com.apple.mediaservices.amskit.bindings.IBag r11, com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r12, byte r13) {
            r9 = this;
            java.lang.String r0 = "data"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "bag"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "bundleInfoWrapper"
            kotlin.jvm.internal.l.g(r12, r0)
            com.apple.mediaservices.amskit.bindings.DataBufferTask$Completable r7 = com.apple.mediaservices.amskit.bindings.DataBufferTask.Completable.make()
            Nj.G r0 = r9.scope
            kotlin.jvm.internal.l.d(r7)
            com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderAdaptor$sign$1 r1 = new com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderAdaptor$sign$1
            r8 = 0
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r2 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            com.apple.mediaservices.amskit.bindings.TaskKt.launchCatching(r0, r7, r1)
            com.apple.mediaservices.amskit.bindings.DataBufferTask r9 = r7.takeTask()
            java.lang.String r10 = "takeTask(...)"
            kotlin.jvm.internal.l.f(r9, r10)
            return r9
    }
}
