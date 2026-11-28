package com.apple.android.music.social.fragments.onboarding;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.social.fragments.onboarding.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment$SheetContent$2$1", m24904f = "ProfileSetupStepFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C15199n extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC25623t0 f51592a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f51593b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15199n(InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1, Continuation continuation) {
        super(2, continuation);
        this.f51592a = interfaceC25623t0;
        this.f51593b = interfaceC25623t1;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15199n(this.f51592a, this.f51593b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15199n) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        Boolean bool = (Boolean) this.f51592a.getValue();
        if (bool != null) {
            this.f51593b.setValue(bool);
        }
        return Unit.f64582a;
    }
}
