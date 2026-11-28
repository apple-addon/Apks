package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class StoreMediaItemRadioParser {
    private static final java.text.DateFormat RELEASE_DATE_FORMAT = null;

    static {
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
            java.lang.String r1 = "MMM dd, yyyy"
            java.util.Locale r2 = java.util.Locale.US
            r0.<init>(r1, r2)
            com.apple.android.music.playback.model.StoreMediaItemRadioParser.RELEASE_DATE_FORMAT = r0
            return
    }

    public StoreMediaItemRadioParser() {
            r0 = this;
            r0.<init>()
            return
    }

    public static com.apple.android.music.playback.model.StoreMediaItem deserializeFromDictionary(com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionary r3) {
            com.apple.android.music.playback.model.StoreMediaItem r0 = new com.apple.android.music.playback.model.StoreMediaItem
            r0.<init>()
            parseAdamId(r3, r0)
            parseAlbumId(r3, r0)
            parseExplicit(r3, r0)
            java.lang.String r1 = "metadata"
            boolean r2 = r3.containsKey(r1)
            if (r2 == 0) goto L26
            com.apple.android.mediaservices.javanative.common.CFTypes$CFDictionary r2 = new com.apple.android.mediaservices.javanative.common.CFTypes$CFDictionary
            org.bytedeco.javacpp.Pointer r3 = r3.get(r1)
            r2.<init>(r3)
            parseMetadata(r2, r0)
            r2.deallocate()
            goto L29
        L26:
            parseMetadata(r3, r0)
        L29:
            com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()
            java.io.File r3 = com.apple.android.music.download.a.b(r3)
            java.lang.String r3 = r3.getAbsolutePath()
            r0.assetsRootDir = r3
            return r0
    }

    private static void parseAdamId(com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionary r1, com.apple.android.music.playback.model.StoreMediaItem r2) {
            java.lang.String r0 = r2.f45707id
            if (r0 == 0) goto L5
            goto L1b
        L5:
            java.lang.String r0 = "adam-id"
            java.lang.Long r0 = parseLong(r1, r0)
            if (r0 != 0) goto L13
            java.lang.String r0 = "id"
            java.lang.Long r0 = parseLong(r1, r0)
        L13:
            if (r0 == 0) goto L1b
            java.lang.String r1 = r0.toString()
            r2.f45707id = r1
        L1b:
            return
    }

    private static void parseAlbumId(com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionary r1, com.apple.android.music.playback.model.StoreMediaItem r2) {
            java.lang.String r0 = r2.albumId
            if (r0 == 0) goto L5
            goto L13
        L5:
            java.lang.String r0 = "album-id"
            java.lang.Long r1 = parseLong(r1, r0)
            if (r1 == 0) goto L13
            java.lang.String r1 = r1.toString()
            r2.albumId = r1
        L13:
            return
    }

    private static void parseArtistId(com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionary r1, com.apple.android.music.playback.model.StoreMediaItem r2) {
            java.lang.String r0 = "artistId"
            java.lang.Long r1 = parseLong(r1, r0)
            if (r1 == 0) goto Le
            java.lang.String r1 = r1.toString()
            r2.artistId = r1
        Le:
            return
    }

    private static java.lang.String parseArtwork(com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionary r10) {
            java.lang.String r0 = "artwork"
            boolean r1 = r10.containsKey(r0)
            r2 = 0
            if (r1 == 0) goto L7a
            com.apple.android.mediaservices.javanative.common.CFTypes$CFType r1 = new com.apple.android.mediaservices.javanative.common.CFTypes$CFType
            org.bytedeco.javacpp.Pointer r3 = r10.get(r0)
            r1.<init>(r3)
            long r3 = com.apple.android.mediaservices.javanative.common.CFTypes.CFGetTypeID(r1)
            long r5 = com.apple.android.mediaservices.javanative.common.CFTypes.CFArrayGetTypeID()
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            java.lang.String r4 = "url"
            if (r3 != 0) goto L5a
            com.apple.android.mediaservices.javanative.common.CFTypes$CFArray r3 = new com.apple.android.mediaservices.javanative.common.CFTypes$CFArray
            org.bytedeco.javacpp.Pointer r10 = r10.get(r0)
            r3.<init>(r10)
            long r5 = r3.size()
            int r10 = (int) r5
            r0 = 0
        L2f:
            if (r0 >= r10) goto L56
            com.apple.android.mediaservices.javanative.common.CFTypes$CFDictionary r5 = new com.apple.android.mediaservices.javanative.common.CFTypes$CFDictionary
            com.apple.android.mediaservices.javanative.common.CFTypes$CFType r6 = r3.get(r0)
            r5.<init>(r6)
            java.lang.String r6 = "width"
            java.lang.Long r6 = parseLong(r5, r6)
            if (r6 == 0) goto L50
            long r6 = r6.longValue()
            r8 = 0
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 <= 0) goto L50
            java.lang.String r2 = parseString(r5, r4)
        L50:
            r5.deallocate()
            int r0 = r0 + 1
            goto L2f
        L56:
            r3.deallocate()
            goto L77
        L5a:
            long r5 = com.apple.android.mediaservices.javanative.common.CFTypes.CFGetTypeID(r1)
            long r7 = com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionaryGetTypeID()
            int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r3 != 0) goto L77
            com.apple.android.mediaservices.javanative.common.CFTypes$CFDictionary r2 = new com.apple.android.mediaservices.javanative.common.CFTypes$CFDictionary
            org.bytedeco.javacpp.Pointer r10 = r10.get(r0)
            r2.<init>(r10)
            java.lang.String r10 = parseString(r2, r4)
            r2.deallocate()
            r2 = r10
        L77:
            r1.deallocate()
        L7a:
            return r2
    }

    private static com.apple.android.music.playback.model.MediaAssetInfo parseAsset(com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionary r10, long r11, int r13) {
            java.lang.String r0 = "flavor"
            java.lang.String r6 = parseString(r10, r0)
            com.apple.android.music.playback.model.MediaAssetInfo r1 = new com.apple.android.music.playback.model.MediaAssetInfo
            r7 = 3
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r9 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.PROGRESSIVE_DOWNLOAD
            r4 = r11
            r2 = r11
            r8 = r13
            r1.<init>(r2, r4, r6, r7, r8, r9)
            java.lang.String r11 = "URL"
            java.lang.String r11 = parseString(r10, r11)
            r1.setDownloadUrl(r11)
            java.lang.String r11 = "downloadKey"
            java.lang.String r11 = parseString(r10, r11)
            r1.setDownloadKey(r11)
            java.lang.String r11 = "sinfs"
            boolean r12 = r10.containsKey(r11)
            if (r12 == 0) goto L76
            com.apple.android.mediaservices.javanative.common.CFTypes$CFArray r12 = new com.apple.android.mediaservices.javanative.common.CFTypes$CFArray
            org.bytedeco.javacpp.Pointer r10 = r10.get(r11)
            r12.<init>(r10)
            long r10 = r12.size()
            int r10 = (int) r10
            r11 = 0
        L3a:
            if (r11 >= r10) goto L73
            com.apple.android.mediaservices.javanative.common.CFTypes$CFDictionary r13 = new com.apple.android.mediaservices.javanative.common.CFTypes$CFDictionary
            com.apple.android.mediaservices.javanative.common.CFTypes$CFType r0 = r12.get(r11)
            r13.<init>(r0)
            java.lang.String r0 = "id"
            java.lang.Long r0 = parseLong(r13, r0)
            java.lang.String r2 = "dpInfo"
            byte[] r2 = parseData(r13, r2)
            java.lang.String r3 = "sinf1"
            byte[] r3 = parseData(r13, r3)
            java.lang.String r4 = "sinf2"
            byte[] r4 = parseData(r13, r4)
            if (r0 == 0) goto L6d
            int r5 = r0.intValue()
            r1.addDpInfo(r5, r2)
            int r0 = r0.intValue()
            r1.addSinf(r0, r3, r4)
        L6d:
            r13.deallocate()
            int r11 = r11 + 1
            goto L3a
        L73:
            r12.deallocate()
        L76:
            return r1
    }

    public static java.util.Map<java.lang.String, com.apple.android.music.playback.model.MediaAssetInfo> parseAssetInfo(com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionary r8, java.lang.String r9) {
            java.lang.String r0 = "asset-info"
            boolean r1 = r8.containsKey(r0)
            if (r1 == 0) goto L60
            com.apple.android.mediaservices.javanative.common.CFTypes$CFDictionary r1 = new com.apple.android.mediaservices.javanative.common.CFTypes$CFDictionary
            org.bytedeco.javacpp.Pointer r8 = r8.get(r0)
            r1.<init>(r8)
            int r8 = parseDrmType(r1)
            if (r8 != 0) goto L1d
            r1.deallocate()
            java.util.Map r8 = java.util.Collections.EMPTY_MAP
            return r8
        L1d:
            F.a r0 = new F.a
            r0.<init>()
            java.lang.String r2 = "assets"
            boolean r3 = r1.containsKey(r2)
            if (r3 == 0) goto L5c
            com.apple.android.mediaservices.javanative.common.CFTypes$CFArray r3 = new com.apple.android.mediaservices.javanative.common.CFTypes$CFArray
            org.bytedeco.javacpp.Pointer r2 = r1.get(r2)
            r3.<init>(r2)
            long r4 = r3.size()
            int r2 = (int) r4
            r4 = 0
        L39:
            if (r4 >= r2) goto L59
            com.apple.android.mediaservices.javanative.common.CFTypes$CFDictionary r5 = new com.apple.android.mediaservices.javanative.common.CFTypes$CFDictionary
            com.apple.android.mediaservices.javanative.common.CFTypes$CFType r6 = r3.get(r4)
            r5.<init>(r6)
            long r6 = java.lang.Long.parseLong(r9)
            com.apple.android.music.playback.model.MediaAssetInfo r6 = parseAsset(r5, r6, r8)
            r5.deallocate()
            java.lang.String r5 = r6.getFlavor()
            r0.put(r5, r6)
            int r4 = r4 + 1
            goto L39
        L59:
            r3.deallocate()
        L5c:
            r1.deallocate()
            return r0
        L60:
            java.util.Map r8 = java.util.Collections.EMPTY_MAP
            return r8
    }

    private static java.lang.Boolean parseBoolean(com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionary r1, java.lang.String r2) {
            boolean r0 = r1.containsKey(r2)
            if (r0 == 0) goto L1b
            com.apple.android.mediaservices.javanative.common.CFTypes$CFBoolean r0 = new com.apple.android.mediaservices.javanative.common.CFTypes$CFBoolean
            org.bytedeco.javacpp.Pointer r1 = r1.get(r2)
            r0.<init>(r1)
            boolean r1 = r0.booleanValue()
            r0.deallocate()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
        L1b:
            r1 = 0
            return r1
    }

    private static byte[] parseData(com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionary r1, java.lang.String r2) {
            boolean r0 = r1.containsKey(r2)
            if (r0 == 0) goto L19
            com.apple.android.mediaservices.javanative.common.CFTypes$CFData r0 = new com.apple.android.mediaservices.javanative.common.CFTypes$CFData
            org.bytedeco.javacpp.Pointer r1 = r1.get(r2)
            r0.<init>(r1)
            java.lang.Object r1 = r0.asJavaType()
            byte[] r1 = (byte[]) r1
            r0.deallocate()
            return r1
        L19:
            r1 = 0
            byte[] r1 = new byte[r1]
            return r1
    }

    private static int parseDrmType(com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionary r1) {
            java.lang.String r0 = "drm-type"
            java.lang.String r1 = parseString(r1, r0)
            java.lang.String r0 = "dpinfo"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L10
            r1 = 4
            return r1
        L10:
            java.lang.String r0 = "subscription"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L1a
            r1 = 3
            return r1
        L1a:
            r1 = 0
            return r1
    }

    private static void parseDuration(com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionary r6, com.apple.android.music.playback.model.StoreMediaItem r7) {
            java.lang.String r0 = "assets"
            boolean r1 = r6.containsKey(r0)
            if (r1 == 0) goto L39
            com.apple.android.mediaservices.javanative.common.CFTypes$CFArray r1 = new com.apple.android.mediaservices.javanative.common.CFTypes$CFArray
            org.bytedeco.javacpp.Pointer r6 = r6.get(r0)
            r1.<init>(r6)
            long r2 = r1.size()
            int r6 = (int) r2
            if (r6 <= 0) goto L36
            com.apple.android.mediaservices.javanative.common.CFTypes$CFDictionary r6 = new com.apple.android.mediaservices.javanative.common.CFTypes$CFDictionary
            r0 = 0
            com.apple.android.mediaservices.javanative.common.CFTypes$CFType r0 = r1.get(r0)
            r6.<init>(r0)
            java.lang.String r0 = "duration"
            java.lang.Long r0 = parseLong(r6, r0)
            if (r0 == 0) goto L33
            long r2 = r0.longValue()
            r4 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 * r4
            r7.duration = r2
        L33:
            r6.deallocate()
        L36:
            r1.deallocate()
        L39:
            return
    }

    private static void parseExplicit(com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionary r1, com.apple.android.music.playback.model.StoreMediaItem r2) {
            java.lang.String r0 = "is-explicit"
            java.lang.Boolean r1 = parseBoolean(r1, r0)
            if (r1 == 0) goto L15
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L11
            r1 = 500(0x1f4, float:7.0E-43)
            goto L13
        L11:
            r1 = 100
        L13:
            r2.explicitContentRating = r1
        L15:
            return
    }

    private static int parseKind(com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionary r1) {
            java.lang.String r0 = "kind"
            java.lang.String r1 = parseString(r1, r0)
            java.lang.String r0 = "Song"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L10
            r1 = 1
            return r1
        L10:
            r1 = 0
            return r1
    }

    private static java.lang.Long parseLong(com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionary r1, java.lang.String r2) {
            boolean r0 = r1.containsKey(r2)
            if (r0 == 0) goto L1b
            com.apple.android.mediaservices.javanative.common.CFTypes$CFNumber r0 = new com.apple.android.mediaservices.javanative.common.CFTypes$CFNumber
            org.bytedeco.javacpp.Pointer r1 = r1.get(r2)
            r0.<init>(r1)
            long r1 = r0.longValue()
            r0.deallocate()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            return r1
        L1b:
            r1 = 0
            return r1
    }

    private static void parseLyricsFlag(com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionary r1, com.apple.android.music.playback.model.StoreMediaItem r2) {
            java.lang.String r0 = "hasLyrics"
            java.lang.Boolean r1 = parseBoolean(r1, r0)
            if (r1 == 0) goto Le
            boolean r1 = r1.booleanValue()
            r2.lyricsAvailable = r1
        Le:
            return
    }

    private static void parseMetadata(com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionary r3, com.apple.android.music.playback.model.StoreMediaItem r4) {
            parseAdamId(r3, r4)
            parseAlbumId(r3, r4)
            int r0 = parseKind(r3)
            r4.type = r0
            java.lang.String r0 = "name"
            java.lang.String r0 = parseString(r3, r0)
            r4.title = r0
            java.lang.String r0 = "collectionName"
            java.lang.String r0 = parseString(r3, r0)
            r4.albumTitle = r0
            parseArtistId(r3, r4)
            java.lang.String r0 = "artistName"
            java.lang.String r0 = parseString(r3, r0)
            r4.artistName = r0
            java.lang.String r0 = "url"
            java.lang.String r0 = parseString(r3, r0)
            r4.url = r0
            java.lang.String r0 = parseArtwork(r3)
            r4.artworkUrl = r0
            java.util.Date r0 = parseReleaseDate(r3)
            r4.releaseDate = r0
            java.lang.String r0 = "isVocalAttenuationAllowed"
            boolean r1 = r3.containsKey(r0)
            r2 = 0
            if (r1 == 0) goto L51
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            java.lang.Boolean r0 = parseBoolean(r3, r0)
            boolean r0 = r1.equals(r0)
            r4.isVocalAttenuationAllowed = r0
            goto L53
        L51:
            r4.isVocalAttenuationAllowed = r2
        L53:
            parseOffers(r3, r4)
            parseLyricsFlag(r3, r4)
            r4.artworkBgColor = r2
            return
    }

    private static void parseOffers(com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionary r5, com.apple.android.music.playback.model.StoreMediaItem r6) {
            java.lang.String r0 = "offers"
            boolean r1 = r5.containsKey(r0)
            if (r1 == 0) goto L43
            com.apple.android.mediaservices.javanative.common.CFTypes$CFArray r1 = new com.apple.android.mediaservices.javanative.common.CFTypes$CFArray
            org.bytedeco.javacpp.Pointer r5 = r5.get(r0)
            r1.<init>(r5)
            long r2 = r1.size()
            int r5 = (int) r2
            r0 = 0
        L17:
            if (r0 >= r5) goto L40
            com.apple.android.mediaservices.javanative.common.CFTypes$CFDictionary r2 = new com.apple.android.mediaservices.javanative.common.CFTypes$CFDictionary
            com.apple.android.mediaservices.javanative.common.CFTypes$CFType r3 = r1.get(r0)
            r2.<init>(r3)
            java.lang.String r3 = "type"
            java.lang.String r3 = parseString(r2, r3)
            java.lang.String r4 = "subscription"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L3a
            r5 = 1
            r6.available = r5
            parseDuration(r2, r6)
            r2.deallocate()
            goto L40
        L3a:
            r2.deallocate()
            int r0 = r0 + 1
            goto L17
        L40:
            r1.deallocate()
        L43:
            return
    }

    private static java.util.Date parseReleaseDate(com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionary r2) {
            java.lang.String r0 = "releaseDate"
            java.lang.String r2 = parseString(r2, r0)
            r0 = 0
            if (r2 == 0) goto L17
            boolean r1 = r2.isEmpty()
            if (r1 == 0) goto L10
            goto L17
        L10:
            java.text.DateFormat r1 = com.apple.android.music.playback.model.StoreMediaItemRadioParser.RELEASE_DATE_FORMAT     // Catch: java.text.ParseException -> L17
            java.util.Date r2 = r1.parse(r2)     // Catch: java.text.ParseException -> L17
            return r2
        L17:
            return r0
    }

    private static java.lang.String parseString(com.apple.android.mediaservices.javanative.common.CFTypes.CFDictionary r1, java.lang.String r2) {
            boolean r0 = r1.containsKey(r2)
            if (r0 == 0) goto L17
            com.apple.android.mediaservices.javanative.common.CFTypes$CFString r0 = new com.apple.android.mediaservices.javanative.common.CFTypes$CFString
            org.bytedeco.javacpp.Pointer r1 = r1.get(r2)
            r0.<init>(r1)
            java.lang.String r1 = r0.toString()
            r0.deallocate()
            return r1
        L17:
            r1 = 0
            return r1
    }
}
