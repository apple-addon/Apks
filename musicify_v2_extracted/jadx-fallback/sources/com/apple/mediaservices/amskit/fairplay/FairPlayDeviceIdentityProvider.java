package com.apple.mediaservices.amskit.fairplay;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J.\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/apple/mediaservices/amskit/fairplay/FairPlayDeviceIdentityProvider;", "Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;)V", "fairPlayDeviceIdentityProviderImpl", "Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;", "getFairPlayDeviceIdentityProviderImpl", "()Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;", "sign", "", "data", "bag", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bundleInfo", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "fairPlayDeviceIdentityType", "Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;", "([BLcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FairPlayDeviceIdentityProvider implements com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider {
    private final com.apple.mediaservices.amskit.AMSKit amsKit;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.fairplay.FairPlayDeviceIdentityProvider$sign$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.fairplay.FairPlayDeviceIdentityProvider", f = "FairPlayDeviceIdentityProvider.kt", l = {65}, m = "sign")
    public static final class AnonymousClass1 extends p150gi.c {
        java.lang.Object L$0;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.fairplay.FairPlayDeviceIdentityProvider this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.fairplay.FairPlayDeviceIdentityProvider r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.fairplay.FairPlayDeviceIdentityProvider.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                r6.result = r7
                int r7 = r6.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r7 = r7 | r0
                r6.label = r7
                com.apple.mediaservices.amskit.fairplay.FairPlayDeviceIdentityProvider r0 = r6.this$0
                r3 = 0
                r4 = 0
                r1 = 0
                r2 = 0
                r5 = r6
                java.lang.Object r6 = r0.sign(r1, r2, r3, r4, r5)
                return r6
        }
    }

    public FairPlayDeviceIdentityProvider(com.apple.mediaservices.amskit.AMSKit r2) {
            r1 = this;
            java.lang.String r0 = "amsKit"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.amsKit = r2
            return
    }

    private final com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderImpl getFairPlayDeviceIdentityProviderImpl() {
            r9 = this;
            com.apple.mediaservices.amskit.AMSKit r9 = r9.amsKit
            com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderImpl r9 = r9.getFairPlayDeviceIdentityProvider$AMSKit_fullRelease()
            if (r9 == 0) goto L9
            return r9
        L9:
            com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.notSupported
            com.apple.mediaservices.amskit.AMSException$Category r2 = com.apple.mediaservices.amskit.AMSException.Category.Generic
            r7 = 56
            r8 = 0
            java.lang.String r3 = "FPDI not implemented"
            r4 = 0
            r5 = 0
            r6 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            throw r0
    }

    @Override // com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider
    public java.lang.Object sign(byte[] r6, com.apple.mediaservices.amskit.bag.Bag r7, com.apple.mediaservices.amskit.AndroidBundleInfo r8, com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType r9, kotlin.coroutines.Continuation<? super byte[]> r10) {
            r5 = this;
            boolean r0 = r10 instanceof com.apple.mediaservices.amskit.fairplay.FairPlayDeviceIdentityProvider.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r10
            com.apple.mediaservices.amskit.fairplay.FairPlayDeviceIdentityProvider$sign$1 r0 = (com.apple.mediaservices.amskit.fairplay.FairPlayDeviceIdentityProvider.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.fairplay.FairPlayDeviceIdentityProvider$sign$1 r0 = new com.apple.mediaservices.amskit.fairplay.FairPlayDeviceIdentityProvider$sign$1
            r0.<init>(r5, r10)
        L18:
            java.lang.Object r10 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.L$0
            java.lang.AutoCloseable r5 = (java.lang.AutoCloseable) r5
            p020ai.r.b(r10)     // Catch: java.lang.Throwable -> L2b
            goto L6a
        L2b:
            r6 = move-exception
            goto L7d
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            p020ai.r.b(r10)
            com.apple.mediaservices.amskit.bindings.DataBuffer r10 = new com.apple.mediaservices.amskit.bindings.DataBuffer
            r10.<init>(r6)
            com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderImpl r5 = r5.getFairPlayDeviceIdentityProviderImpl()     // Catch: java.lang.Throwable -> L7b
            java.lang.String r6 = "null cannot be cast to non-null type com.apple.mediaservices.amskit.bag.BagImpl"
            kotlin.jvm.internal.l.e(r7, r6)     // Catch: java.lang.Throwable -> L7b
            com.apple.mediaservices.amskit.bag.BagImpl r7 = (com.apple.mediaservices.amskit.bag.BagImpl) r7     // Catch: java.lang.Throwable -> L7b
            com.apple.mediaservices.amskit.bindings.IBag r6 = r7.getBag()     // Catch: java.lang.Throwable -> L7b
            com.apple.mediaservices.amskit.bindings.BundleInfoWrapper$Companion r7 = com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.Companion     // Catch: java.lang.Throwable -> L7b
            com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r7 = r7.invoke(r8)     // Catch: java.lang.Throwable -> L7b
            com.apple.mediaservices.amskit.bindings.IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType r8 = r9.getValue$AMSKit_fullRelease()     // Catch: java.lang.Throwable -> L7b
            byte r8 = r8.value     // Catch: java.lang.Throwable -> L7b
            com.apple.mediaservices.amskit.bindings.DataBufferTask r6 = r5.sign(r10, r6, r7, r8)     // Catch: java.lang.Throwable -> L7b
            r0.L$0 = r10     // Catch: java.lang.Throwable -> L7b
            r0.label = r3     // Catch: java.lang.Throwable -> L7b
            java.lang.Object r5 = r6.await(r5, r0)     // Catch: java.lang.Throwable -> L7b
            if (r5 != r1) goto L67
            return r1
        L67:
            r4 = r10
            r10 = r5
            r5 = r4
        L6a:
            com.apple.mediaservices.amskit.bindings.Expected r10 = (com.apple.mediaservices.amskit.bindings.Expected) r10     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r6 = r10.getOrThrow()     // Catch: java.lang.Throwable -> L2b
            com.apple.mediaservices.amskit.bindings.DataBuffer r6 = (com.apple.mediaservices.amskit.bindings.DataBuffer) r6     // Catch: java.lang.Throwable -> L2b
            byte[] r6 = r6.getData()     // Catch: java.lang.Throwable -> L2b
            r7 = 0
            N5.b0.b(r5, r7)
            return r6
        L7b:
            r6 = move-exception
            r5 = r10
        L7d:
            throw r6     // Catch: java.lang.Throwable -> L7e
        L7e:
            r7 = move-exception
            N5.b0.b(r5, r6)
            throw r7
    }
}
