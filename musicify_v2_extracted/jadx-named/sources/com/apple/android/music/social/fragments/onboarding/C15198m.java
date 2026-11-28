package com.apple.android.music.social.fragments.onboarding;

import ai.C8541r;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.social.fragments.onboarding.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment$SheetContent$1$1", m24904f = "ProfileSetupStepFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C15198m extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ProfileSetupStepFragment f51591a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15198m(ProfileSetupStepFragment profileSetupStepFragment, Continuation<? super C15198m> continuation) {
        super(2, continuation);
        this.f51591a = profileSetupStepFragment;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15198m(this.f51591a, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15198m) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        ProfileSetupStepFragment profileSetupStepFragment = this.f51591a;
        ((PageRenderEvent) profileSetupStepFragment.f27292c.getValue()).setPrimaryDataRequestStartTime(System.currentTimeMillis());
        profileSetupStepFragment.m19151h1().loadUserProfileWithHandleSuggestion();
        return Unit.f64582a;
    }
}
