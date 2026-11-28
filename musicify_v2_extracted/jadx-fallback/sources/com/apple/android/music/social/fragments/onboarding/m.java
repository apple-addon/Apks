package com.apple.android.music.social.fragments.onboarding;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment$SheetContent$1$1", f = "ProfileSetupStepFragment.kt", l = {}, m = "invokeSuspend")
public final class m extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment f50220a;

    public m(com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.social.fragments.onboarding.m> r2) {
            r0 = this;
            r0.f50220a = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.social.fragments.onboarding.m r1 = new com.apple.android.music.social.fragments.onboarding.m
            com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment r0 = r0.f50220a
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.social.fragments.onboarding.m r0 = (com.apple.android.music.social.fragments.onboarding.m) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
            r2 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r3)
            com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment r2 = r2.f50220a
            ai.t r3 = r2.f26926c
            java.lang.Object r3 = r3.getValue()
            com.apple.android.music.figarometrics.events.PageRenderEvent r3 = (com.apple.android.music.figarometrics.events.PageRenderEvent) r3
            long r0 = java.lang.System.currentTimeMillis()
            r3.setPrimaryDataRequestStartTime(r0)
            com.apple.android.music.social.viewmodel.SocialProfileSetupViewModel r2 = r2.h1()
            r2.loadUserProfileWithHandleSuggestion()
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
