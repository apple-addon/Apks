package com.apple.android.music.playback.player.fastplayback;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0012\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0012\u001a\u00020\u0013H\u0002J\u000e\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016J\u0016\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005J\u001e\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0005J\u001e\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0005J\u0016\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u000fJ\u000e\u0010!\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u0005J\u0018\u0010!\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005H\u0002J\u0016\u0010\"\u001a\u00020#2\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005J\u0016\u0010$\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005J\u0016\u0010%\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005J\b\u0010&\u001a\u00020\u0011H\u0007J\b\u0010'\u001a\u00020\u0011H\u0007J\u0018\u0010(\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005H\u0002J\u0018\u0010)\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005H\u0002J\u0018\u0010*\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005H\u0002J\u0018\u0010+\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005H\u0002J \u0010,\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010-\u001a\u00020#H\u0002J\u0018\u0010.\u001a\u00020#2\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005H\u0002J\u0018\u0010/\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005H\u0002J\u0010\u00100\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\b\u00101\u001a\u00020\u0016H\u0007J\b\u00102\u001a\u00020\u0011H\u0007J\n\u00103\u001a\u0004\u0018\u00010\nH\u0007J\b\u00104\u001a\u00020\u0011H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R&\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\r\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f0\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackCache;", "", "<init>", "()V", "TAG", "", "FAST_PLAYBACK_CACHE_DIRECTORY_NAME", "playerContext", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "cacheDir", "Ljava/io/File;", "miniSinfs", "Ljava/util/concurrent/ConcurrentMap;", "assetUrls", "assetSizes", "", "initialize", "", "initialized", "", "checkVersion", "version", "", "cleanCache", "id", "flavor", "addMiniSinf", "miniSinf", "addAssetUrl", "assetUrl", "addAssetSize", "key", "size", "getAssetSize", "getFastPlaybackData", "Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackData;", "isAvailable", "getAssetUrl", "cleanCacheMiniSinfs", "cleanCacheAssetUrls", "cleanAll", "cleanMiniSinf", "cleanAssetUrl", "cleanAssetFileSize", "writeData", "data", "readData", "deleteMiniSinf", "writeVersion", "readVersion", "deleteAllCache", "getFastPlaybackCacheDirectory", "uninitialize", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FastPlaybackCache {
    private static final java.lang.String FAST_PLAYBACK_CACHE_DIRECTORY_NAME = "playback_fast";
    public static final com.apple.android.music.playback.player.fastplayback.FastPlaybackCache INSTANCE = null;
    private static final java.lang.String TAG = "FastPlaybackCache";
    private static final java.util.concurrent.ConcurrentMap<java.lang.String, java.util.concurrent.ConcurrentMap<java.lang.String, java.lang.Long>> assetSizes = null;
    private static final java.util.concurrent.ConcurrentMap<java.lang.String, java.util.concurrent.ConcurrentMap<java.lang.String, java.lang.String>> assetUrls = null;
    private static java.io.File cacheDir;
    private static final java.util.concurrent.ConcurrentMap<java.lang.String, java.util.concurrent.ConcurrentMap<java.lang.String, java.lang.String>> miniSinfs = null;
    private static com.apple.android.music.playback.player.MediaPlayerContext playerContext;

    static {
            com.apple.android.music.playback.player.fastplayback.FastPlaybackCache r0 = new com.apple.android.music.playback.player.fastplayback.FastPlaybackCache
            r0.<init>()
            com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.INSTANCE = r0
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.miniSinfs = r0
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.assetUrls = r0
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.assetSizes = r0
            return
    }

    private FastPlaybackCache() {
            r0 = this;
            r0.<init>()
            return
    }

    private final void cleanAll(java.lang.String r2, java.lang.String r3) {
            r1 = this;
            boolean r0 = r1.initialized()
            if (r0 != 0) goto L7
            return
        L7:
            r1.cleanMiniSinf(r2, r3)
            r1.cleanAssetUrl(r2, r3)
            r1.cleanAssetFileSize(r2, r3)
            return
    }

    private final void cleanAssetFileSize(java.lang.String r2, java.lang.String r3) {
            r1 = this;
            r1.deleteMiniSinf(r2, r3)
            java.util.concurrent.ConcurrentMap<java.lang.String, java.util.concurrent.ConcurrentMap<java.lang.String, java.lang.Long>> r1 = com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.assetSizes
            boolean r0 = r1.containsKey(r2)
            if (r0 != 0) goto Lc
            goto L3a
        Lc:
            java.lang.Object r0 = r1.get(r2)
            kotlin.jvm.internal.l.d(r0)
            java.util.concurrent.ConcurrentMap r0 = (java.util.concurrent.ConcurrentMap) r0
            boolean r0 = r0.containsKey(r3)
            if (r0 != 0) goto L1c
            goto L3a
        L1c:
            java.lang.Object r0 = r1.get(r2)
            kotlin.jvm.internal.l.d(r0)
            java.util.concurrent.ConcurrentMap r0 = (java.util.concurrent.ConcurrentMap) r0
            r0.remove(r3)
            java.lang.Object r3 = r1.get(r2)
            kotlin.jvm.internal.l.d(r3)
            java.util.concurrent.ConcurrentMap r3 = (java.util.concurrent.ConcurrentMap) r3
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L3a
            r1.remove(r2)
        L3a:
            return
    }

    private final void cleanAssetUrl(java.lang.String r2, java.lang.String r3) {
            r1 = this;
            java.util.concurrent.ConcurrentMap<java.lang.String, java.util.concurrent.ConcurrentMap<java.lang.String, java.lang.String>> r1 = com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.assetUrls
            boolean r0 = r1.containsKey(r2)
            if (r0 != 0) goto L9
            goto L37
        L9:
            java.lang.Object r0 = r1.get(r2)
            kotlin.jvm.internal.l.d(r0)
            java.util.concurrent.ConcurrentMap r0 = (java.util.concurrent.ConcurrentMap) r0
            boolean r0 = r0.containsKey(r3)
            if (r0 != 0) goto L19
            goto L37
        L19:
            java.lang.Object r0 = r1.get(r2)
            kotlin.jvm.internal.l.d(r0)
            java.util.concurrent.ConcurrentMap r0 = (java.util.concurrent.ConcurrentMap) r0
            r0.remove(r3)
            java.lang.Object r3 = r1.get(r2)
            kotlin.jvm.internal.l.d(r3)
            java.util.concurrent.ConcurrentMap r3 = (java.util.concurrent.ConcurrentMap) r3
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L37
            r1.remove(r2)
        L37:
            return
    }

    private final void cleanMiniSinf(java.lang.String r2, java.lang.String r3) {
            r1 = this;
            r1.deleteMiniSinf(r2, r3)
            java.util.concurrent.ConcurrentMap<java.lang.String, java.util.concurrent.ConcurrentMap<java.lang.String, java.lang.String>> r1 = com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.miniSinfs
            boolean r0 = r1.containsKey(r2)
            if (r0 != 0) goto Lc
            goto L3a
        Lc:
            java.lang.Object r0 = r1.get(r2)
            kotlin.jvm.internal.l.d(r0)
            java.util.concurrent.ConcurrentMap r0 = (java.util.concurrent.ConcurrentMap) r0
            boolean r0 = r0.containsKey(r3)
            if (r0 != 0) goto L1c
            goto L3a
        L1c:
            java.lang.Object r0 = r1.get(r2)
            kotlin.jvm.internal.l.d(r0)
            java.util.concurrent.ConcurrentMap r0 = (java.util.concurrent.ConcurrentMap) r0
            r0.remove(r3)
            java.lang.Object r3 = r1.get(r2)
            kotlin.jvm.internal.l.d(r3)
            java.util.concurrent.ConcurrentMap r3 = (java.util.concurrent.ConcurrentMap) r3
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L3a
            r1.remove(r2)
        L3a:
            return
    }

    private final void deleteMiniSinf(java.lang.String r4, java.lang.String r5) {
            r3 = this;
            java.lang.String r0 = "Error playback-fast data "
            java.io.File r3 = r3.getFastPlaybackCacheDirectory()
            if (r3 == 0) goto L4f
            boolean r1 = r3.canRead()
            if (r1 == 0) goto L4f
            java.io.File r1 = new java.io.File     // Catch: java.lang.ClassNotFoundException -> L36 java.io.IOException -> L38
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.ClassNotFoundException -> L36 java.io.IOException -> L38
            r2.<init>()     // Catch: java.lang.ClassNotFoundException -> L36 java.io.IOException -> L38
            r2.append(r4)     // Catch: java.lang.ClassNotFoundException -> L36 java.io.IOException -> L38
            java.lang.String r4 = "_"
            r2.append(r4)     // Catch: java.lang.ClassNotFoundException -> L36 java.io.IOException -> L38
            r2.append(r5)     // Catch: java.lang.ClassNotFoundException -> L36 java.io.IOException -> L38
            java.lang.String r4 = ".minisinf"
            r2.append(r4)     // Catch: java.lang.ClassNotFoundException -> L36 java.io.IOException -> L38
            java.lang.String r4 = r2.toString()     // Catch: java.lang.ClassNotFoundException -> L36 java.io.IOException -> L38
            r1.<init>(r3, r4)     // Catch: java.lang.ClassNotFoundException -> L36 java.io.IOException -> L38
            boolean r3 = r1.exists()     // Catch: java.lang.ClassNotFoundException -> L36 java.io.IOException -> L38
            if (r3 == 0) goto L3a
            r1.delete()     // Catch: java.lang.ClassNotFoundException -> L36 java.io.IOException -> L38
            goto L3a
        L36:
            r3 = move-exception
            goto L3d
        L38:
            r3 = move-exception
            goto L46
        L3a:
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.ClassNotFoundException -> L36 java.io.IOException -> L38
            return
        L3d:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r0)
            r4.append(r3)
            goto L4e
        L46:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r0)
            r4.append(r3)
        L4e:
            return
        L4f:
            java.io.FileNotFoundException r3 = new java.io.FileNotFoundException
            java.io.File r4 = com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.cacheDir
            if (r4 == 0) goto L5a
            java.lang.String r4 = r4.getAbsolutePath()
            goto L5b
        L5a:
            r4 = 0
        L5b:
            java.lang.String r5 = "Invalid directory for loading playback-fast storage - "
            java.lang.String r4 = A.b.e(r5, r4)
            r3.<init>(r4)
            p080dc.c.c(r3)
            return
    }

    private final long getAssetSize(java.lang.String r7, java.lang.String r8) {
            r6 = this;
            monitor-enter(r6)
            com.apple.android.music.playback.player.fastplayback.FastPlaybackCache r0 = com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.INSTANCE     // Catch: java.lang.Throwable -> L3b
            boolean r1 = r0.initialized()     // Catch: java.lang.Throwable -> L3b
            r2 = -1
            if (r1 != 0) goto Ld
            monitor-exit(r6)
            return r2
        Ld:
            java.util.concurrent.ConcurrentMap<java.lang.String, java.util.concurrent.ConcurrentMap<java.lang.String, java.lang.Long>> r1 = com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.assetSizes     // Catch: java.lang.Throwable -> L3b
            boolean r4 = r1.containsKey(r7)     // Catch: java.lang.Throwable -> L3b
            if (r4 == 0) goto L3d
            java.lang.Object r4 = r1.get(r7)     // Catch: java.lang.Throwable -> L3b
            kotlin.jvm.internal.l.d(r4)     // Catch: java.lang.Throwable -> L3b
            java.util.concurrent.ConcurrentMap r4 = (java.util.concurrent.ConcurrentMap) r4     // Catch: java.lang.Throwable -> L3b
            boolean r4 = r4.containsKey(r8)     // Catch: java.lang.Throwable -> L3b
            if (r4 == 0) goto L3d
            java.lang.Object r1 = r1.get(r7)     // Catch: java.lang.Throwable -> L3b
            kotlin.jvm.internal.l.d(r1)     // Catch: java.lang.Throwable -> L3b
            java.util.concurrent.ConcurrentMap r1 = (java.util.concurrent.ConcurrentMap) r1     // Catch: java.lang.Throwable -> L3b
            java.lang.Object r1 = r1.get(r8)     // Catch: java.lang.Throwable -> L3b
            kotlin.jvm.internal.l.d(r1)     // Catch: java.lang.Throwable -> L3b
            java.lang.Number r1 = (java.lang.Number) r1     // Catch: java.lang.Throwable -> L3b
            long r4 = r1.longValue()     // Catch: java.lang.Throwable -> L3b
            goto L3e
        L3b:
            r7 = move-exception
            goto L4e
        L3d:
            r4 = r2
        L3e:
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 == 0) goto L44
            monitor-exit(r6)
            return r4
        L44:
            com.apple.android.music.playback.player.fastplayback.FastPlaybackData r7 = r0.readData(r7, r8)     // Catch: java.lang.Throwable -> L3b
            long r7 = r7.getSize()     // Catch: java.lang.Throwable -> L3b
            monitor-exit(r6)
            return r7
        L4e:
            monitor-exit(r6)
            throw r7
    }

    private final boolean initialized() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayerContext r0 = com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.playerContext
            if (r0 == 0) goto Lb
            java.io.File r0 = com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.cacheDir
            if (r0 != 0) goto L9
            goto Lb
        L9:
            r0 = 1
            return r0
        Lb:
            r0 = 0
            return r0
    }

    private final com.apple.android.music.playback.player.fastplayback.FastPlaybackData readData(java.lang.String r9, java.lang.String r10) {
            r8 = this;
            com.apple.android.music.playback.player.fastplayback.FastPlaybackData r1 = new com.apple.android.music.playback.player.fastplayback.FastPlaybackData
            r6 = 7
            r7 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r1.<init>(r2, r3, r4, r6, r7)
            java.io.File r8 = r8.getFastPlaybackCacheDirectory()
            if (r8 == 0) goto Lb5
            boolean r0 = r8.canRead()
            if (r0 == 0) goto Lb5
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6c java.lang.ClassNotFoundException -> L85 java.io.IOException -> L89
            r0.<init>()     // Catch: java.lang.Throwable -> L6c java.lang.ClassNotFoundException -> L85 java.io.IOException -> L89
            r0.append(r9)     // Catch: java.lang.Throwable -> L6c java.lang.ClassNotFoundException -> L85 java.io.IOException -> L89
            java.lang.String r9 = "_"
            r0.append(r9)     // Catch: java.lang.Throwable -> L6c java.lang.ClassNotFoundException -> L85 java.io.IOException -> L89
            r0.append(r10)     // Catch: java.lang.Throwable -> L6c java.lang.ClassNotFoundException -> L85 java.io.IOException -> L89
            java.lang.String r9 = ".minisinf"
            r0.append(r9)     // Catch: java.lang.Throwable -> L6c java.lang.ClassNotFoundException -> L85 java.io.IOException -> L89
            java.lang.String r9 = r0.toString()     // Catch: java.lang.Throwable -> L6c java.lang.ClassNotFoundException -> L85 java.io.IOException -> L89
            java.io.File r10 = new java.io.File     // Catch: java.lang.Throwable -> L6c java.lang.ClassNotFoundException -> L85 java.io.IOException -> L89
            r10.<init>(r8, r9)     // Catch: java.lang.Throwable -> L6c java.lang.ClassNotFoundException -> L85 java.io.IOException -> L89
            boolean r8 = r10.exists()     // Catch: java.lang.Throwable -> L6c java.lang.ClassNotFoundException -> L6f java.io.IOException -> L73
            if (r8 == 0) goto L77
            android.util.AtomicFile r8 = new android.util.AtomicFile     // Catch: java.lang.Throwable -> L6c java.lang.ClassNotFoundException -> L6f java.io.IOException -> L73
            r8.<init>(r10)     // Catch: java.lang.Throwable -> L6c java.lang.ClassNotFoundException -> L6f java.io.IOException -> L73
            java.io.ObjectInputStream r9 = new java.io.ObjectInputStream     // Catch: java.lang.Throwable -> L6c java.lang.ClassNotFoundException -> L6f java.io.IOException -> L73
            java.io.FileInputStream r8 = r8.openRead()     // Catch: java.lang.Throwable -> L6c java.lang.ClassNotFoundException -> L6f java.io.IOException -> L73
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L6c java.lang.ClassNotFoundException -> L6f java.io.IOException -> L73
            java.lang.Object r8 = r9.readObject()     // Catch: java.lang.Throwable -> L60 java.lang.ClassNotFoundException -> L64 java.io.IOException -> L68
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.String"
            kotlin.jvm.internal.l.e(r8, r0)     // Catch: java.lang.Throwable -> L60 java.lang.ClassNotFoundException -> L64 java.io.IOException -> L68
            java.lang.String r8 = (java.lang.String) r8     // Catch: java.lang.Throwable -> L60 java.lang.ClassNotFoundException -> L64 java.io.IOException -> L68
            r1.setMiniSinf(r8)     // Catch: java.lang.Throwable -> L60 java.lang.ClassNotFoundException -> L64 java.io.IOException -> L68
            long r2 = r9.readLong()     // Catch: java.lang.Throwable -> L60 java.lang.ClassNotFoundException -> L64 java.io.IOException -> L68
            r1.setSize(r2)     // Catch: java.lang.Throwable -> L60 java.lang.ClassNotFoundException -> L64 java.io.IOException -> L68
            r2 = r9
            goto L77
        L60:
            r0 = move-exception
            r8 = r0
            r2 = r9
            goto La9
        L64:
            r0 = move-exception
            r8 = r0
        L66:
            r2 = r10
            goto L8d
        L68:
            r0 = move-exception
            r8 = r0
        L6a:
            r2 = r10
            goto L9b
        L6c:
            r0 = move-exception
            r8 = r0
            goto La9
        L6f:
            r0 = move-exception
            r8 = r0
            r9 = r2
            goto L66
        L73:
            r0 = move-exception
            r8 = r0
            r9 = r2
            goto L6a
        L77:
            kotlin.Unit r8 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L6c java.lang.ClassNotFoundException -> L6f java.io.IOException -> L73
            if (r2 == 0) goto La8
            r2.close()     // Catch: java.io.IOException -> L7f
            goto La8
        L7f:
            r0 = move-exception
            r8 = r0
            r8.toString()
            goto La8
        L85:
            r0 = move-exception
            r8 = r0
            r9 = r2
            goto L8d
        L89:
            r0 = move-exception
            r8 = r0
            r9 = r2
            goto L9b
        L8d:
            r8.toString()     // Catch: java.lang.Throwable -> L60
            if (r2 == 0) goto L95
            r2.delete()     // Catch: java.lang.Throwable -> L60
        L95:
            if (r9 == 0) goto La8
            r9.close()     // Catch: java.io.IOException -> L7f
            goto La8
        L9b:
            r8.toString()     // Catch: java.lang.Throwable -> L60
            if (r2 == 0) goto La3
            r2.delete()     // Catch: java.lang.Throwable -> L60
        La3:
            if (r9 == 0) goto La8
            r9.close()     // Catch: java.io.IOException -> L7f
        La8:
            return r1
        La9:
            if (r2 == 0) goto Lb4
            r2.close()     // Catch: java.io.IOException -> Laf
            goto Lb4
        Laf:
            r0 = move-exception
            r9 = r0
            r9.toString()
        Lb4:
            throw r8
        Lb5:
            java.io.FileNotFoundException r8 = new java.io.FileNotFoundException
            java.io.File r9 = com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.cacheDir
            if (r9 == 0) goto Lbf
            java.lang.String r2 = r9.getAbsolutePath()
        Lbf:
            java.lang.String r9 = "Invalid directory for loading playback-fast storage - "
            java.lang.String r9 = A.b.e(r9, r2)
            r8.<init>(r9)
            p080dc.c.c(r8)
            return r1
    }

    private final void writeData(java.lang.String r4, java.lang.String r5, com.apple.android.music.playback.player.fastplayback.FastPlaybackData r6) {
            r3 = this;
            java.io.File r3 = r3.getFastPlaybackCacheDirectory()
            r0 = 0
            if (r3 == 0) goto L45
            boolean r1 = r3.canWrite()
            if (r1 == 0) goto L45
            java.lang.String r1 = "_"
            java.lang.String r2 = ".minisinf"
            java.lang.String r4 = I3.C1283d.d(r4, r1, r5, r2)
            android.util.AtomicFile r5 = new android.util.AtomicFile
            java.io.File r1 = new java.io.File
            r1.<init>(r3, r4)
            r5.<init>(r1)
            java.io.FileOutputStream r0 = r5.startWrite()     // Catch: java.io.IOException -> L3d
            java.io.ObjectOutputStream r3 = new java.io.ObjectOutputStream     // Catch: java.io.IOException -> L3d
            r3.<init>(r0)     // Catch: java.io.IOException -> L3d
            java.lang.String r4 = r6.getMiniSinf()     // Catch: java.io.IOException -> L3d
            r3.writeObject(r4)     // Catch: java.io.IOException -> L3d
            long r1 = r6.getSize()     // Catch: java.io.IOException -> L3d
            r3.writeLong(r1)     // Catch: java.io.IOException -> L3d
            r3.flush()     // Catch: java.io.IOException -> L3d
            r5.finishWrite(r0)     // Catch: java.io.IOException -> L3d
            return
        L3d:
            r3 = move-exception
            r3.toString()
            r5.failWrite(r0)
            return
        L45:
            java.io.FileNotFoundException r3 = new java.io.FileNotFoundException
            java.io.File r4 = com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.cacheDir
            if (r4 == 0) goto L4f
            java.lang.String r0 = r4.getAbsolutePath()
        L4f:
            java.lang.String r4 = "Invalid directory for loading playback-fast storage - "
            java.lang.String r4 = A.b.e(r4, r0)
            r3.<init>(r4)
            p080dc.c.c(r3)
            return
    }

    public final void addAssetSize(java.lang.String r5, long r6) {
            r4 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r5, r0)
            monitor-enter(r4)
            r0 = 0
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 > 0) goto Le
            monitor-exit(r4)
            return
        Le:
            com.apple.android.music.playback.player.fastplayback.FastPlaybackCache r0 = com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.INSTANCE     // Catch: java.lang.Throwable -> L49
            boolean r1 = r0.initialized()     // Catch: java.lang.Throwable -> L49
            if (r1 != 0) goto L18
            monitor-exit(r4)
            return
        L18:
            java.lang.String r1 = "_"
            java.lang.String[] r1 = new java.lang.String[]{r1}     // Catch: java.lang.Throwable -> L49
            r2 = 6
            java.util.List r5 = Gj.A.a0(r5, r1, r2)     // Catch: java.lang.Throwable -> L49
            int r1 = r5.size()     // Catch: java.lang.Throwable -> L49
            r2 = 3
            if (r1 != r2) goto L65
            r1 = 0
            java.lang.Object r1 = r5.get(r1)     // Catch: java.lang.Throwable -> L49
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L49
            r2 = 2
            java.lang.Object r5 = r5.get(r2)     // Catch: java.lang.Throwable -> L49
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Throwable -> L49
            java.util.concurrent.ConcurrentMap<java.lang.String, java.util.concurrent.ConcurrentMap<java.lang.String, java.lang.Long>> r2 = com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.assetSizes     // Catch: java.lang.Throwable -> L49
            boolean r3 = r2.containsKey(r1)     // Catch: java.lang.Throwable -> L49
            if (r3 != 0) goto L4b
            java.util.concurrent.ConcurrentHashMap r3 = new java.util.concurrent.ConcurrentHashMap     // Catch: java.lang.Throwable -> L49
            r3.<init>()     // Catch: java.lang.Throwable -> L49
            r2.put(r1, r3)     // Catch: java.lang.Throwable -> L49
            goto L4b
        L49:
            r5 = move-exception
            goto L69
        L4b:
            java.lang.Long r3 = java.lang.Long.valueOf(r6)     // Catch: java.lang.Throwable -> L49
            java.lang.Object r2 = r2.get(r1)     // Catch: java.lang.Throwable -> L49
            kotlin.jvm.internal.l.d(r2)     // Catch: java.lang.Throwable -> L49
            java.util.Map r2 = (java.util.Map) r2     // Catch: java.lang.Throwable -> L49
            r2.put(r5, r3)     // Catch: java.lang.Throwable -> L49
            com.apple.android.music.playback.player.fastplayback.FastPlaybackData r2 = r0.readData(r1, r5)     // Catch: java.lang.Throwable -> L49
            r2.setSize(r6)     // Catch: java.lang.Throwable -> L49
            r0.writeData(r1, r5, r2)     // Catch: java.lang.Throwable -> L49
        L65:
            kotlin.Unit r5 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L49
            monitor-exit(r4)
            return
        L69:
            monitor-exit(r4)
            throw r5
    }

    public final void addAssetUrl(java.lang.String r3, java.lang.String r4, java.lang.String r5) {
            r2 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "flavor"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "assetUrl"
            kotlin.jvm.internal.l.g(r5, r0)
            monitor-enter(r2)
            com.apple.android.music.playback.player.fastplayback.FastPlaybackCache r0 = com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.INSTANCE     // Catch: java.lang.Throwable -> L2b
            boolean r0 = r0.initialized()     // Catch: java.lang.Throwable -> L2b
            if (r0 != 0) goto L1a
            monitor-exit(r2)
            return
        L1a:
            java.util.concurrent.ConcurrentMap<java.lang.String, java.util.concurrent.ConcurrentMap<java.lang.String, java.lang.String>> r0 = com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.assetUrls     // Catch: java.lang.Throwable -> L2b
            boolean r1 = r0.containsKey(r3)     // Catch: java.lang.Throwable -> L2b
            if (r1 != 0) goto L2d
            java.util.concurrent.ConcurrentHashMap r1 = new java.util.concurrent.ConcurrentHashMap     // Catch: java.lang.Throwable -> L2b
            r1.<init>()     // Catch: java.lang.Throwable -> L2b
            r0.put(r3, r1)     // Catch: java.lang.Throwable -> L2b
            goto L2d
        L2b:
            r3 = move-exception
            goto L3d
        L2d:
            java.lang.Object r3 = r0.get(r3)     // Catch: java.lang.Throwable -> L2b
            kotlin.jvm.internal.l.d(r3)     // Catch: java.lang.Throwable -> L2b
            java.util.Map r3 = (java.util.Map) r3     // Catch: java.lang.Throwable -> L2b
            r3.put(r4, r5)     // Catch: java.lang.Throwable -> L2b
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L2b
            monitor-exit(r2)
            return
        L3d:
            monitor-exit(r2)
            throw r3
    }

    public final void addMiniSinf(java.lang.String r4, java.lang.String r5, java.lang.String r6) {
            r3 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "flavor"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "miniSinf"
            kotlin.jvm.internal.l.g(r6, r0)
            monitor-enter(r3)
            com.apple.android.music.playback.player.fastplayback.FastPlaybackCache r0 = com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.INSTANCE     // Catch: java.lang.Throwable -> L2b
            boolean r1 = r0.initialized()     // Catch: java.lang.Throwable -> L2b
            if (r1 != 0) goto L1a
            monitor-exit(r3)
            return
        L1a:
            java.util.concurrent.ConcurrentMap<java.lang.String, java.util.concurrent.ConcurrentMap<java.lang.String, java.lang.String>> r1 = com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.miniSinfs     // Catch: java.lang.Throwable -> L2b
            boolean r2 = r1.containsKey(r4)     // Catch: java.lang.Throwable -> L2b
            if (r2 != 0) goto L2d
            java.util.concurrent.ConcurrentHashMap r2 = new java.util.concurrent.ConcurrentHashMap     // Catch: java.lang.Throwable -> L2b
            r2.<init>()     // Catch: java.lang.Throwable -> L2b
            r1.put(r4, r2)     // Catch: java.lang.Throwable -> L2b
            goto L2d
        L2b:
            r4 = move-exception
            goto L47
        L2d:
            java.lang.Object r1 = r1.get(r4)     // Catch: java.lang.Throwable -> L2b
            kotlin.jvm.internal.l.d(r1)     // Catch: java.lang.Throwable -> L2b
            java.util.Map r1 = (java.util.Map) r1     // Catch: java.lang.Throwable -> L2b
            r1.put(r5, r6)     // Catch: java.lang.Throwable -> L2b
            com.apple.android.music.playback.player.fastplayback.FastPlaybackData r1 = r0.readData(r4, r5)     // Catch: java.lang.Throwable -> L2b
            r1.setMiniSinf(r6)     // Catch: java.lang.Throwable -> L2b
            r0.writeData(r4, r5, r1)     // Catch: java.lang.Throwable -> L2b
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L2b
            monitor-exit(r3)
            return
        L47:
            monitor-exit(r3)
            throw r4
    }

    public final void checkVersion(int r4) {
            r3 = this;
            monitor-enter(r3)
            com.apple.android.music.playback.player.fastplayback.FastPlaybackCache r0 = com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.INSTANCE     // Catch: java.lang.Throwable -> L24
            boolean r1 = r0.initialized()     // Catch: java.lang.Throwable -> L24
            if (r1 != 0) goto Lb
            monitor-exit(r3)
            return
        Lb:
            int r1 = r0.readVersion()     // Catch: java.lang.Throwable -> L24
            r2 = -1
            if (r1 == r2) goto L14
            if (r1 == r4) goto L1a
        L14:
            r0.deleteAllCache()     // Catch: java.lang.Throwable -> L24
            r0.writeVersion(r4)     // Catch: java.lang.Throwable -> L24
        L1a:
            r0.cleanCacheMiniSinfs()     // Catch: java.lang.Throwable -> L24
            r0.cleanCacheAssetUrls()     // Catch: java.lang.Throwable -> L24
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L24
            monitor-exit(r3)
            return
        L24:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
    }

    public final void cleanCache(java.lang.String r5, java.lang.String r6) {
            r4 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "flavor"
            kotlin.jvm.internal.l.g(r6, r0)
            monitor-enter(r4)
            com.apple.android.music.playback.player.fastplayback.FastPlaybackCache r6 = com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.INSTANCE     // Catch: java.lang.Throwable -> L3f
            boolean r6 = r6.initialized()     // Catch: java.lang.Throwable -> L3f
            if (r6 != 0) goto L15
            monitor-exit(r4)
            return
        L15:
            java.lang.String[] r6 = com.apple.android.music.playback.model.MediaAssetFlavorType.AUDIO_FLAVORS_SORTED     // Catch: java.lang.Throwable -> L3f
            kotlin.jvm.internal.l.d(r6)     // Catch: java.lang.Throwable -> L3f
            int r0 = r6.length     // Catch: java.lang.Throwable -> L3f
            if (r0 != 0) goto L20
            bi.x r6 = p042bi.x.f36258a     // Catch: java.lang.Throwable -> L3f
            goto L27
        L20:
            java.util.ArrayList r6 = p042bi.n.p0(r6)     // Catch: java.lang.Throwable -> L3f
            java.util.Collections.reverse(r6)     // Catch: java.lang.Throwable -> L3f
        L27:
            int r0 = r6.size()     // Catch: java.lang.Throwable -> L3f
            r1 = 0
        L2c:
            if (r1 >= r0) goto L41
            java.lang.Object r2 = r6.get(r1)     // Catch: java.lang.Throwable -> L3f
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L3f
            com.apple.android.music.playback.player.fastplayback.FastPlaybackCache r3 = com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.INSTANCE     // Catch: java.lang.Throwable -> L3f
            kotlin.jvm.internal.l.d(r2)     // Catch: java.lang.Throwable -> L3f
            r3.cleanAll(r5, r2)     // Catch: java.lang.Throwable -> L3f
            int r1 = r1 + 1
            goto L2c
        L3f:
            r5 = move-exception
            goto L45
        L41:
            kotlin.Unit r5 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L3f
            monitor-exit(r4)
            return
        L45:
            monitor-exit(r4)
            throw r5
    }

    public final void cleanCacheAssetUrls() {
            r0 = this;
            java.util.concurrent.ConcurrentMap<java.lang.String, java.util.concurrent.ConcurrentMap<java.lang.String, java.lang.String>> r0 = com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.assetUrls
            r0.clear()
            return
    }

    public final void cleanCacheMiniSinfs() {
            r0 = this;
            java.util.concurrent.ConcurrentMap<java.lang.String, java.util.concurrent.ConcurrentMap<java.lang.String, java.lang.String>> r0 = com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.miniSinfs
            r0.clear()
            return
    }

    public final void deleteAllCache() {
            r2 = this;
            r2.cleanCacheMiniSinfs()
            r2.cleanCacheAssetUrls()
            java.io.File r2 = com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.cacheDir
            if (r2 != 0) goto Lb
            goto L1d
        Lb:
            java.io.File r2 = new java.io.File
            java.io.File r0 = com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.cacheDir
            java.lang.String r1 = "playback_fast"
            r2.<init>(r0, r1)
            boolean r0 = r2.exists()
            if (r0 == 0) goto L1d
            li.d.h(r2)
        L1d:
            return
    }

    public final long getAssetSize(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "_"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r1 = 6
            java.util.List r3 = Gj.A.a0(r3, r0, r1)
            int r0 = r3.size()
            r1 = 3
            if (r0 != r1) goto L2a
            r0 = 0
            java.lang.Object r0 = r3.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            r1 = 2
            java.lang.Object r3 = r3.get(r1)
            java.lang.String r3 = (java.lang.String) r3
            long r2 = r2.getAssetSize(r0, r3)
            return r2
        L2a:
            r2 = -1
            return r2
    }

    public final java.lang.String getAssetUrl(java.lang.String r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "flavor"
            kotlin.jvm.internal.l.g(r3, r0)
            monitor-enter(r1)
            com.apple.android.music.playback.player.fastplayback.FastPlaybackCache r0 = com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.INSTANCE     // Catch: java.lang.Throwable -> L17
            boolean r0 = r0.initialized()     // Catch: java.lang.Throwable -> L17
            if (r0 != 0) goto L19
            java.lang.String r2 = ""
            monitor-exit(r1)
            return r2
        L17:
            r2 = move-exception
            goto L32
        L19:
            java.util.concurrent.ConcurrentMap<java.lang.String, java.util.concurrent.ConcurrentMap<java.lang.String, java.lang.String>> r0 = com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.assetUrls     // Catch: java.lang.Throwable -> L17
            java.lang.Object r2 = r0.get(r2)     // Catch: java.lang.Throwable -> L17
            java.util.concurrent.ConcurrentMap r2 = (java.util.concurrent.ConcurrentMap) r2     // Catch: java.lang.Throwable -> L17
            if (r2 == 0) goto L2b
            java.lang.Object r2 = r2.get(r3)     // Catch: java.lang.Throwable -> L17
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L17
            if (r2 != 0) goto L30
        L2b:
            java.lang.String r2 = new java.lang.String     // Catch: java.lang.Throwable -> L17
            r2.<init>()     // Catch: java.lang.Throwable -> L17
        L30:
            monitor-exit(r1)
            return r2
        L32:
            monitor-exit(r1)
            throw r2
    }

    public final java.io.File getFastPlaybackCacheDirectory() {
            r3 = this;
            java.io.File r3 = com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.cacheDir
            r0 = 0
            if (r3 != 0) goto L6
            return r0
        L6:
            java.io.File r3 = new java.io.File
            java.io.File r1 = com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.cacheDir
            java.lang.String r2 = "playback_fast"
            r3.<init>(r1, r2)
            boolean r1 = r3.exists()
            if (r1 != 0) goto L1d
            boolean r1 = r3.mkdirs()
            if (r1 == 0) goto L1c
            goto L1d
        L1c:
            return r0
        L1d:
            return r3
    }

    public final com.apple.android.music.playback.player.fastplayback.FastPlaybackData getFastPlaybackData(java.lang.String r10, java.lang.String r11) {
            r9 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "flavor"
            kotlin.jvm.internal.l.g(r11, r0)
            monitor-enter(r9)
            com.apple.android.music.playback.player.fastplayback.FastPlaybackCache r0 = com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.INSTANCE     // Catch: java.lang.Throwable -> L20
            boolean r1 = r0.initialized()     // Catch: java.lang.Throwable -> L20
            if (r1 != 0) goto L24
            com.apple.android.music.playback.player.fastplayback.FastPlaybackData r2 = new com.apple.android.music.playback.player.fastplayback.FastPlaybackData     // Catch: java.lang.Throwable -> L20
            r7 = 7
            r8 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r2.<init>(r3, r4, r5, r7, r8)     // Catch: java.lang.Throwable -> L20
            monitor-exit(r9)
            return r2
        L20:
            r0 = move-exception
            r10 = r0
            goto Ld3
        L24:
            com.apple.android.music.playback.player.fastplayback.FastPlaybackData r1 = new com.apple.android.music.playback.player.fastplayback.FastPlaybackData     // Catch: java.lang.Throwable -> L20
            r6 = 7
            r7 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r1.<init>(r2, r3, r4, r6, r7)     // Catch: java.lang.Throwable -> L20
            java.util.concurrent.ConcurrentMap<java.lang.String, java.util.concurrent.ConcurrentMap<java.lang.String, java.lang.String>> r2 = com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.miniSinfs     // Catch: java.lang.Throwable -> L20
            boolean r3 = r2.containsKey(r10)     // Catch: java.lang.Throwable -> L20
            if (r3 == 0) goto L5b
            java.lang.Object r3 = r2.get(r10)     // Catch: java.lang.Throwable -> L20
            kotlin.jvm.internal.l.d(r3)     // Catch: java.lang.Throwable -> L20
            java.util.concurrent.ConcurrentMap r3 = (java.util.concurrent.ConcurrentMap) r3     // Catch: java.lang.Throwable -> L20
            boolean r3 = r3.containsKey(r11)     // Catch: java.lang.Throwable -> L20
            if (r3 == 0) goto L5b
            java.lang.Object r2 = r2.get(r10)     // Catch: java.lang.Throwable -> L20
            kotlin.jvm.internal.l.d(r2)     // Catch: java.lang.Throwable -> L20
            java.util.concurrent.ConcurrentMap r2 = (java.util.concurrent.ConcurrentMap) r2     // Catch: java.lang.Throwable -> L20
            java.lang.Object r2 = r2.get(r11)     // Catch: java.lang.Throwable -> L20
            kotlin.jvm.internal.l.d(r2)     // Catch: java.lang.Throwable -> L20
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L20
            r1.setMiniSinf(r2)     // Catch: java.lang.Throwable -> L20
        L5b:
            java.util.concurrent.ConcurrentMap<java.lang.String, java.util.concurrent.ConcurrentMap<java.lang.String, java.lang.Long>> r2 = com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.assetSizes     // Catch: java.lang.Throwable -> L20
            boolean r3 = r2.containsKey(r10)     // Catch: java.lang.Throwable -> L20
            if (r3 == 0) goto L8b
            java.lang.Object r3 = r2.get(r10)     // Catch: java.lang.Throwable -> L20
            kotlin.jvm.internal.l.d(r3)     // Catch: java.lang.Throwable -> L20
            java.util.concurrent.ConcurrentMap r3 = (java.util.concurrent.ConcurrentMap) r3     // Catch: java.lang.Throwable -> L20
            boolean r3 = r3.containsKey(r11)     // Catch: java.lang.Throwable -> L20
            if (r3 == 0) goto L8b
            java.lang.Object r2 = r2.get(r10)     // Catch: java.lang.Throwable -> L20
            kotlin.jvm.internal.l.d(r2)     // Catch: java.lang.Throwable -> L20
            java.util.concurrent.ConcurrentMap r2 = (java.util.concurrent.ConcurrentMap) r2     // Catch: java.lang.Throwable -> L20
            java.lang.Object r2 = r2.get(r11)     // Catch: java.lang.Throwable -> L20
            kotlin.jvm.internal.l.d(r2)     // Catch: java.lang.Throwable -> L20
            java.lang.Number r2 = (java.lang.Number) r2     // Catch: java.lang.Throwable -> L20
            long r2 = r2.longValue()     // Catch: java.lang.Throwable -> L20
            r1.setSize(r2)     // Catch: java.lang.Throwable -> L20
        L8b:
            java.lang.String r2 = r1.getMiniSinf()     // Catch: java.lang.Throwable -> L20
            int r2 = r2.length()     // Catch: java.lang.Throwable -> L20
            r3 = 0
            if (r2 != 0) goto L98
            goto La0
        L98:
            long r5 = r1.getSize()     // Catch: java.lang.Throwable -> L20
            int r2 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r2 > 0) goto Lc4
        La0:
            com.apple.android.music.playback.player.fastplayback.FastPlaybackData r2 = r0.readData(r10, r11)     // Catch: java.lang.Throwable -> L20
            java.lang.String r5 = r1.getMiniSinf()     // Catch: java.lang.Throwable -> L20
            int r5 = r5.length()     // Catch: java.lang.Throwable -> L20
            if (r5 != 0) goto Lb5
            java.lang.String r5 = r2.getMiniSinf()     // Catch: java.lang.Throwable -> L20
            r1.setMiniSinf(r5)     // Catch: java.lang.Throwable -> L20
        Lb5:
            long r5 = r1.getSize()     // Catch: java.lang.Throwable -> L20
            int r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r3 > 0) goto Lc4
            long r2 = r2.getSize()     // Catch: java.lang.Throwable -> L20
            r1.setSize(r2)     // Catch: java.lang.Throwable -> L20
        Lc4:
            java.lang.String r10 = r0.getAssetUrl(r10, r11)     // Catch: java.lang.Throwable -> L20
            int r11 = r10.length()     // Catch: java.lang.Throwable -> L20
            if (r11 <= 0) goto Ld1
            r1.setAssetUrl(r10)     // Catch: java.lang.Throwable -> L20
        Ld1:
            monitor-exit(r9)
            return r1
        Ld3:
            monitor-exit(r9)
            throw r10
    }

    public final void initialize(com.apple.android.music.playback.player.MediaPlayerContext r2) {
            r1 = this;
            java.lang.String r0 = "playerContext"
            kotlin.jvm.internal.l.g(r2, r0)
            monitor-enter(r1)
            com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.playerContext = r2     // Catch: java.lang.Throwable -> L17
            java.io.File r0 = com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.cacheDir     // Catch: java.lang.Throwable -> L17
            if (r0 != 0) goto L19
            android.content.Context r2 = r2.getApplicationContext()     // Catch: java.lang.Throwable -> L17
            java.io.File r2 = r2.getCacheDir()     // Catch: java.lang.Throwable -> L17
            com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.cacheDir = r2     // Catch: java.lang.Throwable -> L17
            goto L19
        L17:
            r2 = move-exception
            goto L1d
        L19:
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L17
            monitor-exit(r1)
            return
        L1d:
            monitor-exit(r1)
            throw r2
    }

    public final boolean isAvailable(java.lang.String r5, java.lang.String r6) {
            r4 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "flavor"
            kotlin.jvm.internal.l.g(r6, r0)
            monitor-enter(r4)
            com.apple.android.music.playback.player.fastplayback.FastPlaybackCache r0 = com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.INSTANCE     // Catch: java.lang.Throwable -> L4f
            boolean r1 = r0.initialized()     // Catch: java.lang.Throwable -> L4f
            r2 = 0
            if (r1 != 0) goto L16
            monitor-exit(r4)
            return r2
        L16:
            java.io.File r0 = r0.getFastPlaybackCacheDirectory()     // Catch: java.lang.Throwable -> L4f
            if (r0 == 0) goto L53
            boolean r1 = r0.canRead()     // Catch: java.lang.Throwable -> L4f
            if (r1 != 0) goto L23
            goto L53
        L23:
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> L4f
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4f
            r3.<init>()     // Catch: java.lang.Throwable -> L4f
            r3.append(r5)     // Catch: java.lang.Throwable -> L4f
            java.lang.String r5 = "_"
            r3.append(r5)     // Catch: java.lang.Throwable -> L4f
            r3.append(r6)     // Catch: java.lang.Throwable -> L4f
            java.lang.String r5 = ".minisinf"
            r3.append(r5)     // Catch: java.lang.Throwable -> L4f
            java.lang.String r5 = r3.toString()     // Catch: java.lang.Throwable -> L4f
            r1.<init>(r0, r5)     // Catch: java.lang.Throwable -> L4f
            boolean r5 = r1.exists()     // Catch: java.lang.Throwable -> L4f
            if (r5 == 0) goto L51
            boolean r5 = r1.canRead()     // Catch: java.lang.Throwable -> L4f
            if (r5 == 0) goto L51
            r2 = 1
            goto L51
        L4f:
            r5 = move-exception
            goto L55
        L51:
            monitor-exit(r4)
            return r2
        L53:
            monitor-exit(r4)
            return r2
        L55:
            monitor-exit(r4)
            throw r5
    }

    public final int readVersion() {
            r4 = this;
            java.io.File r4 = r4.getFastPlaybackCacheDirectory()
            r0 = 0
            r1 = -1
            if (r4 == 0) goto L7a
            boolean r2 = r4.canRead()
            if (r2 == 0) goto L7a
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L38 java.lang.ClassNotFoundException -> L4d java.io.IOException -> L50
            java.lang.String r3 = "version.minisinf"
            r2.<init>(r4, r3)     // Catch: java.lang.Throwable -> L38 java.lang.ClassNotFoundException -> L4d java.io.IOException -> L50
            boolean r4 = r2.exists()     // Catch: java.lang.Throwable -> L38 java.lang.ClassNotFoundException -> L3a java.io.IOException -> L3d
            if (r4 == 0) goto L40
            android.util.AtomicFile r4 = new android.util.AtomicFile     // Catch: java.lang.Throwable -> L38 java.lang.ClassNotFoundException -> L3a java.io.IOException -> L3d
            r4.<init>(r2)     // Catch: java.lang.Throwable -> L38 java.lang.ClassNotFoundException -> L3a java.io.IOException -> L3d
            java.io.ObjectInputStream r3 = new java.io.ObjectInputStream     // Catch: java.lang.Throwable -> L38 java.lang.ClassNotFoundException -> L3a java.io.IOException -> L3d
            java.io.FileInputStream r4 = r4.openRead()     // Catch: java.lang.Throwable -> L38 java.lang.ClassNotFoundException -> L3a java.io.IOException -> L3d
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L38 java.lang.ClassNotFoundException -> L3a java.io.IOException -> L3d
            int r1 = r3.readInt()     // Catch: java.lang.Throwable -> L2f java.lang.ClassNotFoundException -> L32 java.io.IOException -> L35
            r0 = r3
            goto L40
        L2f:
            r4 = move-exception
            r0 = r3
            goto L6f
        L32:
            r4 = move-exception
        L33:
            r0 = r2
            goto L53
        L35:
            r4 = move-exception
        L36:
            r0 = r2
            goto L61
        L38:
            r4 = move-exception
            goto L6f
        L3a:
            r4 = move-exception
            r3 = r0
            goto L33
        L3d:
            r4 = move-exception
            r3 = r0
            goto L36
        L40:
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L38 java.lang.ClassNotFoundException -> L3a java.io.IOException -> L3d
            if (r0 == 0) goto L6e
            r0.close()     // Catch: java.io.IOException -> L48
            goto L6e
        L48:
            r4 = move-exception
            r4.toString()
            goto L6e
        L4d:
            r4 = move-exception
            r3 = r0
            goto L53
        L50:
            r4 = move-exception
            r3 = r0
            goto L61
        L53:
            r4.toString()     // Catch: java.lang.Throwable -> L2f
            if (r0 == 0) goto L5b
            r0.delete()     // Catch: java.lang.Throwable -> L2f
        L5b:
            if (r3 == 0) goto L6e
            r3.close()     // Catch: java.io.IOException -> L48
            goto L6e
        L61:
            r4.toString()     // Catch: java.lang.Throwable -> L2f
            if (r0 == 0) goto L69
            r0.delete()     // Catch: java.lang.Throwable -> L2f
        L69:
            if (r3 == 0) goto L6e
            r3.close()     // Catch: java.io.IOException -> L48
        L6e:
            return r1
        L6f:
            if (r0 == 0) goto L79
            r0.close()     // Catch: java.io.IOException -> L75
            goto L79
        L75:
            r0 = move-exception
            r0.toString()
        L79:
            throw r4
        L7a:
            java.io.FileNotFoundException r4 = new java.io.FileNotFoundException
            java.io.File r2 = com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.cacheDir
            if (r2 == 0) goto L84
            java.lang.String r0 = r2.getAbsolutePath()
        L84:
            java.lang.String r2 = "Invalid directory for loading playback-fast storage - "
            java.lang.String r0 = A.b.e(r2, r0)
            r4.<init>(r0)
            p080dc.c.c(r4)
            return r1
    }

    public final void uninitialize() {
            r0 = this;
            r0 = 0
            com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.cacheDir = r0
            com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.playerContext = r0
            return
    }

    public final void writeVersion(int r5) {
            r4 = this;
            java.io.File r4 = r4.getFastPlaybackCacheDirectory()
            r0 = 0
            if (r4 == 0) goto L34
            boolean r1 = r4.canWrite()
            if (r1 == 0) goto L34
            android.util.AtomicFile r1 = new android.util.AtomicFile
            java.io.File r2 = new java.io.File
            java.lang.String r3 = "version.minisinf"
            r2.<init>(r4, r3)
            r1.<init>(r2)
            java.io.FileOutputStream r0 = r1.startWrite()     // Catch: java.io.IOException -> L2c
            java.io.ObjectOutputStream r4 = new java.io.ObjectOutputStream     // Catch: java.io.IOException -> L2c
            r4.<init>(r0)     // Catch: java.io.IOException -> L2c
            r4.writeInt(r5)     // Catch: java.io.IOException -> L2c
            r4.flush()     // Catch: java.io.IOException -> L2c
            r1.finishWrite(r0)     // Catch: java.io.IOException -> L2c
            return
        L2c:
            r4 = move-exception
            r4.toString()
            r1.failWrite(r0)
            return
        L34:
            java.io.FileNotFoundException r4 = new java.io.FileNotFoundException
            java.io.File r5 = com.apple.android.music.playback.player.fastplayback.FastPlaybackCache.cacheDir
            if (r5 == 0) goto L3e
            java.lang.String r0 = r5.getAbsolutePath()
        L3e:
            java.lang.String r5 = "Invalid directory for loading playback-fast storage - "
            java.lang.String r5 = A.b.e(r5, r0)
            r4.<init>(r5)
            p080dc.c.c(r4)
            return
    }
}
