package C9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class G {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1988a = null;

        static {
                com.apple.android.medialibrary.library.MediaLibrary$e[] r0 = com.apple.android.medialibrary.library.MediaLibrary.e.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeAlbum     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeGenre     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeComposer     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeAlbumArtist     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeArtist     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeTrack     // Catch: java.lang.NoSuchFieldError -> L46
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L46
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L46
            L46:
                C9.G.a.f1988a = r0
                return
        }
    }

    public static final void a(com.apple.android.music.mediaapi.models.MediaEntity r6) {
            r0 = 0
            java.lang.Integer.toHexString(r0)
            java.util.Map r1 = r6.getRelationships()
            if (r1 == 0) goto L41
            java.lang.String r2 = "tracks"
            java.lang.Object r1 = r1.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
            if (r1 == 0) goto L41
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r1.getEntities()
            if (r1 == 0) goto L41
            int r2 = r1.length
            r3 = r0
        L1c:
            if (r0 >= r2) goto L40
            r4 = r1[r0]
            boolean r5 = r4.isAvailable()
            if (r5 == 0) goto L3d
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r4.getAttributes()
            if (r4 == 0) goto L3d
            java.lang.Integer r4 = r4.getAudioTraits()
            if (r4 == 0) goto L3d
            int r4 = r4.intValue()
            java.lang.Integer.toHexString(r4)
            java.lang.Integer.toHexString(r3)
            r3 = r3 | r4
        L3d:
            int r0 = r0 + 1
            goto L1c
        L40:
            r0 = r3
        L41:
            java.lang.Integer.toHexString(r0)
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r0 == r1) goto L56
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r6.getAttributes()
            if (r6 == 0) goto L56
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r6.setAudioTraits(r0)
        L56:
            return
    }

    public static final com.apple.android.music.mediaapi.repository.MediaApiResponse b(java.util.List<p319p9.a> r11) {
            java.lang.System.currentTimeMillis()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            r2 = 0
            if (r11 == 0) goto L6c
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.Iterator r11 = r11.iterator()
            r4 = r2
        L14:
            boolean r6 = r11.hasNext()
            if (r6 == 0) goto L6b
            java.lang.Object r6 = r11.next()
            p9.a r6 = (p319p9.a) r6
            java.lang.String r7 = "id"
            if (r6 == 0) goto L5a
            java.lang.String r8 = r6.f68163e
            if (r8 == 0) goto L5a
            kotlin.jvm.internal.H r9 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.mediaapi.models.MediaEntity> r10 = com.apple.android.music.mediaapi.models.MediaEntity.class
            vi.d r9 = r9.b(r10)
            java.lang.Object r8 = k(r8, r9)
            com.apple.android.music.mediaapi.models.MediaEntity r8 = (com.apple.android.music.mediaapi.models.MediaEntity) r8
            r6.f68163e = r1
            java.lang.Long r9 = r6.f68162d
            if (r9 == 0) goto L41
            long r9 = r9.longValue()
            goto L42
        L41:
            r9 = r2
        L42:
            long r4 = java.lang.Math.max(r4, r9)
            if (r8 == 0) goto L4b
            r0.add(r8)
        L4b:
            java.lang.String r8 = r6.f68159a
            if (r8 == 0) goto L56
            r6.a()
            e()
            goto L14
        L56:
            kotlin.jvm.internal.l.m(r7)
            throw r1
        L5a:
            if (r6 == 0) goto L65
            java.lang.String r8 = r6.f68159a
            if (r8 == 0) goto L61
            goto L65
        L61:
            kotlin.jvm.internal.l.m(r7)
            throw r1
        L65:
            if (r6 == 0) goto L14
            r6.a()
            goto L14
        L6b:
            r2 = r4
        L6c:
            boolean r11 = r0.isEmpty()
            if (r11 != 0) goto L8f
            com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = new com.apple.android.music.mediaapi.repository.MediaApiResponse
            r1.<init>()
            r11 = 0
            com.apple.android.music.mediaapi.models.MediaEntity[] r11 = new com.apple.android.music.mediaapi.models.MediaEntity[r11]
            java.lang.Object[] r11 = r0.toArray(r11)
            com.apple.android.music.mediaapi.models.MediaEntity[] r11 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r11
            r1.setData(r11)
            java.lang.Long r11 = java.lang.Long.valueOf(r2)
            r1.setExpiration(r11)
            java.lang.Boolean r11 = java.lang.Boolean.TRUE
            r1.setFromCache(r11)
        L8f:
            java.lang.System.currentTimeMillis()
            return r1
    }

    public static final com.apple.android.music.mediaapi.repository.MediaApiResponse c(com.apple.android.medialibrary.results.d r20, com.apple.android.music.mediaapi.repository.MediaApiPage r21) {
            r0 = r20
            com.apple.android.music.model.CollectionItemView r1 = r0.f37818f
            com.apple.android.music.mediaapi.models.MediaEntity r1 = C9.C1012e.i(r1)
            r2 = 1000(0x3e8, float:1.401E-42)
            long r2 = (long) r2
            long r4 = r0.f37820h
            long r4 = r4 * r2
            boolean r2 = r1 instanceof com.apple.android.music.mediaapi.models.LibraryPlaylist
            r3 = 0
            r6 = 0
            if (r2 == 0) goto L4b
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r1.getAttributes()
            int r7 = r0.f37821j
            if (r2 == 0) goto L23
            java.lang.Integer r8 = java.lang.Integer.valueOf(r7)
            r2.setPlaylistItemsDownloadedCount(r8)
        L23:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r1.getLibraryAttributes()
            boolean r8 = r2 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r8 == 0) goto L2e
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r2 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r2
            goto L2f
        L2e:
            r2 = r3
        L2f:
            if (r2 == 0) goto L4b
            boolean r8 = r2.isSmart()
            if (r8 == 0) goto L4b
            int r8 = r2.getItemCount()
            r1.getId()
            r2.isDownloaded()
            if (r8 <= 0) goto L4b
            if (r7 != r8) goto L47
            r7 = 1
            goto L48
        L47:
            r7 = r6
        L48:
            r2.setDownloaded(r7)
        L4b:
            boolean r2 = r1 instanceof com.apple.android.music.mediaapi.models.LibraryAlbum
            if (r2 == 0) goto L61
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r1.getLibraryAttributes()
            boolean r7 = r2 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r7 == 0) goto L5a
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r2 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r2
            goto L5b
        L5a:
            r2 = r3
        L5b:
            if (r2 == 0) goto L6e
            r2.setLibraryDurationInMillis(r4)
            goto L6e
        L61:
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r1.getAttributes()
            if (r2 == 0) goto L6e
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            r2.setDurationInMillis(r4)
        L6e:
            com.apple.android.music.mediaapi.models.MediaEntity[] r13 = q(r20, r21)
            int r0 = r13.length
            if (r0 != 0) goto L76
            goto Lc0
        L76:
            java.util.LinkedHashMap r14 = h(r13, r3)
            r0 = r13[r6]
            java.lang.String r0 = r0.getType()
            if (r0 == 0) goto L9b
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.SONGS
            java.lang.String r2 = r2.getType()
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto L9b
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.MUSIC_VIDEOS
            java.lang.String r2 = r2.getType()
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto L9b
            goto L9d
        L9b:
            java.lang.String r0 = "tracks"
        L9d:
            com.apple.android.music.mediaapi.models.internals.Relationship r7 = new com.apple.android.music.mediaapi.models.internals.Relationship
            r16 = 0
            r17 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r18 = 799(0x31f, float:1.12E-42)
            r19 = 0
            r15 = r21
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            kotlin.Pair r2 = new kotlin.Pair
            r2.<init>(r0, r7)
            java.util.Map r0 = p042bi.G.o(r2)
            r1.setRelationships(r0)
            a(r1)
        Lc0:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = new com.apple.android.music.mediaapi.repository.MediaApiResponse
            r0.<init>()
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = new com.apple.android.music.mediaapi.models.MediaEntity[]{r1}
            r0.setData(r1)
            r0.getData()
            return r0
    }

    public static final long d(com.apple.android.music.mediaapi.models.MediaEntity r11) {
            java.util.Map r11 = r11.getRelationships()
            r0 = 0
            if (r11 == 0) goto L47
            java.lang.String r2 = "tracks"
            java.lang.Object r11 = r11.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r11 = (com.apple.android.music.mediaapi.models.internals.Relationship) r11
            if (r11 == 0) goto L47
            com.apple.android.music.mediaapi.models.MediaEntity[] r11 = r11.getEntities()
            if (r11 == 0) goto L47
            int r2 = r11.length
            r3 = 0
            r5 = r0
            r4 = r3
        L1c:
            if (r3 >= r2) goto L46
            r7 = r11[r3]
            int r8 = r4 + 1
            com.apple.android.music.mediaapi.models.internals.Attributes r9 = r7.getAttributes()
            if (r9 == 0) goto L33
            java.lang.Long r9 = r9.getDurationInMillis()
            if (r9 == 0) goto L33
            long r9 = r9.longValue()
            goto L34
        L33:
            r9 = r0
        L34:
            long r5 = r5 + r9
            com.apple.android.music.mediaapi.models.internals.Attributes r7 = r7.getAttributes()
            if (r7 == 0) goto L42
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r7.setPositionInCatalogPlaylist(r4)
        L42:
            int r3 = r3 + 1
            r4 = r8
            goto L1c
        L46:
            return r5
        L47:
            return r0
    }

    public static final long e() {
            long r0 = java.lang.System.currentTimeMillis()
            r2 = 1000(0x3e8, float:1.401E-42)
            long r2 = (long) r2
            long r0 = r0 / r2
            return r0
    }

    public static final java.lang.String f() {
            java.util.Calendar r0 = java.util.Calendar.getInstance()
            java.util.TimeZone r0 = r0.getTimeZone()
            int r0 = r0.getRawOffset()
            long r0 = (long) r0
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.HOURS
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS
            long r0 = r2.convert(r0, r3)
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 < 0) goto L22
            java.lang.String r2 = "+"
            java.lang.String r0 = C3.J.b(r0, r2)
            return r0
        L22:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            return r0
    }

    public static final boolean g(com.apple.android.music.mediaapi.models.MediaEntity r7) {
            java.util.Map r7 = r7.getRelationships()
            r0 = 0
            if (r7 == 0) goto L65
            java.lang.String r1 = "tracks"
            java.lang.Object r7 = r7.get(r1)
            com.apple.android.music.mediaapi.models.internals.Relationship r7 = (com.apple.android.music.mediaapi.models.internals.Relationship) r7
            if (r7 == 0) goto L65
            com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r7.getEntities()
            if (r7 == 0) goto L65
            int r1 = r7.length
            r2 = r0
        L19:
            if (r2 >= r1) goto L65
            r3 = r7[r2]
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r3.getAttributes()
            if (r4 == 0) goto L4d
            java.util.Map r4 = r4.getExtendedAssetUrls()
            if (r4 == 0) goto L4d
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L31:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L4d
            java.lang.Object r5 = r4.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r6 = r5.getKey()
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r6 = (com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor) r6
            java.lang.Object r5 = r5.getValue()
            java.lang.String r5 = (java.lang.String) r5
            java.util.Objects.toString(r6)
            goto L31
        L4d:
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r3.getAttributes()
            if (r3 == 0) goto L62
            java.util.Map r3 = r3.getExtendedAssetUrls()
            if (r3 == 0) goto L62
            boolean r3 = r3.isEmpty()
            r4 = 1
            r3 = r3 ^ r4
            if (r3 != r4) goto L62
            return r4
        L62:
            int r2 = r2 + 1
            goto L19
        L65:
            return r0
    }

    public static final java.util.LinkedHashMap h(com.apple.android.music.mediaapi.models.MediaEntity[] r9, com.apple.android.music.collection.mediaapi.fragment.C3301m0 r10) {
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            if (r9 == 0) goto Lcd
            int r1 = r9.length
            if (r1 != 0) goto Lc
            goto Lcd
        Lc:
            r1 = 0
            if (r10 == 0) goto L2c
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            int r3 = r9.length
            r4 = r1
        L16:
            if (r4 >= r3) goto L30
            r5 = r9[r4]
            java.lang.Object r6 = r10.invoke(r5)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L29
            r2.add(r5)
        L29:
            int r4 = r4 + 1
            goto L16
        L2c:
            java.util.List r2 = p042bi.n.m0(r9)
        L30:
            r9 = r2
            java.util.Collection r9 = (java.util.Collection) r9
            int r9 = r9.size()
            r10 = r1
        L38:
            if (r10 >= r9) goto Lcd
            java.lang.Object r3 = r2.get(r10)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            boolean r4 = r3 instanceof com.apple.android.music.mediaapi.models.LibraryAlbum
            if (r4 == 0) goto L52
            r4 = r3
            com.apple.android.music.mediaapi.models.LibraryAlbum r4 = (com.apple.android.music.mediaapi.models.LibraryAlbum) r4
            java.lang.String r4 = r4.catalogId()
            if (r4 != 0) goto L56
            java.lang.String r4 = r3.getId()
            goto L56
        L52:
            java.lang.String r4 = r3.catalogId()
        L56:
            if (r4 == 0) goto L7e
            int r5 = r4.length()
            if (r5 != 0) goto L5f
            goto L7e
        L5f:
            java.lang.Object r5 = r0.get(r4)
            java.util.Set r5 = (java.util.Set) r5
            if (r5 == 0) goto L6f
            java.lang.Integer r4 = java.lang.Integer.valueOf(r10)
            r5.add(r4)
            goto L7e
        L6f:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r10)
            java.lang.Integer[] r5 = new java.lang.Integer[]{r5}
            java.util.Set r5 = p042bi.L.t(r5)
            r0.put(r4, r5)
        L7e:
            com.apple.android.music.mediaapi.models.internals.Meta r3 = r3.getMeta()
            if (r3 == 0) goto L89
            java.lang.String[] r3 = r3.getFormerIds()
            goto L8a
        L89:
            r3 = 0
        L8a:
            if (r3 == 0) goto Lc9
            int r4 = r3.length
            r5 = r1
        L8e:
            if (r5 >= r4) goto Lc9
            r6 = r3[r5]
            java.lang.Object r6 = r0.get(r6)
            java.util.Set r6 = (java.util.Set) r6
            if (r6 == 0) goto La2
            java.lang.Integer r7 = java.lang.Integer.valueOf(r10)
            r6.add(r7)
            goto Lc6
        La2:
            java.util.List r6 = p042bi.n.P(r3)
            java.util.Iterator r6 = r6.iterator()
        Laa:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto Lc6
            java.lang.Object r7 = r6.next()
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Integer r8 = java.lang.Integer.valueOf(r10)
            java.lang.Integer[] r8 = new java.lang.Integer[]{r8}
            java.util.Set r8 = p042bi.L.t(r8)
            r0.put(r7, r8)
            goto Laa
        Lc6:
            int r5 = r5 + 1
            goto L8e
        Lc9:
            int r10 = r10 + 1
            goto L38
        Lcd:
            return r0
    }

    public static final boolean i(java.lang.String r1) {
            if (r1 == 0) goto L1d
            int r0 = r1.length()
            if (r0 != 0) goto L9
            goto L1d
        L9:
            if (r1 == 0) goto L1d
            boolean r0 = Gj.A.Q(r1)
            if (r0 == 0) goto L12
            goto L1d
        L12:
            java.lang.String r0 = "0"
            boolean r1 = kotlin.jvm.internal.l.c(r1, r0)
            if (r1 == 0) goto L1b
            goto L1d
        L1b:
            r1 = 0
            return r1
        L1d:
            r1 = 1
            return r1
    }

    public static final boolean j(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            java.lang.String r0 = "entity"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = r1 instanceof com.apple.android.music.mediaapi.models.LibraryAlbum
            if (r0 != 0) goto L10
            boolean r1 = r1 instanceof com.apple.android.music.mediaapi.models.LibraryPlaylist
            if (r1 == 0) goto Le
            goto L10
        Le:
            r1 = 0
            return r1
        L10:
            r1 = 1
            return r1
    }

    public static final <T> T k(java.lang.String r2, p445vi.d<T> r3) {
            java.lang.String r0 = "jsonString"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "classOfT"
            kotlin.jvm.internal.l.g(r3, r0)
            int r0 = r2.length()     // Catch: java.lang.Exception -> L40 java.io.IOException -> L45
            if (r0 != 0) goto L11
            goto L49
        L11:
            java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Exception -> L40 java.io.IOException -> L45
            java.lang.String r1 = "UTF_8"
            kotlin.jvm.internal.l.f(r0, r1)     // Catch: java.lang.Exception -> L40 java.io.IOException -> L45
            java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream     // Catch: java.lang.Exception -> L40 java.io.IOException -> L45
            byte[] r2 = r2.getBytes(r0)     // Catch: java.lang.Exception -> L40 java.io.IOException -> L45
            java.lang.String r0 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r2, r0)     // Catch: java.lang.Exception -> L40 java.io.IOException -> L45
            r1.<init>(r2)     // Catch: java.lang.Exception -> L40 java.io.IOException -> L45
            java.lang.String r2 = "<this>"
            kotlin.jvm.internal.l.g(r3, r2)     // Catch: java.lang.Exception -> L40 java.io.IOException -> L45
            bk.c r2 = Eg.b.g(r3)     // Catch: java.lang.Exception -> L40 java.io.IOException -> L45
            if (r2 == 0) goto L3b
            gk.r r3 = p474x9.a2.f83369a     // Catch: java.lang.Exception -> L40 java.io.IOException -> L45
            java.lang.Object r2 = Fd.d.e(r3, r2, r1)     // Catch: java.lang.Exception -> L40 java.io.IOException -> L45
            r1.close()     // Catch: java.lang.Exception -> L40 java.io.IOException -> L45
            return r2
        L3b:
            fk.C4956a0.c(r3)     // Catch: java.lang.Exception -> L40 java.io.IOException -> L45
            r2 = 0
            throw r2     // Catch: java.lang.Exception -> L40 java.io.IOException -> L45
        L40:
            r2 = move-exception
            r2.toString()
            goto L49
        L45:
            r2 = move-exception
            r2.toString()
        L49:
            r2 = 0
            return r2
    }

    public static final java.util.Map<java.lang.String, java.lang.String> l() {
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.String r1 = "omit[resource]"
            java.lang.String r2 = "autos"
            r0.<init>(r1, r2)
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r2 = "relate[playlists]"
            java.lang.String r3 = "curator"
            r1.<init>(r2, r3)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r0, r1}
            java.util.Map r0 = p042bi.H.s(r0)
            return r0
    }

    public static final void m(com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r12) {
            bi.y r0 = p042bi.y.f36259a
            r1 = 0
            if (r12 == 0) goto La
            java.util.List r2 = r12.getData()
            goto Lb
        La:
            r2 = r1
        Lb:
            java.util.Collection r2 = (java.util.Collection) r2
            if (r2 == 0) goto L88
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L17
            goto L88
        L17:
            r0 = 0
            if (r12 == 0) goto L2b
            java.util.List r2 = r12.getData()
            if (r2 == 0) goto L2b
            java.util.Collection r2 = (java.util.Collection) r2
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = new com.apple.android.music.mediaapi.models.MediaEntity[r0]
            java.lang.Object[] r2 = r2.toArray(r3)
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r2
            goto L2c
        L2b:
            r2 = r1
        L2c:
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            if (r2 == 0) goto L87
            int r4 = r2.length
            if (r4 != 0) goto L37
            goto L87
        L37:
            int r4 = r2.length
            r5 = r0
        L39:
            if (r5 >= r4) goto L87
            r6 = r2[r5]
            java.lang.String r7 = r6.getId()
            if (r7 == 0) goto L51
            int r8 = r7.length()
            if (r8 != 0) goto L4a
            goto L51
        L4a:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r5)
            r3.put(r7, r8)
        L51:
            com.apple.android.music.mediaapi.models.internals.Meta r6 = r6.getMeta()
            if (r6 == 0) goto L5c
            java.lang.String[] r6 = r6.getFormerIds()
            goto L5d
        L5c:
            r6 = r1
        L5d:
            if (r6 == 0) goto L84
            int r7 = r6.length
            r8 = r0
        L61:
            if (r8 >= r7) goto L84
            r9 = r6[r8]
            java.util.List r9 = p042bi.n.P(r6)
            java.util.Iterator r9 = r9.iterator()
        L6d:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L81
            java.lang.Object r10 = r9.next()
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Integer r11 = java.lang.Integer.valueOf(r5)
            r3.put(r10, r11)
            goto L6d
        L81:
            int r8 = r8 + 1
            goto L61
        L84:
            int r5 = r5 + 1
            goto L39
        L87:
            r0 = r3
        L88:
            if (r12 == 0) goto L8d
            r12.setIdsToIndex(r0)
        L8d:
            return
    }

    public static final void n(com.apple.android.music.mediaapi.repository.MediaApiResponse r2) {
            java.lang.String r0 = "mediaApiResponse"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r2.getData()
            r1 = 0
            java.util.LinkedHashMap r0 = h(r0, r1)
            r2.setIdsToIndex(r0)
            return
    }

    public static final com.apple.android.music.mediaapi.repository.MediaApiResponse o(com.apple.android.medialibrary.results.l r1, boolean r2, com.apple.android.music.mediaapi.repository.MediaApiPage r3) {
            java.lang.String r0 = "queryResults"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = r1 instanceof com.apple.android.medialibrary.results.d     // Catch: java.lang.Exception -> L28
            if (r0 == 0) goto L16
            r0 = r1
            com.apple.android.medialibrary.results.d r0 = (com.apple.android.medialibrary.results.d) r0     // Catch: java.lang.Exception -> L28
            com.apple.android.music.mediaapi.repository.MediaApiResponse r3 = c(r0, r3)     // Catch: java.lang.Exception -> L28
            if (r2 == 0) goto L15
            r3.setSvQueryResults(r1)     // Catch: java.lang.Exception -> L28
        L15:
            return r3
        L16:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = new com.apple.android.music.mediaapi.repository.MediaApiResponse     // Catch: java.lang.Exception -> L28
            r0.<init>()     // Catch: java.lang.Exception -> L28
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = q(r1, r3)     // Catch: java.lang.Exception -> L28
            r0.setData(r3)     // Catch: java.lang.Exception -> L28
            if (r2 == 0) goto L27
            r0.setSvQueryResults(r1)     // Catch: java.lang.Exception -> L28
        L27:
            return r0
        L28:
            r1 = move-exception
            r1.toString()
            r1 = 0
            return r1
    }

    public static /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiResponse p(com.apple.android.medialibrary.results.l r1, boolean r2, com.apple.android.music.mediaapi.repository.MediaApiPage r3, int r4) {
            r0 = r4 & 2
            if (r0 == 0) goto L5
            r2 = 0
        L5:
            r4 = r4 & 4
            if (r4 == 0) goto La
            r3 = 0
        La:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = o(r1, r2, r3)
            return r1
    }

    public static final com.apple.android.music.mediaapi.models.MediaEntity[] q(com.apple.android.medialibrary.results.l r4, com.apple.android.music.mediaapi.repository.MediaApiPage r5) {
            java.lang.String r0 = "queryResults"
            kotlin.jvm.internal.l.g(r4, r0)
            int r0 = r4.getItemCount()
            r1 = 0
            if (r5 == 0) goto L11
            int r2 = r5.getOffset()
            goto L12
        L11:
            r2 = r1
        L12:
            if (r5 == 0) goto L19
            int r5 = r5.getLimit()
            goto L1b
        L19:
            r5 = 100
        L1b:
            if (r2 < r0) goto L20
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = new com.apple.android.music.mediaapi.models.MediaEntity[r1]
            return r4
        L20:
            int r0 = r0 - r2
            if (r0 >= r5) goto L24
            r5 = r0
        L24:
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = new com.apple.android.music.mediaapi.models.MediaEntity[r5]
        L26:
            if (r1 >= r5) goto L37
            int r3 = r1 + r2
            com.apple.android.music.model.CollectionItemView r3 = r4.getItemAtIndex(r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = C9.C1012e.i(r3)
            r0[r1] = r3
            int r1 = r1 + 1
            goto L26
        L37:
            return r0
    }

    public static final com.apple.android.music.mediaapi.repository.MediaApiResponse r(java.util.List<p319p9.b> r12) {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            r2 = 0
            if (r12 == 0) goto Lce
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.Iterator r12 = r12.iterator()
            r4 = r2
        L11:
            boolean r6 = r12.hasNext()
            if (r6 == 0) goto Lcd
            java.lang.Object r6 = r12.next()
            p9.b r6 = (p319p9.b) r6
            if (r6 == 0) goto L7b
            kotlin.jvm.internal.F r7 = new kotlin.jvm.internal.F
            r7.<init>()
            java.lang.String r8 = r6.f68174i     // Catch: java.io.IOException -> L3f
            if (r8 == 0) goto L4f
            java.lang.Class<com.apple.android.music.mediaapi.models.MediaEntity> r9 = com.apple.android.music.mediaapi.models.MediaEntity.class
            kotlin.jvm.internal.H r10 = kotlin.jvm.internal.G.f62970a     // Catch: java.io.IOException -> L3f
            vi.d r9 = r10.b(r9)     // Catch: java.io.IOException -> L3f
            java.lang.Object r8 = k(r8, r9)     // Catch: java.io.IOException -> L3f
            r9 = r8
            com.apple.android.music.mediaapi.models.MediaEntity r9 = (com.apple.android.music.mediaapi.models.MediaEntity) r9     // Catch: java.io.IOException -> L3f
            boolean r10 = r9 instanceof com.apple.android.music.mediaapi.models.Recommendation     // Catch: java.io.IOException -> L3f
            if (r10 == 0) goto L41
            r10 = r9
            com.apple.android.music.mediaapi.models.Recommendation r10 = (com.apple.android.music.mediaapi.models.Recommendation) r10     // Catch: java.io.IOException -> L3f
            goto L42
        L3f:
            r8 = move-exception
            goto L73
        L41:
            r10 = r1
        L42:
            if (r10 == 0) goto L4d
            com.apple.android.music.mediaapi.models.Recommendation r9 = (com.apple.android.music.mediaapi.models.Recommendation) r9     // Catch: java.io.IOException -> L3f
            java.lang.Long r9 = r9.getExpiration()     // Catch: java.io.IOException -> L3f
            r10.setExpiration(r9)     // Catch: java.io.IOException -> L3f
        L4d:
            r7.f62969a = r8     // Catch: java.io.IOException -> L3f
        L4f:
            T r8 = r7.f62969a     // Catch: java.io.IOException -> L3f
            if (r8 == 0) goto L76
            java.lang.String r9 = r6.f68173h     // Catch: java.io.IOException -> L3f
            if (r9 == 0) goto L76
            boolean r10 = r8 instanceof com.apple.android.music.mediaapi.models.Recommendation     // Catch: java.io.IOException -> L3f
            if (r10 == 0) goto L5e
            com.apple.android.music.mediaapi.models.Recommendation r8 = (com.apple.android.music.mediaapi.models.Recommendation) r8     // Catch: java.io.IOException -> L3f
            goto L5f
        L5e:
            r8 = r1
        L5f:
            if (r8 == 0) goto L76
            java.lang.Class<com.apple.android.music.mediaapi.models.internals.Meta> r10 = com.apple.android.music.mediaapi.models.internals.Meta.class
            kotlin.jvm.internal.H r11 = kotlin.jvm.internal.G.f62970a     // Catch: java.io.IOException -> L3f
            vi.d r10 = r11.b(r10)     // Catch: java.io.IOException -> L3f
            java.lang.Object r9 = k(r9, r10)     // Catch: java.io.IOException -> L3f
            com.apple.android.music.mediaapi.models.internals.Meta r9 = (com.apple.android.music.mediaapi.models.internals.Meta) r9     // Catch: java.io.IOException -> L3f
            r8.setParentMeta(r9)     // Catch: java.io.IOException -> L3f
            goto L76
        L73:
            r8.toString()
        L76:
            T r7 = r7.f62969a
            com.apple.android.music.mediaapi.models.MediaEntity r7 = (com.apple.android.music.mediaapi.models.MediaEntity) r7
            goto L7c
        L7b:
            r7 = r1
        L7c:
            if (r6 == 0) goto L80
            r6.f68174i = r1
        L80:
            java.lang.String r8 = "id"
            if (r7 == 0) goto Lb4
            java.lang.Long r9 = r6.f68172g
            if (r9 == 0) goto L8d
            long r9 = r9.longValue()
            goto L8e
        L8d:
            r9 = r2
        L8e:
            long r4 = java.lang.Math.max(r4, r9)
            r0.add(r7)
            java.lang.String r6 = r6.f68166a
            if (r6 == 0) goto Lb0
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r7.getAttributes()
            if (r6 == 0) goto La8
            com.apple.android.music.mediaapi.models.internals.Title r6 = r6.getTitle()
            if (r6 == 0) goto La8
            r6.getStringForDisplay()
        La8:
            e()
            e()
            goto L11
        Lb0:
            kotlin.jvm.internal.l.m(r8)
            throw r1
        Lb4:
            if (r6 == 0) goto Lbf
            java.lang.String r7 = r6.f68166a
            if (r7 == 0) goto Lbb
            goto Lbf
        Lbb:
            kotlin.jvm.internal.l.m(r8)
            throw r1
        Lbf:
            if (r6 == 0) goto L11
            java.lang.String r6 = r6.f68167b
            if (r6 == 0) goto Lc7
            goto L11
        Lc7:
            java.lang.String r12 = "type"
            kotlin.jvm.internal.l.m(r12)
            throw r1
        Lcd:
            r2 = r4
        Lce:
            boolean r12 = r0.isEmpty()
            if (r12 != 0) goto L107
            com.apple.android.music.mediaapi.repository.MediaApiResponse r12 = new com.apple.android.music.mediaapi.repository.MediaApiResponse
            r12.<init>()
            r4 = 0
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = new com.apple.android.music.mediaapi.models.MediaEntity[r4]
            java.lang.Object[] r5 = r0.toArray(r5)
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r5
            r12.setData(r5)
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r12.setExpiration(r2)
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r12.setFromCache(r2)
            java.lang.Object r0 = r0.get(r4)
            boolean r2 = r0 instanceof com.apple.android.music.mediaapi.models.Recommendation
            if (r2 == 0) goto Lfc
            com.apple.android.music.mediaapi.models.Recommendation r0 = (com.apple.android.music.mediaapi.models.Recommendation) r0
            goto Lfd
        Lfc:
            r0 = r1
        Lfd:
            if (r0 == 0) goto L103
            com.apple.android.music.mediaapi.models.internals.Meta r1 = r0.getParentMeta()
        L103:
            r12.setMeta(r1)
            r1 = r12
        L107:
            return r1
    }

    public static java.util.ArrayList s(com.apple.android.music.mediaapi.repository.MediaApiResponse r11) {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            if (r11 == 0) goto Lc
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r11.getData()
            goto Ld
        Lc:
            r1 = 0
        Ld:
            if (r1 != 0) goto L10
            goto L75
        L10:
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r11.getData()
            kotlin.jvm.internal.l.d(r1)
            int r2 = r1.length
            r3 = 0
            r4 = r3
        L1a:
            if (r4 >= r2) goto L75
            r5 = r1[r4]
            java.lang.String r6 = r5.getId()
            if (r6 == 0) goto L6f
            java.lang.String r6 = r5.getType()
            if (r6 == 0) goto L6f
            p9.a r6 = new p9.a
            r6.<init>()
            java.lang.String r7 = r5.getId()
            kotlin.jvm.internal.l.d(r7)
            r6.f68159a = r7
            java.lang.String r7 = r5.getType()
            kotlin.jvm.internal.l.d(r7)
            r6.f68160b = r7
            java.lang.Long r7 = r11.getExpiration()
            if (r7 == 0) goto L4c
            long r7 = r7.longValue()
            goto L4e
        L4c:
            r7 = 60
        L4e:
            long r9 = e()
            long r9 = r9 + r7
            java.lang.Long r7 = java.lang.Long.valueOf(r9)
            r6.f68162d = r7
            java.lang.String r5 = p474x9.a2.d(r5)
            r6.f68163e = r5
            int r5 = r5.length()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r6.f68164f = r5
            r6.f68161c = r3
            r0.add(r6)
            goto L72
        L6f:
            r5.toString()
        L72:
            int r4 = r4 + 1
            goto L1a
        L75:
            return r0
    }

    public static final M6.d t(com.apple.android.music.mediaapi.models.MediaEntity r7) {
            r0 = 0
            if (r7 != 0) goto L4
            return r0
        L4:
            java.lang.String r1 = r7.getType()
            if (r1 != 0) goto Lc
            java.lang.String r1 = ""
        Lc:
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.SONGS
            java.lang.String r2 = r2.getType()
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto La6
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.LIBRARY_SONGS
            java.lang.String r2 = r2.getType()
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto La6
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.MUSIC_VIDEOS
            java.lang.String r2 = r2.getType()
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto La6
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.MOVIES
            java.lang.String r2 = r2.getType()
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L3e
            goto La6
        L3e:
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.ALBUMS
            java.lang.String r2 = r2.getType()
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto La3
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.LIBRARY_ALBUM
            java.lang.String r2 = r2.getType()
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L57
            goto La3
        L57:
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.PLAYLISTS
            java.lang.String r2 = r2.getType()
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto La0
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.LIBRARY_PLAYLISTS
            java.lang.String r2 = r2.getType()
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L70
            goto La0
        L70:
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.ARTISTS
            java.lang.String r2 = r2.getType()
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L7f
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeAlbumArtist
            goto La8
        L7f:
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.GENRES
            java.lang.String r2 = r2.getType()
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L8e
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeGenre
            goto La8
        L8e:
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.TVSHOWS
            java.lang.String r2 = r2.getType()
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L9d
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeArtist
            goto La8
        L9d:
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeUnknown
            goto La8
        La0:
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
            goto La8
        La3:
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeAlbum
            goto La8
        La6:
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeTrack
        La8:
            com.apple.android.medialibrary.library.MediaLibrary$e r2 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeUnknown
            if (r1 != r2) goto Lad
            return r0
        Lad:
            java.lang.Long r2 = r7.getPersistentId()
            if (r2 == 0) goto Lcc
            r3 = 0
            long r5 = r2.longValue()
            int r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r3 == 0) goto Lcc
            java.util.Objects.toString(r1)
            M6.d$b r7 = M6.d.b.ID_TYPE_PID
            long r2 = r2.longValue()
            M6.d r0 = new M6.d
            r0.<init>(r1, r7, r2)
            return r0
        Lcc:
            java.lang.String r2 = r7.getId()
            if (r2 == 0) goto L107
            int r3 = r2.length()
            if (r3 != 0) goto Ld9
            goto L107
        Ld9:
            java.lang.Long r3 = Gj.v.r(r2)
            if (r3 != 0) goto Le1
            r3 = 1
            goto Le2
        Le1:
            r3 = 0
        Le2:
            boolean r4 = r7 instanceof com.apple.android.music.mediaapi.models.LibraryAlbum
            if (r4 != 0) goto Lfc
            boolean r4 = r7 instanceof com.apple.android.music.mediaapi.models.Album
            if (r4 == 0) goto Led
            if (r3 == 0) goto Led
            goto Lfc
        Led:
            boolean r3 = r7 instanceof com.apple.android.music.mediaapi.models.LibraryPlaylist
            if (r3 == 0) goto L107
            java.util.Objects.toString(r1)
            M6.d$b r7 = M6.d.b.ID_TYPE_UNIVERSAL_CLOUD_ID
            M6.d r0 = new M6.d
            r0.<init>(r1, r7, r2)
            return r0
        Lfc:
            java.util.Objects.toString(r1)
            M6.d$b r7 = M6.d.b.ID_TYPE_STORE_CLOUD_ID
            M6.d r0 = new M6.d
            r0.<init>(r1, r7, r2)
            return r0
        L107:
            java.lang.String r2 = r7.catalogId()
            if (r2 == 0) goto L148
            int r3 = r2.length()
            if (r3 != 0) goto L114
            goto L148
        L114:
            com.apple.android.medialibrary.library.MediaLibrary$e r7 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
            if (r1 != r7) goto L123
            java.util.Objects.toString(r1)
            M6.d r0 = new M6.d
            M6.d$b r1 = M6.d.b.ID_TYPE_STORE_CLOUD_ID
            r0.<init>(r7, r1, r2)
            return r0
        L123:
            java.util.Objects.toString(r1)
            M6.d$b r7 = M6.d.b.ID_TYPE_SUBSCRIPTION_STORE_ID
            com.apple.android.medialibrary.library.MediaLibrary$e r0 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeAlbumArtist
            if (r1 == r0) goto L130
            com.apple.android.medialibrary.library.MediaLibrary$e r0 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeArtist
            if (r1 != r0) goto L132
        L130:
            M6.d$b r7 = M6.d.b.ID_TYPE_STORE_ID
        L132:
            java.lang.Long r0 = Gj.v.r(r2)
            if (r0 == 0) goto L142
            long r2 = r0.longValue()
            M6.d r0 = new M6.d
            r0.<init>(r1, r7, r2)
            return r0
        L142:
            M6.d r0 = new M6.d
            r0.<init>(r1, r7, r2)
            return r0
        L148:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r7.getLibraryAttributes()
            if (r2 == 0) goto L153
            java.lang.String r2 = r2.getCloudId()
            goto L154
        L153:
            r2 = r0
        L154:
            if (r2 == 0) goto L16b
            int r3 = r2.length()
            if (r3 <= 0) goto L16b
            java.util.Objects.toString(r1)
            M6.d$b r7 = M6.d.b.ID_TYPE_STORE_CLOUD_ID
            long r2 = java.lang.Long.parseLong(r2)
            M6.d r0 = new M6.d
            r0.<init>(r1, r7, r2)
            return r0
        L16b:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r7 = r7.getLibraryAttributes()
            if (r7 == 0) goto L176
            java.lang.String r7 = r7.getUniversalCloudId()
            goto L177
        L176:
            r7 = r0
        L177:
            if (r7 == 0) goto L187
            int r2 = r7.length()
            if (r2 <= 0) goto L187
            java.util.Objects.toString(r1)
            M6.d r7 = M6.d.b(r1, r7)
            return r7
        L187:
            java.util.Objects.toString(r1)
            return r0
    }

    public static final java.util.ArrayList u(com.apple.android.music.mediaapi.models.MediaEntity r9) {
            r0 = 0
            if (r9 == 0) goto L6b
            M6.d r1 = t(r9)
            M6.d[] r1 = new M6.d[]{r1}
            java.util.ArrayList r1 = p042bi.o.v(r1)
            com.apple.android.music.mediaapi.models.internals.Meta r2 = r9.getMeta()
            java.lang.String r3 = ""
            if (r2 == 0) goto L40
            java.lang.String[] r2 = r2.getFormerIds()
            if (r2 == 0) goto L40
            int r4 = r2.length
            r5 = 0
        L1f:
            if (r5 >= r4) goto L40
            r6 = r2[r5]
            if (r6 == 0) goto L33
            com.apple.android.music.mediaapi.models.MediaEntityFactory$Companion r7 = com.apple.android.music.mediaapi.models.MediaEntityFactory.Companion
            java.lang.String r8 = r9.getType()
            if (r8 != 0) goto L2e
            r8 = r3
        L2e:
            com.apple.android.music.mediaapi.models.MediaEntity r6 = r7.createEntity(r8, r6)
            goto L34
        L33:
            r6 = r0
        L34:
            M6.d r6 = t(r6)
            if (r6 == 0) goto L3d
            r1.add(r6)
        L3d:
            int r5 = r5 + 1
            goto L1f
        L40:
            com.apple.android.music.mediaapi.models.internals.Meta r2 = r9.getMeta()
            if (r2 == 0) goto L4a
            java.lang.String r0 = r2.getRedeliveryId()
        L4a:
            if (r0 == 0) goto L6a
            int r2 = r0.length()
            if (r2 != 0) goto L53
            goto L6a
        L53:
            com.apple.android.music.mediaapi.models.MediaEntityFactory$Companion r2 = com.apple.android.music.mediaapi.models.MediaEntityFactory.Companion
            java.lang.String r9 = r9.getType()
            if (r9 != 0) goto L5c
            goto L5d
        L5c:
            r3 = r9
        L5d:
            com.apple.android.music.mediaapi.models.MediaEntity r9 = r2.createEntity(r3, r0)
            M6.d r9 = t(r9)
            if (r9 == 0) goto L6a
            r1.add(r9)
        L6a:
            return r1
        L6b:
            return r0
    }

    public static final java.util.ArrayList v(com.apple.android.music.mediaapi.models.MediaEntity[] r5) {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            if (r5 == 0) goto L3c
            int r1 = r5.length
            r2 = 0
        L9:
            if (r2 >= r1) goto L3c
            r3 = r5[r2]
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r3.getLibraryAttributes()
            if (r4 != 0) goto L39
            java.util.ArrayList r4 = u(r3)
            if (r4 == 0) goto L1e
            java.util.ArrayList r4 = p042bi.v.O0(r4)
            goto L1f
        L1e:
            r4 = 0
        L1f:
            r3.getTitle()
            r3.getId()
            if (r4 == 0) goto L2a
            r4.size()
        L2a:
            java.util.Objects.toString(r4)
            if (r4 == 0) goto L39
            boolean r3 = r4.isEmpty()
            if (r3 == 0) goto L36
            goto L39
        L36:
            r0.addAll(r4)
        L39:
            int r2 = r2 + 1
            goto L9
        L3c:
            return r0
    }
}
