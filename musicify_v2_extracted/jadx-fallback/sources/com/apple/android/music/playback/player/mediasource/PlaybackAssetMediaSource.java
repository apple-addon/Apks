package com.apple.android.music.playback.player.mediasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
final class PlaybackAssetMediaSource implements com.google.android.exoplayer2.source.MediaSource, com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller, com.apple.android.music.playback.player.mediasource.MediaPeriodPrepareListener {
    private static final java.lang.String TAG = "AssetMediaSource";
    private final com.apple.android.music.playback.player.mediasource.PlaybackAssetRequestManager assetRequestManager;
    private final com.apple.android.music.playback.player.datasource.PlayerDataSourceFactory dataSourceFactory;
    private final com.google.android.exoplayer2.drm.appledrm.DrmManager drmManager;
    private final com.apple.android.music.playback.player.PlaybackEventControl eventControl;
    private final java.lang.String featureName;
    private final com.apple.android.music.playback.player.PlayerMediaItemPositionProvider itemPositionProvider;
    private final com.apple.android.music.playback.model.PlayerMediaItem mediaItem;
    private com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller mediaSourceCaller;
    private com.google.android.exoplayer2.upstream.TransferListener mediaTransferListener;
    private java.io.IOException prepareError;
    private final com.apple.android.music.playback.player.mediasource.MediaSourcePrepareListener prepareListener;
    private com.google.android.exoplayer2.source.MediaSource sourceUpstream;
    private com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller sourceUpstreamCaller;
    private long startPosition;
    private boolean startPositionFetched;

    public PlaybackAssetMediaSource(com.apple.android.music.playback.model.PlayerMediaItem r1, com.apple.android.music.playback.player.datasource.PlayerDataSourceFactory r2, com.apple.android.music.playback.player.mediasource.PlaybackAssetRequestManager r3, com.apple.android.music.playback.player.PlayerMediaItemPositionProvider r4, com.apple.android.music.playback.player.PlaybackEventControl r5, java.lang.String r6, com.apple.android.music.playback.player.mediasource.MediaSourcePrepareListener r7, com.google.android.exoplayer2.drm.appledrm.DrmManager r8) {
            r0 = this;
            r0.<init>()
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r3)
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r5)
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r8)
            r0.mediaItem = r1
            r0.dataSourceFactory = r2
            r0.assetRequestManager = r3
            r0.itemPositionProvider = r4
            r0.eventControl = r5
            r1 = 0
            r0.startPositionFetched = r1
            r0.featureName = r6
            r0.prepareListener = r7
            r1 = 0
            r0.startPosition = r1
            r0.drmManager = r8
            return
    }

    public static /* synthetic */ void a(com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaSource r0, com.apple.android.music.playback.model.PlayerMediaItem r1, long r2) {
            r0.lambda$createPeriod$0(r1, r2)
            return
    }

    private /* synthetic */ void lambda$createPeriod$0(com.apple.android.music.playback.model.PlayerMediaItem r1, long r2) {
            r0 = this;
            r0.startPosition = r2
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void addEventListener(android.os.Handler r1, com.google.android.exoplayer2.source.MediaSourceEventListener r2) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public com.google.android.exoplayer2.source.MediaPeriod createPeriod(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r15, com.google.android.exoplayer2.upstream.Allocator r16, long r17) {
            r14 = this;
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r14.mediaItem
            r0.getPlaybackStoreId()
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r14.mediaItem
            r0.getTitle()
            r0 = r17
            r14.startPosition = r0
            boolean r0 = r14.startPositionFetched
            if (r0 != 0) goto L2b
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r14.mediaItem
            boolean r0 = r0.shouldBookmarkPlayPosition()
            if (r0 == 0) goto L2b
            com.apple.android.music.playback.player.PlayerMediaItemPositionProvider r0 = r14.itemPositionProvider
            if (r0 == 0) goto L2b
            r1 = 1
            r14.startPositionFetched = r1
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r14.mediaItem
            com.apple.android.music.playback.player.mediasource.c r2 = new com.apple.android.music.playback.player.mediasource.c
            r2.<init>(r14)
            r0.provideStartPositionForItem(r1, r2)
        L2b:
            com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod r0 = new com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r14.mediaItem
            com.apple.android.music.playback.player.datasource.PlayerDataSourceFactory r2 = r14.dataSourceFactory
            com.apple.android.music.playback.player.mediasource.PlaybackAssetRequestManager r3 = r14.assetRequestManager
            com.google.android.exoplayer2.upstream.TransferListener r6 = r14.mediaTransferListener
            long r9 = r14.startPosition
            com.apple.android.music.playback.player.PlaybackEventControl r11 = r14.eventControl
            java.lang.String r12 = r14.featureName
            com.google.android.exoplayer2.drm.appledrm.DrmManager r13 = r14.drmManager
            r5 = r14
            r4 = r14
            r7 = r15
            r8 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r11, r12, r13)
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void disable(com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller r1) {
            r0 = this;
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r0.mediaItem
            r1.getPlaybackStoreId()
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r0.mediaItem
            r1.getTitle()
            com.google.android.exoplayer2.source.MediaSource r1 = r0.sourceUpstream
            if (r1 == 0) goto L11
            r1.disable(r0)
        L11:
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void enable(com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller r1) {
            r0 = this;
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r0.mediaItem
            r1.getPlaybackStoreId()
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r0.mediaItem
            r1.getTitle()
            com.google.android.exoplayer2.source.MediaSource r1 = r0.sourceUpstream
            if (r1 == 0) goto L11
            r1.enable(r0)
        L11:
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void maybeThrowSourceInfoRefreshError() throws java.io.IOException {
            r1 = this;
            java.io.IOException r0 = r1.prepareError
            if (r0 != 0) goto Lc
            com.google.android.exoplayer2.source.MediaSource r1 = r1.sourceUpstream
            if (r1 == 0) goto Lb
            r1.maybeThrowSourceInfoRefreshError()
        Lb:
            return
        Lc:
            throw r0
    }

    @Override // com.apple.android.music.playback.player.mediasource.MediaPeriodPrepareListener
    public void onMediaSourceUpstreamCreated(com.google.android.exoplayer2.source.MediaSource r1, com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller r2) {
            r0 = this;
            r0.sourceUpstream = r1
            r0.sourceUpstreamCaller = r2
            return
    }

    @Override // com.apple.android.music.playback.player.mediasource.MediaPeriodPrepareListener
    public void onPeriodPrepared(com.google.android.exoplayer2.source.MediaPeriod r3) {
            r2 = this;
            boolean r0 = r3 instanceof com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod
            if (r0 == 0) goto Lf
            com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod r3 = (com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod) r3
            long r0 = r3.getId()
            com.apple.android.music.playback.player.mediasource.MediaSourcePrepareListener r2 = r2.prepareListener
            r2.onSourcePrepared(r0)
        Lf:
            return
    }

    @Override // com.apple.android.music.playback.player.mediasource.MediaPeriodPrepareListener
    public void onPrepareError(java.io.IOException r1) {
            r0 = this;
            r0.prepareError = r1
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller
    public void onSourceInfoRefreshed(com.google.android.exoplayer2.source.MediaSource r5, com.google.android.exoplayer2.Timeline r6) {
            r4 = this;
            com.apple.android.music.playback.model.PlayerMediaItem r5 = r4.mediaItem
            r5.getPlaybackStoreId()
            com.apple.android.music.playback.model.PlayerMediaItem r5 = r4.mediaItem
            r5.getTitle()
            com.google.android.exoplayer2.source.MediaSource$MediaSourceCaller r5 = r4.mediaSourceCaller
            if (r5 == 0) goto L3c
            com.apple.android.music.playback.model.PlayerMediaItem r5 = r4.mediaItem
            long r0 = com.apple.android.music.playback.util.MetadataUtil.itemDurationUs(r5)
            com.google.android.exoplayer2.Timeline$Window r5 = new com.google.android.exoplayer2.Timeline$Window
            r5.<init>()
            r2 = 0
            com.google.android.exoplayer2.Timeline$Window r5 = r6.getWindow(r2, r5)
            com.apple.android.music.playback.model.PlayerMediaItem r2 = r4.mediaItem
            r2.getPlaybackStoreId()
            com.apple.android.music.playback.model.PlayerMediaItem r2 = r4.mediaItem
            r2.getTitle()
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L37
            long r0 = r5.durationUs
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 == 0) goto L3c
        L37:
            com.google.android.exoplayer2.source.MediaSource$MediaSourceCaller r5 = r4.mediaSourceCaller
            r5.onSourceInfoRefreshed(r4, r6)
        L3c:
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void prepareSource(com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller r8, com.google.android.exoplayer2.upstream.TransferListener r9) {
            r7 = this;
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r7.mediaItem
            r0.getPlaybackStoreId()
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r7.mediaItem
            r0.getTitle()
            r7.mediaSourceCaller = r8
            r7.mediaTransferListener = r9
            com.apple.android.music.playback.model.PlayerMediaItem r9 = r7.mediaItem
            long r1 = com.apple.android.music.playback.util.MetadataUtil.itemDurationUs(r9)
            com.google.android.exoplayer2.source.SinglePeriodTimeline r0 = new com.google.android.exoplayer2.source.SinglePeriodTimeline
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r9 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r3 = 0
            r4 = 1
            r5 = r3
            if (r9 == 0) goto L23
            r3 = r4
        L23:
            r6 = r4
            if (r9 != 0) goto L27
            goto L28
        L27:
            r4 = r5
        L28:
            if (r9 != 0) goto L2b
            r5 = r6
        L2b:
            r0.<init>(r1, r3, r4, r5)
            r8.onSourceInfoRefreshed(r7, r0)
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void releasePeriod(com.google.android.exoplayer2.source.MediaPeriod r2) {
            r1 = this;
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r1.mediaItem
            r0.getPlaybackStoreId()
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r1.mediaItem
            r1.getTitle()
            boolean r1 = r2 instanceof com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod
            if (r1 == 0) goto L13
            com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod r2 = (com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod) r2
            r2.release()
        L13:
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void releaseSource(com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller r3) {
            r2 = this;
            com.apple.android.music.playback.model.PlayerMediaItem r3 = r2.mediaItem
            r3.getPlaybackStoreId()
            com.apple.android.music.playback.model.PlayerMediaItem r3 = r2.mediaItem
            r3.getTitle()
            com.google.android.exoplayer2.drm.appledrm.DrmManager r3 = r2.drmManager
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r2.mediaItem
            java.lang.String r0 = r0.getPlaybackStoreId()
            r3.releaseSource(r0)
            com.google.android.exoplayer2.source.MediaSource r3 = r2.sourceUpstream
            r0 = 0
            if (r3 == 0) goto L21
            com.google.android.exoplayer2.source.MediaSource$MediaSourceCaller r1 = r2.sourceUpstreamCaller
            r3.releaseSource(r1)
            r2.sourceUpstream = r0
        L21:
            r2.mediaSourceCaller = r0
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void removeEventListener(com.google.android.exoplayer2.source.MediaSourceEventListener r1) {
            r0 = this;
            return
    }
}
