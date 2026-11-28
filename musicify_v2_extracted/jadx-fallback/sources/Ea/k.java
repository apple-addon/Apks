package Ea;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.search.google.VoiceSearchHelper$search$3", f = "VoiceSearchHelper.kt", l = {381, 383, 384, 393, 406}, m = "invokeSuspend")
public final class k extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Ea.a.C0036a f3340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.String f3341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f3343d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f3344e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f3345f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Ea.a.C0036a f3346g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f3347h;

    public k(android.content.Context r1, java.lang.String r2, Ea.a.C0036a r3, java.lang.String r4, kotlin.coroutines.Continuation r5) {
            r0 = this;
            r0.f3344e = r1
            r0.f3345f = r2
            r0.f3346g = r3
            r0.f3347h = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            Ea.k r0 = new Ea.k
            android.content.Context r1 = r6.f3344e
            Ea.a$a r3 = r6.f3346g
            java.lang.String r2 = r6.f3345f
            java.lang.String r4 = r6.f3347h
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            r0.f3343d = r7
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Ea.k r0 = (Ea.k) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            r17 = this;
            r1 = r17
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r1.f3342c
            Ea.a$a r6 = r1.f3346g
            r3 = 1
            r9 = 3
            java.lang.String r4 = "key_api_token_musicAndroid"
            r10 = 0
            r5 = 0
            java.lang.String r7 = r1.f3345f
            r8 = 5
            r11 = 4
            r12 = 2
            java.lang.String r13 = r1.f3347h
            if (r0 == 0) goto L66
            if (r0 == r3) goto L5c
            if (r0 == r12) goto L52
            if (r0 == r9) goto L49
            if (r0 == r11) goto L32
            if (r0 != r8) goto L2a
            java.lang.Object r0 = r1.f3343d
            tb.g r0 = (p400tb.g) r0
            p020ai.r.b(r18)
            goto L1ed
        L2a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L32:
            java.lang.String r0 = r1.f3341b
            Ea.a$a r11 = r1.f3340a
            java.lang.Object r12 = r1.f3343d
            Nj.G r12 = (Nj.G) r12
            p020ai.r.b(r18)     // Catch: p400tb.g -> L44 java.lang.Exception -> L1bf
            r16 = r3
            r3 = r0
            r0 = r18
            goto L199
        L44:
            r0 = move-exception
            r16 = r3
            goto L1c8
        L49:
            java.lang.Object r0 = r1.f3343d
            Nj.G r0 = (Nj.G) r0
            p020ai.r.b(r18)
            goto Lbb
        L52:
            java.lang.Object r0 = r1.f3343d
            Nj.G r0 = (Nj.G) r0
            p020ai.r.b(r18)
            r12 = r18
            goto L9a
        L5c:
            java.lang.Object r0 = r1.f3343d
            Nj.G r0 = (Nj.G) r0
            p020ai.r.b(r18)
            r14 = r18
            goto L80
        L66:
            p020ai.r.b(r18)
            java.lang.Object r0 = r1.f3343d
            Nj.G r0 = (Nj.G) r0
            Ea.b r14 = Ea.b.f3295a
            ja.T r14 = p202ja.T.f60556a
            r1.f3343d = r0
            r1.f3342c = r3
            r14.getClass()
            java.lang.Object r14 = r14.e(r4, r1)
            if (r14 != r2) goto L80
            goto L1ec
        L80:
            java.lang.String r14 = (java.lang.String) r14
            Ea.b.f3301g = r14
            if (r14 != 0) goto Lbb
            D1.v.e()
            r1.f3343d = r0
            r1.f3342c = r12
            zb.e r12 = new zb.e
            r12.<init>(r3, r10)
            java.lang.Object r12 = Pb.e.b(r12, r1)
            if (r12 != r2) goto L9a
            goto L1ec
        L9a:
            com.apple.android.music.storeapi.model.responses.DeveloperToken r12 = (com.apple.android.music.storeapi.model.responses.DeveloperToken) r12
            if (r12 == 0) goto La3
            java.lang.String r12 = r12.getToken()
            goto La4
        La3:
            r12 = r10
        La4:
            Ea.b.f3301g = r12
            ja.T r12 = p202ja.T.f60556a
            java.lang.String r14 = Ea.b.f3301g
            r1.f3343d = r0
            r1.f3342c = r9
            java.lang.Object r12 = r12.g(r4, r14, r1)
            if (r12 != r2) goto Lb5
            goto Lb7
        Lb5:
            kotlin.Unit r12 = kotlin.Unit.f62964a
        Lb7:
            if (r12 != r2) goto Lbb
            goto L1ec
        Lbb:
            com.apple.android.music.utils.i r12 = com.apple.android.music.utils.C4153i.f51285a
            r12.getClass()
            lb.b r12 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r12 = r12.d()
            com.apple.android.music.storeapi.model.BagConfig r12 = r12.lastBagConfig()
            if (r12 == 0) goto Ld3
            java.lang.String r12 = r12.getCountryCode()
            goto Ld4
        Ld3:
            r12 = r10
        Ld4:
            android.content.Context r14 = r1.f3344e
            android.content.res.Resources r14 = r14.getResources()
            if (r12 != 0) goto Lde
            java.lang.String r12 = "us"
        Lde:
            java.lang.Object[] r12 = new java.lang.Object[]{r12}
            r15 = 2132019429(0x7f1408e5, float:1.9677193E38)
            java.lang.String r12 = r14.getString(r15, r12)
            java.lang.String r14 = "getString(...)"
            kotlin.jvm.internal.l.f(r12, r14)
            Ea.b r14 = Ea.b.f3295a
            r14.getClass()
            java.util.LinkedHashMap r14 = new java.util.LinkedHashMap
            r14.<init>()
            java.lang.String r15 = "with"
            r16 = r3
            java.lang.String r3 = "broadcastStations"
            r14.put(r15, r3)
            if (r7 == 0) goto L174
            java.lang.String r3 = "ARTIST"
            boolean r3 = r7.equals(r3)
            if (r3 == 0) goto L114
            java.lang.String r3 = "include[artists]"
            java.lang.String r15 = "default-playable-content"
            r14.put(r3, r15)
            r3 = r5
            goto L116
        L114:
            r3 = r16
        L116:
            java.lang.String r15 = "songs"
            boolean r15 = r7.equals(r15)
            if (r15 != 0) goto L126
            java.lang.String r15 = "albums"
            boolean r15 = r7.equals(r15)
            if (r15 == 0) goto L12f
        L126:
            java.lang.String r15 = Ea.b.f3299e
            if (r15 == 0) goto L12f
            java.lang.String r9 = "filter[artists]"
            r14.put(r9, r15)
        L12f:
            java.lang.String r9 = "PLAYLIST"
            boolean r9 = r7.equals(r9)
            if (r9 == 0) goto L16a
            java.lang.String r9 = Ea.b.f3298d
            if (r9 == 0) goto L16a
            java.lang.String r15 = "mix"
            boolean r9 = Gj.A.F(r9, r15, r5)
            if (r9 == 0) goto L16a
            java.lang.String r3 = Ea.b.f3297c
            kotlin.jvm.internal.l.d(r3)
            boolean r9 = Gj.A.F(r3, r15, r5)
            if (r9 != 0) goto L152
            java.lang.String r3 = r3.concat(r15)
        L152:
            java.lang.String r9 = " "
            java.lang.String r8 = ""
            java.lang.String r3 = Gj.w.B(r3, r9, r8)
            java.lang.String r8 = com.apple.android.music.utils.C4153i.a()
            java.lang.String r3 = Gj.w.B(r3, r15, r8)
            java.lang.String r8 = "filter[modules]"
            r14.put(r8, r3)
            r3 = r5
            r8 = r3
            goto L16c
        L16a:
            r8 = r16
        L16c:
            if (r3 == 0) goto L176
            java.lang.String r3 = "entity"
            r14.put(r3, r7)
            goto L176
        L174:
            r8 = r16
        L176:
            java.lang.String r3 = Ea.b.f3297c
            if (r8 == 0) goto L181
            if (r3 == 0) goto L181
            java.lang.String r8 = "term"
            r14.put(r8, r3)
        L181:
            java.lang.String r3 = Ea.b.f3301g     // Catch: p400tb.g -> L1b0 java.lang.Exception -> L1bf
            if (r3 == 0) goto L1bb
            D1.v.e()     // Catch: p400tb.g -> L1b0 java.lang.Exception -> L1bf
            r1.f3343d = r0     // Catch: p400tb.g -> L1b0 java.lang.Exception -> L1bf
            r1.f3340a = r6     // Catch: p400tb.g -> L1b0 java.lang.Exception -> L1bf
            r1.f3341b = r13     // Catch: p400tb.g -> L1b0 java.lang.Exception -> L1bf
            r1.f3342c = r11     // Catch: p400tb.g -> L1b0 java.lang.Exception -> L1bf
            java.lang.Object r0 = Kb.b.a(r12, r3, r14, r1)     // Catch: p400tb.g -> L1b0 java.lang.Exception -> L1bf
            if (r0 != r2) goto L197
            goto L1ec
        L197:
            r11 = r6
            r3 = r13
        L199:
            com.apple.android.music.storeapi.model.responses.search.VoiceSearchResponse r0 = (com.apple.android.music.storeapi.model.responses.search.VoiceSearchResponse) r0     // Catch: p400tb.g -> L1b0 java.lang.Exception -> L1bf
            java.util.List r8 = r0.getDataList()     // Catch: p400tb.g -> L1b0 java.lang.Exception -> L1bf
            java.util.Collection r8 = (java.util.Collection) r8     // Catch: p400tb.g -> L1b0 java.lang.Exception -> L1bf
            if (r8 == 0) goto L1b2
            boolean r8 = r8.isEmpty()     // Catch: p400tb.g -> L1b0 java.lang.Exception -> L1bf
            if (r8 == 0) goto L1aa
            goto L1b2
        L1aa:
            Ea.b r3 = Ea.b.f3295a     // Catch: p400tb.g -> L1b0 java.lang.Exception -> L1bf
            Ea.b.f(r3, r0, r11, r5)     // Catch: p400tb.g -> L1b0 java.lang.Exception -> L1bf
            goto L212
        L1b0:
            r0 = move-exception
            goto L1c8
        L1b2:
            Ea.b r0 = Ea.b.f3295a     // Catch: p400tb.g -> L1b0 java.lang.Exception -> L1bf
            r0.getClass()     // Catch: p400tb.g -> L1b0 java.lang.Exception -> L1bf
            Ea.b.k(r3, r11)     // Catch: p400tb.g -> L1b0 java.lang.Exception -> L1bf
            goto L212
        L1bb:
            r6.b(r13)     // Catch: p400tb.g -> L1b0 java.lang.Exception -> L1bf
            goto L212
        L1bf:
            Ea.b r0 = Ea.b.f3295a
            r0.getClass()
            r6.b(r13)
            goto L212
        L1c8:
            r3 = 401(0x191, float:5.62E-43)
            int r5 = r0.f76212a
            if (r5 != r3) goto L209
            boolean r3 = Ea.b.f3300f
            if (r3 != 0) goto L209
            Ea.b.f3300f = r16
            ja.T r3 = p202ja.T.f60556a
            r1.f3343d = r0
            r1.f3340a = r10
            r1.f3341b = r10
            r5 = 5
            r1.f3342c = r5
            java.lang.Object r0 = r3.g(r4, r10, r1)
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            if (r0 != r1) goto L1e8
            goto L1ea
        L1e8:
            kotlin.Unit r0 = kotlin.Unit.f62964a
        L1ea:
            if (r0 != r2) goto L1ed
        L1ec:
            return r2
        L1ed:
            Ea.b.f3301g = r10
            Ea.b r0 = Ea.b.f3295a
            r0.getClass()
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r4 = com.apple.android.music.AppleMusicApplication.a.a()
            Uj.d r0 = Ea.b.f3302h
            Ea.k r3 = new Ea.k
            r8 = 0
            r5 = r7
            r7 = r13
            r3.<init>(r4, r5, r6, r7, r8)
            r1 = 3
            Nj.C1699g.c(r0, r10, r10, r3, r1)
            goto L212
        L209:
            r7 = r13
            Ea.b r0 = Ea.b.f3295a
            r0.getClass()
            r6.b(r7)
        L212:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
