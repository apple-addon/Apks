package Xa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.SocialProfileCache$update$2", f = "SocialProfileCache.kt", l = {190}, m = "invokeSuspend")
public final class w extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f26192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.Map<java.lang.String, java.lang.Object> f26193b;

    public w(java.util.Map<java.lang.String, ? extends java.lang.Object> r1, kotlin.coroutines.Continuation<? super Xa.w> r2) {
            r0 = this;
            r0.f26193b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            Xa.w r1 = new Xa.w
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.f26193b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Xa.w r0 = (Xa.w) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r5.f26192a
            java.util.Map<java.lang.String, java.lang.Object> r3 = r5.f26193b
            if (r2 == 0) goto L17
            if (r2 != r0) goto Lf
            p020ai.r.b(r6)
            goto L3b
        Lf:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L17:
            p020ai.r.b(r6)
            boolean r6 = r3.isEmpty()
            if (r6 == 0) goto L23
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            return r5
        L23:
            Xa.q r6 = Xa.q.f26161a
            r5.f26192a = r0
            r6.getClass()
            Xj.c r6 = Nj.Y.f13596a
            Xj.b r6 = Xj.b.f26480b
            Xa.x r2 = new Xa.x
            r4 = 0
            r2.<init>(r3, r4)
            java.lang.Object r6 = Nj.C1699g.f(r6, r2, r5)
            if (r6 != r1) goto L3b
            return r1
        L3b:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r6 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r6
            if (r6 == 0) goto L4a
            com.apple.android.music.mediaapi.models.Error[] r5 = r6.getErrors()
            if (r5 == 0) goto L48
            int r5 = r5.length
            if (r5 != 0) goto L4a
        L48:
            r5 = r0
            goto L4b
        L4a:
            r5 = 0
        L4b:
            if (r5 != 0) goto L57
            Xa.q r6 = Xa.q.f26161a
            Ck.V r1 = new Ck.V
            r1.<init>(r3, r0)
            C3.C0984b.i(r6, r1)
        L57:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            return r5
    }
}
