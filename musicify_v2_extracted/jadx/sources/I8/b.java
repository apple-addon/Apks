package I8;

import Gj.C1150b;
import I.B0;
import I3.C1283d;
import N6.f;
import N6.g;
import android.net.Uri;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.l;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.download.v3.repair.AssetSanitizerException;
import com.apple.android.music.model.BasePlaybackItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.drm.cache.PlayerDrmCache;
import com.apple.android.music.playback.model.MediaAssetFlavorType;
import com.apple.android.music.playback.model.MediaAssetInfo;
import com.apple.android.music.playback.player.AppMediaPlayerContext;
import com.apple.android.music.playback.player.ExoPlayerHlsParser;
import com.apple.android.music.playback.player.HlsFormat;
import com.apple.android.music.playback.player.HlsPlaylistData;
import com.apple.android.music.playback.player.mediasource.SinfExtractor;
import com.apple.android.music.playback.util.HlsDownloadInfo;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.drm.appledrm.LicenseKeyData;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import li.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements Callable<Unit> {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX WARN: Code duplicated, block: B:150:0x028f  */
        /* JADX WARN: Code duplicated, block: B:156:0x029f  */
        /* JADX WARN: Code duplicated, block: B:159:0x02a6  */
        /* JADX WARN: Code duplicated, block: B:162:0x02b5  */
        /* JADX WARN: Code duplicated, block: B:165:0x02bc  */
        /* JADX WARN: Code duplicated, block: B:171:0x02cf  */
        /* JADX WARN: Code duplicated, block: B:173:0x02d2  */
        /* JADX WARN: Code duplicated, block: B:175:0x02d7  */
        /* JADX WARN: Code duplicated, block: B:177:0x02e2  */
        /* JADX WARN: Code duplicated, block: B:179:0x02e6 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:180:0x02e8  */
        /* JADX WARN: Code duplicated, block: B:182:0x02f2  */
        /* JADX WARN: Code duplicated, block: B:185:0x02f9  */
        /* JADX WARN: Code duplicated, block: B:187:0x02fe  */
        /* JADX WARN: Code duplicated, block: B:189:0x0303 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:192:0x030b A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:196:0x0313  */
        /* JADX WARN: Code duplicated, block: B:55:0x00e4  */
        /* JADX WARN: Instruction removed from duplicated block: B:196:0x0313, please report this as an issue */
        public static c a(l lVar) {
            String id2;
            File file;
            File file2;
            boolean z10;
            long j10;
            File file3;
            boolean z11;
            boolean z12;
            Date dateDownloaded;
            boolean z13;
            boolean z14;
            int i10 = 1;
            ArrayList arrayList = new ArrayList();
            int itemCount = lVar != null ? lVar.getItemCount() : 0;
            for (int i11 = 0; i11 < itemCount; i11++) {
                CollectionItemView itemAtIndex = lVar != null ? lVar.getItemAtIndex(i11) : null;
                BasePlaybackItem basePlaybackItem = itemAtIndex instanceof BasePlaybackItem ? (BasePlaybackItem) itemAtIndex : null;
                if (basePlaybackItem != null) {
                    arrayList.add(basePlaybackItem);
                } else if (itemAtIndex != null) {
                    FirebaseCrashlytics.getInstance().recordException(new AssetSanitizerException(F9.c.a(itemAtIndex.getContentType(), " Playback is null but item at index has content ")));
                }
            }
            arrayList.size();
            int size = arrayList.size();
            LinkedList linkedList = new LinkedList();
            c cVar = new c(0, 0, 0, 0, 0, (31 & 32) != 0 ? new ArrayList() : linkedList);
            if (size <= 0) {
                return cVar;
            }
            PlayerDrmCache playerDrmCache = new PlayerDrmCache(new AppMediaPlayerContext());
            String str = "";
            int i12 = 0;
            int i13 = 0;
            int i14 = 0;
            int i15 = 0;
            int i16 = 0;
            while (i12 < size) {
                BasePlaybackItem basePlaybackItem2 = (BasePlaybackItem) arrayList.get(i12);
                if (basePlaybackItem2 == null || basePlaybackItem2.getContentType() == 2) {
                    arrayList = arrayList;
                } else {
                    int playbackEndpointType = basePlaybackItem2.getPlaybackEndpointType();
                    String str2 = "_HQ.m4a";
                    if (playbackEndpointType == i10 || playbackEndpointType == 2) {
                        id2 = basePlaybackItem2.getId();
                    } else {
                        id2 = basePlaybackItem2.getId();
                        str2 = "_HQ.m4p";
                    }
                    String strD = A.c.d(id2, str2);
                    int contentType = basePlaybackItem2.getContentType();
                    com.apple.android.music.download.controller.a aVar = com.apple.android.music.download.controller.a.f43025a;
                    if (contentType == 2 || contentType == 30 || contentType == 27) {
                        file = null;
                    } else {
                        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                        File fileB = com.apple.android.music.download.a.b(AppleMusicApplication.a.a());
                        String path = fileB != null ? fileB.getPath() : null;
                        if (path == null || path.length() == 0) {
                            file = null;
                        } else {
                            file = new File(fileB, strD);
                        }
                    }
                    AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f37873Q;
                    File fileB2 = com.apple.android.music.download.a.b(AppleMusicApplication.a.a());
                    String path2 = fileB2 != null ? fileB2.getPath() : null;
                    if (path2 == null || path2.length() == 0) {
                        file2 = null;
                    } else {
                        String str3 = File.separator;
                        Locale ROOT = Locale.ROOT;
                        kotlin.jvm.internal.l.f(ROOT, "ROOT");
                        String lowerCase = MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.toLowerCase(ROOT);
                        kotlin.jvm.internal.l.f(lowerCase, "toLowerCase(...)");
                        file2 = new File(fileB2, C1283d.d(str3, lowerCase, str3, basePlaybackItem2.getId()));
                    }
                    if (file != null || file2 != null) {
                        long fileSize = basePlaybackItem2.getFileSize();
                        long length = file != null ? file.length() : 0L;
                        long j11 = ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
                        long j12 = (length / ((long) 1024)) * j11;
                        long j13 = (length / j11) * j11;
                        if (file == null || !file.exists()) {
                            z10 = false;
                        } else {
                            try {
                                if (file.exists() && file.canRead() && file.length() > 0) {
                                    new SinfExtractor(file).extractSinfs(new MediaAssetInfo());
                                    z10 = false;
                                }
                            } catch (Exception e10) {
                                e10.getMessage();
                                e10.printStackTrace();
                            }
                            z10 = true;
                        }
                        if (file2 != null) {
                            j10 = j11;
                            if (file2.exists()) {
                                try {
                                    if (file2.exists() && file2.canRead()) {
                                        HlsDownloadInfo hlsDownloadInfoDeserializing = HlsDownloadInfo.INSTANCE.deserializing(file2);
                                        if (hlsDownloadInfoDeserializing.isValid()) {
                                            File assetFile = hlsDownloadInfoDeserializing.getAssetFile();
                                            if (assetFile.exists() && assetFile.isFile() && assetFile.length() == hlsDownloadInfoDeserializing.getAssetSize()) {
                                                File masterManifestFile = hlsDownloadInfoDeserializing.getMasterManifestFile();
                                                if (masterManifestFile.exists() && masterManifestFile.isFile()) {
                                                    Uri uri = Uri.parse(masterManifestFile.getPath());
                                                    ExoPlayerHlsParser.Companion companion = ExoPlayerHlsParser.INSTANCE;
                                                    kotlin.jvm.internal.l.d(uri);
                                                    file3 = file2;
                                                    try {
                                                        Iterator<Map.Entry<Uri, HlsFormat>> it = companion.getVariantsFromHlsMasterPlaylist(uri, d.j(masterManifestFile, C1150b.f5517b)).entrySet().iterator();
                                                        while (true) {
                                                            if (it.hasNext()) {
                                                                if (kotlin.jvm.internal.l.c(it.next().getKey().getLastPathSegment(), hlsDownloadInfoDeserializing.getPlaylistManifest())) {
                                                                    File playlistManifestFile = hlsDownloadInfoDeserializing.getPlaylistManifestFile();
                                                                    if (playlistManifestFile.exists() && playlistManifestFile.isFile()) {
                                                                        Uri uri2 = Uri.parse(playlistManifestFile.getPath());
                                                                        ExoPlayerHlsParser.Companion companion2 = ExoPlayerHlsParser.INSTANCE;
                                                                        kotlin.jvm.internal.l.d(uri2);
                                                                        HlsPlaylistData playlistFromHlsPlaylist = companion2.getPlaylistFromHlsPlaylist(uri2, d.j(playlistManifestFile, C1150b.f5517b));
                                                                        if (playlistFromHlsPlaylist != null) {
                                                                            String id3 = basePlaybackItem2.getId();
                                                                            kotlin.jvm.internal.l.f(id3, "getId(...)");
                                                                            LicenseKeyData contentLicenseKeyData = playerDrmCache.readContentLicenseKeyData(id3, file3.getAbsolutePath());
                                                                            if (contentLicenseKeyData == null || contentLicenseKeyData.getKey().length() == 0 || !kotlin.jvm.internal.l.c(contentLicenseKeyData.getKeyUri(), playlistFromHlsPlaylist.getEncryptionKeyUri())) {
                                                                            }
                                                                            if (file != null || file.exists() || file3 == null || file3.exists()) {
                                                                                z12 = false;
                                                                            } else {
                                                                                z12 = true;
                                                                            }
                                                                            dateDownloaded = basePlaybackItem2.getDateDownloaded();
                                                                            if (dateDownloaded == null && dateDownloaded.getTime() == 978307200000L) {
                                                                                z13 = true;
                                                                            } else {
                                                                                z13 = false;
                                                                            }
                                                                            if (j12 / j10 != fileSize || j13 / j10 == fileSize / j10 || file == null || !file.exists()) {
                                                                                z14 = false;
                                                                            } else {
                                                                                z14 = true;
                                                                            }
                                                                            if (z12) {
                                                                                basePlaybackItem2.getId();
                                                                                if (file3 != null) {
                                                                                    file3.getName();
                                                                                }
                                                                                i13++;
                                                                                linkedList.add(basePlaybackItem2);
                                                                            } else if (z10 || z11) {
                                                                                basePlaybackItem2.getId();
                                                                                i14++;
                                                                                linkedList.add(basePlaybackItem2);
                                                                            }
                                                                            if (z13) {
                                                                                i16++;
                                                                            }
                                                                            basePlaybackItem2.getId();
                                                                            if (file3 != null) {
                                                                                file3.length();
                                                                            }
                                                                            if (file3 != null) {
                                                                                file3.getPath();
                                                                            }
                                                                            if (z14 && !z12) {
                                                                                i15++;
                                                                            }
                                                                            if (z12 || z11 || z10) {
                                                                                str = str + basePlaybackItem2.getTitle() + " ,  id: " + basePlaybackItem2.getId() + " ";
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } catch (Exception e11) {
                                                        e = e11;
                                                        e.getMessage();
                                                        e.printStackTrace();
                                                    }
                                                }
                                            }
                                        }
                                        file3 = file2;
                                    } else {
                                        file3 = file2;
                                    }
                                } catch (Exception e12) {
                                    e = e12;
                                    file3 = file2;
                                }
                                z11 = true;
                                if (file != null) {
                                    z12 = false;
                                } else {
                                    z12 = false;
                                }
                                dateDownloaded = basePlaybackItem2.getDateDownloaded();
                                if (dateDownloaded == null) {
                                    z13 = false;
                                } else {
                                    z13 = false;
                                }
                                if (j12 / j10 != fileSize) {
                                    z14 = false;
                                } else {
                                    z14 = false;
                                }
                                if (z12) {
                                    basePlaybackItem2.getId();
                                    if (file3 != null) {
                                        file3.getName();
                                    }
                                    i13++;
                                    linkedList.add(basePlaybackItem2);
                                } else if (z10) {
                                    basePlaybackItem2.getId();
                                    i14++;
                                    linkedList.add(basePlaybackItem2);
                                } else {
                                    basePlaybackItem2.getId();
                                    i14++;
                                    linkedList.add(basePlaybackItem2);
                                }
                                if (z13) {
                                    i16++;
                                }
                                basePlaybackItem2.getId();
                                if (file3 != null) {
                                    file3.length();
                                }
                                if (file3 != null) {
                                    file3.getPath();
                                }
                                if (z14) {
                                    i15++;
                                }
                                if (z12) {
                                    str = str + basePlaybackItem2.getTitle() + " ,  id: " + basePlaybackItem2.getId() + " ";
                                } else {
                                    str = str + basePlaybackItem2.getTitle() + " ,  id: " + basePlaybackItem2.getId() + " ";
                                }
                            }
                            z11 = false;
                            if (file != null) {
                                z12 = false;
                            } else {
                                z12 = false;
                            }
                            dateDownloaded = basePlaybackItem2.getDateDownloaded();
                            if (dateDownloaded == null) {
                                z13 = false;
                            } else {
                                z13 = false;
                            }
                            if (j12 / j10 != fileSize) {
                                z14 = false;
                            } else {
                                z14 = false;
                            }
                            if (z12) {
                                basePlaybackItem2.getId();
                                if (file3 != null) {
                                    file3.getName();
                                }
                                i13++;
                                linkedList.add(basePlaybackItem2);
                            } else if (z10) {
                                basePlaybackItem2.getId();
                                i14++;
                                linkedList.add(basePlaybackItem2);
                            } else {
                                basePlaybackItem2.getId();
                                i14++;
                                linkedList.add(basePlaybackItem2);
                            }
                            if (z13) {
                                i16++;
                            }
                            basePlaybackItem2.getId();
                            if (file3 != null) {
                                file3.length();
                            }
                            if (file3 != null) {
                                file3.getPath();
                            }
                            if (z14) {
                                i15++;
                            }
                            if (z12) {
                                str = str + basePlaybackItem2.getTitle() + " ,  id: " + basePlaybackItem2.getId() + " ";
                            } else {
                                str = str + basePlaybackItem2.getTitle() + " ,  id: " + basePlaybackItem2.getId() + " ";
                            }
                        } else {
                            j10 = j11;
                        }
                        file3 = file2;
                        z11 = false;
                        if (file != null) {
                            z12 = false;
                        } else {
                            z12 = false;
                        }
                        dateDownloaded = basePlaybackItem2.getDateDownloaded();
                        if (dateDownloaded == null) {
                            z13 = false;
                        } else {
                            z13 = false;
                        }
                        if (j12 / j10 != fileSize) {
                            z14 = false;
                        } else {
                            z14 = false;
                        }
                        if (z12) {
                            basePlaybackItem2.getId();
                            if (file3 != null) {
                                file3.getName();
                            }
                            i13++;
                            linkedList.add(basePlaybackItem2);
                        } else if (z10) {
                            basePlaybackItem2.getId();
                            i14++;
                            linkedList.add(basePlaybackItem2);
                        } else {
                            basePlaybackItem2.getId();
                            i14++;
                            linkedList.add(basePlaybackItem2);
                        }
                        if (z13) {
                            i16++;
                        }
                        basePlaybackItem2.getId();
                        if (file3 != null) {
                            file3.length();
                        }
                        if (file3 != null) {
                            file3.getPath();
                        }
                        if (z14) {
                            i15++;
                        }
                        if (z12) {
                            str = str + basePlaybackItem2.getTitle() + " ,  id: " + basePlaybackItem2.getId() + " ";
                        } else {
                            str = str + basePlaybackItem2.getTitle() + " ,  id: " + basePlaybackItem2.getId() + " ";
                        }
                    }
                }
                i12++;
                i10 = 1;
                arrayList = arrayList;
            }
            linkedList.size();
            return new c(size, i13, i14, i16, i15, linkedList);
        }
    }

    @Override // java.util.concurrent.Callable
    public final Unit call() {
        try {
            I8.a aVar = new I8.a();
            B0 b10 = new B0();
            MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
            if (mediaLibraryD0 != null) {
                f.a aVar2 = new f.a();
                aVar2.f13156n = true;
                aVar2.f13178c = g.a.Downloaded;
                aVar2.f13181f = false;
                ((com.apple.android.medialibrary.library.a) mediaLibraryD0).g(new f(aVar2)).l(Wh.a.f25062c).j(aVar, b10);
            }
        } catch (Exception e10) {
            e10.getMessage();
            FirebaseCrashlytics.getInstance().recordException(e10);
        }
        return Unit.f62964a;
    }
}
