package com.apple.android.music.playback.player.cache.hls;

import android.net.Uri;
import dk.InterfaceC18177e;
import fk.C18558k0;
import java.io.File;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import li.C20405d;
import p006A6.C0087m;
import p149Gj.C1711b;
import p149Gj.C1731v;
import p170I.C2084W;
import p195J3.C2448C;
import p212K.C3009f1;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;
import p660gk.AbstractC18808c;
import p660gk.C18812g;
import p660gk.C18824s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0087\b\u0018\u0000 92\u00020\u0001:\u00029:BM\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fB_\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000b\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018J\u0010\u0010\u001b\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0018J\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0018J\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0018J\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0018JV\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b#\u0010\u001cJ\u001a\u0010%\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&J'\u0010/\u001a\u00020,2\u0006\u0010'\u001a\u00020\u00002\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*H\u0001¢\u0006\u0004\b-\u0010.R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00100\u001a\u0004\b1\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u00100\u001a\u0004\b2\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u00103\u001a\u0004\b4\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u00100\u001a\u0004\b5\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u00100\u001a\u0004\b6\u0010\u0018R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u00100\u001a\u0004\b7\u0010\u0018R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u00100\u001a\u0004\b8\u0010\u0018¨\u0006;"}, m26487d2 = {"Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;", "", "", "playbackStoreId", "adamId", "", "endpointType", "manifest", "keyServerProtocolType", "keyServerUrl", "keyCertUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "", "isValid", "()Z", "", "getAdamIdLong", "()J", "toString", "()Ljava/lang/String;", "component1", "component2", "component3", "()I", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaPlayback_fuseRelease", "(Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getPlaybackStoreId", "getAdamId", "I", "getEndpointType", "getManifest", "getKeyServerProtocolType", "getKeyServerUrl", "getKeyCertUrl", "Companion", "$serializer", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final /* data */ class MediaHlsAssetData {
    private static final String ASSET_INFO_FILENAME = "asset.nfo";
    private static final String FILE_SCHEME = "file";
    private final String adamId;
    private final int endpointType;
    private final String keyCertUrl;
    private final String keyServerProtocolType;
    private final String keyServerUrl;
    private final String manifest;
    private final String playbackStoreId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "MediaHlsAssetData";
    private static final AbstractC18808c json = C18824s.m25077a(new C3009f1(1));
    private static final MediaHlsAssetData INVALID_ASSET_DATA = new MediaHlsAssetData((String) null, (String) null, 0, (String) null, (String) null, (String) null, (String) null, 127, (C19976g) null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0010¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0019\u001a\n \u0018*\u0004\u0018\u00010\u00170\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, m26487d2 = {"Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData$Companion;", "", "<init>", "()V", "Ljava/io/File;", "assetInfoFile", "cacheDir", "Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;", "deserializeHlsAssetData", "(Ljava/io/File;Ljava/io/File;)Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;", "assetInfo", "", "serializing", "(Ljava/io/File;Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;)V", "deserializing", "(Ljava/io/File;)Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;", "Lbk/c;", "serializer", "()Lbk/c;", "INVALID_ASSET_DATA", "Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;", "getINVALID_ASSET_DATA", "()Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "FILE_SCHEME", "ASSET_INFO_FILENAME", "Lgk/c;", "json", "Lgk/c;", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        private final MediaHlsAssetData deserializeHlsAssetData(File assetInfoFile, File cacheDir) throws Exception {
            Object objM25051b;
            try {
                String strM26884j = C20405d.m26884j(assetInfoFile, C1711b.f5563b);
                synchronized (this) {
                    AbstractC18808c abstractC18808c = MediaHlsAssetData.json;
                    abstractC18808c.getClass();
                    Companion companion = MediaHlsAssetData.INSTANCE;
                    objM25051b = abstractC18808c.m25051b(companion.serializer(), strM26884j);
                    if (!((MediaHlsAssetData) objM25051b).isValid()) {
                        return companion.getINVALID_ASSET_DATA();
                    }
                    Uri uri = Uri.parse(((MediaHlsAssetData) objM25051b).getManifest());
                    String unused = MediaHlsAssetData.TAG;
                    uri.getScheme();
                    if (C19981l.m26521c(uri.getScheme(), MediaHlsAssetData.FILE_SCHEME) && !new File(((MediaHlsAssetData) objM25051b).getManifest()).exists()) {
                        C20405d.m26882h(cacheDir);
                        String unused2 = MediaHlsAssetData.TAG;
                        ((MediaHlsAssetData) objM25051b).getManifest();
                        cacheDir.getAbsolutePath();
                        throw new RuntimeException("Invalid cache asset " + cacheDir.getAbsolutePath());
                    }
                    Unit unit = Unit.f64582a;
                    return (MediaHlsAssetData) objM25051b;
                }
            } catch (Exception e10) {
                String unused3 = MediaHlsAssetData.TAG;
                e10.getMessage();
                MediaHlsAssetData invalid_asset_data = getINVALID_ASSET_DATA();
                if (e10 instanceof CancellationException) {
                    throw e10;
                }
                objM25051b = invalid_asset_data;
            }
        }

        public final synchronized MediaHlsAssetData deserializing(File cacheDir) {
            C19981l.m26525g(cacheDir, "cacheDir");
            String unused = MediaHlsAssetData.TAG;
            cacheDir.toString();
            File file = new File(cacheDir, MediaHlsAssetData.ASSET_INFO_FILENAME);
            if (!file.exists()) {
                String unused2 = MediaHlsAssetData.TAG;
                file.getAbsolutePath();
                return getINVALID_ASSET_DATA();
            }
            String unused3 = MediaHlsAssetData.TAG;
            file.getAbsolutePath();
            MediaHlsAssetData mediaHlsAssetDataDeserializeHlsAssetData = deserializeHlsAssetData(file, cacheDir);
            String unused4 = MediaHlsAssetData.TAG;
            Objects.toString(mediaHlsAssetDataDeserializeHlsAssetData);
            return mediaHlsAssetDataDeserializeHlsAssetData;
        }

        public final MediaHlsAssetData getINVALID_ASSET_DATA() {
            return MediaHlsAssetData.INVALID_ASSET_DATA;
        }

        public final InterfaceC10091c<MediaHlsAssetData> serializer() {
            return MediaHlsAssetData$$serializer.INSTANCE;
        }

        public final void serializing(File cacheDir, MediaHlsAssetData assetInfo) {
            String strM25053d;
            C19981l.m26525g(cacheDir, "cacheDir");
            C19981l.m26525g(assetInfo, "assetInfo");
            File file = new File(cacheDir, MediaHlsAssetData.ASSET_INFO_FILENAME);
            synchronized (this) {
                AbstractC18808c abstractC18808c = MediaHlsAssetData.json;
                abstractC18808c.getClass();
                strM25053d = abstractC18808c.m25053d(MediaHlsAssetData.INSTANCE.serializer(), assetInfo);
            }
            C20405d.m26886l(file, strM25053d);
        }

        private Companion() {
        }
    }

    public MediaHlsAssetData() {
        this((String) null, (String) null, 0, (String) null, (String) null, (String) null, (String) null, 127, (C19976g) null);
    }

    public static /* synthetic */ MediaHlsAssetData copy$default(MediaHlsAssetData mediaHlsAssetData, String str, String str2, int i10, String str3, String str4, String str5, String str6, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = mediaHlsAssetData.playbackStoreId;
        }
        if ((i11 & 2) != 0) {
            str2 = mediaHlsAssetData.adamId;
        }
        if ((i11 & 4) != 0) {
            i10 = mediaHlsAssetData.endpointType;
        }
        if ((i11 & 8) != 0) {
            str3 = mediaHlsAssetData.manifest;
        }
        if ((i11 & 16) != 0) {
            str4 = mediaHlsAssetData.keyServerProtocolType;
        }
        if ((i11 & 32) != 0) {
            str5 = mediaHlsAssetData.keyServerUrl;
        }
        if ((i11 & 64) != 0) {
            str6 = mediaHlsAssetData.keyCertUrl;
        }
        String str7 = str5;
        String str8 = str6;
        String str9 = str4;
        int i12 = i10;
        return mediaHlsAssetData.copy(str, str2, i12, str3, str9, str7, str8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(C18812g Json) {
        C19981l.m26525g(Json, "$this$Json");
        Json.f60472c = true;
        Json.f60473d = true;
        return Unit.f64582a;
    }

    public static final /* synthetic */ void write$Self$SV_MediaPlayback_fuseRelease(MediaHlsAssetData self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        if (output.mo24452u0(serialDesc) || !C19981l.m26521c(self.playbackStoreId, "")) {
            output.mo3460w0(serialDesc, 0, self.playbackStoreId);
        }
        if (output.mo24452u0(serialDesc) || !C19981l.m26521c(self.adamId, "")) {
            output.mo3460w0(serialDesc, 1, self.adamId);
        }
        if (output.mo24452u0(serialDesc) || self.endpointType != 0) {
            output.mo3433Y(2, self.endpointType, serialDesc);
        }
        if (output.mo24452u0(serialDesc) || !C19981l.m26521c(self.manifest, "")) {
            output.mo3460w0(serialDesc, 3, self.manifest);
        }
        if (output.mo24452u0(serialDesc) || !C19981l.m26521c(self.keyServerProtocolType, "")) {
            output.mo3460w0(serialDesc, 4, self.keyServerProtocolType);
        }
        if (output.mo24452u0(serialDesc) || !C19981l.m26521c(self.keyServerUrl, "")) {
            output.mo3460w0(serialDesc, 5, self.keyServerUrl);
        }
        if (!output.mo24452u0(serialDesc) && C19981l.m26521c(self.keyCertUrl, "")) {
            return;
        }
        output.mo3460w0(serialDesc, 6, self.keyCertUrl);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPlaybackStoreId() {
        return this.playbackStoreId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAdamId() {
        return this.adamId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getEndpointType() {
        return this.endpointType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getManifest() {
        return this.manifest;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getKeyServerProtocolType() {
        return this.keyServerProtocolType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getKeyServerUrl() {
        return this.keyServerUrl;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getKeyCertUrl() {
        return this.keyCertUrl;
    }

    public final MediaHlsAssetData copy(String playbackStoreId, String adamId, int endpointType, String manifest, String keyServerProtocolType, String keyServerUrl, String keyCertUrl) {
        C19981l.m26525g(playbackStoreId, "playbackStoreId");
        C19981l.m26525g(adamId, "adamId");
        C19981l.m26525g(manifest, "manifest");
        C19981l.m26525g(keyServerProtocolType, "keyServerProtocolType");
        C19981l.m26525g(keyServerUrl, "keyServerUrl");
        C19981l.m26525g(keyCertUrl, "keyCertUrl");
        return new MediaHlsAssetData(playbackStoreId, adamId, endpointType, manifest, keyServerProtocolType, keyServerUrl, keyCertUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaHlsAssetData)) {
            return false;
        }
        MediaHlsAssetData mediaHlsAssetData = (MediaHlsAssetData) other;
        return C19981l.m26521c(this.playbackStoreId, mediaHlsAssetData.playbackStoreId) && C19981l.m26521c(this.adamId, mediaHlsAssetData.adamId) && this.endpointType == mediaHlsAssetData.endpointType && C19981l.m26521c(this.manifest, mediaHlsAssetData.manifest) && C19981l.m26521c(this.keyServerProtocolType, mediaHlsAssetData.keyServerProtocolType) && C19981l.m26521c(this.keyServerUrl, mediaHlsAssetData.keyServerUrl) && C19981l.m26521c(this.keyCertUrl, mediaHlsAssetData.keyCertUrl);
    }

    public final String getAdamId() {
        return this.adamId;
    }

    public final long getAdamIdLong() {
        Long lM2968r = C1731v.m2968r(this.adamId);
        if (lM2968r != null) {
            return lM2968r.longValue();
        }
        return 0L;
    }

    public final int getEndpointType() {
        return this.endpointType;
    }

    public final String getKeyCertUrl() {
        return this.keyCertUrl;
    }

    public final String getKeyServerProtocolType() {
        return this.keyServerProtocolType;
    }

    public final String getKeyServerUrl() {
        return this.keyServerUrl;
    }

    public final String getManifest() {
        return this.manifest;
    }

    public final String getPlaybackStoreId() {
        return this.playbackStoreId;
    }

    public int hashCode() {
        return this.keyCertUrl.hashCode() + C2448C.m3853a(C2448C.m3853a(C2448C.m3853a(C2084W.m3470a(this.endpointType, C2448C.m3853a(this.playbackStoreId.hashCode() * 31, 31, this.adamId), 31), 31, this.manifest), 31, this.keyServerProtocolType), 31, this.keyServerUrl);
    }

    public final boolean isValid() {
        return (this.manifest.length() == 0 || this.keyServerUrl.length() == 0 || this.keyCertUrl.length() == 0 || this.playbackStoreId.length() == 0 || this.adamId.length() == 0) ? false : true;
    }

    public String toString() {
        String str = this.playbackStoreId;
        String str2 = this.adamId;
        int i10 = this.endpointType;
        String str3 = this.manifest;
        StringBuilder sbM226b = C0087m.m226b("MediaHlsAssetData(playbackStoreId=", str, ", adamId=", str2, ", endpointType=");
        sbM226b.append(i10);
        sbM226b.append(", manifest=");
        sbM226b.append(str3);
        sbM226b.append(")");
        return sbM226b.toString();
    }

    public /* synthetic */ MediaHlsAssetData(int i10, String str, String str2, int i11, String str3, String str4, String str5, String str6, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.playbackStoreId = "";
        } else {
            this.playbackStoreId = str;
        }
        if ((i10 & 2) == 0) {
            this.adamId = "";
        } else {
            this.adamId = str2;
        }
        if ((i10 & 4) == 0) {
            this.endpointType = 0;
        } else {
            this.endpointType = i11;
        }
        if ((i10 & 8) == 0) {
            this.manifest = "";
        } else {
            this.manifest = str3;
        }
        if ((i10 & 16) == 0) {
            this.keyServerProtocolType = "";
        } else {
            this.keyServerProtocolType = str4;
        }
        if ((i10 & 32) == 0) {
            this.keyServerUrl = "";
        } else {
            this.keyServerUrl = str5;
        }
        if ((i10 & 64) == 0) {
            this.keyCertUrl = "";
        } else {
            this.keyCertUrl = str6;
        }
    }

    public MediaHlsAssetData(String playbackStoreId, String adamId, int i10, String manifest, String keyServerProtocolType, String keyServerUrl, String keyCertUrl) {
        C19981l.m26525g(playbackStoreId, "playbackStoreId");
        C19981l.m26525g(adamId, "adamId");
        C19981l.m26525g(manifest, "manifest");
        C19981l.m26525g(keyServerProtocolType, "keyServerProtocolType");
        C19981l.m26525g(keyServerUrl, "keyServerUrl");
        C19981l.m26525g(keyCertUrl, "keyCertUrl");
        this.playbackStoreId = playbackStoreId;
        this.adamId = adamId;
        this.endpointType = i10;
        this.manifest = manifest;
        this.keyServerProtocolType = keyServerProtocolType;
        this.keyServerUrl = keyServerUrl;
        this.keyCertUrl = keyCertUrl;
    }

    public /* synthetic */ MediaHlsAssetData(String str, String str2, int i10, String str3, String str4, String str5, String str6, int i11, C19976g c19976g) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? "" : str2, (i11 & 4) != 0 ? 0 : i10, (i11 & 8) != 0 ? "" : str3, (i11 & 16) != 0 ? "" : str4, (i11 & 32) != 0 ? "" : str5, (i11 & 64) != 0 ? "" : str6);
    }
}
