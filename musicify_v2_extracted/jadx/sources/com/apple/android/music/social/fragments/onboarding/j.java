package com.apple.android.music.social.fragments.onboarding;

import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.fragments.onboarding.PrivacySetupStepFragment$SheetContent$1$1", f = "PrivacySetupStepFragment.kt", l = {}, m = "invokeSuspend")
public final class j extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PrivacySetupStepFragment f50205a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(PrivacySetupStepFragment privacySetupStepFragment, Continuation<? super j> continuation) {
        super(2, continuation);
        this.f50205a = privacySetupStepFragment;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new j(this.f50205a, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((j) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        this.f50205a.e1();
        return Unit.f62964a;
    }
}
