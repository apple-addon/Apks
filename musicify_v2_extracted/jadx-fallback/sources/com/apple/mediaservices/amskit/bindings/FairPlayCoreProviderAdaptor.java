package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/FairPlayCoreProviderAdaptor;", "Lcom/apple/mediaservices/amskit/bindings/FairPlayCoreProviderImpl;", "provider", "Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;", "<init>", "(Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;)V", "getProvider", "()Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;", "getDeviceType", "Lcom/apple/mediaservices/amskit/bindings/ExpectedInteger;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FairPlayCoreProviderAdaptor extends com.apple.mediaservices.amskit.bindings.FairPlayCoreProviderImpl {
    private final com.apple.mediaservices.amskit.fairplay.IFairPlayCoreProvider provider;

    public FairPlayCoreProviderAdaptor(com.apple.mediaservices.amskit.fairplay.IFairPlayCoreProvider r2) {
            r1 = this;
            java.lang.String r0 = "provider"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.provider = r2
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.FairPlayCoreProviderImpl
    public com.apple.mediaservices.amskit.bindings.ExpectedInteger getDeviceType() {
            r2 = this;
            com.apple.mediaservices.amskit.fairplay.IFairPlayCoreProvider r2 = r2.provider     // Catch: java.lang.Throwable -> L10
            int r2 = r2.getDeviceType()     // Catch: java.lang.Throwable -> L10
            com.apple.mediaservices.amskit.bindings.ExpectedInteger r0 = new com.apple.mediaservices.amskit.bindings.ExpectedInteger     // Catch: java.lang.Throwable -> L10
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L10
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L10
            return r0
        L10:
            r2 = move-exception
            com.apple.mediaservices.amskit.bindings.ExpectedInteger r0 = new com.apple.mediaservices.amskit.bindings.ExpectedInteger
            com.apple.mediaservices.amskit.bindings.Error$Companion r1 = com.apple.mediaservices.amskit.bindings.Error.Companion
            com.apple.mediaservices.amskit.bindings.Error r2 = r1.exceptionToError(r2)
            r0.<init>(r2)
            return r0
    }

    public final com.apple.mediaservices.amskit.fairplay.IFairPlayCoreProvider getProvider() {
            r0 = this;
            com.apple.mediaservices.amskit.fairplay.IFairPlayCoreProvider r0 = r0.provider
            return r0
    }
}
