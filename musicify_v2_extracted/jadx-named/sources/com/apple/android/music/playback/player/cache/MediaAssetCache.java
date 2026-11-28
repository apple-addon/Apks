package com.apple.android.music.playback.player.cache;

import android.net.Uri;
import com.apple.android.music.playback.model.MediaAssetFlavorType;
import com.apple.android.music.playback.model.MediaAssetInfo;
import com.apple.android.music.playback.player.MediaPlayerContext;
import com.apple.android.music.playback.player.fastplayback.FastPlaybackCache;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.Objects;
import p000A.C0002c;
import p108F.C1199a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
final class MediaAssetCache {
    private static final String TAG = "MediaAssetCache";
    private static final int[] protectionTypes = {1, 2, 3, 4, 5, 6, 7};
    private volatile boolean cancelScanAsset;
    private MediaAssetCacheManager.Listener listener;
    private final MediaPlayerContext mediaPlayerContext;
    private final Map<String, File> infoFiles = Collections.synchronizedMap(new C1199a());
    private final Map<String, File> assetFiles = Collections.synchronizedMap(new C1199a());

    /* JADX INFO: compiled from: MusicApp */
    public static final class FileModifiedTimeComparator implements Comparator<File> {
        public /* synthetic */ FileModifiedTimeComparator(int i10) {
            this();
        }

        private FileModifiedTimeComparator() {
        }

        @Override // java.util.Comparator
        public int compare(File file, File file2) {
            if (file == null && file2 == null) {
                return 0;
            }
            if (file == null) {
                return -1;
            }
            if (file2 == null) {
                return 1;
            }
            return Long.compare(file.lastModified(), file2.lastModified());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class InfoFilenameFilter implements FilenameFilter {
        public /* synthetic */ InfoFilenameFilter(int i10) {
            this();
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.endsWith(MediaAssetCacheManager.FILE_INFO_EXTENSION);
        }

        private InfoFilenameFilter() {
        }
    }

    public MediaAssetCache(MediaPlayerContext mediaPlayerContext) {
        this.mediaPlayerContext = mediaPlayerContext;
    }

    public static String cacheKey(MediaAssetInfo mediaAssetInfo) {
        return cacheKey(mediaAssetInfo.getStoreId(), mediaAssetInfo.getProtectionType(), mediaAssetInfo.getFlavor());
    }

    private boolean deleteFlavorCached(long j10, int i10, String str) {
        String strCacheKey = cacheKey(j10, i10, str);
        File file = this.infoFiles.get(strCacheKey);
        boolean z10 = false;
        if (file == null) {
            return false;
        }
        MediaAssetInfo assetInfo = readAssetInfo(file);
        boolean z11 = true;
        if (assetInfo != null) {
            String strCacheKey2 = cacheKey(assetInfo);
            File file2 = this.assetFiles.get(strCacheKey2);
            if (file2 != null && file2.length() > 0 && file2.delete()) {
                file2.getName();
                MediaAssetCacheManager.Listener listener = this.listener;
                if (listener != null) {
                    listener.remove(strCacheKey, file2);
                }
                z10 = true;
            }
            this.assetFiles.remove(strCacheKey2);
        }
        if (file.length() <= 0 || !file.delete()) {
            z11 = z10;
        } else {
            file.getName();
        }
        this.infoFiles.remove(strCacheKey);
        return z11;
    }

    private static int indexOfFlavor(String[] strArr, String str) {
        int length = strArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (strArr[i10].equals(str)) {
                return i10;
            }
        }
        return strArr.length - 1;
    }

    private boolean isAnyFlavorCached(long j10, int i10, String[] strArr) {
        for (String str : strArr) {
            if (isFullyCached(cacheKey(j10, i10, str))) {
                return true;
            }
        }
        return false;
    }

    private boolean isAssetFullyCached(MediaAssetInfo mediaAssetInfo) {
        File file;
        return (mediaAssetInfo == null || (file = this.assetFiles.get(cacheKey(mediaAssetInfo))) == null || file.length() != mediaAssetInfo.getFileSize()) ? false : true;
    }

    private boolean isNotCacheable() {
        MediaAssetCacheManager.Listener listener;
        return (this.mediaPlayerContext.isAssetCacheEnabled() && (listener = this.listener) != null && listener.isCacheAvailable()) ? false : true;
    }

    private MediaAssetInfo readAssetInfo(File file) {
        MediaAssetInfo mediaAssetInfo = new MediaAssetInfo();
        try {
            mediaAssetInfo.readFromInputStream(new FileInputStream(file));
            return mediaAssetInfo;
        } catch (IOException unused) {
            return null;
        }
    }

    private String saveAssetInfo(MediaAssetInfo mediaAssetInfo) throws Throwable {
        FileOutputStream fileOutputStream;
        String strCacheKey = cacheKey(mediaAssetInfo);
        if (mediaAssetInfo.getType() != MediaAssetInfo.MediaAssetInfoType.PROGRESSIVE_DOWNLOAD_WITH_MINISINF && mediaAssetInfo.getType() != MediaAssetInfo.MediaAssetInfoType.CACHE_WITH_MINISINF) {
            File assetCacheDirectory = this.mediaPlayerContext.getAssetCacheDirectory();
            FileOutputStream fileOutputStream2 = null;
            if (assetCacheDirectory == null) {
                return null;
            }
            try {
                fileOutputStream = new FileOutputStream(new File(assetCacheDirectory, C0002c.m10d(strCacheKey, MediaAssetCacheManager.FILE_INFO_EXTENSION)));
                try {
                    mediaAssetInfo.writeToOutputStream(fileOutputStream);
                    try {
                        fileOutputStream.close();
                        return strCacheKey;
                    } catch (IOException unused) {
                    }
                } catch (IOException unused2) {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused3) {
                        }
                    }
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream2 = fileOutputStream;
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (IOException unused4) {
                        }
                    }
                    throw th;
                }
            } catch (IOException unused5) {
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
            }
        }
        return strCacheKey;
    }

    public synchronized String addEntry(MediaAssetInfo mediaAssetInfo) {
        MediaAssetInfo assetInfo;
        try {
            if (isNotCacheable()) {
                return null;
            }
            File assetCacheDirectory = this.mediaPlayerContext.getAssetCacheDirectory();
            if (assetCacheDirectory == null) {
                return null;
            }
            File file = this.infoFiles.get(cacheKey(mediaAssetInfo));
            if (file != null && (assetInfo = readAssetInfo(file)) != null && assetInfo.getFileSize() != -1 && mediaAssetInfo.getFileSize() == -1) {
                mediaAssetInfo.setFileSize(assetInfo.getFileSize());
            }
            String strSaveAssetInfo = saveAssetInfo(mediaAssetInfo);
            if (strSaveAssetInfo != null) {
                this.infoFiles.put(strSaveAssetInfo, new File(assetCacheDirectory, strSaveAssetInfo.concat(MediaAssetCacheManager.FILE_INFO_EXTENSION)));
                this.assetFiles.put(strSaveAssetInfo, new File(assetCacheDirectory, strSaveAssetInfo + mediaAssetInfo.getFileExtension()));
            }
            return strSaveAssetInfo;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void cancelScanAsset() {
        this.cancelScanAsset = true;
    }

    public synchronized void clearAssetInfo() {
        this.infoFiles.clear();
        this.assetFiles.clear();
    }

    public synchronized File getAssetFile(String str) {
        try {
            if (isNotCacheable()) {
                return null;
            }
            File file = this.infoFiles.get(str);
            File file2 = this.assetFiles.get(str);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (file != null) {
                file.setLastModified(jCurrentTimeMillis);
            }
            if (file2 != null) {
                file2.setLastModified(jCurrentTimeMillis);
            }
            return file2;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized MediaAssetInfo getAssetInfo(long j10, int i10, String str) {
        if (isNotCacheable()) {
            return null;
        }
        int iIndexOfFlavor = indexOfFlavor(MediaAssetFlavorType.AUDIO_FLAVORS_SORTED, str);
        for (int i11 = 0; i11 <= iIndexOfFlavor; i11++) {
            MediaAssetInfo assetInfo = getAssetInfo(cacheKey(j10, i10, MediaAssetFlavorType.AUDIO_FLAVORS_SORTED[i11]));
            if (assetInfo != null) {
                return assetInfo;
            }
        }
        return null;
    }

    public synchronized void invalidateCache(String str) {
        if (isNotCacheable()) {
            return;
        }
        long assetSize = FastPlaybackCache.INSTANCE.getAssetSize(str);
        File file = this.assetFiles.get(str);
        if (assetSize <= 0 && file != null && file.exists() && !file.delete()) {
            file.toString();
        }
    }

    public synchronized boolean isFullyCached(String str) {
        boolean z10 = false;
        if (isNotCacheable()) {
            return false;
        }
        File file = this.infoFiles.get(str);
        if (file != null && isAssetFullyCached(readAssetInfo(file))) {
            return true;
        }
        long assetSize = FastPlaybackCache.INSTANCE.getAssetSize(str);
        File file2 = this.assetFiles.get(str);
        if (assetSize > 0 && file2 != null && file2.length() == assetSize) {
            z10 = true;
        }
        return z10;
    }

    public synchronized void removeAsset(String str) {
        File fileRemove = this.assetFiles.remove(str);
        if (fileRemove != null && !fileRemove.delete()) {
            fileRemove.toString();
        }
    }

    public synchronized boolean removeFlavorCached(long j10, String str) {
        if (isNotCacheable()) {
            return false;
        }
        boolean zDeleteFlavorCached = false;
        for (int i10 : protectionTypes) {
            zDeleteFlavorCached |= deleteFlavorCached(j10, i10, str);
        }
        return zDeleteFlavorCached;
    }

    public synchronized void removeInfo(String str) {
        File fileRemove = this.infoFiles.remove(str);
        if (fileRemove != null && !fileRemove.delete()) {
            fileRemove.toString();
        }
    }

    public synchronized void scanAssets() {
        try {
            if (this.cancelScanAsset) {
                return;
            }
            File assetCacheDirectory = this.mediaPlayerContext.getAssetCacheDirectory();
            if (assetCacheDirectory == null) {
                return;
            }
            int i10 = 0;
            File[] fileArrListFiles = assetCacheDirectory.listFiles(new InfoFilenameFilter(i10));
            if (fileArrListFiles == null) {
                return;
            }
            Arrays.sort(fileArrListFiles, new FileModifiedTimeComparator(i10));
            int length = fileArrListFiles.length;
            while (i10 < length) {
                File file = fileArrListFiles[i10];
                if (this.cancelScanAsset) {
                    return;
                }
                MediaAssetInfo assetInfo = readAssetInfo(file);
                if (assetInfo == null) {
                    Objects.toString(file);
                } else {
                    String strCacheKey = cacheKey(assetInfo);
                    File file2 = new File(assetCacheDirectory, strCacheKey + assetInfo.getFileExtension());
                    if (assetInfo.getFileSize() != -1) {
                        this.infoFiles.put(strCacheKey, file);
                        this.assetFiles.put(strCacheKey, file2);
                        MediaAssetCacheManager.Listener listener = this.listener;
                        if (listener != null) {
                            listener.put(strCacheKey, file2, true);
                        }
                    } else {
                        if (!file.delete()) {
                            file.toString();
                        }
                        if (!file2.delete()) {
                            file2.toString();
                        }
                    }
                }
                i10++;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void setFullyCached(String str) {
        try {
            if (isNotCacheable()) {
                return;
            }
            File file = this.infoFiles.get(str);
            if (file == null) {
                return;
            }
            File file2 = this.assetFiles.get(str);
            if (file2 == null) {
                return;
            }
            long length = file2.length();
            MediaAssetInfo assetInfo = readAssetInfo(file);
            if (assetInfo != null) {
                assetInfo.setFileSize(length);
                saveAssetInfo(assetInfo);
                MediaAssetCacheManager.Listener listener = this.listener;
                if (listener != null) {
                    listener.put(str, file2, false);
                }
            }
            FastPlaybackCache.INSTANCE.addAssetSize(str, length);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void setListener(MediaAssetCacheManager.Listener listener) {
        this.listener = listener;
    }

    public static String cacheKey(long j10, int i10, String str) {
        return j10 + "_" + i10 + "_" + str;
    }

    public synchronized MediaAssetInfo getAssetInfo(String str) {
        if (isNotCacheable()) {
            return null;
        }
        File file = this.infoFiles.get(str);
        if (file != null) {
            MediaAssetInfo assetInfo = readAssetInfo(file);
            if (isAssetFullyCached(assetInfo)) {
                assetInfo.setDownloadUrl(Uri.fromFile(getAssetFile(str)).toString());
                return assetInfo;
            }
        }
        return null;
    }

    public synchronized boolean isFullyCached(long j10, int i10) {
        if (isNotCacheable()) {
            return false;
        }
        String[] strArr = MediaAssetFlavorType.AUDIO_FLAVORS_SORTED;
        if (i10 == 1) {
            return isAnyFlavorCached(j10, 2, strArr) || isAnyFlavorCached(j10, 6, strArr);
        }
        if (i10 == 2) {
            return isAnyFlavorCached(j10, 1, strArr) || isAnyFlavorCached(j10, 2, strArr) || isAnyFlavorCached(j10, 6, strArr);
        }
        if (i10 != 3) {
            return false;
        }
        return isAnyFlavorCached(j10, 3, strArr);
    }
}
