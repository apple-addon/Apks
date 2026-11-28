package com.apple.mediaservices.amskit.idms;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0087@¢\u0006\u0002\u0010\u000fJ,\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0087@¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/apple/mediaservices/amskit/idms/HeartBeatTask;", "", "<init>", "()V", "perform", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "bagService", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "account", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "forceRequest", "", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HeartBeatTask {
    public static final com.apple.mediaservices.amskit.idms.HeartBeatTask INSTANCE = null;

    static {
            com.apple.mediaservices.amskit.idms.HeartBeatTask r0 = new com.apple.mediaservices.amskit.idms.HeartBeatTask
            r0.<init>()
            com.apple.mediaservices.amskit.idms.HeartBeatTask.INSTANCE = r0
            return
    }

    private HeartBeatTask() {
            r0 = this;
            r0.<init>()
            return
    }

    public final java.lang.Object perform(com.apple.mediaservices.amskit.AMSKit r1, com.apple.mediaservices.amskit.idms.IdMSBagService r2, com.apple.mediaservices.amskit.accounts.MediaAccount r3, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.bindings.Chrono.TimePoint>> r4) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.Session r0 = r1.getSessionOrThrow()
            com.apple.mediaservices.amskit.bindings.IdMSBagService r1 = r2.getInternal$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r2 = r3.getInternal$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.TimePointTask r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.performScheduled(r0, r1, r2)
            r1 = 0
            java.lang.Object r0 = r0.await(r1, r4)
            return r0
    }

    public final java.lang.Object perform(com.apple.mediaservices.amskit.AMSKit r3, com.apple.mediaservices.amskit.idms.IdMSBagService r4, com.apple.mediaservices.amskit.accounts.MediaAccount r5, boolean r6, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.bindings.Chrono.TimePoint>> r7) {
            r2 = this;
            com.apple.mediaservices.amskit.bindings.Session r2 = r3.getSessionOrThrow()
            com.apple.mediaservices.amskit.bindings.IdMSBagService r3 = r4.getInternal$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r4 = r5.getInternal$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint r5 = new com.apple.mediaservices.amskit.bindings.Chrono$TimePoint
            java.time.Instant r0 = java.time.Instant.now()
            java.lang.String r1 = "now(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r5.<init>(r0)
            com.apple.mediaservices.amskit.bindings.TimePointTask r2 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.performScheduled(r2, r3, r4, r6, r5)
            r3 = 0
            java.lang.Object r2 = r2.await(r3, r7)
            return r2
    }
}
