package com.apple.mediaservices.amsfacade.internal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p150gi.e(c = "com.apple.mediaservices.amsfacade.internal.AccountManager", f = "AccountManager.kt", l = {45}, m = "getActiveOrLocalAccount$app_fuseRelease")
public final class AccountManager$getActiveOrLocalAccount$1 extends p150gi.c {
    int label;
    /* synthetic */ java.lang.Object result;
    final /* synthetic */ com.apple.mediaservices.amsfacade.internal.AccountManager this$0;

    public AccountManager$getActiveOrLocalAccount$1(com.apple.mediaservices.amsfacade.internal.AccountManager r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.internal.AccountManager$getActiveOrLocalAccount$1> r2) {
            r0 = this;
            r0.this$0 = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.result = r2
            int r2 = r1.label
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.label = r2
            com.apple.mediaservices.amsfacade.internal.AccountManager r2 = r1.this$0
            java.lang.Object r1 = r2.getActiveOrLocalAccount$app_fuseRelease(r1)
            return r1
    }
}
