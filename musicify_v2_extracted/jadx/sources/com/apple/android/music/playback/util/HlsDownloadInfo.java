package com.apple.android.music.playback.util;

import A6.m;
import Bc.a;
import G4.A;
import Gj.C1150b;
import I.W;
import J3.C;
import ek.b;
import fk.k0;
import gk.AbstractC5005c;
import gk.g;
import gk.s;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import li.d;
import p044bk.c;
import p044bk.h;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b \b\u0087\b\u0018\u0000 ;2\u00020\u0001:\u0002;<BC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fBS\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000b\u0010\u0010J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u001d¢\u0006\u0004\b \u0010\u001fJ\r\u0010!\u001a\u00020\u001d¢\u0006\u0004\b!\u0010\u001fJ\u0010\u0010\"\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b$\u0010#J\u0010\u0010%\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b%\u0010#J\u0010\u0010&\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b&\u0010#J\u0010\u0010'\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b)\u0010*JL\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b-\u0010#J\u0010\u0010.\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b.\u0010(J\u001a\u00100\u001a\u00020\u001a2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b0\u00101R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00102\u001a\u0004\b3\u0010#R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u00102\u001a\u0004\b4\u0010#R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u00102\u001a\u0004\b5\u0010#R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u00102\u001a\u0004\b6\u0010#R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u00107\u001a\u0004\b8\u0010(R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u00109\u001a\u0004\b:\u0010*¨\u0006="}, d2 = {"Lcom/apple/android/music/playback/util/HlsDownloadInfo;", "", "", "downloadLocation", "masterManifest", "playlistManifest", "assetFilename", "", "variantIndex", "", "assetSize", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJ)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJLfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaPlayback_fuseRelease", "(Lcom/apple/android/music/playback/util/HlsDownloadInfo;Lek/b;Ldk/e;)V", "write$Self", "", "isValid", "()Z", "Ljava/io/File;", "getMasterManifestFile", "()Ljava/io/File;", "getPlaylistManifestFile", "getAssetFile", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()I", "component6", "()J", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJ)Lcom/apple/android/music/playback/util/HlsDownloadInfo;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDownloadLocation", "getMasterManifest", "getPlaylistManifest", "getAssetFilename", "I", "getVariantIndex", "J", "getAssetSize", "Companion", "$serializer", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
public final /* data */ class HlsDownloadInfo {
    private static final String TAG = "HlsDownloadInfo";
    public static final String downloadInfoFileName = "download.nfo";
    private final String assetFilename;
    private final long assetSize;
    private final String downloadLocation;
    private final String masterManifest;
    private final String playlistManifest;
    private final int variantIndex;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AbstractC5005c json = s.a(new a(3));

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/apple/android/music/playback/util/HlsDownloadInfo$Companion;", "", "<init>", "()V", "Ljava/io/File;", "downloadDir", "Lcom/apple/android/music/playback/util/HlsDownloadInfo;", "hlsDownloadInfo", "", "serializing", "(Ljava/io/File;Lcom/apple/android/music/playback/util/HlsDownloadInfo;)V", "deserializing", "(Ljava/io/File;)Lcom/apple/android/music/playback/util/HlsDownloadInfo;", "Lbk/c;", "serializer", "()Lbk/c;", "", "TAG", "Ljava/lang/String;", "downloadInfoFileName", "Lgk/c;", "json", "Lgk/c;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        public final HlsDownloadInfo deserializing(File downloadDir) {
            HlsDownloadInfo hlsDownloadInfo;
            l.g(downloadDir, "downloadDir");
            File file = new File(downloadDir, HlsDownloadInfo.downloadInfoFileName);
            if (!file.exists()) {
                return new HlsDownloadInfo((String) null, (String) null, (String) null, (String) null, 0, 0L, 63, (C5263g) null);
            }
            try {
                String strJ = d.j(file, C1150b.f5517b);
                try {
                    AbstractC5005c abstractC5005c = HlsDownloadInfo.json;
                    abstractC5005c.getClass();
                    return (HlsDownloadInfo) abstractC5005c.b(HlsDownloadInfo.INSTANCE.serializer(), strJ);
                } catch (IllegalArgumentException e10) {
                    e10.toString();
                    hlsDownloadInfo = new HlsDownloadInfo((String) null, (String) null, (String) null, (String) null, 0, 0L, 63, (C5263g) null);
                    return hlsDownloadInfo;
                }
            } catch (Exception e11) {
                e11.toString();
                hlsDownloadInfo = new HlsDownloadInfo((String) null, (String) null, (String) null, (String) null, 0, 0L, 63, (C5263g) null);
                return hlsDownloadInfo;
            }
        }

        public final c<HlsDownloadInfo> serializer() {
            return HlsDownloadInfo$$serializer.INSTANCE;
        }

        public final void serializing(File downloadDir, HlsDownloadInfo hlsDownloadInfo) {
            l.g(downloadDir, "downloadDir");
            l.g(hlsDownloadInfo, "hlsDownloadInfo");
            File file = new File(downloadDir, HlsDownloadInfo.downloadInfoFileName);
            AbstractC5005c abstractC5005c = HlsDownloadInfo.json;
            abstractC5005c.getClass();
            d.l(file, abstractC5005c.d(HlsDownloadInfo.INSTANCE.serializer(), hlsDownloadInfo));
        }

        private Companion() {
        }
    }

    public HlsDownloadInfo() {
        this((String) null, (String) null, (String) null, (String) null, 0, 0L, 63, (C5263g) null);
    }

    public static /* synthetic */ HlsDownloadInfo copy$default(HlsDownloadInfo hlsDownloadInfo, String str, String str2, String str3, String str4, int i10, long j10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = hlsDownloadInfo.downloadLocation;
        }
        if ((i11 & 2) != 0) {
            str2 = hlsDownloadInfo.masterManifest;
        }
        if ((i11 & 4) != 0) {
            str3 = hlsDownloadInfo.playlistManifest;
        }
        if ((i11 & 8) != 0) {
            str4 = hlsDownloadInfo.assetFilename;
        }
        if ((i11 & 16) != 0) {
            i10 = hlsDownloadInfo.variantIndex;
        }
        if ((i11 & 32) != 0) {
            j10 = hlsDownloadInfo.assetSize;
        }
        long j11 = j10;
        int i12 = i10;
        String str5 = str3;
        return hlsDownloadInfo.copy(str, str2, str5, str4, i12, j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(g Json) {
        l.g(Json, "$this$Json");
        Json.f58912c = true;
        Json.f58913d = true;
        return Unit.f62964a;
    }

    public static final /* synthetic */ void write$Self$SV_MediaPlayback_fuseRelease(HlsDownloadInfo self, b output, e serialDesc) {
        if (output.u0(serialDesc) || !l.c(self.downloadLocation, "")) {
            output.w0(serialDesc, 0, self.downloadLocation);
        }
        if (output.u0(serialDesc) || !l.c(self.masterManifest, "")) {
            output.w0(serialDesc, 1, self.masterManifest);
        }
        if (output.u0(serialDesc) || !l.c(self.playlistManifest, "")) {
            output.w0(serialDesc, 2, self.playlistManifest);
        }
        if (output.u0(serialDesc) || !l.c(self.assetFilename, "")) {
            output.w0(serialDesc, 3, self.assetFilename);
        }
        if (output.u0(serialDesc) || self.variantIndex != 0) {
            output.Y(4, self.variantIndex, serialDesc);
        }
        if (!output.u0(serialDesc) && self.assetSize == -1) {
            return;
        }
        output.S(serialDesc, 5, self.assetSize);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDownloadLocation() {
        return this.downloadLocation;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMasterManifest() {
        return this.masterManifest;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPlaylistManifest() {
        return this.playlistManifest;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAssetFilename() {
        return this.assetFilename;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getVariantIndex() {
        return this.variantIndex;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getAssetSize() {
        return this.assetSize;
    }

    public final HlsDownloadInfo copy(String downloadLocation, String masterManifest, String playlistManifest, String assetFilename, int variantIndex, long assetSize) {
        l.g(downloadLocation, "downloadLocation");
        l.g(masterManifest, "masterManifest");
        l.g(playlistManifest, "playlistManifest");
        l.g(assetFilename, "assetFilename");
        return new HlsDownloadInfo(downloadLocation, masterManifest, playlistManifest, assetFilename, variantIndex, assetSize);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HlsDownloadInfo)) {
            return false;
        }
        HlsDownloadInfo hlsDownloadInfo = (HlsDownloadInfo) other;
        return l.c(this.downloadLocation, hlsDownloadInfo.downloadLocation) && l.c(this.masterManifest, hlsDownloadInfo.masterManifest) && l.c(this.playlistManifest, hlsDownloadInfo.playlistManifest) && l.c(this.assetFilename, hlsDownloadInfo.assetFilename) && this.variantIndex == hlsDownloadInfo.variantIndex && this.assetSize == hlsDownloadInfo.assetSize;
    }

    public final File getAssetFile() {
        return new File(this.downloadLocation, this.assetFilename);
    }

    public final String getAssetFilename() {
        return this.assetFilename;
    }

    public final long getAssetSize() {
        return this.assetSize;
    }

    public final String getDownloadLocation() {
        return this.downloadLocation;
    }

    public final String getMasterManifest() {
        return this.masterManifest;
    }

    public final File getMasterManifestFile() {
        return new File(this.downloadLocation, this.masterManifest);
    }

    public final String getPlaylistManifest() {
        return this.playlistManifest;
    }

    public final File getPlaylistManifestFile() {
        return new File(this.downloadLocation, this.playlistManifest);
    }

    public final int getVariantIndex() {
        return this.variantIndex;
    }

    public int hashCode() {
        return Long.hashCode(this.assetSize) + W.a(this.variantIndex, C.a(C.a(C.a(this.downloadLocation.hashCode() * 31, 31, this.masterManifest), 31, this.playlistManifest), 31, this.assetFilename), 31);
    }

    public final boolean isValid() {
        return (this.downloadLocation.length() == 0 || this.assetFilename.length() == 0 || this.playlistManifest.length() == 0 || this.assetSize == -1) ? false : true;
    }

    public String toString() {
        String str = this.downloadLocation;
        String str2 = this.masterManifest;
        String str3 = this.playlistManifest;
        String str4 = this.assetFilename;
        int i10 = this.variantIndex;
        long j10 = this.assetSize;
        StringBuilder sbB = m.b("HlsDownloadInfo(downloadLocation=", str, ", masterManifest=", str2, ", playlistManifest=");
        A.c(sbB, str3, ", assetFilename=", str4, ", variantIndex=");
        sbB.append(i10);
        sbB.append(", assetSize=");
        sbB.append(j10);
        sbB.append(")");
        return sbB.toString();
    }

    public /* synthetic */ HlsDownloadInfo(int i10, String str, String str2, String str3, String str4, int i11, long j10, k0 k0Var) {
        if ((i10 & 1) == 0) {
            this.downloadLocation = "";
        } else {
            this.downloadLocation = str;
        }
        if ((i10 & 2) == 0) {
            this.masterManifest = "";
        } else {
            this.masterManifest = str2;
        }
        if ((i10 & 4) == 0) {
            this.playlistManifest = "";
        } else {
            this.playlistManifest = str3;
        }
        if ((i10 & 8) == 0) {
            this.assetFilename = "";
        } else {
            this.assetFilename = str4;
        }
        if ((i10 & 16) == 0) {
            this.variantIndex = 0;
        } else {
            this.variantIndex = i11;
        }
        if ((i10 & 32) == 0) {
            this.assetSize = -1L;
        } else {
            this.assetSize = j10;
        }
    }

    public HlsDownloadInfo(String downloadLocation, String masterManifest, String playlistManifest, String assetFilename, int i10, long j10) {
        l.g(downloadLocation, "downloadLocation");
        l.g(masterManifest, "masterManifest");
        l.g(playlistManifest, "playlistManifest");
        l.g(assetFilename, "assetFilename");
        this.downloadLocation = downloadLocation;
        this.masterManifest = masterManifest;
        this.playlistManifest = playlistManifest;
        this.assetFilename = assetFilename;
        this.variantIndex = i10;
        this.assetSize = j10;
    }

    public /* synthetic */ HlsDownloadInfo(String str, String str2, String str3, String str4, int i10, long j10, int i11, C5263g c5263g) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? "" : str2, (i11 & 4) != 0 ? "" : str3, (i11 & 8) != 0 ? "" : str4, (i11 & 16) != 0 ? 0 : i10, (i11 & 32) != 0 ? -1L : j10);
    }
}
