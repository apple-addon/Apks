package com.apple.mediaservices.amsfacade;

import Nj.G;
import Qj.InterfaceC1833h;
import Qj.n0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.h;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
@e(c = "com.apple.mediaservices.amsfacade.AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1", f = "AuthenticationDialogAms.kt", l = {44}, m = "invokeSuspend")
public final class AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1 extends i implements p<G, Continuation<? super Unit>, Object> {
    final /* synthetic */ AmsAuthViewModel $authViewModel;
    final /* synthetic */ l<ErrorCode, Unit> $onComplete;
    final /* synthetic */ p308oi.a<Unit> $onDismiss;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1(AmsAuthViewModel amsAuthViewModel, l<? super ErrorCode, Unit> lVar, p308oi.a<Unit> aVar, Continuation<? super AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1> continuation) {
        super(2, continuation);
        this.$authViewModel = amsAuthViewModel;
        this.$onComplete = lVar;
        this.$onDismiss = aVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1(this.$authViewModel, this.$onComplete, this.$onDismiss, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            r.b(obj);
            n0<ErrorCode> authResult = this.$authViewModel.getAuthResult();
            final l<ErrorCode, Unit> lVar = this.$onComplete;
            final AmsAuthViewModel amsAuthViewModel = this.$authViewModel;
            final p308oi.a<Unit> aVar2 = this.$onDismiss;
            InterfaceC1833h<? super ErrorCode> interfaceC1833h = new InterfaceC1833h() { // from class: com.apple.mediaservices.amsfacade.AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1.1
                @Override // Qj.InterfaceC1833h
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((ErrorCode) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(ErrorCode errorCode, Continuation<? super Unit> continuation) {
                    lVar.invoke(errorCode);
                    amsAuthViewModel.reset();
                    aVar2.invoke();
                    return Unit.f62964a;
                }
            };
            this.label = 1;
            if (authResult.collect(interfaceC1833h, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        throw new h();
    }
}
