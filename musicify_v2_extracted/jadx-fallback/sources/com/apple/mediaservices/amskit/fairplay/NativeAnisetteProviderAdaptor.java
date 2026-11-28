package com.apple.mediaservices.amskit.fairplay;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Name({"INativeAnisetteProvider"})
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\tH\u0016J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\rH\u0016J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\tH\u0016J \u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/apple/mediaservices/amskit/fairplay/NativeAnisetteProviderAdaptor;", "Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider;", "anisetteProvider", "Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;", "<init>", "(Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;)V", "request", "Lcom/apple/mediaservices/amskit/bindings/ExpectedOTPResponse;", "dsid", "", "synchronize", "Lcom/apple/mediaservices/amskit/bindings/ExpectedSyncResponse;", "sim", "Lcom/apple/mediaservices/amskit/bindings/DataBufferView;", "dispose", "", "sessionId", "startProvisioning", "Lcom/apple/mediaservices/amskit/bindings/ExpectedStartProvisionResponse;", "spim", "eraseProvisioning", "Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;", "finishProvisioning", "ptm", "tk", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NativeAnisetteProviderAdaptor extends com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider {
    private final com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider anisetteProvider;

    public NativeAnisetteProviderAdaptor(com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider r2) {
            r1 = this;
            java.lang.String r0 = "anisetteProvider"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.anisetteProvider = r2
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.OTPResponse L(com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider.OTPResponse r0) {
            com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider$OTPResponse r0 = request$lambda$3$lambda$2(r0)
            return r0
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.SyncResponse d0(com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider.SyncResponse r0) {
            com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider$SyncResponse r0 = synchronize$lambda$8$lambda$7(r0)
            return r0
    }

    private static final com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.OTPResponse request$lambda$3$lambda$2(com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider.OTPResponse r3) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider$OTPResponse r0 = new com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider$OTPResponse
            r0.<init>()
            com.apple.mediaservices.amskit.bindings.DataBuffer r1 = new com.apple.mediaservices.amskit.bindings.DataBuffer
            byte[] r2 = r3.getMid()
            r1.<init>(r2)
            r0.mid(r1)
            com.apple.mediaservices.amskit.bindings.DataBuffer r1 = new com.apple.mediaservices.amskit.bindings.DataBuffer
            byte[] r3 = r3.getOtp()
            r1.<init>(r3)
            r0.otp(r1)
            return r0
    }

    private static final com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.StartProvisionResponse startProvisioning$lambda$13$lambda$12(com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider.StartProvisionResponse r3) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider$StartProvisionResponse r0 = new com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider$StartProvisionResponse
            r0.<init>()
            long r1 = r3.m227getSessionIdsVKNKU()
            r0.sessionId(r1)
            com.apple.mediaservices.amskit.bindings.DataBuffer r1 = new com.apple.mediaservices.amskit.bindings.DataBuffer
            byte[] r3 = r3.getCpim()
            r1.<init>(r3)
            r0.cpim(r1)
            return r0
    }

    private static final com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.SyncResponse synchronize$lambda$8$lambda$7(com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider.SyncResponse r3) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider$SyncResponse r0 = new com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider$SyncResponse
            r0.<init>()
            com.apple.mediaservices.amskit.bindings.DataBuffer r1 = new com.apple.mediaservices.amskit.bindings.DataBuffer
            byte[] r2 = r3.getMid()
            r1.<init>(r2)
            r0.mid(r1)
            com.apple.mediaservices.amskit.bindings.DataBuffer r1 = new com.apple.mediaservices.amskit.bindings.DataBuffer
            byte[] r3 = r3.getSrm()
            r1.<init>(r3)
            r0.srm(r1)
            return r0
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.StartProvisionResponse u(com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider.StartProvisionResponse r0) {
            com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider$StartProvisionResponse r0 = startProvisioning$lambda$13$lambda$12(r0)
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider
    public void dispose(long r1) {
            r0 = this;
            com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider r0 = r0.anisetteProvider
            r0.mo217disposeVKZWuLQ(r1)
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider
    public com.apple.mediaservices.amskit.bindings.ExpectedUnit eraseProvisioning(long r2) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider r1 = r1.anisetteProvider     // Catch: java.lang.Throwable -> L36
            com.apple.mediaservices.amskit.bindings.Expected r1 = r1.mo218eraseProvisioningVKZWuLQ(r2)     // Catch: java.lang.Throwable -> L36
            boolean r2 = r1 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure     // Catch: java.lang.Throwable -> L36
            if (r2 == 0) goto L1e
            com.apple.mediaservices.amskit.bindings.Error$Companion r2 = com.apple.mediaservices.amskit.bindings.Error.Companion     // Catch: java.lang.Throwable -> L36
            com.apple.mediaservices.amskit.bindings.Expected$Failure r1 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r1     // Catch: java.lang.Throwable -> L36
            com.apple.mediaservices.amskit.AMSException r1 = r1.getException()     // Catch: java.lang.Throwable -> L36
            com.apple.mediaservices.amskit.bindings.Error r1 = r2.exceptionToError(r1)     // Catch: java.lang.Throwable -> L36
            com.apple.mediaservices.amskit.bindings.ExpectedUnit r2 = new com.apple.mediaservices.amskit.bindings.ExpectedUnit     // Catch: java.lang.Throwable -> L36
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L36
            return r2
        L1e:
            boolean r2 = r1 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success     // Catch: java.lang.Throwable -> L36
            if (r2 == 0) goto L30
            com.apple.mediaservices.amskit.bindings.Expected$Success r1 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r1     // Catch: java.lang.Throwable -> L36
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> L36
            kotlin.Unit r1 = (kotlin.Unit) r1     // Catch: java.lang.Throwable -> L36
            com.apple.mediaservices.amskit.bindings.ExpectedUnit r2 = new com.apple.mediaservices.amskit.bindings.ExpectedUnit     // Catch: java.lang.Throwable -> L36
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L36
            return r2
        L30:
            ai.n r1 = new ai.n     // Catch: java.lang.Throwable -> L36
            r1.<init>()     // Catch: java.lang.Throwable -> L36
            throw r1     // Catch: java.lang.Throwable -> L36
        L36:
            r1 = move-exception
            com.apple.mediaservices.amskit.bindings.Error$Companion r2 = com.apple.mediaservices.amskit.bindings.Error.Companion
            com.apple.mediaservices.amskit.bindings.Error r1 = r2.exceptionToError(r1)
            com.apple.mediaservices.amskit.bindings.ExpectedUnit r2 = new com.apple.mediaservices.amskit.bindings.ExpectedUnit
            r2.<init>(r1)
            return r2
    }

    @Override // com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider
    public com.apple.mediaservices.amskit.bindings.ExpectedUnit finishProvisioning(long r2, com.apple.mediaservices.amskit.bindings.DataBufferView r4, com.apple.mediaservices.amskit.bindings.DataBufferView r5) {
            r1 = this;
            java.lang.String r0 = "ptm"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "tk"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider r1 = r1.anisetteProvider     // Catch: java.lang.Throwable -> L48
            byte[] r4 = r4.getData()     // Catch: java.lang.Throwable -> L48
            byte[] r5 = r5.getData()     // Catch: java.lang.Throwable -> L48
            com.apple.mediaservices.amskit.bindings.Expected r1 = r1.mo219finishProvisioningE0BElUM(r2, r4, r5)     // Catch: java.lang.Throwable -> L48
            boolean r2 = r1 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure     // Catch: java.lang.Throwable -> L48
            if (r2 == 0) goto L30
            com.apple.mediaservices.amskit.bindings.Error$Companion r2 = com.apple.mediaservices.amskit.bindings.Error.Companion     // Catch: java.lang.Throwable -> L48
            com.apple.mediaservices.amskit.bindings.Expected$Failure r1 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r1     // Catch: java.lang.Throwable -> L48
            com.apple.mediaservices.amskit.AMSException r1 = r1.getException()     // Catch: java.lang.Throwable -> L48
            com.apple.mediaservices.amskit.bindings.Error r1 = r2.exceptionToError(r1)     // Catch: java.lang.Throwable -> L48
            com.apple.mediaservices.amskit.bindings.ExpectedUnit r2 = new com.apple.mediaservices.amskit.bindings.ExpectedUnit     // Catch: java.lang.Throwable -> L48
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L48
            return r2
        L30:
            boolean r2 = r1 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success     // Catch: java.lang.Throwable -> L48
            if (r2 == 0) goto L42
            com.apple.mediaservices.amskit.bindings.Expected$Success r1 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r1     // Catch: java.lang.Throwable -> L48
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> L48
            kotlin.Unit r1 = (kotlin.Unit) r1     // Catch: java.lang.Throwable -> L48
            com.apple.mediaservices.amskit.bindings.ExpectedUnit r2 = new com.apple.mediaservices.amskit.bindings.ExpectedUnit     // Catch: java.lang.Throwable -> L48
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L48
            return r2
        L42:
            ai.n r1 = new ai.n     // Catch: java.lang.Throwable -> L48
            r1.<init>()     // Catch: java.lang.Throwable -> L48
            throw r1     // Catch: java.lang.Throwable -> L48
        L48:
            r1 = move-exception
            com.apple.mediaservices.amskit.bindings.Error$Companion r2 = com.apple.mediaservices.amskit.bindings.Error.Companion
            com.apple.mediaservices.amskit.bindings.Error r1 = r2.exceptionToError(r1)
            com.apple.mediaservices.amskit.bindings.ExpectedUnit r2 = new com.apple.mediaservices.amskit.bindings.ExpectedUnit
            r2.<init>(r1)
            return r2
    }

    @Override // com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider
    public com.apple.mediaservices.amskit.bindings.ExpectedOTPResponse request(long r2) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider r1 = r1.anisetteProvider     // Catch: java.lang.Throwable -> L40
            com.apple.mediaservices.amskit.bindings.Expected r1 = r1.mo220requestVKZWuLQ(r2)     // Catch: java.lang.Throwable -> L40
            K.f1 r2 = new K.f1     // Catch: java.lang.Throwable -> L40
            r3 = 3
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L40
            com.apple.mediaservices.amskit.bindings.Expected r1 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r1, r2)     // Catch: java.lang.Throwable -> L40
            boolean r2 = r1 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure     // Catch: java.lang.Throwable -> L40
            if (r2 == 0) goto L28
            com.apple.mediaservices.amskit.bindings.Error$Companion r2 = com.apple.mediaservices.amskit.bindings.Error.Companion     // Catch: java.lang.Throwable -> L40
            com.apple.mediaservices.amskit.bindings.Expected$Failure r1 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r1     // Catch: java.lang.Throwable -> L40
            com.apple.mediaservices.amskit.AMSException r1 = r1.getException()     // Catch: java.lang.Throwable -> L40
            com.apple.mediaservices.amskit.bindings.Error r1 = r2.exceptionToError(r1)     // Catch: java.lang.Throwable -> L40
            com.apple.mediaservices.amskit.bindings.ExpectedOTPResponse r2 = new com.apple.mediaservices.amskit.bindings.ExpectedOTPResponse     // Catch: java.lang.Throwable -> L40
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L40
            return r2
        L28:
            boolean r2 = r1 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success     // Catch: java.lang.Throwable -> L40
            if (r2 == 0) goto L3a
            com.apple.mediaservices.amskit.bindings.Expected$Success r1 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r1     // Catch: java.lang.Throwable -> L40
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> L40
            com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider$OTPResponse r1 = (com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.OTPResponse) r1     // Catch: java.lang.Throwable -> L40
            com.apple.mediaservices.amskit.bindings.ExpectedOTPResponse r2 = new com.apple.mediaservices.amskit.bindings.ExpectedOTPResponse     // Catch: java.lang.Throwable -> L40
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L40
            return r2
        L3a:
            ai.n r1 = new ai.n     // Catch: java.lang.Throwable -> L40
            r1.<init>()     // Catch: java.lang.Throwable -> L40
            throw r1     // Catch: java.lang.Throwable -> L40
        L40:
            r1 = move-exception
            com.apple.mediaservices.amskit.bindings.Error$Companion r2 = com.apple.mediaservices.amskit.bindings.Error.Companion
            com.apple.mediaservices.amskit.bindings.Error r1 = r2.exceptionToError(r1)
            com.apple.mediaservices.amskit.bindings.ExpectedOTPResponse r2 = new com.apple.mediaservices.amskit.bindings.ExpectedOTPResponse
            r2.<init>(r1)
            return r2
    }

    @Override // com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider
    public com.apple.mediaservices.amskit.bindings.ExpectedStartProvisionResponse startProvisioning(long r2, com.apple.mediaservices.amskit.bindings.DataBufferView r4) {
            r1 = this;
            java.lang.String r0 = "spim"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider r1 = r1.anisetteProvider     // Catch: java.lang.Throwable -> L49
            byte[] r4 = r4.getData()     // Catch: java.lang.Throwable -> L49
            com.apple.mediaservices.amskit.bindings.Expected r1 = r1.mo221startProvisioning4PLdz1A(r2, r4)     // Catch: java.lang.Throwable -> L49
            I.U0 r2 = new I.U0     // Catch: java.lang.Throwable -> L49
            r3 = 5
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L49
            com.apple.mediaservices.amskit.bindings.Expected r1 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r1, r2)     // Catch: java.lang.Throwable -> L49
            boolean r2 = r1 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure     // Catch: java.lang.Throwable -> L49
            if (r2 == 0) goto L31
            com.apple.mediaservices.amskit.bindings.Error$Companion r2 = com.apple.mediaservices.amskit.bindings.Error.Companion     // Catch: java.lang.Throwable -> L49
            com.apple.mediaservices.amskit.bindings.Expected$Failure r1 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r1     // Catch: java.lang.Throwable -> L49
            com.apple.mediaservices.amskit.AMSException r1 = r1.getException()     // Catch: java.lang.Throwable -> L49
            com.apple.mediaservices.amskit.bindings.Error r1 = r2.exceptionToError(r1)     // Catch: java.lang.Throwable -> L49
            com.apple.mediaservices.amskit.bindings.ExpectedStartProvisionResponse r2 = new com.apple.mediaservices.amskit.bindings.ExpectedStartProvisionResponse     // Catch: java.lang.Throwable -> L49
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L49
            return r2
        L31:
            boolean r2 = r1 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success     // Catch: java.lang.Throwable -> L49
            if (r2 == 0) goto L43
            com.apple.mediaservices.amskit.bindings.Expected$Success r1 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r1     // Catch: java.lang.Throwable -> L49
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> L49
            com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider$StartProvisionResponse r1 = (com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.StartProvisionResponse) r1     // Catch: java.lang.Throwable -> L49
            com.apple.mediaservices.amskit.bindings.ExpectedStartProvisionResponse r2 = new com.apple.mediaservices.amskit.bindings.ExpectedStartProvisionResponse     // Catch: java.lang.Throwable -> L49
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L49
            return r2
        L43:
            ai.n r1 = new ai.n     // Catch: java.lang.Throwable -> L49
            r1.<init>()     // Catch: java.lang.Throwable -> L49
            throw r1     // Catch: java.lang.Throwable -> L49
        L49:
            r1 = move-exception
            com.apple.mediaservices.amskit.bindings.Error$Companion r2 = com.apple.mediaservices.amskit.bindings.Error.Companion
            com.apple.mediaservices.amskit.bindings.Error r1 = r2.exceptionToError(r1)
            com.apple.mediaservices.amskit.bindings.ExpectedStartProvisionResponse r2 = new com.apple.mediaservices.amskit.bindings.ExpectedStartProvisionResponse
            r2.<init>(r1)
            return r2
    }

    @Override // com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider
    public com.apple.mediaservices.amskit.bindings.ExpectedSyncResponse synchronize(long r2, com.apple.mediaservices.amskit.bindings.DataBufferView r4) {
            r1 = this;
            java.lang.String r0 = "sim"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.mediaservices.amskit.bindings.Expected$Companion r0 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            byte[] r4 = r4.getData()     // Catch: java.lang.Throwable -> L49
            com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider r1 = r1.anisetteProvider     // Catch: java.lang.Throwable -> L49
            com.apple.mediaservices.amskit.bindings.Expected r1 = r1.mo222synchronize4PLdz1A(r2, r4)     // Catch: java.lang.Throwable -> L49
            Ba.q r2 = new Ba.q     // Catch: java.lang.Throwable -> L49
            r3 = 5
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L49
            com.apple.mediaservices.amskit.bindings.Expected r1 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r1, r2)     // Catch: java.lang.Throwable -> L49
            boolean r2 = r1 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure     // Catch: java.lang.Throwable -> L49
            if (r2 == 0) goto L31
            com.apple.mediaservices.amskit.bindings.Error$Companion r2 = com.apple.mediaservices.amskit.bindings.Error.Companion     // Catch: java.lang.Throwable -> L49
            com.apple.mediaservices.amskit.bindings.Expected$Failure r1 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r1     // Catch: java.lang.Throwable -> L49
            com.apple.mediaservices.amskit.AMSException r1 = r1.getException()     // Catch: java.lang.Throwable -> L49
            com.apple.mediaservices.amskit.bindings.Error r1 = r2.exceptionToError(r1)     // Catch: java.lang.Throwable -> L49
            com.apple.mediaservices.amskit.bindings.ExpectedSyncResponse r2 = new com.apple.mediaservices.amskit.bindings.ExpectedSyncResponse     // Catch: java.lang.Throwable -> L49
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L49
            return r2
        L31:
            boolean r2 = r1 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success     // Catch: java.lang.Throwable -> L49
            if (r2 == 0) goto L43
            com.apple.mediaservices.amskit.bindings.Expected$Success r1 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r1     // Catch: java.lang.Throwable -> L49
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> L49
            com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider$SyncResponse r1 = (com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.SyncResponse) r1     // Catch: java.lang.Throwable -> L49
            com.apple.mediaservices.amskit.bindings.ExpectedSyncResponse r2 = new com.apple.mediaservices.amskit.bindings.ExpectedSyncResponse     // Catch: java.lang.Throwable -> L49
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L49
            return r2
        L43:
            ai.n r1 = new ai.n     // Catch: java.lang.Throwable -> L49
            r1.<init>()     // Catch: java.lang.Throwable -> L49
            throw r1     // Catch: java.lang.Throwable -> L49
        L49:
            r1 = move-exception
            com.apple.mediaservices.amskit.bindings.Error$Companion r2 = com.apple.mediaservices.amskit.bindings.Error.Companion
            com.apple.mediaservices.amskit.bindings.Error r1 = r2.exceptionToError(r1)
            com.apple.mediaservices.amskit.bindings.ExpectedSyncResponse r2 = new com.apple.mediaservices.amskit.bindings.ExpectedSyncResponse
            r2.<init>(r1)
            return r2
    }
}
