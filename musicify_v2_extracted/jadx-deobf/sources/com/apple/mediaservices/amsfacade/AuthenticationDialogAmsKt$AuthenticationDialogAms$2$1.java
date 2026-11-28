package com.apple.mediaservices.amsfacade;

import ai.C8531h;
import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4879n0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
@InterfaceC18777e(m24903c = "com.apple.mediaservices.amsfacade.AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1", m24904f = "AuthenticationDialogAms.kt", m24905l = {44}, m24906m = "invokeSuspend")
public final class AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
    final /* synthetic */ AmsAuthViewModel $authViewModel;
    final /* synthetic */ InterfaceC21233l<ErrorCode, Unit> $onComplete;
    final /* synthetic */ InterfaceC21222a<Unit> $onDismiss;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1(AmsAuthViewModel amsAuthViewModel, InterfaceC21233l<? super ErrorCode, Unit> interfaceC21233l, InterfaceC21222a<Unit> interfaceC21222a, Continuation<? super AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1> continuation) {
        super(2, continuation);
        this.$authViewModel = amsAuthViewModel;
        this.$onComplete = interfaceC21233l;
        this.$onDismiss = interfaceC21222a;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1(this.$authViewModel, this.$onComplete, this.$onDismiss, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4879n0<ErrorCode> authResult = this.$authViewModel.getAuthResult();
            final InterfaceC21233l<ErrorCode, Unit> interfaceC21233l = this.$onComplete;
            final AmsAuthViewModel amsAuthViewModel = this.$authViewModel;
            final InterfaceC21222a<Unit> interfaceC21222a = this.$onDismiss;
            InterfaceC4866h<? super ErrorCode> interfaceC4866h = new InterfaceC4866h() { // from class: com.apple.mediaservices.amsfacade.AuthenticationDialogAmsKt$AuthenticationDialogAms$2$1.1
                @Override // p355Qj.InterfaceC4866h
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((ErrorCode) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(ErrorCode errorCode, Continuation<? super Unit> continuation) {
                    interfaceC21233l.invoke(errorCode);
                    amsAuthViewModel.reset();
                    interfaceC21222a.invoke();
                    return Unit.f64582a;
                }
            };
            this.label = 1;
            if (authResult.collect(interfaceC4866h, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        throw new C8531h();
    }
}
