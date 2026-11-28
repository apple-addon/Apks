package com.apple.mediaservices.amsfacade;

import Nj.G;
import android.content.Context;
import android.os.Bundle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
@e(c = "com.apple.mediaservices.amsfacade.AuthenticationDialogAmsKt$AuthenticationDialogAms$1$1", f = "AuthenticationDialogAms.kt", l = {}, m = "invokeSuspend")
public final class AuthenticationDialogAmsKt$AuthenticationDialogAms$1$1 extends i implements p<G, Continuation<? super Unit>, Object> {
    final /* synthetic */ AmsApi.AuthType $authType;
    final /* synthetic */ AmsAuthViewModel $authViewModel;
    final /* synthetic */ Context $context;
    final /* synthetic */ Bundle $signInBundle;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticationDialogAmsKt$AuthenticationDialogAms$1$1(AmsAuthViewModel amsAuthViewModel, AmsApi.AuthType authType, Context context, Bundle bundle, Continuation<? super AuthenticationDialogAmsKt$AuthenticationDialogAms$1$1> continuation) {
        super(2, continuation);
        this.$authViewModel = amsAuthViewModel;
        this.$authType = authType;
        this.$context = context;
        this.$signInBundle = bundle;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AuthenticationDialogAmsKt$AuthenticationDialogAms$1$1(this.$authViewModel, this.$authType, this.$context, this.$signInBundle, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((AuthenticationDialogAmsKt$AuthenticationDialogAms$1$1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        r.b(obj);
        this.$authViewModel.startSignIn(this.$authType, this.$context, this.$signInBundle);
        return Unit.f62964a;
    }
}
