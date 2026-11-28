package com.apple.mediaservices.amsfacade.internal;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC18777e(m24903c = "com.apple.mediaservices.amsfacade.internal.AccountManager", m24904f = "AccountManager.kt", m24905l = {45}, m24906m = "getActiveOrLocalAccount$app_fuseRelease")
public final class AccountManager$getActiveOrLocalAccount$1 extends AbstractC18775c {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AccountManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountManager$getActiveOrLocalAccount$1(AccountManager accountManager, Continuation<? super AccountManager$getActiveOrLocalAccount$1> continuation) {
        super(continuation);
        this.this$0 = accountManager;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getActiveOrLocalAccount$app_fuseRelease(this);
    }
}
