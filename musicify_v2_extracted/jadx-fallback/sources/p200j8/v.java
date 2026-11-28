package p200j8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.concerts.ConcertUtils$fetchAndPlayArtistRadio$1", f = "ConcertUtils.kt", l = {109, 111}, m = "invokeSuspend")
public final class v extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f60346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f60347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ N8.q f60348d;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertUtils$fetchAndPlayArtistRadio$1$1", f = "ConcertUtils.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.model.CollectionItemView f60349a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ android.content.Context f60350b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ N8.q f60351c;

        public a(com.apple.android.music.model.CollectionItemView r1, android.content.Context r2, N8.q r3, kotlin.coroutines.Continuation<? super j8.v.a> r4) {
                r0 = this;
                r0.f60349a = r1
                r0.f60350b = r2
                r0.f60351c = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                j8.v$a r3 = new j8.v$a
                android.content.Context r0 = r2.f60350b
                N8.q r1 = r2.f60351c
                com.apple.android.music.model.CollectionItemView r2 = r2.f60349a
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                j8.v$a r0 = (j8.v.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                r12 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r13)
                android.content.Context r13 = r12.f60350b
                r0 = 0
                com.apple.android.music.model.CollectionItemView r1 = r12.f60349a
                com.apple.android.music.player.L0.G(r13, r1, r0)
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.PLAY
                r13 = 0
                if (r1 == 0) goto L1a
                java.lang.String r0 = r1.getId()
                r5 = r0
                goto L1b
            L1a:
                r5 = r13
            L1b:
                java.util.HashMap r0 = new java.util.HashMap
                r0.<init>()
                N8.c$c r2 = N8.c.Companion
                r2.getClass()
                r2 = 9
                java.lang.String r2 = N8.c.C0128c.a(r2)
                java.lang.String r6 = "kind"
                r0.put(r6, r2)
                java.util.HashMap r8 = new java.util.HashMap
                r8.<init>()
                java.lang.String r2 = "actionDetails"
                r8.put(r2, r0)
                if (r1 == 0) goto L40
                java.lang.String r13 = r1.getRecommendationId()
            L40:
                java.lang.String r0 = "data.reco.dataSetId"
                java.util.HashMap r11 = J3.B.b(r0, r13)
                r9 = 0
                java.lang.String r10 = "contextualAction"
                N8.q r2 = r12.f60351c
                r6 = 0
                r7 = 0
                com.apple.android.music.metrics.c.g(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
        }
    }

    public v(java.lang.String r1, android.content.Context r2, N8.q r3, kotlin.coroutines.Continuation<? super p200j8.v> r4) {
            r0 = this;
            r0.f60346b = r1
            r0.f60347c = r2
            r0.f60348d = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            j8.v r3 = new j8.v
            android.content.Context r0 = r2.f60347c
            N8.q r1 = r2.f60348d
            java.lang.String r2 = r2.f60346b
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            j8.v r0 = (p200j8.v) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f60345a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            p020ai.r.b(r8)     // Catch: java.lang.Exception -> L5f
            goto L61
        L10:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L18:
            p020ai.r.b(r8)     // Catch: java.lang.Exception -> L5f
            goto L30
        L1c:
            p020ai.r.b(r8)
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r8 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion     // Catch: java.lang.Exception -> L5f
            w9.a r8 = r8.getMediaApiWithHTTPCache()     // Catch: java.lang.Exception -> L5f
            java.lang.String r1 = r7.f60346b     // Catch: java.lang.Exception -> L5f
            r7.f60345a = r3     // Catch: java.lang.Exception -> L5f
            java.lang.Object r8 = r8.g(r1, r7)     // Catch: java.lang.Exception -> L5f
            if (r8 != r0) goto L30
            goto L5e
        L30:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r8     // Catch: java.lang.Exception -> L5f
            r1 = 0
            if (r8 == 0) goto L48
            com.apple.android.music.mediaapi.models.MediaEntity[] r8 = r8.getData()     // Catch: java.lang.Exception -> L5f
            if (r8 == 0) goto L48
            java.lang.Object r8 = p042bi.n.S(r8)     // Catch: java.lang.Exception -> L5f
            com.apple.android.music.mediaapi.models.MediaEntity r8 = (com.apple.android.music.mediaapi.models.MediaEntity) r8     // Catch: java.lang.Exception -> L5f
            if (r8 == 0) goto L48
            com.apple.android.music.model.CollectionItemView r8 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r8, r1, r3, r1)     // Catch: java.lang.Exception -> L5f
            goto L49
        L48:
            r8 = r1
        L49:
            Xj.c r3 = Nj.Y.f13596a     // Catch: java.lang.Exception -> L5f
            Oj.e r3 = Uj.q.f22955a     // Catch: java.lang.Exception -> L5f
            j8.v$a r4 = new j8.v$a     // Catch: java.lang.Exception -> L5f
            android.content.Context r5 = r7.f60347c     // Catch: java.lang.Exception -> L5f
            N8.q r6 = r7.f60348d     // Catch: java.lang.Exception -> L5f
            r4.<init>(r8, r5, r6, r1)     // Catch: java.lang.Exception -> L5f
            r7.f60345a = r2     // Catch: java.lang.Exception -> L5f
            java.lang.Object r7 = Nj.C1699g.f(r3, r4, r7)     // Catch: java.lang.Exception -> L5f
            if (r7 != r0) goto L61
        L5e:
            return r0
        L5f:
            j8.w r7 = p200j8.w.f60352a
        L61:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
