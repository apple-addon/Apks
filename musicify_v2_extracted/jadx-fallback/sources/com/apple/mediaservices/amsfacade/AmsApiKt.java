package com.apple.mediaservices.amsfacade;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u0006\u0010\u0002\u001a\u00020\u0001\u001a\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0001H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"sAmsApiInstance", "Lcom/apple/mediaservices/amsfacade/AmsApi;", "getAmsApi", "setAmsApiInstance", "", "instance", "app_fuseRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AmsApiKt {
    private static com.apple.mediaservices.amsfacade.AmsApi sAmsApiInstance;

    public static final com.apple.mediaservices.amsfacade.AmsApi getAmsApi() {
            java.lang.Class<com.apple.mediaservices.amsfacade.AmsApi> r0 = com.apple.mediaservices.amsfacade.AmsApi.class
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            vi.d r0 = r1.b(r0)
            monitor-enter(r0)
            com.apple.mediaservices.amsfacade.AmsApi r1 = com.apple.mediaservices.amsfacade.AmsApiKt.sAmsApiInstance     // Catch: java.lang.Throwable -> L17
            if (r1 == 0) goto Lf
            monitor-exit(r0)
            return r1
        Lf:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L17
            java.lang.String r2 = "AmsApi not initialized. Call AmsApiBuilder.build() first."
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L17
            throw r1     // Catch: java.lang.Throwable -> L17
        L17:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    public static final void setAmsApiInstance(com.apple.mediaservices.amsfacade.AmsApi r2) {
            java.lang.String r0 = "instance"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Class<com.apple.mediaservices.amsfacade.AmsApi> r0 = com.apple.mediaservices.amsfacade.AmsApi.class
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            vi.d r0 = r1.b(r0)
            monitor-enter(r0)
            com.apple.mediaservices.amsfacade.AmsApiKt.sAmsApiInstance = r2     // Catch: java.lang.Throwable -> L14
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L14
            monitor-exit(r0)
            return
        L14:
            r2 = move-exception
            monitor-exit(r0)
            throw r2
    }
}
