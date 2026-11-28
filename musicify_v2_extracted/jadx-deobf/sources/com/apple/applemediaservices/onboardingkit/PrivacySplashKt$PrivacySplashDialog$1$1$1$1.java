package com.apple.applemediaservices.onboardingkit;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p920w0.C24154n4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
@InterfaceC18777e(m24903c = "com.apple.applemediaservices.onboardingkit.PrivacySplashKt$PrivacySplashDialog$1$1$1$1", m24904f = "PrivacySplash.kt", m24905l = {33}, m24906m = "invokeSuspend")
public final class PrivacySplashKt$PrivacySplashDialog$1$1$1$1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC21222a<Unit> $onDismissRequest;
    final /* synthetic */ C24154n4 $sheetState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivacySplashKt$PrivacySplashDialog$1$1$1$1(C24154n4 c24154n4, InterfaceC21222a<Unit> interfaceC21222a, Continuation<? super PrivacySplashKt$PrivacySplashDialog$1$1$1$1> continuation) {
        super(2, continuation);
        this.$sheetState = c24154n4;
        this.$onDismissRequest = interfaceC21222a;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PrivacySplashKt$PrivacySplashDialog$1$1$1$1(this.$sheetState, this.$onDismissRequest, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((PrivacySplashKt$PrivacySplashDialog$1$1$1$1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C24154n4 c24154n4 = this.$sheetState;
            this.label = 1;
            if (c24154n4.m30409c(this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        this.$onDismissRequest.invoke();
        return Unit.f64582a;
    }
}
