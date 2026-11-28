package com.apple.android.music.playback.player.datasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlayerFootHillPDataSource implements com.google.android.exoplayer2.upstream.DataSource {
    private static final java.lang.String FORMAT_KEY = "fmt:";
    private static final java.lang.String FORMAT_VERSION_KEY = "fmtVer:";
    private static final java.lang.String TAG = "PlayerFootHillPDataSource";
    private final java.lang.String adamId;
    private final java.lang.String downloadDir;
    private final com.google.android.exoplayer2.drm.appledrm.DrmManager drmManager;
    private final android.net.Uri keyCertUri;
    private byte[] keyContext;
    private java.lang.String keyFormat;
    private java.lang.String keyFormatVersion;
    private final java.lang.String keyServerProtocolType;
    private final android.net.Uri keyServerUri;
    private long licenseExpiryTimeInMillis;
    private boolean persistentKey;
    private final com.apple.android.music.playback.player.MediaPlayerContext playerContext;
    private int readOffset;
    private final java.lang.String storeId;
    private android.net.Uri uri;

    public PlayerFootHillPDataSource(com.apple.android.music.playback.player.MediaPlayerContext r1, java.lang.String r2, java.lang.String r3, android.net.Uri r4, android.net.Uri r5, java.lang.String r6, java.lang.String r7, com.google.android.exoplayer2.drm.appledrm.DrmManager r8) {
            r0 = this;
            r0.<init>()
            java.util.Objects.toString(r4)
            r0.playerContext = r1
            r0.storeId = r2
            r0.adamId = r3
            r0.keyServerUri = r4
            r0.keyCertUri = r5
            r0.keyServerProtocolType = r6
            r0.downloadDir = r7
            r1 = -1
            r0.licenseExpiryTimeInMillis = r1
            r0.drmManager = r8
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void addTransferListener(com.google.android.exoplayer2.upstream.TransferListener r1) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() throws java.io.IOException {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public java.util.Map<java.lang.String, java.util.List<java.lang.String>> getResponseHeaders() {
            r0 = this;
            java.util.Map r0 = java.util.Collections.EMPTY_MAP
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public android.net.Uri getUri() {
            r1 = this;
            android.net.Uri r0 = r1.uri
            java.util.Objects.toString(r0)
            android.net.Uri r1 = r1.uri
            return r1
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public boolean isReadingFromNetwork() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public long licenseExpiryTimeInMillis() {
            r2 = this;
            long r0 = r2.licenseExpiryTimeInMillis
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public long open(com.google.android.exoplayer2.upstream.DataSpec r4) throws java.io.IOException {
            r3 = this;
            java.lang.String r0 = r4.key
            if (r0 == 0) goto L2c
            android.net.Uri r1 = r4.uri
            r3.uri = r1
            java.lang.String r1 = "fmtVer:"
            int r0 = r0.lastIndexOf(r1)
            java.lang.String r1 = r4.key
            r2 = 4
            java.lang.String r1 = r1.substring(r2, r0)
            r3.keyFormat = r1
            java.lang.String r4 = r4.key
            int r0 = r0 + 7
            java.lang.String r4 = r4.substring(r0)
            r3.keyFormatVersion = r4
            android.net.Uri r4 = r3.uri
            java.util.Objects.toString(r4)
            r4 = 0
            r3.keyContext = r4
            r3 = 0
            return r3
        L2c:
            java.io.IOException r3 = new java.io.IOException
            java.lang.String r4 = "the dataSpec key is null"
            r3.<init>(r4)
            throw r3
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public int read(byte[] r10, int r11, int r12) throws java.io.IOException {
            r9 = this;
            java.lang.String r0 = r9.storeId
            java.lang.String r1 = r9.adamId
            java.lang.Integer r2 = java.lang.Integer.valueOf(r11)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r12)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1, r2, r3}
            java.lang.String r1 = "read() storeId: %s, adamId: %s, offset: %d, readLength: %d"
            java.lang.String.format(r1, r0)
            android.net.Uri r0 = r9.uri
            if (r0 == 0) goto L83
            byte[] r0 = r9.keyContext
            if (r0 != 0) goto L65
            java.lang.String r0 = r9.adamId
            if (r0 != 0) goto L23
            java.lang.String r0 = r9.storeId
        L23:
            r2 = r0
            com.google.android.exoplayer2.drm.appledrm.DrmManager r1 = r9.drmManager
            android.net.Uri r0 = r9.keyServerUri
            java.lang.String r3 = ""
            if (r0 != 0) goto L2e
            r0 = r3
            goto L32
        L2e:
            java.lang.String r0 = r0.toString()
        L32:
            android.net.Uri r4 = r9.uri
            if (r4 != 0) goto L38
            r4 = r3
            goto L3c
        L38:
            java.lang.String r4 = r4.toString()
        L3c:
            java.lang.String r5 = r9.keyServerProtocolType
            java.lang.String r6 = r9.keyFormatVersion
            android.net.Uri r7 = r9.keyCertUri
            if (r7 != 0) goto L46
        L44:
            r7 = r3
            goto L4b
        L46:
            java.lang.String r3 = r7.toString()
            goto L44
        L4b:
            java.lang.String r8 = r9.downloadDir
            r3 = r0
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r0 = r1.provisionKey(r2, r3, r4, r5, r6, r7, r8)
            java.lang.String r1 = r0.getKey()
            byte[] r1 = r1.getBytes()
            r9.keyContext = r1
            r1 = 0
            r9.readOffset = r1
            long r0 = r0.getExpiryTimeInMillis()
            r9.licenseExpiryTimeInMillis = r0
        L65:
            byte[] r0 = r9.keyContext
            int r1 = r0.length
            int r1 = r1 + (-1)
            int r2 = r9.readOffset
            if (r1 <= r2) goto L81
            int r0 = r0.length
            int r0 = r0 - r2
            int r12 = java.lang.Math.min(r0, r12)
            byte[] r0 = r9.keyContext
            int r1 = r9.readOffset
            java.lang.System.arraycopy(r0, r1, r10, r11, r12)
            int r10 = r9.readOffset
            int r10 = r10 + r12
            r9.readOffset = r10
            goto L82
        L81:
            r12 = -1
        L82:
            return r12
        L83:
            java.io.IOException r9 = new java.io.IOException
            java.lang.String r10 = "the dataSpec uri is null"
            r9.<init>(r10)
            throw r9
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void setPersistentEncryption(boolean r1) {
            r0 = this;
            r0.persistentKey = r1
            return
    }
}
