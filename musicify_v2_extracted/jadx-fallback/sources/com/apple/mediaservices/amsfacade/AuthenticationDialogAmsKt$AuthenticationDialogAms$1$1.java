package com.apple.mediaservices.amsfacade;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.mediaservices.amsfacade.AuthenticationDialogAmsKt$AuthenticationDialogAms$1$1", f = "AuthenticationDialogAms.kt", l = {}, m = "invokeSuspend")
public final class AuthenticationDialogAmsKt$AuthenticationDialogAms$1$1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ com.apple.mediaservices.amsfacade.AmsApi.AuthType $authType;
    final /* synthetic */ com.apple.mediaservices.amsfacade.AmsAuthViewModel $authViewModel;
    final /* synthetic */ android.content.Context $context;
    final /* synthetic */ android.os.Bundle $signInBundle;
    int label;

    public AuthenticationDialogAmsKt$AuthenticationDialogAms$1$1(com.apple.mediaservices.amsfacade.AmsAuthViewModel r1, com.apple.mediaservices.amsfacade.AmsApi.AuthType r2, android.content.Context r3, android.os.Bundle r4, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.AuthenticationDialogAmsKt$AuthenticationDialogAms$1$1> r5) {
            r0 = this;
            r0.$authViewModel = r1
            r0.$authType = r2
            r0.$context = r3
            r0.$signInBundle = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            com.apple.mediaservices.amsfacade.AuthenticationDialogAmsKt$AuthenticationDialogAms$1$1 r0 = new com.apple.mediaservices.amsfacade.AuthenticationDialogAmsKt$AuthenticationDialogAms$1$1
            com.apple.mediaservices.amsfacade.AmsAuthViewModel r1 = r6.$authViewModel
            com.apple.mediaservices.amsfacade.AmsApi$AuthType r2 = r6.$authType
            android.content.Context r3 = r6.$context
            android.os.Bundle r4 = r6.$signInBundle
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.mediaservices.amsfacade.AuthenticationDialogAmsKt$AuthenticationDialogAms$1$1 r0 = (com.apple.mediaservices.amsfacade.AuthenticationDialogAmsKt$AuthenticationDialogAms$1$1) r0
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
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
            r2 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r2.label
            if (r0 != 0) goto L17
            p020ai.r.b(r3)
            com.apple.mediaservices.amsfacade.AmsAuthViewModel r3 = r2.$authViewModel
            com.apple.mediaservices.amsfacade.AmsApi$AuthType r0 = r2.$authType
            android.content.Context r1 = r2.$context
            android.os.Bundle r2 = r2.$signInBundle
            r3.startSignIn(r0, r1, r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L17:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            r2.<init>(r3)
            throw r2
    }
}
