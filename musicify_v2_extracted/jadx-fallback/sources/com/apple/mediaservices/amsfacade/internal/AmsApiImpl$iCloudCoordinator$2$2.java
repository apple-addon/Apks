package com.apple.mediaservices.amsfacade.internal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@p150gi.e(c = "com.apple.mediaservices.amsfacade.internal.AmsApiImpl$iCloudCoordinator$2$2", f = "AmsApiImpl.kt", l = {87}, m = "invokeSuspend")
public final class AmsApiImpl$iCloudCoordinator$2$2 extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super java.lang.String>, java.lang.Object> {
    int label;
    final /* synthetic */ com.apple.mediaservices.amsfacade.internal.AmsApiImpl this$0;

    public AmsApiImpl$iCloudCoordinator$2$2(com.apple.mediaservices.amsfacade.internal.AmsApiImpl r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.internal.AmsApiImpl$iCloudCoordinator$2$2> r2) {
            r0 = this;
            r0.this$0 = r1
            r1 = 1
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r2) {
            r1 = this;
            com.apple.mediaservices.amsfacade.internal.AmsApiImpl$iCloudCoordinator$2$2 r0 = new com.apple.mediaservices.amsfacade.internal.AmsApiImpl$iCloudCoordinator$2$2
            com.apple.mediaservices.amsfacade.internal.AmsApiImpl r1 = r1.this$0
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p308oi.l
    public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlin.coroutines.Continuation<? super java.lang.String> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            java.lang.Object r0 = r0.invoke2(r1)
            return r0
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(kotlin.coroutines.Continuation<? super java.lang.String> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            com.apple.mediaservices.amsfacade.internal.AmsApiImpl$iCloudCoordinator$2$2 r0 = (com.apple.mediaservices.amsfacade.internal.AmsApiImpl$iCloudCoordinator$2$2) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.label
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L29
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            com.apple.mediaservices.amsfacade.internal.AmsApiImpl r4 = r3.this$0
            com.apple.mediaservices.amsfacade.ICloudConfig r4 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.access$getICloudConfig$p(r4)
            if (r4 == 0) goto L2c
            r3.label = r2
            java.lang.Object r4 = r4.getICloudBagUrl(r3)
            if (r4 != r0) goto L29
            return r0
        L29:
            java.lang.String r4 = (java.lang.String) r4
            return r4
        L2c:
            r3 = 0
            return r3
    }
}
