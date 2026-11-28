package N6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends N6.h {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f13148p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f13149q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final N6.f.b f13150r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f13151s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final M6.c f13152t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f13153u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f13154v;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends N6.h.a {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f13155m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f13156n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public N6.f.b f13157o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f13158p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public M6.c f13159q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f13160r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f13161s;

        public a() {
                r3 = this;
                r3.<init>()
                M6.c r0 = new M6.c
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                r0.<init>(r1)
                r3.f13159q = r0
                N6.g$c r0 = N6.g.c.MediaTypeSong
                int r0 = r0.a()
                N6.g$c r1 = N6.g.c.MediaTypeMusicVideo
                int r1 = r1.a()
                r0 = r0 | r1
                r3.f13155m = r0
                r0 = 0
                r3.f13156n = r0
                N6.f$b r1 = N6.f.b.CollectionTypeNone
                r3.f13157o = r1
                r3.f13158p = r0
                M6.c r1 = new M6.c
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                r1.<init>(r2)
                r3.f13159q = r1
                r3.f13160r = r0
                return
        }

        @Override // N6.h.a
        public final N6.g a() {
                r1 = this;
                N6.f r0 = new N6.f
                r0.<init>(r1)
                return r0
        }

        public final void b(N6.g.c r2) {
                r1 = this;
                java.lang.String r0 = "mediaType"
                kotlin.jvm.internal.l.g(r2, r0)
                int r0 = r1.f13155m
                int r2 = r2.a()
                r2 = r2 | r0
                r1.f13155m = r2
                return
        }

        public final void c(N6.g.c r2) {
                r1 = this;
                java.lang.String r0 = "mediaType"
                kotlin.jvm.internal.l.g(r2, r0)
                int r2 = r2.a()
                r1.f13155m = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<N6.f.b> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ N6.f.b[] $VALUES = null;
        public static final N6.f.b CollectionTypeAlbum = null;
        public static final N6.f.b CollectionTypeAlbumArtist = null;
        public static final N6.f.b CollectionTypeCompilation = null;
        public static final N6.f.b CollectionTypeNone = null;
        public static final N6.f.b CollectionTypePlaylist = null;
        public static final N6.f.b CollectionTypeSmartPlaylist = null;
        private final int collectionType;

        static {
                N6.f$b r0 = new N6.f$b
                java.lang.String r1 = "CollectionTypeNone"
                r2 = 0
                r0.<init>(r1, r2, r2)
                N6.f.b.CollectionTypeNone = r0
                N6.f$b r1 = new N6.f$b
                java.lang.String r2 = "CollectionTypeAlbum"
                r3 = 1
                r1.<init>(r2, r3, r3)
                N6.f.b.CollectionTypeAlbum = r1
                N6.f$b r2 = new N6.f$b
                java.lang.String r3 = "CollectionTypeCompilation"
                r4 = 2
                r2.<init>(r3, r4, r4)
                N6.f.b.CollectionTypeCompilation = r2
                N6.f$b r3 = new N6.f$b
                java.lang.String r4 = "CollectionTypeAlbumArtist"
                r5 = 3
                r6 = 4
                r3.<init>(r4, r5, r6)
                N6.f.b.CollectionTypeAlbumArtist = r3
                N6.f$b r4 = new N6.f$b
                java.lang.String r5 = "CollectionTypePlaylist"
                r7 = 8
                r4.<init>(r5, r6, r7)
                N6.f.b.CollectionTypePlaylist = r4
                N6.f$b r5 = new N6.f$b
                r6 = 16
                java.lang.String r7 = "CollectionTypeSmartPlaylist"
                r8 = 5
                r5.<init>(r7, r8, r6)
                N6.f.b.CollectionTypeSmartPlaylist = r5
                N6.f$b[] r0 = new N6.f.b[]{r0, r1, r2, r3, r4, r5}
                N6.f.b.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                N6.f.b.$ENTRIES = r0
                return
        }

        public b(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.collectionType = r3
                return
        }

        public static N6.f.b valueOf(java.lang.String r1) {
                java.lang.Class<N6.f$b> r0 = N6.f.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                N6.f$b r1 = (N6.f.b) r1
                return r1
        }

        public static N6.f.b[] values() {
                N6.f$b[] r0 = N6.f.b.$VALUES
                java.lang.Object r0 = r0.clone()
                N6.f$b[] r0 = (N6.f.b[]) r0
                return r0
        }

        public final int a() {
                r0 = this;
                int r0 = r0.collectionType
                return r0
        }
    }

    public f(N6.f.a r15) {
            r14 = this;
            java.lang.String r0 = "builder"
            kotlin.jvm.internal.l.g(r15, r0)
            N6.l r2 = r15.f13176a
            N6.j r3 = r15.f13177b
            N6.g$a r4 = r15.f13178c
            N6.g$b r5 = r15.f13179d
            N6.d r6 = r15.f13180e
            boolean r7 = r15.f13181f
            boolean r8 = r15.f13182g
            int r9 = r15.f13184i
            boolean r10 = r15.f13183h
            boolean r11 = r15.f13185j
            boolean r12 = r15.l
            boolean r13 = r15.f13186k
            r1 = r14
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            int r14 = r15.f13155m
            r1.f13148p = r14
            boolean r14 = r15.f13156n
            r1.f13149q = r14
            N6.f$b r14 = r15.f13157o
            r1.f13150r = r14
            boolean r14 = r15.f13158p
            r1.f13151s = r14
            M6.c r14 = r15.f13159q
            r1.f13152t = r14
            boolean r14 = r15.f13160r
            r1.f13153u = r14
            int r14 = r15.f13161s
            r1.f13154v = r14
            return
    }

    @Override // N6.h
    public final void finalize() throws java.lang.Throwable {
            r0 = this;
            return
    }

    @Override // N6.g
    public final com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr i() {
            r23 = this;
            r1 = r23
            com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector$ItemInfoVectorNative r2 = new com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector$ItemInfoVectorNative
            r2.<init>()
            M6.c r0 = r1.f13152t     // Catch: java.lang.Exception -> L27
            if (r0 == 0) goto L2b
            java.util.List<M6.d> r0 = r0.f12305a     // Catch: java.lang.Exception -> L27
            if (r0 == 0) goto L2b
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch: java.lang.Exception -> L27
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Exception -> L27
        L15:
            boolean r3 = r0.hasNext()     // Catch: java.lang.Exception -> L27
            if (r3 == 0) goto L2b
            java.lang.Object r3 = r0.next()     // Catch: java.lang.Exception -> L27
            M6.d r3 = (M6.d) r3     // Catch: java.lang.Exception -> L27
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r3 = r3.f12307a     // Catch: java.lang.Exception -> L27
            r2.pushBack(r3)     // Catch: java.lang.Exception -> L27
            goto L15
        L27:
            r0 = move-exception
            r0.toString()
        L2b:
            r2.size()
            N6.l r3 = r1.f13162a
            N6.g$a r5 = r1.f13164c
            N6.d r7 = r1.f13166e
            boolean r8 = r1.f13167f
            N6.f$b r0 = r1.f13150r
            int r10 = r0.a()
            boolean r0 = r1.l
            N6.j r4 = r1.f13163b
            N6.g$b r6 = r1.f13165d
            boolean r12 = r1.f13168g
            int r15 = r1.f13169h
            boolean r9 = r1.f13170i
            boolean r11 = r1.f13173m
            boolean r13 = r1.f13174n
            r17 = r2
            int r2 = r1.f13148p
            r16 = r9
            boolean r9 = r1.f13149q
            r21 = r11
            boolean r11 = r1.f13151s
            r22 = r13
            boolean r13 = r1.f13153u
            int r14 = r1.f13154v
            r19 = r0
            r18 = r13
            r20 = r14
            r13 = 0
            r14 = 0
            com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr r0 = com.apple.android.medialibrary.javanative.medialibrary.query.params.SVItemQueryParams.SVItemQueryParamsPtr.create(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            M6.d r2 = r1.f13172k
            if (r2 == 0) goto L79
            com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsNative r2 = r0.get()
            M6.d r1 = r1.f13172k
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r1 = r1.f12307a
            r2.setItemInfo(r1)
        L79:
            kotlin.jvm.internal.l.d(r0)
            return r0
    }
}
