package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class StoreMediaItemParser {
    private static final java.text.DateFormat RELEASE_DATE_FORMAT = null;

    static {
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
            java.lang.String r1 = "yyyy-MM-dd"
            java.util.Locale r2 = java.util.Locale.US
            r0.<init>(r1, r2)
            com.apple.android.music.playback.model.StoreMediaItemParser.RELEASE_DATE_FORMAT = r0
            return
    }

    public StoreMediaItemParser() {
            r0 = this;
            r0.<init>()
            return
    }

    public static com.apple.android.music.playback.model.StoreMediaItemContainer deserializeFromJson(android.util.JsonReader r12) throws java.io.IOException {
            android.util.JsonToken r0 = r12.peek()
            android.util.JsonToken r1 = android.util.JsonToken.BEGIN_OBJECT
            r2 = 0
            r3 = 0
            if (r0 == r1) goto L12
            com.apple.android.music.playback.model.StoreMediaItemContainer r12 = new com.apple.android.music.playback.model.StoreMediaItemContainer
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r12.<init>(r3, r2, r0)
            return r12
        L12:
            com.apple.android.music.playback.model.StoreMediaItem r0 = new com.apple.android.music.playback.model.StoreMediaItem
            r0.<init>()
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            java.util.Map r4 = java.util.Collections.EMPTY_MAP
            r12.beginObject()
            r5 = r3
        L1f:
            boolean r6 = r12.hasNext()
            if (r6 == 0) goto L1bf
            java.lang.String r6 = r12.nextName()
            java.lang.String r7 = "id"
            boolean r7 = r7.equals(r6)
            if (r7 == 0) goto L38
            java.lang.String r6 = nextString(r12)
            r0.f45707id = r6
            goto L1f
        L38:
            java.lang.String r7 = "kind"
            boolean r7 = r7.equals(r6)
            if (r7 == 0) goto L4f
            java.lang.String r5 = nextString(r12)
            int r6 = parseKind(r5)
            r0.type = r6
            int r5 = parseContainerKind(r5)
            goto L1f
        L4f:
            java.lang.String r7 = "name"
            boolean r7 = r7.equals(r6)
            if (r7 == 0) goto L5e
            java.lang.String r6 = nextString(r12)
            r0.title = r6
            goto L1f
        L5e:
            java.lang.String r7 = "collectionId"
            boolean r7 = r7.equals(r6)
            if (r7 == 0) goto L6d
            java.lang.String r6 = nextString(r12)
            r0.albumId = r6
            goto L1f
        L6d:
            java.lang.String r7 = "collectionName"
            boolean r7 = r7.equals(r6)
            if (r7 == 0) goto L7c
            java.lang.String r6 = nextString(r12)
            r0.albumTitle = r6
            goto L1f
        L7c:
            java.lang.String r7 = "artistId"
            boolean r7 = r7.equals(r6)
            if (r7 == 0) goto L8b
            java.lang.String r6 = nextString(r12)
            r0.artistId = r6
            goto L1f
        L8b:
            java.lang.String r7 = "artistName"
            boolean r7 = r7.equals(r6)
            if (r7 == 0) goto L9a
            java.lang.String r6 = nextString(r12)
            r0.artistName = r6
            goto L1f
        L9a:
            java.lang.String r7 = "url"
            boolean r7 = r7.equals(r6)
            if (r7 == 0) goto Laa
            java.lang.String r6 = nextString(r12)
            r0.url = r6
            goto L1f
        Laa:
            java.lang.String r7 = "artwork"
            boolean r7 = r7.equals(r6)
            if (r7 == 0) goto Lc2
            com.apple.android.music.playback.model.ArtworkParse r6 = parseArtwork(r12)
            if (r6 == 0) goto L1f
            java.lang.String r7 = r6.artworkURL
            r0.artworkUrl = r7
            int r6 = r6.artworkBGColor
            r0.artworkBgColor = r6
            goto L1f
        Lc2:
            java.lang.String r7 = "genreNames"
            boolean r7 = r7.equals(r6)
            if (r7 == 0) goto Ld2
            java.lang.String r6 = parseGenreNames(r12)
            r0.genreName = r6
            goto L1f
        Ld2:
            java.lang.String r7 = "genres"
            boolean r7 = r7.equals(r6)
            if (r7 == 0) goto Le2
            java.lang.String r6 = parseGenres(r12)
            r0.genreName = r6
            goto L1f
        Le2:
            java.lang.String r7 = "composer"
            boolean r7 = r7.equals(r6)
            if (r7 == 0) goto Lf2
            java.lang.String r6 = parseComposer(r12)
            r0.composerName = r6
            goto L1f
        Lf2:
            java.lang.String r7 = "offers"
            boolean r7 = r7.equals(r6)
            if (r7 == 0) goto Lff
            parseOffers(r12, r0)
            goto L1f
        Lff:
            java.lang.String r7 = "releaseDate"
            boolean r7 = r7.equals(r6)
            if (r7 == 0) goto L10f
            java.util.Date r6 = parseReleaseDate(r12)
            r0.releaseDate = r6
            goto L1f
        L10f:
            java.lang.String r7 = "trackNumber"
            boolean r7 = r7.equals(r6)
            if (r7 == 0) goto L11f
            int r6 = nextInt(r12, r3)
            r0.albumTrackNumber = r6
            goto L1f
        L11f:
            java.lang.String r7 = "trackCount"
            boolean r7 = r7.equals(r6)
            if (r7 == 0) goto L12f
            int r6 = nextInt(r12, r3)
            r0.albumTrackCount = r6
            goto L1f
        L12f:
            java.lang.String r7 = "discNumber"
            boolean r7 = r7.equals(r6)
            if (r7 == 0) goto L13f
            int r6 = nextInt(r12, r3)
            r0.albumDiscNumber = r6
            goto L1f
        L13f:
            java.lang.String r7 = "hasLyrics"
            boolean r7 = r7.equals(r6)
            if (r7 == 0) goto L14f
            boolean r6 = nextBoolean(r12, r3)
            r0.lyricsAvailable = r6
            goto L1f
        L14f:
            java.lang.String r7 = "contentRatingsBySystem"
            boolean r7 = r7.equals(r6)
            if (r7 == 0) goto L15f
            int r6 = parseContentRatings(r12)
            r0.explicitContentRating = r6
            goto L1f
        L15f:
            java.lang.String r7 = "duration"
            boolean r7 = r7.equals(r6)
            if (r7 == 0) goto L17e
            r6 = -1
            long r8 = nextLong(r12, r6)
            r10 = 0
            int r10 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r10 <= 0) goto L17a
            r6 = 1000(0x3e8, double:4.94E-321)
            long r8 = r8 * r6
            r0.duration = r8
            goto L1f
        L17a:
            r0.duration = r6
            goto L1f
        L17e:
            java.lang.String r7 = "childrenIds"
            boolean r7 = r7.equals(r6)
            if (r7 == 0) goto L18c
            java.util.List r1 = parseChildrenIds(r12)
            goto L1f
        L18c:
            java.lang.String r7 = "children"
            boolean r7 = r7.equals(r6)
            if (r7 == 0) goto L19a
            java.util.Map r4 = parseChildren(r12)
            goto L1f
        L19a:
            java.lang.String r7 = "shouldBookmarkPlayPosition"
            boolean r7 = r7.equals(r6)
            if (r7 == 0) goto L1aa
            boolean r6 = nextBoolean(r12, r3)
            r0.shouldBookmarkPlayPosition = r6
            goto L1f
        L1aa:
            java.lang.String r7 = "showComposer"
            boolean r6 = r7.equals(r6)
            if (r6 == 0) goto L1ba
            boolean r6 = nextBoolean(r12, r3)
            r0.shouldShowComposerAsArtist = r6
            goto L1f
        L1ba:
            r12.skipValue()
            goto L1f
        L1bf:
            r12.endObject()
            if (r5 != 0) goto L1ce
            com.apple.android.music.playback.model.StoreMediaItemContainer r12 = new com.apple.android.music.playback.model.StoreMediaItemContainer
            java.util.List r0 = java.util.Collections.singletonList(r0)
            r12.<init>(r3, r2, r0)
            return r12
        L1ce:
            java.util.ArrayList r12 = new java.util.ArrayList
            int r2 = r1.size()
            r12.<init>(r2)
            java.util.Iterator r1 = r1.iterator()
        L1db:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L210
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r2 = r4.get(r2)
            com.apple.android.music.playback.model.StoreMediaItem r2 = (com.apple.android.music.playback.model.StoreMediaItem) r2
            if (r2 == 0) goto L1db
            java.lang.String r3 = r2.artworkUrl
            if (r3 != 0) goto L1f7
            java.lang.String r3 = r0.artworkUrl
            r2.artworkUrl = r3
        L1f7:
            java.lang.String r3 = r0.artistName
            if (r3 == 0) goto L1fd
            r2.albumArtistName = r3
        L1fd:
            int r3 = r0.albumTrackCount
            if (r3 == 0) goto L203
            r2.albumTrackCount = r3
        L203:
            int r3 = r2.artworkBgColor
            r6 = -1
            if (r3 != r6) goto L20c
            int r3 = r0.artworkBgColor
            r2.artworkBgColor = r3
        L20c:
            r12.add(r2)
            goto L1db
        L210:
            com.apple.android.music.playback.model.StoreMediaItemContainer r1 = new com.apple.android.music.playback.model.StoreMediaItemContainer
            java.lang.String r0 = r0.f45707id
            r1.<init>(r5, r0, r12)
            return r1
    }

    private static boolean nextBoolean(android.util.JsonReader r2, boolean r3) throws java.io.IOException {
            android.util.JsonToken r0 = r2.peek()
            android.util.JsonToken r1 = android.util.JsonToken.NULL
            if (r0 != r1) goto Lc
            r2.nextNull()
            return r3
        Lc:
            boolean r2 = r2.nextBoolean()
            return r2
    }

    private static int nextInt(android.util.JsonReader r2, int r3) throws java.io.IOException {
            android.util.JsonToken r0 = r2.peek()
            android.util.JsonToken r1 = android.util.JsonToken.NULL
            if (r0 != r1) goto Lc
            r2.nextNull()
            return r3
        Lc:
            int r2 = r2.nextInt()
            return r2
    }

    private static long nextLong(android.util.JsonReader r2, long r3) throws java.io.IOException {
            android.util.JsonToken r0 = r2.peek()
            android.util.JsonToken r1 = android.util.JsonToken.NULL
            if (r0 != r1) goto Lc
            r2.nextNull()
            return r3
        Lc:
            long r2 = r2.nextLong()
            return r2
    }

    private static java.lang.String nextString(android.util.JsonReader r2) throws java.io.IOException {
            android.util.JsonToken r0 = r2.peek()
            android.util.JsonToken r1 = android.util.JsonToken.NULL
            if (r0 != r1) goto Ld
            r2.nextNull()
            r2 = 0
            return r2
        Ld:
            java.lang.String r2 = r2.nextString()
            return r2
    }

    private static int parseArtBGColor(java.lang.String r2) {
            if (r2 != 0) goto L4
            r2 = -1
            return r2
        L4:
            r0 = 0
            char r0 = r2.charAt(r0)
            r1 = 35
            if (r0 != r1) goto L12
            int r2 = com.google.android.exoplayer2.util.ColorParser.parseCssColor(r2)
            return r2
        L12:
            java.lang.String r0 = "#"
            java.lang.String r2 = r0.concat(r2)
            int r2 = com.google.android.exoplayer2.util.ColorParser.parseCssColor(r2)
            return r2
    }

    private static com.apple.android.music.playback.model.ArtworkParse parseArtwork(android.util.JsonReader r5) throws java.io.IOException {
            com.apple.android.music.playback.model.ArtworkParse r0 = new com.apple.android.music.playback.model.ArtworkParse
            r0.<init>()
            r1 = -1
            r0.artworkBGColor = r1
            android.util.JsonToken r1 = r5.peek()
            android.util.JsonToken r2 = android.util.JsonToken.NULL
            if (r1 != r2) goto L11
            return r0
        L11:
            r5.beginObject()
            r1 = 0
            r2 = r1
        L16:
            boolean r3 = r5.hasNext()
            if (r3 == 0) goto L3e
            java.lang.String r3 = r5.nextName()
            java.lang.String r4 = "url"
            boolean r4 = r4.equals(r3)
            if (r4 == 0) goto L2d
            java.lang.String r2 = nextString(r5)
            goto L16
        L2d:
            java.lang.String r4 = "bgColor"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L3a
            java.lang.String r1 = nextString(r5)
            goto L16
        L3a:
            r5.skipValue()
            goto L16
        L3e:
            r5.endObject()
            if (r1 == 0) goto L54
            boolean r5 = r1.isEmpty()
            if (r5 != 0) goto L54
            int r5 = parseArtBGColor(r1)     // Catch: java.lang.IllegalArgumentException -> L50
            r0.artworkBGColor = r5     // Catch: java.lang.IllegalArgumentException -> L50
            goto L54
        L50:
            r5 = move-exception
            r5.printStackTrace()
        L54:
            r0.artworkURL = r2
            return r0
    }

    private static java.util.Map<java.lang.String, com.apple.android.music.playback.model.StoreMediaItem> parseChildren(android.util.JsonReader r4) throws java.io.IOException {
            android.util.JsonToken r0 = r4.peek()
            android.util.JsonToken r1 = android.util.JsonToken.NULL
            if (r0 != r1) goto Lb
            java.util.Map r4 = java.util.Collections.EMPTY_MAP
            return r4
        Lb:
            F.a r0 = new F.a
            r0.<init>()
            r4.beginObject()
        L13:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L36
            java.lang.String r1 = r4.nextName()
            com.apple.android.music.playback.model.StoreMediaItemContainer r2 = deserializeFromJson(r4)
            java.util.List<com.apple.android.music.playback.model.StoreMediaItem> r3 = r2.items
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L13
            java.util.List<com.apple.android.music.playback.model.StoreMediaItem> r2 = r2.items
            r3 = 0
            java.lang.Object r2 = r2.get(r3)
            com.apple.android.music.playback.model.StoreMediaItem r2 = (com.apple.android.music.playback.model.StoreMediaItem) r2
            r0.put(r1, r2)
            goto L13
        L36:
            r4.endObject()
            return r0
    }

    private static java.util.List<java.lang.String> parseChildrenIds(android.util.JsonReader r3) throws java.io.IOException {
            android.util.JsonToken r0 = r3.peek()
            android.util.JsonToken r1 = android.util.JsonToken.NULL
            if (r0 != r1) goto Lb
            java.util.List r3 = java.util.Collections.EMPTY_LIST
            return r3
        Lb:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r3.beginArray()
        L13:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L29
            java.lang.String r1 = nextString(r3)
            if (r1 == 0) goto L13
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L13
            r0.add(r1)
            goto L13
        L29:
            r3.endArray()
            return r0
    }

    private static java.lang.String parseComposer(android.util.JsonReader r3) throws java.io.IOException {
            android.util.JsonToken r0 = r3.peek()
            android.util.JsonToken r1 = android.util.JsonToken.NULL
            r2 = 0
            if (r0 != r1) goto La
            return r2
        La:
            r3.beginObject()
        Ld:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L29
            java.lang.String r0 = r3.nextName()
            java.lang.String r1 = "name"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L25
            java.lang.String r0 = nextString(r3)
            r2 = r0
            goto Ld
        L25:
            r3.skipValue()
            goto Ld
        L29:
            r3.endObject()
            return r2
    }

    private static int parseContainerKind(java.lang.String r1) {
            java.lang.String r0 = "album"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto La
            r1 = 1
            return r1
        La:
            java.lang.String r0 = "playlist"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L14
            r1 = 2
            return r1
        L14:
            r1 = 0
            return r1
    }

    private static int parseContentRatings(android.util.JsonReader r4) throws java.io.IOException {
            r4.beginObject()
            r0 = 0
            r1 = r0
        L5:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L32
            r4.nextName()
            r4.beginObject()
        L11:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L2e
            java.lang.String r2 = r4.nextName()
            java.lang.String r3 = "value"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L2a
            if (r1 != 0) goto L2a
            int r1 = nextInt(r4, r0)
            goto L11
        L2a:
            r4.skipValue()
            goto L11
        L2e:
            r4.endObject()
            goto L5
        L32:
            r4.endObject()
            return r1
    }

    private static java.lang.String parseGenreNames(android.util.JsonReader r3) throws java.io.IOException {
            android.util.JsonToken r0 = r3.peek()
            android.util.JsonToken r1 = android.util.JsonToken.NULL
            r2 = 0
            if (r0 != r1) goto La
            return r2
        La:
            r3.beginArray()
        Ld:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L25
            if (r2 == 0) goto L20
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L1c
            goto L20
        L1c:
            r3.skipValue()
            goto Ld
        L20:
            java.lang.String r2 = nextString(r3)
            goto Ld
        L25:
            r3.endArray()
            return r2
    }

    private static java.lang.String parseGenres(android.util.JsonReader r3) throws java.io.IOException {
            android.util.JsonToken r0 = r3.peek()
            android.util.JsonToken r1 = android.util.JsonToken.NULL
            r2 = 0
            if (r0 != r1) goto La
            return r2
        La:
            r3.beginArray()
        Ld:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L3d
            r3.beginObject()
        L16:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L39
            java.lang.String r0 = r3.nextName()
            if (r2 == 0) goto L28
            boolean r1 = r2.isEmpty()
            if (r1 == 0) goto L35
        L28:
            java.lang.String r1 = "name"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L35
            java.lang.String r2 = nextString(r3)
            goto L16
        L35:
            r3.skipValue()
            goto L16
        L39:
            r3.endObject()
            goto Ld
        L3d:
            r3.endArray()
            return r2
    }

    private static int parseKind(java.lang.String r1) {
            java.lang.String r0 = "song"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto La
            r1 = 1
            return r1
        La:
            java.lang.String r0 = "musicVideo"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L14
            r1 = 2
            return r1
        L14:
            java.lang.String r0 = "movie"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L1e
            r1 = 3
            return r1
        L1e:
            java.lang.String r0 = "tvEpisode"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L28
            r1 = 4
            return r1
        L28:
            java.lang.String r0 = "uploadedAudio"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L32
            r1 = 5
            return r1
        L32:
            java.lang.String r0 = "uploadedVideo"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L3c
            r1 = 6
            return r1
        L3c:
            r1 = 0
            return r1
    }

    private static long parseOfferAssets(android.util.JsonReader r6) throws java.io.IOException {
            r6.beginArray()
            r0 = -1
            r2 = r0
        L6:
            boolean r4 = r6.hasNext()
            if (r4 == 0) goto L3b
            r6.beginObject()
        Lf:
            boolean r4 = r6.hasNext()
            if (r4 == 0) goto L37
            java.lang.String r4 = r6.nextName()
            java.lang.String r5 = "duration"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L33
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 != 0) goto L33
            long r2 = nextLong(r6, r0)
            r4 = 0
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 <= 0) goto Lf
            r4 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 * r4
            goto Lf
        L33:
            r6.skipValue()
            goto Lf
        L37:
            r6.endObject()
            goto L6
        L3b:
            r6.endArray()
            return r2
    }

    private static void parseOffers(android.util.JsonReader r5, com.apple.android.music.playback.model.StoreMediaItem r6) throws java.io.IOException {
            android.util.JsonToken r0 = r5.peek()
            android.util.JsonToken r1 = android.util.JsonToken.NULL
            if (r0 != r1) goto L9
            return
        L9:
            r5.beginArray()
        Lc:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L51
            r5.beginObject()
            r0 = 0
            r1 = -1
        L18:
            boolean r3 = r5.hasNext()
            if (r3 == 0) goto L40
            java.lang.String r3 = r5.nextName()
            java.lang.String r4 = "type"
            boolean r4 = r4.equals(r3)
            if (r4 == 0) goto L2f
            java.lang.String r0 = nextString(r5)
            goto L18
        L2f:
            java.lang.String r4 = "assets"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L3c
            long r1 = parseOfferAssets(r5)
            goto L18
        L3c:
            r5.skipValue()
            goto L18
        L40:
            r5.endObject()
            java.lang.String r3 = "subscription"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Lc
            r0 = 1
            r6.available = r0
            r6.duration = r1
            goto Lc
        L51:
            r5.endArray()
            return
    }

    private static java.util.Date parseReleaseDate(android.util.JsonReader r2) throws java.io.IOException {
            java.lang.String r2 = nextString(r2)
            r0 = 0
            if (r2 == 0) goto L15
            boolean r1 = r2.isEmpty()
            if (r1 == 0) goto Le
            goto L15
        Le:
            java.text.DateFormat r1 = com.apple.android.music.playback.model.StoreMediaItemParser.RELEASE_DATE_FORMAT     // Catch: java.text.ParseException -> L15
            java.util.Date r2 = r1.parse(r2)     // Catch: java.text.ParseException -> L15
            return r2
        L15:
            return r0
    }
}
