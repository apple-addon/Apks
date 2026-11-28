package N6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class h implements N6.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public N6.l f13162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final N6.j f13163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public N6.g.a f13164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final N6.g.b f13165d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public N6.d f13166e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f13167f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f13168g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f13169h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f13170i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public java.util.LinkedList<M6.d> f13171j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public M6.d f13172k;
    public boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f13173m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f13174n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public N6.h.b f13175o;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public N6.l f13176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public N6.j f13177b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public N6.g.a f13178c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public N6.g.b f13179d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public N6.d f13180e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f13181f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f13182g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f13183h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f13184i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f13185j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f13186k;
        public boolean l;

        public a() {
                r2 = this;
                r2.<init>()
                N6.l$a r0 = N6.l.a.BY_TITLE
                N6.l r0 = N6.l.a(r0)
                r2.f13176a = r0
                N6.j r0 = new N6.j
                r1 = 0
                r0.<init>(r1)
                r2.f13177b = r0
                N6.g$a r0 = N6.g.a.None
                r2.f13178c = r0
                N6.g$b r0 = N6.g.b.Unknown
                r2.f13179d = r0
                N6.d r0 = new N6.d
                r0.<init>()
                r2.f13180e = r0
                r0 = 1
                r2.f13181f = r0
                r2.f13182g = r1
                r2.f13183h = r1
                r2.f13184i = r1
                r2.f13185j = r1
                r2.l = r1
                return
        }

        public abstract N6.g a();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<N6.h.b> {
        private static final /* synthetic */ N6.h.b[] $VALUES = null;
        public static final N6.h.b ALBUMS_FROM_ARTIST = null;
        public static final N6.h.b ALBUMS_FROM_COMPOSER = null;
        public static final N6.h.b ALBUMS_FROM_GENRE = null;
        public static final N6.h.b ALBUMS_FROM_LIBRARY = null;
        public static final N6.h.b ARTISTS_FROM_LIBRARY = null;
        public static final N6.h.b COLLABORATORS_FROM_PLAYLIST = null;
        public static final N6.h.b COMPOSERS_FROM_LIBRARY = null;
        public static final N6.h.b ENTITIES_FROM_LIBRARY = null;
        public static final N6.h.b GENRES_FROM_LIBRARY = null;
        public static final N6.h.b ITEMS_FROM_ALBUM = null;
        public static final N6.h.b ITEMS_FROM_ARTIST = null;
        public static final N6.h.b ITEMS_FROM_COMPOSER = null;
        public static final N6.h.b ITEMS_FROM_LIBRARY = null;
        public static final N6.h.b ITEMS_FROM_PLAYLIST = null;
        public static final N6.h.b ITEMS_METADATA = null;
        public static final N6.h.b ITEM_METADATA = null;
        public static final N6.h.b NONE = null;
        public static final N6.h.b PLAYLISTS_FROM_LIBRARY = null;
        public static final N6.h.b REACTIONS_FROM_PLAYLIST = null;
        public static final N6.h.b REACTIONS_FROM_PLAYLIST_ITEM = null;
        public static final N6.h.b TVEPISODES_FROM_SEASON = null;
        public static final N6.h.b TVSEASONS_FROM_LIBRARY = null;
        public static final N6.h.b TVSEASONS_FROM_SHOW = null;
        public static final N6.h.b TVSHOWS_FROM_LIBRARY = null;

        static {
                N6.h$b r1 = new N6.h$b
                java.lang.String r0 = "NONE"
                r2 = 0
                r1.<init>(r0, r2)
                N6.h.b.NONE = r1
                N6.h$b r2 = new N6.h$b
                java.lang.String r0 = "ITEMS_FROM_LIBRARY"
                r3 = 1
                r2.<init>(r0, r3)
                N6.h.b.ITEMS_FROM_LIBRARY = r2
                N6.h$b r3 = new N6.h$b
                java.lang.String r0 = "ALBUMS_FROM_LIBRARY"
                r4 = 2
                r3.<init>(r0, r4)
                N6.h.b.ALBUMS_FROM_LIBRARY = r3
                N6.h$b r4 = new N6.h$b
                java.lang.String r0 = "ARTISTS_FROM_LIBRARY"
                r5 = 3
                r4.<init>(r0, r5)
                N6.h.b.ARTISTS_FROM_LIBRARY = r4
                N6.h$b r5 = new N6.h$b
                java.lang.String r0 = "PLAYLISTS_FROM_LIBRARY"
                r6 = 4
                r5.<init>(r0, r6)
                N6.h.b.PLAYLISTS_FROM_LIBRARY = r5
                N6.h$b r6 = new N6.h$b
                java.lang.String r0 = "GENRES_FROM_LIBRARY"
                r7 = 5
                r6.<init>(r0, r7)
                N6.h.b.GENRES_FROM_LIBRARY = r6
                N6.h$b r7 = new N6.h$b
                java.lang.String r0 = "COMPOSERS_FROM_LIBRARY"
                r8 = 6
                r7.<init>(r0, r8)
                N6.h.b.COMPOSERS_FROM_LIBRARY = r7
                N6.h$b r8 = new N6.h$b
                java.lang.String r0 = "ITEMS_FROM_ALBUM"
                r9 = 7
                r8.<init>(r0, r9)
                N6.h.b.ITEMS_FROM_ALBUM = r8
                N6.h$b r9 = new N6.h$b
                java.lang.String r0 = "ITEMS_FROM_ARTIST"
                r10 = 8
                r9.<init>(r0, r10)
                N6.h.b.ITEMS_FROM_ARTIST = r9
                N6.h$b r10 = new N6.h$b
                java.lang.String r0 = "ITEMS_FROM_PLAYLIST"
                r11 = 9
                r10.<init>(r0, r11)
                N6.h.b.ITEMS_FROM_PLAYLIST = r10
                N6.h$b r11 = new N6.h$b
                java.lang.String r0 = "COLLABORATORS_FROM_PLAYLIST"
                r12 = 10
                r11.<init>(r0, r12)
                N6.h.b.COLLABORATORS_FROM_PLAYLIST = r11
                N6.h$b r12 = new N6.h$b
                java.lang.String r0 = "REACTIONS_FROM_PLAYLIST"
                r13 = 11
                r12.<init>(r0, r13)
                N6.h.b.REACTIONS_FROM_PLAYLIST = r12
                N6.h$b r13 = new N6.h$b
                java.lang.String r0 = "REACTIONS_FROM_PLAYLIST_ITEM"
                r14 = 12
                r13.<init>(r0, r14)
                N6.h.b.REACTIONS_FROM_PLAYLIST_ITEM = r13
                N6.h$b r14 = new N6.h$b
                java.lang.String r0 = "ALBUMS_FROM_ARTIST"
                r15 = 13
                r14.<init>(r0, r15)
                N6.h.b.ALBUMS_FROM_ARTIST = r14
                N6.h$b r15 = new N6.h$b
                java.lang.String r0 = "ALBUMS_FROM_GENRE"
                r16 = r1
                r1 = 14
                r15.<init>(r0, r1)
                N6.h.b.ALBUMS_FROM_GENRE = r15
                N6.h$b r0 = new N6.h$b
                java.lang.String r1 = "ALBUMS_FROM_COMPOSER"
                r17 = r2
                r2 = 15
                r0.<init>(r1, r2)
                N6.h.b.ALBUMS_FROM_COMPOSER = r0
                N6.h$b r1 = new N6.h$b
                java.lang.String r2 = "ITEMS_FROM_COMPOSER"
                r18 = r0
                r0 = 16
                r1.<init>(r2, r0)
                N6.h.b.ITEMS_FROM_COMPOSER = r1
                N6.h$b r0 = new N6.h$b
                java.lang.String r2 = "ITEM_METADATA"
                r19 = r1
                r1 = 17
                r0.<init>(r2, r1)
                N6.h.b.ITEM_METADATA = r0
                N6.h$b r1 = new N6.h$b
                java.lang.String r2 = "ITEMS_METADATA"
                r20 = r0
                r0 = 18
                r1.<init>(r2, r0)
                N6.h.b.ITEMS_METADATA = r1
                N6.h$b r0 = new N6.h$b
                java.lang.String r2 = "TVSHOWS_FROM_LIBRARY"
                r21 = r1
                r1 = 19
                r0.<init>(r2, r1)
                N6.h.b.TVSHOWS_FROM_LIBRARY = r0
                N6.h$b r1 = new N6.h$b
                java.lang.String r2 = "TVSEASONS_FROM_LIBRARY"
                r22 = r0
                r0 = 20
                r1.<init>(r2, r0)
                N6.h.b.TVSEASONS_FROM_LIBRARY = r1
                N6.h$b r0 = new N6.h$b
                java.lang.String r2 = "TVSEASONS_FROM_SHOW"
                r23 = r1
                r1 = 21
                r0.<init>(r2, r1)
                N6.h.b.TVSEASONS_FROM_SHOW = r0
                N6.h$b r1 = new N6.h$b
                java.lang.String r2 = "TVEPISODES_FROM_SEASON"
                r24 = r0
                r0 = 22
                r1.<init>(r2, r0)
                N6.h.b.TVEPISODES_FROM_SEASON = r1
                N6.h$b r0 = new N6.h$b
                java.lang.String r2 = "ENTITIES_FROM_LIBRARY"
                r25 = r1
                r1 = 23
                r0.<init>(r2, r1)
                N6.h.b.ENTITIES_FROM_LIBRARY = r0
                r1 = r16
                r2 = r17
                r16 = r18
                r17 = r19
                r18 = r20
                r19 = r21
                r20 = r22
                r21 = r23
                r22 = r24
                r23 = r25
                r24 = r0
                N6.h$b[] r0 = new N6.h.b[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24}
                N6.h.b.$VALUES = r0
                return
        }

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static N6.h.b valueOf(java.lang.String r1) {
                java.lang.Class<N6.h$b> r0 = N6.h.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                N6.h$b r1 = (N6.h.b) r1
                return r1
        }

        public static N6.h.b[] values() {
                N6.h$b[] r0 = N6.h.b.$VALUES
                java.lang.Object r0 = r0.clone()
                N6.h$b[] r0 = (N6.h.b[]) r0
                return r0
        }
    }

    public h(N6.l r1, N6.j r2, N6.g.a r3, N6.g.b r4, N6.d r5, boolean r6, boolean r7, int r8, boolean r9, boolean r10, boolean r11, boolean r12) {
            r0 = this;
            r0.<init>()
            r0.f13162a = r1
            r0.f13163b = r2
            r0.f13164c = r3
            r0.f13165d = r4
            r0.f13166e = r5
            r0.f13167f = r6
            r0.f13168g = r7
            r0.f13169h = r8
            r0.f13170i = r9
            r0.l = r10
            r0.f13173m = r11
            r0.f13174n = r12
            return
    }

    @Override // N6.g
    public final boolean a() {
            r0 = this;
            boolean r0 = r0.f13168g
            return r0
    }

    @Override // N6.g
    public final void b(N6.g.a r1) {
            r0 = this;
            r0.f13164c = r1
            return
    }

    @Override // N6.g
    public final void c(boolean r1) {
            r0 = this;
            r0.l = r1
            return
    }

    @Override // N6.g
    public final void d(N6.l r1) {
            r0 = this;
            r0.f13162a = r1
            return
    }

    @Override // N6.g
    public final boolean e() {
            r0 = this;
            boolean r0 = r0.l
            return r0
    }

    @Override // N6.g
    public final void f(N6.d r1) {
            r0 = this;
            r0.f13166e = r1
            return
    }

    public void finalize() throws java.lang.Throwable {
            r0 = this;
            return
    }

    @Override // N6.g
    public final N6.j g() {
            r0 = this;
            N6.j r0 = r0.f13163b
            return r0
    }

    @Override // N6.g
    public final N6.g.a getDownloadState() {
            r0 = this;
            N6.g$a r0 = r0.f13164c
            return r0
    }

    @Override // N6.g
    public final void h(M6.d r1) {
            r0 = this;
            r0.f13172k = r1
            return
    }

    @Override // N6.g
    public final boolean j() {
            r0 = this;
            boolean r0 = r0.f13167f
            return r0
    }

    public final java.util.List<M6.d> k() {
            r0 = this;
            java.util.LinkedList<M6.d> r0 = r0.f13171j
            java.lang.Object r0 = r0.clone()
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    public final void l(java.util.List<M6.d> r2) {
            r1 = this;
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>(r2)
            r1.f13171j = r0
            return
    }
}
