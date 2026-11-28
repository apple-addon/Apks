package com.apple.applemediaservices.onboardingkit;

import Nj.G;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p446w0.C6461n4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.applemediaservices.onboardingkit.PrivacySplashKt$PrivacySplashDialog$1$1$1$1", f = "PrivacySplash.kt", l = {33}, m = "invokeSuspend")
public final class PrivacySplashKt$PrivacySplashDialog$1$1$1$1 extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {
    final /* synthetic */ p308oi.a<Unit> $onDismissRequest;
    final /* synthetic */ C6461n4 $sheetState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivacySplashKt$PrivacySplashDialog$1$1$1$1(C6461n4 c6461n4, p308oi.a<Unit> aVar, Continuation<? super PrivacySplashKt$PrivacySplashDialog$1$1$1$1> continuation) {
        super(2, continuation);
        this.$sheetState = c6461n4;
        this.$onDismissRequest = aVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PrivacySplashKt$PrivacySplashDialog$1$1$1$1(this.$sheetState, this.$onDismissRequest, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((PrivacySplashKt$PrivacySplashDialog$1$1$1$1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            r.b(obj);
            C6461n4 c6461n4 = this.$sheetState;
            this.label = 1;
            if (c6461n4.c(this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        this.$onDismissRequest.invoke();
        return Unit.f62964a;
    }
}
