package com.google.android.exoplayer2.source.hls;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class HlsChunkSource {
    private static final int KEY_CACHE_SIZE = 4;
    private static final java.lang.String TAG = "HlsChunkSource";
    private final com.google.android.exoplayer2.upstream.DataSource encryptionDataSource;
    private android.net.Uri expectedPlaylistUrl;
    private final com.google.android.exoplayer2.source.hls.HlsExtractorFactory extractorFactory;
    private java.io.IOException fatalError;
    private final com.google.android.exoplayer2.upstream.DataSource footHillPEncryptionDataSource;
    private boolean independentSegments;
    private boolean isTimestampMaster;
    private final com.google.android.exoplayer2.source.hls.FullSegmentEncryptionKeyCache keyCache;
    private long liveEdgeInPeriodTimeUs;
    private final com.google.android.exoplayer2.upstream.DataSource mediaDataSource;
    private final java.util.List<com.google.android.exoplayer2.Format> muxedCaptionFormats;
    private final com.google.android.exoplayer2.Format[] playlistFormats;
    private final com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker playlistTracker;
    private final android.net.Uri[] playlistUrls;
    private byte[] scratchSpace;
    private boolean seenExpectedPlaylistError;
    private final com.google.android.exoplayer2.source.hls.TimestampAdjusterProvider timestampAdjusterProvider;
    private final com.google.android.exoplayer2.source.TrackGroup trackGroup;
    private com.google.android.exoplayer2.trackselection.TrackSelection trackSelection;

    /* JADX INFO: compiled from: MusicApp */
    public static final class EncryptionKeyChunk extends com.google.android.exoplayer2.source.chunk.DataChunk {
        private byte[] result;

        public EncryptionKeyChunk(com.google.android.exoplayer2.upstream.DataSource r9, com.google.android.exoplayer2.upstream.DataSpec r10, com.google.android.exoplayer2.Format r11, int r12, java.lang.Object r13, byte[] r14) {
                r8 = this;
                r3 = 3
                r0 = r8
                r1 = r9
                r2 = r10
                r4 = r11
                r5 = r12
                r6 = r13
                r7 = r14
                r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                return
        }

        @Override // com.google.android.exoplayer2.source.chunk.DataChunk
        public void consume(byte[] r1, int r2) {
                r0 = this;
                byte[] r1 = java.util.Arrays.copyOf(r1, r2)
                r0.result = r1
                return
        }

        public byte[] getResult() {
                r0 = this;
                byte[] r0 = r0.result
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class FootHillPEncryptionKeyChunk extends com.google.android.exoplayer2.source.chunk.DataChunk {
        private byte[] result;

        public FootHillPEncryptionKeyChunk(com.google.android.exoplayer2.upstream.DataSource r9, com.google.android.exoplayer2.upstream.DataSpec r10, com.google.android.exoplayer2.Format r11, int r12, java.lang.Object r13, byte[] r14) {
                r8 = this;
                r3 = 10001(0x2711, float:1.4014E-41)
                r0 = r8
                r1 = r9
                r2 = r10
                r4 = r11
                r5 = r12
                r6 = r13
                r7 = r14
                r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                return
        }

        @Override // com.google.android.exoplayer2.source.chunk.DataChunk
        public void consume(byte[] r1, int r2) throws java.io.IOException {
                r0 = this;
                byte[] r1 = java.util.Arrays.copyOf(r1, r2)
                r0.result = r1
                return
        }

        public byte[] getResult() {
                r0 = this;
                byte[] r0 = r0.result
                return r0
        }

        public long licenseExpiryTimeInMillis() {
                r2 = this;
                com.google.android.exoplayer2.upstream.StatsDataSource r2 = r2.dataSource
                long r0 = r2.licenseExpiryTimeInMillis()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class HlsChunkHolder {
        public com.google.android.exoplayer2.source.chunk.Chunk chunk;
        public boolean endOfStream;
        public android.net.Uri playlistUrl;

        public HlsChunkHolder() {
                r0 = this;
                r0.<init>()
                r0.clear()
                return
        }

        public void clear() {
                r2 = this;
                r0 = 0
                r2.chunk = r0
                r1 = 0
                r2.endOfStream = r1
                r2.playlistUrl = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class HlsMediaPlaylistSegmentIterator extends com.google.android.exoplayer2.source.chunk.BaseMediaChunkIterator {
        private final com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist playlist;
        private final long startOfPlaylistInPeriodUs;

        public HlsMediaPlaylistSegmentIterator(com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r5, long r6, int r8) {
                r4 = this;
                long r0 = (long) r8
                java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment> r8 = r5.segments
                int r8 = r8.size()
                int r8 = r8 + (-1)
                long r2 = (long) r8
                r4.<init>(r0, r2)
                r4.playlist = r5
                r4.startOfPlaylistInPeriodUs = r6
                return
        }

        @Override // com.google.android.exoplayer2.source.chunk.MediaChunkIterator
        public long getChunkEndTimeUs() {
                r5 = this;
                r5.checkInBounds()
                com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r0 = r5.playlist
                java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment> r0 = r0.segments
                long r1 = r5.getCurrentIndex()
                int r1 = (int) r1
                java.lang.Object r0 = r0.get(r1)
                com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment r0 = (com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist.Segment) r0
                long r1 = r5.startOfPlaylistInPeriodUs
                long r3 = r0.relativeStartTimeUs
                long r1 = r1 + r3
                long r3 = r0.durationUs
                long r1 = r1 + r3
                return r1
        }

        @Override // com.google.android.exoplayer2.source.chunk.MediaChunkIterator
        public long getChunkStartTimeUs() {
                r5 = this;
                r5.checkInBounds()
                com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r0 = r5.playlist
                java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment> r0 = r0.segments
                long r1 = r5.getCurrentIndex()
                int r1 = (int) r1
                java.lang.Object r0 = r0.get(r1)
                com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment r0 = (com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist.Segment) r0
                long r1 = r5.startOfPlaylistInPeriodUs
                long r3 = r0.relativeStartTimeUs
                long r1 = r1 + r3
                return r1
        }

        @Override // com.google.android.exoplayer2.source.chunk.MediaChunkIterator
        public com.google.android.exoplayer2.upstream.DataSpec getDataSpec() {
                r9 = this;
                r9.checkInBounds()
                com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r0 = r9.playlist
                java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment> r0 = r0.segments
                long r1 = r9.getCurrentIndex()
                int r1 = (int) r1
                java.lang.Object r0 = r0.get(r1)
                com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment r0 = (com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist.Segment) r0
                com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r9 = r9.playlist
                java.lang.String r9 = r9.baseUri
                java.lang.String r1 = r0.url
                android.net.Uri r3 = com.google.android.exoplayer2.util.UriUtil.resolveToUri(r9, r1)
                com.google.android.exoplayer2.upstream.DataSpec r2 = new com.google.android.exoplayer2.upstream.DataSpec
                long r4 = r0.byterangeOffset
                long r6 = r0.byterangeLength
                r8 = 0
                r2.<init>(r3, r4, r6, r8)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class InitializationTrackSelection extends com.google.android.exoplayer2.trackselection.BaseTrackSelection {
        private int selectedIndex;

        public InitializationTrackSelection(com.google.android.exoplayer2.source.TrackGroup r1, int[] r2) {
                r0 = this;
                r0.<init>(r1, r2)
                r2 = 0
                com.google.android.exoplayer2.Format r1 = r1.getFormat(r2)
                int r1 = r0.indexOf(r1)
                r0.selectedIndex = r1
                return
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelection
        public int getSelectedIndex() {
                r0 = this;
                int r0 = r0.selectedIndex
                return r0
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelection
        public java.lang.Object getSelectionData() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelection
        public int getSelectionReason() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelection
        public void updateSelectedTrack(long r1, long r3, long r5, java.util.List<? extends com.google.android.exoplayer2.source.chunk.MediaChunk> r7, com.google.android.exoplayer2.source.chunk.MediaChunkIterator[] r8, long r9) {
                r0 = this;
                long r1 = android.os.SystemClock.elapsedRealtime()
                int r3 = r0.selectedIndex
                boolean r3 = r0.isBlacklisted(r3, r1)
                if (r3 != 0) goto Ld
                return
            Ld:
                int r3 = r0.length
                int r3 = r3 + (-1)
            L11:
                if (r3 < 0) goto L1f
                boolean r4 = r0.isBlacklisted(r3, r1)
                if (r4 != 0) goto L1c
                r0.selectedIndex = r3
                return
            L1c:
                int r3 = r3 + (-1)
                goto L11
            L1f:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                r0.<init>()
                throw r0
        }
    }

    public HlsChunkSource(com.google.android.exoplayer2.source.hls.HlsExtractorFactory r1, com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker r2, android.net.Uri[] r3, com.google.android.exoplayer2.Format[] r4, com.google.android.exoplayer2.source.hls.HlsDataSourceFactory r5, com.google.android.exoplayer2.upstream.TransferListener r6, com.google.android.exoplayer2.source.hls.TimestampAdjusterProvider r7, java.util.List<com.google.android.exoplayer2.Format> r8) {
            r0 = this;
            r0.<init>()
            r0.extractorFactory = r1
            r0.playlistTracker = r2
            r0.playlistUrls = r3
            r0.playlistFormats = r4
            r0.timestampAdjusterProvider = r7
            r0.muxedCaptionFormats = r8
            com.google.android.exoplayer2.source.hls.FullSegmentEncryptionKeyCache r1 = new com.google.android.exoplayer2.source.hls.FullSegmentEncryptionKeyCache
            r2 = 4
            r1.<init>(r2)
            r0.keyCache = r1
            byte[] r1 = com.google.android.exoplayer2.util.Util.EMPTY_BYTE_ARRAY
            r0.scratchSpace = r1
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.liveEdgeInPeriodTimeUs = r1
            r1 = 1
            com.google.android.exoplayer2.upstream.DataSource r1 = r5.createDataSource(r1)
            r0.mediaDataSource = r1
            if (r6 == 0) goto L2e
            r1.addTransferListener(r6)
        L2e:
            r1 = 3
            com.google.android.exoplayer2.upstream.DataSource r1 = r5.createDataSource(r1)
            r0.encryptionDataSource = r1
            r1 = 10001(0x2711, float:1.4014E-41)
            com.google.android.exoplayer2.upstream.DataSource r1 = r5.createDataSource(r1)
            r0.footHillPEncryptionDataSource = r1
            com.google.android.exoplayer2.source.TrackGroup r1 = new com.google.android.exoplayer2.source.TrackGroup
            r1.<init>(r4)
            r0.trackGroup = r1
            int r1 = r3.length
            int[] r1 = new int[r1]
            r2 = 0
        L48:
            int r4 = r3.length
            if (r2 >= r4) goto L50
            r1[r2] = r2
            int r2 = r2 + 1
            goto L48
        L50:
            com.google.android.exoplayer2.source.hls.HlsChunkSource$InitializationTrackSelection r2 = new com.google.android.exoplayer2.source.hls.HlsChunkSource$InitializationTrackSelection
            com.google.android.exoplayer2.source.TrackGroup r3 = r0.trackGroup
            r2.<init>(r3, r1)
            r0.trackSelection = r2
            return
    }

    private long getChunkMediaSequence(com.google.android.exoplayer2.source.hls.HlsMediaChunk r3, boolean r4, com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r5, long r6, long r8) {
            r2 = this;
            if (r3 == 0) goto La
            if (r4 == 0) goto L5
            goto La
        L5:
            long r2 = r3.getNextChunkIndex()
            return r2
        La:
            long r0 = r5.durationUs
            long r0 = r0 + r6
            if (r3 == 0) goto L16
            boolean r4 = r2.independentSegments
            if (r4 == 0) goto L14
            goto L16
        L14:
            long r8 = r3.startTimeUs
        L16:
            boolean r4 = r5.hasEndTag
            if (r4 != 0) goto L29
            int r4 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r4 < 0) goto L29
            long r2 = r5.mediaSequence
            java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment> r4 = r5.segments
            int r4 = r4.size()
            long r4 = (long) r4
        L27:
            long r2 = r2 + r4
            return r2
        L29:
            long r8 = r8 - r6
            java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment> r4 = r5.segments
            java.lang.Long r6 = java.lang.Long.valueOf(r8)
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker r2 = r2.playlistTracker
            boolean r2 = r2.isLive()
            r7 = 1
            if (r2 == 0) goto L3e
            if (r3 != 0) goto L3c
            goto L3e
        L3c:
            r2 = 0
            goto L3f
        L3e:
            r2 = r7
        L3f:
            int r2 = com.google.android.exoplayer2.util.Util.binarySearchFloor(r4, r6, r7, r2)
            long r2 = (long) r2
            long r4 = r5.mediaSequence
            goto L27
    }

    private static android.net.Uri getFullEncryptionKeyUri(com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r0, com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist.Segment r1) {
            if (r1 == 0) goto Le
            java.lang.String r1 = r1.fullSegmentEncryptionKeyUri
            if (r1 != 0) goto L7
            goto Le
        L7:
            java.lang.String r0 = r0.baseUri
            android.net.Uri r0 = com.google.android.exoplayer2.util.UriUtil.resolveToUri(r0, r1)
            return r0
        Le:
            r0 = 0
            return r0
    }

    private com.google.android.exoplayer2.source.chunk.Chunk maybeCreateEncryptionChunkFor(android.net.Uri r10, int r11, com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist.Segment r12) {
            r9 = this;
            r0 = 0
            if (r10 != 0) goto L4
            return r0
        L4:
            com.google.android.exoplayer2.source.hls.FullSegmentEncryptionKeyCache r1 = r9.keyCache
            byte[] r1 = r1.remove(r10)
            if (r1 == 0) goto L12
            com.google.android.exoplayer2.source.hls.FullSegmentEncryptionKeyCache r9 = r9.keyCache
            r9.put(r10, r1)
            return r0
        L12:
            if (r12 == 0) goto L1d
            int r0 = r12.encryptionMethodType
            r1 = 2
            if (r0 == r1) goto L1f
            r1 = 3
            if (r0 != r1) goto L1d
            goto L1f
        L1d:
            r2 = r10
            goto L66
        L1f:
            com.google.android.exoplayer2.upstream.DataSource r0 = r9.footHillPEncryptionDataSource
            boolean r1 = r12.persistentKey
            r0.setPersistentEncryption(r1)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "fmt:"
            r0.<init>(r1)
            java.lang.String r1 = r12.encryptionKeyFormat
            r0.append(r1)
            java.lang.String r1 = "fmtVer:"
            r0.append(r1)
            java.lang.String r12 = r12.encryptionKeyFormatVersion
            r0.append(r12)
            java.lang.String r7 = r0.toString()
            com.google.android.exoplayer2.upstream.DataSpec r1 = new com.google.android.exoplayer2.upstream.DataSpec
            r5 = -1
            r8 = 0
            r3 = 0
            r2 = r10
            r1.<init>(r2, r3, r5, r7, r8)
            com.google.android.exoplayer2.source.hls.HlsChunkSource$FootHillPEncryptionKeyChunk r0 = new com.google.android.exoplayer2.source.hls.HlsChunkSource$FootHillPEncryptionKeyChunk
            r2 = r1
            com.google.android.exoplayer2.upstream.DataSource r1 = r9.footHillPEncryptionDataSource
            com.google.android.exoplayer2.Format[] r10 = r9.playlistFormats
            r3 = r10[r11]
            com.google.android.exoplayer2.trackselection.TrackSelection r10 = r9.trackSelection
            int r4 = r10.getSelectionReason()
            com.google.android.exoplayer2.trackselection.TrackSelection r10 = r9.trackSelection
            java.lang.Object r5 = r10.getSelectionData()
            byte[] r6 = r9.scratchSpace
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
        L66:
            com.google.android.exoplayer2.upstream.DataSpec r1 = new com.google.android.exoplayer2.upstream.DataSpec
            r7 = 0
            r8 = 1
            r3 = 0
            r5 = -1
            r1.<init>(r2, r3, r5, r7, r8)
            com.google.android.exoplayer2.source.hls.HlsChunkSource$EncryptionKeyChunk r0 = new com.google.android.exoplayer2.source.hls.HlsChunkSource$EncryptionKeyChunk
            r2 = r1
            com.google.android.exoplayer2.upstream.DataSource r1 = r9.encryptionDataSource
            com.google.android.exoplayer2.Format[] r10 = r9.playlistFormats
            r3 = r10[r11]
            com.google.android.exoplayer2.trackselection.TrackSelection r10 = r9.trackSelection
            int r4 = r10.getSelectionReason()
            com.google.android.exoplayer2.trackselection.TrackSelection r10 = r9.trackSelection
            java.lang.Object r5 = r10.getSelectionData()
            byte[] r6 = r9.scratchSpace
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    private long resolveTimeToLiveEdgeUs(long r5) {
            r4 = this;
            long r0 = r4.liveEdgeInPeriodTimeUs
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto Ld
            long r0 = r0 - r5
            return r0
        Ld:
            return r2
    }

    private void updateLiveEdgeTimeUs(com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r5) {
            r4 = this;
            boolean r0 = r5.hasEndTag
            if (r0 == 0) goto La
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            goto L15
        La:
            long r0 = r5.getEndTimeUs()
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker r5 = r4.playlistTracker
            long r2 = r5.getInitialStartTimeUs()
            long r0 = r0 - r2
        L15:
            r4.liveEdgeInPeriodTimeUs = r0
            return
    }

    public com.google.android.exoplayer2.source.chunk.MediaChunkIterator[] createMediaChunkIterators(com.google.android.exoplayer2.source.hls.HlsMediaChunk r16, long r17) {
            r15 = this;
            r1 = r16
            if (r1 != 0) goto L7
            r0 = -1
        L5:
            r8 = r0
            goto L10
        L7:
            com.google.android.exoplayer2.source.TrackGroup r0 = r15.trackGroup
            com.google.android.exoplayer2.Format r2 = r1.trackFormat
            int r0 = r0.indexOf(r2)
            goto L5
        L10:
            com.google.android.exoplayer2.trackselection.TrackSelection r0 = r15.trackSelection
            int r9 = r0.length()
            com.google.android.exoplayer2.source.chunk.MediaChunkIterator[] r10 = new com.google.android.exoplayer2.source.chunk.MediaChunkIterator[r9]
            r11 = 0
            r12 = r11
        L1a:
            if (r12 >= r9) goto L6e
            com.google.android.exoplayer2.trackselection.TrackSelection r0 = r15.trackSelection
            int r0 = r0.getIndexInTrackGroup(r12)
            android.net.Uri[] r2 = r15.playlistUrls
            r2 = r2[r0]
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker r3 = r15.playlistTracker
            boolean r3 = r3.isSnapshotValid(r2)
            if (r3 != 0) goto L33
            com.google.android.exoplayer2.source.chunk.MediaChunkIterator r0 = com.google.android.exoplayer2.source.chunk.MediaChunkIterator.EMPTY
            r10[r12] = r0
            goto L69
        L33:
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker r3 = r15.playlistTracker
            com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r3 = r3.getPlaylistSnapshot(r2, r11)
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r3)
            long r4 = r3.startTimeUs
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker r2 = r15.playlistTracker
            long r6 = r2.getInitialStartTimeUs()
            long r4 = r4 - r6
            if (r0 == r8) goto L4d
            r0 = 1
            r2 = r0
            r6 = r17
            r0 = r15
            goto L51
        L4d:
            r2 = r11
            r0 = r15
            r6 = r17
        L51:
            long r13 = r0.getChunkMediaSequence(r1, r2, r3, r4, r6)
            long r0 = r3.mediaSequence
            int r2 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
            if (r2 >= 0) goto L60
            com.google.android.exoplayer2.source.chunk.MediaChunkIterator r0 = com.google.android.exoplayer2.source.chunk.MediaChunkIterator.EMPTY
            r10[r12] = r0
            goto L69
        L60:
            long r13 = r13 - r0
            int r0 = (int) r13
            com.google.android.exoplayer2.source.hls.HlsChunkSource$HlsMediaPlaylistSegmentIterator r1 = new com.google.android.exoplayer2.source.hls.HlsChunkSource$HlsMediaPlaylistSegmentIterator
            r1.<init>(r3, r4, r0)
            r10[r12] = r1
        L69:
            int r12 = r12 + 1
            r1 = r16
            goto L1a
        L6e:
            return r10
    }

    public void getNextChunk(long r30, long r32, java.util.List<com.google.android.exoplayer2.source.hls.HlsMediaChunk> r34, boolean r35, com.google.android.exoplayer2.source.hls.HlsChunkSource.HlsChunkHolder r36) {
            r29 = this;
            r0 = r29
            r6 = r32
            r8 = r36
            boolean r1 = r34.isEmpty()
            r10 = 1
            if (r1 == 0) goto L11
            r1 = r34
            r2 = 0
            goto L19
        L11:
            r1 = r34
            java.lang.Object r2 = J3.C1366x.b(r10, r1)
            com.google.android.exoplayer2.source.hls.HlsMediaChunk r2 = (com.google.android.exoplayer2.source.hls.HlsMediaChunk) r2
        L19:
            if (r2 != 0) goto L1d
            r3 = -1
            goto L25
        L1d:
            com.google.android.exoplayer2.source.TrackGroup r3 = r0.trackGroup
            com.google.android.exoplayer2.Format r4 = r2.trackFormat
            int r3 = r3.indexOf(r4)
        L25:
            long r4 = r6 - r30
            long r11 = r29.resolveTimeToLiveEdgeUs(r30)
            if (r2 == 0) goto L4a
            boolean r13 = r0.independentSegments
            if (r13 != 0) goto L4a
            long r13 = r2.getDurationUs()
            long r4 = r4 - r13
            r9 = 0
            long r4 = java.lang.Math.max(r9, r4)
            r15 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r15 = (r11 > r15 ? 1 : (r11 == r15 ? 0 : -1))
            if (r15 == 0) goto L4a
            long r11 = r11 - r13
            long r11 = java.lang.Math.max(r9, r11)
        L4a:
            r14 = r4
            r16 = r11
            com.google.android.exoplayer2.source.chunk.MediaChunkIterator[] r19 = r0.createMediaChunkIterators(r2, r6)
            com.google.android.exoplayer2.trackselection.TrackSelection r11 = r0.trackSelection
            com.google.android.exoplayer2.upstream.DataSource r4 = r0.mediaDataSource
            long r20 = r4.getDownloadDeadlineInMs()
            r12 = r30
            r18 = r1
            r11.updateSelectedTrack(r12, r14, r16, r18, r19, r20)
            com.google.android.exoplayer2.trackselection.TrackSelection r1 = r0.trackSelection
            int r9 = r1.getSelectedIndexInTrackGroup()
            r10 = 0
            r24 = r2
            if (r3 == r9) goto L6d
            r2 = 1
            goto L6e
        L6d:
            r2 = r10
        L6e:
            android.net.Uri[] r1 = r0.playlistUrls
            r11 = r1[r9]
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker r1 = r0.playlistTracker
            boolean r1 = r1.isSnapshotValid(r11)
            if (r1 != 0) goto L8a
            r8.playlistUrl = r11
            boolean r1 = r0.seenExpectedPlaylistError
            android.net.Uri r2 = r0.expectedPlaylistUrl
            boolean r2 = r11.equals(r2)
            r1 = r1 & r2
            r0.seenExpectedPlaylistError = r1
            r0.expectedPlaylistUrl = r11
            return
        L8a:
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker r1 = r0.playlistTracker
            r4 = 1
            com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r1 = r1.getPlaylistSnapshot(r11, r4)
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
            boolean r4 = r1.hasIndependentSegments
            r0.independentSegments = r4
            r0.updateLiveEdgeTimeUs(r1)
            long r4 = r1.startTimeUs
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker r12 = r0.playlistTracker
            long r12 = r12.getInitialStartTimeUs()
            long r4 = r4 - r12
            r12 = r3
            r3 = r1
            r1 = r24
            long r6 = r0.getChunkMediaSequence(r1, r2, r3, r4, r6)
            long r13 = r3.mediaSequence
            int r1 = (r6 > r13 ? 1 : (r6 == r13 ? 0 : -1))
            if (r1 >= 0) goto Ld5
            if (r24 == 0) goto Ld5
            if (r2 == 0) goto Ld5
            android.net.Uri[] r1 = r0.playlistUrls
            r11 = r1[r12]
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker r1 = r0.playlistTracker
            r4 = 1
            com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r1 = r1.getPlaylistSnapshot(r11, r4)
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
            long r2 = r1.startTimeUs
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker r4 = r0.playlistTracker
            long r4 = r4.getInitialStartTimeUs()
            long r4 = r2 - r4
            long r6 = r24.getNextChunkIndex()
            r3 = r12
        Ld3:
            r14 = r4
            goto Ld8
        Ld5:
            r1 = r3
            r3 = r9
            goto Ld3
        Ld8:
            long r4 = r1.mediaSequence
            int r2 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r2 >= 0) goto Le6
            com.google.android.exoplayer2.source.BehindLiveWindowException r1 = new com.google.android.exoplayer2.source.BehindLiveWindowException
            r1.<init>()
            r0.fatalError = r1
            return
        Le6:
            long r6 = r6 - r4
            int r2 = (int) r6
            java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment> r4 = r1.segments
            int r4 = r4.size()
            if (r2 < r4) goto L111
            boolean r2 = r1.hasEndTag
            if (r2 == 0) goto L101
            if (r35 != 0) goto Lf8
            if (r4 != 0) goto Lfa
        Lf8:
            r2 = 1
            goto Lfe
        Lfa:
            r2 = 1
            int r2 = r4 + (-1)
            goto L111
        Lfe:
            r8.endOfStream = r2
            return
        L101:
            r8.playlistUrl = r11
            boolean r1 = r0.seenExpectedPlaylistError
            android.net.Uri r2 = r0.expectedPlaylistUrl
            boolean r2 = r11.equals(r2)
            r1 = r1 & r2
            r0.seenExpectedPlaylistError = r1
            r0.expectedPlaylistUrl = r11
            return
        L111:
            r0.seenExpectedPlaylistError = r10
            r4 = 0
            r0.expectedPlaylistUrl = r4
            java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment> r4 = r1.segments
            java.lang.Object r4 = r4.get(r2)
            com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment r4 = (com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist.Segment) r4
            com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment r5 = r4.initializationSegment
            android.net.Uri r5 = getFullEncryptionKeyUri(r1, r5)
            com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment r6 = r4.initializationSegment
            com.google.android.exoplayer2.source.chunk.Chunk r6 = r0.maybeCreateEncryptionChunkFor(r5, r3, r6)
            r8.chunk = r6
            if (r6 == 0) goto L12f
            goto L13b
        L12f:
            android.net.Uri r6 = getFullEncryptionKeyUri(r1, r4)
            com.google.android.exoplayer2.source.chunk.Chunk r7 = r0.maybeCreateEncryptionChunkFor(r6, r3, r4)
            r8.chunk = r7
            if (r7 == 0) goto L13c
        L13b:
            return
        L13c:
            r18 = r11
            com.google.android.exoplayer2.source.hls.HlsExtractorFactory r11 = r0.extractorFactory
            com.google.android.exoplayer2.upstream.DataSource r12 = r0.mediaDataSource
            com.google.android.exoplayer2.Format[] r7 = r0.playlistFormats
            r13 = r7[r3]
            java.util.List<com.google.android.exoplayer2.Format> r3 = r0.muxedCaptionFormats
            com.google.android.exoplayer2.trackselection.TrackSelection r7 = r0.trackSelection
            int r20 = r7.getSelectionReason()
            com.google.android.exoplayer2.trackselection.TrackSelection r7 = r0.trackSelection
            java.lang.Object r21 = r7.getSelectionData()
            boolean r7 = r0.isTimestampMaster
            com.google.android.exoplayer2.source.hls.TimestampAdjusterProvider r9 = r0.timestampAdjusterProvider
            com.google.android.exoplayer2.source.hls.FullSegmentEncryptionKeyCache r10 = r0.keyCache
            byte[] r25 = r10.get(r6)
            com.google.android.exoplayer2.source.hls.FullSegmentEncryptionKeyCache r0 = r0.keyCache
            byte[] r26 = r0.get(r5)
            int r0 = r4.encryptionMethodType
            boolean r4 = r4.persistentKey
            r27 = r0
            r16 = r1
            r17 = r2
            r19 = r3
            r28 = r4
            r22 = r7
            r23 = r9
            com.google.android.exoplayer2.source.hls.HlsMediaChunk r0 = com.google.android.exoplayer2.source.hls.HlsMediaChunk.createInstance(r11, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r8.chunk = r0
            return
    }

    public com.google.android.exoplayer2.source.TrackGroup getTrackGroup() {
            r0 = this;
            com.google.android.exoplayer2.source.TrackGroup r0 = r0.trackGroup
            return r0
    }

    public com.google.android.exoplayer2.trackselection.TrackSelection getTrackSelection() {
            r0 = this;
            com.google.android.exoplayer2.trackselection.TrackSelection r0 = r0.trackSelection
            return r0
    }

    public boolean maybeBlacklistTrack(com.google.android.exoplayer2.source.chunk.Chunk r2, long r3) {
            r1 = this;
            com.google.android.exoplayer2.trackselection.TrackSelection r0 = r1.trackSelection
            com.google.android.exoplayer2.source.TrackGroup r1 = r1.trackGroup
            com.google.android.exoplayer2.Format r2 = r2.trackFormat
            int r1 = r1.indexOf(r2)
            int r1 = r0.indexOf(r1)
            boolean r1 = r0.blacklist(r1, r3)
            return r1
    }

    public void maybeThrowError() throws java.io.IOException {
            r2 = this;
            java.io.IOException r0 = r2.fatalError
            if (r0 != 0) goto L12
            android.net.Uri r0 = r2.expectedPlaylistUrl
            if (r0 == 0) goto L11
            boolean r1 = r2.seenExpectedPlaylistError
            if (r1 == 0) goto L11
            com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker r2 = r2.playlistTracker
            r2.maybeThrowPlaylistRefreshError(r0)
        L11:
            return
        L12:
            throw r0
    }

    public void onChunkLoadCompleted(com.google.android.exoplayer2.source.chunk.Chunk r2) {
            r1 = this;
            boolean r0 = r2 instanceof com.google.android.exoplayer2.source.hls.HlsChunkSource.EncryptionKeyChunk
            if (r0 == 0) goto L20
            com.google.android.exoplayer2.source.hls.HlsChunkSource$EncryptionKeyChunk r2 = (com.google.android.exoplayer2.source.hls.HlsChunkSource.EncryptionKeyChunk) r2
            byte[] r0 = r2.getDataHolder()
            r1.scratchSpace = r0
            com.google.android.exoplayer2.source.hls.FullSegmentEncryptionKeyCache r1 = r1.keyCache
            com.google.android.exoplayer2.upstream.DataSpec r0 = r2.dataSpec
            android.net.Uri r0 = r0.uri
            byte[] r2 = r2.getResult()
            java.lang.Object r2 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
            byte[] r2 = (byte[]) r2
            r1.put(r0, r2)
            return
        L20:
            boolean r0 = r2 instanceof com.google.android.exoplayer2.source.hls.HlsChunkSource.FootHillPEncryptionKeyChunk
            if (r0 == 0) goto L3a
            com.google.android.exoplayer2.source.hls.HlsChunkSource$FootHillPEncryptionKeyChunk r2 = (com.google.android.exoplayer2.source.hls.HlsChunkSource.FootHillPEncryptionKeyChunk) r2
            com.google.android.exoplayer2.source.hls.FullSegmentEncryptionKeyCache r1 = r1.keyCache
            com.google.android.exoplayer2.upstream.DataSpec r0 = r2.dataSpec
            android.net.Uri r0 = r0.uri
            byte[] r2 = r2.getResult()
            java.lang.Object r2 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
            byte[] r2 = (byte[]) r2
            r1.put(r0, r2)
            return
        L3a:
            boolean r1 = r2 instanceof com.google.android.exoplayer2.source.hls.HlsMediaChunk
            return
    }

    public boolean onPlaylistError(android.net.Uri r6, long r7) {
            r5 = this;
            r0 = 0
            r1 = r0
        L2:
            android.net.Uri[] r2 = r5.playlistUrls
            int r3 = r2.length
            r4 = -1
            if (r1 >= r3) goto L14
            r2 = r2[r1]
            boolean r2 = r2.equals(r6)
            if (r2 == 0) goto L11
            goto L15
        L11:
            int r1 = r1 + 1
            goto L2
        L14:
            r1 = r4
        L15:
            r2 = 1
            if (r1 != r4) goto L19
            return r2
        L19:
            com.google.android.exoplayer2.trackselection.TrackSelection r3 = r5.trackSelection
            int r1 = r3.indexOf(r1)
            if (r1 != r4) goto L22
            return r2
        L22:
            boolean r3 = r5.seenExpectedPlaylistError
            android.net.Uri r4 = r5.expectedPlaylistUrl
            boolean r6 = r6.equals(r4)
            r6 = r6 | r3
            r5.seenExpectedPlaylistError = r6
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r6 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r6 == 0) goto L40
            com.google.android.exoplayer2.trackselection.TrackSelection r5 = r5.trackSelection
            boolean r5 = r5.blacklist(r1, r7)
            if (r5 == 0) goto L3f
            goto L40
        L3f:
            return r0
        L40:
            return r2
    }

    public void reset() {
            r1 = this;
            r0 = 0
            r1.fatalError = r0
            return
    }

    public void setIsTimestampMaster(boolean r1) {
            r0 = this;
            r0.isTimestampMaster = r1
            return
    }

    public void setTrackSelection(com.google.android.exoplayer2.trackselection.TrackSelection r1) {
            r0 = this;
            r0.trackSelection = r1
            return
    }
}
