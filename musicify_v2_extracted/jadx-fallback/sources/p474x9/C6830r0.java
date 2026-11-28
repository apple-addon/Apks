package p474x9;

/* JADX INFO: renamed from: x9.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiOkHttpUtils$executeApiRequest$2", f = "MediaApiOkHttpUtils.kt", l = {}, m = "invokeSuspend")
public final class C6830r0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiPlayAssetsResponse>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ jk.D f83572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f83573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Integer f83574c;

    public C6830r0(jk.D r1, java.lang.String r2, java.lang.Integer r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f83572a = r1
            r0.f83573b = r2
            r0.f83574c = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            x9.r0 r3 = new x9.r0
            java.lang.String r0 = r2.f83573b
            java.lang.Integer r1 = r2.f83574c
            jk.D r2 = r2.f83572a
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiPlayAssetsResponse> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            x9.r0 r0 = (p474x9.C6830r0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r8)
            jk.D r8 = r7.f83572a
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
            java.lang.Class<com.apple.android.music.mediaapi.repository.MediaApiPlayAssetsResponse> r2 = com.apple.android.music.mediaapi.repository.MediaApiPlayAssetsResponse.class
            vi.d r3 = r1.b(r2)
            if (r8 == 0) goto L2f
            jk.F r4 = r8.f61299g
            if (r4 == 0) goto L2f
            long r4 = r4.b()
            java.lang.Long r6 = new java.lang.Long
            r6.<init>(r4)
        L2f:
            java.util.Objects.toString(r3)
            java.util.Objects.toString(r0)
            if (r0 == 0) goto L67
            jk.F r8 = r8.f61299g
            if (r8 == 0) goto L46
            long r3 = r8.b()
            r5 = 0
            int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r8 != 0) goto L46
            goto L67
        L46:
            gk.r r7 = p474x9.C6790d1.a.f83405a     // Catch: java.lang.Throwable -> L60
            gk.b r8 = gk.EnumC5004b.AUTO_DETECT     // Catch: java.lang.Throwable -> L60
            ik.c r3 = r7.f58901b     // Catch: java.lang.Throwable -> L60
            vi.d r1 = r1.b(r2)     // Catch: java.lang.Throwable -> L60
            bk.c r1 = Eg.b.d(r3, r1)     // Catch: java.lang.Throwable -> L60
            Fj.i r7 = Fd.d.f(r7, r0, r1, r8)     // Catch: java.lang.Throwable -> L60
            java.lang.Object r7 = Fj.t.D(r7)     // Catch: java.lang.Throwable -> L60
            r0.close()
            return r7
        L60:
            r7 = move-exception
            throw r7     // Catch: java.lang.Throwable -> L62
        L62:
            r8 = move-exception
            Bd.c.g(r0, r7)
            throw r8
        L67:
            r8 = 0
            java.lang.Class[] r0 = new java.lang.Class[r8]
            java.lang.reflect.Constructor r0 = r2.getConstructor(r0)
            java.lang.Object[] r1 = new java.lang.Object[r8]
            java.lang.Object r0 = r0.newInstance(r1)
            boolean r1 = r0 instanceof com.apple.android.music.mediaapi.repository.MediaApiResponse
            if (r1 == 0) goto L88
            r1 = r0
            com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r1
            java.lang.Integer r7 = r7.f83574c
            if (r7 != 0) goto L84
            java.lang.Integer r7 = new java.lang.Integer
            r7.<init>(r8)
        L84:
            r1.setHttpStatusCode(r7)
            return r0
        L88:
            java.util.Objects.toString(r0)
            return r0
    }
}
