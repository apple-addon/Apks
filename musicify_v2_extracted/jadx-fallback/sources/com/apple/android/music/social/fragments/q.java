package com.apple.android.music.social.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.fragments.SocialProfileFragment$PageContent$1$1$1", f = "SocialProfileFragment.kt", l = {}, m = "invokeSuspend")
public final class q extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.social.fragments.SocialProfileFragment f50267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ N8.q f50268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f50269c;

    public q(com.apple.android.music.social.fragments.SocialProfileFragment r1, N8.q r2, p506z0.InterfaceC7000t0 r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f50267a = r1
            r0.f50268b = r2
            r0.f50269c = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            com.apple.android.music.social.fragments.q r3 = new com.apple.android.music.social.fragments.q
            z0.t0 r0 = r2.f50269c
            com.apple.android.music.social.fragments.SocialProfileFragment r1 = r2.f50267a
            N8.q r2 = r2.f50268b
            r3.<init>(r1, r2, r0, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.social.fragments.q r0 = (com.apple.android.music.social.fragments.q) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            z0.t0 r2 = r1.f50269c
            java.lang.Object r2 = r2.getValue()
            ab.g r2 = (p013ab.g) r2
            boolean r2 = r2 instanceof ab.g.c
            if (r2 == 0) goto L1e
            int r2 = com.apple.android.music.social.fragments.SocialProfileFragment.f50066g
            com.apple.android.music.social.fragments.SocialProfileFragment r2 = r1.f50267a
            com.apple.android.music.social.viewmodel.SocialProfileViewModel r2 = r2.t1()
            N8.q r1 = r1.f50268b
            r2.logPageEventOnce(r1)
        L1e:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
