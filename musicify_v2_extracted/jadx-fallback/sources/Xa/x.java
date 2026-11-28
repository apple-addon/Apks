package Xa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.SocialProfileCache$updateForResponse$2", f = "SocialProfileCache.kt", l = {207, 216}, m = "invokeSuspend")
public final class x extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.music.mediaapi.repository.MediaApiResponse f26194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f26195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.util.Map<java.lang.String, java.lang.Object> f26196c;

    public x(java.util.Map<java.lang.String, ? extends java.lang.Object> r1, kotlin.coroutines.Continuation<? super Xa.x> r2) {
            r0 = this;
            r0.f26196c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            Xa.x r1 = new Xa.x
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.f26196c
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Xa.x r0 = (Xa.x) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f26195b
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            com.apple.android.music.mediaapi.repository.MediaApiResponse r4 = r4.f26194a
            p020ai.r.b(r5)
            return r4
        L12:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L1a:
            p020ai.r.b(r5)
            goto L32
        L1e:
            p020ai.r.b(r5)
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r5 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            w9.a r5 = r5.getMediaApi()
            java.util.Map<java.lang.String, java.lang.Object> r1 = r4.f26196c
            r4.f26195b = r3
            java.lang.Object r5 = r5.x(r1, r4)
            if (r5 != r0) goto L32
            goto L45
        L32:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r5
            Xa.q r1 = Xa.q.f26161a
            r1.getClass()
            Xa.q.f26167g = r3
            r4.f26194a = r5
            r4.f26195b = r2
            java.lang.Object r4 = r1.c(r4)
            if (r4 != r0) goto L46
        L45:
            return r0
        L46:
            return r5
    }
}
