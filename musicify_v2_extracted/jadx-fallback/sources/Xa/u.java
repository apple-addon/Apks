package Xa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.SocialProfileCache$load$2$1", f = "SocialProfileCache.kt", l = {158}, m = "invokeSuspend")
public final class u extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.PersonalSocialProfile>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.music.mediaapi.models.PersonalSocialProfile f26185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f26186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f26187c;

    public u(boolean r1, kotlin.coroutines.Continuation<? super Xa.u> r2) {
            r0 = this;
            r0.f26187c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            Xa.u r1 = new Xa.u
            boolean r0 = r0.f26187c
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.PersonalSocialProfile> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Xa.u r0 = (Xa.u) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            r0 = 0
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r7.f26186b
            r3 = 1
            if (r2 == 0) goto L18
            if (r2 != r3) goto L10
            com.apple.android.music.mediaapi.models.PersonalSocialProfile r7 = r7.f26185a
            p020ai.r.b(r8)
            goto L55
        L10:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L18:
            p020ai.r.b(r8)
            com.apple.android.music.mediaapi.models.PersonalSocialProfile r8 = Xa.q.f26163c
            boolean r2 = r7.f26187c
            if (r2 != 0) goto L41
            if (r8 == 0) goto L41
            boolean r2 = Xa.q.f26167g
            if (r2 != 0) goto L41
            Xa.q r2 = Xa.q.f26161a
            r2.getClass()
            ja.E0 r2 = p202ja.T0.e()
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            O2.e$a<java.lang.Boolean> r5 = p202ja.T0.f60570n
            java.lang.Object r2 = r2.d(r5, r4)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 != 0) goto L41
            return r8
        L41:
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r2 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            w9.a r2 = r2.getMediaApi()
            r7.f26185a = r8
            r7.f26186b = r3
            java.lang.Object r7 = r2.v(r7)
            if (r7 != r1) goto L52
            return r1
        L52:
            r6 = r8
            r8 = r7
            r7 = r6
        L55:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r8
            r1 = 0
            if (r8 == 0) goto L67
            com.apple.android.music.mediaapi.models.MediaEntity[] r8 = r8.getData()
            if (r8 == 0) goto L67
            java.lang.Object r8 = p042bi.n.S(r8)
            com.apple.android.music.mediaapi.models.MediaEntity r8 = (com.apple.android.music.mediaapi.models.MediaEntity) r8
            goto L68
        L67:
            r8 = r1
        L68:
            boolean r2 = r8 instanceof com.apple.android.music.mediaapi.models.PersonalSocialProfile
            if (r2 == 0) goto L6f
            com.apple.android.music.mediaapi.models.PersonalSocialProfile r8 = (com.apple.android.music.mediaapi.models.PersonalSocialProfile) r8
            goto L70
        L6f:
            r8 = r1
        L70:
            if (r8 != 0) goto L7d
            Xa.q r8 = Xa.q.f26161a
            Xa.t r1 = new Xa.t
            r1.<init>(r0)
            C3.C0984b.i(r8, r1)
            return r7
        L7d:
            Xa.q r7 = Xa.q.f26161a
            Xa.q.f26163c = r8
            Qj.y0 r7 = Xa.q.f26162b
            r7.getClass()
            r7.j(r1, r8)
            Xa.q.f26167g = r0
            p202ja.T0.n(r0)
            Xa.q r7 = Xa.q.f26161a
            boolean r2 = r8.isOnboarded()
            r7.getClass()
            boolean r7 = p202ja.T0.i()
            if (r2 == r7) goto L9e
            r0 = r3
        L9e:
            p202ja.T0.m(r2)
            if (r0 == 0) goto Lad
            P9.a r7 = new P9.a
            com.apple.android.music.viewmodel.e r0 = com.apple.android.music.viewmodel.e.SOCIAL_ONBOARDED_CHANGED
            r7.<init>(r0, r1)
            P9.f.a(r7)
        Lad:
            return r8
    }
}
