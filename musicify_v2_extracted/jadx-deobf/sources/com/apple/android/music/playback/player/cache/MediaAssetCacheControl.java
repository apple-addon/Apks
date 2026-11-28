package com.apple.android.music.playback.player.cache;

import android.util.LruCache;
import com.apple.android.music.playback.model.AudioQuality;
import com.apple.android.music.playback.model.MediaAssetFlavorType;
import com.apple.android.music.playback.model.MediaAssetInfo;
import com.apple.android.music.playback.player.MediaPlayerContext;
import com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p149Gj.C1731v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 -2\u00020\u0001:\u0002-.B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\nJ \u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u0015J\u0010\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010 \u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0016\u0010!\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u001bJ\u0010\u0010#\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u0013H\u0002J\u0010\u0010%\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020\u001bH\u0002J\u0018\u0010'\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u000e\u0010(\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\u000eJ\b\u0010*\u001a\u00020\u0013H\u0002J\u001a\u0010+\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\n2\b\u0010\"\u001a\u0004\u0018\u00010\u001bH\u0002J\b\u0010,\u001a\u00020\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006/"}, m26487d2 = {"Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;", "Lcom/apple/android/music/playback/player/MediaPlayerContext$Listener;", "playerContext", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "<init>", "(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V", "listener", "Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;", "lruCache", "Landroid/util/LruCache;", "", "Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;", "cachedIds", "", "", "Ljava/util/concurrent/atomic/AtomicInteger;", "setListener", "", "getMaxSize", "", "isCacheable", "", "touch", "key", "put", "uri", "assetFile", "Ljava/io/File;", "isScan", "addAssetIdToCache", "mediaAssetInfo", "Lcom/apple/android/music/playback/model/MediaAssetInfo;", "removeAssetIdFromCache", "remove", "value", "createLRUCacheIfNeeded", "maxCacheSize", "parseMediaAssetInfoFromFile", "file", "isFullyCached", "hasAsset", "id", "getCacheSizeInKBFromContext", "getLruCacheDebugInfo", "onAssetCacheSizeChanged", "Companion", "CacheAsset", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MediaAssetCacheControl implements MediaPlayerContext.Listener {
    private static final String TAG = "MediaAssetCacheControl";
    private static final int bytesToKiloByte = 1024;
    private Map<Long, AtomicInteger> cachedIds;
    private MediaAssetCacheManager.Listener listener;
    private LruCache<String, CacheAsset> lruCache;
    private final MediaPlayerContext playerContext;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m26487d2 = {"Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;", "", "sizeInKB", "", "assetFile", "Ljava/io/File;", "<init>", "(JLjava/io/File;)V", "getSizeInKB", "()J", "getAssetFile", "()Ljava/io/File;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class CacheAsset {
        private final File assetFile;
        private final long sizeInKB;

        public CacheAsset(long j10, File assetFile) {
            C19981l.m26525g(assetFile, "assetFile");
            this.sizeInKB = j10;
            this.assetFile = assetFile;
        }

        public static /* synthetic */ CacheAsset copy$default(CacheAsset cacheAsset, long j10, File file, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = cacheAsset.sizeInKB;
            }
            if ((i10 & 2) != 0) {
                file = cacheAsset.assetFile;
            }
            return cacheAsset.copy(j10, file);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getSizeInKB() {
            return this.sizeInKB;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final File getAssetFile() {
            return this.assetFile;
        }

        public final CacheAsset copy(long sizeInKB, File assetFile) {
            C19981l.m26525g(assetFile, "assetFile");
            return new CacheAsset(sizeInKB, assetFile);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CacheAsset)) {
                return false;
            }
            CacheAsset cacheAsset = (CacheAsset) other;
            return this.sizeInKB == cacheAsset.sizeInKB && C19981l.m26521c(this.assetFile, cacheAsset.assetFile);
        }

        public final File getAssetFile() {
            return this.assetFile;
        }

        public final long getSizeInKB() {
            return this.sizeInKB;
        }

        public int hashCode() {
            return this.assetFile.hashCode() + (Long.hashCode(this.sizeInKB) * 31);
        }

        public String toString() {
            return "CacheAsset(sizeInKB=" + this.sizeInKB + ", assetFile=" + this.assetFile + ")";
        }
    }

    public MediaAssetCacheControl(MediaPlayerContext playerContext) {
        C19981l.m26525g(playerContext, "playerContext");
        this.playerContext = playerContext;
        this.cachedIds = new ConcurrentHashMap();
        playerContext.addListener(this);
        int cacheSizeInKBFromContext = getCacheSizeInKBFromContext();
        playerContext.getAssetCacheSize();
        createLRUCacheIfNeeded(cacheSizeInKBFromContext);
    }

    private final synchronized void addAssetIdToCache(MediaAssetInfo mediaAssetInfo) {
        try {
            if (!this.cachedIds.containsKey(Long.valueOf(mediaAssetInfo.getStoreId()))) {
                this.cachedIds.put(Long.valueOf(mediaAssetInfo.getStoreId()), new AtomicInteger());
            }
            AtomicInteger atomicInteger = this.cachedIds.get(Long.valueOf(mediaAssetInfo.getStoreId()));
            if (atomicInteger != null) {
                atomicInteger.incrementAndGet();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private final void createLRUCacheIfNeeded(int maxCacheSize) {
        if (maxCacheSize > 0) {
            this.lruCache = new LruCache<String, CacheAsset>(maxCacheSize, this) { // from class: com.apple.android.music.playback.player.cache.MediaAssetCacheControl.createLRUCacheIfNeeded.1
                final /* synthetic */ int $maxCacheSize;
                final /* synthetic */ MediaAssetCacheControl this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(maxCacheSize);
                    this.$maxCacheSize = maxCacheSize;
                    this.this$0 = this;
                }

                @Override // android.util.LruCache
                public void entryRemoved(boolean evicted, String key, CacheAsset oldValue, CacheAsset newValue) {
                    AudioQuality cachedAssetAudioQuality;
                    File assetFile = oldValue != null ? oldValue.getAssetFile() : null;
                    File assetFile2 = newValue != null ? newValue.getAssetFile() : null;
                    if (!evicted || assetFile == null || assetFile.equals(assetFile2)) {
                        return;
                    }
                    assetFile.toString();
                    MediaAssetInfo mediaAssetInfoFromFile = this.this$0.parseMediaAssetInfoFromFile(assetFile);
                    MediaAssetCacheManager.Listener listener = this.this$0.listener;
                    if (listener != null) {
                        listener.onAssetEvicted(mediaAssetInfoFromFile.getStoreId(), key, assetFile);
                    }
                    this.this$0.removeAssetIdFromCache(mediaAssetInfoFromFile);
                    Objects.toString(mediaAssetInfoFromFile);
                    if (mediaAssetInfoFromFile.getEndpointType() != 0) {
                        MediaAssetCacheManager.Listener listener2 = this.this$0.listener;
                        if (listener2 == null || (cachedAssetAudioQuality = listener2.getCachedAssetAudioQuality(mediaAssetInfoFromFile, assetFile)) == null) {
                            cachedAssetAudioQuality = AudioQuality.NONE;
                        }
                        MediaAssetCacheManager.Listener listener3 = this.this$0.listener;
                        if (listener3 != null) {
                            listener3.onMediaAssetCacheUpdated(mediaAssetInfoFromFile, cachedAssetAudioQuality, false, false);
                        }
                    }
                }

                @Override // android.util.LruCache
                public int sizeOf(String key, CacheAsset value) {
                    File assetFile = value != null ? value.getAssetFile() : null;
                    long sizeInKB = value != null ? value.getSizeInKB() : 0L;
                    if (assetFile != null) {
                        assetFile.getName();
                    }
                    size();
                    return (int) sizeInKB;
                }
            };
        }
    }

    private final int getCacheSizeInKBFromContext() {
        int assetCacheSize = (int) (this.playerContext.getAssetCacheSize() / ((long) 1024));
        if (assetCacheSize < 0) {
            return 0;
        }
        return assetCacheSize;
    }

    private final String getLruCacheDebugInfo(String key, File value) {
        LruCache<String, CacheAsset> lruCache = this.lruCache;
        Integer numValueOf = lruCache != null ? Integer.valueOf(lruCache.maxSize()) : null;
        LruCache<String, CacheAsset> lruCache2 = this.lruCache;
        Integer numValueOf2 = lruCache2 != null ? Integer.valueOf(lruCache2.size()) : null;
        LruCache<String, CacheAsset> lruCache3 = this.lruCache;
        Integer numValueOf3 = lruCache3 != null ? Integer.valueOf(lruCache3.createCount()) : null;
        LruCache<String, CacheAsset> lruCache4 = this.lruCache;
        Integer numValueOf4 = lruCache4 != null ? Integer.valueOf(lruCache4.evictionCount()) : null;
        LruCache<String, CacheAsset> lruCache5 = this.lruCache;
        Integer numValueOf5 = lruCache5 != null ? Integer.valueOf(lruCache5.putCount()) : null;
        LruCache<String, CacheAsset> lruCache6 = this.lruCache;
        Integer numValueOf6 = lruCache6 != null ? Integer.valueOf(lruCache6.hitCount()) : null;
        LruCache<String, CacheAsset> lruCache7 = this.lruCache;
        return "maxSizeInKB = " + numValueOf + " currentSizeInKB = " + numValueOf2 + " key = " + key + " file = " + value + " createCount = " + numValueOf3 + " evictionCount = " + numValueOf4 + " putCount = " + numValueOf5 + " hitCount = " + numValueOf6 + " missCount = " + (lruCache7 != null ? Integer.valueOf(lruCache7.missCount()) : null);
    }

    private final boolean isFullyCached(MediaAssetInfo mediaAssetInfo, File assetFile) {
        Objects.toString(mediaAssetInfo);
        Objects.toString(assetFile);
        MediaAssetCacheManager.Listener listener = this.listener;
        if (listener != null) {
            return listener.isFullyCachedAsset(mediaAssetInfo, assetFile);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MediaAssetInfo parseMediaAssetInfoFromFile(File file) {
        Objects.toString(file);
        String parent = file.getParent();
        if (parent == null) {
            return new MediaAssetInfo();
        }
        String path = file.getPath();
        C19981l.m26524f(path, "getPath(...)");
        String str = File.separator;
        Locale ROOT = Locale.ROOT;
        C19981l.m26524f(ROOT, "ROOT");
        String lowerCase = MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.toLowerCase(ROOT);
        C19981l.m26524f(lowerCase, "toLowerCase(...)");
        if (C1708A.m2849F(path, str + lowerCase + str, false)) {
            MediaHlsAssetData mediaHlsAssetDataDeserializing = MediaHlsAssetData.INSTANCE.deserializing(new File(parent));
            Long lM2968r = C1731v.m2968r(mediaHlsAssetDataDeserializing.getPlaybackStoreId());
            return new MediaAssetInfo(lM2968r != null ? lM2968r.longValue() : 0L, mediaHlsAssetDataDeserializing.getAdamIdLong(), MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS, mediaHlsAssetDataDeserializing.getEndpointType(), 1, MediaAssetInfo.MediaAssetInfoType.UNKNOWN);
        }
        String name = file.getName();
        C19981l.m26524f(name, "getName(...)");
        File file2 = new File(parent, C1708A.m2878i0(name, ".").concat(MediaAssetCacheManager.FILE_INFO_EXTENSION));
        MediaAssetInfo mediaAssetInfo = new MediaAssetInfo();
        try {
            mediaAssetInfo.readFromInputStream(new FileInputStream(file2));
        } catch (IOException unused) {
        }
        return mediaAssetInfo;
    }

    public static /* synthetic */ void put$default(MediaAssetCacheControl mediaAssetCacheControl, String str, File file, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        mediaAssetCacheControl.put(str, file, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized boolean removeAssetIdFromCache(MediaAssetInfo mediaAssetInfo) {
        if (!this.cachedIds.containsKey(Long.valueOf(mediaAssetInfo.getStoreId()))) {
            mediaAssetInfo.getStoreId();
            return false;
        }
        AtomicInteger atomicInteger = this.cachedIds.get(Long.valueOf(mediaAssetInfo.getStoreId()));
        Integer numValueOf = atomicInteger != null ? Integer.valueOf(atomicInteger.decrementAndGet()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            this.cachedIds.remove(Long.valueOf(mediaAssetInfo.getStoreId()));
        }
        return true;
    }

    public final int getMaxSize() {
        int iMaxSize;
        synchronized (this) {
            LruCache<String, CacheAsset> lruCache = this.lruCache;
            iMaxSize = lruCache != null ? lruCache.maxSize() : 0;
        }
        return iMaxSize;
    }

    public final boolean hasAsset(long id2) {
        return this.cachedIds.containsKey(Long.valueOf(id2));
    }

    public final boolean isCacheable() {
        return getMaxSize() > 0;
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext.Listener
    public void onAssetCacheSizeChanged() {
        synchronized (this) {
            try {
                int cacheSizeInKBFromContext = getCacheSizeInKBFromContext();
                LruCache<String, CacheAsset> lruCache = this.lruCache;
                if (lruCache == null && cacheSizeInKBFromContext > 0) {
                    createLRUCacheIfNeeded(cacheSizeInKBFromContext);
                    Unit unit = Unit.f64582a;
                } else if (cacheSizeInKBFromContext == 0) {
                    if (lruCache != null) {
                        lruCache.evictAll();
                    }
                    MediaAssetCacheManager.Listener listener = this.listener;
                    if (listener != null) {
                        listener.onCacheDisabled();
                    }
                    this.lruCache = null;
                    Unit unit2 = Unit.f64582a;
                } else if (cacheSizeInKBFromContext != getMaxSize()) {
                    getMaxSize();
                    LruCache<String, CacheAsset> lruCache2 = this.lruCache;
                    if (lruCache2 != null) {
                        lruCache2.resize(cacheSizeInKBFromContext);
                        Unit unit3 = Unit.f64582a;
                    }
                } else {
                    Unit unit4 = Unit.f64582a;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void put(String uri, File assetFile, boolean isScan) {
        AudioQuality cachedAssetAudioQuality;
        C19981l.m26525g(uri, "uri");
        C19981l.m26525g(assetFile, "assetFile");
        synchronized (this) {
            try {
                MediaAssetCacheUtil.Companion companion = MediaAssetCacheUtil.INSTANCE;
                if (!companion.isInfoFile(uri) && !companion.isHlsManifestFile(uri) && isCacheable()) {
                    try {
                        LruCache<String, CacheAsset> lruCache = this.lruCache;
                        if (lruCache != null) {
                            lruCache.size();
                        }
                        LruCache<String, CacheAsset> lruCache2 = this.lruCache;
                        if (lruCache2 != null) {
                            lruCache2.put(uri, new CacheAsset(assetFile.length() / ((long) 1024), assetFile));
                        }
                        assetFile.getName();
                        long length = assetFile.length() / ((long) 1024);
                        LruCache<String, CacheAsset> lruCache3 = this.lruCache;
                        if (lruCache3 != null) {
                            lruCache3.size();
                        }
                        MediaAssetInfo mediaAssetInfoFromFile = parseMediaAssetInfoFromFile(assetFile);
                        if (isFullyCached(mediaAssetInfoFromFile, assetFile)) {
                            addAssetIdToCache(mediaAssetInfoFromFile);
                            getLruCacheDebugInfo(uri, assetFile);
                            Objects.toString(mediaAssetInfoFromFile);
                            if (mediaAssetInfoFromFile.getEndpointType() != 0) {
                                MediaAssetCacheManager.Listener listener = this.listener;
                                if (listener == null || (cachedAssetAudioQuality = listener.getCachedAssetAudioQuality(mediaAssetInfoFromFile, assetFile)) == null) {
                                    cachedAssetAudioQuality = AudioQuality.NONE;
                                }
                                MediaAssetCacheManager.Listener listener2 = this.listener;
                                if (listener2 != null) {
                                    listener2.onMediaAssetCacheUpdated(mediaAssetInfoFromFile, cachedAssetAudioQuality, true, isScan);
                                }
                            }
                        }
                    } catch (IllegalStateException e10) {
                        throw new IllegalStateException(e10 + ".message; extra info: fileSizeInKB = " + (assetFile.length() / ((long) 1024)) + " " + getLruCacheDebugInfo(uri, assetFile), e10);
                    }
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void remove(String key, File value) {
        C19981l.m26525g(key, "key");
        C19981l.m26525g(value, "value");
        synchronized (this) {
            try {
                MediaAssetCacheUtil.Companion companion = MediaAssetCacheUtil.INSTANCE;
                if (!companion.isInfoFile(key) && !companion.isHlsManifestFile(key) && isCacheable()) {
                    try {
                        LruCache<String, CacheAsset> lruCache = this.lruCache;
                        if (lruCache != null) {
                            lruCache.size();
                        }
                        LruCache<String, CacheAsset> lruCache2 = this.lruCache;
                        if (lruCache2 != null) {
                            lruCache2.remove(key);
                        }
                        value.getName();
                        long length = value.length() / ((long) 1024);
                        LruCache<String, CacheAsset> lruCache3 = this.lruCache;
                        if (lruCache3 != null) {
                            lruCache3.size();
                        }
                    } catch (IllegalStateException e10) {
                        throw new IllegalStateException(e10 + ".message; extra info: " + getLruCacheDebugInfo(key, null), e10);
                    }
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void setListener(MediaAssetCacheManager.Listener listener) {
        C19981l.m26525g(listener, "listener");
        this.listener = listener;
    }

    public final void touch(String key) {
        C19981l.m26525g(key, "key");
        synchronized (this) {
            MediaAssetCacheUtil.Companion companion = MediaAssetCacheUtil.INSTANCE;
            if (!companion.isInfoFile(key) && !companion.isHlsManifestFile(key) && isCacheable()) {
                String lruCacheDebugInfo = getLruCacheDebugInfo(key, null);
                try {
                    LruCache<String, CacheAsset> lruCache = this.lruCache;
                    if (lruCache != null) {
                        lruCache.get(key);
                    }
                } catch (IllegalStateException e10) {
                    throw new IllegalStateException(e10 + ".message; extra info: " + lruCacheDebugInfo, e10);
                }
            }
            Unit unit = Unit.f64582a;
        }
    }
}
