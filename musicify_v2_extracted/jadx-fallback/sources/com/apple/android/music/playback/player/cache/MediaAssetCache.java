package com.apple.android.music.playback.player.cache;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
final class MediaAssetCache {
    private static final java.lang.String TAG = "MediaAssetCache";
    private static final int[] protectionTypes = null;
    private final java.util.Map<java.lang.String, java.io.File> assetFiles;
    private volatile boolean cancelScanAsset;
    private final java.util.Map<java.lang.String, java.io.File> infoFiles;
    private com.apple.android.music.playback.player.cache.MediaAssetCacheManager.Listener listener;
    private final com.apple.android.music.playback.player.MediaPlayerContext mediaPlayerContext;

    /* JADX INFO: compiled from: MusicApp */
    public static final class FileModifiedTimeComparator implements java.util.Comparator<java.io.File> {
        private FileModifiedTimeComparator() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ FileModifiedTimeComparator(int r1) {
                r0 = this;
                r0.<init>()
                return
        }

        /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
        public int compare2(java.io.File r3, java.io.File r4) {
                r2 = this;
                if (r3 != 0) goto L6
                if (r4 != 0) goto L6
                r2 = 0
                return r2
            L6:
                if (r3 != 0) goto La
                r2 = -1
                return r2
            La:
                if (r4 != 0) goto Le
                r2 = 1
                return r2
            Le:
                long r2 = r3.lastModified()
                long r0 = r4.lastModified()
                int r2 = java.lang.Long.compare(r2, r0)
                return r2
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(java.io.File r1, java.io.File r2) {
                r0 = this;
                java.io.File r1 = (java.io.File) r1
                java.io.File r2 = (java.io.File) r2
                int r0 = r0.compare2(r1, r2)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class InfoFilenameFilter implements java.io.FilenameFilter {
        private InfoFilenameFilter() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ InfoFilenameFilter(int r1) {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // java.io.FilenameFilter
        public boolean accept(java.io.File r1, java.lang.String r2) {
                r0 = this;
                java.lang.String r0 = ".nfo"
                boolean r0 = r2.endsWith(r0)
                return r0
        }
    }

    static {
            r0 = 7
            int[] r0 = new int[r0]
            r0 = {x000a: FILL_ARRAY_DATA , data: [1, 2, 3, 4, 5, 6, 7} // fill-array
            com.apple.android.music.playback.player.cache.MediaAssetCache.protectionTypes = r0
            return
    }

    public MediaAssetCache(com.apple.android.music.playback.player.MediaPlayerContext r1) {
            r0 = this;
            r0.<init>()
            r0.mediaPlayerContext = r1
            F.a r1 = new F.a
            r1.<init>()
            java.util.Map r1 = java.util.Collections.synchronizedMap(r1)
            r0.infoFiles = r1
            F.a r1 = new F.a
            r1.<init>()
            java.util.Map r1 = java.util.Collections.synchronizedMap(r1)
            r0.assetFiles = r1
            return
    }

    public static java.lang.String cacheKey(long r1, int r3, java.lang.String r4) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            java.lang.String r1 = "_"
            r0.append(r1)
            r0.append(r3)
            r0.append(r1)
            r0.append(r4)
            java.lang.String r1 = r0.toString()
            return r1
    }

    public static java.lang.String cacheKey(com.apple.android.music.playback.model.MediaAssetInfo r3) {
            long r0 = r3.getStoreId()
            int r2 = r3.getProtectionType()
            java.lang.String r3 = r3.getFlavor()
            java.lang.String r3 = cacheKey(r0, r2, r3)
            return r3
    }

    private boolean deleteFlavorCached(long r7, int r9, java.lang.String r10) {
            r6 = this;
            java.lang.String r7 = cacheKey(r7, r9, r10)
            java.util.Map<java.lang.String, java.io.File> r8 = r6.infoFiles
            java.lang.Object r8 = r8.get(r7)
            java.io.File r8 = (java.io.File) r8
            r9 = 0
            if (r8 != 0) goto L10
            return r9
        L10:
            com.apple.android.music.playback.model.MediaAssetInfo r10 = r6.readAssetInfo(r8)
            r0 = 1
            r1 = 0
            if (r10 == 0) goto L45
            java.lang.String r10 = cacheKey(r10)
            java.util.Map<java.lang.String, java.io.File> r3 = r6.assetFiles
            java.lang.Object r3 = r3.get(r10)
            java.io.File r3 = (java.io.File) r3
            if (r3 == 0) goto L40
            long r4 = r3.length()
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 <= 0) goto L40
            boolean r4 = r3.delete()
            if (r4 == 0) goto L40
            r3.getName()
            com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Listener r9 = r6.listener
            if (r9 == 0) goto L3f
            r9.remove(r7, r3)
        L3f:
            r9 = r0
        L40:
            java.util.Map<java.lang.String, java.io.File> r3 = r6.assetFiles
            r3.remove(r10)
        L45:
            long r3 = r8.length()
            int r10 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r10 <= 0) goto L57
            boolean r10 = r8.delete()
            if (r10 == 0) goto L57
            r8.getName()
            goto L58
        L57:
            r0 = r9
        L58:
            java.util.Map<java.lang.String, java.io.File> r6 = r6.infoFiles
            r6.remove(r7)
            return r0
    }

    private static int indexOfFlavor(java.lang.String[] r3, java.lang.String r4) {
            int r0 = r3.length
            r1 = 0
        L2:
            if (r1 >= r0) goto L10
            r2 = r3[r1]
            boolean r2 = r2.equals(r4)
            if (r2 == 0) goto Ld
            return r1
        Ld:
            int r1 = r1 + 1
            goto L2
        L10:
            int r3 = r3.length
            int r3 = r3 + (-1)
            return r3
    }

    private boolean isAnyFlavorCached(long r5, int r7, java.lang.String[] r8) {
            r4 = this;
            int r0 = r8.length
            r1 = 0
            r2 = r1
        L3:
            if (r2 >= r0) goto L16
            r3 = r8[r2]
            java.lang.String r3 = cacheKey(r5, r7, r3)
            boolean r3 = r4.isFullyCached(r3)
            if (r3 == 0) goto L13
            r4 = 1
            return r4
        L13:
            int r2 = r2 + 1
            goto L3
        L16:
            return r1
    }

    private boolean isAssetFullyCached(com.apple.android.music.playback.model.MediaAssetInfo r4) {
            r3 = this;
            r0 = 0
            if (r4 != 0) goto L4
            return r0
        L4:
            java.util.Map<java.lang.String, java.io.File> r3 = r3.assetFiles
            java.lang.String r1 = cacheKey(r4)
            java.lang.Object r3 = r3.get(r1)
            java.io.File r3 = (java.io.File) r3
            if (r3 == 0) goto L20
            long r1 = r3.length()
            long r3 = r4.getFileSize()
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 != 0) goto L20
            r3 = 1
            return r3
        L20:
            return r0
    }

    private boolean isNotCacheable() {
            r2 = this;
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r2.mediaPlayerContext
            boolean r0 = r0.isAssetCacheEnabled()
            r1 = 1
            if (r0 != 0) goto La
            return r1
        La:
            com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Listener r2 = r2.listener
            if (r2 == 0) goto L17
            boolean r2 = r2.isCacheAvailable()
            if (r2 != 0) goto L15
            goto L17
        L15:
            r2 = 0
            return r2
        L17:
            return r1
    }

    private com.apple.android.music.playback.model.MediaAssetInfo readAssetInfo(java.io.File r2) {
            r1 = this;
            com.apple.android.music.playback.model.MediaAssetInfo r1 = new com.apple.android.music.playback.model.MediaAssetInfo
            r1.<init>()
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch: java.io.IOException -> Le
            r0.<init>(r2)     // Catch: java.io.IOException -> Le
            r1.readFromInputStream(r0)     // Catch: java.io.IOException -> Le
            return r1
        Le:
            r1 = 0
            return r1
    }

    private java.lang.String saveAssetInfo(com.apple.android.music.playback.model.MediaAssetInfo r5) {
            r4 = this;
            java.lang.String r0 = cacheKey(r5)
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r1 = r5.getType()
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r2 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.PROGRESSIVE_DOWNLOAD_WITH_MINISINF
            if (r1 == r2) goto L49
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r1 = r5.getType()
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r2 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.CACHE_WITH_MINISINF
            if (r1 != r2) goto L15
            goto L49
        L15:
            com.apple.android.music.playback.player.MediaPlayerContext r4 = r4.mediaPlayerContext
            java.io.File r4 = r4.getAssetCacheDirectory()
            r1 = 0
            if (r4 != 0) goto L1f
            return r1
        L1f:
            java.io.File r2 = new java.io.File
            java.lang.String r3 = ".nfo"
            java.lang.String r3 = A.c.d(r0, r3)
            r2.<init>(r4, r3)
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3b
            r4.<init>(r2)     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3b
            r5.writeToOutputStream(r4)     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L43
            r4.close()     // Catch: java.io.IOException -> L49
            return r0
        L36:
            r5 = move-exception
            r1 = r4
            goto L3d
        L39:
            r5 = move-exception
            goto L3d
        L3b:
            r4 = r1
            goto L43
        L3d:
            if (r1 == 0) goto L42
            r1.close()     // Catch: java.io.IOException -> L42
        L42:
            throw r5
        L43:
            if (r4 == 0) goto L48
            r4.close()     // Catch: java.io.IOException -> L48
        L48:
            return r1
        L49:
            return r0
    }

    public synchronized java.lang.String addEntry(com.apple.android.music.playback.model.MediaAssetInfo r8) {
            r7 = this;
            java.lang.String r0 = ".nfo"
            monitor-enter(r7)
            boolean r1 = r7.isNotCacheable()     // Catch: java.lang.Throwable -> L44
            r2 = 0
            if (r1 == 0) goto Lc
            monitor-exit(r7)
            return r2
        Lc:
            com.apple.android.music.playback.player.MediaPlayerContext r1 = r7.mediaPlayerContext     // Catch: java.lang.Throwable -> L44
            java.io.File r1 = r1.getAssetCacheDirectory()     // Catch: java.lang.Throwable -> L44
            if (r1 != 0) goto L16
            monitor-exit(r7)
            return r2
        L16:
            java.util.Map<java.lang.String, java.io.File> r2 = r7.infoFiles     // Catch: java.lang.Throwable -> L44
            java.lang.String r3 = cacheKey(r8)     // Catch: java.lang.Throwable -> L44
            java.lang.Object r2 = r2.get(r3)     // Catch: java.lang.Throwable -> L44
            java.io.File r2 = (java.io.File) r2     // Catch: java.lang.Throwable -> L44
            if (r2 == 0) goto L46
            com.apple.android.music.playback.model.MediaAssetInfo r2 = r7.readAssetInfo(r2)     // Catch: java.lang.Throwable -> L44
            if (r2 == 0) goto L46
            long r3 = r2.getFileSize()     // Catch: java.lang.Throwable -> L44
            r5 = -1
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L46
            long r3 = r8.getFileSize()     // Catch: java.lang.Throwable -> L44
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L46
            long r2 = r2.getFileSize()     // Catch: java.lang.Throwable -> L44
            r8.setFileSize(r2)     // Catch: java.lang.Throwable -> L44
            goto L46
        L44:
            r8 = move-exception
            goto L79
        L46:
            java.lang.String r2 = r7.saveAssetInfo(r8)     // Catch: java.lang.Throwable -> L44
            if (r2 == 0) goto L77
            java.util.Map<java.lang.String, java.io.File> r3 = r7.infoFiles     // Catch: java.lang.Throwable -> L44
            java.io.File r4 = new java.io.File     // Catch: java.lang.Throwable -> L44
            java.lang.String r0 = r2.concat(r0)     // Catch: java.lang.Throwable -> L44
            r4.<init>(r1, r0)     // Catch: java.lang.Throwable -> L44
            r3.put(r2, r4)     // Catch: java.lang.Throwable -> L44
            java.util.Map<java.lang.String, java.io.File> r0 = r7.assetFiles     // Catch: java.lang.Throwable -> L44
            java.io.File r3 = new java.io.File     // Catch: java.lang.Throwable -> L44
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L44
            r4.<init>()     // Catch: java.lang.Throwable -> L44
            r4.append(r2)     // Catch: java.lang.Throwable -> L44
            java.lang.String r8 = r8.getFileExtension()     // Catch: java.lang.Throwable -> L44
            r4.append(r8)     // Catch: java.lang.Throwable -> L44
            java.lang.String r8 = r4.toString()     // Catch: java.lang.Throwable -> L44
            r3.<init>(r1, r8)     // Catch: java.lang.Throwable -> L44
            r0.put(r2, r3)     // Catch: java.lang.Throwable -> L44
        L77:
            monitor-exit(r7)
            return r2
        L79:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L44
            throw r8
    }

    public synchronized void cancelScanAsset() {
            r1 = this;
            monitor-enter(r1)
            r0 = 1
            r1.cancelScanAsset = r0     // Catch: java.lang.Throwable -> L6
            monitor-exit(r1)
            return
        L6:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L6
            throw r0
    }

    public synchronized void clearAssetInfo() {
            r1 = this;
            monitor-enter(r1)
            java.util.Map<java.lang.String, java.io.File> r0 = r1.infoFiles     // Catch: java.lang.Throwable -> Ld
            r0.clear()     // Catch: java.lang.Throwable -> Ld
            java.util.Map<java.lang.String, java.io.File> r0 = r1.assetFiles     // Catch: java.lang.Throwable -> Ld
            r0.clear()     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r1)
            return
        Ld:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Ld
            throw r0
    }

    public synchronized java.io.File getAssetFile(java.lang.String r4) {
            r3 = this;
            monitor-enter(r3)
            boolean r0 = r3.isNotCacheable()     // Catch: java.lang.Throwable -> L24
            if (r0 == 0) goto La
            monitor-exit(r3)
            r3 = 0
            return r3
        La:
            java.util.Map<java.lang.String, java.io.File> r0 = r3.infoFiles     // Catch: java.lang.Throwable -> L24
            java.lang.Object r0 = r0.get(r4)     // Catch: java.lang.Throwable -> L24
            java.io.File r0 = (java.io.File) r0     // Catch: java.lang.Throwable -> L24
            java.util.Map<java.lang.String, java.io.File> r1 = r3.assetFiles     // Catch: java.lang.Throwable -> L24
            java.lang.Object r4 = r1.get(r4)     // Catch: java.lang.Throwable -> L24
            java.io.File r4 = (java.io.File) r4     // Catch: java.lang.Throwable -> L24
            long r1 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L24
            if (r0 == 0) goto L26
            r0.setLastModified(r1)     // Catch: java.lang.Throwable -> L24
            goto L26
        L24:
            r4 = move-exception
            goto L2d
        L26:
            if (r4 == 0) goto L2b
            r4.setLastModified(r1)     // Catch: java.lang.Throwable -> L24
        L2b:
            monitor-exit(r3)
            return r4
        L2d:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L24
            throw r4
    }

    public synchronized com.apple.android.music.playback.model.MediaAssetInfo getAssetInfo(long r4, int r6, java.lang.String r7) {
            r3 = this;
            monitor-enter(r3)
            boolean r0 = r3.isNotCacheable()     // Catch: java.lang.Throwable -> L26
            r1 = 0
            if (r0 == 0) goto La
            monitor-exit(r3)
            return r1
        La:
            java.lang.String[] r0 = com.apple.android.music.playback.model.MediaAssetFlavorType.AUDIO_FLAVORS_SORTED     // Catch: java.lang.Throwable -> L26
            int r7 = indexOfFlavor(r0, r7)     // Catch: java.lang.Throwable -> L26
            r0 = 0
        L11:
            if (r0 > r7) goto L28
            java.lang.String[] r2 = com.apple.android.music.playback.model.MediaAssetFlavorType.AUDIO_FLAVORS_SORTED     // Catch: java.lang.Throwable -> L26
            r2 = r2[r0]     // Catch: java.lang.Throwable -> L26
            java.lang.String r2 = cacheKey(r4, r6, r2)     // Catch: java.lang.Throwable -> L26
            com.apple.android.music.playback.model.MediaAssetInfo r2 = r3.getAssetInfo(r2)     // Catch: java.lang.Throwable -> L26
            if (r2 == 0) goto L23
            monitor-exit(r3)
            return r2
        L23:
            int r0 = r0 + 1
            goto L11
        L26:
            r4 = move-exception
            goto L2a
        L28:
            monitor-exit(r3)
            return r1
        L2a:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L26
            throw r4
    }

    public synchronized com.apple.android.music.playback.model.MediaAssetInfo getAssetInfo(java.lang.String r4) {
            r3 = this;
            monitor-enter(r3)
            boolean r0 = r3.isNotCacheable()     // Catch: java.lang.Throwable -> L2f
            r1 = 0
            if (r0 == 0) goto La
            monitor-exit(r3)
            return r1
        La:
            java.util.Map<java.lang.String, java.io.File> r0 = r3.infoFiles     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r0 = r0.get(r4)     // Catch: java.lang.Throwable -> L2f
            java.io.File r0 = (java.io.File) r0     // Catch: java.lang.Throwable -> L2f
            if (r0 == 0) goto L31
            com.apple.android.music.playback.model.MediaAssetInfo r0 = r3.readAssetInfo(r0)     // Catch: java.lang.Throwable -> L2f
            boolean r2 = r3.isAssetFullyCached(r0)     // Catch: java.lang.Throwable -> L2f
            if (r2 == 0) goto L31
            java.io.File r4 = r3.getAssetFile(r4)     // Catch: java.lang.Throwable -> L2f
            android.net.Uri r4 = android.net.Uri.fromFile(r4)     // Catch: java.lang.Throwable -> L2f
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L2f
            r0.setDownloadUrl(r4)     // Catch: java.lang.Throwable -> L2f
            monitor-exit(r3)
            return r0
        L2f:
            r4 = move-exception
            goto L33
        L31:
            monitor-exit(r3)
            return r1
        L33:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2f
            throw r4
    }

    public synchronized void invalidateCache(java.lang.String r5) {
            r4 = this;
            monitor-enter(r4)
            boolean r0 = r4.isNotCacheable()     // Catch: java.lang.Throwable -> L2f
            if (r0 == 0) goto L9
            monitor-exit(r4)
            return
        L9:
            com.apple.android.music.playback.player.fastplayback.FastPlaybackCache r0 = com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.INSTANCE     // Catch: java.lang.Throwable -> L2f
            long r0 = r0.getAssetSize(r5)     // Catch: java.lang.Throwable -> L2f
            java.util.Map<java.lang.String, java.io.File> r2 = r4.assetFiles     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r5 = r2.get(r5)     // Catch: java.lang.Throwable -> L2f
            java.io.File r5 = (java.io.File) r5     // Catch: java.lang.Throwable -> L2f
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L31
            if (r5 == 0) goto L31
            boolean r0 = r5.exists()     // Catch: java.lang.Throwable -> L2f
            if (r0 == 0) goto L31
            boolean r0 = r5.delete()     // Catch: java.lang.Throwable -> L2f
            if (r0 != 0) goto L31
            r5.toString()     // Catch: java.lang.Throwable -> L2f
            goto L31
        L2f:
            r5 = move-exception
            goto L33
        L31:
            monitor-exit(r4)
            return
        L33:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L2f
            throw r5
    }

    public synchronized boolean isFullyCached(long r6, int r8) {
            r5 = this;
            monitor-enter(r5)
            boolean r0 = r5.isNotCacheable()     // Catch: java.lang.Throwable -> L1e
            r1 = 0
            if (r0 == 0) goto La
            monitor-exit(r5)
            return r1
        La:
            java.lang.String[] r0 = com.apple.android.music.playback.model.MediaAssetFlavorType.AUDIO_FLAVORS_SORTED     // Catch: java.lang.Throwable -> L1e
            r2 = 6
            r3 = 2
            r4 = 1
            if (r8 == r4) goto L35
            if (r8 == r3) goto L20
            r2 = 3
            if (r8 == r2) goto L18
            monitor-exit(r5)
            return r1
        L18:
            boolean r6 = r5.isAnyFlavorCached(r6, r2, r0)     // Catch: java.lang.Throwable -> L1e
            monitor-exit(r5)
            return r6
        L1e:
            r6 = move-exception
            goto L44
        L20:
            boolean r8 = r5.isAnyFlavorCached(r6, r4, r0)     // Catch: java.lang.Throwable -> L1e
            if (r8 != 0) goto L32
            boolean r8 = r5.isAnyFlavorCached(r6, r3, r0)     // Catch: java.lang.Throwable -> L1e
            if (r8 != 0) goto L32
            boolean r6 = r5.isAnyFlavorCached(r6, r2, r0)     // Catch: java.lang.Throwable -> L1e
            if (r6 == 0) goto L33
        L32:
            r1 = r4
        L33:
            monitor-exit(r5)
            return r1
        L35:
            boolean r8 = r5.isAnyFlavorCached(r6, r3, r0)     // Catch: java.lang.Throwable -> L1e
            if (r8 != 0) goto L41
            boolean r6 = r5.isAnyFlavorCached(r6, r2, r0)     // Catch: java.lang.Throwable -> L1e
            if (r6 == 0) goto L42
        L41:
            r1 = r4
        L42:
            monitor-exit(r5)
            return r1
        L44:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1e
            throw r6
    }

    public synchronized boolean isFullyCached(java.lang.String r8) {
            r7 = this;
            monitor-enter(r7)
            boolean r0 = r7.isNotCacheable()     // Catch: java.lang.Throwable -> L21
            r1 = 0
            if (r0 == 0) goto La
            monitor-exit(r7)
            return r1
        La:
            java.util.Map<java.lang.String, java.io.File> r0 = r7.infoFiles     // Catch: java.lang.Throwable -> L21
            java.lang.Object r0 = r0.get(r8)     // Catch: java.lang.Throwable -> L21
            java.io.File r0 = (java.io.File) r0     // Catch: java.lang.Throwable -> L21
            r2 = 1
            if (r0 == 0) goto L23
            com.apple.android.music.playback.model.MediaAssetInfo r0 = r7.readAssetInfo(r0)     // Catch: java.lang.Throwable -> L21
            boolean r0 = r7.isAssetFullyCached(r0)     // Catch: java.lang.Throwable -> L21
            if (r0 == 0) goto L23
            monitor-exit(r7)
            return r2
        L21:
            r8 = move-exception
            goto L44
        L23:
            com.apple.android.music.playback.player.fastplayback.FastPlaybackCache r0 = com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.INSTANCE     // Catch: java.lang.Throwable -> L21
            long r3 = r0.getAssetSize(r8)     // Catch: java.lang.Throwable -> L21
            java.util.Map<java.lang.String, java.io.File> r0 = r7.assetFiles     // Catch: java.lang.Throwable -> L21
            java.lang.Object r8 = r0.get(r8)     // Catch: java.lang.Throwable -> L21
            java.io.File r8 = (java.io.File) r8     // Catch: java.lang.Throwable -> L21
            r5 = 0
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 <= 0) goto L42
            if (r8 == 0) goto L42
            long r5 = r8.length()     // Catch: java.lang.Throwable -> L21
            int r8 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r8 != 0) goto L42
            r1 = r2
        L42:
            monitor-exit(r7)
            return r1
        L44:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L21
            throw r8
    }

    public synchronized void removeAsset(java.lang.String r2) {
            r1 = this;
            monitor-enter(r1)
            java.util.Map<java.lang.String, java.io.File> r0 = r1.assetFiles     // Catch: java.lang.Throwable -> L15
            java.lang.Object r2 = r0.remove(r2)     // Catch: java.lang.Throwable -> L15
            java.io.File r2 = (java.io.File) r2     // Catch: java.lang.Throwable -> L15
            if (r2 == 0) goto L17
            boolean r0 = r2.delete()     // Catch: java.lang.Throwable -> L15
            if (r0 != 0) goto L17
            r2.toString()     // Catch: java.lang.Throwable -> L15
            goto L17
        L15:
            r2 = move-exception
            goto L19
        L17:
            monitor-exit(r1)
            return
        L19:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L15
            throw r2
    }

    public synchronized boolean removeFlavorCached(long r6, java.lang.String r8) {
            r5 = this;
            monitor-enter(r5)
            boolean r0 = r5.isNotCacheable()     // Catch: java.lang.Throwable -> L1a
            r1 = 0
            if (r0 == 0) goto La
            monitor-exit(r5)
            return r1
        La:
            int[] r0 = com.apple.android.music.playback.player.cache.MediaAssetCache.protectionTypes     // Catch: java.lang.Throwable -> L1a
            int r2 = r0.length     // Catch: java.lang.Throwable -> L1a
            r3 = r1
        Le:
            if (r1 >= r2) goto L1c
            r4 = r0[r1]     // Catch: java.lang.Throwable -> L1a
            boolean r4 = r5.deleteFlavorCached(r6, r4, r8)     // Catch: java.lang.Throwable -> L1a
            r3 = r3 | r4
            int r1 = r1 + 1
            goto Le
        L1a:
            r6 = move-exception
            goto L1e
        L1c:
            monitor-exit(r5)
            return r3
        L1e:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1a
            throw r6
    }

    public synchronized void removeInfo(java.lang.String r2) {
            r1 = this;
            monitor-enter(r1)
            java.util.Map<java.lang.String, java.io.File> r0 = r1.infoFiles     // Catch: java.lang.Throwable -> L15
            java.lang.Object r2 = r0.remove(r2)     // Catch: java.lang.Throwable -> L15
            java.io.File r2 = (java.io.File) r2     // Catch: java.lang.Throwable -> L15
            if (r2 == 0) goto L17
            boolean r0 = r2.delete()     // Catch: java.lang.Throwable -> L15
            if (r0 != 0) goto L17
            r2.toString()     // Catch: java.lang.Throwable -> L15
            goto L17
        L15:
            r2 = move-exception
            goto L19
        L17:
            monitor-exit(r1)
            return
        L19:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L15
            throw r2
    }

    public synchronized void scanAssets() {
            r12 = this;
            monitor-enter(r12)
            boolean r0 = r12.cancelScanAsset     // Catch: java.lang.Throwable -> L3c
            if (r0 == 0) goto L7
            monitor-exit(r12)
            return
        L7:
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r12.mediaPlayerContext     // Catch: java.lang.Throwable -> L3c
            java.io.File r0 = r0.getAssetCacheDirectory()     // Catch: java.lang.Throwable -> L3c
            if (r0 != 0) goto L11
            monitor-exit(r12)
            return
        L11:
            com.apple.android.music.playback.player.cache.MediaAssetCache$InfoFilenameFilter r1 = new com.apple.android.music.playback.player.cache.MediaAssetCache$InfoFilenameFilter     // Catch: java.lang.Throwable -> L3c
            r2 = 0
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L3c
            java.io.File[] r1 = r0.listFiles(r1)     // Catch: java.lang.Throwable -> L3c
            if (r1 != 0) goto L1f
            monitor-exit(r12)
            return
        L1f:
            com.apple.android.music.playback.player.cache.MediaAssetCache$FileModifiedTimeComparator r3 = new com.apple.android.music.playback.player.cache.MediaAssetCache$FileModifiedTimeComparator     // Catch: java.lang.Throwable -> L3c
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L3c
            java.util.Arrays.sort(r1, r3)     // Catch: java.lang.Throwable -> L3c
            int r3 = r1.length     // Catch: java.lang.Throwable -> L3c
        L28:
            if (r2 >= r3) goto L8c
            r4 = r1[r2]     // Catch: java.lang.Throwable -> L3c
            boolean r5 = r12.cancelScanAsset     // Catch: java.lang.Throwable -> L3c
            if (r5 == 0) goto L32
            monitor-exit(r12)
            return
        L32:
            com.apple.android.music.playback.model.MediaAssetInfo r5 = r12.readAssetInfo(r4)     // Catch: java.lang.Throwable -> L3c
            if (r5 != 0) goto L3e
            java.util.Objects.toString(r4)     // Catch: java.lang.Throwable -> L3c
            goto L89
        L3c:
            r0 = move-exception
            goto L8e
        L3e:
            java.lang.String r6 = cacheKey(r5)     // Catch: java.lang.Throwable -> L3c
            java.io.File r7 = new java.io.File     // Catch: java.lang.Throwable -> L3c
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3c
            r8.<init>()     // Catch: java.lang.Throwable -> L3c
            r8.append(r6)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r9 = r5.getFileExtension()     // Catch: java.lang.Throwable -> L3c
            r8.append(r9)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L3c
            r7.<init>(r0, r8)     // Catch: java.lang.Throwable -> L3c
            long r8 = r5.getFileSize()     // Catch: java.lang.Throwable -> L3c
            r10 = -1
            int r5 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r5 == 0) goto L77
            java.util.Map<java.lang.String, java.io.File> r5 = r12.infoFiles     // Catch: java.lang.Throwable -> L3c
            r5.put(r6, r4)     // Catch: java.lang.Throwable -> L3c
            java.util.Map<java.lang.String, java.io.File> r4 = r12.assetFiles     // Catch: java.lang.Throwable -> L3c
            r4.put(r6, r7)     // Catch: java.lang.Throwable -> L3c
            com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Listener r4 = r12.listener     // Catch: java.lang.Throwable -> L3c
            if (r4 == 0) goto L89
            r5 = 1
            r4.put(r6, r7, r5)     // Catch: java.lang.Throwable -> L3c
            goto L89
        L77:
            boolean r5 = r4.delete()     // Catch: java.lang.Throwable -> L3c
            if (r5 != 0) goto L80
            r4.toString()     // Catch: java.lang.Throwable -> L3c
        L80:
            boolean r4 = r7.delete()     // Catch: java.lang.Throwable -> L3c
            if (r4 != 0) goto L89
            r7.toString()     // Catch: java.lang.Throwable -> L3c
        L89:
            int r2 = r2 + 1
            goto L28
        L8c:
            monitor-exit(r12)
            return
        L8e:
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L3c
            throw r0
    }

    public synchronized void setFullyCached(java.lang.String r6) {
            r5 = this;
            monitor-enter(r5)
            boolean r0 = r5.isNotCacheable()     // Catch: java.lang.Throwable -> L3a
            if (r0 == 0) goto L9
            monitor-exit(r5)
            return
        L9:
            java.util.Map<java.lang.String, java.io.File> r0 = r5.infoFiles     // Catch: java.lang.Throwable -> L3a
            java.lang.Object r0 = r0.get(r6)     // Catch: java.lang.Throwable -> L3a
            java.io.File r0 = (java.io.File) r0     // Catch: java.lang.Throwable -> L3a
            if (r0 != 0) goto L15
            monitor-exit(r5)
            return
        L15:
            java.util.Map<java.lang.String, java.io.File> r1 = r5.assetFiles     // Catch: java.lang.Throwable -> L3a
            java.lang.Object r1 = r1.get(r6)     // Catch: java.lang.Throwable -> L3a
            java.io.File r1 = (java.io.File) r1     // Catch: java.lang.Throwable -> L3a
            if (r1 != 0) goto L21
            monitor-exit(r5)
            return
        L21:
            long r2 = r1.length()     // Catch: java.lang.Throwable -> L3a
            com.apple.android.music.playback.model.MediaAssetInfo r0 = r5.readAssetInfo(r0)     // Catch: java.lang.Throwable -> L3a
            if (r0 == 0) goto L3c
            r0.setFileSize(r2)     // Catch: java.lang.Throwable -> L3a
            r5.saveAssetInfo(r0)     // Catch: java.lang.Throwable -> L3a
            com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Listener r0 = r5.listener     // Catch: java.lang.Throwable -> L3a
            if (r0 == 0) goto L3c
            r4 = 0
            r0.put(r6, r1, r4)     // Catch: java.lang.Throwable -> L3a
            goto L3c
        L3a:
            r6 = move-exception
            goto L43
        L3c:
            com.apple.android.music.playback.player.fastplayback.FastPlaybackCache r0 = com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.INSTANCE     // Catch: java.lang.Throwable -> L3a
            r0.addAssetSize(r6, r2)     // Catch: java.lang.Throwable -> L3a
            monitor-exit(r5)
            return
        L43:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3a
            throw r6
    }

    public synchronized void setListener(com.apple.android.music.playback.player.cache.MediaAssetCacheManager.Listener r1) {
            r0 = this;
            monitor-enter(r0)
            r0.listener = r1     // Catch: java.lang.Throwable -> L5
            monitor-exit(r0)
            return
        L5:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5
            throw r1
    }
}
