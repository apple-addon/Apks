package I9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$queryAnthem$2", f = "MediaApiPlaylistSessionImpl.kt", l = {1220, 1227}, m = "invokeSuspend")
public final class n extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.String f7496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f7498c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ I9.d f7499d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ K9.a f7500e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f7501f;

    public n(I9.d r1, K9.a r2, java.lang.String r3, kotlin.coroutines.Continuation<? super I9.n> r4) {
            r0 = this;
            r0.f7499d = r1
            r0.f7500e = r2
            r0.f7501f = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            I9.n r0 = new I9.n
            K9.a r1 = r3.f7500e
            java.lang.String r2 = r3.f7501f
            I9.d r3 = r3.f7499d
            r0.<init>(r3, r1, r2, r5)
            r0.f7498c = r4
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            I9.n r0 = (I9.n) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            r12 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r12.f7497b
            java.lang.String r4 = r12.f7501f
            K9.a r3 = r12.f7500e
            I9.d r9 = r12.f7499d
            java.lang.String r10 = ""
            r2 = 2
            r11 = 1
            if (r1 == 0) goto L2f
            if (r1 == r11) goto L26
            if (r1 != r2) goto L1e
            java.lang.String r0 = r12.f7496a
            java.lang.Object r12 = r12.f7498c
            Nj.G r12 = (Nj.G) r12
            p020ai.r.b(r13)
            goto L7b
        L1e:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L26:
            java.lang.Object r1 = r12.f7498c
            Nj.G r1 = (Nj.G) r1
            p020ai.r.b(r13)
            r13 = r1
            goto L41
        L2f:
            p020ai.r.b(r13)
            java.lang.Object r13 = r12.f7498c
            Nj.G r13 = (Nj.G) r13
            r12.f7498c = r13
            r12.f7497b = r11
            java.lang.Object r1 = I9.d.I(r9, r12)
            if (r1 != r0) goto L41
            goto L76
        L41:
            r1 = 0
            r9.f7418y = r1
            r9.f7419z = r1
            r5 = 0
            r9.f7394A = r5
            I9.y r1 = r9.f7403h
            java.lang.String r5 = "playlist_id_key"
            java.lang.String r5 = r1.e(r5)
            I9.y r1 = r9.f7403h
            java.lang.String r6 = "playlist_name_key"
            java.lang.String r1 = r1.e(r6)
            if (r1 != 0) goto L5e
            r6 = r10
            goto L5f
        L5e:
            r6 = r1
        L5f:
            I9.y r1 = r9.f7403h
            java.lang.String r7 = "playlist_version_hash_key"
            java.lang.String r7 = r1.e(r7)
            r12.f7498c = r13
            r12.f7496a = r6
            r12.f7497b = r2
            I9.d r2 = r12.f7499d
            r8 = r12
            java.lang.Object r12 = I9.d.J(r2, r3, r4, r5, r6, r7, r8)
            if (r12 != r0) goto L77
        L76:
            return r0
        L77:
            r0 = r13
            r13 = r12
            r12 = r0
            r0 = r6
        L7b:
            G9.a r13 = (G9.a) r13
            java.lang.String r1 = r9.f7402g
            if (r13 == 0) goto Lb2
            G9.b r1 = r13.f5145a
            if (r1 == 0) goto Lb2
            ci.c r13 = r9.P(r0, r13)
            I9.y r0 = r9.f7403h     // Catch: java.lang.Exception -> L8f
            r0.i(r13)     // Catch: java.lang.Exception -> L8f
            goto Lac
        L8f:
            r0 = move-exception
            r13 = r0
            ei.e r12 = r12.getCoroutineContext()
            Nj.C1727u0.i(r12)
            r13.toString()
            K6.a r12 = K6.a.SESSION
            java.lang.String r13 = r13.getMessage()
            if (r13 != 0) goto La4
            goto La5
        La4:
            r10 = r13
        La5:
            r13 = 12
            Ee.f r0 = r9.f7401f
            Ee.f.b(r0, r10, r12, r13)
        Lac:
            I9.d.K(r9, r3, r1)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        Lb2:
            if (r13 == 0) goto Lb7
            I9.d.H(r9, r13, r0)
        Lb7:
            r9.Y(r11)
            K9.b r12 = K9.b.QUERY
            r13 = 0
            r0 = 6
            I9.d.X(r9, r12, r13, r4, r0)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }
}
