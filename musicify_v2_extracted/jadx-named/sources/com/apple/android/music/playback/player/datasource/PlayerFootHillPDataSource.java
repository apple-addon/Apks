package com.apple.android.music.playback.player.datasource;

import android.net.Uri;
import com.apple.android.music.playback.player.MediaPlayerContext;
import com.google.android.exoplayer2.drm.appledrm.DrmManager;
import com.google.android.exoplayer2.drm.appledrm.LicenseKeyData;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.TransferListener;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlayerFootHillPDataSource implements DataSource {
    private static final String FORMAT_KEY = "fmt:";
    private static final String FORMAT_VERSION_KEY = "fmtVer:";
    private static final String TAG = "PlayerFootHillPDataSource";
    private final String adamId;
    private final String downloadDir;
    private final DrmManager drmManager;
    private final Uri keyCertUri;
    private byte[] keyContext;
    private String keyFormat;
    private String keyFormatVersion;
    private final String keyServerProtocolType;
    private final Uri keyServerUri;
    private long licenseExpiryTimeInMillis;
    private boolean persistentKey;
    private final MediaPlayerContext playerContext;
    private int readOffset;
    private final String storeId;
    private Uri uri;

    public PlayerFootHillPDataSource(MediaPlayerContext mediaPlayerContext, String str, String str2, Uri uri, Uri uri2, String str3, String str4, DrmManager drmManager) {
        Objects.toString(uri);
        this.playerContext = mediaPlayerContext;
        this.storeId = str;
        this.adamId = str2;
        this.keyServerUri = uri;
        this.keyCertUri = uri2;
        this.keyServerProtocolType = str3;
        this.downloadDir = str4;
        this.licenseExpiryTimeInMillis = -1L;
        this.drmManager = drmManager;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public Map<String, List<String>> getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public Uri getUri() {
        Objects.toString(this.uri);
        return this.uri;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public boolean isReadingFromNetwork() {
        return true;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public long licenseExpiryTimeInMillis() {
        return this.licenseExpiryTimeInMillis;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public long open(DataSpec dataSpec) throws IOException {
        String str = dataSpec.key;
        if (str == null) {
            throw new IOException("the dataSpec key is null");
        }
        this.uri = dataSpec.uri;
        int iLastIndexOf = str.lastIndexOf(FORMAT_VERSION_KEY);
        this.keyFormat = dataSpec.key.substring(4, iLastIndexOf);
        this.keyFormatVersion = dataSpec.key.substring(iLastIndexOf + 7);
        Objects.toString(this.uri);
        this.keyContext = null;
        return 0L;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        String.format("read() storeId: %s, adamId: %s, offset: %d, readLength: %d", this.storeId, this.adamId, Integer.valueOf(i10), Integer.valueOf(i11));
        if (this.uri == null) {
            throw new IOException("the dataSpec uri is null");
        }
        if (this.keyContext == null) {
            String str = this.adamId;
            if (str == null) {
                str = this.storeId;
            }
            String str2 = str;
            DrmManager drmManager = this.drmManager;
            Uri uri = this.keyServerUri;
            String string = uri == null ? "" : uri.toString();
            Uri uri2 = this.uri;
            String string2 = uri2 == null ? "" : uri2.toString();
            String str3 = this.keyServerProtocolType;
            String str4 = this.keyFormatVersion;
            Uri uri3 = this.keyCertUri;
            LicenseKeyData licenseKeyDataProvisionKey = drmManager.provisionKey(str2, string, string2, str3, str4, uri3 != null ? uri3.toString() : "", this.downloadDir);
            this.keyContext = licenseKeyDataProvisionKey.getKey().getBytes();
            this.readOffset = 0;
            this.licenseExpiryTimeInMillis = licenseKeyDataProvisionKey.getExpiryTimeInMillis();
        }
        byte[] bArr2 = this.keyContext;
        int length = bArr2.length - 1;
        int i12 = this.readOffset;
        if (length <= i12) {
            return -1;
        }
        int iMin = Math.min(bArr2.length - i12, i11);
        System.arraycopy(this.keyContext, this.readOffset, bArr, i10, iMin);
        this.readOffset += iMin;
        return iMin;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void setPersistentEncryption(boolean z10) {
        this.persistentKey = z10;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() throws IOException {
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void addTransferListener(TransferListener transferListener) {
    }
}
