package com.apple.mediaservices.amskit.fairplay;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/fairplay/FairPlayProvider;", "Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;)V", "fairPlayProviderImpl", "Lcom/apple/mediaservices/amskit/bindings/FairPlayCoreProviderImpl;", "getFairPlayProviderImpl", "()Lcom/apple/mediaservices/amskit/bindings/FairPlayCoreProviderImpl;", "getDeviceType", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FairPlayProvider implements com.apple.mediaservices.amskit.fairplay.IFairPlayCoreProvider {
    private final com.apple.mediaservices.amskit.AMSKit amsKit;

    public FairPlayProvider(com.apple.mediaservices.amskit.AMSKit r2) {
            r1 = this;
            java.lang.String r0 = "amsKit"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.amsKit = r2
            return
    }

    private final com.apple.mediaservices.amskit.bindings.FairPlayCoreProviderImpl getFairPlayProviderImpl() {
            r1 = this;
            com.apple.mediaservices.amskit.AMSKit r1 = r1.amsKit
            com.apple.mediaservices.amskit.bindings.FairPlayCoreProviderImpl r1 = r1.getFairPlayCoreProvider$AMSKit_fullRelease()
            java.lang.String r0 = "<get-fairPlayCoreProvider>(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    @Override // com.apple.mediaservices.amskit.fairplay.IFairPlayCoreProvider
    public int getDeviceType() {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.FairPlayCoreProviderImpl r1 = r1.getFairPlayProviderImpl()
            com.apple.mediaservices.amskit.bindings.ExpectedInteger r1 = r1.getDeviceType()
            com.apple.mediaservices.amskit.bindings.Expected r1 = r1.toExpected()
            java.lang.Object r1 = r1.getOrThrow()
            java.lang.String r0 = "getOrThrow(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            return r1
    }
}
