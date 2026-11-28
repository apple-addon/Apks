package p439vc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class q extends p263mc.AbstractC5489h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p439vc.q f77654c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final O2.e.a<java.lang.String> f77655d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final O2.e.a<java.lang.String> f77656e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final O2.e.a<java.lang.String> f77657f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final O2.e.a<java.lang.String> f77658g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final java.util.ArrayList f77659h = null;

    static {
            vc.q r0 = new vc.q
            r0.<init>()
            p439vc.q.f77654c = r0
            java.lang.String r0 = "recommendations-widget-recommendation"
            O2.e$a r0 = O2.h.d(r0)
            p439vc.q.f77655d = r0
            java.lang.String r1 = "recommendations-widget-recommendation-id"
            O2.e$a r1 = O2.h.d(r1)
            p439vc.q.f77656e = r1
            p439vc.q.f77657f = r0
            p439vc.q.f77658g = r1
            hi.a r0 = com.apple.android.music.mediaapi.repository.RecommendationType.getEntries()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L28:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L41
            java.lang.Object r2 = r0.next()
            r3 = r2
            com.apple.android.music.mediaapi.repository.RecommendationType r3 = (com.apple.android.music.mediaapi.repository.RecommendationType) r3
            com.apple.android.music.mediaapi.repository.RecommendationType r4 = com.apple.android.music.mediaapi.repository.RecommendationType.RECENTLY_PLAYED
            if (r3 == r4) goto L28
            com.apple.android.music.mediaapi.repository.RecommendationType r4 = com.apple.android.music.mediaapi.repository.RecommendationType.APPWIDGET_RECOMMENDATIONS
            if (r3 == r4) goto L28
            r1.add(r2)
            goto L28
        L41:
            p439vc.q.f77659h = r1
            return
    }

    public q() {
            r0 = this;
            r0.<init>()
            return
    }

    public static java.util.ArrayList j(com.apple.android.music.mediaapi.models.Recommendation r17) {
            r0 = 1
            java.util.Map r1 = r17.getRelationships()
            if (r1 == 0) goto L33
            java.lang.String r3 = "contents"
            java.lang.Object r1 = r1.get(r3)
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
            if (r1 == 0) goto L33
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r1.getEntities()
            if (r1 == 0) goto L33
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            int r4 = r1.length
            r5 = 0
        L1e:
            if (r5 >= r4) goto L34
            r6 = r1[r5]
            boolean r7 = r6 instanceof com.apple.android.music.mediaapi.models.Album
            if (r7 != 0) goto L2e
            boolean r7 = r6 instanceof com.apple.android.music.mediaapi.models.Playlist
            if (r7 != 0) goto L2e
            boolean r7 = r6 instanceof com.apple.android.music.mediaapi.models.RadioStation
            if (r7 == 0) goto L31
        L2e:
            r3.add(r6)
        L31:
            int r5 = r5 + r0
            goto L1e
        L33:
            r3 = 0
        L34:
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r17.getAttributes()
            if (r1 == 0) goto L3f
            java.lang.String r1 = r1.getCanonicalKind()
            goto L40
        L3f:
            r1 = 0
        L40:
            hi.a r4 = com.apple.android.music.mediaapi.repository.RecommendationType.getEntries()
            java.util.Iterator r4 = r4.iterator()
        L48:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L60
            java.lang.Object r5 = r4.next()
            r6 = r5
            com.apple.android.music.mediaapi.repository.RecommendationType r6 = (com.apple.android.music.mediaapi.repository.RecommendationType) r6
            java.lang.String r6 = r6.getModuleName()
            boolean r6 = kotlin.jvm.internal.l.c(r6, r1)
            if (r6 == 0) goto L48
            goto L61
        L60:
            r5 = 0
        L61:
            com.apple.android.music.mediaapi.repository.RecommendationType r5 = (com.apple.android.music.mediaapi.repository.RecommendationType) r5
            if (r5 != 0) goto L67
            com.apple.android.music.mediaapi.repository.RecommendationType r5 = com.apple.android.music.mediaapi.repository.RecommendationType.TOP_PICKS
        L67:
            if (r3 == 0) goto L200
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r3 = r3.iterator()
        L72:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L1ff
            java.lang.Object r4 = r3.next()
            r10 = r4
            com.apple.android.music.mediaapi.models.MediaEntity r10 = (com.apple.android.music.mediaapi.models.MediaEntity) r10
            java.lang.String r7 = r10.getId()
            if (r7 != 0) goto L8a
            r6 = 0
            r16 = 0
            goto L1f8
        L8a:
            java.lang.String r4 = r10.getTitle()
            if (r4 == 0) goto L9b
            boolean r6 = Gj.A.Q(r4)
            if (r6 != 0) goto L98
            r8 = r4
            goto L99
        L98:
            r8 = 0
        L99:
            if (r8 != 0) goto L9f
        L9b:
            r16 = 0
            goto L1f6
        L9f:
            vc.q r4 = p439vc.q.f77654c
            r4.getClass()
            com.apple.android.music.AppleMusicApplication r4 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r4 = com.apple.android.music.AppleMusicApplication.a.a()
            boolean r6 = r10 instanceof com.apple.android.music.mediaapi.models.RadioStation
            if (r6 == 0) goto Lb0
            r13 = 0
            goto Leb
        Lb0:
            boolean r6 = r10 instanceof com.apple.android.music.mediaapi.models.Playlist
            if (r6 == 0) goto Le6
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r10.getAttributes()
            if (r6 == 0) goto Lce
            java.lang.String r6 = r6.getLastModifiedDate()
            if (r6 == 0) goto Lce
            int r9 = com.apple.android.music.utils.J.f51137b
            java.time.Instant r6 = java.time.Instant.parse(r6)
            java.util.Date r6 = java.util.Date.from(r6)
            kotlin.jvm.internal.l.d(r6)
            goto Lcf
        Lce:
            r6 = 0
        Lcf:
            java.lang.String r4 = com.apple.android.music.utils.C4153i.k(r4, r6)
            if (r4 == 0) goto Lde
            boolean r6 = Gj.A.Q(r4)
            if (r6 == 0) goto Ldc
            goto Lde
        Ldc:
            r13 = r4
            goto Leb
        Lde:
            r4 = r10
            com.apple.android.music.mediaapi.models.Playlist r4 = (com.apple.android.music.mediaapi.models.Playlist) r4
            java.lang.String r4 = r4.getSubtitle()
            goto Ldc
        Le6:
            java.lang.String r4 = r10.getSubtitle()
            goto Ldc
        Leb:
            com.apple.android.music.mediaapi.repository.RecommendationType r4 = com.apple.android.music.mediaapi.repository.RecommendationType.NEW_RELEASES
            if (r5 != r4) goto L1d3
            android.content.Context r4 = com.apple.android.music.AppleMusicApplication.a.a()
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r10.getAttributes()
            if (r6 == 0) goto L1d0
            java.util.Date r6 = r6.getReleaseDate()
            if (r6 == 0) goto L1d0
            java.util.Date r9 = new java.util.Date
            r9.<init>()
            long r11 = r9.getTime()
            long r14 = r6.getTime()
            long r11 = r11 - r14
            r6 = 1000(0x3e8, float:1.401E-42)
            long r14 = (long) r6
            long r11 = r11 / r14
            double r11 = (double) r11
            r14 = 0
            int r6 = (r11 > r14 ? 1 : (r11 == r14 ? 0 : -1))
            if (r6 >= 0) goto L119
            r11 = r14
        L119:
            r14 = 4680673776000565248(0x40f5180000000000, double:86400.0)
            int r6 = (r11 > r14 ? 1 : (r11 == r14 ? 0 : -1))
            if (r6 >= 0) goto L148
            r14 = 4660134898793709568(0x40ac200000000000, double:3600.0)
            double r11 = r11 / r14
            double r11 = java.lang.Math.floor(r11)
            int r6 = (int) r11
            if (r6 >= r0) goto L130
            r6 = r0
        L130:
            android.content.res.Resources r4 = r4.getResources()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r9 = new java.lang.Object[]{r9}
            r11 = 2131886086(0x7f120006, float:1.940674E38)
            java.lang.String r4 = r4.getQuantityString(r11, r6, r9)
            r14 = r4
            r16 = 0
            goto L1e6
        L148:
            double r14 = r11 / r14
            double r14 = java.lang.Math.floor(r14)
            int r6 = (int) r14
            r14 = 4693442404533927936(0x4122750000000000, double:604800.0)
            int r9 = (r11 > r14 ? 1 : (r11 == r14 ? 0 : -1))
            r16 = 0
            r2 = 2
            if (r9 >= 0) goto L18d
            if (r6 == r0) goto L181
            if (r6 == r2) goto L175
            android.content.res.Resources r2 = r4.getResources()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            r9 = 2131886085(0x7f120005, float:1.9406739E38)
            java.lang.String r4 = r2.getQuantityString(r9, r6, r4)
        L172:
            r14 = r4
            goto L1e6
        L175:
            android.content.res.Resources r2 = r4.getResources()
            r4 = 2132017662(0x7f1401fe, float:1.9673609E38)
            java.lang.String r4 = r2.getString(r4)
            goto L172
        L181:
            android.content.res.Resources r2 = r4.getResources()
            r4 = 2132017661(0x7f1401fd, float:1.9673607E38)
            java.lang.String r4 = r2.getString(r4)
            goto L172
        L18d:
            double r14 = r11 / r14
            double r14 = java.lang.Math.floor(r14)
            int r6 = (int) r14
            r14 = 4702894905927139328(0x414409fffbc80000, double:2626559.9670410156)
            int r9 = (r11 > r14 ? 1 : (r11 == r14 ? 0 : -1))
            if (r9 >= 0) goto L1cd
            if (r6 == r0) goto L1c1
            if (r6 == r2) goto L1b5
            android.content.res.Resources r2 = r4.getResources()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            r9 = 2131886087(0x7f120007, float:1.9406743E38)
            java.lang.String r4 = r2.getQuantityString(r9, r6, r4)
            goto L172
        L1b5:
            android.content.res.Resources r2 = r4.getResources()
            r4 = 2132017667(0x7f140203, float:1.9673619E38)
            java.lang.String r4 = r2.getString(r4)
            goto L172
        L1c1:
            android.content.res.Resources r2 = r4.getResources()
            r4 = 2132017666(0x7f140202, float:1.9673617E38)
            java.lang.String r4 = r2.getString(r4)
            goto L172
        L1cd:
            r14 = r16
            goto L1e6
        L1d0:
            r16 = 0
            goto L1cd
        L1d3:
            r16 = 0
            com.apple.android.music.mediaapi.models.internals.Meta r2 = r10.getMeta()
            if (r2 == 0) goto L1cd
            com.apple.android.music.mediaapi.models.internals.Reason r2 = r2.getReason()
            if (r2 == 0) goto L1cd
            java.lang.String r4 = r2.getStringForDisplay()
            goto L172
        L1e6:
            java.lang.String r9 = r10.getImageUrl()
            boolean r12 = r10.isExplicit()
            mc.I r6 = new mc.I
            r11 = 0
            r15 = 0
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15)
            goto L1f8
        L1f6:
            r6 = r16
        L1f8:
            if (r6 == 0) goto L72
            r1.add(r6)
            goto L72
        L1ff:
            return r1
        L200:
            r16 = 0
            return r16
    }

    @Override // p263mc.AbstractC5489h
    public final O2.e.a<java.lang.String> c() {
            r0 = this;
            O2.e$a<java.lang.String> r0 = p439vc.q.f77657f
            return r0
    }

    @Override // p263mc.AbstractC5489h
    public final O2.e.a<java.lang.String> d() {
            r0 = this;
            O2.e$a<java.lang.String> r0 = p439vc.q.f77658g
            return r0
    }

    @Override // p263mc.AbstractC5489h
    public final Z2.AbstractC2753f0 e() {
            r0 = this;
            vc.g r0 = p439vc.g.f77621c
            return r0
    }

    @Override // p263mc.AbstractC5489h
    public final java.lang.Object f(java.lang.String r1, p263mc.C5485d r2) {
            r0 = this;
            java.lang.Object r0 = r0.k(r1, r2)
            return r0
    }

    @Override // p263mc.AbstractC5489h
    public final java.lang.String h(int r3) {
            r2 = this;
            ja.E0 r2 = p202ja.h1.c()
            O2.e$a<java.lang.Integer> r0 = p202ja.h1.f60828c
            java.lang.String r0 = r0.f14422a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            O2.e$a r3 = O2.h.b(r3)
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r2.d(r3, r0)
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            hi.a r3 = com.apple.android.music.mediaapi.repository.RecommendationType.getEntries()
            java.lang.Object r2 = p042bi.v.e0(r2, r3)
            com.apple.android.music.mediaapi.repository.RecommendationType r2 = (com.apple.android.music.mediaapi.repository.RecommendationType) r2
            if (r2 == 0) goto L3e
            java.lang.String r2 = r2.getModuleName()
            if (r2 != 0) goto L3d
            goto L3e
        L3d:
            return r2
        L3e:
            com.apple.android.music.mediaapi.repository.RecommendationType r2 = com.apple.android.music.mediaapi.repository.RecommendationType.TOP_PICKS
            java.lang.String r2 = r2.getModuleName()
            return r2
    }

    public final java.lang.Object k(java.lang.String r8, p150gi.c r9) {
            r7 = this;
            boolean r0 = r9 instanceof p439vc.m
            if (r0 == 0) goto L13
            r0 = r9
            vc.m r0 = (p439vc.m) r0
            int r1 = r0.f77643f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f77643f = r1
            goto L18
        L13:
            vc.m r0 = new vc.m
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r7 = r0.f77641d
            fi.a r9 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f77643f
            r2 = 2
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L44
            if (r1 == r4) goto L38
            if (r1 != r2) goto L30
            java.io.Serializable r8 = r0.f77638a
            kotlin.jvm.internal.F r8 = (kotlin.jvm.internal.F) r8
            p020ai.r.b(r7)
            goto Lb4
        L30:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L38:
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r8 = r0.f77640c
            kotlin.jvm.internal.F r1 = r0.f77639b
            java.io.Serializable r4 = r0.f77638a
            java.lang.String r4 = (java.lang.String) r4
            p020ai.r.b(r7)
            goto L8b
        L44:
            p020ai.r.b(r7)
            if (r8 != 0) goto L4f
            com.apple.android.music.mediaapi.repository.RecommendationType r7 = com.apple.android.music.mediaapi.repository.RecommendationType.TOP_PICKS
            java.lang.String r8 = r7.getModuleName()
        L4f:
            kotlin.jvm.internal.F r7 = new kotlin.jvm.internal.F
            r7.<init>()
            com.apple.android.music.mediaapi.models.Recommendation r1 = new com.apple.android.music.mediaapi.models.Recommendation
            java.lang.String r5 = "listen-now"
            r1.<init>(r3, r5, r4, r3)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r5 = new com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder
            r5.<init>()
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r1 = r5.forEntity(r1)
            java.lang.Integer r5 = new java.lang.Integer
            r5.<init>(r4)
            java.util.Set r5 = G.b.m(r5)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r1 = r1.withSources(r5)
            ai.t r5 = com.apple.android.music.listennow.RecommendationHelper.f45194c
            com.apple.android.music.listennow.RecommendationHelper r5 = com.apple.android.music.listennow.RecommendationHelper.b.a()
            r0.f77638a = r8
            r0.f77639b = r7
            r0.f77640c = r1
            r0.f77643f = r4
            java.io.Serializable r4 = r5.b(r0)
            if (r4 != r9) goto L86
            goto Lb2
        L86:
            r6 = r1
            r1 = r7
            r7 = r4
            r4 = r8
            r8 = r6
        L8b:
            java.util.Map r7 = (java.util.Map) r7
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r7 = r8.withUrlQueryParams(r7)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r7 = r7.build()
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r8 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            com.apple.android.music.mediaapi.repository.MediaApiRepository r8 = r8.getInstance()
            Qj.g r7 = r8.queryEntityWithFlow(r7)
            vc.n r8 = new vc.n
            r8.<init>(r4, r1)
            r0.f77638a = r1
            r0.f77639b = r3
            r0.f77640c = r3
            r0.f77643f = r2
            java.lang.Object r7 = r7.collect(r8, r0)
            if (r7 != r9) goto Lb3
        Lb2:
            return r9
        Lb3:
            r8 = r1
        Lb4:
            T r7 = r8.f62969a
            return r7
    }

    public final java.lang.Object l(java.util.ArrayList r8, p150gi.c r9) {
            r7 = this;
            boolean r0 = r9 instanceof p439vc.o
            if (r0 == 0) goto L13
            r0 = r9
            vc.o r0 = (p439vc.o) r0
            int r1 = r0.f77651f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f77651f = r1
            goto L18
        L13:
            vc.o r0 = new vc.o
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r7 = r0.f77649d
            fi.a r9 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f77651f
            r2 = 2
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L44
            if (r1 == r4) goto L38
            if (r1 != r2) goto L30
            java.lang.Object r8 = r0.f77646a
            kotlin.jvm.internal.F r8 = (kotlin.jvm.internal.F) r8
            p020ai.r.b(r7)
            goto La8
        L30:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L38:
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r8 = r0.f77648c
            kotlin.jvm.internal.F r1 = r0.f77647b
            java.lang.Object r4 = r0.f77646a
            java.util.List r4 = (java.util.List) r4
            p020ai.r.b(r7)
            goto L7f
        L44:
            kotlin.jvm.internal.F r7 = J3.C1367y.a(r7)
            com.apple.android.music.mediaapi.models.Recommendation r1 = new com.apple.android.music.mediaapi.models.Recommendation
            java.lang.String r5 = "listen-now"
            r1.<init>(r3, r5, r4, r3)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r5 = new com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder
            r5.<init>()
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r1 = r5.forEntity(r1)
            java.lang.Integer r5 = new java.lang.Integer
            r5.<init>(r4)
            java.util.Set r5 = G.b.m(r5)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r1 = r1.withSources(r5)
            ai.t r5 = com.apple.android.music.listennow.RecommendationHelper.f45194c
            com.apple.android.music.listennow.RecommendationHelper r5 = com.apple.android.music.listennow.RecommendationHelper.b.a()
            r0.f77646a = r8
            r0.f77647b = r7
            r0.f77648c = r1
            r0.f77651f = r4
            java.io.Serializable r4 = r5.b(r0)
            if (r4 != r9) goto L7a
            goto La6
        L7a:
            r6 = r1
            r1 = r7
            r7 = r4
            r4 = r8
            r8 = r6
        L7f:
            java.util.Map r7 = (java.util.Map) r7
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r7 = r8.withUrlQueryParams(r7)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r7 = r7.build()
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r8 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            com.apple.android.music.mediaapi.repository.MediaApiRepository r8 = r8.getInstance()
            Qj.g r7 = r8.queryEntityWithFlow(r7)
            vc.p r8 = new vc.p
            r8.<init>(r4, r1)
            r0.f77646a = r1
            r0.f77647b = r3
            r0.f77648c = r3
            r0.f77651f = r2
            java.lang.Object r7 = r7.collect(r8, r0)
            if (r7 != r9) goto La7
        La6:
            return r9
        La7:
            r8 = r1
        La8:
            T r7 = r8.f62969a
            java.util.List r7 = (java.util.List) r7
            if (r7 == 0) goto Lcf
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Iterator r7 = r7.iterator()
        Lb4:
            boolean r9 = r7.hasNext()
            if (r9 == 0) goto Lcf
            java.lang.Object r9 = r7.next()
            com.apple.android.music.mediaapi.models.Recommendation r9 = (com.apple.android.music.mediaapi.models.Recommendation) r9
            vc.q r0 = p439vc.q.f77654c
            r0.getClass()
            com.apple.android.music.mediaapi.models.internals.Attributes r9 = r9.getAttributes()
            if (r9 == 0) goto Lb4
            r9.getCanonicalKind()
            goto Lb4
        Lcf:
            T r7 = r8.f62969a
            return r7
    }
}
