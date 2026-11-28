package com.apple.mediaservices.amsfacade.internal;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@e(c = "com.apple.mediaservices.amsfacade.internal.AccountManager", f = "AccountManager.kt", l = {55}, m = "saveAccount$app_fuseRelease")
public final class AccountManager$saveAccount$1 extends c {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AccountManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountManager$saveAccount$1(AccountManager accountManager, Continuation<? super AccountManager$saveAccount$1> continuation) {
        super(continuation);
        this.this$0 = accountManager;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.saveAccount$app_fuseRelease(null, this);
    }
}
