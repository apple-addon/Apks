package com.apple.android.music.playback.player.mediasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ProtectedSampleStream implements com.google.android.exoplayer2.source.SampleStream {
    private static final int TRACK_ID_UNKNOWN = -1;
    private final com.apple.android.music.playback.model.MediaAssetInfo assetInfo;
    private com.google.android.exoplayer2.Format format;
    private final com.google.android.exoplayer2.source.SampleStream source;
    private final int track;

    public ProtectedSampleStream(com.google.android.exoplayer2.source.SampleStream r1, com.apple.android.music.playback.model.MediaAssetInfo r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.source = r1
            r0.assetInfo = r2
            r0.track = r3
            return
    }

    public com.apple.android.music.playback.model.MediaAssetInfo getAssetInfo() {
            r0 = this;
            com.apple.android.music.playback.model.MediaAssetInfo r0 = r0.assetInfo
            return r0
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    public int getTrack() {
            r0 = this;
            int r0 = r0.track
            return r0
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    public boolean isReady() {
            r0 = this;
            com.google.android.exoplayer2.source.SampleStream r0 = r0.source
            boolean r0 = r0.isReady()
            return r0
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    public void maybeThrowError() throws java.io.IOException {
            r0 = this;
            com.google.android.exoplayer2.source.SampleStream r0 = r0.source
            r0.maybeThrowError()
            return
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    public int readData(com.google.android.exoplayer2.FormatHolder r3, com.google.android.exoplayer2.decoder.DecoderInputBuffer r4, boolean r5) {
            r2 = this;
            com.google.android.exoplayer2.source.SampleStream r0 = r2.source
            int r5 = r0.readData(r3, r4, r5)
            com.google.android.exoplayer2.Format r3 = r3.format
            if (r3 == 0) goto Lc
            r2.format = r3
        Lc:
            com.google.android.exoplayer2.Format r3 = r2.format
            if (r3 != 0) goto L11
            goto L82
        L11:
            com.apple.android.music.playback.model.MediaAssetInfo r3 = r2.assetInfo
            int r3 = r3.getProtectionType()
            r0 = 1
            if (r3 == r0) goto L83
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r0 = r4.appCryptoInfo
            r0.protectionType = r3
            r0 = 3
            if (r3 != r0) goto L42
            com.google.android.exoplayer2.Format r3 = r2.format
            java.lang.String r3 = r3.f52480id
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r3 = r3.intValue()
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r0 = r4.appCryptoInfo
            com.apple.android.music.playback.model.MediaAssetInfo r1 = r2.assetInfo
            byte[] r1 = r1.getSinf1(r3)
            r0.data1 = r1
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r4 = r4.appCryptoInfo
            com.apple.android.music.playback.model.MediaAssetInfo r2 = r2.assetInfo
            byte[] r2 = r2.getSinf2(r3)
            r4.data2 = r2
            return r5
        L42:
            r0 = 2
            r1 = 0
            if (r3 != r0) goto L63
            com.google.android.exoplayer2.Format r3 = r2.format
            java.lang.String r3 = r3.f52480id
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r3 = r3.intValue()
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r0 = r4.appCryptoInfo
            com.apple.android.music.playback.model.MediaAssetInfo r2 = r2.assetInfo
            byte[] r2 = r2.getDpInfo(r3)
            r0.data1 = r2
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r2 = r4.appCryptoInfo
            byte[] r3 = new byte[r1]
            r2.data2 = r3
            return r5
        L63:
            r0 = 6
            if (r3 != r0) goto L82
            com.google.android.exoplayer2.Format r3 = r2.format
            java.lang.String r3 = r3.f52480id
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r3 = r3.intValue()
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r0 = r4.appCryptoInfo
            com.apple.android.music.playback.model.MediaAssetInfo r2 = r2.assetInfo
            byte[] r2 = r2.getSinf1(r3)
            r0.data1 = r2
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r2 = r4.appCryptoInfo
            byte[] r3 = new byte[r1]
            r2.data2 = r3
        L82:
            return r5
        L83:
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r2 = r4.appCryptoInfo
            r2.reset()
            return r5
    }

    @Override // com.google.android.exoplayer2.source.SampleStream
    public int skipData(long r1) {
            r0 = this;
            com.google.android.exoplayer2.source.SampleStream r0 = r0.source
            int r0 = r0.skipData(r1)
            return r0
    }
}
