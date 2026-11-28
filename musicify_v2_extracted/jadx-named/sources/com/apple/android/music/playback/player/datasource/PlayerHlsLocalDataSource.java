package com.apple.android.music.playback.player.datasource;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.FileDataSource;
import com.google.android.exoplayer2.upstream.TransferListener;
import java.io.IOException;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0012\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\"\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u0017H\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, m26487d2 = {"Lcom/apple/android/music/playback/player/datasource/PlayerHlsLocalDataSource;", "Lcom/google/android/exoplayer2/upstream/DataSource;", "downloadMasterUri", "", "downloadedAssetUri", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "currentUpstreamDataSource", "Lcom/google/android/exoplayer2/upstream/FileDataSource;", "dataSpec", "Lcom/google/android/exoplayer2/upstream/DataSpec;", "open", "", "isReadingFromNetwork", "", "getUri", "Landroid/net/Uri;", "close", "", "addTransferListener", "transferListener", "Lcom/google/android/exoplayer2/upstream/TransferListener;", "read", "", "buffer", "", "offset", "readLength", "Companion", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PlayerHlsLocalDataSource implements DataSource {
    private static final String tag = "ManifestLocal";
    private FileDataSource currentUpstreamDataSource = new FileDataSource();
    private DataSpec dataSpec;
    private final String downloadMasterUri;
    private final String downloadedAssetUri;

    public PlayerHlsLocalDataSource(String str, String str2) {
        this.downloadMasterUri = str;
        this.downloadedAssetUri = str2;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() throws IOException {
        if (this.dataSpec == null) {
            throw new IOException("DataSpec is null when close");
        }
        this.currentUpstreamDataSource.close();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public Uri getUri() {
        DataSpec dataSpec = this.dataSpec;
        if (dataSpec != null) {
            return dataSpec.uri;
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public boolean isReadingFromNetwork() {
        return this.currentUpstreamDataSource.isReadingFromNetwork();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public long open(DataSpec dataSpec) throws IOException {
        String str;
        if (dataSpec == null) {
            throw new IOException("DataSpec is null when opening");
        }
        Objects.toString(dataSpec.uri);
        String string = dataSpec.uri.toString();
        C19981l.m26524f(string, "toString(...)");
        if (C19981l.m26521c(this.downloadMasterUri, string) || (str = this.downloadedAssetUri) == null) {
            this.dataSpec = dataSpec;
        } else {
            this.dataSpec = new DataSpec(Uri.parse(str), dataSpec.absoluteStreamPosition, dataSpec.position, dataSpec.length, dataSpec.key, dataSpec.flags);
        }
        FileDataSource fileDataSource = new FileDataSource();
        this.currentUpstreamDataSource = fileDataSource;
        return fileDataSource.open(this.dataSpec);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public int read(byte[] buffer, int offset, int readLength) {
        return this.currentUpstreamDataSource.read(buffer, offset, readLength);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void addTransferListener(TransferListener transferListener) {
    }
}
