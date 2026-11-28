package com.apple.android.music.playback.player.datasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0012\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\"\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u0017H\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/apple/android/music/playback/player/datasource/PlayerHlsLocalDataSource;", "Lcom/google/android/exoplayer2/upstream/DataSource;", "downloadMasterUri", "", "downloadedAssetUri", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "currentUpstreamDataSource", "Lcom/google/android/exoplayer2/upstream/FileDataSource;", "dataSpec", "Lcom/google/android/exoplayer2/upstream/DataSpec;", "open", "", "isReadingFromNetwork", "", "getUri", "Landroid/net/Uri;", "close", "", "addTransferListener", "transferListener", "Lcom/google/android/exoplayer2/upstream/TransferListener;", "read", "", "buffer", "", "offset", "readLength", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlayerHlsLocalDataSource implements com.google.android.exoplayer2.upstream.DataSource {
    public static final com.apple.android.music.playback.player.datasource.PlayerHlsLocalDataSource.Companion Companion = null;
    private static final java.lang.String tag = "ManifestLocal";
    private com.google.android.exoplayer2.upstream.FileDataSource currentUpstreamDataSource;
    private com.google.android.exoplayer2.upstream.DataSpec dataSpec;
    private final java.lang.String downloadMasterUri;
    private final java.lang.String downloadedAssetUri;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/playback/player/datasource/PlayerHlsLocalDataSource$Companion;", "", "<init>", "()V", "tag", "", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            com.apple.android.music.playback.player.datasource.PlayerHlsLocalDataSource$Companion r0 = new com.apple.android.music.playback.player.datasource.PlayerHlsLocalDataSource$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.player.datasource.PlayerHlsLocalDataSource.Companion = r0
            return
    }

    public PlayerHlsLocalDataSource(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.downloadMasterUri = r1
            r0.downloadedAssetUri = r2
            com.google.android.exoplayer2.upstream.FileDataSource r1 = new com.google.android.exoplayer2.upstream.FileDataSource
            r1.<init>()
            r0.currentUpstreamDataSource = r1
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void addTransferListener(com.google.android.exoplayer2.upstream.TransferListener r1) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() {
            r1 = this;
            com.google.android.exoplayer2.upstream.DataSpec r0 = r1.dataSpec
            if (r0 == 0) goto La
            com.google.android.exoplayer2.upstream.FileDataSource r1 = r1.currentUpstreamDataSource
            r1.close()
            return
        La:
            java.io.IOException r1 = new java.io.IOException
            java.lang.String r0 = "DataSpec is null when close"
            r1.<init>(r0)
            throw r1
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public android.net.Uri getUri() {
            r0 = this;
            com.google.android.exoplayer2.upstream.DataSpec r0 = r0.dataSpec
            if (r0 == 0) goto L7
            android.net.Uri r0 = r0.uri
            return r0
        L7:
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public boolean isReadingFromNetwork() {
            r0 = this;
            com.google.android.exoplayer2.upstream.FileDataSource r0 = r0.currentUpstreamDataSource
            boolean r0 = r0.isReadingFromNetwork()
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public long open(com.google.android.exoplayer2.upstream.DataSpec r12) {
            r11 = this;
            if (r12 == 0) goto L47
            android.net.Uri r0 = r12.uri
            java.util.Objects.toString(r0)
            android.net.Uri r0 = r12.uri
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "toString(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.String r1 = r11.downloadMasterUri
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 == 0) goto L1d
            r11.dataSpec = r12
            goto L39
        L1d:
            java.lang.String r0 = r11.downloadedAssetUri
            if (r0 == 0) goto L37
            com.google.android.exoplayer2.upstream.DataSpec r1 = new com.google.android.exoplayer2.upstream.DataSpec
            android.net.Uri r2 = android.net.Uri.parse(r0)
            long r3 = r12.absoluteStreamPosition
            long r5 = r12.position
            long r7 = r12.length
            java.lang.String r9 = r12.key
            int r10 = r12.flags
            r1.<init>(r2, r3, r5, r7, r9, r10)
            r11.dataSpec = r1
            goto L39
        L37:
            r11.dataSpec = r12
        L39:
            com.google.android.exoplayer2.upstream.FileDataSource r12 = new com.google.android.exoplayer2.upstream.FileDataSource
            r12.<init>()
            r11.currentUpstreamDataSource = r12
            com.google.android.exoplayer2.upstream.DataSpec r11 = r11.dataSpec
            long r11 = r12.open(r11)
            return r11
        L47:
            java.io.IOException r11 = new java.io.IOException
            java.lang.String r12 = "DataSpec is null when opening"
            r11.<init>(r12)
            throw r11
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public int read(byte[] r1, int r2, int r3) {
            r0 = this;
            com.google.android.exoplayer2.upstream.FileDataSource r0 = r0.currentUpstreamDataSource
            int r0 = r0.read(r1, r2, r3)
            return r0
    }
}
