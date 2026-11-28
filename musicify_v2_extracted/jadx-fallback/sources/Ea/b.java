package Ea;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Ea.b f3295a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.String f3296b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static java.lang.String f3297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static java.lang.String f3298d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static java.lang.String f3299e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f3300f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static java.lang.String f3301g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Uj.C2505d f3302h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Nj.J0 f3303i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static java.lang.String f3304j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final p020ai.t f3305k = null;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1);
    }

    /* JADX INFO: renamed from: Ea.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC0038b {
        void a(com.apple.android.music.model.CollectionItemView r1);

        void b(java.lang.String r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum c extends java.lang.Enum<Ea.b.c> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ Ea.b.c[] $VALUES = null;
        public static final Ea.b.c ALBUM = null;
        public static final Ea.b.c ARTIST = null;
        public static final Ea.b.c.a Companion = null;
        public static final Ea.b.c PLAYLIST = null;
        public static final Ea.b.c SONG = null;
        public static final Ea.b.c STATION = null;
        private final java.lang.Class<?> classType;
        private final java.lang.String contentType;
        private final java.lang.String searchName;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a {
            public static java.lang.String a(java.lang.String r3) {
                    hi.a r0 = Ea.b.c.e()
                    java.util.Iterator r0 = r0.iterator()
                L8:
                    boolean r1 = r0.hasNext()
                    if (r1 == 0) goto L23
                    java.lang.Object r1 = r0.next()
                    Ea.b$c r1 = (Ea.b.c) r1
                    java.lang.String r2 = r1.a()
                    boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
                    if (r2 == 0) goto L8
                    java.lang.String r3 = r1.g()
                    return r3
                L23:
                    r3 = 0
                    return r3
            }
        }

        static {
                Ea.b$c r0 = new Ea.b$c
                r2 = 0
                java.lang.String r3 = "artists"
                java.lang.String r1 = "ARTIST"
                java.lang.String r4 = "vnd.android.cursor.item/artist"
                java.lang.Class<com.apple.android.music.model.Artist> r5 = com.apple.android.music.model.Artist.class
                r0.<init>(r1, r2, r3, r4, r5)
                Ea.b.c.ARTIST = r0
                Ea.b$c r1 = new Ea.b$c
                r3 = 1
                java.lang.String r4 = "albums"
                java.lang.String r2 = "ALBUM"
                java.lang.String r5 = "vnd.android.cursor.item/album"
                java.lang.Class<com.apple.android.music.model.Album> r6 = com.apple.android.music.model.Album.class
                r1.<init>(r2, r3, r4, r5, r6)
                Ea.b.c.ALBUM = r1
                Ea.b$c r2 = new Ea.b$c
                r4 = 2
                java.lang.String r5 = "playlists"
                java.lang.String r3 = "PLAYLIST"
                java.lang.String r6 = "vnd.android.cursor.item/playlist"
                java.lang.Class<com.apple.android.music.model.Playlist> r7 = com.apple.android.music.model.Playlist.class
                r2.<init>(r3, r4, r5, r6, r7)
                Ea.b.c.PLAYLIST = r2
                Ea.b$c r3 = new Ea.b$c
                r5 = 3
                java.lang.String r6 = "songs"
                java.lang.String r4 = "SONG"
                java.lang.String r7 = "vnd.android.cursor.item/audio"
                java.lang.Class<com.apple.android.music.model.Song> r8 = com.apple.android.music.model.Song.class
                r3.<init>(r4, r5, r6, r7, r8)
                Ea.b.c.SONG = r3
                Ea.b$c r4 = new Ea.b$c
                r6 = 4
                java.lang.String r7 = "stations"
                java.lang.String r5 = "STATION"
                java.lang.String r8 = "vnd.android.cursor.item/radio"
                java.lang.Class<com.apple.android.music.model.RadioStation> r9 = com.apple.android.music.model.RadioStation.class
                r4.<init>(r5, r6, r7, r8, r9)
                Ea.b.c.STATION = r4
                Ea.b$c[] r0 = new Ea.b.c[]{r0, r1, r2, r3, r4}
                Ea.b.c.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                Ea.b.c.$ENTRIES = r0
                Ea.b$c$a r0 = new Ea.b$c$a
                r0.<init>()
                Ea.b.c.Companion = r0
                return
        }

        public c(java.lang.String r1, int r2, java.lang.String r3, java.lang.String r4, java.lang.Class r5) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.searchName = r3
                r0.contentType = r4
                r0.classType = r5
                return
        }

        public static p169hi.a<Ea.b.c> e() {
                hi.a r0 = Ea.b.c.$ENTRIES
                return r0
        }

        public static Ea.b.c valueOf(java.lang.String r1) {
                java.lang.Class<Ea.b$c> r0 = Ea.b.c.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Ea.b$c r1 = (Ea.b.c) r1
                return r1
        }

        public static Ea.b.c[] values() {
                Ea.b$c[] r0 = Ea.b.c.$VALUES
                java.lang.Object r0 = r0.clone()
                Ea.b$c[] r0 = (Ea.b.c[]) r0
                return r0
        }

        public final java.lang.String a() {
                r0 = this;
                java.lang.String r0 = r0.contentType
                return r0
        }

        public final java.lang.String g() {
                r0 = this;
                java.lang.String r0 = r0.searchName
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum d extends java.lang.Enum<Ea.b.d> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ Ea.b.d[] $VALUES = null;
        public static final Ea.b.d ARTIST = null;
        public static final Ea.b.d GENRE_STATIONS = null;
        public static final Ea.b.d LIBRARY_PLAYLIST = null;
        public static final Ea.b.d PERSONAL_STATION = null;
        public static final Ea.b.d PLAYLIST = null;
        public static final Ea.b.d STATION = null;

        static {
                Ea.b$d r0 = new Ea.b$d
                java.lang.String r1 = "STATION"
                r2 = 0
                r0.<init>(r1, r2)
                Ea.b.d.STATION = r0
                Ea.b$d r1 = new Ea.b$d
                java.lang.String r2 = "PERSONAL_STATION"
                r3 = 1
                r1.<init>(r2, r3)
                Ea.b.d.PERSONAL_STATION = r1
                Ea.b$d r2 = new Ea.b$d
                java.lang.String r3 = "GENRE_STATIONS"
                r4 = 2
                r2.<init>(r3, r4)
                Ea.b.d.GENRE_STATIONS = r2
                Ea.b$d r3 = new Ea.b$d
                java.lang.String r4 = "PLAYLIST"
                r5 = 3
                r3.<init>(r4, r5)
                Ea.b.d.PLAYLIST = r3
                Ea.b$d r4 = new Ea.b$d
                java.lang.String r5 = "LIBRARY_PLAYLIST"
                r6 = 4
                r4.<init>(r5, r6)
                Ea.b.d.LIBRARY_PLAYLIST = r4
                Ea.b$d r5 = new Ea.b$d
                java.lang.String r6 = "ARTIST"
                r7 = 5
                r5.<init>(r6, r7)
                Ea.b.d.ARTIST = r5
                Ea.b$d[] r0 = new Ea.b.d[]{r0, r1, r2, r3, r4, r5}
                Ea.b.d.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                Ea.b.d.$ENTRIES = r0
                return
        }

        public d() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static Ea.b.d valueOf(java.lang.String r1) {
                java.lang.Class<Ea.b$d> r0 = Ea.b.d.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Ea.b$d r1 = (Ea.b.d) r1
                return r1
        }

        public static Ea.b.d[] values() {
                Ea.b$d[] r0 = Ea.b.d.$VALUES
                java.lang.Object r0 = r0.clone()
                Ea.b$d[] r0 = (Ea.b.d[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.search.google.VoiceSearchHelper$getInfoForUri$1", f = "VoiceSearchHelper.kt", l = {620, 639, 653, 663, 671}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.Object f3306a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Ea.b.d f3307b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3308c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f3309d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ android.net.Uri f3310e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Ea.b.a f3311f;

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a extends kotlin.jvm.internal.C5267k implements p308oi.q<java.lang.String, java.util.Map<java.lang.String, ? extends java.lang.String>, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, java.lang.Object> {
            @Override // p308oi.q
            public final java.lang.Object invoke(java.lang.String r1, java.util.Map<java.lang.String, ? extends java.lang.String> r2, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r3) {
                    r0 = this;
                    java.lang.String r1 = (java.lang.String) r1
                    java.util.Map r2 = (java.util.Map) r2
                    kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                    java.lang.Object r0 = r0.receiver
                    w9.a r0 = (p455w9.InterfaceC6589a) r0
                    java.lang.Object r0 = r0.G(r1, r2, r3)
                    return r0
            }
        }

        /* JADX INFO: renamed from: Ea.b$e$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C0039b extends kotlin.jvm.internal.C5267k implements p308oi.p<java.util.Map<java.lang.String, ? extends java.lang.String>, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, java.lang.Object> {
            @Override // p308oi.p
            public final java.lang.Object invoke(java.util.Map<java.lang.String, ? extends java.lang.String> r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r2) {
                    r0 = this;
                    java.util.Map r1 = (java.util.Map) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    java.lang.Object r0 = r0.receiver
                    w9.a r0 = (p455w9.InterfaceC6589a) r0
                    java.lang.Object r0 = r0.n0(r1, r2)
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class c extends kotlin.jvm.internal.C5267k implements p308oi.q<java.lang.String, java.util.Map<java.lang.String, ? extends java.lang.String>, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, java.lang.Object> {
            @Override // p308oi.q
            public final java.lang.Object invoke(java.lang.String r1, java.util.Map<java.lang.String, ? extends java.lang.String> r2, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r3) {
                    r0 = this;
                    java.lang.String r1 = (java.lang.String) r1
                    java.util.Map r2 = (java.util.Map) r2
                    kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                    java.lang.Object r0 = r0.receiver
                    w9.a r0 = (p455w9.InterfaceC6589a) r0
                    java.lang.Object r0 = r0.G(r1, r2, r3)
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class d extends kotlin.jvm.internal.C5267k implements p308oi.q<java.lang.String, java.util.Map<java.lang.String, ? extends java.lang.String>, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, java.lang.Object> {
            @Override // p308oi.q
            public final java.lang.Object invoke(java.lang.String r1, java.util.Map<java.lang.String, ? extends java.lang.String> r2, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r3) {
                    r0 = this;
                    java.lang.String r1 = (java.lang.String) r1
                    java.util.Map r2 = (java.util.Map) r2
                    kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                    java.lang.Object r0 = r0.receiver
                    w9.a r0 = (p455w9.InterfaceC6589a) r0
                    java.lang.Object r0 = r0.g(r1, r3)
                    return r0
            }
        }

        /* JADX INFO: renamed from: Ea.b$e$e, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C0040e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f3312a = null;

            static {
                    Ea.b$d[] r0 = Ea.b.d.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    Ea.b$d r1 = Ea.b.d.PERSONAL_STATION     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    Ea.b$d r1 = Ea.b.d.GENRE_STATIONS     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    Ea.b$d r1 = Ea.b.d.PLAYLIST     // Catch: java.lang.NoSuchFieldError -> L22
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                    r2 = 3
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                L22:
                    Ea.b$d r1 = Ea.b.d.ARTIST     // Catch: java.lang.NoSuchFieldError -> L2b
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                    r2 = 4
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
                L2b:
                    Ea.b.e.C0040e.f3312a = r0
                    return
            }
        }

        public e(android.net.Uri r1, Ea.b.a r2, kotlin.coroutines.Continuation<? super Ea.b.e> r3) {
                r0 = this;
                r0.f3310e = r1
                r0.f3311f = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                Ea.b$e r2 = new Ea.b$e
                android.net.Uri r0 = r1.f3310e
                Ea.b$a r1 = r1.f3311f
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Ea.b$e r0 = (Ea.b.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r25) {
                r24 = this;
                r5 = r24
                fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
                int r0 = r5.f3309d
                Ea.b$a r1 = r5.f3311f
                r7 = 0
                r2 = 5
                r3 = 4
                r4 = 3
                r8 = 2
                r9 = 1
                if (r0 == 0) goto L3a
                if (r0 == r9) goto L2f
                if (r0 == r8) goto L1a
                if (r0 == r4) goto L1a
                if (r0 == r3) goto L1a
                if (r0 != r2) goto L27
            L1a:
                int r0 = r5.f3308c
                Ea.b$d r2 = r5.f3307b
                java.lang.Object r3 = r5.f3306a
                java.lang.String r3 = (java.lang.String) r3
                p020ai.r.b(r25)
                goto L1bc
            L27:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L2f:
                java.lang.Object r0 = r5.f3306a
                r1 = r0
                Ea.b$a r1 = (Ea.b.a) r1
                p020ai.r.b(r25)
                r0 = r25
                goto L7d
            L3a:
                p020ai.r.b(r25)
                android.net.Uri r0 = r5.f3310e
                java.lang.String r10 = r0.toString()
                java.lang.String r11 = "toString(...)"
                kotlin.jvm.internal.l.f(r10, r11)
                java.lang.String r11 = r0.getLastPathSegment()
                if (r11 == 0) goto L56
                int r12 = r11.length()
                if (r12 <= 0) goto L56
                Ea.b.f3304j = r11
            L56:
                java.lang.String r11 = Ea.b.f3304j
                android.os.Bundle r12 = new android.os.Bundle
                r12.<init>()
                com.apple.android.music.navigation.deeplink.I r13 = com.apple.android.music.navigation.deeplink.I.f45586a
                r13.getClass()
                com.apple.android.music.navigation.deeplink.I.c(r0, r12)
                java.lang.String r13 = "highlightItemId"
                java.lang.String r12 = r12.getString(r13)
                if (r12 == 0) goto L85
                if (r11 == 0) goto L82
                Ea.b r0 = Ea.b.f3295a
                r5.f3306a = r1
                r5.f3309d = r9
                java.lang.Object r0 = Ea.b.a(r0, r12, r11, r5)
                if (r0 != r6) goto L7d
                goto L2b7
            L7d:
                com.apple.android.music.playback.queue.PlaybackQueueItemProvider r0 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r0
                r1.a(r0)
            L82:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
            L85:
                Ea.b r12 = Ea.b.f3295a
                r12.getClass()
                java.lang.String r12 = com.apple.android.music.navigation.deeplink.I.d(r0)
                if (r12 != 0) goto L92
                goto L158
            L92:
                java.lang.String r13 = "/"
                java.lang.String r14 = Gj.A.V(r12, r13)
                java.lang.String[] r13 = new java.lang.String[]{r13}
                r15 = 6
                java.util.List r13 = Gj.A.a0(r14, r13, r15)
                java.lang.Iterable r13 = (java.lang.Iterable) r13
                java.util.ArrayList r14 = new java.util.ArrayList
                r14.<init>()
                java.util.Iterator r13 = r13.iterator()
            Lac:
                boolean r15 = r13.hasNext()
                if (r15 == 0) goto Lc4
                java.lang.Object r15 = r13.next()
                r16 = r15
                java.lang.String r16 = (java.lang.String) r16
                int r16 = r16.length()
                if (r16 <= 0) goto Lac
                r14.add(r15)
                goto Lac
            Lc4:
                java.lang.Object r13 = p042bi.v.e0(r7, r14)
                java.lang.String r13 = (java.lang.String) r13
                java.lang.Object r14 = p042bi.v.e0(r9, r14)
                java.lang.String r14 = (java.lang.String) r14
                java.lang.String r15 = "/radio"
                boolean r15 = r12.equals(r15)
                if (r15 != 0) goto L163
                java.lang.String r15 = "/applemusicradio"
                boolean r12 = r12.equals(r15)
                if (r12 == 0) goto Le2
                goto L163
            Le2:
                java.lang.String r12 = "personal-station"
                boolean r12 = kotlin.jvm.internal.l.c(r13, r12)
                if (r12 != 0) goto L160
                java.lang.String r12 = "station"
                boolean r15 = kotlin.jvm.internal.l.c(r13, r12)
                if (r15 == 0) goto Lfc
                java.lang.String r15 = "me"
                boolean r15 = kotlin.jvm.internal.l.c(r14, r15)
                if (r15 == 0) goto Lfc
                goto L160
            Lfc:
                boolean r12 = kotlin.jvm.internal.l.c(r13, r12)
                if (r12 == 0) goto L106
                Ea.b$d r12 = Ea.b.d.STATION
            L104:
                r7 = r12
                goto L165
            L106:
                java.lang.String r12 = "genre-stations"
                boolean r12 = kotlin.jvm.internal.l.c(r13, r12)
                if (r12 == 0) goto L111
                Ea.b$d r12 = Ea.b.d.GENRE_STATIONS
                goto L104
            L111:
                java.lang.String r12 = "library"
                boolean r15 = kotlin.jvm.internal.l.c(r13, r12)
                java.lang.String r7 = "playlist"
                if (r15 == 0) goto L12c
                boolean r15 = kotlin.jvm.internal.l.c(r14, r7)
                if (r15 != 0) goto L129
                java.lang.String r15 = "playlists"
                boolean r15 = kotlin.jvm.internal.l.c(r14, r15)
                if (r15 == 0) goto L12c
            L129:
                Ea.b$d r7 = Ea.b.d.LIBRARY_PLAYLIST
                goto L165
            L12c:
                boolean r7 = kotlin.jvm.internal.l.c(r13, r7)
                if (r7 != 0) goto L15d
                java.lang.String r7 = "personal-mix"
                boolean r7 = kotlin.jvm.internal.l.c(r13, r7)
                if (r7 != 0) goto L15d
                java.lang.String r7 = "library-mix"
                boolean r7 = kotlin.jvm.internal.l.c(r13, r7)
                if (r7 == 0) goto L143
                goto L15d
            L143:
                java.lang.String r7 = "artist"
                boolean r15 = kotlin.jvm.internal.l.c(r13, r7)
                if (r15 != 0) goto L15a
                boolean r12 = kotlin.jvm.internal.l.c(r13, r12)
                if (r12 == 0) goto L158
                boolean r7 = kotlin.jvm.internal.l.c(r14, r7)
                if (r7 == 0) goto L158
                goto L15a
            L158:
                r7 = 0
                goto L165
            L15a:
                Ea.b$d r7 = Ea.b.d.ARTIST
                goto L165
            L15d:
                Ea.b$d r7 = Ea.b.d.PLAYLIST
                goto L165
            L160:
                Ea.b$d r7 = Ea.b.d.PERSONAL_STATION
                goto L165
            L163:
                Ea.b$d r7 = Ea.b.d.STATION
            L165:
                java.lang.String r12 = Ea.b.f3296b
                java.util.Objects.toString(r7)
                Ea.b$d r13 = Ea.b.d.STATION
                if (r7 != r13) goto L170
                r13 = r9
                goto L171
            L170:
                r13 = 0
            L171:
                if (r7 != 0) goto L175
                r14 = -1
                goto L17d
            L175:
                int[] r14 = Ea.b.e.C0040e.f3312a
                int r15 = r7.ordinal()
                r14 = r14[r15]
            L17d:
                if (r14 == r9) goto L272
                if (r14 == r8) goto L21a
                if (r14 == r4) goto L1c2
                if (r14 == r3) goto L187
                goto L217
            L187:
                java.lang.String r3 = r0.getLastPathSegment()
                if (r3 == 0) goto L1bf
                Ea.b r0 = Ea.b.f3295a
                Ea.b$e$d r17 = new Ea.b$e$d
                w9.a r19 = Ea.b.b(r0)
                java.lang.String r22 = "getArtistDefaultPlayableContent(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"
                r23 = 0
                r18 = 3
                java.lang.Class<w9.a> r20 = p455w9.InterfaceC6589a.class
                java.lang.String r21 = "getArtistDefaultPlayableContent"
                r17.<init>(r18, r19, r20, r21, r22, r23)
                java.util.HashMap r4 = new java.util.HashMap
                r4.<init>()
                r5.f3306a = r11
                r5.f3307b = r7
                r5.f3308c = r13
                r5.f3309d = r2
                r2 = r17
                java.lang.Object r0 = Ea.b.d(r0, r1, r2, r3, r4, r5)
                if (r0 != r6) goto L1b9
                goto L2b7
            L1b9:
                r2 = r7
                r3 = r11
                r0 = r13
            L1bc:
                r13 = r0
                r7 = r2
                r11 = r3
            L1bf:
                r0 = 0
                goto L2b8
            L1c2:
                boolean r2 = com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt.b(r10)
                if (r2 == 0) goto L217
                java.util.HashMap r4 = new java.util.HashMap
                r4.<init>()
                java.lang.String r2 = r0.getLastPathSegment()
                if (r2 == 0) goto L201
                java.lang.String r0 = "filter[personal-mix]"
                r4.put(r0, r2)
                Ea.b r0 = Ea.b.f3295a
                Ea.b$e$c r17 = new Ea.b$e$c
                w9.a r19 = Ea.b.b(r0)
                java.lang.String r22 = "getEntityByCustomPath(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"
                r23 = 0
                r18 = 3
                java.lang.Class<w9.a> r20 = p455w9.InterfaceC6589a.class
                java.lang.String r21 = "getEntityByCustomPath"
                r17.<init>(r18, r19, r20, r21, r22, r23)
                r5.f3306a = r11
                r5.f3307b = r7
                r5.f3308c = r13
                r5.f3309d = r3
                java.lang.String r3 = "playlists"
                r2 = r17
                java.lang.Object r0 = Ea.b.d(r0, r1, r2, r3, r4, r5)
                if (r0 != r6) goto L1b9
                goto L2b7
            L201:
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r3 = "getInfoForUri: personal-mix uri has no lastPathSegment, skipping request: "
                r2.<init>(r3)
                r2.append(r0)
                java.lang.String r0 = r2.toString()
                int r0 = android.util.Log.w(r12, r0)
                Nj.K.c(r0)
                goto L1bf
            L217:
                r0 = r9
                goto L2b8
            L21a:
                java.util.HashMap r2 = new java.util.HashMap
                r2.<init>()
                java.util.Set r3 = r0.getQueryParameterNames()
                java.util.Iterator r3 = r3.iterator()
            L227:
                boolean r8 = r3.hasNext()
                if (r8 == 0) goto L245
                java.lang.Object r8 = r3.next()
                java.lang.String r8 = (java.lang.String) r8
                java.lang.String r10 = "filter["
                java.lang.String r12 = "]"
                java.lang.String r10 = F9.j.c(r10, r8, r12)
                java.lang.String r8 = r0.getQueryParameter(r8)
                if (r8 == 0) goto L227
                r2.put(r10, r8)
                goto L227
            L245:
                java.lang.String r0 = "with"
                java.lang.String r3 = "broadcastStations"
                r2.put(r0, r3)
                Ea.b r0 = Ea.b.f3295a
                Ea.b$e$b r17 = new Ea.b$e$b
                w9.a r19 = Ea.b.b(r0)
                java.lang.String r22 = "getSearchByQueryResults(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"
                r23 = 0
                r18 = 2
                java.lang.Class<w9.a> r20 = p455w9.InterfaceC6589a.class
                java.lang.String r21 = "getSearchByQueryResults"
                r17.<init>(r18, r19, r20, r21, r22, r23)
                r3 = r17
                r5.f3306a = r11
                r5.f3307b = r7
                r5.f3308c = r13
                r5.f3309d = r4
                java.lang.Object r0 = Ea.b.e(r0, r1, r3, r2, r5)
                if (r0 != r6) goto L1b9
                goto L2b7
            L272:
                java.util.HashMap r4 = new java.util.HashMap
                r4.<init>()
                java.lang.String r2 = r0.toString()
                boolean r2 = com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt.c(r2)
                java.lang.String r3 = "personal"
                if (r2 == 0) goto L28b
                java.lang.String r0 = r0.getLastPathSegment()
                if (r0 != 0) goto L28a
                goto L28b
            L28a:
                r3 = r0
            L28b:
                java.lang.String r0 = "filter[identity]"
                r4.put(r0, r3)
                Ea.b r0 = Ea.b.f3295a
                Ea.b$e$a r17 = new Ea.b$e$a
                w9.a r19 = Ea.b.b(r0)
                java.lang.String r22 = "getEntityByCustomPath(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"
                r23 = 0
                r18 = 3
                java.lang.Class<w9.a> r20 = p455w9.InterfaceC6589a.class
                java.lang.String r21 = "getEntityByCustomPath"
                r17.<init>(r18, r19, r20, r21, r22, r23)
                r5.f3306a = r11
                r5.f3307b = r7
                r5.f3308c = r13
                r5.f3309d = r8
                java.lang.String r3 = "stations"
                r2 = r17
                java.lang.Object r0 = Ea.b.d(r0, r1, r2, r3, r4, r5)
                if (r0 != r6) goto L1b9
            L2b7:
                return r6
            L2b8:
                if (r0 == 0) goto L2d4
                if (r11 == 0) goto L2d4
                Ea.b r0 = Ea.b.f3295a
                Ea.b$d r2 = Ea.b.d.LIBRARY_PLAYLIST
                if (r7 != r2) goto L2c4
                r2 = r9
                goto L2c5
            L2c4:
                r2 = 0
            L2c5:
                if (r13 == 0) goto L2c9
                r7 = r9
                goto L2ca
            L2c9:
                r7 = 0
            L2ca:
                r0.getClass()
                com.apple.android.music.playback.queue.PlaybackQueueItemProvider r0 = Ea.b.h(r11, r2, r7)
                r1.a(r0)
            L2d4:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                Ea.b r0 = Ea.b.f3295a
                return
        }
    }

    static {
            Ea.b r0 = new Ea.b
            r0.<init>()
            Ea.b.f3295a = r0
            java.lang.Class<Ea.b> r0 = Ea.b.class
            java.lang.String r0 = r0.getSimpleName()
            Ea.b.f3296b = r0
            Nj.L0 r0 = Gj.p.c()
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            ei.e r0 = ei.e.a.C0675a.c(r0, r1)
            Nj.D$a r1 = Nj.D.a.f13561a
            Ea.b$f r2 = new Ea.b$f
            r2.<init>(r1)
            ei.e r0 = r0.plus(r2)
            Uj.d r0 = Nj.H.a(r0)
            Ea.b.f3302h = r0
            Ck.v0 r0 = new Ck.v0
            r1 = 1
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            Ea.b.f3305k = r0
            return
    }

    public b() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final java.lang.Object a(Ea.b r5, java.lang.String r6, java.lang.String r7, p150gi.c r8) {
            r5.getClass()
            boolean r0 = r8 instanceof Ea.c
            if (r0 == 0) goto L16
            r0 = r8
            Ea.c r0 = (Ea.c) r0
            int r1 = r0.f3316d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f3316d = r1
            goto L1b
        L16:
            Ea.c r0 = new Ea.c
            r0.<init>(r5, r8)
        L1b:
            java.lang.Object r5 = r0.f3314b
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f3316d
            r2 = 1
            if (r1 == 0) goto L34
            if (r1 != r2) goto L2c
            kotlin.jvm.internal.F r6 = r0.f3313a
            p020ai.r.b(r5)
            goto L80
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            kotlin.jvm.internal.F r5 = J3.C1367y.a(r5)
            com.apple.android.music.mediaapi.models.Album r1 = new com.apple.android.music.mediaapi.models.Album
            r1.<init>(r7)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r3 = new com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder
            r3.<init>()
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r1 = r3.forEntity(r1)
            java.lang.Integer r3 = new java.lang.Integer
            r3.<init>(r2)
            java.util.Set r3 = G.b.m(r3)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r1 = r1.withSources(r3)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r1 = r1.build()
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r3 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            com.apple.android.music.mediaapi.repository.MediaApiRepository r3 = r3.getInstance()
            com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()
            if (r4 == 0) goto L83
            com.apple.android.medialibrary.library.a r4 = (com.apple.android.medialibrary.library.a) r4
            boolean r4 = r4.r()
            if (r4 != r2) goto L83
            Qj.g r1 = r3.queryEntityWithFlow(r1)
            Ea.d r3 = new Ea.d
            r3.<init>(r6, r5, r7)
            r0.f3313a = r5
            r0.f3316d = r2
            java.lang.Object r6 = r1.collect(r3, r0)
            if (r6 != r8) goto L7f
            return r8
        L7f:
            r6 = r5
        L80:
            T r5 = r6.f62969a
            return r5
        L83:
            com.apple.android.medialibrary.library.MediaLibrary r6 = com.apple.android.medialibrary.library.a.d0()
            if (r6 == 0) goto L8e
            com.apple.android.medialibrary.library.a r6 = (com.apple.android.medialibrary.library.a) r6
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r6 = r6.f37779h
            goto L8f
        L8e:
            r6 = 0
        L8f:
            java.util.Objects.toString(r6)
            T r5 = r5.f62969a
            return r5
    }

    public static final p455w9.InterfaceC6589a b(Ea.b r0) {
            r0.getClass()
            ai.t r0 = Ea.b.f3305k
            java.lang.Object r0 = r0.getValue()
            w9.a r0 = (p455w9.InterfaceC6589a) r0
            return r0
    }

    public static final java.lang.Object c(Ea.b r4, Ea.b.InterfaceC0038b r5, Ea.n.a r6, java.lang.String r7, java.util.HashMap r8, p150gi.c r9) {
            r4.getClass()
            boolean r0 = r9 instanceof Ea.e
            if (r0 == 0) goto L16
            r0 = r9
            Ea.e r0 = (Ea.e) r0
            int r1 = r0.f3323d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f3323d = r1
            goto L1b
        L16:
            Ea.e r0 = new Ea.e
            r0.<init>(r4, r9)
        L1b:
            java.lang.Object r4 = r0.f3321b
            fi.a r9 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f3323d
            r2 = 1
            if (r1 == 0) goto L34
            if (r1 != r2) goto L2c
            Ea.b$b r5 = r0.f3320a
            p020ai.r.b(r4)
            goto L42
        L2c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L34:
            p020ai.r.b(r4)
            r0.f3320a = r5
            r0.f3323d = r2
            java.lang.Object r4 = r6.invoke(r7, r8, r0)
            if (r4 != r9) goto L42
            return r9
        L42:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r4 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r4
            r6 = 0
            if (r4 == 0) goto L4c
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r4.getData()
            goto L4d
        L4c:
            r4 = r6
        L4d:
            if (r4 == 0) goto L56
            java.lang.Object r7 = p042bi.n.S(r4)
            com.apple.android.music.mediaapi.models.MediaEntity r7 = (com.apple.android.music.mediaapi.models.MediaEntity) r7
            goto L57
        L56:
            r7 = r6
        L57:
            java.lang.String r8 = Ea.b.f3296b
            if (r7 == 0) goto L92
            r7.getId()
            r7.getType()
            int r4 = r4.length
            r7.getUrl()
            com.apple.android.music.model.CollectionItemView r4 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r7, r6, r2, r6)
            boolean r9 = r4 instanceof com.apple.android.music.model.RadioStation
            if (r9 == 0) goto L70
            r6 = r4
            com.apple.android.music.model.RadioStation r6 = (com.apple.android.music.model.RadioStation) r6
        L70:
            if (r6 == 0) goto L78
            if (r5 == 0) goto L9b
            r5.a(r6)
            goto L9b
        L78:
            java.lang.String r4 = r7.getId()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "makeOldRequest() unable to cast result to station (not RadioStation); id: "
            r5.<init>(r6)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            int r4 = android.util.Log.w(r8, r4)
            Nj.K.c(r4)
            goto L9b
        L92:
            java.lang.String r4 = "No data result for makeOldRequest()"
            int r4 = android.util.Log.w(r8, r4)
            Nj.K.c(r4)
        L9b:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }

    public static final java.lang.Object d(Ea.b r4, Ea.b.a r5, kotlin.jvm.internal.C5267k r6, java.lang.String r7, java.util.HashMap r8, p150gi.c r9) {
            r4.getClass()
            boolean r0 = r9 instanceof Ea.f
            if (r0 == 0) goto L16
            r0 = r9
            Ea.f r0 = (Ea.f) r0
            int r1 = r0.f3328e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f3328e = r1
            goto L1b
        L16:
            Ea.f r0 = new Ea.f
            r0.<init>(r4, r9)
        L1b:
            java.lang.Object r9 = r0.f3326c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f3328e
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            Ea.b$a r5 = r0.f3325b
            Ea.b r4 = r0.f3324a
            p020ai.r.b(r9)
            goto L48
        L2e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L36:
            p020ai.r.b(r9)
            oi.q r6 = (p308oi.q) r6
            r0.f3324a = r4
            r0.f3325b = r5
            r0.f3328e = r3
            java.lang.Object r9 = r6.invoke(r7, r8, r0)
            if (r9 != r1) goto L48
            return r1
        L48:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r9 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r9
            r6 = 0
            if (r9 == 0) goto L52
            com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r9.getData()
            goto L53
        L52:
            r7 = r6
        L53:
            if (r7 == 0) goto L5b
            java.lang.Object r6 = p042bi.n.S(r7)
            com.apple.android.music.mediaapi.models.MediaEntity r6 = (com.apple.android.music.mediaapi.models.MediaEntity) r6
        L5b:
            if (r6 == 0) goto L89
            java.lang.String r8 = r6.getId()
            r6.getType()
            int r7 = r7.length
            r6.getUrl()
            java.lang.Boolean r7 = r6.isFromLibrary()
            if (r7 == 0) goto L73
            boolean r7 = r7.booleanValue()
            goto L74
        L73:
            r7 = 0
        L74:
            java.lang.String r6 = r6.getType()
            java.lang.String r9 = "stations"
            boolean r6 = kotlin.jvm.internal.l.c(r6, r9)
            r4.getClass()
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r4 = h(r8, r7, r6)
            r5.a(r4)
            goto L94
        L89:
            java.lang.String r4 = Ea.b.f3296b
            java.lang.String r5 = "No data result for makeRequest()"
            int r4 = android.util.Log.w(r4, r5)
            Nj.K.c(r4)
        L94:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }

    public static final java.lang.Object e(Ea.b r4, Ea.b.a r5, Ea.b.e.C0039b r6, java.util.HashMap r7, p150gi.c r8) {
            r4.getClass()
            boolean r0 = r8 instanceof Ea.g
            if (r0 == 0) goto L16
            r0 = r8
            Ea.g r0 = (Ea.g) r0
            int r1 = r0.f3333e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f3333e = r1
            goto L1b
        L16:
            Ea.g r0 = new Ea.g
            r0.<init>(r4, r8)
        L1b:
            java.lang.Object r8 = r0.f3331c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f3333e
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            Ea.b$a r5 = r0.f3330b
            Ea.b r4 = r0.f3329a
            p020ai.r.b(r8)
            goto L46
        L2e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L36:
            p020ai.r.b(r8)
            r0.f3329a = r4
            r0.f3330b = r5
            r0.f3333e = r3
            java.lang.Object r8 = r6.invoke(r7, r0)
            if (r8 != r1) goto L46
            return r1
        L46:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r8
            r6 = 0
            if (r8 == 0) goto L50
            com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r8.getData()
            goto L51
        L50:
            r7 = r6
        L51:
            if (r7 == 0) goto L59
            java.lang.Object r6 = p042bi.n.S(r7)
            com.apple.android.music.mediaapi.models.MediaEntity r6 = (com.apple.android.music.mediaapi.models.MediaEntity) r6
        L59:
            if (r6 == 0) goto L84
            java.lang.String r8 = r6.getId()
            r6.getType()
            int r7 = r7.length
            java.lang.Boolean r7 = r6.isFromLibrary()
            if (r7 == 0) goto L6e
            boolean r7 = r7.booleanValue()
            goto L6f
        L6e:
            r7 = 0
        L6f:
            java.lang.String r6 = r6.getType()
            java.lang.String r0 = "stations"
            boolean r6 = kotlin.jvm.internal.l.c(r6, r0)
            r4.getClass()
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r4 = h(r8, r7, r6)
            r5.a(r4)
            goto L8f
        L84:
            java.lang.String r4 = Ea.b.f3296b
            java.lang.String r5 = "No data result for makeSearchRequest()"
            int r4 = android.util.Log.w(r4, r5)
            Nj.K.c(r4)
        L8f:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }

    public static final void f(Ea.b r1, com.apple.android.music.storeapi.model.responses.search.VoiceSearchResponse r2, Ea.b.InterfaceC0038b r3, boolean r4) {
            r1.getClass()
            java.util.List r1 = r2.getDataList()
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2
            if (r2 == 0) goto L62
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L13
            goto L62
        L13:
            if (r4 != 0) goto L33
            r2 = 0
            java.lang.Object r1 = r1.get(r2)
            com.apple.android.music.storeapi.model.responses.search.VoiceSearchData r1 = (com.apple.android.music.storeapi.model.responses.search.VoiceSearchData) r1
            Nj.J0 r2 = Ea.b.f3303i
            r4 = 0
            if (r2 == 0) goto L24
            r2.a(r4)
        L24:
            Uj.d r2 = Ea.b.f3302h
            Ea.n r0 = new Ea.n
            r0.<init>(r1, r3, r4)
            r1 = 3
            Nj.J0 r1 = Nj.C1699g.c(r2, r4, r4, r0, r1)
            Ea.b.f3303i = r1
            return
        L33:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r1 = r1.iterator()
        L3c:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L50
            java.lang.Object r4 = r1.next()
            com.apple.android.music.storeapi.model.responses.search.VoiceSearchData r4 = (com.apple.android.music.storeapi.model.responses.search.VoiceSearchData) r4
            java.lang.String r4 = r4.getId()
            r2.add(r4)
            goto L3c
        L50:
            Mh.a r1 = p224kb.l.b(r2)
            Ea.h r2 = new Ea.h
            r2.<init>()
            Ea.i r4 = new Ea.i
            r4.<init>(r3)
            r1.j(r2, r4)
            return
        L62:
            java.lang.String r1 = Ea.b.f3297c
            k(r1, r3)
            return
    }

    public static java.lang.String g(java.lang.String r4, java.lang.String r5, android.os.Bundle r6) {
            if (r4 == 0) goto L8
            int r0 = r4.length()
            if (r0 != 0) goto La
        L8:
            java.lang.String r4 = "music"
        La:
            if (r6 == 0) goto L49
            java.lang.String r0 = ""
            java.lang.String r1 = "android.intent.extra.title"
            if (r5 != 0) goto L20
            java.lang.String r5 = r6.getString(r1)
            if (r5 == 0) goto L49
            java.lang.String r4 = r6.getString(r1)
            if (r4 != 0) goto L49
        L1e:
            r4 = r0
            goto L49
        L20:
            java.lang.String r2 = "android.intent.extra.artist"
            boolean r3 = r6.containsKey(r2)
            if (r3 == 0) goto L2e
            java.lang.String r2 = r6.getString(r2)
            Ea.b.f3299e = r2
        L2e:
            java.lang.String r2 = "PLAYLIST"
            boolean r5 = r5.equals(r2)
            if (r5 == 0) goto L49
            java.lang.String r5 = r6.getString(r1)
            if (r5 == 0) goto L43
            java.lang.String r4 = r6.getString(r1)
            if (r4 != 0) goto L49
            goto L1e
        L43:
            java.lang.String r5 = " playlist"
            java.lang.String r4 = Gj.w.B(r4, r5, r0)
        L49:
            j(r6)
            return r4
    }

    public static com.apple.android.music.playback.queue.PlaybackQueueItemProvider h(java.lang.String r0, boolean r1, boolean r2) {
            if (r2 == 0) goto L1b
            com.apple.android.music.model.RadioStation r1 = new com.apple.android.music.model.RadioStation
            r1.<init>()
            r1.setId(r0)
            com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider$Builder r0 = new com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider$Builder
            r0.<init>()
            com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider$Builder r0 = r0.sourceItem(r1)
            com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider r0 = r0.build()
            kotlin.jvm.internal.l.d(r0)
            return r0
        L1b:
            if (r1 == 0) goto L32
            com.apple.android.music.model.Playlist r1 = new com.apple.android.music.model.Playlist
            r1.<init>()
            r1.setCloudLibraryUniversalId(r0)
            com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider$Builder r0 = new com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider$Builder
            r0.<init>(r1)
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r0 = r0.build()
            kotlin.jvm.internal.l.d(r0)
            return r0
        L32:
            com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder r1 = new com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider$Builder
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r1.<init>(r0)
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r0 = r1.build()
            kotlin.jvm.internal.l.d(r0)
            return r0
    }

    public static final void i(android.net.Uri r3, Ea.b.a r4) {
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.l.g(r3, r0)
            Nj.J0 r0 = Ea.b.f3303i
            r1 = 0
            if (r0 == 0) goto Ld
            r0.a(r1)
        Ld:
            Uj.d r0 = Ea.b.f3302h
            Ea.b$e r2 = new Ea.b$e
            r2.<init>(r3, r4, r1)
            r3 = 3
            Nj.J0 r3 = Nj.C1699g.c(r0, r1, r1, r2, r3)
            Ea.b.f3303i = r3
            return
    }

    public static java.lang.String j(android.os.Bundle r3) {
            if (r3 == 0) goto L23
            l(r3)
            java.lang.String r0 = "android.intent.extra.focus"
            java.lang.String r0 = r3.getString(r0)
            if (r0 == 0) goto L23
            java.lang.String r1 = "android.intent.extra.user_query"
            java.lang.String r3 = r3.getString(r1)
            if (r3 == 0) goto L22
            r1 = 0
            java.lang.String r2 = "playlist"
            boolean r3 = Gj.A.F(r3, r2, r1)
            r1 = 1
            if (r3 != r1) goto L22
            java.lang.String r3 = "vnd.android.cursor.item/playlist"
            return r3
        L22:
            return r0
        L23:
            r3 = 0
            return r3
    }

    public static void k(java.lang.String r0, Ea.b.InterfaceC0038b r1) {
            if (r1 == 0) goto L5
            r1.b(r0)
        L5:
            return
    }

    public static void l(android.os.Bundle r3) {
            java.lang.String r0 = "android.intent.extra.focus"
            java.lang.String r1 = r3.getString(r0)
            java.lang.String r2 = "vnd.android.cursor.item/*"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L26
            java.lang.String r1 = "android.intent.extra.artist"
            java.lang.String r1 = r3.getString(r1)
            if (r1 == 0) goto L26
            java.lang.String r1 = "vnd.android.cursor.item/album"
            r3.putString(r0, r1)
            java.lang.String r0 = "android.intent.extra.title"
            java.lang.String r0 = r3.getString(r0)
            java.lang.String r1 = "android.intent.extra.album"
            r3.putString(r1, r0)
        L26:
            return
    }

    public final java.lang.Object m(java.lang.String r12, java.lang.String r13, boolean r14, p150gi.c r15) {
            r11 = this;
            boolean r0 = r15 instanceof Ea.j
            if (r0 == 0) goto L13
            r0 = r15
            Ea.j r0 = (Ea.j) r0
            int r1 = r0.f3339e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f3339e = r1
            goto L18
        L13:
            Ea.j r0 = new Ea.j
            r0.<init>(r11, r15)
        L18:
            java.lang.Object r15 = r0.f3337c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f3339e
            java.lang.String r3 = ""
            r4 = 1
            r5 = 0
            r6 = 3
            r7 = 2
            if (r2 == 0) goto L45
            if (r2 == r4) goto L3c
            if (r2 == r7) goto L38
            if (r2 != r6) goto L30
            p020ai.r.b(r15)
            return r15
        L30:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L38:
            p020ai.r.b(r15)
            return r15
        L3c:
            boolean r14 = r0.f3336b
            Ea.b r11 = r0.f3335a
            p020ai.r.b(r15)
            goto Lea
        L45:
            p020ai.r.b(r15)
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r15 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            w9.a r15 = r15.getMediaApiWithHTTPCache()
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            if (r13 == 0) goto Lc7
            java.lang.String r8 = "ARTIST"
            boolean r8 = r13.equals(r8)
            if (r8 == 0) goto L66
            java.lang.String r8 = "include[artists]"
            java.lang.String r9 = "default-playable-content"
            r2.put(r8, r9)
            r8 = r5
            goto L67
        L66:
            r8 = r4
        L67:
            java.lang.String r9 = "songs"
            boolean r9 = r13.equals(r9)
            if (r9 != 0) goto L77
            java.lang.String r9 = "albums"
            boolean r9 = r13.equals(r9)
            if (r9 == 0) goto L80
        L77:
            java.lang.String r9 = Ea.b.f3299e
            if (r9 == 0) goto L80
            java.lang.String r10 = "filter[artists]"
            r2.put(r10, r9)
        L80:
            java.lang.String r9 = "PLAYLIST"
            boolean r9 = r13.equals(r9)
            if (r9 == 0) goto Lbe
            java.lang.String r9 = Ea.b.f3298d
            if (r9 == 0) goto Lbe
            java.lang.String r10 = "mix"
            boolean r9 = Gj.A.F(r9, r10, r5)
            if (r9 == 0) goto Lbe
            kotlin.jvm.internal.l.d(r12)
            boolean r8 = Gj.A.F(r12, r10, r5)
            if (r8 != 0) goto La2
            java.lang.String r8 = r12.concat(r10)
            goto La3
        La2:
            r8 = r12
        La3:
            java.lang.String r9 = " "
            java.lang.String r8 = Gj.w.B(r8, r9, r3)
            com.apple.android.music.utils.i r9 = com.apple.android.music.utils.C4153i.f51285a
            r9.getClass()
            java.lang.String r9 = com.apple.android.music.utils.C4153i.a()
            java.lang.String r8 = Gj.w.B(r8, r10, r9)
            java.lang.String r9 = "filter[modules]"
            r2.put(r9, r8)
            r8 = r5
            r9 = r8
            goto Lbf
        Lbe:
            r9 = r4
        Lbf:
            if (r8 == 0) goto Lc8
            java.lang.String r8 = "entity"
            r2.put(r8, r13)
            goto Lc8
        Lc7:
            r9 = r4
        Lc8:
            if (r9 == 0) goto Ld1
            if (r12 == 0) goto Ld1
            java.lang.String r13 = "term"
            r2.put(r13, r12)
        Ld1:
            java.util.LinkedHashMap r12 = p042bi.H.B(r2)
            java.lang.String r13 = "with"
            java.lang.String r2 = "broadcastStations"
            r12.put(r13, r2)
            r0.f3335a = r11
            r0.f3336b = r14
            r0.f3339e = r4
            java.lang.Object r15 = r15.z(r12, r0)
            if (r15 != r1) goto Lea
            goto L205
        Lea:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r15 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r15
            if (r15 == 0) goto Lfa
            com.apple.android.music.mediaapi.models.MediaEntity[] r12 = r15.getData()
            if (r12 == 0) goto Lfa
            int r12 = r12.length
            java.lang.Integer r13 = new java.lang.Integer
            r13.<init>(r12)
        Lfa:
            r12 = 0
            if (r15 == 0) goto L102
            com.apple.android.music.mediaapi.models.MediaEntity[] r13 = r15.getData()
            goto L103
        L102:
            r13 = r12
        L103:
            if (r13 == 0) goto L110
            int r13 = r13.length
            if (r13 != 0) goto L10a
            r13 = r4
            goto L10b
        L10a:
            r13 = r5
        L10b:
            if (r13 == 0) goto L10e
            goto L110
        L10e:
            r13 = r5
            goto L111
        L110:
            r13 = r4
        L111:
            if (r13 != 0) goto L207
            bi.y r13 = p042bi.y.f36259a
            if (r14 != 0) goto L197
            if (r15 == 0) goto L126
            com.apple.android.music.mediaapi.models.MediaEntity[] r14 = r15.getData()
            if (r14 == 0) goto L126
            java.lang.Object r14 = p042bi.n.W(r5, r14)
            com.apple.android.music.mediaapi.models.MediaEntity r14 = (com.apple.android.music.mediaapi.models.MediaEntity) r14
            goto L127
        L126:
            r14 = r12
        L127:
            if (r14 == 0) goto L207
            r0.f3335a = r12
            r0.f3339e = r7
            r11.getClass()
            java.lang.String r11 = r14.getType()
            java.lang.String r12 = r14.getId()
            if (r12 == 0) goto L158
            int r14 = r12.length()
            if (r14 != 0) goto L141
            goto L158
        L141:
            Ea.b$c r14 = Ea.b.c.ARTIST
            java.lang.String r14 = r14.g()
            boolean r14 = kotlin.jvm.internal.l.c(r11, r14)
            if (r14 == 0) goto L158
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r11 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            w9.a r11 = r11.getMediaApiWithHTTPCache()
            java.lang.Object r11 = r11.g(r12, r0)
            goto L192
        L158:
            java.util.LinkedHashMap r14 = new java.util.LinkedHashMap
            r14.<init>()
            if (r11 == 0) goto L188
            int r15 = r11.length()
            if (r15 != 0) goto L166
            goto L188
        L166:
            if (r12 == 0) goto L188
            int r15 = r12.length()
            if (r15 != 0) goto L16f
            goto L188
        L16f:
            boolean r15 = r14.containsKey(r11)
            if (r15 != 0) goto L17d
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            r14.put(r11, r15)
        L17d:
            java.lang.Object r11 = r14.get(r11)
            java.util.List r11 = (java.util.List) r11
            if (r11 == 0) goto L188
            r11.add(r12)
        L188:
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r11 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            w9.a r11 = r11.getMediaApiWithHTTPCache()
            java.lang.Object r11 = r11.Y(r14, r13, r0)
        L192:
            if (r11 != r1) goto L196
            goto L205
        L196:
            return r11
        L197:
            java.util.LinkedHashMap r11 = new java.util.LinkedHashMap
            r11.<init>()
            if (r15 == 0) goto L1f5
            com.apple.android.music.mediaapi.models.MediaEntity[] r14 = r15.getData()
            if (r14 == 0) goto L1f5
            java.util.ArrayList r15 = new java.util.ArrayList
            int r2 = r14.length
            r15.<init>(r2)
            int r2 = r14.length
            r7 = r5
        L1ac:
            if (r7 >= r2) goto L1f5
            r8 = r14[r7]
            java.lang.String r9 = r8.getType()
            if (r9 != 0) goto L1b7
            r9 = r3
        L1b7:
            java.lang.String r8 = r8.getId()
            if (r8 != 0) goto L1be
            r8 = r3
        L1be:
            int r10 = r9.length()
            if (r10 <= 0) goto L1c6
            r10 = r4
            goto L1c7
        L1c6:
            r10 = r5
        L1c7:
            if (r10 == 0) goto L1ed
            int r10 = r8.length()
            if (r10 <= 0) goto L1d1
            r10 = r4
            goto L1d2
        L1d1:
            r10 = r5
        L1d2:
            if (r10 == 0) goto L1ed
            boolean r10 = r11.containsKey(r9)
            if (r10 != 0) goto L1e2
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            r11.put(r9, r10)
        L1e2:
            java.lang.Object r9 = r11.get(r9)
            java.util.List r9 = (java.util.List) r9
            if (r9 == 0) goto L1ed
            r9.add(r8)
        L1ed:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            r15.add(r8)
            int r7 = r7 + 1
            goto L1ac
        L1f5:
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r14 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            w9.a r14 = r14.getMediaApiWithHTTPCache()
            r0.f3335a = r12
            r0.f3339e = r6
            java.lang.Object r11 = r14.Y(r11, r13, r0)
            if (r11 != r1) goto L206
        L205:
            return r1
        L206:
            return r11
        L207:
            return r12
    }
}
