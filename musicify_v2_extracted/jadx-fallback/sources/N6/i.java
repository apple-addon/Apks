package N6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i extends N6.h {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f13187p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f13188q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f13189r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f13190s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f13191t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f13192u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public N6.i.c f13193v;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends N6.h.a {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public long f13194m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f13195n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f13196o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f13197p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final N6.i.c f13198q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f13199r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public final boolean f13200s;

        public a() {
                r2 = this;
                r2.<init>()
                N6.l$a r0 = N6.l.a.NONE
                N6.l r0 = N6.l.a(r0)
                r2.f13176a = r0
                r0 = 0
                r2.f13194m = r0
                N6.i$b r0 = N6.i.b.USER_CREATED_PLAYLISTS
                int r0 = r0.a()
                N6.i$b r1 = N6.i.b.APPLE_MUSIC_PLAYLISTS
                int r1 = r1.a()
                r0 = r0 | r1
                N6.i$b r1 = N6.i.b.SMART_PLAYLISTS
                int r1 = r1.a()
                r0 = r0 | r1
                N6.i$b r1 = N6.i.b.PERSONALIZED_PLAYLISTS
                int r1 = r1.a()
                r0 = r0 | r1
                N6.i$b r1 = N6.i.b.COLLABORATIVE_PLAYLISTS
                int r1 = r1.a()
                r0 = r0 | r1
                r2.f13196o = r0
                N6.i$c r0 = N6.i.c.ANY
                r2.f13198q = r0
                r0 = 0
                r2.f13195n = r0
                r2.f13199r = r0
                r0 = 1
                r2.f13200s = r0
                return
        }

        @Override // N6.h.a
        public final N6.g a() {
                r13 = this;
                N6.i r0 = new N6.i
                N6.l r1 = r13.f13176a
                N6.j r2 = r13.f13177b
                N6.g$a r3 = r13.f13178c
                N6.g$b r4 = r13.f13179d
                N6.d r5 = r13.f13180e
                boolean r6 = r13.f13181f
                boolean r7 = r13.f13182g
                int r8 = r13.f13184i
                boolean r9 = r13.f13183h
                boolean r10 = r13.f13185j
                boolean r11 = r13.l
                boolean r12 = r13.f13186k
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
                int r1 = r13.f13196o
                r0.f13187p = r1
                long r1 = r13.f13194m
                r0.f13188q = r1
                boolean r1 = r13.f13197p
                r0.f13189r = r1
                N6.i$c r1 = r13.f13198q
                r0.f13193v = r1
                boolean r1 = r13.f13195n
                r0.f13190s = r1
                boolean r1 = r13.f13199r
                r0.f13191t = r1
                boolean r13 = r13.f13200s
                r0.f13192u = r13
                return r0
        }

        public final void b(N6.i.b r1) {
                r0 = this;
                int r1 = r1.a()
                r0.f13196o = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<N6.i.b> {
        private static final /* synthetic */ N6.i.b[] $VALUES = null;
        public static final N6.i.b APPLE_MUSIC_PLAYLISTS = null;
        public static final N6.i.b COLLABORATIVE_PLAYLISTS = null;
        public static final N6.i.b FAVORITES_PLAYLIST = null;
        public static final N6.i.b PERSONALIZED_PLAYLISTS = null;
        public static final N6.i.b SMART_PLAYLISTS = null;
        public static final N6.i.b USER_CREATED_PLAYLISTS = null;
        private final int playlistsType;

        static {
                N6.i$b r0 = new N6.i$b
                java.lang.String r1 = "USER_CREATED_PLAYLISTS"
                r2 = 0
                r3 = 1
                r0.<init>(r1, r2, r3)
                N6.i.b.USER_CREATED_PLAYLISTS = r0
                N6.i$b r1 = new N6.i$b
                java.lang.String r2 = "APPLE_MUSIC_PLAYLISTS"
                r4 = 2
                r1.<init>(r2, r3, r4)
                N6.i.b.APPLE_MUSIC_PLAYLISTS = r1
                N6.i$b r2 = new N6.i$b
                java.lang.String r3 = "SMART_PLAYLISTS"
                r5 = 4
                r2.<init>(r3, r4, r5)
                N6.i.b.SMART_PLAYLISTS = r2
                N6.i$b r3 = new N6.i$b
                r4 = 8
                java.lang.String r6 = "PERSONALIZED_PLAYLISTS"
                r7 = 3
                r3.<init>(r6, r7, r4)
                N6.i.b.PERSONALIZED_PLAYLISTS = r3
                N6.i$b r4 = new N6.i$b
                java.lang.String r6 = "COLLABORATIVE_PLAYLISTS"
                r7 = 16
                r4.<init>(r6, r5, r7)
                N6.i.b.COLLABORATIVE_PLAYLISTS = r4
                N6.i$b r5 = new N6.i$b
                r6 = 32
                java.lang.String r7 = "FAVORITES_PLAYLIST"
                r8 = 5
                r5.<init>(r7, r8, r6)
                N6.i.b.FAVORITES_PLAYLIST = r5
                N6.i$b[] r0 = new N6.i.b[]{r0, r1, r2, r3, r4, r5}
                N6.i.b.$VALUES = r0
                return
        }

        public b(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.playlistsType = r3
                return
        }

        public static N6.i.b valueOf(java.lang.String r1) {
                java.lang.Class<N6.i$b> r0 = N6.i.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                N6.i$b r1 = (N6.i.b) r1
                return r1
        }

        public static N6.i.b[] values() {
                N6.i$b[] r0 = N6.i.b.$VALUES
                java.lang.Object r0 = r0.clone()
                N6.i$b[] r0 = (N6.i.b[]) r0
                return r0
        }

        public final int a() {
                r0 = this;
                int r0 = r0.playlistsType
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum c extends java.lang.Enum<N6.i.c> {
        private static final /* synthetic */ N6.i.c[] $VALUES = null;
        public static final N6.i.c ANY = null;
        public static final N6.i.c NOT_PUBLIC = null;
        public static final N6.i.c PUBLIC = null;
        private final int status;

        static {
                N6.i$c r0 = new N6.i$c
                java.lang.String r1 = "ANY"
                r2 = 0
                r0.<init>(r1, r2, r2)
                N6.i.c.ANY = r0
                N6.i$c r1 = new N6.i$c
                java.lang.String r2 = "PUBLIC"
                r3 = 1
                r1.<init>(r2, r3, r3)
                N6.i.c.PUBLIC = r1
                N6.i$c r2 = new N6.i$c
                java.lang.String r3 = "NOT_PUBLIC"
                r4 = 2
                r2.<init>(r3, r4, r4)
                N6.i.c.NOT_PUBLIC = r2
                N6.i$c[] r0 = new N6.i.c[]{r0, r1, r2}
                N6.i.c.$VALUES = r0
                return
        }

        public c(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.status = r3
                return
        }

        public static N6.i.c valueOf(java.lang.String r1) {
                java.lang.Class<N6.i$c> r0 = N6.i.c.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                N6.i$c r1 = (N6.i.c) r1
                return r1
        }

        public static N6.i.c[] values() {
                N6.i$c[] r0 = N6.i.c.$VALUES
                java.lang.Object r0 = r0.clone()
                N6.i$c[] r0 = (N6.i.c[]) r0
                return r0
        }

        public final int a() {
                r0 = this;
                int r0 = r0.status
                return r0
        }
    }

    @Override // N6.h
    public final void finalize() throws java.lang.Throwable {
            r0 = this;
            return
    }

    @Override // N6.g
    public final com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr i() {
            r15 = this;
            N6.l r4 = r15.f13162a
            N6.g$a r6 = r15.f13164c
            N6.d r7 = r15.f13166e
            boolean r8 = r15.f13167f
            boolean r11 = r15.l
            int r0 = r15.f13187p
            long r1 = r15.f13188q
            boolean r3 = r15.f13189r
            N6.j r5 = r15.f13163b
            N6.i$c r9 = r15.f13193v
            boolean r10 = r15.f13190s
            boolean r12 = r15.f13191t
            boolean r13 = r15.f13192u
            boolean r14 = r15.f13174n
            com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr r0 = com.apple.android.medialibrary.javanative.medialibrary.query.params.SVPlaylistQueryParams.SVPlaylistQueryParamsPtr.create(r0, r1, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            M6.d r1 = r15.f13172k
            if (r1 == 0) goto L2f
            com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsNative r1 = r0.get()
            M6.d r15 = r15.f13172k
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r15 = r15.f12307a
            r1.setItemInfo(r15)
        L2f:
            return r0
    }
}
