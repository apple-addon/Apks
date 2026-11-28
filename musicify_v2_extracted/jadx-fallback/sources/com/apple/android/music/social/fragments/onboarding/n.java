package com.apple.android.music.social.fragments.onboarding;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment$SheetContent$2$1", f = "ProfileSetupStepFragment.kt", l = {}, m = "invokeSuspend")
public final class n extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f50221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f50222b;

    public n(p506z0.InterfaceC7000t0 r1, p506z0.InterfaceC7000t0 r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f50221a = r1
            r0.f50222b = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.social.fragments.onboarding.n r2 = new com.apple.android.music.social.fragments.onboarding.n
            z0.t0 r0 = r1.f50221a
            z0.t0<java.lang.Boolean> r1 = r1.f50222b
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.social.fragments.onboarding.n r0 = (com.apple.android.music.social.fragments.onboarding.n) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            z0.t0 r2 = r1.f50221a
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            if (r2 == 0) goto L14
            z0.t0<java.lang.Boolean> r1 = r1.f50222b
            r1.setValue(r2)
        L14:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
