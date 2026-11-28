package com.apple.android.music.social.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment$onCreateView$2$1$1$1$1", f = "SocialProfileFollowRequestsFragment.kt", l = {}, m = "invokeSuspend")
public final class l extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment f50127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f50128b;

    public l(com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment r1, p506z0.InterfaceC7000t0 r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f50127a = r1
            r0.f50128b = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.social.fragments.l r2 = new com.apple.android.music.social.fragments.l
            com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment r0 = r1.f50127a
            z0.t0 r1 = r1.f50128b
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.social.fragments.l r0 = (com.apple.android.music.social.fragments.l) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            z0.t0 r2 = r1.f50128b
            java.lang.Object r2 = r2.getValue()
            com.apple.android.music.social.viewmodel.b r2 = (com.apple.android.music.social.viewmodel.b) r2
            boolean r2 = r2 instanceof com.apple.android.music.social.viewmodel.b.d
            if (r2 == 0) goto L1c
            int r2 = com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment.f50059b
            com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment r1 = r1.f50127a
            com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel r2 = r1.r1()
            r2.logPageEventOnce(r1)
        L1c:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
