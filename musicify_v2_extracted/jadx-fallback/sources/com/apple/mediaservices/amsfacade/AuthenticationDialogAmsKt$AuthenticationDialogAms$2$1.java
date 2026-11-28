package com.apple.mediaservices.amsfacade;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.mediaservices.amsfacade.AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1", f = "AuthenticationDialogAms.kt", l = {44}, m = "invokeSuspend")
public final class AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ com.apple.mediaservices.amsfacade.AmsAuthViewModel $authViewModel;
    final /* synthetic */ p308oi.l<com.apple.mediaservices.amsfacade.ErrorCode, kotlin.Unit> $onComplete;
    final /* synthetic */ p308oi.a<kotlin.Unit> $onDismiss;
    int label;


    public AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1(com.apple.mediaservices.amsfacade.AmsAuthViewModel r1, p308oi.l<? super com.apple.mediaservices.amsfacade.ErrorCode, kotlin.Unit> r2, p308oi.a<kotlin.Unit> r3, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1> r4) {
            r0 = this;
            r0.$authViewModel = r1
            r0.$onComplete = r2
            r0.$onDismiss = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            com.apple.mediaservices.amsfacade.AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1 r3 = new com.apple.mediaservices.amsfacade.AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1
            com.apple.mediaservices.amsfacade.AmsAuthViewModel r0 = r2.$authViewModel
            oi.l<com.apple.mediaservices.amsfacade.ErrorCode, kotlin.Unit> r1 = r2.$onComplete
            oi.a<kotlin.Unit> r2 = r2.$onDismiss
            r3.<init>(r0, r1, r2, r4)
            return r3
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.mediaservices.amsfacade.AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1 r0 = (com.apple.mediaservices.amsfacade.AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r0 = r0.invoke2(r1, r2)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 == r2) goto L11
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L11:
            p020ai.r.b(r7)
            goto L32
        L15:
            p020ai.r.b(r7)
            com.apple.mediaservices.amsfacade.AmsAuthViewModel r7 = r6.$authViewModel
            Qj.n0 r7 = r7.getAuthResult()
            com.apple.mediaservices.amsfacade.AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1$1 r1 = new com.apple.mediaservices.amsfacade.AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1$1
            oi.l<com.apple.mediaservices.amsfacade.ErrorCode, kotlin.Unit> r3 = r6.$onComplete
            com.apple.mediaservices.amsfacade.AmsAuthViewModel r4 = r6.$authViewModel
            oi.a<kotlin.Unit> r5 = r6.$onDismiss
            r1.<init>(r3, r4, r5)
            r6.label = r2
            java.lang.Object r6 = r7.collect(r1, r6)
            if (r6 != r0) goto L32
            return r0
        L32:
            ai.h r6 = new ai.h
            r6.<init>()
            throw r6
    }
}
