package com.apple.android.music.playback.player.cache.hls;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 D2\u00020\u0001:\u0001DB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\f\u001a\u00020\u000bJ\u0006\u0010\b\u001a\u00020\u000bJ\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0014J0\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u0010H\u0007J&\u0010\u001c\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u0010J.\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\tJ\u000e\u0010\u001f\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000eJ\u000e\u0010!\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010\"\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u000eJ\u0016\u0010$\u001a\u00020%2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u000eJ\u0010\u0010&\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010'\u001a\u00020\t2\u0006\u0010(\u001a\u00020\u000eH\u0002J2\u0010)\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u00102\u0016\u0010*\u001a\u0012\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020-0+j\u0002`.2\u0006\u0010/\u001a\u000200H\u0002J2\u00101\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u00102\u0016\u0010*\u001a\u0012\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020-0+j\u0002`.2\u0006\u0010/\u001a\u000200H\u0002J2\u00102\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u00102\u0016\u0010*\u001a\u0012\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020-0+j\u0002`.2\u0006\u0010/\u001a\u000200H\u0002J$\u00103\u001a\u0016\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020-\u0018\u00010+j\u0004\u0018\u0001`.2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0012\u00104\u001a\u0004\u0018\u0001052\u0006\u00106\u001a\u00020,H\u0002J\"\u00107\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001009082\u0006\u0010:\u001a\u00020\u000eH\u0002J4\u0010;\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001009082\u0018\u0010<\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100908H\u0002J$\u0010=\u001a\u00020\u000b2\u0006\u0010:\u001a\u00020\u000e2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001009H\u0002J\u0012\u0010?\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u001e\u0010@\u001a\u0004\u0018\u00010\u000e2\b\u0010A\u001a\u0004\u0018\u00010\u000e2\b\u0010B\u001a\u0004\u0018\u00010\u0012H\u0002J\u001a\u0010C\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006E"}, d2 = {"Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetCache;", "", "playerContext", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "<init>", "(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V", "listener", "Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;", "cancelScanAsset", "", "setListener", "", "scanAssets", "getAssetFile", "Ljava/io/File;", "playbackStoreId", "", "fileName", "", "getAssetData", "Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;", "setAssetData", "assetData", "cacheChunk", "buffer", "", "byteStart", "byteEnd", "isChunkCached", "setChunkCached", "reset", "evict", "file", "hasFullyCachedAsset", "isFullyCached", "assetFile", "getAssetAudioQuality", "Lcom/apple/android/music/playback/model/AudioQuality;", "getAssetName", "removeIfCorruptedAssetInfo", "folder", "getPlaylistManifest", "playlistVariants", "", "Landroid/net/Uri;", "Lcom/apple/android/music/playback/player/HlsFormat;", "Lcom/apple/android/music/playback/player/HlsMasterPlaylistVariant;", "preferredVariant", "", "getPlaylistManifestPrioritizeCache", "getPlaylistManifestPreferred", "getPlaylist", "getPlaylistData", "Lcom/apple/android/music/playback/player/HlsPlaylistData;", "playlistVariantUri", "getByteRangesFromInfo", "", "Lkotlin/Pair;", "infoFile", "sortAndMergeByteRange", "byteRanges", "saveByteRanges", "byteRange", "getHlsCacheDir", "getDir", "rootDir", "childDir", "getFile", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaHlsAssetCache {
    public static final com.apple.android.music.playback.player.cache.hls.MediaHlsAssetCache.Companion Companion = null;
    private static final java.lang.String TAG = "MediaHlsAssetCache";
    private volatile boolean cancelScanAsset;
    private com.apple.android.music.playback.player.cache.MediaAssetCacheManager.Listener listener;
    private final com.apple.android.music.playback.player.MediaPlayerContext playerContext;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetCache$Companion;", "", "<init>", "()V", "TAG", "", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            com.apple.android.music.playback.player.cache.hls.MediaHlsAssetCache$Companion r0 = new com.apple.android.music.playback.player.cache.hls.MediaHlsAssetCache$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.player.cache.hls.MediaHlsAssetCache.Companion = r0
            return
    }

    public MediaHlsAssetCache(com.apple.android.music.playback.player.MediaPlayerContext r2) {
            r1 = this;
            java.lang.String r0 = "playerContext"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.playerContext = r2
            return
    }

    public static /* synthetic */ boolean a(java.io.File r0, java.lang.String r1) {
            boolean r0 = scanAssets$lambda$4$lambda$2(r0, r1)
            return r0
    }

    public static /* synthetic */ boolean b(java.io.File r0, java.lang.String r1) {
            boolean r0 = evict$lambda$14$lambda$12(r0, r1)
            return r0
    }

    public static /* synthetic */ boolean c(java.io.File r0) {
            boolean r0 = scanAssets$lambda$4$lambda$1(r0)
            return r0
    }

    public static /* synthetic */ java.lang.Comparable d(kotlin.Pair r0) {
            java.lang.Comparable r0 = sortAndMergeByteRange$lambda$34(r0)
            return r0
    }

    public static /* synthetic */ int e(java.io.File r0, java.io.File r1) {
            int r0 = scanAssets$lambda$4$lambda$3(r0, r1)
            return r0
    }

    private static final boolean evict$lambda$14$lambda$12(java.io.File r1, java.lang.String r2) {
            kotlin.jvm.internal.l.d(r2)
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = "ROOT"
            kotlin.jvm.internal.l.f(r1, r0)
            java.lang.String r1 = r2.toLowerCase(r1)
            java.lang.String r2 = "toLowerCase(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r2 = 0
            java.lang.String r0 = ".mp4"
            boolean r1 = Gj.w.x(r1, r0, r2)
            return r1
    }

    private static final boolean evict$lambda$16$lambda$15(java.io.File r1, java.lang.String r2) {
            com.apple.android.music.playback.player.cache.MediaAssetCacheUtil$Companion r1 = com.apple.android.music.playback.player.cache.MediaAssetCacheUtil.Companion
            kotlin.jvm.internal.l.d(r2)
            boolean r0 = r1.isInfoFile(r2)
            if (r0 != 0) goto L13
            boolean r1 = r1.isHlsManifestFile(r2)
            if (r1 != 0) goto L13
            r1 = 1
            return r1
        L13:
            r1 = 0
            return r1
    }

    public static /* synthetic */ boolean f(java.io.File r0, java.lang.String r1) {
            boolean r0 = evict$lambda$16$lambda$15(r0, r1)
            return r0
    }

    public static /* synthetic */ java.lang.Comparable g(kotlin.Pair r0) {
            java.lang.Comparable r0 = sortAndMergeByteRange$lambda$35(r0)
            return r0
    }

    private final java.util.List<kotlin.Pair<java.lang.Long, java.lang.Long>> getByteRangesFromInfo(java.io.File r11) {
            r10 = this;
            boolean r0 = r11.exists()
            if (r0 == 0) goto L107
            long r0 = r11.length()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L12
            goto L107
        L12:
            java.nio.charset.Charset r0 = Gj.C1150b.f5517b
            java.lang.String r1 = "charset"
            kotlin.jvm.internal.l.g(r0, r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.io.BufferedReader r2 = new java.io.BufferedReader
            java.io.InputStreamReader r3 = new java.io.InputStreamReader
            java.io.FileInputStream r4 = new java.io.FileInputStream
            r4.<init>(r11)
            r3.<init>(r4, r0)
            r2.<init>(r3)
            li.e r0 = new li.e     // Catch: java.lang.Throwable -> L53
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L53
            Fj.i r0 = Fj.p.u(r0)     // Catch: java.lang.Throwable -> L53
            Fj.a r0 = (Fj.a) r0     // Catch: java.lang.Throwable -> L53
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L53
        L3c:
            boolean r3 = r0.hasNext()     // Catch: java.lang.Throwable -> L53
            if (r3 == 0) goto L57
            java.lang.Object r3 = r0.next()     // Catch: java.lang.Throwable -> L53
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L53
            java.lang.String r4 = "it"
            kotlin.jvm.internal.l.g(r3, r4)     // Catch: java.lang.Throwable -> L53
            r1.add(r3)     // Catch: java.lang.Throwable -> L53
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L53
            goto L3c
        L53:
            r0 = move-exception
            r10 = r0
            goto L100
        L57:
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L53
            r2.close()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r1 = r1.iterator()
        L65:
            boolean r2 = r1.hasNext()
            java.lang.String r3 = ":"
            if (r2 == 0) goto La6
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r4 = 6
            java.util.List r2 = Gj.A.a0(r2, r3, r4)
            int r3 = r2.size()
            r4 = 2
            if (r3 != r4) goto L65
            r3 = 0
            java.lang.Object r3 = r2.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Long r3 = Gj.v.r(r3)
            r4 = 1
            java.lang.Object r2 = r2.get(r4)
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Long r2 = Gj.v.r(r2)
            if (r3 == 0) goto L65
            if (r2 == 0) goto L65
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r3, r2)
            r0.add(r4)
            goto L65
        La6:
            r0.toString()
            java.util.List r10 = r10.sortAndMergeByteRange(r0)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r0 = r10
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r1 = r0.iterator()
        Lb9:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Le3
            java.lang.Object r2 = r1.next()
            kotlin.Pair r2 = (kotlin.Pair) r2
            java.lang.Object r5 = r2.getFirst()
            java.lang.Object r2 = r2.getSecond()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r5)
            r6.append(r3)
            r6.append(r2)
            java.lang.String r2 = r6.toString()
            r4.add(r2)
            goto Lb9
        Le3:
            java.util.Objects.toString(r10)
            java.lang.String r5 = java.lang.System.lineSeparator()
            java.lang.String r10 = "lineSeparator(...)"
            kotlin.jvm.internal.l.f(r5, r10)
            r7 = 0
            r8 = 0
            r6 = 0
            r9 = 62
            java.lang.String r10 = p042bi.v.j0(r4, r5, r6, r7, r8, r9)
            li.d.l(r11, r10)
            java.util.List r10 = p042bi.v.M0(r0)
            return r10
        L100:
            throw r10     // Catch: java.lang.Throwable -> L101
        L101:
            r0 = move-exception
            r11 = r0
            Bd.c.g(r2, r10)
            throw r11
        L107:
            bi.x r10 = p042bi.x.f36258a
            return r10
    }

    private final java.io.File getDir(java.io.File r2, java.lang.String r3) {
            r1 = this;
            r1 = 0
            if (r2 == 0) goto L19
            if (r3 != 0) goto L6
            goto L19
        L6:
            java.io.File r0 = new java.io.File
            r0.<init>(r2, r3)
            boolean r2 = r0.exists()
            if (r2 == 0) goto L12
            goto L18
        L12:
            boolean r2 = r0.mkdirs()
            if (r2 == 0) goto L19
        L18:
            return r0
        L19:
            return r1
    }

    private final java.io.File getFile(long r1, java.lang.String r3) {
            r0 = this;
            java.io.File r0 = r0.getHlsCacheDir(r1)
            if (r0 != 0) goto L8
            r0 = 0
            return r0
        L8:
            java.io.File r1 = new java.io.File
            r1.<init>(r0, r3)
            return r1
    }

    private final java.io.File getHlsCacheDir(long r5) {
            r4 = this;
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r4.playerContext
            java.io.File r0 = r0.getAssetCacheDirectory()
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r2 = "ROOT"
            kotlin.jvm.internal.l.f(r1, r2)
            java.lang.String r2 = "HLS"
            java.lang.String r1 = r2.toLowerCase(r1)
            java.lang.String r2 = "toLowerCase(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            java.lang.String r2 = java.io.File.separator
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r1)
            r3.append(r2)
            r3.append(r5)
            java.lang.String r5 = r3.toString()
            java.io.File r4 = r4.getDir(r0, r5)
            return r4
    }

    private final java.util.Map<android.net.Uri, com.apple.android.music.playback.player.HlsFormat> getPlaylist(long r3) {
            r2 = this;
            com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData r0 = r2.getAssetData(r3)
            boolean r1 = r0.isValid()
            if (r1 != 0) goto Lb
            goto L20
        Lb:
            java.lang.String r0 = r0.getManifest()
            android.net.Uri r0 = android.net.Uri.parse(r0)
            java.lang.String r0 = r0.getLastPathSegment()
            if (r0 != 0) goto L1a
            goto L20
        L1a:
            java.io.File r2 = r2.getFile(r3, r0)
            if (r2 != 0) goto L22
        L20:
            r2 = 0
            return r2
        L22:
            com.apple.android.music.playback.player.ExoPlayerHlsParser$Companion r3 = com.apple.android.music.playback.player.ExoPlayerHlsParser.Companion
            android.net.Uri r4 = android.net.Uri.fromFile(r2)
            java.lang.String r0 = "fromFile(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            java.nio.charset.Charset r0 = Gj.C1150b.f5517b
            java.lang.String r2 = li.d.j(r2, r0)
            java.util.Map r2 = r3.getVariantsFromHlsMasterPlaylist(r4, r2)
            return r2
    }

    private final com.apple.android.music.playback.player.HlsPlaylistData getPlaylistData(android.net.Uri r3) {
            r2 = this;
            java.lang.String r2 = r3.getPath()
            if (r2 != 0) goto L7
            goto L12
        L7:
            java.io.File r0 = new java.io.File
            r0.<init>(r2)
            boolean r0 = r0.exists()
            if (r0 != 0) goto L14
        L12:
            r2 = 0
            return r2
        L14:
            com.apple.android.music.playback.player.ExoPlayerHlsParser$Companion r0 = com.apple.android.music.playback.player.ExoPlayerHlsParser.Companion
            java.io.File r1 = new java.io.File
            r1.<init>(r2)
            java.nio.charset.Charset r2 = Gj.C1150b.f5517b
            java.lang.String r2 = li.d.j(r1, r2)
            com.apple.android.music.playback.player.HlsPlaylistData r2 = r0.getPlaylistFromHlsPlaylist(r3, r2)
            return r2
    }

    private final java.lang.String getPlaylistManifest(long r3, java.util.Map<android.net.Uri, com.apple.android.music.playback.player.HlsFormat> r5, int r6) {
            r2 = this;
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            boolean r0 = r0.isDebugAlwaysPlayCachedEnabled()
            com.apple.android.music.playback.player.MediaPlayerContext r1 = r2.playerContext
            boolean r1 = r1.canMakeNetworkRequestWithCurrentConditions()
            if (r1 == 0) goto L18
            if (r0 == 0) goto L13
            goto L18
        L13:
            java.lang.String r2 = r2.getPlaylistManifestPreferred(r3, r5, r6)
            return r2
        L18:
            java.lang.String r2 = r2.getPlaylistManifestPrioritizeCache(r3, r5, r6)
            return r2
    }

    private final java.lang.String getPlaylistManifestPreferred(long r11, java.util.Map<android.net.Uri, com.apple.android.music.playback.player.HlsFormat> r13, int r14) {
            r10 = this;
            r0 = 4
            r1 = 1
            r2 = 0
            if (r14 == r0) goto Lb
            r0 = 5
            if (r14 != r0) goto L9
            goto Lb
        L9:
            r14 = r2
            goto Lc
        Lb:
            r14 = r1
        Lc:
            boolean r0 = r13.isEmpty()
            if (r0 == 0) goto L14
        L12:
            r1 = r2
            goto L34
        L14:
            java.util.Set r0 = r13.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L1c:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L12
            java.lang.Object r3 = r0.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r3 = r3.getValue()
            com.apple.android.music.playback.player.HlsFormat r3 = (com.apple.android.music.playback.player.HlsFormat) r3
            boolean r3 = r3.isDolbyCodec()
            if (r3 == 0) goto L1c
        L34:
            if (r14 == 0) goto L64
            if (r1 == 0) goto L64
            java.util.Set r13 = r13.entrySet()
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            java.util.Iterator r13 = r13.iterator()
        L47:
            boolean r0 = r13.hasNext()
            if (r0 == 0) goto La2
            java.lang.Object r0 = r13.next()
            r1 = r0
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.playback.player.HlsFormat r1 = (com.apple.android.music.playback.player.HlsFormat) r1
            boolean r1 = r1.isDolbyCodec()
            if (r1 == 0) goto L47
            r14.add(r0)
            goto L47
        L64:
            java.util.Set r13 = r13.entrySet()
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            java.util.Iterator r13 = r13.iterator()
        L73:
            boolean r0 = r13.hasNext()
            if (r0 == 0) goto La2
            java.lang.Object r0 = r13.next()
            r1 = r0
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.playback.player.HlsFormat r1 = (com.apple.android.music.playback.player.HlsFormat) r1
            java.lang.String r3 = r1.getAudioGroupId()
            java.lang.String r4 = "audio-stereo-256"
            boolean r3 = Gj.A.F(r3, r4, r2)
            if (r3 != 0) goto L9e
            java.lang.String r1 = r1.getCodecs()
            java.lang.String r3 = "alac"
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 == 0) goto L73
        L9e:
            r14.add(r0)
            goto L73
        La2:
            com.apple.android.music.playback.player.cache.hls.MediaHlsAssetCache$getPlaylistManifestPreferred$$inlined$sortedByDescending$1 r13 = new com.apple.android.music.playback.player.cache.hls.MediaHlsAssetCache$getPlaylistManifestPreferred$$inlined$sortedByDescending$1
            r13.<init>()
            java.util.List r13 = p042bi.v.E0(r14, r13)
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.Iterator r13 = r13.iterator()
        Lb1:
            boolean r14 = r13.hasNext()
            r0 = 0
            if (r14 == 0) goto Le3
            java.lang.Object r14 = r13.next()
            r1 = r14
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r1 = r1.getKey()
            android.net.Uri r1 = (android.net.Uri) r1
            com.apple.android.music.playback.player.HlsPlaylistData r1 = r10.getPlaylistData(r1)
            if (r1 == 0) goto Lde
            java.lang.String r5 = r1.getFileName()
            r6 = 0
            long r8 = r1.getFileSize()
            r2 = r10
            r3 = r11
            boolean r10 = r2.isChunkCached(r3, r5, r6, r8)
            if (r10 == 0) goto Le0
            goto Le4
        Lde:
            r2 = r10
            r3 = r11
        Le0:
            r10 = r2
            r11 = r3
            goto Lb1
        Le3:
            r14 = r0
        Le4:
            java.util.Map$Entry r14 = (java.util.Map.Entry) r14
            if (r14 == 0) goto Lfc
            java.lang.Object r10 = r14.getKey()
            android.net.Uri r10 = (android.net.Uri) r10
            java.lang.Object r11 = r14.getValue()
            com.apple.android.music.playback.player.HlsFormat r11 = (com.apple.android.music.playback.player.HlsFormat) r11
            r11.getAudioGroupId()
            java.lang.String r10 = r10.getLastPathSegment()
            return r10
        Lfc:
            return r0
    }

    private final java.lang.String getPlaylistManifestPrioritizeCache(long r16, java.util.Map<android.net.Uri, com.apple.android.music.playback.player.HlsFormat> r18, int r19) {
            r15 = this;
            r0 = r19
            java.lang.String r1 = "ec+3"
            r2 = 0
            r3 = 4
            if (r0 != r3) goto Lff
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            java.util.Set r5 = r18.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L15:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L3d
            java.lang.Object r6 = r5.next()
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r7 = r6.getValue()
            com.apple.android.music.playback.player.HlsFormat r7 = (com.apple.android.music.playback.player.HlsFormat) r7
            java.lang.String r7 = r7.getCodecs()
            boolean r7 = kotlin.jvm.internal.l.c(r7, r1)
            if (r7 == 0) goto L15
            java.lang.Object r7 = r6.getKey()
            java.lang.Object r6 = r6.getValue()
            r4.put(r7, r6)
            goto L15
        L3d:
            com.apple.android.music.playback.player.MediaPlayerContext r5 = r15.playerContext
            boolean r5 = r5.isHighBitrateAtmosEnabled()
            if (r5 == 0) goto L8d
            java.util.Set r4 = r4.entrySet()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r5 = r4.iterator()
            boolean r4 = r5.hasNext()
            if (r4 != 0) goto L57
            r4 = r2
            goto L8a
        L57:
            java.lang.Object r4 = r5.next()
            boolean r6 = r5.hasNext()
            if (r6 != 0) goto L62
            goto L8a
        L62:
            r6 = r4
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r6 = r6.getValue()
            com.apple.android.music.playback.player.HlsFormat r6 = (com.apple.android.music.playback.player.HlsFormat) r6
            int r6 = r6.getBitrate()
        L6f:
            java.lang.Object r7 = r5.next()
            r8 = r7
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            java.lang.Object r8 = r8.getValue()
            com.apple.android.music.playback.player.HlsFormat r8 = (com.apple.android.music.playback.player.HlsFormat) r8
            int r8 = r8.getBitrate()
            if (r6 >= r8) goto L84
            r4 = r7
            r6 = r8
        L84:
            boolean r7 = r5.hasNext()
            if (r7 != 0) goto L6f
        L8a:
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            goto Ld5
        L8d:
            java.util.Set r4 = r4.entrySet()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
            boolean r5 = r4.hasNext()
            if (r5 != 0) goto L9f
            r5 = r2
            goto Ld2
        L9f:
            java.lang.Object r5 = r4.next()
            boolean r6 = r4.hasNext()
            if (r6 != 0) goto Laa
            goto Ld2
        Laa:
            r6 = r5
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r6 = r6.getValue()
            com.apple.android.music.playback.player.HlsFormat r6 = (com.apple.android.music.playback.player.HlsFormat) r6
            int r6 = r6.getBitrate()
        Lb7:
            java.lang.Object r7 = r4.next()
            r8 = r7
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            java.lang.Object r8 = r8.getValue()
            com.apple.android.music.playback.player.HlsFormat r8 = (com.apple.android.music.playback.player.HlsFormat) r8
            int r8 = r8.getBitrate()
            if (r6 <= r8) goto Lcc
            r5 = r7
            r6 = r8
        Lcc:
            boolean r7 = r4.hasNext()
            if (r7 != 0) goto Lb7
        Ld2:
            r4 = r5
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
        Ld5:
            if (r4 == 0) goto Lde
            java.lang.Object r4 = r4.getKey()
            android.net.Uri r4 = (android.net.Uri) r4
            goto Ldf
        Lde:
            r4 = r2
        Ldf:
            if (r4 == 0) goto Lff
            com.apple.android.music.playback.player.HlsPlaylistData r5 = r15.getPlaylistData(r4)
            if (r5 == 0) goto Lff
            java.lang.String r9 = r5.getFileName()
            r10 = 0
            long r12 = r5.getFileSize()
            r6 = r15
            r7 = r16
            boolean r5 = r6.isChunkCached(r7, r9, r10, r12)
            if (r5 == 0) goto Lff
            java.lang.String r15 = r4.getLastPathSegment()
            return r15
        Lff:
            java.util.Collection r4 = r18.values()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r5 = new java.util.ArrayList
            r6 = 10
            int r6 = p042bi.p.A(r4, r6)
            r5.<init>(r6)
            java.util.Iterator r4 = r4.iterator()
        L114:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L128
            java.lang.Object r6 = r4.next()
            com.apple.android.music.playback.player.HlsFormat r6 = (com.apple.android.music.playback.player.HlsFormat) r6
            java.lang.String r6 = r6.getAudioGroupId()
            r5.add(r6)
            goto L114
        L128:
            r5.toString()
            java.util.Set r4 = r18.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L133:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L1c3
            java.lang.Object r5 = r4.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r6 = r5.getKey()
            android.net.Uri r6 = (android.net.Uri) r6
            java.lang.Object r5 = r5.getValue()
            com.apple.android.music.playback.player.HlsFormat r5 = (com.apple.android.music.playback.player.HlsFormat) r5
            com.apple.android.music.playback.player.HlsPlaylistData r8 = r15.getPlaylistData(r6)
            java.lang.String r14 = r6.getLastPathSegment()
            if (r8 == 0) goto L133
            java.lang.String r9 = r8.getFileName()
            r10 = 0
            long r12 = r8.getFileSize()
            r6 = r15
            r7 = r16
            boolean r9 = r6.isChunkCached(r7, r9, r10, r12)
            if (r9 == 0) goto L133
            r5.getAudioGroupId()
            if (r0 != r3) goto L17b
            java.lang.String r15 = r5.getCodecs()
            boolean r15 = kotlin.jvm.internal.l.c(r15, r1)
            if (r15 == 0) goto L17b
            r5.toString()
            return r14
        L17b:
            r15 = 5
            if (r0 != r15) goto L19a
            java.lang.String r15 = r5.getCodecs()
            java.lang.String r1 = "ec-3"
            boolean r15 = kotlin.jvm.internal.l.c(r15, r1)
            if (r15 != 0) goto L196
            java.lang.String r15 = r5.getCodecs()
            java.lang.String r1 = "ac-3"
            boolean r15 = kotlin.jvm.internal.l.c(r15, r1)
            if (r15 == 0) goto L19a
        L196:
            r5.toString()
            return r14
        L19a:
            r15 = 2
            r1 = 3
            if (r0 == r15) goto L1a0
            if (r0 != r1) goto L1bf
        L1a0:
            java.lang.String r15 = r5.getCodecs()
            java.lang.String r2 = "alac"
            boolean r15 = r2.equals(r15)
            if (r15 == 0) goto L1bf
            int r15 = r5.getSampleRate()
            r2 = 48000(0xbb80, float:6.7262E-41)
            if (r15 <= r2) goto L1bb
            if (r0 != r1) goto L1bf
            r5.toString()
            return r14
        L1bb:
            r5.toString()
            return r14
        L1bf:
            r5.toString()
            return r14
        L1c3:
            return r2
    }

    private final boolean removeIfCorruptedAssetInfo(java.io.File r2) {
            r1 = this;
            r2.getAbsolutePath()
            boolean r1 = r2.isDirectory()
            r0 = 0
            if (r1 != 0) goto Lb
            return r0
        Lb:
            com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData$Companion r1 = com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData.Companion
            com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData r1 = r1.deserializing(r2)
            boolean r1 = r1.isValid()
            if (r1 != 0) goto L1f
            r2.getName()
            li.d.h(r2)
            r1 = 1
            return r1
        L1f:
            return r0
    }

    private final void saveByteRanges(java.io.File r7, kotlin.Pair<java.lang.Long, java.lang.Long> r8) {
            r6 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.Object r1 = r8.getFirst()
            java.lang.Number r1 = (java.lang.Number) r1
            long r1 = r1.longValue()
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L2b
            java.lang.Object r1 = r8.getSecond()
            java.lang.Number r1 = (java.lang.Number) r1
            long r1 = r1.longValue()
            r3 = -1
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L2b
            java.lang.String r6 = "0:-1"
            r0.add(r6)
            goto L74
        L2b:
            java.util.List r1 = r6.getByteRangesFromInfo(r7)
            java.util.Collection r1 = (java.util.Collection) r1
            java.util.ArrayList r1 = p042bi.v.O0(r1)
            r1.add(r8)
            r1.toString()
            java.util.List r6 = r6.sortAndMergeByteRange(r1)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L45:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L71
            java.lang.Object r8 = r6.next()
            kotlin.Pair r8 = (kotlin.Pair) r8
            java.lang.Object r1 = r8.getFirst()
            java.lang.Object r8 = r8.getSecond()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r1)
            java.lang.String r1 = ":"
            r2.append(r1)
            r2.append(r8)
            java.lang.String r8 = r2.toString()
            r0.add(r8)
            goto L45
        L71:
            r0.toString()
        L74:
            java.lang.String r1 = java.lang.System.lineSeparator()
            java.lang.String r6 = "lineSeparator(...)"
            kotlin.jvm.internal.l.f(r1, r6)
            r3 = 0
            r4 = 0
            r2 = 0
            r5 = 62
            java.lang.String r6 = p042bi.v.j0(r0, r1, r2, r3, r4, r5)
            li.d.l(r7, r6)
            return
    }

    private static final boolean scanAssets$lambda$4$lambda$1(java.io.File r0) {
            boolean r0 = r0.isDirectory()
            return r0
    }

    private static final boolean scanAssets$lambda$4$lambda$2(java.io.File r1, java.lang.String r2) {
            kotlin.jvm.internal.l.d(r2)
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = "ROOT"
            kotlin.jvm.internal.l.f(r1, r0)
            java.lang.String r1 = r2.toLowerCase(r1)
            java.lang.String r2 = "toLowerCase(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r2 = 0
            java.lang.String r0 = ".mp4"
            boolean r1 = Gj.w.x(r1, r0, r2)
            return r1
    }

    private static final int scanAssets$lambda$4$lambda$3(java.io.File r2, java.io.File r3) {
            java.lang.String r0 = "f1"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "f2"
            kotlin.jvm.internal.l.g(r3, r0)
            long r0 = r2.lastModified()
            long r2 = r3.lastModified()
            int r2 = kotlin.jvm.internal.l.i(r0, r2)
            return r2
    }

    private final java.util.List<kotlin.Pair<java.lang.Long, java.lang.Long>> sortAndMergeByteRange(java.util.List<kotlin.Pair<java.lang.Long, java.lang.Long>> r10) {
            r9 = this;
            r9 = 1
            r0 = 2
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            I.J0 r1 = new I.J0
            r1.<init>(r0)
            O4.x r2 = new O4.x
            r2.<init>(r0)
            oi.l[] r0 = new p308oi.l[r0]
            r3 = 0
            r0[r3] = r1
            r0[r9] = r2
            di.a r0 = com.apple.android.music.library3.librarypin.o.f(r0)
            java.util.List r10 = p042bi.v.E0(r10, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.Iterator r10 = r10.iterator()
        L28:
            boolean r1 = r10.hasNext()
            if (r1 == 0) goto Lca
            java.lang.Object r1 = r10.next()
            kotlin.Pair r1 = (kotlin.Pair) r1
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto L3e
            r0.add(r1)
            goto L28
        L3e:
            java.lang.Object r2 = J3.C1330c.b(r9, r0)
            kotlin.Pair r2 = (kotlin.Pair) r2
            java.lang.Object r2 = r2.getSecond()
            java.lang.Number r2 = (java.lang.Number) r2
            long r2 = r2.longValue()
            r4 = -1
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L28
            java.lang.Object r2 = J3.C1330c.b(r9, r0)
            kotlin.Pair r2 = (kotlin.Pair) r2
            java.lang.Object r2 = r2.getSecond()
            java.lang.Number r2 = (java.lang.Number) r2
            long r2 = r2.longValue()
            java.lang.Object r4 = r1.getFirst()
            java.lang.Number r4 = (java.lang.Number) r4
            long r4 = r4.longValue()
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 < 0) goto Lc5
            int r2 = r0.size()
            int r2 = r2 - r9
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.Object r4 = J3.C1330c.b(r9, r0)
            kotlin.Pair r4 = (kotlin.Pair) r4
            java.lang.Object r4 = r4.getFirst()
            java.lang.Number r4 = (java.lang.Number) r4
            long r4 = r4.longValue()
            java.lang.Object r6 = r1.getFirst()
            java.lang.Number r6 = (java.lang.Number) r6
            long r6 = r6.longValue()
            long r4 = java.lang.Math.min(r4, r6)
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            java.lang.Object r5 = J3.C1330c.b(r9, r0)
            kotlin.Pair r5 = (kotlin.Pair) r5
            java.lang.Object r5 = r5.getSecond()
            java.lang.Number r5 = (java.lang.Number) r5
            long r5 = r5.longValue()
            java.lang.Object r1 = r1.getSecond()
            java.lang.Number r1 = (java.lang.Number) r1
            long r7 = r1.longValue()
            long r5 = java.lang.Math.max(r5, r7)
            java.lang.Long r1 = java.lang.Long.valueOf(r5)
            r3.<init>(r4, r1)
            r0.set(r2, r3)
            goto L28
        Lc5:
            r0.add(r1)
            goto L28
        Lca:
            java.util.List r9 = p042bi.v.M0(r0)
            return r9
    }

    private static final java.lang.Comparable sortAndMergeByteRange$lambda$34(kotlin.Pair r1) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.Object r1 = r1.getFirst()
            java.lang.Comparable r1 = (java.lang.Comparable) r1
            return r1
    }

    private static final java.lang.Comparable sortAndMergeByteRange$lambda$35(kotlin.Pair r1) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.Object r1 = r1.getSecond()
            java.lang.Comparable r1 = (java.lang.Comparable) r1
            return r1
    }

    public final void cacheChunk(long r3, java.lang.String r5, byte[] r6, long r7, long r9) {
            r2 = this;
            java.lang.String r0 = "fileName"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "buffer"
            kotlin.jvm.internal.l.g(r6, r0)
            monitor-enter(r2)
            java.io.File r3 = r2.getFile(r3, r5)     // Catch: java.lang.Throwable -> L26
            if (r3 != 0) goto L13
            monitor-exit(r2)
            return
        L13:
            java.io.RandomAccessFile r4 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L26
            java.lang.String r5 = "rwd"
            r4.<init>(r3, r5)     // Catch: java.lang.Throwable -> L26
            r0 = -1
            int r3 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            r5 = 0
            if (r3 != 0) goto L28
            int r3 = r6.length     // Catch: java.lang.Throwable -> L26
            r4.write(r6, r5, r3)     // Catch: java.lang.Throwable -> L26
            goto L35
        L26:
            r3 = move-exception
            goto L39
        L28:
            r0 = 0
            r4.seek(r0)     // Catch: java.lang.Throwable -> L26
            r4.seek(r7)     // Catch: java.lang.Throwable -> L26
            long r9 = r9 - r7
            int r3 = (int) r9     // Catch: java.lang.Throwable -> L26
            r4.write(r6, r5, r3)     // Catch: java.lang.Throwable -> L26
        L35:
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L26
            monitor-exit(r2)
            return
        L39:
            monitor-exit(r2)
            throw r3
    }

    public final void cancelScanAsset() {
            r1 = this;
            r0 = 1
            r1.cancelScanAsset = r0
            return
    }

    public final void evict(java.io.File r5) {
            r4 = this;
            java.lang.String r0 = "file"
            kotlin.jvm.internal.l.g(r5, r0)
            monitor-enter(r4)
            r5.toString()     // Catch: java.lang.Throwable -> L3b
            java.io.File r0 = new java.io.File     // Catch: java.lang.Throwable -> L3b
            java.lang.String r1 = r5.getParent()     // Catch: java.lang.Throwable -> L3b
            java.lang.String r2 = r5.getName()     // Catch: java.lang.Throwable -> L3b
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3b
            r3.<init>()     // Catch: java.lang.Throwable -> L3b
            r3.append(r2)     // Catch: java.lang.Throwable -> L3b
            java.lang.String r2 = ".nfo"
            r3.append(r2)     // Catch: java.lang.Throwable -> L3b
            java.lang.String r2 = r3.toString()     // Catch: java.lang.Throwable -> L3b
            r0.<init>(r1, r2)     // Catch: java.lang.Throwable -> L3b
            r0.toString()     // Catch: java.lang.Throwable -> L3b
            boolean r1 = r0.exists()     // Catch: java.lang.Throwable -> L3b
            if (r1 == 0) goto L3d
            boolean r1 = r0.delete()     // Catch: java.lang.Throwable -> L3b
            if (r1 == 0) goto L37
            goto L3d
        L37:
            r0.toString()     // Catch: java.lang.Throwable -> L3b
            goto L49
        L3b:
            r5 = move-exception
            goto L6c
        L3d:
            r5.toString()     // Catch: java.lang.Throwable -> L3b
            boolean r0 = r5.delete()     // Catch: java.lang.Throwable -> L3b
            if (r0 != 0) goto L49
            r5.toString()     // Catch: java.lang.Throwable -> L3b
        L49:
            java.io.File r5 = r5.getParentFile()     // Catch: java.lang.Throwable -> L3b
            if (r5 != 0) goto L51
            monitor-exit(r4)
            return
        L51:
            T9.a r0 = new T9.a     // Catch: java.lang.Throwable -> L3b
            r0.<init>()     // Catch: java.lang.Throwable -> L3b
            java.io.File[] r0 = r5.listFiles(r0)     // Catch: java.lang.Throwable -> L3b
            if (r0 == 0) goto L5f
            int r0 = r0.length     // Catch: java.lang.Throwable -> L3b
            if (r0 != 0) goto L68
        L5f:
            r5.toString()     // Catch: java.lang.Throwable -> L3b
            li.d.h(r5)     // Catch: java.lang.Throwable -> L3b
            r5.toString()     // Catch: java.lang.Throwable -> L3b
        L68:
            kotlin.Unit r5 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L3b
            monitor-exit(r4)
            return
        L6c:
            monitor-exit(r4)
            throw r5
    }

    public final boolean evict(long r7) {
            r6 = this;
            monitor-enter(r6)
            java.io.File r7 = r6.getHlsCacheDir(r7)     // Catch: java.lang.Throwable -> L38
            r8 = 0
            if (r7 != 0) goto La
            monitor-exit(r6)
            return r8
        La:
            boolean r0 = r7.exists()     // Catch: java.lang.Throwable -> L38
            if (r0 == 0) goto L43
            boolean r0 = r7.isDirectory()     // Catch: java.lang.Throwable -> L38
            if (r0 != 0) goto L17
            goto L43
        L17:
            T9.b r0 = new T9.b     // Catch: java.lang.Throwable -> L38
            r0.<init>()     // Catch: java.lang.Throwable -> L38
            java.io.File[] r0 = r7.listFiles(r0)     // Catch: java.lang.Throwable -> L38
            if (r0 == 0) goto L3d
            int r1 = r0.length     // Catch: java.lang.Throwable -> L38
        L23:
            if (r8 >= r1) goto L3d
            r2 = r0[r8]     // Catch: java.lang.Throwable -> L38
            com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Listener r3 = r6.listener     // Catch: java.lang.Throwable -> L38
            if (r3 == 0) goto L3a
            java.lang.String r4 = r2.getPath()     // Catch: java.lang.Throwable -> L38
            java.lang.String r5 = "getPath(...)"
            kotlin.jvm.internal.l.f(r4, r5)     // Catch: java.lang.Throwable -> L38
            r3.remove(r4, r2)     // Catch: java.lang.Throwable -> L38
            goto L3a
        L38:
            r7 = move-exception
            goto L46
        L3a:
            int r8 = r8 + 1
            goto L23
        L3d:
            boolean r7 = li.d.h(r7)     // Catch: java.lang.Throwable -> L38
            monitor-exit(r6)
            return r7
        L43:
            monitor-exit(r6)
            r6 = 1
            return r6
        L46:
            monitor-exit(r6)
            throw r7
    }

    public final com.apple.android.music.playback.model.AudioQuality getAssetAudioQuality(long r4, java.io.File r6) {
            r3 = this;
            java.lang.String r0 = "assetFile"
            kotlin.jvm.internal.l.g(r6, r0)
            monitor-enter(r3)
            java.util.Map r4 = r3.getPlaylist(r4)     // Catch: java.lang.Throwable -> L10
            if (r4 != 0) goto L13
            com.apple.android.music.playback.model.AudioQuality r4 = com.apple.android.music.playback.model.AudioQuality.NONE     // Catch: java.lang.Throwable -> L10
            monitor-exit(r3)
            return r4
        L10:
            r4 = move-exception
            goto Laa
        L13:
            java.util.Set r4 = r4.entrySet()     // Catch: java.lang.Throwable -> L10
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> L10
        L1b:
            boolean r5 = r4.hasNext()     // Catch: java.lang.Throwable -> L10
            if (r5 == 0) goto La6
            java.lang.Object r5 = r4.next()     // Catch: java.lang.Throwable -> L10
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5     // Catch: java.lang.Throwable -> L10
            java.lang.Object r0 = r5.getKey()     // Catch: java.lang.Throwable -> L10
            android.net.Uri r0 = (android.net.Uri) r0     // Catch: java.lang.Throwable -> L10
            java.lang.Object r5 = r5.getValue()     // Catch: java.lang.Throwable -> L10
            com.apple.android.music.playback.player.HlsFormat r5 = (com.apple.android.music.playback.player.HlsFormat) r5     // Catch: java.lang.Throwable -> L10
            com.apple.android.music.playback.player.HlsPlaylistData r0 = r3.getPlaylistData(r0)     // Catch: java.lang.Throwable -> L10
            if (r0 != 0) goto L3a
            goto L1b
        L3a:
            java.lang.String r1 = r6.getName()     // Catch: java.lang.Throwable -> L10
            java.lang.String r2 = r0.getFileName()     // Catch: java.lang.Throwable -> L10
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)     // Catch: java.lang.Throwable -> L10
            if (r1 == 0) goto L1b
            r0.getFileName()     // Catch: java.lang.Throwable -> L10
            java.util.Objects.toString(r5)     // Catch: java.lang.Throwable -> L10
            java.lang.String r4 = r5.getCodecs()     // Catch: java.lang.Throwable -> L10
            java.lang.String r6 = "ec+3"
            boolean r4 = kotlin.jvm.internal.l.c(r4, r6)     // Catch: java.lang.Throwable -> L10
            if (r4 == 0) goto L5e
            com.apple.android.music.playback.model.AudioQuality r4 = com.apple.android.music.playback.model.AudioQuality.DOLBY_ATMOS     // Catch: java.lang.Throwable -> L10
            monitor-exit(r3)
            return r4
        L5e:
            java.lang.String r4 = r5.getCodecs()     // Catch: java.lang.Throwable -> L10
            java.lang.String r6 = "ec-3"
            boolean r4 = kotlin.jvm.internal.l.c(r4, r6)     // Catch: java.lang.Throwable -> L10
            if (r4 != 0) goto La2
            java.lang.String r4 = r5.getCodecs()     // Catch: java.lang.Throwable -> L10
            java.lang.String r6 = "ac-3"
            boolean r4 = kotlin.jvm.internal.l.c(r4, r6)     // Catch: java.lang.Throwable -> L10
            if (r4 == 0) goto L77
            goto La2
        L77:
            int r4 = r5.getSampleRate()     // Catch: java.lang.Throwable -> L10
            r6 = 48000(0xbb80, float:6.7262E-41)
            if (r4 <= r6) goto L84
            com.apple.android.music.playback.model.AudioQuality r4 = com.apple.android.music.playback.model.AudioQuality.HIGH_RES_LOSSLESS     // Catch: java.lang.Throwable -> L10
            monitor-exit(r3)
            return r4
        L84:
            int r4 = r5.getSampleRate()     // Catch: java.lang.Throwable -> L10
            r6 = 44100(0xac44, float:6.1797E-41)
            if (r4 < r6) goto L91
            com.apple.android.music.playback.model.AudioQuality r4 = com.apple.android.music.playback.model.AudioQuality.LOSSLESS     // Catch: java.lang.Throwable -> L10
            monitor-exit(r3)
            return r4
        L91:
            int r4 = r5.getBitrate()     // Catch: java.lang.Throwable -> L10
            r5 = 256000(0x3e800, float:3.58732E-40)
            if (r4 < r5) goto L9e
            com.apple.android.music.playback.model.AudioQuality r4 = com.apple.android.music.playback.model.AudioQuality.HIGH_QUALITY     // Catch: java.lang.Throwable -> L10
            monitor-exit(r3)
            return r4
        L9e:
            com.apple.android.music.playback.model.AudioQuality r4 = com.apple.android.music.playback.model.AudioQuality.HIGH_EFFICIENCY     // Catch: java.lang.Throwable -> L10
            monitor-exit(r3)
            return r4
        La2:
            com.apple.android.music.playback.model.AudioQuality r4 = com.apple.android.music.playback.model.AudioQuality.DOLBY_AUDIO     // Catch: java.lang.Throwable -> L10
            monitor-exit(r3)
            return r4
        La6:
            com.apple.android.music.playback.model.AudioQuality r4 = com.apple.android.music.playback.model.AudioQuality.NONE     // Catch: java.lang.Throwable -> L10
            monitor-exit(r3)
            return r4
        Laa:
            monitor-exit(r3)
            throw r4
    }

    public final com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData getAssetData(long r1) {
            r0 = this;
            monitor-enter(r0)
            java.io.File r1 = r0.getHlsCacheDir(r1)     // Catch: java.lang.Throwable -> L12
            if (r1 == 0) goto L14
            r1.getAbsolutePath()     // Catch: java.lang.Throwable -> L12
            com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData$Companion r2 = com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData.Companion     // Catch: java.lang.Throwable -> L12
            com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData r1 = r2.deserializing(r1)     // Catch: java.lang.Throwable -> L12
            monitor-exit(r0)
            return r1
        L12:
            r1 = move-exception
            goto L1c
        L14:
            com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData$Companion r1 = com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData.Companion     // Catch: java.lang.Throwable -> L12
            com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData r1 = r1.getINVALID_ASSET_DATA()     // Catch: java.lang.Throwable -> L12
            monitor-exit(r0)
            return r1
        L1c:
            monitor-exit(r0)
            throw r1
    }

    public final java.io.File getAssetFile(long r2, java.lang.String r4) {
            r1 = this;
            java.lang.String r0 = "fileName"
            kotlin.jvm.internal.l.g(r4, r0)
            monitor-enter(r1)
            java.io.File r2 = r1.getFile(r2, r4)     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r1)
            return r2
        Lc:
            r2 = move-exception
            monitor-exit(r1)
            throw r2
    }

    public final java.lang.String getAssetName(long r3) {
            r2 = this;
            monitor-enter(r2)
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r2.playerContext     // Catch: java.lang.Throwable -> L17
            r1 = 1
            int r0 = r0.getPreferredVariant(r1)     // Catch: java.lang.Throwable -> L17
            java.util.Map r1 = r2.getPlaylist(r3)     // Catch: java.lang.Throwable -> L17
            if (r1 != 0) goto L11
            monitor-exit(r2)
            r2 = 0
            return r2
        L11:
            java.lang.String r3 = r2.getPlaylistManifest(r3, r1, r0)     // Catch: java.lang.Throwable -> L17
            monitor-exit(r2)
            return r3
        L17:
            r3 = move-exception
            monitor-exit(r2)
            throw r3
    }

    public final boolean hasFullyCachedAsset(long r13) {
            r12 = this;
            monitor-enter(r12)
            com.apple.android.music.playback.drm.cache.PlayerDrmCache r0 = new com.apple.android.music.playback.drm.cache.PlayerDrmCache     // Catch: java.lang.Throwable -> L67
            com.apple.android.music.playback.player.MediaPlayerContext r1 = r12.playerContext     // Catch: java.lang.Throwable -> L67
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L67
            java.lang.String r1 = java.lang.String.valueOf(r13)     // Catch: java.lang.Throwable -> L67
            r2 = 2
            r3 = 0
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r0 = com.apple.android.music.playback.drm.cache.DrmCache.DefaultImpls.readContentLicenseKeyData$default(r0, r1, r3, r2, r3)     // Catch: java.lang.Throwable -> L67
            r1 = 0
            if (r0 == 0) goto L1b
            boolean r2 = r0.requiresRefresh()     // Catch: java.lang.Throwable -> L67
            if (r2 == 0) goto L1d
        L1b:
            r4 = r12
            goto L6d
        L1d:
            java.util.Map r0 = r12.getPlaylist(r13)     // Catch: java.lang.Throwable -> L67
            if (r0 != 0) goto L25
            monitor-exit(r12)
            return r1
        L25:
            r0.toString()     // Catch: java.lang.Throwable -> L67
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L67
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L67
        L30:
            boolean r2 = r0.hasNext()     // Catch: java.lang.Throwable -> L67
            if (r2 == 0) goto L6a
            java.lang.Object r2 = r0.next()     // Catch: java.lang.Throwable -> L67
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch: java.lang.Throwable -> L67
            java.lang.Object r2 = r2.getKey()     // Catch: java.lang.Throwable -> L67
            android.net.Uri r2 = (android.net.Uri) r2     // Catch: java.lang.Throwable -> L67
            com.apple.android.music.playback.player.HlsPlaylistData r3 = r12.getPlaylistData(r2)     // Catch: java.lang.Throwable -> L67
            if (r3 != 0) goto L49
            goto L30
        L49:
            java.lang.String r7 = r3.getFileName()     // Catch: java.lang.Throwable -> L67
            long r10 = r3.getFileSize()     // Catch: java.lang.Throwable -> L67
            r8 = 0
            r4 = r12
            r5 = r13
            boolean r12 = r4.isChunkCached(r5, r7, r8, r10)     // Catch: java.lang.Throwable -> L61
            if (r12 == 0) goto L64
            java.util.Objects.toString(r2)     // Catch: java.lang.Throwable -> L61
            monitor-exit(r4)
            r12 = 1
            return r12
        L61:
            r0 = move-exception
        L62:
            r12 = r0
            goto L72
        L64:
            r12 = r4
            r13 = r5
            goto L30
        L67:
            r0 = move-exception
            r4 = r12
            goto L62
        L6a:
            r4 = r12
            monitor-exit(r4)
            return r1
        L6d:
            java.util.Objects.toString(r0)     // Catch: java.lang.Throwable -> L61
            monitor-exit(r4)
            return r1
        L72:
            monitor-exit(r4)
            throw r12
    }

    public final boolean isChunkCached(long r8, java.lang.String r10, long r11, long r13) {
            r7 = this;
            java.lang.String r0 = ".nfo"
            java.lang.String r1 = "fileName"
            kotlin.jvm.internal.l.g(r10, r1)
            monitor-enter(r7)
            java.io.File r1 = r7.getFile(r8, r10)     // Catch: java.lang.Throwable -> L3b
            r2 = 0
            if (r1 != 0) goto L11
            monitor-exit(r7)
            return r2
        L11:
            boolean r3 = r1.exists()     // Catch: java.lang.Throwable -> L3b
            if (r3 == 0) goto Laa
            long r3 = r1.length()     // Catch: java.lang.Throwable -> L3b
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 > 0) goto L23
            goto Laa
        L23:
            long r3 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L3b
            r1.setLastModified(r3)     // Catch: java.lang.Throwable -> L3b
            com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Listener r3 = r7.listener     // Catch: java.lang.Throwable -> L3b
            if (r3 == 0) goto L3d
            java.lang.String r4 = r1.getPath()     // Catch: java.lang.Throwable -> L3b
            java.lang.String r5 = "getPath(...)"
            kotlin.jvm.internal.l.f(r4, r5)     // Catch: java.lang.Throwable -> L3b
            r3.touch(r4)     // Catch: java.lang.Throwable -> L3b
            goto L3d
        L3b:
            r8 = move-exception
            goto Lac
        L3d:
            long r3 = r1.length()     // Catch: java.lang.Throwable -> L3b
            int r1 = (r3 > r13 ? 1 : (r3 == r13 ? 0 : -1))
            if (r1 >= 0) goto L47
            monitor-exit(r7)
            return r2
        L47:
            java.lang.String r10 = r10.concat(r0)     // Catch: java.lang.Throwable -> L3b
            java.io.File r8 = r7.getFile(r8, r10)     // Catch: java.lang.Throwable -> L3b
            if (r8 != 0) goto L53
            monitor-exit(r7)
            return r2
        L53:
            java.util.List r8 = r7.getByteRangesFromInfo(r8)     // Catch: java.lang.Throwable -> L3b
            boolean r9 = r8.isEmpty()     // Catch: java.lang.Throwable -> L3b
            if (r9 == 0) goto L5f
            monitor-exit(r7)
            return r2
        L5f:
            java.lang.Object r9 = r8.get(r2)     // Catch: java.lang.Throwable -> L3b
            kotlin.Pair r9 = (kotlin.Pair) r9     // Catch: java.lang.Throwable -> L3b
            java.lang.Object r9 = r9.getSecond()     // Catch: java.lang.Throwable -> L3b
            java.lang.Number r9 = (java.lang.Number) r9     // Catch: java.lang.Throwable -> L3b
            long r9 = r9.longValue()     // Catch: java.lang.Throwable -> L3b
            r0 = -1
            int r9 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            r10 = 1
            if (r9 != 0) goto L78
            monitor-exit(r7)
            return r10
        L78:
            java.lang.Iterable r8 = (java.lang.Iterable) r8     // Catch: java.lang.Throwable -> L3b
            java.util.Iterator r8 = r8.iterator()     // Catch: java.lang.Throwable -> L3b
        L7e:
            boolean r9 = r8.hasNext()     // Catch: java.lang.Throwable -> L3b
            if (r9 == 0) goto La8
            java.lang.Object r9 = r8.next()     // Catch: java.lang.Throwable -> L3b
            kotlin.Pair r9 = (kotlin.Pair) r9     // Catch: java.lang.Throwable -> L3b
            java.lang.Object r0 = r9.component1()     // Catch: java.lang.Throwable -> L3b
            java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Throwable -> L3b
            long r0 = r0.longValue()     // Catch: java.lang.Throwable -> L3b
            java.lang.Object r9 = r9.component2()     // Catch: java.lang.Throwable -> L3b
            java.lang.Number r9 = (java.lang.Number) r9     // Catch: java.lang.Throwable -> L3b
            long r3 = r9.longValue()     // Catch: java.lang.Throwable -> L3b
            int r9 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r9 > 0) goto L7e
            int r9 = (r3 > r13 ? 1 : (r3 == r13 ? 0 : -1))
            if (r9 < 0) goto L7e
            monitor-exit(r7)
            return r10
        La8:
            monitor-exit(r7)
            return r2
        Laa:
            monitor-exit(r7)
            return r2
        Lac:
            monitor-exit(r7)
            throw r8
    }

    public final boolean isFullyCached(long r13, java.io.File r15) {
            r12 = this;
            java.lang.String r0 = "assetFile"
            kotlin.jvm.internal.l.g(r15, r0)
            monitor-enter(r12)
            com.apple.android.music.playback.drm.cache.PlayerDrmCache r0 = new com.apple.android.music.playback.drm.cache.PlayerDrmCache     // Catch: java.lang.Throwable -> L75
            com.apple.android.music.playback.player.MediaPlayerContext r1 = r12.playerContext     // Catch: java.lang.Throwable -> L75
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L75
            java.lang.String r1 = java.lang.String.valueOf(r13)     // Catch: java.lang.Throwable -> L75
            r2 = 2
            r3 = 0
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r0 = com.apple.android.music.playback.drm.cache.DrmCache.DefaultImpls.readContentLicenseKeyData$default(r0, r1, r3, r2, r3)     // Catch: java.lang.Throwable -> L75
            r1 = 0
            if (r0 == 0) goto L20
            boolean r0 = r0.requiresRefresh()     // Catch: java.lang.Throwable -> L75
            if (r0 == 0) goto L22
        L20:
            r4 = r12
            goto L7b
        L22:
            java.util.Map r0 = r12.getPlaylist(r13)     // Catch: java.lang.Throwable -> L75
            if (r0 != 0) goto L2a
            monitor-exit(r12)
            return r1
        L2a:
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L75
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L75
        L32:
            boolean r2 = r0.hasNext()     // Catch: java.lang.Throwable -> L75
            if (r2 == 0) goto L78
            java.lang.Object r2 = r0.next()     // Catch: java.lang.Throwable -> L75
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch: java.lang.Throwable -> L75
            java.lang.Object r2 = r2.getKey()     // Catch: java.lang.Throwable -> L75
            android.net.Uri r2 = (android.net.Uri) r2     // Catch: java.lang.Throwable -> L75
            com.apple.android.music.playback.player.HlsPlaylistData r2 = r12.getPlaylistData(r2)     // Catch: java.lang.Throwable -> L75
            if (r2 != 0) goto L4b
            goto L32
        L4b:
            java.lang.String r3 = r15.getName()     // Catch: java.lang.Throwable -> L75
            java.lang.String r4 = r2.getFileName()     // Catch: java.lang.Throwable -> L75
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)     // Catch: java.lang.Throwable -> L75
            if (r3 != 0) goto L5a
            goto L32
        L5a:
            java.lang.String r7 = r2.getFileName()     // Catch: java.lang.Throwable -> L75
            long r10 = r2.getFileSize()     // Catch: java.lang.Throwable -> L75
            r8 = 0
            r4 = r12
            r5 = r13
            boolean r12 = r4.isChunkCached(r5, r7, r8, r10)     // Catch: java.lang.Throwable -> L72
            if (r12 == 0) goto L6f
            monitor-exit(r4)
            r12 = 1
            return r12
        L6f:
            r12 = r4
            r13 = r5
            goto L32
        L72:
            r0 = move-exception
        L73:
            r12 = r0
            goto L7d
        L75:
            r0 = move-exception
            r4 = r12
            goto L73
        L78:
            r4 = r12
            monitor-exit(r4)
            return r1
        L7b:
            monitor-exit(r4)
            return r1
        L7d:
            monitor-exit(r4)
            throw r12
    }

    public final void scanAssets() {
            r10 = this;
            r0 = 1
            monitor-enter(r10)
            boolean r1 = r10.cancelScanAsset     // Catch: java.lang.Throwable -> L51
            if (r1 == 0) goto L8
            monitor-exit(r10)
            return
        L8:
            com.apple.android.music.playback.player.MediaPlayerContext r1 = r10.playerContext     // Catch: java.lang.Throwable -> L51
            java.io.File r1 = r1.getAssetCacheDirectory()     // Catch: java.lang.Throwable -> L51
            java.lang.String r2 = "HLS"
            java.util.Locale r3 = java.util.Locale.ROOT     // Catch: java.lang.Throwable -> L51
            java.lang.String r4 = "ROOT"
            kotlin.jvm.internal.l.f(r3, r4)     // Catch: java.lang.Throwable -> L51
            java.lang.String r2 = r2.toLowerCase(r3)     // Catch: java.lang.Throwable -> L51
            java.lang.String r3 = "toLowerCase(...)"
            kotlin.jvm.internal.l.f(r2, r3)     // Catch: java.lang.Throwable -> L51
            java.io.File r1 = r10.getDir(r1, r2)     // Catch: java.lang.Throwable -> L51
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L51
            r2.<init>()     // Catch: java.lang.Throwable -> L51
            if (r1 == 0) goto Lda
            T9.c r3 = new T9.c     // Catch: java.lang.Throwable -> L51
            r3.<init>()     // Catch: java.lang.Throwable -> L51
            java.io.File[] r1 = r1.listFiles(r3)     // Catch: java.lang.Throwable -> L51
            if (r1 != 0) goto L38
            goto Lda
        L38:
            int r3 = r1.length     // Catch: java.lang.Throwable -> L51
            r4 = 0
        L3a:
            if (r4 >= r3) goto L68
            r5 = r1[r4]     // Catch: java.lang.Throwable -> L51
            boolean r6 = r10.cancelScanAsset     // Catch: java.lang.Throwable -> L51
            if (r6 == 0) goto L44
            monitor-exit(r10)
            return
        L44:
            kotlin.jvm.internal.l.d(r5)     // Catch: java.lang.Throwable -> L51
            boolean r6 = r10.removeIfCorruptedAssetInfo(r5)     // Catch: java.lang.Throwable -> L51
            if (r6 == 0) goto L54
            r5.getName()     // Catch: java.lang.Throwable -> L51
            goto L66
        L51:
            r0 = move-exception
            goto Ldc
        L54:
            r5.getName()     // Catch: java.lang.Throwable -> L51
            T9.d r6 = new T9.d     // Catch: java.lang.Throwable -> L51
            r6.<init>()     // Catch: java.lang.Throwable -> L51
            java.io.File[] r5 = r5.listFiles(r6)     // Catch: java.lang.Throwable -> L51
            if (r5 != 0) goto L63
            goto L66
        L63:
            p042bi.s.E(r2, r5)     // Catch: java.lang.Throwable -> L51
        L66:
            int r4 = r4 + r0
            goto L3a
        L68:
            T9.e r1 = new T9.e     // Catch: java.lang.Throwable -> L51
            r1.<init>()     // Catch: java.lang.Throwable -> L51
            p042bi.s.P(r2, r1)     // Catch: java.lang.Throwable -> L51
            java.util.Iterator r1 = r2.iterator()     // Catch: java.lang.Throwable -> L51
        L74:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L51
            if (r2 == 0) goto Ld6
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L51
            java.io.File r2 = (java.io.File) r2     // Catch: java.lang.Throwable -> L51
            boolean r3 = r10.cancelScanAsset     // Catch: java.lang.Throwable -> L51
            if (r3 == 0) goto L86
            monitor-exit(r10)
            return
        L86:
            com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Listener r3 = r10.listener     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L99
            if (r3 == 0) goto L74
            java.lang.String r4 = r2.getPath()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L99
            java.lang.String r5 = "getPath(...)"
            kotlin.jvm.internal.l.f(r4, r5)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L99
            r3.put(r4, r2, r0)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L99
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L99
            goto L74
        L99:
            r3 = move-exception
            java.lang.Throwable r4 = new java.lang.Throwable     // Catch: java.lang.Throwable -> L51
            java.lang.String r5 = r2.getPath()     // Catch: java.lang.Throwable -> L51
            long r6 = r2.length()     // Catch: java.lang.Throwable -> L51
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L51
            r8.<init>()     // Catch: java.lang.Throwable -> L51
            java.lang.String r9 = "Failed to insert the detected "
            r8.append(r9)     // Catch: java.lang.Throwable -> L51
            r8.append(r5)     // Catch: java.lang.Throwable -> L51
            java.lang.String r5 = " file ("
            r8.append(r5)     // Catch: java.lang.Throwable -> L51
            r8.append(r6)     // Catch: java.lang.Throwable -> L51
            java.lang.String r5 = ") into the cache. Will evict this item."
            r8.append(r5)     // Catch: java.lang.Throwable -> L51
            java.lang.String r5 = r8.toString()     // Catch: java.lang.Throwable -> L51
            r4.<init>(r5, r3)     // Catch: java.lang.Throwable -> L51
            r4.getMessage()     // Catch: java.lang.Throwable -> L51
            p080dc.c.c(r4)     // Catch: java.lang.Throwable -> L51
            r10.evict(r2)     // Catch: java.lang.Throwable -> L51
            boolean r2 = r3 instanceof java.util.concurrent.CancellationException     // Catch: java.lang.Throwable -> L51
            if (r2 != 0) goto Ld5
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L51
            goto L74
        Ld5:
            throw r3     // Catch: java.lang.Throwable -> L51
        Ld6:
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L51
            monitor-exit(r10)
            return
        Lda:
            monitor-exit(r10)
            return
        Ldc:
            monitor-exit(r10)
            throw r0
    }

    public final void setAssetData(long r2, com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData r4) {
            r1 = this;
            java.lang.String r0 = "assetData"
            kotlin.jvm.internal.l.g(r4, r0)
            monitor-enter(r1)
            java.io.File r2 = r1.getHlsCacheDir(r2)     // Catch: java.lang.Throwable -> L17
            if (r2 != 0) goto Le
            monitor-exit(r1)
            return
        Le:
            com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData$Companion r3 = com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData.Companion     // Catch: java.lang.Throwable -> L17
            r3.serializing(r2, r4)     // Catch: java.lang.Throwable -> L17
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L17
            monitor-exit(r1)
            return
        L17:
            r2 = move-exception
            monitor-exit(r1)
            throw r2
    }

    public final void setChunkCached(long r7, java.lang.String r9, long r10, long r12, boolean r14) {
            r6 = this;
            java.lang.String r0 = ".nfo"
            java.lang.String r1 = "fileName"
            kotlin.jvm.internal.l.g(r9, r1)
            monitor-enter(r6)
            java.io.File r1 = r6.getFile(r7, r9)     // Catch: java.lang.Throwable -> L23
            if (r1 != 0) goto L10
            monitor-exit(r6)
            return
        L10:
            if (r14 == 0) goto L25
            com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Listener r14 = r6.listener     // Catch: java.lang.Throwable -> L23
            if (r14 == 0) goto L25
            java.lang.String r2 = r1.getPath()     // Catch: java.lang.Throwable -> L23
            java.lang.String r3 = "getPath(...)"
            kotlin.jvm.internal.l.f(r2, r3)     // Catch: java.lang.Throwable -> L23
            r14.remove(r2, r1)     // Catch: java.lang.Throwable -> L23
            goto L25
        L23:
            r7 = move-exception
            goto L69
        L25:
            boolean r14 = r1.exists()     // Catch: java.lang.Throwable -> L23
            if (r14 == 0) goto L67
            long r2 = r1.length()     // Catch: java.lang.Throwable -> L23
            r4 = 0
            int r14 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r14 > 0) goto L36
            goto L67
        L36:
            java.lang.String r9 = r9.concat(r0)     // Catch: java.lang.Throwable -> L23
            java.io.File r7 = r6.getFile(r7, r9)     // Catch: java.lang.Throwable -> L23
            if (r7 != 0) goto L42
            monitor-exit(r6)
            return
        L42:
            kotlin.Pair r8 = new kotlin.Pair     // Catch: java.lang.Throwable -> L23
            java.lang.Long r9 = java.lang.Long.valueOf(r10)     // Catch: java.lang.Throwable -> L23
            java.lang.Long r10 = java.lang.Long.valueOf(r12)     // Catch: java.lang.Throwable -> L23
            r8.<init>(r9, r10)     // Catch: java.lang.Throwable -> L23
            r6.saveByteRanges(r7, r8)     // Catch: java.lang.Throwable -> L23
            com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Listener r7 = r6.listener     // Catch: java.lang.Throwable -> L23
            if (r7 == 0) goto L65
            java.lang.String r8 = r1.getPath()     // Catch: java.lang.Throwable -> L23
            java.lang.String r9 = "getPath(...)"
            kotlin.jvm.internal.l.f(r8, r9)     // Catch: java.lang.Throwable -> L23
            r9 = 0
            r7.put(r8, r1, r9)     // Catch: java.lang.Throwable -> L23
            kotlin.Unit r7 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L23
        L65:
            monitor-exit(r6)
            return
        L67:
            monitor-exit(r6)
            return
        L69:
            monitor-exit(r6)
            throw r7
    }

    public final void setListener(com.apple.android.music.playback.player.cache.MediaAssetCacheManager.Listener r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r2, r0)
            monitor-enter(r1)
            r1.listener = r2     // Catch: java.lang.Throwable -> Lc
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r1)
            return
        Lc:
            r2 = move-exception
            monitor-exit(r1)
            throw r2
    }
}
