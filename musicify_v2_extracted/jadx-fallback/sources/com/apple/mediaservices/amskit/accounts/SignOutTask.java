package com.apple.mediaservices.amskit.accounts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0087@¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/apple/mediaservices/amskit/accounts/SignOutTask;", "", "<init>", "()V", "perform", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "bagService", "Lcom/apple/mediaservices/amskit/bag/BagService;", "idMSBagService", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "account", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SignOutTask {
    public static final com.apple.mediaservices.amskit.accounts.SignOutTask INSTANCE = null;

    static {
            com.apple.mediaservices.amskit.accounts.SignOutTask r0 = new com.apple.mediaservices.amskit.accounts.SignOutTask
            r0.<init>()
            com.apple.mediaservices.amskit.accounts.SignOutTask.INSTANCE = r0
            return
    }

    private SignOutTask() {
            r0 = this;
            r0.<init>()
            return
    }

    public final java.lang.Object perform(com.apple.mediaservices.amskit.AMSKit r1, com.apple.mediaservices.amskit.bag.BagService r2, com.apple.mediaservices.amskit.idms.IdMSBagService r3, com.apple.mediaservices.amskit.accounts.MediaAccount r4, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r5) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.Session r0 = r1.getSessionOrThrow()
            java.lang.String r1 = "null cannot be cast to non-null type com.apple.mediaservices.amskit.bag.BagServiceImpl"
            kotlin.jvm.internal.l.e(r2, r1)
            com.apple.mediaservices.amskit.bag.BagServiceImpl r2 = (com.apple.mediaservices.amskit.bag.BagServiceImpl) r2
            com.apple.mediaservices.amskit.bindings.BagService r1 = r2.getBag()
            com.apple.mediaservices.amskit.bindings.IdMSBagService r2 = r3.getInternal$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r3 = r4.getInternal$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.UnitTask r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.performSignOut(r0, r1, r2, r3)
            r1 = 0
            java.lang.Object r0 = r0.await(r1, r5)
            return r0
    }
}
