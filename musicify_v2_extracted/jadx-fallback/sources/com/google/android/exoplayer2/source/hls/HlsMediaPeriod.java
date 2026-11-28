package com.google.android.exoplayer2.source.hls;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class HlsMediaPeriod implements com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper.Callback, com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.PlaylistEventListener {
    private static final java.lang.String TAG = "HlsMediaPeriod";
    private final com.google.android.exoplayer2.upstream.Allocator allocator;
    private final boolean allowChunklessPreparation;
    private com.google.android.exoplayer2.source.MediaPeriod.Callback callback;
    private com.google.android.exoplayer2.source.SequenceableLoader compositeSequenceableLoader;
    private final com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory;
    private final com.google.android.exoplayer2.source.hls.HlsDataSourceFactory dataSourceFactory;
    private final com.google.android.exoplayer2.drm.DrmSessionManager<?> drmSessionManager;
    private com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper[] enabledSampleStreamWrappers;
    private final com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher eventDispatcher;
    private final com.google.android.exoplayer2.source.hls.HlsExtractorFactory extractorFactory;
    private final com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy loadErrorHandlingPolicy;
    private int[][] manifestUrlIndicesPerWrapper;
    private final com.google.android.exoplayer2.upstream.TransferListener mediaTransferListener;
    private final int metadataType;
    private boolean notifiedReadingStarted;
    private int pendingPrepareCount;
    private final com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker playlistTracker;
    private com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper[] sampleStreamWrappers;
    private final java.util.IdentityHashMap<com.google.android.exoplayer2.source.SampleStream, java.lang.Integer> streamWrapperIndices;
    private final com.google.android.exoplayer2.source.hls.TimestampAdjusterProvider timestampAdjusterProvider;
    private com.google.android.exoplayer2.source.TrackGroupArray trackGroups;
    private final boolean useSessionKeys;

    public HlsMediaPeriod(com.google.android.exoplayer2.source.hls.HlsExtractorFactory r1, com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker r2, com.google.android.exoplayer2.source.hls.HlsDataSourceFactory r3, com.google.android.exoplayer2.upstream.TransferListener r4, com.google.android.exoplayer2.drm.DrmSessionManager<?> r5, com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r6, com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher r7, com.google.android.exoplayer2.upstream.Allocator r8, com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory r9, boolean r10, int r11, boolean r12) {
            r0 = this;
            r0.<init>()
            r0.extractorFactory = r1
            r0.playlistTracker = r2
            r0.dataSourceFactory = r3
            r0.mediaTransferListener = r4
            r0.drmSessionManager = r5
            r0.loadErrorHandlingPolicy = r6
            r0.eventDispatcher = r7
            r0.allocator = r8
            r0.compositeSequenceableLoaderFactory = r9
            r0.allowChunklessPreparation = r10
            r0.metadataType = r11
            r0.useSessionKeys = r12
            r1 = 0
            com.google.android.exoplayer2.source.SequenceableLoader[] r2 = new com.google.android.exoplayer2.source.SequenceableLoader[r1]
            com.google.android.exoplayer2.source.SequenceableLoader r2 = r9.createCompositeSequenceableLoader(r2)
            r0.compositeSequenceableLoader = r2
            java.util.IdentityHashMap r2 = new java.util.IdentityHashMap
            r2.<init>()
            r0.streamWrapperIndices = r2
            com.google.android.exoplayer2.source.hls.TimestampAdjusterProvider r2 = new com.google.android.exoplayer2.source.hls.TimestampAdjusterProvider
            r2.<init>()
            r0.timestampAdjusterProvider = r2
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper[] r2 = new com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper[r1]
            r0.sampleStreamWrappers = r2
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper[] r2 = new com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper[r1]
            r0.enabledSampleStreamWrappers = r2
            int[][] r1 = new int[r1][]
            r0.manifestUrlIndicesPerWrapper = r1
            r7.mediaPeriodCreated()
            return
    }

    private void buildAndPrepareAudioSampleStreamWrappers(long r21, java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist.Rendition> r23, java.util.List<com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper> r24, java.util.List<int[]> r25, java.util.Map<java.lang.String, com.google.android.exoplayer2.drm.DrmInitData> r26) {
            r20 = this;
            r0 = r23
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r0.size()
            r1.<init>(r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            int r3 = r0.size()
            r2.<init>(r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            int r4 = r0.size()
            r3.<init>(r4)
            java.util.HashSet r4 = new java.util.HashSet
            r4.<init>()
            r5 = 0
            r6 = r5
        L24:
            int r7 = r0.size()
            if (r6 >= r7) goto Ld8
            java.lang.Object r7 = r0.get(r6)
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Rendition r7 = (com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist.Rendition) r7
            java.lang.String r7 = r7.name
            boolean r8 = r4.add(r7)
            if (r8 != 0) goto L40
            r11 = r20
            r8 = r24
            r9 = r25
            goto Ld4
        L40:
            r1.clear()
            r2.clear()
            r3.clear()
            r8 = 1
            r9 = r5
            r10 = r8
        L4c:
            int r11 = r0.size()
            if (r9 >= r11) goto L84
            java.lang.Object r11 = r0.get(r9)
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Rendition r11 = (com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist.Rendition) r11
            java.lang.String r11 = r11.name
            boolean r11 = com.google.android.exoplayer2.util.Util.areEqual(r7, r11)
            if (r11 == 0) goto L81
            java.lang.Object r11 = r0.get(r9)
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Rendition r11 = (com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist.Rendition) r11
            java.lang.Integer r12 = java.lang.Integer.valueOf(r9)
            r3.add(r12)
            android.net.Uri r12 = r11.url
            r1.add(r12)
            com.google.android.exoplayer2.Format r12 = r11.format
            r2.add(r12)
            com.google.android.exoplayer2.Format r11 = r11.format
            java.lang.String r11 = r11.codecs
            if (r11 == 0) goto L7f
            r11 = r8
            goto L80
        L7f:
            r11 = r5
        L80:
            r10 = r10 & r11
        L81:
            int r9 = r9 + 1
            goto L4c
        L84:
            android.net.Uri[] r7 = new android.net.Uri[r5]
            java.lang.Object[] r7 = com.google.android.exoplayer2.util.Util.castNonNullTypeArray(r7)
            android.net.Uri[] r7 = (android.net.Uri[]) r7
            java.lang.Object[] r7 = r1.toArray(r7)
            r13 = r7
            android.net.Uri[] r13 = (android.net.Uri[]) r13
            com.google.android.exoplayer2.Format[] r7 = new com.google.android.exoplayer2.Format[r5]
            java.lang.Object[] r7 = r2.toArray(r7)
            r14 = r7
            com.google.android.exoplayer2.Format[] r14 = (com.google.android.exoplayer2.Format[]) r14
            r15 = 0
            java.util.List r16 = java.util.Collections.EMPTY_LIST
            r12 = 1
            r11 = r20
            r18 = r21
            r17 = r26
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper r7 = r11.buildSampleStreamWrapper(r12, r13, r14, r15, r16, r17, r18)
            int[] r8 = com.google.android.exoplayer2.util.Util.toArray(r3)
            r9 = r25
            r9.add(r8)
            r8 = r24
            r8.add(r7)
            boolean r12 = r11.allowChunklessPreparation
            if (r12 == 0) goto Ld4
            if (r10 == 0) goto Ld4
            com.google.android.exoplayer2.Format[] r10 = new com.google.android.exoplayer2.Format[r5]
            java.lang.Object[] r10 = r2.toArray(r10)
            com.google.android.exoplayer2.Format[] r10 = (com.google.android.exoplayer2.Format[]) r10
            com.google.android.exoplayer2.source.TrackGroup r12 = new com.google.android.exoplayer2.source.TrackGroup
            r12.<init>(r10)
            com.google.android.exoplayer2.source.TrackGroup[] r10 = new com.google.android.exoplayer2.source.TrackGroup[]{r12}
            int[] r12 = new int[r5]
            r7.prepareWithMasterPlaylistInfo(r10, r5, r12)
        Ld4:
            int r6 = r6 + 1
            goto L24
        Ld8:
            return
    }

    private void buildAndPrepareMainSampleStreamWrapper(com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist r21, long r22, java.util.List<com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper> r24, java.util.List<int[]> r25, java.util.Map<java.lang.String, com.google.android.exoplayer2.drm.DrmInitData> r26) {
            r20 = this;
            r0 = r21
            java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Variant> r1 = r0.variants
            int r1 = r1.size()
            int[] r2 = new int[r1]
            r3 = 0
            r4 = r3
            r5 = r4
            r6 = r5
        Le:
            java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Variant> r7 = r0.variants
            int r7 = r7.size()
            r8 = -1
            r9 = 2
            r10 = 1
            if (r4 >= r7) goto L47
            java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Variant> r7 = r0.variants
            java.lang.Object r7 = r7.get(r4)
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Variant r7 = (com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist.Variant) r7
            com.google.android.exoplayer2.Format r7 = r7.format
            int r11 = r7.height
            if (r11 > 0) goto L40
            java.lang.String r11 = r7.codecs
            java.lang.String r11 = com.google.android.exoplayer2.util.Util.getCodecsOfType(r11, r9)
            if (r11 == 0) goto L30
            goto L40
        L30:
            java.lang.String r7 = r7.codecs
            java.lang.String r7 = com.google.android.exoplayer2.util.Util.getCodecsOfType(r7, r10)
            if (r7 == 0) goto L3d
            r2[r4] = r10
            int r6 = r6 + 1
            goto L44
        L3d:
            r2[r4] = r8
            goto L44
        L40:
            r2[r4] = r9
            int r5 = r5 + 1
        L44:
            int r4 = r4 + 1
            goto Le
        L47:
            if (r5 <= 0) goto L4d
            r1 = r5
            r4 = r10
            r5 = r3
            goto L55
        L4d:
            if (r6 >= r1) goto L53
            int r1 = r1 - r6
            r4 = r3
            r5 = r10
            goto L55
        L53:
            r4 = r3
            r5 = r4
        L55:
            android.net.Uri[] r13 = new android.net.Uri[r1]
            com.google.android.exoplayer2.Format[] r14 = new com.google.android.exoplayer2.Format[r1]
            int[] r6 = new int[r1]
            r7 = r3
            r11 = r7
        L5d:
            java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Variant> r12 = r0.variants
            int r12 = r12.size()
            if (r7 >= r12) goto L89
            if (r4 == 0) goto L6b
            r12 = r2[r7]
            if (r12 != r9) goto L86
        L6b:
            if (r5 == 0) goto L71
            r12 = r2[r7]
            if (r12 == r10) goto L86
        L71:
            java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Variant> r12 = r0.variants
            java.lang.Object r12 = r12.get(r7)
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Variant r12 = (com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist.Variant) r12
            android.net.Uri r15 = r12.url
            r13[r11] = r15
            com.google.android.exoplayer2.Format r12 = r12.format
            r14[r11] = r12
            int r12 = r11 + 1
            r6[r11] = r7
            r11 = r12
        L86:
            int r7 = r7 + 1
            goto L5d
        L89:
            r2 = r14[r3]
            java.lang.String r2 = r2.codecs
            com.google.android.exoplayer2.Format r15 = r0.muxedAudioFormat
            java.util.List<com.google.android.exoplayer2.Format> r4 = r0.muxedCaptionFormats
            r12 = 0
            r11 = r20
            r18 = r22
            r17 = r26
            r16 = r4
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper r4 = r11.buildSampleStreamWrapper(r12, r13, r14, r15, r16, r17, r18)
            r5 = r24
            r5.add(r4)
            r5 = r25
            r5.add(r6)
            boolean r5 = r11.allowChunklessPreparation
            if (r5 == 0) goto L172
            if (r2 == 0) goto L172
            java.lang.String r5 = com.google.android.exoplayer2.util.Util.getCodecsOfType(r2, r9)
            if (r5 == 0) goto Lb6
            r5 = r10
            goto Lb7
        Lb6:
            r5 = r3
        Lb7:
            java.lang.String r6 = com.google.android.exoplayer2.util.Util.getCodecsOfType(r2, r10)
            if (r6 == 0) goto Lbf
            r6 = r10
            goto Lc0
        Lbf:
            r6 = r3
        Lc0:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            if (r5 == 0) goto L121
            com.google.android.exoplayer2.Format[] r2 = new com.google.android.exoplayer2.Format[r1]
            r5 = r3
        Lca:
            if (r5 >= r1) goto Ld7
            r9 = r14[r5]
            com.google.android.exoplayer2.Format r9 = deriveVideoFormat(r9)
            r2[r5] = r9
            int r5 = r5 + 1
            goto Lca
        Ld7:
            com.google.android.exoplayer2.source.TrackGroup r1 = new com.google.android.exoplayer2.source.TrackGroup
            r1.<init>(r2)
            r7.add(r1)
            if (r6 == 0) goto L101
            com.google.android.exoplayer2.Format r1 = r0.muxedAudioFormat
            if (r1 != 0) goto Led
            java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Rendition> r1 = r0.audios
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L101
        Led:
            com.google.android.exoplayer2.source.TrackGroup r1 = new com.google.android.exoplayer2.source.TrackGroup
            r2 = r14[r3]
            com.google.android.exoplayer2.Format r5 = r0.muxedAudioFormat
            com.google.android.exoplayer2.Format r2 = deriveAudioFormat(r2, r5, r3)
            com.google.android.exoplayer2.Format[] r2 = new com.google.android.exoplayer2.Format[]{r2}
            r1.<init>(r2)
            r7.add(r1)
        L101:
            java.util.List<com.google.android.exoplayer2.Format> r0 = r0.muxedCaptionFormats
            if (r0 == 0) goto L13d
            r1 = r3
        L106:
            int r2 = r0.size()
            if (r1 >= r2) goto L13d
            com.google.android.exoplayer2.source.TrackGroup r2 = new com.google.android.exoplayer2.source.TrackGroup
            java.lang.Object r5 = r0.get(r1)
            com.google.android.exoplayer2.Format r5 = (com.google.android.exoplayer2.Format) r5
            com.google.android.exoplayer2.Format[] r5 = new com.google.android.exoplayer2.Format[]{r5}
            r2.<init>(r5)
            r7.add(r2)
            int r1 = r1 + 1
            goto L106
        L121:
            if (r6 == 0) goto L166
            com.google.android.exoplayer2.Format[] r2 = new com.google.android.exoplayer2.Format[r1]
            r5 = r3
        L126:
            if (r5 >= r1) goto L135
            r6 = r14[r5]
            com.google.android.exoplayer2.Format r9 = r0.muxedAudioFormat
            com.google.android.exoplayer2.Format r6 = deriveAudioFormat(r6, r9, r10)
            r2[r5] = r6
            int r5 = r5 + 1
            goto L126
        L135:
            com.google.android.exoplayer2.source.TrackGroup r0 = new com.google.android.exoplayer2.source.TrackGroup
            r0.<init>(r2)
            r7.add(r0)
        L13d:
            com.google.android.exoplayer2.source.TrackGroup r0 = new com.google.android.exoplayer2.source.TrackGroup
            java.lang.String r1 = "ID3"
            java.lang.String r2 = "application/id3"
            r5 = 0
            com.google.android.exoplayer2.Format r1 = com.google.android.exoplayer2.Format.createSampleFormat(r1, r2, r5, r8, r5)
            com.google.android.exoplayer2.Format[] r1 = new com.google.android.exoplayer2.Format[]{r1}
            r0.<init>(r1)
            r7.add(r0)
            com.google.android.exoplayer2.source.TrackGroup[] r1 = new com.google.android.exoplayer2.source.TrackGroup[r3]
            java.lang.Object[] r1 = r7.toArray(r1)
            com.google.android.exoplayer2.source.TrackGroup[] r1 = (com.google.android.exoplayer2.source.TrackGroup[]) r1
            int r0 = r7.indexOf(r0)
            int[] r0 = new int[]{r0}
            r4.prepareWithMasterPlaylistInfo(r1, r3, r0)
            return
        L166:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Unexpected codecs attribute: "
            java.lang.String r1 = r1.concat(r2)
            r0.<init>(r1)
            throw r0
        L172:
            return
    }

    private void buildAndPrepareSampleStreamWrappers(long r16) {
            r15 = this;
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker r0 = r15.playlistTracker
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist r0 = r0.getMasterPlaylist()
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            r2 = r0
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist r2 = (com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist) r2
            boolean r0 = r15.useSessionKeys
            if (r0 == 0) goto L19
            java.util.List<com.google.android.exoplayer2.drm.DrmInitData> r0 = r2.sessionKeyDrmInitData
            java.util.Map r0 = deriveOverridingDrmInitData(r0)
        L17:
            r9 = r0
            goto L1c
        L19:
            java.util.Map r0 = java.util.Collections.EMPTY_MAP
            goto L17
        L1c:
            java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Variant> r0 = r2.variants
            boolean r0 = r0.isEmpty()
            java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Rendition> r8 = r2.audios
            java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Rendition> r12 = r2.subtitles
            r13 = 0
            r15.pendingPrepareCount = r13
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            if (r0 != 0) goto L3c
            r1 = r15
            r3 = r16
            r7 = r9
            r1.buildAndPrepareMainSampleStreamWrapper(r2, r3, r5, r6, r7)
        L3c:
            r3 = r8
            r8 = r6
            r6 = r3
            r3 = r15
            r7 = r5
            r4 = r16
            r3.buildAndPrepareAudioSampleStreamWrappers(r4, r6, r7, r8, r9)
            r0 = r7
            r1 = r8
            r2 = r13
        L49:
            int r3 = r12.size()
            if (r2 >= r3) goto L8e
            java.lang.Object r3 = r12.get(r2)
            r14 = r3
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Rendition r14 = (com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist.Rendition) r14
            android.net.Uri r3 = r14.url
            android.net.Uri[] r5 = new android.net.Uri[]{r3}
            com.google.android.exoplayer2.Format r3 = r14.format
            com.google.android.exoplayer2.Format[] r6 = new com.google.android.exoplayer2.Format[]{r3}
            r7 = 0
            java.util.List r8 = java.util.Collections.EMPTY_LIST
            r4 = 3
            r3 = r15
            r10 = r16
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper r4 = r3.buildSampleStreamWrapper(r4, r5, r6, r7, r8, r9, r10)
            int[] r5 = new int[]{r2}
            r1.add(r5)
            r0.add(r4)
            com.google.android.exoplayer2.source.TrackGroup r5 = new com.google.android.exoplayer2.source.TrackGroup
            com.google.android.exoplayer2.Format r6 = r14.format
            com.google.android.exoplayer2.Format[] r6 = new com.google.android.exoplayer2.Format[]{r6}
            r5.<init>(r6)
            com.google.android.exoplayer2.source.TrackGroup[] r5 = new com.google.android.exoplayer2.source.TrackGroup[]{r5}
            int[] r6 = new int[r13]
            r4.prepareWithMasterPlaylistInfo(r5, r13, r6)
            int r2 = r2 + 1
            goto L49
        L8e:
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper[] r2 = new com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper[r13]
            java.lang.Object[] r0 = r0.toArray(r2)
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper[] r0 = (com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper[]) r0
            r15.sampleStreamWrappers = r0
            int[][] r0 = new int[r13][]
            java.lang.Object[] r0 = r1.toArray(r0)
            int[][] r0 = (int[][]) r0
            r15.manifestUrlIndicesPerWrapper = r0
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper[] r0 = r15.sampleStreamWrappers
            int r1 = r0.length
            r15.pendingPrepareCount = r1
            r0 = r0[r13]
            r1 = 1
            r0.setIsTimestampMaster(r1)
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper[] r0 = r15.sampleStreamWrappers
            int r1 = r0.length
        Lb0:
            if (r13 >= r1) goto Lba
            r2 = r0[r13]
            r2.continuePreparing()
            int r13 = r13 + 1
            goto Lb0
        Lba:
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper[] r0 = r15.sampleStreamWrappers
            r15.enabledSampleStreamWrappers = r0
            return
    }

    private com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper buildSampleStreamWrapper(int r14, android.net.Uri[] r15, com.google.android.exoplayer2.Format[] r16, com.google.android.exoplayer2.Format r17, java.util.List<com.google.android.exoplayer2.Format> r18, java.util.Map<java.lang.String, com.google.android.exoplayer2.drm.DrmInitData> r19, long r20) {
            r13 = this;
            com.google.android.exoplayer2.source.hls.HlsChunkSource r0 = new com.google.android.exoplayer2.source.hls.HlsChunkSource
            com.google.android.exoplayer2.source.hls.HlsExtractorFactory r1 = r13.extractorFactory
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker r2 = r13.playlistTracker
            com.google.android.exoplayer2.source.hls.HlsDataSourceFactory r5 = r13.dataSourceFactory
            com.google.android.exoplayer2.upstream.TransferListener r6 = r13.mediaTransferListener
            com.google.android.exoplayer2.source.hls.TimestampAdjusterProvider r7 = r13.timestampAdjusterProvider
            r3 = r15
            r4 = r16
            r8 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper r15 = new com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper
            com.google.android.exoplayer2.upstream.Allocator r5 = r13.allocator
            com.google.android.exoplayer2.drm.DrmSessionManager<?> r9 = r13.drmSessionManager
            com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy r10 = r13.loadErrorHandlingPolicy
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r11 = r13.eventDispatcher
            int r12 = r13.metadataType
            r2 = r13
            r1 = r14
            r8 = r17
            r4 = r19
            r6 = r20
            r3 = r0
            r0 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r8, r9, r10, r11, r12)
            return r0
    }

    private static com.google.android.exoplayer2.Format deriveAudioFormat(com.google.android.exoplayer2.Format r22, com.google.android.exoplayer2.Format r23, boolean r24) {
            r0 = r22
            r1 = r23
            r2 = -1
            if (r1 == 0) goto L21
            java.lang.String r3 = r1.codecs
            com.google.android.exoplayer2.metadata.Metadata r4 = r1.metadata
            int r5 = r1.channelCount
            int r6 = r1.selectionFlags
            int r7 = r1.roleFlags
            java.lang.String r8 = r1.language
            java.lang.String r1 = r1.label
        L15:
            r10 = r1
            r13 = r3
            r14 = r4
            r16 = r5
            r19 = r6
            r20 = r7
            r21 = r8
            goto L44
        L21:
            java.lang.String r1 = r0.codecs
            r3 = 1
            java.lang.String r3 = com.google.android.exoplayer2.util.Util.getCodecsOfType(r1, r3)
            com.google.android.exoplayer2.metadata.Metadata r4 = r0.metadata
            if (r24 == 0) goto L37
            int r5 = r0.channelCount
            int r6 = r0.selectionFlags
            int r7 = r0.roleFlags
            java.lang.String r8 = r0.language
            java.lang.String r1 = r0.label
            goto L15
        L37:
            r6 = 0
            r8 = 0
            r16 = r2
            r13 = r3
            r14 = r4
            r19 = r6
            r20 = r19
            r10 = r8
            r21 = r10
        L44:
            java.lang.String r12 = com.google.android.exoplayer2.util.MimeTypes.getMediaMimeType(r13)
            if (r24 == 0) goto L4c
            int r2 = r0.bitrate
        L4c:
            r15 = r2
            java.lang.String r9 = r0.f52480id
            java.lang.String r11 = r0.containerMimeType
            r17 = -1
            r18 = 0
            com.google.android.exoplayer2.Format r0 = com.google.android.exoplayer2.Format.createAudioContainerFormat(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            return r0
    }

    private static java.util.Map<java.lang.String, com.google.android.exoplayer2.drm.DrmInitData> deriveOverridingDrmInitData(java.util.List<com.google.android.exoplayer2.drm.DrmInitData> r8) {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r8)
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r2 = 0
        Lb:
            int r3 = r0.size()
            if (r2 >= r3) goto L3f
            java.lang.Object r3 = r8.get(r2)
            com.google.android.exoplayer2.drm.DrmInitData r3 = (com.google.android.exoplayer2.drm.DrmInitData) r3
            java.lang.String r4 = r3.schemeType
            int r2 = r2 + 1
            r5 = r2
        L1c:
            int r6 = r0.size()
            if (r5 >= r6) goto L3b
            java.lang.Object r6 = r0.get(r5)
            com.google.android.exoplayer2.drm.DrmInitData r6 = (com.google.android.exoplayer2.drm.DrmInitData) r6
            java.lang.String r7 = r6.schemeType
            boolean r7 = android.text.TextUtils.equals(r7, r4)
            if (r7 == 0) goto L38
            com.google.android.exoplayer2.drm.DrmInitData r3 = r3.merge(r6)
            r0.remove(r5)
            goto L1c
        L38:
            int r5 = r5 + 1
            goto L1c
        L3b:
            r1.put(r4, r3)
            goto Lb
        L3f:
            return r1
    }

    private static com.google.android.exoplayer2.Format deriveVideoFormat(com.google.android.exoplayer2.Format r15) {
            java.lang.String r0 = r15.codecs
            r1 = 2
            java.lang.String r6 = com.google.android.exoplayer2.util.Util.getCodecsOfType(r0, r1)
            java.lang.String r5 = com.google.android.exoplayer2.util.MimeTypes.getMediaMimeType(r6)
            java.lang.String r2 = r15.f52480id
            java.lang.String r3 = r15.label
            java.lang.String r4 = r15.containerMimeType
            com.google.android.exoplayer2.metadata.Metadata r7 = r15.metadata
            int r8 = r15.bitrate
            int r9 = r15.width
            int r10 = r15.height
            float r11 = r15.frameRate
            int r13 = r15.selectionFlags
            int r14 = r15.roleFlags
            r12 = 0
            com.google.android.exoplayer2.Format r15 = com.google.android.exoplayer2.Format.createVideoContainerFormat(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return r15
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean continueLoading(long r3) {
            r2 = this;
            com.google.android.exoplayer2.source.TrackGroupArray r0 = r2.trackGroups
            if (r0 != 0) goto L14
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper[] r2 = r2.sampleStreamWrappers
            int r3 = r2.length
            r4 = 0
            r0 = r4
        L9:
            if (r0 >= r3) goto L13
            r1 = r2[r0]
            r1.continuePreparing()
            int r0 = r0 + 1
            goto L9
        L13:
            return r4
        L14:
            com.google.android.exoplayer2.source.SequenceableLoader r2 = r2.compositeSequenceableLoader
            boolean r2 = r2.continueLoading(r3)
            return r2
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void discardBuffer(long r4, boolean r6) {
            r3 = this;
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper[] r3 = r3.enabledSampleStreamWrappers
            int r0 = r3.length
            r1 = 0
        L4:
            if (r1 >= r0) goto Le
            r2 = r3[r1]
            r2.discardBuffer(r4, r6)
            int r1 = r1 + 1
            goto L4
        Le:
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long getAdjustedSeekPositionUs(long r1, com.google.android.exoplayer2.SeekParameters r3) {
            r0 = this;
            return r1
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getBufferedPositionUs() {
            r2 = this;
            com.google.android.exoplayer2.source.SequenceableLoader r2 = r2.compositeSequenceableLoader
            long r0 = r2.getBufferedPositionUs()
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public long getNextLoadPositionUs() {
            r2 = this;
            com.google.android.exoplayer2.source.SequenceableLoader r2 = r2.compositeSequenceableLoader
            long r0 = r2.getNextLoadPositionUs()
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public java.util.List<com.google.android.exoplayer2.offline.StreamKey> getStreamKeys(java.util.List<com.google.android.exoplayer2.trackselection.TrackSelection> r18) {
            r17 = this;
            r0 = r17
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker r1 = r0.playlistTracker
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist r1 = r1.getMasterPlaylist()
            java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist r1 = (com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist) r1
            java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Variant> r2 = r1.variants
            boolean r2 = r2.isEmpty()
            r3 = r2 ^ 1
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper[] r4 = r0.sampleStreamWrappers
            int r4 = r4.length
            java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Rendition> r5 = r1.subtitles
            int r5 = r5.size()
            int r4 = r4 - r5
            r5 = 0
            if (r2 != 0) goto L34
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper[] r2 = r0.sampleStreamWrappers
            r2 = r2[r5]
            int[][] r6 = r0.manifestUrlIndicesPerWrapper
            r6 = r6[r5]
            com.google.android.exoplayer2.source.TrackGroupArray r7 = r2.getTrackGroups()
            int r2 = r2.getPrimaryTrackGroupIndex()
            goto L39
        L34:
            int[] r6 = new int[r5]
            com.google.android.exoplayer2.source.TrackGroupArray r7 = com.google.android.exoplayer2.source.TrackGroupArray.EMPTY
            r2 = r5
        L39:
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.Iterator r9 = r18.iterator()
            r10 = r5
            r11 = r10
        L44:
            boolean r12 = r9.hasNext()
            if (r12 == 0) goto Lc0
            java.lang.Object r12 = r9.next()
            com.google.android.exoplayer2.trackselection.TrackSelection r12 = (com.google.android.exoplayer2.trackselection.TrackSelection) r12
            com.google.android.exoplayer2.source.TrackGroup r14 = r12.getTrackGroup()
            int r15 = r7.indexOf(r14)
            r13 = -1
            if (r15 == r13) goto L7d
            if (r15 != r2) goto L79
            r11 = r5
        L5e:
            int r13 = r12.length()
            if (r11 >= r13) goto L75
            int r13 = r12.getIndexInTrackGroup(r11)
            r13 = r6[r13]
            com.google.android.exoplayer2.offline.StreamKey r14 = new com.google.android.exoplayer2.offline.StreamKey
            r14.<init>(r5, r13)
            r8.add(r14)
            int r11 = r11 + 1
            goto L5e
        L75:
            r16 = r5
            r11 = 1
            goto Lbb
        L79:
            r16 = r5
            r10 = 1
            goto Lbb
        L7d:
            r15 = r3
            r16 = r5
        L80:
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper[] r5 = r0.sampleStreamWrappers
            int r13 = r5.length
            if (r15 >= r13) goto Lbb
            r5 = r5[r15]
            com.google.android.exoplayer2.source.TrackGroupArray r5 = r5.getTrackGroups()
            int r5 = r5.indexOf(r14)
            r13 = -1
            if (r5 == r13) goto Lb6
            if (r15 >= r4) goto L96
            r13 = 1
            goto L97
        L96:
            r13 = 2
        L97:
            int[][] r5 = r0.manifestUrlIndicesPerWrapper
            r5 = r5[r15]
            r14 = r16
        L9d:
            int r15 = r12.length()
            if (r14 >= r15) goto Lbb
            int r15 = r12.getIndexInTrackGroup(r14)
            r15 = r5[r15]
            com.google.android.exoplayer2.offline.StreamKey r0 = new com.google.android.exoplayer2.offline.StreamKey
            r0.<init>(r13, r15)
            r8.add(r0)
            int r14 = r14 + 1
            r0 = r17
            goto L9d
        Lb6:
            int r15 = r15 + 1
            r0 = r17
            goto L80
        Lbb:
            r0 = r17
            r5 = r16
            goto L44
        Lc0:
            r16 = r5
            if (r10 == 0) goto Lf8
            if (r11 != 0) goto Lf8
            r0 = r6[r16]
            java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Variant> r2 = r1.variants
            java.lang.Object r2 = r2.get(r0)
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Variant r2 = (com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist.Variant) r2
            com.google.android.exoplayer2.Format r2 = r2.format
            int r2 = r2.bitrate
            r13 = 1
        Ld5:
            int r3 = r6.length
            if (r13 >= r3) goto Lee
            java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Variant> r3 = r1.variants
            r4 = r6[r13]
            java.lang.Object r3 = r3.get(r4)
            com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist$Variant r3 = (com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist.Variant) r3
            com.google.android.exoplayer2.Format r3 = r3.format
            int r3 = r3.bitrate
            if (r3 >= r2) goto Leb
            r0 = r6[r13]
            r2 = r3
        Leb:
            int r13 = r13 + 1
            goto Ld5
        Lee:
            com.google.android.exoplayer2.offline.StreamKey r1 = new com.google.android.exoplayer2.offline.StreamKey
            r2 = r16
            r1.<init>(r2, r0)
            r8.add(r1)
        Lf8:
            return r8
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public com.google.android.exoplayer2.source.TrackGroupArray getTrackGroups() {
            r0 = this;
            com.google.android.exoplayer2.source.TrackGroupArray r0 = r0.trackGroups
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            com.google.android.exoplayer2.source.TrackGroupArray r0 = (com.google.android.exoplayer2.source.TrackGroupArray) r0
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public boolean isLoading() {
            r0 = this;
            com.google.android.exoplayer2.source.SequenceableLoader r0 = r0.compositeSequenceableLoader
            boolean r0 = r0.isLoading()
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public boolean isReadingFromNetwork() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void maybeThrowPrepareError() throws java.io.IOException {
            r3 = this;
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper[] r3 = r3.sampleStreamWrappers
            int r0 = r3.length
            r1 = 0
        L4:
            if (r1 >= r0) goto Le
            r2 = r3[r1]
            r2.maybeThrowPrepareError()
            int r1 = r1 + 1
            goto L4
        Le:
            return
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader.Callback
    public /* bridge */ /* synthetic */ void onContinueLoadingRequested(com.google.android.exoplayer2.source.SequenceableLoader r1) {
            r0 = this;
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper r1 = (com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper) r1
            r0.onContinueLoadingRequested(r1)
            return
    }

    public void onContinueLoadingRequested(com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper r1) {
            r0 = this;
            com.google.android.exoplayer2.source.MediaPeriod$Callback r1 = r0.callback
            r1.onContinueLoadingRequested(r0)
            return
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.PlaylistEventListener
    public void onPlaylistChanged() {
            r1 = this;
            com.google.android.exoplayer2.source.MediaPeriod$Callback r0 = r1.callback
            r0.onContinueLoadingRequested(r1)
            return
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.PlaylistEventListener
    public boolean onPlaylistError(android.net.Uri r6, long r7) {
            r5 = this;
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper[] r0 = r5.sampleStreamWrappers
            int r1 = r0.length
            r2 = 1
            r3 = 0
        L5:
            if (r3 >= r1) goto L11
            r4 = r0[r3]
            boolean r4 = r4.onPlaylistError(r6, r7)
            r2 = r2 & r4
            int r3 = r3 + 1
            goto L5
        L11:
            com.google.android.exoplayer2.source.MediaPeriod$Callback r6 = r5.callback
            r6.onContinueLoadingRequested(r5)
            return r2
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper.Callback
    public void onPlaylistRefreshRequired(android.net.Uri r1) {
            r0 = this;
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker r0 = r0.playlistTracker
            r0.refreshPlaylist(r1)
            return
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper.Callback
    public void onPrepared() {
            r11 = this;
            int r0 = r11.pendingPrepareCount
            int r0 = r0 + (-1)
            r11.pendingPrepareCount = r0
            if (r0 <= 0) goto L9
            return
        L9:
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper[] r0 = r11.sampleStreamWrappers
            int r1 = r0.length
            r2 = 0
            r3 = r2
            r4 = r3
        Lf:
            if (r3 >= r1) goto L1d
            r5 = r0[r3]
            com.google.android.exoplayer2.source.TrackGroupArray r5 = r5.getTrackGroups()
            int r5 = r5.length
            int r4 = r4 + r5
            int r3 = r3 + 1
            goto Lf
        L1d:
            com.google.android.exoplayer2.source.TrackGroup[] r0 = new com.google.android.exoplayer2.source.TrackGroup[r4]
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper[] r1 = r11.sampleStreamWrappers
            int r3 = r1.length
            r4 = r2
            r5 = r4
        L24:
            if (r4 >= r3) goto L44
            r6 = r1[r4]
            com.google.android.exoplayer2.source.TrackGroupArray r7 = r6.getTrackGroups()
            int r7 = r7.length
            r8 = r2
        L2f:
            if (r8 >= r7) goto L41
            int r9 = r5 + 1
            com.google.android.exoplayer2.source.TrackGroupArray r10 = r6.getTrackGroups()
            com.google.android.exoplayer2.source.TrackGroup r10 = r10.get(r8)
            r0[r5] = r10
            int r8 = r8 + 1
            r5 = r9
            goto L2f
        L41:
            int r4 = r4 + 1
            goto L24
        L44:
            com.google.android.exoplayer2.source.TrackGroupArray r1 = new com.google.android.exoplayer2.source.TrackGroupArray
            r1.<init>(r0)
            r11.trackGroups = r1
            com.google.android.exoplayer2.source.MediaPeriod$Callback r0 = r11.callback
            r0.onPrepared(r11)
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public void prepare(com.google.android.exoplayer2.source.MediaPeriod.Callback r1, long r2) {
            r0 = this;
            r0.callback = r1
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker r1 = r0.playlistTracker
            r1.addListener(r0)
            r0.buildAndPrepareSampleStreamWrappers(r2)
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long readDiscontinuity() {
            r2 = this;
            boolean r0 = r2.notifiedReadingStarted
            if (r0 != 0) goto Lc
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r0 = r2.eventDispatcher
            r0.readingStarted()
            r0 = 1
            r2.notifiedReadingStarted = r0
        Lc:
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            return r0
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod, com.google.android.exoplayer2.source.SequenceableLoader
    public void reevaluateBuffer(long r1) {
            r0 = this;
            com.google.android.exoplayer2.source.SequenceableLoader r0 = r0.compositeSequenceableLoader
            r0.reevaluateBuffer(r1)
            return
    }

    public void release() {
            r4 = this;
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker r0 = r4.playlistTracker
            r0.removeListener(r4)
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper[] r0 = r4.sampleStreamWrappers
            int r1 = r0.length
            r2 = 0
        L9:
            if (r2 >= r1) goto L13
            r3 = r0[r2]
            r3.release()
            int r2 = r2 + 1
            goto L9
        L13:
            r0 = 0
            r4.callback = r0
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r4 = r4.eventDispatcher
            r4.mediaPeriodReleased()
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long seekToUs(long r5) {
            r4 = this;
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper[] r0 = r4.enabledSampleStreamWrappers
            int r1 = r0.length
            int r1 = r0.length
            if (r1 <= 0) goto L22
            r1 = 0
            r0 = r0[r1]
            boolean r0 = r0.seekToUs(r5, r1)
            r1 = 1
        Le:
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper[] r2 = r4.enabledSampleStreamWrappers
            int r3 = r2.length
            if (r1 >= r3) goto L1b
            r2 = r2[r1]
            r2.seekToUs(r5, r0)
            int r1 = r1 + 1
            goto Le
        L1b:
            if (r0 == 0) goto L22
            com.google.android.exoplayer2.source.hls.TimestampAdjusterProvider r4 = r4.timestampAdjusterProvider
            r4.reset()
        L22:
            return r5
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod
    public long selectTracks(com.google.android.exoplayer2.trackselection.TrackSelection[] r21, boolean[] r22, com.google.android.exoplayer2.source.SampleStream[] r23, boolean[] r24, long r25) {
            r20 = this;
            r0 = r20
            r1 = r21
            r2 = r23
            int r3 = r1.length
            int[] r3 = new int[r3]
            int r4 = r1.length
            int[] r4 = new int[r4]
            r6 = 0
        Ld:
            int r7 = r1.length
            if (r6 >= r7) goto L4a
            r7 = r2[r6]
            r8 = -1
            if (r7 != 0) goto L17
            r7 = r8
            goto L23
        L17:
            java.util.IdentityHashMap<com.google.android.exoplayer2.source.SampleStream, java.lang.Integer> r9 = r0.streamWrapperIndices
            java.lang.Object r7 = r9.get(r7)
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
        L23:
            r3[r6] = r7
            r4[r6] = r8
            r7 = r1[r6]
            if (r7 == 0) goto L47
            com.google.android.exoplayer2.source.TrackGroup r7 = r7.getTrackGroup()
            r9 = 0
        L30:
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper[] r10 = r0.sampleStreamWrappers
            int r11 = r10.length
            if (r9 >= r11) goto L47
            r10 = r10[r9]
            com.google.android.exoplayer2.source.TrackGroupArray r10 = r10.getTrackGroups()
            int r10 = r10.indexOf(r7)
            if (r10 == r8) goto L44
            r4[r6] = r9
            goto L47
        L44:
            int r9 = r9 + 1
            goto L30
        L47:
            int r6 = r6 + 1
            goto Ld
        L4a:
            java.util.IdentityHashMap<com.google.android.exoplayer2.source.SampleStream, java.lang.Integer> r6 = r0.streamWrapperIndices
            r6.clear()
            int r6 = r1.length
            com.google.android.exoplayer2.source.SampleStream[] r7 = new com.google.android.exoplayer2.source.SampleStream[r6]
            int r8 = r1.length
            com.google.android.exoplayer2.source.SampleStream[] r12 = new com.google.android.exoplayer2.source.SampleStream[r8]
            int r8 = r1.length
            com.google.android.exoplayer2.trackselection.TrackSelection[] r10 = new com.google.android.exoplayer2.trackselection.TrackSelection[r8]
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper[] r8 = r0.sampleStreamWrappers
            int r8 = r8.length
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper[] r8 = new com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper[r8]
            r9 = 0
            r11 = 0
            r16 = 0
        L61:
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper[] r13 = r0.sampleStreamWrappers
            int r13 = r13.length
            if (r9 >= r13) goto Lf1
            r13 = 0
        L67:
            int r14 = r1.length
            if (r13 >= r14) goto L80
            r14 = r3[r13]
            r15 = 0
            if (r14 != r9) goto L72
            r14 = r2[r13]
            goto L73
        L72:
            r14 = r15
        L73:
            r12[r13] = r14
            r14 = r4[r13]
            if (r14 != r9) goto L7b
            r15 = r1[r13]
        L7b:
            r10[r13] = r15
            int r13 = r13 + 1
            goto L67
        L80:
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper[] r13 = r0.sampleStreamWrappers
            r13 = r13[r9]
            r14 = r25
            r18 = r3
            r3 = r9
            r5 = r11
            r9 = r13
            r17 = 0
            r11 = r22
            r13 = r24
            boolean r19 = r9.selectTracks(r10, r11, r12, r13, r14, r16)
            r11 = r17
            r13 = r11
        L98:
            int r14 = r1.length
            if (r11 >= r14) goto Lc1
            r14 = r12[r11]
            r15 = r4[r11]
            if (r15 != r3) goto Lb1
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r14)
            r7[r11] = r14
            java.util.IdentityHashMap<com.google.android.exoplayer2.source.SampleStream, java.lang.Integer> r13 = r0.streamWrapperIndices
            java.lang.Integer r15 = java.lang.Integer.valueOf(r3)
            r13.put(r14, r15)
            r13 = 1
            goto Lbe
        Lb1:
            r15 = r18[r11]
            if (r15 != r3) goto Lbe
            if (r14 != 0) goto Lb9
            r15 = 1
            goto Lbb
        Lb9:
            r15 = r17
        Lbb:
            com.google.android.exoplayer2.util.Assertions.checkState(r15)
        Lbe:
            int r11 = r11 + 1
            goto L98
        Lc1:
            if (r13 == 0) goto Le8
            r8[r5] = r9
            int r11 = r5 + 1
            if (r5 != 0) goto Le2
            r5 = 1
            r9.setIsTimestampMaster(r5)
            if (r19 != 0) goto Ld8
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper[] r13 = r0.enabledSampleStreamWrappers
            int r14 = r13.length
            if (r14 == 0) goto Ld8
            r13 = r13[r17]
            if (r9 == r13) goto Ldf
        Ld8:
            com.google.android.exoplayer2.source.hls.TimestampAdjusterProvider r9 = r0.timestampAdjusterProvider
            r9.reset()
            r16 = r5
        Ldf:
            r13 = r17
            goto Leb
        Le2:
            r13 = r17
            r9.setIsTimestampMaster(r13)
            goto Leb
        Le8:
            r13 = r17
            r11 = r5
        Leb:
            int r9 = r3 + 1
            r3 = r18
            goto L61
        Lf1:
            r5 = r11
            r13 = 0
            java.lang.System.arraycopy(r7, r13, r2, r13, r6)
            java.lang.Object[] r1 = com.google.android.exoplayer2.util.Util.nullSafeArrayCopy(r8, r5)
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper[] r1 = (com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper[]) r1
            r0.enabledSampleStreamWrappers = r1
            com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory r2 = r0.compositeSequenceableLoaderFactory
            com.google.android.exoplayer2.source.SequenceableLoader r1 = r2.createCompositeSequenceableLoader(r1)
            r0.compositeSequenceableLoader = r1
            return r25
    }
}
