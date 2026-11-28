package p474x9;

/* JADX INFO: renamed from: x9.v1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiOkHttpUtils$executeApiRequest$2", f = "MediaApiOkHttpUtils.kt", l = {}, m = "invokeSuspend")
public final class C6843v1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ jk.D f83629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f83630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Integer f83631c;

    public C6843v1(jk.D r1, java.lang.String r2, java.lang.Integer r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f83629a = r1
            r0.f83630b = r2
            r0.f83631c = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            x9.v1 r3 = new x9.v1
            java.lang.String r0 = r2.f83630b
            java.lang.Integer r1 = r2.f83631c
            jk.D r2 = r2.f83629a
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            x9.v1 r0 = (p474x9.C6843v1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r8)
            jk.D r8 = r7.f83629a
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
            java.lang.Class<com.apple.android.music.mediaapi.repository.MediaApiResponse> r2 = com.apple.android.music.mediaapi.repository.MediaApiResponse.class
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
            java.lang.Integer r7 = r7.f83631c
            r1 = 0
            if (r0 == 0) goto L95
            jk.F r3 = r8.f61299g
            if (r3 == 0) goto L49
            long r3 = r3.b()
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L49
            goto L95
        L49:
            gk.r r2 = p474x9.C6790d1.a.f83405a     // Catch: java.lang.Throwable -> L86
            gk.b r3 = gk.EnumC5004b.AUTO_DETECT     // Catch: java.lang.Throwable -> L86
            r2.getClass()     // Catch: java.lang.Throwable -> L86
            com.apple.android.music.mediaapi.repository.MediaApiResponse$Companion r4 = com.apple.android.music.mediaapi.repository.MediaApiResponse.Companion     // Catch: java.lang.Throwable -> L86
            bk.c r4 = r4.serializer()     // Catch: java.lang.Throwable -> L86
            Fj.i r2 = Fd.d.f(r2, r0, r4, r3)     // Catch: java.lang.Throwable -> L86
            java.lang.Object r2 = Fj.t.D(r2)     // Catch: java.lang.Throwable -> L86
            com.apple.android.music.mediaapi.repository.MediaApiResponse r2 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r2     // Catch: java.lang.Throwable -> L86
            if (r7 != 0) goto L67
            java.lang.Integer r7 = new java.lang.Integer     // Catch: java.lang.Throwable -> L86
            r7.<init>(r1)     // Catch: java.lang.Throwable -> L86
        L67:
            r2.setHttpStatusCode(r7)     // Catch: java.lang.Throwable -> L86
            jk.t r7 = r8.f61298f
            java.lang.String r8 = "Cache-Control"
            java.lang.String r8 = r7.d(r8)     // Catch: java.lang.Throwable -> L86
            if (r8 == 0) goto L88
            jk.d r8 = jk.C5165d.f61359n     // Catch: java.lang.Throwable -> L86
            jk.d r7 = jk.C5165d.b.a(r7)     // Catch: java.lang.Throwable -> L86
            int r7 = r7.f61363c     // Catch: java.lang.Throwable -> L86
            long r7 = (long) r7     // Catch: java.lang.Throwable -> L86
            java.lang.Long r1 = new java.lang.Long     // Catch: java.lang.Throwable -> L86
            r1.<init>(r7)     // Catch: java.lang.Throwable -> L86
            r2.setExpiration(r1)     // Catch: java.lang.Throwable -> L86
            goto L88
        L86:
            r7 = move-exception
            goto L8f
        L88:
            r2.getExpiration()     // Catch: java.lang.Throwable -> L86
            r0.close()
            return r2
        L8f:
            throw r7     // Catch: java.lang.Throwable -> L90
        L90:
            r8 = move-exception
            Bd.c.g(r0, r7)
            throw r8
        L95:
            java.lang.Class[] r8 = new java.lang.Class[r1]
            java.lang.reflect.Constructor r8 = r2.getConstructor(r8)
            java.lang.Object[] r0 = new java.lang.Object[r1]
            java.lang.Object r8 = r8.newInstance(r0)
            boolean r0 = r8 instanceof com.apple.android.music.mediaapi.repository.MediaApiResponse
            if (r0 == 0) goto Lb3
            r0 = r8
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0
            if (r7 != 0) goto Laf
            java.lang.Integer r7 = new java.lang.Integer
            r7.<init>(r1)
        Laf:
            r0.setHttpStatusCode(r7)
            return r8
        Lb3:
            java.util.Objects.toString(r8)
            return r8
    }
}
