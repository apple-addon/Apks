package com.apple.android.music.social.fragments.onboarding;

import Nj.G;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment$SheetContent$1$1", f = "ProfileSetupStepFragment.kt", l = {}, m = "invokeSuspend")
public final class m extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ProfileSetupStepFragment f50220a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(ProfileSetupStepFragment profileSetupStepFragment, Continuation<? super m> continuation) {
        super(2, continuation);
        this.f50220a = profileSetupStepFragment;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new m(this.f50220a, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((m) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        ProfileSetupStepFragment profileSetupStepFragment = this.f50220a;
        ((PageRenderEvent) profileSetupStepFragment.f26926c.getValue()).setPrimaryDataRequestStartTime(System.currentTimeMillis());
        profileSetupStepFragment.h1().loadUserProfileWithHandleSuggestion();
        return Unit.f62964a;
    }
}
