package p474x9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiOkHttpUtils$executeApiRequest$2", f = "MediaApiOkHttpUtils.kt", l = {}, m = "invokeSuspend")
public final class L0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.String>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ jk.D f83172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f83173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Integer f83174c;

    public L0(jk.D r1, java.lang.String r2, java.lang.Integer r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f83172a = r1
            r0.f83173b = r2
            r0.f83174c = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            x9.L0 r3 = new x9.L0
            java.lang.String r0 = r2.f83173b
            java.lang.Integer r1 = r2.f83174c
            jk.D r2 = r2.f83172a
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.String> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            x9.L0 r0 = (p474x9.L0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r8)
            jk.D r8 = r7.f83172a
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
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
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
            if (r0 == 0) goto L63
            jk.F r8 = r8.f61299g
            if (r8 == 0) goto L46
            long r3 = r8.b()
            r5 = 0
            int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r8 != 0) goto L46
            goto L63
        L46:
            java.nio.charset.Charset r7 = Gj.C1150b.f5517b     // Catch: java.lang.Throwable -> L5c
            java.io.InputStreamReader r8 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L5c
            r8.<init>(r0, r7)     // Catch: java.lang.Throwable -> L5c
            java.io.BufferedReader r7 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L5c
            r1 = 8192(0x2000, float:1.148E-41)
            r7.<init>(r8, r1)     // Catch: java.lang.Throwable -> L5c
            java.lang.String r7 = com.apple.android.music.library3.librarypin.p.n(r7)     // Catch: java.lang.Throwable -> L5c
            r0.close()
            return r7
        L5c:
            r7 = move-exception
            throw r7     // Catch: java.lang.Throwable -> L5e
        L5e:
            r8 = move-exception
            Bd.c.g(r0, r7)
            throw r8
        L63:
            r8 = 0
            java.lang.Class[] r0 = new java.lang.Class[r8]
            java.lang.reflect.Constructor r0 = r2.getConstructor(r0)
            java.lang.Object[] r1 = new java.lang.Object[r8]
            java.lang.Object r0 = r0.newInstance(r1)
            boolean r1 = r0 instanceof com.apple.android.music.mediaapi.repository.MediaApiResponse
            if (r1 == 0) goto L84
            r1 = r0
            com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r1
            java.lang.Integer r7 = r7.f83174c
            if (r7 != 0) goto L80
            java.lang.Integer r7 = new java.lang.Integer
            r7.<init>(r8)
        L80:
            r1.setHttpStatusCode(r7)
            return r0
        L84:
            java.util.Objects.toString(r0)
            return r0
    }
}
