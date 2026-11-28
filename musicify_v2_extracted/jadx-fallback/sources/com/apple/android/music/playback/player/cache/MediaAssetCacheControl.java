package com.apple.android.music.playback.player.cache;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 -2\u00020\u0001:\u0002-.B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\nJ \u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u0015J\u0010\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010 \u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0016\u0010!\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u001bJ\u0010\u0010#\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u0013H\u0002J\u0010\u0010%\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020\u001bH\u0002J\u0018\u0010'\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u000e\u0010(\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\u000eJ\b\u0010*\u001a\u00020\u0013H\u0002J\u001a\u0010+\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\n2\b\u0010\"\u001a\u0004\u0018\u00010\u001bH\u0002J\b\u0010,\u001a\u00020\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;", "Lcom/apple/android/music/playback/player/MediaPlayerContext$Listener;", "playerContext", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "<init>", "(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V", "listener", "Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;", "lruCache", "Landroid/util/LruCache;", "", "Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;", "cachedIds", "", "", "Ljava/util/concurrent/atomic/AtomicInteger;", "setListener", "", "getMaxSize", "", "isCacheable", "", "touch", "key", "put", "uri", "assetFile", "Ljava/io/File;", "isScan", "addAssetIdToCache", "mediaAssetInfo", "Lcom/apple/android/music/playback/model/MediaAssetInfo;", "removeAssetIdFromCache", "remove", "value", "createLRUCacheIfNeeded", "maxCacheSize", "parseMediaAssetInfoFromFile", "file", "isFullyCached", "hasAsset", "id", "getCacheSizeInKBFromContext", "getLruCacheDebugInfo", "onAssetCacheSizeChanged", "Companion", "CacheAsset", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaAssetCacheControl implements com.apple.android.music.playback.player.MediaPlayerContext.Listener {
    public static final com.apple.android.music.playback.player.cache.MediaAssetCacheControl.Companion Companion = null;
    private static final java.lang.String TAG = "MediaAssetCacheControl";
    private static final int bytesToKiloByte = 1024;
    private java.util.Map<java.lang.Long, java.util.concurrent.atomic.AtomicInteger> cachedIds;
    private com.apple.android.music.playback.player.cache.MediaAssetCacheManager.Listener listener;
    private android.util.LruCache<java.lang.String, com.apple.android.music.playback.player.cache.MediaAssetCacheControl.CacheAsset> lruCache;
    private final com.apple.android.music.playback.player.MediaPlayerContext playerContext;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;", "", "sizeInKB", "", "assetFile", "Ljava/io/File;", "<init>", "(JLjava/io/File;)V", "getSizeInKB", "()J", "getAssetFile", "()Ljava/io/File;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class CacheAsset {
        private final java.io.File assetFile;
        private final long sizeInKB;

        public CacheAsset(long r2, java.io.File r4) {
                r1 = this;
                java.lang.String r0 = "assetFile"
                kotlin.jvm.internal.l.g(r4, r0)
                r1.<init>()
                r1.sizeInKB = r2
                r1.assetFile = r4
                return
        }

        public static /* synthetic */ com.apple.android.music.playback.player.cache.MediaAssetCacheControl.CacheAsset copy$default(com.apple.android.music.playback.player.cache.MediaAssetCacheControl.CacheAsset r0, long r1, java.io.File r3, int r4, java.lang.Object r5) {
                r5 = r4 & 1
                if (r5 == 0) goto L6
                long r1 = r0.sizeInKB
            L6:
                r4 = r4 & 2
                if (r4 == 0) goto Lc
                java.io.File r3 = r0.assetFile
            Lc:
                com.apple.android.music.playback.player.cache.MediaAssetCacheControl$CacheAsset r0 = r0.copy(r1, r3)
                return r0
        }

        public final long component1() {
                r2 = this;
                long r0 = r2.sizeInKB
                return r0
        }

        public final java.io.File component2() {
                r0 = this;
                java.io.File r0 = r0.assetFile
                return r0
        }

        public final com.apple.android.music.playback.player.cache.MediaAssetCacheControl.CacheAsset copy(long r1, java.io.File r3) {
                r0 = this;
                java.lang.String r0 = "assetFile"
                kotlin.jvm.internal.l.g(r3, r0)
                com.apple.android.music.playback.player.cache.MediaAssetCacheControl$CacheAsset r0 = new com.apple.android.music.playback.player.cache.MediaAssetCacheControl$CacheAsset
                r0.<init>(r1, r3)
                return r0
        }

        public boolean equals(java.lang.Object r8) {
                r7 = this;
                r0 = 1
                if (r7 != r8) goto L4
                return r0
            L4:
                boolean r1 = r8 instanceof com.apple.android.music.playback.player.cache.MediaAssetCacheControl.CacheAsset
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.playback.player.cache.MediaAssetCacheControl$CacheAsset r8 = (com.apple.android.music.playback.player.cache.MediaAssetCacheControl.CacheAsset) r8
                long r3 = r7.sizeInKB
                long r5 = r8.sizeInKB
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 == 0) goto L15
                return r2
            L15:
                java.io.File r7 = r7.assetFile
                java.io.File r8 = r8.assetFile
                boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
                if (r7 != 0) goto L20
                return r2
            L20:
                return r0
        }

        public final java.io.File getAssetFile() {
                r0 = this;
                java.io.File r0 = r0.assetFile
                return r0
        }

        public final long getSizeInKB() {
                r2 = this;
                long r0 = r2.sizeInKB
                return r0
        }

        public int hashCode() {
                r2 = this;
                long r0 = r2.sizeInKB
                int r0 = java.lang.Long.hashCode(r0)
                int r0 = r0 * 31
                java.io.File r2 = r2.assetFile
                int r2 = r2.hashCode()
                int r2 = r2 + r0
                return r2
        }

        public java.lang.String toString() {
                r4 = this;
                long r0 = r4.sizeInKB
                java.io.File r4 = r4.assetFile
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r3 = "CacheAsset(sizeInKB="
                r2.<init>(r3)
                r2.append(r0)
                java.lang.String r0 = ", assetFile="
                r2.append(r0)
                r2.append(r4)
                java.lang.String r4 = ")"
                r2.append(r4)
                java.lang.String r4 = r2.toString()
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$Companion;", "", "<init>", "()V", "TAG", "", "bytesToKiloByte", "", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
            com.apple.android.music.playback.player.cache.MediaAssetCacheControl$Companion r0 = new com.apple.android.music.playback.player.cache.MediaAssetCacheControl$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.player.cache.MediaAssetCacheControl.Companion = r0
            return
    }

    public MediaAssetCacheControl(com.apple.android.music.playback.player.MediaPlayerContext r2) {
            r1 = this;
            java.lang.String r0 = "playerContext"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.playerContext = r2
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            r1.cachedIds = r0
            r2.addListener(r1)
            int r0 = r1.getCacheSizeInKBFromContext()
            r2.getAssetCacheSize()
            r1.createLRUCacheIfNeeded(r0)
            return
    }

    public static final /* synthetic */ com.apple.android.music.playback.player.cache.MediaAssetCacheManager.Listener access$getListener$p(com.apple.android.music.playback.player.cache.MediaAssetCacheControl r0) {
            com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Listener r0 = r0.listener
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.playback.model.MediaAssetInfo access$parseMediaAssetInfoFromFile(com.apple.android.music.playback.player.cache.MediaAssetCacheControl r0, java.io.File r1) {
            com.apple.android.music.playback.model.MediaAssetInfo r0 = r0.parseMediaAssetInfoFromFile(r1)
            return r0
    }

    public static final /* synthetic */ boolean access$removeAssetIdFromCache(com.apple.android.music.playback.player.cache.MediaAssetCacheControl r0, com.apple.android.music.playback.model.MediaAssetInfo r1) {
            boolean r0 = r0.removeAssetIdFromCache(r1)
            return r0
    }

    private final synchronized void addAssetIdToCache(com.apple.android.music.playback.model.MediaAssetInfo r4) {
            r3 = this;
            monitor-enter(r3)
            java.util.Map<java.lang.Long, java.util.concurrent.atomic.AtomicInteger> r0 = r3.cachedIds     // Catch: java.lang.Throwable -> L24
            long r1 = r4.getStoreId()     // Catch: java.lang.Throwable -> L24
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Throwable -> L24
            boolean r0 = r0.containsKey(r1)     // Catch: java.lang.Throwable -> L24
            if (r0 != 0) goto L26
            java.util.Map<java.lang.Long, java.util.concurrent.atomic.AtomicInteger> r0 = r3.cachedIds     // Catch: java.lang.Throwable -> L24
            long r1 = r4.getStoreId()     // Catch: java.lang.Throwable -> L24
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Throwable -> L24
            java.util.concurrent.atomic.AtomicInteger r2 = new java.util.concurrent.atomic.AtomicInteger     // Catch: java.lang.Throwable -> L24
            r2.<init>()     // Catch: java.lang.Throwable -> L24
            r0.put(r1, r2)     // Catch: java.lang.Throwable -> L24
            goto L26
        L24:
            r4 = move-exception
            goto L3d
        L26:
            java.util.Map<java.lang.Long, java.util.concurrent.atomic.AtomicInteger> r0 = r3.cachedIds     // Catch: java.lang.Throwable -> L24
            long r1 = r4.getStoreId()     // Catch: java.lang.Throwable -> L24
            java.lang.Long r4 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Throwable -> L24
            java.lang.Object r4 = r0.get(r4)     // Catch: java.lang.Throwable -> L24
            java.util.concurrent.atomic.AtomicInteger r4 = (java.util.concurrent.atomic.AtomicInteger) r4     // Catch: java.lang.Throwable -> L24
            if (r4 == 0) goto L3b
            r4.incrementAndGet()     // Catch: java.lang.Throwable -> L24
        L3b:
            monitor-exit(r3)
            return
        L3d:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L24
            throw r4
    }

    private final void createLRUCacheIfNeeded(int r2) {
            r1 = this;
            if (r2 <= 0) goto L9
            com.apple.android.music.playback.player.cache.MediaAssetCacheControl$createLRUCacheIfNeeded$1 r0 = new com.apple.android.music.playback.player.cache.MediaAssetCacheControl$createLRUCacheIfNeeded$1
            r0.<init>(r2, r1)
            r1.lruCache = r0
        L9:
            return
    }

    private final int getCacheSizeInKBFromContext() {
            r4 = this;
            com.apple.android.music.playback.player.MediaPlayerContext r4 = r4.playerContext
            long r0 = r4.getAssetCacheSize()
            r4 = 1024(0x400, float:1.435E-42)
            long r2 = (long) r4
            long r0 = r0 / r2
            int r4 = (int) r0
            if (r4 >= 0) goto Le
            r4 = 0
        Le:
            return r4
    }

    private final java.lang.String getLruCacheDebugInfo(java.lang.String r9, java.io.File r10) {
            r8 = this;
            android.util.LruCache<java.lang.String, com.apple.android.music.playback.player.cache.MediaAssetCacheControl$CacheAsset> r0 = r8.lruCache
            r1 = 0
            if (r0 == 0) goto Le
            int r0 = r0.maxSize()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto Lf
        Le:
            r0 = r1
        Lf:
            android.util.LruCache<java.lang.String, com.apple.android.music.playback.player.cache.MediaAssetCacheControl$CacheAsset> r2 = r8.lruCache
            if (r2 == 0) goto L1c
            int r2 = r2.size()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L1d
        L1c:
            r2 = r1
        L1d:
            android.util.LruCache<java.lang.String, com.apple.android.music.playback.player.cache.MediaAssetCacheControl$CacheAsset> r3 = r8.lruCache
            if (r3 == 0) goto L2a
            int r3 = r3.createCount()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto L2b
        L2a:
            r3 = r1
        L2b:
            android.util.LruCache<java.lang.String, com.apple.android.music.playback.player.cache.MediaAssetCacheControl$CacheAsset> r4 = r8.lruCache
            if (r4 == 0) goto L38
            int r4 = r4.evictionCount()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            goto L39
        L38:
            r4 = r1
        L39:
            android.util.LruCache<java.lang.String, com.apple.android.music.playback.player.cache.MediaAssetCacheControl$CacheAsset> r5 = r8.lruCache
            if (r5 == 0) goto L46
            int r5 = r5.putCount()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            goto L47
        L46:
            r5 = r1
        L47:
            android.util.LruCache<java.lang.String, com.apple.android.music.playback.player.cache.MediaAssetCacheControl$CacheAsset> r6 = r8.lruCache
            if (r6 == 0) goto L54
            int r6 = r6.hitCount()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            goto L55
        L54:
            r6 = r1
        L55:
            android.util.LruCache<java.lang.String, com.apple.android.music.playback.player.cache.MediaAssetCacheControl$CacheAsset> r8 = r8.lruCache
            if (r8 == 0) goto L61
            int r8 = r8.missCount()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)
        L61:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r7 = "maxSizeInKB = "
            r8.<init>(r7)
            r8.append(r0)
            java.lang.String r0 = " currentSizeInKB = "
            r8.append(r0)
            r8.append(r2)
            java.lang.String r0 = " key = "
            r8.append(r0)
            r8.append(r9)
            java.lang.String r9 = " file = "
            r8.append(r9)
            r8.append(r10)
            java.lang.String r9 = " createCount = "
            r8.append(r9)
            r8.append(r3)
            java.lang.String r9 = " evictionCount = "
            r8.append(r9)
            r8.append(r4)
            java.lang.String r9 = " putCount = "
            r8.append(r9)
            r8.append(r5)
            java.lang.String r9 = " hitCount = "
            r8.append(r9)
            r8.append(r6)
            java.lang.String r9 = " missCount = "
            r8.append(r9)
            r8.append(r1)
            java.lang.String r8 = r8.toString()
            return r8
    }

    private final boolean isFullyCached(com.apple.android.music.playback.model.MediaAssetInfo r1, java.io.File r2) {
            r0 = this;
            java.util.Objects.toString(r1)
            java.util.Objects.toString(r2)
            com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Listener r0 = r0.listener
            if (r0 == 0) goto Lf
            boolean r0 = r0.isFullyCachedAsset(r1, r2)
            return r0
        Lf:
            r0 = 0
            return r0
    }

    private final com.apple.android.music.playback.model.MediaAssetInfo parseMediaAssetInfoFromFile(java.io.File r10) {
            r9 = this;
            java.util.Objects.toString(r10)
            java.lang.String r9 = r10.getParent()
            if (r9 != 0) goto Lf
            com.apple.android.music.playback.model.MediaAssetInfo r9 = new com.apple.android.music.playback.model.MediaAssetInfo
            r9.<init>()
            return r9
        Lf:
            java.lang.String r0 = r10.getPath()
            java.lang.String r1 = "getPath(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.String r1 = java.io.File.separator
            java.util.Locale r2 = java.util.Locale.ROOT
            java.lang.String r3 = "ROOT"
            kotlin.jvm.internal.l.f(r2, r3)
            java.lang.String r3 = "HLS"
            java.lang.String r2 = r3.toLowerCase(r2)
            java.lang.String r3 = "toLowerCase(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r1)
            r3.append(r2)
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r2 = 0
            boolean r0 = Gj.A.F(r0, r1, r2)
            if (r0 == 0) goto L74
            com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData$Companion r10 = com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData.Companion
            java.io.File r0 = new java.io.File
            r0.<init>(r9)
            com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData r9 = r10.deserializing(r0)
            com.apple.android.music.playback.model.MediaAssetInfo r0 = new com.apple.android.music.playback.model.MediaAssetInfo
            java.lang.String r10 = r9.getPlaybackStoreId()
            java.lang.Long r10 = Gj.v.r(r10)
            if (r10 == 0) goto L61
            long r1 = r10.longValue()
            goto L63
        L61:
            r1 = 0
        L63:
            long r3 = r9.getAdamIdLong()
            int r6 = r9.getEndpointType()
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r8 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.UNKNOWN
            java.lang.String r5 = "HLS"
            r7 = 1
            r0.<init>(r1, r3, r5, r6, r7, r8)
            return r0
        L74:
            java.io.File r0 = new java.io.File
            java.lang.String r10 = r10.getName()
            java.lang.String r1 = "getName(...)"
            kotlin.jvm.internal.l.f(r10, r1)
            java.lang.String r1 = "."
            java.lang.String r10 = Gj.A.i0(r10, r1)
            java.lang.String r1 = ".nfo"
            java.lang.String r10 = r10.concat(r1)
            r0.<init>(r9, r10)
            com.apple.android.music.playback.model.MediaAssetInfo r9 = new com.apple.android.music.playback.model.MediaAssetInfo
            r9.<init>()
            java.io.FileInputStream r10 = new java.io.FileInputStream     // Catch: java.io.IOException -> L9b
            r10.<init>(r0)     // Catch: java.io.IOException -> L9b
            r9.readFromInputStream(r10)     // Catch: java.io.IOException -> L9b
        L9b:
            return r9
    }

    public static /* synthetic */ void put$default(com.apple.android.music.playback.player.cache.MediaAssetCacheControl r0, java.lang.String r1, java.io.File r2, boolean r3, int r4, java.lang.Object r5) {
            r4 = r4 & 4
            if (r4 == 0) goto L5
            r3 = 0
        L5:
            r0.put(r1, r2, r3)
            return
    }

    private final synchronized boolean removeAssetIdFromCache(com.apple.android.music.playback.model.MediaAssetInfo r4) {
            r3 = this;
            monitor-enter(r3)
            java.util.Map<java.lang.Long, java.util.concurrent.atomic.AtomicInteger> r0 = r3.cachedIds     // Catch: java.lang.Throwable -> L17
            long r1 = r4.getStoreId()     // Catch: java.lang.Throwable -> L17
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Throwable -> L17
            boolean r0 = r0.containsKey(r1)     // Catch: java.lang.Throwable -> L17
            if (r0 != 0) goto L19
            r4.getStoreId()     // Catch: java.lang.Throwable -> L17
            monitor-exit(r3)
            r3 = 0
            return r3
        L17:
            r4 = move-exception
            goto L4e
        L19:
            java.util.Map<java.lang.Long, java.util.concurrent.atomic.AtomicInteger> r0 = r3.cachedIds     // Catch: java.lang.Throwable -> L17
            long r1 = r4.getStoreId()     // Catch: java.lang.Throwable -> L17
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Throwable -> L17
            java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.Throwable -> L17
            java.util.concurrent.atomic.AtomicInteger r0 = (java.util.concurrent.atomic.AtomicInteger) r0     // Catch: java.lang.Throwable -> L17
            if (r0 == 0) goto L34
            int r0 = r0.decrementAndGet()     // Catch: java.lang.Throwable -> L17
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L17
            goto L35
        L34:
            r0 = 0
        L35:
            if (r0 != 0) goto L38
            goto L4b
        L38:
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L17
            if (r0 != 0) goto L4b
            java.util.Map<java.lang.Long, java.util.concurrent.atomic.AtomicInteger> r0 = r3.cachedIds     // Catch: java.lang.Throwable -> L17
            long r1 = r4.getStoreId()     // Catch: java.lang.Throwable -> L17
            java.lang.Long r4 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Throwable -> L17
            r0.remove(r4)     // Catch: java.lang.Throwable -> L17
        L4b:
            monitor-exit(r3)
            r3 = 1
            return r3
        L4e:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L17
            throw r4
    }

    public final int getMaxSize() {
            r1 = this;
            monitor-enter(r1)
            android.util.LruCache<java.lang.String, com.apple.android.music.playback.player.cache.MediaAssetCacheControl$CacheAsset> r0 = r1.lruCache     // Catch: java.lang.Throwable -> La
            if (r0 == 0) goto Lc
            int r0 = r0.maxSize()     // Catch: java.lang.Throwable -> La
            goto Ld
        La:
            r0 = move-exception
            goto Lf
        Lc:
            r0 = 0
        Ld:
            monitor-exit(r1)
            return r0
        Lf:
            monitor-exit(r1)
            throw r0
    }

    public final boolean hasAsset(long r1) {
            r0 = this;
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.util.Map<java.lang.Long, java.util.concurrent.atomic.AtomicInteger> r0 = r0.cachedIds
            boolean r0 = r0.containsKey(r1)
            return r0
    }

    public final boolean isCacheable() {
            r0 = this;
            int r0 = r0.getMaxSize()
            if (r0 <= 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext.Listener
    public void onAssetCacheSizeChanged() {
            r2 = this;
            monitor-enter(r2)
            int r0 = r2.getCacheSizeInKBFromContext()     // Catch: java.lang.Throwable -> L11
            android.util.LruCache<java.lang.String, com.apple.android.music.playback.player.cache.MediaAssetCacheControl$CacheAsset> r1 = r2.lruCache     // Catch: java.lang.Throwable -> L11
            if (r1 != 0) goto L13
            if (r0 <= 0) goto L13
            r2.createLRUCacheIfNeeded(r0)     // Catch: java.lang.Throwable -> L11
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L11
            goto L39
        L11:
            r0 = move-exception
            goto L3b
        L13:
            if (r0 != 0) goto L27
            if (r1 == 0) goto L1a
            r1.evictAll()     // Catch: java.lang.Throwable -> L11
        L1a:
            com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Listener r0 = r2.listener     // Catch: java.lang.Throwable -> L11
            if (r0 == 0) goto L21
            r0.onCacheDisabled()     // Catch: java.lang.Throwable -> L11
        L21:
            r0 = 0
            r2.lruCache = r0     // Catch: java.lang.Throwable -> L11
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L11
            goto L39
        L27:
            int r1 = r2.getMaxSize()     // Catch: java.lang.Throwable -> L11
            if (r0 == r1) goto L37
            r2.getMaxSize()     // Catch: java.lang.Throwable -> L11
            android.util.LruCache<java.lang.String, com.apple.android.music.playback.player.cache.MediaAssetCacheControl$CacheAsset> r1 = r2.lruCache     // Catch: java.lang.Throwable -> L11
            if (r1 == 0) goto L39
            r1.resize(r0)     // Catch: java.lang.Throwable -> L11
        L37:
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L11
        L39:
            monitor-exit(r2)
            return
        L3b:
            monitor-exit(r2)
            throw r0
    }

    public final void put(java.lang.String r8, java.io.File r9, boolean r10) {
            r7 = this;
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "assetFile"
            kotlin.jvm.internal.l.g(r9, r0)
            monitor-enter(r7)
            com.apple.android.music.playback.player.cache.MediaAssetCacheUtil$Companion r0 = com.apple.android.music.playback.player.cache.MediaAssetCacheUtil.Companion     // Catch: java.lang.Throwable -> L29
            boolean r1 = r0.isInfoFile(r8)     // Catch: java.lang.Throwable -> L29
            if (r1 != 0) goto Lad
            boolean r0 = r0.isHlsManifestFile(r8)     // Catch: java.lang.Throwable -> L29
            if (r0 != 0) goto Lad
            boolean r0 = r7.isCacheable()     // Catch: java.lang.Throwable -> L29
            if (r0 == 0) goto Lad
            r0 = 1024(0x400, float:1.435E-42)
            android.util.LruCache<java.lang.String, com.apple.android.music.playback.player.cache.MediaAssetCacheControl$CacheAsset> r1 = r7.lruCache     // Catch: java.lang.Throwable -> L29 java.lang.IllegalStateException -> L2c
            if (r1 == 0) goto L2e
            r1.size()     // Catch: java.lang.Throwable -> L29 java.lang.IllegalStateException -> L2c
            goto L2e
        L29:
            r8 = move-exception
            goto Lb1
        L2c:
            r10 = move-exception
            goto L81
        L2e:
            android.util.LruCache<java.lang.String, com.apple.android.music.playback.player.cache.MediaAssetCacheControl$CacheAsset> r1 = r7.lruCache     // Catch: java.lang.Throwable -> L29 java.lang.IllegalStateException -> L2c
            if (r1 == 0) goto L43
            com.apple.android.music.playback.player.cache.MediaAssetCacheControl$CacheAsset r2 = new com.apple.android.music.playback.player.cache.MediaAssetCacheControl$CacheAsset     // Catch: java.lang.Throwable -> L29 java.lang.IllegalStateException -> L2c
            long r3 = r9.length()     // Catch: java.lang.Throwable -> L29 java.lang.IllegalStateException -> L2c
            long r5 = (long) r0     // Catch: java.lang.Throwable -> L29 java.lang.IllegalStateException -> L2c
            long r3 = r3 / r5
            r2.<init>(r3, r9)     // Catch: java.lang.Throwable -> L29 java.lang.IllegalStateException -> L2c
            java.lang.Object r1 = r1.put(r8, r2)     // Catch: java.lang.Throwable -> L29 java.lang.IllegalStateException -> L2c
            com.apple.android.music.playback.player.cache.MediaAssetCacheControl$CacheAsset r1 = (com.apple.android.music.playback.player.cache.MediaAssetCacheControl.CacheAsset) r1     // Catch: java.lang.Throwable -> L29 java.lang.IllegalStateException -> L2c
        L43:
            r9.getName()     // Catch: java.lang.Throwable -> L29 java.lang.IllegalStateException -> L2c
            long r1 = r9.length()     // Catch: java.lang.Throwable -> L29 java.lang.IllegalStateException -> L2c
            long r3 = (long) r0     // Catch: java.lang.Throwable -> L29 java.lang.IllegalStateException -> L2c
            long r1 = r1 / r3
            android.util.LruCache<java.lang.String, com.apple.android.music.playback.player.cache.MediaAssetCacheControl$CacheAsset> r1 = r7.lruCache     // Catch: java.lang.Throwable -> L29 java.lang.IllegalStateException -> L2c
            if (r1 == 0) goto L53
            r1.size()     // Catch: java.lang.Throwable -> L29 java.lang.IllegalStateException -> L2c
        L53:
            com.apple.android.music.playback.model.MediaAssetInfo r1 = r7.parseMediaAssetInfoFromFile(r9)     // Catch: java.lang.Throwable -> L29 java.lang.IllegalStateException -> L2c
            boolean r2 = r7.isFullyCached(r1, r9)     // Catch: java.lang.Throwable -> L29 java.lang.IllegalStateException -> L2c
            if (r2 == 0) goto Lad
            r7.addAssetIdToCache(r1)     // Catch: java.lang.Throwable -> L29 java.lang.IllegalStateException -> L2c
            r7.getLruCacheDebugInfo(r8, r9)     // Catch: java.lang.Throwable -> L29 java.lang.IllegalStateException -> L2c
            java.util.Objects.toString(r1)     // Catch: java.lang.Throwable -> L29 java.lang.IllegalStateException -> L2c
            int r2 = r1.getEndpointType()     // Catch: java.lang.Throwable -> L29 java.lang.IllegalStateException -> L2c
            if (r2 == 0) goto Lad
            com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Listener r2 = r7.listener     // Catch: java.lang.Throwable -> L29 java.lang.IllegalStateException -> L2c
            if (r2 == 0) goto L76
            com.apple.android.music.playback.model.AudioQuality r2 = r2.getCachedAssetAudioQuality(r1, r9)     // Catch: java.lang.Throwable -> L29 java.lang.IllegalStateException -> L2c
            if (r2 != 0) goto L78
        L76:
            com.apple.android.music.playback.model.AudioQuality r2 = com.apple.android.music.playback.model.AudioQuality.NONE     // Catch: java.lang.Throwable -> L29 java.lang.IllegalStateException -> L2c
        L78:
            com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Listener r3 = r7.listener     // Catch: java.lang.Throwable -> L29 java.lang.IllegalStateException -> L2c
            if (r3 == 0) goto Lad
            r4 = 1
            r3.onMediaAssetCacheUpdated(r1, r2, r4, r10)     // Catch: java.lang.Throwable -> L29 java.lang.IllegalStateException -> L2c
            goto Lad
        L81:
            long r1 = r9.length()     // Catch: java.lang.Throwable -> L29
            long r3 = (long) r0     // Catch: java.lang.Throwable -> L29
            long r1 = r1 / r3
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L29
            java.lang.String r8 = r7.getLruCacheDebugInfo(r8, r9)     // Catch: java.lang.Throwable -> L29
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L29
            r9.<init>()     // Catch: java.lang.Throwable -> L29
            r9.append(r10)     // Catch: java.lang.Throwable -> L29
            java.lang.String r3 = ".message; extra info: fileSizeInKB = "
            r9.append(r3)     // Catch: java.lang.Throwable -> L29
            r9.append(r1)     // Catch: java.lang.Throwable -> L29
            java.lang.String r1 = " "
            r9.append(r1)     // Catch: java.lang.Throwable -> L29
            r9.append(r8)     // Catch: java.lang.Throwable -> L29
            java.lang.String r8 = r9.toString()     // Catch: java.lang.Throwable -> L29
            r0.<init>(r8, r10)     // Catch: java.lang.Throwable -> L29
            throw r0     // Catch: java.lang.Throwable -> L29
        Lad:
            kotlin.Unit r8 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L29
            monitor-exit(r7)
            return
        Lb1:
            monitor-exit(r7)
            throw r8
    }

    public final void remove(java.lang.String r5, java.io.File r6) {
            r4 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r6, r0)
            monitor-enter(r4)
            com.apple.android.music.playback.player.cache.MediaAssetCacheUtil$Companion r0 = com.apple.android.music.playback.player.cache.MediaAssetCacheUtil.Companion     // Catch: java.lang.Throwable -> L27
            boolean r1 = r0.isInfoFile(r5)     // Catch: java.lang.Throwable -> L27
            if (r1 != 0) goto L67
            boolean r0 = r0.isHlsManifestFile(r5)     // Catch: java.lang.Throwable -> L27
            if (r0 != 0) goto L67
            boolean r0 = r4.isCacheable()     // Catch: java.lang.Throwable -> L27
            if (r0 == 0) goto L67
            android.util.LruCache<java.lang.String, com.apple.android.music.playback.player.cache.MediaAssetCacheControl$CacheAsset> r0 = r4.lruCache     // Catch: java.lang.Throwable -> L27 java.lang.IllegalStateException -> L29
            if (r0 == 0) goto L2b
            r0.size()     // Catch: java.lang.Throwable -> L27 java.lang.IllegalStateException -> L29
            goto L2b
        L27:
            r5 = move-exception
            goto L6b
        L29:
            r6 = move-exception
            goto L48
        L2b:
            android.util.LruCache<java.lang.String, com.apple.android.music.playback.player.cache.MediaAssetCacheControl$CacheAsset> r0 = r4.lruCache     // Catch: java.lang.Throwable -> L27 java.lang.IllegalStateException -> L29
            if (r0 == 0) goto L35
            java.lang.Object r0 = r0.remove(r5)     // Catch: java.lang.Throwable -> L27 java.lang.IllegalStateException -> L29
            com.apple.android.music.playback.player.cache.MediaAssetCacheControl$CacheAsset r0 = (com.apple.android.music.playback.player.cache.MediaAssetCacheControl.CacheAsset) r0     // Catch: java.lang.Throwable -> L27 java.lang.IllegalStateException -> L29
        L35:
            r6.getName()     // Catch: java.lang.Throwable -> L27 java.lang.IllegalStateException -> L29
            long r0 = r6.length()     // Catch: java.lang.Throwable -> L27 java.lang.IllegalStateException -> L29
            r6 = 1024(0x400, float:1.435E-42)
            long r2 = (long) r6     // Catch: java.lang.Throwable -> L27 java.lang.IllegalStateException -> L29
            long r0 = r0 / r2
            android.util.LruCache<java.lang.String, com.apple.android.music.playback.player.cache.MediaAssetCacheControl$CacheAsset> r6 = r4.lruCache     // Catch: java.lang.Throwable -> L27 java.lang.IllegalStateException -> L29
            if (r6 == 0) goto L67
            r6.size()     // Catch: java.lang.Throwable -> L27 java.lang.IllegalStateException -> L29
            goto L67
        L48:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L27
            r1 = 0
            java.lang.String r5 = r4.getLruCacheDebugInfo(r5, r1)     // Catch: java.lang.Throwable -> L27
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L27
            r1.<init>()     // Catch: java.lang.Throwable -> L27
            r1.append(r6)     // Catch: java.lang.Throwable -> L27
            java.lang.String r2 = ".message; extra info: "
            r1.append(r2)     // Catch: java.lang.Throwable -> L27
            r1.append(r5)     // Catch: java.lang.Throwable -> L27
            java.lang.String r5 = r1.toString()     // Catch: java.lang.Throwable -> L27
            r0.<init>(r5, r6)     // Catch: java.lang.Throwable -> L27
            throw r0     // Catch: java.lang.Throwable -> L27
        L67:
            kotlin.Unit r5 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L27
            monitor-exit(r4)
            return
        L6b:
            monitor-exit(r4)
            throw r5
    }

    public final void setListener(com.apple.android.music.playback.player.cache.MediaAssetCacheManager.Listener r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.listener = r2
            return
    }

    public final void touch(java.lang.String r5) {
            r4 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r5, r0)
            monitor-enter(r4)
            com.apple.android.music.playback.player.cache.MediaAssetCacheUtil$Companion r0 = com.apple.android.music.playback.player.cache.MediaAssetCacheUtil.Companion     // Catch: java.lang.Throwable -> L2a
            boolean r1 = r0.isInfoFile(r5)     // Catch: java.lang.Throwable -> L2a
            if (r1 != 0) goto L47
            boolean r0 = r0.isHlsManifestFile(r5)     // Catch: java.lang.Throwable -> L2a
            if (r0 != 0) goto L47
            boolean r0 = r4.isCacheable()     // Catch: java.lang.Throwable -> L2a
            if (r0 == 0) goto L47
            r0 = 0
            java.lang.String r0 = r4.getLruCacheDebugInfo(r5, r0)     // Catch: java.lang.Throwable -> L2a
            android.util.LruCache<java.lang.String, com.apple.android.music.playback.player.cache.MediaAssetCacheControl$CacheAsset> r1 = r4.lruCache     // Catch: java.lang.Throwable -> L2a java.lang.IllegalStateException -> L2c
            if (r1 == 0) goto L47
            java.lang.Object r5 = r1.get(r5)     // Catch: java.lang.Throwable -> L2a java.lang.IllegalStateException -> L2c
            com.apple.android.music.playback.player.cache.MediaAssetCacheControl$CacheAsset r5 = (com.apple.android.music.playback.player.cache.MediaAssetCacheControl.CacheAsset) r5     // Catch: java.lang.Throwable -> L2a java.lang.IllegalStateException -> L2c
            goto L47
        L2a:
            r5 = move-exception
            goto L4b
        L2c:
            r5 = move-exception
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L2a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2a
            r2.<init>()     // Catch: java.lang.Throwable -> L2a
            r2.append(r5)     // Catch: java.lang.Throwable -> L2a
            java.lang.String r3 = ".message; extra info: "
            r2.append(r3)     // Catch: java.lang.Throwable -> L2a
            r2.append(r0)     // Catch: java.lang.Throwable -> L2a
            java.lang.String r0 = r2.toString()     // Catch: java.lang.Throwable -> L2a
            r1.<init>(r0, r5)     // Catch: java.lang.Throwable -> L2a
            throw r1     // Catch: java.lang.Throwable -> L2a
        L47:
            kotlin.Unit r5 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r4)
            return
        L4b:
            monitor-exit(r4)
            throw r5
    }
}
