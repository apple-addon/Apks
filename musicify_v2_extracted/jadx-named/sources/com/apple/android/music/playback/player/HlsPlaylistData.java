package com.apple.android.music.playback.player;

import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p118F9.C1362h;
import p118F9.C1365k;
import p134G4.C1505A;
import p195J3.C2448C;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003Jc\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006*"}, m26487d2 = {"Lcom/apple/android/music/playback/player/HlsPlaylistData;", "", "fileName", "", "fileDownloadUri", "fileSize", "", "encryptionKeyUri", "encryptionKeyFormat", "encryptionKeyVersion", "preFetchEncryptionKeyUri", "preFetchEncryptionKeyFormat", "preFetchEncryptionKeyVersion", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFileName", "()Ljava/lang/String;", "getFileDownloadUri", "getFileSize", "()J", "getEncryptionKeyUri", "getEncryptionKeyFormat", "getEncryptionKeyVersion", "getPreFetchEncryptionKeyUri", "getPreFetchEncryptionKeyFormat", "getPreFetchEncryptionKeyVersion", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class HlsPlaylistData {
    private final String encryptionKeyFormat;
    private final String encryptionKeyUri;
    private final String encryptionKeyVersion;
    private final String fileDownloadUri;
    private final String fileName;
    private final long fileSize;
    private final String preFetchEncryptionKeyFormat;
    private final String preFetchEncryptionKeyUri;
    private final String preFetchEncryptionKeyVersion;

    public HlsPlaylistData() {
        this(null, null, 0L, null, null, null, null, null, null, 511, null);
    }

    public static /* synthetic */ HlsPlaylistData copy$default(HlsPlaylistData hlsPlaylistData, String str, String str2, long j10, String str3, String str4, String str5, String str6, String str7, String str8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = hlsPlaylistData.fileName;
        }
        if ((i10 & 2) != 0) {
            str2 = hlsPlaylistData.fileDownloadUri;
        }
        if ((i10 & 4) != 0) {
            j10 = hlsPlaylistData.fileSize;
        }
        if ((i10 & 8) != 0) {
            str3 = hlsPlaylistData.encryptionKeyUri;
        }
        if ((i10 & 16) != 0) {
            str4 = hlsPlaylistData.encryptionKeyFormat;
        }
        if ((i10 & 32) != 0) {
            str5 = hlsPlaylistData.encryptionKeyVersion;
        }
        if ((i10 & 64) != 0) {
            str6 = hlsPlaylistData.preFetchEncryptionKeyUri;
        }
        if ((i10 & 128) != 0) {
            str7 = hlsPlaylistData.preFetchEncryptionKeyFormat;
        }
        if ((i10 & 256) != 0) {
            str8 = hlsPlaylistData.preFetchEncryptionKeyVersion;
        }
        String str9 = str7;
        String str10 = str8;
        long j11 = j10;
        return hlsPlaylistData.copy(str, str2, j11, str3, str4, str5, str6, str9, str10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFileDownloadUri() {
        return this.fileDownloadUri;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getFileSize() {
        return this.fileSize;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEncryptionKeyUri() {
        return this.encryptionKeyUri;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getEncryptionKeyFormat() {
        return this.encryptionKeyFormat;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getEncryptionKeyVersion() {
        return this.encryptionKeyVersion;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPreFetchEncryptionKeyUri() {
        return this.preFetchEncryptionKeyUri;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPreFetchEncryptionKeyFormat() {
        return this.preFetchEncryptionKeyFormat;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPreFetchEncryptionKeyVersion() {
        return this.preFetchEncryptionKeyVersion;
    }

    public final HlsPlaylistData copy(String fileName, String fileDownloadUri, long fileSize, String encryptionKeyUri, String encryptionKeyFormat, String encryptionKeyVersion, String preFetchEncryptionKeyUri, String preFetchEncryptionKeyFormat, String preFetchEncryptionKeyVersion) {
        C19981l.m26525g(fileName, "fileName");
        C19981l.m26525g(fileDownloadUri, "fileDownloadUri");
        C19981l.m26525g(encryptionKeyUri, "encryptionKeyUri");
        C19981l.m26525g(encryptionKeyFormat, "encryptionKeyFormat");
        C19981l.m26525g(encryptionKeyVersion, "encryptionKeyVersion");
        C19981l.m26525g(preFetchEncryptionKeyUri, "preFetchEncryptionKeyUri");
        C19981l.m26525g(preFetchEncryptionKeyFormat, "preFetchEncryptionKeyFormat");
        C19981l.m26525g(preFetchEncryptionKeyVersion, "preFetchEncryptionKeyVersion");
        return new HlsPlaylistData(fileName, fileDownloadUri, fileSize, encryptionKeyUri, encryptionKeyFormat, encryptionKeyVersion, preFetchEncryptionKeyUri, preFetchEncryptionKeyFormat, preFetchEncryptionKeyVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HlsPlaylistData)) {
            return false;
        }
        HlsPlaylistData hlsPlaylistData = (HlsPlaylistData) other;
        return C19981l.m26521c(this.fileName, hlsPlaylistData.fileName) && C19981l.m26521c(this.fileDownloadUri, hlsPlaylistData.fileDownloadUri) && this.fileSize == hlsPlaylistData.fileSize && C19981l.m26521c(this.encryptionKeyUri, hlsPlaylistData.encryptionKeyUri) && C19981l.m26521c(this.encryptionKeyFormat, hlsPlaylistData.encryptionKeyFormat) && C19981l.m26521c(this.encryptionKeyVersion, hlsPlaylistData.encryptionKeyVersion) && C19981l.m26521c(this.preFetchEncryptionKeyUri, hlsPlaylistData.preFetchEncryptionKeyUri) && C19981l.m26521c(this.preFetchEncryptionKeyFormat, hlsPlaylistData.preFetchEncryptionKeyFormat) && C19981l.m26521c(this.preFetchEncryptionKeyVersion, hlsPlaylistData.preFetchEncryptionKeyVersion);
    }

    public final String getEncryptionKeyFormat() {
        return this.encryptionKeyFormat;
    }

    public final String getEncryptionKeyUri() {
        return this.encryptionKeyUri;
    }

    public final String getEncryptionKeyVersion() {
        return this.encryptionKeyVersion;
    }

    public final String getFileDownloadUri() {
        return this.fileDownloadUri;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final long getFileSize() {
        return this.fileSize;
    }

    public final String getPreFetchEncryptionKeyFormat() {
        return this.preFetchEncryptionKeyFormat;
    }

    public final String getPreFetchEncryptionKeyUri() {
        return this.preFetchEncryptionKeyUri;
    }

    public final String getPreFetchEncryptionKeyVersion() {
        return this.preFetchEncryptionKeyVersion;
    }

    public int hashCode() {
        return this.preFetchEncryptionKeyVersion.hashCode() + C2448C.m3853a(C2448C.m3853a(C2448C.m3853a(C2448C.m3853a(C2448C.m3853a(C1362h.m2292b(C2448C.m3853a(this.fileName.hashCode() * 31, 31, this.fileDownloadUri), 31, this.fileSize), 31, this.encryptionKeyUri), 31, this.encryptionKeyFormat), 31, this.encryptionKeyVersion), 31, this.preFetchEncryptionKeyUri), 31, this.preFetchEncryptionKeyFormat);
    }

    public String toString() {
        String str = this.fileName;
        String str2 = this.fileDownloadUri;
        long j10 = this.fileSize;
        String str3 = this.encryptionKeyUri;
        String str4 = this.encryptionKeyFormat;
        String str5 = this.encryptionKeyVersion;
        String str6 = this.preFetchEncryptionKeyUri;
        String str7 = this.preFetchEncryptionKeyFormat;
        String str8 = this.preFetchEncryptionKeyVersion;
        StringBuilder sbM226b = C0087m.m226b("HlsPlaylistData(fileName=", str, ", fileDownloadUri=", str2, ", fileSize=");
        sbM226b.append(j10);
        sbM226b.append(", encryptionKeyUri=");
        sbM226b.append(str3);
        C1505A.m2596c(sbM226b, ", encryptionKeyFormat=", str4, ", encryptionKeyVersion=", str5);
        C1505A.m2596c(sbM226b, ", preFetchEncryptionKeyUri=", str6, ", preFetchEncryptionKeyFormat=", str7);
        return C1365k.m2299c(sbM226b, ", preFetchEncryptionKeyVersion=", str8, ")");
    }

    public HlsPlaylistData(String fileName, String fileDownloadUri, long j10, String encryptionKeyUri, String encryptionKeyFormat, String encryptionKeyVersion, String preFetchEncryptionKeyUri, String preFetchEncryptionKeyFormat, String preFetchEncryptionKeyVersion) {
        C19981l.m26525g(fileName, "fileName");
        C19981l.m26525g(fileDownloadUri, "fileDownloadUri");
        C19981l.m26525g(encryptionKeyUri, "encryptionKeyUri");
        C19981l.m26525g(encryptionKeyFormat, "encryptionKeyFormat");
        C19981l.m26525g(encryptionKeyVersion, "encryptionKeyVersion");
        C19981l.m26525g(preFetchEncryptionKeyUri, "preFetchEncryptionKeyUri");
        C19981l.m26525g(preFetchEncryptionKeyFormat, "preFetchEncryptionKeyFormat");
        C19981l.m26525g(preFetchEncryptionKeyVersion, "preFetchEncryptionKeyVersion");
        this.fileName = fileName;
        this.fileDownloadUri = fileDownloadUri;
        this.fileSize = j10;
        this.encryptionKeyUri = encryptionKeyUri;
        this.encryptionKeyFormat = encryptionKeyFormat;
        this.encryptionKeyVersion = encryptionKeyVersion;
        this.preFetchEncryptionKeyUri = preFetchEncryptionKeyUri;
        this.preFetchEncryptionKeyFormat = preFetchEncryptionKeyFormat;
        this.preFetchEncryptionKeyVersion = preFetchEncryptionKeyVersion;
    }

    public /* synthetic */ HlsPlaylistData(String str, String str2, long j10, String str3, String str4, String str5, String str6, String str7, String str8, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? 0L : j10, (i10 & 8) != 0 ? "" : str3, (i10 & 16) != 0 ? "" : str4, (i10 & 32) != 0 ? "" : str5, (i10 & 64) != 0 ? "" : str6, (i10 & 128) != 0 ? "" : str7, (i10 & 256) != 0 ? "" : str8);
    }
}
