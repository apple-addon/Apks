package p281nc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class m extends p263mc.AbstractC5489h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p281nc.m f65847c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final O2.e.a<java.lang.String> f65848d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final O2.e.a<java.lang.String> f65849e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final O2.e.a<java.lang.String> f65850f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final O2.e.a<java.lang.String> f65851g = null;

    static {
            nc.m r0 = new nc.m
            r0.<init>()
            p281nc.m.f65847c = r0
            java.lang.String r0 = "charts-widget-playlist"
            O2.e$a r0 = O2.h.d(r0)
            p281nc.m.f65848d = r0
            java.lang.String r1 = "charts-widget-playlist-id"
            O2.e$a r1 = O2.h.d(r1)
            p281nc.m.f65849e = r1
            p281nc.m.f65850f = r0
            p281nc.m.f65851g = r1
            return
    }

    public m() {
            r0 = this;
            r0.<init>()
            return
    }

    public static void j(java.lang.String r12, com.apple.android.music.mediaapi.models.internals.TopChartsEntity[] r13) {
            if (r13 == 0) goto L53
            int r0 = r13.length
            r1 = 0
            r2 = r1
        L5:
            if (r2 >= r0) goto L53
            r3 = r13[r2]
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r3.getData()
            if (r4 == 0) goto L4c
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            int r6 = r4.length
            r7 = r1
        L16:
            if (r7 >= r6) goto L43
            r8 = r4[r7]
            java.lang.String r9 = r8.getTitle()
            java.lang.String r10 = "toUpperCase(...)"
            if (r9 == 0) goto L2c
            java.util.Locale r11 = java.util.Locale.ROOT
            java.lang.String r9 = r9.toUpperCase(r11)
            kotlin.jvm.internal.l.f(r9, r10)
            goto L2e
        L2c:
            java.lang.String r9 = ""
        L2e:
            java.util.Locale r11 = java.util.Locale.ROOT
            java.lang.String r11 = r12.toUpperCase(r11)
            kotlin.jvm.internal.l.f(r11, r10)
            boolean r9 = Gj.A.F(r9, r11, r1)
            if (r9 == 0) goto L40
            r5.add(r8)
        L40:
            int r7 = r7 + 1
            goto L16
        L43:
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = new com.apple.android.music.mediaapi.models.MediaEntity[r1]
            java.lang.Object[] r4 = r5.toArray(r4)
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r4
            goto L4d
        L4c:
            r4 = 0
        L4d:
            r3.setData(r4)
            int r2 = r2 + 1
            goto L5
        L53:
            return
    }

    public static java.util.ArrayList l(com.apple.android.music.mediaapi.models.MediaEntity r15) {
            java.util.Map r0 = r15.getRelationships()
            r1 = 0
            if (r0 == 0) goto L24
            java.lang.String r2 = "tracks"
            java.lang.Object r0 = r0.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            if (r0 == 0) goto L24
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getEntities()
            if (r0 == 0) goto L24
            java.util.List r0 = p042bi.n.m0(r0)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            r2 = 25
            java.util.List r0 = p042bi.v.G0(r0, r2)
            goto L25
        L24:
            r0 = r1
        L25:
            if (r0 == 0) goto L82
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r0 = r0.iterator()
            r3 = 0
        L33:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L81
            java.lang.Object r4 = r0.next()
            int r5 = r3 + 1
            if (r3 < 0) goto L7d
            com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
            java.lang.String r7 = r4.getId()
            if (r7 != 0) goto L4c
        L49:
            r10 = r15
            r6 = r1
            goto L75
        L4c:
            java.lang.String r6 = r4.getTitle()
            if (r6 == 0) goto L49
            boolean r8 = Gj.A.Q(r6)
            if (r8 != 0) goto L5a
            r8 = r6
            goto L5b
        L5a:
            r8 = r1
        L5b:
            if (r8 != 0) goto L5e
            goto L49
        L5e:
            java.lang.String r13 = r4.getSubtitle()
            java.lang.String r9 = r4.getImageUrl()
            boolean r12 = r4.isExplicit()
            mc.o r6 = new mc.o
            java.lang.Integer r14 = java.lang.Integer.valueOf(r3)
            r11 = 0
            r10 = r15
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14)
        L75:
            if (r6 == 0) goto L7a
            r2.add(r6)
        L7a:
            r3 = r5
            r15 = r10
            goto L33
        L7d:
            p042bi.o.z()
            throw r1
        L81:
            return r2
        L82:
            return r1
    }

    @Override // p263mc.AbstractC5489h
    public final O2.e.a<java.lang.String> c() {
            r0 = this;
            O2.e$a<java.lang.String> r0 = p281nc.m.f65850f
            return r0
    }

    @Override // p263mc.AbstractC5489h
    public final O2.e.a<java.lang.String> d() {
            r0 = this;
            O2.e$a<java.lang.String> r0 = p281nc.m.f65851g
            return r0
    }

    @Override // p263mc.AbstractC5489h
    public final Z2.AbstractC2753f0 e() {
            r0 = this;
            nc.d r0 = p281nc.d.f65817c
            return r0
    }

    @Override // p263mc.AbstractC5489h
    public final java.lang.Object f(java.lang.String r1, p263mc.C5485d r2) {
            r0 = this;
            java.io.Serializable r0 = r0.m(r1, r2)
            return r0
    }

    @Override // p263mc.AbstractC5489h
    public final java.lang.String h(int r3) {
            r2 = this;
            ja.E0 r2 = p202ja.h1.c()
            O2.e$a<java.lang.String> r0 = p202ja.h1.f60826a
            java.lang.String r0 = r0.f14422a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            O2.e$a r3 = O2.h.d(r3)
            java.lang.String r0 = ""
            java.lang.Object r2 = r2.d(r3, r0)
            java.lang.String r2 = (java.lang.String) r2
            int r3 = r2.length()
            if (r3 != 0) goto L2a
            r2 = 0
        L2a:
            return r2
    }

    public final java.lang.Object k(java.lang.String r9, p150gi.c r10) {
            r8 = this;
            boolean r0 = r10 instanceof p281nc.k
            if (r0 == 0) goto L13
            r0 = r10
            nc.k r0 = (p281nc.k) r0
            int r1 = r0.f65842e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f65842e = r1
            goto L18
        L13:
            nc.k r0 = new nc.k
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f65840c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f65842e
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2c
            java.lang.String r9 = r0.f65839b
            nc.m r8 = r0.f65838a
            p020ai.r.b(r10)
            goto L78
        L2c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L34:
            p020ai.r.b(r10)
            kotlin.Pair r10 = new kotlin.Pair
            java.lang.String r2 = "types"
            java.lang.String r5 = "playlists"
            r10.<init>(r2, r5)
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r5 = "with"
            java.lang.String r6 = "cityCharts,dailyGlobalTopCharts"
            r2.<init>(r5, r6)
            r5 = 200(0xc8, float:2.8E-43)
            java.lang.String r5 = java.lang.String.valueOf(r5)
            kotlin.Pair r6 = new kotlin.Pair
            java.lang.String r7 = "limit"
            r6.<init>(r7, r5)
            kotlin.Pair[] r10 = new kotlin.Pair[]{r10, r2, r6}
            java.util.Map r10 = p042bi.H.s(r10)
            mc.O r2 = p263mc.O.f65263a
            r2.getClass()
            com.apple.android.music.mediaapi.repository.WidgetRecommendationsMediaApiRepositoryHolder r2 = com.apple.android.music.mediaapi.repository.WidgetRecommendationsMediaApiRepositoryHolder.INSTANCE
            com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepository r2 = r2.getInstance()
            if (r2 == 0) goto L81
            r0.f65838a = r8
            r0.f65839b = r9
            r0.f65842e = r4
            java.lang.Object r10 = r2.queryTopCharts(r10, r0)
            if (r10 != r1) goto L78
            return r1
        L78:
            com.apple.android.music.mediaapi.repository.MediaApiTopChartsResponse r10 = (com.apple.android.music.mediaapi.repository.MediaApiTopChartsResponse) r10
            if (r10 == 0) goto L81
            com.apple.android.music.mediaapi.models.internals.TopChartsResult r10 = r10.getResults()
            goto L82
        L81:
            r10 = r3
        L82:
            if (r9 == 0) goto Le8
            int r0 = r9.length()
            if (r0 != 0) goto L8b
            goto Le8
        L8b:
            r8.getClass()
            java.lang.System.currentTimeMillis()
            com.apple.android.music.mediaapi.models.internals.TopChartsResult r8 = new com.apple.android.music.mediaapi.models.internals.TopChartsResult
            r8.<init>()
            if (r10 == 0) goto L9d
            com.apple.android.music.mediaapi.models.internals.TopChartsEntity[] r0 = r10.getSongs()
            goto L9e
        L9d:
            r0 = r3
        L9e:
            r8.setSongs(r0)
            if (r10 == 0) goto La8
            com.apple.android.music.mediaapi.models.internals.TopChartsEntity[] r0 = r10.getAlbums()
            goto La9
        La8:
            r0 = r3
        La9:
            r8.setAlbums(r0)
            if (r10 == 0) goto Lb3
            com.apple.android.music.mediaapi.models.internals.TopChartsEntity[] r0 = r10.getMusicVideos()
            goto Lb4
        Lb3:
            r0 = r3
        Lb4:
            r8.setMusicVideos(r0)
            if (r10 == 0) goto Lbe
            com.apple.android.music.mediaapi.models.internals.TopChartsEntity[] r0 = r10.getPlaylists()
            goto Lbf
        Lbe:
            r0 = r3
        Lbf:
            r8.setPlaylists(r0)
            if (r10 == 0) goto Lc9
            com.apple.android.music.mediaapi.models.internals.TopChartsEntity[] r0 = r10.getCityCharts()
            goto Lca
        Lc9:
            r0 = r3
        Lca:
            r8.setCityCharts(r0)
            if (r10 == 0) goto Ld3
            com.apple.android.music.mediaapi.models.internals.TopChartsEntity[] r3 = r10.getDailyGlobalTopCharts()
        Ld3:
            r8.setDailyGlobalTopCharts(r3)
            com.apple.android.music.mediaapi.models.internals.TopChartsEntity[] r10 = r8.getCityCharts()
            j(r9, r10)
            com.apple.android.music.mediaapi.models.internals.TopChartsEntity[] r10 = r8.getDailyGlobalTopCharts()
            j(r9, r10)
            java.lang.System.currentTimeMillis()
            return r8
        Le8:
            return r10
    }

    public final java.io.Serializable m(java.lang.String r9, p150gi.c r10) {
            r8 = this;
            boolean r0 = r10 instanceof p281nc.l
            if (r0 == 0) goto L13
            r0 = r10
            nc.l r0 = (p281nc.l) r0
            int r1 = r0.f65846d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f65846d = r1
            goto L18
        L13:
            nc.l r0 = new nc.l
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f65844b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f65846d
            r3 = 0
            r4 = 0
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L3b
            if (r2 == r6) goto L35
            if (r2 != r5) goto L2d
            p020ai.r.b(r10)
            goto La0
        L2d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L35:
            kotlin.jvm.internal.F r8 = r0.f65843a
            p020ai.r.b(r10)
            goto L57
        L3b:
            kotlin.jvm.internal.F r10 = J3.C1367y.a(r10)
            r10.f62969a = r9
            if (r9 == 0) goto L49
            boolean r9 = Gj.A.Q(r9)
            if (r9 == 0) goto L80
        L49:
            r0.f65843a = r10
            r0.f65846d = r6
            java.lang.Object r8 = r8.k(r3, r0)
            if (r8 != r1) goto L54
            goto L9f
        L54:
            r7 = r10
            r10 = r8
            r8 = r7
        L57:
            com.apple.android.music.mediaapi.models.internals.TopChartsResult r10 = (com.apple.android.music.mediaapi.models.internals.TopChartsResult) r10
            if (r10 == 0) goto L7c
            com.apple.android.music.mediaapi.models.internals.TopChartsEntity[] r9 = r10.getDailyGlobalTopCharts()
            if (r9 == 0) goto L7c
            java.lang.Object r9 = p042bi.n.W(r4, r9)
            com.apple.android.music.mediaapi.models.internals.TopChartsEntity r9 = (com.apple.android.music.mediaapi.models.internals.TopChartsEntity) r9
            if (r9 == 0) goto L7c
            com.apple.android.music.mediaapi.models.MediaEntity[] r9 = r9.getData()
            if (r9 == 0) goto L7c
            java.lang.Object r9 = p042bi.n.W(r4, r9)
            com.apple.android.music.mediaapi.models.MediaEntity r9 = (com.apple.android.music.mediaapi.models.MediaEntity) r9
            if (r9 == 0) goto L7c
            java.lang.String r9 = r9.getId()
            goto L7d
        L7c:
            r9 = r3
        L7d:
            r8.f62969a = r9
            r10 = r8
        L80:
            T r8 = r10.f62969a
            java.lang.String r8 = (java.lang.String) r8
            if (r8 == 0) goto Lb1
            w9.Q r8 = new w9.Q
            r8.<init>(r4)
            T r9 = r10.f62969a
            java.util.List r9 = Bd.c.l(r9)
            r0.f65843a = r3
            r0.f65846d = r5
            bi.y r10 = p042bi.y.f36259a
            java.lang.String r2 = "playlists"
            java.lang.Object r10 = r8.H(r2, r9, r10, r0)
            if (r10 != r1) goto La0
        L9f:
            return r1
        La0:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r10 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r10
            if (r10 == 0) goto Lb1
            com.apple.android.music.mediaapi.models.MediaEntity[] r8 = r10.getData()
            if (r8 == 0) goto Lb1
            java.lang.Object r8 = p042bi.n.W(r4, r8)
            com.apple.android.music.mediaapi.models.MediaEntity r8 = (com.apple.android.music.mediaapi.models.MediaEntity) r8
            return r8
        Lb1:
            return r3
    }
}
