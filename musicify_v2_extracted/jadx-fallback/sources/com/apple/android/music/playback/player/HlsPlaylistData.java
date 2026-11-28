package com.apple.android.music.playback.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003Jc\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006*"}, d2 = {"Lcom/apple/android/music/playback/player/HlsPlaylistData;", "", "fileName", "", "fileDownloadUri", "fileSize", "", "encryptionKeyUri", "encryptionKeyFormat", "encryptionKeyVersion", "preFetchEncryptionKeyUri", "preFetchEncryptionKeyFormat", "preFetchEncryptionKeyVersion", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFileName", "()Ljava/lang/String;", "getFileDownloadUri", "getFileSize", "()J", "getEncryptionKeyUri", "getEncryptionKeyFormat", "getEncryptionKeyVersion", "getPreFetchEncryptionKeyUri", "getPreFetchEncryptionKeyFormat", "getPreFetchEncryptionKeyVersion", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HlsPlaylistData {
    private final java.lang.String encryptionKeyFormat;
    private final java.lang.String encryptionKeyUri;
    private final java.lang.String encryptionKeyVersion;
    private final java.lang.String fileDownloadUri;
    private final java.lang.String fileName;
    private final long fileSize;
    private final java.lang.String preFetchEncryptionKeyFormat;
    private final java.lang.String preFetchEncryptionKeyUri;
    private final java.lang.String preFetchEncryptionKeyVersion;

    public HlsPlaylistData() {
            r13 = this;
            r11 = 511(0x1ff, float:7.16E-43)
            r12 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r0 = r13
            r0.<init>(r1, r2, r3, r5, r6, r7, r8, r9, r10, r11, r12)
            return
    }

    public HlsPlaylistData(java.lang.String r2, java.lang.String r3, long r4, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11) {
            r1 = this;
            java.lang.String r0 = "fileName"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "fileDownloadUri"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "encryptionKeyUri"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "encryptionKeyFormat"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "encryptionKeyVersion"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "preFetchEncryptionKeyUri"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "preFetchEncryptionKeyFormat"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "preFetchEncryptionKeyVersion"
            kotlin.jvm.internal.l.g(r11, r0)
            r1.<init>()
            r1.fileName = r2
            r1.fileDownloadUri = r3
            r1.fileSize = r4
            r1.encryptionKeyUri = r6
            r1.encryptionKeyFormat = r7
            r1.encryptionKeyVersion = r8
            r1.preFetchEncryptionKeyUri = r9
            r1.preFetchEncryptionKeyFormat = r10
            r1.preFetchEncryptionKeyVersion = r11
            return
    }

    public /* synthetic */ HlsPlaylistData(java.lang.String r2, java.lang.String r3, long r4, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, int r12, kotlin.jvm.internal.C5263g r13) {
            r1 = this;
            r13 = r12 & 1
            java.lang.String r0 = ""
            if (r13 == 0) goto L7
            r2 = r0
        L7:
            r13 = r12 & 2
            if (r13 == 0) goto Lc
            r3 = r0
        Lc:
            r13 = r12 & 4
            if (r13 == 0) goto L12
            r4 = 0
        L12:
            r13 = r12 & 8
            if (r13 == 0) goto L17
            r6 = r0
        L17:
            r13 = r12 & 16
            if (r13 == 0) goto L1c
            r7 = r0
        L1c:
            r13 = r12 & 32
            if (r13 == 0) goto L21
            r8 = r0
        L21:
            r13 = r12 & 64
            if (r13 == 0) goto L26
            r9 = r0
        L26:
            r13 = r12 & 128(0x80, float:1.8E-43)
            if (r13 == 0) goto L2b
            r10 = r0
        L2b:
            r12 = r12 & 256(0x100, float:3.59E-43)
            if (r12 == 0) goto L30
            r11 = r0
        L30:
            r1.<init>(r2, r3, r4, r6, r7, r8, r9, r10, r11)
            return
    }

    public static /* synthetic */ com.apple.android.music.playback.player.HlsPlaylistData copy$default(com.apple.android.music.playback.player.HlsPlaylistData r0, java.lang.String r1, java.lang.String r2, long r3, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, int r11, java.lang.Object r12) {
            r12 = r11 & 1
            if (r12 == 0) goto L6
            java.lang.String r1 = r0.fileName
        L6:
            r12 = r11 & 2
            if (r12 == 0) goto Lc
            java.lang.String r2 = r0.fileDownloadUri
        Lc:
            r12 = r11 & 4
            if (r12 == 0) goto L12
            long r3 = r0.fileSize
        L12:
            r12 = r11 & 8
            if (r12 == 0) goto L18
            java.lang.String r5 = r0.encryptionKeyUri
        L18:
            r12 = r11 & 16
            if (r12 == 0) goto L1e
            java.lang.String r6 = r0.encryptionKeyFormat
        L1e:
            r12 = r11 & 32
            if (r12 == 0) goto L24
            java.lang.String r7 = r0.encryptionKeyVersion
        L24:
            r12 = r11 & 64
            if (r12 == 0) goto L2a
            java.lang.String r8 = r0.preFetchEncryptionKeyUri
        L2a:
            r12 = r11 & 128(0x80, float:1.8E-43)
            if (r12 == 0) goto L30
            java.lang.String r9 = r0.preFetchEncryptionKeyFormat
        L30:
            r11 = r11 & 256(0x100, float:3.59E-43)
            if (r11 == 0) goto L36
            java.lang.String r10 = r0.preFetchEncryptionKeyVersion
        L36:
            r11 = r9
            r12 = r10
            r9 = r7
            r10 = r8
            r7 = r5
            r8 = r6
            r5 = r3
            r3 = r1
            r4 = r2
            r2 = r0
            com.apple.android.music.playback.player.HlsPlaylistData r0 = r2.copy(r3, r4, r5, r7, r8, r9, r10, r11, r12)
            return r0
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.fileName
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.fileDownloadUri
            return r0
    }

    public final long component3() {
            r2 = this;
            long r0 = r2.fileSize
            return r0
    }

    public final java.lang.String component4() {
            r0 = this;
            java.lang.String r0 = r0.encryptionKeyUri
            return r0
    }

    public final java.lang.String component5() {
            r0 = this;
            java.lang.String r0 = r0.encryptionKeyFormat
            return r0
    }

    public final java.lang.String component6() {
            r0 = this;
            java.lang.String r0 = r0.encryptionKeyVersion
            return r0
    }

    public final java.lang.String component7() {
            r0 = this;
            java.lang.String r0 = r0.preFetchEncryptionKeyUri
            return r0
    }

    public final java.lang.String component8() {
            r0 = this;
            java.lang.String r0 = r0.preFetchEncryptionKeyFormat
            return r0
    }

    public final java.lang.String component9() {
            r0 = this;
            java.lang.String r0 = r0.preFetchEncryptionKeyVersion
            return r0
    }

    public final com.apple.android.music.playback.player.HlsPlaylistData copy(java.lang.String r12, java.lang.String r13, long r14, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21) {
            r11 = this;
            java.lang.String r11 = "fileName"
            kotlin.jvm.internal.l.g(r12, r11)
            java.lang.String r11 = "fileDownloadUri"
            kotlin.jvm.internal.l.g(r13, r11)
            java.lang.String r11 = "encryptionKeyUri"
            r5 = r16
            kotlin.jvm.internal.l.g(r5, r11)
            java.lang.String r11 = "encryptionKeyFormat"
            r6 = r17
            kotlin.jvm.internal.l.g(r6, r11)
            java.lang.String r11 = "encryptionKeyVersion"
            r7 = r18
            kotlin.jvm.internal.l.g(r7, r11)
            java.lang.String r11 = "preFetchEncryptionKeyUri"
            r8 = r19
            kotlin.jvm.internal.l.g(r8, r11)
            java.lang.String r11 = "preFetchEncryptionKeyFormat"
            r9 = r20
            kotlin.jvm.internal.l.g(r9, r11)
            java.lang.String r11 = "preFetchEncryptionKeyVersion"
            r10 = r21
            kotlin.jvm.internal.l.g(r10, r11)
            com.apple.android.music.playback.player.HlsPlaylistData r0 = new com.apple.android.music.playback.player.HlsPlaylistData
            r1 = r12
            r2 = r13
            r3 = r14
            r0.<init>(r1, r2, r3, r5, r6, r7, r8, r9, r10)
            return r0
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof com.apple.android.music.playback.player.HlsPlaylistData
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.playback.player.HlsPlaylistData r8 = (com.apple.android.music.playback.player.HlsPlaylistData) r8
            java.lang.String r1 = r7.fileName
            java.lang.String r3 = r8.fileName
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r7.fileDownloadUri
            java.lang.String r3 = r8.fileDownloadUri
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            long r3 = r7.fileSize
            long r5 = r8.fileSize
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L2b
            return r2
        L2b:
            java.lang.String r1 = r7.encryptionKeyUri
            java.lang.String r3 = r8.encryptionKeyUri
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L36
            return r2
        L36:
            java.lang.String r1 = r7.encryptionKeyFormat
            java.lang.String r3 = r8.encryptionKeyFormat
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L41
            return r2
        L41:
            java.lang.String r1 = r7.encryptionKeyVersion
            java.lang.String r3 = r8.encryptionKeyVersion
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L4c
            return r2
        L4c:
            java.lang.String r1 = r7.preFetchEncryptionKeyUri
            java.lang.String r3 = r8.preFetchEncryptionKeyUri
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L57
            return r2
        L57:
            java.lang.String r1 = r7.preFetchEncryptionKeyFormat
            java.lang.String r3 = r8.preFetchEncryptionKeyFormat
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L62
            return r2
        L62:
            java.lang.String r7 = r7.preFetchEncryptionKeyVersion
            java.lang.String r8 = r8.preFetchEncryptionKeyVersion
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
            if (r7 != 0) goto L6d
            return r2
        L6d:
            return r0
    }

    public final java.lang.String getEncryptionKeyFormat() {
            r0 = this;
            java.lang.String r0 = r0.encryptionKeyFormat
            return r0
    }

    public final java.lang.String getEncryptionKeyUri() {
            r0 = this;
            java.lang.String r0 = r0.encryptionKeyUri
            return r0
    }

    public final java.lang.String getEncryptionKeyVersion() {
            r0 = this;
            java.lang.String r0 = r0.encryptionKeyVersion
            return r0
    }

    public final java.lang.String getFileDownloadUri() {
            r0 = this;
            java.lang.String r0 = r0.fileDownloadUri
            return r0
    }

    public final java.lang.String getFileName() {
            r0 = this;
            java.lang.String r0 = r0.fileName
            return r0
    }

    public final long getFileSize() {
            r2 = this;
            long r0 = r2.fileSize
            return r0
    }

    public final java.lang.String getPreFetchEncryptionKeyFormat() {
            r0 = this;
            java.lang.String r0 = r0.preFetchEncryptionKeyFormat
            return r0
    }

    public final java.lang.String getPreFetchEncryptionKeyUri() {
            r0 = this;
            java.lang.String r0 = r0.preFetchEncryptionKeyUri
            return r0
    }

    public final java.lang.String getPreFetchEncryptionKeyVersion() {
            r0 = this;
            java.lang.String r0 = r0.preFetchEncryptionKeyVersion
            return r0
    }

    public int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.fileName
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r4.fileDownloadUri
            int r0 = J3.C.a(r0, r1, r2)
            long r2 = r4.fileSize
            int r0 = F9.h.b(r0, r1, r2)
            java.lang.String r2 = r4.encryptionKeyUri
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r4.encryptionKeyFormat
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r4.encryptionKeyVersion
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r4.preFetchEncryptionKeyUri
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r4.preFetchEncryptionKeyFormat
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r4 = r4.preFetchEncryptionKeyVersion
            int r4 = r4.hashCode()
            int r4 = r4 + r0
            return r4
    }

    public java.lang.String toString() {
            r12 = this;
            java.lang.String r0 = r12.fileName
            java.lang.String r1 = r12.fileDownloadUri
            long r2 = r12.fileSize
            java.lang.String r4 = r12.encryptionKeyUri
            java.lang.String r5 = r12.encryptionKeyFormat
            java.lang.String r6 = r12.encryptionKeyVersion
            java.lang.String r7 = r12.preFetchEncryptionKeyUri
            java.lang.String r8 = r12.preFetchEncryptionKeyFormat
            java.lang.String r12 = r12.preFetchEncryptionKeyVersion
            java.lang.String r9 = "HlsPlaylistData(fileName="
            java.lang.String r10 = ", fileDownloadUri="
            java.lang.String r11 = ", fileSize="
            java.lang.StringBuilder r0 = A6.m.b(r9, r0, r10, r1, r11)
            r0.append(r2)
            java.lang.String r1 = ", encryptionKeyUri="
            r0.append(r1)
            r0.append(r4)
            java.lang.String r1 = ", encryptionKeyFormat="
            java.lang.String r2 = ", encryptionKeyVersion="
            G4.A.c(r0, r1, r5, r2, r6)
            java.lang.String r1 = ", preFetchEncryptionKeyUri="
            java.lang.String r2 = ", preFetchEncryptionKeyFormat="
            G4.A.c(r0, r1, r7, r2, r8)
            java.lang.String r1 = ", preFetchEncryptionKeyVersion="
            java.lang.String r2 = ")"
            java.lang.String r12 = F9.k.c(r0, r1, r12, r2)
            return r12
    }
}
