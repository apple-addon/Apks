package com.apple.android.music.playback.player.mediasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
final class PlaybackAssetMediaPeriod implements com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.MediaPeriod.Callback {
    private static final java.lang.String TAG = "AssetMediaPeriod";
    private final com.google.android.exoplayer2.upstream.Allocator allocator;
    private com.apple.android.music.playback.model.MediaAssetInfo assetInfo;
    private final com.apple.android.music.playback.player.mediasource.PlaybackAssetRequestManager assetRequestManager;
    private boolean cachePeriod;
    private long createTimeMs;
    private final com.apple.android.music.playback.player.datasource.PlayerDataSourceFactory dataSourceFactory;
    private long downloadAssetRequestMs;
    private final com.google.android.exoplayer2.drm.appledrm.DrmManager drmManager;
    private final com.apple.android.music.playback.player.PlaybackEventControl eventControl;
    private final java.lang.String featureName;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final com.google.android.exoplayer2.source.MediaSource.MediaPeriodId f45751id;
    private final com.apple.android.music.playback.player.mediasource.MediaPeriodPrepareListener listener;
    private final com.apple.android.music.playback.model.PlayerMediaItem mediaItem;
    private com.google.android.exoplayer2.source.MediaPeriod.Callback mediaPeriodCallback;
    private com.google.android.exoplayer2.source.MediaSource mediaSourceUpstream;
    private com.google.android.exoplayer2.source.MediaPeriod periodUpstream;
    private java.io.IOException prepareError;
    private long preparePositionUs;
    private boolean readingFromNetwork;
    private boolean selectTracksCalled;
    private final com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller sourceCaller;
    private final long startPosition;
    private final com.google.android.exoplayer2.upstream.TransferListener transferListener;



    /* JADX INFO: renamed from: com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod$3, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$apple$android$music$playback$model$MediaAssetInfo$MediaAssetInfoType = null;

        static {
                com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType[] r0 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod.AnonymousClass3.$SwitchMap$com$apple$android$music$playback$model$MediaAssetInfo$MediaAssetInfoType = r0
                com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r1 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.DOWNLOADED     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod.AnonymousClass3.$SwitchMap$com$apple$android$music$playback$model$MediaAssetInfo$MediaAssetInfoType     // Catch: java.lang.NoSuchFieldError -> L1d
                com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r1 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.CACHED     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod.AnonymousClass3.$SwitchMap$com$apple$android$music$playback$model$MediaAssetInfo$MediaAssetInfoType     // Catch: java.lang.NoSuchFieldError -> L28
                com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r1 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.PROGRESSIVE_DOWNLOAD     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod.AnonymousClass3.$SwitchMap$com$apple$android$music$playback$model$MediaAssetInfo$MediaAssetInfoType     // Catch: java.lang.NoSuchFieldError -> L33
                com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r1 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.PROGRESSIVE_DOWNLOAD_WITH_MINISINF     // Catch: java.lang.NoSuchFieldError -> L33
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                int[] r0 = com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod.AnonymousClass3.$SwitchMap$com$apple$android$music$playback$model$MediaAssetInfo$MediaAssetInfoType     // Catch: java.lang.NoSuchFieldError -> L3e
                com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r1 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.CACHE_WITH_MINISINF     // Catch: java.lang.NoSuchFieldError -> L3e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3e
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3e
            L3e:
                int[] r0 = com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod.AnonymousClass3.$SwitchMap$com$apple$android$music$playback$model$MediaAssetInfo$MediaAssetInfoType     // Catch: java.lang.NoSuchFieldError -> L49
                com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r1 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.HLS_FAST_PATH     // Catch: java.lang.NoSuchFieldError -> L49
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L49
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L49
            L49:
                int[] r0 = com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod.AnonymousClass3.$SwitchMap$com$apple$android$music$playback$model$MediaAssetInfo$MediaAssetInfoType     // Catch: java.lang.NoSuchFieldError -> L54
                com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r1 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.HLS_SUBPLAYBACK_DISPATCH     // Catch: java.lang.NoSuchFieldError -> L54
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L54
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L54
            L54:
                int[] r0 = com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod.AnonymousClass3.$SwitchMap$com$apple$android$music$playback$model$MediaAssetInfo$MediaAssetInfoType     // Catch: java.lang.NoSuchFieldError -> L60
                com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r1 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.UNKNOWN     // Catch: java.lang.NoSuchFieldError -> L60
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L60
                r2 = 8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L60
            L60:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class AssetRequestCallbackImpl implements com.apple.android.music.playback.player.mediasource.AssetRequestCallback {
        java.lang.ref.WeakReference<com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod> playbackAssetMediaPeriodRef;
        final /* synthetic */ com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod this$0;

        public AssetRequestCallbackImpl(com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod r1, com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference
                r1.<init>(r2)
                r0.playbackAssetMediaPeriodRef = r1
                return
        }

        private int getAssetType(com.apple.android.music.playback.model.PlayerMediaItem r1) {
                r0 = this;
                int r0 = r1.getPlaybackEndpointType()
                r1 = 1
                if (r0 == r1) goto Lf
                r1 = 2
                if (r0 == r1) goto Lf
                r1 = 3
                if (r0 == r1) goto Lf
                r0 = 0
                return r0
            Lf:
                return r1
        }

        private int getStreamSource(com.apple.android.music.playback.model.MediaAssetInfo r1) {
                r0 = this;
                com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r0 = r1.getType()
                int[] r1 = com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod.AnonymousClass3.$SwitchMap$com$apple$android$music$playback$model$MediaAssetInfo$MediaAssetInfoType
                int r0 = r0.ordinal()
                r0 = r1[r0]
                switch(r0) {
                    case 1: goto L1e;
                    case 2: goto L1c;
                    case 3: goto L1a;
                    case 4: goto L18;
                    case 5: goto L16;
                    case 6: goto L14;
                    case 7: goto L11;
                    default: goto Lf;
                }
            Lf:
                r0 = 0
                return r0
            L11:
                r0 = 8
                return r0
            L14:
                r0 = 7
                return r0
            L16:
                r0 = 6
                return r0
            L18:
                r0 = 5
                return r0
            L1a:
                r0 = 3
                return r0
            L1c:
                r0 = 2
                return r0
            L1e:
                r0 = 1
                return r0
        }

        @Override // com.apple.android.music.playback.player.mediasource.AssetRequestCallback
        public void onAssetRequestCancelled(com.apple.android.music.playback.model.PlayerMediaItem r1) {
                r0 = this;
                return
        }

        @Override // com.apple.android.music.playback.player.mediasource.AssetRequestCallback
        public void onAssetRequestComplete(com.apple.android.music.playback.model.PlayerMediaItem r14, com.apple.android.music.playback.model.MediaAssetInfo r15) {
                r13 = this;
                com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod r14 = r13.this$0
                com.google.android.exoplayer2.source.MediaPeriod$Callback r14 = com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod.h(r14)
                if (r14 != 0) goto L9
                goto L13
            L9:
                java.lang.ref.WeakReference<com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod> r14 = r13.playbackAssetMediaPeriodRef
                java.lang.Object r14 = r14.get()
                com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod r14 = (com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod) r14
                if (r14 != 0) goto L14
            L13:
                return
            L14:
                boolean r0 = com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod.b(r14)
                if (r0 != 0) goto L3e
                com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod r0 = r13.this$0
                com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod.f(r14)
                long r3 = com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod.j(r0, r1)
                int r5 = r13.getStreamSource(r15)
                com.apple.android.music.playback.player.PlaybackEventControl r2 = com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod.e(r14)
                java.lang.String r6 = r15.getFlavor()
                java.lang.String r7 = r15.getDownloadUrl()
                r2.onAssetProperties(r3, r5, r6, r7)
                com.apple.android.music.playback.player.PlaybackEventControl r0 = com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod.e(r14)
                r0.onAssetRequestCompleted(r3)
            L3e:
                java.lang.String r0 = r15.getDownloadUrl()
                android.net.Uri r2 = android.net.Uri.parse(r0)
                if (r2 == 0) goto L50
                boolean r0 = com.apple.android.music.playback.util.PlaybackUtil.isFileUri(r2)
                if (r0 == 0) goto L50
                r0 = 1
                goto L51
            L50:
                r0 = 0
            L51:
                java.util.Objects.toString(r2)
                if (r0 != 0) goto L7d
                com.apple.android.music.playback.model.PlayerMediaItem r0 = com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod.g(r14)
                int r3 = r13.getAssetType(r0)
                com.apple.android.music.playback.player.PlaybackEventControl r1 = com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod.e(r14)
                java.lang.String r4 = r15.getFlavor()
                long r5 = r15.getFileSize()
                com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod r0 = r13.this$0
                long r7 = com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod.c(r0)
                com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod r13 = r13.this$0
                long r9 = com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod.d(r13)
                long r11 = android.os.SystemClock.elapsedRealtime()
                r1.onDownloadAssetProperties(r2, r3, r4, r5, r7, r9, r11)
            L7d:
                com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod.i(r14, r15)
                return
        }

        @Override // com.apple.android.music.playback.player.mediasource.AssetRequestCallback
        public void onAssetRequestError(com.apple.android.music.playback.model.PlayerMediaItem r1, java.io.IOException r2) {
                r0 = this;
                java.lang.ref.WeakReference<com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod> r0 = r0.playbackAssetMediaPeriodRef
                java.lang.Object r0 = r0.get()
                com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod r0 = (com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod) r0
                if (r0 != 0) goto Lb
                return
            Lb:
                com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod.k(r0, r2)
                return
        }
    }

    public PlaybackAssetMediaPeriod(com.apple.android.music.playback.model.PlayerMediaItem r1, com.apple.android.music.playback.player.datasource.PlayerDataSourceFactory r2, com.apple.android.music.playback.player.mediasource.PlaybackAssetRequestManager r3, com.apple.android.music.playback.player.mediasource.MediaPeriodPrepareListener r4, com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller r5, com.google.android.exoplayer2.upstream.TransferListener r6, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r7, com.google.android.exoplayer2.upstream.Allocator r8, long r9, com.apple.android.music.playback.player.PlaybackEventControl r11, java.lang.String r12, com.google.android.exoplayer2.drm.appledrm.DrmManager r13) {
            r0 = this;
            r0.<init>()
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r3)
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r4)
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r5)
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r11)
            r0.mediaItem = r1
            r0.dataSourceFactory = r2
            r0.assetRequestManager = r3
            r0.listener = r4
            r0.transferListener = r6
            r0.sourceCaller = r5
            r0.startPosition = r9
            r0.f45751id = r7
            r0.allocator = r8
            r0.eventControl = r11
            r0.featureName = r12
            r0.drmManager = r13
            return
    }

    public static /* synthetic */ void a(com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod r0, boolean r1, com.google.android.exoplayer2.source.MediaSource r2, com.google.android.exoplayer2.Timeline r3) {
            r0.lambda$createPeriodUpstream$0(r1, r2, r3)
            return
    }

    public static /* bridge */ /* synthetic */ boolean b(com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod r0) {
            boolean r0 = r0.cachePeriod
            return r0
    }

    public static /* bridge */ /* synthetic */ long c(com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod r2) {
            long r0 = r2.createTimeMs
            return r0
    }

    private void createPeriodUpstream(com.apple.android.music.playback.model.MediaAssetInfo r26) {
            r25 = this;
            r0 = r25
            r1 = r26
            r0.assetInfo = r1
            java.lang.String r2 = r1.getDownloadUrl()
            if (r2 != 0) goto L1c
            java.io.IOException r1 = new java.io.IOException
            java.lang.NullPointerException r2 = new java.lang.NullPointerException
            java.lang.String r3 = "Asset download url is null"
            r2.<init>(r3)
            r1.<init>(r2)
            r0.setPrepareError(r1)
            return
        L1c:
            java.lang.String r2 = r1.getDownloadUrl()
            android.net.Uri r3 = android.net.Uri.parse(r2)
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r4 = r1.getType()
            r5 = 0
            r6 = 1
            if (r3 == 0) goto L34
            boolean r7 = com.apple.android.music.playback.util.PlaybackUtil.isFileUri(r3)
            if (r7 == 0) goto L34
            r7 = r6
            goto L35
        L34:
            r7 = r5
        L35:
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r8 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.HLS_FAST_PATH
            if (r4 == r8) goto L49
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r8 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.HLS_SUBPLAYBACK_DISPATCH
            if (r4 == r8) goto L49
            java.lang.String r4 = r1.getFlavor()
            java.lang.String r8 = "HLS"
            boolean r4 = java.util.Objects.equals(r4, r8)
            if (r4 == 0) goto L4a
        L49:
            r5 = r6
        L4a:
            r4 = 3
            r8 = 0
            if (r5 == 0) goto Lec
            long r9 = r1.getAdamId()
            java.lang.String r17 = java.lang.String.valueOf(r9)
            long r9 = r1.getStoreId()
            java.lang.String r15 = java.lang.String.valueOf(r9)
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r9 = r1.getType()
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r10 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.DOWNLOADED
            if (r9 == r10) goto L8f
            com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData r11 = new com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData
            int r14 = r1.getEndpointType()
            r12 = r15
            java.lang.String r15 = r1.getDownloadUrl()
            java.lang.String r16 = r1.getKeyServerProtocolType()
            r13 = r17
            java.lang.String r17 = r1.getKeyServerUrl()
            java.lang.String r18 = r1.getKeyCertUrl()
            r11.<init>(r12, r13, r14, r15, r16, r17, r18)
            r11.toString()
            com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Companion r9 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.Companion
            long r14 = r1.getStoreId()
            r9.setHlsAssetData(r14, r11)
            goto L92
        L8f:
            r12 = r15
            r13 = r17
        L92:
            com.google.android.exoplayer2.source.hls.HlsMediaSource$Factory r9 = new com.google.android.exoplayer2.source.hls.HlsMediaSource$Factory
            com.apple.android.music.playback.player.datasource.PlayerHlsDataSourceFactory r11 = new com.apple.android.music.playback.player.datasource.PlayerHlsDataSourceFactory
            com.apple.android.music.playback.player.datasource.PlayerDataSourceFactory r10 = r0.dataSourceFactory
            java.lang.String r10 = r10.getUserAgent()
            com.apple.android.music.playback.player.datasource.PlayerDataSourceFactory r14 = r0.dataSourceFactory
            com.apple.android.music.playback.player.MediaPlayerContext r14 = r14.getPlayerContext()
            com.apple.android.music.playback.player.datasource.PlayerDataSourceFactory r15 = r0.dataSourceFactory
            com.google.android.exoplayer2.upstream.TransferListener r15 = r15.getTransferListener()
            java.lang.String r16 = r1.getKeyServerUrl()
            android.net.Uri r18 = android.net.Uri.parse(r16)
            java.lang.String r16 = r1.getKeyCertUrl()
            android.net.Uri r19 = android.net.Uri.parse(r16)
            java.lang.String r20 = r1.getKeyServerProtocolType()
            java.lang.String r21 = r1.getAssetDownloadName()
            if (r7 == 0) goto Lc5
            r22 = r2
            goto Lc7
        Lc5:
            r22 = r8
        Lc7:
            r23 = 1
            com.google.android.exoplayer2.drm.appledrm.DrmManager r1 = r0.drmManager
            r16 = r12
            r24 = r1
            r17 = r13
            r13 = r14
            r14 = r15
            r15 = r12
            r12 = r10
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r9.<init>(r11)
            com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParserFactory r1 = new com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParserFactory
            r1.<init>(r6)
            r9.setPlaylistParserFactory(r1)
            com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod$1 r1 = new com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod$1
            r1.<init>(r0, r4)
            r9.setLoadErrorHandlingPolicy(r1)
            goto L12e
        Lec:
            com.apple.android.music.playback.model.PlayerMediaItem r2 = r0.mediaItem
            boolean r2 = r2.isCacheable()
            if (r2 == 0) goto Lfc
            if (r7 != 0) goto Lfc
            com.apple.android.music.playback.player.cache.MediaAssetCacheManager$Companion r2 = com.apple.android.music.playback.player.cache.MediaAssetCacheManager.Companion
            java.lang.String r8 = r2.addAssetInfo(r1)
        Lfc:
            r0.readingFromNetwork = r6
            com.apple.android.music.playback.player.datasource.PlayerDataSourceFactory r2 = r0.dataSourceFactory
            java.lang.String r7 = r1.getDownloadUrl()
            java.lang.String r1 = r1.getDownloadKey()
            r2.addDownloadKeyCookie(r7, r1)
            com.google.android.exoplayer2.extractor.DefaultExtractorsFactory r1 = new com.google.android.exoplayer2.extractor.DefaultExtractorsFactory
            r1.<init>()
            com.google.android.exoplayer2.extractor.DefaultExtractorsFactory r1 = r1.setMp3ExtractorFlags(r6)
            com.google.android.exoplayer2.source.ProgressiveMediaSource$Factory r2 = new com.google.android.exoplayer2.source.ProgressiveMediaSource$Factory
            com.apple.android.music.playback.player.datasource.PlayerDataSourceFactory r6 = r0.dataSourceFactory
            r2.<init>(r6, r1)
            com.google.android.exoplayer2.source.ProgressiveMediaSource$Factory r1 = r2.setCustomCacheKey(r8)
            com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod$2 r2 = new com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod$2
            r2.<init>(r0, r4)
            com.google.android.exoplayer2.source.ProgressiveMediaSource$Factory r1 = r1.setLoadErrorHandlingPolicy(r2)
            r2 = 1048576(0x100000, float:1.469368E-39)
            com.google.android.exoplayer2.source.ProgressiveMediaSource$Factory r9 = r1.setContinueLoadingCheckIntervalBytes(r2)
        L12e:
            com.google.android.exoplayer2.source.MediaSource r1 = r9.createMediaSource(r3)
            r0.mediaSourceUpstream = r1
            com.apple.android.music.playback.player.mediasource.b r2 = new com.apple.android.music.playback.player.mediasource.b
            r2.<init>(r0, r5)
            com.google.android.exoplayer2.upstream.TransferListener r3 = r0.transferListener
            r1.prepareSource(r2, r3)
            com.google.android.exoplayer2.source.MediaSource r1 = r0.mediaSourceUpstream
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r3 = r0.f45751id
            com.google.android.exoplayer2.upstream.Allocator r4 = r0.allocator
            long r6 = r0.startPosition
            com.google.android.exoplayer2.source.MediaPeriod r1 = r1.createPeriod(r3, r4, r6)
            r0.periodUpstream = r1
            com.apple.android.music.playback.player.mediasource.MediaPeriodPrepareListener r1 = r0.listener
            com.google.android.exoplayer2.source.MediaSource r3 = r0.mediaSourceUpstream
            r1.onMediaSourceUpstreamCreated(r3, r2)
            if (r5 != 0) goto L158
            r0.preparePeriod()
        L158:
            return
    }

    public static /* bridge */ /* synthetic */ long d(com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod r2) {
            long r0 = r2.downloadAssetRequestMs
            return r0
    }

    public static /* bridge */ /* synthetic */ com.apple.android.music.playback.player.PlaybackEventControl e(com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod r0) {
            com.apple.android.music.playback.player.PlaybackEventControl r0 = r0.eventControl
            return r0
    }

    public static /* bridge */ /* synthetic */ com.google.android.exoplayer2.source.MediaSource.MediaPeriodId f(com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod r0) {
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = r0.f45751id
            return r0
    }

    public static /* bridge */ /* synthetic */ com.apple.android.music.playback.model.PlayerMediaItem g(com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod r0) {
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r0.mediaItem
            return r0
    }

    private long getPeriodUid(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r1) {
            r0 = this;
            java.lang.Object r0 = r1.periodUid     // Catch: java.lang.Exception -> L9
            java.lang.Long r0 = (java.lang.Long) r0     // Catch: java.lang.Exception -> L9
            long r0 = r0.longValue()     // Catch: java.lang.Exception -> L9
            return r0
        L9:
            r0 = move-exception
            r0.toString()
            r0 = -1
            return r0
    }

    private java.lang.String getSourceType() {
            r1 = this;
            int[] r0 = com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod.AnonymousClass3.$SwitchMap$com$apple$android$music$playback$model$MediaAssetInfo$MediaAssetInfoType
            com.apple.android.music.playback.model.MediaAssetInfo r1 = r1.assetInfo
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r1 = r1.getType()
            int r1 = r1.ordinal()
            r1 = r0[r1]
            switch(r1) {
                case 1: goto L23;
                case 2: goto L20;
                case 3: goto L1d;
                case 4: goto L1a;
                case 5: goto L17;
                case 6: goto L14;
                case 7: goto L14;
                default: goto L11;
            }
        L11:
            java.lang.String r1 = "unknown"
            return r1
        L14:
            java.lang.String r1 = "hls-progressive-download"
            return r1
        L17:
            java.lang.String r1 = "cached-mini-sinf"
            return r1
        L1a:
            java.lang.String r1 = "progressive-download-mini-sinf"
            return r1
        L1d:
            java.lang.String r1 = "progressive-download"
            return r1
        L20:
            java.lang.String r1 = "cached"
            return r1
        L23:
            java.lang.String r1 = "downloaded"
            return r1
    }

    public static /* bridge */ /* synthetic */ com.google.android.exoplayer2.source.MediaPeriod.Callback h(com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod r0) {
            com.google.android.exoplayer2.source.MediaPeriod$Callback r0 = r0.mediaPeriodCallback
            return r0
    }

    public static /* bridge */ /* synthetic */ void i(com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod r0, com.apple.android.music.playback.model.MediaAssetInfo r1) {
            r0.createPeriodUpstream(r1)
            return
    }

    private static boolean isValidStartPosition(long r4, long r6) {
            r0 = -1
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            r2 = 0
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r0 >= 0) goto Lf
            return r1
        Lf:
            r2 = 1200000(0x124f80, double:5.92879E-318)
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            r2 = 1
            if (r0 >= 0) goto L20
            long r4 = r4 - r6
            r6 = 10000(0x2710, double:4.9407E-320)
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 <= 0) goto L1f
            return r2
        L1f:
            return r1
        L20:
            long r4 = r4 - r6
            r6 = 60000(0xea60, double:2.9644E-319)
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 <= 0) goto L29
            return r2
        L29:
            return r1
    }

    public static /* bridge */ /* synthetic */ long j(com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod r0, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r1) {
            long r0 = r0.getPeriodUid(r1)
            return r0
    }

    public static /* bridge */ /* synthetic */ void k(com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod r0, java.io.IOException r1) {
            r0.setPrepareError(r1)
            return
    }

    private /* synthetic */ void lambda$createPeriodUpstream$0(boolean r2, com.google.android.exoplayer2.source.MediaSource r3, com.google.android.exoplayer2.Timeline r4) {
            r1 = this;
            java.util.Objects.toString(r3)
            boolean r0 = r1.cachePeriod
            if (r0 != 0) goto L11
            com.google.android.exoplayer2.source.MediaSource$MediaSourceCaller r0 = r1.sourceCaller
            r0.onSourceInfoRefreshed(r3, r4)
            if (r2 == 0) goto L11
            r1.preparePeriod()
        L11:
            return
    }

    private void prepareInternal(com.google.android.exoplayer2.source.MediaPeriod.Callback r8, long r9) {
            r7 = this;
            r7.mediaPeriodCallback = r8
            r7.preparePositionUs = r9
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r8 = r7.f45751id
            long r1 = r7.getPeriodUid(r8)
            boolean r8 = r7.cachePeriod
            if (r8 != 0) goto L1e
            com.apple.android.music.playback.player.PlaybackEventControl r0 = r7.eventControl
            com.apple.android.music.playback.model.PlayerMediaItem r3 = r7.mediaItem
            long r4 = r7.createTimeMs
            java.lang.String r6 = r7.featureName
            r0.onPeriodCreated(r1, r3, r4, r6)
            com.apple.android.music.playback.player.PlaybackEventControl r8 = r7.eventControl
            r8.onAssetRequested(r1)
        L1e:
            long r8 = android.os.SystemClock.elapsedRealtime()
            r7.downloadAssetRequestMs = r8
            r3 = r1
            com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod$AssetRequestCallbackImpl r2 = new com.apple.android.music.playback.player.mediasource.PlaybackAssetMediaPeriod$AssetRequestCallbackImpl
            r2.<init>(r7, r7)
            com.apple.android.music.playback.player.mediasource.PlaybackAssetRequestManager r0 = r7.assetRequestManager
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r7.mediaItem
            boolean r5 = r7.cachePeriod
            r0.requestAsset(r1, r2, r3, r5)
            return
    }

    private void preparePeriod() {
            r3 = this;
            com.google.android.exoplayer2.source.MediaPeriod$Callback r0 = r3.mediaPeriodCallback
            if (r0 != 0) goto L5
            return
        L5:
            com.google.android.exoplayer2.source.MediaPeriod r0 = r3.periodUpstream
            if (r0 != 0) goto La
            return
        La:
            long r1 = r3.preparePositionUs
            r0.prepare(r3, r1)
            return
    }

    private void setPrepareError(java.io.IOException r1) {
            r0 = this;
            r0.prepareError = r1
            com.apple.android.music.playback.player.mediasource.MediaPeriodPrepareListener r0 = r0.listener
            r0.onPrepareError(r1)
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public boolean continueLoadNext() {
            r0 = this;
            com.google.android.exoplayer2.source.MediaPeriod r0 = r0.periodUpstream
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            boolean r0 = r0 instanceof com.google.android.exoplayer2.source.hls.HlsMediaPeriod
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean continueLoading(long r1) {
            r0 = this;
            com.google.android.exoplayer2.source.MediaPeriod r0 = r0.periodUpstream
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            boolean r0 = r0.continueLoading(r1)
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void discardBuffer(long r1, boolean r3) {
            r0 = this;
            com.google.android.exoplayer2.source.MediaPeriod r0 = r0.periodUpstream
            if (r0 == 0) goto L7
            r0.discardBuffer(r1, r3)
        L7:
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long getAdjustedSeekPositionUs(long r1, com.google.android.exoplayer2.SeekParameters r3) {
            r0 = this;
            com.google.android.exoplayer2.source.MediaPeriod r0 = r0.periodUpstream
            if (r0 != 0) goto L7
            r0 = 0
            return r0
        L7:
            long r0 = r0.getAdjustedSeekPositionUs(r1, r3)
            return r0
    }

    public android.os.Bundle getAssetInfo() {
            r3 = this;
            com.apple.android.music.playback.model.MediaAssetInfo r0 = r3.assetInfo
            if (r0 == 0) goto L3c
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            com.apple.android.music.playback.model.MediaAssetInfo r1 = r3.assetInfo
            long r1 = r1.getAdamId()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r2 = "id"
            r0.putString(r2, r1)
            com.apple.android.music.playback.model.MediaAssetInfo r1 = r3.assetInfo
            java.lang.String r1 = r1.getDownloadUrl()
            java.lang.String r2 = "url"
            r0.putString(r2, r1)
            java.lang.String r1 = "source"
            java.lang.String r2 = r3.getSourceType()
            r0.putString(r1, r2)
            com.apple.android.music.playback.model.MediaAssetInfo r3 = r3.assetInfo
            long r1 = r3.getFileSize()
            java.lang.String r3 = java.lang.String.valueOf(r1)
            java.lang.String r1 = "size"
            r0.putString(r1, r3)
            return r0
        L3c:
            r3 = 0
            return r3
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getBufferedPositionUs() {
            r2 = this;
            com.google.android.exoplayer2.source.MediaPeriod r2 = r2.periodUpstream
            if (r2 != 0) goto L7
            r0 = 0
            return r0
        L7:
            long r0 = r2.getBufferedPositionUs()
            return r0
    }

    public long getId() {
            r2 = this;
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r0 = r2.f45751id
            long r0 = r2.getPeriodUid(r0)
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getNextLoadPositionUs() {
            r2 = this;
            com.google.android.exoplayer2.source.MediaPeriod r2 = r2.periodUpstream
            if (r2 != 0) goto L7
            r0 = 0
            return r0
        L7:
            long r0 = r2.getNextLoadPositionUs()
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public com.google.android.exoplayer2.source.TrackGroupArray getTrackGroups() {
            r0 = this;
            com.google.android.exoplayer2.source.MediaPeriod r0 = r0.periodUpstream
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            com.google.android.exoplayer2.source.TrackGroupArray r0 = r0.getTrackGroups()
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean isLoading() {
            r0 = this;
            com.google.android.exoplayer2.source.MediaPeriod r0 = r0.periodUpstream
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            boolean r0 = r0.isLoading()
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public boolean isReadingFromNetwork() {
            r3 = this;
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r3.mediaItem
            boolean r0 = r0.isCacheable()
            r1 = 1
            if (r0 != 0) goto La
            return r1
        La:
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r3.mediaItem
            java.lang.String r0 = r0.getAssetUrl()
            r2 = 0
            if (r0 == 0) goto L24
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r3.mediaItem
            java.lang.String r0 = r0.getAssetUrl()
            android.net.Uri r0 = android.net.Uri.parse(r0)
            boolean r0 = com.apple.android.music.playback.util.PlaybackUtil.isReadableFile(r0)
            if (r0 == 0) goto L24
            return r2
        L24:
            com.google.android.exoplayer2.source.MediaPeriod r0 = r3.periodUpstream
            if (r0 != 0) goto L29
            return r2
        L29:
            boolean r3 = r3.readingFromNetwork
            if (r3 == 0) goto L34
            boolean r3 = r0.isReadingFromNetwork()
            if (r3 == 0) goto L34
            return r1
        L34:
            return r2
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void maybeThrowPrepareError() throws java.io.IOException {
            r1 = this;
            com.google.android.exoplayer2.source.MediaPeriod r0 = r1.periodUpstream
            if (r0 == 0) goto L7
            r0.maybeThrowPrepareError()
        L7:
            java.io.IOException r1 = r1.prepareError
            if (r1 != 0) goto Lc
            return
        Lc:
            throw r1
    }

    public void onContinueLoadingRequested(com.google.android.exoplayer2.source.MediaPeriod r1) {
            r0 = this;
            com.google.android.exoplayer2.source.MediaPeriod$Callback r1 = r0.mediaPeriodCallback
            if (r1 == 0) goto L7
            r1.onContinueLoadingRequested(r0)
        L7:
            return
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader.Callback
    public /* bridge */ /* synthetic */ void onContinueLoadingRequested(com.google.android.exoplayer2.source.SequenceableLoader r1) {
            r0 = this;
            com.google.android.exoplayer2.source.MediaPeriod r1 = (com.google.android.exoplayer2.source.MediaPeriod) r1
            r0.onContinueLoadingRequested(r1)
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod.Callback
    public void onPrepared(com.google.android.exoplayer2.source.MediaPeriod r3) {
            r2 = this;
            com.apple.android.music.playback.model.PlayerMediaItem r3 = r2.mediaItem
            r3.getPlaybackStoreId()
            com.apple.android.music.playback.model.PlayerMediaItem r3 = r2.mediaItem
            r3.getTitle()
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r3 = r2.f45751id
            long r0 = r2.getPeriodUid(r3)
            boolean r3 = r2.cachePeriod
            if (r3 != 0) goto L19
            com.apple.android.music.playback.player.PlaybackEventControl r3 = r2.eventControl
            r3.onPrepareComplete(r0)
        L19:
            com.google.android.exoplayer2.source.MediaPeriod$Callback r3 = r2.mediaPeriodCallback
            if (r3 == 0) goto L20
            r3.onPrepared(r2)
        L20:
            com.apple.android.music.playback.player.mediasource.MediaPeriodPrepareListener r3 = r2.listener
            if (r3 == 0) goto L27
            r3.onPeriodPrepared(r2)
        L27:
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void prepare(com.google.android.exoplayer2.source.MediaPeriod.Callback r2, long r3) {
            r1 = this;
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r1.mediaItem
            r0.getPlaybackStoreId()
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r1.mediaItem
            r0.getTitle()
            r1.prepareInternal(r2, r3)
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long readDiscontinuity() {
            r2 = this;
            com.google.android.exoplayer2.source.MediaPeriod r2 = r2.periodUpstream
            if (r2 != 0) goto La
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            return r0
        La:
            long r0 = r2.readDiscontinuity()
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public void reevaluateBuffer(long r1) {
            r0 = this;
            com.google.android.exoplayer2.source.MediaPeriod r0 = r0.periodUpstream
            if (r0 == 0) goto L7
            r0.reevaluateBuffer(r1)
        L7:
            return
    }

    public void release() {
            r2 = this;
            com.apple.android.music.playback.player.mediasource.PlaybackAssetRequestManager r0 = r2.assetRequestManager
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r2.mediaItem
            r0.cancelAssetRequest(r1)
            com.google.android.exoplayer2.source.MediaSource r0 = r2.mediaSourceUpstream
            if (r0 == 0) goto L12
            com.google.android.exoplayer2.source.MediaPeriod r1 = r2.periodUpstream
            if (r1 == 0) goto L12
            r0.releasePeriod(r1)
        L12:
            r0 = 0
            r2.mediaSourceUpstream = r0
            r2.periodUpstream = r0
            r2.mediaPeriodCallback = r0
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long seekToUs(long r1) {
            r0 = this;
            com.google.android.exoplayer2.source.MediaPeriod r0 = r0.periodUpstream
            if (r0 != 0) goto L7
            r0 = 0
            return r0
        L7:
            long r0 = r0.seekToUs(r1)
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long selectTracks(com.google.android.exoplayer2.trackselection.TrackSelection[] r10, boolean[] r11, com.google.android.exoplayer2.source.SampleStream[] r12, boolean[] r13, long r14) {
            r9 = this;
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r9.mediaItem
            r0.getPlaybackStoreId()
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r9.mediaItem
            r0.getTitle()
            boolean r0 = r9.selectTracksCalled
            r1 = 0
            if (r0 != 0) goto L2b
            long r3 = r9.startPosition
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L2b
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r9.mediaItem
            long r3 = r0.getDuration()
            long r5 = r9.startPosition
            boolean r0 = isValidStartPosition(r3, r5)
            if (r0 == 0) goto L2b
            long r3 = r9.startPosition
            r5 = 1000(0x3e8, double:4.94E-321)
            long r3 = r3 * r5
            r5 = r3
            goto L2c
        L2b:
            r5 = r14
        L2c:
            com.google.android.exoplayer2.source.MediaPeriod r0 = r9.periodUpstream
            if (r0 != 0) goto L31
            return r1
        L31:
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            long r0 = r0.selectTracks(r1, r2, r3, r4, r5)
            int r2 = r12.length
            r4 = 0
        L3b:
            if (r4 >= r2) goto L59
            r5 = r12[r4]
            if (r5 == 0) goto L56
            boolean r6 = r13[r4]
            if (r6 == 0) goto L56
            boolean r6 = r5 instanceof com.apple.android.music.playback.player.mediasource.ProtectedSampleStream
            if (r6 != 0) goto L56
            com.apple.android.music.playback.player.mediasource.ProtectedSampleStream r6 = new com.apple.android.music.playback.player.mediasource.ProtectedSampleStream
            com.apple.android.music.playback.model.MediaAssetInfo r7 = r9.assetInfo
            int r8 = r5.getTrack()
            r6.<init>(r5, r7, r8)
            r12[r4] = r6
        L56:
            int r4 = r4 + 1
            goto L3b
        L59:
            r2 = 1
            r9.selectTracksCalled = r2
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void setCachePeriod(boolean r1) {
            r0 = this;
            r1 = 1
            r0.cachePeriod = r1
            return
    }

    public void setCreatedTime(long r1) {
            r0 = this;
            r0.createTimeMs = r1
            return
    }

    public java.lang.String toString() {
            r4 = this;
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r4.mediaItem
            java.lang.String r0 = r0.getPlaybackStoreId()
            com.apple.android.music.playback.model.PlayerMediaItem r4 = r4.mediaItem
            java.lang.String r4 = r4.getTitle()
            java.lang.String r1 = "PlaybackAssetMediaPeriod{id = "
            java.lang.String r2 = ", title = "
            java.lang.String r3 = "}"
            java.lang.String r4 = J3.C1344j.e(r1, r0, r2, r4, r3)
            return r4
    }
}
