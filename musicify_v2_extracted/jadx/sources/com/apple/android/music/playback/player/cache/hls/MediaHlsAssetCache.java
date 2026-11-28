package com.apple.android.music.playback.player.cache.hls;

import Bd.c;
import Fj.a;
import Fj.p;
import Gj.A;
import Gj.C1150b;
import Gj.v;
import Gj.w;
import I.J0;
import J3.C1330c;
import O4.C1813x;
import T9.b;
import android.net.Uri;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.drm.cache.DrmCache;
import com.apple.android.music.playback.drm.cache.PlayerDrmCache;
import com.apple.android.music.playback.model.AudioQuality;
import com.apple.android.music.playback.model.MediaAssetFlavorType;
import com.apple.android.music.playback.player.AudioCodec;
import com.apple.android.music.playback.player.AudioConstants;
import com.apple.android.music.playback.player.ExoPlayerHlsParser;
import com.apple.android.music.playback.player.HlsFormat;
import com.apple.android.music.playback.player.HlsPlaylistData;
import com.apple.android.music.playback.player.MediaPlayerContext;
import com.apple.android.music.playback.player.cache.MediaAssetCacheManager;
import com.apple.android.music.playback.player.cache.MediaAssetCacheUtil;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.google.android.exoplayer2.drm.appledrm.LicenseKeyData;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import li.d;
import li.e;
import p042bi.s;
import p042bi.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 D2\u00020\u0001:\u0001DB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\f\u001a\u00020\u000bJ\u0006\u0010\b\u001a\u00020\u000bJ\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0014J0\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u0010H\u0007J&\u0010\u001c\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u0010J.\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\tJ\u000e\u0010\u001f\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000eJ\u000e\u0010!\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010\"\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u000eJ\u0016\u0010$\u001a\u00020%2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u000eJ\u0010\u0010&\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010'\u001a\u00020\t2\u0006\u0010(\u001a\u00020\u000eH\u0002J2\u0010)\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u00102\u0016\u0010*\u001a\u0012\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020-0+j\u0002`.2\u0006\u0010/\u001a\u000200H\u0002J2\u00101\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u00102\u0016\u0010*\u001a\u0012\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020-0+j\u0002`.2\u0006\u0010/\u001a\u000200H\u0002J2\u00102\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u00102\u0016\u0010*\u001a\u0012\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020-0+j\u0002`.2\u0006\u0010/\u001a\u000200H\u0002J$\u00103\u001a\u0016\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020-\u0018\u00010+j\u0004\u0018\u0001`.2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0012\u00104\u001a\u0004\u0018\u0001052\u0006\u00106\u001a\u00020,H\u0002J\"\u00107\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001009082\u0006\u0010:\u001a\u00020\u000eH\u0002J4\u0010;\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001009082\u0018\u0010<\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100908H\u0002J$\u0010=\u001a\u00020\u000b2\u0006\u0010:\u001a\u00020\u000e2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001009H\u0002J\u0012\u0010?\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u001e\u0010@\u001a\u0004\u0018\u00010\u000e2\b\u0010A\u001a\u0004\u0018\u00010\u000e2\b\u0010B\u001a\u0004\u0018\u00010\u0012H\u0002J\u001a\u0010C\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006E"}, d2 = {"Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetCache;", "", "playerContext", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "<init>", "(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V", "listener", "Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;", "cancelScanAsset", "", "setListener", "", "scanAssets", "getAssetFile", "Ljava/io/File;", "playbackStoreId", "", "fileName", "", "getAssetData", "Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;", "setAssetData", "assetData", "cacheChunk", "buffer", "", "byteStart", "byteEnd", "isChunkCached", "setChunkCached", "reset", "evict", "file", "hasFullyCachedAsset", "isFullyCached", "assetFile", "getAssetAudioQuality", "Lcom/apple/android/music/playback/model/AudioQuality;", "getAssetName", "removeIfCorruptedAssetInfo", "folder", "getPlaylistManifest", "playlistVariants", "", "Landroid/net/Uri;", "Lcom/apple/android/music/playback/player/HlsFormat;", "Lcom/apple/android/music/playback/player/HlsMasterPlaylistVariant;", "preferredVariant", "", "getPlaylistManifestPrioritizeCache", "getPlaylistManifestPreferred", "getPlaylist", "getPlaylistData", "Lcom/apple/android/music/playback/player/HlsPlaylistData;", "playlistVariantUri", "getByteRangesFromInfo", "", "Lkotlin/Pair;", "infoFile", "sortAndMergeByteRange", "byteRanges", "saveByteRanges", "byteRange", "getHlsCacheDir", "getDir", "rootDir", "childDir", "getFile", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaHlsAssetCache {
    private static final String TAG = "MediaHlsAssetCache";
    private volatile boolean cancelScanAsset;
    private MediaAssetCacheManager.Listener listener;
    private final MediaPlayerContext playerContext;

    public MediaHlsAssetCache(MediaPlayerContext playerContext) {
        l.g(playerContext, "playerContext");
        this.playerContext = playerContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean evict$lambda$14$lambda$12(File file, String str) {
        l.d(str);
        Locale ROOT = Locale.ROOT;
        l.f(ROOT, "ROOT");
        String lowerCase = str.toLowerCase(ROOT);
        l.f(lowerCase, "toLowerCase(...)");
        return w.x(lowerCase, ".mp4", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean evict$lambda$16$lambda$15(File file, String str) {
        MediaAssetCacheUtil.Companion companion = MediaAssetCacheUtil.INSTANCE;
        l.d(str);
        return (companion.isInfoFile(str) || companion.isHlsManifestFile(str)) ? false : true;
    }

    private final List<Pair<Long, Long>> getByteRangesFromInfo(File infoFile) throws IOException {
        if (!infoFile.exists() || infoFile.length() == 0) {
            return x.f36258a;
        }
        Charset charset = C1150b.f5517b;
        l.g(charset, "charset");
        ArrayList arrayList = new ArrayList();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(infoFile), charset));
        try {
            for (String it : (a) p.u(new e(bufferedReader))) {
                l.g(it, "it");
                arrayList.add(it);
                Unit unit = Unit.f62964a;
            }
            Unit unit2 = Unit.f62964a;
            bufferedReader.close();
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                List listA0 = A.a0((String) it2.next(), new String[]{":"}, 6);
                if (listA0.size() == 2) {
                    Long lR = v.r((String) listA0.get(0));
                    Long lR2 = v.r((String) listA0.get(1));
                    if (lR != null && lR2 != null) {
                        arrayList2.add(new Pair(lR, lR2));
                    }
                }
            }
            arrayList2.toString();
            List<Pair<Long, Long>> listSortAndMergeByteRange = sortAndMergeByteRange(arrayList2);
            ArrayList arrayList3 = new ArrayList();
            List<Pair<Long, Long>> list = listSortAndMergeByteRange;
            Iterator<T> it3 = list.iterator();
            while (it3.hasNext()) {
                Pair pair = (Pair) it3.next();
                arrayList3.add(pair.getFirst() + ":" + pair.getSecond());
            }
            Objects.toString(listSortAndMergeByteRange);
            String strLineSeparator = System.lineSeparator();
            l.f(strLineSeparator, "lineSeparator(...)");
            d.l(infoFile, p042bi.v.j0(arrayList3, strLineSeparator, null, null, null, 62));
            return p042bi.v.M0(list);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                c.g(bufferedReader, th2);
                throw th3;
            }
        }
    }

    private final File getDir(File rootDir, String childDir) {
        if (rootDir != null && childDir != null) {
            File file = new File(rootDir, childDir);
            if (file.exists() || file.mkdirs()) {
                return file;
            }
        }
        return null;
    }

    private final File getFile(long playbackStoreId, String fileName) {
        File hlsCacheDir = getHlsCacheDir(playbackStoreId);
        if (hlsCacheDir == null) {
            return null;
        }
        return new File(hlsCacheDir, fileName);
    }

    private final File getHlsCacheDir(long playbackStoreId) {
        File assetCacheDirectory = this.playerContext.getAssetCacheDirectory();
        Locale ROOT = Locale.ROOT;
        l.f(ROOT, "ROOT");
        String lowerCase = MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.toLowerCase(ROOT);
        l.f(lowerCase, "toLowerCase(...)");
        return getDir(assetCacheDirectory, lowerCase + File.separator + playbackStoreId);
    }

    private final Map<Uri, HlsFormat> getPlaylist(long playbackStoreId) {
        String lastPathSegment;
        File file;
        MediaHlsAssetData assetData = getAssetData(playbackStoreId);
        if (!assetData.isValid() || (lastPathSegment = Uri.parse(assetData.getManifest()).getLastPathSegment()) == null || (file = getFile(playbackStoreId, lastPathSegment)) == null) {
            return null;
        }
        ExoPlayerHlsParser.Companion companion = ExoPlayerHlsParser.INSTANCE;
        Uri uriFromFile = Uri.fromFile(file);
        l.f(uriFromFile, "fromFile(...)");
        return companion.getVariantsFromHlsMasterPlaylist(uriFromFile, d.j(file, C1150b.f5517b));
    }

    private final HlsPlaylistData getPlaylistData(Uri playlistVariantUri) {
        String path = playlistVariantUri.getPath();
        if (path != null && new File(path).exists()) {
            return ExoPlayerHlsParser.INSTANCE.getPlaylistFromHlsPlaylist(playlistVariantUri, d.j(new File(path), C1150b.f5517b));
        }
        return null;
    }

    private final String getPlaylistManifest(long playbackStoreId, Map<Uri, HlsFormat> playlistVariants, int preferredVariant) {
        return (!this.playerContext.canMakeNetworkRequestWithCurrentConditions() || MediaPlaybackPreferences.getInstance().isDebugAlwaysPlayCachedEnabled()) ? getPlaylistManifestPrioritizeCache(playbackStoreId, playlistVariants, preferredVariant) : getPlaylistManifestPreferred(playbackStoreId, playlistVariants, preferredVariant);
    }

    private final String getPlaylistManifestPreferred(long playbackStoreId, Map<Uri, HlsFormat> playlistVariants, int preferredVariant) {
        ArrayList arrayList;
        Object next;
        MediaHlsAssetCache mediaHlsAssetCache;
        long j10;
        boolean z10 = true;
        boolean z11 = preferredVariant == 4 || preferredVariant == 5;
        if (playlistVariants.isEmpty()) {
            z10 = false;
            break;
        }
        Iterator<Map.Entry<Uri, HlsFormat>> it = playlistVariants.entrySet().iterator();
        do {
            if (!it.hasNext()) {
                z10 = false;
                break;
            }
        } while (!it.next().getValue().isDolbyCodec());
        if (z11 && z10) {
            Set<Map.Entry<Uri, HlsFormat>> setEntrySet = playlistVariants.entrySet();
            arrayList = new ArrayList();
            for (Object obj : setEntrySet) {
                if (((HlsFormat) ((Map.Entry) obj).getValue()).isDolbyCodec()) {
                    arrayList.add(obj);
                }
            }
        } else {
            Set<Map.Entry<Uri, HlsFormat>> setEntrySet2 = playlistVariants.entrySet();
            arrayList = new ArrayList();
            for (Object obj2 : setEntrySet2) {
                HlsFormat hlsFormat = (HlsFormat) ((Map.Entry) obj2).getValue();
                if (A.F(hlsFormat.getAudioGroupId(), AudioConstants.HQ_STEREO_AUDIO_GROUP_ID, false) || l.c(hlsFormat.getCodecs(), AudioCodec.AUDIO_CODEC_ALAC)) {
                    arrayList.add(obj2);
                }
            }
        }
        Iterator it2 = p042bi.v.E0(arrayList, new Comparator() { // from class: com.apple.android.music.playback.player.cache.hls.MediaHlsAssetCache$getPlaylistManifestPreferred$$inlined$sortedByDescending$1
            @Override // java.util.Comparator
            public final int compare(T t9, T t10) {
                return o.g(Integer.valueOf(((HlsFormat) ((Map.Entry) t10).getValue()).getBitrate()), Integer.valueOf(((HlsFormat) ((Map.Entry) t9).getValue()).getBitrate()));
            }
        }).iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            HlsPlaylistData playlistData = this.getPlaylistData((Uri) ((Map.Entry) next).getKey());
            if (playlistData != null) {
                mediaHlsAssetCache = this;
                j10 = playbackStoreId;
                if (mediaHlsAssetCache.isChunkCached(j10, playlistData.getFileName(), 0L, playlistData.getFileSize())) {
                    break;
                }
            } else {
                mediaHlsAssetCache = this;
                j10 = playbackStoreId;
            }
            this = mediaHlsAssetCache;
            playbackStoreId = j10;
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry == null) {
            return null;
        }
        Uri uri = (Uri) entry.getKey();
        ((HlsFormat) entry.getValue()).getAudioGroupId();
        return uri.getLastPathSegment();
    }

    private final String getPlaylistManifestPrioritizeCache(long playbackStoreId, Map<Uri, HlsFormat> playlistVariants, int preferredVariant) {
        Object next;
        Map.Entry entry;
        HlsPlaylistData playlistData;
        Object next2;
        if (preferredVariant == 4) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<Uri, HlsFormat> entry2 : playlistVariants.entrySet()) {
                if (l.c(entry2.getValue().getCodecs(), AudioCodec.AUDIO_CODEC_EAC3_JOC)) {
                    linkedHashMap.put(entry2.getKey(), entry2.getValue());
                }
            }
            if (this.playerContext.isHighBitrateAtmosEnabled()) {
                Iterator it = linkedHashMap.entrySet().iterator();
                if (it.hasNext()) {
                    next2 = it.next();
                    if (it.hasNext()) {
                        int bitrate = ((HlsFormat) ((Map.Entry) next2).getValue()).getBitrate();
                        do {
                            Object next3 = it.next();
                            int bitrate2 = ((HlsFormat) ((Map.Entry) next3).getValue()).getBitrate();
                            if (bitrate < bitrate2) {
                                next2 = next3;
                                bitrate = bitrate2;
                            }
                        } while (it.hasNext());
                    }
                } else {
                    next2 = null;
                }
                entry = (Map.Entry) next2;
            } else {
                Iterator it2 = linkedHashMap.entrySet().iterator();
                if (it2.hasNext()) {
                    next = it2.next();
                    if (it2.hasNext()) {
                        int bitrate3 = ((HlsFormat) ((Map.Entry) next).getValue()).getBitrate();
                        do {
                            Object next4 = it2.next();
                            int bitrate4 = ((HlsFormat) ((Map.Entry) next4).getValue()).getBitrate();
                            if (bitrate3 > bitrate4) {
                                next = next4;
                                bitrate3 = bitrate4;
                            }
                        } while (it2.hasNext());
                    }
                } else {
                    next = null;
                }
                entry = (Map.Entry) next;
            }
            Uri uri = entry != null ? (Uri) entry.getKey() : null;
            if (uri != null && (playlistData = getPlaylistData(uri)) != null && isChunkCached(playbackStoreId, playlistData.getFileName(), 0L, playlistData.getFileSize())) {
                return uri.getLastPathSegment();
            }
        }
        Collection<HlsFormat> collectionValues = playlistVariants.values();
        ArrayList arrayList = new ArrayList(p042bi.p.A(collectionValues, 10));
        Iterator<T> it3 = collectionValues.iterator();
        while (it3.hasNext()) {
            arrayList.add(((HlsFormat) it3.next()).getAudioGroupId());
        }
        arrayList.toString();
        for (Map.Entry<Uri, HlsFormat> entry3 : playlistVariants.entrySet()) {
            Uri key = entry3.getKey();
            HlsFormat value = entry3.getValue();
            HlsPlaylistData playlistData2 = getPlaylistData(key);
            String lastPathSegment = key.getLastPathSegment();
            if (playlistData2 != null && isChunkCached(playbackStoreId, playlistData2.getFileName(), 0L, playlistData2.getFileSize())) {
                value.getAudioGroupId();
                if (preferredVariant == 4 && l.c(value.getCodecs(), AudioCodec.AUDIO_CODEC_EAC3_JOC)) {
                    value.toString();
                    return lastPathSegment;
                }
                if (preferredVariant == 5 && (l.c(value.getCodecs(), AudioCodec.AUDIO_CODEC_EAC3) || l.c(value.getCodecs(), AudioCodec.AUDIO_CODEC_AC3))) {
                    value.toString();
                    return lastPathSegment;
                }
                if ((preferredVariant == 2 || preferredVariant == 3) && AudioCodec.AUDIO_CODEC_ALAC.equals(value.getCodecs())) {
                    if (value.getSampleRate() <= 48000) {
                        value.toString();
                        return lastPathSegment;
                    }
                    if (preferredVariant == 3) {
                        value.toString();
                        return lastPathSegment;
                    }
                }
                value.toString();
                return lastPathSegment;
            }
        }
        return null;
    }

    private final boolean removeIfCorruptedAssetInfo(File folder) {
        folder.getAbsolutePath();
        if (!folder.isDirectory() || MediaHlsAssetData.INSTANCE.deserializing(folder).isValid()) {
            return false;
        }
        folder.getName();
        d.h(folder);
        return true;
    }

    private final void saveByteRanges(File infoFile, Pair<Long, Long> byteRange) {
        ArrayList arrayList = new ArrayList();
        if (byteRange.getFirst().longValue() == 0 && byteRange.getSecond().longValue() == -1) {
            arrayList.add("0:-1");
        } else {
            ArrayList arrayListO0 = p042bi.v.O0(getByteRangesFromInfo(infoFile));
            arrayListO0.add(byteRange);
            arrayListO0.toString();
            Iterator<T> it = sortAndMergeByteRange(arrayListO0).iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                arrayList.add(pair.getFirst() + ":" + pair.getSecond());
            }
            arrayList.toString();
        }
        String strLineSeparator = System.lineSeparator();
        l.f(strLineSeparator, "lineSeparator(...)");
        d.l(infoFile, p042bi.v.j0(arrayList, strLineSeparator, null, null, null, 62));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean scanAssets$lambda$4$lambda$2(File file, String str) {
        l.d(str);
        Locale ROOT = Locale.ROOT;
        l.f(ROOT, "ROOT");
        String lowerCase = str.toLowerCase(ROOT);
        l.f(lowerCase, "toLowerCase(...)");
        return w.x(lowerCase, ".mp4", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int scanAssets$lambda$4$lambda$3(File f10, File f11) {
        l.g(f10, "f1");
        l.g(f11, "f2");
        return l.i(f10.lastModified(), f11.lastModified());
    }

    private final List<Pair<Long, Long>> sortAndMergeByteRange(List<Pair<Long, Long>> byteRanges) {
        int i10 = 2;
        List<Pair> listE0 = p042bi.v.E0(byteRanges, o.f(new J0(i10), new C1813x(i10)));
        ArrayList arrayList = new ArrayList();
        for (Pair pair : listE0) {
            if (arrayList.isEmpty()) {
                arrayList.add(pair);
            } else if (((Number) ((Pair) C1330c.b(1, arrayList)).getSecond()).longValue() != -1) {
                if (((Number) ((Pair) C1330c.b(1, arrayList)).getSecond()).longValue() >= ((Number) pair.getFirst()).longValue()) {
                    arrayList.set(arrayList.size() - 1, new Pair(Long.valueOf(Math.min(((Number) ((Pair) C1330c.b(1, arrayList)).getFirst()).longValue(), ((Number) pair.getFirst()).longValue())), Long.valueOf(Math.max(((Number) ((Pair) C1330c.b(1, arrayList)).getSecond()).longValue(), ((Number) pair.getSecond()).longValue()))));
                } else {
                    arrayList.add(pair);
                }
            }
        }
        return p042bi.v.M0(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable sortAndMergeByteRange$lambda$34(Pair it) {
        l.g(it, "it");
        return (Comparable) it.getFirst();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable sortAndMergeByteRange$lambda$35(Pair it) {
        l.g(it, "it");
        return (Comparable) it.getSecond();
    }

    public final void cacheChunk(long playbackStoreId, String fileName, byte[] buffer, long byteStart, long byteEnd) {
        l.g(fileName, "fileName");
        l.g(buffer, "buffer");
        synchronized (this) {
            try {
                File file = getFile(playbackStoreId, fileName);
                if (file == null) {
                    return;
                }
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rwd");
                if (byteEnd == -1) {
                    randomAccessFile.write(buffer, 0, buffer.length);
                } else {
                    randomAccessFile.seek(0L);
                    randomAccessFile.seek(byteStart);
                    randomAccessFile.write(buffer, 0, (int) (byteEnd - byteStart));
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void cancelScanAsset() {
        this.cancelScanAsset = true;
    }

    public final boolean evict(long playbackStoreId) {
        synchronized (this) {
            try {
                File hlsCacheDir = getHlsCacheDir(playbackStoreId);
                if (hlsCacheDir == null) {
                    return false;
                }
                if (hlsCacheDir.exists() && hlsCacheDir.isDirectory()) {
                    File[] fileArrListFiles = hlsCacheDir.listFiles(new b());
                    if (fileArrListFiles != null) {
                        for (File file : fileArrListFiles) {
                            MediaAssetCacheManager.Listener listener = this.listener;
                            if (listener != null) {
                                String path = file.getPath();
                                l.f(path, "getPath(...)");
                                listener.remove(path, file);
                            }
                        }
                    }
                    return d.h(hlsCacheDir);
                }
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final AudioQuality getAssetAudioQuality(long playbackStoreId, File assetFile) {
        l.g(assetFile, "assetFile");
        synchronized (this) {
            Map<Uri, HlsFormat> playlist = getPlaylist(playbackStoreId);
            if (playlist == null) {
                return AudioQuality.NONE;
            }
            for (Map.Entry<Uri, HlsFormat> entry : playlist.entrySet()) {
                Uri key = entry.getKey();
                HlsFormat value = entry.getValue();
                HlsPlaylistData playlistData = getPlaylistData(key);
                if (playlistData != null && l.c(assetFile.getName(), playlistData.getFileName())) {
                    playlistData.getFileName();
                    Objects.toString(value);
                    if (l.c(value.getCodecs(), AudioCodec.AUDIO_CODEC_EAC3_JOC)) {
                        return AudioQuality.DOLBY_ATMOS;
                    }
                    if (!l.c(value.getCodecs(), AudioCodec.AUDIO_CODEC_EAC3) && !l.c(value.getCodecs(), AudioCodec.AUDIO_CODEC_AC3)) {
                        if (value.getSampleRate() > 48000) {
                            return AudioQuality.HIGH_RES_LOSSLESS;
                        }
                        if (value.getSampleRate() >= 44100) {
                            return AudioQuality.LOSSLESS;
                        }
                        if (value.getBitrate() >= 256000) {
                            return AudioQuality.HIGH_QUALITY;
                        }
                        return AudioQuality.HIGH_EFFICIENCY;
                    }
                    return AudioQuality.DOLBY_AUDIO;
                }
            }
            return AudioQuality.NONE;
        }
    }

    public final MediaHlsAssetData getAssetData(long playbackStoreId) {
        synchronized (this) {
            File hlsCacheDir = getHlsCacheDir(playbackStoreId);
            if (hlsCacheDir == null) {
                return MediaHlsAssetData.INSTANCE.getINVALID_ASSET_DATA();
            }
            hlsCacheDir.getAbsolutePath();
            return MediaHlsAssetData.INSTANCE.deserializing(hlsCacheDir);
        }
    }

    public final File getAssetFile(long playbackStoreId, String fileName) {
        File file;
        l.g(fileName, "fileName");
        synchronized (this) {
            file = getFile(playbackStoreId, fileName);
        }
        return file;
    }

    public final String getAssetName(long playbackStoreId) {
        synchronized (this) {
            int preferredVariant = this.playerContext.getPreferredVariant(true);
            Map<Uri, HlsFormat> playlist = getPlaylist(playbackStoreId);
            if (playlist == null) {
                return null;
            }
            return getPlaylistManifest(playbackStoreId, playlist, preferredVariant);
        }
    }

    public final boolean hasFullyCachedAsset(long playbackStoreId) throws Throwable {
        MediaHlsAssetCache mediaHlsAssetCache;
        synchronized (this) {
            try {
                LicenseKeyData contentLicenseKeyData$default = DrmCache.DefaultImpls.readContentLicenseKeyData$default(new PlayerDrmCache(this.playerContext), String.valueOf(playbackStoreId), null, 2, null);
                try {
                    if (contentLicenseKeyData$default == null || contentLicenseKeyData$default.requiresRefresh()) {
                        Objects.toString(contentLicenseKeyData$default);
                        return false;
                    }
                    Map<Uri, HlsFormat> playlist = getPlaylist(playbackStoreId);
                    if (playlist == null) {
                        return false;
                    }
                    playlist.toString();
                    Iterator<Map.Entry<Uri, HlsFormat>> it = playlist.entrySet().iterator();
                    while (it.hasNext()) {
                        Uri key = it.next().getKey();
                        HlsPlaylistData playlistData = this.getPlaylistData(key);
                        if (playlistData != null) {
                            MediaHlsAssetCache mediaHlsAssetCache2 = this;
                            long j10 = playbackStoreId;
                            if (mediaHlsAssetCache2.isChunkCached(j10, playlistData.getFileName(), 0L, playlistData.getFileSize())) {
                                Objects.toString(key);
                                return true;
                            }
                            this = mediaHlsAssetCache2;
                            playbackStoreId = j10;
                        }
                    }
                    return false;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                mediaHlsAssetCache = this;
            }
            Throwable th4 = th;
            throw th4;
        }
    }

    public final boolean isChunkCached(long playbackStoreId, String fileName, long byteStart, long byteEnd) {
        l.g(fileName, "fileName");
        synchronized (this) {
            try {
                File file = getFile(playbackStoreId, fileName);
                if (file == null) {
                    return false;
                }
                if (file.exists() && file.length() > 0) {
                    file.setLastModified(System.currentTimeMillis());
                    MediaAssetCacheManager.Listener listener = this.listener;
                    if (listener != null) {
                        String path = file.getPath();
                        l.f(path, "getPath(...)");
                        listener.touch(path);
                    }
                    if (file.length() < byteEnd) {
                        return false;
                    }
                    File file2 = getFile(playbackStoreId, fileName.concat(MediaAssetCacheManager.FILE_INFO_EXTENSION));
                    if (file2 == null) {
                        return false;
                    }
                    List<Pair<Long, Long>> byteRangesFromInfo = getByteRangesFromInfo(file2);
                    if (byteRangesFromInfo.isEmpty()) {
                        return false;
                    }
                    if (byteRangesFromInfo.get(0).getSecond().longValue() == -1) {
                        return true;
                    }
                    Iterator<T> it = byteRangesFromInfo.iterator();
                    while (it.hasNext()) {
                        Pair pair = (Pair) it.next();
                        long jLongValue = ((Number) pair.component1()).longValue();
                        long jLongValue2 = ((Number) pair.component2()).longValue();
                        if (jLongValue <= byteStart && jLongValue2 >= byteEnd) {
                            return true;
                        }
                    }
                    return false;
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean isFullyCached(long playbackStoreId, File assetFile) throws Throwable {
        MediaHlsAssetCache mediaHlsAssetCache;
        l.g(assetFile, "assetFile");
        synchronized (this) {
            try {
                LicenseKeyData contentLicenseKeyData$default = DrmCache.DefaultImpls.readContentLicenseKeyData$default(new PlayerDrmCache(this.playerContext), String.valueOf(playbackStoreId), null, 2, null);
                if (contentLicenseKeyData$default == null || contentLicenseKeyData$default.requiresRefresh()) {
                    return false;
                }
                Map<Uri, HlsFormat> playlist = getPlaylist(playbackStoreId);
                if (playlist == null) {
                    return false;
                }
                Iterator<Map.Entry<Uri, HlsFormat>> it = playlist.entrySet().iterator();
                while (it.hasNext()) {
                    HlsPlaylistData playlistData = this.getPlaylistData(it.next().getKey());
                    if (playlistData != null && l.c(assetFile.getName(), playlistData.getFileName())) {
                        mediaHlsAssetCache = this;
                        long j10 = playbackStoreId;
                        try {
                            if (mediaHlsAssetCache.isChunkCached(j10, playlistData.getFileName(), 0L, playlistData.getFileSize())) {
                                return true;
                            }
                            this = mediaHlsAssetCache;
                            playbackStoreId = j10;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                }
                return false;
            } catch (Throwable th3) {
                th = th3;
                mediaHlsAssetCache = this;
            }
            Throwable th4 = th;
            throw th4;
        }
    }

    public final void scanAssets() {
        File[] fileArrListFiles;
        synchronized (this) {
            try {
                if (this.cancelScanAsset) {
                    return;
                }
                File assetCacheDirectory = this.playerContext.getAssetCacheDirectory();
                Locale ROOT = Locale.ROOT;
                l.f(ROOT, "ROOT");
                String lowerCase = MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.toLowerCase(ROOT);
                l.f(lowerCase, "toLowerCase(...)");
                File dir = getDir(assetCacheDirectory, lowerCase);
                ArrayList<File> arrayList = new ArrayList();
                if (dir != null && (fileArrListFiles = dir.listFiles(new T9.c())) != null) {
                    for (File file : fileArrListFiles) {
                        if (this.cancelScanAsset) {
                            return;
                        }
                        l.d(file);
                        if (removeIfCorruptedAssetInfo(file)) {
                            file.getName();
                        } else {
                            file.getName();
                            File[] fileArrListFiles2 = file.listFiles(new T9.d());
                            if (fileArrListFiles2 != null) {
                                s.E(arrayList, fileArrListFiles2);
                            }
                        }
                    }
                    s.P(arrayList, new T9.e());
                    for (File file2 : arrayList) {
                        if (this.cancelScanAsset) {
                            return;
                        }
                        try {
                            MediaAssetCacheManager.Listener listener = this.listener;
                            if (listener != null) {
                                String path = file2.getPath();
                                l.f(path, "getPath(...)");
                                listener.put(path, file2, true);
                                Unit unit = Unit.f62964a;
                            }
                        } catch (Exception e10) {
                            Throwable th2 = new Throwable("Failed to insert the detected " + file2.getPath() + " file (" + file2.length() + ") into the cache. Will evict this item.", e10);
                            th2.getMessage();
                            p080dc.c.c(th2);
                            evict(file2);
                            if (e10 instanceof CancellationException) {
                                throw e10;
                            }
                            Unit unit2 = Unit.f62964a;
                        }
                    }
                    Unit unit3 = Unit.f62964a;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final void setAssetData(long playbackStoreId, MediaHlsAssetData assetData) {
        l.g(assetData, "assetData");
        synchronized (this) {
            File hlsCacheDir = getHlsCacheDir(playbackStoreId);
            if (hlsCacheDir == null) {
                return;
            }
            MediaHlsAssetData.INSTANCE.serializing(hlsCacheDir, assetData);
            Unit unit = Unit.f62964a;
        }
    }

    public final void setChunkCached(long playbackStoreId, String fileName, long byteStart, long byteEnd, boolean reset) {
        MediaAssetCacheManager.Listener listener;
        l.g(fileName, "fileName");
        synchronized (this) {
            try {
                File file = getFile(playbackStoreId, fileName);
                if (file == null) {
                    return;
                }
                if (reset && (listener = this.listener) != null) {
                    String path = file.getPath();
                    l.f(path, "getPath(...)");
                    listener.remove(path, file);
                }
                if (file.exists() && file.length() > 0) {
                    File file2 = getFile(playbackStoreId, fileName.concat(MediaAssetCacheManager.FILE_INFO_EXTENSION));
                    if (file2 == null) {
                        return;
                    }
                    saveByteRanges(file2, new Pair<>(Long.valueOf(byteStart), Long.valueOf(byteEnd)));
                    MediaAssetCacheManager.Listener listener2 = this.listener;
                    if (listener2 != null) {
                        String path2 = file.getPath();
                        l.f(path2, "getPath(...)");
                        listener2.put(path2, file, false);
                        Unit unit = Unit.f62964a;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void setListener(MediaAssetCacheManager.Listener listener) {
        l.g(listener, "listener");
        synchronized (this) {
            this.listener = listener;
            Unit unit = Unit.f62964a;
        }
    }

    public final void evict(File file) {
        l.g(file, "file");
        synchronized (this) {
            try {
                file.toString();
                File file2 = new File(file.getParent(), file.getName() + MediaAssetCacheManager.FILE_INFO_EXTENSION);
                file2.toString();
                if (file2.exists() && !file2.delete()) {
                    file2.toString();
                } else {
                    file.toString();
                    if (!file.delete()) {
                        file.toString();
                    }
                }
                File parentFile = file.getParentFile();
                if (parentFile == null) {
                    return;
                }
                File[] fileArrListFiles = parentFile.listFiles(new T9.a());
                if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                    parentFile.toString();
                    d.h(parentFile);
                    parentFile.toString();
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
