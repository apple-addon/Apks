package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000bJ$\u0010\f\u001a\u00020\r2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\tH\u0002J$\u0010\u000f\u001a\u00020\r2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\tH\u0002J$\u0010\u0010\u001a\u00020\r2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\tH\u0002J$\u0010\u0011\u001a\u00020\r2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\tH\u0002J$\u0010\u0012\u001a\u00020\r2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\tH\u0002J\u001c\u0010\u0013\u001a\u00020\u00142\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000bH\u0002J\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000bH\u0002J\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000bH\u0002J$\u0010\u0018\u001a\u00020\r2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\tH\u0002J$\u0010\u0019\u001a\u00020\r2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\tH\u0002J$\u0010\u001a\u001a\u00020\r2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\tH\u0002J+\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0002\u0010\u001eJ+\u0010\u001f\u001a\u0004\u0018\u00010 2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0002\u0010!J&\u0010\"\u001a\u0004\u0018\u00010\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\u001d\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/apple/android/music/playback/model/StoreMediaItemRadioMapParser;", "", "<init>", "()V", "TAG", "", "RELEASE_DATE_FORMAT", "Ljava/text/DateFormat;", "deserializeFromMap", "Lcom/apple/android/music/playback/model/StoreMediaItem;", "dictionary", "", "parseAdamId", "", "result", "parseAlbumId", "parseExplicit", "parseArtistId", "parseMetadata", "parseKind", "", "parseArtwork", "parseReleaseDate", "Ljava/util/Date;", "parseOffers", "parseDuration", "parseLyricsFlag", "parseBoolean", "", "key", "(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Boolean;", "parseLong", "", "(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Long;", "parseString", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StoreMediaItemRadioMapParser {
    public static final int $stable = 0;
    public static final com.apple.android.music.playback.model.StoreMediaItemRadioMapParser INSTANCE = null;
    private static final java.text.DateFormat RELEASE_DATE_FORMAT = null;
    private static final java.lang.String TAG = null;

    static {
            com.apple.android.music.playback.model.StoreMediaItemRadioMapParser r0 = new com.apple.android.music.playback.model.StoreMediaItemRadioMapParser
            r0.<init>()
            com.apple.android.music.playback.model.StoreMediaItemRadioMapParser.INSTANCE = r0
            java.lang.String r0 = "StoreMediaItemRadioMapParser"
            com.apple.android.music.playback.model.StoreMediaItemRadioMapParser.TAG = r0
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
            java.lang.String r1 = "MMM dd, yyyy"
            java.util.Locale r2 = java.util.Locale.US
            r0.<init>(r1, r2)
            com.apple.android.music.playback.model.StoreMediaItemRadioMapParser.RELEASE_DATE_FORMAT = r0
            r0 = 8
            com.apple.android.music.playback.model.StoreMediaItemRadioMapParser.$stable = r0
            return
    }

    private StoreMediaItemRadioMapParser() {
            r0 = this;
            r0.<init>()
            return
    }

    private final void parseAdamId(java.util.Map<java.lang.String, ? extends java.lang.Object> r2, com.apple.android.music.playback.model.StoreMediaItem r3) {
            r1 = this;
            java.lang.String r0 = r3.f45707id
            if (r0 == 0) goto L5
            goto L1b
        L5:
            java.lang.String r0 = "adam-id"
            java.lang.Long r0 = r1.parseLong(r2, r0)
            if (r0 != 0) goto L13
            java.lang.String r0 = "id"
            java.lang.Long r0 = r1.parseLong(r2, r0)
        L13:
            if (r0 == 0) goto L1b
            java.lang.String r1 = r0.toString()
            r3.f45707id = r1
        L1b:
            return
    }

    private final void parseAlbumId(java.util.Map<java.lang.String, ? extends java.lang.Object> r2, com.apple.android.music.playback.model.StoreMediaItem r3) {
            r1 = this;
            java.lang.String r0 = r3.albumId
            if (r0 == 0) goto L5
            goto L13
        L5:
            java.lang.String r0 = "album-id"
            java.lang.Long r1 = r1.parseLong(r2, r0)
            if (r1 == 0) goto L13
            java.lang.String r1 = r1.toString()
            r3.albumId = r1
        L13:
            return
    }

    private final void parseArtistId(java.util.Map<java.lang.String, ? extends java.lang.Object> r2, com.apple.android.music.playback.model.StoreMediaItem r3) {
            r1 = this;
            java.lang.String r0 = "artistId"
            java.lang.Long r1 = r1.parseLong(r2, r0)
            if (r1 == 0) goto Le
            java.lang.String r1 = r1.toString()
            r3.artistId = r1
        Le:
            return
    }

    private final java.lang.String parseArtwork(java.util.Map<java.lang.String, ? extends java.lang.Object> r12) {
            r11 = this;
            java.lang.String r0 = "artwork"
            java.lang.Object r12 = r12.get(r0)
            r0 = 0
            if (r12 != 0) goto La
            return r0
        La:
            boolean r1 = r12 instanceof java.util.List
            java.lang.String r2 = "url"
            if (r1 == 0) goto L4a
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.Iterator r11 = r12.iterator()
            r3 = 0
            r12 = r0
            r5 = r3
        L1a:
            boolean r1 = r11.hasNext()
            if (r1 == 0) goto L49
            java.lang.Object r1 = r11.next()
            boolean r7 = r1 instanceof java.util.Map
            if (r7 == 0) goto L2b
            java.util.Map r1 = (java.util.Map) r1
            goto L2c
        L2b:
            r1 = r0
        L2c:
            if (r1 != 0) goto L2f
            goto L1a
        L2f:
            com.apple.android.music.playback.model.StoreMediaItemRadioMapParser r7 = com.apple.android.music.playback.model.StoreMediaItemRadioMapParser.INSTANCE     // Catch: java.lang.ClassCastException -> L1a
            java.lang.String r8 = "width"
            java.lang.Long r8 = r7.parseLong(r1, r8)     // Catch: java.lang.ClassCastException -> L1a
            if (r8 == 0) goto L3e
            long r8 = r8.longValue()     // Catch: java.lang.ClassCastException -> L1a
            goto L3f
        L3e:
            r8 = r3
        L3f:
            int r10 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r10 <= 0) goto L1a
            java.lang.String r12 = r7.parseString(r1, r2)     // Catch: java.lang.ClassCastException -> L47
        L47:
            r5 = r8
            goto L1a
        L49:
            return r12
        L4a:
            boolean r1 = r12 instanceof java.util.Map
            if (r1 == 0) goto L55
            java.util.Map r12 = (java.util.Map) r12
            java.lang.String r11 = r11.parseString(r12, r2)
            return r11
        L55:
            return r0
    }

    private final java.lang.Boolean parseBoolean(java.util.Map<java.lang.String, ? extends java.lang.Object> r1, java.lang.String r2) {
            r0 = this;
            java.lang.Object r0 = r1.get(r2)
            boolean r1 = r0 instanceof java.lang.Boolean
            if (r1 == 0) goto Lb
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            return r0
        Lb:
            r0 = 0
            return r0
    }

    private final void parseDuration(java.util.Map<java.lang.String, ? extends java.lang.Object> r3, com.apple.android.music.playback.model.StoreMediaItem r4) {
            r2 = this;
            java.lang.String r0 = "assets"
            java.lang.Object r3 = r3.get(r0)
            boolean r0 = r3 instanceof java.util.List
            r1 = 0
            if (r0 == 0) goto Le
            java.util.List r3 = (java.util.List) r3
            goto Lf
        Le:
            r3 = r1
        Lf:
            if (r3 != 0) goto L12
            goto L3c
        L12:
            r0 = r3
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L3c
            r0 = 0
            java.lang.Object r3 = r3.get(r0)
            boolean r0 = r3 instanceof java.util.Map
            if (r0 == 0) goto L27
            r1 = r3
            java.util.Map r1 = (java.util.Map) r1
        L27:
            if (r1 != 0) goto L2a
            goto L3c
        L2a:
            java.lang.String r3 = "duration"
            java.lang.Long r2 = r2.parseLong(r1, r3)
            if (r2 == 0) goto L3c
            long r2 = r2.longValue()
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r2 = r2 * r0
            r4.duration = r2
        L3c:
            return
    }

    private final void parseExplicit(java.util.Map<java.lang.String, ? extends java.lang.Object> r2, com.apple.android.music.playback.model.StoreMediaItem r3) {
            r1 = this;
            java.lang.String r0 = "is-explicit"
            java.lang.Boolean r1 = r1.parseBoolean(r2, r0)
            if (r1 == 0) goto L15
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L11
            r1 = 500(0x1f4, float:7.0E-43)
            goto L13
        L11:
            r1 = 100
        L13:
            r3.explicitContentRating = r1
        L15:
            return
    }

    private final int parseKind(java.util.Map<java.lang.String, ? extends java.lang.Object> r2) {
            r1 = this;
            java.lang.String r0 = "kind"
            java.lang.String r1 = r1.parseString(r2, r0)
            java.lang.String r2 = "Song"
            boolean r1 = r2.equals(r1)
            return r1
    }

    private final java.lang.Long parseLong(java.util.Map<java.lang.String, ? extends java.lang.Object> r1, java.lang.String r2) {
            r0 = this;
            java.lang.Object r0 = r1.get(r2)
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            boolean r2 = r0 instanceof java.lang.Number
            if (r2 == 0) goto L17
            java.lang.Number r0 = (java.lang.Number) r0
            long r0 = r0.longValue()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            return r0
        L17:
            boolean r2 = r0 instanceof java.lang.String
            if (r2 == 0) goto L22
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Long r0 = Gj.v.r(r0)
            return r0
        L22:
            return r1
    }

    private final void parseLyricsFlag(java.util.Map<java.lang.String, ? extends java.lang.Object> r2, com.apple.android.music.playback.model.StoreMediaItem r3) {
            r1 = this;
            java.lang.String r0 = "hasLyrics"
            java.lang.Boolean r1 = r1.parseBoolean(r2, r0)
            if (r1 == 0) goto Le
            boolean r1 = r1.booleanValue()
            r3.lyricsAvailable = r1
        Le:
            return
    }

    private final void parseMetadata(java.util.Map<java.lang.String, ? extends java.lang.Object> r4, com.apple.android.music.playback.model.StoreMediaItem r5) {
            r3 = this;
            r3.parseAdamId(r4, r5)
            r3.parseAlbumId(r4, r5)
            int r0 = r3.parseKind(r4)
            r5.type = r0
            java.lang.String r0 = "name"
            java.lang.String r0 = r3.parseString(r4, r0)
            r5.title = r0
            java.lang.String r0 = "collectionName"
            java.lang.String r0 = r3.parseString(r4, r0)
            r5.albumTitle = r0
            r3.parseArtistId(r4, r5)
            java.lang.String r0 = "artistName"
            java.lang.String r0 = r3.parseString(r4, r0)
            r5.artistName = r0
            java.lang.String r0 = "url"
            java.lang.String r0 = r3.parseString(r4, r0)
            r5.url = r0
            java.lang.String r0 = r3.parseArtwork(r4)
            r5.artworkUrl = r0
            java.util.Date r0 = r3.parseReleaseDate(r4)
            r5.releaseDate = r0
            java.lang.String r0 = "isVocalAttenuationAllowed"
            boolean r1 = r4.containsKey(r0)
            r2 = 0
            if (r1 == 0) goto L4f
            java.lang.Boolean r0 = r3.parseBoolean(r4, r0)
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            goto L50
        L4f:
            r0 = r2
        L50:
            r5.isVocalAttenuationAllowed = r0
            r3.parseOffers(r4, r5)
            r3.parseLyricsFlag(r4, r5)
            r5.artworkBgColor = r2
            return
    }

    private final void parseOffers(java.util.Map<java.lang.String, ? extends java.lang.Object> r5, com.apple.android.music.playback.model.StoreMediaItem r6) {
            r4 = this;
            java.lang.String r0 = "offers"
            java.lang.Object r5 = r5.get(r0)
            boolean r0 = r5 instanceof java.util.List
            r1 = 0
            if (r0 == 0) goto Le
            java.util.List r5 = (java.util.List) r5
            goto Lf
        Le:
            r5 = r1
        Lf:
            if (r5 != 0) goto L12
            goto L3f
        L12:
            java.util.Iterator r5 = r5.iterator()
        L16:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L3f
            java.lang.Object r0 = r5.next()
            boolean r2 = r0 instanceof java.util.Map
            if (r2 == 0) goto L27
            java.util.Map r0 = (java.util.Map) r0
            goto L28
        L27:
            r0 = r1
        L28:
            if (r0 != 0) goto L2b
            goto L16
        L2b:
            java.lang.String r2 = "type"
            java.lang.String r2 = r4.parseString(r0, r2)
            java.lang.String r3 = "subscription"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L16
            r5 = 1
            r6.available = r5
            r4.parseDuration(r0, r6)
        L3f:
            return
    }

    private final java.util.Date parseReleaseDate(java.util.Map<java.lang.String, ? extends java.lang.Object> r2) {
            r1 = this;
            java.lang.String r0 = "releaseDate"
            java.lang.String r1 = r1.parseString(r2, r0)
            r2 = 0
            if (r1 == 0) goto L17
            int r0 = r1.length()
            if (r0 != 0) goto L10
            goto L17
        L10:
            java.text.DateFormat r0 = com.apple.android.music.playback.model.StoreMediaItemRadioMapParser.RELEASE_DATE_FORMAT     // Catch: java.lang.Exception -> L17
            java.util.Date r1 = r0.parse(r1)     // Catch: java.lang.Exception -> L17
            return r1
        L17:
            return r2
    }

    private final java.lang.String parseString(java.util.Map<java.lang.String, ? extends java.lang.Object> r1, java.lang.String r2) {
            r0 = this;
            java.lang.Object r0 = r1.get(r2)
            if (r0 == 0) goto Lb
            java.lang.String r0 = r0.toString()
            return r0
        Lb:
            r0 = 0
            return r0
    }

    public final com.apple.android.music.playback.model.StoreMediaItem deserializeFromMap(java.util.Map<java.lang.String, ? extends java.lang.Object> r4) {
            r3 = this;
            java.lang.String r0 = "dictionary"
            kotlin.jvm.internal.l.g(r4, r0)
            r4.toString()
            com.apple.android.music.playback.model.StoreMediaItem r0 = new com.apple.android.music.playback.model.StoreMediaItem
            r0.<init>()
            r3.parseAdamId(r4, r0)
            r3.parseAlbumId(r4, r0)
            r3.parseExplicit(r4, r0)
            java.lang.String r1 = "metadata"
            boolean r2 = r4.containsKey(r1)
            if (r2 == 0) goto L34
            java.lang.Object r1 = r4.get(r1)
            boolean r2 = r1 instanceof java.util.Map
            if (r2 == 0) goto L30
            java.util.Map r1 = (java.util.Map) r1     // Catch: java.lang.ClassCastException -> L2c
            r3.parseMetadata(r1, r0)     // Catch: java.lang.ClassCastException -> L2c
            goto L37
        L2c:
            r3.parseMetadata(r4, r0)
            goto L37
        L30:
            r3.parseMetadata(r4, r0)
            goto L37
        L34:
            r3.parseMetadata(r4, r0)
        L37:
            com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()
            java.io.File r3 = com.apple.android.music.download.a.b(r3)
            java.lang.String r3 = r3.getAbsolutePath()
            r0.assetsRootDir = r3
            return r0
    }
}
