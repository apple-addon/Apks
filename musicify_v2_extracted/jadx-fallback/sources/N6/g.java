package N6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface g {

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<N6.g.a> {
        private static final /* synthetic */ N6.g.a[] $VALUES = null;
        public static final N6.g.a Downloaded = null;
        public static final N6.g.a None = null;
        private int state;

        static {
                N6.g$a r0 = new N6.g$a
                java.lang.String r1 = "None"
                r2 = 0
                r0.<init>(r1, r2, r2)
                N6.g.a.None = r0
                N6.g$a r1 = new N6.g$a
                java.lang.String r2 = "Downloaded"
                r3 = 1
                r1.<init>(r2, r3, r3)
                N6.g.a.Downloaded = r1
                N6.g$a[] r0 = new N6.g.a[]{r0, r1}
                N6.g.a.$VALUES = r0
                return
        }

        public a(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.state = r3
                return
        }

        public static N6.g.a valueOf(java.lang.String r1) {
                java.lang.Class<N6.g$a> r0 = N6.g.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                N6.g$a r1 = (N6.g.a) r1
                return r1
        }

        public static N6.g.a[] values() {
                N6.g$a[] r0 = N6.g.a.$VALUES
                java.lang.Object r0 = r0.clone()
                N6.g$a[] r0 = (N6.g.a[]) r0
                return r0
        }

        public final int a() {
                r0 = this;
                int r0 = r0.state
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<N6.g.b> {
        private static final /* synthetic */ N6.g.b[] $VALUES = null;
        public static final N6.g.b Liked = null;
        public static final N6.g.b None = null;
        public static final N6.g.b Unknown = null;
        public static final N6.g.b Unliked = null;
        private int state;

        static {
                N6.g$b r0 = new N6.g$b
                java.lang.String r1 = "Unknown"
                r2 = 0
                r0.<init>(r1, r2, r2)
                N6.g.b.Unknown = r0
                N6.g$b r1 = new N6.g$b
                java.lang.String r2 = "None"
                r3 = 1
                r1.<init>(r2, r3, r3)
                N6.g.b.None = r1
                N6.g$b r2 = new N6.g$b
                java.lang.String r3 = "Liked"
                r4 = 2
                r2.<init>(r3, r4, r4)
                N6.g.b.Liked = r2
                N6.g$b r3 = new N6.g$b
                java.lang.String r4 = "Unliked"
                r5 = 3
                r3.<init>(r4, r5, r5)
                N6.g.b.Unliked = r3
                N6.g$b[] r0 = new N6.g.b[]{r0, r1, r2, r3}
                N6.g.b.$VALUES = r0
                return
        }

        public b(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.state = r3
                return
        }

        public static N6.g.b valueOf(java.lang.String r1) {
                java.lang.Class<N6.g$b> r0 = N6.g.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                N6.g$b r1 = (N6.g.b) r1
                return r1
        }

        public static N6.g.b[] values() {
                N6.g$b[] r0 = N6.g.b.$VALUES
                java.lang.Object r0 = r0.clone()
                N6.g$b[] r0 = (N6.g.b[]) r0
                return r0
        }

        public final int a() {
                r0 = this;
                int r0 = r0.state
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum c extends java.lang.Enum<N6.g.c> {
        private static final /* synthetic */ N6.g.c[] $VALUES = null;
        public static final N6.g.c MediaTypeMovie = null;
        public static final N6.g.c MediaTypeMusicVideo = null;
        public static final N6.g.c MediaTypeSong = null;
        public static final N6.g.c MediaTypeTVShow = null;
        private int type;

        static {
                N6.g$c r0 = new N6.g$c
                java.lang.String r1 = "MediaTypeSong"
                r2 = 0
                r3 = 1
                r0.<init>(r1, r2, r3)
                N6.g.c.MediaTypeSong = r0
                N6.g$c r1 = new N6.g$c
                java.lang.String r2 = "MediaTypeMusicVideo"
                r4 = 2
                r1.<init>(r2, r3, r4)
                N6.g.c.MediaTypeMusicVideo = r1
                N6.g$c r2 = new N6.g$c
                java.lang.String r3 = "MediaTypeTVShow"
                r5 = 4
                r2.<init>(r3, r4, r5)
                N6.g.c.MediaTypeTVShow = r2
                N6.g$c r3 = new N6.g$c
                r4 = 8
                java.lang.String r5 = "MediaTypeMovie"
                r6 = 3
                r3.<init>(r5, r6, r4)
                N6.g.c.MediaTypeMovie = r3
                N6.g$c[] r0 = new N6.g.c[]{r0, r1, r2, r3}
                N6.g.c.$VALUES = r0
                return
        }

        public c(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.type = r3
                return
        }

        public static N6.g.c valueOf(java.lang.String r1) {
                java.lang.Class<N6.g$c> r0 = N6.g.c.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                N6.g$c r1 = (N6.g.c) r1
                return r1
        }

        public static N6.g.c[] values() {
                N6.g$c[] r0 = N6.g.c.$VALUES
                java.lang.Object r0 = r0.clone()
                N6.g$c[] r0 = (N6.g.c[]) r0
                return r0
        }

        public final int a() {
                r0 = this;
                int r0 = r0.type
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum d extends java.lang.Enum<N6.g.d> {
        private static final /* synthetic */ N6.g.d[] $VALUES = null;
        public static final N6.g.d SVAlbumQueryParams = null;
        public static final N6.g.d SVArtistQueryParams = null;
        public static final N6.g.d SVComposerQueryParams = null;
        public static final N6.g.d SVDefaultParams = null;
        public static final N6.g.d SVGenreQueryParams = null;
        public static final N6.g.d SVItemQueryParams = null;
        public static final N6.g.d SVPlaylistQueryParams = null;
        private int paramsType;

        static {
                N6.g$d r0 = new N6.g$d
                java.lang.String r1 = "SVDefaultParams"
                r2 = 0
                r0.<init>(r1, r2, r2)
                N6.g.d.SVDefaultParams = r0
                N6.g$d r1 = new N6.g$d
                java.lang.String r2 = "SVItemQueryParams"
                r3 = 1
                r1.<init>(r2, r3, r3)
                N6.g.d.SVItemQueryParams = r1
                N6.g$d r2 = new N6.g$d
                java.lang.String r3 = "SVAlbumQueryParams"
                r4 = 2
                r2.<init>(r3, r4, r4)
                N6.g.d.SVAlbumQueryParams = r2
                N6.g$d r3 = new N6.g$d
                java.lang.String r4 = "SVArtistQueryParams"
                r5 = 3
                r3.<init>(r4, r5, r5)
                N6.g.d.SVArtistQueryParams = r3
                N6.g$d r4 = new N6.g$d
                java.lang.String r5 = "SVPlaylistQueryParams"
                r6 = 4
                r4.<init>(r5, r6, r6)
                N6.g.d.SVPlaylistQueryParams = r4
                N6.g$d r5 = new N6.g$d
                java.lang.String r6 = "SVGenreQueryParams"
                r7 = 5
                r5.<init>(r6, r7, r7)
                N6.g.d.SVGenreQueryParams = r5
                N6.g$d r6 = new N6.g$d
                java.lang.String r7 = "SVComposerQueryParams"
                r8 = 6
                r6.<init>(r7, r8, r8)
                N6.g.d.SVComposerQueryParams = r6
                N6.g$d[] r0 = new N6.g.d[]{r0, r1, r2, r3, r4, r5, r6}
                N6.g.d.$VALUES = r0
                return
        }

        public d(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.paramsType = r3
                return
        }

        public static N6.g.d valueOf(java.lang.String r1) {
                java.lang.Class<N6.g$d> r0 = N6.g.d.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                N6.g$d r1 = (N6.g.d) r1
                return r1
        }

        public static N6.g.d[] values() {
                N6.g$d[] r0 = N6.g.d.$VALUES
                java.lang.Object r0 = r0.clone()
                N6.g$d[] r0 = (N6.g.d[]) r0
                return r0
        }

        public final int a() {
                r0 = this;
                int r0 = r0.paramsType
                return r0
        }
    }

    boolean a();

    void b(N6.g.a r1);

    void c(boolean r1);

    void d(N6.l r1);

    boolean e();

    void f(N6.d r1);

    N6.j g();

    N6.g.a getDownloadState();

    void h(M6.d r1);

    com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr i();

    boolean j();
}
