package com.apple.android.music.social.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.fragments.SocialProfileRoomFragment$PageContent$1$1$1", f = "SocialProfileRoomFragment.kt", l = {}, m = "invokeSuspend")
public final class s extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.social.fragments.SocialProfileRoomFragment f50271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ N8.q f50272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f50273c;

    public s(com.apple.android.music.social.fragments.SocialProfileRoomFragment r1, N8.q r2, p506z0.InterfaceC7000t0 r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f50271a = r1
            r0.f50272b = r2
            r0.f50273c = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            com.apple.android.music.social.fragments.s r3 = new com.apple.android.music.social.fragments.s
            z0.t0 r0 = r2.f50273c
            com.apple.android.music.social.fragments.SocialProfileRoomFragment r1 = r2.f50271a
            N8.q r2 = r2.f50272b
            r3.<init>(r1, r2, r0, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.social.fragments.s r0 = (com.apple.android.music.social.fragments.s) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            z0.t0 r2 = r1.f50273c
            java.lang.Object r0 = r2.getValue()
            com.apple.android.music.social.viewmodel.c r0 = (com.apple.android.music.social.viewmodel.c) r0
            boolean r0 = r0 instanceof com.apple.android.music.social.viewmodel.c.e
            if (r0 != 0) goto L1b
            java.lang.Object r2 = r2.getValue()
            com.apple.android.music.social.viewmodel.c r2 = (com.apple.android.music.social.viewmodel.c) r2
            boolean r2 = r2 instanceof com.apple.android.music.social.viewmodel.c.a
            if (r2 == 0) goto L28
        L1b:
            int r2 = com.apple.android.music.social.fragments.SocialProfileRoomFragment.f50080c
            com.apple.android.music.social.fragments.SocialProfileRoomFragment r2 = r1.f50271a
            com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel r2 = r2.t1()
            N8.q r1 = r1.f50272b
            r2.logPageEventOnce(r1)
        L28:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
