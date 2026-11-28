package p474x9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiOkHttpUtils$executeApiRequest$2", f = "MediaApiOkHttpUtils.kt", l = {}, m = "invokeSuspend")
public final class S0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ jk.D f83257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f83258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Integer f83259c;

    public S0(jk.D r1, java.lang.String r2, java.lang.Integer r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f83257a = r1
            r0.f83258b = r2
            r0.f83259c = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            x9.S0 r3 = new x9.S0
            java.lang.String r0 = r2.f83258b
            java.lang.Integer r1 = r2.f83259c
            jk.D r2 = r2.f83257a
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            x9.S0 r0 = (p474x9.S0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r8)
            jk.D r8 = r7.f83257a
            if (r8 == 0) goto L12
            jk.F r0 = r8.f61299g
            if (r0 == 0) goto L12
            java.io.InputStream r0 = r0.a()
            goto L13
        L12:
            r0 = 0
        L13:
            x9.d1 r1 = p474x9.C6790d1.f83404a
            r1.getClass()
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse> r2 = com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse.class
            vi.d r1 = r1.b(r2)
            if (r8 == 0) goto L2f
            jk.F r3 = r8.f61299g
            if (r3 == 0) goto L2f
            long r3 = r3.b()
            java.lang.Long r5 = new java.lang.Long
            r5.<init>(r3)
        L2f:
            java.util.Objects.toString(r1)
            java.util.Objects.toString(r0)
            if (r0 == 0) goto L6c
            jk.F r8 = r8.f61299g
            if (r8 == 0) goto L46
            long r3 = r8.b()
            r5 = 0
            int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r8 != 0) goto L46
            goto L6c
        L46:
            gk.r r7 = p474x9.C6790d1.a.f83405a     // Catch: java.lang.Throwable -> L5c
            com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponseSerializer r8 = com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponseSerializer.INSTANCE     // Catch: java.lang.Throwable -> L5c
            gk.b r1 = gk.EnumC5004b.AUTO_DETECT     // Catch: java.lang.Throwable -> L5c
            Fj.i r7 = Fd.d.f(r7, r0, r8, r1)     // Catch: java.lang.Throwable -> L5c
            java.lang.Object r7 = Fj.t.D(r7)     // Catch: java.lang.Throwable -> L5c
            if (r7 == 0) goto L5e
            com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse r7 = (com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse) r7     // Catch: java.lang.Throwable -> L5c
            r0.close()
            return r7
        L5c:
            r7 = move-exception
            goto L66
        L5e:
            java.lang.NullPointerException r7 = new java.lang.NullPointerException     // Catch: java.lang.Throwable -> L5c
            java.lang.String r8 = "null cannot be cast to non-null type com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse"
            r7.<init>(r8)     // Catch: java.lang.Throwable -> L5c
            throw r7     // Catch: java.lang.Throwable -> L5c
        L66:
            throw r7     // Catch: java.lang.Throwable -> L67
        L67:
            r8 = move-exception
            Bd.c.g(r0, r7)
            throw r8
        L6c:
            r8 = 0
            java.lang.Class[] r0 = new java.lang.Class[r8]
            java.lang.reflect.Constructor r0 = r2.getConstructor(r0)
            java.lang.Object[] r1 = new java.lang.Object[r8]
            java.lang.Object r0 = r0.newInstance(r1)
            boolean r1 = r0 instanceof com.apple.android.music.mediaapi.repository.MediaApiResponse
            if (r1 == 0) goto L8d
            r1 = r0
            com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r1
            java.lang.Integer r7 = r7.f83259c
            if (r7 != 0) goto L89
            java.lang.Integer r7 = new java.lang.Integer
            r7.<init>(r8)
        L89:
            r1.setHttpStatusCode(r7)
            return r0
        L8d:
            java.util.Objects.toString(r0)
            return r0
    }
}
