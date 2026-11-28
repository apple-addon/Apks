package p421uc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class J extends p263mc.AbstractC5494m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p421uc.J f76574c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.lang.String f76575d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final O2.e.a<java.lang.String> f76576e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final O2.e.a<java.lang.String> f76577f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final java.lang.Class<?> f76578g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final uc.J.a f76579h = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public final void onEventMainThread(com.apple.android.music.events.RecentlyPlayedUpdateEvent r2) {
                r1 = this;
                java.lang.String r1 = "event"
                kotlin.jvm.internal.l.g(r2, r1)
                uc.J r1 = p421uc.J.f76574c
                r1.getClass()
                r2 = 3
                r0 = 0
                p263mc.AbstractC5494m.g(r1, r0, r0, r2)
                return
        }
    }

    static {
            uc.J r0 = new uc.J
            r0.<init>()
            p421uc.J.f76574c = r0
            java.lang.Class<uc.J> r0 = p421uc.J.class
            java.lang.String r0 = r0.getSimpleName()
            p421uc.J.f76575d = r0
            java.lang.String r0 = "recently-played-widget-cache"
            O2.e$a r0 = O2.h.d(r0)
            p421uc.J.f76576e = r0
            p421uc.J.f76577f = r0
            java.lang.Class<com.apple.android.music.widget.RecentlyPlayedWidgetProvider> r0 = com.apple.android.music.widget.RecentlyPlayedWidgetProvider.class
            p421uc.J.f76578g = r0
            uc.J$a r0 = new uc.J$a
            r0.<init>()
            p421uc.J.f76579h = r0
            i()     // Catch: java.lang.Throwable -> L2a
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L2a
            goto L2f
        L2a:
            r0 = move-exception
            ai.q$a r0 = p020ai.r.a(r0)
        L2f:
            java.lang.Throwable r0 = p020ai.q.a(r0)
            if (r0 == 0) goto L3a
            uc.J r0 = p421uc.J.f76574c
            r0.getClass()
        L3a:
            return
    }

    public J() {
            r0 = this;
            r0.<init>()
            return
    }

    public static void i() {
            mc.O r0 = p263mc.O.f65263a
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            r0.getClass()
            java.lang.Class<?> r0 = p421uc.J.f76578g
            int[] r0 = p263mc.O.d(r1, r0)
            if (r0 == 0) goto L27
            int r0 = r0.length
            if (r0 != 0) goto L17
            goto L27
        L17:
            lh.b r0 = p248lh.b.b()
            uc.J$a r1 = p421uc.J.f76579h
            boolean r2 = r0.e(r1)
            if (r2 != 0) goto L27
            r2 = 0
            r0.j(r2, r1, r2)
        L27:
            return
    }

    @Override // p263mc.AbstractC5494m
    public final O2.e.a<java.lang.String> a() {
            r0 = this;
            O2.e$a<java.lang.String> r0 = p421uc.J.f76577f
            return r0
    }

    @Override // p263mc.AbstractC5494m
    public final java.lang.Class<?> b() {
            r0 = this;
            java.lang.Class<?> r0 = p421uc.J.f76578g
            return r0
    }

    @Override // p263mc.AbstractC5494m
    public final java.lang.String d() {
            r0 = this;
            java.lang.String r0 = p421uc.J.f76575d
            return r0
    }

    @Override // p263mc.AbstractC5494m
    public final Z2.AbstractC2753f0 e() {
            r0 = this;
            uc.e r0 = p421uc.C6297e.f76598c
            return r0
    }

    @Override // p263mc.AbstractC5494m
    public final java.lang.Object f(boolean r1, p263mc.C5490i r2) {
            r0 = this;
            java.io.Serializable r0 = r0.k(r1, r2)
            return r0
    }

    public final java.util.ArrayList j(java.util.List r10) {
            r9 = this;
            r9 = 0
            if (r10 == 0) goto L4d
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r10 = r10.iterator()
        Le:
            boolean r1 = r10.hasNext()
            if (r1 == 0) goto L4c
            java.lang.Object r1 = r10.next()
            r6 = r1
            com.apple.android.music.mediaapi.models.MediaEntity r6 = (com.apple.android.music.mediaapi.models.MediaEntity) r6
            java.lang.String r3 = r6.getId()
            if (r3 != 0) goto L23
        L21:
            r2 = r9
            goto L46
        L23:
            java.lang.String r1 = r6.getTitle()
            if (r1 == 0) goto L21
            boolean r2 = Gj.A.Q(r1)
            if (r2 != 0) goto L31
            r4 = r1
            goto L32
        L31:
            r4 = r9
        L32:
            if (r4 != 0) goto L35
            goto L21
        L35:
            java.lang.String r8 = r6.getSubtitle()
            java.lang.String r5 = r6.getImageUrl()
            boolean r7 = r6.isExplicit()
            mc.H r2 = new mc.H
            r2.<init>(r3, r4, r5, r6, r7, r8)
        L46:
            if (r2 == 0) goto Le
            r0.add(r2)
            goto Le
        L4c:
            return r0
        L4d:
            return r9
    }

    public final java.io.Serializable k(boolean r8, p150gi.c r9) {
            r7 = this;
            boolean r0 = r9 instanceof p421uc.I
            if (r0 == 0) goto L13
            r0 = r9
            uc.I r0 = (p421uc.I) r0
            int r1 = r0.f76573c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f76573c = r1
            goto L18
        L13:
            uc.I r0 = new uc.I
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r7 = r0.f76571a
            fi.a r9 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f76573c
            r2 = 1
            r3 = 2
            if (r1 == 0) goto L36
            if (r1 == r2) goto L32
            if (r1 != r3) goto L2a
            p020ai.r.b(r7)
            goto L92
        L2a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L32:
            p020ai.r.b(r7)
            goto L84
        L36:
            p020ai.r.b(r7)
            mc.O r7 = p263mc.O.f65263a
            r7.getClass()
            Qb.a r7 = Qb.a.f15781a
            r7.getClass()
            boolean r7 = Qb.a.h()
            if (r7 != 0) goto L4b
            goto Lc7
        L4b:
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.String r1 = "types"
            java.lang.String r4 = "albums,playlists,stations"
            r7.<init>(r1, r4)
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r4 = "displayFilter[kind]"
            java.lang.String r5 = "MusicSuperHeroShelf,MusicNotesHeroShelf,MusicCoverShelf,MusicUpsellShelf"
            r1.<init>(r4, r5)
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.String r5 = "extend"
            java.lang.String r6 = "canonicalKind"
            r4.<init>(r5, r6)
            kotlin.Pair[] r7 = new kotlin.Pair[]{r7, r1, r4}
            java.util.Map r7 = p042bi.H.s(r7)
            com.apple.android.music.mediaapi.repository.WidgetRecommendationsMediaApiRepositoryHolder r1 = com.apple.android.music.mediaapi.repository.WidgetRecommendationsMediaApiRepositoryHolder.INSTANCE
            com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepository r1 = r1.getInstance()
            if (r1 != 0) goto L77
            goto Lc7
        L77:
            if (r8 == 0) goto L87
            com.apple.android.music.mediaapi.repository.RecommendationType r8 = com.apple.android.music.mediaapi.repository.RecommendationType.RECENTLY_PLAYED
            r0.f76573c = r2
            java.lang.Object r7 = r1.refreshRecommendationsByType(r8, r7, r0)
            if (r7 != r9) goto L84
            goto L91
        L84:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r7 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r7
            goto L94
        L87:
            com.apple.android.music.mediaapi.repository.RecommendationType r8 = com.apple.android.music.mediaapi.repository.RecommendationType.RECENTLY_PLAYED
            r0.f76573c = r3
            java.lang.Object r7 = r1.queryRecommendationsByType(r8, r7, r0)
            if (r7 != r9) goto L92
        L91:
            return r9
        L92:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r7 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r7
        L94:
            if (r7 == 0) goto Lc7
            com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r7.getData()
            if (r7 == 0) goto Lc7
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            int r9 = r7.length
            r0 = 0
        La3:
            if (r0 >= r9) goto Lc6
            r1 = r7[r0]
            boolean r2 = r1 instanceof com.apple.android.music.mediaapi.models.RadioStation
            if (r2 != 0) goto Lb3
            boolean r2 = r1 instanceof com.apple.android.music.mediaapi.models.Playlist
            if (r2 != 0) goto Lb3
            boolean r2 = r1 instanceof com.apple.android.music.mediaapi.models.Album
            if (r2 == 0) goto Lc3
        Lb3:
            java.lang.String r2 = r1.getTitle()
            if (r2 == 0) goto Lc3
            boolean r2 = Gj.A.Q(r2)
            if (r2 == 0) goto Lc0
            goto Lc3
        Lc0:
            r8.add(r1)
        Lc3:
            int r0 = r0 + 1
            goto La3
        Lc6:
            return r8
        Lc7:
            r7 = 0
            return r7
    }
}
