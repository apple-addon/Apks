package p179I8;

import android.net.Uri;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.download.C12348a;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.download.p585v3.repair.AssetSanitizerException;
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
import kotlin.jvm.internal.C19981l;
import li.C20405d;
import p000A.C0002c;
import p118F9.C1357c;
import p149Gj.C1711b;
import p170I.C2044B0;
import p174I3.C2212d;
import p280N6.C3918f;
import p280N6.InterfaceC3919g;
import p475Wh.C7482a;

/* JADX INFO: renamed from: I8.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class CallableC2317b implements Callable<Unit> {

    /* JADX INFO: renamed from: I8.b$a */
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
        /* JADX INFO: renamed from: a */
        public static C2318c m3649a(AbstractC10525l abstractC10525l) {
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
            int itemCount = abstractC10525l != null ? abstractC10525l.getItemCount() : 0;
            for (int i11 = 0; i11 < itemCount; i11++) {
                CollectionItemView itemAtIndex = abstractC10525l != null ? abstractC10525l.getItemAtIndex(i11) : null;
                BasePlaybackItem basePlaybackItem = itemAtIndex instanceof BasePlaybackItem ? (BasePlaybackItem) itemAtIndex : null;
                if (basePlaybackItem != null) {
                    arrayList.add(basePlaybackItem);
                } else if (itemAtIndex != null) {
                    FirebaseCrashlytics.getInstance().recordException(new AssetSanitizerException(C1357c.m2282a(itemAtIndex.getContentType(), " Playback is null but item at index has content ")));
                }
            }
            arrayList.size();
            int size = arrayList.size();
            LinkedList linkedList = new LinkedList();
            C2318c c2318c = new C2318c(0, 0, 0, 0, 0, (31 & 32) != 0 ? new ArrayList() : linkedList);
            if (size <= 0) {
                return c2318c;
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
                    String strM10d = C0002c.m10d(id2, str2);
                    int contentType = basePlaybackItem2.getContentType();
                    C12357a c12357a = C12357a.f44236a;
                    if (contentType == 2 || contentType == 30 || contentType == 27) {
                        file = null;
                    } else {
                        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                        File fileM16286b = C12348a.m16286b(AppleMusicApplication.C10541a.m15193a());
                        String path = fileM16286b != null ? fileM16286b.getPath() : null;
                        if (path == null || path.length() == 0) {
                            file = null;
                        } else {
                            file = new File(fileM16286b, strM10d);
                        }
                    }
                    AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
                    File fileM16286b2 = C12348a.m16286b(AppleMusicApplication.C10541a.m15193a());
                    String path2 = fileM16286b2 != null ? fileM16286b2.getPath() : null;
                    if (path2 == null || path2.length() == 0) {
                        file2 = null;
                    } else {
                        String str3 = File.separator;
                        Locale ROOT = Locale.ROOT;
                        C19981l.m26524f(ROOT, "ROOT");
                        String lowerCase = MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.toLowerCase(ROOT);
                        C19981l.m26524f(lowerCase, "toLowerCase(...)");
                        file2 = new File(fileM16286b2, C2212d.m3577d(str3, lowerCase, str3, basePlaybackItem2.getId()));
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
                                                    C19981l.m26522d(uri);
                                                    file3 = file2;
                                                    try {
                                                        Iterator<Map.Entry<Uri, HlsFormat>> it = companion.getVariantsFromHlsMasterPlaylist(uri, C20405d.m26884j(masterManifestFile, C1711b.f5563b)).entrySet().iterator();
                                                        while (true) {
                                                            if (it.hasNext()) {
                                                                if (C19981l.m26521c(it.next().getKey().getLastPathSegment(), hlsDownloadInfoDeserializing.getPlaylistManifest())) {
                                                                    File playlistManifestFile = hlsDownloadInfoDeserializing.getPlaylistManifestFile();
                                                                    if (playlistManifestFile.exists() && playlistManifestFile.isFile()) {
                                                                        Uri uri2 = Uri.parse(playlistManifestFile.getPath());
                                                                        ExoPlayerHlsParser.Companion companion2 = ExoPlayerHlsParser.INSTANCE;
                                                                        C19981l.m26522d(uri2);
                                                                        HlsPlaylistData playlistFromHlsPlaylist = companion2.getPlaylistFromHlsPlaylist(uri2, C20405d.m26884j(playlistManifestFile, C1711b.f5563b));
                                                                        if (playlistFromHlsPlaylist != null) {
                                                                            String id3 = basePlaybackItem2.getId();
                                                                            C19981l.m26524f(id3, "getId(...)");
                                                                            LicenseKeyData contentLicenseKeyData = playerDrmCache.readContentLicenseKeyData(id3, file3.getAbsolutePath());
                                                                            if (contentLicenseKeyData == null || contentLicenseKeyData.getKey().length() == 0 || !C19981l.m26521c(contentLicenseKeyData.getKeyUri(), playlistFromHlsPlaylist.getEncryptionKeyUri())) {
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
            return new C2318c(size, i13, i14, i16, i15, linkedList);
        }
    }

    @Override // java.util.concurrent.Callable
    public final Unit call() {
        try {
            C2316a c2316a = new C2316a();
            C2044B0 c2044b0 = new C2044B0();
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            if (mediaLibraryM15114d0 != null) {
                C3918f.a aVar = new C3918f.a();
                aVar.f13321n = true;
                aVar.f13344c = InterfaceC3919g.a.Downloaded;
                aVar.f13347f = false;
                ((C10503a) mediaLibraryM15114d0).mo15084g(new C3918f(aVar)).m32296l(C7482a.f25399c).m32295j(c2316a, c2044b0);
            }
        } catch (Exception e10) {
            e10.getMessage();
            FirebaseCrashlytics.getInstance().recordException(e10);
        }
        return Unit.f64582a;
    }
}
