package com.google.android.exoplayer2.upstream.cache;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class SimpleCache implements com.google.android.exoplayer2.upstream.cache.Cache {
    private static final int SUBDIRECTORY_COUNT = 10;
    private static final java.lang.String TAG = "SimpleCache";
    private static final java.lang.String UID_FILE_SUFFIX = ".uid";
    private static final java.util.HashSet<java.io.File> lockedCacheDirs = null;
    private final java.io.File cacheDir;
    private final com.google.android.exoplayer2.upstream.cache.CachedContentIndex contentIndex;
    private final com.google.android.exoplayer2.upstream.cache.CacheEvictor evictor;
    private final com.google.android.exoplayer2.upstream.cache.CacheFileMetadataIndex fileIndex;
    private com.google.android.exoplayer2.upstream.cache.Cache.CacheException initializationException;
    private final java.util.HashMap<java.lang.String, java.util.ArrayList<com.google.android.exoplayer2.upstream.cache.Cache.Listener>> listeners;
    private final java.util.Random random;
    private boolean released;
    private long totalSpace;
    private final boolean touchCacheSpans;
    private long uid;


    static {
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            com.google.android.exoplayer2.upstream.cache.SimpleCache.lockedCacheDirs = r0
            return
    }

    @java.lang.Deprecated
    public SimpleCache(java.io.File r3, com.google.android.exoplayer2.upstream.cache.CacheEvictor r4) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r3, r4, r0, r1)
            return
    }

    public SimpleCache(java.io.File r8, com.google.android.exoplayer2.upstream.cache.CacheEvictor r9, com.google.android.exoplayer2.database.DatabaseProvider r10) {
            r7 = this;
            r5 = 0
            r6 = 0
            r4 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public SimpleCache(java.io.File r7, com.google.android.exoplayer2.upstream.cache.CacheEvictor r8, com.google.android.exoplayer2.database.DatabaseProvider r9, byte[] r10, boolean r11, boolean r12) {
            r6 = this;
            com.google.android.exoplayer2.upstream.cache.CachedContentIndex r0 = new com.google.android.exoplayer2.upstream.cache.CachedContentIndex
            r2 = r7
            r1 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5)
            if (r1 == 0) goto L14
            if (r5 != 0) goto L14
            com.google.android.exoplayer2.upstream.cache.CacheFileMetadataIndex r7 = new com.google.android.exoplayer2.upstream.cache.CacheFileMetadataIndex
            r7.<init>(r1)
            goto L15
        L14:
            r7 = 0
        L15:
            r6.<init>(r2, r8, r0, r7)
            return
    }

    public SimpleCache(java.io.File r2, com.google.android.exoplayer2.upstream.cache.CacheEvictor r3, com.google.android.exoplayer2.upstream.cache.CachedContentIndex r4, com.google.android.exoplayer2.upstream.cache.CacheFileMetadataIndex r5) {
            r1 = this;
            r1.<init>()
            boolean r0 = lockFolder(r2)
            if (r0 == 0) goto L3c
            r1.cacheDir = r2
            r1.evictor = r3
            r1.contentIndex = r4
            r1.fileIndex = r5
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r1.listeners = r2
            java.util.Random r2 = new java.util.Random
            r2.<init>()
            r1.random = r2
            boolean r2 = r3.requiresCacheSpanTouches()
            r1.touchCacheSpans = r2
            r2 = -1
            r1.uid = r2
            android.os.ConditionVariable r2 = new android.os.ConditionVariable
            r2.<init>()
            com.google.android.exoplayer2.upstream.cache.SimpleCache$1 r3 = new com.google.android.exoplayer2.upstream.cache.SimpleCache$1
            java.lang.String r4 = "SimpleCache.initialize()"
            r3.<init>(r1, r4, r2)
            r3.start()
            r2.block()
            return
        L3c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r3 = "Another SimpleCache instance uses the folder: "
            java.lang.String r2 = J3.G.b(r2, r3)
            r1.<init>(r2)
            throw r1
    }

    @java.lang.Deprecated
    public SimpleCache(java.io.File r2, com.google.android.exoplayer2.upstream.cache.CacheEvictor r3, byte[] r4) {
            r1 = this;
            if (r4 == 0) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            r1.<init>(r2, r3, r4, r0)
            return
    }

    @java.lang.Deprecated
    public SimpleCache(java.io.File r8, com.google.android.exoplayer2.upstream.cache.CacheEvictor r9, byte[] r10, boolean r11) {
            r7 = this;
            r3 = 0
            r6 = 1
            r0 = r7
            r1 = r8
            r2 = r9
            r4 = r10
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public static /* synthetic */ void access$000(com.google.android.exoplayer2.upstream.cache.SimpleCache r0) {
            r0.initialize()
            return
    }

    public static /* synthetic */ com.google.android.exoplayer2.upstream.cache.CacheEvictor access$100(com.google.android.exoplayer2.upstream.cache.SimpleCache r0) {
            com.google.android.exoplayer2.upstream.cache.CacheEvictor r0 = r0.evictor
            return r0
    }

    private void addSpan(com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan r5) {
            r4 = this;
            com.google.android.exoplayer2.upstream.cache.CachedContentIndex r0 = r4.contentIndex
            java.lang.String r1 = r5.key
            com.google.android.exoplayer2.upstream.cache.CachedContent r0 = r0.getOrAdd(r1)
            r0.addSpan(r5)
            long r0 = r4.totalSpace
            long r2 = r5.length
            long r0 = r0 + r2
            r4.totalSpace = r0
            r4.notifySpanAdded(r5)
            return
    }

    private static long createUid(java.io.File r5) throws java.io.IOException {
            java.security.SecureRandom r0 = new java.security.SecureRandom
            r0.<init>()
            long r0 = r0.nextLong()
            r2 = -9223372036854775808
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto L12
            r0 = 0
            goto L16
        L12:
            long r0 = java.lang.Math.abs(r0)
        L16:
            r2 = 16
            java.lang.String r2 = java.lang.Long.toString(r0, r2)
            java.io.File r3 = new java.io.File
            java.lang.String r4 = ".uid"
            java.lang.String r2 = A.c.d(r2, r4)
            r3.<init>(r5, r2)
            boolean r5 = r3.createNewFile()
            if (r5 == 0) goto L2e
            return r0
        L2e:
            java.io.IOException r5 = new java.io.IOException
            java.lang.String r0 = "Failed to create UID file: "
            java.lang.String r0 = J3.G.b(r3, r0)
            r5.<init>(r0)
            throw r5
    }

    public static void delete(java.io.File r6, com.google.android.exoplayer2.database.DatabaseProvider r7) {
            java.lang.String r0 = "Failed to delete file metadata: "
            java.lang.String r1 = "SimpleCache"
            boolean r2 = r6.exists()
            if (r2 != 0) goto Lb
            return
        Lb:
            java.io.File[] r2 = r6.listFiles()
            if (r2 != 0) goto L15
            r6.delete()
            return
        L15:
            if (r7 == 0) goto L47
            long r2 = loadUid(r2)
            r4 = -1
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 == 0) goto L47
            com.google.android.exoplayer2.upstream.cache.CacheFileMetadataIndex.delete(r7, r2)     // Catch: com.google.android.exoplayer2.database.DatabaseIOException -> L25
            goto L34
        L25:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r0)
            r4.append(r2)
            java.lang.String r4 = r4.toString()
            com.google.android.exoplayer2.util.Log.w(r1, r4)
        L34:
            com.google.android.exoplayer2.upstream.cache.CachedContentIndex.delete(r7, r2)     // Catch: com.google.android.exoplayer2.database.DatabaseIOException -> L38
            goto L47
        L38:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>(r0)
            r7.append(r2)
            java.lang.String r7 = r7.toString()
            com.google.android.exoplayer2.util.Log.w(r1, r7)
        L47:
            com.google.android.exoplayer2.util.Util.recursiveDelete(r6)
            return
    }

    private com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan getSpan(java.lang.String r6, long r7) {
            r5 = this;
            com.google.android.exoplayer2.upstream.cache.CachedContentIndex r0 = r5.contentIndex
            com.google.android.exoplayer2.upstream.cache.CachedContent r0 = r0.get(r6)
            if (r0 != 0) goto Ld
            com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan r5 = com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan.createOpenHole(r6, r7)
            return r5
        Ld:
            com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan r6 = r0.getSpan(r7)
            boolean r1 = r6.isCached
            if (r1 == 0) goto L25
            java.io.File r1 = r6.file
            long r1 = r1.length()
            long r3 = r6.length
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L25
            r5.removeStaleSpans()
            goto Ld
        L25:
            return r6
    }

    private void initialize() {
            r6 = this;
            java.io.File r0 = r6.cacheDir
            boolean r0 = r0.exists()
            java.lang.String r1 = "SimpleCache"
            if (r0 != 0) goto L2d
            java.io.File r0 = r6.cacheDir
            boolean r0 = r0.mkdirs()
            if (r0 != 0) goto L2d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Failed to create cache directory: "
            r0.<init>(r2)
            java.io.File r2 = r6.cacheDir
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            com.google.android.exoplayer2.util.Log.e(r1, r0)
            com.google.android.exoplayer2.upstream.cache.Cache$CacheException r1 = new com.google.android.exoplayer2.upstream.cache.Cache$CacheException
            r1.<init>(r0)
            r6.initializationException = r1
            return
        L2d:
            java.io.File r0 = r6.cacheDir
            java.io.File[] r0 = r0.listFiles()
            if (r0 != 0) goto L50
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Failed to list cache directory files: "
            r0.<init>(r2)
            java.io.File r2 = r6.cacheDir
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            com.google.android.exoplayer2.util.Log.e(r1, r0)
            com.google.android.exoplayer2.upstream.cache.Cache$CacheException r1 = new com.google.android.exoplayer2.upstream.cache.Cache$CacheException
            r1.<init>(r0)
            r6.initializationException = r1
            return
        L50:
            long r2 = loadUid(r0)
            r6.uid = r2
            r4 = -1
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L81
            java.io.File r2 = r6.cacheDir     // Catch: java.io.IOException -> L65
            long r2 = createUid(r2)     // Catch: java.io.IOException -> L65
            r6.uid = r2     // Catch: java.io.IOException -> L65
            goto L81
        L65:
            r0 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Failed to create cache UID: "
            r2.<init>(r3)
            java.io.File r3 = r6.cacheDir
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.google.android.exoplayer2.util.Log.e(r1, r2, r0)
            com.google.android.exoplayer2.upstream.cache.Cache$CacheException r1 = new com.google.android.exoplayer2.upstream.cache.Cache$CacheException
            r1.<init>(r2, r0)
            r6.initializationException = r1
            return
        L81:
            com.google.android.exoplayer2.upstream.cache.CachedContentIndex r2 = r6.contentIndex     // Catch: java.io.IOException -> La7
            long r3 = r6.uid     // Catch: java.io.IOException -> La7
            r2.initialize(r3)     // Catch: java.io.IOException -> La7
            com.google.android.exoplayer2.upstream.cache.CacheFileMetadataIndex r2 = r6.fileIndex     // Catch: java.io.IOException -> La7
            r3 = 1
            if (r2 == 0) goto La9
            long r4 = r6.uid     // Catch: java.io.IOException -> La7
            r2.initialize(r4)     // Catch: java.io.IOException -> La7
            com.google.android.exoplayer2.upstream.cache.CacheFileMetadataIndex r2 = r6.fileIndex     // Catch: java.io.IOException -> La7
            java.util.Map r2 = r2.getAll()     // Catch: java.io.IOException -> La7
            java.io.File r4 = r6.cacheDir     // Catch: java.io.IOException -> La7
            r6.loadDirectory(r4, r3, r0, r2)     // Catch: java.io.IOException -> La7
            com.google.android.exoplayer2.upstream.cache.CacheFileMetadataIndex r0 = r6.fileIndex     // Catch: java.io.IOException -> La7
            java.util.Set r2 = r2.keySet()     // Catch: java.io.IOException -> La7
            r0.removeAll(r2)     // Catch: java.io.IOException -> La7
            goto Laf
        La7:
            r0 = move-exception
            goto Lc1
        La9:
            java.io.File r2 = r6.cacheDir     // Catch: java.io.IOException -> La7
            r4 = 0
            r6.loadDirectory(r2, r3, r0, r4)     // Catch: java.io.IOException -> La7
        Laf:
            com.google.android.exoplayer2.upstream.cache.CachedContentIndex r0 = r6.contentIndex
            r0.removeEmpty()
            com.google.android.exoplayer2.upstream.cache.CachedContentIndex r6 = r6.contentIndex     // Catch: java.io.IOException -> Lba
            r6.store()     // Catch: java.io.IOException -> Lba
            return
        Lba:
            r6 = move-exception
            java.lang.String r0 = "Storing index file failed"
            com.google.android.exoplayer2.util.Log.e(r1, r0, r6)
            return
        Lc1:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Failed to initialize cache indices: "
            r2.<init>(r3)
            java.io.File r3 = r6.cacheDir
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.google.android.exoplayer2.util.Log.e(r1, r2, r0)
            com.google.android.exoplayer2.upstream.cache.Cache$CacheException r1 = new com.google.android.exoplayer2.upstream.cache.Cache$CacheException
            r1.<init>(r2, r0)
            r6.initializationException = r1
            return
    }

    public static synchronized boolean isCacheFolderLocked(java.io.File r2) {
            java.lang.Class<com.google.android.exoplayer2.upstream.cache.SimpleCache> r0 = com.google.android.exoplayer2.upstream.cache.SimpleCache.class
            monitor-enter(r0)
            java.util.HashSet<java.io.File> r1 = com.google.android.exoplayer2.upstream.cache.SimpleCache.lockedCacheDirs     // Catch: java.lang.Throwable -> Lf
            java.io.File r2 = r2.getAbsoluteFile()     // Catch: java.lang.Throwable -> Lf
            boolean r2 = r1.contains(r2)     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)
            return r2
        Lf:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r2
    }

    private void loadDirectory(java.io.File r9, boolean r10, java.io.File[] r11, java.util.Map<java.lang.String, com.google.android.exoplayer2.upstream.cache.CacheFileMetadata> r12) {
            r8 = this;
            if (r11 == 0) goto L62
            int r0 = r11.length
            if (r0 != 0) goto L6
            goto L62
        L6:
            int r9 = r11.length
            r0 = 0
            r1 = r0
        L9:
            if (r1 >= r9) goto L67
            r2 = r11[r1]
            java.lang.String r3 = r2.getName()
            if (r10 == 0) goto L24
            r4 = 46
            int r4 = r3.indexOf(r4)
            r5 = -1
            if (r4 != r5) goto L24
            java.io.File[] r3 = r2.listFiles()
            r8.loadDirectory(r2, r0, r3, r12)
            goto L5f
        L24:
            if (r10 == 0) goto L35
            boolean r4 = com.google.android.exoplayer2.upstream.cache.CachedContentIndex.isIndexFile(r3)
            if (r4 != 0) goto L5f
            java.lang.String r4 = ".uid"
            boolean r4 = r3.endsWith(r4)
            if (r4 == 0) goto L35
            goto L5f
        L35:
            if (r12 == 0) goto L3e
            java.lang.Object r3 = r12.remove(r3)
            com.google.android.exoplayer2.upstream.cache.CacheFileMetadata r3 = (com.google.android.exoplayer2.upstream.cache.CacheFileMetadata) r3
            goto L3f
        L3e:
            r3 = 0
        L3f:
            if (r3 == 0) goto L48
            long r4 = r3.length
            long r6 = r3.lastTouchTimestamp
        L45:
            r3 = r4
            r5 = r6
            goto L50
        L48:
            r4 = -1
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            goto L45
        L50:
            com.google.android.exoplayer2.upstream.cache.CachedContentIndex r7 = r8.contentIndex
            com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan r3 = com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan.createCacheEntry(r2, r3, r5, r7)
            if (r3 == 0) goto L5c
            r8.addSpan(r3)
            goto L5f
        L5c:
            r2.delete()
        L5f:
            int r1 = r1 + 1
            goto L9
        L62:
            if (r10 != 0) goto L67
            r9.delete()
        L67:
            return
    }

    private static long loadUid(java.io.File[] r5) {
            int r0 = r5.length
            r1 = 0
        L2:
            if (r1 >= r0) goto L30
            r2 = r5[r1]
            java.lang.String r3 = r2.getName()
            java.lang.String r4 = ".uid"
            boolean r4 = r3.endsWith(r4)
            if (r4 == 0) goto L2d
            long r0 = parseUid(r3)     // Catch: java.lang.NumberFormatException -> L17
            return r0
        L17:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Malformed UID file: "
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r3 = r3.toString()
            java.lang.String r4 = "SimpleCache"
            com.google.android.exoplayer2.util.Log.e(r4, r3)
            r2.delete()
        L2d:
            int r1 = r1 + 1
            goto L2
        L30:
            r0 = -1
            return r0
    }

    private static synchronized boolean lockFolder(java.io.File r2) {
            java.lang.Class<com.google.android.exoplayer2.upstream.cache.SimpleCache> r0 = com.google.android.exoplayer2.upstream.cache.SimpleCache.class
            monitor-enter(r0)
            java.util.HashSet<java.io.File> r1 = com.google.android.exoplayer2.upstream.cache.SimpleCache.lockedCacheDirs     // Catch: java.lang.Throwable -> Lf
            java.io.File r2 = r2.getAbsoluteFile()     // Catch: java.lang.Throwable -> Lf
            boolean r2 = r1.add(r2)     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)
            return r2
        Lf:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r2
    }

    private void notifySpanAdded(com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan r4) {
            r3 = this;
            java.util.HashMap<java.lang.String, java.util.ArrayList<com.google.android.exoplayer2.upstream.cache.Cache$Listener>> r0 = r3.listeners
            java.lang.String r1 = r4.key
            java.lang.Object r0 = r0.get(r1)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            if (r0 == 0) goto L20
            int r1 = r0.size()
            int r1 = r1 + (-1)
        L12:
            if (r1 < 0) goto L20
            java.lang.Object r2 = r0.get(r1)
            com.google.android.exoplayer2.upstream.cache.Cache$Listener r2 = (com.google.android.exoplayer2.upstream.cache.Cache.Listener) r2
            r2.onSpanAdded(r3, r4)
            int r1 = r1 + (-1)
            goto L12
        L20:
            com.google.android.exoplayer2.upstream.cache.CacheEvictor r0 = r3.evictor
            r0.onSpanAdded(r3, r4)
            return
    }

    private void notifySpanRemoved(com.google.android.exoplayer2.upstream.cache.CacheSpan r4) {
            r3 = this;
            java.util.HashMap<java.lang.String, java.util.ArrayList<com.google.android.exoplayer2.upstream.cache.Cache$Listener>> r0 = r3.listeners
            java.lang.String r1 = r4.key
            java.lang.Object r0 = r0.get(r1)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            if (r0 == 0) goto L20
            int r1 = r0.size()
            int r1 = r1 + (-1)
        L12:
            if (r1 < 0) goto L20
            java.lang.Object r2 = r0.get(r1)
            com.google.android.exoplayer2.upstream.cache.Cache$Listener r2 = (com.google.android.exoplayer2.upstream.cache.Cache.Listener) r2
            r2.onSpanRemoved(r3, r4)
            int r1 = r1 + (-1)
            goto L12
        L20:
            com.google.android.exoplayer2.upstream.cache.CacheEvictor r0 = r3.evictor
            r0.onSpanRemoved(r3, r4)
            return
    }

    private void notifySpanTouched(com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan r4, com.google.android.exoplayer2.upstream.cache.CacheSpan r5) {
            r3 = this;
            java.util.HashMap<java.lang.String, java.util.ArrayList<com.google.android.exoplayer2.upstream.cache.Cache$Listener>> r0 = r3.listeners
            java.lang.String r1 = r4.key
            java.lang.Object r0 = r0.get(r1)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            if (r0 == 0) goto L20
            int r1 = r0.size()
            int r1 = r1 + (-1)
        L12:
            if (r1 < 0) goto L20
            java.lang.Object r2 = r0.get(r1)
            com.google.android.exoplayer2.upstream.cache.Cache$Listener r2 = (com.google.android.exoplayer2.upstream.cache.Cache.Listener) r2
            r2.onSpanTouched(r3, r4, r5)
            int r1 = r1 + (-1)
            goto L12
        L20:
            com.google.android.exoplayer2.upstream.cache.CacheEvictor r0 = r3.evictor
            r0.onSpanTouched(r3, r4, r5)
            return
    }

    private static long parseUid(java.lang.String r2) {
            r0 = 46
            int r0 = r2.indexOf(r0)
            r1 = 0
            java.lang.String r2 = r2.substring(r1, r0)
            r0 = 16
            long r0 = java.lang.Long.parseLong(r2, r0)
            return r0
    }

    private void removeSpanInternal(com.google.android.exoplayer2.upstream.cache.CacheSpan r6) {
            r5 = this;
            com.google.android.exoplayer2.upstream.cache.CachedContentIndex r0 = r5.contentIndex
            java.lang.String r1 = r6.key
            com.google.android.exoplayer2.upstream.cache.CachedContent r0 = r0.get(r1)
            if (r0 == 0) goto L39
            boolean r1 = r0.removeSpan(r6)
            if (r1 != 0) goto L11
            goto L39
        L11:
            long r1 = r5.totalSpace
            long r3 = r6.length
            long r1 = r1 - r3
            r5.totalSpace = r1
            com.google.android.exoplayer2.upstream.cache.CacheFileMetadataIndex r1 = r5.fileIndex
            if (r1 == 0) goto L2f
            java.io.File r1 = r6.file
            java.lang.String r1 = r1.getName()
            com.google.android.exoplayer2.upstream.cache.CacheFileMetadataIndex r2 = r5.fileIndex     // Catch: java.io.IOException -> L28
            r2.remove(r1)     // Catch: java.io.IOException -> L28
            goto L2f
        L28:
            java.lang.String r2 = "Failed to remove file index entry for: "
            java.lang.String r3 = "SimpleCache"
            C3.C0993k.i(r2, r1, r3)
        L2f:
            com.google.android.exoplayer2.upstream.cache.CachedContentIndex r1 = r5.contentIndex
            java.lang.String r0 = r0.key
            r1.maybeRemove(r0)
            r5.notifySpanRemoved(r6)
        L39:
            return
    }

    private void removeStaleSpans() {
            r8 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.google.android.exoplayer2.upstream.cache.CachedContentIndex r1 = r8.contentIndex
            java.util.Collection r1 = r1.getAll()
            java.util.Iterator r1 = r1.iterator()
        Lf:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L3f
            java.lang.Object r2 = r1.next()
            com.google.android.exoplayer2.upstream.cache.CachedContent r2 = (com.google.android.exoplayer2.upstream.cache.CachedContent) r2
            java.util.TreeSet r2 = r2.getSpans()
            java.util.Iterator r2 = r2.iterator()
        L23:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto Lf
            java.lang.Object r3 = r2.next()
            com.google.android.exoplayer2.upstream.cache.CacheSpan r3 = (com.google.android.exoplayer2.upstream.cache.CacheSpan) r3
            java.io.File r4 = r3.file
            long r4 = r4.length()
            long r6 = r3.length
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 == 0) goto L23
            r0.add(r3)
            goto L23
        L3f:
            r1 = 0
        L40:
            int r2 = r0.size()
            if (r1 >= r2) goto L52
            java.lang.Object r2 = r0.get(r1)
            com.google.android.exoplayer2.upstream.cache.CacheSpan r2 = (com.google.android.exoplayer2.upstream.cache.CacheSpan) r2
            r8.removeSpanInternal(r2)
            int r1 = r1 + 1
            goto L40
        L52:
            return
    }

    private com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan touchSpan(java.lang.String r8, com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan r9) {
            r7 = this;
            boolean r0 = r7.touchCacheSpans
            if (r0 != 0) goto L5
            return r9
        L5:
            java.io.File r0 = r9.file
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            java.io.File r0 = (java.io.File) r0
            java.lang.String r2 = r0.getName()
            long r3 = r9.length
            long r5 = java.lang.System.currentTimeMillis()
            com.google.android.exoplayer2.upstream.cache.CacheFileMetadataIndex r1 = r7.fileIndex
            if (r1 == 0) goto L28
            r1.set(r2, r3, r5)     // Catch: java.io.IOException -> L1f
            goto L26
        L1f:
            java.lang.String r0 = "SimpleCache"
            java.lang.String r1 = "Failed to update index with new touch timestamp."
            com.google.android.exoplayer2.util.Log.w(r0, r1)
        L26:
            r0 = 0
            goto L29
        L28:
            r0 = 1
        L29:
            com.google.android.exoplayer2.upstream.cache.CachedContentIndex r1 = r7.contentIndex
            com.google.android.exoplayer2.upstream.cache.CachedContent r8 = r1.get(r8)
            com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan r8 = r8.setLastTouchTimestamp(r9, r5, r0)
            r7.notifySpanTouched(r9, r8)
            return r8
    }

    private static synchronized void unlockFolder(java.io.File r2) {
            java.lang.Class<com.google.android.exoplayer2.upstream.cache.SimpleCache> r0 = com.google.android.exoplayer2.upstream.cache.SimpleCache.class
            monitor-enter(r0)
            java.util.HashSet<java.io.File> r1 = com.google.android.exoplayer2.upstream.cache.SimpleCache.lockedCacheDirs     // Catch: java.lang.Throwable -> Le
            java.io.File r2 = r2.getAbsoluteFile()     // Catch: java.lang.Throwable -> Le
            r1.remove(r2)     // Catch: java.lang.Throwable -> Le
            monitor-exit(r0)
            return
        Le:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            throw r2
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized java.util.NavigableSet<com.google.android.exoplayer2.upstream.cache.CacheSpan> addListener(java.lang.String r3, com.google.android.exoplayer2.upstream.cache.Cache.Listener r4) {
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.released     // Catch: java.lang.Throwable -> L1d
            r0 = r0 ^ 1
            com.google.android.exoplayer2.util.Assertions.checkState(r0)     // Catch: java.lang.Throwable -> L1d
            java.util.HashMap<java.lang.String, java.util.ArrayList<com.google.android.exoplayer2.upstream.cache.Cache$Listener>> r0 = r2.listeners     // Catch: java.lang.Throwable -> L1d
            java.lang.Object r0 = r0.get(r3)     // Catch: java.lang.Throwable -> L1d
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L1d
            if (r0 != 0) goto L1f
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L1d
            r0.<init>()     // Catch: java.lang.Throwable -> L1d
            java.util.HashMap<java.lang.String, java.util.ArrayList<com.google.android.exoplayer2.upstream.cache.Cache$Listener>> r1 = r2.listeners     // Catch: java.lang.Throwable -> L1d
            r1.put(r3, r0)     // Catch: java.lang.Throwable -> L1d
            goto L1f
        L1d:
            r3 = move-exception
            goto L28
        L1f:
            r0.add(r4)     // Catch: java.lang.Throwable -> L1d
            java.util.NavigableSet r3 = r2.getCachedSpans(r3)     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r2)
            return r3
        L28:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1d
            throw r3
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized void applyContentMetadataMutations(java.lang.String r2, com.google.android.exoplayer2.upstream.cache.ContentMetadataMutations r3) throws com.google.android.exoplayer2.upstream.cache.Cache.CacheException {
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.released     // Catch: java.lang.Throwable -> L17
            r0 = r0 ^ 1
            com.google.android.exoplayer2.util.Assertions.checkState(r0)     // Catch: java.lang.Throwable -> L17
            r1.checkInitialization()     // Catch: java.lang.Throwable -> L17
            com.google.android.exoplayer2.upstream.cache.CachedContentIndex r0 = r1.contentIndex     // Catch: java.lang.Throwable -> L17
            r0.applyContentMetadataMutations(r2, r3)     // Catch: java.lang.Throwable -> L17
            com.google.android.exoplayer2.upstream.cache.CachedContentIndex r2 = r1.contentIndex     // Catch: java.lang.Throwable -> L17 java.io.IOException -> L19
            r2.store()     // Catch: java.lang.Throwable -> L17 java.io.IOException -> L19
            monitor-exit(r1)
            return
        L17:
            r2 = move-exception
            goto L20
        L19:
            r2 = move-exception
            com.google.android.exoplayer2.upstream.cache.Cache$CacheException r3 = new com.google.android.exoplayer2.upstream.cache.Cache$CacheException     // Catch: java.lang.Throwable -> L17
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L17
            throw r3     // Catch: java.lang.Throwable -> L17
        L20:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L17
            throw r2
    }

    public synchronized void checkInitialization() throws com.google.android.exoplayer2.upstream.cache.Cache.CacheException {
            r1 = this;
            monitor-enter(r1)
            com.google.android.exoplayer2.upstream.cache.Cache$CacheException r0 = r1.initializationException     // Catch: java.lang.Throwable -> L8
            if (r0 != 0) goto L7
            monitor-exit(r1)
            return
        L7:
            throw r0     // Catch: java.lang.Throwable -> L8
        L8:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L8
            throw r0
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized void commitFile(java.io.File r10, long r11) throws com.google.android.exoplayer2.upstream.cache.Cache.CacheException {
            r9 = this;
            monitor-enter(r9)
            boolean r0 = r9.released     // Catch: java.lang.Throwable -> L1c
            r1 = 0
            r2 = 1
            r0 = r0 ^ r2
            com.google.android.exoplayer2.util.Assertions.checkState(r0)     // Catch: java.lang.Throwable -> L1c
            boolean r0 = r10.exists()     // Catch: java.lang.Throwable -> L1c
            if (r0 != 0) goto L11
            monitor-exit(r9)
            return
        L11:
            r3 = 0
            int r0 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r0 != 0) goto L1f
            r10.delete()     // Catch: java.lang.Throwable -> L1c
            monitor-exit(r9)
            return
        L1c:
            r0 = move-exception
            r10 = r0
            goto L8a
        L1f:
            com.google.android.exoplayer2.upstream.cache.CachedContentIndex r0 = r9.contentIndex     // Catch: java.lang.Throwable -> L1c
            com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan r11 = com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan.createCacheEntry(r10, r11, r0)     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r11 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r11)     // Catch: java.lang.Throwable -> L1c
            com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan r11 = (com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan) r11     // Catch: java.lang.Throwable -> L1c
            com.google.android.exoplayer2.upstream.cache.CachedContentIndex r12 = r9.contentIndex     // Catch: java.lang.Throwable -> L1c
            java.lang.String r0 = r11.key     // Catch: java.lang.Throwable -> L1c
            com.google.android.exoplayer2.upstream.cache.CachedContent r12 = r12.get(r0)     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r12 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r12)     // Catch: java.lang.Throwable -> L1c
            com.google.android.exoplayer2.upstream.cache.CachedContent r12 = (com.google.android.exoplayer2.upstream.cache.CachedContent) r12     // Catch: java.lang.Throwable -> L1c
            boolean r0 = r12.isLocked()     // Catch: java.lang.Throwable -> L1c
            com.google.android.exoplayer2.util.Assertions.checkState(r0)     // Catch: java.lang.Throwable -> L1c
            com.google.android.exoplayer2.upstream.cache.DefaultContentMetadata r12 = r12.getMetadata()     // Catch: java.lang.Throwable -> L1c
            long r3 = com.google.android.exoplayer2.upstream.cache.ContentMetadata.getContentLength(r12)     // Catch: java.lang.Throwable -> L1c
            r5 = -1
            int r12 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r12 == 0) goto L5b
            long r5 = r11.position     // Catch: java.lang.Throwable -> L1c
            long r7 = r11.length     // Catch: java.lang.Throwable -> L1c
            long r5 = r5 + r7
            int r12 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r12 > 0) goto L58
            r1 = r2
        L58:
            com.google.android.exoplayer2.util.Assertions.checkState(r1)     // Catch: java.lang.Throwable -> L1c
        L5b:
            com.google.android.exoplayer2.upstream.cache.CacheFileMetadataIndex r12 = r9.fileIndex     // Catch: java.lang.Throwable -> L1c
            if (r12 == 0) goto L75
            java.lang.String r1 = r10.getName()     // Catch: java.lang.Throwable -> L1c
            com.google.android.exoplayer2.upstream.cache.CacheFileMetadataIndex r0 = r9.fileIndex     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L6d
            long r2 = r11.length     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L6d
            long r4 = r11.lastTouchTimestamp     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L6d
            r0.set(r1, r2, r4)     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L6d
            goto L75
        L6d:
            r0 = move-exception
            r10 = r0
            com.google.android.exoplayer2.upstream.cache.Cache$CacheException r11 = new com.google.android.exoplayer2.upstream.cache.Cache$CacheException     // Catch: java.lang.Throwable -> L1c
            r11.<init>(r10)     // Catch: java.lang.Throwable -> L1c
            throw r11     // Catch: java.lang.Throwable -> L1c
        L75:
            r9.addSpan(r11)     // Catch: java.lang.Throwable -> L1c
            com.google.android.exoplayer2.upstream.cache.CachedContentIndex r10 = r9.contentIndex     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L82
            r10.store()     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L82
            r9.notifyAll()     // Catch: java.lang.Throwable -> L1c
            monitor-exit(r9)
            return
        L82:
            r0 = move-exception
            r10 = r0
            com.google.android.exoplayer2.upstream.cache.Cache$CacheException r11 = new com.google.android.exoplayer2.upstream.cache.Cache$CacheException     // Catch: java.lang.Throwable -> L1c
            r11.<init>(r10)     // Catch: java.lang.Throwable -> L1c
            throw r11     // Catch: java.lang.Throwable -> L1c
        L8a:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L1c
            throw r10
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized long getCacheSpace() {
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.released     // Catch: java.lang.Throwable -> Lc
            r0 = r0 ^ 1
            com.google.android.exoplayer2.util.Assertions.checkState(r0)     // Catch: java.lang.Throwable -> Lc
            long r0 = r2.totalSpace     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r2)
            return r0
        Lc:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized long getCachedLength(java.lang.String r2, long r3, long r5) {
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.released     // Catch: java.lang.Throwable -> L15
            r0 = r0 ^ 1
            com.google.android.exoplayer2.util.Assertions.checkState(r0)     // Catch: java.lang.Throwable -> L15
            com.google.android.exoplayer2.upstream.cache.CachedContentIndex r0 = r1.contentIndex     // Catch: java.lang.Throwable -> L15
            com.google.android.exoplayer2.upstream.cache.CachedContent r2 = r0.get(r2)     // Catch: java.lang.Throwable -> L15
            if (r2 == 0) goto L17
            long r2 = r2.getCachedBytesLength(r3, r5)     // Catch: java.lang.Throwable -> L15
            goto L18
        L15:
            r2 = move-exception
            goto L1a
        L17:
            long r2 = -r5
        L18:
            monitor-exit(r1)
            return r2
        L1a:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L15
            throw r2
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized java.util.NavigableSet<com.google.android.exoplayer2.upstream.cache.CacheSpan> getCachedSpans(java.lang.String r2) {
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.released     // Catch: java.lang.Throwable -> L21
            r0 = r0 ^ 1
            com.google.android.exoplayer2.util.Assertions.checkState(r0)     // Catch: java.lang.Throwable -> L21
            com.google.android.exoplayer2.upstream.cache.CachedContentIndex r0 = r1.contentIndex     // Catch: java.lang.Throwable -> L21
            com.google.android.exoplayer2.upstream.cache.CachedContent r2 = r0.get(r2)     // Catch: java.lang.Throwable -> L21
            if (r2 == 0) goto L23
            boolean r0 = r2.isEmpty()     // Catch: java.lang.Throwable -> L21
            if (r0 == 0) goto L17
            goto L23
        L17:
            java.util.TreeSet r0 = new java.util.TreeSet     // Catch: java.lang.Throwable -> L21
            java.util.TreeSet r2 = r2.getSpans()     // Catch: java.lang.Throwable -> L21
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L21
            goto L28
        L21:
            r2 = move-exception
            goto L2a
        L23:
            java.util.TreeSet r0 = new java.util.TreeSet     // Catch: java.lang.Throwable -> L21
            r0.<init>()     // Catch: java.lang.Throwable -> L21
        L28:
            monitor-exit(r1)
            return r0
        L2a:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L21
            throw r2
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized com.google.android.exoplayer2.upstream.cache.ContentMetadata getContentMetadata(java.lang.String r2) {
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.released     // Catch: java.lang.Throwable -> L10
            r0 = r0 ^ 1
            com.google.android.exoplayer2.util.Assertions.checkState(r0)     // Catch: java.lang.Throwable -> L10
            com.google.android.exoplayer2.upstream.cache.CachedContentIndex r0 = r1.contentIndex     // Catch: java.lang.Throwable -> L10
            com.google.android.exoplayer2.upstream.cache.ContentMetadata r2 = r0.getContentMetadata(r2)     // Catch: java.lang.Throwable -> L10
            monitor-exit(r1)
            return r2
        L10:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
            throw r2
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized java.util.Set<java.lang.String> getKeys() {
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.released     // Catch: java.lang.Throwable -> L15
            r0 = r0 ^ 1
            com.google.android.exoplayer2.util.Assertions.checkState(r0)     // Catch: java.lang.Throwable -> L15
            java.util.HashSet r0 = new java.util.HashSet     // Catch: java.lang.Throwable -> L15
            com.google.android.exoplayer2.upstream.cache.CachedContentIndex r1 = r2.contentIndex     // Catch: java.lang.Throwable -> L15
            java.util.Set r1 = r1.getKeys()     // Catch: java.lang.Throwable -> L15
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L15
            monitor-exit(r2)
            return r0
        L15:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L15
            throw r0
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized long getUid() {
            r2 = this;
            monitor-enter(r2)
            long r0 = r2.uid     // Catch: java.lang.Throwable -> L5
            monitor-exit(r2)
            return r0
        L5:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L5
            throw r0
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized boolean isCached(java.lang.String r4, long r5, long r7) {
            r3 = this;
            monitor-enter(r3)
            boolean r0 = r3.released     // Catch: java.lang.Throwable -> L1b
            r1 = 0
            r2 = 1
            r0 = r0 ^ r2
            com.google.android.exoplayer2.util.Assertions.checkState(r0)     // Catch: java.lang.Throwable -> L1b
            com.google.android.exoplayer2.upstream.cache.CachedContentIndex r0 = r3.contentIndex     // Catch: java.lang.Throwable -> L1b
            com.google.android.exoplayer2.upstream.cache.CachedContent r4 = r0.get(r4)     // Catch: java.lang.Throwable -> L1b
            if (r4 == 0) goto L1d
            long r4 = r4.getCachedBytesLength(r5, r7)     // Catch: java.lang.Throwable -> L1b
            int r4 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r4 < 0) goto L1d
            r1 = r2
            goto L1d
        L1b:
            r4 = move-exception
            goto L1f
        L1d:
            monitor-exit(r3)
            return r1
        L1f:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1b
            throw r4
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized void release() {
            r4 = this;
            monitor-enter(r4)
            boolean r0 = r4.released     // Catch: java.lang.Throwable -> L1d
            if (r0 == 0) goto L7
            monitor-exit(r4)
            return
        L7:
            java.util.HashMap<java.lang.String, java.util.ArrayList<com.google.android.exoplayer2.upstream.cache.Cache$Listener>> r0 = r4.listeners     // Catch: java.lang.Throwable -> L1d
            r0.clear()     // Catch: java.lang.Throwable -> L1d
            r4.removeStaleSpans()     // Catch: java.lang.Throwable -> L1d
            r0 = 1
            com.google.android.exoplayer2.upstream.cache.CachedContentIndex r1 = r4.contentIndex     // Catch: java.lang.Throwable -> L1f java.io.IOException -> L21
            r1.store()     // Catch: java.lang.Throwable -> L1f java.io.IOException -> L21
            java.io.File r1 = r4.cacheDir     // Catch: java.lang.Throwable -> L1d
            unlockFolder(r1)     // Catch: java.lang.Throwable -> L1d
        L1a:
            r4.released = r0     // Catch: java.lang.Throwable -> L1d
            goto L2f
        L1d:
            r0 = move-exception
            goto L39
        L1f:
            r1 = move-exception
            goto L31
        L21:
            r1 = move-exception
            java.lang.String r2 = "SimpleCache"
            java.lang.String r3 = "Storing index file failed"
            com.google.android.exoplayer2.util.Log.e(r2, r3, r1)     // Catch: java.lang.Throwable -> L1f
            java.io.File r1 = r4.cacheDir     // Catch: java.lang.Throwable -> L1d
            unlockFolder(r1)     // Catch: java.lang.Throwable -> L1d
            goto L1a
        L2f:
            monitor-exit(r4)
            return
        L31:
            java.io.File r2 = r4.cacheDir     // Catch: java.lang.Throwable -> L1d
            unlockFolder(r2)     // Catch: java.lang.Throwable -> L1d
            r4.released = r0     // Catch: java.lang.Throwable -> L1d
            throw r1     // Catch: java.lang.Throwable -> L1d
        L39:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            throw r0
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized void releaseHoleSpan(com.google.android.exoplayer2.upstream.cache.CacheSpan r3) {
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.released     // Catch: java.lang.Throwable -> L2a
            r1 = 0
            r0 = r0 ^ 1
            com.google.android.exoplayer2.util.Assertions.checkState(r0)     // Catch: java.lang.Throwable -> L2a
            com.google.android.exoplayer2.upstream.cache.CachedContentIndex r0 = r2.contentIndex     // Catch: java.lang.Throwable -> L2a
            java.lang.String r3 = r3.key     // Catch: java.lang.Throwable -> L2a
            com.google.android.exoplayer2.upstream.cache.CachedContent r3 = r0.get(r3)     // Catch: java.lang.Throwable -> L2a
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r3)     // Catch: java.lang.Throwable -> L2a
            boolean r0 = r3.isLocked()     // Catch: java.lang.Throwable -> L2a
            com.google.android.exoplayer2.util.Assertions.checkState(r0)     // Catch: java.lang.Throwable -> L2a
            r3.setLocked(r1)     // Catch: java.lang.Throwable -> L2a
            com.google.android.exoplayer2.upstream.cache.CachedContentIndex r0 = r2.contentIndex     // Catch: java.lang.Throwable -> L2a
            java.lang.String r3 = r3.key     // Catch: java.lang.Throwable -> L2a
            r0.maybeRemove(r3)     // Catch: java.lang.Throwable -> L2a
            r2.notifyAll()     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r2)
            return
        L2a:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2a
            throw r3
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized void removeListener(java.lang.String r2, com.google.android.exoplayer2.upstream.cache.Cache.Listener r3) {
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.released     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L7
            monitor-exit(r1)
            return
        L7:
            java.util.HashMap<java.lang.String, java.util.ArrayList<com.google.android.exoplayer2.upstream.cache.Cache$Listener>> r0 = r1.listeners     // Catch: java.lang.Throwable -> L20
            java.lang.Object r0 = r0.get(r2)     // Catch: java.lang.Throwable -> L20
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L22
            r0.remove(r3)     // Catch: java.lang.Throwable -> L20
            boolean r3 = r0.isEmpty()     // Catch: java.lang.Throwable -> L20
            if (r3 == 0) goto L22
            java.util.HashMap<java.lang.String, java.util.ArrayList<com.google.android.exoplayer2.upstream.cache.Cache$Listener>> r3 = r1.listeners     // Catch: java.lang.Throwable -> L20
            r3.remove(r2)     // Catch: java.lang.Throwable -> L20
            goto L22
        L20:
            r2 = move-exception
            goto L24
        L22:
            monitor-exit(r1)
            return
        L24:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L20
            throw r2
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized void removeSpan(com.google.android.exoplayer2.upstream.cache.CacheSpan r2) {
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.released     // Catch: java.lang.Throwable -> Ld
            r0 = r0 ^ 1
            com.google.android.exoplayer2.util.Assertions.checkState(r0)     // Catch: java.lang.Throwable -> Ld
            r1.removeSpanInternal(r2)     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r1)
            return
        Ld:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Ld
            throw r2
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized java.io.File startFile(java.lang.String r9, long r10, long r12) throws com.google.android.exoplayer2.upstream.cache.Cache.CacheException {
            r8 = this;
            monitor-enter(r8)
            boolean r0 = r8.released     // Catch: java.lang.Throwable -> L66
            r0 = r0 ^ 1
            com.google.android.exoplayer2.util.Assertions.checkState(r0)     // Catch: java.lang.Throwable -> L66
            r8.checkInitialization()     // Catch: java.lang.Throwable -> L66
            com.google.android.exoplayer2.upstream.cache.CachedContentIndex r0 = r8.contentIndex     // Catch: java.lang.Throwable -> L66
            com.google.android.exoplayer2.upstream.cache.CachedContent r0 = r0.get(r9)     // Catch: java.lang.Throwable -> L66
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)     // Catch: java.lang.Throwable -> L66
            boolean r1 = r0.isLocked()     // Catch: java.lang.Throwable -> L66
            com.google.android.exoplayer2.util.Assertions.checkState(r1)     // Catch: java.lang.Throwable -> L66
            java.io.File r1 = r8.cacheDir     // Catch: java.lang.Throwable -> L66
            boolean r1 = r1.exists()     // Catch: java.lang.Throwable -> L66
            if (r1 != 0) goto L30
            java.io.File r1 = r8.cacheDir     // Catch: java.lang.Throwable -> L2c
            r1.mkdirs()     // Catch: java.lang.Throwable -> L2c
            r8.removeStaleSpans()     // Catch: java.lang.Throwable -> L2c
            goto L30
        L2c:
            r0 = move-exception
            r9 = r0
            r2 = r8
            goto L69
        L30:
            com.google.android.exoplayer2.upstream.cache.CacheEvictor r1 = r8.evictor     // Catch: java.lang.Throwable -> L66
            r2 = r8
            r3 = r9
            r4 = r10
            r6 = r12
            r1.onStartFile(r2, r3, r4, r6)     // Catch: java.lang.Throwable -> L57
            r10 = r4
            java.io.File r8 = new java.io.File     // Catch: java.lang.Throwable -> L57
            java.io.File r9 = r2.cacheDir     // Catch: java.lang.Throwable -> L57
            java.util.Random r12 = r2.random     // Catch: java.lang.Throwable -> L57
            r13 = 10
            int r12 = r12.nextInt(r13)     // Catch: java.lang.Throwable -> L57
            java.lang.String r12 = java.lang.Integer.toString(r12)     // Catch: java.lang.Throwable -> L57
            r8.<init>(r9, r12)     // Catch: java.lang.Throwable -> L57
            boolean r9 = r8.exists()     // Catch: java.lang.Throwable -> L57
            if (r9 != 0) goto L5a
            r8.mkdir()     // Catch: java.lang.Throwable -> L57
            goto L5a
        L57:
            r0 = move-exception
        L58:
            r9 = r0
            goto L69
        L5a:
            long r12 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L57
            int r9 = r0.f52591id     // Catch: java.lang.Throwable -> L57
            java.io.File r8 = com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan.getCacheFile(r8, r9, r10, r12)     // Catch: java.lang.Throwable -> L57
            monitor-exit(r2)
            return r8
        L66:
            r0 = move-exception
            r2 = r8
            goto L58
        L69:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L57
            throw r9
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized com.google.android.exoplayer2.upstream.cache.CacheSpan startReadWrite(java.lang.String r2, long r3) throws java.lang.InterruptedException, com.google.android.exoplayer2.upstream.cache.Cache.CacheException {
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.released     // Catch: java.lang.Throwable -> L17
            r0 = r0 ^ 1
            com.google.android.exoplayer2.util.Assertions.checkState(r0)     // Catch: java.lang.Throwable -> L17
            r1.checkInitialization()     // Catch: java.lang.Throwable -> L17
        Lb:
            com.google.android.exoplayer2.upstream.cache.CacheSpan r0 = r1.startReadWriteNonBlocking(r2, r3)     // Catch: java.lang.Throwable -> L17
            if (r0 == 0) goto L13
            monitor-exit(r1)
            return r0
        L13:
            r1.wait()     // Catch: java.lang.Throwable -> L17
            goto Lb
        L17:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L17
            throw r2
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized com.google.android.exoplayer2.upstream.cache.CacheSpan startReadWriteNonBlocking(java.lang.String r3, long r4) throws com.google.android.exoplayer2.upstream.cache.Cache.CacheException {
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.released     // Catch: java.lang.Throwable -> L19
            r1 = 1
            r0 = r0 ^ r1
            com.google.android.exoplayer2.util.Assertions.checkState(r0)     // Catch: java.lang.Throwable -> L19
            r2.checkInitialization()     // Catch: java.lang.Throwable -> L19
            com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan r4 = r2.getSpan(r3, r4)     // Catch: java.lang.Throwable -> L19
            boolean r5 = r4.isCached     // Catch: java.lang.Throwable -> L19
            if (r5 == 0) goto L1b
            com.google.android.exoplayer2.upstream.cache.SimpleCacheSpan r3 = r2.touchSpan(r3, r4)     // Catch: java.lang.Throwable -> L19
            monitor-exit(r2)
            return r3
        L19:
            r3 = move-exception
            goto L2f
        L1b:
            com.google.android.exoplayer2.upstream.cache.CachedContentIndex r5 = r2.contentIndex     // Catch: java.lang.Throwable -> L19
            com.google.android.exoplayer2.upstream.cache.CachedContent r3 = r5.getOrAdd(r3)     // Catch: java.lang.Throwable -> L19
            boolean r5 = r3.isLocked()     // Catch: java.lang.Throwable -> L19
            if (r5 != 0) goto L2c
            r3.setLocked(r1)     // Catch: java.lang.Throwable -> L19
            monitor-exit(r2)
            return r4
        L2c:
            monitor-exit(r2)
            r2 = 0
            return r2
        L2f:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L19
            throw r3
    }
}
