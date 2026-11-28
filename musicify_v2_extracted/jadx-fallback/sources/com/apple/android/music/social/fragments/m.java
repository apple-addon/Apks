package com.apple.android.music.social.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment$onCreateView$2$1$1$2$1", f = "SocialProfileFollowRequestsFragment.kt", l = {}, m = "invokeSuspend")
public final class m extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment f50129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f50130b;

    public m(com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment r1, p506z0.InterfaceC7000t0 r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f50129a = r1
            r0.f50130b = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.social.fragments.m r2 = new com.apple.android.music.social.fragments.m
            com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment r0 = r1.f50129a
            z0.t0 r1 = r1.f50130b
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.social.fragments.m r0 = (com.apple.android.music.social.fragments.m) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            z0.t0 r2 = r1.f50130b
            java.lang.Object r2 = r2.getValue()
            com.apple.android.music.social.viewmodel.b r2 = (com.apple.android.music.social.viewmodel.b) r2
            boolean r2 = r2 instanceof com.apple.android.music.social.viewmodel.b.a
            if (r2 == 0) goto L16
            com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment r1 = r1.f50129a
            r1.finish()
        L16:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
