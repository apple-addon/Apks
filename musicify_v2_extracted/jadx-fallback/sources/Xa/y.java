package Xa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.SocialProfileCache$updateSharedPlaylists$2", f = "SocialProfileCache.kt", l = {227, 232}, m = "invokeSuspend")
public final class y extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f26197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f26198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.util.List<java.lang.String> f26199c;

    public y(java.util.List<java.lang.String> r1, kotlin.coroutines.Continuation<? super Xa.y> r2) {
            r0 = this;
            r0.f26199c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            Xa.y r1 = new Xa.y
            java.util.List<java.lang.String> r0 = r0.f26199c
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Xa.y r0 = (Xa.y) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f26198b
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1f
            if (r1 == r4) goto L1b
            if (r1 != r3) goto L13
            int r7 = r7.f26197a
            p020ai.r.b(r8)
            goto L58
        L13:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1b:
            p020ai.r.b(r8)
            goto L33
        L1f:
            p020ai.r.b(r8)
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r8 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            w9.a r8 = r8.getMediaApi()
            java.util.List<java.lang.String> r1 = r7.f26199c
            r7.f26198b = r4
            java.lang.Object r8 = r8.h0(r1, r7)
            if (r8 != r0) goto L33
            goto L56
        L33:
            if (r8 == 0) goto L37
            r8 = r4
            goto L38
        L37:
            r8 = r2
        L38:
            if (r8 != 0) goto L45
            Xa.q r1 = Xa.q.f26161a
            Q7.f r5 = new Q7.f
            r6 = 2
            r5.<init>(r6)
            C3.C0984b.i(r1, r5)
        L45:
            Xa.q r1 = Xa.q.f26161a
            r1.getClass()
            Xa.q.f26167g = r4
            r7.f26197a = r8
            r7.f26198b = r3
            java.lang.Object r7 = r1.c(r7)
            if (r7 != r0) goto L57
        L56:
            return r0
        L57:
            r7 = r8
        L58:
            if (r7 == 0) goto L5b
            r2 = r4
        L5b:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r2)
            return r7
    }
}
