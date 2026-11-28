package com.apple.mediaservices.amskit.fairplay;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\n\u0010\u000bJ>\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0096@¢\u0006\u0004\b\u0018\u0010\u0019J>\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00170\b2\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJ\u001e\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00170\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u001f\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u001c\u0010&\u001a\n #*\u0004\u0018\u00010\"0\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lcom/apple/mediaservices/amskit/fairplay/AnisetteProvider;", "Lcom/apple/mediaservices/amskit/fairplay/IAnisetteProvider;", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;)V", "Lai/z;", "dsid", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$OTPResponse;", "request-4PLdz1A", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "request", "", "sim", "Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;", "identity", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$AnisetteType;", "type", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bag", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "bundleInfo", "", "synchronize", "([BLcom/apple/mediaservices/amskit/accounts/AccountIdentity;Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$AnisetteType;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "spim", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "account", "provisioning", "([BLcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$AnisetteType;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "eraseProvisioning-4PLdz1A", "eraseProvisioning", "Lcom/apple/mediaservices/amskit/AMSKit;", "Lcom/apple/mediaservices/amskit/bindings/IAnisetteProvider;", "kotlin.jvm.PlatformType", "getNative", "()Lcom/apple/mediaservices/amskit/bindings/IAnisetteProvider;", "native", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AnisetteProvider implements com.apple.mediaservices.amskit.fairplay.IAnisetteProvider {
    private final com.apple.mediaservices.amskit.AMSKit amsKit;

    public AnisetteProvider(com.apple.mediaservices.amskit.AMSKit r2) {
            r1 = this;
            java.lang.String r0 = "amsKit"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.amsKit = r2
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider.OTPResponse a(com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.OTPResponse r0) {
            com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider$OTPResponse r0 = request_4PLdz1A$lambda$0(r0)
            return r0
    }

    private final com.apple.mediaservices.amskit.bindings.IAnisetteProvider getNative() {
            r0 = this;
            com.apple.mediaservices.amskit.AMSKit r0 = r0.amsKit
            com.apple.mediaservices.amskit.bindings.IAnisetteProvider r0 = r0.getAnisetteProvider$AMSKit_fullRelease()
            return r0
    }

    private static final com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider.OTPResponse request_4PLdz1A$lambda$0(com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.OTPResponse r2) {
            com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider$OTPResponse r0 = new com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider$OTPResponse
            com.apple.mediaservices.amskit.bindings.DataBuffer r1 = r2.mid()
            byte[] r1 = r1.getData()
            com.apple.mediaservices.amskit.bindings.DataBuffer r2 = r2.otp()
            byte[] r2 = r2.getData()
            r0.<init>(r1, r2)
            return r0
    }

    @Override // com.apple.mediaservices.amskit.fairplay.IAnisetteProvider
    /* JADX INFO: renamed from: eraseProvisioning-4PLdz1A, reason: not valid java name */
    public java.lang.Object mo215eraseProvisioning4PLdz1A(long r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r4) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.IAnisetteProvider r0 = r1.getNative()
            com.apple.mediaservices.amskit.bindings.UnitTask r2 = r0.eraseProvisioningNormally(r2)
            com.apple.mediaservices.amskit.bindings.IAnisetteProvider r1 = r1.getNative()
            java.lang.Object r1 = r2.await(r1, r4)
            return r1
    }

    @Override // com.apple.mediaservices.amskit.fairplay.IAnisetteProvider
    public java.lang.Object provisioning(byte[] r8, com.apple.mediaservices.amskit.accounts.MediaAccount r9, com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnisetteType r10, com.apple.mediaservices.amskit.bag.Bag r11, com.apple.mediaservices.amskit.AndroidBundleInfo r12, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r13) {
            r7 = this;
            com.apple.mediaservices.amskit.bindings.IAnisetteProvider r0 = r7.getNative()
            com.apple.mediaservices.amskit.AMSKit r1 = r7.amsKit
            com.apple.mediaservices.amskit.bindings.Session r1 = r1.getSessionOrThrow()
            com.apple.mediaservices.amskit.bindings.DataBuffer r2 = new com.apple.mediaservices.amskit.bindings.DataBuffer
            r2.<init>(r8)
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r3 = r9.getInternal$AMSKit_fullRelease()
            byte r4 = r10.getValue$AMSKit_fullRelease()
            java.lang.String r8 = "null cannot be cast to non-null type com.apple.mediaservices.amskit.bag.BagImpl"
            kotlin.jvm.internal.l.e(r11, r8)
            com.apple.mediaservices.amskit.bag.BagImpl r11 = (com.apple.mediaservices.amskit.bag.BagImpl) r11
            com.apple.mediaservices.amskit.bindings.IBag r5 = r11.getBag()
            com.apple.mediaservices.amskit.bindings.BundleInfoWrapper$Companion r8 = com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.Companion
            com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r6 = r8.invoke(r12)
            com.apple.mediaservices.amskit.bindings.UnitTask r8 = r0.provisionNormally(r1, r2, r3, r4, r5, r6)
            com.apple.mediaservices.amskit.bindings.IAnisetteProvider r7 = r7.getNative()
            java.lang.Object r7 = r8.await(r7, r13)
            return r7
    }

    @Override // com.apple.mediaservices.amskit.fairplay.IAnisetteProvider
    /* JADX INFO: renamed from: request-4PLdz1A, reason: not valid java name */
    public java.lang.Object mo216request4PLdz1A(long r5, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider.OTPResponse>> r7) {
            r4 = this;
            boolean r0 = r7 instanceof com.apple.mediaservices.amskit.fairplay.AnisetteProvider$request$1
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.mediaservices.amskit.fairplay.AnisetteProvider$request$1 r0 = (com.apple.mediaservices.amskit.fairplay.AnisetteProvider$request$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.fairplay.AnisetteProvider$request$1 r0 = new com.apple.mediaservices.amskit.fairplay.AnisetteProvider$request$1
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r7)
            goto L47
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r7)
            com.apple.mediaservices.amskit.bindings.IAnisetteProvider r7 = r4.getNative()
            com.apple.mediaservices.amskit.bindings.OTPResponseTask r5 = r7.requestNormally(r5)
            com.apple.mediaservices.amskit.bindings.IAnisetteProvider r4 = r4.getNative()
            r0.label = r3
            java.lang.Object r7 = r5.await(r4, r0)
            if (r7 != r1) goto L47
            return r1
        L47:
            com.apple.mediaservices.amskit.bindings.Expected r7 = (com.apple.mediaservices.amskit.bindings.Expected) r7
            K.Z0 r4 = new K.Z0
            r5 = 3
            r4.<init>(r5)
            com.apple.mediaservices.amskit.bindings.Expected r4 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r7, r4)
            return r4
    }

    @Override // com.apple.mediaservices.amskit.fairplay.IAnisetteProvider
    public java.lang.Object synchronize(byte[] r8, com.apple.mediaservices.amskit.accounts.AccountIdentity r9, com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnisetteType r10, com.apple.mediaservices.amskit.bag.Bag r11, com.apple.mediaservices.amskit.AndroidBundleInfo r12, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r13) {
            r7 = this;
            com.apple.mediaservices.amskit.bindings.IAnisetteProvider r0 = r7.getNative()
            com.apple.mediaservices.amskit.AMSKit r1 = r7.amsKit
            com.apple.mediaservices.amskit.bindings.Session r1 = r1.getSessionOrThrow()
            com.apple.mediaservices.amskit.bindings.DataBuffer r2 = new com.apple.mediaservices.amskit.bindings.DataBuffer
            r2.<init>(r8)
            com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r3 = r9.getNative$AMSKit_fullRelease()
            byte r4 = r10.getValue$AMSKit_fullRelease()
            java.lang.String r8 = "null cannot be cast to non-null type com.apple.mediaservices.amskit.bag.BagImpl"
            kotlin.jvm.internal.l.e(r11, r8)
            com.apple.mediaservices.amskit.bag.BagImpl r11 = (com.apple.mediaservices.amskit.bag.BagImpl) r11
            com.apple.mediaservices.amskit.bindings.IBag r5 = r11.getBag()
            com.apple.mediaservices.amskit.bindings.BundleInfoWrapper$Companion r8 = com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.Companion
            com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r6 = r8.invoke(r12)
            com.apple.mediaservices.amskit.bindings.UnitTask r8 = r0.synchronizeNormally(r1, r2, r3, r4, r5, r6)
            com.apple.mediaservices.amskit.bindings.IAnisetteProvider r7 = r7.getNative()
            java.lang.Object r7 = r8.await(r7, r13)
            return r7
    }
}
