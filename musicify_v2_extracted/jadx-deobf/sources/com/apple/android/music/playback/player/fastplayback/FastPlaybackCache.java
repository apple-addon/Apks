package com.apple.android.music.playback.player.fastplayback;

import android.util.AtomicFile;
import bi.C10075n;
import bi.C10085x;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.playback.model.MediaAssetFlavorType;
import com.apple.android.music.playback.player.MediaPlayerContext;
import com.apple.android.music.playback.util.PlayerConstants;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import li.C20405d;
import p000A.C0001b;
import p149Gj.C1708A;
import p174I3.C2212d;
import p603dc.C18088c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0012\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0012\u001a\u00020\u0013H\u0002J\u000e\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016J\u0016\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005J\u001e\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0005J\u001e\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0005J\u0016\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u000fJ\u000e\u0010!\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u0005J\u0018\u0010!\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005H\u0002J\u0016\u0010\"\u001a\u00020#2\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005J\u0016\u0010$\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005J\u0016\u0010%\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005J\b\u0010&\u001a\u00020\u0011H\u0007J\b\u0010'\u001a\u00020\u0011H\u0007J\u0018\u0010(\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005H\u0002J\u0018\u0010)\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005H\u0002J\u0018\u0010*\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005H\u0002J\u0018\u0010+\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005H\u0002J \u0010,\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010-\u001a\u00020#H\u0002J\u0018\u0010.\u001a\u00020#2\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005H\u0002J\u0018\u0010/\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005H\u0002J\u0010\u00100\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\b\u00101\u001a\u00020\u0016H\u0007J\b\u00102\u001a\u00020\u0011H\u0007J\n\u00103\u001a\u0004\u0018\u00010\nH\u0007J\b\u00104\u001a\u00020\u0011H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R&\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\r\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f0\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00065"}, m26487d2 = {"Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackCache;", "", "<init>", "()V", "TAG", "", "FAST_PLAYBACK_CACHE_DIRECTORY_NAME", "playerContext", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "cacheDir", "Ljava/io/File;", "miniSinfs", "Ljava/util/concurrent/ConcurrentMap;", "assetUrls", "assetSizes", "", "initialize", "", "initialized", "", "checkVersion", "version", "", "cleanCache", "id", GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS_FLAVOR, "addMiniSinf", "miniSinf", "addAssetUrl", "assetUrl", "addAssetSize", "key", PlayerConstants.KEY_PLAYBACK_ASSET_SIZE, "getAssetSize", "getFastPlaybackData", "Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackData;", "isAvailable", "getAssetUrl", "cleanCacheMiniSinfs", "cleanCacheAssetUrls", "cleanAll", "cleanMiniSinf", "cleanAssetUrl", "cleanAssetFileSize", "writeData", "data", "readData", "deleteMiniSinf", "writeVersion", "readVersion", "deleteAllCache", "getFastPlaybackCacheDirectory", "uninitialize", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class FastPlaybackCache {
    private static final String FAST_PLAYBACK_CACHE_DIRECTORY_NAME = "playback_fast";
    private static final String TAG = "FastPlaybackCache";
    private static File cacheDir;
    private static MediaPlayerContext playerContext;
    public static final FastPlaybackCache INSTANCE = new FastPlaybackCache();
    private static final ConcurrentMap<String, ConcurrentMap<String, String>> miniSinfs = new ConcurrentHashMap();
    private static final ConcurrentMap<String, ConcurrentMap<String, String>> assetUrls = new ConcurrentHashMap();
    private static final ConcurrentMap<String, ConcurrentMap<String, Long>> assetSizes = new ConcurrentHashMap();

    private FastPlaybackCache() {
    }

    private final void cleanAll(String id2, String flavor) {
        if (initialized()) {
            cleanMiniSinf(id2, flavor);
            cleanAssetUrl(id2, flavor);
            cleanAssetFileSize(id2, flavor);
        }
    }

    private final void cleanAssetFileSize(String id2, String flavor) {
        deleteMiniSinf(id2, flavor);
        ConcurrentMap<String, ConcurrentMap<String, Long>> concurrentMap = assetSizes;
        if (concurrentMap.containsKey(id2)) {
            ConcurrentMap<String, Long> concurrentMap2 = concurrentMap.get(id2);
            C19981l.m26522d(concurrentMap2);
            if (concurrentMap2.containsKey(flavor)) {
                ConcurrentMap<String, Long> concurrentMap3 = concurrentMap.get(id2);
                C19981l.m26522d(concurrentMap3);
                concurrentMap3.remove(flavor);
                ConcurrentMap<String, Long> concurrentMap4 = concurrentMap.get(id2);
                C19981l.m26522d(concurrentMap4);
                if (concurrentMap4.isEmpty()) {
                    concurrentMap.remove(id2);
                }
            }
        }
    }

    private final void cleanAssetUrl(String id2, String flavor) {
        ConcurrentMap<String, ConcurrentMap<String, String>> concurrentMap = assetUrls;
        if (concurrentMap.containsKey(id2)) {
            ConcurrentMap<String, String> concurrentMap2 = concurrentMap.get(id2);
            C19981l.m26522d(concurrentMap2);
            if (concurrentMap2.containsKey(flavor)) {
                ConcurrentMap<String, String> concurrentMap3 = concurrentMap.get(id2);
                C19981l.m26522d(concurrentMap3);
                concurrentMap3.remove(flavor);
                ConcurrentMap<String, String> concurrentMap4 = concurrentMap.get(id2);
                C19981l.m26522d(concurrentMap4);
                if (concurrentMap4.isEmpty()) {
                    concurrentMap.remove(id2);
                }
            }
        }
    }

    private final void cleanMiniSinf(String id2, String flavor) {
        deleteMiniSinf(id2, flavor);
        ConcurrentMap<String, ConcurrentMap<String, String>> concurrentMap = miniSinfs;
        if (concurrentMap.containsKey(id2)) {
            ConcurrentMap<String, String> concurrentMap2 = concurrentMap.get(id2);
            C19981l.m26522d(concurrentMap2);
            if (concurrentMap2.containsKey(flavor)) {
                ConcurrentMap<String, String> concurrentMap3 = concurrentMap.get(id2);
                C19981l.m26522d(concurrentMap3);
                concurrentMap3.remove(flavor);
                ConcurrentMap<String, String> concurrentMap4 = concurrentMap.get(id2);
                C19981l.m26522d(concurrentMap4);
                if (concurrentMap4.isEmpty()) {
                    concurrentMap.remove(id2);
                }
            }
        }
    }

    private final void deleteMiniSinf(String id2, String flavor) {
        File fastPlaybackCacheDirectory = getFastPlaybackCacheDirectory();
        if (fastPlaybackCacheDirectory == null || !fastPlaybackCacheDirectory.canRead()) {
            File file = cacheDir;
            C18088c.m24076c(new FileNotFoundException(C0001b.m5e("Invalid directory for loading playback-fast storage - ", file != null ? file.getAbsolutePath() : null)));
            return;
        }
        try {
            File file2 = new File(fastPlaybackCacheDirectory, id2 + "_" + flavor + ".minisinf");
            if (file2.exists()) {
                file2.delete();
            }
            Unit unit = Unit.f64582a;
        } catch (IOException e10) {
            new StringBuilder("Error playback-fast data ").append(e10);
        } catch (ClassNotFoundException e11) {
            new StringBuilder("Error playback-fast data ").append(e11);
        }
    }

    private final boolean initialized() {
        return (playerContext == null || cacheDir == null) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final FastPlaybackData readData(String id2, String flavor) throws Throwable {
        Throwable th2;
        ObjectInputStream objectInputStream;
        ClassNotFoundException classNotFoundException;
        ObjectInputStream objectInputStream2;
        IOException iOException;
        ObjectInputStream objectInputStream3;
        ObjectInputStream objectInputStream4;
        ObjectInputStream objectInputStream5;
        objectInputStream = null;
        objectInputStream = null;
        objectInputStream = null;
        File file = null;
        File file2 = null;
        ObjectInputStream objectInputStream6 = null;
        FastPlaybackData fastPlaybackData = new FastPlaybackData(null, null, 0L, 7, null);
        File fastPlaybackCacheDirectory = getFastPlaybackCacheDirectory();
        if (fastPlaybackCacheDirectory != null) {
            try {
                try {
                    if (fastPlaybackCacheDirectory.canRead()) {
                        try {
                            try {
                                File file3 = new File(fastPlaybackCacheDirectory, id2 + "_" + flavor + ".minisinf");
                                try {
                                    if (file3.exists()) {
                                        ObjectInputStream objectInputStream7 = new ObjectInputStream(new AtomicFile(file3).openRead());
                                        try {
                                            Object object = objectInputStream7.readObject();
                                            C19981l.m26523e(object, "null cannot be cast to non-null type kotlin.String");
                                            fastPlaybackData.setMiniSinf((String) object);
                                            fastPlaybackData.setSize(objectInputStream7.readLong());
                                            objectInputStream6 = objectInputStream7;
                                        } catch (IOException e10) {
                                            iOException = e10;
                                            objectInputStream5 = objectInputStream7;
                                            file = file3;
                                            objectInputStream3 = objectInputStream5;
                                            iOException.toString();
                                            if (file != null) {
                                                file.delete();
                                            }
                                            if (objectInputStream3 != null) {
                                                objectInputStream3.close();
                                            }
                                            return fastPlaybackData;
                                        } catch (ClassNotFoundException e11) {
                                            classNotFoundException = e11;
                                            objectInputStream4 = objectInputStream7;
                                            file2 = file3;
                                            objectInputStream2 = objectInputStream4;
                                            classNotFoundException.toString();
                                            if (file2 != null) {
                                                file2.delete();
                                            }
                                            if (objectInputStream2 != null) {
                                                objectInputStream2.close();
                                            }
                                            return fastPlaybackData;
                                        }
                                    }
                                    Unit unit = Unit.f64582a;
                                    if (objectInputStream6 != null) {
                                        objectInputStream6.close();
                                    }
                                } catch (IOException e12) {
                                    iOException = e12;
                                    objectInputStream5 = objectInputStream6;
                                } catch (ClassNotFoundException e13) {
                                    classNotFoundException = e13;
                                    objectInputStream4 = objectInputStream6;
                                }
                            } catch (Throwable th3) {
                                th2 = th3;
                                objectInputStream = objectInputStream6;
                                if (objectInputStream == 0) {
                                    throw th2;
                                }
                                try {
                                    objectInputStream.close();
                                    throw th2;
                                } catch (IOException e14) {
                                    e14.toString();
                                    throw th2;
                                }
                            }
                        } catch (IOException e15) {
                            iOException = e15;
                            objectInputStream3 = null;
                        } catch (ClassNotFoundException e16) {
                            classNotFoundException = e16;
                            objectInputStream2 = null;
                        }
                        return fastPlaybackData;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    objectInputStream = id2;
                }
            } catch (IOException e17) {
                e17.toString();
            }
        }
        File file4 = cacheDir;
        C18088c.m24076c(new FileNotFoundException(C0001b.m5e("Invalid directory for loading playback-fast storage - ", file4 != null ? file4.getAbsolutePath() : null)));
        return fastPlaybackData;
    }

    private final void writeData(String id2, String flavor, FastPlaybackData data) {
        File fastPlaybackCacheDirectory = getFastPlaybackCacheDirectory();
        FileOutputStream fileOutputStreamStartWrite = null;
        if (fastPlaybackCacheDirectory == null || !fastPlaybackCacheDirectory.canWrite()) {
            File file = cacheDir;
            C18088c.m24076c(new FileNotFoundException(C0001b.m5e("Invalid directory for loading playback-fast storage - ", file != null ? file.getAbsolutePath() : null)));
            return;
        }
        AtomicFile atomicFile = new AtomicFile(new File(fastPlaybackCacheDirectory, C2212d.m3577d(id2, "_", flavor, ".minisinf")));
        try {
            fileOutputStreamStartWrite = atomicFile.startWrite();
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStreamStartWrite);
            objectOutputStream.writeObject(data.getMiniSinf());
            objectOutputStream.writeLong(data.getSize());
            objectOutputStream.flush();
            atomicFile.finishWrite(fileOutputStreamStartWrite);
        } catch (IOException e10) {
            e10.toString();
            atomicFile.failWrite(fileOutputStreamStartWrite);
        }
    }

    public final void addAssetSize(String key, long size) {
        C19981l.m26525g(key, "key");
        synchronized (this) {
            if (size <= 0) {
                return;
            }
            try {
                FastPlaybackCache fastPlaybackCache = INSTANCE;
                if (fastPlaybackCache.initialized()) {
                    List listM2870a0 = C1708A.m2870a0(key, new String[]{"_"}, 6);
                    if (listM2870a0.size() == 3) {
                        String str = (String) listM2870a0.get(0);
                        String str2 = (String) listM2870a0.get(2);
                        ConcurrentMap<String, ConcurrentMap<String, Long>> concurrentMap = assetSizes;
                        if (!concurrentMap.containsKey(str)) {
                            concurrentMap.put(str, new ConcurrentHashMap());
                        }
                        Long lValueOf = Long.valueOf(size);
                        ConcurrentMap<String, Long> concurrentMap2 = concurrentMap.get(str);
                        C19981l.m26522d(concurrentMap2);
                        concurrentMap2.put(str2, lValueOf);
                        FastPlaybackData data = fastPlaybackCache.readData(str, str2);
                        data.setSize(size);
                        fastPlaybackCache.writeData(str, str2, data);
                    }
                    Unit unit = Unit.f64582a;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void addAssetUrl(String id2, String flavor, String assetUrl) {
        C19981l.m26525g(id2, "id");
        C19981l.m26525g(flavor, "flavor");
        C19981l.m26525g(assetUrl, "assetUrl");
        synchronized (this) {
            try {
                if (INSTANCE.initialized()) {
                    ConcurrentMap<String, ConcurrentMap<String, String>> concurrentMap = assetUrls;
                    if (!concurrentMap.containsKey(id2)) {
                        concurrentMap.put(id2, new ConcurrentHashMap());
                    }
                    ConcurrentMap<String, String> concurrentMap2 = concurrentMap.get(id2);
                    C19981l.m26522d(concurrentMap2);
                    concurrentMap2.put(flavor, assetUrl);
                    Unit unit = Unit.f64582a;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void addMiniSinf(String id2, String flavor, String miniSinf) {
        C19981l.m26525g(id2, "id");
        C19981l.m26525g(flavor, "flavor");
        C19981l.m26525g(miniSinf, "miniSinf");
        synchronized (this) {
            try {
                FastPlaybackCache fastPlaybackCache = INSTANCE;
                if (fastPlaybackCache.initialized()) {
                    ConcurrentMap<String, ConcurrentMap<String, String>> concurrentMap = miniSinfs;
                    if (!concurrentMap.containsKey(id2)) {
                        concurrentMap.put(id2, new ConcurrentHashMap());
                    }
                    ConcurrentMap<String, String> concurrentMap2 = concurrentMap.get(id2);
                    C19981l.m26522d(concurrentMap2);
                    concurrentMap2.put(flavor, miniSinf);
                    FastPlaybackData data = fastPlaybackCache.readData(id2, flavor);
                    data.setMiniSinf(miniSinf);
                    fastPlaybackCache.writeData(id2, flavor, data);
                    Unit unit = Unit.f64582a;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void checkVersion(int version) {
        synchronized (this) {
            FastPlaybackCache fastPlaybackCache = INSTANCE;
            if (fastPlaybackCache.initialized()) {
                int version2 = fastPlaybackCache.readVersion();
                if (version2 == -1 || version2 != version) {
                    fastPlaybackCache.deleteAllCache();
                    fastPlaybackCache.writeVersion(version);
                }
                fastPlaybackCache.cleanCacheMiniSinfs();
                fastPlaybackCache.cleanCacheAssetUrls();
                Unit unit = Unit.f64582a;
            }
        }
    }

    public final void cleanCache(String id2, String flavor) {
        List listM14382p0;
        C19981l.m26525g(id2, "id");
        C19981l.m26525g(flavor, "flavor");
        synchronized (this) {
            try {
                if (INSTANCE.initialized()) {
                    String[] strArr = MediaAssetFlavorType.AUDIO_FLAVORS_SORTED;
                    C19981l.m26522d(strArr);
                    if (strArr.length == 0) {
                        listM14382p0 = C10085x.f36819a;
                    } else {
                        listM14382p0 = C10075n.m14382p0(strArr);
                        Collections.reverse(listM14382p0);
                    }
                    int size = listM14382p0.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        String str = (String) listM14382p0.get(i10);
                        FastPlaybackCache fastPlaybackCache = INSTANCE;
                        C19981l.m26522d(str);
                        fastPlaybackCache.cleanAll(id2, str);
                    }
                    Unit unit = Unit.f64582a;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void cleanCacheAssetUrls() {
        assetUrls.clear();
    }

    public final void cleanCacheMiniSinfs() {
        miniSinfs.clear();
    }

    public final void deleteAllCache() {
        cleanCacheMiniSinfs();
        cleanCacheAssetUrls();
        if (cacheDir == null) {
            return;
        }
        File file = new File(cacheDir, FAST_PLAYBACK_CACHE_DIRECTORY_NAME);
        if (file.exists()) {
            C20405d.m26882h(file);
        }
    }

    public final long getAssetSize(String key) {
        C19981l.m26525g(key, "key");
        List listM2870a0 = C1708A.m2870a0(key, new String[]{"_"}, 6);
        if (listM2870a0.size() == 3) {
            return getAssetSize((String) listM2870a0.get(0), (String) listM2870a0.get(2));
        }
        return -1L;
    }

    public final String getAssetUrl(String id2, String flavor) {
        String str;
        C19981l.m26525g(id2, "id");
        C19981l.m26525g(flavor, "flavor");
        synchronized (this) {
            if (!INSTANCE.initialized()) {
                return "";
            }
            ConcurrentMap<String, String> concurrentMap = assetUrls.get(id2);
            if (concurrentMap == null || (str = concurrentMap.get(flavor)) == null) {
                str = new String();
            }
            return str;
        }
    }

    public final File getFastPlaybackCacheDirectory() {
        if (cacheDir == null) {
            return null;
        }
        File file = new File(cacheDir, FAST_PLAYBACK_CACHE_DIRECTORY_NAME);
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    public final FastPlaybackData getFastPlaybackData(String id2, String flavor) {
        C19981l.m26525g(id2, "id");
        C19981l.m26525g(flavor, "flavor");
        synchronized (this) {
            FastPlaybackCache fastPlaybackCache = INSTANCE;
            if (!fastPlaybackCache.initialized()) {
                return new FastPlaybackData(null, null, 0L, 7, null);
            }
            FastPlaybackData fastPlaybackData = new FastPlaybackData(null, null, 0L, 7, null);
            ConcurrentMap<String, ConcurrentMap<String, String>> concurrentMap = miniSinfs;
            if (concurrentMap.containsKey(id2)) {
                ConcurrentMap<String, String> concurrentMap2 = concurrentMap.get(id2);
                C19981l.m26522d(concurrentMap2);
                if (concurrentMap2.containsKey(flavor)) {
                    ConcurrentMap<String, String> concurrentMap3 = concurrentMap.get(id2);
                    C19981l.m26522d(concurrentMap3);
                    String str = concurrentMap3.get(flavor);
                    C19981l.m26522d(str);
                    fastPlaybackData.setMiniSinf(str);
                }
            }
            ConcurrentMap<String, ConcurrentMap<String, Long>> concurrentMap4 = assetSizes;
            if (concurrentMap4.containsKey(id2)) {
                ConcurrentMap<String, Long> concurrentMap5 = concurrentMap4.get(id2);
                C19981l.m26522d(concurrentMap5);
                if (concurrentMap5.containsKey(flavor)) {
                    ConcurrentMap<String, Long> concurrentMap6 = concurrentMap4.get(id2);
                    C19981l.m26522d(concurrentMap6);
                    Long l = concurrentMap6.get(flavor);
                    C19981l.m26522d(l);
                    fastPlaybackData.setSize(l.longValue());
                }
            }
            if (fastPlaybackData.getMiniSinf().length() == 0 || fastPlaybackData.getSize() <= 0) {
                FastPlaybackData data = fastPlaybackCache.readData(id2, flavor);
                if (fastPlaybackData.getMiniSinf().length() == 0) {
                    fastPlaybackData.setMiniSinf(data.getMiniSinf());
                }
                if (fastPlaybackData.getSize() <= 0) {
                    fastPlaybackData.setSize(data.getSize());
                }
            }
            String assetUrl = fastPlaybackCache.getAssetUrl(id2, flavor);
            if (assetUrl.length() > 0) {
                fastPlaybackData.setAssetUrl(assetUrl);
            }
            return fastPlaybackData;
        }
    }

    public final void initialize(MediaPlayerContext playerContext2) {
        C19981l.m26525g(playerContext2, "playerContext");
        synchronized (this) {
            try {
                playerContext = playerContext2;
                if (cacheDir == null) {
                    cacheDir = playerContext2.getApplicationContext().getCacheDir();
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean isAvailable(String id2, String flavor) {
        C19981l.m26525g(id2, "id");
        C19981l.m26525g(flavor, "flavor");
        synchronized (this) {
            FastPlaybackCache fastPlaybackCache = INSTANCE;
            boolean z10 = false;
            if (!fastPlaybackCache.initialized()) {
                return false;
            }
            File fastPlaybackCacheDirectory = fastPlaybackCache.getFastPlaybackCacheDirectory();
            if (fastPlaybackCacheDirectory != null && fastPlaybackCacheDirectory.canRead()) {
                File file = new File(fastPlaybackCacheDirectory, id2 + "_" + flavor + ".minisinf");
                if (file.exists() && file.canRead()) {
                    z10 = true;
                }
                return z10;
            }
            return false;
        }
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0030: MOVE (r0 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:49), block:B:13:0x0030 */
    public final int readVersion() throws Throwable {
        ObjectInputStream objectInputStream;
        ObjectInputStream objectInputStream2;
        File fastPlaybackCacheDirectory = getFastPlaybackCacheDirectory();
        objectInputStream = null;
        objectInputStream = null;
        objectInputStream = null;
        File file = null;
        File file2 = null;
        ObjectInputStream objectInputStream3 = null;
        int i10 = -1;
        if (fastPlaybackCacheDirectory != null) {
            try {
                try {
                    if (fastPlaybackCacheDirectory.canRead()) {
                        try {
                            try {
                                File file3 = new File(fastPlaybackCacheDirectory, "version.minisinf");
                                try {
                                    if (file3.exists()) {
                                        objectInputStream2 = new ObjectInputStream(new AtomicFile(file3).openRead());
                                        try {
                                            i10 = objectInputStream2.readInt();
                                            objectInputStream3 = objectInputStream2;
                                        } catch (IOException e10) {
                                            e = e10;
                                            file = file3;
                                            e.toString();
                                            if (file != null) {
                                                file.delete();
                                            }
                                            if (objectInputStream2 != null) {
                                                objectInputStream2.close();
                                            }
                                            return i10;
                                        } catch (ClassNotFoundException e11) {
                                            e = e11;
                                            file2 = file3;
                                            e.toString();
                                            if (file2 != null) {
                                                file2.delete();
                                            }
                                            if (objectInputStream2 != null) {
                                                objectInputStream2.close();
                                            }
                                            return i10;
                                        }
                                    }
                                    Unit unit = Unit.f64582a;
                                    if (objectInputStream3 != null) {
                                        objectInputStream3.close();
                                    }
                                } catch (IOException e12) {
                                    e = e12;
                                    objectInputStream2 = objectInputStream3;
                                } catch (ClassNotFoundException e13) {
                                    e = e13;
                                    objectInputStream2 = objectInputStream3;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                if (objectInputStream3 != null) {
                                    try {
                                        objectInputStream3.close();
                                    } catch (IOException e14) {
                                        e14.toString();
                                    }
                                }
                                throw th;
                            }
                        } catch (IOException e15) {
                            e = e15;
                            objectInputStream2 = null;
                        } catch (ClassNotFoundException e16) {
                            e = e16;
                            objectInputStream2 = null;
                        }
                        return i10;
                    }
                } catch (IOException e17) {
                    e17.toString();
                }
            } catch (Throwable th3) {
                th = th3;
                objectInputStream3 = objectInputStream;
            }
        }
        File file4 = cacheDir;
        C18088c.m24076c(new FileNotFoundException(C0001b.m5e("Invalid directory for loading playback-fast storage - ", file4 != null ? file4.getAbsolutePath() : null)));
        return -1;
    }

    public final void uninitialize() {
        cacheDir = null;
        playerContext = null;
    }

    public final void writeVersion(int version) {
        File fastPlaybackCacheDirectory = getFastPlaybackCacheDirectory();
        FileOutputStream fileOutputStreamStartWrite = null;
        if (fastPlaybackCacheDirectory == null || !fastPlaybackCacheDirectory.canWrite()) {
            File file = cacheDir;
            C18088c.m24076c(new FileNotFoundException(C0001b.m5e("Invalid directory for loading playback-fast storage - ", file != null ? file.getAbsolutePath() : null)));
            return;
        }
        AtomicFile atomicFile = new AtomicFile(new File(fastPlaybackCacheDirectory, "version.minisinf"));
        try {
            fileOutputStreamStartWrite = atomicFile.startWrite();
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStreamStartWrite);
            objectOutputStream.writeInt(version);
            objectOutputStream.flush();
            atomicFile.finishWrite(fileOutputStreamStartWrite);
        } catch (IOException e10) {
            e10.toString();
            atomicFile.failWrite(fileOutputStreamStartWrite);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003d  */
    private final long getAssetSize(String id2, String flavor) {
        long jLongValue;
        synchronized (this) {
            FastPlaybackCache fastPlaybackCache = INSTANCE;
            if (!fastPlaybackCache.initialized()) {
                return -1L;
            }
            ConcurrentMap<String, ConcurrentMap<String, Long>> concurrentMap = assetSizes;
            if (concurrentMap.containsKey(id2)) {
                ConcurrentMap<String, Long> concurrentMap2 = concurrentMap.get(id2);
                C19981l.m26522d(concurrentMap2);
                if (concurrentMap2.containsKey(flavor)) {
                    ConcurrentMap<String, Long> concurrentMap3 = concurrentMap.get(id2);
                    C19981l.m26522d(concurrentMap3);
                    Long l = concurrentMap3.get(flavor);
                    C19981l.m26522d(l);
                    jLongValue = l.longValue();
                } else {
                    jLongValue = -1;
                }
            } else {
                jLongValue = -1;
            }
            if (jLongValue != -1) {
                return jLongValue;
            }
            return fastPlaybackCache.readData(id2, flavor).getSize();
        }
    }
}
