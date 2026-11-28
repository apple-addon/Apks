package com.apple.mediaservices.amskit.fairplay;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u001c\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"loadFPDIProvider", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "session", "Lcom/apple/mediaservices/amskit/bindings/Session;", "libraryName", "", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MakeDlopenFPDIProviderKt {
    public static final com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit> loadFPDIProvider(com.apple.mediaservices.amskit.bindings.Session r1, java.lang.String r2) {
            java.lang.String r0 = "session"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "libraryName"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.ExpectedIFairPlayDeviceIdentityProvider r2 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.makeDlopenNativeFairPlayDeviceIdentityProvider(r1, r2)
            com.apple.mediaservices.amskit.bindings.Expected r2 = r2.toExpected()
            boolean r0 = r2 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r0 == 0) goto L2a
            com.apple.mediaservices.amskit.bindings.Expected$Success r2 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r2
            java.lang.Object r2 = r2.getValue()
            com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderImpl r2 = (com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderImpl) r2
            r1.setFairPlayDeviceIdentityProvider(r2)
            com.apple.mediaservices.amskit.bindings.Expected$Companion r1 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            kotlin.Unit r2 = kotlin.Unit.f62964a
            com.apple.mediaservices.amskit.bindings.Expected r1 = r1.success(r2)
            return r1
        L2a:
            boolean r1 = r2 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r1 == 0) goto L3b
            com.apple.mediaservices.amskit.bindings.Expected$Failure r2 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r2
            com.apple.mediaservices.amskit.AMSException r1 = r2.getException()
            com.apple.mediaservices.amskit.bindings.Expected$Companion r2 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.bindings.Expected r1 = r2.failure(r1)
            return r1
        L3b:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
    }
}
