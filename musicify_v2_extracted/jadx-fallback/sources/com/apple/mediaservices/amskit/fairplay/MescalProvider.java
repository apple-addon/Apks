package com.apple.mediaservices.amskit.fairplay;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0011J&\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/apple/mediaservices/amskit/fairplay/MescalProvider;", "Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;)V", "mescalProviderImpl", "Lcom/apple/mediaservices/amskit/bindings/MescalProviderImpl;", "getMescalProviderImpl", "()Lcom/apple/mediaservices/amskit/bindings/MescalProviderImpl;", "sign", "", "data", "bag", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bundleInfo", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "([BLcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reason", "Lcom/apple/mediaservices/amskit/fairplay/PrimeReason;", "(Lcom/apple/mediaservices/amskit/fairplay/PrimeReason;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MescalProvider implements com.apple.mediaservices.amskit.fairplay.IMescalProvider {
    private final com.apple.mediaservices.amskit.AMSKit amsKit;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.fairplay.MescalProvider$sign$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.fairplay.MescalProvider", f = "MescalProvider.kt", l = {38}, m = "sign")
    public static final class AnonymousClass1 extends p150gi.c {
        java.lang.Object L$0;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.fairplay.MescalProvider this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.fairplay.MescalProvider r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.fairplay.MescalProvider.AnonymousClass1> r2) {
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
                com.apple.mediaservices.amskit.fairplay.MescalProvider r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.sign(r0, r0, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.fairplay.MescalProvider$sign$3, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.fairplay.MescalProvider", f = "MescalProvider.kt", l = {51}, m = "sign")
    public static final class AnonymousClass3 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.fairplay.MescalProvider this$0;

        public AnonymousClass3(com.apple.mediaservices.amskit.fairplay.MescalProvider r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.fairplay.MescalProvider.AnonymousClass3> r2) {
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
                com.apple.mediaservices.amskit.fairplay.MescalProvider r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.sign(r0, r0, r0, r1)
                return r1
        }
    }

    public MescalProvider(com.apple.mediaservices.amskit.AMSKit r2) {
            r1 = this;
            java.lang.String r0 = "amsKit"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.amsKit = r2
            return
    }

    private final com.apple.mediaservices.amskit.bindings.MescalProviderImpl getMescalProviderImpl() {
            r1 = this;
            com.apple.mediaservices.amskit.AMSKit r1 = r1.amsKit
            com.apple.mediaservices.amskit.bindings.MescalProviderImpl r1 = r1.getMescalProvider$AMSKit_fullRelease()
            java.lang.String r0 = "<get-mescalProvider>(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    @Override // com.apple.mediaservices.amskit.fairplay.IMescalProvider
    public java.lang.Object sign(com.apple.mediaservices.amskit.fairplay.PrimeReason r5, com.apple.mediaservices.amskit.bag.Bag r6, com.apple.mediaservices.amskit.AndroidBundleInfo r7, kotlin.coroutines.Continuation<? super byte[]> r8) {
            r4 = this;
            boolean r0 = r8 instanceof com.apple.mediaservices.amskit.fairplay.MescalProvider.AnonymousClass3
            if (r0 == 0) goto L13
            r0 = r8
            com.apple.mediaservices.amskit.fairplay.MescalProvider$sign$3 r0 = (com.apple.mediaservices.amskit.fairplay.MescalProvider.AnonymousClass3) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.fairplay.MescalProvider$sign$3 r0 = new com.apple.mediaservices.amskit.fairplay.MescalProvider$sign$3
            r0.<init>(r4, r8)
        L18:
            java.lang.Object r8 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r8)
            goto L5c
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r8)
            com.apple.mediaservices.amskit.bindings.MescalProviderImpl r8 = r4.getMescalProviderImpl()
            byte r5 = r5.getValue$AMSKit_fullRelease()
            java.lang.String r2 = "null cannot be cast to non-null type com.apple.mediaservices.amskit.bag.BagImpl"
            kotlin.jvm.internal.l.e(r6, r2)
            com.apple.mediaservices.amskit.bag.BagImpl r6 = (com.apple.mediaservices.amskit.bag.BagImpl) r6
            com.apple.mediaservices.amskit.bindings.IBag r6 = r6.getBag()
            com.apple.mediaservices.amskit.bindings.BundleInfoWrapper$Companion r2 = com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.Companion
            com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r7 = r2.invoke(r7)
            com.apple.mediaservices.amskit.bindings.DataBufferTask r5 = r8.sign(r5, r6, r7)
            com.apple.mediaservices.amskit.bindings.MescalProviderImpl r4 = r4.getMescalProviderImpl()
            r0.label = r3
            java.lang.Object r8 = r5.await(r4, r0)
            if (r8 != r1) goto L5c
            return r1
        L5c:
            com.apple.mediaservices.amskit.bindings.Expected r8 = (com.apple.mediaservices.amskit.bindings.Expected) r8
            java.lang.Object r4 = r8.getOrThrow()
            com.apple.mediaservices.amskit.bindings.DataBuffer r4 = (com.apple.mediaservices.amskit.bindings.DataBuffer) r4
            byte[] r4 = r4.getData()
            return r4
    }

    @Override // com.apple.mediaservices.amskit.fairplay.IMescalProvider
    public java.lang.Object sign(byte[] r6, com.apple.mediaservices.amskit.bag.Bag r7, com.apple.mediaservices.amskit.AndroidBundleInfo r8, kotlin.coroutines.Continuation<? super byte[]> r9) {
            r5 = this;
            boolean r0 = r9 instanceof com.apple.mediaservices.amskit.fairplay.MescalProvider.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r9
            com.apple.mediaservices.amskit.fairplay.MescalProvider$sign$1 r0 = (com.apple.mediaservices.amskit.fairplay.MescalProvider.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.fairplay.MescalProvider$sign$1 r0 = new com.apple.mediaservices.amskit.fairplay.MescalProvider$sign$1
            r0.<init>(r5, r9)
        L18:
            java.lang.Object r9 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.L$0
            java.lang.AutoCloseable r5 = (java.lang.AutoCloseable) r5
            p020ai.r.b(r9)     // Catch: java.lang.Throwable -> L2b
            goto L68
        L2b:
            r6 = move-exception
            goto L79
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            p020ai.r.b(r9)
            com.apple.mediaservices.amskit.bindings.DataBuffer r9 = new com.apple.mediaservices.amskit.bindings.DataBuffer
            r9.<init>(r6)
            com.apple.mediaservices.amskit.bindings.MescalProviderImpl r6 = r5.getMescalProviderImpl()     // Catch: java.lang.Throwable -> L7b
            java.lang.String r2 = "null cannot be cast to non-null type com.apple.mediaservices.amskit.bag.BagImpl"
            kotlin.jvm.internal.l.e(r7, r2)     // Catch: java.lang.Throwable -> L7b
            com.apple.mediaservices.amskit.bag.BagImpl r7 = (com.apple.mediaservices.amskit.bag.BagImpl) r7     // Catch: java.lang.Throwable -> L7b
            com.apple.mediaservices.amskit.bindings.IBag r7 = r7.getBag()     // Catch: java.lang.Throwable -> L7b
            com.apple.mediaservices.amskit.bindings.BundleInfoWrapper$Companion r2 = com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.Companion     // Catch: java.lang.Throwable -> L7b
            com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r8 = r2.invoke(r8)     // Catch: java.lang.Throwable -> L7b
            com.apple.mediaservices.amskit.bindings.DataBufferTask r6 = r6.sign(r9, r7, r8)     // Catch: java.lang.Throwable -> L7b
            com.apple.mediaservices.amskit.bindings.MescalProviderImpl r5 = r5.getMescalProviderImpl()     // Catch: java.lang.Throwable -> L7b
            r0.L$0 = r9     // Catch: java.lang.Throwable -> L7b
            r0.label = r3     // Catch: java.lang.Throwable -> L7b
            java.lang.Object r5 = r6.await(r5, r0)     // Catch: java.lang.Throwable -> L7b
            if (r5 != r1) goto L65
            return r1
        L65:
            r4 = r9
            r9 = r5
            r5 = r4
        L68:
            com.apple.mediaservices.amskit.bindings.Expected r9 = (com.apple.mediaservices.amskit.bindings.Expected) r9     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r6 = r9.getOrThrow()     // Catch: java.lang.Throwable -> L2b
            com.apple.mediaservices.amskit.bindings.DataBuffer r6 = (com.apple.mediaservices.amskit.bindings.DataBuffer) r6     // Catch: java.lang.Throwable -> L2b
            byte[] r6 = r6.getData()     // Catch: java.lang.Throwable -> L2b
            r7 = 0
            N5.b0.b(r5, r7)
            return r6
        L79:
            r9 = r5
            goto L7d
        L7b:
            r5 = move-exception
            r6 = r5
        L7d:
            throw r6     // Catch: java.lang.Throwable -> L7e
        L7e:
            r5 = move-exception
            N5.b0.b(r9, r6)
            throw r5
    }
}
